.class public Lcom/auraudio/music/dingfang/DownloadingAdapter3;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;,
        Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;,
        Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;,
        Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;,
        Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSourceAction;,
        Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSource;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;"
    }
.end annotation


# instance fields
.field private dataSources:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;",
            ">;"
        }
    .end annotation
.end field

.field private downloadTaskInfos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;",
            ">;"
        }
    .end annotation
.end field

.field private lastProgressAtes:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->lastProgressAtes:Ljava/util/Map;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->lambda$onBindViewHolder$2(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Landroid/view/View;)V

    return-void
.end method

.method private cancelTask(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSourceAction;->cancel(I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 40
    .line 41
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;->onTaskStatusChanged(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->lambda$onBindViewHolder$1(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/dingfang/DownloadingAdapter3;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->lambda$updateProgress$0(I)V

    return-void
.end method

.method private getDatas()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSource;->initData()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-object v0
.end method

.method private getDownloadTaskInfo(I)Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, [Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 20
    .line 21
    aget-object p1, v0, p1

    .line 22
    .line 23
    return-object p1
.end method

.method private getPosition(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/util/Map$Entry;

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-static {v2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-ne v2, v3, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v1, -0x1

    .line 47
    :goto_1
    return v1
.end method

.method private synthetic lambda$onBindViewHolder$1(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/auraudio/music/dingfang/DownloadingAdapter3$1;->$SwitchMap$com$hiby$music$dingfang$libdownload$Downloader$Status:[I

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget p2, p2, v0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-eq p2, v0, :cond_2

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p2, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p2, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->pauseTask(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->resumeTask(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->restartTask(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method private synthetic lambda$onBindViewHolder$2(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->cancelTask(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$updateProgress$0(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private pauseTask(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSourceAction;->pause(I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 40
    .line 41
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;->onTaskStatusChanged(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method private restartTask(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSourceAction;->restart(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;->onTaskStatusChanged(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method private resumeTask(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSourceAction;->resume(I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 40
    .line 41
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;->onTaskStatusChanged(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public static sizeToString(J)Ljava/lang/String;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, p0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    const-string p0, ""

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-wide/16 v2, 0x400

    .line 13
    .line 14
    cmp-long v4, p0, v2

    .line 15
    .line 16
    if-gez v4, :cond_1

    .line 17
    .line 18
    long-to-double p0, p0

    .line 19
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 20
    .line 21
    mul-double p0, p0, v2

    .line 22
    .line 23
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-array p1, v1, [Ljava/lang/Object;

    .line 28
    .line 29
    aput-object p0, p1, v0

    .line 30
    .line 31
    const-string p0, "%.2fB"

    .line 32
    .line 33
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_1
    const-wide/32 v4, 0x100000

    .line 39
    .line 40
    .line 41
    const-wide/high16 v6, 0x4090000000000000L    # 1024.0

    .line 42
    .line 43
    cmp-long v8, p0, v4

    .line 44
    .line 45
    if-gez v8, :cond_2

    .line 46
    .line 47
    long-to-double p0, p0

    .line 48
    div-double/2addr p0, v6

    .line 49
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-array p1, v1, [Ljava/lang/Object;

    .line 54
    .line 55
    aput-object p0, p1, v0

    .line 56
    .line 57
    const-string p0, "%.2fK"

    .line 58
    .line 59
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_2
    const-wide/32 v4, 0x40000000

    .line 65
    .line 66
    .line 67
    cmp-long v8, p0, v4

    .line 68
    .line 69
    if-gez v8, :cond_3

    .line 70
    .line 71
    div-long/2addr p0, v2

    .line 72
    long-to-double p0, p0

    .line 73
    div-double/2addr p0, v6

    .line 74
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-array p1, v1, [Ljava/lang/Object;

    .line 79
    .line 80
    aput-object p0, p1, v0

    .line 81
    .line 82
    const-string p0, "%.2fM"

    .line 83
    .line 84
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :cond_3
    div-long/2addr p0, v2

    .line 90
    div-long/2addr p0, v2

    .line 91
    long-to-double p0, p0

    .line 92
    div-double/2addr p0, v6

    .line 93
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    new-array p1, v1, [Ljava/lang/Object;

    .line 98
    .line 99
    aput-object p0, p1, v0

    .line 100
    .line 101
    const-string p0, "%.2fG"

    .line 102
    .line 103
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0
.end method


# virtual methods
.method public addDataSource(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;

    .line 18
    .line 19
    if-ne v1, p1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public cancelAllTask()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->cancelTask(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public checkIsDownloading()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {v2, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getStatus(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sget-object v2, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->RUNNING:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 44
    .line 45
    if-ne v1, v2, :cond_0

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v0, 0x0

    .line 50
    :goto_0
    return v0
.end method

.method public continueAllTask()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->resumeTask(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public finish(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getPosition(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemRemoved(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public initializeDataFromDataSources()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getDatas()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Map;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {v2, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, LH4/D;

    .line 32
    .line 33
    sget-object v2, LH4/D;->n:Ljava/lang/String;

    .line 34
    .line 35
    const/16 v3, 0x1d

    .line 36
    .line 37
    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetTextI18n"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$500(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getDownloadTaskInfo(I)Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/16 v1, 0x64

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$300(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    const-wide/16 v2, 0x0

    .line 46
    .line 47
    cmp-long v4, v0, v2

    .line 48
    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$200(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    long-to-float v1, v4

    .line 60
    const/high16 v4, 0x3f800000    # 1.0f

    .line 61
    .line 62
    mul-float v1, v1, v4

    .line 63
    .line 64
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$300(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    long-to-float v4, v4

    .line 69
    div-float/2addr v1, v4

    .line 70
    const/high16 v4, 0x42c80000    # 100.0f

    .line 71
    .line 72
    mul-float v1, v1, v4

    .line 73
    .line 74
    float-to-int v1, v1

    .line 75
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 76
    .line 77
    .line 78
    :cond_1
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$700(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const v1, 0x7f130599

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    :cond_2
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$800(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$300(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J

    .line 107
    .line 108
    .line 109
    move-result-wide v0

    .line 110
    cmp-long v4, v0, v2

    .line 111
    .line 112
    if-lez v4, :cond_3

    .line 113
    .line 114
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$900(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    new-instance v1, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$200(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J

    .line 124
    .line 125
    .line 126
    move-result-wide v2

    .line 127
    invoke-static {v2, v3}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->sizeToString(J)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v2, " / "

    .line 135
    .line 136
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$300(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J

    .line 140
    .line 141
    .line 142
    move-result-wide v2

    .line 143
    invoke-static {v2, v3}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->sizeToString(J)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$900(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$200(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J

    .line 163
    .line 164
    .line 165
    move-result-wide v1

    .line 166
    invoke-static {v1, v2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->sizeToString(J)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 171
    .line 172
    .line 173
    :goto_0
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->RUNNING:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 178
    .line 179
    const/4 v2, 0x0

    .line 180
    const/16 v3, 0x8

    .line 181
    .line 182
    if-ne v0, v1, :cond_4

    .line 183
    .line 184
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 196
    .line 197
    .line 198
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$900(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 203
    .line 204
    .line 205
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    const v2, 0x7f0804a8

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 217
    .line 218
    .line 219
    goto/16 :goto_3

    .line 220
    .line 221
    :cond_4
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->PAUSED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 226
    .line 227
    const v4, 0x7f0804a6

    .line 228
    .line 229
    .line 230
    if-eq v0, v1, :cond_8

    .line 231
    .line 232
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->QUEUED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 237
    .line 238
    if-ne v0, v1, :cond_5

    .line 239
    .line 240
    goto/16 :goto_2

    .line 241
    .line 242
    :cond_5
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->FAILED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 247
    .line 248
    if-ne v0, v1, :cond_7

    .line 249
    .line 250
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_6

    .line 263
    .line 264
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    goto :goto_1

    .line 273
    :cond_6
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    :goto_1
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 278
    .line 279
    .line 280
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 285
    .line 286
    .line 287
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 292
    .line 293
    .line 294
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$900(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 299
    .line 300
    .line 301
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-virtual {v0, v1, v4}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 310
    .line 311
    .line 312
    goto :goto_3

    .line 313
    :cond_7
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 326
    .line 327
    .line 328
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 333
    .line 334
    .line 335
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 340
    .line 341
    .line 342
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$900(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 347
    .line 348
    .line 349
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-virtual {v0, v1, v4}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 358
    .line 359
    .line 360
    goto :goto_3

    .line 361
    :cond_8
    :goto_2
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    const v1, 0x7f130796

    .line 366
    .line 367
    .line 368
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 369
    .line 370
    .line 371
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 376
    .line 377
    .line 378
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 383
    .line 384
    .line 385
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$900(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 390
    .line 391
    .line 392
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-virtual {v0, v1, v4}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 401
    .line 402
    .line 403
    :goto_3
    new-instance v0, Lcom/auraudio/music/dingfang/p;

    .line 404
    .line 405
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/dingfang/p;-><init>(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 406
    .line 407
    .line 408
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$500(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/view/View;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 413
    .line 414
    .line 415
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 420
    .line 421
    .line 422
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1200(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    const v2, 0x7f0804a7

    .line 431
    .line 432
    .line 433
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 434
    .line 435
    .line 436
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->access$1200(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    new-instance v0, Lcom/auraudio/music/dingfang/q;

    .line 441
    .line 442
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/dingfang/q;-><init>(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 446
    .line 447
    .line 448
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const p2, 0x7f0d0124

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;

    .line 18
    .line 19
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;-><init>(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    return-object p2
.end method

.method public pauseAllTask()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->pauseTask(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public removeDataSource(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->dataSources:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setOnTasksChangedListener(Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;

    .line 2
    .line 3
    return-void
.end method

.method public updateData(ILcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V
    .locals 3

    .line 1
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 6
    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->COMPLETED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getPosition(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getPosition(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 40
    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemRemoved(I)V

    .line 49
    .line 50
    .line 51
    :goto_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance v0, LH4/D;

    .line 56
    .line 57
    sget-object v1, LH4/D;->n:Ljava/lang/String;

    .line 58
    .line 59
    const/16 v2, 0x1d

    .line 60
    .line 61
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;

    .line 68
    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    invoke-interface {p1, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;->onTaskStatusChanged(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public updateDownloadFailed(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->FAILED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 17
    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$002(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 19
    .line 20
    .line 21
    if-eqz p2, :cond_3

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->isServerError()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->getServerErrorMessage()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->getDownloadErrorMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    if-eqz p2, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const v0, 0x7f130210

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    :goto_0
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$102(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    :cond_3
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getPosition(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 60
    .line 61
    .line 62
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->onTasksChangedListener:Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;

    .line 63
    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    invoke-interface {p2, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;->onTaskStatusChanged(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    return-void
.end method

.method public updateProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->downloadTaskInfos:Ljava/util/Map;

    .line 2
    .line 3
    iget v1, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->downloadId:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-wide v1, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->currentBytes:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$202(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;J)J

    .line 21
    .line 22
    .line 23
    iget-wide v1, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->totalBytes:J

    .line 24
    .line 25
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->access$302(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;J)J

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->lastProgressAtes:Ljava/util/Map;

    .line 29
    .line 30
    iget v2, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->downloadId:I

    .line 31
    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Long;

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v4

    .line 52
    sub-long/2addr v2, v4

    .line 53
    const-wide/16 v4, 0x7d0

    .line 54
    .line 55
    cmp-long v1, v2, v4

    .line 56
    .line 57
    if-gez v1, :cond_1

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->lastProgressAtes:Ljava/util/Map;

    .line 61
    .line 62
    iget p1, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->downloadId:I

    .line 63
    .line 64
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 69
    .line 70
    .line 71
    move-result-wide v2

    .line 72
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getPosition(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    const/4 v0, -0x1

    .line 84
    if-eq v0, p1, :cond_2

    .line 85
    .line 86
    new-instance v0, Lcom/auraudio/music/dingfang/o;

    .line 87
    .line 88
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/dingfang/o;-><init>(Lcom/auraudio/music/dingfang/DownloadingAdapter3;I)V

    .line 89
    .line 90
    .line 91
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    return-void
.end method
