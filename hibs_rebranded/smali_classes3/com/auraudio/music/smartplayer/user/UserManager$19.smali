.class Lcom/auraudio/music/smartplayer/user/UserManager$19;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->getUserCover(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lokhttp3/ResponseBody;",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

.field final synthetic val$emailName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$19;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$19;->val$emailName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Lokhttp3/ResponseBody;)Ljava/io/File;
    .locals 6
    .param p1    # Lokhttp3/ResponseBody;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    cmp-long v5, v0, v2

    if-eqz v5, :cond_0

    .line 3
    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$19;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$800(Lcom/auraudio/music/smartplayer/user/UserManager;)Landroid/content/Context;

    move-result-object v2

    sget-object v3, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    invoke-virtual {v2, v3}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/user/UserManager$19;->val$emailName:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    new-instance v1, Ljava/io/File;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/user/UserManager$19;->val$emailName:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "_usericon.jpg"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    move-result-object p1

    .line 6
    invoke-static {p1, v1}, Lorg/apache/commons/io/FileUtils;->copyInputStreamToFile(Ljava/io/InputStream;Ljava/io/File;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$19;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1702(Lcom/auraudio/music/smartplayer/user/UserManager;Z)Z

    return-object v1

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$19;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1702(Lcom/auraudio/music/smartplayer/user/UserManager;Z)Z

    .line 9
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/GetUserCoverException;

    const-string v0, "failed because of content-length is 0"

    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/exception/GetUserCoverException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$19;->apply(Lokhttp3/ResponseBody;)Ljava/io/File;

    move-result-object p1

    return-object p1
.end method
