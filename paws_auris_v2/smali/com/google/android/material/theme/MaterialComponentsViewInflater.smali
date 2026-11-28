.class public Lcom/google/android/material/theme/MaterialComponentsViewInflater;
.super Lׅ/m8;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/m8;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/h7;
    .locals 8

    .line 1
    new-instance v0, Lׅ/qp0;

    .line 2
    .line 3
    const v1, 0x7f0e0a70

    .line 4
    .line 5
    .line 6
    const v5, 0x7f01006a

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2, v5, v1}, Lׅ/s21;->b0(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, p1, p2}, Lׅ/h7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 p1, 0x0

    .line 21
    new-array v7, p1, [I

    .line 22
    .line 23
    const v6, 0x7f0e0a70

    .line 24
    .line 25
    .line 26
    invoke-static {v2, p2, v5, v6}, Lׅ/mr;->К(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 27
    .line 28
    .line 29
    sget-object v4, Lׅ/l91;->К:[I

    .line 30
    .line 31
    move-object v3, p2

    .line 32
    invoke-static/range {v2 .. v7}, Lׅ/mr;->K(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3, v4, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-static {p1, v2, p2}, Lׅ/ww0;->H(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setButtonTintList(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    const/4 v1, 0x1

    .line 53
    invoke-virtual {p2, v1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    iput-boolean p1, v0, Lׅ/qp0;->H:Z

    .line 58
    .line 59
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 60
    .line 61
    .line 62
    return-object v0
.end method

.method public final B(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/c6;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/material/button/B;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/google/android/material/button/B;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final А(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/d6;
    .locals 8

    .line 1
    new-instance v0, Lׅ/pp0;

    .line 2
    .line 3
    const v1, 0x7f0e0a6f

    .line 4
    .line 5
    .line 6
    const v5, 0x7f010067

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2, v5, v1}, Lׅ/s21;->b0(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, p1, p2}, Lׅ/d6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 p1, 0x0

    .line 21
    new-array v7, p1, [I

    .line 22
    .line 23
    const v6, 0x7f0e0a6f

    .line 24
    .line 25
    .line 26
    invoke-static {v2, p2, v5, v6}, Lׅ/mr;->К(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 27
    .line 28
    .line 29
    sget-object v4, Lׅ/l91;->у:[I

    .line 30
    .line 31
    move-object v3, p2

    .line 32
    invoke-static/range {v2 .. v7}, Lׅ/mr;->K(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3, v4, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-static {p1, v2, p2}, Lׅ/ww0;->H(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setButtonTintList(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    const/4 v1, 0x1

    .line 53
    invoke-virtual {p2, v1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    iput-boolean p1, v0, Lׅ/pp0;->H:Z

    .line 58
    .line 59
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 60
    .line 61
    .line 62
    return-object v0
.end method

.method public final В(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/b6;
    .locals 1

    .line 1
    new-instance v0, Lׅ/lp0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lׅ/lp0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final х(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/e8;
    .locals 12

    .line 1
    new-instance v0, Lׅ/tp0;

    .line 2
    .line 3
    const v1, 0x1010084

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p1, p2, v1, v2}, Lׅ/s21;->b0(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1, p2, v1}, Lׅ/e8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const v3, 0x7f010c88

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-static {p1, v3, v4}, Lׅ/vp0;->R(Landroid/content/Context;IZ)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_3

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    sget-object v5, Lׅ/l91;->H:[I

    .line 33
    .line 34
    invoke-virtual {v3, p2, v5, v1, v2}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    const/4 v7, 0x2

    .line 39
    filled-new-array {v4, v7}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    const/4 v9, -0x1

    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v11, -0x1

    .line 46
    :goto_0
    if-ge v10, v7, :cond_0

    .line 47
    .line 48
    if-gez v11, :cond_0

    .line 49
    .line 50
    aget v11, v8, v10

    .line 51
    .line 52
    invoke-static {p1, v6, v11, v9}, Lׅ/ww0;->p(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    .line 53
    .line 54
    .line 55
    move-result v11

    .line 56
    add-int/lit8 v10, v10, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 60
    .line 61
    .line 62
    if-eq v11, v9, :cond_1

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_1
    invoke-virtual {v3, p2, v5, v1, v2}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1, v2, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 74
    .line 75
    .line 76
    if-eq p2, v9, :cond_3

    .line 77
    .line 78
    sget-object p1, Lׅ/l91;->Н:[I

    .line 79
    .line 80
    invoke-virtual {v3, p2, p1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    filled-new-array {v4, v7}, [I

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const/4 v3, -0x1

    .line 93
    :goto_1
    if-ge v2, v7, :cond_2

    .line 94
    .line 95
    if-gez v3, :cond_2

    .line 96
    .line 97
    aget v3, v1, v2

    .line 98
    .line 99
    invoke-static {p2, p1, v3, v9}, Lׅ/ww0;->p(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    add-int/lit8 v2, v2, 0x1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 107
    .line 108
    .line 109
    if-ltz v3, :cond_3

    .line 110
    .line 111
    invoke-static {v0, v3}, Lׅ/i2;->n(Landroid/widget/TextView;I)V

    .line 112
    .line 113
    .line 114
    :cond_3
    :goto_2
    return-object v0
.end method
