package org.example.springboot.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.example.springboot.entity.Comment;
import org.example.springboot.entity.User;
import org.example.springboot.exception.ServiceException;
import org.example.springboot.mapper.CommentMapper;
import org.example.springboot.mapper.UserMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CommentService {

    @Resource
    private CommentMapper commentMapper;

    @Resource
    private UserMapper userMapper;

    private User getCurrentUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @Transactional(rollbackFor = Exception.class)
    public Comment addComment(Long itemId, Integer itemType, String content, Long parentId, Long replyToUserId) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            throw new ServiceException("请先登录");
        }

        if (content == null || content.trim().isEmpty()) {
            throw new ServiceException("评论内容不能为空");
        }

        if (content.length() > 500) {
            throw new ServiceException("评论内容不能超过500字");
        }

        Comment comment = new Comment();
        comment.setItemId(itemId);
        comment.setItemType(itemType);
        comment.setUserId(currentUser.getId());
        comment.setContent(content.trim());
        comment.setParentId(parentId);
        comment.setReplyToUserId(replyToUserId);
        comment.setStatus(0);

        if (commentMapper.insert(comment) <= 0) {
            throw new ServiceException("评论失败");
        }

        comment.setUsername(currentUser.getUsername());
        comment.setAvatar(currentUser.getAvatar());

        if (replyToUserId != null) {
            User replyUser = userMapper.selectById(replyToUserId);
            if (replyUser != null) {
                comment.setReplyToUsername(replyUser.getUsername());
            }
        }

        return comment;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteComment(Long id) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            throw new ServiceException("请先登录");
        }

        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            throw new ServiceException("评论不存在");
        }

        if (!comment.getUserId().equals(currentUser.getId()) && !"ADMIN".equals(currentUser.getRoleCode())) {
            throw new ServiceException("无权删除此评论");
        }

        comment.setStatus(1);
        if (commentMapper.updateById(comment) <= 0) {
            throw new ServiceException("删除失败");
        }
    }

    public Page<Comment> getCommentsByItem(Long itemId, Integer itemType, Integer currentPage, Integer size) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getItemId, itemId)
               .eq(Comment::getItemType, itemType)
               .eq(Comment::getStatus, 0)
               .isNull(Comment::getParentId)
               .orderByDesc(Comment::getCreateTime);

        Page<Comment> page = commentMapper.selectPage(new Page<>(currentPage, size), wrapper);

        for (Comment comment : page.getRecords()) {
            fillCommentUserInfo(comment);
        }

        return page;
    }

    public List<Map<String, Object>> getCommentsWithReplies(Long itemId, Integer itemType) {
        LambdaQueryWrapper<Comment> mainWrapper = new LambdaQueryWrapper<>();
        mainWrapper.eq(Comment::getItemId, itemId)
                   .eq(Comment::getItemType, itemType)
                   .eq(Comment::getStatus, 0)
                   .isNull(Comment::getParentId)
                   .orderByDesc(Comment::getCreateTime);

        List<Comment> mainComments = commentMapper.selectList(mainWrapper);

        List<Map<String, Object>> result = new ArrayList<>();

        for (Comment comment : mainComments) {
            Map<String, Object> commentMap = new HashMap<>();
            commentMap.put("id", comment.getId());
            commentMap.put("content", comment.getContent());
            commentMap.put("createTime", comment.getCreateTime());
            commentMap.put("username", comment.getUsername());
            commentMap.put("avatar", comment.getAvatar());

            fillCommentUserInfo(comment);
            commentMap.put("username", comment.getUsername());
            commentMap.put("avatar", comment.getAvatar());

            LambdaQueryWrapper<Comment> replyWrapper = new LambdaQueryWrapper<>();
            replyWrapper.eq(Comment::getParentId, comment.getId())
                        .eq(Comment::getStatus, 0)
                        .orderByAsc(Comment::getCreateTime);

            List<Comment> replies = commentMapper.selectList(replyWrapper);
            List<Map<String, Object>> replyList = new ArrayList<>();

            for (Comment reply : replies) {
                Map<String, Object> replyMap = new HashMap<>();
                replyMap.put("id", reply.getId());
                replyMap.put("content", reply.getContent());
                replyMap.put("createTime", reply.getCreateTime());

                fillCommentUserInfo(reply);
                replyMap.put("username", reply.getUsername());
                replyMap.put("avatar", reply.getAvatar());

                if (reply.getReplyToUserId() != null) {
                    User replyUser = userMapper.selectById(reply.getReplyToUserId());
                    if (replyUser != null) {
                        replyMap.put("replyToUsername", replyUser.getUsername());
                    }
                }

                replyList.add(replyMap);
            }

            commentMap.put("replies", replyList);
            result.add(commentMap);
        }

        return result;
    }

    public long countByItem(Long itemId, Integer itemType) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getItemId, itemId)
               .eq(Comment::getItemType, itemType)
               .eq(Comment::getStatus, 0);

        return commentMapper.selectCount(wrapper);
    }

    private void fillCommentUserInfo(Comment comment) {
        if (comment.getUserId() != null) {
            User user = userMapper.selectById(comment.getUserId());
            if (user != null) {
                comment.setUsername(user.getUsername());
                comment.setAvatar(user.getAvatar());
            }
        }
    }
}