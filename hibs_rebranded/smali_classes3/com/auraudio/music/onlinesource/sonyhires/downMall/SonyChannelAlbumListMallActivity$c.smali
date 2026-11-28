.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;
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

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;->a:Landroid/widget/ImageView;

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
    .locals 2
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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Landroid/content/Context;

    move-result-object p2

    const/high16 v0, 0x41500000    # 13.0f

    invoke-static {p2, v0}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    move-result p2

    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    mul-int v0, v0, p2

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    div-int/2addr v0, v1

    .line 4
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v0, p2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 5
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Landroid/content/Context;

    move-result-object p2

    const/high16 v0, 0x40a00000    # 5.0f

    invoke-static {p2, v0}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    move-result p2

    const/4 v0, 0x0

    invoke-virtual {v1, v0, v0, p2, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 6
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;->a:Landroid/widget/ImageView;

    invoke-virtual {p2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;->a:Landroid/widget/ImageView;

    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$c;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
