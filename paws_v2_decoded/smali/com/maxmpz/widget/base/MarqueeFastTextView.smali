.class public Lcom/maxmpz/widget/base/MarqueeFastTextView;
.super Lcom/maxmpz/widget/base/FastTextView;
.source "_"

# interfaces
.implements Lׅ/km1;
.implements Lׅ/v21;


# static fields
.field public static final synthetic H0:I


# instance fields
.field public A0:I

.field public final B0:I

.field public C0:Z

.field public D0:Z

.field public E0:Z

.field public F0:Landroid/view/animation/AccelerateDecelerateInterpolator;

.field public final G0:Lׅ/f50;

.field public w0:I

.field public x0:I

.field public y0:I

.field public z0:Lׅ/kp0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/MarqueeFastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/MarqueeFastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/MarqueeFastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->C0:Z

    .line 6
    iput p2, p0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const p2, 0x453b8000    # 3000.0f

    mul-float p1, p1, p2

    const/high16 p2, 0x3f000000    # 0.5f

    add-float/2addr p1, p2

    float-to-int p1, p1

    iput p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->B0:I

    .line 8
    new-instance p1, Lׅ/f50;

    const/16 p2, 0xc

    invoke-direct {p1, p2, p0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->G0:Lׅ/f50;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 9
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/MarqueeFastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final I0(Lׅ/nm1;IZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/base/FastTextView;->I0(Lׅ/nm1;IZ)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->p0:Lׅ/o30;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    if-nez p3, :cond_0

    .line 9
    .line 10
    iget p2, p2, Lׅ/o30;->H:I

    .line 11
    .line 12
    const/4 p3, 0x4

    .line 13
    if-ne p2, p3, :cond_0

    .line 14
    .line 15
    iget p3, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 16
    .line 17
    if-eq p3, p2, :cond_0

    .line 18
    .line 19
    iget p1, p1, Lׅ/nm1;->A:I

    .line 20
    .line 21
    and-int/lit8 p1, p1, 0x7

    .line 22
    .line 23
    const/4 p3, 0x2

    .line 24
    if-ne p1, p3, :cond_0

    .line 25
    .line 26
    iput p2, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->forceLayout()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final V(Z)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_a

    .line 5
    .line 6
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_8

    .line 10
    .line 11
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/high16 v5, 0x42480000    # 50.0f

    .line 15
    .line 16
    const/high16 v6, 0x422a0000    # 42.5f

    .line 17
    .line 18
    const/high16 v7, 0x3f000000    # 0.5f

    .line 19
    .line 20
    if-eq v0, v1, :cond_4

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    if-eq v0, v1, :cond_8

    .line 24
    .line 25
    const/4 p1, 0x4

    .line 26
    if-eq v0, p1, :cond_0

    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->z0:Lׅ/kp0;

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    new-instance p1, Lׅ/kp0;

    .line 35
    .line 36
    invoke-direct {p1, p0}, Lׅ/kp0;-><init>(Lcom/maxmpz/widget/base/MarqueeFastTextView;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->z0:Lׅ/kp0;

    .line 40
    .line 41
    :cond_1
    invoke-virtual {p1}, Lׅ/e5;->B()Lׅ/e5;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 53
    .line 54
    mul-float v0, v0, v6

    .line 55
    .line 56
    add-float/2addr v0, v7

    .line 57
    float-to-int v0, v0

    .line 58
    iget v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 59
    .line 60
    neg-int v6, v1

    .line 61
    int-to-float v6, v6

    .line 62
    int-to-float v0, v0

    .line 63
    div-float v0, v6, v0

    .line 64
    .line 65
    int-to-double v8, v1

    .line 66
    iput-wide v8, p1, Lׅ/kp0;->p:D

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    iput v1, p1, Lׅ/kp0;->р:I

    .line 70
    .line 71
    float-to-double v8, v6

    .line 72
    iput-wide v8, p1, Lׅ/kp0;->P:D

    .line 73
    .line 74
    iget v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->A0:I

    .line 75
    .line 76
    int-to-float v1, v1

    .line 77
    cmpl-float v1, v1, v5

    .line 78
    .line 79
    if-lez v1, :cond_3

    .line 80
    .line 81
    iget-object v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->F0:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 82
    .line 83
    if-nez v1, :cond_2

    .line 84
    .line 85
    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 86
    .line 87
    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->F0:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 91
    .line 92
    :cond_2
    iput-object v1, p1, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    iput-object v4, p1, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 96
    .line 97
    :goto_0
    mul-float v0, v0, v3

    .line 98
    .line 99
    add-float/2addr v0, v7

    .line 100
    float-to-long v0, v0

    .line 101
    invoke-virtual {p1, v0, v1, v2}, Lׅ/e5;->x(JZ)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_4
    iget-object p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->z0:Lׅ/kp0;

    .line 106
    .line 107
    if-nez p1, :cond_5

    .line 108
    .line 109
    new-instance p1, Lׅ/kp0;

    .line 110
    .line 111
    invoke-direct {p1, p0}, Lׅ/kp0;-><init>(Lcom/maxmpz/widget/base/MarqueeFastTextView;)V

    .line 112
    .line 113
    .line 114
    iput-object p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->z0:Lׅ/kp0;

    .line 115
    .line 116
    :cond_5
    invoke-virtual {p1}, Lׅ/e5;->B()Lׅ/e5;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 128
    .line 129
    mul-float v0, v0, v6

    .line 130
    .line 131
    add-float/2addr v0, v7

    .line 132
    float-to-int v0, v0

    .line 133
    iget v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->A0:I

    .line 134
    .line 135
    iget v6, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 136
    .line 137
    neg-int v8, v6

    .line 138
    sub-int v8, v1, v8

    .line 139
    .line 140
    int-to-float v8, v8

    .line 141
    int-to-float v0, v0

    .line 142
    div-float v0, v8, v0

    .line 143
    .line 144
    int-to-double v9, v6

    .line 145
    iput-wide v9, p1, Lׅ/kp0;->p:D

    .line 146
    .line 147
    neg-int v6, v1

    .line 148
    iput v6, p1, Lׅ/kp0;->р:I

    .line 149
    .line 150
    neg-float v6, v8

    .line 151
    float-to-double v8, v6

    .line 152
    iput-wide v8, p1, Lׅ/kp0;->P:D

    .line 153
    .line 154
    int-to-float v1, v1

    .line 155
    cmpl-float v1, v1, v5

    .line 156
    .line 157
    if-lez v1, :cond_7

    .line 158
    .line 159
    iget-object v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->F0:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 160
    .line 161
    if-nez v1, :cond_6

    .line 162
    .line 163
    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 164
    .line 165
    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 166
    .line 167
    .line 168
    iput-object v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->F0:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 169
    .line 170
    :cond_6
    iput-object v1, p1, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_7
    iput-object v4, p1, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 174
    .line 175
    :goto_1
    mul-float v0, v0, v3

    .line 176
    .line 177
    add-float/2addr v0, v7

    .line 178
    float-to-long v0, v0

    .line 179
    invoke-virtual {p1, v0, v1, v2}, Lׅ/e5;->x(JZ)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    if-eqz v0, :cond_a

    .line 188
    .line 189
    iget-object v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->G0:Lׅ/f50;

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 192
    .line 193
    .line 194
    if-eqz p1, :cond_9

    .line 195
    .line 196
    const/16 p1, 0x5dc

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_9
    const/16 p1, 0xbb8

    .line 200
    .line 201
    :goto_2
    int-to-long v2, p1

    .line 202
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    return-void
.end method

.method public final W()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->a0()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->z0:Lׅ/kp0;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 17
    .line 18
    .line 19
    :cond_1
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 20
    .line 21
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 22
    .line 23
    :cond_2
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 24
    .line 25
    return-void
.end method

.method public final Y()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->D0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->E0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastTextView;->d()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v4, 0x0

    .line 17
    cmpg-float v0, v0, v4

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 23
    .line 24
    if-ne v0, v3, :cond_2

    .line 25
    .line 26
    iput v2, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->V(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    :goto_0
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 33
    .line 34
    if-ne v0, v2, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->a0()V

    .line 37
    .line 38
    .line 39
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 40
    .line 41
    iput v3, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final Z()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_4

    .line 5
    .line 6
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_3

    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v3, :cond_1

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iput v2, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    iput v3, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 30
    .line 31
    :goto_0
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->V(Z)V

    .line 33
    .line 34
    .line 35
    :cond_4
    return-void
.end method

.method public final a0()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->z0:Lׅ/kp0;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->G0:Lׅ/f50;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    :goto_0
    return-void
.end method

.method public final k(Ljava/lang/Object;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 4
    .line 5
    invoke-static {p1}, Lׅ/mr;->x(Landroid/database/CharArrayBuffer;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_8

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->W()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    instance-of v0, p1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 21
    .line 22
    check-cast p1, Ljava/lang/CharSequence;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    iget v2, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eq v2, v3, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget v2, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 36
    .line 37
    iget-object v0, v0, Landroid/database/CharArrayBuffer;->data:[C

    .line 38
    .line 39
    :goto_0
    if-ge v1, v2, :cond_8

    .line 40
    .line 41
    aget-char v3, v0, v1

    .line 42
    .line 43
    invoke-interface {p1, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eq v3, v4, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->W()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_4
    instance-of v0, p1, Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 62
    .line 63
    check-cast p1, Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v0, :cond_7

    .line 66
    .line 67
    iget v2, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eq v2, v3, :cond_5

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_5
    iget v2, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 77
    .line 78
    iget-object v0, v0, Landroid/database/CharArrayBuffer;->data:[C

    .line 79
    .line 80
    :goto_2
    if-ge v1, v2, :cond_8

    .line 81
    .line 82
    aget-char v3, v0, v1

    .line 83
    .line 84
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eq v3, v4, :cond_6

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_7
    :goto_3
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->W()V

    .line 95
    .line 96
    .line 97
    :cond_8
    return-void
.end method

.method public final o(I)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->C0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget v2, p0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v2, v3, :cond_3

    .line 10
    .line 11
    iget v2, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 12
    .line 13
    const/4 v4, 0x4

    .line 14
    if-ne v2, v4, :cond_3

    .line 15
    .line 16
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->B0:I

    .line 17
    .line 18
    invoke-super {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->D:[Lׅ/p30;

    .line 22
    .line 23
    iget v2, p0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 24
    .line 25
    if-ne v2, v3, :cond_5

    .line 26
    .line 27
    aget-object v0, v0, v1

    .line 28
    .line 29
    iget v2, v0, Lׅ/p30;->x:I

    .line 30
    .line 31
    sub-int/2addr v2, p1

    .line 32
    if-lez v2, :cond_5

    .line 33
    .line 34
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 35
    .line 36
    iget v4, v0, Lׅ/p30;->В:I

    .line 37
    .line 38
    add-int/2addr v4, p1

    .line 39
    iput v4, v0, Lׅ/p30;->А:I

    .line 40
    .line 41
    const/16 p1, 0xa

    .line 42
    .line 43
    if-le v2, p1, :cond_5

    .line 44
    .line 45
    iput v2, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->A0:I

    .line 46
    .line 47
    iget p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 48
    .line 49
    if-gez p1, :cond_0

    .line 50
    .line 51
    neg-int p1, p1

    .line 52
    if-le p1, v2, :cond_0

    .line 53
    .line 54
    neg-int p1, v2

    .line 55
    iput p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 56
    .line 57
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->a0()V

    .line 58
    .line 59
    .line 60
    iput v3, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->x0:I

    .line 61
    .line 62
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->D0:Z

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->E0:Z

    .line 67
    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastTextView;->d()F

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    const/4 v0, 0x0

    .line 75
    cmpg-float p1, p1, v0

    .line 76
    .line 77
    if-nez p1, :cond_1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    const/4 p1, 0x2

    .line 81
    iput p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 82
    .line 83
    invoke-virtual {p0, v3}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->V(Z)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_2
    :goto_0
    iput v3, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->w0:I

    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    if-nez v0, :cond_4

    .line 91
    .line 92
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 93
    .line 94
    if-lez v0, :cond_4

    .line 95
    .line 96
    const/4 v0, 0x3

    .line 97
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 98
    .line 99
    :cond_4
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 100
    .line 101
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->o(I)V

    .line 102
    .line 103
    .line 104
    :cond_5
    iput v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->A0:I

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->W()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lׅ/u21;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    check-cast v0, Lׅ/u21;

    .line 13
    .line 14
    check-cast v0, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 15
    .line 16
    iget-boolean v0, v0, Lcom/maxmpz/widget/player/list/AAItemView;->f0:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 24
    :goto_1
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->E0:Z

    .line 25
    .line 26
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->W()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onVisibilityAggregated(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->D0:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->Y()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/View;->onVisibilityAggregated(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->D0:Z

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->Y()V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->onVisibilityChanged(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final t(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->t(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->Y()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final с(Landroid/graphics/Canvas;[Lׅ/p30;ILandroid/database/CharArrayBuffer;Landroid/graphics/Paint;)V
    .locals 8

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->A0:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p3, v0, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object v7, p2, v1

    .line 10
    .line 11
    iget v1, v7, Lׅ/p30;->X:I

    .line 12
    .line 13
    if-lez v1, :cond_1

    .line 14
    .line 15
    iget-object v5, p0, Lcom/maxmpz/widget/base/FastTextView;->j0:Landroid/graphics/Paint;

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    iget v1, v7, Lׅ/p30;->В:I

    .line 20
    .line 21
    int-to-float v1, v1

    .line 22
    iget v2, v7, Lׅ/p30;->B:I

    .line 23
    .line 24
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 25
    .line 26
    add-int/2addr v2, v3

    .line 27
    int-to-float v2, v2

    .line 28
    iget v4, v7, Lׅ/p30;->А:I

    .line 29
    .line 30
    sub-int/2addr v4, v0

    .line 31
    int-to-float v4, v4

    .line 32
    iget v6, v7, Lׅ/p30;->A:I

    .line 33
    .line 34
    add-int/2addr v6, v3

    .line 35
    sub-int/2addr v6, v0

    .line 36
    int-to-float v0, v6

    .line 37
    move v3, v4

    .line 38
    move v4, v0

    .line 39
    move-object v0, p1

    .line 40
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget v1, v7, Lׅ/p30;->В:I

    .line 44
    .line 45
    iget v2, v7, Lׅ/p30;->А:I

    .line 46
    .line 47
    const v3, 0x3fffffff    # 1.9999999f

    .line 48
    .line 49
    .line 50
    const/high16 v4, -0x40000000    # -2.0f

    .line 51
    .line 52
    invoke-virtual {p1, v1, v4, v2, v3}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 53
    .line 54
    .line 55
    iget v1, p0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 56
    .line 57
    int-to-float v1, v1

    .line 58
    const/4 v2, 0x0

    .line 59
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p4, Landroid/database/CharArrayBuffer;->data:[C

    .line 63
    .line 64
    iget v2, v7, Lׅ/p30;->Х:I

    .line 65
    .line 66
    iget v3, v7, Lׅ/p30;->X:I

    .line 67
    .line 68
    iget v4, v7, Lׅ/p30;->В:I

    .line 69
    .line 70
    int-to-float v4, v4

    .line 71
    iget v5, v7, Lׅ/p30;->х:I

    .line 72
    .line 73
    int-to-float v5, v5

    .line 74
    move-object v0, p1

    .line 75
    move-object v6, p5

    .line 76
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Canvas;->drawText([CIIFFLandroid/graphics/Paint;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    iget v0, v7, Lׅ/p30;->y:I

    .line 80
    .line 81
    const/high16 v1, -0x80000000

    .line 82
    .line 83
    if-eq v0, v1, :cond_2

    .line 84
    .line 85
    int-to-float v4, v0

    .line 86
    iget v0, v7, Lׅ/p30;->х:I

    .line 87
    .line 88
    int-to-float v5, v0

    .line 89
    const-string v1, "\u2026"

    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    const/4 v3, 0x1

    .line 93
    move-object v0, p1

    .line 94
    move-object v6, p5

    .line 95
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    return-void

    .line 99
    :cond_3
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/base/FastTextView;->с(Landroid/graphics/Canvas;[Lׅ/p30;ILandroid/database/CharArrayBuffer;Landroid/graphics/Paint;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method
