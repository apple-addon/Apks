.class public Lcom/auraudio/music/tools/AdapterTaskItemTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;,
        Lcom/auraudio/music/tools/AdapterTaskItemTool$TargetObj;,
        Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;
    }
.end annotation


# static fields
.field private static final MIN_SIZE:I = 0x32

.field private static final TAG:Ljava/lang/String; = "AdapterTaskItem"


# instance fields
.field private taskItemHashMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a(Ljava/lang/Integer;Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->lambda$startAllTasks$1(Ljava/lang/Integer;Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;)V

    return-void
.end method

.method public static synthetic b(Ljava/lang/Integer;Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->lambda$pauseAllTasks$0(Ljava/lang/Integer;Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;)V

    return-void
.end method

.method private static synthetic lambda$pauseAllTasks$0(Ljava/lang/Integer;Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;->pause()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private static synthetic lambda$startAllTasks$1(Ljava/lang/Integer;Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;->action()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method


# virtual methods
.method public addTask(ILcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;I)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    invoke-interface {p2}, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;->action()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public isNeedOpen(I)Z
    .locals 1

    const/16 v0, 0x32

    if-lt p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public pauseAllTasks()V
    .locals 3

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x18

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/v;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/v;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/t;->a(Ljava/util/HashMap;Ljava/util/function/BiConsumer;)V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/lang/Integer;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;

    .line 50
    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    invoke-interface {v1}, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;->pause()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    return-void
.end method

.method public removeTask(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Ljava/lang/Integer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, Ljava/lang/Integer;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;->pause()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public startAllTasks()V
    .locals 3

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x18

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/u;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/u;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/t;->a(Ljava/util/HashMap;Ljava/util/function/BiConsumer;)V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/lang/Integer;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool;->taskItemHashMap:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;

    .line 50
    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    invoke-interface {v1}, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;->action()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    return-void
.end method
