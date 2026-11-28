.class public Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;
.super Landroid/widget/FrameLayout;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/drawable/Animatable;


# static fields
.field public static final g:J = 0x1f4L

.field public static final h:J = 0x10L


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Z

.field public c:J

.field public d:F

.field public final e:Landroid/view/animation/Interpolator;

.field public final f:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    const/high16 p1, 0x3f800000    # 1.0f

    .line 3
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->d:F

    .line 4
    new-instance p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;-><init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->e:Landroid/view/animation/Interpolator;

    .line 5
    new-instance p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;-><init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->f:Ljava/lang/Runnable;

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->e()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    const/high16 p1, 0x3f800000    # 1.0f

    .line 9
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->d:F

    .line 10
    new-instance p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;-><init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->e:Landroid/view/animation/Interpolator;

    .line 11
    new-instance p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;-><init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->f:Ljava/lang/Runnable;

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->e()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 13
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    const/high16 p1, 0x3f800000    # 1.0f

    .line 15
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->d:F

    .line 16
    new-instance p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;-><init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->e:Landroid/view/animation/Interpolator;

    .line 17
    new-instance p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;-><init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->f:Ljava/lang/Runnable;

    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->e()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->d:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)Landroid/view/animation/Interpolator;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->e:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->f:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x5

    .line 9
    invoke-static {v0, v1}, LI6/b;->a(Landroid/content/res/Resources;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/graphics/Paint;->getColor()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sget v2, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->pb:I

    .line 20
    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 29
    .line 30
    iget v2, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->d:F

    .line 31
    .line 32
    const/high16 v3, 0x437f0000    # 255.0f

    .line 33
    .line 34
    mul-float v2, v2, v3

    .line 35
    .line 36
    float-to-int v2, v2

    .line 37
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Landroid/graphics/Rect;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    sub-int/2addr v2, v0

    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    sub-int/2addr v3, v0

    .line 52
    invoke-direct {v1, v0, v0, v2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 56
    .line 57
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x2

    .line 19
    invoke-static {v1, v2}, LI6/b;->a(Landroid/content/res/Resources;I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    int-to-float v1, v1

    .line 24
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const v2, 0x7f0600dc

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a:Landroid/graphics/Paint;

    .line 44
    .line 45
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/16 v1, 0xa

    .line 55
    .line 56
    invoke-static {v0, v1}, LI6/b;->a(Landroid/content/res/Resources;I)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p0, v0, v0, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public isRunning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public setOutlineAlpha(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->d:F

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    .line 8
    .line 9
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->c:J

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->f:Ljava/lang/Runnable;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b:Z

    .line 8
    .line 9
    return-void
.end method
