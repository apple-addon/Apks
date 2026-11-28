.class Lcom/auraudio/music/media/api/controller/LocalController$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/controller/LocalController;->albumArtistCover(LA7/e;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/api/controller/LocalController;

.field final synthetic val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

.field final synthetic val$response:LA7/e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/controller/LocalController;LA7/e;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->this$0:Lcom/auraudio/music/media/api/controller/LocalController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$response:LA7/e;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/LocalController$3;->lambda$onSuccess$2(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LA7/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/controller/LocalController$3;->lambda$onRedirect$3(LA7/e;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/media/api/controller/LocalController$3;->lambda$onSuccess$0(LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LA7/e;Ljava/io/ByteArrayOutputStream;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/controller/LocalController$3;->lambda$onSuccess$1(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$onRedirect$3(LA7/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, LA7/e;->redirect(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$onSuccess$0(LA7/e;)V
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

.method private static synthetic lambda$onSuccess$1(LA7/e;Ljava/io/ByteArrayOutputStream;)V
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

.method private static synthetic lambda$onSuccess$2(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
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


# virtual methods
.method public onRedirect(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->this$0:Lcom/auraudio/music/media/api/controller/LocalController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$response:LA7/e;

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/media/api/controller/x;

    .line 6
    .line 7
    invoke-direct {v2, v1, p1}, Lcom/auraudio/music/media/api/controller/x;-><init>(LA7/e;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v2}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onSuccess(Ljava/io/InputStream;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->this$0:Lcom/auraudio/music/media/api/controller/LocalController;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$response:LA7/e;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/media/api/controller/u;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/auraudio/music/media/api/controller/u;-><init>(LA7/e;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 21
    .line 22
    .line 23
    const/16 v1, 0x2000

    .line 24
    .line 25
    new-array v1, v1, [B

    .line 26
    .line 27
    :goto_0
    invoke-virtual {p1, v1}, Ljava/io/InputStream;->read([B)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/4 v3, -0x1

    .line 32
    if-eq v3, v2, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-virtual {v0, v1, v3, v2}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->this$0:Lcom/auraudio/music/media/api/controller/LocalController;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$response:LA7/e;

    .line 42
    .line 43
    new-instance v2, Lcom/auraudio/music/media/api/controller/v;

    .line 44
    .line 45
    invoke-direct {v2, v1, v0}, Lcom/auraudio/music/media/api/controller/v;-><init>(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v2}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v1, "Error sending cover image: "

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const v1, 0x7f08007a

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->this$0:Lcom/auraudio/music/media/api/controller/LocalController;

    .line 98
    .line 99
    iget-object v2, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$response:LA7/e;

    .line 100
    .line 101
    new-instance v3, Lcom/auraudio/music/media/api/controller/w;

    .line 102
    .line 103
    invoke-direct {v3, v2, v0, p1}, Lcom/auraudio/music/media/api/controller/w;-><init>(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v3}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 107
    .line 108
    .line 109
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/media/api/controller/LocalController$3;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 112
    .line 113
    .line 114
    return-void
.end method
