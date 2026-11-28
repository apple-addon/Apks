.class public final Lׅ/jy;
.super Lׅ/x00;
.source "_"


# instance fields
.field public H:Lׅ/nq0;

.field public K:J

.field public P:Landroid/animation/ValueAnimator;

.field public final X:Lׅ/fy;

.field public final x:Lׅ/yl;

.field public final y:Lׅ/zl;

.field public К:Z

.field public Н:Landroid/graphics/drawable/StateListDrawable;

.field public Р:Landroid/view/accessibility/AccessibilityManager;

.field public final Х:Lׅ/xl;

.field public р:Landroid/animation/ValueAnimator;

.field public у:Z

.field public final х:Lׅ/ey;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/x00;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Lׅ/ey;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p2, p0, v0}, Lׅ/ey;-><init>(Lׅ/x00;I)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, Lׅ/jy;->х:Lׅ/ey;

    .line 11
    .line 12
    new-instance p2, Lׅ/xl;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-direct {p2, p0, v0}, Lׅ/xl;-><init>(Lׅ/x00;I)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, Lׅ/jy;->Х:Lׅ/xl;

    .line 19
    .line 20
    new-instance p2, Lׅ/fy;

    .line 21
    .line 22
    invoke-direct {p2, p0, p1}, Lׅ/fy;-><init>(Lׅ/jy;Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lׅ/jy;->X:Lׅ/fy;

    .line 26
    .line 27
    new-instance p1, Lׅ/yl;

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    invoke-direct {p1, p0, p2}, Lׅ/yl;-><init>(Lׅ/x00;I)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lׅ/jy;->x:Lׅ/yl;

    .line 34
    .line 35
    new-instance p1, Lׅ/zl;

    .line 36
    .line 37
    invoke-direct {p1, p0, p2}, Lׅ/zl;-><init>(Lׅ/x00;I)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lׅ/jy;->y:Lׅ/zl;

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    iput-boolean p1, p0, Lׅ/jy;->у:Z

    .line 44
    .line 45
    iput-boolean p1, p0, Lׅ/jy;->К:Z

    .line 46
    .line 47
    const-wide p1, 0x7fffffffffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    iput-wide p1, p0, Lׅ/jy;->K:J

    .line 53
    .line 54
    return-void
.end method

.method public static A(Lׅ/jy;Landroid/widget/AutoCompleteTextView;)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iget-wide v2, p0, Lׅ/jy;->K:J

    .line 9
    .line 10
    sub-long/2addr v0, v2

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    cmp-long v5, v0, v2

    .line 15
    .line 16
    if-ltz v5, :cond_1

    .line 17
    .line 18
    const-wide/16 v2, 0x12c

    .line 19
    .line 20
    cmp-long v5, v0, v2

    .line 21
    .line 22
    if-lez v5, :cond_2

    .line 23
    .line 24
    :cond_1
    iput-boolean v4, p0, Lׅ/jy;->у:Z

    .line 25
    .line 26
    :cond_2
    iget-boolean v0, p0, Lׅ/jy;->у:Z

    .line 27
    .line 28
    if-nez v0, :cond_4

    .line 29
    .line 30
    iget-boolean v0, p0, Lׅ/jy;->К:Z

    .line 31
    .line 32
    xor-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lׅ/jy;->X(Z)V

    .line 35
    .line 36
    .line 37
    iget-boolean p0, p0, Lׅ/jy;->К:Z

    .line 38
    .line 39
    if-eqz p0, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->showDropDown()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->dismissDropDown()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_4
    iput-boolean v4, p0, Lׅ/jy;->у:Z

    .line 53
    .line 54
    return-void
.end method

.method public static Х(Landroid/widget/EditText;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getKeyListener()Landroid/text/method/KeyListener;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method


# virtual methods
.method public final B(I)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    return p1
.end method

.method public final X(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/jy;->К:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lׅ/jy;->К:Z

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/jy;->р:Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lׅ/jy;->P:Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final В()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/x00;->B:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f0b0380

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const v3, 0x7f0b033d

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    int-to-float v2, v2

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const v4, 0x7f0b033f

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-virtual {p0, v1, v1, v2, v3}, Lׅ/jy;->х(FFFI)Lׅ/nq0;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const/4 v5, 0x0

    .line 43
    invoke-virtual {p0, v5, v1, v2, v3}, Lׅ/jy;->х(FFFI)Lׅ/nq0;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iput-object v4, p0, Lׅ/jy;->H:Lׅ/nq0;

    .line 48
    .line 49
    new-instance v2, Landroid/graphics/drawable/StateListDrawable;

    .line 50
    .line 51
    invoke-direct {v2}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v2, p0, Lׅ/jy;->Н:Landroid/graphics/drawable/StateListDrawable;

    .line 55
    .line 56
    const v3, 0x10100aa

    .line 57
    .line 58
    .line 59
    filled-new-array {v3}, [I

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v2, v3, v4}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, Lׅ/jy;->Н:Landroid/graphics/drawable/StateListDrawable;

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    new-array v4, v3, [I

    .line 70
    .line 71
    invoke-virtual {v2, v4, v1}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 72
    .line 73
    .line 74
    iget v1, p0, Lׅ/x00;->A:I

    .line 75
    .line 76
    if-nez v1, :cond_0

    .line 77
    .line 78
    const v1, 0x7f0204db

    .line 79
    .line 80
    .line 81
    :cond_0
    iget-object v2, p0, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Lcom/google/android/material/textfield/TextInputLayout;->Р(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const v4, 0x7f0801f1

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v2, v1}, Lcom/google/android/material/textfield/TextInputLayout;->H(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    new-instance v1, Lׅ/z1;

    .line 101
    .line 102
    const/4 v4, 0x4

    .line 103
    invoke-direct {v1, v4, p0}, Lׅ/z1;-><init>(ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-object v4, v2, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 107
    .line 108
    invoke-virtual {v4, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v4}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 112
    .line 113
    .line 114
    iget-object v1, v2, Lcom/google/android/material/textfield/TextInputLayout;->U:Ljava/util/LinkedHashSet;

    .line 115
    .line 116
    iget-object v4, p0, Lׅ/jy;->x:Lׅ/yl;

    .line 117
    .line 118
    invoke-virtual {v1, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    iget-object v1, v2, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 122
    .line 123
    if-eqz v1, :cond_1

    .line 124
    .line 125
    invoke-virtual {v4, v2}, Lׅ/yl;->В(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 126
    .line 127
    .line 128
    :cond_1
    iget-object v1, p0, Lׅ/jy;->y:Lׅ/zl;

    .line 129
    .line 130
    iget-object v2, v2, Lcom/google/android/material/textfield/TextInputLayout;->b0:Ljava/util/LinkedHashSet;

    .line 131
    .line 132
    invoke-virtual {v2, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    const/4 v1, 0x2

    .line 136
    new-array v2, v1, [F

    .line 137
    .line 138
    fill-array-data v2, :array_0

    .line 139
    .line 140
    .line 141
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    sget-object v4, Lׅ/u5;->В:Landroid/view/animation/LinearInterpolator;

    .line 146
    .line 147
    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 148
    .line 149
    .line 150
    const/16 v5, 0x43

    .line 151
    .line 152
    int-to-long v5, v5

    .line 153
    invoke-virtual {v2, v5, v6}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 154
    .line 155
    .line 156
    new-instance v5, Lׅ/kh;

    .line 157
    .line 158
    const/4 v6, 0x1

    .line 159
    invoke-direct {v5, v6, p0}, Lׅ/kh;-><init>(ILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 163
    .line 164
    .line 165
    iput-object v2, p0, Lׅ/jy;->р:Landroid/animation/ValueAnimator;

    .line 166
    .line 167
    new-array v1, v1, [F

    .line 168
    .line 169
    fill-array-data v1, :array_1

    .line 170
    .line 171
    .line 172
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 177
    .line 178
    .line 179
    const/16 v2, 0x32

    .line 180
    .line 181
    int-to-long v4, v2

    .line 182
    invoke-virtual {v1, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 183
    .line 184
    .line 185
    new-instance v2, Lׅ/kh;

    .line 186
    .line 187
    invoke-direct {v2, v6, p0}, Lׅ/kh;-><init>(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 191
    .line 192
    .line 193
    iput-object v1, p0, Lׅ/jy;->P:Landroid/animation/ValueAnimator;

    .line 194
    .line 195
    new-instance v2, Lׅ/iy;

    .line 196
    .line 197
    invoke-direct {v2, v3, p0}, Lׅ/iy;-><init>(ILjava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 201
    .line 202
    .line 203
    const-string v1, "accessibility"

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 210
    .line 211
    iput-object v0, p0, Lׅ/jy;->Р:Landroid/view/accessibility/AccessibilityManager;

    .line 212
    .line 213
    return-void

    .line 214
    nop

    .line 215
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public final х(FFFI)Lׅ/nq0;
    .locals 11

    .line 1
    new-instance v0, Lׅ/yk1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lׅ/yk1;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lׅ/yk1;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v3, Lׅ/yk1;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lׅ/xy;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v5, Lׅ/xy;

    .line 27
    .line 28
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v6, Lׅ/xy;

    .line 32
    .line 33
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v7, Lׅ/xy;

    .line 37
    .line 38
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v8, Lׅ/t0;

    .line 42
    .line 43
    invoke-direct {v8, p1}, Lׅ/t0;-><init>(F)V

    .line 44
    .line 45
    .line 46
    new-instance v9, Lׅ/t0;

    .line 47
    .line 48
    invoke-direct {v9, p1}, Lׅ/t0;-><init>(F)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lׅ/t0;

    .line 52
    .line 53
    invoke-direct {p1, p2}, Lׅ/t0;-><init>(F)V

    .line 54
    .line 55
    .line 56
    new-instance v10, Lׅ/t0;

    .line 57
    .line 58
    invoke-direct {v10, p2}, Lׅ/t0;-><init>(F)V

    .line 59
    .line 60
    .line 61
    new-instance p2, Lׅ/lu1;

    .line 62
    .line 63
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v0, p2, Lׅ/lu1;->В:Lׅ/uh;

    .line 67
    .line 68
    iput-object v1, p2, Lׅ/lu1;->B:Lׅ/uh;

    .line 69
    .line 70
    iput-object v2, p2, Lׅ/lu1;->А:Lׅ/uh;

    .line 71
    .line 72
    iput-object v3, p2, Lׅ/lu1;->A:Lׅ/uh;

    .line 73
    .line 74
    iput-object v8, p2, Lׅ/lu1;->х:Lׅ/fq;

    .line 75
    .line 76
    iput-object v9, p2, Lׅ/lu1;->Х:Lׅ/fq;

    .line 77
    .line 78
    iput-object v10, p2, Lׅ/lu1;->X:Lׅ/fq;

    .line 79
    .line 80
    iput-object p1, p2, Lׅ/lu1;->x:Lׅ/fq;

    .line 81
    .line 82
    iput-object v4, p2, Lׅ/lu1;->y:Lׅ/xy;

    .line 83
    .line 84
    iput-object v5, p2, Lׅ/lu1;->у:Lׅ/xy;

    .line 85
    .line 86
    iput-object v6, p2, Lׅ/lu1;->К:Lׅ/xy;

    .line 87
    .line 88
    iput-object v7, p2, Lׅ/lu1;->K:Lׅ/xy;

    .line 89
    .line 90
    sget-object p1, Lׅ/nq0;->e:Landroid/graphics/Paint;

    .line 91
    .line 92
    const-class p1, Lׅ/nq0;

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const v0, 0x7f01099b

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Lׅ/x00;->B:Landroid/content/Context;

    .line 102
    .line 103
    invoke-static {v0, v1, p1}, Lׅ/uh;->b0(ILandroid/content/Context;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    new-instance v0, Lׅ/nq0;

    .line 108
    .line 109
    invoke-direct {v0}, Lׅ/nq0;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lׅ/nq0;->y(Landroid/content/Context;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {v0, p1}, Lׅ/nq0;->К(Landroid/content/res/ColorStateList;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, p3}, Lׅ/nq0;->у(F)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p2}, Lׅ/nq0;->В(Lׅ/lu1;)V

    .line 126
    .line 127
    .line 128
    iget-object p1, v0, Lׅ/nq0;->B:Lׅ/mq0;

    .line 129
    .line 130
    iget-object p2, p1, Lׅ/mq0;->X:Landroid/graphics/Rect;

    .line 131
    .line 132
    if-nez p2, :cond_0

    .line 133
    .line 134
    new-instance p2, Landroid/graphics/Rect;

    .line 135
    .line 136
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 137
    .line 138
    .line 139
    iput-object p2, p1, Lׅ/mq0;->X:Landroid/graphics/Rect;

    .line 140
    .line 141
    :cond_0
    iget-object p1, v0, Lׅ/nq0;->B:Lׅ/mq0;

    .line 142
    .line 143
    iget-object p1, p1, Lׅ/mq0;->X:Landroid/graphics/Rect;

    .line 144
    .line 145
    const/4 p2, 0x0

    .line 146
    invoke-virtual {p1, p2, p4, p2, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0}, Lׅ/nq0;->invalidateSelf()V

    .line 150
    .line 151
    .line 152
    return-object v0
.end method
