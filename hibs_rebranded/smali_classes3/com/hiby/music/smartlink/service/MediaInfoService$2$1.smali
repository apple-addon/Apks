.class Lcom/hiby/music/smartlink/service/MediaInfoService$2$1;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/service/MediaInfoService$2;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/service/MediaInfoService$2;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/service/MediaInfoService$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$2$1;->this$0:Lcom/hiby/music/smartlink/service/MediaInfoService$2;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$2$1;->this$0:Lcom/hiby/music/smartlink/service/MediaInfoService$2;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/hiby/music/smartlink/service/MediaInfoService$2;->val$lisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/service/MediaInfoService;->access$000(Landroid/graphics/Bitmap;Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Li3/c<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p2, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$2$1;->this$0:Lcom/hiby/music/smartlink/service/MediaInfoService$2;

    iget-object p2, p2, Lcom/hiby/music/smartlink/service/MediaInfoService$2;->val$lisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/service/MediaInfoService;->access$000(Landroid/graphics/Bitmap;Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaInfoService$2$1;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
