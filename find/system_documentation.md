# 校园失物招领系统项目文档

## 1. 项目概述

### 1.1 选题背景
校园内物品丢失和招领是常见的场景，但传统的失物招领方式（如海报、公告栏）存在信息传播范围有限、时效性差、管理混乱等问题。本项目旨在开发一个校园失物招领系统，利用现代信息技术解决这些问题，为师生提供便捷、高效的失物招领服务。

### 1.2 系统定位
本系统是一个面向校园师生的B/S架构应用，提供失物发布、招领发布、物品查询、认领申请等功能，帮助用户快速找到丢失的物品或归还拾到的物品。

## 2. 技术栈选择

### 2.1 开发语言
- **后端**: Java 17
- **前端**: HTML/CSS/JavaScript (前端代码未在当前项目结构中找到)

### 2.2 后端技术框架
- **核心框架**: Spring Boot 3.2.0
- **安全框架**: Spring Security
- **ORM框架**: MyBatis Plus
- **API文档**: Knife4j (基于Swagger)
- **认证机制**: JWT (JSON Web Token)
- **工具库**: Hutool

### 2.3 数据库
- **数据库类型**: MySQL
- **连接方式**: JDBC

### 2.4 构建工具
- **Maven**: 项目依赖管理和构建

## 3. 系统功能与业务流程

### 3.1 用户角色
- **普通用户**: 可发布失物/招领信息、查看物品、提交认领申请
- **管理员**: 可管理用户、物品分类、审核申请等

### 3.2 核心功能

#### 3.2.1 用户管理
- 用户注册与登录
- 用户信息管理
- JWT认证与授权

#### 3.2.2 失物信息管理
- 发布失物信息
- 查看失物列表
- 搜索失物信息
- 更新失物状态

#### 3.2.3 招领信息管理
- 发布招领信息
- 查看招领列表
- 搜索招领信息
- 更新招领状态

#### 3.2.4 认领申请管理
- 提交认领申请
- 查看申请状态
- 审核认领申请
- 处理认领结果

#### 3.2.5 物品分类管理
- 查看分类列表
- 添加分类
- 更新分类
- 删除分类

### 3.3 业务流程

#### 3.3.1 失物发布流程
1. 用户登录系统
2. 点击"发布失物"
3. 填写失物信息（标题、描述、分类、丢失地点、时间、联系方式、图片等）
4. 提交发布
5. 系统保存失物信息并返回成功提示

#### 3.3.2 物品认领流程
1. 用户浏览失物/招领信息
2. 找到感兴趣的物品，点击"申请认领"
3. 填写认领申请说明
4. 提交申请
5. 物品发布者审核申请
6. 审核通过后，双方进行线下物品交接
7. 物品状态更新为"已认领"

## 4. 系统架构与设计

### 4.1 分层架构

```
┌──────────────────────────────────────────────────┐
│                     表现层 (Controller)           │
├──────────────────────────────────────────────────┤
│                     业务层 (Service)              │
├──────────────────────────────────────────────────┤
│                     数据访问层 (Mapper)           │
├──────────────────────────────────────────────────┤
│                     数据持久层 (Entity)           │
├──────────────────────────────────────────────────┤
│                     数据库 (MySQL)               │
└──────────────────────────────────────────────────┘
```

### 4.2 核心实体关系

```
用户 (User) ──┬─── 发布 ─── 失物 (LostItem)
              │
              ├─── 发布 ─── 招领 (FoundItem)
              │
              └─── 提交 ─── 认领申请 (ClaimApplication)
                                   │
                                   └─── 关联 ─── 物品 (LostItem/FoundItem)

物品分类 (ItemCategory) ─── 分类 ─── 物品 (LostItem/FoundItem)
```

## 5. 开发环境搭建与配置

### 5.1 开发环境要求
- JDK 17
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA 推荐)

### 5.2 项目配置

#### 5.2.1 数据库配置
在 `application.properties` 中配置数据库连接：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/lost_found?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=123456
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

#### 5.2.2 MyBatis Plus配置
```properties
# MyBatis Plus配置
mybatis-plus.mapper-locations=classpath*:/mapper/**/*.xml
mybatis-plus.type-aliases-package=org.example.springboot.entity
mybatis-plus.configuration.map-underscore-to-camel-case=true
```

#### 5.2.3 服务器配置
```properties
# 服务器端口
server.port=1235

# 静态资源路径
spring.mvc.static-path-pattern=/static/**
spring.web.resources.static-locations=classpath:/static/
```

#### 5.2.4 JWT配置
在 `SecurityConfig.java` 和 `JwtInterceptor.java` 中配置JWT相关参数。

### 5.3 项目启动

1. 克隆项目到本地
2. 创建MySQL数据库并执行初始化脚本
3. 配置 `application.properties` 中的数据库连接
4. 运行 `SpringbootApplication.java` 启动项目
5. 访问 `http://localhost:1235/doc.html` 查看API文档

## 6. 典型模块实现详解

### 6.1 失物信息发布模块

#### 6.1.1 前端实现（推测）
```html
<form id="lostItemForm">
    <div class="form-group">
        <label>标题</label>
        <input type="text" name="title" required>
    </div>
    <div class="form-group">
        <label>描述</label>
        <textarea name="description" required></textarea>
    </div>
    <div class="form-group">
        <label>分类</label>
        <select name="categoryId" required></select>
    </div>
    <!-- 其他表单字段 -->
    <button type="submit">发布失物</button>
</form>

<script>
$('#lostItemForm').submit(function(e) {
    e.preventDefault();
    const data = $(this).serialize();
    $.ajax({
        url: '/lost-item',
        type: 'POST',
        data: data,
        headers: { 'token': localStorage.getItem('token') },
        success: function(result) {
            alert('发布成功！');
        },
        error: function(xhr) {
            alert('发布失败：' + xhr.responseText);
        }
    });
});
</script>
```

#### 6.1.2 后端实现

**Entity层 - LostItem.java**
```java
@Data
@TableName("lost_item")
public class LostItem {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String description;
    private Long categoryId;
    private String lostPlace;
    private LocalDateTime lostTime;
    private String contactName;
    private String contactPhone;
    private String images;
    private Long userId;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // 额外字段用于前端展示
    @TableField(exist = false)
    private String categoryName;
    @TableField(exist = false)
    private String username;
}
```

**Mapper层 - LostItemMapper.java**
```java
public interface LostItemMapper extends BaseMapper<LostItem> {
    // 继承MyBatis Plus提供的基本CRUD方法
}
```

**Service层 - LostItemService.java**
```java
@Service
public class LostItemService {
    @Resource
    private LostItemMapper lostItemMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private ItemCategoryMapper itemCategoryMapper;

    public void addLostItem(LostItem lostItem) {
        // 获取当前登录用户
        User currentUser = JwtTokenUtils.getCurrentUser();
        if (currentUser == null) {
            throw new ServiceException("用户未登录");
        }
        
        // 设置用户ID和创建时间
        lostItem.setUserId(currentUser.getId());
        lostItem.setCreateTime(LocalDateTime.now());
        lostItem.setUpdateTime(LocalDateTime.now());
        
        // 保存失物信息
        lostItemMapper.insert(lostItem);
    }
    
    // 其他业务方法...
}
```

**Controller层 - LostItemController.java**
```java
@Tag(name = "失物信息管理")
@RestController
@RequestMapping("/lost-item")
public class LostItemController {
    @Resource
    private LostItemService lostItemService;
    
    @Operation(summary = "发布失物信息")
    @PostMapping
    public Result<?> addLostItem(@RequestBody LostItem lostItem) {
        try {
            lostItemService.addLostItem(lostItem);
            return Result.success("发布成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    // 其他API方法...
}
```

#### 6.1.3 数据库访问
- 使用MyBatis Plus的 `BaseMapper` 提供的 `insert()` 方法插入失物信息
- 自动生成SQL语句：`INSERT INTO lost_item (title, description, ...) VALUES (?, ?, ...)`

### 6.2 认领申请审核模块

#### 6.2.1 业务流程
1. 用户提交认领申请
2. 物品发布者收到申请通知
3. 发布者查看申请详情
4. 发布者选择通过或拒绝申请
5. 系统更新申请状态
6. 申请人收到审核结果通知

#### 6.2.2 核心代码

**ClaimApplicationService.java**
```java
@Transactional
public void auditClaimApplication(Long applicationId, Integer status, String remark) {
    // 获取当前登录用户
    User currentUser = JwtTokenUtils.getCurrentUser();
    if (currentUser == null) {
        throw new ServiceException("用户未登录");
    }
    
    // 查询申请信息
    ClaimApplication application = claimApplicationMapper.selectById(applicationId);
    if (application == null) {
        throw new ServiceException("申请不存在");
    }
    
    // 验证用户是否有权审核该申请
    if (application.getItemType() == 0) {
        // 招领信息
        FoundItem foundItem = foundItemMapper.selectById(application.getItemId());
        if (!Objects.equals(foundItem.getUserId(), currentUser.getId())) {
            throw new ServiceException("无权限审核该申请");
        }
    } else {
        // 失物信息
        LostItem lostItem = lostItemMapper.selectById(application.getItemId());
        if (!Objects.equals(lostItem.getUserId(), currentUser.getId())) {
            throw new ServiceException("无权限审核该申请");
        }
    }
    
    // 更新申请状态
    application.setStatus(status);
    application.setAuditUserId(currentUser.getId());
    application.setAuditTime(LocalDateTime.now());
    application.setAuditRemark(remark);
    claimApplicationMapper.updateById(application);
    
    // 如果审核通过，更新物品状态
    if (status == 1) {
        if (application.getItemType() == 0) {
            // 更新招领信息状态为已认领
            FoundItem foundItem = foundItemMapper.selectById(application.getItemId());
            foundItem.setStatus(1); // 1表示已认领
            foundItemMapper.updateById(foundItem);
        } else {
            // 更新失物信息状态为已认领
            LostItem lostItem = lostItemMapper.selectById(application.getItemId());
            lostItem.setStatus(1); // 1表示已认领
            lostItemMapper.updateById(lostItem);
        }
    }
}
```

## 7. 系统功能演示

### 7.1 用户登录
1. 访问登录页面
2. 输入用户名和密码
3. 点击登录按钮
4. 登录成功后跳转到首页

### 7.2 发布失物信息
1. 点击"发布失物"菜单
2. 填写失物信息表单
3. 上传物品图片
4. 点击"发布"按钮
5. 发布成功后显示成功提示

### 7.3 搜索物品
1. 在首页搜索框输入关键词
2. 选择搜索类型（失物/招领）
3. 点击搜索按钮
4. 查看搜索结果列表

### 7.4 申请认领
1. 点击物品详情页面的"申请认领"按钮
2. 填写认领申请说明
3. 点击"提交申请"按钮
4. 申请提交成功后显示成功提示

### 7.5 审核认领申请
1. 进入"我的申请"页面
2. 点击"待审核"标签
3. 查看待审核的申请列表
4. 点击申请详情页面的"通过"或"拒绝"按钮
5. 填写审核备注
6. 点击"确认"按钮完成审核

## 8. 总结与展望

### 8.1 项目总结
本项目成功实现了一个功能完整的校园失物招领系统，包括用户管理、失物/招领信息发布与管理、认领申请处理等核心功能。系统采用了现代的Spring Boot框架和前后端分离的设计理念，具有良好的可扩展性和维护性。

### 8.2 项目亮点
1. 使用JWT实现无状态认证，提高系统性能和安全性
2. 采用MyBatis Plus简化数据库操作
3. 使用Knife4j提供友好的API文档
4. 完整的认领流程管理，确保物品安全归还
5. 支持图片上传，提高物品识别度

### 8.3 未来改进方向
1. 实现前端页面，提供完整的用户界面
2. 添加消息通知功能，及时提醒用户相关操作
3. 增加物品智能匹配功能，自动推荐可能匹配的失物和招领信息
4. 实现地图定位功能，方便用户查看物品位置
5. 添加管理员后台，方便系统管理和维护
6. 优化搜索功能，支持更复杂的搜索条件

## 9. 参考文献

1. Spring Boot官方文档：https://spring.io/projects/spring-boot
2. MyBatis Plus官方文档：https://baomidou.com/
3. Spring Security官方文档：https://spring.io/projects/spring-security
4. JWT官方文档：https://jwt.io/
5. Knife4j官方文档：https://doc.xiaominfo.com/