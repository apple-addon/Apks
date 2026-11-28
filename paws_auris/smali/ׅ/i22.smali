.class public final Lׅ/i22;
.super Lׅ/j22;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Lcom/auris/widget/StateBus;
.implements Lׅ/sn1;
.implements Lׅ/a01;
.implements Lׅ/vm0;
.implements Lׅ/yb;


# static fields
.field public static T:Z


# instance fields
.field public C:Landroid/view/View;

.field public D:I

.field public E:I

.field public F:I

.field public final G:Lׅ/ml0;

.field public I:Landroid/view/View;

.field public J:Z

.field public L:Lׅ/ac;

.field public M:Z

.field public N:Z

.field public O:I

.field public Q:Landroid/content/Intent;

.field public final R:Lׅ/py;

.field public final S:Lׅ/g22;

.field public a:Lcom/auris/widget/MsgBus;

.field public b:Lcom/auris/widget/MsgBus;

.field public c:J

.field public d:Lׅ/ix1;

.field public e:Lcom/auris/widget/StateBus;

.field public f:Lcom/auris/widget/MsgBus;

.field public g:Lcom/auris/widget/MsgBus;

.field public h:Lcom/auris/widget/StateBus;

.field public i:Z

.field public j:Z

.field public final k:F

.field public final l:F

.field public final m:F

.field public final n:F

.field public o:Lׅ/xu0;

.field public p:I

.field public final q:F

.field public final r:F

.field public final s:F

.field public final t:I

.field public final u:I

.field public final v:I

.field public final w:I

.field public z:Z

.field public О:I

.field public С:I

.field public final о:Ljava/lang/Object;

.field public с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;)V
    .locals 8

    .line 1
    invoke-direct {p0, p1, p3}, Lׅ/j22;-><init>(Landroid/content/Context;Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lׅ/i22;->p:I

    .line 6
    .line 7
    new-instance v1, Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lׅ/i22;->о:Ljava/lang/Object;

    .line 13
    .line 14
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 15
    .line 16
    iput-object v1, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    iput-object v1, p0, Lׅ/i22;->b:Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    sget-object v2, Lׅ/ix1;->Н:Lׅ/yx0;

    .line 21
    .line 22
    iput-object v2, p0, Lׅ/i22;->d:Lׅ/ix1;

    .line 23
    .line 24
    sget-object v2, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 25
    .line 26
    iput-object v2, p0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 27
    .line 28
    iput-object v1, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 29
    .line 30
    iput-object v1, p0, Lׅ/i22;->g:Lcom/auris/widget/MsgBus;

    .line 31
    .line 32
    iput-object v2, p0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 33
    .line 34
    const/16 v1, 0xfa

    .line 35
    .line 36
    iput v1, p0, Lׅ/i22;->t:I

    .line 37
    .line 38
    iput v1, p0, Lׅ/i22;->u:I

    .line 39
    .line 40
    const/16 v2, 0x96

    .line 41
    .line 42
    iput v2, p0, Lׅ/i22;->v:I

    .line 43
    .line 44
    iput v1, p0, Lׅ/i22;->w:I

    .line 45
    .line 46
    iput v0, p0, Lׅ/i22;->D:I

    .line 47
    .line 48
    new-instance v0, Lׅ/ml0;

    .line 49
    .line 50
    invoke-direct {v0}, Lׅ/ml0;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lׅ/i22;->G:Lׅ/ml0;

    .line 54
    .line 55
    new-instance v3, Lׅ/py;

    .line 56
    .line 57
    const/4 v4, 0x4

    .line 58
    const/4 v5, 0x1

    .line 59
    invoke-direct {v3, v4, v5}, Lׅ/py;-><init>(IZ)V

    .line 60
    .line 61
    .line 62
    iput-object v3, p0, Lׅ/i22;->R:Lׅ/py;

    .line 63
    .line 64
    new-instance v3, Lׅ/g22;

    .line 65
    .line 66
    const/4 v6, 0x1

    .line 67
    invoke-direct {v3, p0, v6}, Lׅ/g22;-><init>(Lׅ/i22;I)V

    .line 68
    .line 69
    .line 70
    iput-object v3, p0, Lׅ/i22;->S:Lׅ/g22;

    .line 71
    .line 72
    sget-object v3, Lׅ/wa1;->N0:[I

    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    invoke-virtual {p1, p2, v3, v6, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const/4 v3, 0x3

    .line 80
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    int-to-float v3, v3

    .line 85
    const v7, 0x3a83126f    # 0.001f

    .line 86
    .line 87
    .line 88
    mul-float v3, v3, v7

    .line 89
    .line 90
    iput v3, p0, Lׅ/i22;->m:F

    .line 91
    .line 92
    invoke-virtual {p2, v6, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    int-to-float v3, v3

    .line 97
    mul-float v3, v3, v7

    .line 98
    .line 99
    iput v3, p0, Lׅ/i22;->k:F

    .line 100
    .line 101
    const/16 v3, 0xd

    .line 102
    .line 103
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    int-to-float v3, v3

    .line 108
    mul-float v3, v3, v7

    .line 109
    .line 110
    iput v3, p0, Lׅ/i22;->l:F

    .line 111
    .line 112
    invoke-virtual {p2, v5, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    int-to-float v3, v3

    .line 117
    mul-float v3, v3, v7

    .line 118
    .line 119
    iput v3, p0, Lׅ/i22;->n:F

    .line 120
    .line 121
    const/4 v3, 0x2

    .line 122
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    int-to-float v3, v3

    .line 127
    mul-float v3, v3, v7

    .line 128
    .line 129
    iput v3, p0, Lׅ/i22;->q:F

    .line 130
    .line 131
    invoke-virtual {p2, v4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    int-to-float v3, v3

    .line 136
    mul-float v3, v3, v7

    .line 137
    .line 138
    iput v3, p0, Lׅ/i22;->r:F

    .line 139
    .line 140
    const/4 v3, 0x5

    .line 141
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    int-to-float v3, v3

    .line 146
    mul-float v3, v3, v7

    .line 147
    .line 148
    iput v3, p0, Lׅ/i22;->s:F

    .line 149
    .line 150
    const/4 v3, 0x7

    .line 151
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    iput v3, p0, Lׅ/i22;->t:I

    .line 156
    .line 157
    const/16 v3, 0x8

    .line 158
    .line 159
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    iput v3, p0, Lׅ/i22;->u:I

    .line 164
    .line 165
    const/16 v3, 0x9

    .line 166
    .line 167
    invoke-virtual {p2, v3, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    iput v2, p0, Lׅ/i22;->v:I

    .line 172
    .line 173
    const/16 v2, 0xa

    .line 174
    .line 175
    invoke-virtual {p2, v2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    iput v1, p0, Lׅ/i22;->w:I

    .line 180
    .line 181
    const/16 v1, 0xb

    .line 182
    .line 183
    iget v2, v0, Lׅ/ml0;->В:I

    .line 184
    .line 185
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    iput v1, v0, Lׅ/ml0;->В:I

    .line 190
    .line 191
    const/16 v1, 0xc

    .line 192
    .line 193
    iget v2, v0, Lׅ/ml0;->B:I

    .line 194
    .line 195
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    iput v1, v0, Lׅ/ml0;->B:I

    .line 200
    .line 201
    const/16 v1, 0xe

    .line 202
    .line 203
    iget v2, v0, Lׅ/ml0;->А:I

    .line 204
    .line 205
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    iput v1, v0, Lׅ/ml0;->А:I

    .line 210
    .line 211
    const/16 v1, 0x10

    .line 212
    .line 213
    iget v2, v0, Lׅ/ml0;->A:I

    .line 214
    .line 215
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    iput v1, v0, Lׅ/ml0;->A:I

    .line 220
    .line 221
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 222
    .line 223
    const/16 v1, 0x1d

    .line 224
    .line 225
    if-lt v0, v1, :cond_0

    .line 226
    .line 227
    const/16 v0, 0xf

    .line 228
    .line 229
    invoke-virtual {p2, v0, v6}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    iput v0, p0, Lׅ/j22;->B:I

    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_0
    iput v6, p0, Lׅ/j22;->B:I

    .line 237
    .line 238
    :goto_0
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p0, p1}, Lׅ/i22;->К(Landroid/content/Context;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p3}, Landroid/view/View;->isAttachedToWindow()Z

    .line 245
    .line 246
    .line 247
    move-result p1

    .line 248
    if-eqz p1, :cond_1

    .line 249
    .line 250
    invoke-virtual {p0}, Lׅ/i22;->f()V

    .line 251
    .line 252
    .line 253
    :cond_1
    return-void
.end method


# virtual methods
.method public final A0(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final C()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/i22;->l(I)V

    .line 3
    .line 4
    .line 5
    const v1, 0x7f0d0053

    .line 6
    .line 7
    .line 8
    iput v1, p0, Lׅ/i22;->с:I

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lׅ/i22;->p(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1, v0, v0}, Lׅ/i22;->j(IIZ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final F(IZZ)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p3}, Lׅ/i22;->р(Z)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final H()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getWindowVisibility()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final K()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/j22;->А()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/i22;->S:Lׅ/g22;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lׅ/i22;->s:F

    .line 20
    .line 21
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 22
    .line 23
    mul-float v2, v2, v3

    .line 24
    .line 25
    float-to-int v2, v2

    .line 26
    sget-object v3, Lׅ/c40;->F:Lׅ/av1;

    .line 27
    .line 28
    iget v3, v3, Lׅ/qg0;->А:I

    .line 29
    .line 30
    add-int/2addr v2, v3

    .line 31
    int-to-long v2, v2

    .line 32
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final O(IIIZZ)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/j22;->H:Lׅ/do1;

    .line 2
    .line 3
    iget v1, v0, Lׅ/do1;->X:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-eqz p4, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lׅ/i22;->H()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_1

    .line 19
    .line 20
    const/4 v5, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v5, 0x0

    .line 23
    :goto_1
    iput p2, p0, Lׅ/i22;->с:I

    .line 24
    .line 25
    iget-object v6, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 26
    .line 27
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    const v6, 0x7f0d0030

    .line 31
    .line 32
    .line 33
    if-eqz v4, :cond_11

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    if-nez v5, :cond_2

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    const/4 v8, 0x0

    .line 40
    goto :goto_5

    .line 41
    :cond_2
    if-nez v1, :cond_3

    .line 42
    .line 43
    invoke-static {p1}, Lׅ/yz1;->y(I)Z

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    if-nez v8, :cond_4

    .line 48
    .line 49
    :cond_3
    if-nez p1, :cond_5

    .line 50
    .line 51
    invoke-static {v1}, Lׅ/yz1;->y(I)Z

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-eqz v8, :cond_5

    .line 56
    .line 57
    :cond_4
    iget v1, p0, Lׅ/i22;->m:F

    .line 58
    .line 59
    :goto_2
    move v8, v1

    .line 60
    goto :goto_5

    .line 61
    :cond_5
    if-eqz v1, :cond_6

    .line 62
    .line 63
    invoke-static {v1}, Lׅ/yz1;->y(I)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_7

    .line 68
    .line 69
    :cond_6
    invoke-static {p1}, Lׅ/yz1;->у(I)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-nez v8, :cond_d

    .line 74
    .line 75
    :cond_7
    if-eqz p1, :cond_8

    .line 76
    .line 77
    invoke-static {p1}, Lׅ/yz1;->y(I)Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_9

    .line 82
    .line 83
    :cond_8
    invoke-static {v1}, Lׅ/yz1;->у(I)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_9

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_9
    const v1, 0x7f0d0053

    .line 91
    .line 92
    .line 93
    if-ne p2, v1, :cond_a

    .line 94
    .line 95
    iget v1, p0, Lׅ/i22;->n:F

    .line 96
    .line 97
    invoke-static {v1}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    goto :goto_5

    .line 102
    :cond_a
    iget v8, p0, Lׅ/j22;->K:I

    .line 103
    .line 104
    if-ne v8, v1, :cond_c

    .line 105
    .line 106
    if-ne p1, v6, :cond_b

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_b
    iget v1, p0, Lׅ/i22;->q:F

    .line 110
    .line 111
    invoke-static {v1}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    goto :goto_5

    .line 116
    :cond_c
    :goto_3
    iget v1, p0, Lׅ/i22;->k:F

    .line 117
    .line 118
    invoke-static {v1}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    goto :goto_5

    .line 123
    :cond_d
    :goto_4
    iget v1, p0, Lׅ/i22;->s:F

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :goto_5
    if-eqz p5, :cond_e

    .line 127
    .line 128
    cmpl-float p5, v1, v7

    .line 129
    .line 130
    if-nez p5, :cond_e

    .line 131
    .line 132
    iget v1, p0, Lׅ/i22;->l:F

    .line 133
    .line 134
    invoke-static {v1}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    :cond_e
    if-eqz v5, :cond_f

    .line 139
    .line 140
    sget-boolean p5, Lׅ/i22;->T:Z

    .line 141
    .line 142
    if-nez p5, :cond_f

    .line 143
    .line 144
    sput-boolean v3, Lׅ/i22;->T:Z

    .line 145
    .line 146
    const p5, 0x3eb33333    # 0.35f

    .line 147
    .line 148
    .line 149
    add-float/2addr v8, p5

    .line 150
    :cond_f
    if-eqz v5, :cond_10

    .line 151
    .line 152
    cmpl-float p5, v1, v7

    .line 153
    .line 154
    if-eqz p5, :cond_10

    .line 155
    .line 156
    const/4 p5, 0x1

    .line 157
    goto :goto_6

    .line 158
    :cond_10
    const/4 p5, 0x0

    .line 159
    :goto_6
    invoke-virtual {v0, p1, v8, v2, p0}, Lׅ/do1;->X(IFZLׅ/sn1;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_11
    const/4 p5, 0x0

    .line 164
    :goto_7
    invoke-virtual {p0, p2, p3, p4}, Lׅ/i22;->j(IIZ)V

    .line 165
    .line 166
    .line 167
    if-eqz v4, :cond_16

    .line 168
    .line 169
    if-eqz p1, :cond_15

    .line 170
    .line 171
    const p2, 0x7f0d002c

    .line 172
    .line 173
    .line 174
    if-ne p1, p2, :cond_12

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_12
    if-ne p1, v6, :cond_13

    .line 178
    .line 179
    invoke-virtual {p0, p5}, Lׅ/i22;->d(Z)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_13
    const p2, 0x7f0d0031

    .line 184
    .line 185
    .line 186
    if-eq p1, p2, :cond_14

    .line 187
    .line 188
    const p2, 0x7f0d0032

    .line 189
    .line 190
    .line 191
    if-ne p1, p2, :cond_16

    .line 192
    .line 193
    :cond_14
    sget-object p1, Lׅ/c40;->f:Lׅ/xu1;

    .line 194
    .line 195
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 196
    .line 197
    if-nez p1, :cond_16

    .line 198
    .line 199
    invoke-virtual {p0, p5, v3}, Lׅ/i22;->n(ZZ)V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_15
    :goto_8
    invoke-virtual {p0, p5, v2}, Lׅ/i22;->n(ZZ)V

    .line 204
    .line 205
    .line 206
    :cond_16
    return-void
.end method

.method public final P(Landroid/content/Intent;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    sget-object v0, Lׅ/c40;->о:Lׅ/xu1;

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 8
    .line 9
    const v6, 0x7f0d0037

    .line 10
    .line 11
    .line 12
    iget-object v7, v1, Lׅ/j22;->y:Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 13
    .line 14
    const/4 v8, -0x1

    .line 15
    if-eqz v5, :cond_13

    .line 16
    .line 17
    const-string v2, "processed"

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    invoke-virtual {v5, v2, v9}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_13

    .line 25
    .line 26
    invoke-virtual {v5}, Landroid/content/Intent;->getFlags()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/high16 v4, 0x100000

    .line 31
    .line 32
    and-int/2addr v3, v4

    .line 33
    if-nez v3, :cond_13

    .line 34
    .line 35
    const/4 v10, 0x1

    .line 36
    invoke-virtual {v5, v2, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v7}, Landroid/app/Activity;->isFinishing()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_18

    .line 44
    .line 45
    invoke-virtual {v7}, Landroid/app/Activity;->isDestroyed()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    goto/16 :goto_b

    .line 52
    .line 53
    :cond_0
    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/high16 v12, 0x10000000

    .line 58
    .line 59
    const v13, 0x7f0d004e

    .line 60
    .line 61
    .line 62
    const v14, 0x7f0d0051

    .line 63
    .line 64
    .line 65
    const/4 v15, -0x2

    .line 66
    if-eqz v2, :cond_e

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    sparse-switch v3, :sswitch_data_0

    .line 73
    .line 74
    .line 75
    :goto_0
    const/4 v3, -0x1

    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :sswitch_0
    const-string v3, "com.auris.audioplayer.ACTION_SHOW_CURRENT"

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    const/4 v3, 0x7

    .line 88
    goto :goto_1

    .line 89
    :sswitch_1
    const-string v3, "com.auris.audioplayer.ACTION_OPEN_LIST_AND_PLAY"

    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-nez v3, :cond_2

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    const/4 v3, 0x6

    .line 99
    goto :goto_1

    .line 100
    :sswitch_2
    const-string v3, "android.media.action.MEDIA_PLAY_FROM_SEARCH"

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-nez v3, :cond_3

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    const/4 v3, 0x5

    .line 110
    goto :goto_1

    .line 111
    :sswitch_3
    const-string v3, "com.auris.audioplayer.ACTION_OPEN_LIBRARY"

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-nez v3, :cond_4

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    const/4 v3, 0x4

    .line 121
    goto :goto_1

    .line 122
    :sswitch_4
    const-string v3, "com.auris.audioplayer.ACTION_SHOW_LIST"

    .line 123
    .line 124
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-nez v3, :cond_5

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    const/4 v3, 0x3

    .line 132
    goto :goto_1

    .line 133
    :sswitch_5
    const-string v3, "com.auris.audioplayer.ACTION_OPEN_EQ"

    .line 134
    .line 135
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-nez v3, :cond_6

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_6
    const/4 v3, 0x2

    .line 143
    goto :goto_1

    .line 144
    :sswitch_6
    const-string v3, "android.intent.action.VIEW"

    .line 145
    .line 146
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-nez v3, :cond_7

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_7
    const/4 v3, 0x1

    .line 154
    goto :goto_1

    .line 155
    :sswitch_7
    const-string v3, "com.auris.audioplayer.ACTION_OPEN_MAIN"

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-nez v3, :cond_8

    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_8
    const/4 v3, 0x0

    .line 165
    :goto_1
    const v4, 0x7f0d03d3

    .line 166
    .line 167
    .line 168
    const/16 v10, 0xf

    .line 169
    .line 170
    const v11, 0x7f0d03d4

    .line 171
    .line 172
    .line 173
    packed-switch v3, :pswitch_data_0

    .line 174
    .line 175
    .line 176
    const-string v3, "SEARCH"

    .line 177
    .line 178
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eqz v2, :cond_e

    .line 183
    .line 184
    const-string v0, "query"

    .line 185
    .line 186
    invoke-virtual {v5, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    const v0, 0x7f0d015d

    .line 191
    .line 192
    .line 193
    invoke-static {v7, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    const/4 v3, 0x0

    .line 198
    const/high16 v4, 0x10000000

    .line 199
    .line 200
    const v2, 0x7f0d004f

    .line 201
    .line 202
    .line 203
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    iget v0, v1, Lׅ/i22;->p:I

    .line 207
    .line 208
    if-ne v0, v8, :cond_18

    .line 209
    .line 210
    invoke-virtual {v1, v15}, Lׅ/i22;->l(I)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :pswitch_0
    iget-object v0, v1, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 215
    .line 216
    const v2, 0x7f0d00a2

    .line 217
    .line 218
    .line 219
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    check-cast v0, Lׅ/z22;

    .line 224
    .line 225
    if-eqz v0, :cond_9

    .line 226
    .line 227
    invoke-virtual {v0, v9}, Lׅ/z22;->В(Z)Landroid/net/Uri$Builder;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    iget v3, v0, Lׅ/z22;->y:I

    .line 236
    .line 237
    iget-object v0, v1, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 238
    .line 239
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-static {v0, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    const v2, 0x7f0d0230

    .line 248
    .line 249
    .line 250
    const/high16 v4, 0x10000000

    .line 251
    .line 252
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_9
    iget-object v0, v1, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 257
    .line 258
    const/4 v3, 0x0

    .line 259
    const/high16 v4, 0x10000000

    .line 260
    .line 261
    const v2, 0x7f0d004d

    .line 262
    .line 263
    .line 264
    const/4 v5, 0x0

    .line 265
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :goto_2
    iget v0, v1, Lׅ/i22;->p:I

    .line 269
    .line 270
    if-ne v0, v8, :cond_18

    .line 271
    .line 272
    invoke-virtual {v1, v15}, Lׅ/i22;->l(I)V

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    :pswitch_1
    const/16 v16, 0x1

    .line 277
    .line 278
    goto :goto_4

    .line 279
    :pswitch_2
    invoke-static {v7, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    const/4 v3, 0x0

    .line 284
    const/4 v4, 0x0

    .line 285
    const v2, 0x7f0d0083

    .line 286
    .line 287
    .line 288
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    move-object/from16 v5, p1

    .line 292
    .line 293
    :goto_3
    const/4 v0, 0x0

    .line 294
    const/4 v2, 0x1

    .line 295
    goto/16 :goto_6

    .line 296
    .line 297
    :pswitch_3
    const/16 v16, 0x0

    .line 298
    .line 299
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    iget-object v0, v1, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 304
    .line 305
    const/4 v3, 0x0

    .line 306
    const v2, 0x7f0d03d3

    .line 307
    .line 308
    .line 309
    const/high16 v4, 0x10000000

    .line 310
    .line 311
    const v12, 0x7f0d03d3

    .line 312
    .line 313
    .line 314
    const v2, 0x7f0d004d

    .line 315
    .line 316
    .line 317
    move-object/from16 v12, p1

    .line 318
    .line 319
    const v13, 0x7f0d03d3

    .line 320
    .line 321
    .line 322
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    if-eqz v16, :cond_b

    .line 326
    .line 327
    iget-object v0, v1, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 328
    .line 329
    invoke-interface {v0, v11}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-eqz v0, :cond_a

    .line 334
    .line 335
    invoke-static {v7, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-interface {v0, v13, v10, v9, v12}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    goto :goto_5

    .line 343
    :cond_a
    iput-object v12, v1, Lׅ/i22;->Q:Landroid/content/Intent;

    .line 344
    .line 345
    :cond_b
    :goto_5
    iget v0, v1, Lׅ/i22;->p:I

    .line 346
    .line 347
    if-ne v0, v8, :cond_18

    .line 348
    .line 349
    invoke-virtual {v1, v15}, Lׅ/i22;->l(I)V

    .line 350
    .line 351
    .line 352
    return-void

    .line 353
    :pswitch_4
    move-object v12, v5

    .line 354
    const-string v0, "eqTab"

    .line 355
    .line 356
    invoke-virtual {v12, v0, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 357
    .line 358
    .line 359
    move-result v0

    .line 360
    invoke-virtual {v1, v14, v0, v9, v9}, Lׅ/i22;->a(IIIZ)V

    .line 361
    .line 362
    .line 363
    iget v0, v1, Lׅ/i22;->p:I

    .line 364
    .line 365
    if-ne v0, v8, :cond_18

    .line 366
    .line 367
    invoke-virtual {v1, v15}, Lׅ/i22;->l(I)V

    .line 368
    .line 369
    .line 370
    return-void

    .line 371
    :pswitch_5
    const v2, 0x7f0d03d3

    .line 372
    .line 373
    .line 374
    invoke-virtual {v5}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    if-eqz v3, :cond_e

    .line 379
    .line 380
    iget-object v0, v1, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 381
    .line 382
    invoke-interface {v0, v11}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 383
    .line 384
    .line 385
    move-result v0

    .line 386
    if-eqz v0, :cond_c

    .line 387
    .line 388
    invoke-static {v7, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    invoke-interface {v0, v2, v10, v9, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    goto :goto_3

    .line 396
    :cond_c
    iput-object v5, v1, Lׅ/i22;->Q:Landroid/content/Intent;

    .line 397
    .line 398
    goto :goto_3

    .line 399
    :pswitch_6
    iget v0, v1, Lׅ/i22;->p:I

    .line 400
    .line 401
    if-ne v0, v8, :cond_d

    .line 402
    .line 403
    invoke-virtual {v1}, Lׅ/i22;->C()V

    .line 404
    .line 405
    .line 406
    goto :goto_3

    .line 407
    :cond_d
    invoke-virtual {v1, v13, v9, v12, v9}, Lׅ/i22;->a(IIIZ)V

    .line 408
    .line 409
    .line 410
    return-void

    .line 411
    :cond_e
    const/4 v2, 0x0

    .line 412
    :goto_6
    if-nez v2, :cond_13

    .line 413
    .line 414
    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    if-eqz v2, :cond_13

    .line 419
    .line 420
    invoke-virtual {v2}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v2

    .line 424
    if-eqz v2, :cond_13

    .line 425
    .line 426
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 427
    .line 428
    .line 429
    move-result v3

    .line 430
    sparse-switch v3, :sswitch_data_1

    .line 431
    .line 432
    .line 433
    :goto_7
    const/4 v10, -0x1

    .line 434
    goto :goto_8

    .line 435
    :sswitch_8
    const-string v3, "com.auris.audioplayer.PlayerUIActivity"

    .line 436
    .line 437
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v2

    .line 441
    if-nez v2, :cond_f

    .line 442
    .line 443
    goto :goto_7

    .line 444
    :cond_f
    const/4 v10, 0x2

    .line 445
    goto :goto_8

    .line 446
    :sswitch_9
    const-string v3, "com.auris.audioplayer.PlayListActivity"

    .line 447
    .line 448
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    if-nez v2, :cond_10

    .line 453
    .line 454
    goto :goto_7

    .line 455
    :cond_10
    const/4 v10, 0x1

    .line 456
    goto :goto_8

    .line 457
    :sswitch_a
    const-string v3, "com.auris.audioplayer.EqActivity"

    .line 458
    .line 459
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-nez v2, :cond_11

    .line 464
    .line 465
    goto :goto_7

    .line 466
    :cond_11
    const/4 v10, 0x0

    .line 467
    :goto_8
    packed-switch v10, :pswitch_data_1

    .line 468
    .line 469
    .line 470
    goto :goto_9

    .line 471
    :pswitch_7
    iget v0, v1, Lׅ/i22;->p:I

    .line 472
    .line 473
    if-ne v0, v8, :cond_12

    .line 474
    .line 475
    invoke-virtual {v1}, Lׅ/i22;->C()V

    .line 476
    .line 477
    .line 478
    const/4 v0, 0x0

    .line 479
    goto :goto_9

    .line 480
    :cond_12
    invoke-virtual {v1, v13, v9, v12, v9}, Lׅ/i22;->a(IIIZ)V

    .line 481
    .line 482
    .line 483
    return-void

    .line 484
    :pswitch_8
    iget-object v0, v1, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 485
    .line 486
    const/high16 v4, 0x10000000

    .line 487
    .line 488
    const/4 v5, 0x0

    .line 489
    const v2, 0x7f0d004d

    .line 490
    .line 491
    .line 492
    const/4 v3, 0x0

    .line 493
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 494
    .line 495
    .line 496
    iget v0, v1, Lׅ/i22;->p:I

    .line 497
    .line 498
    if-ne v0, v8, :cond_18

    .line 499
    .line 500
    invoke-virtual {v1, v15}, Lׅ/i22;->l(I)V

    .line 501
    .line 502
    .line 503
    return-void

    .line 504
    :pswitch_9
    invoke-virtual {v1, v14, v8, v9, v9}, Lׅ/i22;->a(IIIZ)V

    .line 505
    .line 506
    .line 507
    iget v0, v1, Lׅ/i22;->p:I

    .line 508
    .line 509
    if-ne v0, v8, :cond_18

    .line 510
    .line 511
    invoke-virtual {v1, v15}, Lׅ/i22;->l(I)V

    .line 512
    .line 513
    .line 514
    return-void

    .line 515
    :cond_13
    :goto_9
    iget v2, v1, Lׅ/i22;->p:I

    .line 516
    .line 517
    if-ne v2, v8, :cond_18

    .line 518
    .line 519
    iget-object v2, v1, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 520
    .line 521
    sget-object v3, Lׅ/b40;->e2:Lׅ/xu1;

    .line 522
    .line 523
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 524
    .line 525
    if-nez v3, :cond_14

    .line 526
    .line 527
    goto :goto_a

    .line 528
    :cond_14
    const v3, 0x7f0d00bd

    .line 529
    .line 530
    .line 531
    invoke-interface {v2, v3}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    if-eqz v2, :cond_16

    .line 536
    .line 537
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 538
    .line 539
    .line 540
    move-result v3

    .line 541
    if-nez v3, :cond_15

    .line 542
    .line 543
    goto :goto_a

    .line 544
    :cond_15
    sget-object v3, Lׅ/mo;->А:Ljava/lang/String;

    .line 545
    .line 546
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    move-result v3

    .line 550
    if-nez v3, :cond_16

    .line 551
    .line 552
    sput-object v2, Lׅ/mo;->А:Ljava/lang/String;

    .line 553
    .line 554
    invoke-static {v7, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 555
    .line 556
    .line 557
    move-result-object v8

    .line 558
    const/4 v12, 0x0

    .line 559
    const/4 v13, 0x0

    .line 560
    sget-object v9, Lׅ/mo;->В:Lׅ/mo;

    .line 561
    .line 562
    const v10, 0x7f0d0515

    .line 563
    .line 564
    .line 565
    const/4 v11, 0x0

    .line 566
    invoke-interface/range {v8 .. v13}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 567
    .line 568
    .line 569
    :cond_16
    :goto_a
    if-eqz v0, :cond_17

    .line 570
    .line 571
    iget-object v0, v1, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 572
    .line 573
    const/high16 v4, 0x10000000

    .line 574
    .line 575
    const/4 v5, 0x0

    .line 576
    const v2, 0x7f0d004d

    .line 577
    .line 578
    .line 579
    const/4 v3, 0x0

    .line 580
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    return-void

    .line 584
    :cond_17
    invoke-virtual/range {p0 .. p0}, Lׅ/i22;->C()V

    .line 585
    .line 586
    .line 587
    :cond_18
    :goto_b
    return-void

    .line 588
    nop

    .line 589
    :sswitch_data_0
    .sparse-switch
        -0x613d3a96 -> :sswitch_7
        -0x45ed2f16 -> :sswitch_6
        -0x45a0f763 -> :sswitch_5
        -0x2edb4c84 -> :sswitch_4
        0x41bff4a -> :sswitch_3
        0x2484ac9c -> :sswitch_2
        0x5cc6e2ac -> :sswitch_1
        0x7646e9bb -> :sswitch_0
    .end sparse-switch

    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    :sswitch_data_1
    .sparse-switch
        -0x412b9ea0 -> :sswitch_a
        -0x15cc531a -> :sswitch_9
        0x5e7d3529 -> :sswitch_8
    .end sparse-switch

    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch
.end method

.method public final synthetic T(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic V(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final a(IIIZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/i22;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lׅ/i22;->с(III)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p3, p0, Lׅ/j22;->y:Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/auris/widget/app/BasePowerWidgetActivity;->isActivityResumed()Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-nez p3, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p4}, Lׅ/i22;->i(IIZ)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final b(IZ)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/16 v1, 0xa

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_0
    if-eq p1, v2, :cond_6

    .line 17
    .line 18
    invoke-virtual {p0}, Lׅ/i22;->Н()V

    .line 19
    .line 20
    .line 21
    :pswitch_1
    invoke-virtual {p0, p1, v3, p2}, Lׅ/i22;->О(IZZ)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const/4 v3, 0x1

    .line 26
    :cond_1
    :pswitch_2
    sget-object v0, Lׅ/c40;->e:Lׅ/av1;

    .line 27
    .line 28
    iget v0, v0, Lׅ/qg0;->А:I

    .line 29
    .line 30
    if-eqz v0, :cond_6

    .line 31
    .line 32
    sget-object v0, Lׅ/c40;->f:Lׅ/xu1;

    .line 33
    .line 34
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 35
    .line 36
    if-eqz v0, :cond_6

    .line 37
    .line 38
    if-ne p1, v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, p2}, Lׅ/i22;->q(Z)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    if-eqz v3, :cond_3

    .line 45
    .line 46
    sget-object p1, Lׅ/c40;->h0:Lׅ/xu1;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 49
    .line 50
    if-nez p1, :cond_4

    .line 51
    .line 52
    :cond_3
    if-nez v3, :cond_5

    .line 53
    .line 54
    sget-object p1, Lׅ/c40;->i0:Lׅ/xu1;

    .line 55
    .line 56
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 57
    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    :cond_4
    invoke-virtual {p0, p2}, Lׅ/i22;->e(Z)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_5
    invoke-virtual {p0, p2}, Lׅ/i22;->d(Z)V

    .line 65
    .line 66
    .line 67
    :cond_6
    :goto_0
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method public final c()V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/i22;->o:Lׅ/xu0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget v2, p0, Lׅ/i22;->v:I

    .line 9
    .line 10
    invoke-static {v2}, Lcom/auris/widget/player/AnimTimeHelper;->В(I)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    invoke-interface {v0, v2, v1}, Lׅ/xu0;->B(IZ)V

    .line 17
    .line 18
    .line 19
    iget-object v3, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget p1, p0, Lׅ/i22;->t:I

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auris/widget/player/AnimTimeHelper;->В(I)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    move v7, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v7, 0x0

    .line 32
    :goto_1
    const/4 v8, 0x0

    .line 33
    const v5, 0x7f0d017c

    .line 34
    .line 35
    .line 36
    const/4 v6, 0x1

    .line 37
    move-object v4, p0

    .line 38
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final e(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i22;->o:Lׅ/xu0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget p1, p0, Lׅ/i22;->v:I

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auris/widget/player/AnimTimeHelper;->В(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    invoke-interface {v0, p1, v1}, Lׅ/xu0;->B(IZ)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0}, Lׅ/j22;->х()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final e0(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 4
    .line 5
    sget-object v2, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 6
    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lׅ/i22;->К(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    const v0, 0x7f0d0018

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lׅ/xu0;

    .line 24
    .line 25
    iput-object v0, p0, Lׅ/i22;->o:Lׅ/xu0;

    .line 26
    .line 27
    const v0, 0x7f0d0209

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lׅ/i22;->C:Landroid/view/View;

    .line 35
    .line 36
    iget-object v0, p0, Lׅ/i22;->d:Lׅ/ix1;

    .line 37
    .line 38
    const v3, 0x7f0d0208

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, v3}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 46
    .line 47
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 52
    .line 53
    if-eq v0, v2, :cond_1

    .line 54
    .line 55
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 59
    .line 60
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lׅ/i22;->b:Lcom/auris/widget/MsgBus;

    .line 64
    .line 65
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lׅ/i22;->g:Lcom/auris/widget/MsgBus;

    .line 69
    .line 70
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lׅ/i22;->m()V

    .line 74
    .line 75
    .line 76
    const/4 v0, 0x1

    .line 77
    iput-boolean v0, p0, Lׅ/i22;->i:Z

    .line 78
    .line 79
    iget-object v0, p0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 80
    .line 81
    const v2, 0x7f0d00a0

    .line 82
    .line 83
    .line 84
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    new-instance v0, Lׅ/g22;

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    invoke-direct {v0, p0, v2}, Lׅ/g22;-><init>(Lׅ/i22;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 97
    .line 98
    .line 99
    :cond_2
    sget-boolean v0, Lׅ/ac;->Р:Z

    .line 100
    .line 101
    iget-object v0, p0, Lׅ/j22;->y:Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 102
    .line 103
    invoke-static {v0}, Lׅ/uh;->k(Landroid/content/Context;)Lׅ/ac;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p0, Lׅ/i22;->L:Lׅ/ac;

    .line 108
    .line 109
    return-void
.end method

.method public final g()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/j22;->А()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 8
    .line 9
    const v1, 0x7f0d016a

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final synthetic g0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final getBooleanState(I)Z
    .locals 7

    .line 1
    const v0, 0x7f0d0087

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/j22;->А()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    const v0, 0x7f0d0089

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/i22;->g()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_1
    const v0, 0x7f0d03d2

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne p1, v0, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, Lׅ/j22;->H:Lׅ/do1;

    .line 28
    .line 29
    iget v0, p1, Lׅ/do1;->B:I

    .line 30
    .line 31
    if-eqz v0, :cond_7

    .line 32
    .line 33
    iget v0, p1, Lׅ/do1;->X:I

    .line 34
    .line 35
    iget p1, p1, Lׅ/do1;->x:I

    .line 36
    .line 37
    if-eq v0, p1, :cond_7

    .line 38
    .line 39
    invoke-static {v0}, Lׅ/yz1;->x(I)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_6

    .line 44
    .line 45
    invoke-static {p1}, Lׅ/yz1;->x(I)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_2
    const v0, 0x7f0d06d0

    .line 51
    .line 52
    .line 53
    const v2, 0x7f0d0055

    .line 54
    .line 55
    .line 56
    if-ne p1, v0, :cond_4

    .line 57
    .line 58
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 59
    .line 60
    .line 61
    move-result-wide v3

    .line 62
    iget-wide v5, p0, Lׅ/i22;->c:J

    .line 63
    .line 64
    sub-long/2addr v3, v5

    .line 65
    const-wide/16 v5, 0x10

    .line 66
    .line 67
    cmp-long p1, v3, v5

    .line 68
    .line 69
    if-lez p1, :cond_3

    .line 70
    .line 71
    iget p1, p0, Lׅ/j22;->K:I

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget p1, p0, Lׅ/i22;->С:I

    .line 75
    .line 76
    :goto_0
    if-eq p1, v2, :cond_7

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    const v0, 0x7f0d0794

    .line 80
    .line 81
    .line 82
    if-ne p1, v0, :cond_5

    .line 83
    .line 84
    iget p1, p0, Lׅ/j22;->K:I

    .line 85
    .line 86
    if-ne p1, v2, :cond_7

    .line 87
    .line 88
    sget-object p1, Lׅ/c40;->o:Lׅ/pg0;

    .line 89
    .line 90
    iget p1, p1, Lׅ/qg0;->А:I

    .line 91
    .line 92
    if-ne p1, v1, :cond_7

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    invoke-virtual {p0, p1}, Lׅ/j22;->B(I)Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_7

    .line 100
    .line 101
    :cond_6
    :goto_1
    return v1

    .line 102
    :cond_7
    const/4 p1, 0x0

    .line 103
    return p1
.end method

.method public final getFloatState(I)F
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getIntState(I)I
    .locals 2

    .line 1
    const v0, 0x7f0d0038

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget p1, p0, Lׅ/j22;->K:I

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d0039

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget p1, p0, Lׅ/i22;->С:I

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const v0, 0x7f0d04e2

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    iget p1, p0, Lׅ/i22;->с:I

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    const v0, 0x7f0d0086

    .line 26
    .line 27
    .line 28
    if-ne p1, v0, :cond_3

    .line 29
    .line 30
    sget-object p1, Lׅ/c40;->e:Lׅ/av1;

    .line 31
    .line 32
    iget p1, p1, Lׅ/qg0;->А:I

    .line 33
    .line 34
    return p1

    .line 35
    :cond_3
    const v0, 0x7f0d0088

    .line 36
    .line 37
    .line 38
    if-ne p1, v0, :cond_4

    .line 39
    .line 40
    sget-object p1, Lׅ/c40;->o:Lׅ/pg0;

    .line 41
    .line 42
    iget p1, p1, Lׅ/qg0;->А:I

    .line 43
    .line 44
    return p1

    .line 45
    :cond_4
    const v0, 0x7f0d0087

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    if-ne p1, v0, :cond_5

    .line 50
    .line 51
    iget-object p1, p0, Lׅ/j22;->P:Lׅ/oy;

    .line 52
    .line 53
    iget v0, p1, Lׅ/oy;->A:I

    .line 54
    .line 55
    if-lez v0, :cond_5

    .line 56
    .line 57
    iget-object p1, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, [Lׅ/h22;

    .line 60
    .line 61
    add-int/lit8 v0, v0, -0x1

    .line 62
    .line 63
    aget-object p1, p1, v0

    .line 64
    .line 65
    iget p1, p1, Lׅ/h22;->В:I

    .line 66
    .line 67
    return p1

    .line 68
    :cond_5
    return v1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 2

    .line 1
    const v0, 0x7f0d008a

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/i22;->G:Lׅ/ml0;

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    const v0, 0x7f0d06dc

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    sget-object p1, Lׅ/c40;->p0:Lׅ/dy1;

    .line 15
    .line 16
    sget-object v0, Lׅ/c40;->K:[Lkotlin/reflect/KProperty;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aget-object v0, v0, v1

    .line 20
    .line 21
    iget-object p1, p1, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    return-object p1
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    const v0, 0x7f0d015d

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final getStateMsgBus()Lcom/auris/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final h()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/j22;->x:Lׅ/sb0;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/sb0;->X:Lcom/auris/widget/player/HelpLayout;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const v1, 0x7f0d0053

    .line 21
    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/sb0;->p:Z

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {p0, v1, v2, v0}, Lׅ/j22;->В(IZZ)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final i(IIZ)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lׅ/j22;->А()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const v2, 0x7f0d005a

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v1, p0

    .line 16
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 20
    .line 21
    const v2, 0x7f0d016a

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const v2, 0x7f0d017b

    .line 35
    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    move-object v1, p0

    .line 39
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-virtual {p0}, Lׅ/i22;->g()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    if-nez p3, :cond_6

    .line 50
    .line 51
    const v0, 0x7f0d0052

    .line 52
    .line 53
    .line 54
    if-ne p1, v0, :cond_3

    .line 55
    .line 56
    const v0, 0x7f0d004d

    .line 57
    .line 58
    .line 59
    const v4, 0x7f0d004d

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    const v0, 0x7f0d0628

    .line 64
    .line 65
    .line 66
    if-ne p1, v0, :cond_4

    .line 67
    .line 68
    const v0, 0x7f0d053c

    .line 69
    .line 70
    .line 71
    const v4, 0x7f0d053c

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    const v0, 0x7f0d0054

    .line 76
    .line 77
    .line 78
    if-ne p1, v0, :cond_5

    .line 79
    .line 80
    const v0, 0x7f0d004f

    .line 81
    .line 82
    .line 83
    const v4, 0x7f0d004f

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_5
    move v4, p1

    .line 88
    :goto_0
    iget-object v2, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 89
    .line 90
    const/high16 v6, 0x10000000

    .line 91
    .line 92
    iget-object v7, p0, Lׅ/i22;->о:Ljava/lang/Object;

    .line 93
    .line 94
    const/4 v3, 0x0

    .line 95
    move v5, p2

    .line 96
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_6
    :goto_1
    return-void
.end method

.method public final j(IIZ)V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/j22;->K:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_5

    .line 4
    .line 5
    iput v0, p0, Lׅ/i22;->С:I

    .line 6
    .line 7
    iput p1, p0, Lׅ/j22;->K:I

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lׅ/i22;->c:J

    .line 14
    .line 15
    const v0, 0x7f0d0052

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    const v0, 0x7f0d0628

    .line 22
    .line 23
    .line 24
    if-eq p1, v0, :cond_0

    .line 25
    .line 26
    const v0, 0x7f0d0054

    .line 27
    .line 28
    .line 29
    if-ne p1, v0, :cond_1

    .line 30
    .line 31
    :cond_0
    sget-object v0, Lׅ/c40;->о:Lׅ/xu1;

    .line 32
    .line 33
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    :cond_1
    iget-object v2, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 38
    .line 39
    if-eqz p3, :cond_2

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/high16 p3, 0x10000000

    .line 44
    .line 45
    const/high16 v6, 0x10000000

    .line 46
    .line 47
    :goto_0
    const/4 v7, 0x0

    .line 48
    move-object v3, p0

    .line 49
    move v4, p1

    .line 50
    move v5, p2

    .line 51
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move-object v3, p0

    .line 56
    :goto_1
    iget-object p1, v3, Lׅ/j22;->x:Lׅ/sb0;

    .line 57
    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v1, v1, v1}, Lׅ/j22;->В(IZZ)V

    .line 61
    .line 62
    .line 63
    :cond_4
    return-void

    .line 64
    :cond_5
    move-object v3, p0

    .line 65
    return-void
.end method

.method public final k(IZ)V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    if-eq v0, v2, :cond_0

    .line 8
    .line 9
    const/4 v3, 0x3

    .line 10
    if-eq v0, v3, :cond_0

    .line 11
    .line 12
    const/4 v3, 0x4

    .line 13
    if-eq v0, v3, :cond_0

    .line 14
    .line 15
    const/16 v3, 0x8

    .line 16
    .line 17
    if-eq v0, v3, :cond_0

    .line 18
    .line 19
    const/16 v3, 0x9

    .line 20
    .line 21
    if-eq v0, v3, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x1

    .line 26
    :goto_0
    iget-object v3, p0, Lׅ/i22;->R:Lׅ/py;

    .line 27
    .line 28
    if-eqz p2, :cond_3

    .line 29
    .line 30
    iget p2, v3, Lׅ/py;->B:I

    .line 31
    .line 32
    sub-int/2addr p2, v2

    .line 33
    iget-object v1, v3, Lׅ/py;->В:[I

    .line 34
    .line 35
    :goto_1
    if-ltz p2, :cond_2

    .line 36
    .line 37
    add-int/lit8 v2, p2, -0x1

    .line 38
    .line 39
    aget p2, v1, p2

    .line 40
    .line 41
    if-ne p2, p1, :cond_1

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_1
    move p2, v2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-virtual {v3, p1}, Lׅ/py;->В(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    iget-object p2, v3, Lׅ/py;->В:[I

    .line 51
    .line 52
    iget v2, v3, Lׅ/py;->B:I

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    :goto_2
    if-ge v4, v2, :cond_5

    .line 56
    .line 57
    aget v5, p2, v4

    .line 58
    .line 59
    if-ne v5, p1, :cond_4

    .line 60
    .line 61
    aput v1, p2, v4

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Lׅ/py;->А(I)V

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    :goto_3
    iget-object p1, v3, Lׅ/py;->В:[I

    .line 71
    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    iget p2, p0, Lׅ/i22;->r:F

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_6
    const/4 p2, 0x0

    .line 78
    :goto_4
    const/4 v0, 0x0

    .line 79
    iget-object v1, p0, Lׅ/j22;->H:Lׅ/do1;

    .line 80
    .line 81
    invoke-virtual {v1, p1, p2, v0}, Lׅ/do1;->y([IFLׅ/X;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final l(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/i22;->С()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/j22;->H:Lׅ/do1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/do1;->X:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const v2, 0x7f0d002e

    .line 7
    .line 8
    .line 9
    if-ne v0, v2, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    sget-object v3, Lׅ/c40;->v:Lׅ/av1;

    .line 15
    .line 16
    iget v3, v3, Lׅ/qg0;->А:I

    .line 17
    .line 18
    int-to-float v3, v3

    .line 19
    const/high16 v4, 0x42c80000    # 100.0f

    .line 20
    .line 21
    div-float/2addr v3, v4

    .line 22
    sget-object v5, Lׅ/c40;->u:Lׅ/av1;

    .line 23
    .line 24
    iget v5, v5, Lׅ/qg0;->А:I

    .line 25
    .line 26
    int-to-float v5, v5

    .line 27
    div-float/2addr v5, v4

    .line 28
    iget-object v4, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 29
    .line 30
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    :goto_1
    if-ge v1, v6, :cond_6

    .line 35
    .line 36
    invoke-virtual {v4, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    const v8, 0x7f0d0136

    .line 41
    .line 42
    .line 43
    invoke-virtual {v7, v8}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    instance-of v9, v8, Ljava/lang/ref/WeakReference;

    .line 48
    .line 49
    if-eqz v9, :cond_1

    .line 50
    .line 51
    check-cast v8, Ljava/lang/ref/WeakReference;

    .line 52
    .line 53
    invoke-virtual {v8}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    check-cast v8, Lcom/auris/widget/base/LoadableBehavior;

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_1
    const/4 v8, 0x0

    .line 61
    :goto_2
    instance-of v8, v8, Lcom/auris/widget/player/LoadableDraggableButtonsBehavior;

    .line 62
    .line 63
    if-eqz v8, :cond_2

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_2
    invoke-virtual {v7}, Landroid/view/View;->getId()I

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    const v9, 0x7f0d02e5

    .line 71
    .line 72
    .line 73
    if-ne v8, v9, :cond_3

    .line 74
    .line 75
    move v8, v3

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    const v9, 0x7f0d0208

    .line 78
    .line 79
    .line 80
    if-ne v8, v9, :cond_4

    .line 81
    .line 82
    sget-object v8, Lׅ/c40;->w:Lׅ/zu1;

    .line 83
    .line 84
    iget v8, v8, Lׅ/t50;->А:F

    .line 85
    .line 86
    const/4 v9, 0x0

    .line 87
    const/high16 v10, 0x3f800000    # 1.0f

    .line 88
    .line 89
    invoke-static {v8, v9, v10}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move v8, v5

    .line 95
    :goto_3
    invoke-virtual {v7, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    check-cast v9, Lׅ/zn1;

    .line 100
    .line 101
    if-eqz v9, :cond_5

    .line 102
    .line 103
    iput v8, v9, Lׅ/zn1;->K:F

    .line 104
    .line 105
    iget v10, v9, Lׅ/zn1;->A:I

    .line 106
    .line 107
    or-int/lit16 v10, v10, 0x100

    .line 108
    .line 109
    iput v10, v9, Lׅ/zn1;->A:I

    .line 110
    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    invoke-virtual {v7, v8}, Landroid/view/View;->setAlpha(F)V

    .line 114
    .line 115
    .line 116
    :cond_5
    :goto_4
    add-int/lit8 v1, v1, 0x1

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    return-void
.end method

.method public final n(ZZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/i22;->o:Lׅ/xu0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget p1, p0, Lׅ/i22;->w:I

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auris/widget/player/AnimTimeHelper;->В(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    move v6, p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v6, 0x0

    .line 17
    :goto_0
    invoke-interface {v0, v6, v1}, Lׅ/xu0;->B(IZ)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    const/4 v5, 0x2

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v5, 0x0

    .line 28
    :goto_1
    const/4 v7, 0x0

    .line 29
    const v4, 0x7f0d017c

    .line 30
    .line 31
    .line 32
    move-object v3, p0

    .line 33
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public final o(IZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/j22;->H:Lׅ/do1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/do1;->X:I

    .line 4
    .line 5
    const v1, 0x7f0d0030

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Lׅ/yz1;->x(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0, p2}, Lׅ/i22;->q(Z)V

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v4, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    const v3, 0x7f0d0053

    .line 22
    .line 23
    .line 24
    move-object v1, p0

    .line 25
    move v2, p1

    .line 26
    move v5, p2

    .line 27
    invoke-virtual/range {v1 .. v6}, Lׅ/i22;->O(IIIZZ)V

    .line 28
    .line 29
    .line 30
    iget-object p1, v1, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 31
    .line 32
    invoke-static {p1}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    iput-object v1, p1, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 39
    .line 40
    :cond_2
    sget-object p1, Lׅ/c40;->I:Lׅ/ti0;

    .line 41
    .line 42
    iget p1, p1, Lׅ/qg0;->А:I

    .line 43
    .line 44
    and-int/lit8 p1, p1, 0x10

    .line 45
    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    iget-object p1, v1, Lׅ/j22;->x:Lׅ/sb0;

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    iget-object p1, p1, Lׅ/sb0;->X:Lcom/auris/widget/player/HelpLayout;

    .line 53
    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    return-void

    .line 58
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 59
    invoke-virtual {p0, p1, p1, p1}, Lׅ/j22;->В(IZZ)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move/from16 v3, p3

    .line 6
    .line 7
    move/from16 v2, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    const v5, 0x7f0d012d

    .line 12
    .line 13
    .line 14
    const/4 v6, 0x3

    .line 15
    const/4 v7, 0x5

    .line 16
    const/16 v8, 0xa

    .line 17
    .line 18
    const/4 v9, 0x7

    .line 19
    const v10, 0x7f0d00a7

    .line 20
    .line 21
    .line 22
    const/4 v11, 0x4

    .line 23
    const/4 v12, 0x2

    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x1

    .line 26
    if-ne v1, v5, :cond_6

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/i22;->m()V

    .line 29
    .line 30
    .line 31
    sget-object v1, Lׅ/c40;->f:Lׅ/xu1;

    .line 32
    .line 33
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 34
    .line 35
    sget-object v2, Lׅ/c40;->e:Lׅ/av1;

    .line 36
    .line 37
    iget v2, v2, Lׅ/qg0;->А:I

    .line 38
    .line 39
    iget v3, v0, Lׅ/i22;->p:I

    .line 40
    .line 41
    if-eq v3, v6, :cond_1

    .line 42
    .line 43
    if-eq v3, v11, :cond_1

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    if-eq v3, v7, :cond_0

    .line 48
    .line 49
    if-eq v3, v8, :cond_0

    .line 50
    .line 51
    if-ne v3, v9, :cond_2

    .line 52
    .line 53
    :cond_0
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget-object v3, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 56
    .line 57
    invoke-interface {v3, v10}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-ne v3, v14, :cond_2

    .line 62
    .line 63
    :cond_1
    invoke-virtual {v0, v13}, Lׅ/i22;->q(Z)V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget v3, v0, Lׅ/i22;->p:I

    .line 67
    .line 68
    if-eq v3, v12, :cond_5

    .line 69
    .line 70
    if-ne v3, v6, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    if-eqz v1, :cond_75

    .line 74
    .line 75
    if-eq v3, v7, :cond_4

    .line 76
    .line 77
    if-eq v3, v8, :cond_4

    .line 78
    .line 79
    if-ne v3, v9, :cond_75

    .line 80
    .line 81
    :cond_4
    if-eqz v2, :cond_75

    .line 82
    .line 83
    invoke-virtual {v0, v13}, Lׅ/i22;->р(Z)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    :goto_0
    invoke-virtual {v0, v11}, Lׅ/i22;->l(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v14, v14}, Lׅ/i22;->r(ZZ)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Lׅ/i22;->о()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Lׅ/i22;->K()V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_6
    const v5, 0x7f0d00f0

    .line 101
    .line 102
    .line 103
    if-ne v1, v5, :cond_7

    .line 104
    .line 105
    move-object v1, v4

    .line 106
    check-cast v1, Landroid/view/View;

    .line 107
    .line 108
    iput-object v1, v0, Lׅ/i22;->I:Landroid/view/View;

    .line 109
    .line 110
    return-void

    .line 111
    :cond_7
    const v5, 0x7f0d005b

    .line 112
    .line 113
    .line 114
    const/high16 v15, 0x10000000

    .line 115
    .line 116
    if-ne v1, v5, :cond_b

    .line 117
    .line 118
    and-int v1, v2, v15

    .line 119
    .line 120
    if-nez v1, :cond_8

    .line 121
    .line 122
    const/4 v6, 0x1

    .line 123
    goto :goto_1

    .line 124
    :cond_8
    const/4 v6, 0x0

    .line 125
    :goto_1
    if-ltz v3, :cond_75

    .line 126
    .line 127
    if-gt v3, v12, :cond_75

    .line 128
    .line 129
    sget-object v1, Lׅ/c40;->e:Lׅ/av1;

    .line 130
    .line 131
    iget v2, v1, Lׅ/qg0;->А:I

    .line 132
    .line 133
    if-eq v3, v2, :cond_9

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Lׅ/qg0;->у(I)V

    .line 136
    .line 137
    .line 138
    iput-boolean v14, v0, Lׅ/i22;->N:Z

    .line 139
    .line 140
    move-object v1, v0

    .line 141
    iget-object v0, v1, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 142
    .line 143
    const/4 v4, 0x0

    .line 144
    const/4 v5, 0x0

    .line 145
    const v2, 0x7f0d008b

    .line 146
    .line 147
    .line 148
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    move-object v0, v1

    .line 152
    :cond_9
    iget-object v1, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 153
    .line 154
    invoke-interface {v1, v10}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-ne v1, v14, :cond_75

    .line 159
    .line 160
    iget v2, v0, Lׅ/i22;->p:I

    .line 161
    .line 162
    packed-switch v2, :pswitch_data_0

    .line 163
    .line 164
    .line 165
    goto/16 :goto_26

    .line 166
    .line 167
    :pswitch_0
    if-nez v3, :cond_a

    .line 168
    .line 169
    invoke-virtual {v0}, Lׅ/i22;->Н()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1, v13, v6}, Lׅ/i22;->О(IZZ)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_a
    packed-switch v2, :pswitch_data_1

    .line 177
    .line 178
    .line 179
    goto/16 :goto_26

    .line 180
    .line 181
    :pswitch_1
    invoke-virtual {v0, v13}, Lׅ/i22;->q(Z)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :pswitch_2
    const/4 v13, 0x1

    .line 186
    :pswitch_3
    invoke-virtual {v0, v1, v13, v6}, Lׅ/i22;->О(IZZ)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_b
    const v5, 0x7f0d0058

    .line 191
    .line 192
    .line 193
    const/high16 p1, 0x10000000

    .line 194
    .line 195
    iget-object v15, v0, Lׅ/j22;->р:Lׅ/o2;

    .line 196
    .line 197
    iget-object v6, v0, Lׅ/j22;->P:Lׅ/oy;

    .line 198
    .line 199
    const/4 v12, -0x1

    .line 200
    if-ne v1, v5, :cond_11

    .line 201
    .line 202
    and-int/lit8 v1, v2, 0x1

    .line 203
    .line 204
    if-eqz v1, :cond_c

    .line 205
    .line 206
    const/4 v1, 0x1

    .line 207
    goto :goto_2

    .line 208
    :cond_c
    const/4 v1, 0x0

    .line 209
    :goto_2
    and-int/lit16 v2, v2, 0x1000

    .line 210
    .line 211
    if-eqz v2, :cond_d

    .line 212
    .line 213
    const/4 v2, 0x1

    .line 214
    goto :goto_3

    .line 215
    :cond_d
    const/4 v2, 0x0

    .line 216
    :goto_3
    invoke-virtual {v0, v3}, Lׅ/j22;->B(I)Z

    .line 217
    .line 218
    .line 219
    move-result v4

    .line 220
    new-instance v5, Lׅ/h22;

    .line 221
    .line 222
    invoke-direct {v5, v3, v1, v2}, Lׅ/h22;-><init>(IZZ)V

    .line 223
    .line 224
    .line 225
    iput v12, v0, Lׅ/i22;->D:I

    .line 226
    .line 227
    iput v13, v0, Lׅ/i22;->F:I

    .line 228
    .line 229
    iput v13, v0, Lׅ/i22;->E:I

    .line 230
    .line 231
    invoke-virtual {v6, v5}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    if-eqz v1, :cond_e

    .line 235
    .line 236
    if-eqz v15, :cond_e

    .line 237
    .line 238
    invoke-virtual {v15}, Lׅ/o2;->B()V

    .line 239
    .line 240
    .line 241
    :cond_e
    iget-object v1, v0, Lׅ/j22;->x:Lׅ/sb0;

    .line 242
    .line 243
    if-eqz v1, :cond_f

    .line 244
    .line 245
    invoke-virtual {v1, v14, v14}, Lׅ/sb0;->B(ZZ)V

    .line 246
    .line 247
    .line 248
    :cond_f
    invoke-virtual {v0}, Lׅ/i22;->С()V

    .line 249
    .line 250
    .line 251
    if-nez v4, :cond_10

    .line 252
    .line 253
    invoke-virtual {v0, v3, v14}, Lׅ/i22;->k(IZ)V

    .line 254
    .line 255
    .line 256
    :cond_10
    if-eqz v2, :cond_75

    .line 257
    .line 258
    move-object v1, v0

    .line 259
    iget-object v0, v1, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 260
    .line 261
    const/4 v4, 0x0

    .line 262
    const/4 v5, 0x0

    .line 263
    const v2, 0x7f0d050e

    .line 264
    .line 265
    .line 266
    const/4 v3, 0x1

    .line 267
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    move-object v0, v1

    .line 271
    return-void

    .line 272
    :cond_11
    const v5, 0x7f0d0059

    .line 273
    .line 274
    .line 275
    iget-object v10, v0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 276
    .line 277
    const/4 v8, -0x2

    .line 278
    const/4 v9, 0x0

    .line 279
    if-ne v1, v5, :cond_1f

    .line 280
    .line 281
    iput v12, v0, Lׅ/i22;->D:I

    .line 282
    .line 283
    iput v13, v0, Lׅ/i22;->F:I

    .line 284
    .line 285
    iput v13, v0, Lׅ/i22;->E:I

    .line 286
    .line 287
    iget v1, v6, Lׅ/oy;->A:I

    .line 288
    .line 289
    if-nez v1, :cond_12

    .line 290
    .line 291
    goto :goto_7

    .line 292
    :cond_12
    if-nez v3, :cond_14

    .line 293
    .line 294
    if-eqz v1, :cond_13

    .line 295
    .line 296
    sub-int/2addr v1, v14

    .line 297
    iput v1, v6, Lׅ/oy;->A:I

    .line 298
    .line 299
    iget-object v2, v6, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 300
    .line 301
    aget-object v3, v2, v1

    .line 302
    .line 303
    aput-object v9, v2, v1

    .line 304
    .line 305
    check-cast v3, Lׅ/h22;

    .line 306
    .line 307
    move-object v9, v3

    .line 308
    goto :goto_6

    .line 309
    :cond_13
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 310
    .line 311
    const-string v2, "Array is empty."

    .line 312
    .line 313
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    throw v1

    .line 317
    :cond_14
    sub-int/2addr v1, v14

    .line 318
    :goto_4
    if-ltz v1, :cond_16

    .line 319
    .line 320
    iget-object v2, v6, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v2, [Lׅ/h22;

    .line 323
    .line 324
    aget-object v2, v2, v1

    .line 325
    .line 326
    iget v4, v2, Lׅ/h22;->В:I

    .line 327
    .line 328
    if-ne v4, v3, :cond_15

    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_15
    add-int/lit8 v1, v1, -0x1

    .line 332
    .line 333
    goto :goto_4

    .line 334
    :cond_16
    move-object v2, v9

    .line 335
    const/4 v1, -0x1

    .line 336
    :goto_5
    if-nez v2, :cond_17

    .line 337
    .line 338
    new-instance v1, Ljava/lang/StringBuilder;

    .line 339
    .line 340
    const-string v2, "no modal state="

    .line 341
    .line 342
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-static {v10, v3}, Lcom/auris/utils/AUtils;->i(Landroid/view/View;I)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    const-string v2, "TopNavHelperBase"

    .line 357
    .line 358
    invoke-static {v2, v1}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    goto :goto_7

    .line 362
    :cond_17
    invoke-virtual {v6, v1}, Lׅ/oy;->х(I)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-object v9, v2

    .line 366
    :goto_6
    iget-boolean v1, v9, Lׅ/h22;->B:Z

    .line 367
    .line 368
    if-eqz v1, :cond_18

    .line 369
    .line 370
    if-eqz v15, :cond_18

    .line 371
    .line 372
    invoke-virtual {v15}, Lׅ/o2;->А()V

    .line 373
    .line 374
    .line 375
    :cond_18
    invoke-virtual {v0}, Lׅ/i22;->С()V

    .line 376
    .line 377
    .line 378
    :goto_7
    if-eqz v9, :cond_1e

    .line 379
    .line 380
    iget v7, v9, Lׅ/h22;->В:I

    .line 381
    .line 382
    iget-boolean v1, v9, Lׅ/h22;->А:Z

    .line 383
    .line 384
    if-eqz v1, :cond_19

    .line 385
    .line 386
    move-object v1, v0

    .line 387
    iget-object v0, v1, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 388
    .line 389
    const/4 v4, 0x0

    .line 390
    const/4 v5, 0x0

    .line 391
    const v2, 0x7f0d050e

    .line 392
    .line 393
    .line 394
    const/4 v3, 0x0

    .line 395
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    move-object v0, v1

    .line 399
    :cond_19
    invoke-virtual {v0, v7}, Lׅ/j22;->B(I)Z

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    if-nez v1, :cond_1a

    .line 404
    .line 405
    invoke-virtual {v0, v7, v13}, Lׅ/i22;->k(IZ)V

    .line 406
    .line 407
    .line 408
    :cond_1a
    iget v1, v6, Lׅ/oy;->A:I

    .line 409
    .line 410
    if-nez v1, :cond_1d

    .line 411
    .line 412
    iget v1, v0, Lׅ/i22;->p:I

    .line 413
    .line 414
    if-eq v1, v8, :cond_1c

    .line 415
    .line 416
    if-eq v1, v12, :cond_1c

    .line 417
    .line 418
    if-eqz v1, :cond_1c

    .line 419
    .line 420
    if-eq v1, v14, :cond_1c

    .line 421
    .line 422
    if-eq v1, v11, :cond_1b

    .line 423
    .line 424
    goto :goto_8

    .line 425
    :cond_1b
    invoke-virtual {v0}, Lׅ/i22;->K()V

    .line 426
    .line 427
    .line 428
    goto :goto_8

    .line 429
    :cond_1c
    invoke-virtual {v0, v14}, Lׅ/i22;->p(Z)V

    .line 430
    .line 431
    .line 432
    :cond_1d
    :goto_8
    invoke-virtual {v0}, Lׅ/i22;->С()V

    .line 433
    .line 434
    .line 435
    :cond_1e
    return-void

    .line 436
    :cond_1f
    const v5, 0x7f0d0184

    .line 437
    .line 438
    .line 439
    const/4 v6, 0x4

    .line 440
    const-wide/16 v11, 0x100

    .line 441
    .line 442
    const/16 v17, 0x4

    .line 443
    .line 444
    const v6, 0x7f0d00a0

    .line 445
    .line 446
    .line 447
    iget-object v15, v0, Lׅ/j22;->y:Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 448
    .line 449
    if-ne v1, v5, :cond_21

    .line 450
    .line 451
    if-ne v15, v4, :cond_75

    .line 452
    .line 453
    invoke-virtual {v15}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    iget-object v2, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 458
    .line 459
    invoke-interface {v2, v6}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-eqz v2, :cond_20

    .line 464
    .line 465
    invoke-virtual {v0, v1}, Lׅ/i22;->P(Landroid/content/Intent;)V

    .line 466
    .line 467
    .line 468
    return-void

    .line 469
    :cond_20
    new-instance v2, Lׅ/us1;

    .line 470
    .line 471
    const/16 v3, 0x9

    .line 472
    .line 473
    invoke-direct {v2, v0, v3, v1}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v10, v2, v11, v12}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 477
    .line 478
    .line 479
    return-void

    .line 480
    :cond_21
    const v5, 0x7f0d052c

    .line 481
    .line 482
    .line 483
    if-ne v1, v5, :cond_23

    .line 484
    .line 485
    instance-of v1, v4, Landroid/content/Intent;

    .line 486
    .line 487
    if-eqz v1, :cond_75

    .line 488
    .line 489
    move-object v1, v4

    .line 490
    check-cast v1, Landroid/content/Intent;

    .line 491
    .line 492
    iget-object v2, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 493
    .line 494
    invoke-interface {v2, v6}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 495
    .line 496
    .line 497
    move-result v2

    .line 498
    if-eqz v2, :cond_22

    .line 499
    .line 500
    invoke-virtual {v0, v1}, Lׅ/i22;->P(Landroid/content/Intent;)V

    .line 501
    .line 502
    .line 503
    return-void

    .line 504
    :cond_22
    new-instance v2, Lׅ/us1;

    .line 505
    .line 506
    const/16 v3, 0x9

    .line 507
    .line 508
    invoke-direct {v2, v0, v3, v1}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v10, v2, v11, v12}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 512
    .line 513
    .line 514
    return-void

    .line 515
    :cond_23
    const v5, 0x7f0d018a

    .line 516
    .line 517
    .line 518
    if-ne v1, v5, :cond_28

    .line 519
    .line 520
    if-ne v15, v4, :cond_75

    .line 521
    .line 522
    invoke-virtual {v15}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getInOutSaveState()Landroid/os/Bundle;

    .line 523
    .line 524
    .line 525
    move-result-object v1

    .line 526
    if-eqz v1, :cond_75

    .line 527
    .line 528
    iget v2, v0, Lׅ/i22;->p:I

    .line 529
    .line 530
    if-eq v2, v7, :cond_27

    .line 531
    .line 532
    const/4 v3, 0x6

    .line 533
    if-eq v2, v3, :cond_26

    .line 534
    .line 535
    const/4 v3, 0x7

    .line 536
    if-eq v2, v3, :cond_25

    .line 537
    .line 538
    const/16 v3, 0xa

    .line 539
    .line 540
    if-eq v2, v3, :cond_24

    .line 541
    .line 542
    const-string v2, "main"

    .line 543
    .line 544
    goto :goto_9

    .line 545
    :cond_24
    const-string v2, "lyrics"

    .line 546
    .line 547
    goto :goto_9

    .line 548
    :cond_25
    iget-object v2, v0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 549
    .line 550
    const v3, 0x7f0d0169

    .line 551
    .line 552
    .line 553
    invoke-interface {v2, v3}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    const-string v3, "search"

    .line 558
    .line 559
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    move-object v2, v3

    .line 563
    goto :goto_9

    .line 564
    :cond_26
    sget-object v2, Lׅ/c40;->o:Lׅ/pg0;

    .line 565
    .line 566
    iget v2, v2, Lׅ/qg0;->А:I

    .line 567
    .line 568
    const-string v3, "eq_tab"

    .line 569
    .line 570
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 571
    .line 572
    .line 573
    const-string v2, "eq"

    .line 574
    .line 575
    goto :goto_9

    .line 576
    :cond_27
    iget-object v2, v0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 577
    .line 578
    const v3, 0x7f0d016c

    .line 579
    .line 580
    .line 581
    invoke-interface {v2, v3}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v2

    .line 585
    check-cast v2, Landroid/net/Uri;

    .line 586
    .line 587
    iget-object v3, v0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 588
    .line 589
    const v4, 0x7f0d0304

    .line 590
    .line 591
    .line 592
    invoke-interface {v3, v4}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 593
    .line 594
    .line 595
    move-result v3

    .line 596
    const-string v4, "lib_uri"

    .line 597
    .line 598
    invoke-virtual {v1, v4, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 599
    .line 600
    .line 601
    const-string v2, "lib_pos"

    .line 602
    .line 603
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 604
    .line 605
    .line 606
    const-string v2, "lib"

    .line 607
    .line 608
    :goto_9
    const-string v3, "pa_page"

    .line 609
    .line 610
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    return-void

    .line 614
    :cond_28
    const v5, 0x7f0d0187

    .line 615
    .line 616
    .line 617
    const-string v6, "__agg"

    .line 618
    .line 619
    if-ne v1, v5, :cond_29

    .line 620
    .line 621
    if-ne v15, v4, :cond_75

    .line 622
    .line 623
    iget-boolean v1, v0, Lׅ/i22;->N:Z

    .line 624
    .line 625
    if-eqz v1, :cond_75

    .line 626
    .line 627
    iput-boolean v13, v0, Lׅ/i22;->N:Z

    .line 628
    .line 629
    invoke-virtual {v15}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 630
    .line 631
    .line 632
    move-result-object v1

    .line 633
    invoke-virtual {v1, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 634
    .line 635
    .line 636
    move-result-object v1

    .line 637
    check-cast v1, Lׅ/o3;

    .line 638
    .line 639
    invoke-virtual {v1}, Lׅ/o3;->В()V

    .line 640
    .line 641
    .line 642
    return-void

    .line 643
    :cond_29
    const v5, 0x7f0d0189

    .line 644
    .line 645
    .line 646
    if-ne v1, v5, :cond_2a

    .line 647
    .line 648
    if-ne v15, v4, :cond_75

    .line 649
    .line 650
    invoke-virtual {v0}, Lׅ/i22;->Н()V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v15}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 654
    .line 655
    .line 656
    move-result-object v1

    .line 657
    invoke-virtual {v1, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object v1

    .line 661
    check-cast v1, Lׅ/o3;

    .line 662
    .line 663
    invoke-virtual {v1}, Lׅ/o3;->В()V

    .line 664
    .line 665
    .line 666
    return-void

    .line 667
    :cond_2a
    const v5, 0x7f0d008e

    .line 668
    .line 669
    .line 670
    if-ne v1, v5, :cond_2b

    .line 671
    .line 672
    invoke-virtual {v0}, Lׅ/i22;->Р()V

    .line 673
    .line 674
    .line 675
    return-void

    .line 676
    :cond_2b
    const v5, 0x7f0d00ce

    .line 677
    .line 678
    .line 679
    if-ne v1, v5, :cond_2d

    .line 680
    .line 681
    iget-object v1, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 682
    .line 683
    const v2, 0x7f0d00a7

    .line 684
    .line 685
    .line 686
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 687
    .line 688
    .line 689
    move-result v1

    .line 690
    if-ne v1, v14, :cond_2c

    .line 691
    .line 692
    const/4 v12, 0x2

    .line 693
    goto :goto_a

    .line 694
    :cond_2c
    const/4 v12, 0x1

    .line 695
    :goto_a
    invoke-virtual {v0}, Lׅ/i22;->H()Z

    .line 696
    .line 697
    .line 698
    move-result v1

    .line 699
    invoke-virtual {v0, v12, v1}, Lׅ/i22;->b(IZ)V

    .line 700
    .line 701
    .line 702
    return-void

    .line 703
    :cond_2d
    const v5, 0x7f0d00cd

    .line 704
    .line 705
    .line 706
    if-ne v1, v5, :cond_2e

    .line 707
    .line 708
    invoke-virtual {v0}, Lׅ/i22;->H()Z

    .line 709
    .line 710
    .line 711
    move-result v1

    .line 712
    invoke-virtual {v0, v14, v1}, Lׅ/i22;->b(IZ)V

    .line 713
    .line 714
    .line 715
    return-void

    .line 716
    :cond_2e
    const v5, 0x7f0d00da

    .line 717
    .line 718
    .line 719
    if-eq v1, v5, :cond_7e

    .line 720
    .line 721
    const v5, 0x7f0d00cc

    .line 722
    .line 723
    .line 724
    if-ne v1, v5, :cond_2f

    .line 725
    .line 726
    goto/16 :goto_29

    .line 727
    .line 728
    :cond_2f
    const v5, 0x7f0d0097

    .line 729
    .line 730
    .line 731
    if-ne v1, v5, :cond_30

    .line 732
    .line 733
    invoke-virtual {v0}, Lׅ/i22;->H()Z

    .line 734
    .line 735
    .line 736
    move-result v1

    .line 737
    invoke-virtual {v0, v3, v1}, Lׅ/i22;->b(IZ)V

    .line 738
    .line 739
    .line 740
    return-void

    .line 741
    :cond_30
    const v5, 0x7f0d0098

    .line 742
    .line 743
    .line 744
    if-ne v1, v5, :cond_31

    .line 745
    .line 746
    invoke-virtual {v0}, Lׅ/i22;->H()Z

    .line 747
    .line 748
    .line 749
    move-result v1

    .line 750
    invoke-virtual {v0, v3, v1}, Lׅ/i22;->b(IZ)V

    .line 751
    .line 752
    .line 753
    return-void

    .line 754
    :cond_31
    const v5, 0x7f0d00ed

    .line 755
    .line 756
    .line 757
    iget v6, v0, Lׅ/i22;->r:F

    .line 758
    .line 759
    const v10, 0x7f0d008c

    .line 760
    .line 761
    .line 762
    iget-object v11, v0, Lׅ/i22;->R:Lׅ/py;

    .line 763
    .line 764
    iget-object v12, v0, Lׅ/j22;->H:Lׅ/do1;

    .line 765
    .line 766
    if-ne v1, v5, :cond_34

    .line 767
    .line 768
    iget v1, v12, Lׅ/do1;->X:I

    .line 769
    .line 770
    invoke-static {v1}, Lׅ/yz1;->x(I)Z

    .line 771
    .line 772
    .line 773
    move-result v1

    .line 774
    if-nez v1, :cond_75

    .line 775
    .line 776
    iput-boolean v14, v0, Lׅ/i22;->z:Z

    .line 777
    .line 778
    iget v1, v11, Lׅ/py;->B:I

    .line 779
    .line 780
    sub-int/2addr v1, v14

    .line 781
    iget-object v2, v11, Lׅ/py;->В:[I

    .line 782
    .line 783
    :goto_b
    if-ltz v1, :cond_33

    .line 784
    .line 785
    add-int/lit8 v3, v1, -0x1

    .line 786
    .line 787
    aget v1, v2, v1

    .line 788
    .line 789
    if-ne v1, v10, :cond_32

    .line 790
    .line 791
    goto :goto_c

    .line 792
    :cond_32
    move v1, v3

    .line 793
    goto :goto_b

    .line 794
    :cond_33
    invoke-virtual {v11, v10}, Lׅ/py;->В(I)V

    .line 795
    .line 796
    .line 797
    :goto_c
    iget-object v1, v11, Lׅ/py;->В:[I

    .line 798
    .line 799
    invoke-virtual {v12, v1, v6, v9}, Lׅ/do1;->y([IFLׅ/X;)V

    .line 800
    .line 801
    .line 802
    return-void

    .line 803
    :cond_34
    const v5, 0x7f0d00ef

    .line 804
    .line 805
    .line 806
    if-ne v1, v5, :cond_37

    .line 807
    .line 808
    iget-boolean v1, v0, Lׅ/i22;->z:Z

    .line 809
    .line 810
    if-eqz v1, :cond_75

    .line 811
    .line 812
    iget-object v1, v11, Lׅ/py;->В:[I

    .line 813
    .line 814
    iget v2, v11, Lׅ/py;->B:I

    .line 815
    .line 816
    const/4 v3, 0x0

    .line 817
    :goto_d
    if-ge v3, v2, :cond_36

    .line 818
    .line 819
    aget v4, v1, v3

    .line 820
    .line 821
    if-ne v4, v10, :cond_35

    .line 822
    .line 823
    aput v13, v1, v3

    .line 824
    .line 825
    invoke-virtual {v11, v3}, Lׅ/py;->А(I)V

    .line 826
    .line 827
    .line 828
    goto :goto_e

    .line 829
    :cond_35
    add-int/lit8 v3, v3, 0x1

    .line 830
    .line 831
    goto :goto_d

    .line 832
    :cond_36
    :goto_e
    iget-object v1, v11, Lׅ/py;->В:[I

    .line 833
    .line 834
    invoke-virtual {v12, v1, v6, v9}, Lׅ/do1;->y([IFLׅ/X;)V

    .line 835
    .line 836
    .line 837
    iput-boolean v13, v0, Lׅ/i22;->z:Z

    .line 838
    .line 839
    return-void

    .line 840
    :cond_37
    const v5, 0x7f0d016e

    .line 841
    .line 842
    .line 843
    const/16 v11, 0x8

    .line 844
    .line 845
    const v6, 0x7f0d0054

    .line 846
    .line 847
    .line 848
    const v9, 0x7f0d0628

    .line 849
    .line 850
    .line 851
    const v10, 0x7f0d0052

    .line 852
    .line 853
    .line 854
    const v8, 0x7f0d0053

    .line 855
    .line 856
    .line 857
    if-ne v1, v5, :cond_67

    .line 858
    .line 859
    and-int/lit8 v1, v2, 0x2

    .line 860
    .line 861
    if-eqz v1, :cond_38

    .line 862
    .line 863
    const/4 v4, 0x1

    .line 864
    goto :goto_f

    .line 865
    :cond_38
    const/4 v4, 0x0

    .line 866
    :goto_f
    const/16 v1, 0x9

    .line 867
    .line 868
    if-eq v3, v8, :cond_39

    .line 869
    .line 870
    if-eq v3, v10, :cond_39

    .line 871
    .line 872
    if-eq v3, v9, :cond_39

    .line 873
    .line 874
    if-ne v3, v6, :cond_3a

    .line 875
    .line 876
    :cond_39
    const v5, 0x7f0d0054

    .line 877
    .line 878
    .line 879
    goto/16 :goto_13

    .line 880
    .line 881
    :cond_3a
    const/4 v15, -0x1

    .line 882
    if-ne v3, v15, :cond_75

    .line 883
    .line 884
    and-int/lit8 v2, v2, 0x4

    .line 885
    .line 886
    if-eqz v2, :cond_3b

    .line 887
    .line 888
    const/4 v2, 0x1

    .line 889
    goto :goto_10

    .line 890
    :cond_3b
    const/4 v2, 0x0

    .line 891
    :goto_10
    iget v3, v0, Lׅ/i22;->p:I

    .line 892
    .line 893
    if-eq v3, v15, :cond_49

    .line 894
    .line 895
    if-eqz v3, :cond_49

    .line 896
    .line 897
    if-eq v3, v14, :cond_49

    .line 898
    .line 899
    const/4 v5, 0x2

    .line 900
    if-eq v3, v5, :cond_49

    .line 901
    .line 902
    const/4 v5, 0x3

    .line 903
    if-eq v3, v5, :cond_49

    .line 904
    .line 905
    const/4 v5, 0x4

    .line 906
    if-eq v3, v5, :cond_49

    .line 907
    .line 908
    if-eq v3, v11, :cond_3c

    .line 909
    .line 910
    if-eq v3, v1, :cond_3d

    .line 911
    .line 912
    goto/16 :goto_26

    .line 913
    .line 914
    :cond_3c
    xor-int/lit8 v1, v2, 0x1

    .line 915
    .line 916
    invoke-virtual {v12, v13, v1}, Lׅ/do1;->b(ZZ)Z

    .line 917
    .line 918
    .line 919
    :cond_3d
    if-eqz v2, :cond_45

    .line 920
    .line 921
    sget-object v1, Lׅ/c40;->e:Lׅ/av1;

    .line 922
    .line 923
    iget v11, v1, Lׅ/qg0;->А:I

    .line 924
    .line 925
    sget-object v1, Lׅ/c40;->f:Lׅ/xu1;

    .line 926
    .line 927
    iget-boolean v12, v1, Lׅ/ih;->А:Z

    .line 928
    .line 929
    iget v1, v0, Lׅ/i22;->О:I

    .line 930
    .line 931
    if-ne v1, v8, :cond_3e

    .line 932
    .line 933
    invoke-virtual {v0, v4}, Lׅ/i22;->p(Z)V

    .line 934
    .line 935
    .line 936
    return-void

    .line 937
    :cond_3e
    if-ne v1, v9, :cond_3f

    .line 938
    .line 939
    const/4 v2, 0x1

    .line 940
    goto :goto_11

    .line 941
    :cond_3f
    const/4 v2, 0x0

    .line 942
    :goto_11
    if-nez v2, :cond_42

    .line 943
    .line 944
    if-ne v1, v10, :cond_40

    .line 945
    .line 946
    goto :goto_12

    .line 947
    :cond_40
    if-ne v1, v6, :cond_75

    .line 948
    .line 949
    const/4 v3, 0x7

    .line 950
    invoke-virtual {v0, v3}, Lׅ/i22;->l(I)V

    .line 951
    .line 952
    .line 953
    const/4 v3, 0x0

    .line 954
    const/4 v5, 0x0

    .line 955
    const v1, 0x7f0d0032

    .line 956
    .line 957
    .line 958
    const v2, 0x7f0d0054

    .line 959
    .line 960
    .line 961
    invoke-virtual/range {v0 .. v5}, Lׅ/i22;->O(IIIZZ)V

    .line 962
    .line 963
    .line 964
    if-eqz v12, :cond_41

    .line 965
    .line 966
    if-eqz v11, :cond_41

    .line 967
    .line 968
    iget-object v1, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 969
    .line 970
    const v2, 0x7f0d00a7

    .line 971
    .line 972
    .line 973
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 974
    .line 975
    .line 976
    move-result v1

    .line 977
    if-ne v1, v14, :cond_41

    .line 978
    .line 979
    invoke-virtual {v0, v4}, Lׅ/i22;->q(Z)V

    .line 980
    .line 981
    .line 982
    return-void

    .line 983
    :cond_41
    invoke-virtual {v0, v4, v13}, Lׅ/i22;->n(ZZ)V

    .line 984
    .line 985
    .line 986
    return-void

    .line 987
    :cond_42
    :goto_12
    if-eqz v2, :cond_43

    .line 988
    .line 989
    const/16 v7, 0xa

    .line 990
    .line 991
    :cond_43
    invoke-virtual {v0, v7}, Lׅ/i22;->l(I)V

    .line 992
    .line 993
    .line 994
    iget v2, v0, Lׅ/i22;->О:I

    .line 995
    .line 996
    const/4 v3, 0x0

    .line 997
    const/4 v5, 0x0

    .line 998
    const v1, 0x7f0d0031

    .line 999
    .line 1000
    .line 1001
    invoke-virtual/range {v0 .. v5}, Lׅ/i22;->O(IIIZZ)V

    .line 1002
    .line 1003
    .line 1004
    if-eqz v12, :cond_44

    .line 1005
    .line 1006
    if-eqz v11, :cond_44

    .line 1007
    .line 1008
    iget-object v1, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 1009
    .line 1010
    const v2, 0x7f0d00a7

    .line 1011
    .line 1012
    .line 1013
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 1014
    .line 1015
    .line 1016
    move-result v1

    .line 1017
    if-ne v1, v14, :cond_44

    .line 1018
    .line 1019
    invoke-virtual {v0, v4}, Lׅ/i22;->q(Z)V

    .line 1020
    .line 1021
    .line 1022
    return-void

    .line 1023
    :cond_44
    invoke-virtual {v0, v4, v13}, Lׅ/i22;->n(ZZ)V

    .line 1024
    .line 1025
    .line 1026
    return-void

    .line 1027
    :cond_45
    iget v1, v0, Lׅ/i22;->O:I

    .line 1028
    .line 1029
    if-eq v1, v7, :cond_48

    .line 1030
    .line 1031
    const/4 v3, 0x7

    .line 1032
    if-eq v1, v3, :cond_47

    .line 1033
    .line 1034
    const/16 v2, 0xa

    .line 1035
    .line 1036
    if-eq v1, v2, :cond_46

    .line 1037
    .line 1038
    invoke-virtual {v0, v4}, Lׅ/i22;->p(Z)V

    .line 1039
    .line 1040
    .line 1041
    return-void

    .line 1042
    :cond_46
    invoke-virtual {v0, v2}, Lׅ/i22;->l(I)V

    .line 1043
    .line 1044
    .line 1045
    const/4 v3, 0x0

    .line 1046
    const/4 v5, 0x0

    .line 1047
    const v1, 0x7f0d0031

    .line 1048
    .line 1049
    .line 1050
    const v2, 0x7f0d0628

    .line 1051
    .line 1052
    .line 1053
    invoke-virtual/range {v0 .. v5}, Lׅ/i22;->O(IIIZZ)V

    .line 1054
    .line 1055
    .line 1056
    return-void

    .line 1057
    :cond_47
    invoke-virtual {v0, v3}, Lׅ/i22;->l(I)V

    .line 1058
    .line 1059
    .line 1060
    const/4 v3, 0x0

    .line 1061
    const/4 v5, 0x0

    .line 1062
    const v1, 0x7f0d0032

    .line 1063
    .line 1064
    .line 1065
    const v2, 0x7f0d0054

    .line 1066
    .line 1067
    .line 1068
    invoke-virtual/range {v0 .. v5}, Lׅ/i22;->O(IIIZZ)V

    .line 1069
    .line 1070
    .line 1071
    return-void

    .line 1072
    :cond_48
    invoke-virtual {v0, v7}, Lׅ/i22;->l(I)V

    .line 1073
    .line 1074
    .line 1075
    const/4 v3, 0x0

    .line 1076
    const/4 v5, 0x0

    .line 1077
    const v1, 0x7f0d0031

    .line 1078
    .line 1079
    .line 1080
    const v2, 0x7f0d0052

    .line 1081
    .line 1082
    .line 1083
    invoke-virtual/range {v0 .. v5}, Lׅ/i22;->O(IIIZZ)V

    .line 1084
    .line 1085
    .line 1086
    return-void

    .line 1087
    :cond_49
    if-eqz v2, :cond_75

    .line 1088
    .line 1089
    invoke-virtual {v0, v4}, Lׅ/i22;->p(Z)V

    .line 1090
    .line 1091
    .line 1092
    return-void

    .line 1093
    :goto_13
    and-int/2addr v2, v14

    .line 1094
    if-eqz v2, :cond_4a

    .line 1095
    .line 1096
    const/4 v2, 0x1

    .line 1097
    goto :goto_14

    .line 1098
    :cond_4a
    const/4 v2, 0x0

    .line 1099
    :goto_14
    if-eq v3, v10, :cond_4c

    .line 1100
    .line 1101
    if-eq v3, v9, :cond_4c

    .line 1102
    .line 1103
    if-ne v3, v5, :cond_4b

    .line 1104
    .line 1105
    goto :goto_15

    .line 1106
    :cond_4b
    const/16 v16, 0x0

    .line 1107
    .line 1108
    goto :goto_16

    .line 1109
    :cond_4c
    :goto_15
    const/16 v16, 0x1

    .line 1110
    .line 1111
    :goto_16
    iget v6, v0, Lׅ/i22;->p:I

    .line 1112
    .line 1113
    iput v3, v0, Lׅ/i22;->О:I

    .line 1114
    .line 1115
    iput v6, v0, Lׅ/i22;->O:I

    .line 1116
    .line 1117
    if-nez v4, :cond_4d

    .line 1118
    .line 1119
    invoke-virtual {v0, v14}, Lׅ/i22;->р(Z)V

    .line 1120
    .line 1121
    .line 1122
    invoke-virtual {v0, v1}, Lׅ/i22;->l(I)V

    .line 1123
    .line 1124
    .line 1125
    return-void

    .line 1126
    :cond_4d
    sget-object v15, Lׅ/c40;->f:Lׅ/xu1;

    .line 1127
    .line 1128
    iget-boolean v15, v15, Lׅ/ih;->А:Z

    .line 1129
    .line 1130
    iget v5, v12, Lׅ/do1;->B:I

    .line 1131
    .line 1132
    const v9, 0x7f0d002c

    .line 1133
    .line 1134
    .line 1135
    if-eqz v5, :cond_52

    .line 1136
    .line 1137
    if-eqz v16, :cond_4e

    .line 1138
    .line 1139
    if-eqz v6, :cond_51

    .line 1140
    .line 1141
    if-eq v6, v14, :cond_50

    .line 1142
    .line 1143
    const/4 v5, 0x4

    .line 1144
    if-eq v6, v5, :cond_4f

    .line 1145
    .line 1146
    :cond_4e
    const/4 v2, -0x2

    .line 1147
    goto :goto_18

    .line 1148
    :cond_4f
    iget v5, v12, Lׅ/do1;->X:I

    .line 1149
    .line 1150
    const v10, 0x7f0d002f

    .line 1151
    .line 1152
    .line 1153
    if-ne v5, v10, :cond_4e

    .line 1154
    .line 1155
    invoke-virtual {v12, v13, v13}, Lׅ/do1;->b(ZZ)Z

    .line 1156
    .line 1157
    .line 1158
    goto :goto_17

    .line 1159
    :cond_50
    iget v5, v12, Lׅ/do1;->X:I

    .line 1160
    .line 1161
    if-ne v5, v9, :cond_4e

    .line 1162
    .line 1163
    invoke-virtual {v12, v13, v13}, Lׅ/do1;->b(ZZ)Z

    .line 1164
    .line 1165
    .line 1166
    goto :goto_17

    .line 1167
    :cond_51
    iget v5, v12, Lׅ/do1;->X:I

    .line 1168
    .line 1169
    if-nez v5, :cond_4e

    .line 1170
    .line 1171
    invoke-virtual {v12, v13, v13}, Lׅ/do1;->b(ZZ)Z

    .line 1172
    .line 1173
    .line 1174
    :cond_52
    :goto_17
    move v1, v15

    .line 1175
    goto :goto_1a

    .line 1176
    :goto_18
    if-eq v6, v2, :cond_54

    .line 1177
    .line 1178
    const/4 v2, -0x1

    .line 1179
    if-eq v6, v2, :cond_54

    .line 1180
    .line 1181
    if-eqz v6, :cond_54

    .line 1182
    .line 1183
    if-eq v6, v14, :cond_53

    .line 1184
    .line 1185
    const/4 v5, 0x3

    .line 1186
    if-eq v6, v5, :cond_53

    .line 1187
    .line 1188
    const/4 v5, 0x4

    .line 1189
    if-eq v6, v5, :cond_53

    .line 1190
    .line 1191
    goto :goto_19

    .line 1192
    :cond_53
    const/4 v13, 0x1

    .line 1193
    :cond_54
    if-eqz v16, :cond_56

    .line 1194
    .line 1195
    if-eqz v13, :cond_55

    .line 1196
    .line 1197
    if-nez v15, :cond_56

    .line 1198
    .line 1199
    :cond_55
    invoke-virtual {v0, v14}, Lׅ/i22;->e(Z)V

    .line 1200
    .line 1201
    .line 1202
    :cond_56
    :goto_19
    invoke-virtual {v0, v1}, Lׅ/i22;->l(I)V

    .line 1203
    .line 1204
    .line 1205
    return-void

    .line 1206
    :goto_1a
    invoke-virtual {v0, v11}, Lׅ/i22;->l(I)V

    .line 1207
    .line 1208
    .line 1209
    const/4 v5, -0x2

    .line 1210
    if-eq v6, v5, :cond_58

    .line 1211
    .line 1212
    const/4 v15, -0x1

    .line 1213
    if-eq v6, v15, :cond_58

    .line 1214
    .line 1215
    if-eqz v6, :cond_58

    .line 1216
    .line 1217
    if-eq v6, v14, :cond_57

    .line 1218
    .line 1219
    const/4 v5, 0x3

    .line 1220
    if-eq v6, v5, :cond_57

    .line 1221
    .line 1222
    const/4 v5, 0x4

    .line 1223
    if-eq v6, v5, :cond_57

    .line 1224
    .line 1225
    if-eq v6, v7, :cond_5b

    .line 1226
    .line 1227
    const/4 v5, 0x7

    .line 1228
    if-eq v6, v5, :cond_5b

    .line 1229
    .line 1230
    const/16 v5, 0xa

    .line 1231
    .line 1232
    if-eq v6, v5, :cond_5b

    .line 1233
    .line 1234
    goto/16 :goto_26

    .line 1235
    .line 1236
    :cond_57
    const/4 v5, 0x1

    .line 1237
    goto :goto_1b

    .line 1238
    :cond_58
    const/4 v5, 0x0

    .line 1239
    :goto_1b
    if-nez v16, :cond_59

    .line 1240
    .line 1241
    goto/16 :goto_26

    .line 1242
    .line 1243
    :cond_59
    if-eqz v5, :cond_5a

    .line 1244
    .line 1245
    if-nez v1, :cond_5b

    .line 1246
    .line 1247
    :cond_5a
    invoke-virtual {v0, v14}, Lׅ/i22;->e(Z)V

    .line 1248
    .line 1249
    .line 1250
    :cond_5b
    invoke-virtual {v0}, Lׅ/i22;->Н()V

    .line 1251
    .line 1252
    .line 1253
    iget-object v5, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 1254
    .line 1255
    const v6, 0x7f0d00a7

    .line 1256
    .line 1257
    .line 1258
    invoke-interface {v5, v6}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 1259
    .line 1260
    .line 1261
    move-result v5

    .line 1262
    if-ne v3, v8, :cond_5e

    .line 1263
    .line 1264
    if-ne v5, v14, :cond_5c

    .line 1265
    .line 1266
    goto :goto_1c

    .line 1267
    :cond_5c
    const/4 v9, 0x0

    .line 1268
    :goto_1c
    if-nez v1, :cond_5d

    .line 1269
    .line 1270
    invoke-virtual {v0, v4, v13}, Lׅ/i22;->n(ZZ)V

    .line 1271
    .line 1272
    .line 1273
    :cond_5d
    if-nez v2, :cond_66

    .line 1274
    .line 1275
    iget v1, v0, Lׅ/j22;->K:I

    .line 1276
    .line 1277
    if-eq v1, v8, :cond_66

    .line 1278
    .line 1279
    invoke-virtual {v0, v8, v13, v4}, Lׅ/i22;->j(IIZ)V

    .line 1280
    .line 1281
    .line 1282
    goto :goto_21

    .line 1283
    :cond_5e
    const v2, 0x7f0d0052

    .line 1284
    .line 1285
    .line 1286
    if-eq v3, v2, :cond_5f

    .line 1287
    .line 1288
    const v2, 0x7f0d0628

    .line 1289
    .line 1290
    .line 1291
    if-eq v3, v2, :cond_5f

    .line 1292
    .line 1293
    const v2, 0x7f0d0054

    .line 1294
    .line 1295
    .line 1296
    if-ne v3, v2, :cond_75

    .line 1297
    .line 1298
    :cond_5f
    if-eqz v1, :cond_61

    .line 1299
    .line 1300
    if-eq v5, v14, :cond_60

    .line 1301
    .line 1302
    goto :goto_1e

    .line 1303
    :cond_60
    :goto_1d
    const v2, 0x7f0d0052

    .line 1304
    .line 1305
    .line 1306
    goto :goto_1f

    .line 1307
    :cond_61
    :goto_1e
    invoke-virtual {v0, v4, v13}, Lׅ/i22;->n(ZZ)V

    .line 1308
    .line 1309
    .line 1310
    goto :goto_1d

    .line 1311
    :goto_1f
    if-eq v3, v2, :cond_65

    .line 1312
    .line 1313
    const v2, 0x7f0d0628

    .line 1314
    .line 1315
    .line 1316
    if-ne v3, v2, :cond_62

    .line 1317
    .line 1318
    goto :goto_20

    .line 1319
    :cond_62
    const v2, 0x7f0d0054

    .line 1320
    .line 1321
    .line 1322
    if-ne v3, v2, :cond_63

    .line 1323
    .line 1324
    const v1, 0x7f0d0032

    .line 1325
    .line 1326
    .line 1327
    const v9, 0x7f0d0032

    .line 1328
    .line 1329
    .line 1330
    goto :goto_21

    .line 1331
    :cond_63
    const v1, 0x7f0d0055

    .line 1332
    .line 1333
    .line 1334
    if-ne v3, v1, :cond_64

    .line 1335
    .line 1336
    const v1, 0x7f0d0030

    .line 1337
    .line 1338
    .line 1339
    const v9, 0x7f0d0030

    .line 1340
    .line 1341
    .line 1342
    goto :goto_21

    .line 1343
    :cond_64
    const/4 v9, 0x0

    .line 1344
    goto :goto_21

    .line 1345
    :cond_65
    :goto_20
    const v1, 0x7f0d0031

    .line 1346
    .line 1347
    .line 1348
    const v9, 0x7f0d0031

    .line 1349
    .line 1350
    .line 1351
    :cond_66
    :goto_21
    invoke-virtual {v12, v9, v13}, Lׅ/do1;->р(IZ)Z

    .line 1352
    .line 1353
    .line 1354
    return-void

    .line 1355
    :cond_67
    const v5, 0x7f0d016d

    .line 1356
    .line 1357
    .line 1358
    if-ne v1, v5, :cond_68

    .line 1359
    .line 1360
    iget v1, v0, Lׅ/i22;->p:I

    .line 1361
    .line 1362
    if-ne v1, v11, :cond_75

    .line 1363
    .line 1364
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 1365
    .line 1366
    .line 1367
    move-result v1

    .line 1368
    const/4 v2, 0x0

    .line 1369
    invoke-virtual {v12, v1, v13, v13, v2}, Lׅ/do1;->r(FZIF)V

    .line 1370
    .line 1371
    .line 1372
    return-void

    .line 1373
    :cond_68
    const v5, 0x7f0d016a

    .line 1374
    .line 1375
    .line 1376
    if-ne v1, v5, :cond_6b

    .line 1377
    .line 1378
    if-ne v3, v14, :cond_69

    .line 1379
    .line 1380
    iget v1, v0, Lׅ/i22;->D:I

    .line 1381
    .line 1382
    const/4 v15, -0x1

    .line 1383
    if-eq v1, v15, :cond_6a

    .line 1384
    .line 1385
    invoke-virtual {v0}, Lׅ/i22;->g()Z

    .line 1386
    .line 1387
    .line 1388
    move-result v1

    .line 1389
    if-eqz v1, :cond_6a

    .line 1390
    .line 1391
    iget v1, v0, Lׅ/i22;->D:I

    .line 1392
    .line 1393
    iget v2, v0, Lׅ/i22;->E:I

    .line 1394
    .line 1395
    iget v3, v0, Lׅ/i22;->F:I

    .line 1396
    .line 1397
    iput v15, v0, Lׅ/i22;->D:I

    .line 1398
    .line 1399
    iput v13, v0, Lׅ/i22;->F:I

    .line 1400
    .line 1401
    iput v13, v0, Lׅ/i22;->E:I

    .line 1402
    .line 1403
    iget-object v4, v0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 1404
    .line 1405
    const/4 v5, 0x0

    .line 1406
    invoke-interface {v4, v1, v2, v3, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1407
    .line 1408
    .line 1409
    goto :goto_22

    .line 1410
    :cond_69
    const/4 v15, -0x1

    .line 1411
    iput v15, v0, Lׅ/i22;->D:I

    .line 1412
    .line 1413
    iput v13, v0, Lׅ/i22;->F:I

    .line 1414
    .line 1415
    iput v13, v0, Lׅ/i22;->E:I

    .line 1416
    .line 1417
    :cond_6a
    :goto_22
    invoke-virtual {v0}, Lׅ/i22;->С()V

    .line 1418
    .line 1419
    .line 1420
    return-void

    .line 1421
    :cond_6b
    const v5, 0x7f0d004e

    .line 1422
    .line 1423
    .line 1424
    if-eq v1, v5, :cond_76

    .line 1425
    .line 1426
    const v5, 0x7f0d0051

    .line 1427
    .line 1428
    .line 1429
    if-eq v1, v5, :cond_76

    .line 1430
    .line 1431
    const v5, 0x7f0d0052

    .line 1432
    .line 1433
    .line 1434
    if-eq v1, v5, :cond_76

    .line 1435
    .line 1436
    const v5, 0x7f0d0628

    .line 1437
    .line 1438
    .line 1439
    if-eq v1, v5, :cond_76

    .line 1440
    .line 1441
    const v5, 0x7f0d0054

    .line 1442
    .line 1443
    .line 1444
    if-ne v1, v5, :cond_6c

    .line 1445
    .line 1446
    goto :goto_27

    .line 1447
    :cond_6c
    const v4, 0x7f0d005d

    .line 1448
    .line 1449
    .line 1450
    if-ne v1, v4, :cond_6f

    .line 1451
    .line 1452
    if-ne v3, v14, :cond_6d

    .line 1453
    .line 1454
    goto :goto_23

    .line 1455
    :cond_6d
    const/4 v14, 0x0

    .line 1456
    :goto_23
    iget-object v1, v0, Lׅ/i22;->o:Lׅ/xu0;

    .line 1457
    .line 1458
    if-eqz v1, :cond_75

    .line 1459
    .line 1460
    check-cast v1, Landroid/view/View;

    .line 1461
    .line 1462
    if-eqz v14, :cond_6e

    .line 1463
    .line 1464
    goto :goto_24

    .line 1465
    :cond_6e
    const/16 v13, 0x8

    .line 1466
    .line 1467
    :goto_24
    invoke-virtual {v1, v13}, Landroid/view/View;->setVisibility(I)V

    .line 1468
    .line 1469
    .line 1470
    return-void

    .line 1471
    :cond_6f
    if-eq v1, v8, :cond_75

    .line 1472
    .line 1473
    const v4, 0x7f0d0055

    .line 1474
    .line 1475
    .line 1476
    if-ne v1, v4, :cond_70

    .line 1477
    .line 1478
    goto :goto_26

    .line 1479
    :cond_70
    const v4, 0x7f0d022d

    .line 1480
    .line 1481
    .line 1482
    if-ne v1, v4, :cond_72

    .line 1483
    .line 1484
    if-ne v2, v14, :cond_71

    .line 1485
    .line 1486
    const/4 v1, 0x1

    .line 1487
    goto :goto_25

    .line 1488
    :cond_71
    const/4 v1, 0x0

    .line 1489
    :goto_25
    xor-int/2addr v1, v14

    .line 1490
    invoke-virtual {v0, v3, v13, v1}, Lׅ/j22;->В(IZZ)V

    .line 1491
    .line 1492
    .line 1493
    return-void

    .line 1494
    :cond_72
    const v2, 0x7f0d022e

    .line 1495
    .line 1496
    .line 1497
    if-ne v1, v2, :cond_74

    .line 1498
    .line 1499
    iget-object v1, v0, Lׅ/j22;->x:Lׅ/sb0;

    .line 1500
    .line 1501
    if-eqz v1, :cond_75

    .line 1502
    .line 1503
    if-eqz v3, :cond_73

    .line 1504
    .line 1505
    iget v2, v1, Lׅ/sb0;->Р:I

    .line 1506
    .line 1507
    if-ne v3, v2, :cond_75

    .line 1508
    .line 1509
    :cond_73
    invoke-virtual {v1, v14, v14}, Lׅ/sb0;->B(ZZ)V

    .line 1510
    .line 1511
    .line 1512
    return-void

    .line 1513
    :cond_74
    const v2, 0x7f0d0092

    .line 1514
    .line 1515
    .line 1516
    if-ne v1, v2, :cond_75

    .line 1517
    .line 1518
    iget-object v1, v0, Lׅ/i22;->Q:Landroid/content/Intent;

    .line 1519
    .line 1520
    if-eqz v1, :cond_75

    .line 1521
    .line 1522
    const v2, 0x7f0d0037

    .line 1523
    .line 1524
    .line 1525
    invoke-static {v15, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1526
    .line 1527
    .line 1528
    move-result-object v2

    .line 1529
    const v3, 0x7f0d03d3

    .line 1530
    .line 1531
    .line 1532
    const/16 v4, 0xf

    .line 1533
    .line 1534
    invoke-interface {v2, v3, v4, v13, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1535
    .line 1536
    .line 1537
    const/4 v5, 0x0

    .line 1538
    iput-object v5, v0, Lׅ/i22;->Q:Landroid/content/Intent;

    .line 1539
    .line 1540
    :cond_75
    :goto_26
    return-void

    .line 1541
    :cond_76
    :goto_27
    and-int v5, v2, p1

    .line 1542
    .line 1543
    if-eqz v5, :cond_77

    .line 1544
    .line 1545
    const/4 v5, 0x1

    .line 1546
    goto :goto_28

    .line 1547
    :cond_77
    const/4 v5, 0x0

    .line 1548
    :goto_28
    iget-object v6, v0, Lׅ/j22;->x:Lׅ/sb0;

    .line 1549
    .line 1550
    if-eqz v6, :cond_78

    .line 1551
    .line 1552
    xor-int/lit8 v7, v5, 0x1

    .line 1553
    .line 1554
    invoke-virtual {v6, v7, v13}, Lׅ/sb0;->B(ZZ)V

    .line 1555
    .line 1556
    .line 1557
    :cond_78
    iget-object v6, v0, Lׅ/i22;->о:Ljava/lang/Object;

    .line 1558
    .line 1559
    if-eqz v5, :cond_7a

    .line 1560
    .line 1561
    if-ne v4, v6, :cond_79

    .line 1562
    .line 1563
    const/4 v13, 0x1

    .line 1564
    :cond_79
    invoke-virtual {v0, v1, v3, v2, v13}, Lׅ/i22;->a(IIIZ)V

    .line 1565
    .line 1566
    .line 1567
    return-void

    .line 1568
    :cond_7a
    invoke-virtual {v0}, Lׅ/i22;->g()Z

    .line 1569
    .line 1570
    .line 1571
    move-result v5

    .line 1572
    if-eqz v5, :cond_7b

    .line 1573
    .line 1574
    invoke-virtual {v0, v1, v3, v2}, Lׅ/i22;->с(III)V

    .line 1575
    .line 1576
    .line 1577
    return-void

    .line 1578
    :cond_7b
    invoke-virtual {v15}, Lcom/auris/widget/app/BasePowerWidgetActivity;->isActivityResumed()Z

    .line 1579
    .line 1580
    .line 1581
    move-result v5

    .line 1582
    if-nez v5, :cond_7c

    .line 1583
    .line 1584
    iput v1, v0, Lׅ/i22;->D:I

    .line 1585
    .line 1586
    iput v3, v0, Lׅ/i22;->E:I

    .line 1587
    .line 1588
    iput v2, v0, Lׅ/i22;->F:I

    .line 1589
    .line 1590
    return-void

    .line 1591
    :cond_7c
    if-ne v4, v6, :cond_7d

    .line 1592
    .line 1593
    const/4 v13, 0x1

    .line 1594
    :cond_7d
    invoke-virtual {v0, v1, v3, v13}, Lׅ/i22;->i(IIZ)V

    .line 1595
    .line 1596
    .line 1597
    return-void

    .line 1598
    :cond_7e
    :goto_29
    invoke-virtual {v0}, Lׅ/i22;->H()Z

    .line 1599
    .line 1600
    .line 1601
    move-result v1

    .line 1602
    const/4 v5, 0x2

    .line 1603
    invoke-virtual {v0, v5, v1}, Lׅ/i22;->b(IZ)V

    .line 1604
    .line 1605
    .line 1606
    return-void

    .line 1607
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    :pswitch_data_1
    .packed-switch -0x2
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final p(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d00a7

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {p0, v0, v1, p1}, Lׅ/i22;->О(IZZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final q(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/i22;->o:Lׅ/xu0;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget p1, p0, Lׅ/i22;->u:I

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auris/widget/player/AnimTimeHelper;->В(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    move v6, p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v6, 0x0

    .line 17
    :goto_0
    iget-object v2, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v7, 0x0

    .line 21
    const v4, 0x7f0d017c

    .line 22
    .line 23
    .line 24
    move-object v3, p0

    .line 25
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lׅ/c40;->e:Lׅ/av1;

    .line 29
    .line 30
    iget p1, p1, Lׅ/qg0;->А:I

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-ne p1, v2, :cond_1

    .line 34
    .line 35
    sget-object p1, Lׅ/c40;->E:Lׅ/xu1;

    .line 36
    .line 37
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 p1, 0x0

    .line 44
    :goto_1
    iget-boolean v4, v3, Lׅ/i22;->J:Z

    .line 45
    .line 46
    if-eq p1, v4, :cond_3

    .line 47
    .line 48
    iput-boolean p1, v3, Lׅ/i22;->J:Z

    .line 49
    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    iget-object p1, v3, Lׅ/i22;->C:Landroid/view/View;

    .line 53
    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    sget-object v1, Lׅ/rx1;->В:Landroid/graphics/Rect;

    .line 57
    .line 58
    invoke-virtual {p1, v1}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 59
    .line 60
    .line 61
    iget p1, v1, Landroid/graphics/Rect;->left:I

    .line 62
    .line 63
    iget v4, v1, Landroid/graphics/Rect;->top:I

    .line 64
    .line 65
    iget v5, v1, Landroid/graphics/Rect;->right:I

    .line 66
    .line 67
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 68
    .line 69
    invoke-interface {v0, p1, v4, v5, v1}, Lׅ/nv0;->х(IIII)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    invoke-interface {v0, v1, v1, v1, v1}, Lׅ/nv0;->х(IIII)V

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_2
    invoke-interface {v0, v6, v2}, Lׅ/xu0;->B(IZ)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_4
    move-object v3, p0

    .line 81
    return-void
.end method

.method public final r(ZZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/high16 p2, 0x10000000

    .line 9
    .line 10
    const/high16 v4, 0x10000000

    .line 11
    .line 12
    :goto_0
    const/4 v5, 0x0

    .line 13
    const v2, 0x7f0d053b

    .line 14
    .line 15
    .line 16
    move-object v1, p0

    .line 17
    move v3, p1

    .line 18
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final r0()Z
    .locals 9

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/i22;->g()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lׅ/c40;->о:Lׅ/xu1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v3, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 20
    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, 0x0

    .line 23
    const v5, 0x7f0d004d

    .line 24
    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v4, p0

    .line 28
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v4, p0

    .line 33
    const v0, 0x7f0d004e

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0, v2, v2, v2}, Lׅ/i22;->a(IIIZ)V

    .line 37
    .line 38
    .line 39
    :goto_0
    const/4 v0, 0x1

    .line 40
    return v0

    .line 41
    :cond_1
    move-object v4, p0

    .line 42
    return v2
.end method

.method public final t(Lcom/auris/widget/base/LoadableBehavior;III)V
    .locals 6

    .line 1
    instance-of p1, p1, Lcom/auris/widget/player/LoadableDraggableButtonsBehavior;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_6

    .line 6
    .line 7
    :cond_0
    invoke-static {p4}, Lׅ/yz1;->x(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    goto :goto_6

    .line 14
    :cond_1
    iget-object p1, p0, Lׅ/j22;->H:Lׅ/do1;

    .line 15
    .line 16
    iget p1, p1, Lׅ/do1;->X:I

    .line 17
    .line 18
    const p4, 0x7f0d002e

    .line 19
    .line 20
    .line 21
    if-ne p1, p4, :cond_2

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    const/4 p1, 0x0

    .line 26
    :goto_0
    iget-object v0, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    add-int/2addr p3, p2

    .line 33
    :goto_1
    if-ge p2, v1, :cond_7

    .line 34
    .line 35
    if-ge p2, p3, :cond_7

    .line 36
    .line 37
    invoke-virtual {v0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const v3, 0x7f0d0136

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    instance-of v4, v3, Ljava/lang/ref/WeakReference;

    .line 49
    .line 50
    if-eqz v4, :cond_3

    .line 51
    .line 52
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lcom/auris/widget/base/LoadableBehavior;

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/4 v3, 0x0

    .line 62
    :goto_2
    instance-of v3, v3, Lcom/auris/widget/player/LoadableDraggableButtonsBehavior;

    .line 63
    .line 64
    if-eqz v3, :cond_4

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_4
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    const v4, 0x7f0d02e5

    .line 72
    .line 73
    .line 74
    const/high16 v5, 0x42c80000    # 100.0f

    .line 75
    .line 76
    if-ne v3, v4, :cond_5

    .line 77
    .line 78
    sget-object v3, Lׅ/c40;->v:Lׅ/av1;

    .line 79
    .line 80
    iget v3, v3, Lׅ/qg0;->А:I

    .line 81
    .line 82
    :goto_3
    int-to-float v3, v3

    .line 83
    div-float/2addr v3, v5

    .line 84
    goto :goto_4

    .line 85
    :cond_5
    sget-object v3, Lׅ/c40;->u:Lׅ/av1;

    .line 86
    .line 87
    iget v3, v3, Lׅ/qg0;->А:I

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :goto_4
    invoke-virtual {v2, p4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Lׅ/zn1;

    .line 95
    .line 96
    if-eqz v4, :cond_6

    .line 97
    .line 98
    iput v3, v4, Lׅ/zn1;->K:F

    .line 99
    .line 100
    iget v5, v4, Lׅ/zn1;->A:I

    .line 101
    .line 102
    or-int/lit16 v5, v5, 0x100

    .line 103
    .line 104
    iput v5, v4, Lׅ/zn1;->A:I

    .line 105
    .line 106
    if-eqz p1, :cond_6

    .line 107
    .line 108
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 109
    .line 110
    .line 111
    :cond_6
    :goto_5
    add-int/lit8 p2, p2, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_7
    :goto_6
    return-void
.end method

.method public final y(Landroid/view/MotionEvent;)Z
    .locals 10

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x2

    .line 7
    if-eq v0, v4, :cond_0

    .line 8
    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    if-ne v0, v1, :cond_8

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 14
    .line 15
    const v5, 0x7f0d00a7

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v5, 0x1

    .line 23
    if-ne v0, v5, :cond_8

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    if-eq v0, v5, :cond_1

    .line 32
    .line 33
    if-eq v0, v2, :cond_1

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_1
    invoke-virtual {p0}, Lׅ/i22;->K()V

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_2
    iget v0, p0, Lׅ/i22;->p:I

    .line 42
    .line 43
    if-eq v0, v4, :cond_3

    .line 44
    .line 45
    if-ne v0, v2, :cond_4

    .line 46
    .line 47
    :cond_3
    iget-object v0, p0, Lׅ/i22;->I:Landroid/view/View;

    .line 48
    .line 49
    if-eqz v0, :cond_5

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-eqz v6, :cond_5

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_5

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    const/4 v7, 0x0

    .line 68
    cmpl-float v6, v6, v7

    .line 69
    .line 70
    if-lez v6, :cond_5

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    const/high16 v7, 0x3f000000    # 0.5f

    .line 77
    .line 78
    add-float/2addr v6, v7

    .line 79
    float-to-int v6, v6

    .line 80
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    add-float/2addr p1, v7

    .line 85
    float-to-int p1, p1

    .line 86
    sget-object v7, Lׅ/rx1;->х:[I

    .line 87
    .line 88
    invoke-virtual {v0, v7}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 89
    .line 90
    .line 91
    aget v8, v7, v3

    .line 92
    .line 93
    aget v7, v7, v5

    .line 94
    .line 95
    if-lt v6, v8, :cond_5

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    add-int/2addr v9, v8

    .line 102
    if-ge v6, v9, :cond_5

    .line 103
    .line 104
    if-lt v6, v7, :cond_5

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    add-int/2addr v0, v7

    .line 111
    if-ge p1, v0, :cond_5

    .line 112
    .line 113
    :cond_4
    iget-object p1, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 114
    .line 115
    iget-object v0, p0, Lׅ/i22;->S:Lׅ/g22;

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 118
    .line 119
    .line 120
    return v3

    .line 121
    :cond_5
    iget p1, p0, Lׅ/i22;->p:I

    .line 122
    .line 123
    if-eq p1, v4, :cond_6

    .line 124
    .line 125
    if-ne p1, v2, :cond_7

    .line 126
    .line 127
    sget-object p1, Lׅ/c40;->o0:Lׅ/xu1;

    .line 128
    .line 129
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 130
    .line 131
    if-eqz p1, :cond_7

    .line 132
    .line 133
    :cond_6
    const/4 v3, 0x1

    .line 134
    :cond_7
    invoke-virtual {p0, v1}, Lׅ/i22;->l(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v5, v5}, Lׅ/i22;->r(ZZ)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Lׅ/i22;->о()V

    .line 141
    .line 142
    .line 143
    if-eqz v3, :cond_8

    .line 144
    .line 145
    invoke-virtual {p0}, Lׅ/i22;->K()V

    .line 146
    .line 147
    .line 148
    :cond_8
    :goto_0
    return v3
.end method

.method public final К(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/auris/widget/MsgBusHostHelper;->fromContextOrThrow(Landroid/content/Context;)Lׅ/dw0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0d015d

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lׅ/dw0;->getMsgBus(I)Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 13
    .line 14
    const v1, 0x7f0d0033

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lׅ/dw0;->getMsgBus(I)Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, p0, Lׅ/i22;->b:Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    const v2, 0x7f0d0034

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v2}, Lׅ/dw0;->getMsgBus(I)Lcom/auris/widget/MsgBus;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lׅ/i22;->g:Lcom/auris/widget/MsgBus;

    .line 31
    .line 32
    invoke-static {p1}, Lׅ/jx1;->В(Landroid/content/Context;)Lׅ/ix1;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Lׅ/ix1;->A()Lׅ/ix1;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lׅ/i22;->d:Lׅ/ix1;

    .line 41
    .line 42
    invoke-interface {p1, v1}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 47
    .line 48
    iget-object p1, p0, Lׅ/i22;->d:Lׅ/ix1;

    .line 49
    .line 50
    invoke-interface {p1, p0}, Lׅ/ix1;->А(Lcom/auris/widget/StateBus;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final Н()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/i22;->S:Lׅ/g22;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, v1, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final О(IZZ)V
    .locals 12

    .line 1
    const/16 v1, 0x9

    .line 2
    .line 3
    const/16 v2, 0x8

    .line 4
    .line 5
    const/4 v3, 0x6

    .line 6
    const/4 v5, 0x3

    .line 7
    const/4 v6, 0x4

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x1

    .line 10
    if-ne p1, v8, :cond_b

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/j22;->А()Z

    .line 13
    .line 14
    .line 15
    move-result v9

    .line 16
    sget-object v10, Lׅ/c40;->e:Lׅ/av1;

    .line 17
    .line 18
    iget v10, v10, Lׅ/qg0;->А:I

    .line 19
    .line 20
    const/4 v11, 0x2

    .line 21
    if-nez v9, :cond_2

    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    if-eq v10, v11, :cond_0

    .line 26
    .line 27
    if-ne v10, v8, :cond_2

    .line 28
    .line 29
    :cond_0
    iget v1, p0, Lׅ/i22;->p:I

    .line 30
    .line 31
    if-ne v1, v6, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/i22;->K()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-virtual {p0, v6}, Lׅ/i22;->l(I)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f0d002f

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v1, p3}, Lׅ/i22;->o(IZ)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v8, p3}, Lׅ/i22;->r(ZZ)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lׅ/j22;->х()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lׅ/i22;->K()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    if-nez v9, :cond_4

    .line 57
    .line 58
    if-ne v10, v11, :cond_4

    .line 59
    .line 60
    iget v1, p0, Lׅ/i22;->p:I

    .line 61
    .line 62
    if-ne v1, v11, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-virtual {p0, v11}, Lׅ/i22;->l(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v8, p3}, Lׅ/i22;->r(ZZ)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0d002d

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1, p3}, Lׅ/i22;->o(IZ)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lׅ/j22;->A()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    if-nez v9, :cond_8

    .line 82
    .line 83
    if-ne v10, v8, :cond_8

    .line 84
    .line 85
    iget v1, p0, Lׅ/i22;->p:I

    .line 86
    .line 87
    if-ne v1, v5, :cond_5

    .line 88
    .line 89
    :goto_0
    return-void

    .line 90
    :cond_5
    invoke-virtual {p0, v5}, Lׅ/i22;->l(I)V

    .line 91
    .line 92
    .line 93
    const v1, 0x7f0d002e

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v1, p3}, Lׅ/i22;->o(IZ)V

    .line 97
    .line 98
    .line 99
    sget-object v1, Lׅ/c40;->z:Lׅ/xu1;

    .line 100
    .line 101
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 102
    .line 103
    if-eqz v1, :cond_6

    .line 104
    .line 105
    const/4 v3, 0x1

    .line 106
    goto :goto_1

    .line 107
    :cond_6
    const/4 v3, 0x2

    .line 108
    :goto_1
    iget-object v0, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 109
    .line 110
    if-eqz p3, :cond_7

    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    goto :goto_2

    .line 114
    :cond_7
    const/high16 v7, 0x10000000

    .line 115
    .line 116
    const/high16 v4, 0x10000000

    .line 117
    .line 118
    :goto_2
    const/4 v5, 0x0

    .line 119
    const v2, 0x7f0d053b

    .line 120
    .line 121
    .line 122
    move-object v1, p0

    .line 123
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lׅ/j22;->х()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_8
    iget v9, p0, Lׅ/i22;->p:I

    .line 131
    .line 132
    const/4 v10, -0x2

    .line 133
    if-eq v9, v10, :cond_a

    .line 134
    .line 135
    const/4 v10, -0x1

    .line 136
    if-eq v9, v10, :cond_a

    .line 137
    .line 138
    if-eqz v9, :cond_a

    .line 139
    .line 140
    if-eq v9, v8, :cond_a

    .line 141
    .line 142
    if-eq v9, v5, :cond_a

    .line 143
    .line 144
    if-eq v9, v6, :cond_a

    .line 145
    .line 146
    if-eq v9, v3, :cond_9

    .line 147
    .line 148
    if-eq v9, v2, :cond_a

    .line 149
    .line 150
    if-eq v9, v1, :cond_a

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_9
    invoke-virtual {p0, v8, v7}, Lׅ/i22;->r(ZZ)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_a
    invoke-virtual {p0, v8, p3}, Lׅ/i22;->r(ZZ)V

    .line 158
    .line 159
    .line 160
    :goto_3
    invoke-virtual {p0}, Lׅ/i22;->h()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v8}, Lׅ/i22;->l(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Lׅ/j22;->х()V

    .line 167
    .line 168
    .line 169
    const/4 v3, 0x0

    .line 170
    const/4 v5, 0x0

    .line 171
    const v1, 0x7f0d002c

    .line 172
    .line 173
    .line 174
    const v2, 0x7f0d0053

    .line 175
    .line 176
    .line 177
    move-object v0, p0

    .line 178
    move v4, p3

    .line 179
    invoke-virtual/range {v0 .. v5}, Lׅ/i22;->O(IIIZZ)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_b
    iget v8, p0, Lׅ/i22;->p:I

    .line 184
    .line 185
    if-eqz v8, :cond_f

    .line 186
    .line 187
    if-eq v8, v3, :cond_d

    .line 188
    .line 189
    if-eq v8, v5, :cond_c

    .line 190
    .line 191
    if-eq v8, v6, :cond_c

    .line 192
    .line 193
    if-eq v8, v2, :cond_c

    .line 194
    .line 195
    if-eq v8, v1, :cond_c

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_c
    invoke-virtual {p0, v7, p3}, Lׅ/i22;->r(ZZ)V

    .line 199
    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_d
    invoke-virtual {p0, v7, v7}, Lׅ/i22;->r(ZZ)V

    .line 203
    .line 204
    .line 205
    :goto_4
    invoke-virtual {p0}, Lׅ/i22;->h()V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v7}, Lׅ/i22;->l(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lׅ/j22;->х()V

    .line 212
    .line 213
    .line 214
    iget-object v1, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 215
    .line 216
    invoke-static {v1}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-eqz v2, :cond_e

    .line 221
    .line 222
    const/4 v2, 0x0

    .line 223
    iput-object v2, v1, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 224
    .line 225
    :cond_e
    const/4 v3, 0x0

    .line 226
    const/4 v5, 0x0

    .line 227
    const/4 v1, 0x0

    .line 228
    const v2, 0x7f0d0053

    .line 229
    .line 230
    .line 231
    move-object v0, p0

    .line 232
    move v4, p3

    .line 233
    invoke-virtual/range {v0 .. v5}, Lׅ/i22;->O(IIIZZ)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_f
    invoke-virtual {p0, v7, p3}, Lׅ/i22;->r(ZZ)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, Lׅ/i22;->h()V

    .line 241
    .line 242
    .line 243
    return-void
.end method

.method public final Р()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/i22;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lׅ/i22;->j:Z

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/j22;->y:Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getInOutSaveState()Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const/4 v6, 0x0

    .line 17
    if-eqz v3, :cond_6

    .line 18
    .line 19
    const-string v0, "pa_page"

    .line 20
    .line 21
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_4

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/high16 v4, 0x10000000

    .line 32
    .line 33
    const/4 v5, -0x1

    .line 34
    sparse-switch v2, :sswitch_data_0

    .line 35
    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :sswitch_0
    const-string v2, "main"

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :sswitch_1
    const-string v2, "lib"

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    const-string v0, "lib_uri"

    .line 56
    .line 57
    invoke-virtual {v3, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroid/net/Uri;

    .line 62
    .line 63
    const-string v2, "lib_pos"

    .line 64
    .line 65
    invoke-virtual {v3, v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eq v3, v5, :cond_1

    .line 70
    .line 71
    const/high16 v4, 0x30000000

    .line 72
    .line 73
    :cond_1
    move-object v5, v0

    .line 74
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 75
    .line 76
    const v2, 0x7f0d004d

    .line 77
    .line 78
    .line 79
    move-object v1, p0

    .line 80
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :sswitch_2
    const-string v2, "eq"

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    const-string v0, "eq_tab"

    .line 93
    .line 94
    invoke-virtual {v3, v0, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    const v2, 0x7f0d0051

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v2, v0, v4, v6}, Lׅ/i22;->a(IIIZ)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :sswitch_3
    const-string v2, "search"

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_2

    .line 112
    .line 113
    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    const/high16 v4, 0x10000000

    .line 121
    .line 122
    const v2, 0x7f0d004f

    .line 123
    .line 124
    .line 125
    move-object v1, p0

    .line 126
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :sswitch_4
    const-string v2, "lyrics"

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_2

    .line 137
    .line 138
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 139
    .line 140
    const/4 v3, 0x0

    .line 141
    const/4 v5, 0x0

    .line 142
    const v2, 0x7f0d053c

    .line 143
    .line 144
    .line 145
    const/high16 v4, 0x10000000

    .line 146
    .line 147
    move-object v1, p0

    .line 148
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_2
    :goto_0
    iget v0, p0, Lׅ/i22;->p:I

    .line 153
    .line 154
    if-eq v0, v5, :cond_3

    .line 155
    .line 156
    const/4 v2, -0x2

    .line 157
    if-ne v0, v2, :cond_4

    .line 158
    .line 159
    :cond_3
    invoke-virtual {p0}, Lׅ/i22;->C()V

    .line 160
    .line 161
    .line 162
    :cond_4
    :goto_1
    sget-object v0, Lׅ/c40;->I:Lׅ/ti0;

    .line 163
    .line 164
    iget v0, v0, Lׅ/qg0;->А:I

    .line 165
    .line 166
    and-int/lit8 v0, v0, 0x4

    .line 167
    .line 168
    if-nez v0, :cond_5

    .line 169
    .line 170
    invoke-virtual {p0, v6, v6, v6}, Lׅ/j22;->В(IZZ)V

    .line 171
    .line 172
    .line 173
    :cond_5
    :goto_2
    return-void

    .line 174
    :cond_6
    sget-object v3, Lׅ/c40;->I:Lׅ/ti0;

    .line 175
    .line 176
    iget v3, v3, Lׅ/qg0;->А:I

    .line 177
    .line 178
    and-int/lit8 v3, v3, 0x4

    .line 179
    .line 180
    if-nez v3, :cond_7

    .line 181
    .line 182
    invoke-virtual {p0, v6, v0, v6}, Lׅ/j22;->В(IZZ)V

    .line 183
    .line 184
    .line 185
    :cond_7
    invoke-virtual {v2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {p0, v0}, Lׅ/i22;->P(Landroid/content/Intent;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :sswitch_data_0
    .sparse-switch
        -0x40d6180c -> :sswitch_4
        -0x36059a58 -> :sswitch_3
        0xcac -> :sswitch_2
        0x1a285 -> :sswitch_1
        0x3305b9 -> :sswitch_0
    .end sparse-switch
.end method

.method public final С()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i22;->L:Lׅ/ac;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lׅ/i22;->p:I

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/i22;->g()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lׅ/i22;->M:Z

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lׅ/i22;->M:Z

    .line 23
    .line 24
    iget-object v0, p0, Lׅ/i22;->L:Lׅ/ac;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Lׅ/ac;->B(Lׅ/yb;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    iget-boolean v0, p0, Lׅ/i22;->M:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, Lׅ/i22;->M:Z

    .line 36
    .line 37
    iget-object v0, p0, Lׅ/i22;->L:Lׅ/ac;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Lׅ/ac;->х(Lׅ/yb;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method public final о()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/j22;->Р:Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iput-object p0, v0, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lׅ/i22;->S:Lׅ/g22;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    const v3, 0x7f0d002f

    .line 23
    .line 24
    .line 25
    const v4, 0x7f0d0053

    .line 26
    .line 27
    .line 28
    const/4 v6, 0x1

    .line 29
    move-object v2, p0

    .line 30
    invoke-virtual/range {v2 .. v7}, Lׅ/i22;->O(IIIZZ)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/j22;->х()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final р(Z)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/i22;->p:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-eq v0, v1, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x5

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/16 v1, 0xa

    .line 19
    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v0, Lׅ/c40;->f:Lׅ/xu1;

    .line 24
    .line 25
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    sget-object v0, Lׅ/c40;->e:Lׅ/av1;

    .line 30
    .line 31
    iget v0, v0, Lׅ/qg0;->А:I

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 36
    .line 37
    const v1, 0x7f0d00a7

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x1

    .line 45
    if-ne v0, v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lׅ/i22;->q(Z)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    return-void

    .line 51
    :cond_2
    invoke-virtual {p0, p1}, Lׅ/i22;->q(Z)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final с(III)V
    .locals 13

    .line 1
    const/4 v2, -0x1

    .line 2
    iput v2, p0, Lׅ/i22;->D:I

    .line 3
    .line 4
    const/4 v6, 0x0

    .line 5
    iput v6, p0, Lׅ/i22;->F:I

    .line 6
    .line 7
    iput v6, p0, Lׅ/i22;->E:I

    .line 8
    .line 9
    const/high16 v4, 0x10000000

    .line 10
    .line 11
    and-int v4, p3, v4

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    const/4 v7, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v7, 0x0

    .line 19
    :goto_0
    if-eqz v7, :cond_1

    .line 20
    .line 21
    const/high16 v4, 0x40000000    # 2.0f

    .line 22
    .line 23
    and-int v4, p3, v4

    .line 24
    .line 25
    if-eqz v4, :cond_1

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v4, 0x0

    .line 30
    :goto_1
    const v8, 0x7f0d004e

    .line 31
    .line 32
    .line 33
    const/4 v9, 0x5

    .line 34
    const/4 v10, 0x7

    .line 35
    const/4 v11, 0x6

    .line 36
    const/16 v12, 0xa

    .line 37
    .line 38
    if-ne p1, v8, :cond_3

    .line 39
    .line 40
    iget v0, p0, Lׅ/i22;->p:I

    .line 41
    .line 42
    const/4 v3, -0x2

    .line 43
    if-eq v0, v3, :cond_2

    .line 44
    .line 45
    if-eq v0, v2, :cond_2

    .line 46
    .line 47
    if-eq v0, v9, :cond_2

    .line 48
    .line 49
    if-eq v0, v11, :cond_2

    .line 50
    .line 51
    if-eq v0, v10, :cond_2

    .line 52
    .line 53
    if-eq v0, v12, :cond_2

    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 58
    .line 59
    const v2, 0x7f0d00a7

    .line 60
    .line 61
    .line 62
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p0, v0, v5, v7}, Lׅ/i22;->О(IZZ)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    const v8, 0x7f0d0052

    .line 71
    .line 72
    .line 73
    if-ne p1, v8, :cond_5

    .line 74
    .line 75
    iget v0, p0, Lׅ/i22;->p:I

    .line 76
    .line 77
    if-eq v0, v11, :cond_4

    .line 78
    .line 79
    if-eq v0, v10, :cond_4

    .line 80
    .line 81
    if-eq v0, v12, :cond_4

    .line 82
    .line 83
    packed-switch v0, :pswitch_data_0

    .line 84
    .line 85
    .line 86
    goto/16 :goto_3

    .line 87
    .line 88
    :pswitch_0
    invoke-virtual {p0}, Lׅ/i22;->Н()V

    .line 89
    .line 90
    .line 91
    :cond_4
    :pswitch_1
    invoke-virtual {p0, v9, v6, v7, v4}, Lׅ/i22;->у(IIZZ)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_5
    const v8, 0x7f0d0628

    .line 96
    .line 97
    .line 98
    if-ne p1, v8, :cond_6

    .line 99
    .line 100
    iget v0, p0, Lׅ/i22;->p:I

    .line 101
    .line 102
    packed-switch v0, :pswitch_data_1

    .line 103
    .line 104
    .line 105
    goto/16 :goto_3

    .line 106
    .line 107
    :pswitch_2
    invoke-virtual {p0}, Lׅ/i22;->Н()V

    .line 108
    .line 109
    .line 110
    :pswitch_3
    invoke-virtual {p0, v12, v6, v7, v4}, Lׅ/i22;->у(IIZZ)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_6
    const v8, 0x7f0d0051

    .line 115
    .line 116
    .line 117
    if-ne p1, v8, :cond_b

    .line 118
    .line 119
    iget v0, p0, Lׅ/i22;->p:I

    .line 120
    .line 121
    if-eq v0, v12, :cond_7

    .line 122
    .line 123
    packed-switch v0, :pswitch_data_2

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :pswitch_4
    invoke-virtual {p0}, Lׅ/i22;->Н()V

    .line 128
    .line 129
    .line 130
    :cond_7
    :pswitch_5
    iget v0, p0, Lׅ/i22;->p:I

    .line 131
    .line 132
    if-ne v0, v11, :cond_9

    .line 133
    .line 134
    iget-object v0, p0, Lׅ/j22;->x:Lׅ/sb0;

    .line 135
    .line 136
    if-eqz v0, :cond_8

    .line 137
    .line 138
    invoke-virtual {p0, v6, v6, v6}, Lׅ/j22;->В(IZZ)V

    .line 139
    .line 140
    .line 141
    :cond_8
    if-eq p2, v2, :cond_d

    .line 142
    .line 143
    sget-object v0, Lׅ/c40;->o:Lׅ/pg0;

    .line 144
    .line 145
    iget v2, v0, Lׅ/qg0;->А:I

    .line 146
    .line 147
    if-eq p2, v2, :cond_d

    .line 148
    .line 149
    invoke-virtual {v0, p2}, Lׅ/qg0;->у(I)V

    .line 150
    .line 151
    .line 152
    iput-boolean v5, p0, Lׅ/i22;->N:Z

    .line 153
    .line 154
    iget-object v0, p0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 155
    .line 156
    const/4 v4, 0x0

    .line 157
    const/4 v5, 0x0

    .line 158
    const v2, 0x7f0d0055

    .line 159
    .line 160
    .line 161
    move-object v1, p0

    .line 162
    move v3, p2

    .line 163
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_9
    if-eq p2, v2, :cond_a

    .line 168
    .line 169
    sget-object v0, Lׅ/c40;->o:Lׅ/pg0;

    .line 170
    .line 171
    invoke-virtual {v0, p2}, Lׅ/qg0;->у(I)V

    .line 172
    .line 173
    .line 174
    iput-boolean v5, p0, Lׅ/i22;->N:Z

    .line 175
    .line 176
    move v8, p2

    .line 177
    goto :goto_2

    .line 178
    :cond_a
    sget-object v0, Lׅ/c40;->o:Lׅ/pg0;

    .line 179
    .line 180
    iget v0, v0, Lׅ/qg0;->А:I

    .line 181
    .line 182
    move v8, v0

    .line 183
    :goto_2
    iget-object v0, p0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 184
    .line 185
    const/4 v4, 0x0

    .line 186
    const/4 v5, 0x0

    .line 187
    const v2, 0x7f0d0231

    .line 188
    .line 189
    .line 190
    const/4 v3, 0x0

    .line 191
    move-object v1, p0

    .line 192
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v11, v8, v7, v6}, Lׅ/i22;->у(IIZZ)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_b
    const v2, 0x7f0d004f

    .line 200
    .line 201
    .line 202
    if-eq p1, v2, :cond_c

    .line 203
    .line 204
    const v2, 0x7f0d0054

    .line 205
    .line 206
    .line 207
    if-ne p1, v2, :cond_d

    .line 208
    .line 209
    :cond_c
    iget v0, p0, Lׅ/i22;->p:I

    .line 210
    .line 211
    if-eq v0, v12, :cond_e

    .line 212
    .line 213
    packed-switch v0, :pswitch_data_3

    .line 214
    .line 215
    .line 216
    :cond_d
    :goto_3
    return-void

    .line 217
    :pswitch_6
    invoke-virtual {p0}, Lׅ/i22;->Н()V

    .line 218
    .line 219
    .line 220
    :cond_e
    :pswitch_7
    invoke-virtual {p0, v10, v6, v7, v4}, Lׅ/i22;->у(IIZZ)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    nop

    .line 225
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    :pswitch_data_1
    .packed-switch -0x2
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    :pswitch_data_2
    .packed-switch -0x2
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch

    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    :pswitch_data_3
    .packed-switch -0x2
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_7
        :pswitch_7
    .end packed-switch
.end method

.method public final у(IIZZ)V
    .locals 8

    .line 1
    const/4 v0, 0x5

    .line 2
    const v1, 0x7f0d0031

    .line 3
    .line 4
    .line 5
    if-eq p1, v0, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x7

    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0xa

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const v0, 0x7f0d0628

    .line 18
    .line 19
    .line 20
    const v3, 0x7f0d0031

    .line 21
    .line 22
    .line 23
    const v4, 0x7f0d0628

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p2, Ljava/lang/AssertionError;

    .line 28
    .line 29
    invoke-direct {p2, p1}, Ljava/lang/AssertionError;-><init>(I)V

    .line 30
    .line 31
    .line 32
    throw p2

    .line 33
    :cond_1
    const v1, 0x7f0d0032

    .line 34
    .line 35
    .line 36
    const v0, 0x7f0d0054

    .line 37
    .line 38
    .line 39
    const v3, 0x7f0d0032

    .line 40
    .line 41
    .line 42
    const v4, 0x7f0d0054

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const v1, 0x7f0d0030

    .line 47
    .line 48
    .line 49
    const v0, 0x7f0d0055

    .line 50
    .line 51
    .line 52
    const v3, 0x7f0d0030

    .line 53
    .line 54
    .line 55
    const v4, 0x7f0d0055

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const v0, 0x7f0d0052

    .line 60
    .line 61
    .line 62
    const v3, 0x7f0d0031

    .line 63
    .line 64
    .line 65
    const v4, 0x7f0d0052

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {p0, p1}, Lׅ/i22;->l(I)V

    .line 69
    .line 70
    .line 71
    move-object v2, p0

    .line 72
    move v5, p2

    .line 73
    move v6, p3

    .line 74
    move v7, p4

    .line 75
    invoke-virtual/range {v2 .. v7}, Lׅ/i22;->O(IIIZZ)V

    .line 76
    .line 77
    .line 78
    return-void
.end method
