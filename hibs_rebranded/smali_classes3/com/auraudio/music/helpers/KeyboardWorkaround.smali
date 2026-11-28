.class public Lcom/auraudio/music/helpers/KeyboardWorkaround;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private activity:Landroid/app/Activity;

.field private contentHeight:I

.field private frameLayoutParams:Landroid/widget/FrameLayout$LayoutParams;

.field private isfirst:Z

.field private mChildOfContent:Landroid/view/View;

.field private statusBarHeight:I

.field private usableHeightPrevious:I


# direct methods
.method private constructor <init>(Landroid/app/Activity;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->isfirst:Z

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "dimen"

    .line 12
    .line 13
    const-string v2, "android"

    .line 14
    .line 15
    const-string v3, "status_bar_height"

    .line 16
    .line 17
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->statusBarHeight:I

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->activity:Landroid/app/Activity;

    .line 32
    .line 33
    const v0, 0x1020002

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroid/widget/FrameLayout;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->mChildOfContent:Landroid/view/View;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v0, Lcom/auraudio/music/helpers/g;

    .line 54
    .line 55
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/g;-><init>(Lcom/auraudio/music/helpers/KeyboardWorkaround;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->mChildOfContent:Landroid/view/View;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 68
    .line 69
    iput-object p1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->frameLayoutParams:Landroid/widget/FrameLayout$LayoutParams;

    .line 70
    .line 71
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/helpers/KeyboardWorkaround;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/KeyboardWorkaround;->lambda$new$0()V

    return-void
.end method

.method public static assistActivity(Landroid/app/Activity;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/KeyboardWorkaround;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/KeyboardWorkaround;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private computeUsableHeight()I
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->mChildOfContent:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 12
    .line 13
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 14
    .line 15
    sub-int/2addr v1, v0

    .line 16
    return v1
.end method

.method private synthetic lambda$new$0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->isfirst:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->mChildOfContent:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->contentHeight:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->isfirst:Z

    .line 15
    .line 16
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/helpers/KeyboardWorkaround;->possiblyResizeChildOfContent()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private possiblyResizeChildOfContent()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/KeyboardWorkaround;->computeUsableHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->usableHeightPrevious:I

    .line 6
    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->mChildOfContent:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sub-int v2, v1, v0

    .line 20
    .line 21
    div-int/lit8 v3, v1, 0x4

    .line 22
    .line 23
    if-le v2, v3, :cond_0

    .line 24
    .line 25
    iget-object v3, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->frameLayoutParams:Landroid/widget/FrameLayout$LayoutParams;

    .line 26
    .line 27
    sub-int/2addr v1, v2

    .line 28
    iget v2, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->statusBarHeight:I

    .line 29
    .line 30
    add-int/2addr v1, v2

    .line 31
    iput v1, v3, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->frameLayoutParams:Landroid/widget/FrameLayout$LayoutParams;

    .line 35
    .line 36
    iget v2, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->contentHeight:I

    .line 37
    .line 38
    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 39
    .line 40
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->mChildOfContent:Landroid/view/View;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 43
    .line 44
    .line 45
    iput v0, p0, Lcom/auraudio/music/helpers/KeyboardWorkaround;->usableHeightPrevious:I

    .line 46
    .line 47
    :cond_1
    return-void
.end method
