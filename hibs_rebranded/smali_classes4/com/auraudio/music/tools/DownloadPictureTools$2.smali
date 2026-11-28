.class Lcom/auraudio/music/tools/DownloadPictureTools$2;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/DownloadPictureTools;->toDownLoadPicture()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/DownloadPictureTools;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/DownloadPictureTools;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/DownloadPictureTools;->access$000(Lcom/auraudio/music/tools/DownloadPictureTools;)Lretrofit2/Retrofit;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureService;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureService;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/tools/DownloadPictureTools$2;->this$0:Lcom/auraudio/music/tools/DownloadPictureTools;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/tools/DownloadPictureTools;->access$100(Lcom/auraudio/music/tools/DownloadPictureTools;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureService;->DownLoadOrCodePicture(Ljava/lang/String;)Lretrofit2/Call;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/DownloadPictureTools$2$1;-><init>(Lcom/auraudio/music/tools/DownloadPictureTools$2;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 31
    .line 32
    .line 33
    invoke-super {p0}, Ljava/lang/Thread;->run()V

    .line 34
    .line 35
    .line 36
    return-void
.end method
