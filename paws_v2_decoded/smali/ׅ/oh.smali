.class public final Lׅ/oh;
.super Lׅ/lh;
.source "_"


# instance fields
.field public final B:Z

.field public final А:Lׅ/ua2;

.field public final В:Z


# direct methods
.method public constructor <init>(Landroid/view/View;Lׅ/ua2;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/oh;->А:Lׅ/ua2;

    .line 5
    .line 6
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v0, 0x17

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-lt p2, v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    and-int/lit16 p2, p2, 0x2000

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p2, 0x0

    .line 25
    :goto_0
    iput-boolean p2, p0, Lׅ/oh;->B:Z

    .line 26
    .line 27
    invoke-static {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->y:Lׅ/sp0;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 36
    .line 37
    iget-object v0, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 41
    .line 42
    invoke-static {p1}, Lׅ/a72;->B(Landroid/view/View;)Landroid/content/res/ColorStateList;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_1
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-static {p1}, Lׅ/pm;->A(I)D

    .line 57
    .line 58
    .line 59
    move-result-wide p1

    .line 60
    cmpl-double v0, p1, v3

    .line 61
    .line 62
    if-lez v0, :cond_2

    .line 63
    .line 64
    const/4 v1, 0x1

    .line 65
    :cond_2
    iput-boolean v1, p0, Lׅ/oh;->В:Z

    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    instance-of v0, v0, Landroid/graphics/drawable/ColorDrawable;

    .line 73
    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Landroid/graphics/drawable/ColorDrawable;

    .line 81
    .line 82
    invoke-virtual {p1}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    invoke-static {p1}, Lׅ/pm;->A(I)D

    .line 89
    .line 90
    .line 91
    move-result-wide p1

    .line 92
    cmpl-double v0, p1, v3

    .line 93
    .line 94
    if-lez v0, :cond_4

    .line 95
    .line 96
    const/4 v1, 0x1

    .line 97
    :cond_4
    iput-boolean v1, p0, Lׅ/oh;->В:Z

    .line 98
    .line 99
    return-void

    .line 100
    :cond_5
    iput-boolean p2, p0, Lׅ/oh;->В:Z

    .line 101
    .line 102
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/oh;->А(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final А(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lׅ/oh;->А:Lׅ/ua2;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/ua2;->A()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/16 v3, 0x17

    .line 12
    .line 13
    if-ge v0, v2, :cond_2

    .line 14
    .line 15
    sget v0, Lׅ/ph;->C:I

    .line 16
    .line 17
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    if-lt v0, v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-boolean v2, p0, Lׅ/oh;->В:Z

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    or-int/lit16 v0, v0, 0x2000

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    and-int/lit16 v0, v0, -0x2001

    .line 33
    .line 34
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {v1}, Lׅ/ua2;->A()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    sub-int/2addr v1, v2

    .line 50
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    sget v0, Lׅ/ph;->C:I

    .line 69
    .line 70
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 71
    .line 72
    if-lt v0, v3, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iget-boolean v1, p0, Lׅ/oh;->B:Z

    .line 79
    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    or-int/lit16 v0, v0, 0x2000

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    and-int/lit16 v0, v0, -0x2001

    .line 86
    .line 87
    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    const/4 v3, 0x0

    .line 103
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 104
    .line 105
    .line 106
    :cond_5
    return-void
.end method

.method public final В(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/oh;->А(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
