.class Lcom/auraudio/music/tools/DownloadPictureTools$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/DownloadPictureTools$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lretrofit2/Callback<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/DownloadPictureTools$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/DownloadPictureTools$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$1$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$1$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$1;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/tools/DownloadPictureTools$1;->val$messagelisenner:Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureMessageLisenner;

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureMessageLisenner;->onFailued()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;",
            "Lretrofit2/Response<",
            "Lokhttp3/ResponseBody;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lokhttp3/ResponseBody;

    .line 6
    .line 7
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->bytes()[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p2, p1}, Ljava/lang/String;-><init>([B)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/google/gson/Gson;

    .line 17
    .line 18
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 19
    .line 20
    .line 21
    const-class v0, Lcom/auraudio/music/tools/OrCodePictureCallback;

    .line 22
    .line 23
    invoke-virtual {p1, p2, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/tools/OrCodePictureCallback;

    .line 28
    .line 29
    iget-object p2, p0, Lcom/auraudio/music/tools/DownloadPictureTools$1$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$1;

    .line 30
    .line 31
    iget-object p2, p2, Lcom/auraudio/music/tools/DownloadPictureTools$1;->val$messagelisenner:Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureMessageLisenner;

    .line 32
    .line 33
    invoke-interface {p2, p1}, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureMessageLisenner;->onSuccess(Lcom/auraudio/music/tools/OrCodePictureCallback;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception p1

    .line 38
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method
