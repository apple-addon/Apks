.class Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->startDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Ljava/lang/String;)V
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
        "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

.field final synthetic val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

.field final synthetic val$key:Ljava/lang/String;

.field final synthetic val$subscriber:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$key:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$subscriber:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$key:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$key:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x20

    if-ne v0, v1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getSavePath()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->writeLargeCache(Lokhttp3/ResponseBody;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$key:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$key:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getSavePath()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$subscriber:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    invoke-virtual {v1, v2, p1, v0, v3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->encryptFile(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    new-instance v1, Ljava/io/File;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getSavePath()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->writeCache(Lokhttp3/ResponseBody;Ljava/io/File;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    return-object p1

    .line 9
    :goto_1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/HttpTimeException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/HttpTimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;->apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    move-result-object p1

    return-object p1
.end method
