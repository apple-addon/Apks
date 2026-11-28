.class Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$3;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->initGlideRequestBuilder()V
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
.field final synthetic this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$3;->this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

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
    invoke-super {p0, p1, p2}, Lcom/bumptech/glide/request/target/b;->onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$3;->this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->access$000(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;Landroid/graphics/Bitmap;)V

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

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$3;->this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    invoke-static {p2, p1}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->access$000(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$3;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
