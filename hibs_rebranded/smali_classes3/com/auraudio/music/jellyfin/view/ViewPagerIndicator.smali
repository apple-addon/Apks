.class public Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;
    }
.end annotation


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Landroid/content/Context;

.field public c:Landroid/graphics/Path;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:F

.field public i:I

.field public j:I

.field public k:I

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/TextView;",
            ">;"
        }
    .end annotation
.end field

.field public m:I

.field public n:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;

.field public o:Landroidx/viewpager/widget/ViewPager;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x3e2aaaab

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->h:F

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    iput v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->i:I

    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->l:Ljava/util/List;

    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->b:Landroid/content/Context;

    .line 20
    .line 21
    new-instance v1, Landroid/graphics/Paint;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->a:Landroid/graphics/Paint;

    .line 28
    .line 29
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->a:Landroid/graphics/Paint;

    .line 35
    .line 36
    const/high16 v2, -0x1000000

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eq v1, v0, :cond_0

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/4 v1, 0x4

    .line 60
    if-ne v0, v1, :cond_1

    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->a:Landroid/graphics/Paint;

    .line 63
    .line 64
    const/4 v1, -0x1

    .line 65
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 66
    .line 67
    .line 68
    :cond_1
    sget-object v0, Lcom/auraudio/music/R$styleable;->ViewPagerIndicator:[I

    .line 69
    .line 70
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const/4 p2, 0x0

    .line 75
    iget v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->i:I

    .line 76
    .line 77
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    iput p2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 82
    .line 83
    if-gtz p2, :cond_2

    .line 84
    .line 85
    iget p2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->i:I

    .line 86
    .line 87
    iput p2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 88
    .line 89
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->g(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->getCursorColor()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->m:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->m:I

    .line 2
    .line 3
    return p1
.end method

.method private getCursorColor()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, 0x7f060417

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    if-ne v2, v0, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "green"

    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    return v1

    .line 33
    :cond_1
    const-string v2, "custom"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    return v0

    .line 50
    :cond_2
    const-string v2, "miku"

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    return v1

    .line 59
    :cond_3
    const v0, 0x7f06002f

    .line 60
    .line 61
    .line 62
    return v0
.end method


# virtual methods
.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->k:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 11
    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->f:I

    .line 14
    .line 15
    iget v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->g:I

    .line 16
    .line 17
    add-int/2addr v0, v1

    .line 18
    int-to-float v0, v0

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    int-to-float v1, v1

    .line 24
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->c:Landroid/graphics/Path;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->a:Landroid/graphics/Paint;

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public f()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->d:I

    .line 2
    .line 3
    div-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    int-to-double v1, v1

    .line 6
    const-wide v3, 0x3fc999999999999aL    # 0.2

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    mul-double v1, v1, v3

    .line 12
    .line 13
    double-to-int v1, v1

    .line 14
    iput v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->e:I

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    div-int/lit8 v0, v0, 0x2

    .line 22
    .line 23
    int-to-double v0, v0

    .line 24
    const-wide v2, 0x3fb999999999999aL    # 0.1

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    mul-double v0, v0, v2

    .line 30
    .line 31
    double-to-int v0, v0

    .line 32
    iput v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->e:I

    .line 33
    .line 34
    :cond_0
    new-instance v0, Landroid/graphics/Path;

    .line 35
    .line 36
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->c:Landroid/graphics/Path;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-virtual {v0, v1, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->c:Landroid/graphics/Path;

    .line 46
    .line 47
    iget v2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->d:I

    .line 48
    .line 49
    int-to-float v2, v2

    .line 50
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->c:Landroid/graphics/Path;

    .line 54
    .line 55
    iget v2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->d:I

    .line 56
    .line 57
    int-to-float v2, v2

    .line 58
    iget v3, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->e:I

    .line 59
    .line 60
    neg-int v3, v3

    .line 61
    int-to-float v3, v3

    .line 62
    invoke-virtual {v0, v2, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->c:Landroid/graphics/Path;

    .line 66
    .line 67
    iget v2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->e:I

    .line 68
    .line 69
    neg-int v2, v2

    .line 70
    int-to-float v2, v2

    .line 71
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->c:Landroid/graphics/Path;

    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final synthetic g(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->o:Landroidx/viewpager/widget/ViewPager;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, p1, v1}, Landroidx/viewpager/widget/ViewPager;->O(IZ)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public getScreenWidth()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->b:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "window"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/WindowManager;

    .line 10
    .line 11
    new-instance v1, Landroid/util/DisplayMetrics;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 21
    .line 22
    .line 23
    iget v0, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 24
    .line 25
    return v0
.end method

.method public h(IF)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->k:I

    .line 6
    .line 7
    div-int/2addr v0, v1

    .line 8
    int-to-float v2, v0

    .line 9
    mul-float v2, v2, p2

    .line 10
    .line 11
    mul-int v3, v0, p1

    .line 12
    .line 13
    int-to-float v4, v3

    .line 14
    add-float/2addr v4, v2

    .line 15
    float-to-int v4, v4

    .line 16
    iput v4, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->g:I

    .line 17
    .line 18
    const/4 v4, 0x2

    .line 19
    const/4 v5, 0x1

    .line 20
    if-ne v1, v4, :cond_0

    .line 21
    .line 22
    iget v4, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 23
    .line 24
    if-ne v4, v5, :cond_0

    .line 25
    .line 26
    mul-int/lit8 v4, v0, 0x2

    .line 27
    .line 28
    mul-int v4, v4, p1

    .line 29
    .line 30
    int-to-float v4, v4

    .line 31
    add-float/2addr v4, v2

    .line 32
    float-to-int v4, v4

    .line 33
    iput v4, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->g:I

    .line 34
    .line 35
    :cond_0
    iget v4, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 36
    .line 37
    add-int/lit8 v6, v4, -0x2

    .line 38
    .line 39
    if-le p1, v6, :cond_2

    .line 40
    .line 41
    if-ge v4, v1, :cond_2

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    cmpl-float p2, p2, v1

    .line 45
    .line 46
    if-lez p2, :cond_2

    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    if-eq v4, v5, :cond_1

    .line 50
    .line 51
    sub-int/2addr v4, v5

    .line 52
    sub-int/2addr p1, v4

    .line 53
    mul-int p1, p1, v0

    .line 54
    .line 55
    float-to-int v0, v2

    .line 56
    add-int/2addr p1, v0

    .line 57
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->scrollTo(II)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    float-to-int p1, v2

    .line 62
    add-int/2addr v3, p1

    .line 63
    invoke-virtual {p0, v3, p2}, Landroid/view/View;->scrollTo(II)V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public i(Landroidx/viewpager/widget/ViewPager;I)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->o:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;-><init>(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->o:Landroidx/viewpager/widget/ViewPager;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->getScreenWidth()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget p2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 9
    .line 10
    div-int/2addr p1, p2

    .line 11
    int-to-float p1, p1

    .line 12
    iget p2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->h:F

    .line 13
    .line 14
    mul-float p1, p1, p2

    .line 15
    .line 16
    float-to-int p1, p1

    .line 17
    iput p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->d:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->getScreenWidth()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iget p2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 24
    .line 25
    div-int/2addr p1, p2

    .line 26
    div-int/lit8 p1, p1, 0x2

    .line 27
    .line 28
    iget p2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->d:I

    .line 29
    .line 30
    div-int/lit8 p2, p2, 0x2

    .line 31
    .line 32
    sub-int/2addr p1, p2

    .line 33
    iput p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->f:I

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->f()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public setOnPageChangedListener(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->n:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;

    .line 2
    .line 3
    return-void
.end method

.method public setTextView(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->k:I

    .line 6
    .line 7
    iget v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 8
    .line 9
    if-le v1, v0, :cond_0

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->getScreenWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 18
    .line 19
    div-int/2addr v0, v1

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 25
    .line 26
    iget v2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->k:I

    .line 27
    .line 28
    iget v3, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->i:I

    .line 29
    .line 30
    if-ge v2, v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->getScreenWidth()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    mul-int v0, v0, v2

    .line 44
    .line 45
    iput v0, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 46
    .line 47
    :goto_0
    const/4 v0, 0x0

    .line 48
    const/4 v1, 0x0

    .line 49
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-ge v1, v2, :cond_5

    .line 54
    .line 55
    new-instance v2, Landroid/widget/TextView;

    .line 56
    .line 57
    iget-object v3, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->b:Landroid/content/Context;

    .line 58
    .line 59
    invoke-direct {v2, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 63
    .line 64
    const/4 v4, -0x1

    .line 65
    invoke-direct {v3, v0, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 66
    .line 67
    .line 68
    iget v4, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->k:I

    .line 69
    .line 70
    const/4 v5, 0x2

    .line 71
    const/4 v6, 0x1

    .line 72
    if-ne v4, v5, :cond_2

    .line 73
    .line 74
    const/4 v4, 0x1

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/4 v4, 0x0

    .line 77
    :goto_2
    iget v5, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->j:I

    .line 78
    .line 79
    if-ne v5, v6, :cond_3

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_3
    const/4 v6, 0x0

    .line 83
    :goto_3
    and-int/2addr v4, v6

    .line 84
    if-eqz v4, :cond_4

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->getScreenWidth()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    const/high16 v4, 0x3f800000    # 1.0f

    .line 94
    .line 95
    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 96
    .line 97
    :goto_4
    const/16 v4, 0x1e

    .line 98
    .line 99
    invoke-virtual {v2, v0, v0, v0, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Ljava/lang/CharSequence;

    .line 110
    .line 111
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    const/16 v3, 0x11

    .line 115
    .line 116
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 117
    .line 118
    .line 119
    const/high16 v3, 0x41900000    # 18.0f

    .line 120
    .line 121
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 122
    .line 123
    .line 124
    const v3, -0x777778

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 131
    .line 132
    .line 133
    iget-object v3, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->l:Ljava/util/List;

    .line 134
    .line 135
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    new-instance v3, LB5/a;

    .line 139
    .line 140
    invoke-direct {v3, p0}, LB5/a;-><init>(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 144
    .line 145
    .line 146
    add-int/lit8 v1, v1, 0x1

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_5
    return-void
.end method
