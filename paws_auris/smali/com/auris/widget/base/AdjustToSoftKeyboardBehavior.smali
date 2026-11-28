.class public Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/kg;
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public final A:Landroid/view/ViewGroup;

.field public B:I

.field public final X:Z

.field public x:I

.field public final y:Lׅ/q0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/q0;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->y:Lׅ/q0;

    .line 11
    .line 12
    sget-object v0, Lׅ/wa1;->х:[I

    .line 13
    .line 14
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p2, 0x1

    .line 19
    const/4 p3, 0x0

    .line 20
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iput-boolean p2, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->X:Z

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 27
    .line 28
    .line 29
    move-object p1, p5

    .line 30
    check-cast p1, Landroid/view/ViewGroup;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->A:Landroid/view/ViewGroup;

    .line 33
    .line 34
    invoke-virtual {p5, p0}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 35
    .line 36
    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    invoke-virtual {p5, p3}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    const/16 v4, 0x1e

    .line 10
    .line 11
    if-ge v1, v4, :cond_0

    .line 12
    .line 13
    and-int/lit16 v0, v0, 0x200

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-boolean v5, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->X:Z

    .line 21
    .line 22
    iget-object v6, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->A:Landroid/view/ViewGroup;

    .line 23
    .line 24
    if-eqz v5, :cond_8

    .line 25
    .line 26
    if-lt v1, v4, :cond_1

    .line 27
    .line 28
    const/16 v4, 0x8

    .line 29
    .line 30
    invoke-virtual {p2, v4}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-static {v4}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 52
    .line 53
    const/high16 v5, 0x43160000    # 150.0f

    .line 54
    .line 55
    mul-float p1, p1, v5

    .line 56
    .line 57
    const/high16 v5, 0x3f000000    # 0.5f

    .line 58
    .line 59
    add-float/2addr p1, v5

    .line 60
    float-to-int p1, p1

    .line 61
    if-lt v4, p1, :cond_2

    .line 62
    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    iget p1, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->x:I

    .line 66
    .line 67
    sub-int/2addr v4, p1

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    iput v4, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->x:I

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    if-nez v0, :cond_3

    .line 73
    .line 74
    const/4 v4, 0x0

    .line 75
    :cond_3
    :goto_2
    instance-of p1, v6, Lׅ/gb2;

    .line 76
    .line 77
    if-eqz p1, :cond_6

    .line 78
    .line 79
    if-eqz v2, :cond_5

    .line 80
    .line 81
    const/16 p1, 0x1d

    .line 82
    .line 83
    if-lt v1, p1, :cond_4

    .line 84
    .line 85
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    iget v0, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->x:I

    .line 90
    .line 91
    sub-int/2addr p1, v0

    .line 92
    invoke-virtual {p2, v3, v3, v3, p1}, Landroid/view/WindowInsets;->inset(IIII)Landroid/view/WindowInsets;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    iget v2, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->x:I

    .line 110
    .line 111
    invoke-virtual {p2, p1, v0, v1, v2}, Landroid/view/WindowInsets;->replaceSystemWindowInsets(IIII)Landroid/view/WindowInsets;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    goto :goto_3

    .line 116
    :cond_5
    move-object p1, p2

    .line 117
    :goto_3
    move-object v0, v6

    .line 118
    check-cast v0, Lׅ/gb2;

    .line 119
    .line 120
    invoke-interface {v0, p1}, Lׅ/gb2;->U(Landroid/view/WindowInsets;)V

    .line 121
    .line 122
    .line 123
    :cond_6
    iget p1, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->B:I

    .line 124
    .line 125
    if-eq v4, p1, :cond_7

    .line 126
    .line 127
    iput v4, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->B:I

    .line 128
    .line 129
    iget-object p1, p0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->y:Lׅ/q0;

    .line 130
    .line 131
    invoke-virtual {v6, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 132
    .line 133
    .line 134
    const-wide/16 v0, 0x32

    .line 135
    .line 136
    invoke-virtual {v6, p1, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 137
    .line 138
    .line 139
    :cond_7
    invoke-virtual {p2}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    return-object p1

    .line 144
    :cond_8
    instance-of p1, v6, Lׅ/gb2;

    .line 145
    .line 146
    if-eqz p1, :cond_9

    .line 147
    .line 148
    check-cast v6, Lׅ/gb2;

    .line 149
    .line 150
    invoke-interface {v6, p2}, Lׅ/gb2;->U(Landroid/view/WindowInsets;)V

    .line 151
    .line 152
    .line 153
    :cond_9
    return-object p2
.end method
