.class public Lcom/auraudio/music/media/api/controller/UserController;
.super Lcom/auraudio/music/media/api/controller/BaseController;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/media/api/annation/Controller;
    value = "/user"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/controller/BaseController;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/media/api/controller/UserController;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/controller/UserController;->lambda$currentAvatar$1(LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LA7/e;Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/controller/UserController;->lambda$currentAvatar$0(LA7/e;Ljava/io/InputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$currentAvatar$0(LA7/e;Ljava/io/InputStream;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/io/InputStream;->available()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    invoke-interface {p0, p1, v0, v1}, LA7/e;->sendStream(Ljava/io/InputStream;J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p0, p1}, LA7/e;->send(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method private synthetic lambda$currentAvatar$1(LA7/e;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/auraudio/music/media/api/controller/UserController$1;

    .line 16
    .line 17
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/media/api/controller/UserController$1;-><init>(Lcom/auraudio/music/media/api/controller/UserController;LA7/e;Ljava/util/concurrent/CountDownLatch;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->userCover(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 21
    .line 22
    .line 23
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    const-wide/16 v1, 0x32

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method


# virtual methods
.method public createPlaylist(LA7/e;Ljava/lang/String;)V
    .locals 3
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            name = "name"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/playlist/create"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x6
    .end annotation

    .line 1
    const-string p2, "a"

    .line 2
    .line 3
    const-string v0, "1"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->of(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/media/api/controller/BaseController$MapPair;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string v0, "b"

    .line 10
    .line 11
    const-string v1, "2"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->of(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/media/api/controller/BaseController$MapPair;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x2

    .line 18
    new-array v1, v1, [Lcom/auraudio/music/media/api/controller/BaseController$MapPair;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    aput-object p2, v1, v2

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    aput-object v0, v1, p2

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->mapOf([Lcom/auraudio/music/media/api/controller/BaseController$MapPair;)Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v0, "ok"

    .line 31
    .line 32
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public currentAvatar(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/current/avatar"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x7
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x7f080304

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/auraudio/music/media/api/controller/B;

    .line 27
    .line 28
    invoke-direct {v1, p1, v0}, Lcom/auraudio/music/media/api/controller/B;-><init>(LA7/e;Ljava/io/InputStream;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Lcom/auraudio/music/media/api/controller/C;

    .line 48
    .line 49
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/media/api/controller/C;-><init>(Lcom/auraudio/music/media/api/controller/UserController;LA7/e;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public currentInfo(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/current/info"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x8
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/UserService;->getInstance()Lcom/auraudio/music/media/api/service/UserService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/service/UserService;->getCurrentUser()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "ok"

    .line 10
    .line 11
    invoke-virtual {p0, p1, v1, v0}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public favoritesSongs(LA7/e;II)V
    .locals 1
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/playlist/favorite"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/UserService;->getInstance()Lcom/auraudio/music/media/api/service/UserService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/media/api/service/UserService;->getFavPlaylist(II)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string p3, ""

    .line 10
    .line 11
    invoke-virtual {p0, p1, p3, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public mostPlayedSongs(LA7/e;II)V
    .locals 1
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/playlist/most"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x3
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/UserService;->getInstance()Lcom/auraudio/music/media/api/service/UserService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/media/api/service/UserService;->getMostPlayedPlaylist(II)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string p3, "ok"

    .line 10
    .line 11
    invoke-virtual {p0, p1, p3, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public playlists(LA7/e;II)V
    .locals 1
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/playlist/list"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x5
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/UserService;->getInstance()Lcom/auraudio/music/media/api/service/UserService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/media/api/service/UserService;->getPlaylists(II)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string p3, "ok"

    .line 10
    .line 11
    invoke-virtual {p0, p1, p3, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public recentlyAdded(LA7/e;II)V
    .locals 1
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/playlist/added"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x4
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/UserService;->getInstance()Lcom/auraudio/music/media/api/service/UserService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/media/api/service/UserService;->getAdded(II)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string p3, "ok"

    .line 10
    .line 11
    invoke-virtual {p0, p1, p3, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public recentlyPlayedSongs(LA7/e;II)V
    .locals 1
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/playlist/recently"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/UserService;->getInstance()Lcom/auraudio/music/media/api/service/UserService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/media/api/service/UserService;->getRecentPlaylist(II)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string p3, ""

    .line 10
    .line 11
    invoke-virtual {p0, p1, p3, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
