.class public Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/b$g;->f(Landroid/content/Context;Ljava/lang/Object;Landroid/widget/ImageView;)V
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
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/b$g;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->a:Landroid/widget/ImageView;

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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->b(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I

    move-result p2

    if-nez p2, :cond_0

    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d:Lcom/auraudio/music/onlinesource/sonyhires/b;

    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->O1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Lcom/youth/banner/Banner;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-static {p2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->c(Lcom/auraudio/music/onlinesource/sonyhires/b$g;I)I

    .line 4
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->b(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I

    move-result p2

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    mul-int p2, p2, v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    div-int/2addr p2, v0

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I

    move-result v0

    if-le p2, v0, :cond_2

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    invoke-static {v0, p2}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->e(Lcom/auraudio/music/onlinesource/sonyhires/b$g;I)I

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d:Lcom/auraudio/music/onlinesource/sonyhires/b;

    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->O1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Lcom/youth/banner/Banner;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iput-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->a:Landroid/view/ViewGroup$LayoutParams;

    .line 8
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->a:Landroid/view/ViewGroup$LayoutParams;

    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I

    move-result p2

    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 9
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->a:Landroid/view/ViewGroup$LayoutParams;

    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->b(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I

    move-result p2

    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 10
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    iget-object p2, p2, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d:Lcom/auraudio/music/onlinesource/sonyhires/b;

    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/b;->O1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Lcom/youth/banner/Banner;

    move-result-object p2

    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->a:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 11
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->a:Landroid/widget/ImageView;

    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
