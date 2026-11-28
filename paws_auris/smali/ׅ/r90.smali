.class public final Lׅ/r90;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Z


# instance fields
.field public B:I

.field public А:I

.field public final В:Landroid/graphics/Rect;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lׅ/r90;->A:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/r90;->В:Landroid/graphics/Rect;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/WindowInsets;)V
    .locals 4

    .line 1
    sget-boolean v0, Lׅ/r90;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x1d

    .line 8
    .line 9
    if-lt v0, v1, :cond_1

    .line 10
    .line 11
    const/16 v1, 0x1f

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/r90;->В:Landroid/graphics/Rect;

    .line 14
    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemGestures()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget v0, p1, Landroid/graphics/Insets;->left:I

    .line 26
    .line 27
    iget v1, p1, Landroid/graphics/Insets;->top:I

    .line 28
    .line 29
    iget v3, p1, Landroid/graphics/Insets;->right:I

    .line 30
    .line 31
    iget p1, p1, Landroid/graphics/Insets;->bottom:I

    .line 32
    .line 33
    invoke-virtual {v2, v0, v1, v3, p1}, Landroid/graphics/Rect;->set(IIII)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget v0, p1, Landroid/graphics/Insets;->left:I

    .line 42
    .line 43
    iget v1, p1, Landroid/graphics/Insets;->top:I

    .line 44
    .line 45
    iget v3, p1, Landroid/graphics/Insets;->right:I

    .line 46
    .line 47
    iget p1, p1, Landroid/graphics/Insets;->bottom:I

    .line 48
    .line 49
    invoke-virtual {v2, v0, v1, v3, p1}, Landroid/graphics/Rect;->set(IIII)V

    .line 50
    .line 51
    .line 52
    :goto_0
    const/4 p1, 0x0

    .line 53
    iput p1, p0, Lׅ/r90;->А:I

    .line 54
    .line 55
    iput p1, p0, Lׅ/r90;->B:I

    .line 56
    .line 57
    :cond_1
    return-void
.end method

.method public final В(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/r90;->B:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getDisplay()Landroid/view/Display;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Landroid/util/DisplayMetrics;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    .line 17
    .line 18
    .line 19
    iget v0, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 20
    .line 21
    iput v0, p0, Lׅ/r90;->B:I

    .line 22
    .line 23
    iget v0, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 24
    .line 25
    iput v0, p0, Lׅ/r90;->А:I

    .line 26
    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 32
    .line 33
    .line 34
    sget-boolean p1, Lׅ/r90;->A:Z

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    iget v0, p0, Lׅ/r90;->B:I

    .line 56
    .line 57
    iget v1, p0, Lׅ/r90;->А:I

    .line 58
    .line 59
    iget-object v2, p0, Lׅ/r90;->В:Landroid/graphics/Rect;

    .line 60
    .line 61
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 62
    .line 63
    if-le p1, v3, :cond_2

    .line 64
    .line 65
    sub-int/2addr v0, p1

    .line 66
    iget p1, v2, Landroid/graphics/Rect;->right:I

    .line 67
    .line 68
    if-le v0, p1, :cond_2

    .line 69
    .line 70
    iget p1, v2, Landroid/graphics/Rect;->top:I

    .line 71
    .line 72
    if-le p2, p1, :cond_2

    .line 73
    .line 74
    sub-int/2addr v1, p2

    .line 75
    iget p1, v2, Landroid/graphics/Rect;->bottom:I

    .line 76
    .line 77
    if-le v1, p1, :cond_2

    .line 78
    .line 79
    :goto_0
    const/4 p1, 0x0

    .line 80
    return p1

    .line 81
    :cond_2
    const/4 p1, 0x1

    .line 82
    return p1
.end method
