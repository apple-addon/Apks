.class public Lcom/auraudio/music/media/api/controller/PlayerController;
.super Lcom/auraudio/music/media/api/controller/BaseController;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/media/api/annation/Controller;
    value = "/player"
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

.method public static synthetic a(Lcom/auraudio/music/media/api/controller/PlayerController;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/controller/PlayerController;->lambda$currentCover$2(LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/PlayerController;->lambda$currentCover$1(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LA7/e;Ljava/io/ByteArrayOutputStream;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/controller/PlayerController;->lambda$currentCover$0(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$currentCover$0(LA7/e;Ljava/io/ByteArrayOutputStream;)V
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

.method private static synthetic lambda$currentCover$1(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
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

.method private synthetic lambda$currentCover$2(LA7/e;)V
    .locals 5

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/service/MediaService;->getCurrentCover()Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    :try_start_1
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 12
    .line 13
    .line 14
    const/16 v2, 0x2000

    .line 15
    .line 16
    new-array v2, v2, [B

    .line 17
    .line 18
    :goto_0
    invoke-virtual {v0, v2}, Ljava/io/InputStream;->read([B)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v4, -0x1

    .line 23
    if-eq v4, v3, :cond_0

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-virtual {v1, v2, v4, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 33
    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/media/api/controller/y;

    .line 36
    .line 37
    invoke-direct {v2, p1, v1}, Lcom/auraudio/music/media/api/controller/y;-><init>(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v2}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    :try_start_2
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_4

    .line 47
    :catch_0
    move-exception v0

    .line 48
    goto :goto_3

    .line 49
    :goto_1
    if-eqz v0, :cond_1

    .line 50
    .line 51
    :try_start_3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :catchall_1
    move-exception v0

    .line 56
    :try_start_4
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_2
    throw v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 60
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v2, "Error sending cover image: "

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const v2, 0x7f08007a

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    new-instance v2, Lcom/auraudio/music/media/api/controller/z;

    .line 103
    .line 104
    invoke-direct {v2, p1, v1, v0}, Lcom/auraudio/music/media/api/controller/z;-><init>(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v2}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 108
    .line 109
    .line 110
    :goto_4
    return-void
.end method


# virtual methods
.method public current(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/current"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x200b
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/PlayerService;->getInstance()Lcom/auraudio/music/media/api/service/PlayerService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/service/PlayerService;->current()Ljava/lang/Object;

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

.method public currentCover(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/cover"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x200c
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    const-string v1, "playingAudio is null"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->assertIsTrue(ZLA7/e;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/auraudio/music/media/api/controller/A;

    .line 32
    .line 33
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/media/api/controller/A;-><init>(Lcom/auraudio/music/media/api/controller/PlayerController;LA7/e;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public next(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/next"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2005
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playNext()Z

    .line 6
    .line 7
    .line 8
    const-string v0, "ok"

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public pause(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/pause"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2002
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playOrPause(Z)Z

    .line 7
    .line 8
    .line 9
    const-string v0, "ok"

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public play(LA7/e;JLjava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V
    .locals 8
    .param p2    # J
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "0"
            name = "id"
            required = false
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "uri"
            required = false
        .end annotation
    .end param
    .param p5    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "0"
            name = "start"
        .end annotation
    .end param
    .param p6    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "-1"
            name = "end"
        .end annotation
    .end param
    .param p7    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "0"
            name = "index"
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "extra"
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "playExtra"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/play"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2001
    .end annotation

    .line 1
    move-wide v0, p2

    .line 2
    const-wide/16 v2, 0x0

    .line 3
    .line 4
    cmp-long v4, v0, v2

    .line 5
    .line 6
    if-eqz v4, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/media/api/service/PlayerService;->getInstance()Lcom/auraudio/music/media/api/service/PlayerService;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, p2, p3}, Lcom/auraudio/music/media/api/service/PlayerService;->playById(J)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/media/api/service/PlayerService;->getInstance()Lcom/auraudio/music/media/api/service/PlayerService;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-object v2, p4

    .line 22
    move v3, p5

    .line 23
    move v4, p6

    .line 24
    move v5, p7

    .line 25
    move-object/from16 v6, p8

    .line 26
    .line 27
    move-object/from16 v7, p9

    .line 28
    .line 29
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/media/api/service/PlayerService;->play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, "ok"

    .line 38
    .line 39
    move-object v2, p0

    .line 40
    move-object v3, p1

    .line 41
    invoke-virtual {p0, p1, v1, v0}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public prev(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/prev"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2004
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playPrevious()Z

    .line 6
    .line 7
    .line 8
    const-string v0, "ok"

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public queue(IILA7/e;)V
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
        value = "/queue"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x200a
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/PlayerService;->getInstance()Lcom/auraudio/music/media/api/service/PlayerService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/media/api/service/PlayerService;->getQueue(II)Ljava/lang/Object;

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

.method public seek(LA7/e;J)V
    .locals 1
    .param p2    # J
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "0"
            name = "to"
            required = false
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/seek"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2006
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->seek(J)Z

    .line 6
    .line 7
    .line 8
    const-string p2, "ok"

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public state(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/state"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2008
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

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

.method public stop(LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/stop"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2003
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->stop()V

    .line 6
    .line 7
    .line 8
    const-string v0, "ok"

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public toggleMode(LA7/e;J)V
    .locals 0
    .param p2    # J
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "0"
            name = "to"
            required = false
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/mode"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2007
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->nextPlayMode()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const-string p3, "ok"

    .line 17
    .line 18
    invoke-virtual {p0, p1, p3, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public volume(ILA7/e;)V
    .locals 2
    .param p1    # I
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "1"
            name = "delta"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;,
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/volume"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2009
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getCurMusicVolume(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    add-int/2addr v0, p1

    .line 14
    invoke-static {v1, v0}, Lcom/hiby/music/smartlink/tools/AudioTools;->setCurMusicVolume(Landroid/content/Context;I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, ""

    .line 23
    .line 24
    invoke-virtual {p0, p2, v0, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
