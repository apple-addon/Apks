.class public final Lׅ/v12;
.super Lׅ/w12;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lcom/maxmpz/widget/StateBus;
.implements Lׅ/gm1;
.implements Lׅ/uy0;
.implements Lׅ/cm0;
.implements Lׅ/xb;


# static fields
.field public static T:Z


# instance fields
.field public C:Landroid/view/View;

.field public D:I

.field public E:I

.field public F:I

.field public final G:Lׅ/sk0;

.field public I:Landroid/view/View;

.field public J:Z

.field public L:Lׅ/zb;

.field public M:Z

.field public N:Z

.field public O:I

.field public Q:Landroid/content/Intent;

.field public final R:Lׅ/cx;

.field public final S:Lׅ/t12;

.field public a:Lcom/maxmpz/widget/MsgBus;

.field public b:Lcom/maxmpz/widget/MsgBus;

.field public c:J

.field public d:Lׅ/bx1;

.field public e:Lcom/maxmpz/widget/StateBus;

.field public f:Lcom/maxmpz/widget/MsgBus;

.field public g:Lcom/maxmpz/widget/MsgBus;

.field public h:Lcom/maxmpz/widget/StateBus;

.field public i:Z

.field public j:Z

.field public final k:F

.field public final l:F

.field public final m:F

.field public final n:F

.field public o:Lׅ/st0;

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
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1, p5}, Lׅ/w12;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lׅ/v12;->p:I

    .line 6
    .line 7
    new-instance v1, Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lׅ/v12;->о:Ljava/lang/Object;

    .line 13
    .line 14
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 15
    .line 16
    iput-object v1, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    iput-object v1, p0, Lׅ/v12;->b:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    sget-object v2, Lׅ/bx1;->Н:Lׅ/sw0;

    .line 21
    .line 22
    iput-object v2, p0, Lׅ/v12;->d:Lׅ/bx1;

    .line 23
    .line 24
    sget-object v2, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 25
    .line 26
    iput-object v2, p0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 27
    .line 28
    iput-object v1, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    iput-object v1, p0, Lׅ/v12;->g:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    iput-object v2, p0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 33
    .line 34
    const/16 v1, 0xfa

    .line 35
    .line 36
    iput v1, p0, Lׅ/v12;->t:I

    .line 37
    .line 38
    iput v1, p0, Lׅ/v12;->u:I

    .line 39
    .line 40
    const/16 v2, 0x96

    .line 41
    .line 42
    iput v2, p0, Lׅ/v12;->v:I

    .line 43
    .line 44
    iput v1, p0, Lׅ/v12;->w:I

    .line 45
    .line 46
    iput v0, p0, Lׅ/v12;->D:I

    .line 47
    .line 48
    new-instance v0, Lׅ/sk0;

    .line 49
    .line 50
    invoke-direct {v0}, Lׅ/sk0;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lׅ/v12;->G:Lׅ/sk0;

    .line 54
    .line 55
    new-instance v3, Lׅ/cx;

    .line 56
    .line 57
    const/4 v4, 0x4

    .line 58
    invoke-direct {v3, v4}, Lׅ/cx;-><init>(I)V

    .line 59
    .line 60
    .line 61
    iput-object v3, p0, Lׅ/v12;->R:Lׅ/cx;

    .line 62
    .line 63
    new-instance v3, Lׅ/t12;

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    invoke-direct {v3, p0, v5}, Lׅ/t12;-><init>(Lׅ/v12;I)V

    .line 67
    .line 68
    .line 69
    iput-object v3, p0, Lׅ/v12;->S:Lׅ/t12;

    .line 70
    .line 71
    sget-object v3, Lׅ/m91;->P0:[I

    .line 72
    .line 73
    invoke-virtual {p1, p2, v3, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    const/4 p3, 0x3

    .line 78
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    int-to-float p3, p3

    .line 83
    const p4, 0x3a83126f    # 0.001f

    .line 84
    .line 85
    .line 86
    mul-float p3, p3, p4

    .line 87
    .line 88
    iput p3, p0, Lׅ/v12;->m:F

    .line 89
    .line 90
    const/4 p3, 0x0

    .line 91
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    int-to-float v3, v3

    .line 96
    mul-float v3, v3, p4

    .line 97
    .line 98
    iput v3, p0, Lׅ/v12;->k:F

    .line 99
    .line 100
    const/16 v3, 0xd

    .line 101
    .line 102
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    int-to-float v3, v3

    .line 107
    mul-float v3, v3, p4

    .line 108
    .line 109
    iput v3, p0, Lׅ/v12;->l:F

    .line 110
    .line 111
    invoke-virtual {p2, v5, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    int-to-float v3, v3

    .line 116
    mul-float v3, v3, p4

    .line 117
    .line 118
    iput v3, p0, Lׅ/v12;->n:F

    .line 119
    .line 120
    const/4 v3, 0x2

    .line 121
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    int-to-float v3, v3

    .line 126
    mul-float v3, v3, p4

    .line 127
    .line 128
    iput v3, p0, Lׅ/v12;->q:F

    .line 129
    .line 130
    invoke-virtual {p2, v4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    int-to-float v3, v3

    .line 135
    mul-float v3, v3, p4

    .line 136
    .line 137
    iput v3, p0, Lׅ/v12;->r:F

    .line 138
    .line 139
    const/4 v3, 0x5

    .line 140
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    int-to-float v3, v3

    .line 145
    mul-float v3, v3, p4

    .line 146
    .line 147
    iput v3, p0, Lׅ/v12;->s:F

    .line 148
    .line 149
    const/4 p4, 0x7

    .line 150
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 151
    .line 152
    .line 153
    move-result p4

    .line 154
    iput p4, p0, Lׅ/v12;->t:I

    .line 155
    .line 156
    const/16 p4, 0x8

    .line 157
    .line 158
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 159
    .line 160
    .line 161
    move-result p4

    .line 162
    iput p4, p0, Lׅ/v12;->u:I

    .line 163
    .line 164
    const/16 p4, 0x9

    .line 165
    .line 166
    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 167
    .line 168
    .line 169
    move-result p4

    .line 170
    iput p4, p0, Lׅ/v12;->v:I

    .line 171
    .line 172
    const/16 p4, 0xa

    .line 173
    .line 174
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 175
    .line 176
    .line 177
    move-result p4

    .line 178
    iput p4, p0, Lׅ/v12;->w:I

    .line 179
    .line 180
    const/16 p4, 0xb

    .line 181
    .line 182
    iget v1, v0, Lׅ/sk0;->В:I

    .line 183
    .line 184
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 185
    .line 186
    .line 187
    move-result p4

    .line 188
    iput p4, v0, Lׅ/sk0;->В:I

    .line 189
    .line 190
    const/16 p4, 0xc

    .line 191
    .line 192
    iget v1, v0, Lׅ/sk0;->B:I

    .line 193
    .line 194
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 195
    .line 196
    .line 197
    move-result p4

    .line 198
    iput p4, v0, Lׅ/sk0;->B:I

    .line 199
    .line 200
    const/16 p4, 0xe

    .line 201
    .line 202
    iget v1, v0, Lׅ/sk0;->А:I

    .line 203
    .line 204
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 205
    .line 206
    .line 207
    move-result p4

    .line 208
    iput p4, v0, Lׅ/sk0;->А:I

    .line 209
    .line 210
    const/16 p4, 0x10

    .line 211
    .line 212
    iget v1, v0, Lׅ/sk0;->A:I

    .line 213
    .line 214
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 215
    .line 216
    .line 217
    move-result p4

    .line 218
    iput p4, v0, Lׅ/sk0;->A:I

    .line 219
    .line 220
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 221
    .line 222
    const/16 v0, 0x1d

    .line 223
    .line 224
    if-lt p4, v0, :cond_0

    .line 225
    .line 226
    const/16 p4, 0xf

    .line 227
    .line 228
    invoke-virtual {p2, p4, p3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 229
    .line 230
    .line 231
    move-result p3

    .line 232
    iput p3, p0, Lׅ/w12;->B:I

    .line 233
    .line 234
    goto :goto_0

    .line 235
    :cond_0
    iput p3, p0, Lׅ/w12;->B:I

    .line 236
    .line 237
    :goto_0
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, p1}, Lׅ/v12;->К(Landroid/content/Context;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p5}, Landroid/view/View;->isAttachedToWindow()Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-eqz p1, :cond_1

    .line 248
    .line 249
    invoke-virtual {p0}, Lׅ/v12;->f()V

    .line 250
    .line 251
    .line 252
    :cond_1
    return-void
.end method


# virtual methods
.method public final B0(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final C()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/v12;->l(I)V

    .line 3
    .line 4
    .line 5
    const v1, 0x7f0d0053

    .line 6
    .line 7
    .line 8
    iput v1, p0, Lׅ/v12;->с:I

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lׅ/v12;->p(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1, v0, v0}, Lׅ/v12;->j(IIZ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final G(IZZ)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p3}, Lׅ/v12;->р(Z)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final H()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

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
    iget v0, p0, Lׅ/v12;->p:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/w12;->А()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/v12;->S:Lׅ/t12;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lׅ/v12;->s:F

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
    sget-object v3, Lׅ/q20;->G:Lׅ/pt1;

    .line 27
    .line 28
    iget v3, v3, Lׅ/zf0;->А:I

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
    iget-object v0, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 2
    .line 3
    iget v1, v0, Lׅ/rm1;->X:I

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
    invoke-virtual {p0}, Lׅ/v12;->H()Z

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
    iput p2, p0, Lׅ/v12;->с:I

    .line 24
    .line 25
    iget-object v6, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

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
    invoke-static {p1}, Lׅ/lz1;->X(I)Z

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
    invoke-static {v1}, Lׅ/lz1;->X(I)Z

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-eqz v8, :cond_5

    .line 56
    .line 57
    :cond_4
    iget v1, p0, Lׅ/v12;->m:F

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
    invoke-static {v1}, Lׅ/lz1;->X(I)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_7

    .line 68
    .line 69
    :cond_6
    invoke-static {p1}, Lׅ/lz1;->x(I)Z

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
    invoke-static {p1}, Lׅ/lz1;->X(I)Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_9

    .line 82
    .line 83
    :cond_8
    invoke-static {v1}, Lׅ/lz1;->x(I)Z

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
    iget v1, p0, Lׅ/v12;->n:F

    .line 96
    .line 97
    invoke-static {v1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    goto :goto_5

    .line 102
    :cond_a
    iget v8, p0, Lׅ/w12;->K:I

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
    iget v1, p0, Lׅ/v12;->q:F

    .line 110
    .line 111
    invoke-static {v1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    goto :goto_5

    .line 116
    :cond_c
    :goto_3
    iget v1, p0, Lׅ/v12;->k:F

    .line 117
    .line 118
    invoke-static {v1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    goto :goto_5

    .line 123
    :cond_d
    :goto_4
    iget v1, p0, Lׅ/v12;->s:F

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
    iget v1, p0, Lׅ/v12;->l:F

    .line 133
    .line 134
    invoke-static {v1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    :cond_e
    if-eqz v5, :cond_f

    .line 139
    .line 140
    sget-boolean p5, Lׅ/v12;->T:Z

    .line 141
    .line 142
    if-nez p5, :cond_f

    .line 143
    .line 144
    sput-boolean v3, Lׅ/v12;->T:Z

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
    invoke-virtual {v0, p1, v8, v2, p0}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_11
    const/4 p5, 0x0

    .line 164
    :goto_7
    invoke-virtual {p0, p2, p3, p4}, Lׅ/v12;->j(IIZ)V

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
    invoke-virtual {p0, p5}, Lׅ/v12;->d(Z)V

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
    sget-object p1, Lׅ/q20;->g:Lׅ/mt1;

    .line 194
    .line 195
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 196
    .line 197
    if-nez p1, :cond_16

    .line 198
    .line 199
    invoke-virtual {p0, p5, v3}, Lׅ/v12;->n(ZZ)V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_15
    :goto_8
    invoke-virtual {p0, p5, v2}, Lׅ/v12;->n(ZZ)V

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
    sget-object v0, Lׅ/q20;->o:Lׅ/mt1;

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 8
    .line 9
    const v6, 0x7f0d0037

    .line 10
    .line 11
    .line 12
    iget-object v7, v1, Lׅ/w12;->y:Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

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
    const-string v3, "com.maxmpz.audioplayer.ACTION_SHOW_CURRENT"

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
    const-string v3, "com.maxmpz.audioplayer.ACTION_OPEN_LIST_AND_PLAY"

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
    const-string v3, "com.maxmpz.audioplayer.ACTION_OPEN_LIBRARY"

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
    const-string v3, "com.maxmpz.audioplayer.ACTION_SHOW_LIST"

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
    const-string v3, "com.maxmpz.audioplayer.ACTION_OPEN_EQ"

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
    const-string v3, "com.maxmpz.audioplayer.ACTION_OPEN_MAIN"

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
    invoke-static {v7, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    iget v0, v1, Lׅ/v12;->p:I

    .line 207
    .line 208
    if-ne v0, v8, :cond_18

    .line 209
    .line 210
    invoke-virtual {v1, v15}, Lׅ/v12;->l(I)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :pswitch_0
    iget-object v0, v1, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 215
    .line 216
    const v2, 0x7f0d00a2

    .line 217
    .line 218
    .line 219
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    check-cast v0, Lׅ/m22;

    .line 224
    .line 225
    if-eqz v0, :cond_9

    .line 226
    .line 227
    invoke-virtual {v0, v9}, Lׅ/m22;->В(Z)Landroid/net/Uri$Builder;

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
    iget v3, v0, Lׅ/m22;->y:I

    .line 236
    .line 237
    iget-object v0, v1, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 238
    .line 239
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-static {v0, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_9
    iget-object v0, v1, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :goto_2
    iget v0, v1, Lׅ/v12;->p:I

    .line 269
    .line 270
    if-ne v0, v8, :cond_18

    .line 271
    .line 272
    invoke-virtual {v1, v15}, Lׅ/v12;->l(I)V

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
    invoke-static {v7, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    iget-object v0, v1, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    if-eqz v16, :cond_b

    .line 326
    .line 327
    iget-object v0, v1, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 328
    .line 329
    invoke-interface {v0, v11}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-eqz v0, :cond_a

    .line 334
    .line 335
    invoke-static {v7, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-interface {v0, v13, v10, v9, v12}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    goto :goto_5

    .line 343
    :cond_a
    iput-object v12, v1, Lׅ/v12;->Q:Landroid/content/Intent;

    .line 344
    .line 345
    :cond_b
    :goto_5
    iget v0, v1, Lׅ/v12;->p:I

    .line 346
    .line 347
    if-ne v0, v8, :cond_18

    .line 348
    .line 349
    invoke-virtual {v1, v15}, Lׅ/v12;->l(I)V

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
    invoke-virtual {v1, v14, v0, v9, v9}, Lׅ/v12;->a(IIIZ)V

    .line 361
    .line 362
    .line 363
    iget v0, v1, Lׅ/v12;->p:I

    .line 364
    .line 365
    if-ne v0, v8, :cond_18

    .line 366
    .line 367
    invoke-virtual {v1, v15}, Lׅ/v12;->l(I)V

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
    iget-object v0, v1, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 381
    .line 382
    invoke-interface {v0, v11}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 383
    .line 384
    .line 385
    move-result v0

    .line 386
    if-eqz v0, :cond_c

    .line 387
    .line 388
    invoke-static {v7, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    invoke-interface {v0, v2, v10, v9, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    goto :goto_3

    .line 396
    :cond_c
    iput-object v5, v1, Lׅ/v12;->Q:Landroid/content/Intent;

    .line 397
    .line 398
    goto :goto_3

    .line 399
    :pswitch_6
    iget v0, v1, Lׅ/v12;->p:I

    .line 400
    .line 401
    if-ne v0, v8, :cond_d

    .line 402
    .line 403
    invoke-virtual {v1}, Lׅ/v12;->C()V

    .line 404
    .line 405
    .line 406
    goto :goto_3

    .line 407
    :cond_d
    invoke-virtual {v1, v13, v9, v12, v9}, Lׅ/v12;->a(IIIZ)V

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
    const-string v3, "com.maxmpz.audioplayer.PlayerUIActivity"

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
    const-string v3, "com.maxmpz.audioplayer.PlayListActivity"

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
    const-string v3, "com.maxmpz.audioplayer.EqActivity"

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
    iget v0, v1, Lׅ/v12;->p:I

    .line 472
    .line 473
    if-ne v0, v8, :cond_12

    .line 474
    .line 475
    invoke-virtual {v1}, Lׅ/v12;->C()V

    .line 476
    .line 477
    .line 478
    const/4 v0, 0x0

    .line 479
    goto :goto_9

    .line 480
    :cond_12
    invoke-virtual {v1, v13, v9, v12, v9}, Lׅ/v12;->a(IIIZ)V

    .line 481
    .line 482
    .line 483
    return-void

    .line 484
    :pswitch_8
    iget-object v0, v1, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 494
    .line 495
    .line 496
    iget v0, v1, Lׅ/v12;->p:I

    .line 497
    .line 498
    if-ne v0, v8, :cond_18

    .line 499
    .line 500
    invoke-virtual {v1, v15}, Lׅ/v12;->l(I)V

    .line 501
    .line 502
    .line 503
    return-void

    .line 504
    :pswitch_9
    invoke-virtual {v1, v14, v8, v9, v9}, Lׅ/v12;->a(IIIZ)V

    .line 505
    .line 506
    .line 507
    iget v0, v1, Lׅ/v12;->p:I

    .line 508
    .line 509
    if-ne v0, v8, :cond_18

    .line 510
    .line 511
    invoke-virtual {v1, v15}, Lׅ/v12;->l(I)V

    .line 512
    .line 513
    .line 514
    return-void

    .line 515
    :cond_13
    :goto_9
    iget v2, v1, Lׅ/v12;->p:I

    .line 516
    .line 517
    if-ne v2, v8, :cond_18

    .line 518
    .line 519
    iget-object v2, v1, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 520
    .line 521
    sget-object v3, Lׅ/p20;->f2:Lׅ/mt1;

    .line 522
    .line 523
    iget-boolean v3, v3, Lׅ/hh;->А:Z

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
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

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
    sget-object v3, Lׅ/tn;->А:Ljava/lang/String;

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
    sput-object v2, Lׅ/tn;->А:Ljava/lang/String;

    .line 553
    .line 554
    invoke-static {v7, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 555
    .line 556
    .line 557
    move-result-object v8

    .line 558
    const/4 v12, 0x0

    .line 559
    const/4 v13, 0x0

    .line 560
    sget-object v9, Lׅ/tn;->В:Lׅ/tn;

    .line 561
    .line 562
    const v10, 0x7f0d0515

    .line 563
    .line 564
    .line 565
    const/4 v11, 0x0

    .line 566
    invoke-interface/range {v8 .. v13}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 567
    .line 568
    .line 569
    :cond_16
    :goto_a
    if-eqz v0, :cond_17

    .line 570
    .line 571
    iget-object v0, v1, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    return-void

    .line 584
    :cond_17
    invoke-virtual/range {p0 .. p0}, Lׅ/v12;->C()V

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

.method public final synthetic U(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic W(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final a(IIIZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/v12;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lׅ/v12;->с(III)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p3, p0, Lׅ/w12;->y:Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isActivityResumed()Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-nez p3, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p4}, Lׅ/v12;->i(IIZ)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final b(IZ)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0}, Lׅ/v12;->Н()V

    .line 19
    .line 20
    .line 21
    :pswitch_1
    invoke-virtual {p0, p1, v3, p2}, Lׅ/v12;->О(IZZ)V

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
    sget-object v0, Lׅ/q20;->f:Lׅ/pt1;

    .line 27
    .line 28
    iget v0, v0, Lׅ/zf0;->А:I

    .line 29
    .line 30
    if-eqz v0, :cond_6

    .line 31
    .line 32
    sget-object v0, Lׅ/q20;->g:Lׅ/mt1;

    .line 33
    .line 34
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 35
    .line 36
    if-eqz v0, :cond_6

    .line 37
    .line 38
    if-ne p1, v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, p2}, Lׅ/v12;->q(Z)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    if-eqz v3, :cond_3

    .line 45
    .line 46
    sget-object p1, Lׅ/q20;->j0:Lׅ/mt1;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 49
    .line 50
    if-nez p1, :cond_4

    .line 51
    .line 52
    :cond_3
    if-nez v3, :cond_5

    .line 53
    .line 54
    sget-object p1, Lׅ/q20;->k0:Lׅ/mt1;

    .line 55
    .line 56
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 57
    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    :cond_4
    invoke-virtual {p0, p2}, Lׅ/v12;->e(Z)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_5
    invoke-virtual {p0, p2}, Lׅ/v12;->d(Z)V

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
    iget-object v0, p0, Lׅ/v12;->o:Lׅ/st0;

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
    iget v2, p0, Lׅ/v12;->v:I

    .line 9
    .line 10
    invoke-static {v2}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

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
    invoke-interface {v0, v2, v1}, Lׅ/st0;->B(IZ)V

    .line 17
    .line 18
    .line 19
    iget-object v3, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget p1, p0, Lׅ/v12;->t:I

    .line 24
    .line 25
    invoke-static {p1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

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
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final e(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/v12;->o:Lׅ/st0;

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
    iget p1, p0, Lׅ/v12;->v:I

    .line 9
    .line 10
    invoke-static {p1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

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
    invoke-interface {v0, p1, v1}, Lׅ/st0;->B(IZ)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0}, Lׅ/w12;->х()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 4
    .line 5
    sget-object v2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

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
    invoke-virtual {p0, v0}, Lׅ/v12;->К(Landroid/content/Context;)V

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
    check-cast v0, Lׅ/st0;

    .line 24
    .line 25
    iput-object v0, p0, Lׅ/v12;->o:Lׅ/st0;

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
    iput-object v0, p0, Lׅ/v12;->C:Landroid/view/View;

    .line 35
    .line 36
    iget-object v0, p0, Lׅ/v12;->d:Lׅ/bx1;

    .line 37
    .line 38
    const v3, 0x7f0d0208

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, v3}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 46
    .line 47
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

    .line 52
    .line 53
    if-eq v0, v2, :cond_1

    .line 54
    .line 55
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 59
    .line 60
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lׅ/v12;->b:Lcom/maxmpz/widget/MsgBus;

    .line 64
    .line 65
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lׅ/v12;->g:Lcom/maxmpz/widget/MsgBus;

    .line 69
    .line 70
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lׅ/v12;->m()V

    .line 74
    .line 75
    .line 76
    const/4 v0, 0x1

    .line 77
    iput-boolean v0, p0, Lׅ/v12;->i:Z

    .line 78
    .line 79
    iget-object v0, p0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 80
    .line 81
    const v2, 0x7f0d00a0

    .line 82
    .line 83
    .line 84
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    new-instance v0, Lׅ/t12;

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    invoke-direct {v0, p0, v2}, Lׅ/t12;-><init>(Lׅ/v12;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 97
    .line 98
    .line 99
    :cond_2
    sget-boolean v0, Lׅ/zb;->Р:Z

    .line 100
    .line 101
    iget-object v0, p0, Lׅ/w12;->y:Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 102
    .line 103
    invoke-static {v0}, Lׅ/mr;->b(Landroid/content/Context;)Lׅ/zb;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p0, Lׅ/v12;->L:Lׅ/zb;

    .line 108
    .line 109
    return-void
.end method

.method public final f0(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/w12;->А()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 8
    .line 9
    const v1, 0x7f0d016a

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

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
    invoke-virtual {p0}, Lׅ/w12;->А()Z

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
    invoke-virtual {p0}, Lׅ/v12;->g()Z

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
    iget-object p1, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 28
    .line 29
    iget v0, p1, Lׅ/rm1;->B:I

    .line 30
    .line 31
    if-eqz v0, :cond_7

    .line 32
    .line 33
    iget v0, p1, Lׅ/rm1;->X:I

    .line 34
    .line 35
    iget p1, p1, Lׅ/rm1;->x:I

    .line 36
    .line 37
    if-eq v0, p1, :cond_7

    .line 38
    .line 39
    invoke-static {v0}, Lׅ/lz1;->Х(I)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_6

    .line 44
    .line 45
    invoke-static {p1}, Lׅ/lz1;->Х(I)Z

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
    iget-wide v5, p0, Lׅ/v12;->c:J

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
    iget p1, p0, Lׅ/w12;->K:I

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget p1, p0, Lׅ/v12;->С:I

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
    iget p1, p0, Lׅ/w12;->K:I

    .line 85
    .line 86
    if-ne p1, v2, :cond_7

    .line 87
    .line 88
    sget-object p1, Lׅ/q20;->C:Lׅ/yf0;

    .line 89
    .line 90
    iget p1, p1, Lׅ/zf0;->А:I

    .line 91
    .line 92
    if-ne p1, v1, :cond_7

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    invoke-virtual {p0, p1}, Lׅ/w12;->B(I)Z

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
    iget p1, p0, Lׅ/w12;->K:I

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
    iget p1, p0, Lׅ/v12;->С:I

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
    iget p1, p0, Lׅ/v12;->с:I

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
    sget-object p1, Lׅ/q20;->f:Lׅ/pt1;

    .line 31
    .line 32
    iget p1, p1, Lׅ/zf0;->А:I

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
    sget-object p1, Lׅ/q20;->C:Lׅ/yf0;

    .line 41
    .line 42
    iget p1, p1, Lׅ/zf0;->А:I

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
    iget-object p1, p0, Lׅ/w12;->P:Lׅ/bx;

    .line 52
    .line 53
    iget v0, p1, Lׅ/bx;->A:I

    .line 54
    .line 55
    if-lez v0, :cond_5

    .line 56
    .line 57
    iget-object p1, p1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, [Lׅ/u12;

    .line 60
    .line 61
    add-int/lit8 v0, v0, -0x1

    .line 62
    .line 63
    aget-object p1, p1, v0

    .line 64
    .line 65
    iget p1, p1, Lׅ/u12;->В:I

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
    iget-object p1, p0, Lׅ/v12;->G:Lׅ/sk0;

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
    sget-object p1, Lׅ/q20;->r0:Lׅ/xx1;

    .line 15
    .line 16
    sget-object v0, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aget-object v0, v0, v1

    .line 20
    .line 21
    iget-object p1, p1, Lׅ/xx1;->B:[Ljava/lang/String;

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

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    iget v0, p0, Lׅ/v12;->p:I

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
    iget-object v0, p0, Lׅ/w12;->x:Lׅ/ia0;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/ia0;->X:Lcom/maxmpz/widget/player/HelpLayout;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const v1, 0x7f0d0053

    .line 21
    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/ia0;->p:Z

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {p0, v1, v2, v0}, Lׅ/w12;->В(IZZ)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final synthetic h0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final i(IIZ)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lׅ/w12;->А()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    const v2, 0x7f0d016a

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-virtual {p0}, Lׅ/v12;->g()Z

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
    iget-object v2, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 89
    .line 90
    const/high16 v6, 0x10000000

    .line 91
    .line 92
    iget-object v7, p0, Lׅ/v12;->о:Ljava/lang/Object;

    .line 93
    .line 94
    const/4 v3, 0x0

    .line 95
    move v5, p2

    .line 96
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    iget v0, p0, Lׅ/w12;->K:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_5

    .line 4
    .line 5
    iput v0, p0, Lׅ/v12;->С:I

    .line 6
    .line 7
    iput p1, p0, Lׅ/w12;->K:I

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lׅ/v12;->c:J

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
    sget-object v0, Lׅ/q20;->o:Lׅ/mt1;

    .line 32
    .line 33
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    :cond_1
    iget-object v2, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move-object v3, p0

    .line 56
    :goto_1
    iget-object p1, v3, Lׅ/w12;->x:Lׅ/ia0;

    .line 57
    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v1, v1, v1}, Lׅ/w12;->В(IZZ)V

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
    iget v0, p0, Lׅ/v12;->p:I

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
    iget-object v3, p0, Lׅ/v12;->R:Lׅ/cx;

    .line 27
    .line 28
    if-eqz p2, :cond_3

    .line 29
    .line 30
    iget p2, v3, Lׅ/cx;->B:I

    .line 31
    .line 32
    sub-int/2addr p2, v2

    .line 33
    iget-object v1, v3, Lׅ/cx;->В:[I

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
    invoke-virtual {v3, p1}, Lׅ/cx;->В(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    iget-object p2, v3, Lׅ/cx;->В:[I

    .line 51
    .line 52
    iget v2, v3, Lׅ/cx;->B:I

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
    invoke-virtual {v3, v4}, Lׅ/cx;->А(I)V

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
    iget-object p1, v3, Lׅ/cx;->В:[I

    .line 71
    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    iget p2, p0, Lׅ/v12;->r:F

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
    iget-object v1, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 80
    .line 81
    invoke-virtual {v1, p1, p2, v0}, Lׅ/rm1;->y([IFLׅ/X;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final l(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/v12;->p:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/v12;->С()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/rm1;->X:I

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
    sget-object v3, Lׅ/q20;->w:Lׅ/pt1;

    .line 15
    .line 16
    iget v3, v3, Lׅ/zf0;->А:I

    .line 17
    .line 18
    int-to-float v3, v3

    .line 19
    const/high16 v4, 0x42c80000    # 100.0f

    .line 20
    .line 21
    div-float/2addr v3, v4

    .line 22
    sget-object v5, Lׅ/q20;->v:Lׅ/pt1;

    .line 23
    .line 24
    iget v5, v5, Lׅ/zf0;->А:I

    .line 25
    .line 26
    int-to-float v5, v5

    .line 27
    div-float/2addr v5, v4

    .line 28
    iget-object v4, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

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
    check-cast v8, Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_1
    const/4 v8, 0x0

    .line 61
    :goto_2
    instance-of v8, v8, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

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
    sget-object v8, Lׅ/q20;->z:Lׅ/ot1;

    .line 83
    .line 84
    iget v8, v8, Lׅ/i40;->А:F

    .line 85
    .line 86
    const/4 v9, 0x0

    .line 87
    const/high16 v10, 0x3f800000    # 1.0f

    .line 88
    .line 89
    invoke-static {v8, v9, v10}, Lcom/maxmpz/utils/Utils;->y(FFF)F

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
    check-cast v9, Lׅ/nm1;

    .line 100
    .line 101
    if-eqz v9, :cond_5

    .line 102
    .line 103
    iput v8, v9, Lׅ/nm1;->K:F

    .line 104
    .line 105
    iget v10, v9, Lׅ/nm1;->A:I

    .line 106
    .line 107
    or-int/lit16 v10, v10, 0x100

    .line 108
    .line 109
    iput v10, v9, Lׅ/nm1;->A:I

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
    iget-object v0, p0, Lׅ/v12;->o:Lׅ/st0;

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
    iget p1, p0, Lׅ/v12;->w:I

    .line 9
    .line 10
    invoke-static {p1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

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
    invoke-interface {v0, v6, v1}, Lׅ/st0;->B(IZ)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public final o(IZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/rm1;->X:I

    .line 4
    .line 5
    const v1, 0x7f0d0030

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Lׅ/lz1;->Х(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0, p2}, Lׅ/v12;->q(Z)V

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
    invoke-virtual/range {v1 .. v6}, Lׅ/v12;->O(IIIZZ)V

    .line 28
    .line 29
    .line 30
    iget-object p1, v1, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 31
    .line 32
    invoke-static {p1}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    iput-object v1, p1, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

    .line 39
    .line 40
    :cond_2
    sget-object p1, Lׅ/q20;->J:Lׅ/ci0;

    .line 41
    .line 42
    iget p1, p1, Lׅ/zf0;->А:I

    .line 43
    .line 44
    and-int/lit8 p1, p1, 0x10

    .line 45
    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    iget-object p1, v1, Lׅ/w12;->x:Lׅ/ia0;

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    iget-object p1, p1, Lׅ/ia0;->X:Lcom/maxmpz/widget/player/HelpLayout;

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
    invoke-virtual {p0, p1, p1, p1}, Lׅ/w12;->В(IZZ)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 17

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
    const v7, 0x7f0d00a7

    .line 16
    .line 17
    .line 18
    const/4 v8, 0x4

    .line 19
    const/4 v9, 0x5

    .line 20
    const/16 v10, 0xa

    .line 21
    .line 22
    const/4 v11, 0x7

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
    invoke-virtual {v0}, Lׅ/v12;->m()V

    .line 29
    .line 30
    .line 31
    sget-object v1, Lׅ/q20;->g:Lׅ/mt1;

    .line 32
    .line 33
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 34
    .line 35
    sget-object v2, Lׅ/q20;->f:Lׅ/pt1;

    .line 36
    .line 37
    iget v2, v2, Lׅ/zf0;->А:I

    .line 38
    .line 39
    iget v3, v0, Lׅ/v12;->p:I

    .line 40
    .line 41
    if-eq v3, v6, :cond_1

    .line 42
    .line 43
    if-eq v3, v8, :cond_1

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    if-eq v3, v9, :cond_0

    .line 48
    .line 49
    if-eq v3, v10, :cond_0

    .line 50
    .line 51
    if-ne v3, v11, :cond_2

    .line 52
    .line 53
    :cond_0
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget-object v3, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 56
    .line 57
    invoke-interface {v3, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-ne v3, v14, :cond_2

    .line 62
    .line 63
    :cond_1
    invoke-virtual {v0, v13}, Lׅ/v12;->q(Z)V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget v3, v0, Lׅ/v12;->p:I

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
    if-eqz v1, :cond_7a

    .line 74
    .line 75
    if-eq v3, v9, :cond_4

    .line 76
    .line 77
    if-eq v3, v10, :cond_4

    .line 78
    .line 79
    if-ne v3, v11, :cond_7a

    .line 80
    .line 81
    :cond_4
    if-eqz v2, :cond_7a

    .line 82
    .line 83
    invoke-virtual {v0, v13}, Lׅ/v12;->р(Z)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    :goto_0
    invoke-virtual {v0, v8}, Lׅ/v12;->l(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v14, v14}, Lׅ/v12;->r(ZZ)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Lׅ/v12;->о()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Lׅ/v12;->K()V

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
    iput-object v1, v0, Lׅ/v12;->I:Landroid/view/View;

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
    if-ne v1, v5, :cond_10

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
    if-ltz v3, :cond_7a

    .line 126
    .line 127
    if-gt v3, v12, :cond_7a

    .line 128
    .line 129
    sget-object v1, Lׅ/q20;->f:Lׅ/pt1;

    .line 130
    .line 131
    iget v2, v1, Lׅ/zf0;->А:I

    .line 132
    .line 133
    if-eq v3, v2, :cond_9

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Lׅ/zf0;->у(I)V

    .line 136
    .line 137
    .line 138
    iput-boolean v14, v0, Lׅ/v12;->N:Z

    .line 139
    .line 140
    move-object v1, v0

    .line 141
    iget-object v0, v1, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    move-object v0, v1

    .line 152
    :cond_9
    iget-object v1, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 153
    .line 154
    invoke-interface {v1, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-ne v1, v14, :cond_7a

    .line 159
    .line 160
    iget v2, v0, Lׅ/v12;->p:I

    .line 161
    .line 162
    packed-switch v2, :pswitch_data_0

    .line 163
    .line 164
    .line 165
    if-nez v3, :cond_7a

    .line 166
    .line 167
    sget-object v1, Lׅ/q20;->g:Lׅ/mt1;

    .line 168
    .line 169
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 170
    .line 171
    if-eqz v1, :cond_7a

    .line 172
    .line 173
    if-eq v2, v9, :cond_a

    .line 174
    .line 175
    if-eq v2, v10, :cond_a

    .line 176
    .line 177
    if-ne v2, v11, :cond_7a

    .line 178
    .line 179
    :cond_a
    if-ne v2, v10, :cond_b

    .line 180
    .line 181
    const/4 v13, 0x1

    .line 182
    :cond_b
    if-eqz v13, :cond_c

    .line 183
    .line 184
    sget-object v1, Lׅ/q20;->j0:Lׅ/mt1;

    .line 185
    .line 186
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 187
    .line 188
    if-nez v1, :cond_d

    .line 189
    .line 190
    :cond_c
    if-nez v13, :cond_e

    .line 191
    .line 192
    sget-object v1, Lׅ/q20;->k0:Lׅ/mt1;

    .line 193
    .line 194
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 195
    .line 196
    if-eqz v1, :cond_e

    .line 197
    .line 198
    :cond_d
    invoke-virtual {v0, v6}, Lׅ/v12;->e(Z)V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :cond_e
    invoke-virtual {v0, v6}, Lׅ/v12;->d(Z)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :pswitch_0
    if-nez v3, :cond_f

    .line 207
    .line 208
    invoke-virtual {v0}, Lׅ/v12;->Н()V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v1, v13, v6}, Lׅ/v12;->О(IZZ)V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :cond_f
    packed-switch v2, :pswitch_data_1

    .line 216
    .line 217
    .line 218
    goto/16 :goto_27

    .line 219
    .line 220
    :pswitch_1
    invoke-virtual {v0, v13}, Lׅ/v12;->q(Z)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :pswitch_2
    const/4 v13, 0x1

    .line 225
    :pswitch_3
    invoke-virtual {v0, v1, v13, v6}, Lׅ/v12;->О(IZZ)V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_10
    const v5, 0x7f0d0058

    .line 230
    .line 231
    .line 232
    const/high16 p1, 0x10000000

    .line 233
    .line 234
    iget-object v15, v0, Lׅ/w12;->р:Lׅ/l2;

    .line 235
    .line 236
    iget-object v6, v0, Lׅ/w12;->P:Lׅ/bx;

    .line 237
    .line 238
    const/4 v12, -0x1

    .line 239
    if-ne v1, v5, :cond_16

    .line 240
    .line 241
    and-int/lit8 v1, v2, 0x1

    .line 242
    .line 243
    if-eqz v1, :cond_11

    .line 244
    .line 245
    const/4 v1, 0x1

    .line 246
    goto :goto_2

    .line 247
    :cond_11
    const/4 v1, 0x0

    .line 248
    :goto_2
    and-int/lit16 v2, v2, 0x1000

    .line 249
    .line 250
    if-eqz v2, :cond_12

    .line 251
    .line 252
    const/4 v2, 0x1

    .line 253
    goto :goto_3

    .line 254
    :cond_12
    const/4 v2, 0x0

    .line 255
    :goto_3
    invoke-virtual {v0, v3}, Lׅ/w12;->B(I)Z

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    new-instance v5, Lׅ/u12;

    .line 260
    .line 261
    invoke-direct {v5, v3, v1, v2}, Lׅ/u12;-><init>(IZZ)V

    .line 262
    .line 263
    .line 264
    iput v12, v0, Lׅ/v12;->D:I

    .line 265
    .line 266
    iput v13, v0, Lׅ/v12;->F:I

    .line 267
    .line 268
    iput v13, v0, Lׅ/v12;->E:I

    .line 269
    .line 270
    invoke-virtual {v6, v5}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    if-eqz v1, :cond_13

    .line 274
    .line 275
    if-eqz v15, :cond_13

    .line 276
    .line 277
    invoke-virtual {v15}, Lׅ/l2;->B()V

    .line 278
    .line 279
    .line 280
    :cond_13
    iget-object v1, v0, Lׅ/w12;->x:Lׅ/ia0;

    .line 281
    .line 282
    if-eqz v1, :cond_14

    .line 283
    .line 284
    invoke-virtual {v1, v14, v14}, Lׅ/ia0;->B(ZZ)V

    .line 285
    .line 286
    .line 287
    :cond_14
    invoke-virtual {v0}, Lׅ/v12;->С()V

    .line 288
    .line 289
    .line 290
    if-nez v4, :cond_15

    .line 291
    .line 292
    invoke-virtual {v0, v3, v14}, Lׅ/v12;->k(IZ)V

    .line 293
    .line 294
    .line 295
    :cond_15
    if-eqz v2, :cond_7a

    .line 296
    .line 297
    move-object v1, v0

    .line 298
    iget-object v0, v1, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

    .line 299
    .line 300
    const/4 v4, 0x0

    .line 301
    const/4 v5, 0x0

    .line 302
    const v2, 0x7f0d050e

    .line 303
    .line 304
    .line 305
    const/4 v3, 0x1

    .line 306
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    move-object v0, v1

    .line 310
    return-void

    .line 311
    :cond_16
    const v5, 0x7f0d0059

    .line 312
    .line 313
    .line 314
    iget-object v7, v0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 315
    .line 316
    const/4 v10, -0x2

    .line 317
    const/4 v11, 0x0

    .line 318
    if-ne v1, v5, :cond_24

    .line 319
    .line 320
    iput v12, v0, Lׅ/v12;->D:I

    .line 321
    .line 322
    iput v13, v0, Lׅ/v12;->F:I

    .line 323
    .line 324
    iput v13, v0, Lׅ/v12;->E:I

    .line 325
    .line 326
    iget v1, v6, Lׅ/bx;->A:I

    .line 327
    .line 328
    if-nez v1, :cond_17

    .line 329
    .line 330
    goto :goto_7

    .line 331
    :cond_17
    if-nez v3, :cond_19

    .line 332
    .line 333
    if-eqz v1, :cond_18

    .line 334
    .line 335
    sub-int/2addr v1, v14

    .line 336
    iput v1, v6, Lׅ/bx;->A:I

    .line 337
    .line 338
    iget-object v2, v6, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 339
    .line 340
    aget-object v3, v2, v1

    .line 341
    .line 342
    aput-object v11, v2, v1

    .line 343
    .line 344
    check-cast v3, Lׅ/u12;

    .line 345
    .line 346
    move-object v11, v3

    .line 347
    goto :goto_6

    .line 348
    :cond_18
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 349
    .line 350
    const-string v2, "Array is empty."

    .line 351
    .line 352
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    throw v1

    .line 356
    :cond_19
    sub-int/2addr v1, v14

    .line 357
    :goto_4
    if-ltz v1, :cond_1b

    .line 358
    .line 359
    iget-object v2, v6, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 360
    .line 361
    check-cast v2, [Lׅ/u12;

    .line 362
    .line 363
    aget-object v2, v2, v1

    .line 364
    .line 365
    iget v4, v2, Lׅ/u12;->В:I

    .line 366
    .line 367
    if-ne v4, v3, :cond_1a

    .line 368
    .line 369
    goto :goto_5

    .line 370
    :cond_1a
    add-int/lit8 v1, v1, -0x1

    .line 371
    .line 372
    goto :goto_4

    .line 373
    :cond_1b
    move-object v2, v11

    .line 374
    const/4 v1, -0x1

    .line 375
    :goto_5
    if-nez v2, :cond_1c

    .line 376
    .line 377
    new-instance v1, Ljava/lang/StringBuilder;

    .line 378
    .line 379
    const-string v2, "no modal state="

    .line 380
    .line 381
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    invoke-static {v7, v3}, Lcom/maxmpz/utils/AUtils;->i(Landroid/view/View;I)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    const-string v2, "TopNavHelperBase"

    .line 396
    .line 397
    invoke-static {v2, v1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    goto :goto_7

    .line 401
    :cond_1c
    invoke-virtual {v6, v1}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-object v11, v2

    .line 405
    :goto_6
    iget-boolean v1, v11, Lׅ/u12;->B:Z

    .line 406
    .line 407
    if-eqz v1, :cond_1d

    .line 408
    .line 409
    if-eqz v15, :cond_1d

    .line 410
    .line 411
    invoke-virtual {v15}, Lׅ/l2;->А()V

    .line 412
    .line 413
    .line 414
    :cond_1d
    invoke-virtual {v0}, Lׅ/v12;->С()V

    .line 415
    .line 416
    .line 417
    :goto_7
    if-eqz v11, :cond_23

    .line 418
    .line 419
    iget v7, v11, Lׅ/u12;->В:I

    .line 420
    .line 421
    iget-boolean v1, v11, Lׅ/u12;->А:Z

    .line 422
    .line 423
    if-eqz v1, :cond_1e

    .line 424
    .line 425
    move-object v1, v0

    .line 426
    iget-object v0, v1, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

    .line 427
    .line 428
    const/4 v4, 0x0

    .line 429
    const/4 v5, 0x0

    .line 430
    const v2, 0x7f0d050e

    .line 431
    .line 432
    .line 433
    const/4 v3, 0x0

    .line 434
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    move-object v0, v1

    .line 438
    :cond_1e
    invoke-virtual {v0, v7}, Lׅ/w12;->B(I)Z

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    if-nez v1, :cond_1f

    .line 443
    .line 444
    invoke-virtual {v0, v7, v13}, Lׅ/v12;->k(IZ)V

    .line 445
    .line 446
    .line 447
    :cond_1f
    iget v1, v6, Lׅ/bx;->A:I

    .line 448
    .line 449
    if-nez v1, :cond_22

    .line 450
    .line 451
    iget v1, v0, Lׅ/v12;->p:I

    .line 452
    .line 453
    if-eq v1, v10, :cond_21

    .line 454
    .line 455
    if-eq v1, v12, :cond_21

    .line 456
    .line 457
    if-eqz v1, :cond_21

    .line 458
    .line 459
    if-eq v1, v14, :cond_21

    .line 460
    .line 461
    if-eq v1, v8, :cond_20

    .line 462
    .line 463
    goto :goto_8

    .line 464
    :cond_20
    invoke-virtual {v0}, Lׅ/v12;->K()V

    .line 465
    .line 466
    .line 467
    goto :goto_8

    .line 468
    :cond_21
    invoke-virtual {v0, v14}, Lׅ/v12;->p(Z)V

    .line 469
    .line 470
    .line 471
    :cond_22
    :goto_8
    invoke-virtual {v0}, Lׅ/v12;->С()V

    .line 472
    .line 473
    .line 474
    :cond_23
    return-void

    .line 475
    :cond_24
    const v5, 0x7f0d0184

    .line 476
    .line 477
    .line 478
    const/16 v6, 0x11

    .line 479
    .line 480
    const-wide/16 v10, 0x100

    .line 481
    .line 482
    const v15, 0x7f0d00a0

    .line 483
    .line 484
    .line 485
    const/16 v16, 0x4

    .line 486
    .line 487
    iget-object v8, v0, Lׅ/w12;->y:Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 488
    .line 489
    if-ne v1, v5, :cond_26

    .line 490
    .line 491
    if-ne v8, v4, :cond_7a

    .line 492
    .line 493
    invoke-virtual {v8}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    iget-object v2, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 498
    .line 499
    invoke-interface {v2, v15}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    if-eqz v2, :cond_25

    .line 504
    .line 505
    invoke-virtual {v0, v1}, Lׅ/v12;->P(Landroid/content/Intent;)V

    .line 506
    .line 507
    .line 508
    return-void

    .line 509
    :cond_25
    new-instance v2, Lׅ/tq1;

    .line 510
    .line 511
    invoke-direct {v2, v0, v6, v1}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v7, v2, v10, v11}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 515
    .line 516
    .line 517
    return-void

    .line 518
    :cond_26
    const v5, 0x7f0d052c

    .line 519
    .line 520
    .line 521
    if-ne v1, v5, :cond_28

    .line 522
    .line 523
    instance-of v1, v4, Landroid/content/Intent;

    .line 524
    .line 525
    if-eqz v1, :cond_7a

    .line 526
    .line 527
    move-object v1, v4

    .line 528
    check-cast v1, Landroid/content/Intent;

    .line 529
    .line 530
    iget-object v2, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 531
    .line 532
    invoke-interface {v2, v15}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 533
    .line 534
    .line 535
    move-result v2

    .line 536
    if-eqz v2, :cond_27

    .line 537
    .line 538
    invoke-virtual {v0, v1}, Lׅ/v12;->P(Landroid/content/Intent;)V

    .line 539
    .line 540
    .line 541
    return-void

    .line 542
    :cond_27
    new-instance v2, Lׅ/tq1;

    .line 543
    .line 544
    invoke-direct {v2, v0, v6, v1}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v7, v2, v10, v11}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 548
    .line 549
    .line 550
    return-void

    .line 551
    :cond_28
    const v5, 0x7f0d018a

    .line 552
    .line 553
    .line 554
    if-ne v1, v5, :cond_2d

    .line 555
    .line 556
    if-ne v8, v4, :cond_7a

    .line 557
    .line 558
    invoke-virtual {v8}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getInOutSaveState()Landroid/os/Bundle;

    .line 559
    .line 560
    .line 561
    move-result-object v1

    .line 562
    if-eqz v1, :cond_7a

    .line 563
    .line 564
    iget v2, v0, Lׅ/v12;->p:I

    .line 565
    .line 566
    if-eq v2, v9, :cond_2c

    .line 567
    .line 568
    const/4 v3, 0x6

    .line 569
    if-eq v2, v3, :cond_2b

    .line 570
    .line 571
    const/4 v3, 0x7

    .line 572
    if-eq v2, v3, :cond_2a

    .line 573
    .line 574
    const/16 v3, 0xa

    .line 575
    .line 576
    if-eq v2, v3, :cond_29

    .line 577
    .line 578
    const-string v2, "main"

    .line 579
    .line 580
    goto :goto_9

    .line 581
    :cond_29
    const-string v2, "lyrics"

    .line 582
    .line 583
    goto :goto_9

    .line 584
    :cond_2a
    iget-object v2, v0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 585
    .line 586
    const v3, 0x7f0d0169

    .line 587
    .line 588
    .line 589
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    const-string v3, "search"

    .line 594
    .line 595
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    move-object v2, v3

    .line 599
    goto :goto_9

    .line 600
    :cond_2b
    sget-object v2, Lׅ/q20;->C:Lׅ/yf0;

    .line 601
    .line 602
    iget v2, v2, Lׅ/zf0;->А:I

    .line 603
    .line 604
    const-string v3, "eq_tab"

    .line 605
    .line 606
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 607
    .line 608
    .line 609
    const-string v2, "eq"

    .line 610
    .line 611
    goto :goto_9

    .line 612
    :cond_2c
    iget-object v2, v0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 613
    .line 614
    const v3, 0x7f0d016c

    .line 615
    .line 616
    .line 617
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v2

    .line 621
    check-cast v2, Landroid/net/Uri;

    .line 622
    .line 623
    iget-object v3, v0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 624
    .line 625
    const v4, 0x7f0d0304

    .line 626
    .line 627
    .line 628
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 629
    .line 630
    .line 631
    move-result v3

    .line 632
    const-string v4, "lib_uri"

    .line 633
    .line 634
    invoke-virtual {v1, v4, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 635
    .line 636
    .line 637
    const-string v2, "lib_pos"

    .line 638
    .line 639
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 640
    .line 641
    .line 642
    const-string v2, "lib"

    .line 643
    .line 644
    :goto_9
    const-string v3, "pa_page"

    .line 645
    .line 646
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 647
    .line 648
    .line 649
    return-void

    .line 650
    :cond_2d
    const v5, 0x7f0d0187

    .line 651
    .line 652
    .line 653
    const-string v6, "__agg"

    .line 654
    .line 655
    if-ne v1, v5, :cond_2e

    .line 656
    .line 657
    if-ne v8, v4, :cond_7a

    .line 658
    .line 659
    iget-boolean v1, v0, Lׅ/v12;->N:Z

    .line 660
    .line 661
    if-eqz v1, :cond_7a

    .line 662
    .line 663
    iput-boolean v13, v0, Lׅ/v12;->N:Z

    .line 664
    .line 665
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 666
    .line 667
    .line 668
    move-result-object v1

    .line 669
    invoke-virtual {v1, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    move-result-object v1

    .line 673
    check-cast v1, Lׅ/m3;

    .line 674
    .line 675
    invoke-virtual {v1}, Lׅ/m3;->В()V

    .line 676
    .line 677
    .line 678
    return-void

    .line 679
    :cond_2e
    const v5, 0x7f0d0189

    .line 680
    .line 681
    .line 682
    if-ne v1, v5, :cond_2f

    .line 683
    .line 684
    if-ne v8, v4, :cond_7a

    .line 685
    .line 686
    invoke-virtual {v0}, Lׅ/v12;->Н()V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 690
    .line 691
    .line 692
    move-result-object v1

    .line 693
    invoke-virtual {v1, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v1

    .line 697
    check-cast v1, Lׅ/m3;

    .line 698
    .line 699
    invoke-virtual {v1}, Lׅ/m3;->В()V

    .line 700
    .line 701
    .line 702
    return-void

    .line 703
    :cond_2f
    const v5, 0x7f0d008e

    .line 704
    .line 705
    .line 706
    if-ne v1, v5, :cond_30

    .line 707
    .line 708
    invoke-virtual {v0}, Lׅ/v12;->Р()V

    .line 709
    .line 710
    .line 711
    return-void

    .line 712
    :cond_30
    const v5, 0x7f0d00ce

    .line 713
    .line 714
    .line 715
    if-ne v1, v5, :cond_32

    .line 716
    .line 717
    iget-object v1, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 718
    .line 719
    const v2, 0x7f0d00a7

    .line 720
    .line 721
    .line 722
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 723
    .line 724
    .line 725
    move-result v1

    .line 726
    if-ne v1, v14, :cond_31

    .line 727
    .line 728
    const/4 v12, 0x2

    .line 729
    goto :goto_a

    .line 730
    :cond_31
    const/4 v12, 0x1

    .line 731
    :goto_a
    invoke-virtual {v0}, Lׅ/v12;->H()Z

    .line 732
    .line 733
    .line 734
    move-result v1

    .line 735
    invoke-virtual {v0, v12, v1}, Lׅ/v12;->b(IZ)V

    .line 736
    .line 737
    .line 738
    return-void

    .line 739
    :cond_32
    const v5, 0x7f0d00cd

    .line 740
    .line 741
    .line 742
    if-ne v1, v5, :cond_33

    .line 743
    .line 744
    invoke-virtual {v0}, Lׅ/v12;->H()Z

    .line 745
    .line 746
    .line 747
    move-result v1

    .line 748
    invoke-virtual {v0, v14, v1}, Lׅ/v12;->b(IZ)V

    .line 749
    .line 750
    .line 751
    return-void

    .line 752
    :cond_33
    const v5, 0x7f0d00da

    .line 753
    .line 754
    .line 755
    if-eq v1, v5, :cond_83

    .line 756
    .line 757
    const v5, 0x7f0d00cc

    .line 758
    .line 759
    .line 760
    if-ne v1, v5, :cond_34

    .line 761
    .line 762
    goto/16 :goto_2a

    .line 763
    .line 764
    :cond_34
    const v5, 0x7f0d0097

    .line 765
    .line 766
    .line 767
    if-ne v1, v5, :cond_35

    .line 768
    .line 769
    invoke-virtual {v0}, Lׅ/v12;->H()Z

    .line 770
    .line 771
    .line 772
    move-result v1

    .line 773
    invoke-virtual {v0, v3, v1}, Lׅ/v12;->b(IZ)V

    .line 774
    .line 775
    .line 776
    return-void

    .line 777
    :cond_35
    const v5, 0x7f0d0098

    .line 778
    .line 779
    .line 780
    if-ne v1, v5, :cond_36

    .line 781
    .line 782
    invoke-virtual {v0}, Lׅ/v12;->H()Z

    .line 783
    .line 784
    .line 785
    move-result v1

    .line 786
    invoke-virtual {v0, v3, v1}, Lׅ/v12;->b(IZ)V

    .line 787
    .line 788
    .line 789
    return-void

    .line 790
    :cond_36
    const v5, 0x7f0d00ed

    .line 791
    .line 792
    .line 793
    iget v6, v0, Lׅ/v12;->r:F

    .line 794
    .line 795
    const v7, 0x7f0d008c

    .line 796
    .line 797
    .line 798
    iget-object v10, v0, Lׅ/v12;->R:Lׅ/cx;

    .line 799
    .line 800
    iget-object v11, v0, Lׅ/w12;->H:Lׅ/rm1;

    .line 801
    .line 802
    if-ne v1, v5, :cond_39

    .line 803
    .line 804
    iget v1, v11, Lׅ/rm1;->X:I

    .line 805
    .line 806
    invoke-static {v1}, Lׅ/lz1;->Х(I)Z

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    if-nez v1, :cond_7a

    .line 811
    .line 812
    iput-boolean v14, v0, Lׅ/v12;->z:Z

    .line 813
    .line 814
    iget v1, v10, Lׅ/cx;->B:I

    .line 815
    .line 816
    sub-int/2addr v1, v14

    .line 817
    iget-object v2, v10, Lׅ/cx;->В:[I

    .line 818
    .line 819
    :goto_b
    if-ltz v1, :cond_38

    .line 820
    .line 821
    add-int/lit8 v3, v1, -0x1

    .line 822
    .line 823
    aget v1, v2, v1

    .line 824
    .line 825
    if-ne v1, v7, :cond_37

    .line 826
    .line 827
    goto :goto_c

    .line 828
    :cond_37
    move v1, v3

    .line 829
    goto :goto_b

    .line 830
    :cond_38
    invoke-virtual {v10, v7}, Lׅ/cx;->В(I)V

    .line 831
    .line 832
    .line 833
    :goto_c
    iget-object v1, v10, Lׅ/cx;->В:[I

    .line 834
    .line 835
    const/4 v2, 0x0

    .line 836
    invoke-virtual {v11, v1, v6, v2}, Lׅ/rm1;->y([IFLׅ/X;)V

    .line 837
    .line 838
    .line 839
    return-void

    .line 840
    :cond_39
    const v5, 0x7f0d00ef

    .line 841
    .line 842
    .line 843
    if-ne v1, v5, :cond_3c

    .line 844
    .line 845
    iget-boolean v1, v0, Lׅ/v12;->z:Z

    .line 846
    .line 847
    if-eqz v1, :cond_7a

    .line 848
    .line 849
    iget-object v1, v10, Lׅ/cx;->В:[I

    .line 850
    .line 851
    iget v2, v10, Lׅ/cx;->B:I

    .line 852
    .line 853
    const/4 v3, 0x0

    .line 854
    :goto_d
    if-ge v3, v2, :cond_3b

    .line 855
    .line 856
    aget v4, v1, v3

    .line 857
    .line 858
    if-ne v4, v7, :cond_3a

    .line 859
    .line 860
    aput v13, v1, v3

    .line 861
    .line 862
    invoke-virtual {v10, v3}, Lׅ/cx;->А(I)V

    .line 863
    .line 864
    .line 865
    goto :goto_e

    .line 866
    :cond_3a
    add-int/lit8 v3, v3, 0x1

    .line 867
    .line 868
    goto :goto_d

    .line 869
    :cond_3b
    :goto_e
    iget-object v1, v10, Lׅ/cx;->В:[I

    .line 870
    .line 871
    const/4 v2, 0x0

    .line 872
    invoke-virtual {v11, v1, v6, v2}, Lׅ/rm1;->y([IFLׅ/X;)V

    .line 873
    .line 874
    .line 875
    iput-boolean v13, v0, Lׅ/v12;->z:Z

    .line 876
    .line 877
    return-void

    .line 878
    :cond_3c
    const v5, 0x7f0d016e

    .line 879
    .line 880
    .line 881
    const/16 v7, 0x8

    .line 882
    .line 883
    const v10, 0x7f0d0054

    .line 884
    .line 885
    .line 886
    const v15, 0x7f0d0628

    .line 887
    .line 888
    .line 889
    const v6, 0x7f0d0052

    .line 890
    .line 891
    .line 892
    const v9, 0x7f0d0053

    .line 893
    .line 894
    .line 895
    if-ne v1, v5, :cond_6c

    .line 896
    .line 897
    and-int/lit8 v1, v2, 0x2

    .line 898
    .line 899
    if-eqz v1, :cond_3d

    .line 900
    .line 901
    const/4 v4, 0x1

    .line 902
    goto :goto_f

    .line 903
    :cond_3d
    const/4 v4, 0x0

    .line 904
    :goto_f
    const/16 v1, 0x9

    .line 905
    .line 906
    if-eq v3, v9, :cond_4e

    .line 907
    .line 908
    if-eq v3, v6, :cond_4e

    .line 909
    .line 910
    if-eq v3, v15, :cond_4e

    .line 911
    .line 912
    if-ne v3, v10, :cond_3e

    .line 913
    .line 914
    goto/16 :goto_14

    .line 915
    .line 916
    :cond_3e
    if-ne v3, v12, :cond_7a

    .line 917
    .line 918
    and-int/lit8 v2, v2, 0x4

    .line 919
    .line 920
    if-eqz v2, :cond_3f

    .line 921
    .line 922
    const/4 v2, 0x1

    .line 923
    goto :goto_10

    .line 924
    :cond_3f
    const/4 v2, 0x0

    .line 925
    :goto_10
    iget v3, v0, Lׅ/v12;->p:I

    .line 926
    .line 927
    if-eq v3, v12, :cond_4d

    .line 928
    .line 929
    if-eqz v3, :cond_4d

    .line 930
    .line 931
    if-eq v3, v14, :cond_4d

    .line 932
    .line 933
    const/4 v5, 0x2

    .line 934
    if-eq v3, v5, :cond_4d

    .line 935
    .line 936
    const/4 v5, 0x3

    .line 937
    if-eq v3, v5, :cond_4d

    .line 938
    .line 939
    const/4 v5, 0x4

    .line 940
    if-eq v3, v5, :cond_4d

    .line 941
    .line 942
    if-eq v3, v7, :cond_40

    .line 943
    .line 944
    if-eq v3, v1, :cond_41

    .line 945
    .line 946
    goto/16 :goto_27

    .line 947
    .line 948
    :cond_40
    xor-int/lit8 v1, v2, 0x1

    .line 949
    .line 950
    invoke-virtual {v11, v13, v1}, Lׅ/rm1;->b(ZZ)Z

    .line 951
    .line 952
    .line 953
    :cond_41
    if-eqz v2, :cond_49

    .line 954
    .line 955
    sget-object v1, Lׅ/q20;->f:Lׅ/pt1;

    .line 956
    .line 957
    iget v7, v1, Lׅ/zf0;->А:I

    .line 958
    .line 959
    sget-object v1, Lׅ/q20;->g:Lׅ/mt1;

    .line 960
    .line 961
    iget-boolean v8, v1, Lׅ/hh;->А:Z

    .line 962
    .line 963
    iget v1, v0, Lׅ/v12;->О:I

    .line 964
    .line 965
    if-ne v1, v9, :cond_42

    .line 966
    .line 967
    invoke-virtual {v0, v4}, Lׅ/v12;->p(Z)V

    .line 968
    .line 969
    .line 970
    return-void

    .line 971
    :cond_42
    if-ne v1, v15, :cond_43

    .line 972
    .line 973
    const/4 v2, 0x1

    .line 974
    goto :goto_11

    .line 975
    :cond_43
    const/4 v2, 0x0

    .line 976
    :goto_11
    if-nez v2, :cond_46

    .line 977
    .line 978
    if-ne v1, v6, :cond_44

    .line 979
    .line 980
    goto :goto_12

    .line 981
    :cond_44
    if-ne v1, v10, :cond_7a

    .line 982
    .line 983
    const/4 v3, 0x7

    .line 984
    invoke-virtual {v0, v3}, Lׅ/v12;->l(I)V

    .line 985
    .line 986
    .line 987
    const/4 v3, 0x0

    .line 988
    const/4 v5, 0x0

    .line 989
    const v1, 0x7f0d0032

    .line 990
    .line 991
    .line 992
    const v2, 0x7f0d0054

    .line 993
    .line 994
    .line 995
    invoke-virtual/range {v0 .. v5}, Lׅ/v12;->O(IIIZZ)V

    .line 996
    .line 997
    .line 998
    if-eqz v8, :cond_45

    .line 999
    .line 1000
    if-eqz v7, :cond_45

    .line 1001
    .line 1002
    iget-object v1, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 1003
    .line 1004
    const v2, 0x7f0d00a7

    .line 1005
    .line 1006
    .line 1007
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 1008
    .line 1009
    .line 1010
    move-result v1

    .line 1011
    if-ne v1, v14, :cond_45

    .line 1012
    .line 1013
    invoke-virtual {v0, v4}, Lׅ/v12;->q(Z)V

    .line 1014
    .line 1015
    .line 1016
    return-void

    .line 1017
    :cond_45
    invoke-virtual {v0, v4, v13}, Lׅ/v12;->n(ZZ)V

    .line 1018
    .line 1019
    .line 1020
    return-void

    .line 1021
    :cond_46
    :goto_12
    if-eqz v2, :cond_47

    .line 1022
    .line 1023
    const/16 v9, 0xa

    .line 1024
    .line 1025
    goto :goto_13

    .line 1026
    :cond_47
    const/4 v9, 0x5

    .line 1027
    :goto_13
    invoke-virtual {v0, v9}, Lׅ/v12;->l(I)V

    .line 1028
    .line 1029
    .line 1030
    iget v2, v0, Lׅ/v12;->О:I

    .line 1031
    .line 1032
    const/4 v3, 0x0

    .line 1033
    const/4 v5, 0x0

    .line 1034
    const v1, 0x7f0d0031

    .line 1035
    .line 1036
    .line 1037
    invoke-virtual/range {v0 .. v5}, Lׅ/v12;->O(IIIZZ)V

    .line 1038
    .line 1039
    .line 1040
    if-eqz v8, :cond_48

    .line 1041
    .line 1042
    if-eqz v7, :cond_48

    .line 1043
    .line 1044
    iget-object v1, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 1045
    .line 1046
    const v2, 0x7f0d00a7

    .line 1047
    .line 1048
    .line 1049
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 1050
    .line 1051
    .line 1052
    move-result v1

    .line 1053
    if-ne v1, v14, :cond_48

    .line 1054
    .line 1055
    invoke-virtual {v0, v4}, Lׅ/v12;->q(Z)V

    .line 1056
    .line 1057
    .line 1058
    return-void

    .line 1059
    :cond_48
    invoke-virtual {v0, v4, v13}, Lׅ/v12;->n(ZZ)V

    .line 1060
    .line 1061
    .line 1062
    return-void

    .line 1063
    :cond_49
    iget v1, v0, Lׅ/v12;->O:I

    .line 1064
    .line 1065
    const/4 v2, 0x5

    .line 1066
    if-eq v1, v2, :cond_4c

    .line 1067
    .line 1068
    const/4 v3, 0x7

    .line 1069
    if-eq v1, v3, :cond_4b

    .line 1070
    .line 1071
    const/16 v2, 0xa

    .line 1072
    .line 1073
    if-eq v1, v2, :cond_4a

    .line 1074
    .line 1075
    invoke-virtual {v0, v4}, Lׅ/v12;->p(Z)V

    .line 1076
    .line 1077
    .line 1078
    return-void

    .line 1079
    :cond_4a
    invoke-virtual {v0, v2}, Lׅ/v12;->l(I)V

    .line 1080
    .line 1081
    .line 1082
    const/4 v3, 0x0

    .line 1083
    const/4 v5, 0x0

    .line 1084
    const v1, 0x7f0d0031

    .line 1085
    .line 1086
    .line 1087
    const v2, 0x7f0d0628

    .line 1088
    .line 1089
    .line 1090
    invoke-virtual/range {v0 .. v5}, Lׅ/v12;->O(IIIZZ)V

    .line 1091
    .line 1092
    .line 1093
    return-void

    .line 1094
    :cond_4b
    invoke-virtual {v0, v3}, Lׅ/v12;->l(I)V

    .line 1095
    .line 1096
    .line 1097
    const/4 v3, 0x0

    .line 1098
    const/4 v5, 0x0

    .line 1099
    const v1, 0x7f0d0032

    .line 1100
    .line 1101
    .line 1102
    const v2, 0x7f0d0054

    .line 1103
    .line 1104
    .line 1105
    invoke-virtual/range {v0 .. v5}, Lׅ/v12;->O(IIIZZ)V

    .line 1106
    .line 1107
    .line 1108
    return-void

    .line 1109
    :cond_4c
    invoke-virtual {v0, v2}, Lׅ/v12;->l(I)V

    .line 1110
    .line 1111
    .line 1112
    const/4 v3, 0x0

    .line 1113
    const/4 v5, 0x0

    .line 1114
    const v1, 0x7f0d0031

    .line 1115
    .line 1116
    .line 1117
    const v2, 0x7f0d0052

    .line 1118
    .line 1119
    .line 1120
    invoke-virtual/range {v0 .. v5}, Lׅ/v12;->O(IIIZZ)V

    .line 1121
    .line 1122
    .line 1123
    return-void

    .line 1124
    :cond_4d
    if-eqz v2, :cond_7a

    .line 1125
    .line 1126
    invoke-virtual {v0, v4}, Lׅ/v12;->p(Z)V

    .line 1127
    .line 1128
    .line 1129
    return-void

    .line 1130
    :cond_4e
    :goto_14
    and-int/2addr v2, v14

    .line 1131
    if-eqz v2, :cond_4f

    .line 1132
    .line 1133
    const/4 v2, 0x1

    .line 1134
    goto :goto_15

    .line 1135
    :cond_4f
    const/4 v2, 0x0

    .line 1136
    :goto_15
    if-eq v3, v6, :cond_51

    .line 1137
    .line 1138
    if-eq v3, v15, :cond_51

    .line 1139
    .line 1140
    if-ne v3, v10, :cond_50

    .line 1141
    .line 1142
    goto :goto_16

    .line 1143
    :cond_50
    const/4 v5, 0x0

    .line 1144
    goto :goto_17

    .line 1145
    :cond_51
    :goto_16
    const/4 v5, 0x1

    .line 1146
    :goto_17
    iget v8, v0, Lׅ/v12;->p:I

    .line 1147
    .line 1148
    iput v3, v0, Lׅ/v12;->О:I

    .line 1149
    .line 1150
    iput v8, v0, Lׅ/v12;->O:I

    .line 1151
    .line 1152
    if-nez v4, :cond_52

    .line 1153
    .line 1154
    invoke-virtual {v0, v14}, Lׅ/v12;->р(Z)V

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v0, v1}, Lׅ/v12;->l(I)V

    .line 1158
    .line 1159
    .line 1160
    return-void

    .line 1161
    :cond_52
    sget-object v15, Lׅ/q20;->g:Lׅ/mt1;

    .line 1162
    .line 1163
    iget-boolean v15, v15, Lׅ/hh;->А:Z

    .line 1164
    .line 1165
    iget v10, v11, Lׅ/rm1;->B:I

    .line 1166
    .line 1167
    const v6, 0x7f0d002c

    .line 1168
    .line 1169
    .line 1170
    if-eqz v10, :cond_57

    .line 1171
    .line 1172
    if-eqz v5, :cond_53

    .line 1173
    .line 1174
    if-eqz v8, :cond_56

    .line 1175
    .line 1176
    if-eq v8, v14, :cond_55

    .line 1177
    .line 1178
    const/4 v10, 0x4

    .line 1179
    if-eq v8, v10, :cond_54

    .line 1180
    .line 1181
    :cond_53
    const/4 v2, -0x2

    .line 1182
    goto :goto_19

    .line 1183
    :cond_54
    iget v10, v11, Lׅ/rm1;->X:I

    .line 1184
    .line 1185
    const v9, 0x7f0d002f

    .line 1186
    .line 1187
    .line 1188
    if-ne v10, v9, :cond_53

    .line 1189
    .line 1190
    invoke-virtual {v11, v13, v13}, Lׅ/rm1;->b(ZZ)Z

    .line 1191
    .line 1192
    .line 1193
    goto :goto_18

    .line 1194
    :cond_55
    iget v9, v11, Lׅ/rm1;->X:I

    .line 1195
    .line 1196
    if-ne v9, v6, :cond_53

    .line 1197
    .line 1198
    invoke-virtual {v11, v13, v13}, Lׅ/rm1;->b(ZZ)Z

    .line 1199
    .line 1200
    .line 1201
    goto :goto_18

    .line 1202
    :cond_56
    iget v9, v11, Lׅ/rm1;->X:I

    .line 1203
    .line 1204
    if-nez v9, :cond_53

    .line 1205
    .line 1206
    invoke-virtual {v11, v13, v13}, Lׅ/rm1;->b(ZZ)Z

    .line 1207
    .line 1208
    .line 1209
    :cond_57
    :goto_18
    move v1, v15

    .line 1210
    const v9, 0x7f0d0628

    .line 1211
    .line 1212
    .line 1213
    goto :goto_1b

    .line 1214
    :goto_19
    if-eq v8, v2, :cond_59

    .line 1215
    .line 1216
    if-eq v8, v12, :cond_59

    .line 1217
    .line 1218
    if-eqz v8, :cond_59

    .line 1219
    .line 1220
    if-eq v8, v14, :cond_58

    .line 1221
    .line 1222
    const/4 v2, 0x3

    .line 1223
    if-eq v8, v2, :cond_58

    .line 1224
    .line 1225
    const/4 v10, 0x4

    .line 1226
    if-eq v8, v10, :cond_58

    .line 1227
    .line 1228
    goto :goto_1a

    .line 1229
    :cond_58
    const/4 v13, 0x1

    .line 1230
    :cond_59
    if-eqz v5, :cond_5b

    .line 1231
    .line 1232
    if-eqz v13, :cond_5a

    .line 1233
    .line 1234
    if-nez v15, :cond_5b

    .line 1235
    .line 1236
    :cond_5a
    invoke-virtual {v0, v14}, Lׅ/v12;->e(Z)V

    .line 1237
    .line 1238
    .line 1239
    :cond_5b
    :goto_1a
    invoke-virtual {v0, v1}, Lׅ/v12;->l(I)V

    .line 1240
    .line 1241
    .line 1242
    return-void

    .line 1243
    :goto_1b
    invoke-virtual {v0, v7}, Lׅ/v12;->l(I)V

    .line 1244
    .line 1245
    .line 1246
    const/4 v15, -0x2

    .line 1247
    if-eq v8, v15, :cond_5d

    .line 1248
    .line 1249
    if-eq v8, v12, :cond_5d

    .line 1250
    .line 1251
    if-eqz v8, :cond_5d

    .line 1252
    .line 1253
    if-eq v8, v14, :cond_5c

    .line 1254
    .line 1255
    const/4 v7, 0x3

    .line 1256
    if-eq v8, v7, :cond_5c

    .line 1257
    .line 1258
    const/4 v10, 0x4

    .line 1259
    if-eq v8, v10, :cond_5c

    .line 1260
    .line 1261
    const/4 v7, 0x5

    .line 1262
    if-eq v8, v7, :cond_60

    .line 1263
    .line 1264
    const/4 v5, 0x7

    .line 1265
    if-eq v8, v5, :cond_60

    .line 1266
    .line 1267
    const/16 v5, 0xa

    .line 1268
    .line 1269
    if-eq v8, v5, :cond_60

    .line 1270
    .line 1271
    goto/16 :goto_27

    .line 1272
    .line 1273
    :cond_5c
    const/4 v7, 0x1

    .line 1274
    goto :goto_1c

    .line 1275
    :cond_5d
    const/4 v7, 0x0

    .line 1276
    :goto_1c
    if-nez v5, :cond_5e

    .line 1277
    .line 1278
    goto/16 :goto_27

    .line 1279
    .line 1280
    :cond_5e
    if-eqz v7, :cond_5f

    .line 1281
    .line 1282
    if-nez v1, :cond_60

    .line 1283
    .line 1284
    :cond_5f
    invoke-virtual {v0, v14}, Lׅ/v12;->e(Z)V

    .line 1285
    .line 1286
    .line 1287
    :cond_60
    invoke-virtual {v0}, Lׅ/v12;->Н()V

    .line 1288
    .line 1289
    .line 1290
    iget-object v5, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 1291
    .line 1292
    const v7, 0x7f0d00a7

    .line 1293
    .line 1294
    .line 1295
    invoke-interface {v5, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 1296
    .line 1297
    .line 1298
    move-result v5

    .line 1299
    const v7, 0x7f0d0053

    .line 1300
    .line 1301
    .line 1302
    if-ne v3, v7, :cond_63

    .line 1303
    .line 1304
    if-ne v5, v14, :cond_61

    .line 1305
    .line 1306
    goto :goto_1d

    .line 1307
    :cond_61
    const/4 v6, 0x0

    .line 1308
    :goto_1d
    if-nez v1, :cond_62

    .line 1309
    .line 1310
    invoke-virtual {v0, v4, v13}, Lׅ/v12;->n(ZZ)V

    .line 1311
    .line 1312
    .line 1313
    :cond_62
    if-nez v2, :cond_6b

    .line 1314
    .line 1315
    iget v1, v0, Lׅ/w12;->K:I

    .line 1316
    .line 1317
    if-eq v1, v7, :cond_6b

    .line 1318
    .line 1319
    invoke-virtual {v0, v7, v13, v4}, Lׅ/v12;->j(IIZ)V

    .line 1320
    .line 1321
    .line 1322
    goto :goto_22

    .line 1323
    :cond_63
    const v2, 0x7f0d0052

    .line 1324
    .line 1325
    .line 1326
    if-eq v3, v2, :cond_64

    .line 1327
    .line 1328
    if-eq v3, v9, :cond_64

    .line 1329
    .line 1330
    const v2, 0x7f0d0054

    .line 1331
    .line 1332
    .line 1333
    if-ne v3, v2, :cond_7a

    .line 1334
    .line 1335
    :cond_64
    if-eqz v1, :cond_66

    .line 1336
    .line 1337
    if-eq v5, v14, :cond_65

    .line 1338
    .line 1339
    goto :goto_1f

    .line 1340
    :cond_65
    :goto_1e
    const v2, 0x7f0d0052

    .line 1341
    .line 1342
    .line 1343
    goto :goto_20

    .line 1344
    :cond_66
    :goto_1f
    invoke-virtual {v0, v4, v13}, Lׅ/v12;->n(ZZ)V

    .line 1345
    .line 1346
    .line 1347
    goto :goto_1e

    .line 1348
    :goto_20
    if-eq v3, v2, :cond_6a

    .line 1349
    .line 1350
    if-ne v3, v9, :cond_67

    .line 1351
    .line 1352
    goto :goto_21

    .line 1353
    :cond_67
    const v2, 0x7f0d0054

    .line 1354
    .line 1355
    .line 1356
    if-ne v3, v2, :cond_68

    .line 1357
    .line 1358
    const v1, 0x7f0d0032

    .line 1359
    .line 1360
    .line 1361
    const v6, 0x7f0d0032

    .line 1362
    .line 1363
    .line 1364
    goto :goto_22

    .line 1365
    :cond_68
    const v1, 0x7f0d0055

    .line 1366
    .line 1367
    .line 1368
    if-ne v3, v1, :cond_69

    .line 1369
    .line 1370
    const v1, 0x7f0d0030

    .line 1371
    .line 1372
    .line 1373
    const v6, 0x7f0d0030

    .line 1374
    .line 1375
    .line 1376
    goto :goto_22

    .line 1377
    :cond_69
    const/4 v6, 0x0

    .line 1378
    goto :goto_22

    .line 1379
    :cond_6a
    :goto_21
    const v1, 0x7f0d0031

    .line 1380
    .line 1381
    .line 1382
    const v6, 0x7f0d0031

    .line 1383
    .line 1384
    .line 1385
    :cond_6b
    :goto_22
    invoke-virtual {v11, v6, v13}, Lׅ/rm1;->р(IZ)Z

    .line 1386
    .line 1387
    .line 1388
    return-void

    .line 1389
    :cond_6c
    const v9, 0x7f0d0628

    .line 1390
    .line 1391
    .line 1392
    const v5, 0x7f0d016d

    .line 1393
    .line 1394
    .line 1395
    if-ne v1, v5, :cond_6d

    .line 1396
    .line 1397
    iget v1, v0, Lׅ/v12;->p:I

    .line 1398
    .line 1399
    if-ne v1, v7, :cond_7a

    .line 1400
    .line 1401
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 1402
    .line 1403
    .line 1404
    move-result v1

    .line 1405
    const/4 v2, 0x0

    .line 1406
    invoke-virtual {v11, v1, v13, v13, v2}, Lׅ/rm1;->r(FZIF)V

    .line 1407
    .line 1408
    .line 1409
    return-void

    .line 1410
    :cond_6d
    const v5, 0x7f0d016a

    .line 1411
    .line 1412
    .line 1413
    if-ne v1, v5, :cond_70

    .line 1414
    .line 1415
    if-ne v3, v14, :cond_6e

    .line 1416
    .line 1417
    iget v1, v0, Lׅ/v12;->D:I

    .line 1418
    .line 1419
    if-eq v1, v12, :cond_6f

    .line 1420
    .line 1421
    invoke-virtual {v0}, Lׅ/v12;->g()Z

    .line 1422
    .line 1423
    .line 1424
    move-result v1

    .line 1425
    if-eqz v1, :cond_6f

    .line 1426
    .line 1427
    iget v1, v0, Lׅ/v12;->D:I

    .line 1428
    .line 1429
    iget v2, v0, Lׅ/v12;->E:I

    .line 1430
    .line 1431
    iget v3, v0, Lׅ/v12;->F:I

    .line 1432
    .line 1433
    iput v12, v0, Lׅ/v12;->D:I

    .line 1434
    .line 1435
    iput v13, v0, Lׅ/v12;->F:I

    .line 1436
    .line 1437
    iput v13, v0, Lׅ/v12;->E:I

    .line 1438
    .line 1439
    iget-object v4, v0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 1440
    .line 1441
    const/4 v5, 0x0

    .line 1442
    invoke-interface {v4, v1, v2, v3, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1443
    .line 1444
    .line 1445
    goto :goto_23

    .line 1446
    :cond_6e
    iput v12, v0, Lׅ/v12;->D:I

    .line 1447
    .line 1448
    iput v13, v0, Lׅ/v12;->F:I

    .line 1449
    .line 1450
    iput v13, v0, Lׅ/v12;->E:I

    .line 1451
    .line 1452
    :cond_6f
    :goto_23
    invoke-virtual {v0}, Lׅ/v12;->С()V

    .line 1453
    .line 1454
    .line 1455
    return-void

    .line 1456
    :cond_70
    const v5, 0x7f0d004e

    .line 1457
    .line 1458
    .line 1459
    if-eq v1, v5, :cond_7b

    .line 1460
    .line 1461
    const v5, 0x7f0d0051

    .line 1462
    .line 1463
    .line 1464
    if-eq v1, v5, :cond_7b

    .line 1465
    .line 1466
    const v5, 0x7f0d0052

    .line 1467
    .line 1468
    .line 1469
    if-eq v1, v5, :cond_7b

    .line 1470
    .line 1471
    if-eq v1, v9, :cond_7b

    .line 1472
    .line 1473
    const v5, 0x7f0d0054

    .line 1474
    .line 1475
    .line 1476
    if-ne v1, v5, :cond_71

    .line 1477
    .line 1478
    goto :goto_28

    .line 1479
    :cond_71
    const v4, 0x7f0d005d

    .line 1480
    .line 1481
    .line 1482
    if-ne v1, v4, :cond_74

    .line 1483
    .line 1484
    if-ne v3, v14, :cond_72

    .line 1485
    .line 1486
    goto :goto_24

    .line 1487
    :cond_72
    const/4 v14, 0x0

    .line 1488
    :goto_24
    iget-object v1, v0, Lׅ/v12;->o:Lׅ/st0;

    .line 1489
    .line 1490
    if-eqz v1, :cond_7a

    .line 1491
    .line 1492
    check-cast v1, Landroid/view/View;

    .line 1493
    .line 1494
    if-eqz v14, :cond_73

    .line 1495
    .line 1496
    goto :goto_25

    .line 1497
    :cond_73
    const/16 v13, 0x8

    .line 1498
    .line 1499
    :goto_25
    invoke-virtual {v1, v13}, Landroid/view/View;->setVisibility(I)V

    .line 1500
    .line 1501
    .line 1502
    return-void

    .line 1503
    :cond_74
    const v7, 0x7f0d0053

    .line 1504
    .line 1505
    .line 1506
    if-eq v1, v7, :cond_7a

    .line 1507
    .line 1508
    const v4, 0x7f0d0055

    .line 1509
    .line 1510
    .line 1511
    if-ne v1, v4, :cond_75

    .line 1512
    .line 1513
    goto :goto_27

    .line 1514
    :cond_75
    const v4, 0x7f0d022d

    .line 1515
    .line 1516
    .line 1517
    if-ne v1, v4, :cond_77

    .line 1518
    .line 1519
    if-ne v2, v14, :cond_76

    .line 1520
    .line 1521
    const/4 v1, 0x1

    .line 1522
    goto :goto_26

    .line 1523
    :cond_76
    const/4 v1, 0x0

    .line 1524
    :goto_26
    xor-int/2addr v1, v14

    .line 1525
    invoke-virtual {v0, v3, v13, v1}, Lׅ/w12;->В(IZZ)V

    .line 1526
    .line 1527
    .line 1528
    return-void

    .line 1529
    :cond_77
    const v2, 0x7f0d022e

    .line 1530
    .line 1531
    .line 1532
    if-ne v1, v2, :cond_79

    .line 1533
    .line 1534
    iget-object v1, v0, Lׅ/w12;->x:Lׅ/ia0;

    .line 1535
    .line 1536
    if-eqz v1, :cond_7a

    .line 1537
    .line 1538
    if-eqz v3, :cond_78

    .line 1539
    .line 1540
    iget v2, v1, Lׅ/ia0;->Р:I

    .line 1541
    .line 1542
    if-ne v3, v2, :cond_7a

    .line 1543
    .line 1544
    :cond_78
    invoke-virtual {v1, v14, v14}, Lׅ/ia0;->B(ZZ)V

    .line 1545
    .line 1546
    .line 1547
    return-void

    .line 1548
    :cond_79
    const v2, 0x7f0d0092

    .line 1549
    .line 1550
    .line 1551
    if-ne v1, v2, :cond_7a

    .line 1552
    .line 1553
    iget-object v1, v0, Lׅ/v12;->Q:Landroid/content/Intent;

    .line 1554
    .line 1555
    if-eqz v1, :cond_7a

    .line 1556
    .line 1557
    const v2, 0x7f0d0037

    .line 1558
    .line 1559
    .line 1560
    invoke-static {v8, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1561
    .line 1562
    .line 1563
    move-result-object v2

    .line 1564
    const v3, 0x7f0d03d3

    .line 1565
    .line 1566
    .line 1567
    const/16 v4, 0xf

    .line 1568
    .line 1569
    invoke-interface {v2, v3, v4, v13, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1570
    .line 1571
    .line 1572
    const/4 v2, 0x0

    .line 1573
    iput-object v2, v0, Lׅ/v12;->Q:Landroid/content/Intent;

    .line 1574
    .line 1575
    :cond_7a
    :goto_27
    return-void

    .line 1576
    :cond_7b
    :goto_28
    and-int v5, v2, p1

    .line 1577
    .line 1578
    if-eqz v5, :cond_7c

    .line 1579
    .line 1580
    const/4 v5, 0x1

    .line 1581
    goto :goto_29

    .line 1582
    :cond_7c
    const/4 v5, 0x0

    .line 1583
    :goto_29
    iget-object v6, v0, Lׅ/w12;->x:Lׅ/ia0;

    .line 1584
    .line 1585
    if-eqz v6, :cond_7d

    .line 1586
    .line 1587
    xor-int/lit8 v7, v5, 0x1

    .line 1588
    .line 1589
    invoke-virtual {v6, v7, v13}, Lׅ/ia0;->B(ZZ)V

    .line 1590
    .line 1591
    .line 1592
    :cond_7d
    iget-object v6, v0, Lׅ/v12;->о:Ljava/lang/Object;

    .line 1593
    .line 1594
    if-eqz v5, :cond_7f

    .line 1595
    .line 1596
    if-ne v4, v6, :cond_7e

    .line 1597
    .line 1598
    const/4 v13, 0x1

    .line 1599
    :cond_7e
    invoke-virtual {v0, v1, v3, v2, v13}, Lׅ/v12;->a(IIIZ)V

    .line 1600
    .line 1601
    .line 1602
    return-void

    .line 1603
    :cond_7f
    invoke-virtual {v0}, Lׅ/v12;->g()Z

    .line 1604
    .line 1605
    .line 1606
    move-result v5

    .line 1607
    if-eqz v5, :cond_80

    .line 1608
    .line 1609
    invoke-virtual {v0, v1, v3, v2}, Lׅ/v12;->с(III)V

    .line 1610
    .line 1611
    .line 1612
    return-void

    .line 1613
    :cond_80
    invoke-virtual {v8}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isActivityResumed()Z

    .line 1614
    .line 1615
    .line 1616
    move-result v5

    .line 1617
    if-nez v5, :cond_81

    .line 1618
    .line 1619
    iput v1, v0, Lׅ/v12;->D:I

    .line 1620
    .line 1621
    iput v3, v0, Lׅ/v12;->E:I

    .line 1622
    .line 1623
    iput v2, v0, Lׅ/v12;->F:I

    .line 1624
    .line 1625
    return-void

    .line 1626
    :cond_81
    if-ne v4, v6, :cond_82

    .line 1627
    .line 1628
    const/4 v13, 0x1

    .line 1629
    :cond_82
    invoke-virtual {v0, v1, v3, v13}, Lׅ/v12;->i(IIZ)V

    .line 1630
    .line 1631
    .line 1632
    return-void

    .line 1633
    :cond_83
    :goto_2a
    invoke-virtual {v0}, Lׅ/v12;->H()Z

    .line 1634
    .line 1635
    .line 1636
    move-result v1

    .line 1637
    const/4 v5, 0x2

    .line 1638
    invoke-virtual {v0, v5, v1}, Lׅ/v12;->b(IZ)V

    .line 1639
    .line 1640
    .line 1641
    return-void

    .line 1642
    nop

    .line 1643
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

    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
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
    iget-object v0, p0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d00a7

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {p0, v0, v1, p1}, Lׅ/v12;->О(IZZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final q(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/v12;->o:Lׅ/st0;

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
    iget p1, p0, Lׅ/v12;->u:I

    .line 9
    .line 10
    invoke-static {p1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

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
    iget-object v2, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lׅ/q20;->f:Lׅ/pt1;

    .line 29
    .line 30
    iget p1, p1, Lׅ/zf0;->А:I

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-ne p1, v2, :cond_1

    .line 34
    .line 35
    sget-object p1, Lׅ/q20;->F:Lׅ/mt1;

    .line 36
    .line 37
    iget-boolean p1, p1, Lׅ/hh;->А:Z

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
    iget-boolean v4, v3, Lׅ/v12;->J:Z

    .line 45
    .line 46
    if-eq p1, v4, :cond_3

    .line 47
    .line 48
    iput-boolean p1, v3, Lׅ/v12;->J:Z

    .line 49
    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    iget-object p1, v3, Lׅ/v12;->C:Landroid/view/View;

    .line 53
    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    sget-object v1, Lׅ/kx1;->В:Landroid/graphics/Rect;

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
    invoke-interface {v0, p1, v4, v5, v1}, Lׅ/iu0;->х(IIII)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    invoke-interface {v0, v1, v1, v1, v1}, Lׅ/iu0;->х(IIII)V

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_2
    invoke-interface {v0, v6, v2}, Lׅ/st0;->B(IZ)V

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
    iget-object v0, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final s0()Z
    .locals 9

    .line 1
    iget v0, p0, Lׅ/v12;->p:I

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/v12;->g()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lׅ/q20;->o:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v3, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    invoke-virtual {p0, v0, v2, v2, v2}, Lׅ/v12;->a(IIIZ)V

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

.method public final t(Lcom/maxmpz/widget/base/LoadableBehavior;III)V
    .locals 6

    .line 1
    instance-of p1, p1, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_6

    .line 6
    .line 7
    :cond_0
    invoke-static {p4}, Lׅ/lz1;->Х(I)Z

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
    iget-object p1, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 15
    .line 16
    iget p1, p1, Lׅ/rm1;->X:I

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
    iget-object v0, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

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
    check-cast v3, Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/4 v3, 0x0

    .line 62
    :goto_2
    instance-of v3, v3, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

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
    sget-object v3, Lׅ/q20;->w:Lׅ/pt1;

    .line 79
    .line 80
    iget v3, v3, Lׅ/zf0;->А:I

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
    sget-object v3, Lׅ/q20;->v:Lׅ/pt1;

    .line 86
    .line 87
    iget v3, v3, Lׅ/zf0;->А:I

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
    check-cast v4, Lׅ/nm1;

    .line 95
    .line 96
    if-eqz v4, :cond_6

    .line 97
    .line 98
    iput v3, v4, Lׅ/nm1;->K:F

    .line 99
    .line 100
    iget v5, v4, Lׅ/nm1;->A:I

    .line 101
    .line 102
    or-int/lit16 v5, v5, 0x100

    .line 103
    .line 104
    iput v5, v4, Lׅ/nm1;->A:I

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
    iget v0, p0, Lׅ/v12;->p:I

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
    iget-object v0, p0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 14
    .line 15
    const v5, 0x7f0d00a7

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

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
    invoke-virtual {p0}, Lׅ/v12;->K()V

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_2
    iget v0, p0, Lׅ/v12;->p:I

    .line 42
    .line 43
    if-eq v0, v4, :cond_3

    .line 44
    .line 45
    if-ne v0, v2, :cond_4

    .line 46
    .line 47
    :cond_3
    iget-object v0, p0, Lׅ/v12;->I:Landroid/view/View;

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
    sget-object v7, Lׅ/kx1;->х:[I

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
    iget-object p1, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 114
    .line 115
    iget-object v0, p0, Lׅ/v12;->S:Lׅ/t12;

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 118
    .line 119
    .line 120
    return v3

    .line 121
    :cond_5
    iget p1, p0, Lׅ/v12;->p:I

    .line 122
    .line 123
    if-eq p1, v4, :cond_6

    .line 124
    .line 125
    if-ne p1, v2, :cond_7

    .line 126
    .line 127
    sget-object p1, Lׅ/q20;->q0:Lׅ/mt1;

    .line 128
    .line 129
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 130
    .line 131
    if-eqz p1, :cond_7

    .line 132
    .line 133
    :cond_6
    const/4 v3, 0x1

    .line 134
    :cond_7
    invoke-virtual {p0, v1}, Lׅ/v12;->l(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v5, v5}, Lׅ/v12;->r(ZZ)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Lׅ/v12;->о()V

    .line 141
    .line 142
    .line 143
    if-eqz v3, :cond_8

    .line 144
    .line 145
    invoke-virtual {p0}, Lׅ/v12;->K()V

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
    invoke-static {p1}, Lcom/maxmpz/widget/MsgBusHostHelper;->fromContextOrThrow(Landroid/content/Context;)Lׅ/wu0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0d015d

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lׅ/wu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    const v1, 0x7f0d0033

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lׅ/wu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, p0, Lׅ/v12;->b:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    const v2, 0x7f0d0034

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v2}, Lׅ/wu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lׅ/v12;->g:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    invoke-static {p1}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lׅ/v12;->d:Lׅ/bx1;

    .line 41
    .line 42
    invoke-interface {p1, v1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 47
    .line 48
    iget-object p1, p0, Lׅ/v12;->d:Lׅ/bx1;

    .line 49
    .line 50
    invoke-interface {p1, p0}, Lׅ/bx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final Н()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/v12;->p:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/v12;->S:Lׅ/t12;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, v1, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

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
    invoke-virtual {p0}, Lׅ/w12;->А()Z

    .line 13
    .line 14
    .line 15
    move-result v9

    .line 16
    sget-object v10, Lׅ/q20;->f:Lׅ/pt1;

    .line 17
    .line 18
    iget v10, v10, Lׅ/zf0;->А:I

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
    iget v1, p0, Lׅ/v12;->p:I

    .line 30
    .line 31
    if-ne v1, v6, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/v12;->K()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-virtual {p0, v6}, Lׅ/v12;->l(I)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f0d002f

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v1, p3}, Lׅ/v12;->o(IZ)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v8, p3}, Lׅ/v12;->r(ZZ)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lׅ/w12;->х()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lׅ/v12;->K()V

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
    iget v1, p0, Lׅ/v12;->p:I

    .line 61
    .line 62
    if-ne v1, v11, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-virtual {p0, v11}, Lׅ/v12;->l(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v8, p3}, Lׅ/v12;->r(ZZ)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0d002d

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1, p3}, Lׅ/v12;->o(IZ)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lׅ/w12;->A()V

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
    iget v1, p0, Lׅ/v12;->p:I

    .line 86
    .line 87
    if-ne v1, v5, :cond_5

    .line 88
    .line 89
    :goto_0
    return-void

    .line 90
    :cond_5
    invoke-virtual {p0, v5}, Lׅ/v12;->l(I)V

    .line 91
    .line 92
    .line 93
    const v1, 0x7f0d002e

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v1, p3}, Lׅ/v12;->o(IZ)V

    .line 97
    .line 98
    .line 99
    sget-object v1, Lׅ/q20;->D:Lׅ/mt1;

    .line 100
    .line 101
    iget-boolean v1, v1, Lׅ/hh;->А:Z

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
    iget-object v0, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lׅ/w12;->х()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_8
    iget v9, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0, v8, v7}, Lׅ/v12;->r(ZZ)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_a
    invoke-virtual {p0, v8, p3}, Lׅ/v12;->r(ZZ)V

    .line 158
    .line 159
    .line 160
    :goto_3
    invoke-virtual {p0}, Lׅ/v12;->h()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v8}, Lׅ/v12;->l(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Lׅ/w12;->х()V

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
    invoke-virtual/range {v0 .. v5}, Lׅ/v12;->O(IIIZZ)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_b
    iget v8, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0, v7, p3}, Lׅ/v12;->r(ZZ)V

    .line 199
    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_d
    invoke-virtual {p0, v7, v7}, Lׅ/v12;->r(ZZ)V

    .line 203
    .line 204
    .line 205
    :goto_4
    invoke-virtual {p0}, Lׅ/v12;->h()V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v7}, Lׅ/v12;->l(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lׅ/w12;->х()V

    .line 212
    .line 213
    .line 214
    iget-object v1, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 215
    .line 216
    invoke-static {v1}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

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
    iput-object v2, v1, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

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
    invoke-virtual/range {v0 .. v5}, Lׅ/v12;->O(IIIZZ)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_f
    invoke-virtual {p0, v7, p3}, Lׅ/v12;->r(ZZ)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, Lׅ/v12;->h()V

    .line 241
    .line 242
    .line 243
    return-void
.end method

.method public final Р()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/v12;->j:Z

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
    iput-boolean v0, p0, Lׅ/v12;->j:Z

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/w12;->y:Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getInOutSaveState()Landroid/os/Bundle;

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
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 75
    .line 76
    const v2, 0x7f0d004d

    .line 77
    .line 78
    .line 79
    move-object v1, p0

    .line 80
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    invoke-virtual {p0, v2, v0, v4, v6}, Lׅ/v12;->a(IIIZ)V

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
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_2
    :goto_0
    iget v0, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0}, Lׅ/v12;->C()V

    .line 160
    .line 161
    .line 162
    :cond_4
    :goto_1
    sget-object v0, Lׅ/q20;->J:Lׅ/ci0;

    .line 163
    .line 164
    iget v0, v0, Lׅ/zf0;->А:I

    .line 165
    .line 166
    and-int/lit8 v0, v0, 0x4

    .line 167
    .line 168
    if-nez v0, :cond_5

    .line 169
    .line 170
    invoke-virtual {p0, v6, v6, v6}, Lׅ/w12;->В(IZZ)V

    .line 171
    .line 172
    .line 173
    :cond_5
    :goto_2
    return-void

    .line 174
    :cond_6
    sget-object v3, Lׅ/q20;->J:Lׅ/ci0;

    .line 175
    .line 176
    iget v3, v3, Lׅ/zf0;->А:I

    .line 177
    .line 178
    and-int/lit8 v3, v3, 0x4

    .line 179
    .line 180
    if-nez v3, :cond_7

    .line 181
    .line 182
    invoke-virtual {p0, v6, v0, v6}, Lׅ/w12;->В(IZZ)V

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
    invoke-virtual {p0, v0}, Lׅ/v12;->P(Landroid/content/Intent;)V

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
    iget-object v0, p0, Lׅ/v12;->L:Lׅ/zb;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lׅ/v12;->p:I

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/v12;->g()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lׅ/v12;->M:Z

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lׅ/v12;->M:Z

    .line 23
    .line 24
    iget-object v0, p0, Lׅ/v12;->L:Lׅ/zb;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    iget-boolean v0, p0, Lׅ/v12;->M:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, Lׅ/v12;->M:Z

    .line 36
    .line 37
    iget-object v0, p0, Lׅ/v12;->L:Lׅ/zb;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Lׅ/zb;->х(Lׅ/xb;)V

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
    iget-object v0, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iput-object p0, v0, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lׅ/v12;->S:Lׅ/t12;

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
    invoke-virtual/range {v2 .. v7}, Lׅ/v12;->O(IIIZZ)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/w12;->х()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final р(Z)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/v12;->p:I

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
    sget-object v0, Lׅ/q20;->g:Lׅ/mt1;

    .line 24
    .line 25
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    sget-object v0, Lׅ/q20;->f:Lׅ/pt1;

    .line 30
    .line 31
    iget v0, v0, Lׅ/zf0;->А:I

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 36
    .line 37
    const v1, 0x7f0d00a7

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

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
    invoke-virtual {p0, p1}, Lׅ/v12;->q(Z)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    return-void

    .line 51
    :cond_2
    invoke-virtual {p0, p1}, Lׅ/v12;->q(Z)V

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
    iput v2, p0, Lׅ/v12;->D:I

    .line 3
    .line 4
    const/4 v6, 0x0

    .line 5
    iput v6, p0, Lׅ/v12;->F:I

    .line 6
    .line 7
    iput v6, p0, Lׅ/v12;->E:I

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
    iget v0, p0, Lׅ/v12;->p:I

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
    iget-object v0, p0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 58
    .line 59
    const v2, 0x7f0d00a7

    .line 60
    .line 61
    .line 62
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p0, v0, v5, v7}, Lׅ/v12;->О(IZZ)V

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
    iget v0, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0}, Lׅ/v12;->Н()V

    .line 89
    .line 90
    .line 91
    :cond_4
    :pswitch_1
    invoke-virtual {p0, v9, v6, v7, v4}, Lׅ/v12;->у(IIZZ)V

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
    iget v0, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0}, Lׅ/v12;->Н()V

    .line 108
    .line 109
    .line 110
    :pswitch_3
    invoke-virtual {p0, v12, v6, v7, v4}, Lׅ/v12;->у(IIZZ)V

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
    iget v0, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0}, Lׅ/v12;->Н()V

    .line 128
    .line 129
    .line 130
    :cond_7
    :pswitch_5
    iget v0, p0, Lׅ/v12;->p:I

    .line 131
    .line 132
    if-ne v0, v11, :cond_9

    .line 133
    .line 134
    iget-object v0, p0, Lׅ/w12;->x:Lׅ/ia0;

    .line 135
    .line 136
    if-eqz v0, :cond_8

    .line 137
    .line 138
    invoke-virtual {p0, v6, v6, v6}, Lׅ/w12;->В(IZZ)V

    .line 139
    .line 140
    .line 141
    :cond_8
    if-eq p2, v2, :cond_d

    .line 142
    .line 143
    sget-object v0, Lׅ/q20;->C:Lׅ/yf0;

    .line 144
    .line 145
    iget v2, v0, Lׅ/zf0;->А:I

    .line 146
    .line 147
    if-eq p2, v2, :cond_d

    .line 148
    .line 149
    invoke-virtual {v0, p2}, Lׅ/zf0;->у(I)V

    .line 150
    .line 151
    .line 152
    iput-boolean v5, p0, Lׅ/v12;->N:Z

    .line 153
    .line 154
    iget-object v0, p0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_9
    if-eq p2, v2, :cond_a

    .line 168
    .line 169
    sget-object v0, Lׅ/q20;->C:Lׅ/yf0;

    .line 170
    .line 171
    invoke-virtual {v0, p2}, Lׅ/zf0;->у(I)V

    .line 172
    .line 173
    .line 174
    iput-boolean v5, p0, Lׅ/v12;->N:Z

    .line 175
    .line 176
    move v8, p2

    .line 177
    goto :goto_2

    .line 178
    :cond_a
    sget-object v0, Lׅ/q20;->C:Lׅ/yf0;

    .line 179
    .line 180
    iget v0, v0, Lׅ/zf0;->А:I

    .line 181
    .line 182
    move v8, v0

    .line 183
    :goto_2
    iget-object v0, p0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v11, v8, v7, v6}, Lׅ/v12;->у(IIZZ)V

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
    iget v0, p0, Lׅ/v12;->p:I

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
    invoke-virtual {p0}, Lׅ/v12;->Н()V

    .line 218
    .line 219
    .line 220
    :cond_e
    :pswitch_7
    invoke-virtual {p0, v10, v6, v7, v4}, Lׅ/v12;->у(IIZZ)V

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
    invoke-virtual {p0, p1}, Lׅ/v12;->l(I)V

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
    invoke-virtual/range {v2 .. v7}, Lׅ/v12;->O(IIIZZ)V

    .line 76
    .line 77
    .line 78
    return-void
.end method
