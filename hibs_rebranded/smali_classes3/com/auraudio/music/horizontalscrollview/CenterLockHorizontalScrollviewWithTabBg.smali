.class public Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;
.super Landroid/widget/HorizontalScrollView;
.source "SourceFile"


# static fields
.field public static final i:I = 0x118

.field public static final j:F = 0.4f


# instance fields
.field public a:Landroid/content/Context;

.field public b:I

.field public c:Z

.field public d:Landroid/widget/LinearLayout;

.field public e:F

.field public f:F

.field public g:F

.field public h:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    iput p2, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->b:I

    .line 6
    .line 7
    iput-boolean p2, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->c:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->e:F

    .line 11
    .line 12
    const v1, 0x3f666666    # 0.9f

    .line 13
    .line 14
    .line 15
    iput v1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->f:F

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->g:F

    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;-><init>(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->h:Landroid/os/Handler;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->a:Landroid/content/Context;

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    invoke-virtual {p0, p1}, Landroid/widget/HorizontalScrollView;->setSmoothScrollingEnabled(Z)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->g:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->g:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)Landroid/widget/LinearLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->f:F

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final f(Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iget v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->e:F

    .line 17
    .line 18
    sub-float/2addr v0, p1

    .line 19
    float-to-int v0, v0

    .line 20
    iput p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->e:F

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->g()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/16 v1, 0x118

    .line 35
    .line 36
    if-ge p1, v1, :cond_2

    .line 37
    .line 38
    const/16 v1, -0x118

    .line 39
    .line 40
    if-le p1, v1, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 43
    .line 44
    int-to-float v0, v0

    .line 45
    const v1, 0x3ecccccd    # 0.4f

    .line 46
    .line 47
    .line 48
    mul-float v0, v0, v1

    .line 49
    .line 50
    float-to-int v0, v0

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->scrollBy(II)V

    .line 53
    .line 54
    .line 55
    iput-boolean v1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->c:Z

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    iput-boolean v1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->c:Z

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->j()V

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_0
    return-void
.end method

.method public final g()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    if-ne v1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 24
    return v0
.end method

.method public h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->scrollTo(II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public i(ILandroid/view/View;)V
    .locals 3

    .line 1
    const/4 p2, 0x0

    .line 2
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    invoke-virtual {v0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    iget v2, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->b:I

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const v2, 0x7f06040c

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->a:Landroid/content/Context;

    .line 31
    .line 32
    check-cast v1, Landroid/app/Activity;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    div-int/lit8 v1, v1, 0x2

    .line 54
    .line 55
    sub-int/2addr v2, v1

    .line 56
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    div-int/lit8 v0, v0, 0x2

    .line 61
    .line 62
    add-int/2addr v2, v0

    .line 63
    invoke-virtual {p0, v2, p2}, Landroid/widget/HorizontalScrollView;->smoothScrollTo(II)V

    .line 64
    .line 65
    .line 66
    iput p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->b:I

    .line 67
    .line 68
    return-void
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->h:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onFinishInflate()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/LinearLayout;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 15
    .line 16
    :cond_0
    invoke-super {p0}, Landroid/widget/HorizontalScrollView;->onFinishInflate()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->e:F

    .line 12
    .line 13
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->f(Landroid/view/MotionEvent;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public setCenter(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    float-to-int p1, p1

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/high16 v1, 0x43200000    # 160.0f

    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    sub-int/2addr p1, v0

    .line 17
    const/4 v0, 0x0

    .line 18
    if-gez p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    :cond_0
    invoke-virtual {p0, p1, v0}, Landroid/widget/HorizontalScrollView;->smoothScrollTo(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public setSelectedItemView(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "itemView:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
