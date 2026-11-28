.class Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$1;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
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
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

.field final synthetic val$holder2:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$1;->val$holder2:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onLoadStarted(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/request/target/b;->onLoadStarted(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$1;->val$holder2:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;

    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$1;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
