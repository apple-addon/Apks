.class Lcom/auraudio/music/media/api/controller/UserController$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/controller/UserController;->currentAvatar(LA7/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/api/controller/UserController;

.field final synthetic val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

.field final synthetic val$response:LA7/e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/controller/UserController;LA7/e;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->this$0:Lcom/auraudio/music/media/api/controller/UserController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->val$response:LA7/e;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(LA7/e;Ljava/io/ByteArrayOutputStream;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/controller/UserController$1;->lambda$onSuccess$0(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/UserController$1;->lambda$onSuccess$1(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$onSuccess$0(LA7/e;Ljava/io/ByteArrayOutputStream;)V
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

.method private static synthetic lambda$onSuccess$1(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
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
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
    .locals 4

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->getPath()Ljava/lang/String;

    move-result-object v0

    .line 3
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "tag-n debug 5-23 updateUserCover onSuccess path: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    :try_start_0
    new-instance p1, Ljava/io/FileInputStream;

    invoke-direct {p1, v0}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v1, 0x2000

    .line 6
    new-array v1, v1, [B

    .line 7
    :goto_0
    invoke-virtual {p1, v1}, Ljava/io/InputStream;->read([B)I

    move-result v2

    const/4 v3, -0x1

    if-eq v3, v2, :cond_0

    const/4 v3, 0x0

    .line 8
    invoke-virtual {v0, v1, v3, v2}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    .line 9
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->this$0:Lcom/auraudio/music/media/api/controller/UserController;

    iget-object v2, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->val$response:LA7/e;

    new-instance v3, Lcom/auraudio/music/media/api/controller/D;

    invoke-direct {v3, v2, v0}, Lcom/auraudio/music/media/api/controller/D;-><init>(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    invoke-virtual {v1, v3}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 10
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    :try_start_2
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_3

    .line 12
    :goto_1
    :try_start_3
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    :try_start_4
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 13
    :goto_3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Error sending cover image: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 14
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f080304

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->this$0:Lcom/auraudio/music/media/api/controller/UserController;

    iget-object v2, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->val$response:LA7/e;

    new-instance v3, Lcom/auraudio/music/media/api/controller/E;

    invoke-direct {v3, v2, v0, p1}, Lcom/auraudio/music/media/api/controller/E;-><init>(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    invoke-virtual {v1, v3}, Lcom/auraudio/music/media/api/controller/BaseController;->onDefaultPost(Ljava/lang/Runnable;)V

    .line 17
    :goto_4
    iget-object p1, p0, Lcom/auraudio/music/media/api/controller/UserController$1;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/controller/UserController$1;->onSuccess(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V

    return-void
.end method
