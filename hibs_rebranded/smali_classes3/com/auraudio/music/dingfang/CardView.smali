.class public Lcom/auraudio/music/dingfang/CardView;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# instance fields
.field private context:Landroid/content/Context;

.field private data:Ljava/lang/Object;

.field private dimView:Landroid/view/View;

.field private imageView:Landroid/widget/ImageView;

.field private view:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/dingfang/CardView;->context:Landroid/content/Context;

    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/CardView;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/dingfang/CardView;->context:Landroid/content/Context;

    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/CardView;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/dingfang/CardView;->context:Landroid/content/Context;

    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/CardView;->init()V

    return-void
.end method

.method private init()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->context:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f0d010c

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->view:Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0a03d9

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/ImageView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->imageView:Landroid/widget/ImageView;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->view:Landroid/view/View;

    .line 25
    .line 26
    const v1, 0x7f0a09dd

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->dimView:Landroid/view/View;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->imageView:Landroid/widget/ImageView;

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->dimView:Landroid/view/View;

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->view:Landroid/view/View;

    .line 51
    .line 52
    const/4 v1, -0x1

    .line 53
    invoke-virtual {p0, v0, v1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 54
    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public getCustomData()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->data:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImageView()Landroid/widget/ImageView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->imageView:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCustomData(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/CardView;->data:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setDim(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->dimView:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImage(I)V
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CardView;->imageView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method public setImage(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/dingfang/CardView;->imageView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1, v1}, LS7/e;->r(Ljava/lang/String;Landroid/widget/ImageView;)V

    return-void
.end method

.method public setImage(Ljava/lang/String;LS7/c;)V
    .locals 2

    .line 2
    invoke-static {}, LS7/e;->y()LS7/e;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/dingfang/CardView;->imageView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1, v1, p2}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    return-void
.end method
