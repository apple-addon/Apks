.class public abstract Lׅ/om0;
.super Lcom/auris/widget/list/PowerList;
.source "_"

# interfaces
.implements Lׅ/v32;
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Lcom/auris/widget/StateBus;
.implements Lׅ/hb2;
.implements Lׅ/jl0;
.implements Lׅ/zv0;


# instance fields
.field public D:Lׅ/ol0;

.field public final E:I

.field public final F:I

.field public G:Lcom/auris/widget/MsgBus;

.field public I:Lcom/auris/widget/MsgBus;

.field public J:Lcom/auris/widget/StateBus;

.field public L:Lcom/auris/widget/StateBus;

.field public final M:Lׅ/ix1;

.field public N:Lcom/auris/widget/MsgBus;

.field public Q:Z

.field public R:Z

.field public S:I

.field public final T:Lׅ/hl0;

.field public U:Lcom/auris/widget/player/list/AASmallTransition;

.field public V:I

.field public W:I

.field public a0:Z

.field public final b0:I

.field public final c0:I

.field public final d0:I

.field public final e0:I

.field public final f0:I

.field public final g0:[I

.field public h0:Z

.field public i0:I

.field public j0:Landroid/view/WindowInsets;

.field public k0:I

.field public final l0:I

.field public final m0:Z

.field public n0:Lׅ/yv0;

.field public o0:I

.field public final p0:I

.field public q:Lׅ/e72;

.field public final q0:I

.field public final r:F

.field public r0:I

.field public final s:F

.field public s0:I

.field public final t:F

.field public final t0:I

.field public u:Lׅ/nm0;

.field public final u0:I

.field public final v:I

.field public final v0:Lׅ/b62;

.field public w:Lׅ/t61;

.field public w0:Z

.field public final x0:Lׅ/yf0;

.field public final y0:Lׅ/xd;

.field public z:Lׅ/i;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/widget/list/PowerList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 6
    .line 7
    iput-object v1, p0, Lׅ/om0;->G:Lcom/auris/widget/MsgBus;

    .line 8
    .line 9
    iput-object v1, p0, Lׅ/om0;->I:Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    sget-object v2, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 12
    .line 13
    iput-object v2, p0, Lׅ/om0;->J:Lcom/auris/widget/StateBus;

    .line 14
    .line 15
    iput-object v2, p0, Lׅ/om0;->L:Lcom/auris/widget/StateBus;

    .line 16
    .line 17
    iput-object v1, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    const/4 v2, -0x1

    .line 20
    iput v2, p0, Lׅ/om0;->S:I

    .line 21
    .line 22
    iput v2, p0, Lׅ/om0;->W:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    new-array v4, v3, [I

    .line 26
    .line 27
    iput-object v4, p0, Lׅ/om0;->g0:[I

    .line 28
    .line 29
    new-instance v4, Lׅ/b62;

    .line 30
    .line 31
    move-object v5, p0

    .line 32
    check-cast v5, Lcom/auris/audioplayer/list/ListWidget;

    .line 33
    .line 34
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v5, v4, Lׅ/b62;->B:Ljava/lang/Object;

    .line 38
    .line 39
    iput-object v4, p0, Lׅ/om0;->v0:Lׅ/b62;

    .line 40
    .line 41
    new-instance v4, Lׅ/yf0;

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v4, v6, v5}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object v4, p0, Lׅ/om0;->x0:Lׅ/yf0;

    .line 48
    .line 49
    new-instance v4, Lׅ/xd;

    .line 50
    .line 51
    const/4 v6, 0x1

    .line 52
    invoke-direct {v4, v5, v6}, Lׅ/xd;-><init>(Landroid/view/ViewGroup;I)V

    .line 53
    .line 54
    .line 55
    iput-object v4, p0, Lׅ/om0;->y0:Lׅ/xd;

    .line 56
    .line 57
    sget-object v4, Lׅ/wa1;->U:[I

    .line 58
    .line 59
    invoke-virtual {p1, p2, v4, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    const/4 v4, 0x4

    .line 64
    const/16 v5, 0x15e

    .line 65
    .line 66
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    int-to-float v4, v4

    .line 71
    const/high16 v6, 0x447a0000    # 1000.0f

    .line 72
    .line 73
    div-float/2addr v4, v6

    .line 74
    iput v4, p0, Lׅ/om0;->r:F

    .line 75
    .line 76
    const/4 v4, 0x5

    .line 77
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    int-to-float v4, v4

    .line 82
    div-float/2addr v4, v6

    .line 83
    iput v4, p0, Lׅ/om0;->s:F

    .line 84
    .line 85
    const/4 v4, 0x7

    .line 86
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    int-to-float v4, v4

    .line 91
    div-float/2addr v4, v6

    .line 92
    const/4 v5, 0x0

    .line 93
    add-float/2addr v4, v5

    .line 94
    iput v4, p0, Lׅ/om0;->t:F

    .line 95
    .line 96
    const/4 v4, 0x6

    .line 97
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    iput v4, p0, Lׅ/om0;->v:I

    .line 102
    .line 103
    const/16 v4, 0x9

    .line 104
    .line 105
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    iput v4, p0, Lׅ/om0;->E:I

    .line 110
    .line 111
    sget-object v4, Lׅ/c40;->m:Lׅ/xu1;

    .line 112
    .line 113
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 114
    .line 115
    const/4 v5, 0x1

    .line 116
    if-eqz v4, :cond_0

    .line 117
    .line 118
    const/16 v4, 0x8

    .line 119
    .line 120
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    iput v4, p0, Lׅ/om0;->F:I

    .line 125
    .line 126
    :cond_0
    const/16 v4, 0xa

    .line 127
    .line 128
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    const/16 v6, 0xb

    .line 133
    .line 134
    invoke-virtual {p2, v6, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    iput v6, p0, Lׅ/om0;->b0:I

    .line 139
    .line 140
    sget-object v7, Lׅ/dc0;->B:Lׅ/dc0;

    .line 141
    .line 142
    const/4 v8, 0x3

    .line 143
    invoke-virtual {v7, p2, v8}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    iput v8, p0, Lׅ/om0;->p0:I

    .line 148
    .line 149
    const/16 v8, 0xd

    .line 150
    .line 151
    invoke-virtual {v7, p2, v8}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    iput v8, p0, Lׅ/om0;->q0:I

    .line 156
    .line 157
    const/16 v8, 0xc

    .line 158
    .line 159
    invoke-virtual {v7, p2, v8}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    iput v7, p0, Lׅ/om0;->t0:I

    .line 164
    .line 165
    invoke-virtual {p2, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    iput v7, p0, Lׅ/om0;->l0:I

    .line 170
    .line 171
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    iput v3, p0, Lׅ/om0;->k0:I

    .line 176
    .line 177
    invoke-virtual {p2, v5, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    iput-boolean v3, p0, Lׅ/om0;->m0:Z

    .line 182
    .line 183
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 184
    .line 185
    .line 186
    new-instance p2, Lׅ/hl0;

    .line 187
    .line 188
    invoke-direct {p2, p1, v4}, Lׅ/hl0;-><init>(Landroid/content/Context;I)V

    .line 189
    .line 190
    .line 191
    iput-object p2, p0, Lׅ/om0;->T:Lׅ/hl0;

    .line 192
    .line 193
    iget-object p1, p0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 194
    .line 195
    iput-object p0, p1, Lׅ/x32;->y:Landroid/view/ViewGroup;

    .line 196
    .line 197
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-static {p1}, Lׅ/jx1;->В(Landroid/content/Context;)Lׅ/ix1;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-interface {p1}, Lׅ/ix1;->A()Lׅ/ix1;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iput-object p1, p0, Lׅ/om0;->M:Lׅ/ix1;

    .line 210
    .line 211
    if-eqz v6, :cond_1

    .line 212
    .line 213
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    iput v3, p0, Lׅ/om0;->c0:I

    .line 218
    .line 219
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    iput v3, p0, Lׅ/om0;->d0:I

    .line 224
    .line 225
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    iput v3, p0, Lׅ/om0;->e0:I

    .line 230
    .line 231
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    iput v3, p0, Lׅ/om0;->f0:I

    .line 236
    .line 237
    :cond_1
    sget-object v3, Lׅ/c40;->c0:Lׅ/av1;

    .line 238
    .line 239
    iget v3, v3, Lׅ/qg0;->А:I

    .line 240
    .line 241
    if-eqz v3, :cond_2

    .line 242
    .line 243
    iget v0, p2, Lׅ/hl0;->F:I

    .line 244
    .line 245
    :cond_2
    iput v0, p0, Lׅ/om0;->u0:I

    .line 246
    .line 247
    iget-object p2, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 248
    .line 249
    if-ne p2, v1, :cond_3

    .line 250
    .line 251
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 252
    .line 253
    .line 254
    move-result p2

    .line 255
    if-eq p2, v2, :cond_3

    .line 256
    .line 257
    invoke-interface {p1, p0}, Lׅ/ix1;->А(Lcom/auris/widget/StateBus;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    iput-object p1, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 269
    .line 270
    :cond_3
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/x32;->у:Lׅ/k32;

    .line 4
    .line 5
    instance-of v0, v0, Lcom/auris/widget/player/list/AASmallTransition;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lׅ/rj0;->g()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    check-cast v0, Lׅ/P;

    .line 22
    .line 23
    iget v0, v0, Lׅ/P;->q:I

    .line 24
    .line 25
    if-eq v0, p1, :cond_0

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    iget-object v1, p0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-virtual/range {v1 .. v7}, Lׅ/x32;->х(ZZZZFF)V

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-super {p0, p1}, Lcom/auris/widget/list/PowerList;->A(I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final D(Lׅ/rj0;ZZZ)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    instance-of v0, p1, Lׅ/P;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/auris/widget/list/PowerList;->x:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lׅ/om0;->W:I

    .line 12
    .line 13
    iget v1, p0, Lׅ/om0;->V:I

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v1, -0x1

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    iget-boolean v1, p0, Lׅ/om0;->a0:Z

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lׅ/om0;->u0(IZ)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lׅ/om0;->t0()V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p0, p1, v0}, Lׅ/om0;->p0(Lׅ/rj0;Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lׅ/om0;->o0(Lׅ/rj0;)V

    .line 33
    .line 34
    .line 35
    invoke-super {p0, p1, p2, p3, p4}, Lcom/auris/widget/list/PowerList;->D(Lׅ/rj0;ZZZ)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1, p4}, Lׅ/ol0;->X(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final E(Lׅ/k32;ZZ)V
    .locals 7

    .line 1
    instance-of v0, p1, Lcom/auris/widget/list/TransType$TransTypeNavigationBase;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/p31;->O:Lׅ/sd;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    const/4 v4, -0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Lׅ/sd;->j()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    move v4, v0

    .line 22
    :goto_0
    iget v0, p0, Lׅ/om0;->S:I

    .line 23
    .line 24
    if-eq v4, v0, :cond_2

    .line 25
    .line 26
    iput v4, p0, Lׅ/om0;->S:I

    .line 27
    .line 28
    iget-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 29
    .line 30
    const v1, 0x7f0d016e

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Lcom/auris/widget/MsgBus;->А(I)V

    .line 34
    .line 35
    .line 36
    if-eqz p3, :cond_1

    .line 37
    .line 38
    or-int/lit8 p2, p2, 0x2

    .line 39
    .line 40
    :cond_1
    move v5, p2

    .line 41
    iget-object v1, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 42
    .line 43
    const v3, 0x7f0d016e

    .line 44
    .line 45
    .line 46
    move-object v2, p0

    .line 47
    move-object v6, p1

    .line 48
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public final F(Lׅ/rj0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lׅ/om0;->p0(Lׅ/rj0;Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lׅ/om0;->o0(Lׅ/rj0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public G()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/auris/widget/list/PowerList;->G()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lׅ/om0;->W:I

    .line 5
    .line 6
    iget v1, p0, Lׅ/om0;->V:I

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-boolean v1, p0, Lׅ/om0;->a0:Z

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lׅ/om0;->u0(IZ)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const v3, 0x7f0d016a

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-interface {v0, v3, v4, v1, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final H()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/yv0;->H()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final I()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auris/widget/list/PowerList;->I()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    const v1, 0x7f0d016a

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/auris/widget/MsgBus;->А(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final I0(Landroid/view/View;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/widget/list/PowerList;->A:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lcom/auris/widget/list/PowerList;->I0(Landroid/view/View;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final L(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x0

    .line 5
    const v2, 0x7f0d0160

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v1, p0

    .line 10
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lcom/auris/widget/list/PowerList;->L(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final M(IIZ)V
    .locals 12

    .line 1
    iget-boolean p2, p0, Lׅ/om0;->h0:Z

    .line 2
    .line 3
    if-eq p3, p2, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const v2, 0x7f0d0162

    .line 10
    .line 11
    .line 12
    move-object v1, p0

    .line 13
    move v3, p3

    .line 14
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-boolean v3, v1, Lׅ/om0;->h0:Z

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v1, p0

    .line 21
    :goto_0
    iget-object v6, v1, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    iget-object p2, v1, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 24
    .line 25
    iget v9, p2, Lׅ/jp1;->B:I

    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    const v8, 0x7f0d0165

    .line 29
    .line 30
    .line 31
    move v10, p1

    .line 32
    move-object v7, v1

    .line 33
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final N(Z)V
    .locals 7

    .line 1
    move-object p1, p0

    .line 2
    check-cast p1, Lcom/auris/audioplayer/list/ListWidget;

    .line 3
    .line 4
    iget-object p1, p1, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 5
    .line 6
    iget-object v0, p1, Lׅ/p31;->O:Lׅ/sd;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p1, Lׅ/p31;->о:Lׅ/sd;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/sd;->t()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    move v4, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, -0x1

    .line 21
    const/4 v4, -0x1

    .line 22
    :goto_0
    iput v4, p0, Lׅ/om0;->i0:I

    .line 23
    .line 24
    iget-object v1, p0, Lׅ/om0;->G:Lcom/auris/widget/MsgBus;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    const v3, 0x7f0d017e

    .line 35
    .line 36
    .line 37
    move-object v2, p0

    .line 38
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final Q()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, v0, Lׅ/ol0;->B:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Lׅ/ol0;->X(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget v0, p0, Lׅ/om0;->S:I

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 21
    .line 22
    iget v0, v0, Lׅ/vj0;->х:F

    .line 23
    .line 24
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const v4, 0x7f0d016d

    .line 31
    .line 32
    .line 33
    move-object v3, p0

    .line 34
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final S()Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/om0;->j0:Landroid/view/WindowInsets;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a()F
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/om0;->T:Lׅ/hl0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/hl0;->W:F

    .line 4
    .line 5
    return v0
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lׅ/om0;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/om0;->k0()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 9
    .line 10
    iget v0, v0, Lׅ/vj0;->x:I

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    iget-object v5, p0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v5, v3, v4, v4, v2}, Lׅ/x32;->A(ZZZF)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    if-eqz v0, :cond_3

    .line 25
    .line 26
    iget-boolean v0, v5, Lׅ/x32;->Х:Z

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v5, v4, v4, v4, v2}, Lׅ/x32;->A(ZZZF)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-virtual {v5, v3, v4, v4, v2}, Lׅ/x32;->A(ZZZF)V

    .line 35
    .line 36
    .line 37
    :cond_3
    :goto_0
    iget v0, p0, Lcom/auris/widget/list/PowerList;->A:I

    .line 38
    .line 39
    if-ne v0, v3, :cond_4

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 42
    .line 43
    invoke-virtual {v0, v4}, Lׅ/jp1;->х(Z)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_4
    const/4 v1, 0x2

    .line 48
    if-ne v0, v1, :cond_7

    .line 49
    .line 50
    if-ne v0, v1, :cond_7

    .line 51
    .line 52
    iget-object v0, p0, Lׅ/om0;->u:Lׅ/nm0;

    .line 53
    .line 54
    if-nez v0, :cond_5

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_5
    invoke-virtual {p0}, Lׅ/om0;->n0()Lׅ/t61;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-nez v0, :cond_6

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_6
    invoke-virtual {v0, v4}, Lׅ/t61;->B(Z)V

    .line 65
    .line 66
    .line 67
    :cond_7
    :goto_1
    return-void
.end method

.method public final c0(Landroid/view/View;)V
    .locals 10

    .line 1
    iget-object v9, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 2
    .line 3
    iget v0, p0, Lׅ/om0;->l0:I

    .line 4
    .line 5
    const/4 v7, -0x1

    .line 6
    if-eq v0, v7, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/yv0;->A:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-virtual {v0, v3}, Landroid/view/View;->setActivated(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    new-instance v0, Lׅ/yv0;

    .line 31
    .line 32
    iget v4, p0, Lׅ/om0;->k0:I

    .line 33
    .line 34
    iget v5, p0, Lׅ/om0;->u0:I

    .line 35
    .line 36
    iget-boolean v3, p0, Lׅ/om0;->m0:Z

    .line 37
    .line 38
    move-object v1, p0

    .line 39
    invoke-direct/range {v0 .. v5}, Lׅ/yv0;-><init>(Lׅ/om0;Landroid/view/View;ZII)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 43
    .line 44
    invoke-virtual {v9}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0, v0}, Lׅ/om0;->o0(Lׅ/rj0;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v9, Lׅ/vj0;->А:Lׅ/ev;

    .line 52
    .line 53
    iget-object v0, v0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lׅ/rj0;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lׅ/om0;->o0(Lׅ/rj0;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-super/range {p0 .. p1}, Lcom/auris/widget/list/PowerList;->c0(Landroid/view/View;)V

    .line 61
    .line 62
    .line 63
    iget v0, p0, Lׅ/om0;->E:I

    .line 64
    .line 65
    if-eq v0, v7, :cond_5

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    instance-of v2, v0, Lׅ/xu0;

    .line 72
    .line 73
    if-eqz v2, :cond_5

    .line 74
    .line 75
    move-object v2, v0

    .line 76
    check-cast v2, Lׅ/xu0;

    .line 77
    .line 78
    iget-object v0, p0, Lׅ/om0;->z:Lׅ/i;

    .line 79
    .line 80
    if-nez v0, :cond_3

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-boolean v3, Lׅ/i;->i:Z

    .line 87
    .line 88
    instance-of v3, v0, Landroid/app/Application;

    .line 89
    .line 90
    if-nez v3, :cond_2

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    :cond_2
    const-string v3, "__AAProvider"

    .line 97
    .line 98
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lׅ/i;

    .line 103
    .line 104
    iput-object v0, p0, Lׅ/om0;->z:Lׅ/i;

    .line 105
    .line 106
    :cond_3
    move-object v5, v0

    .line 107
    iget-object v0, p0, Lׅ/om0;->L:Lcom/auris/widget/StateBus;

    .line 108
    .line 109
    const v3, 0x7f0d008a

    .line 110
    .line 111
    .line 112
    invoke-interface {v0, v3}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Lׅ/ml0;

    .line 117
    .line 118
    if-nez v0, :cond_4

    .line 119
    .line 120
    new-instance v0, Lׅ/ml0;

    .line 121
    .line 122
    invoke-direct {v0}, Lׅ/ml0;-><init>()V

    .line 123
    .line 124
    .line 125
    :cond_4
    move-object v4, v0

    .line 126
    new-instance v0, Lׅ/ol0;

    .line 127
    .line 128
    sget-object v3, Lׅ/c40;->m:Lׅ/xu1;

    .line 129
    .line 130
    iget-boolean v6, v3, Lׅ/ih;->А:Z

    .line 131
    .line 132
    sget-object v3, Lׅ/c40;->i0:Lׅ/xu1;

    .line 133
    .line 134
    iget-boolean v7, v3, Lׅ/ih;->А:Z

    .line 135
    .line 136
    sget-object v3, Lׅ/c40;->h0:Lׅ/xu1;

    .line 137
    .line 138
    iget-boolean v8, v3, Lׅ/ih;->А:Z

    .line 139
    .line 140
    iget v3, p0, Lׅ/om0;->F:I

    .line 141
    .line 142
    move-object v1, p0

    .line 143
    invoke-direct/range {v0 .. v8}, Lׅ/ol0;-><init>(Lׅ/om0;Lׅ/xu0;ILׅ/ml0;Lׅ/i;ZZZ)V

    .line 144
    .line 145
    .line 146
    iput-object v0, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 147
    .line 148
    invoke-virtual {v9}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 149
    .line 150
    .line 151
    const/4 v2, 0x1

    .line 152
    invoke-virtual {v0, v2}, Lׅ/ol0;->X(Z)V

    .line 153
    .line 154
    .line 155
    :cond_5
    return-void
.end method

.method public final d()Z
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 3
    .line 4
    iget-object v0, v0, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/p31;->O:Lׅ/sd;

    .line 7
    .line 8
    const/4 v2, -0x1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/p31;->о:Lׅ/sd;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/sd;->t()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, -0x1

    .line 21
    :goto_0
    if-ne v0, v2, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x1

    .line 26
    return v0
.end method

.method public final g()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/om0;->k0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final getFloatState(I)F
    .locals 2

    .line 1
    const v0, 0x7f0d016d

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lׅ/om0;->S:I

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 13
    .line 14
    iget p1, p1, Lׅ/vj0;->х:F

    .line 15
    .line 16
    return p1

    .line 17
    :cond_0
    return v1
.end method

.method public getIntState(I)I
    .locals 1

    .line 1
    const v0, 0x7f0d016e

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget p1, p0, Lׅ/om0;->S:I

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/auris/widget/list/PowerList;->getIntState(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public getObjectState(I)Ljava/lang/Object;
    .locals 1

    .line 1
    const v0, 0x7f0d016b

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/om0;->q:Lׅ/e72;

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return-object p1
.end method

.method public final getStateMsgBus()Lcom/auris/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStringState(I)Ljava/lang/String;
    .locals 3

    .line 1
    const v0, 0x7f0d0169

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_3

    .line 5
    .line 6
    move-object p1, p0

    .line 7
    check-cast p1, Lcom/auris/audioplayer/list/ListWidget;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 10
    .line 11
    iget-object v0, p1, Lׅ/p31;->о:Lׅ/sd;

    .line 12
    .line 13
    instance-of v1, v0, Lׅ/vo1;

    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    check-cast v0, Lׅ/vo1;

    .line 20
    .line 21
    iget-object p1, v0, Lׅ/vo1;->k:Ljava/lang/String;

    .line 22
    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    return-object v2

    .line 26
    :cond_0
    return-object p1

    .line 27
    :cond_1
    iget-object p1, p1, Lׅ/p31;->O:Lׅ/sd;

    .line 28
    .line 29
    instance-of v0, p1, Lׅ/vo1;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    check-cast p1, Lׅ/vo1;

    .line 34
    .line 35
    iget-object p1, p1, Lׅ/vo1;->k:Ljava/lang/String;

    .line 36
    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    return-object v2

    .line 40
    :cond_2
    return-object p1

    .line 41
    :cond_3
    const/4 p1, 0x0

    .line 42
    return-object p1
.end method

.method public final h(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1}, Lׅ/om0;->p0(Lׅ/rj0;Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/auris/widget/list/PowerList;->Y(I)V

    .line 12
    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lׅ/yv0;->А(Z)V

    .line 21
    .line 22
    .line 23
    :cond_0
    if-nez p1, :cond_1

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const v4, 0x7f0d0161

    .line 30
    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    move-object v3, p0

    .line 34
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final h0(Lׅ/rj0;IIZFF)V
    .locals 6

    .line 1
    invoke-super/range {p0 .. p6}, Lcom/auris/widget/list/PowerList;->h0(Lׅ/rj0;IIZFF)V

    .line 2
    .line 3
    .line 4
    move-object v1, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object v0, p1, Lׅ/om0;->n0:Lׅ/yv0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move v2, p2

    .line 11
    move v3, p3

    .line 12
    move v4, p4

    .line 13
    move v5, p6

    .line 14
    invoke-virtual/range {v0 .. v5}, Lׅ/yv0;->х(Lׅ/rj0;IIZF)V

    .line 15
    .line 16
    .line 17
    :cond_0
    instance-of p2, v1, Lׅ/w62;

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    move-object p2, v1

    .line 22
    check-cast p2, Lׅ/w62;

    .line 23
    .line 24
    iget-object p3, p1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 25
    .line 26
    invoke-virtual {p2, p3}, Lׅ/w62;->f0(Lׅ/vj0;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final i(Lׅ/rj0;Lׅ/rj0;IZ)V
    .locals 7

    .line 1
    if-eq p1, p2, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/vj0;->А:Lׅ/ev;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/f71;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget v4, v0, Lׅ/f71;->x:I

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget v0, v1, Lׅ/yv0;->о:I

    .line 20
    .line 21
    iput v0, v1, Lׅ/yv0;->С:I

    .line 22
    .line 23
    iget v0, v1, Lׅ/yv0;->o:I

    .line 24
    .line 25
    iput v0, v1, Lׅ/yv0;->c:I

    .line 26
    .line 27
    iget v0, v1, Lׅ/yv0;->x:I

    .line 28
    .line 29
    iput v0, v1, Lׅ/yv0;->о:I

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput v0, v1, Lׅ/yv0;->o:I

    .line 33
    .line 34
    instance-of v0, p2, Lׅ/w62;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x0

    .line 40
    move-object v2, p2

    .line 41
    move v3, p3

    .line 42
    invoke-virtual/range {v1 .. v6}, Lׅ/yv0;->х(Lׅ/rj0;IIZF)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v2, p2

    .line 47
    iget p2, v1, Lׅ/yv0;->K:I

    .line 48
    .line 49
    const/4 p3, 0x2

    .line 50
    if-eq p2, p3, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1}, Lׅ/yv0;->A()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move-object v2, p2

    .line 57
    :cond_2
    :goto_0
    if-eq p1, v2, :cond_3

    .line 58
    .line 59
    iget-object p1, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 60
    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    invoke-virtual {p1, p4}, Lׅ/ol0;->X(Z)V

    .line 64
    .line 65
    .line 66
    :cond_3
    return-void
.end method

.method public final k(Lׅ/e4;Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 5
    .line 6
    if-eqz p2, :cond_2

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/p31;->о:Lׅ/sd;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lׅ/sd;->s0(Lׅ/f71;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ne v1, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, v0, Lׅ/p31;->O:Lׅ/sd;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lׅ/sd;->s0(Lׅ/f71;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-ne p1, v2, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object p1, p2, Lׅ/ol0;->P:Lׅ/uu0;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p1, v0}, Lׅ/uu0;->B(Z)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p2, Lׅ/ol0;->р:Lׅ/uu0;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lׅ/uu0;->B(Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v2}, Lׅ/ol0;->X(Z)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method

.method public final k0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/om0;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Lׅ/ax;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast v0, Lׅ/ax;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v2

    .line 20
    :goto_0
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Lׅ/ax;->о()Lׅ/kw0;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    :cond_1
    if-eqz v2, :cond_2

    .line 27
    .line 28
    invoke-virtual {v2}, Lׅ/kw0;->X()V

    .line 29
    .line 30
    .line 31
    :cond_2
    invoke-virtual {p0}, Lׅ/om0;->m0()V

    .line 32
    .line 33
    .line 34
    :cond_3
    return-void
.end method

.method public final l0(Lׅ/x61;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    iget v1, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    iget-object v1, v0, Lׅ/om0;->g0:[I

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v2, -0x1

    .line 15
    aput v2, v1, v7

    .line 16
    .line 17
    const/4 v8, 0x1

    .line 18
    aput v2, v1, v8

    .line 19
    .line 20
    move-object v3, v0

    .line 21
    check-cast v3, Lcom/auris/audioplayer/list/ListWidget;

    .line 22
    .line 23
    iget-object v5, v3, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 24
    .line 25
    iget-object v6, v5, Lׅ/p31;->о:Lׅ/sd;

    .line 26
    .line 27
    if-eqz v6, :cond_1

    .line 28
    .line 29
    iget-object v5, v5, Lׅ/p31;->O:Lׅ/sd;

    .line 30
    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    invoke-virtual {v6, v1}, Lׅ/sd;->n([I)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v5, 0x0

    .line 39
    :goto_0
    iget-boolean v3, v3, Lcom/auris/widget/list/PowerList;->x:Z

    .line 40
    .line 41
    if-eqz v3, :cond_d

    .line 42
    .line 43
    if-eqz v5, :cond_d

    .line 44
    .line 45
    aget v3, v1, v7

    .line 46
    .line 47
    aget v12, v1, v8

    .line 48
    .line 49
    if-ne v12, v2, :cond_2

    .line 50
    .line 51
    goto/16 :goto_1

    .line 52
    .line 53
    :cond_2
    if-eq v3, v2, :cond_d

    .line 54
    .line 55
    if-eqz v3, :cond_d

    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/om0;->n0()Lׅ/t61;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    if-nez v9, :cond_3

    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_3
    invoke-virtual {v9}, Lׅ/t61;->В()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_4

    .line 70
    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :cond_4
    iget-object v1, v9, Lׅ/t61;->X:Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 74
    .line 75
    iget-object v1, v1, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 76
    .line 77
    iget v1, v1, Lׅ/do1;->X:I

    .line 78
    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    goto/16 :goto_1

    .line 82
    .line 83
    :cond_5
    iget-object v1, v4, Lׅ/x61;->A:Landroid/view/View;

    .line 84
    .line 85
    if-nez v1, :cond_6

    .line 86
    .line 87
    goto/16 :goto_1

    .line 88
    .line 89
    :cond_6
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const-string v2, "null cannot be cast to non-null type com.auris.widget.list.PowerList"

    .line 94
    .line 95
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    move-object v2, v1

    .line 99
    check-cast v2, Lcom/auris/widget/list/PowerList;

    .line 100
    .line 101
    iget-object v1, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 102
    .line 103
    invoke-virtual {v1}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    iget-object v1, v3, Lׅ/rj0;->B:Lׅ/u9;

    .line 108
    .line 109
    iget v1, v1, Lׅ/u9;->В:I

    .line 110
    .line 111
    invoke-virtual {v4, v1}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    if-nez v10, :cond_7

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_7
    iget-object v5, v4, Lׅ/x61;->A:Landroid/view/View;

    .line 119
    .line 120
    const/4 v1, 0x0

    .line 121
    iput-object v1, v4, Lׅ/x61;->A:Landroid/view/View;

    .line 122
    .line 123
    if-nez v5, :cond_8

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_8
    new-instance v1, Lׅ/nm0;

    .line 127
    .line 128
    iget-object v6, v0, Lcom/auris/widget/list/PowerList;->y:Lׅ/c81;

    .line 129
    .line 130
    invoke-direct/range {v1 .. v6}, Lׅ/nm0;-><init>(Lcom/auris/widget/list/PowerList;Lׅ/rj0;Lׅ/x61;Landroid/view/View;Lׅ/c81;)V

    .line 131
    .line 132
    .line 133
    iget v3, v4, Lׅ/x61;->В:I

    .line 134
    .line 135
    const/16 v6, -0xa

    .line 136
    .line 137
    if-eq v3, v6, :cond_9

    .line 138
    .line 139
    const/4 v7, 0x1

    .line 140
    :cond_9
    iput-boolean v7, v1, Lׅ/nm0;->y:Z

    .line 141
    .line 142
    iget v4, v4, Lׅ/x61;->А:I

    .line 143
    .line 144
    iput v4, v1, Lׅ/pu;->B:I

    .line 145
    .line 146
    iput v3, v1, Lׅ/pu;->А:I

    .line 147
    .line 148
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    iput v2, v1, Lׅ/pu;->В:I

    .line 153
    .line 154
    iget v11, v10, Lׅ/sj0;->х:I

    .line 155
    .line 156
    instance-of v2, v5, Lׅ/pn1;

    .line 157
    .line 158
    if-eqz v2, :cond_a

    .line 159
    .line 160
    move-object v2, v5

    .line 161
    check-cast v2, Lׅ/pn1;

    .line 162
    .line 163
    check-cast v2, Lcom/auris/widget/base/SceneFastLayout;

    .line 164
    .line 165
    iget-object v2, v2, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 166
    .line 167
    invoke-virtual {v2, v11}, Lׅ/do1;->f(I)Z

    .line 168
    .line 169
    .line 170
    :cond_a
    iget v2, v0, Lׅ/om0;->s:F

    .line 171
    .line 172
    iget-object v3, v0, Lׅ/om0;->y0:Lׅ/xd;

    .line 173
    .line 174
    const v13, 0x7f0d03b8

    .line 175
    .line 176
    .line 177
    const/4 v14, 0x0

    .line 178
    const/4 v15, 0x0

    .line 179
    iget v4, v0, Lׅ/om0;->r:F

    .line 180
    .line 181
    move-object/from16 v18, v1

    .line 182
    .line 183
    move/from16 v17, v2

    .line 184
    .line 185
    move-object/from16 v19, v3

    .line 186
    .line 187
    move/from16 v16, v4

    .line 188
    .line 189
    move-object v10, v5

    .line 190
    invoke-virtual/range {v9 .. v19}, Lׅ/t61;->А(Landroid/view/View;IIIZZFFLjava/lang/Object;Lׅ/xd;)Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    move-object/from16 v2, v18

    .line 195
    .line 196
    if-eqz v1, :cond_c

    .line 197
    .line 198
    iget-object v1, v0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 199
    .line 200
    if-eqz v1, :cond_b

    .line 201
    .line 202
    iget-object v1, v1, Lׅ/yv0;->A:Landroid/view/View;

    .line 203
    .line 204
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    .line 205
    .line 206
    .line 207
    :cond_b
    iput-object v2, v0, Lׅ/om0;->u:Lׅ/nm0;

    .line 208
    .line 209
    const/4 v1, 0x2

    .line 210
    invoke-virtual {v0, v1}, Lcom/auris/widget/list/PowerList;->Y(I)V

    .line 211
    .line 212
    .line 213
    const/16 v1, 0x1f

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Lcom/auris/widget/list/PowerList;->U(I)V

    .line 216
    .line 217
    .line 218
    iget-object v1, v0, Lcom/auris/widget/list/PowerList;->Р:Lׅ/js;

    .line 219
    .line 220
    invoke-virtual {v1}, Lׅ/js;->А()V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :cond_c
    invoke-virtual {v0, v5, v2, v8}, Lׅ/om0;->v0(Landroid/view/View;Lׅ/nm0;Z)V

    .line 225
    .line 226
    .line 227
    :cond_d
    :goto_1
    return-void
.end method

.method public final m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/om0;->m0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/om0;->R:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lׅ/om0;->R:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v1, v0, Lׅ/ax;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Lׅ/ax;

    .line 19
    .line 20
    invoke-interface {v0}, Lׅ/ax;->о()Lׅ/kw0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lׅ/kw0;->у()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final n(IZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->р:Lׅ/hm0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lׅ/hm0;->y(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lcom/auris/widget/list/PowerList;->b0(Lׅ/rj0;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
    iget-object v1, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    const v3, 0x7f0d0168

    .line 24
    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v2, p0

    .line 28
    move v5, p1

    .line 29
    move v4, p2

    .line 30
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final n0()Lׅ/t61;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/om0;->w:Lׅ/t61;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    iget v1, p0, Lׅ/om0;->v:I

    .line 7
    .line 8
    if-eq v1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v1, v0, Lׅ/s61;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    check-cast v0, Lׅ/s61;

    .line 23
    .line 24
    check-cast v0, Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/auris/widget/base/MenuPlaceholderLayout;->v:Lׅ/t61;

    .line 27
    .line 28
    iput-object v0, p0, Lׅ/om0;->w:Lׅ/t61;

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lׅ/om0;->w:Lׅ/t61;

    .line 31
    .line 32
    return-object v0
.end method

.method public final o0(Lׅ/rj0;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/w62;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lׅ/w62;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/w62;->J:Lׅ/sh;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 12
    .line 13
    iput-object v0, p1, Lׅ/sh;->K:Lׅ/zv0;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iput-object v1, v0, Lׅ/om0;->j0:Landroid/view/WindowInsets;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    iput v2, v0, Lׅ/om0;->r0:I

    .line 9
    .line 10
    iget v4, v0, Lׅ/om0;->b0:I

    .line 11
    .line 12
    if-eqz v4, :cond_e

    .line 13
    .line 14
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v6, 0x1d

    .line 17
    .line 18
    const/16 v7, 0x1e

    .line 19
    .line 20
    if-lt v5, v7, :cond_0

    .line 21
    .line 22
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 23
    .line 24
    .line 25
    move-result v8

    .line 26
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 27
    .line 28
    .line 29
    move-result v9

    .line 30
    or-int/2addr v8, v9

    .line 31
    invoke-virtual {v1, v8}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-static {v8}, Lׅ/ug;->у(Landroid/graphics/Insets;)I

    .line 36
    .line 37
    .line 38
    move-result v9

    .line 39
    invoke-static {v8}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 40
    .line 41
    .line 42
    move-result v10

    .line 43
    invoke-static {v8}, Lׅ/ug;->х(Landroid/graphics/Insets;)I

    .line 44
    .line 45
    .line 46
    move-result v11

    .line 47
    invoke-static {v8}, Lׅ/ug;->K(Landroid/graphics/Insets;)I

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    if-ne v5, v6, :cond_1

    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getSystemWindowInsets()Landroid/graphics/Insets;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-static {v8}, Lׅ/ug;->у(Landroid/graphics/Insets;)I

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    invoke-static {v8}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    invoke-static {v8}, Lׅ/ug;->х(Landroid/graphics/Insets;)I

    .line 67
    .line 68
    .line 69
    move-result v11

    .line 70
    invoke-static {v8}, Lׅ/ug;->K(Landroid/graphics/Insets;)I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    :goto_0
    and-int/lit8 v12, v4, 0x1

    .line 92
    .line 93
    if-eqz v12, :cond_2

    .line 94
    .line 95
    sget-object v12, Lׅ/c40;->р:Lׅ/xu1;

    .line 96
    .line 97
    iget-boolean v12, v12, Lׅ/ih;->А:Z

    .line 98
    .line 99
    if-nez v12, :cond_2

    .line 100
    .line 101
    const/4 v12, 0x1

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    const/4 v12, 0x0

    .line 104
    :goto_1
    iget v13, v0, Lׅ/om0;->d0:I

    .line 105
    .line 106
    if-eqz v12, :cond_3

    .line 107
    .line 108
    add-int/2addr v13, v9

    .line 109
    :cond_3
    and-int/lit8 v4, v4, 0x2

    .line 110
    .line 111
    if-eqz v4, :cond_4

    .line 112
    .line 113
    const/4 v4, 0x1

    .line 114
    goto :goto_2

    .line 115
    :cond_4
    const/4 v4, 0x0

    .line 116
    :goto_2
    iget v14, v0, Lׅ/om0;->e0:I

    .line 117
    .line 118
    iget v15, v0, Lׅ/om0;->f0:I

    .line 119
    .line 120
    iget v3, v0, Lׅ/om0;->c0:I

    .line 121
    .line 122
    if-eqz v4, :cond_6

    .line 123
    .line 124
    iput v10, v0, Lׅ/om0;->r0:I

    .line 125
    .line 126
    if-eqz v10, :cond_5

    .line 127
    .line 128
    add-int/2addr v15, v10

    .line 129
    :cond_5
    add-int/2addr v3, v11

    .line 130
    add-int/2addr v14, v8

    .line 131
    :cond_6
    iget-object v8, v0, Lׅ/om0;->T:Lׅ/hl0;

    .line 132
    .line 133
    iget-boolean v10, v8, Lׅ/hl0;->i:Z

    .line 134
    .line 135
    if-eqz v10, :cond_7

    .line 136
    .line 137
    iput v9, v8, Lׅ/hl0;->j:I

    .line 138
    .line 139
    :cond_7
    invoke-virtual {v0, v3, v13, v14, v15}, Landroid/view/View;->setPadding(IIII)V

    .line 140
    .line 141
    .line 142
    if-lt v5, v6, :cond_e

    .line 143
    .line 144
    const/16 v3, 0x1f

    .line 145
    .line 146
    if-lt v5, v3, :cond_9

    .line 147
    .line 148
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemGestures()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    invoke-virtual {v1, v3}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    if-eqz v3, :cond_9

    .line 157
    .line 158
    invoke-static {v3}, Lׅ/ug;->х(Landroid/graphics/Insets;)I

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    invoke-static {v3}, Lׅ/ug;->у(Landroid/graphics/Insets;)I

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    invoke-static {v3}, Lׅ/ug;->K(Landroid/graphics/Insets;)I

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    invoke-static {v3}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    iget-object v10, v0, Lcom/auris/widget/list/PowerList;->m:Landroid/graphics/Rect;

    .line 175
    .line 176
    if-nez v10, :cond_8

    .line 177
    .line 178
    new-instance v10, Landroid/graphics/Rect;

    .line 179
    .line 180
    invoke-direct {v10}, Landroid/graphics/Rect;-><init>()V

    .line 181
    .line 182
    .line 183
    iput-object v10, v0, Lcom/auris/widget/list/PowerList;->m:Landroid/graphics/Rect;

    .line 184
    .line 185
    :cond_8
    invoke-virtual {v10, v6, v8, v9, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 186
    .line 187
    .line 188
    :cond_9
    if-lt v5, v7, :cond_a

    .line 189
    .line 190
    invoke-static {}, Landroid/view/WindowInsets$Type;->mandatorySystemGestures()I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    invoke-virtual {v1, v3}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    goto :goto_3

    .line 199
    :cond_a
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    :goto_3
    if-eqz v3, :cond_e

    .line 204
    .line 205
    if-eqz v12, :cond_b

    .line 206
    .line 207
    invoke-static {v3}, Lׅ/ug;->у(Landroid/graphics/Insets;)I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    goto :goto_4

    .line 212
    :cond_b
    const/4 v5, 0x0

    .line 213
    :goto_4
    if-eqz v4, :cond_c

    .line 214
    .line 215
    invoke-static {v3}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    goto :goto_5

    .line 220
    :cond_c
    const/4 v3, 0x0

    .line 221
    :goto_5
    iget-object v4, v0, Lcom/auris/widget/list/PowerList;->l:Landroid/graphics/Rect;

    .line 222
    .line 223
    if-nez v4, :cond_d

    .line 224
    .line 225
    new-instance v4, Landroid/graphics/Rect;

    .line 226
    .line 227
    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    .line 228
    .line 229
    .line 230
    iput-object v4, v0, Lcom/auris/widget/list/PowerList;->l:Landroid/graphics/Rect;

    .line 231
    .line 232
    :cond_d
    invoke-virtual {v4, v2, v5, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 233
    .line 234
    .line 235
    :cond_e
    invoke-virtual {v0}, Lׅ/om0;->t0()V

    .line 236
    .line 237
    .line 238
    iget-object v3, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 239
    .line 240
    invoke-virtual {v3}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    iget v4, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 245
    .line 246
    const/4 v5, 0x1

    .line 247
    if-ne v4, v5, :cond_f

    .line 248
    .line 249
    const/4 v2, 0x1

    .line 250
    :cond_f
    invoke-virtual {v0, v3, v2}, Lׅ/om0;->p0(Lׅ/rj0;Z)V

    .line 251
    .line 252
    .line 253
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    return-object v1
.end method

.method public onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/om0;->z:Lׅ/i;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-boolean v1, Lׅ/i;->i:Z

    .line 13
    .line 14
    instance-of v1, v0, Landroid/app/Application;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_0
    const-string v1, "__AAProvider"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lׅ/i;

    .line 29
    .line 30
    iput-object v0, p0, Lׅ/om0;->z:Lׅ/i;

    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lׅ/om0;->q:Lׅ/e72;

    .line 33
    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, Lׅ/c22;->А(Landroid/content/Context;)Lׅ/e72;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, Lׅ/om0;->q:Lׅ/e72;

    .line 45
    .line 46
    move-object v2, p0

    .line 47
    check-cast v2, Lcom/auris/audioplayer/list/ListWidget;

    .line 48
    .line 49
    iget-object v2, v2, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const/16 v2, 0xa

    .line 55
    .line 56
    new-array v2, v2, [I

    .line 57
    .line 58
    fill-array-data v2, :array_0

    .line 59
    .line 60
    .line 61
    new-instance v3, Lׅ/vb1;

    .line 62
    .line 63
    invoke-direct {v3, v0, v1}, Lׅ/vb1;-><init>(Landroid/content/Context;Lׅ/e72;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 67
    .line 68
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lׅ/p9;

    .line 72
    .line 73
    invoke-direct {v1, v3, v0, v2}, Lׅ/p9;-><init>(Lׅ/vb1;Ljava/lang/ref/WeakReference;[I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    iget-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 80
    .line 81
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 82
    .line 83
    iget-object v2, p0, Lׅ/om0;->M:Lׅ/ix1;

    .line 84
    .line 85
    if-ne v0, v1, :cond_3

    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    const/4 v1, -0x1

    .line 92
    if-eq v0, v1, :cond_3

    .line 93
    .line 94
    invoke-interface {v2, p0}, Lׅ/ix1;->А(Lcom/auris/widget/StateBus;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-static {v1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iput-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 106
    .line 107
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v1, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 112
    .line 113
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 114
    .line 115
    .line 116
    invoke-static {v0}, Lcom/auris/widget/MsgBusHostHelper;->fromContextOrThrow(Landroid/content/Context;)Lׅ/dw0;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const v3, 0x7f0d015d

    .line 121
    .line 122
    .line 123
    invoke-interface {v1, v3}, Lׅ/dw0;->getMsgBus(I)Lcom/auris/widget/MsgBus;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 128
    .line 129
    .line 130
    iput-object v1, p0, Lׅ/om0;->G:Lcom/auris/widget/MsgBus;

    .line 131
    .line 132
    const v1, 0x7f0d015b

    .line 133
    .line 134
    .line 135
    invoke-interface {v2, v1}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    iput-object v1, p0, Lׅ/om0;->J:Lcom/auris/widget/StateBus;

    .line 140
    .line 141
    sget-object v4, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 142
    .line 143
    if-eq v1, v4, :cond_4

    .line 144
    .line 145
    invoke-interface {v1}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 150
    .line 151
    .line 152
    iput-object v1, p0, Lׅ/om0;->I:Lcom/auris/widget/MsgBus;

    .line 153
    .line 154
    invoke-interface {v2, v3}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    iput-object v1, p0, Lׅ/om0;->L:Lcom/auris/widget/StateBus;

    .line 159
    .line 160
    iget-object v1, p0, Lׅ/om0;->v0:Lׅ/b62;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    sget-boolean v2, Lׅ/ac;->Р:Z

    .line 166
    .line 167
    invoke-static {v0}, Lׅ/uh;->k(Landroid/content/Context;)Lׅ/ac;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iput-object v0, v1, Lׅ/b62;->А:Ljava/lang/Object;

    .line 172
    .line 173
    return-void

    .line 174
    :cond_4
    new-instance v0, Ljava/lang/AssertionError;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 177
    .line 178
    .line 179
    throw v0

    .line 180
    nop

    .line 181
    :array_0
    .array-data 4
        0x7f0d0140
        0x20
        0x7f0d0141
        0x4
        0x7f040070
        0x2
        0x7f0d0143
        0x2
        0x7f040064
        0xc
    .end array-data
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 3

    .line 1
    const p1, 0x7f0d017b

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/om0;->b()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const p1, 0x7f0d016f

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne p2, p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v1, v1}, Lׅ/jp1;->у(ZZ)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    const p1, 0x7f0d0170

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-ne p2, p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0, v2, v1}, Lׅ/jp1;->у(ZZ)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    const p1, 0x7f0d03b2

    .line 33
    .line 34
    .line 35
    if-ne p2, p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0}, Lׅ/jp1;->K()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    const p1, 0x7f0d0171

    .line 42
    .line 43
    .line 44
    if-ne p2, p1, :cond_5

    .line 45
    .line 46
    iget p1, p0, Lcom/auris/widget/list/PowerList;->A:I

    .line 47
    .line 48
    if-nez p1, :cond_4

    .line 49
    .line 50
    invoke-static {v0}, Lׅ/jp1;->B(Lׅ/jp1;)Z

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_4
    if-ne p1, v1, :cond_17

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lׅ/jp1;->х(Z)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_5
    const p1, 0x7f0d0172

    .line 61
    .line 62
    .line 63
    if-ne p2, p1, :cond_8

    .line 64
    .line 65
    if-eqz p3, :cond_7

    .line 66
    .line 67
    if-eq p3, v1, :cond_6

    .line 68
    .line 69
    goto/16 :goto_3

    .line 70
    .line 71
    :cond_6
    iget p1, p0, Lcom/auris/widget/list/PowerList;->A:I

    .line 72
    .line 73
    if-nez p1, :cond_17

    .line 74
    .line 75
    invoke-static {v0}, Lׅ/jp1;->B(Lׅ/jp1;)Z

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_7
    iget p1, p0, Lcom/auris/widget/list/PowerList;->A:I

    .line 80
    .line 81
    if-ne p1, v1, :cond_17

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lׅ/jp1;->х(Z)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_8
    const p1, 0x7f0d017d

    .line 88
    .line 89
    .line 90
    if-ne p2, p1, :cond_9

    .line 91
    .line 92
    iget p1, p0, Lcom/auris/widget/list/PowerList;->A:I

    .line 93
    .line 94
    if-ne p1, v1, :cond_17

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Lׅ/jp1;->х(Z)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_9
    const p1, 0x7f0d0174

    .line 101
    .line 102
    .line 103
    if-ne p2, p1, :cond_a

    .line 104
    .line 105
    instance-of p1, p5, Ljava/lang/String;

    .line 106
    .line 107
    if-eqz p1, :cond_17

    .line 108
    .line 109
    check-cast p5, Ljava/lang/String;

    .line 110
    .line 111
    move-object p1, p0

    .line 112
    check-cast p1, Lcom/auris/audioplayer/list/ListWidget;

    .line 113
    .line 114
    iget-object p1, p1, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 115
    .line 116
    iget-object p1, p1, Lׅ/p31;->о:Lׅ/sd;

    .line 117
    .line 118
    instance-of p2, p1, Lׅ/vo1;

    .line 119
    .line 120
    if-eqz p2, :cond_17

    .line 121
    .line 122
    check-cast p1, Lׅ/vo1;

    .line 123
    .line 124
    invoke-virtual {p1, p5}, Lׅ/vo1;->X0(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_a
    const p1, 0x7f0d053b

    .line 129
    .line 130
    .line 131
    if-ne p2, p1, :cond_c

    .line 132
    .line 133
    const/high16 p1, 0x10000000

    .line 134
    .line 135
    and-int/2addr p1, p4

    .line 136
    if-eqz p1, :cond_b

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_b
    const/4 v1, 0x0

    .line 140
    :goto_0
    iput p3, p0, Lׅ/om0;->W:I

    .line 141
    .line 142
    iput-boolean v1, p0, Lׅ/om0;->a0:Z

    .line 143
    .line 144
    invoke-virtual {p0, p3, v1}, Lׅ/om0;->u0(IZ)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_c
    const p1, 0x7f0d017c

    .line 149
    .line 150
    .line 151
    if-ne p2, p1, :cond_e

    .line 152
    .line 153
    iget-object p1, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 154
    .line 155
    if-eqz p1, :cond_17

    .line 156
    .line 157
    iput p3, p1, Lׅ/ol0;->X:I

    .line 158
    .line 159
    if-lez p4, :cond_d

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_d
    const/4 v1, 0x0

    .line 163
    :goto_1
    invoke-virtual {p1, v1}, Lׅ/ol0;->X(Z)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_e
    const p1, 0x7f0d005c

    .line 168
    .line 169
    .line 170
    if-eq p2, p1, :cond_16

    .line 171
    .line 172
    const p1, 0x7f0d04e7

    .line 173
    .line 174
    .line 175
    if-ne p2, p1, :cond_f

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_f
    const p1, 0x7f0d0173

    .line 179
    .line 180
    .line 181
    if-ne p2, p1, :cond_10

    .line 182
    .line 183
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_17

    .line 188
    .line 189
    move-object p1, p0

    .line 190
    check-cast p1, Lcom/auris/audioplayer/list/ListWidget;

    .line 191
    .line 192
    iget-object p1, p1, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 193
    .line 194
    invoke-virtual {p1, v2}, Lׅ/p31;->X(Z)Z

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_10
    const p1, 0x7f0d0231

    .line 199
    .line 200
    .line 201
    if-ne p2, p1, :cond_14

    .line 202
    .line 203
    if-eqz p3, :cond_13

    .line 204
    .line 205
    if-eq p3, v1, :cond_12

    .line 206
    .line 207
    const/4 p1, 0x2

    .line 208
    if-eq p3, p1, :cond_11

    .line 209
    .line 210
    iget-object p1, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 211
    .line 212
    if-eqz p1, :cond_17

    .line 213
    .line 214
    invoke-virtual {p1}, Lׅ/yv0;->A()V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_11
    invoke-virtual {p0, v2}, Lׅ/om0;->x(Z)V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_12
    invoke-virtual {p0, v1}, Lׅ/om0;->x(Z)V

    .line 223
    .line 224
    .line 225
    return-void

    .line 226
    :cond_13
    iget-object p1, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 227
    .line 228
    if-eqz p1, :cond_17

    .line 229
    .line 230
    invoke-virtual {p1}, Lׅ/yv0;->A()V

    .line 231
    .line 232
    .line 233
    return-void

    .line 234
    :cond_14
    const p1, 0x7f0d050e

    .line 235
    .line 236
    .line 237
    if-ne p2, p1, :cond_17

    .line 238
    .line 239
    if-ne p3, v1, :cond_15

    .line 240
    .line 241
    iget p1, p0, Lcom/auris/widget/list/PowerList;->О:I

    .line 242
    .line 243
    and-int/2addr p1, v1

    .line 244
    if-nez p1, :cond_17

    .line 245
    .line 246
    iput-boolean v1, p0, Lׅ/om0;->w0:Z

    .line 247
    .line 248
    invoke-virtual {p0, v1}, Lcom/auris/widget/list/PowerList;->U(I)V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :cond_15
    iget-boolean p1, p0, Lׅ/om0;->w0:Z

    .line 253
    .line 254
    if-eqz p1, :cond_17

    .line 255
    .line 256
    invoke-virtual {p0, v1}, Lcom/auris/widget/list/PowerList;->f0(I)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p0}, Lcom/auris/widget/list/PowerList;->f()V

    .line 260
    .line 261
    .line 262
    return-void

    .line 263
    :cond_16
    :goto_2
    iget-object p1, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 264
    .line 265
    if-eqz p1, :cond_17

    .line 266
    .line 267
    iget-object p2, p1, Lׅ/ol0;->P:Lׅ/uu0;

    .line 268
    .line 269
    invoke-virtual {p2, v1}, Lׅ/uu0;->B(Z)V

    .line 270
    .line 271
    .line 272
    iput-boolean v2, p1, Lׅ/ol0;->О:Z

    .line 273
    .line 274
    const/4 p2, 0x0

    .line 275
    iput-object p2, p1, Lׅ/ol0;->O:Ljava/lang/String;

    .line 276
    .line 277
    iput-object p2, p1, Lׅ/ol0;->о:Lׅ/wu0;

    .line 278
    .line 279
    invoke-virtual {p1, v1}, Lׅ/ol0;->B(Z)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p1, v1}, Lׅ/ol0;->X(Z)V

    .line 283
    .line 284
    .line 285
    :cond_17
    :goto_3
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/om0;->v0:Lׅ/b62;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/b62;->А:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/ac;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/b62;->B:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lׅ/ac;->х(Lׅ/yb;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lׅ/om0;->G:Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 22
    .line 23
    iput-object v0, p0, Lׅ/om0;->G:Lcom/auris/widget/MsgBus;

    .line 24
    .line 25
    iget-object v1, p0, Lׅ/om0;->I:Lcom/auris/widget/MsgBus;

    .line 26
    .line 27
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lׅ/om0;->I:Lcom/auris/widget/MsgBus;

    .line 31
    .line 32
    iget-object v1, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 33
    .line 34
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lׅ/om0;->M:Lׅ/ix1;

    .line 38
    .line 39
    invoke-interface {v1, p0}, Lׅ/ix1;->В(Lcom/auris/widget/StateBus;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 43
    .line 44
    invoke-super {p0}, Lcom/auris/widget/list/PowerList;->onDetachedFromWindow()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final p0(Lׅ/rj0;Z)V
    .locals 3

    .line 1
    instance-of v0, p1, Lׅ/w62;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lׅ/w62;

    .line 6
    .line 7
    iget v0, p0, Lׅ/om0;->o0:I

    .line 8
    .line 9
    iget v1, p0, Lׅ/om0;->s0:I

    .line 10
    .line 11
    iget v2, p0, Lׅ/om0;->u0:I

    .line 12
    .line 13
    add-int/2addr v2, v0

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    :cond_0
    iput v2, p1, Lׅ/h0;->d:I

    .line 24
    .line 25
    iput v0, p1, Lׅ/w62;->w:I

    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final q(Z)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/om0;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/om0;->k0()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lׅ/om0;->h0:Z

    .line 10
    .line 11
    invoke-super {p0, p1}, Lcom/auris/widget/list/PowerList;->q(Z)V

    .line 12
    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const v3, 0x7f0d0161

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v2, p0

    .line 25
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final r(Z)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lׅ/yv0;->А(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lׅ/om0;->G:Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    iget v1, p0, Lׅ/om0;->i0:I

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    const v4, 0x7f0d017f

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v4, v1, v2, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget p1, p0, Lׅ/om0;->s0:I

    .line 27
    .line 28
    iget v1, p0, Lׅ/om0;->o0:I

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 31
    .line 32
    if-le p1, v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    instance-of v1, p1, Lׅ/h0;

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    check-cast p1, Lׅ/h0;

    .line 43
    .line 44
    iput-boolean v0, p1, Lׅ/h0;->h:Z

    .line 45
    .line 46
    :cond_2
    invoke-virtual {v2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p0, p1, v0}, Lׅ/om0;->p0(Lׅ/rj0;Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public s(Lׅ/x61;Landroid/view/View;)Z
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auris/widget/list/PowerList;->s(Lׅ/x61;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const v1, 0x7f0d0021

    .line 12
    .line 13
    .line 14
    if-ne p2, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lׅ/om0;->l0(Lׅ/x61;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    return v0
.end method

.method public t(Lׅ/x61;Landroid/view/View;)Z
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auris/widget/list/PowerList;->t(Lׅ/x61;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const v1, 0x7f0d0021

    .line 12
    .line 13
    .line 14
    if-ne p2, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lׅ/om0;->l0(Lׅ/x61;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    return v0
.end method

.method public final t0()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/c40;->j0:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 4
    .line 5
    iget v1, p0, Lׅ/om0;->p0:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lׅ/om0;->q0:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v1

    .line 13
    :goto_0
    iget v2, p0, Lׅ/om0;->r0:I

    .line 14
    .line 15
    add-int/2addr v0, v2

    .line 16
    iput v0, p0, Lׅ/om0;->o0:I

    .line 17
    .line 18
    add-int/2addr v1, v2

    .line 19
    iget v2, p0, Lׅ/om0;->t0:I

    .line 20
    .line 21
    add-int/2addr v1, v2

    .line 22
    iput v1, p0, Lׅ/om0;->s0:I

    .line 23
    .line 24
    iget-object v1, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iput v0, v1, Lׅ/yv0;->C:I

    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final u0(IZ)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const v2, 0xf000

    .line 6
    .line 7
    .line 8
    and-int/2addr v2, v1

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const/16 v3, 0x2000

    .line 12
    .line 13
    if-eq v2, v3, :cond_0

    .line 14
    .line 15
    const/16 v3, 0x1000

    .line 16
    .line 17
    if-ne v2, v3, :cond_6

    .line 18
    .line 19
    :cond_0
    and-int/lit8 v2, v1, 0xf

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    if-eq v2, v3, :cond_1

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    if-eq v2, v4, :cond_1

    .line 28
    .line 29
    goto/16 :goto_0

    .line 30
    .line 31
    :cond_1
    iget-object v2, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 32
    .line 33
    invoke-virtual {v2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v0}, Lcom/auris/widget/list/PowerList;->M0()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_6

    .line 42
    .line 43
    instance-of v5, v4, Lׅ/P;

    .line 44
    .line 45
    if-eqz v5, :cond_6

    .line 46
    .line 47
    check-cast v4, Lׅ/P;

    .line 48
    .line 49
    iget v4, v4, Lׅ/P;->v:I

    .line 50
    .line 51
    if-eq v4, v1, :cond_6

    .line 52
    .line 53
    iget-object v7, v0, Lׅ/om0;->U:Lcom/auris/widget/player/list/AASmallTransition;

    .line 54
    .line 55
    iget v4, v2, Lׅ/vj0;->x:I

    .line 56
    .line 57
    iget v14, v0, Lׅ/om0;->t:F

    .line 58
    .line 59
    const/4 v15, 0x0

    .line 60
    iget-object v5, v0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 61
    .line 62
    if-nez v4, :cond_3

    .line 63
    .line 64
    if-nez v7, :cond_2

    .line 65
    .line 66
    new-instance v7, Lcom/auris/widget/player/list/AASmallTransition;

    .line 67
    .line 68
    invoke-direct {v7}, Lcom/auris/widget/player/list/AASmallTransition;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v7, v0, Lׅ/om0;->U:Lcom/auris/widget/player/list/AASmallTransition;

    .line 72
    .line 73
    :cond_2
    iput v1, v7, Lcom/auris/widget/player/list/AASmallTransition;->A:I

    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    const-class v17, Lcom/auris/widget/player/list/AASmallTransition;

    .line 79
    .line 80
    const/16 v19, 0x0

    .line 81
    .line 82
    const/16 v20, -0x1

    .line 83
    .line 84
    const/16 v21, -0x1

    .line 85
    .line 86
    const/16 v22, 0x0

    .line 87
    .line 88
    const/16 v23, 0x1

    .line 89
    .line 90
    const/16 v24, 0x0

    .line 91
    .line 92
    move-object/from16 v16, v5

    .line 93
    .line 94
    move-object/from16 v18, v7

    .line 95
    .line 96
    invoke-virtual/range {v16 .. v24}, Lׅ/x32;->X(Ljava/lang/Class;Lׅ/k32;Lׅ/l22;IIZZLcom/auris/audioplayer/widget/Navbar;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_6

    .line 101
    .line 102
    iput v1, v0, Lׅ/om0;->V:I

    .line 103
    .line 104
    xor-int/lit8 v1, p2, 0x1

    .line 105
    .line 106
    invoke-virtual {v5, v3, v1, v15, v14}, Lׅ/x32;->A(ZZZF)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_3
    if-eqz v7, :cond_6

    .line 111
    .line 112
    iget-object v4, v5, Lׅ/x32;->у:Lׅ/k32;

    .line 113
    .line 114
    if-ne v4, v7, :cond_6

    .line 115
    .line 116
    iget v4, v7, Lcom/auris/widget/player/list/AASmallTransition;->A:I

    .line 117
    .line 118
    if-ne v4, v1, :cond_4

    .line 119
    .line 120
    iput v1, v0, Lׅ/om0;->V:I

    .line 121
    .line 122
    xor-int/lit8 v1, p2, 0x1

    .line 123
    .line 124
    iget v2, v2, Lׅ/vj0;->х:F

    .line 125
    .line 126
    mul-float v14, v14, v2

    .line 127
    .line 128
    invoke-virtual {v5, v3, v1, v15, v14}, Lׅ/x32;->A(ZZZF)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_4
    iget v4, v7, Lcom/auris/widget/player/list/AASmallTransition;->X:I

    .line 133
    .line 134
    if-ne v4, v1, :cond_5

    .line 135
    .line 136
    const/high16 v4, 0x3f800000    # 1.0f

    .line 137
    .line 138
    iget v2, v2, Lׅ/vj0;->х:F

    .line 139
    .line 140
    sub-float/2addr v4, v2

    .line 141
    iput v1, v0, Lׅ/om0;->V:I

    .line 142
    .line 143
    xor-int/lit8 v1, p2, 0x1

    .line 144
    .line 145
    mul-float v14, v14, v4

    .line 146
    .line 147
    invoke-virtual {v5, v15, v1, v15, v14}, Lׅ/x32;->A(ZZZF)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_5
    const/16 v21, 0x0

    .line 152
    .line 153
    const/16 v22, 0x0

    .line 154
    .line 155
    const/16 v17, 0x1

    .line 156
    .line 157
    const/16 v18, 0x0

    .line 158
    .line 159
    const/16 v19, 0x1

    .line 160
    .line 161
    const/16 v20, 0x0

    .line 162
    .line 163
    move-object/from16 v16, v5

    .line 164
    .line 165
    invoke-virtual/range {v16 .. v22}, Lׅ/x32;->х(ZZZZFF)V

    .line 166
    .line 167
    .line 168
    iput v1, v7, Lcom/auris/widget/player/list/AASmallTransition;->A:I

    .line 169
    .line 170
    const/4 v13, 0x0

    .line 171
    const-class v6, Lcom/auris/widget/player/list/AASmallTransition;

    .line 172
    .line 173
    const/4 v8, 0x0

    .line 174
    const/4 v9, -0x1

    .line 175
    const/4 v10, -0x1

    .line 176
    const/4 v11, 0x0

    .line 177
    const/4 v12, 0x1

    .line 178
    invoke-virtual/range {v5 .. v13}, Lׅ/x32;->X(Ljava/lang/Class;Lׅ/k32;Lׅ/l22;IIZZLcom/auris/audioplayer/widget/Navbar;)Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eqz v2, :cond_6

    .line 183
    .line 184
    iput v1, v0, Lׅ/om0;->V:I

    .line 185
    .line 186
    xor-int/lit8 v1, p2, 0x1

    .line 187
    .line 188
    invoke-virtual {v5, v3, v1, v15, v14}, Lׅ/x32;->A(ZZZF)V

    .line 189
    .line 190
    .line 191
    :cond_6
    :goto_0
    return-void
.end method

.method public final v0(Landroid/view/View;Lׅ/nm0;Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/om0;->u:Lׅ/nm0;

    .line 2
    .line 3
    if-eq p2, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p2, Lׅ/nm0;->X:Landroid/view/View;

    .line 7
    .line 8
    iget-object v1, p2, Lׅ/nm0;->х:Lׅ/rj0;

    .line 9
    .line 10
    if-eq v0, p1, :cond_1

    .line 11
    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    iget-object v2, p2, Lׅ/nm0;->A:Lcom/auris/widget/list/PowerList;

    .line 14
    .line 15
    iget-object p1, v1, Lׅ/rj0;->B:Lׅ/u9;

    .line 16
    .line 17
    iget p1, p1, Lׅ/u9;->В:I

    .line 18
    .line 19
    new-instance v0, Lׅ/sj0;

    .line 20
    .line 21
    invoke-direct {v0}, Lׅ/sj0;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v4, p2, Lׅ/nm0;->X:Landroid/view/View;

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    if-eqz p3, :cond_2

    .line 28
    .line 29
    instance-of p3, v4, Lׅ/m61;

    .line 30
    .line 31
    if-eqz p3, :cond_2

    .line 32
    .line 33
    move-object p3, v4

    .line 34
    check-cast p3, Lׅ/m61;

    .line 35
    .line 36
    invoke-interface {p3, v8}, Lׅ/m61;->О(I)V

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-static {v4}, Lׅ/t72;->х(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    const-string v3, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 47
    .line 48
    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast p3, Landroid/view/ViewGroup;

    .line 52
    .line 53
    invoke-virtual {p3, v4}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    iget p3, p2, Lׅ/pu;->B:I

    .line 57
    .line 58
    iget v3, p2, Lׅ/pu;->А:I

    .line 59
    .line 60
    invoke-static {v1, p3, v3, v0}, Lׅ/yu0;->n(Lׅ/rj0;IILׅ/sj0;)Z

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    if-eqz p3, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Lׅ/sj0;->A()Z

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    if-nez p3, :cond_3

    .line 71
    .line 72
    iget v3, p2, Lׅ/pu;->B:I

    .line 73
    .line 74
    iget v5, p2, Lׅ/pu;->А:I

    .line 75
    .line 76
    iget v6, p2, Lׅ/pu;->В:I

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    invoke-static/range {v1 .. v7}, Lׅ/yu0;->s(Lׅ/rj0;Lcom/auris/widget/list/PowerList;ILandroid/view/View;IIZ)Lׅ/x61;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    if-eqz p3, :cond_3

    .line 84
    .line 85
    invoke-virtual {p3, p1}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1, v0}, Lׅ/sj0;->В(Lׅ/sj0;)V

    .line 90
    .line 91
    .line 92
    const p3, 0xfffff

    .line 93
    .line 94
    .line 95
    iput p3, p1, Lׅ/sj0;->K:I

    .line 96
    .line 97
    :cond_3
    invoke-static {v4}, Lׅ/t72;->A(Landroid/view/View;)V

    .line 98
    .line 99
    .line 100
    iget-object p1, p2, Lׅ/nm0;->x:Lׅ/c81;

    .line 101
    .line 102
    invoke-virtual {p0, p1}, Lcom/auris/widget/list/PowerList;->a0(Lׅ/c81;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, v2, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 106
    .line 107
    const/4 p3, 0x1

    .line 108
    invoke-virtual {p1, v8, p3}, Lׅ/vj0;->р(ZZ)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lcom/auris/widget/list/PowerList;->y:Lׅ/c81;

    .line 115
    .line 116
    instance-of p3, p1, Lׅ/j0;

    .line 117
    .line 118
    if-eqz p3, :cond_4

    .line 119
    .line 120
    check-cast p1, Lׅ/j0;

    .line 121
    .line 122
    iget-object p1, p1, Lׅ/j0;->B:Lׅ/w71;

    .line 123
    .line 124
    invoke-static {p1}, Lׅ/su0;->Х(Lׅ/w71;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    iget-boolean p1, p2, Lׅ/nm0;->y:Z

    .line 128
    .line 129
    const/4 p2, 0x0

    .line 130
    if-eqz p1, :cond_7

    .line 131
    .line 132
    iget-object p1, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 133
    .line 134
    invoke-virtual {p1}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    instance-of p3, p1, Lׅ/h0;

    .line 139
    .line 140
    if-eqz p3, :cond_7

    .line 141
    .line 142
    check-cast p1, Lׅ/h0;

    .line 143
    .line 144
    iget-object p1, p1, Lׅ/h0;->O:Lׅ/el;

    .line 145
    .line 146
    if-eqz p1, :cond_7

    .line 147
    .line 148
    iget-object p3, p1, Lׅ/el;->Р:Lׅ/x61;

    .line 149
    .line 150
    if-eqz p3, :cond_5

    .line 151
    .line 152
    iget-object p3, p3, Lׅ/x61;->A:Landroid/view/View;

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_5
    move-object p3, p2

    .line 156
    :goto_1
    if-eqz p3, :cond_7

    .line 157
    .line 158
    iget-object v0, p1, Lׅ/el;->O:Lׅ/К;

    .line 159
    .line 160
    if-nez v0, :cond_6

    .line 161
    .line 162
    new-instance v0, Lׅ/К;

    .line 163
    .line 164
    invoke-direct {v0, p2}, Lׅ/К;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 165
    .line 166
    .line 167
    iput-object v0, p1, Lׅ/el;->O:Lׅ/К;

    .line 168
    .line 169
    :goto_2
    move-object v1, v0

    .line 170
    goto :goto_3

    .line 171
    :cond_6
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 172
    .line 173
    .line 174
    goto :goto_2

    .line 175
    :goto_3
    iput-object p3, v1, Lׅ/К;->р:Ljava/lang/Object;

    .line 176
    .line 177
    invoke-virtual {p3}, Landroid/view/View;->getAlpha()F

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    float-to-double v5, p1

    .line 182
    const-wide/16 v2, 0x96

    .line 183
    .line 184
    const/4 v4, 0x1

    .line 185
    invoke-virtual/range {v1 .. v6}, Lׅ/h5;->y(JZD)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    :cond_7
    iput-object p2, p0, Lׅ/om0;->u:Lׅ/nm0;

    .line 192
    .line 193
    const/16 p1, 0x1f

    .line 194
    .line 195
    invoke-virtual {p0, p1}, Lcom/auris/widget/list/PowerList;->f0(I)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v8}, Lcom/auris/widget/list/PowerList;->Y(I)V

    .line 199
    .line 200
    .line 201
    iget-object p1, p0, Lcom/auris/widget/list/PowerList;->Р:Lׅ/js;

    .line 202
    .line 203
    invoke-virtual {p1}, Lׅ/js;->A()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/auris/widget/list/PowerList;->f()V

    .line 207
    .line 208
    .line 209
    return-void
.end method

.method public final w(Lׅ/x61;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget v0, p1, Lׅ/x61;->В:I

    .line 7
    .line 8
    if-gez v0, :cond_4

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget v1, p1, Lׅ/x61;->В:I

    .line 19
    .line 20
    const/16 v2, -0xa

    .line 21
    .line 22
    const/4 v3, -0x2

    .line 23
    if-eq v1, v2, :cond_1

    .line 24
    .line 25
    if-eq v1, v3, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v1, v0, Lׅ/p31;->о:Lׅ/sd;

    .line 29
    .line 30
    instance-of v2, v1, Lׅ/fp0;

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    check-cast v1, Lׅ/fp0;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    iget v1, p1, Lׅ/x61;->В:I

    .line 40
    .line 41
    if-ne v1, v3, :cond_2

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v0, p1}, Lׅ/p31;->K(Lׅ/x61;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget-object p1, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 48
    .line 49
    instance-of v0, p1, Lׅ/i5;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    check-cast p1, Lׅ/i5;

    .line 54
    .line 55
    invoke-interface {p1}, Lׅ/i5;->Y()V

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_1
    return-void

    .line 59
    :cond_4
    invoke-super {p0, p1}, Lcom/auris/widget/list/PowerList;->w(Lׅ/x61;)V

    .line 60
    .line 61
    .line 62
    move-object v0, p0

    .line 63
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 64
    .line 65
    iget-object v0, v0, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Lׅ/p31;->K(Lׅ/x61;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final x(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/yv0;->x(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final z(Lׅ/x61;)V
    .locals 5

    .line 1
    iget-object v0, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p1, Lׅ/x61;->В:I

    .line 7
    .line 8
    if-gez v0, :cond_1

    .line 9
    .line 10
    move-object p1, p0

    .line 11
    check-cast p1, Lcom/auris/audioplayer/list/ListWidget;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-super {p0, p1}, Lcom/auris/widget/list/PowerList;->z(Lׅ/x61;)V

    .line 20
    .line 21
    .line 22
    move-object v0, p0

    .line 23
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 26
    .line 27
    iget-object v1, v0, Lׅ/p31;->A:Lcom/auris/audioplayer/list/ListWidget;

    .line 28
    .line 29
    iget-object v2, v0, Lׅ/p31;->o:Lׅ/С;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/p31;->о:Lׅ/sd;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-ne v0, v2, :cond_3

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    iget-object v0, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 39
    .line 40
    instance-of v4, v0, Lׅ/i5;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    check-cast v0, Lׅ/i5;

    .line 45
    .line 46
    invoke-interface {v0}, Lׅ/i5;->Y()V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object v0, v2, Lׅ/sd;->р:Lׅ/rj0;

    .line 50
    .line 51
    move-object v2, v0

    .line 52
    check-cast v2, Lׅ/P;

    .line 53
    .line 54
    iget v2, v2, Lׅ/P;->q:I

    .line 55
    .line 56
    iget v4, p1, Lׅ/x61;->В:I

    .line 57
    .line 58
    if-ne v2, v4, :cond_6

    .line 59
    .line 60
    check-cast v0, Lׅ/P;

    .line 61
    .line 62
    iget v0, v0, Lׅ/P;->n:F

    .line 63
    .line 64
    const v2, 0x3c23d70a    # 0.01f

    .line 65
    .line 66
    .line 67
    cmpg-float v2, v0, v2

    .line 68
    .line 69
    if-gez v2, :cond_6

    .line 70
    .line 71
    const v2, -0x43dc28f6    # -0.01f

    .line 72
    .line 73
    .line 74
    cmpl-float v0, v0, v2

    .line 75
    .line 76
    if-lez v0, :cond_6

    .line 77
    .line 78
    invoke-static {v1, v3}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, p1}, Lׅ/om0;->l0(Lׅ/x61;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    iget v0, v1, Lcom/auris/widget/list/PowerList;->A:I

    .line 86
    .line 87
    const/4 v2, 0x1

    .line 88
    if-eq v0, v2, :cond_4

    .line 89
    .line 90
    if-nez v0, :cond_6

    .line 91
    .line 92
    :cond_4
    iget-object v0, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 93
    .line 94
    instance-of v4, v0, Lׅ/i5;

    .line 95
    .line 96
    if-eqz v4, :cond_5

    .line 97
    .line 98
    check-cast v0, Lׅ/i5;

    .line 99
    .line 100
    invoke-interface {v0}, Lׅ/i5;->w0()V

    .line 101
    .line 102
    .line 103
    :cond_5
    iget-object v0, v1, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 104
    .line 105
    invoke-virtual {v0, p1, v3, v2, v2}, Lׅ/jp1;->A(Lׅ/x61;ZZZ)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_6

    .line 110
    .line 111
    invoke-static {v1, v3}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 112
    .line 113
    .line 114
    :cond_6
    :goto_0
    return-void
.end method

.method public final К(Lׅ/x61;)Z
    .locals 12

    .line 1
    iget v0, p1, Lׅ/x61;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/auris/widget/list/PowerList;->О:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, -0x21

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lcom/auris/widget/list/PowerList;->A:I

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    if-eq v0, v2, :cond_1

    .line 18
    .line 19
    :cond_0
    move-object v7, p0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v3, p0, Lcom/auris/widget/list/PowerList;->y:Lׅ/c81;

    .line 28
    .line 29
    iget v4, p1, Lׅ/x61;->В:I

    .line 30
    .line 31
    instance-of v5, v0, Lׅ/ax;

    .line 32
    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    instance-of v5, v3, Lׅ/m22;

    .line 36
    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    move-object v5, v0

    .line 40
    check-cast v5, Lׅ/ax;

    .line 41
    .line 42
    invoke-interface {v5}, Lׅ/ax;->о()Lׅ/kw0;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    iget v5, p1, Lׅ/x61;->А:I

    .line 47
    .line 48
    invoke-static {v0, v5, v4}, Lׅ/yu0;->Н(Lׅ/rj0;II)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    move-object v9, v3

    .line 55
    check-cast v9, Lׅ/m22;

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const v3, 0x7f0c0024

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    iget-object v11, p0, Lׅ/om0;->x0:Lׅ/yf0;

    .line 69
    .line 70
    move-object v7, p0

    .line 71
    move-object v8, p1

    .line 72
    invoke-virtual/range {v6 .. v11}, Lׅ/kw0;->А(Lcom/auris/widget/list/PowerList;Lׅ/x61;Lׅ/m22;ILׅ/cx;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_2

    .line 77
    .line 78
    invoke-static {p0, v1}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 79
    .line 80
    .line 81
    const/16 p1, 0x29

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Lcom/auris/widget/list/PowerList;->U(I)V

    .line 84
    .line 85
    .line 86
    iget-object p1, v7, Lcom/auris/widget/list/PowerList;->Р:Lׅ/js;

    .line 87
    .line 88
    invoke-virtual {p1}, Lׅ/js;->А()V

    .line 89
    .line 90
    .line 91
    iput-boolean v2, v7, Lׅ/om0;->Q:Z

    .line 92
    .line 93
    return v2

    .line 94
    :cond_2
    :goto_0
    return v1
.end method

.method public final Н(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lׅ/w62;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    check-cast v0, Lׅ/w62;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {v0}, Lׅ/rj0;->g()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v3, v0, Lׅ/w62;->J:Lׅ/sh;

    .line 30
    .line 31
    if-nez v3, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v3, v3, Lׅ/sh;->X:Lׅ/x61;

    .line 35
    .line 36
    iget-object v0, v0, Lׅ/rj0;->B:Lׅ/u9;

    .line 37
    .line 38
    iget v0, v0, Lׅ/u9;->В:I

    .line 39
    .line 40
    invoke-virtual {v3, v0}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/sj0;->A()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget v3, v0, Lׅ/sj0;->B:I

    .line 54
    .line 55
    int-to-float v3, v3

    .line 56
    cmpl-float v3, p1, v3

    .line 57
    .line 58
    if-ltz v3, :cond_3

    .line 59
    .line 60
    iget v3, v0, Lׅ/sj0;->A:I

    .line 61
    .line 62
    int-to-float v3, v3

    .line 63
    cmpg-float p1, p1, v3

    .line 64
    .line 65
    if-gtz p1, :cond_3

    .line 66
    .line 67
    iget p1, v0, Lׅ/sj0;->В:I

    .line 68
    .line 69
    int-to-float p1, p1

    .line 70
    cmpl-float p1, v1, p1

    .line 71
    .line 72
    if-ltz p1, :cond_3

    .line 73
    .line 74
    iget p1, v0, Lׅ/sj0;->А:I

    .line 75
    .line 76
    int-to-float p1, p1

    .line 77
    cmpg-float p1, v1, p1

    .line 78
    .line 79
    if-gtz p1, :cond_3

    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    return p1

    .line 83
    :cond_3
    :goto_0
    return v2
.end method

.method public С(ZZZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auris/widget/list/PowerList;->С(ZZZ)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lׅ/om0;->n0:Lׅ/yv0;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget p1, p2, Lׅ/yv0;->С:I

    .line 11
    .line 12
    iput p1, p2, Lׅ/yv0;->о:I

    .line 13
    .line 14
    iget p1, p2, Lׅ/yv0;->c:I

    .line 15
    .line 16
    iput p1, p2, Lׅ/yv0;->o:I

    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, Lׅ/om0;->D:Lׅ/ol0;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    iget-object p2, p0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 23
    .line 24
    invoke-virtual {p2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p3}, Lׅ/ol0;->X(Z)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final с()F
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/om0;->T:Lׅ/hl0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/hl0;->Y:F

    .line 4
    .line 5
    return v0
.end method
