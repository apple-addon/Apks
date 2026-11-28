.class public Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;
    }
.end annotation


# static fields
.field private static INSTANCE:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager; = null

.field public static final UPDATE_MSG_PROGRESS:I = 0x1

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mContext:Landroid/content/Context;

.field private mName2Component:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Component;",
            ">;"
        }
    .end annotation
.end field

.field private mNeedUpdateComponent:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Component;",
            ">;"
        }
    .end annotation
.end field

.field private mReady:Z

.field private mUpdateInfoHandler:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mName2Component:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mNeedUpdateComponent:Ljava/util/List;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mReady:Z

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 24
    .line 25
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->setComponentManager(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->registerComponent(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V

    .line 33
    .line 34
    .line 35
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 36
    .line 37
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->setComponentManager(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->registerComponent(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mUpdateInfoHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->INSTANCE:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :goto_0
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->INSTANCE:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    :try_start_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->logger:Lorg/apache/log4j/Logger;

    .line 13
    .line 14
    const-string v2, "Warning! Waiting ComponentManager init..."

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    move-exception v1

    .line 28
    :try_start_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    monitor-exit v0

    .line 33
    goto :goto_2

    .line 34
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    throw v1

    .line 36
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->INSTANCE:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 37
    .line 38
    return-object v0
.end method

.method public static init(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->INSTANCE:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->INSTANCE:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->INSTANCE:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 18
    .line 19
    const-class p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit v0

    .line 28
    goto :goto_2

    .line 29
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p0

    .line 31
    :cond_1
    :goto_2
    return-void
.end method

.method public static staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->findComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static staticRegisterComponent(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->registerComponent(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public findComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mName2Component:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 16
    .line 17
    return-object p1
.end method

.method public getComponentVersion(Ljava/lang/String;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "ComponentManager"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public isReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mReady:Z

    .line 2
    .line 3
    return v0
.end method

.method public needUpdate()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mNeedUpdateComponent:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    return v0
.end method

.method public registerComponent(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->logger:Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    const-string v0, "registerComponent comp can\'t be null"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentInit(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->logger:Lorg/apache/log4j/Logger;

    .line 27
    .line 28
    const-string v0, "registerComponent comp name can\'t be null"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->checkUpdate()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mReady:Z

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;

    .line 45
    .line 46
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->update(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mNeedUpdateComponent:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->isAvailable()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mName2Component:Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    :cond_4
    return-void
.end method

.method public setUpdateInfoHandler(Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mUpdateInfoHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mName2Component:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->startComponent()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public update()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mReady:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mNeedUpdateComponent:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->setUpdateCount(I)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mNeedUpdateComponent:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->update(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->isAvailable()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mName2Component:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_0

    .line 57
    .line 58
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mName2Component:Ljava/util/HashMap;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mName2Component:Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mNeedUpdateComponent:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 81
    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->mReady:Z

    .line 85
    .line 86
    :cond_3
    return-void
.end method
