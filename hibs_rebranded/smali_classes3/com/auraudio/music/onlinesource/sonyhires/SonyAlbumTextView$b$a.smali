.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;
.super Landroid/view/animation/Animation;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;->a:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 4
    .line 5
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;->a:I

    .line 8
    .line 9
    int-to-float v0, v0

    .line 10
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;->b:I

    .line 11
    .line 12
    int-to-float v1, v1

    .line 13
    mul-float v1, v1, p1

    .line 14
    .line 15
    add-float/2addr v0, v1

    .line 16
    float-to-int p1, v0

    .line 17
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setHeight(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
