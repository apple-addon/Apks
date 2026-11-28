.class public Lcom/google/android/material/textview/MaterialTextView;
.super Lׅ/g8;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 11

    .line 1
    const v0, 0x1010084

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p1, p2, v0, v1}, Lׅ/u31;->v(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1, p2, v1}, Lׅ/g8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const v2, 0x7f010c75

    .line 17
    .line 18
    .line 19
    invoke-static {p1, v2}, Lׅ/uh;->a0(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iget v3, v2, Landroid/util/TypedValue;->type:I

    .line 26
    .line 27
    const/16 v4, 0x12

    .line 28
    .line 29
    if-ne v3, v4, :cond_1

    .line 30
    .line 31
    iget v2, v2, Landroid/util/TypedValue;->data:I

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void

    .line 37
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Lׅ/va1;->C:[I

    .line 42
    .line 43
    invoke-virtual {v2, p2, v3, v0, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    const/4 v5, 0x1

    .line 48
    const/4 v6, 0x2

    .line 49
    filled-new-array {v5, v6}, [I

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    const/4 v8, -0x1

    .line 54
    const/4 v9, 0x0

    .line 55
    const/4 v10, -0x1

    .line 56
    :goto_1
    if-ge v9, v6, :cond_2

    .line 57
    .line 58
    if-gez v10, :cond_2

    .line 59
    .line 60
    aget v10, v7, v9

    .line 61
    .line 62
    invoke-static {p1, v4, v10, v8}, Lׅ/qq0;->e(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    add-int/lit8 v9, v9, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 70
    .line 71
    .line 72
    if-eq v10, v8, :cond_3

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    invoke-virtual {v2, p2, v3, v0, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, v1, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 84
    .line 85
    .line 86
    if-eq p2, v8, :cond_5

    .line 87
    .line 88
    sget-object p1, Lׅ/va1;->o:[I

    .line 89
    .line 90
    invoke-virtual {v2, p2, p1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    filled-new-array {v5, v6}, [I

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/4 v2, -0x1

    .line 103
    :goto_2
    if-ge v1, v6, :cond_4

    .line 104
    .line 105
    if-gez v2, :cond_4

    .line 106
    .line 107
    aget v2, v0, v1

    .line 108
    .line 109
    invoke-static {p2, p1, v2, v8}, Lׅ/qq0;->e(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    add-int/lit8 v1, v1, 0x1

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 117
    .line 118
    .line 119
    if-ltz v2, :cond_5

    .line 120
    .line 121
    invoke-static {p0, v2}, Lׅ/l2;->n(Landroid/widget/TextView;I)V

    .line 122
    .line 123
    .line 124
    :cond_5
    :goto_3
    return-void
.end method


# virtual methods
.method public final setTextAppearance(Landroid/content/Context;I)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/g8;->setTextAppearance(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f010c75

    .line 5
    .line 6
    .line 7
    invoke-static {p1, v0}, Lׅ/uh;->a0(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget v1, v0, Landroid/util/TypedValue;->type:I

    .line 14
    .line 15
    const/16 v2, 0x12

    .line 16
    .line 17
    if-ne v1, v2, :cond_1

    .line 18
    .line 19
    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object v0, Lׅ/va1;->o:[I

    .line 30
    .line 31
    invoke-virtual {p1, p2, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const/4 v0, 0x1

    .line 40
    const/4 v1, 0x2

    .line 41
    filled-new-array {v0, v1}, [I

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v2, -0x1

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, -0x1

    .line 48
    :goto_1
    if-ge v3, v1, :cond_2

    .line 49
    .line 50
    if-gez v4, :cond_2

    .line 51
    .line 52
    aget v4, v0, v3

    .line 53
    .line 54
    invoke-static {p2, p1, v4, v2}, Lׅ/qq0;->e(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    add-int/lit8 v3, v3, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 62
    .line 63
    .line 64
    if-ltz v4, :cond_3

    .line 65
    .line 66
    invoke-static {p0, v4}, Lׅ/l2;->n(Landroid/widget/TextView;I)V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void
.end method
