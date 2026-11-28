.class Lcom/auraudio/music/tools/SystemScreenTool$2;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/SystemScreenTool;->initGlideRequestBuilder()V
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
.field final synthetic this$0:Lcom/auraudio/music/tools/SystemScreenTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/SystemScreenTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$2;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadCleared(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/request/target/b;->onLoadCleared(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/bumptech/glide/request/target/b;->onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$2;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/SystemScreenTool;->sendDatasToRemoteClient(Landroid/graphics/Bitmap;)V

    .line 8
    .line 9
    .line 10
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

    .line 1
    if-eqz p1, :cond_0

    .line 2
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/tools/SystemScreenTool$2;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    invoke-static {p1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-static {p2, p1}, Lcom/auraudio/music/tools/SystemScreenTool;->access$002(Lcom/auraudio/music/tools/SystemScreenTool;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 3
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$2;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/SystemScreenTool;->access$002(Lcom/auraudio/music/tools/SystemScreenTool;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 4
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 5
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 6
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$2;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    invoke-static {p1}, Lcom/auraudio/music/tools/SystemScreenTool;->access$000(Lcom/auraudio/music/tools/SystemScreenTool;)Landroid/graphics/Bitmap;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/SystemScreenTool;->sendDatasToRemoteClient(Landroid/graphics/Bitmap;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 7
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/tools/SystemScreenTool$2;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
