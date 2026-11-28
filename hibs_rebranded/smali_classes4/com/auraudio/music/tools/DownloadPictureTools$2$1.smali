.class Lcom/auraudio/music/tools/DownloadPictureTools$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/DownloadPictureTools$2;->run()V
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
.field final synthetic this$1:Lcom/auraudio/music/tools/DownloadPictureTools$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/DownloadPictureTools$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$2;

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
    iget-object p1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$2;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/tools/DownloadPictureTools;->access$300(Lcom/auraudio/music/tools/DownloadPictureTools;)Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureLisenner;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureLisenner;->onFailued()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 0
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
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$2;

    .line 12
    .line 13
    iget-object p2, p2, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 14
    .line 15
    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/DownloadPictureTools;->access$202(Lcom/auraudio/music/tools/DownloadPictureTools;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$2;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/tools/DownloadPictureTools;->access$300(Lcom/auraudio/music/tools/DownloadPictureTools;)Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureLisenner;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object p2, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$2;

    .line 31
    .line 32
    iget-object p2, p2, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 33
    .line 34
    invoke-static {p2}, Lcom/auraudio/music/tools/DownloadPictureTools;->access$200(Lcom/auraudio/music/tools/DownloadPictureTools;)Landroid/graphics/Bitmap;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-interface {p1, p2}, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureLisenner;->onSuccess(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;->this$1:Lcom/auraudio/music/tools/DownloadPictureTools$2;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/auraudio/music/tools/DownloadPictureTools;->access$300(Lcom/auraudio/music/tools/DownloadPictureTools;)Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureLisenner;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1}, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureLisenner;->onFailued()V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method
