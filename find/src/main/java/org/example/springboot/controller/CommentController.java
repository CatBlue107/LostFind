package org.example.springboot.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.example.springboot.common.Result;
import org.example.springboot.entity.Comment;
import org.example.springboot.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "评论管理接口")
@RestController
@RequestMapping("/comment")
public class CommentController {
    @Resource
    private CommentService commentService;

    @Operation(summary = "添加评论")
    @PostMapping("/add")
    public Result<?> addComment(
            @RequestParam Long itemId,
            @RequestParam Integer itemType,
            @RequestParam String content,
            @RequestParam(required = false) Long parentId,
            @RequestParam(required = false) Long replyToUserId) {
        Comment comment = commentService.addComment(itemId, itemType, content, parentId, replyToUserId);
        return Result.success("评论成功", comment);
    }

    @Operation(summary = "删除评论")
    @DeleteMapping("/{id}")
    public Result<?> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return Result.success("删除成功");
    }

    @Operation(summary = "获取物品评论列表")
    @GetMapping("/item/{itemId}")
    public Result<?> getCommentsByItem(
            @PathVariable Long itemId,
            @RequestParam Integer itemType,
            @RequestParam(defaultValue = "1") Integer currentPage,
            @RequestParam(defaultValue = "20") Integer size) {
        Page<Comment> page = commentService.getCommentsByItem(itemId, itemType, currentPage, size);
        return Result.success(page);
    }

    @Operation(summary = "获取物品评论(带回复结构)")
    @GetMapping("/item/{itemId}/with-replies")
    public Result<?> getCommentsWithReplies(
            @PathVariable Long itemId,
            @RequestParam Integer itemType) {
        List<Map<String, Object>> comments = commentService.getCommentsWithReplies(itemId, itemType);
        return Result.success(comments);
    }

    @Operation(summary = "获取评论数量")
    @GetMapping("/item/{itemId}/count")
    public Result<?> countComments(
            @PathVariable Long itemId,
            @RequestParam Integer itemType) {
        long count = commentService.countByItem(itemId, itemType);
        return Result.success(count);
    }
}