.class public Lcom/auraudio/music/ui/widgets/ArcView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Landroid/graphics/Paint;

.field public c:Landroid/graphics/RectF;

.field public d:D

.field public final e:I

.field public final f:I

.field public g:I

.field public final h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:Ljava/lang/String;

.field public n:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 16
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/ArcView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 15
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/widgets/ArcView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->d:D

    const/4 v0, 0x3

    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->e:I

    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->f:I

    const/16 v0, -0x5a

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->g:I

    const/16 v0, 0x168

    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->h:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0603d7

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->i:I

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0603d8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->j:I

    .line 9
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->i:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->k:I

    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/ArcView;->getColor()I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->l:I

    .line 11
    const-string v0, ""

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->m:Ljava/lang/String;

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/ArcView;->n:Landroid/content/Context;

    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/ui/widgets/ArcView;->e(Landroid/util/AttributeSet;I)V

    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/ArcView;->d()V

    return-void
.end method

.method private getColor()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    return v0

    .line 28
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->j:I

    .line 29
    .line 30
    return v0
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/ArcView;->c:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->g:I

    .line 4
    .line 5
    int-to-float v2, v0

    .line 6
    const/4 v4, 0x0

    .line 7
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/ArcView;->a:Landroid/graphics/Paint;

    .line 8
    .line 9
    const/high16 v3, 0x43b40000    # 360.0f

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final b(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/ArcView;->c:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->g:I

    .line 4
    .line 5
    int-to-float v2, v0

    .line 6
    iget-wide v3, p0, Lcom/auraudio/music/ui/widgets/ArcView;->d:D

    .line 7
    .line 8
    double-to-float v3, v3

    .line 9
    const/4 v4, 0x0

    .line 10
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/ArcView;->b:Landroid/graphics/Paint;

    .line 11
    .line 12
    move-object v0, p1

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c(Landroid/content/Context;)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const p1, 0x7f0603d8

    .line 8
    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "green"

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const p1, 0x7f0600d4

    .line 24
    .line 25
    .line 26
    return p1

    .line 27
    :cond_1
    const-string v0, "miku"

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const p1, 0x7f060035

    .line 36
    .line 37
    .line 38
    return p1

    .line 39
    :cond_2
    const-string v0, "custom"

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    return p1

    .line 56
    :cond_3
    const p1, 0x7f060393

    .line 57
    .line 58
    .line 59
    return p1
.end method

.method public d()V
    .locals 5

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->b:Landroid/graphics/Paint;

    .line 7
    .line 8
    const/high16 v1, 0x40400000    # 3.0f

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->b:Landroid/graphics/Paint;

    .line 14
    .line 15
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ArcView;->l:I

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->b:Landroid/graphics/Paint;

    .line 21
    .line 22
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->b:Landroid/graphics/Paint;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/graphics/Paint;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->a:Landroid/graphics/Paint;

    .line 39
    .line 40
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ArcView;->k:I

    .line 41
    .line 42
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->a:Landroid/graphics/Paint;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->a:Landroid/graphics/Paint;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->a:Landroid/graphics/Paint;

    .line 56
    .line 57
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Landroid/graphics/RectF;

    .line 61
    .line 62
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->c:Landroid/graphics/RectF;

    .line 66
    .line 67
    return-void
.end method

.method public final e(Landroid/util/AttributeSet;I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/R$styleable;->ArcView:[I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, p1, v1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ArcView;->k:I

    .line 28
    .line 29
    :cond_0
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ArcView;->l:I

    .line 36
    .line 37
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/ArcView;->n:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->n:Landroid/content/Context;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f060417

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->k:I

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->n:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/ArcView;->n:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/ArcView;->c(Landroid/content/Context;)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->l:I

    .line 75
    .line 76
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/ArcView;->m:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public f(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/ArcView;->c(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getColor(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ArcView;->l:I

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->b:Landroid/graphics/Paint;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->c:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x3

    .line 8
    .line 9
    int-to-float v1, v1

    .line 10
    iput v1, v0, Landroid/graphics/RectF;->bottom:F

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->c:Landroid/graphics/RectF;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    add-int/lit8 v1, v1, -0x3

    .line 19
    .line 20
    int-to-float v1, v1

    .line 21
    iput v1, v0, Landroid/graphics/RectF;->right:F

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->c:Landroid/graphics/RectF;

    .line 24
    .line 25
    const/high16 v1, 0x40400000    # 3.0f

    .line 26
    .line 27
    iput v1, v0, Landroid/graphics/RectF;->left:F

    .line 28
    .line 29
    iput v1, v0, Landroid/graphics/RectF;->top:F

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/ArcView;->a(Landroid/graphics/Canvas;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/ArcView;->b(Landroid/graphics/Canvas;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public setProgress(Ljava/lang/Double;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x400ccccccccccccdL    # 3.6

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    mul-double v0, v0, v2

    .line 11
    .line 12
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ArcView;->d:D

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
