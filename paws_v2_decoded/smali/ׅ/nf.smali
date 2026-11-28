.class public abstract Lׅ/nf;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final P:[I

.field public static final Р:Landroid/os/Handler;

.field public static final р:Ljava/lang/String;


# instance fields
.field public final A:Lׅ/ko;

.field public final B:Landroid/content/Context;

.field public final H:Lׅ/jf;

.field public K:I

.field public final X:Landroid/graphics/Rect;

.field public x:I

.field public y:I

.field public final А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

.field public final В:Landroid/view/ViewGroup;

.field public К:I

.field public final Н:Landroid/view/accessibility/AccessibilityManager;

.field public final Х:Lׅ/ff;

.field public у:I

.field public х:Lׅ/lf;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const v0, 0x7f010c17

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lׅ/nf;->P:[I

    .line 9
    .line 10
    const-class v0, Lׅ/nf;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lׅ/nf;->р:Ljava/lang/String;

    .line 17
    .line 18
    new-instance v0, Landroid/os/Handler;

    .line 19
    .line 20
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lׅ/ef;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lׅ/nf;->Р:Landroid/os/Handler;

    .line 33
    .line 34
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;Lׅ/ko;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/ff;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lׅ/ff;-><init>(Lׅ/nf;I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/nf;->Х:Lׅ/ff;

    .line 11
    .line 12
    new-instance v0, Lׅ/jf;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/jf;-><init>(Lׅ/nf;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/nf;->H:Lׅ/jf;

    .line 18
    .line 19
    if-eqz p3, :cond_5

    .line 20
    .line 21
    if-eqz p4, :cond_4

    .line 22
    .line 23
    iput-object p2, p0, Lׅ/nf;->В:Landroid/view/ViewGroup;

    .line 24
    .line 25
    iput-object p4, p0, Lׅ/nf;->A:Lׅ/ko;

    .line 26
    .line 27
    iput-object p1, p0, Lׅ/nf;->B:Landroid/content/Context;

    .line 28
    .line 29
    sget-object p4, Lׅ/mr;->c:[I

    .line 30
    .line 31
    const-string v0, "Theme.AppCompat"

    .line 32
    .line 33
    invoke-static {p1, p4, v0}, Lׅ/mr;->Н(Landroid/content/Context;[ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    sget-object v0, Lׅ/nf;->P:[I

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/4 v2, -0x1

    .line 47
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 52
    .line 53
    .line 54
    if-eq v3, v2, :cond_0

    .line 55
    .line 56
    const v0, 0x7f040103

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const v0, 0x7f04005a

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-virtual {p4, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 68
    .line 69
    iput-object p2, p0, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 70
    .line 71
    instance-of p4, p3, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 72
    .line 73
    if-eqz p4, :cond_2

    .line 74
    .line 75
    move-object p4, p3

    .line 76
    check-cast p4, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 77
    .line 78
    iget v0, p2, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;->y:F

    .line 79
    .line 80
    const/high16 v2, 0x3f800000    # 1.0f

    .line 81
    .line 82
    cmpl-float v2, v0, v2

    .line 83
    .line 84
    if-eqz v2, :cond_1

    .line 85
    .line 86
    iget-object v2, p4, Lcom/google/android/material/snackbar/SnackbarContentLayout;->A:Landroid/widget/Button;

    .line 87
    .line 88
    invoke-virtual {v2}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    const v3, 0x7f0109a9

    .line 93
    .line 94
    .line 95
    invoke-static {p4, v3}, Lׅ/tt0;->О(Landroid/view/View;I)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    invoke-static {v3, v2, v0}, Lׅ/tt0;->b(IIF)I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget-object v2, p4, Lcom/google/android/material/snackbar/SnackbarContentLayout;->A:Landroid/widget/Button;

    .line 104
    .line 105
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 106
    .line 107
    .line 108
    :cond_1
    iget v0, p2, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;->H:I

    .line 109
    .line 110
    iput v0, p4, Lcom/google/android/material/snackbar/SnackbarContentLayout;->x:I

    .line 111
    .line 112
    :cond_2
    invoke-virtual {p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    instance-of p4, p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 120
    .line 121
    if-eqz p4, :cond_3

    .line 122
    .line 123
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 124
    .line 125
    new-instance p4, Landroid/graphics/Rect;

    .line 126
    .line 127
    iget v0, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 128
    .line 129
    iget v2, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 130
    .line 131
    iget v3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 132
    .line 133
    iget p3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 134
    .line 135
    invoke-direct {p4, v0, v2, v3, p3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 136
    .line 137
    .line 138
    iput-object p4, p0, Lׅ/nf;->X:Landroid/graphics/Rect;

    .line 139
    .line 140
    :cond_3
    sget-object p3, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 141
    .line 142
    const/4 p3, 0x1

    .line 143
    invoke-virtual {p2, p3}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2, p3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p2, p3}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 150
    .line 151
    .line 152
    new-instance p3, Lׅ/gf;

    .line 153
    .line 154
    invoke-direct {p3, p0}, Lׅ/gf;-><init>(Lׅ/nf;)V

    .line 155
    .line 156
    .line 157
    invoke-static {p2, p3}, Lׅ/a72;->K(Landroid/view/View;Lׅ/gy0;)V

    .line 158
    .line 159
    .line 160
    new-instance p3, Lׅ/hf;

    .line 161
    .line 162
    invoke-direct {p3, v1, p0}, Lׅ/hf;-><init>(ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-static {p2, p3}, Lׅ/j72;->О(Landroid/view/View;Lׅ/m1;)V

    .line 166
    .line 167
    .line 168
    const-string p2, "accessibility"

    .line 169
    .line 170
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    .line 175
    .line 176
    iput-object p1, p0, Lׅ/nf;->Н:Landroid/view/accessibility/AccessibilityManager;

    .line 177
    .line 178
    return-void

    .line 179
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 180
    .line 181
    const-string p2, "Transient bottom bar must have non-null callback"

    .line 182
    .line 183
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 188
    .line 189
    const-string p2, "Transient bottom bar must have non-null content"

    .line 190
    .line 191
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw p1
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    invoke-static {}, Lׅ/p01;->Р()Lׅ/p01;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/nf;->H:Lׅ/jf;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    invoke-virtual {v0, v1}, Lׅ/p01;->р(Lׅ/jf;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/p01;->x:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lׅ/xv1;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lׅ/p01;->c(Lׅ/xv1;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit v2

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw v0
.end method

.method public final B()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nf;->х:Lׅ/lf;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v0, v0, Lׅ/lf;->A:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/View;

    .line 14
    .line 15
    return-object v0
.end method

.method public final А()V
    .locals 3

    .line 1
    invoke-static {}, Lׅ/p01;->Р()Lׅ/p01;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/nf;->H:Lׅ/jf;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    invoke-virtual {v0, v1}, Lׅ/p01;->р(Lׅ/jf;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-object v1, v0, Lׅ/p01;->x:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v1, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lׅ/xv1;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/p01;->a()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    iget-object v0, p0, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    check-cast v0, Landroid/view/ViewGroup;

    .line 43
    .line 44
    iget-object v1, p0, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void

    .line 50
    :goto_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw v0
.end method

.method public final В(I)V
    .locals 4

    .line 1
    invoke-static {}, Lׅ/p01;->Р()Lׅ/p01;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/nf;->H:Lׅ/jf;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    invoke-virtual {v0, v1}, Lׅ/p01;->р(Lׅ/jf;)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/p01;->x:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lׅ/xv1;

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, Lׅ/p01;->х(Lׅ/xv1;I)Z

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    iget-object v3, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, Lׅ/xv1;

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    iget-object v3, v3, Lׅ/xv1;->В:Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-ne v3, v1, :cond_1

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v1, 0x0

    .line 43
    :goto_0
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget-object v1, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Lׅ/xv1;

    .line 48
    .line 49
    invoke-virtual {v0, v1, p1}, Lׅ/p01;->х(Lׅ/xv1;I)Z

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_1
    monitor-exit v2

    .line 53
    return-void

    .line 54
    :goto_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    throw p1
.end method

.method public final Х()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    instance-of v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 8
    .line 9
    if-eqz v2, :cond_3

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/nf;->X:Landroid/graphics/Rect;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p0}, Lׅ/nf;->B()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    iget v3, p0, Lׅ/nf;->K:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget v3, p0, Lׅ/nf;->x:I

    .line 26
    .line 27
    :goto_0
    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 28
    .line 29
    iget v4, v2, Landroid/graphics/Rect;->bottom:I

    .line 30
    .line 31
    add-int/2addr v4, v3

    .line 32
    iput v4, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 33
    .line 34
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 35
    .line 36
    iget v4, p0, Lׅ/nf;->y:I

    .line 37
    .line 38
    add-int/2addr v3, v4

    .line 39
    iput v3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 40
    .line 41
    iget v2, v2, Landroid/graphics/Rect;->right:I

    .line 42
    .line 43
    iget v3, p0, Lׅ/nf;->у:I

    .line 44
    .line 45
    add-int/2addr v2, v3

    .line 46
    iput v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 49
    .line 50
    .line 51
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v2, 0x1d

    .line 54
    .line 55
    if-lt v1, v2, :cond_2

    .line 56
    .line 57
    iget v1, p0, Lׅ/nf;->К:I

    .line 58
    .line 59
    if-lez v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    instance-of v2, v1, Lׅ/wo;

    .line 66
    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    check-cast v1, Lׅ/wo;

    .line 70
    .line 71
    iget-object v1, v1, Lׅ/wo;->В:Lׅ/to;

    .line 72
    .line 73
    instance-of v1, v1, Lcom/google/android/material/behavior/SwipeDismissBehavior;

    .line 74
    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    iget-object v1, p0, Lׅ/nf;->Х:Lׅ/ff;

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 83
    .line 84
    .line 85
    :cond_2
    return-void

    .line 86
    :cond_3
    :goto_1
    sget-object v0, Lׅ/nf;->р:Ljava/lang/String;

    .line 87
    .line 88
    const-string v1, "Unable to update margins because layout params are not MarginLayoutParams"

    .line 89
    .line 90
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public final х()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/nf;->Н:Landroid/view/accessibility/AccessibilityManager;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v1, v2}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    :goto_0
    new-instance v1, Lׅ/ff;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-direct {v1, p0, v2}, Lׅ/ff;-><init>(Lׅ/nf;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_2
    invoke-virtual {p0}, Lׅ/nf;->A()V

    .line 42
    .line 43
    .line 44
    return-void
.end method
