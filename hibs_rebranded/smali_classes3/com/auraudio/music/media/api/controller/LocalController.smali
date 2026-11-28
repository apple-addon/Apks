.class public Lcom/auraudio/music/media/api/controller/LocalController;
.super Lcom/auraudio/music/media/api/controller/BaseController;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/media/api/annation/Controller;
    value = "/local"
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

.method public static synthetic a(Lcom/auraudio/music/media/api/controller/LocalController;JLA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/controller/LocalController;->lambda$albumCover$4(JLA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/LocalController;->lambda$songCover$2(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/media/api/controller/LocalController;Ljava/lang/String;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/LocalController;->lambda$albumArtistCover$6(Ljava/lang/String;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/media/api/controller/LocalController;->lambda$songCover$0(LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/media/api/controller/LocalController;Ljava/lang/String;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/LocalController;->lambda$artistCover$5(Ljava/lang/String;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LA7/e;Ljava/io/ByteArrayOutputStream;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/controller/LocalController;->lambda$songCover$1(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/media/api/controller/LocalController;JLA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/controller/LocalController;->lambda$songCover$3(JLA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$albumArtistCover$6(Ljava/lang/String;LA7/e;)V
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
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lcom/auraudio/music/media/api/controller/LocalController$3;

    .line 12
    .line 13
    invoke-direct {v2, p0, p2, v0}, Lcom/auraudio/music/media/api/controller/LocalController$3;-><init>(Lcom/auraudio/music/media/api/controller/LocalController;LA7/e;Ljava/util/concurrent/CountDownLatch;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/media/api/service/MediaService;->loadAlbumArtistCover(Ljava/lang/String;Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V

    .line 17
    .line 18
    .line 19
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 20
    .line 21
    const-wide/16 v1, 0x2710

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method private synthetic lambda$albumCover$4(JLA7/e;)V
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
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lcom/auraudio/music/media/api/controller/LocalController$1;

    .line 12
    .line 13
    invoke-direct {v2, p0, p3, v0}, Lcom/auraudio/music/media/api/controller/LocalController$1;-><init>(Lcom/auraudio/music/media/api/controller/LocalController;LA7/e;Ljava/util/concurrent/CountDownLatch;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1, p2, v2}, Lcom/auraudio/music/media/api/service/MediaService;->loadAlbumCover(JLcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V

    .line 17
    .line 18
    .line 19
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 20
    .line 21
    const-wide/16 p2, 0x2710

    .line 22
    .line 23
    invoke-virtual {v0, p2, p3, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method private synthetic lambda$artistCover$5(Ljava/lang/String;LA7/e;)V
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
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lcom/auraudio/music/media/api/controller/LocalController$2;

    .line 12
    .line 13
    invoke-direct {v2, p0, p2, v0}, Lcom/auraudio/music/media/api/controller/LocalController$2;-><init>(Lcom/auraudio/music/media/api/controller/LocalController;LA7/e;Ljava/util/concurrent/CountDownLatch;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/media/api/service/MediaService;->loadArtistCover(Ljava/lang/String;Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V

    .line 17
    .line 18
    .line 19
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 20
    .line 21
    const-wide/16 v1, 0x2710

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method private static synthetic lambda$songCover$0(LA7/e;)V
    .locals 1

    .line 1
    const/16 v0, 0x194

    .line 2
    .line 3
    invoke-interface {p0, v0}, LA7/e;->code(I)LA7/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, ""

    .line 8
    .line 9
    invoke-interface {p0, v0}, LA7/e;->send(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static synthetic lambda$songCover$1(LA7/e;Ljava/io/ByteArrayOutputStream;)V
    .locals 4

    .line 1
    invoke-interface {p0}, LA7/e;->getHeaders()Lv7/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Content-Type"

    .line 6
    .line 7
    const-string v2, "image/jpeg"

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 10
    .line 11
    .line 12
    invoke-interface {p0}, LA7/e;->getHeaders()Lv7/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "Content-Disposition"

    .line 17
    .line 18
    const-string v3, "attachment; filename=cover.jpg"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v3}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p0, v2, p1}, LA7/e;->send(Ljava/lang/String;[B)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private static synthetic lambda$songCover$2(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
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
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p0, p1}, LA7/e;->send(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method private synthetic lambda$songCover$3(JLA7/e;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getAudioCover(J)Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    :try_start_1
    new-instance p2, Lcom/auraudio/music/media/api/controller/g;

    .line 12
    .line 13
    invoke-direct {p2, p3}, Lcom/auraudio/music/media/api/controller/g;-><init>(LA7/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    :try_start_2
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception p1

    .line 26
    goto :goto_4

    .line 27
    :cond_0
    :goto_0
    return-void

    .line 28
    :catchall_0
    move-exception p2

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    :try_start_3
    new-instance p2, Ljava/io/ByteArrayOutputStream;

    .line 31
    .line 32
    invoke-direct {p2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 33
    .line 34
    .line 35
    const/16 v0, 0x2000

    .line 36
    .line 37
    new-array v0, v0, [B

    .line 38
    .line 39
    :goto_1
    invoke-virtual {p1, v0}, Ljava/io/InputStream;->read([B)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const/4 v2, -0x1

    .line 44
    if-eq v2, v1, :cond_2

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-virtual {p2, v0, v2, v1}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance v0, Lcom/auraudio/music/media/api/controller/h;

    .line 52
    .line 53
    invoke-direct {v0, p3, p2}, Lcom/auraudio/music/media/api/controller/h;-><init>(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    .line 61
    .line 62
    :try_start_4
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_5

    .line 66
    :goto_2
    if-eqz p1, :cond_3

    .line 67
    .line 68
    :try_start_5
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_3

    .line 72
    :catchall_1
    move-exception p1

    .line 73
    :try_start_6
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_3
    throw p2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 77
    :goto_4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v0, "Error sending cover image: "

    .line 83
    .line 84
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    const v0, 0x7f08007a

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    new-instance v0, Lcom/auraudio/music/media/api/controller/i;

    .line 120
    .line 121
    invoke-direct {v0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/i;-><init>(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v0}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 125
    .line 126
    .line 127
    :goto_5
    return-void
.end method


# virtual methods
.method public addToNext(Ljava/lang/String;LA7/e;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "uri"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/add-to-next"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x100b
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/media/api/service/MediaService;->addToNext(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, ""

    .line 10
    .line 11
    invoke-virtual {p0, p2, v0, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public addToQueue(Ljava/lang/String;LA7/e;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "uri"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/add-to-queue"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x100c
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/media/api/service/MediaService;->addToQueue(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, ""

    .line 10
    .line 11
    invoke-virtual {p0, p2, v0, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public albumArtistCover(LA7/e;Ljava/lang/String;)V
    .locals 2
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            name = "name"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/albumartist/cover"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0xf
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/media/api/controller/j;

    .line 14
    .line 15
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/media/api/controller/j;-><init>(Lcom/auraudio/music/media/api/controller/LocalController;Ljava/lang/String;LA7/e;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public albumArtistDetail(IILA7/e;Ljava/lang/String;)V
    .locals 1
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "name"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/albumartist/detail"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1008
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p4, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getAlbumArtistSongList(Ljava/lang/String;II)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, ""

    .line 10
    .line 11
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public albumArtistList(IILA7/e;)V
    .locals 1
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/albumartist/list"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1004
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getAlbumArtists(II)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, ""

    .line 10
    .line 11
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public albumCover(LA7/e;J)V
    .locals 2
    .param p2    # J
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            name = "id"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/album/cover"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0xd
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/media/api/controller/f;

    .line 14
    .line 15
    invoke-direct {v1, p0, p2, p3, p1}, Lcom/auraudio/music/media/api/controller/f;-><init>(Lcom/auraudio/music/media/api/controller/LocalController;JLA7/e;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public albumDetail(IILA7/e;Ljava/lang/Long;)V
    .locals 3
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .param p4    # Ljava/lang/Long;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "0"
            name = "id"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/album/detail"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1006
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-virtual {v0, v1, v2, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getAlbumSongList(JII)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, ""

    .line 14
    .line 15
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public albumList(IILA7/e;)V
    .locals 1
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/album/list"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1002
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getAlbums(II)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, ""

    .line 10
    .line 11
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public artistCover(LA7/e;Ljava/lang/String;)V
    .locals 2
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            name = "name"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/artist/cover"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0xe
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/media/api/controller/l;

    .line 14
    .line 15
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/media/api/controller/l;-><init>(Lcom/auraudio/music/media/api/controller/LocalController;Ljava/lang/String;LA7/e;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public artistDetail(IILA7/e;Ljava/lang/String;)V
    .locals 1
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "name"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/artist/detail"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1007
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p4, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getArtistSongList(Ljava/lang/String;II)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, ""

    .line 10
    .line 11
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public artistList(IILA7/e;)V
    .locals 1
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/artist/list"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1003
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getArtists(II)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, ""

    .line 10
    .line 11
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public genreDetail(LA7/e;Ljava/lang/String;)V
    .locals 3
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "name"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/genre/detail"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1009
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/16 v2, 0x64

    .line 7
    .line 8
    invoke-virtual {v0, p2, v1, v2}, Lcom/auraudio/music/media/api/service/MediaService;->getGenreSongList(Ljava/lang/String;II)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const-string v0, ""

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public genreList(IILA7/e;)V
    .locals 1
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/genre/list"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1005
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getGenres(II)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, ""

    .line 10
    .line 11
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public scan(LA7/e;I)V
    .locals 1
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "0"
            name = "type"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/scan"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x100d
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getInstance()Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanFull()V

    .line 6
    .line 7
    .line 8
    const-string p2, ""

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public songCover(LA7/e;J)V
    .locals 2
    .param p2    # J
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            name = "id"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/song/cover"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x100e
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/media/api/controller/k;

    .line 14
    .line 15
    invoke-direct {v1, p0, p2, p3, p1}, Lcom/auraudio/music/media/api/controller/k;-><init>(Lcom/auraudio/music/media/api/controller/LocalController;JLA7/e;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public songInfo(Ljava/lang/String;LA7/e;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "uri"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/song/info"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x100a
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/media/api/service/MediaService;->getSongInfo(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, ""

    .line 10
    .line 11
    invoke-virtual {p0, p2, v0, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public songList(IILA7/e;)V
    .locals 2
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "page"
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "pageSize"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/song/list"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1001
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "page = "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, ", pageSize = "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/media/api/service/MediaService;->getSongs(II)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string p2, ""

    .line 38
    .line 39
    invoke-virtual {p0, p3, p2, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
