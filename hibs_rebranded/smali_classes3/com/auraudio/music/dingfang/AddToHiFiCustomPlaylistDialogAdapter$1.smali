.class Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter$1;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;->initPlaylistCover(Landroid/widget/ImageView;Ljava/lang/String;)V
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
.field final synthetic this$0:Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;

.field final synthetic val$imageview:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter$1;->this$0:Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter$1;->val$imageview:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 1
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
    iget-object p2, p0, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter$1;->val$imageview:Landroid/widget/ImageView;

    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p2

    const-string v0, "newCreate"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    iget-object p2, p0, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter$1;->val$imageview:Landroid/widget/ImageView;

    const v0, 0x7f0803d0

    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter$1;->val$imageview:Landroid/widget/ImageView;

    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter$1;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
