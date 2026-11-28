.class public abstract LO3/u;
.super Landroidx/media3/exoplayer/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO3/u$a;,
        LO3/u$c;,
        LO3/u$b;
    }
.end annotation


# static fields
.field public static final j1:[B


# instance fields
.field public A0:Z

.field public B0:Z

.field public C0:J

.field public D0:Z

.field public E0:J

.field public F0:I

.field public G0:I

.field public H0:Ljava/nio/ByteBuffer;

.field public I0:Z

.field public J0:Z

.field public K0:Z

.field public L0:Z

.field public M0:Z

.field public N0:I

.field public O0:I

.field public P0:I

.field public Q0:Z

.field public R0:Z

.field public S0:Z

.field public T0:J

.field public final U:Landroid/content/Context;

.field public U0:Z

.field public final V:LO3/o$b;

.field public V0:Z

.field public final W:LI/W;

.field public W0:Z

.field public final X:F

.field public X0:Z

.field public final Y:LH3/f;

.field public Y0:LI3/k;

.field public final Z:LH3/f;

.field public Z0:LI3/e;

.field public final a0:LH3/f;

.field public a1:LO3/u$c;

.field public final b0:LO3/h;

.field public b1:J

.field public final c0:Landroid/media/MediaCodec$BufferInfo;

.field public c1:Z

.field public final d0:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "LO3/u$c;",
            ">;"
        }
    .end annotation
.end field

.field public d1:Z

.field public final e0:LK3/S;

.field public e1:Z

.field public final f0:Ljava/util/concurrent/atomic/AtomicInteger;

.field public f1:J

.field public g0:Lz3/r;

.field public g1:LI3/b;

.field public h0:Lz3/r;

.field public h1:LI3/b;

.field public i0:Landroidx/media3/exoplayer/drm/f;

.field public i1:LUf/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/L<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public j0:Landroidx/media3/exoplayer/drm/f;

.field public k0:Landroidx/media3/exoplayer/j$a;

.field public l0:Landroid/media/MediaCrypto;

.field public final m0:J

.field public n0:F

.field public o0:F

.field public p0:LO3/o;

.field public q0:Lz3/r;

.field public r0:Landroid/media/MediaFormat;

.field public s0:Z

.field public t0:F

.field public u0:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "LO3/r;",
            ">;"
        }
    .end annotation
.end field

.field public v0:LO3/u$a;

.field public w0:LO3/r;

.field public x0:Z

.field public y0:Z

.field public z0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x26

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LO3/u;->j1:[B

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x1t
        0x67t
        0x42t
        -0x40t
        0xbt
        -0x26t
        0x25t
        -0x70t
        0x0t
        0x0t
        0x1t
        0x68t
        -0x32t
        0xft
        0x13t
        0x20t
        0x0t
        0x0t
        0x1t
        0x65t
        -0x78t
        -0x7ct
        0xdt
        -0x32t
        0x71t
        0x18t
        -0x60t
        0x0t
        0x2ft
        -0x41t
        0x1ct
        0x31t
        -0x3dt
        0x27t
        0x5dt
        0x78t
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;ILO3/o$b;F)V
    .locals 2

    .line 1
    sget-object v0, LO3/v;->o:LI/W;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/a;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LO3/u;->U:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p3, p0, LO3/u;->V:LO3/o$b;

    .line 13
    .line 14
    iput-object v0, p0, LO3/u;->W:LI/W;

    .line 15
    .line 16
    iput p4, p0, LO3/u;->X:F

    .line 17
    .line 18
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LO3/u;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    new-instance p1, LH3/f;

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {p1, p2}, LH3/f;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LO3/u;->Y:LH3/f;

    .line 32
    .line 33
    new-instance p1, LH3/f;

    .line 34
    .line 35
    invoke-direct {p1, p2}, LH3/f;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LO3/u;->Z:LH3/f;

    .line 39
    .line 40
    new-instance p1, LH3/f;

    .line 41
    .line 42
    const/4 p3, 0x2

    .line 43
    invoke-direct {p1, p3}, LH3/f;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, LO3/u;->a0:LH3/f;

    .line 47
    .line 48
    new-instance p1, LO3/h;

    .line 49
    .line 50
    invoke-direct {p1, p3}, LH3/f;-><init>(I)V

    .line 51
    .line 52
    .line 53
    const/16 p4, 0x20

    .line 54
    .line 55
    iput p4, p1, LO3/h;->l:I

    .line 56
    .line 57
    iput-object p1, p0, LO3/u;->b0:LO3/h;

    .line 58
    .line 59
    new-instance p4, Landroid/media/MediaCodec$BufferInfo;

    .line 60
    .line 61
    invoke-direct {p4}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p4, p0, LO3/u;->c0:Landroid/media/MediaCodec$BufferInfo;

    .line 65
    .line 66
    const/high16 p4, 0x3f800000    # 1.0f

    .line 67
    .line 68
    iput p4, p0, LO3/u;->n0:F

    .line 69
    .line 70
    iput p4, p0, LO3/u;->o0:F

    .line 71
    .line 72
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    iput-wide v0, p0, LO3/u;->m0:J

    .line 78
    .line 79
    new-instance p4, Ljava/util/ArrayDeque;

    .line 80
    .line 81
    invoke-direct {p4}, Ljava/util/ArrayDeque;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object p4, p0, LO3/u;->d0:Ljava/util/ArrayDeque;

    .line 85
    .line 86
    sget-object p4, LO3/u$c;->g:LO3/u$c;

    .line 87
    .line 88
    iput-object p4, p0, LO3/u;->a1:LO3/u$c;

    .line 89
    .line 90
    invoke-virtual {p1, p2}, LH3/f;->o(I)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 94
    .line 95
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 96
    .line 97
    .line 98
    move-result-object p4

    .line 99
    invoke-virtual {p1, p4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 100
    .line 101
    .line 102
    new-instance p1, LK3/S;

    .line 103
    .line 104
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 105
    .line 106
    .line 107
    sget-object p4, LA3/l;->a:Ljava/nio/ByteBuffer;

    .line 108
    .line 109
    iput-object p4, p1, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 110
    .line 111
    iput p2, p1, LK3/S;->c:I

    .line 112
    .line 113
    iput p3, p1, LK3/S;->b:I

    .line 114
    .line 115
    iput-object p1, p0, LO3/u;->e0:LK3/S;

    .line 116
    .line 117
    const/high16 p1, -0x40800000    # -1.0f

    .line 118
    .line 119
    iput p1, p0, LO3/u;->t0:F

    .line 120
    .line 121
    iput p2, p0, LO3/u;->N0:I

    .line 122
    .line 123
    const/4 p1, -0x1

    .line 124
    iput p1, p0, LO3/u;->F0:I

    .line 125
    .line 126
    iput p1, p0, LO3/u;->G0:I

    .line 127
    .line 128
    iput-wide v0, p0, LO3/u;->E0:J

    .line 129
    .line 130
    iput-wide v0, p0, LO3/u;->T0:J

    .line 131
    .line 132
    iput-wide v0, p0, LO3/u;->b1:J

    .line 133
    .line 134
    iput-wide v0, p0, LO3/u;->C0:J

    .line 135
    .line 136
    iput p2, p0, LO3/u;->O0:I

    .line 137
    .line 138
    iput p2, p0, LO3/u;->P0:I

    .line 139
    .line 140
    new-instance p1, LI3/e;

    .line 141
    .line 142
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object p1, p0, LO3/u;->Z0:LI3/e;

    .line 146
    .line 147
    iput-boolean p2, p0, LO3/u;->e1:Z

    .line 148
    .line 149
    const-wide/16 p1, 0x0

    .line 150
    .line 151
    iput-wide p1, p0, LO3/u;->f1:J

    .line 152
    .line 153
    sget p1, LUf/L;->c:I

    .line 154
    .line 155
    sget-object p1, LUf/o0;->k:LUf/o0;

    .line 156
    .line 157
    iput-object p1, p0, LO3/u;->i1:LUf/L;

    .line 158
    .line 159
    sget-object p1, LI3/b;->b:LI3/b;

    .line 160
    .line 161
    iput-object p1, p0, LO3/u;->g1:LI3/b;

    .line 162
    .line 163
    iput-object p1, p0, LO3/u;->h1:LI3/b;

    .line 164
    .line 165
    return-void
.end method


# virtual methods
.method public final A(JJ)Z
    .locals 24
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LO3/u;->V0:Z

    .line 4
    .line 5
    const/4 v15, 0x1

    .line 6
    xor-int/2addr v1, v15

    .line 7
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, LO3/u;->b0:LO3/h;

    .line 11
    .line 12
    invoke-virtual {v1}, LO3/h;->r()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    iget-object v6, v1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    iget v7, v0, LO3/u;->G0:I

    .line 21
    .line 22
    iget v9, v1, LO3/h;->k:I

    .line 23
    .line 24
    iget-wide v10, v1, LH3/f;->f:J

    .line 25
    .line 26
    iget-wide v12, v0, Landroidx/media3/exoplayer/a;->x:J

    .line 27
    .line 28
    iget-wide v3, v1, LO3/h;->j:J

    .line 29
    .line 30
    invoke-virtual {v0, v12, v13, v3, v4}, LO3/u;->S(JJ)Z

    .line 31
    .line 32
    .line 33
    move-result v12

    .line 34
    const/4 v5, 0x4

    .line 35
    invoke-virtual {v1, v5}, LH3/a;->e(I)Z

    .line 36
    .line 37
    .line 38
    move-result v13

    .line 39
    iget-object v14, v0, LO3/u;->h0:Lz3/r;

    .line 40
    .line 41
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move v3, v5

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v8, 0x0

    .line 47
    move-wide/from16 v3, p3

    .line 48
    .line 49
    move-object v15, v1

    .line 50
    move-wide/from16 v1, p1

    .line 51
    .line 52
    invoke-virtual/range {v0 .. v14}, LO3/u;->h0(JJLO3/o;Ljava/nio/ByteBuffer;IIIJZZLz3/r;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    iget-wide v1, v15, LO3/h;->j:J

    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, LO3/u;->d0(J)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v15}, LO3/h;->g()V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 v2, 0x0

    .line 68
    goto/16 :goto_12

    .line 69
    .line 70
    :cond_1
    move-object v15, v1

    .line 71
    :goto_0
    iget-boolean v1, v0, LO3/u;->U0:Z

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    const/4 v1, 0x1

    .line 76
    iput-boolean v1, v0, LO3/u;->V0:Z

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    return v2

    .line 80
    :cond_2
    const/4 v2, 0x0

    .line 81
    iget-boolean v1, v0, LO3/u;->K0:Z

    .line 82
    .line 83
    iget-object v3, v0, LO3/u;->a0:LH3/f;

    .line 84
    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    invoke-virtual {v15, v3}, LO3/h;->q(LH3/f;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 92
    .line 93
    .line 94
    iput-boolean v2, v0, LO3/u;->K0:Z

    .line 95
    .line 96
    :cond_3
    iget-boolean v1, v0, LO3/u;->L0:Z

    .line 97
    .line 98
    if-eqz v1, :cond_6

    .line 99
    .line 100
    invoke-virtual {v15}, LO3/h;->r()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    :cond_4
    :goto_1
    const/16 v16, 0x1

    .line 107
    .line 108
    goto/16 :goto_13

    .line 109
    .line 110
    :cond_5
    iput-boolean v2, v0, LO3/u;->J0:Z

    .line 111
    .line 112
    invoke-virtual {v0}, LO3/u;->l0()V

    .line 113
    .line 114
    .line 115
    iput-boolean v2, v0, LO3/u;->L0:Z

    .line 116
    .line 117
    invoke-virtual {v0}, LO3/u;->T()V

    .line 118
    .line 119
    .line 120
    iget-boolean v1, v0, LO3/u;->J0:Z

    .line 121
    .line 122
    if-nez v1, :cond_6

    .line 123
    .line 124
    goto/16 :goto_12

    .line 125
    .line 126
    :cond_6
    iget-boolean v1, v0, LO3/u;->U0:Z

    .line 127
    .line 128
    const/16 v16, 0x1

    .line 129
    .line 130
    xor-int/lit8 v1, v1, 0x1

    .line 131
    .line 132
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v1, v0, Landroidx/media3/exoplayer/a;->c:LI3/b0;

    .line 136
    .line 137
    invoke-virtual {v1}, LI3/b0;->a()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3}, LH3/f;->g()V

    .line 141
    .line 142
    .line 143
    :goto_2
    invoke-virtual {v3}, LH3/f;->g()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1, v3, v2}, Landroidx/media3/exoplayer/a;->y(LI3/b0;LH3/f;I)I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    const/4 v5, -0x5

    .line 151
    if-eq v4, v5, :cond_20

    .line 152
    .line 153
    const/4 v5, -0x4

    .line 154
    if-eq v4, v5, :cond_8

    .line 155
    .line 156
    const/4 v1, -0x3

    .line 157
    if-ne v4, v1, :cond_7

    .line 158
    .line 159
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a;->hasReadStreamToEnd()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_21

    .line 164
    .line 165
    invoke-virtual {v0}, LO3/u;->O()LO3/u$c;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    iget-wide v3, v0, LO3/u;->T0:J

    .line 170
    .line 171
    iput-wide v3, v1, LO3/u$c;->f:J

    .line 172
    .line 173
    goto/16 :goto_11

    .line 174
    .line 175
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 176
    .line 177
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 178
    .line 179
    .line 180
    throw v0

    .line 181
    :cond_8
    const/4 v5, 0x4

    .line 182
    invoke-virtual {v3, v5}, LH3/a;->e(I)Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-eqz v4, :cond_9

    .line 187
    .line 188
    const/4 v4, 0x1

    .line 189
    iput-boolean v4, v0, LO3/u;->U0:Z

    .line 190
    .line 191
    invoke-virtual {v0}, LO3/u;->O()LO3/u$c;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    iget-wide v3, v0, LO3/u;->T0:J

    .line 196
    .line 197
    iput-wide v3, v1, LO3/u$c;->f:J

    .line 198
    .line 199
    goto/16 :goto_11

    .line 200
    .line 201
    :cond_9
    iget-wide v6, v0, LO3/u;->T0:J

    .line 202
    .line 203
    iget-wide v8, v3, LH3/f;->f:J

    .line 204
    .line 205
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 206
    .line 207
    .line 208
    move-result-wide v6

    .line 209
    iput-wide v6, v0, LO3/u;->T0:J

    .line 210
    .line 211
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a;->hasReadStreamToEnd()Z

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    if-nez v4, :cond_a

    .line 216
    .line 217
    iget-object v4, v0, LO3/u;->Z:LH3/f;

    .line 218
    .line 219
    const/high16 v6, 0x20000000

    .line 220
    .line 221
    invoke-virtual {v4, v6}, LH3/a;->e(I)Z

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    if-eqz v4, :cond_b

    .line 226
    .line 227
    :cond_a
    invoke-virtual {v0}, LO3/u;->O()LO3/u$c;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    iget-wide v6, v0, LO3/u;->T0:J

    .line 232
    .line 233
    iput-wide v6, v4, LO3/u$c;->f:J

    .line 234
    .line 235
    :cond_b
    iget-boolean v4, v0, LO3/u;->W0:Z

    .line 236
    .line 237
    const/16 v6, 0xff

    .line 238
    .line 239
    const/4 v7, 0x0

    .line 240
    const-string v8, "audio/opus"

    .line 241
    .line 242
    if-eqz v4, :cond_d

    .line 243
    .line 244
    iget-object v4, v0, LO3/u;->g0:Lz3/r;

    .line 245
    .line 246
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 247
    .line 248
    .line 249
    iput-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 250
    .line 251
    iget-object v4, v4, Lz3/r;->o:Ljava/lang/String;

    .line 252
    .line 253
    invoke-static {v4, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    if-eqz v4, :cond_c

    .line 258
    .line 259
    iget-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 260
    .line 261
    iget-object v4, v4, Lz3/r;->r:Ljava/util/List;

    .line 262
    .line 263
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 264
    .line 265
    .line 266
    move-result v4

    .line 267
    if-nez v4, :cond_c

    .line 268
    .line 269
    iget-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 270
    .line 271
    iget-object v4, v4, Lz3/r;->r:Ljava/util/List;

    .line 272
    .line 273
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    check-cast v4, [B

    .line 278
    .line 279
    const/16 v9, 0xb

    .line 280
    .line 281
    aget-byte v9, v4, v9

    .line 282
    .line 283
    and-int/2addr v9, v6

    .line 284
    shl-int/lit8 v9, v9, 0x8

    .line 285
    .line 286
    const/16 v10, 0xa

    .line 287
    .line 288
    aget-byte v4, v4, v10

    .line 289
    .line 290
    and-int/2addr v4, v6

    .line 291
    or-int/2addr v4, v9

    .line 292
    iget-object v9, v0, LO3/u;->h0:Lz3/r;

    .line 293
    .line 294
    invoke-virtual {v9}, Lz3/r;->a()Lz3/r$a;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    iput v4, v9, Lz3/r$a;->I:I

    .line 299
    .line 300
    new-instance v4, Lz3/r;

    .line 301
    .line 302
    invoke-direct {v4, v9}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 303
    .line 304
    .line 305
    iput-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 306
    .line 307
    :cond_c
    iget-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 308
    .line 309
    invoke-virtual {v0, v4, v7}, LO3/u;->b0(Lz3/r;Landroid/media/MediaFormat;)V

    .line 310
    .line 311
    .line 312
    iput-boolean v2, v0, LO3/u;->W0:Z

    .line 313
    .line 314
    :cond_d
    invoke-virtual {v3}, LH3/f;->p()V

    .line 315
    .line 316
    .line 317
    iget-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 318
    .line 319
    if-eqz v4, :cond_1c

    .line 320
    .line 321
    iget-object v4, v4, Lz3/r;->o:Ljava/lang/String;

    .line 322
    .line 323
    invoke-static {v4, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    if-eqz v4, :cond_1c

    .line 328
    .line 329
    const/high16 v4, 0x10000000

    .line 330
    .line 331
    invoke-virtual {v3, v4}, LH3/a;->e(I)Z

    .line 332
    .line 333
    .line 334
    move-result v4

    .line 335
    if-eqz v4, :cond_e

    .line 336
    .line 337
    iget-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 338
    .line 339
    iput-object v4, v3, LH3/f;->b:Lz3/r;

    .line 340
    .line 341
    invoke-virtual {v0, v3}, LO3/u;->Q(LH3/f;)V

    .line 342
    .line 343
    .line 344
    :cond_e
    iget-wide v8, v0, Landroidx/media3/exoplayer/a;->x:J

    .line 345
    .line 346
    iget-wide v10, v3, LH3/f;->f:J

    .line 347
    .line 348
    sub-long/2addr v8, v10

    .line 349
    const-wide/32 v10, 0x13880

    .line 350
    .line 351
    .line 352
    cmp-long v4, v8, v10

    .line 353
    .line 354
    if-gtz v4, :cond_1c

    .line 355
    .line 356
    iget-object v4, v0, LO3/u;->h0:Lz3/r;

    .line 357
    .line 358
    iget-object v4, v4, Lz3/r;->r:Ljava/util/List;

    .line 359
    .line 360
    iget-object v8, v0, LO3/u;->e0:LK3/S;

    .line 361
    .line 362
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    .line 364
    .line 365
    iget-object v9, v3, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 366
    .line 367
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 368
    .line 369
    .line 370
    iget-object v9, v3, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 371
    .line 372
    invoke-virtual {v9}, Ljava/nio/Buffer;->limit()I

    .line 373
    .line 374
    .line 375
    move-result v9

    .line 376
    iget-object v10, v3, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 377
    .line 378
    invoke-virtual {v10}, Ljava/nio/Buffer;->position()I

    .line 379
    .line 380
    .line 381
    move-result v10

    .line 382
    sub-int/2addr v9, v10

    .line 383
    if-nez v9, :cond_f

    .line 384
    .line 385
    goto/16 :goto_e

    .line 386
    .line 387
    :cond_f
    iget v9, v8, LK3/S;->b:I

    .line 388
    .line 389
    const/4 v10, 0x2

    .line 390
    if-ne v9, v10, :cond_11

    .line 391
    .line 392
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 393
    .line 394
    .line 395
    move-result v9

    .line 396
    const/4 v11, 0x1

    .line 397
    if-eq v9, v11, :cond_10

    .line 398
    .line 399
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 400
    .line 401
    .line 402
    move-result v9

    .line 403
    const/4 v11, 0x3

    .line 404
    if-ne v9, v11, :cond_11

    .line 405
    .line 406
    :cond_10
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v4

    .line 410
    move-object v7, v4

    .line 411
    check-cast v7, [B

    .line 412
    .line 413
    :cond_11
    iget-object v4, v3, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 414
    .line 415
    invoke-virtual {v4}, Ljava/nio/Buffer;->position()I

    .line 416
    .line 417
    .line 418
    move-result v9

    .line 419
    invoke-virtual {v4}, Ljava/nio/Buffer;->limit()I

    .line 420
    .line 421
    .line 422
    move-result v11

    .line 423
    sub-int v12, v11, v9

    .line 424
    .line 425
    add-int/lit16 v13, v12, 0xff

    .line 426
    .line 427
    div-int/2addr v13, v6

    .line 428
    add-int/lit8 v14, v13, 0x1b

    .line 429
    .line 430
    add-int/2addr v14, v12

    .line 431
    iget v5, v8, LK3/S;->b:I

    .line 432
    .line 433
    if-ne v5, v10, :cond_13

    .line 434
    .line 435
    if-eqz v7, :cond_12

    .line 436
    .line 437
    array-length v5, v7

    .line 438
    add-int/lit8 v5, v5, 0x1c

    .line 439
    .line 440
    goto :goto_3

    .line 441
    :cond_12
    const/16 v5, 0x2f

    .line 442
    .line 443
    :goto_3
    add-int/lit8 v17, v5, 0x2c

    .line 444
    .line 445
    add-int v14, v17, v14

    .line 446
    .line 447
    goto :goto_4

    .line 448
    :cond_13
    move v5, v2

    .line 449
    :goto_4
    iget-object v6, v8, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 450
    .line 451
    invoke-virtual {v6}, Ljava/nio/Buffer;->capacity()I

    .line 452
    .line 453
    .line 454
    move-result v6

    .line 455
    if-ge v6, v14, :cond_14

    .line 456
    .line 457
    invoke-static {v14}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 458
    .line 459
    .line 460
    move-result-object v6

    .line 461
    sget-object v14, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 462
    .line 463
    invoke-virtual {v6, v14}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    iput-object v6, v8, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 468
    .line 469
    goto :goto_5

    .line 470
    :cond_14
    iget-object v6, v8, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 471
    .line 472
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 473
    .line 474
    .line 475
    :goto_5
    iget-object v6, v8, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 476
    .line 477
    iget v14, v8, LK3/S;->b:I

    .line 478
    .line 479
    const/16 v2, 0x16

    .line 480
    .line 481
    if-ne v14, v10, :cond_16

    .line 482
    .line 483
    if-eqz v7, :cond_15

    .line 484
    .line 485
    const-wide/16 v18, 0x0

    .line 486
    .line 487
    const/16 v17, 0x0

    .line 488
    .line 489
    const/16 v21, 0x1

    .line 490
    .line 491
    const/16 v22, 0x1

    .line 492
    .line 493
    move-object/from16 v20, v6

    .line 494
    .line 495
    invoke-static/range {v17 .. v22}, LK3/S;->a(IJLjava/nio/ByteBuffer;IZ)V

    .line 496
    .line 497
    .line 498
    array-length v14, v7

    .line 499
    move/from16 p4, v11

    .line 500
    .line 501
    int-to-long v10, v14

    .line 502
    invoke-static {v10, v11}, LW/K;->c(J)B

    .line 503
    .line 504
    .line 505
    move-result v10

    .line 506
    invoke-virtual {v6, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    .line 513
    .line 514
    .line 515
    move-result-object v10

    .line 516
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 517
    .line 518
    .line 519
    move-result v11

    .line 520
    array-length v14, v7

    .line 521
    add-int/lit8 v14, v14, 0x1c

    .line 522
    .line 523
    move/from16 v23, v5

    .line 524
    .line 525
    const/4 v5, 0x0

    .line 526
    invoke-static {v10, v11, v14, v5}, LC3/d0;->o([BIII)I

    .line 527
    .line 528
    .line 529
    move-result v10

    .line 530
    invoke-virtual {v6, v2, v10}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 531
    .line 532
    .line 533
    array-length v5, v7

    .line 534
    add-int/lit8 v5, v5, 0x1c

    .line 535
    .line 536
    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 537
    .line 538
    .line 539
    goto :goto_6

    .line 540
    :cond_15
    move/from16 v23, v5

    .line 541
    .line 542
    move/from16 p4, v11

    .line 543
    .line 544
    sget-object v5, LK3/S;->d:[B

    .line 545
    .line 546
    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 547
    .line 548
    .line 549
    :goto_6
    sget-object v5, LK3/S;->e:[B

    .line 550
    .line 551
    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 552
    .line 553
    .line 554
    :goto_7
    const/4 v5, 0x0

    .line 555
    goto :goto_8

    .line 556
    :cond_16
    move/from16 v23, v5

    .line 557
    .line 558
    move/from16 p4, v11

    .line 559
    .line 560
    goto :goto_7

    .line 561
    :goto_8
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 562
    .line 563
    .line 564
    move-result v7

    .line 565
    invoke-virtual {v4}, Ljava/nio/Buffer;->limit()I

    .line 566
    .line 567
    .line 568
    move-result v5

    .line 569
    const/4 v11, 0x1

    .line 570
    if-le v5, v11, :cond_17

    .line 571
    .line 572
    invoke-virtual {v4, v11}, Ljava/nio/ByteBuffer;->get(I)B

    .line 573
    .line 574
    .line 575
    move-result v5

    .line 576
    goto :goto_9

    .line 577
    :cond_17
    const/4 v5, 0x0

    .line 578
    :goto_9
    invoke-static {v7, v5}, LNj/K;->f(BB)J

    .line 579
    .line 580
    .line 581
    move-result-wide v10

    .line 582
    const-wide/32 v17, 0xbb80

    .line 583
    .line 584
    .line 585
    mul-long v10, v10, v17

    .line 586
    .line 587
    const-wide/32 v17, 0xf4240

    .line 588
    .line 589
    .line 590
    div-long v10, v10, v17

    .line 591
    .line 592
    long-to-int v5, v10

    .line 593
    iget v7, v8, LK3/S;->c:I

    .line 594
    .line 595
    add-int/2addr v7, v5

    .line 596
    iput v7, v8, LK3/S;->c:I

    .line 597
    .line 598
    int-to-long v10, v7

    .line 599
    iget v5, v8, LK3/S;->b:I

    .line 600
    .line 601
    const/16 v22, 0x0

    .line 602
    .line 603
    move/from16 v17, v5

    .line 604
    .line 605
    move-object/from16 v20, v6

    .line 606
    .line 607
    move-wide/from16 v18, v10

    .line 608
    .line 609
    move/from16 v21, v13

    .line 610
    .line 611
    invoke-static/range {v17 .. v22}, LK3/S;->a(IJLjava/nio/ByteBuffer;IZ)V

    .line 612
    .line 613
    .line 614
    const/4 v5, 0x0

    .line 615
    :goto_a
    if-ge v5, v13, :cond_19

    .line 616
    .line 617
    const/16 v7, 0xff

    .line 618
    .line 619
    if-lt v12, v7, :cond_18

    .line 620
    .line 621
    const/4 v10, -0x1

    .line 622
    invoke-virtual {v6, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 623
    .line 624
    .line 625
    add-int/lit16 v10, v12, -0xff

    .line 626
    .line 627
    move v12, v10

    .line 628
    goto :goto_b

    .line 629
    :cond_18
    int-to-byte v10, v12

    .line 630
    invoke-virtual {v6, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 631
    .line 632
    .line 633
    const/4 v12, 0x0

    .line 634
    :goto_b
    add-int/lit8 v5, v5, 0x1

    .line 635
    .line 636
    goto :goto_a

    .line 637
    :cond_19
    move/from16 v5, p4

    .line 638
    .line 639
    :goto_c
    if-ge v9, v5, :cond_1a

    .line 640
    .line 641
    invoke-virtual {v4, v9}, Ljava/nio/ByteBuffer;->get(I)B

    .line 642
    .line 643
    .line 644
    move-result v7

    .line 645
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 646
    .line 647
    .line 648
    add-int/lit8 v9, v9, 0x1

    .line 649
    .line 650
    goto :goto_c

    .line 651
    :cond_1a
    invoke-virtual {v4}, Ljava/nio/Buffer;->limit()I

    .line 652
    .line 653
    .line 654
    move-result v5

    .line 655
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 656
    .line 657
    .line 658
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 659
    .line 660
    .line 661
    iget v4, v8, LK3/S;->b:I

    .line 662
    .line 663
    const/4 v5, 0x2

    .line 664
    if-ne v4, v5, :cond_1b

    .line 665
    .line 666
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 671
    .line 672
    .line 673
    move-result v4

    .line 674
    add-int v4, v4, v23

    .line 675
    .line 676
    add-int/lit8 v4, v4, 0x2c

    .line 677
    .line 678
    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    .line 679
    .line 680
    .line 681
    move-result v5

    .line 682
    invoke-virtual {v6}, Ljava/nio/Buffer;->position()I

    .line 683
    .line 684
    .line 685
    move-result v7

    .line 686
    sub-int/2addr v5, v7

    .line 687
    const/4 v7, 0x0

    .line 688
    invoke-static {v2, v4, v5, v7}, LC3/d0;->o([BIII)I

    .line 689
    .line 690
    .line 691
    move-result v2

    .line 692
    add-int/lit8 v5, v23, 0x42

    .line 693
    .line 694
    invoke-virtual {v6, v5, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 695
    .line 696
    .line 697
    goto :goto_d

    .line 698
    :cond_1b
    const/4 v7, 0x0

    .line 699
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    .line 700
    .line 701
    .line 702
    move-result-object v4

    .line 703
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 704
    .line 705
    .line 706
    move-result v5

    .line 707
    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    .line 708
    .line 709
    .line 710
    move-result v9

    .line 711
    invoke-virtual {v6}, Ljava/nio/Buffer;->position()I

    .line 712
    .line 713
    .line 714
    move-result v10

    .line 715
    sub-int/2addr v9, v10

    .line 716
    invoke-static {v4, v5, v9, v7}, LC3/d0;->o([BIII)I

    .line 717
    .line 718
    .line 719
    move-result v4

    .line 720
    invoke-virtual {v6, v2, v4}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 721
    .line 722
    .line 723
    :goto_d
    iget v2, v8, LK3/S;->b:I

    .line 724
    .line 725
    const/16 v16, 0x1

    .line 726
    .line 727
    add-int/lit8 v2, v2, 0x1

    .line 728
    .line 729
    iput v2, v8, LK3/S;->b:I

    .line 730
    .line 731
    iput-object v6, v8, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 732
    .line 733
    invoke-virtual {v3}, LH3/f;->g()V

    .line 734
    .line 735
    .line 736
    iget-object v2, v8, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 737
    .line 738
    invoke-virtual {v2}, Ljava/nio/Buffer;->remaining()I

    .line 739
    .line 740
    .line 741
    move-result v2

    .line 742
    invoke-virtual {v3, v2}, LH3/f;->o(I)V

    .line 743
    .line 744
    .line 745
    iget-object v2, v3, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 746
    .line 747
    iget-object v4, v8, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 748
    .line 749
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 750
    .line 751
    .line 752
    invoke-virtual {v3}, LH3/f;->p()V

    .line 753
    .line 754
    .line 755
    :cond_1c
    :goto_e
    invoke-virtual {v15}, LO3/h;->r()Z

    .line 756
    .line 757
    .line 758
    move-result v2

    .line 759
    if-nez v2, :cond_1d

    .line 760
    .line 761
    goto :goto_f

    .line 762
    :cond_1d
    iget-wide v4, v0, Landroidx/media3/exoplayer/a;->x:J

    .line 763
    .line 764
    iget-wide v6, v15, LO3/h;->j:J

    .line 765
    .line 766
    invoke-virtual {v0, v4, v5, v6, v7}, LO3/u;->S(JJ)Z

    .line 767
    .line 768
    .line 769
    move-result v2

    .line 770
    iget-wide v6, v3, LH3/f;->f:J

    .line 771
    .line 772
    invoke-virtual {v0, v4, v5, v6, v7}, LO3/u;->S(JJ)Z

    .line 773
    .line 774
    .line 775
    move-result v4

    .line 776
    if-ne v2, v4, :cond_1e

    .line 777
    .line 778
    :goto_f
    invoke-virtual {v15, v3}, LO3/h;->q(LH3/f;)Z

    .line 779
    .line 780
    .line 781
    move-result v2

    .line 782
    if-nez v2, :cond_1f

    .line 783
    .line 784
    :cond_1e
    const/4 v11, 0x1

    .line 785
    goto :goto_10

    .line 786
    :cond_1f
    const/4 v2, 0x0

    .line 787
    goto/16 :goto_2

    .line 788
    .line 789
    :goto_10
    iput-boolean v11, v0, LO3/u;->K0:Z

    .line 790
    .line 791
    goto :goto_11

    .line 792
    :cond_20
    invoke-virtual {v0, v1}, LO3/u;->a0(LI3/b0;)LI3/f;

    .line 793
    .line 794
    .line 795
    :cond_21
    :goto_11
    invoke-virtual {v15}, LO3/h;->r()Z

    .line 796
    .line 797
    .line 798
    move-result v1

    .line 799
    if-eqz v1, :cond_22

    .line 800
    .line 801
    invoke-virtual {v15}, LH3/f;->p()V

    .line 802
    .line 803
    .line 804
    :cond_22
    invoke-virtual {v15}, LO3/h;->r()Z

    .line 805
    .line 806
    .line 807
    move-result v1

    .line 808
    if-nez v1, :cond_4

    .line 809
    .line 810
    iget-boolean v1, v0, LO3/u;->U0:Z

    .line 811
    .line 812
    if-nez v1, :cond_4

    .line 813
    .line 814
    iget-boolean v0, v0, LO3/u;->L0:Z

    .line 815
    .line 816
    if-eqz v0, :cond_0

    .line 817
    .line 818
    goto/16 :goto_1

    .line 819
    .line 820
    :goto_12
    return v2

    .line 821
    :goto_13
    return v16
.end method

.method public abstract B(LO3/r;Lz3/r;Lz3/r;Z)LI3/f;
.end method

.method public C(Ljava/lang/IllegalStateException;LO3/r;)LO3/q;
    .locals 0

    .line 1
    new-instance p0, LO3/q;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LO3/q;-><init>(Ljava/lang/IllegalStateException;LO3/r;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final D()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const-string v0, "drainAndReinitializeCodec()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LO3/u;->Q0:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput v0, p0, LO3/u;->O0:I

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    iput v0, p0, LO3/u;->P0:I

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string v0, "reinitializeCodec()"

    .line 18
    .line 19
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LO3/u;->j0()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, LO3/u;->T()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final E()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LO3/u;->Q0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iput v1, p0, LO3/u;->O0:I

    .line 7
    .line 8
    iget-boolean v0, p0, LO3/u;->y0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, LO3/u;->P0:I

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 v0, 0x2

    .line 18
    iput v0, p0, LO3/u;->P0:I

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    invoke-virtual {p0}, LO3/u;->y0()V

    .line 22
    .line 23
    .line 24
    return v1
.end method

.method public final F(JJ)Z
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v5, v0, LO3/u;->p0:LO3/o;

    .line 4
    .line 5
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget v1, v0, LO3/u;->G0:I

    .line 9
    .line 10
    const/4 v15, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ltz v1, :cond_0

    .line 13
    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v1, v15

    .line 17
    :goto_0
    const/4 v3, 0x0

    .line 18
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    const/4 v4, 0x4

    .line 24
    iget-object v8, v0, LO3/u;->c0:Landroid/media/MediaCodec$BufferInfo;

    .line 25
    .line 26
    if-nez v1, :cond_13

    .line 27
    .line 28
    invoke-interface {v5, v8}, LO3/o;->m(Landroid/media/MediaCodec$BufferInfo;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-gez v1, :cond_f

    .line 33
    .line 34
    const/4 v5, -0x2

    .line 35
    const/4 v8, 0x2

    .line 36
    if-ne v1, v5, :cond_b

    .line 37
    .line 38
    iput-boolean v2, v0, LO3/u;->S0:Z

    .line 39
    .line 40
    iget-object v1, v0, LO3/u;->p0:LO3/o;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-interface {v1}, LO3/o;->f()Landroid/media/MediaFormat;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget-object v5, v0, LO3/u;->i1:LUf/L;

    .line 50
    .line 51
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    goto/16 :goto_2

    .line 58
    .line 59
    :cond_1
    iget-object v5, v0, LO3/u;->i1:LUf/L;

    .line 60
    .line 61
    sget-object v6, LI3/b;->b:LI3/b;

    .line 62
    .line 63
    new-instance v6, Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    :cond_2
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    if-eqz v7, :cond_9

    .line 77
    .line 78
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    check-cast v7, Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v1, v7}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_2

    .line 89
    .line 90
    invoke-virtual {v1, v7}, Landroid/media/MediaFormat;->getValueTypeForKey(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-eq v9, v2, :cond_8

    .line 95
    .line 96
    if-eq v9, v8, :cond_7

    .line 97
    .line 98
    const/4 v10, 0x3

    .line 99
    if-eq v9, v10, :cond_6

    .line 100
    .line 101
    if-eq v9, v4, :cond_5

    .line 102
    .line 103
    const/4 v10, 0x5

    .line 104
    if-eq v9, v10, :cond_3

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    invoke-virtual {v1, v7}, Landroid/media/MediaFormat;->getByteBuffer(Ljava/lang/String;)Ljava/nio/ByteBuffer;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    if-nez v9, :cond_4

    .line 112
    .line 113
    invoke-virtual {v6, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_4
    invoke-virtual {v9}, Ljava/nio/Buffer;->remaining()I

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    invoke-static {v10}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    invoke-virtual {v9}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    invoke-virtual {v10, v9}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6, v7, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_5
    invoke-virtual {v1, v7}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    invoke-virtual {v6, v7, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_6
    invoke-virtual {v1, v7}, Landroid/media/MediaFormat;->getFloat(Ljava/lang/String;)F

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    invoke-virtual {v6, v7, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_7
    invoke-virtual {v1, v7}, Landroid/media/MediaFormat;->getLong(Ljava/lang/String;)J

    .line 160
    .line 161
    .line 162
    move-result-wide v9

    .line 163
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    invoke-virtual {v6, v7, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_8
    invoke-virtual {v1, v7}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-virtual {v6, v7, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_9
    new-instance v3, LI3/b;

    .line 184
    .line 185
    invoke-direct {v3, v6}, LI3/b;-><init>(Ljava/util/HashMap;)V

    .line 186
    .line 187
    .line 188
    iget-object v4, v0, LO3/u;->h1:LI3/b;

    .line 189
    .line 190
    invoke-virtual {v3, v4}, LI3/b;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_a

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_a
    iput-object v3, v0, LO3/u;->h1:LI3/b;

    .line 198
    .line 199
    invoke-virtual {v0, v3}, LO3/u;->Y(LI3/b;)V

    .line 200
    .line 201
    .line 202
    :goto_2
    iput-object v1, v0, LO3/u;->r0:Landroid/media/MediaFormat;

    .line 203
    .line 204
    iput-boolean v2, v0, LO3/u;->s0:Z

    .line 205
    .line 206
    return v2

    .line 207
    :cond_b
    iget-boolean v1, v0, LO3/u;->B0:Z

    .line 208
    .line 209
    if-eqz v1, :cond_d

    .line 210
    .line 211
    iget-boolean v1, v0, LO3/u;->U0:Z

    .line 212
    .line 213
    if-nez v1, :cond_c

    .line 214
    .line 215
    iget v1, v0, LO3/u;->O0:I

    .line 216
    .line 217
    if-ne v1, v8, :cond_d

    .line 218
    .line 219
    :cond_c
    invoke-virtual {v0}, LO3/u;->g0()V

    .line 220
    .line 221
    .line 222
    :cond_d
    iget-wide v1, v0, LO3/u;->C0:J

    .line 223
    .line 224
    cmp-long v3, v1, v6

    .line 225
    .line 226
    if-eqz v3, :cond_e

    .line 227
    .line 228
    const-wide/16 v3, 0x64

    .line 229
    .line 230
    add-long/2addr v1, v3

    .line 231
    iget-object v3, v0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 232
    .line 233
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 237
    .line 238
    .line 239
    move-result-wide v3

    .line 240
    cmp-long v1, v1, v3

    .line 241
    .line 242
    if-gez v1, :cond_e

    .line 243
    .line 244
    invoke-virtual {v0}, LO3/u;->g0()V

    .line 245
    .line 246
    .line 247
    return v15

    .line 248
    :cond_e
    move/from16 v17, v15

    .line 249
    .line 250
    goto/16 :goto_7

    .line 251
    .line 252
    :cond_f
    iget-wide v9, v8, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 253
    .line 254
    iget-wide v11, v0, LO3/u;->f1:J

    .line 255
    .line 256
    sub-long/2addr v9, v11

    .line 257
    iput-wide v9, v8, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 258
    .line 259
    iget-boolean v9, v0, LO3/u;->A0:Z

    .line 260
    .line 261
    if-eqz v9, :cond_10

    .line 262
    .line 263
    iput-boolean v15, v0, LO3/u;->A0:Z

    .line 264
    .line 265
    invoke-interface {v5, v1}, LO3/o;->j(I)V

    .line 266
    .line 267
    .line 268
    return v2

    .line 269
    :cond_10
    iget v9, v8, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 270
    .line 271
    if-nez v9, :cond_11

    .line 272
    .line 273
    iget v9, v8, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 274
    .line 275
    and-int/2addr v9, v4

    .line 276
    if-eqz v9, :cond_11

    .line 277
    .line 278
    invoke-virtual {v0}, LO3/u;->g0()V

    .line 279
    .line 280
    .line 281
    return v15

    .line 282
    :cond_11
    iput v1, v0, LO3/u;->G0:I

    .line 283
    .line 284
    invoke-interface {v5, v1}, LO3/o;->n(I)Ljava/nio/ByteBuffer;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    iput-object v1, v0, LO3/u;->H0:Ljava/nio/ByteBuffer;

    .line 289
    .line 290
    if-eqz v1, :cond_12

    .line 291
    .line 292
    iget v9, v8, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 293
    .line 294
    invoke-virtual {v1, v9}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 295
    .line 296
    .line 297
    iget-object v1, v0, LO3/u;->H0:Ljava/nio/ByteBuffer;

    .line 298
    .line 299
    iget v9, v8, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 300
    .line 301
    iget v10, v8, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 302
    .line 303
    add-int/2addr v9, v10

    .line 304
    invoke-virtual {v1, v9}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 305
    .line 306
    .line 307
    :cond_12
    iget-wide v9, v8, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 308
    .line 309
    invoke-virtual {v0, v9, v10}, LO3/u;->z0(J)V

    .line 310
    .line 311
    .line 312
    :cond_13
    iget-boolean v1, v0, LO3/u;->e1:Z

    .line 313
    .line 314
    if-nez v1, :cond_15

    .line 315
    .line 316
    iget-wide v9, v8, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 317
    .line 318
    iget-wide v11, v0, Landroidx/media3/exoplayer/a;->x:J

    .line 319
    .line 320
    cmp-long v1, v9, v11

    .line 321
    .line 322
    if-gez v1, :cond_14

    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_14
    move v12, v15

    .line 326
    goto :goto_4

    .line 327
    :cond_15
    :goto_3
    move v12, v2

    .line 328
    :goto_4
    iget-object v1, v0, LO3/u;->a1:LO3/u$c;

    .line 329
    .line 330
    iget-wide v9, v1, LO3/u$c;->f:J

    .line 331
    .line 332
    cmp-long v1, v9, v6

    .line 333
    .line 334
    if-eqz v1, :cond_16

    .line 335
    .line 336
    iget-wide v6, v8, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 337
    .line 338
    cmp-long v1, v9, v6

    .line 339
    .line 340
    if-gtz v1, :cond_16

    .line 341
    .line 342
    move v13, v2

    .line 343
    goto :goto_5

    .line 344
    :cond_16
    move v13, v15

    .line 345
    :goto_5
    iput-boolean v13, v0, LO3/u;->I0:Z

    .line 346
    .line 347
    iget-object v6, v0, LO3/u;->H0:Ljava/nio/ByteBuffer;

    .line 348
    .line 349
    iget v7, v0, LO3/u;->G0:I

    .line 350
    .line 351
    iget v1, v8, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 352
    .line 353
    iget-wide v10, v8, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 354
    .line 355
    iget-object v14, v0, LO3/u;->h0:Lz3/r;

    .line 356
    .line 357
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    const/4 v9, 0x1

    .line 361
    move/from16 v16, v2

    .line 362
    .line 363
    move/from16 v18, v4

    .line 364
    .line 365
    move/from16 v17, v15

    .line 366
    .line 367
    move-wide/from16 v3, p3

    .line 368
    .line 369
    move-object v15, v8

    .line 370
    move v8, v1

    .line 371
    move-wide/from16 v1, p1

    .line 372
    .line 373
    invoke-virtual/range {v0 .. v14}, LO3/u;->h0(JJLO3/o;Ljava/nio/ByteBuffer;IIIJZZLz3/r;)Z

    .line 374
    .line 375
    .line 376
    move-result v1

    .line 377
    if-eqz v1, :cond_1a

    .line 378
    .line 379
    iget-wide v1, v15, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 380
    .line 381
    invoke-virtual {v0, v1, v2}, LO3/u;->d0(J)V

    .line 382
    .line 383
    .line 384
    iget v1, v15, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 385
    .line 386
    and-int/lit8 v1, v1, 0x4

    .line 387
    .line 388
    if-eqz v1, :cond_17

    .line 389
    .line 390
    move/from16 v2, v16

    .line 391
    .line 392
    goto :goto_6

    .line 393
    :cond_17
    move/from16 v2, v17

    .line 394
    .line 395
    :goto_6
    if-nez v2, :cond_18

    .line 396
    .line 397
    iget-boolean v1, v0, LO3/u;->R0:Z

    .line 398
    .line 399
    if-eqz v1, :cond_18

    .line 400
    .line 401
    iget-boolean v1, v0, LO3/u;->I0:Z

    .line 402
    .line 403
    if-eqz v1, :cond_18

    .line 404
    .line 405
    iget-object v1, v0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 406
    .line 407
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 408
    .line 409
    .line 410
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 411
    .line 412
    .line 413
    move-result-wide v3

    .line 414
    iput-wide v3, v0, LO3/u;->C0:J

    .line 415
    .line 416
    :cond_18
    const/4 v1, -0x1

    .line 417
    iput v1, v0, LO3/u;->G0:I

    .line 418
    .line 419
    const/4 v1, 0x0

    .line 420
    iput-object v1, v0, LO3/u;->H0:Ljava/nio/ByteBuffer;

    .line 421
    .line 422
    if-nez v2, :cond_19

    .line 423
    .line 424
    return v16

    .line 425
    :cond_19
    invoke-virtual {v0}, LO3/u;->g0()V

    .line 426
    .line 427
    .line 428
    :cond_1a
    :goto_7
    return v17
.end method

.method public final G()Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, LO3/u;->p0:LO3/o;

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    if-eqz v2, :cond_22

    .line 7
    .line 8
    iget v0, v1, LO3/u;->O0:I

    .line 9
    .line 10
    const/4 v9, 0x2

    .line 11
    if-eq v0, v9, :cond_22

    .line 12
    .line 13
    iget-boolean v0, v1, LO3/u;->U0:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_6

    .line 18
    .line 19
    :cond_0
    iget v0, v1, LO3/u;->F0:I

    .line 20
    .line 21
    iget-object v10, v1, LO3/u;->Z:LH3/f;

    .line 22
    .line 23
    if-gez v0, :cond_2

    .line 24
    .line 25
    invoke-interface {v2}, LO3/o;->l()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, v1, LO3/u;->F0:I

    .line 30
    .line 31
    if-gez v0, :cond_1

    .line 32
    .line 33
    goto/16 :goto_6

    .line 34
    .line 35
    :cond_1
    invoke-interface {v2, v0}, LO3/o;->h(I)Ljava/nio/ByteBuffer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 40
    .line 41
    invoke-virtual {v10}, LH3/f;->g()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget v0, v1, LO3/u;->O0:I

    .line 45
    .line 46
    const/4 v11, -0x1

    .line 47
    const/4 v12, 0x1

    .line 48
    const/4 v13, 0x0

    .line 49
    if-ne v0, v12, :cond_4

    .line 50
    .line 51
    iget-boolean v0, v1, LO3/u;->B0:Z

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    iput-boolean v12, v1, LO3/u;->R0:Z

    .line 57
    .line 58
    iget v3, v1, LO3/u;->F0:I

    .line 59
    .line 60
    const/4 v7, 0x4

    .line 61
    const/4 v4, 0x0

    .line 62
    const-wide/16 v5, 0x0

    .line 63
    .line 64
    invoke-interface/range {v2 .. v7}, LO3/o;->c(IIJI)V

    .line 65
    .line 66
    .line 67
    iput v11, v1, LO3/u;->F0:I

    .line 68
    .line 69
    iput-object v13, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 70
    .line 71
    :goto_0
    iput v9, v1, LO3/u;->O0:I

    .line 72
    .line 73
    return v8

    .line 74
    :cond_4
    iget-boolean v0, v1, LO3/u;->z0:Z

    .line 75
    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    iput-boolean v8, v1, LO3/u;->z0:Z

    .line 79
    .line 80
    iget-object v0, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    sget-object v3, LO3/u;->j1:[B

    .line 86
    .line 87
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 88
    .line 89
    .line 90
    iget v3, v1, LO3/u;->F0:I

    .line 91
    .line 92
    const/4 v7, 0x0

    .line 93
    const/16 v4, 0x26

    .line 94
    .line 95
    const-wide/16 v5, 0x0

    .line 96
    .line 97
    invoke-interface/range {v2 .. v7}, LO3/o;->c(IIJI)V

    .line 98
    .line 99
    .line 100
    iput v11, v1, LO3/u;->F0:I

    .line 101
    .line 102
    iput-object v13, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 103
    .line 104
    iput-boolean v12, v1, LO3/u;->Q0:Z

    .line 105
    .line 106
    return v12

    .line 107
    :cond_5
    iget v0, v1, LO3/u;->N0:I

    .line 108
    .line 109
    if-ne v0, v12, :cond_7

    .line 110
    .line 111
    move v0, v8

    .line 112
    :goto_1
    iget-object v3, v1, LO3/u;->q0:Lz3/r;

    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    iget-object v3, v3, Lz3/r;->r:Ljava/util/List;

    .line 118
    .line 119
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-ge v0, v3, :cond_6

    .line 124
    .line 125
    iget-object v3, v1, LO3/u;->q0:Lz3/r;

    .line 126
    .line 127
    iget-object v3, v3, Lz3/r;->r:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    check-cast v3, [B

    .line 134
    .line 135
    iget-object v4, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 136
    .line 137
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4, v3}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 141
    .line 142
    .line 143
    add-int/lit8 v0, v0, 0x1

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    iput v9, v1, LO3/u;->N0:I

    .line 147
    .line 148
    :cond_7
    iget-object v0, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    iget-object v3, v1, Landroidx/media3/exoplayer/a;->c:LI3/b0;

    .line 158
    .line 159
    invoke-virtual {v3}, LI3/b0;->a()V

    .line 160
    .line 161
    .line 162
    :try_start_0
    new-instance v4, LO3/t;

    .line 163
    .line 164
    invoke-direct {v4, v1, v3}, LO3/t;-><init>(LO3/u;LI3/b0;)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v2, v4}, LO3/o;->d(LO3/t;)V
    :try_end_0
    .catch LH3/f$a; {:try_start_0 .. :try_end_0} :catch_0

    .line 168
    .line 169
    .line 170
    iget-object v4, v1, LO3/u;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 171
    .line 172
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    const/4 v5, -0x3

    .line 177
    if-ne v4, v5, :cond_8

    .line 178
    .line 179
    invoke-virtual {v1}, Landroidx/media3/exoplayer/a;->hasReadStreamToEnd()Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_22

    .line 184
    .line 185
    invoke-virtual {v1}, LO3/u;->O()LO3/u$c;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iget-wide v1, v1, LO3/u;->T0:J

    .line 190
    .line 191
    iput-wide v1, v0, LO3/u$c;->f:J

    .line 192
    .line 193
    return v8

    .line 194
    :cond_8
    const/4 v5, -0x5

    .line 195
    if-ne v4, v5, :cond_a

    .line 196
    .line 197
    iget v0, v1, LO3/u;->N0:I

    .line 198
    .line 199
    if-ne v0, v9, :cond_9

    .line 200
    .line 201
    invoke-virtual {v10}, LH3/f;->g()V

    .line 202
    .line 203
    .line 204
    iput v12, v1, LO3/u;->N0:I

    .line 205
    .line 206
    :cond_9
    invoke-virtual {v1, v3}, LO3/u;->a0(LI3/b0;)LI3/f;

    .line 207
    .line 208
    .line 209
    return v12

    .line 210
    :cond_a
    const/4 v3, 0x4

    .line 211
    invoke-virtual {v10, v3}, LH3/a;->e(I)Z

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-eqz v3, :cond_e

    .line 216
    .line 217
    invoke-virtual {v1}, LO3/u;->O()LO3/u$c;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    iget-wide v3, v1, LO3/u;->T0:J

    .line 222
    .line 223
    iput-wide v3, v0, LO3/u$c;->f:J

    .line 224
    .line 225
    iget v0, v1, LO3/u;->N0:I

    .line 226
    .line 227
    if-ne v0, v9, :cond_b

    .line 228
    .line 229
    invoke-virtual {v10}, LH3/f;->g()V

    .line 230
    .line 231
    .line 232
    iput v12, v1, LO3/u;->N0:I

    .line 233
    .line 234
    :cond_b
    iput-boolean v12, v1, LO3/u;->U0:Z

    .line 235
    .line 236
    iget-boolean v0, v1, LO3/u;->Q0:Z

    .line 237
    .line 238
    if-nez v0, :cond_c

    .line 239
    .line 240
    invoke-virtual {v1}, LO3/u;->g0()V

    .line 241
    .line 242
    .line 243
    return v8

    .line 244
    :cond_c
    iget-boolean v0, v1, LO3/u;->B0:Z

    .line 245
    .line 246
    if-eqz v0, :cond_d

    .line 247
    .line 248
    goto/16 :goto_6

    .line 249
    .line 250
    :cond_d
    iput-boolean v12, v1, LO3/u;->R0:Z

    .line 251
    .line 252
    iget v3, v1, LO3/u;->F0:I

    .line 253
    .line 254
    const/4 v7, 0x4

    .line 255
    const/4 v4, 0x0

    .line 256
    const-wide/16 v5, 0x0

    .line 257
    .line 258
    invoke-interface/range {v2 .. v7}, LO3/o;->c(IIJI)V

    .line 259
    .line 260
    .line 261
    iput v11, v1, LO3/u;->F0:I

    .line 262
    .line 263
    iput-object v13, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 264
    .line 265
    return v8

    .line 266
    :cond_e
    iget-boolean v3, v1, LO3/u;->Q0:Z

    .line 267
    .line 268
    if-nez v3, :cond_f

    .line 269
    .line 270
    invoke-virtual {v10, v12}, LH3/a;->e(I)Z

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    if-nez v3, :cond_f

    .line 275
    .line 276
    invoke-virtual {v10}, LH3/f;->g()V

    .line 277
    .line 278
    .line 279
    iget v0, v1, LO3/u;->N0:I

    .line 280
    .line 281
    if-ne v0, v9, :cond_10

    .line 282
    .line 283
    iput v12, v1, LO3/u;->N0:I

    .line 284
    .line 285
    return v12

    .line 286
    :cond_f
    iget-wide v3, v10, LH3/f;->f:J

    .line 287
    .line 288
    invoke-virtual {v1, v10}, LO3/u;->r0(LH3/f;)Z

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    if-eqz v5, :cond_11

    .line 293
    .line 294
    :cond_10
    return v12

    .line 295
    :cond_11
    const/high16 v5, 0x40000000    # 2.0f

    .line 296
    .line 297
    invoke-virtual {v10, v5}, LH3/a;->e(I)Z

    .line 298
    .line 299
    .line 300
    move-result v5

    .line 301
    iget-object v6, v10, LH3/f;->c:LH3/c;

    .line 302
    .line 303
    if-eqz v5, :cond_14

    .line 304
    .line 305
    if-nez v0, :cond_12

    .line 306
    .line 307
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    goto :goto_2

    .line 311
    :cond_12
    iget-object v7, v6, LH3/c;->d:[I

    .line 312
    .line 313
    if-nez v7, :cond_13

    .line 314
    .line 315
    new-array v7, v12, [I

    .line 316
    .line 317
    iput-object v7, v6, LH3/c;->d:[I

    .line 318
    .line 319
    iget-object v9, v6, LH3/c;->i:Landroid/media/MediaCodec$CryptoInfo;

    .line 320
    .line 321
    iput-object v7, v9, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    .line 322
    .line 323
    :cond_13
    iget-object v7, v6, LH3/c;->d:[I

    .line 324
    .line 325
    aget v9, v7, v8

    .line 326
    .line 327
    add-int/2addr v9, v0

    .line 328
    aput v9, v7, v8

    .line 329
    .line 330
    :cond_14
    :goto_2
    iget-boolean v0, v1, LO3/u;->W0:Z

    .line 331
    .line 332
    if-eqz v0, :cond_15

    .line 333
    .line 334
    invoke-virtual {v1}, LO3/u;->O()LO3/u$c;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    iget-object v7, v0, LO3/u$c;->d:LC3/T;

    .line 339
    .line 340
    iget-object v9, v1, LO3/u;->g0:Lz3/r;

    .line 341
    .line 342
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v7, v3, v4, v9}, LC3/T;->a(JLjava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    iput-boolean v12, v0, LO3/u$c;->e:Z

    .line 349
    .line 350
    iput-boolean v8, v1, LO3/u;->W0:Z

    .line 351
    .line 352
    :cond_15
    iget-wide v14, v1, LO3/u;->T0:J

    .line 353
    .line 354
    invoke-static {v14, v15, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 355
    .line 356
    .line 357
    move-result-wide v14

    .line 358
    iput-wide v14, v1, LO3/u;->T0:J

    .line 359
    .line 360
    invoke-virtual {v1}, Landroidx/media3/exoplayer/a;->hasReadStreamToEnd()Z

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    if-nez v0, :cond_16

    .line 365
    .line 366
    const/high16 v0, 0x20000000

    .line 367
    .line 368
    invoke-virtual {v10, v0}, LH3/a;->e(I)Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    if-eqz v0, :cond_17

    .line 373
    .line 374
    :cond_16
    invoke-virtual {v1}, LO3/u;->O()LO3/u$c;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    iget-wide v14, v1, LO3/u;->T0:J

    .line 379
    .line 380
    iput-wide v14, v0, LO3/u$c;->f:J

    .line 381
    .line 382
    :cond_17
    invoke-virtual {v10}, LH3/f;->p()V

    .line 383
    .line 384
    .line 385
    const/high16 v0, 0x10000000

    .line 386
    .line 387
    invoke-virtual {v10, v0}, LH3/a;->e(I)Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_18

    .line 392
    .line 393
    invoke-virtual {v1, v10}, LO3/u;->Q(LH3/f;)V

    .line 394
    .line 395
    .line 396
    :cond_18
    iget-boolean v0, v1, LO3/u;->e1:Z

    .line 397
    .line 398
    if-eqz v0, :cond_1a

    .line 399
    .line 400
    iget-wide v14, v1, LO3/u;->T0:J

    .line 401
    .line 402
    cmp-long v0, v3, v14

    .line 403
    .line 404
    if-gtz v0, :cond_19

    .line 405
    .line 406
    iget-wide v12, v1, LO3/u;->f1:J

    .line 407
    .line 408
    sub-long/2addr v14, v3

    .line 409
    const-wide/16 v16, 0x1

    .line 410
    .line 411
    add-long v14, v14, v16

    .line 412
    .line 413
    add-long/2addr v14, v12

    .line 414
    iput-wide v14, v1, LO3/u;->f1:J

    .line 415
    .line 416
    :cond_19
    iput-wide v3, v1, LO3/u;->T0:J

    .line 417
    .line 418
    iput-boolean v8, v1, LO3/u;->e1:Z

    .line 419
    .line 420
    :cond_1a
    invoke-virtual {v1, v10}, LO3/u;->f0(LH3/f;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v1, v10}, LO3/u;->K(LH3/f;)I

    .line 424
    .line 425
    .line 426
    move-result v7

    .line 427
    iget-wide v12, v1, LO3/u;->f1:J

    .line 428
    .line 429
    add-long/2addr v3, v12

    .line 430
    if-eqz v5, :cond_21

    .line 431
    .line 432
    iget-object v5, v1, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 433
    .line 434
    if-eqz v5, :cond_1d

    .line 435
    .line 436
    invoke-interface {v5}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 437
    .line 438
    .line 439
    move-result-object v5

    .line 440
    sget-object v12, Lz3/k;->e:Ljava/util/UUID;

    .line 441
    .line 442
    invoke-virtual {v5, v12}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    if-eqz v5, :cond_1d

    .line 447
    .line 448
    iget-object v5, v1, LO3/u;->g0:Lz3/r;

    .line 449
    .line 450
    if-eqz v5, :cond_1d

    .line 451
    .line 452
    iget-object v5, v5, Lz3/r;->s:Lz3/p;

    .line 453
    .line 454
    if-eqz v5, :cond_1d

    .line 455
    .line 456
    move v5, v8

    .line 457
    const/4 v12, 0x0

    .line 458
    :goto_3
    iget-object v13, v1, LO3/u;->g0:Lz3/r;

    .line 459
    .line 460
    iget-object v13, v13, Lz3/r;->s:Lz3/p;

    .line 461
    .line 462
    iget v14, v13, Lz3/p;->d:I

    .line 463
    .line 464
    if-ge v5, v14, :cond_1c

    .line 465
    .line 466
    iget-object v13, v13, Lz3/p;->a:[Lz3/p$b;

    .line 467
    .line 468
    aget-object v13, v13, v5

    .line 469
    .line 470
    iget-object v14, v13, Lz3/p$b;->b:Ljava/util/UUID;

    .line 471
    .line 472
    sget-object v15, Lz3/k;->e:Ljava/util/UUID;

    .line 473
    .line 474
    invoke-virtual {v14, v15}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v14

    .line 478
    if-eqz v14, :cond_1b

    .line 479
    .line 480
    iget-object v12, v13, Lz3/p$b;->g:[B

    .line 481
    .line 482
    :cond_1b
    add-int/lit8 v5, v5, 0x1

    .line 483
    .line 484
    goto :goto_3

    .line 485
    :cond_1c
    if-eqz v12, :cond_1d

    .line 486
    .line 487
    iget-object v5, v6, LH3/c;->a:[B

    .line 488
    .line 489
    if-eqz v5, :cond_1d

    .line 490
    .line 491
    invoke-static {v12, v5}, Ljava/util/Arrays;->equals([B[B)Z

    .line 492
    .line 493
    .line 494
    move-result v5

    .line 495
    if-nez v5, :cond_1d

    .line 496
    .line 497
    iget-object v5, v6, LH3/c;->a:[B

    .line 498
    .line 499
    array-length v13, v5

    .line 500
    invoke-static {v12, v8, v5, v8, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 501
    .line 502
    .line 503
    :cond_1d
    iget-object v5, v1, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 504
    .line 505
    if-eqz v5, :cond_20

    .line 506
    .line 507
    invoke-interface {v5}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    sget-object v12, Lz3/k;->e:Ljava/util/UUID;

    .line 512
    .line 513
    invoke-virtual {v5, v12}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    move-result v5

    .line 517
    if-eqz v5, :cond_20

    .line 518
    .line 519
    iget-object v5, v1, LO3/u;->g0:Lz3/r;

    .line 520
    .line 521
    if-eqz v5, :cond_20

    .line 522
    .line 523
    iget-object v5, v5, Lz3/r;->s:Lz3/p;

    .line 524
    .line 525
    if-eqz v5, :cond_20

    .line 526
    .line 527
    move v5, v8

    .line 528
    const/4 v12, 0x0

    .line 529
    :goto_4
    iget-object v13, v1, LO3/u;->g0:Lz3/r;

    .line 530
    .line 531
    iget-object v13, v13, Lz3/r;->s:Lz3/p;

    .line 532
    .line 533
    iget v14, v13, Lz3/p;->d:I

    .line 534
    .line 535
    if-ge v5, v14, :cond_1f

    .line 536
    .line 537
    iget-object v13, v13, Lz3/p;->a:[Lz3/p$b;

    .line 538
    .line 539
    aget-object v13, v13, v5

    .line 540
    .line 541
    iget-object v14, v13, Lz3/p$b;->b:Ljava/util/UUID;

    .line 542
    .line 543
    sget-object v15, Lz3/k;->e:Ljava/util/UUID;

    .line 544
    .line 545
    invoke-virtual {v14, v15}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v14

    .line 549
    if-eqz v14, :cond_1e

    .line 550
    .line 551
    iget-object v12, v13, Lz3/p$b;->h:[B

    .line 552
    .line 553
    :cond_1e
    add-int/lit8 v5, v5, 0x1

    .line 554
    .line 555
    goto :goto_4

    .line 556
    :cond_1f
    if-eqz v12, :cond_20

    .line 557
    .line 558
    iget-object v5, v6, LH3/c;->b:[B

    .line 559
    .line 560
    if-eqz v5, :cond_20

    .line 561
    .line 562
    invoke-static {v12, v5}, Ljava/util/Arrays;->equals([B[B)Z

    .line 563
    .line 564
    .line 565
    move-result v5

    .line 566
    if-nez v5, :cond_20

    .line 567
    .line 568
    new-instance v5, Ljava/lang/StringBuilder;

    .line 569
    .line 570
    const-string v13, "patchKeyIfNeeded() formatKeyId: "

    .line 571
    .line 572
    invoke-direct {v5, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    invoke-static {v12}, LC3/d0;->c0([B)Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v13

    .line 579
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 580
    .line 581
    .line 582
    const-string v13, " bufferKeyId: "

    .line 583
    .line 584
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    iget-object v13, v6, LH3/c;->b:[B

    .line 588
    .line 589
    invoke-static {v13}, LC3/d0;->c0([B)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v13

    .line 593
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 594
    .line 595
    .line 596
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v5

    .line 600
    invoke-static {v5}, LC3/x;->b(Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    iget-object v5, v6, LH3/c;->b:[B

    .line 604
    .line 605
    array-length v6, v12

    .line 606
    array-length v13, v5

    .line 607
    invoke-static {v6, v13}, Ljava/lang/Math;->min(II)I

    .line 608
    .line 609
    .line 610
    move-result v6

    .line 611
    invoke-static {v12, v8, v5, v8, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 612
    .line 613
    .line 614
    :cond_20
    move-wide v5, v3

    .line 615
    iget v3, v1, LO3/u;->F0:I

    .line 616
    .line 617
    iget-object v4, v10, LH3/f;->c:LH3/c;

    .line 618
    .line 619
    invoke-interface/range {v2 .. v7}, LO3/o;->a(ILH3/c;JI)V

    .line 620
    .line 621
    .line 622
    goto :goto_5

    .line 623
    :cond_21
    move-wide v5, v3

    .line 624
    iget v3, v1, LO3/u;->F0:I

    .line 625
    .line 626
    iget-object v4, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 627
    .line 628
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v4}, Ljava/nio/Buffer;->limit()I

    .line 632
    .line 633
    .line 634
    move-result v4

    .line 635
    invoke-interface/range {v2 .. v7}, LO3/o;->c(IIJI)V

    .line 636
    .line 637
    .line 638
    iget-object v2, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 639
    .line 640
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 641
    .line 642
    .line 643
    :goto_5
    iput v11, v1, LO3/u;->F0:I

    .line 644
    .line 645
    const/4 v0, 0x0

    .line 646
    iput-object v0, v10, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 647
    .line 648
    const/4 v9, 0x1

    .line 649
    iput-boolean v9, v1, LO3/u;->Q0:Z

    .line 650
    .line 651
    iput v8, v1, LO3/u;->N0:I

    .line 652
    .line 653
    iget-object v0, v1, LO3/u;->Z0:LI3/e;

    .line 654
    .line 655
    iget v1, v0, LI3/e;->c:I

    .line 656
    .line 657
    add-int/2addr v1, v9

    .line 658
    iput v1, v0, LI3/e;->c:I

    .line 659
    .line 660
    return v9

    .line 661
    :catch_0
    move-exception v0

    .line 662
    move v9, v12

    .line 663
    invoke-virtual {v1, v0}, LO3/u;->W(Ljava/lang/Exception;)V

    .line 664
    .line 665
    .line 666
    invoke-virtual {v1, v8}, LO3/u;->i0(I)Z

    .line 667
    .line 668
    .line 669
    invoke-virtual {v1}, LO3/u;->H()V

    .line 670
    .line 671
    .line 672
    return v9

    .line 673
    :cond_22
    :goto_6
    return v8
.end method

.method public final H()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, LO3/o;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LO3/u;->m0()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    invoke-virtual {p0}, LO3/u;->m0()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public final I()Z
    .locals 3

    .line 1
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "flushOrReleaseCodec()"

    .line 8
    .line 9
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LO3/u;->u0()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, LO3/u;->j0()V

    .line 20
    .line 21
    .line 22
    return v2

    .line 23
    :cond_1
    invoke-virtual {p0}, LO3/u;->s0()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, LO3/u;->H()V

    .line 30
    .line 31
    .line 32
    return v1

    .line 33
    :cond_2
    iput-boolean v2, p0, LO3/u;->e1:Z

    .line 34
    .line 35
    return v1
.end method

.method public final J(Z)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "LO3/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/u;->g0:Lz3/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LO3/u;->W:LI/W;

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0, p1}, LO3/u;->M(LI/W;Lz3/r;Z)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, v1, v0, p1}, LO3/u;->M(LI/W;Lz3/r;Z)Ljava/util/ArrayList;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    new-instance p1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v1, "Drm session requires secure decoder for "

    .line 34
    .line 35
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, ", but no secure decoder available. Trying to proceed with "

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, "."

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, LC3/x;->g(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    return-object p0

    .line 64
    :cond_1
    return-object v2
.end method

.method public K(LH3/f;)I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract L(FLz3/r;[Lz3/r;)F
.end method

.method public abstract M(LI/W;Lz3/r;Z)Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation
.end method

.method public N(JJZ)J
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/j;->j(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public final O()LO3/u$c;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/u;->d0:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->getLast()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LO3/u$c;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    iget-object p0, p0, LO3/u;->a1:LO3/u$c;

    .line 17
    .line 18
    return-object p0
.end method

.method public abstract P(LO3/r;Lz3/r;Landroid/media/MediaCrypto;F)LO3/o$a;
.end method

.method public abstract Q(LH3/f;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation
.end method

.method public final R(LO3/r;Landroid/media/MediaCrypto;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-string v0, "createCodec:"

    .line 2
    .line 3
    iput-object p1, p0, LO3/u;->w0:LO3/r;

    .line 4
    .line 5
    iget-object v1, p0, LO3/u;->g0:Lz3/r;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v3, p1, LO3/r;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget v2, p0, LO3/u;->o0:F

    .line 13
    .line 14
    iget-object v4, p0, Landroidx/media3/exoplayer/a;->k:[Lz3/r;

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v2, v1, v4}, LO3/u;->L(FLz3/r;[Lz3/r;)F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget v4, p0, LO3/u;->X:F

    .line 24
    .line 25
    cmpg-float v4, v2, v4

    .line 26
    .line 27
    if-gtz v4, :cond_0

    .line 28
    .line 29
    const/high16 v2, -0x40800000    # -1.0f

    .line 30
    .line 31
    :cond_0
    iget-object v4, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 37
    .line 38
    .line 39
    move-result-wide v4

    .line 40
    invoke-virtual {p0, p1, v1, p2, v2}, LO3/u;->P(LO3/r;Lz3/r;Landroid/media/MediaCrypto;F)LO3/o$a;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 v7, 0x1f

    .line 47
    .line 48
    if-lt v6, v7, :cond_1

    .line 49
    .line 50
    iget-object v8, p0, Landroidx/media3/exoplayer/a;->f:LJ3/R0;

    .line 51
    .line 52
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8}, LJ3/R0;->a()Landroid/media/metrics/LogSessionId;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-static {}, LJ3/P0;->a()Landroid/media/metrics/LogSessionId;

    .line 60
    .line 61
    .line 62
    invoke-static {v8}, LJ3/Q0;->a(Landroid/media/metrics/LogSessionId;)Z

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    if-nez v9, :cond_1

    .line 67
    .line 68
    iget-object v9, p2, LO3/o$a;->b:Landroid/media/MediaFormat;

    .line 69
    .line 70
    const-string v10, "log-session-id"

    .line 71
    .line 72
    invoke-static {v8}, LA1/k;->c(Landroid/media/metrics/LogSessionId;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    invoke-virtual {v9, v10, v8}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    :try_start_0
    new-instance v8, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v8, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, LO3/u;->V:LO3/o$b;

    .line 95
    .line 96
    invoke-interface {v0, p2}, LO3/o$b;->a(LO3/o$a;)LO3/o;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    iput-object p2, p0, LO3/u;->p0:LO3/o;

    .line 101
    .line 102
    new-instance v0, LO3/u$b;

    .line 103
    .line 104
    invoke-direct {v0, p0}, LO3/u$b;-><init>(LO3/u;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p2, v0}, LO3/o;->e(LO3/u$b;)Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    iput-boolean p2, p0, LO3/u;->D0:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    .line 113
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 114
    .line 115
    .line 116
    iget-object p2, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 117
    .line 118
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    move-wide v8, v4

    .line 122
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 123
    .line 124
    .line 125
    move-result-wide v4

    .line 126
    iget-object p2, p0, LO3/u;->U:Landroid/content/Context;

    .line 127
    .line 128
    invoke-virtual {p1, p2, v1}, LO3/r;->e(Landroid/content/Context;Lz3/r;)Z

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    if-nez p2, :cond_2

    .line 133
    .line 134
    invoke-static {v1}, Lz3/r;->c(Lz3/r;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 139
    .line 140
    new-instance v0, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    const-string v10, "Format exceeds selected codec\'s capabilities ["

    .line 143
    .line 144
    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string p2, ", "

    .line 151
    .line 152
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string p2, "]"

    .line 159
    .line 160
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-static {p2}, LC3/x;->g(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    :cond_2
    iput v2, p0, LO3/u;->t0:F

    .line 171
    .line 172
    iput-object v1, p0, LO3/u;->q0:Lz3/r;

    .line 173
    .line 174
    sget-object p2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 175
    .line 176
    const-string v0, "SM-X200"

    .line 177
    .line 178
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    const/4 v2, 0x0

    .line 183
    const-string v10, "OMX.sprd.h264.decoder.secure"

    .line 184
    .line 185
    const-string v11, "OMX.sprd.h264.decoder"

    .line 186
    .line 187
    const/4 v12, 0x1

    .line 188
    if-eqz v1, :cond_4

    .line 189
    .line 190
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-nez v1, :cond_3

    .line 195
    .line 196
    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_4

    .line 201
    .line 202
    :cond_3
    move v1, v12

    .line 203
    goto :goto_0

    .line 204
    :cond_4
    move v1, v2

    .line 205
    :goto_0
    iput-boolean v1, p0, LO3/u;->x0:Z

    .line 206
    .line 207
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_6

    .line 212
    .line 213
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-nez v0, :cond_5

    .line 218
    .line 219
    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-eqz v0, :cond_6

    .line 224
    .line 225
    :cond_5
    move v0, v12

    .line 226
    goto :goto_1

    .line 227
    :cond_6
    move v0, v2

    .line 228
    :goto_1
    iput-boolean v0, p0, LO3/u;->y0:Z

    .line 229
    .line 230
    const-string v0, "Amazon"

    .line 231
    .line 232
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_7

    .line 239
    .line 240
    const-string v0, "AFTS"

    .line 241
    .line 242
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    if-eqz p2, :cond_7

    .line 247
    .line 248
    iget-boolean p1, p1, LO3/r;->f:Z

    .line 249
    .line 250
    if-eqz p1, :cond_7

    .line 251
    .line 252
    move v2, v12

    .line 253
    :cond_7
    iput-boolean v2, p0, LO3/u;->B0:Z

    .line 254
    .line 255
    iget-object p1, p0, LO3/u;->p0:LO3/o;

    .line 256
    .line 257
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    .line 259
    .line 260
    iget p1, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 261
    .line 262
    const/4 p2, 0x2

    .line 263
    if-ne p1, p2, :cond_8

    .line 264
    .line 265
    iget-object p1, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 266
    .line 267
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 268
    .line 269
    .line 270
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 271
    .line 272
    .line 273
    move-result-wide p1

    .line 274
    const-wide/16 v0, 0x3e8

    .line 275
    .line 276
    add-long/2addr p1, v0

    .line 277
    iput-wide p1, p0, LO3/u;->E0:J

    .line 278
    .line 279
    :cond_8
    iget-object p1, p0, LO3/u;->Z0:LI3/e;

    .line 280
    .line 281
    iget p2, p1, LI3/e;->a:I

    .line 282
    .line 283
    add-int/2addr p2, v12

    .line 284
    iput p2, p1, LI3/e;->a:I

    .line 285
    .line 286
    sub-long p1, v4, v8

    .line 287
    .line 288
    if-lt v6, v7, :cond_9

    .line 289
    .line 290
    iget-object v0, p0, LO3/u;->i1:LUf/L;

    .line 291
    .line 292
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-nez v0, :cond_9

    .line 297
    .line 298
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 299
    .line 300
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 301
    .line 302
    .line 303
    new-instance v1, Ljava/util/ArrayList;

    .line 304
    .line 305
    iget-object v2, p0, LO3/u;->i1:LUf/L;

    .line 306
    .line 307
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v0, v1}, LO3/o;->o(Ljava/util/ArrayList;)V

    .line 311
    .line 312
    .line 313
    :cond_9
    move-object v2, p0

    .line 314
    move-wide v6, p1

    .line 315
    invoke-virtual/range {v2 .. v7}, LO3/u;->X(Ljava/lang/String;JJ)V

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :catchall_0
    move-exception v0

    .line 320
    move-object p0, v0

    .line 321
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 322
    .line 323
    .line 324
    throw p0
.end method

.method public final S(JJ)Z
    .locals 1

    .line 1
    cmp-long v0, p3, p1

    .line 2
    .line 3
    if-gez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LO3/u;->h0:Lz3/r;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lz3/r;->o:Ljava/lang/String;

    .line 10
    .line 11
    const-string v0, "audio/opus"

    .line 12
    .line 13
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    sub-long/2addr p1, p3

    .line 20
    const-wide/32 p3, 0x13880

    .line 21
    .line 22
    .line 23
    cmp-long p0, p1, p3

    .line 24
    .line 25
    if-gtz p0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public final T()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 2
    .line 3
    if-nez v0, :cond_c

    .line 4
    .line 5
    iget-boolean v0, p0, LO3/u;->J0:Z

    .line 6
    .line 7
    if-nez v0, :cond_c

    .line 8
    .line 9
    iget-object v0, p0, LO3/u;->g0:Lz3/r;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_8

    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    const/4 v3, 0x0

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v0}, LO3/u;->v0(Lz3/r;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    move v1, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move v1, v3

    .line 30
    :goto_0
    iget-object v4, v0, Lz3/r;->o:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    iput-boolean v3, p0, LO3/u;->J0:Z

    .line 35
    .line 36
    invoke-virtual {p0}, LO3/u;->l0()V

    .line 37
    .line 38
    .line 39
    const-string v0, "audio/mp4a-latm"

    .line 40
    .line 41
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v1, p0, LO3/u;->b0:LO3/h;

    .line 46
    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    const-string v0, "audio/mpeg"

    .line 50
    .line 51
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    const-string v0, "audio/opus"

    .line 58
    .line 59
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iput v2, v1, LO3/h;->l:I

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const/16 v0, 0x20

    .line 75
    .line 76
    iput v0, v1, LO3/h;->l:I

    .line 77
    .line 78
    :goto_1
    iput-boolean v2, p0, LO3/u;->J0:Z

    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    const-string v1, "maybeInitCodecOrBypass()"

    .line 82
    .line 83
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 87
    .line 88
    invoke-virtual {p0, v1}, LO3/u;->o0(Landroidx/media3/exoplayer/drm/f;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 92
    .line 93
    const/4 v5, 0x4

    .line 94
    if-eqz v1, :cond_9

    .line 95
    .line 96
    const-string v1, "initMediaCryptoIfDrmSessionReady() creating MediaCrypto with uuid: "

    .line 97
    .line 98
    new-instance v6, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v7, "initMediaCryptoIfDrmSessionReady() mediaCrypto: "

    .line 101
    .line 102
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v7, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 106
    .line 107
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v7, " codecDrmSession: "

    .line 111
    .line 112
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget-object v7, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 116
    .line 117
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v7, " mimeType: "

    .line 121
    .line 122
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget-object v7, p0, LO3/u;->g0:Lz3/r;

    .line 126
    .line 127
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    iget-object v7, v7, Lz3/r;->o:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-static {v6}, LC3/x;->b(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    iget-object v6, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 143
    .line 144
    if-nez v6, :cond_4

    .line 145
    .line 146
    move v6, v2

    .line 147
    goto :goto_2

    .line 148
    :cond_4
    move v6, v3

    .line 149
    :goto_2
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 150
    .line 151
    .line 152
    iget-object v6, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 153
    .line 154
    invoke-interface {v6}, Landroidx/media3/exoplayer/drm/f;->b()LH3/b;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    sget-boolean v8, Landroidx/media3/exoplayer/drm/q;->c:Z

    .line 159
    .line 160
    if-eqz v8, :cond_6

    .line 161
    .line 162
    instance-of v8, v7, Landroidx/media3/exoplayer/drm/q;

    .line 163
    .line 164
    if-eqz v8, :cond_6

    .line 165
    .line 166
    invoke-interface {v6}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    if-eq v8, v2, :cond_5

    .line 171
    .line 172
    if-eq v8, v5, :cond_6

    .line 173
    .line 174
    goto/16 :goto_6

    .line 175
    .line 176
    :cond_5
    invoke-interface {v6}, Landroidx/media3/exoplayer/drm/f;->getError()Landroidx/media3/exoplayer/drm/f$a;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    iget-object v1, p0, LO3/u;->g0:Lz3/r;

    .line 184
    .line 185
    iget v2, v0, Landroidx/media3/exoplayer/drm/f$a;->a:I

    .line 186
    .line 187
    invoke-virtual {p0, v0, v1, v3, v2}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    throw p0

    .line 192
    :cond_6
    if-nez v7, :cond_8

    .line 193
    .line 194
    invoke-interface {v6}, Landroidx/media3/exoplayer/drm/f;->getError()Landroidx/media3/exoplayer/drm/f$a;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    if-eqz v1, :cond_7

    .line 199
    .line 200
    new-instance v6, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    const-string v7, "initMediaCryptoIfDrmSessionReady() drmError: "

    .line 203
    .line 204
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_7
    const-string v0, "initMediaCryptoIfDrmSessionReady() The drm session isn\'t open yet"

    .line 223
    .line 224
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    goto/16 :goto_6

    .line 228
    .line 229
    :cond_8
    instance-of v6, v7, Landroidx/media3/exoplayer/drm/q;

    .line 230
    .line 231
    if-eqz v6, :cond_9

    .line 232
    .line 233
    check-cast v7, Landroidx/media3/exoplayer/drm/q;

    .line 234
    .line 235
    iget-object v6, v7, Landroidx/media3/exoplayer/drm/q;->b:[B

    .line 236
    .line 237
    iget-object v7, v7, Landroidx/media3/exoplayer/drm/q;->a:Ljava/util/UUID;

    .line 238
    .line 239
    :try_start_0
    new-instance v8, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    const-string v1, " sessionId: "

    .line 248
    .line 249
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    const/4 v1, 0x2

    .line 253
    invoke-static {v6, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    new-instance v1, Landroid/media/MediaCrypto;

    .line 268
    .line 269
    invoke-direct {v1, v7, v6}, Landroid/media/MediaCrypto;-><init>(Ljava/util/UUID;[B)V

    .line 270
    .line 271
    .line 272
    iput-object v1, p0, LO3/u;->l0:Landroid/media/MediaCrypto;
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 273
    .line 274
    goto :goto_3

    .line 275
    :catch_0
    move-exception v0

    .line 276
    new-instance v1, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    const-string v2, "initMediaCryptoIfDrmSessionReady() ERROR msg: "

    .line 279
    .line 280
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    iget-object v1, p0, LO3/u;->g0:Lz3/r;

    .line 298
    .line 299
    const/16 v2, 0x1776

    .line 300
    .line 301
    invoke-virtual {p0, v0, v1, v3, v2}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    throw p0

    .line 306
    :cond_9
    :goto_3
    :try_start_1
    iget-object v1, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 307
    .line 308
    if-eqz v1, :cond_b

    .line 309
    .line 310
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 311
    .line 312
    .line 313
    move-result v1

    .line 314
    const/4 v6, 0x3

    .line 315
    if-eq v1, v6, :cond_a

    .line 316
    .line 317
    iget-object v1, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 318
    .line 319
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    if-ne v1, v5, :cond_b

    .line 324
    .line 325
    goto :goto_4

    .line 326
    :catch_1
    move-exception v1

    .line 327
    goto :goto_7

    .line 328
    :cond_a
    :goto_4
    iget-object v1, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 329
    .line 330
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    .line 332
    .line 333
    invoke-interface {v1, v4}, Landroidx/media3/exoplayer/drm/f;->e(Ljava/lang/String;)Z

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    if-eqz v1, :cond_b

    .line 338
    .line 339
    goto :goto_5

    .line 340
    :cond_b
    move v2, v3

    .line 341
    :goto_5
    iget-object v1, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 342
    .line 343
    invoke-virtual {p0, v1, v2}, LO3/u;->U(Landroid/media/MediaCrypto;Z)V
    :try_end_1
    .catch LO3/u$a; {:try_start_1 .. :try_end_1} :catch_1

    .line 344
    .line 345
    .line 346
    :goto_6
    iget-object v0, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 347
    .line 348
    if-eqz v0, :cond_c

    .line 349
    .line 350
    iget-object v1, p0, LO3/u;->p0:LO3/o;

    .line 351
    .line 352
    if-nez v1, :cond_c

    .line 353
    .line 354
    invoke-virtual {v0}, Landroid/media/MediaCrypto;->release()V

    .line 355
    .line 356
    .line 357
    const/4 v0, 0x0

    .line 358
    iput-object v0, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 359
    .line 360
    return-void

    .line 361
    :goto_7
    const/16 v2, 0xfa1

    .line 362
    .line 363
    invoke-virtual {p0, v1, v0, v3, v2}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    throw p0

    .line 368
    :cond_c
    :goto_8
    return-void
.end method

.method public final U(Landroid/media/MediaCrypto;Z)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/u$a;,
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v6, p2

    .line 4
    .line 5
    iget-object v9, v1, LO3/u;->g0:Lz3/r;

    .line 6
    .line 7
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "maybeInitCodecOrBypass() inputFormat: "

    .line 13
    .line 14
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, v1, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 28
    .line 29
    const/4 v10, 0x0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    :try_start_0
    invoke-virtual {v1, v6}, LO3/u;->J(Z)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v2, Ljava/util/ArrayDeque;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v2, v1, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 42
    .line 43
    check-cast v0, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_0

    .line 50
    .line 51
    iget-object v2, v1, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, LO3/r;

    .line 59
    .line 60
    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catch_0
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    :goto_0
    iput-object v10, v1, LO3/u;->v0:LO3/u$a;
    :try_end_0
    .catch LO3/y$b; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :goto_1
    new-instance v1, LO3/u$a;

    .line 70
    .line 71
    const v2, -0xc34e

    .line 72
    .line 73
    .line 74
    invoke-direct {v1, v9, v0, v6, v2}, LO3/u$a;-><init>(Lz3/r;LO3/y$b;ZI)V

    .line 75
    .line 76
    .line 77
    throw v1

    .line 78
    :cond_1
    :goto_2
    iget-object v0, v1, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_8

    .line 85
    .line 86
    iget-object v11, v1, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 87
    .line 88
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    :goto_3
    iget-object v0, v1, LO3/u;->p0:LO3/o;

    .line 92
    .line 93
    if-nez v0, :cond_7

    .line 94
    .line 95
    invoke-virtual {v11}, Ljava/util/ArrayDeque;->peekFirst()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    move-object v7, v0

    .line 100
    check-cast v7, LO3/r;

    .line 101
    .line 102
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v9}, LO3/u;->V(Lz3/r;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-nez v0, :cond_2

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_2
    invoke-virtual {v1, v7}, LO3/u;->t0(LO3/r;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_3

    .line 117
    .line 118
    :goto_4
    return-void

    .line 119
    :cond_3
    move-object/from16 v12, p1

    .line 120
    .line 121
    :try_start_1
    invoke-virtual {v1, v7, v12}, LO3/u;->R(LO3/r;Landroid/media/MediaCrypto;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :catch_1
    move-exception v0

    .line 126
    move-object v4, v0

    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v2, "Failed to initialize decoder: "

    .line 130
    .line 131
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0, v4}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v11}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    new-instance v2, LO3/u$a;

    .line 148
    .line 149
    new-instance v0, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    const-string v3, "Decoder init failed: "

    .line 152
    .line 153
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget-object v3, v7, LO3/r;->a:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v3, ", "

    .line 162
    .line 163
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    instance-of v0, v4, Landroid/media/MediaCodec$CodecException;

    .line 174
    .line 175
    if-eqz v0, :cond_4

    .line 176
    .line 177
    move-object v0, v4

    .line 178
    check-cast v0, Landroid/media/MediaCodec$CodecException;

    .line 179
    .line 180
    invoke-virtual {v0}, Landroid/media/MediaCodec$CodecException;->getDiagnosticInfo()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    move-object v8, v0

    .line 185
    goto :goto_5

    .line 186
    :cond_4
    move-object v8, v10

    .line 187
    :goto_5
    iget-object v5, v9, Lz3/r;->o:Ljava/lang/String;

    .line 188
    .line 189
    invoke-direct/range {v2 .. v8}, LO3/u$a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ZLO3/r;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, v2}, LO3/u;->W(Ljava/lang/Exception;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, v1, LO3/u;->v0:LO3/u$a;

    .line 196
    .line 197
    if-nez v0, :cond_5

    .line 198
    .line 199
    iput-object v2, v1, LO3/u;->v0:LO3/u$a;

    .line 200
    .line 201
    goto :goto_6

    .line 202
    :cond_5
    new-instance v13, LO3/u$a;

    .line 203
    .line 204
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v14

    .line 208
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 209
    .line 210
    .line 211
    move-result-object v15

    .line 212
    iget-object v2, v0, LO3/u$a;->a:Ljava/lang/String;

    .line 213
    .line 214
    iget-boolean v3, v0, LO3/u$a;->b:Z

    .line 215
    .line 216
    iget-object v4, v0, LO3/u$a;->c:LO3/r;

    .line 217
    .line 218
    iget-object v0, v0, LO3/u$a;->d:Ljava/lang/String;

    .line 219
    .line 220
    move-object/from16 v19, v0

    .line 221
    .line 222
    move-object/from16 v16, v2

    .line 223
    .line 224
    move/from16 v17, v3

    .line 225
    .line 226
    move-object/from16 v18, v4

    .line 227
    .line 228
    invoke-direct/range {v13 .. v19}, LO3/u$a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ZLO3/r;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    iput-object v13, v1, LO3/u;->v0:LO3/u$a;

    .line 232
    .line 233
    :goto_6
    invoke-virtual {v11}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-nez v0, :cond_6

    .line 238
    .line 239
    goto/16 :goto_3

    .line 240
    .line 241
    :cond_6
    iget-object v0, v1, LO3/u;->v0:LO3/u$a;

    .line 242
    .line 243
    throw v0

    .line 244
    :cond_7
    iput-object v10, v1, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 245
    .line 246
    return-void

    .line 247
    :cond_8
    new-instance v0, LO3/u$a;

    .line 248
    .line 249
    const v1, -0xc34f

    .line 250
    .line 251
    .line 252
    invoke-direct {v0, v9, v10, v6, v1}, LO3/u$a;-><init>(Lz3/r;LO3/y$b;ZI)V

    .line 253
    .line 254
    .line 255
    throw v0
.end method

.method public V(Lz3/r;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public abstract W(Ljava/lang/Exception;)V
.end method

.method public abstract X(Ljava/lang/String;JJ)V
.end method

.method public abstract Y(LI3/b;)V
.end method

.method public abstract Z(Ljava/lang/String;)V
.end method

.method public final a(Lz3/r;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LO3/u;->W:LI/W;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LO3/u;->w0(LI/W;Lz3/r;)I

    .line 4
    .line 5
    .line 6
    move-result p0
    :try_end_0
    .catch LO3/y$b; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    const/16 v1, 0xfa2

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p0, v0, p1, v2, v1}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    throw p0
.end method

.method public a0(LI3/b0;)LI3/f;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LO3/u;->W0:Z

    .line 3
    .line 4
    iget-object v1, p1, LI3/b0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Lz3/r;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v3, v1, Lz3/r;->o:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v3, :cond_20

    .line 15
    .line 16
    const-string v4, "video/av01"

    .line 17
    .line 18
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    const/16 v6, 0x10

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    if-nez v5, :cond_5

    .line 26
    .line 27
    const-string v5, "video/x-vnd.on2.vp9"

    .line 28
    .line 29
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-nez v5, :cond_5

    .line 34
    .line 35
    const-string v5, "video/dolby-vision"

    .line 36
    .line 37
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    if-eqz v8, :cond_6

    .line 42
    .line 43
    sget-object v8, LC3/l;->a:[B

    .line 44
    .line 45
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_0

    .line 50
    .line 51
    :goto_0
    move-object v3, v7

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-static {v1}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-nez v3, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v3, Ljava/lang/Integer;

    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eq v3, v6, :cond_4

    .line 69
    .line 70
    const/16 v5, 0x20

    .line 71
    .line 72
    if-eq v3, v5, :cond_4

    .line 73
    .line 74
    const/16 v5, 0x100

    .line 75
    .line 76
    if-eq v3, v5, :cond_4

    .line 77
    .line 78
    const/16 v5, 0x200

    .line 79
    .line 80
    if-eq v3, v5, :cond_3

    .line 81
    .line 82
    const/16 v5, 0x400

    .line 83
    .line 84
    if-eq v3, v5, :cond_2

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    move-object v3, v4

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    const-string v3, "video/avc"

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_4
    const-string v3, "video/hevc"

    .line 93
    .line 94
    :goto_1
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_6

    .line 99
    .line 100
    :cond_5
    iget-object v3, v1, Lz3/r;->r:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-nez v3, :cond_6

    .line 107
    .line 108
    invoke-virtual {v1}, Lz3/r;->a()Lz3/r$a;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    iput-object v7, v1, Lz3/r$a;->q:Ljava/util/List;

    .line 113
    .line 114
    new-instance v3, Lz3/r;

    .line 115
    .line 116
    invoke-direct {v3, v1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 117
    .line 118
    .line 119
    move-object v11, v3

    .line 120
    goto :goto_2

    .line 121
    :cond_6
    move-object v11, v1

    .line 122
    :goto_2
    iget-object p1, p1, LI3/b0;->a:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast p1, Landroidx/media3/exoplayer/drm/f;

    .line 125
    .line 126
    invoke-virtual {p0, p1}, LO3/u;->q0(Landroidx/media3/exoplayer/drm/f;)V

    .line 127
    .line 128
    .line 129
    iput-object v11, p0, LO3/u;->g0:Lz3/r;

    .line 130
    .line 131
    iget-boolean p1, p0, LO3/u;->J0:Z

    .line 132
    .line 133
    if-eqz p1, :cond_7

    .line 134
    .line 135
    iput-boolean v0, p0, LO3/u;->L0:Z

    .line 136
    .line 137
    return-object v7

    .line 138
    :cond_7
    iget-object p1, p0, LO3/u;->p0:LO3/o;

    .line 139
    .line 140
    if-nez p1, :cond_8

    .line 141
    .line 142
    iput-object v7, p0, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 143
    .line 144
    invoke-virtual {p0}, LO3/u;->T()V

    .line 145
    .line 146
    .line 147
    return-object v7

    .line 148
    :cond_8
    iget-object v1, p0, LO3/u;->w0:LO3/r;

    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    iget-object v10, p0, LO3/u;->q0:Lz3/r;

    .line 154
    .line 155
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    iget-object v3, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 159
    .line 160
    iget-object v4, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 161
    .line 162
    const/4 v5, 0x3

    .line 163
    const/4 v7, 0x2

    .line 164
    if-ne v3, v4, :cond_9

    .line 165
    .line 166
    goto/16 :goto_3

    .line 167
    .line 168
    :cond_9
    if-eqz v4, :cond_1f

    .line 169
    .line 170
    if-nez v3, :cond_a

    .line 171
    .line 172
    goto/16 :goto_9

    .line 173
    .line 174
    :cond_a
    invoke-interface {v4}, Landroidx/media3/exoplayer/drm/f;->b()LH3/b;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    if-nez v8, :cond_b

    .line 179
    .line 180
    goto/16 :goto_9

    .line 181
    .line 182
    :cond_b
    invoke-interface {v3}, Landroidx/media3/exoplayer/drm/f;->b()LH3/b;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    if-eqz v9, :cond_1f

    .line 187
    .line 188
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    move-result-object v12

    .line 192
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    invoke-virtual {v12, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v9

    .line 200
    if-nez v9, :cond_c

    .line 201
    .line 202
    goto/16 :goto_9

    .line 203
    .line 204
    :cond_c
    instance-of v8, v8, Landroidx/media3/exoplayer/drm/q;

    .line 205
    .line 206
    if-nez v8, :cond_d

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_d
    invoke-interface {v4}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 210
    .line 211
    .line 212
    move-result-object v8

    .line 213
    invoke-interface {v3}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    invoke-virtual {v8, v9}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    if-nez v8, :cond_e

    .line 222
    .line 223
    goto/16 :goto_9

    .line 224
    .line 225
    :cond_e
    sget-object v8, Lz3/k;->f:Ljava/util/UUID;

    .line 226
    .line 227
    invoke-interface {v3}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-virtual {v8, v3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    if-nez v3, :cond_1f

    .line 236
    .line 237
    invoke-interface {v4}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    invoke-virtual {v8, v3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    if-eqz v3, :cond_f

    .line 246
    .line 247
    goto/16 :goto_9

    .line 248
    .line 249
    :cond_f
    iget-boolean v3, v1, LO3/r;->f:Z

    .line 250
    .line 251
    if-nez v3, :cond_11

    .line 252
    .line 253
    invoke-interface {v4}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    if-eq v3, v7, :cond_1f

    .line 258
    .line 259
    invoke-interface {v4}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-eq v3, v5, :cond_10

    .line 264
    .line 265
    invoke-interface {v4}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    const/4 v8, 0x4

    .line 270
    if-ne v3, v8, :cond_11

    .line 271
    .line 272
    :cond_10
    iget-object v3, v11, Lz3/r;->o:Ljava/lang/String;

    .line 273
    .line 274
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    invoke-interface {v4, v3}, Landroidx/media3/exoplayer/drm/f;->e(Ljava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    if-eqz v3, :cond_11

    .line 282
    .line 283
    goto/16 :goto_9

    .line 284
    .line 285
    :cond_11
    :goto_3
    iget-object v3, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 286
    .line 287
    iget-object v4, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 288
    .line 289
    if-eq v3, v4, :cond_12

    .line 290
    .line 291
    move v3, v0

    .line 292
    goto :goto_4

    .line 293
    :cond_12
    move v3, v2

    .line 294
    :goto_4
    invoke-virtual {p0}, LO3/u;->O()LO3/u$c;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    iget-boolean v4, v4, LO3/u$c;->e:Z

    .line 299
    .line 300
    invoke-virtual {p0, v1, v10, v11, v4}, LO3/u;->B(LO3/r;Lz3/r;Lz3/r;Z)LI3/f;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    iget v8, v4, LI3/f;->d:I

    .line 305
    .line 306
    if-eqz v8, :cond_1b

    .line 307
    .line 308
    if-eq v8, v0, :cond_17

    .line 309
    .line 310
    if-eq v8, v7, :cond_15

    .line 311
    .line 312
    if-ne v8, v5, :cond_14

    .line 313
    .line 314
    invoke-virtual {p0, v11}, LO3/u;->x0(Lz3/r;)Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    if-nez v0, :cond_13

    .line 319
    .line 320
    :goto_5
    move v13, v6

    .line 321
    goto :goto_8

    .line 322
    :cond_13
    iput-object v11, p0, LO3/u;->q0:Lz3/r;

    .line 323
    .line 324
    if-eqz v3, :cond_1c

    .line 325
    .line 326
    invoke-virtual {p0}, LO3/u;->E()Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-nez v0, :cond_1c

    .line 331
    .line 332
    :goto_6
    move v13, v7

    .line 333
    goto :goto_8

    .line 334
    :cond_14
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 335
    .line 336
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 337
    .line 338
    .line 339
    throw p0

    .line 340
    :cond_15
    invoke-virtual {p0, v11}, LO3/u;->x0(Lz3/r;)Z

    .line 341
    .line 342
    .line 343
    move-result v9

    .line 344
    if-nez v9, :cond_16

    .line 345
    .line 346
    goto :goto_5

    .line 347
    :cond_16
    iput-boolean v0, p0, LO3/u;->M0:Z

    .line 348
    .line 349
    iput v0, p0, LO3/u;->N0:I

    .line 350
    .line 351
    iput-boolean v2, p0, LO3/u;->z0:Z

    .line 352
    .line 353
    iput-object v11, p0, LO3/u;->q0:Lz3/r;

    .line 354
    .line 355
    if-eqz v3, :cond_1c

    .line 356
    .line 357
    invoke-virtual {p0}, LO3/u;->E()Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-nez v0, :cond_1c

    .line 362
    .line 363
    goto :goto_6

    .line 364
    :cond_17
    invoke-virtual {p0, v11}, LO3/u;->x0(Lz3/r;)Z

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    if-nez v9, :cond_18

    .line 369
    .line 370
    goto :goto_5

    .line 371
    :cond_18
    iput-object v11, p0, LO3/u;->q0:Lz3/r;

    .line 372
    .line 373
    if-eqz v3, :cond_19

    .line 374
    .line 375
    invoke-virtual {p0}, LO3/u;->E()Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-nez v0, :cond_1c

    .line 380
    .line 381
    goto :goto_6

    .line 382
    :cond_19
    iget-boolean v3, p0, LO3/u;->Q0:Z

    .line 383
    .line 384
    if-eqz v3, :cond_1c

    .line 385
    .line 386
    iput v0, p0, LO3/u;->O0:I

    .line 387
    .line 388
    iget-boolean v3, p0, LO3/u;->y0:Z

    .line 389
    .line 390
    if-eqz v3, :cond_1a

    .line 391
    .line 392
    iput v5, p0, LO3/u;->P0:I

    .line 393
    .line 394
    goto :goto_6

    .line 395
    :cond_1a
    iput v0, p0, LO3/u;->P0:I

    .line 396
    .line 397
    goto :goto_7

    .line 398
    :cond_1b
    invoke-virtual {p0}, LO3/u;->D()V

    .line 399
    .line 400
    .line 401
    :cond_1c
    :goto_7
    move v13, v2

    .line 402
    :goto_8
    if-eqz v8, :cond_1e

    .line 403
    .line 404
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 405
    .line 406
    if-ne v0, p1, :cond_1d

    .line 407
    .line 408
    iget p0, p0, LO3/u;->P0:I

    .line 409
    .line 410
    if-ne p0, v5, :cond_1e

    .line 411
    .line 412
    :cond_1d
    new-instance v8, LI3/f;

    .line 413
    .line 414
    iget-object v9, v1, LO3/r;->a:Ljava/lang/String;

    .line 415
    .line 416
    const/4 v12, 0x0

    .line 417
    invoke-direct/range {v8 .. v13}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 418
    .line 419
    .line 420
    return-object v8

    .line 421
    :cond_1e
    return-object v4

    .line 422
    :cond_1f
    :goto_9
    invoke-virtual {p0}, LO3/u;->D()V

    .line 423
    .line 424
    .line 425
    new-instance v8, LI3/f;

    .line 426
    .line 427
    const/16 v13, 0x80

    .line 428
    .line 429
    iget-object v9, v1, LO3/r;->a:Ljava/lang/String;

    .line 430
    .line 431
    const/4 v12, 0x0

    .line 432
    invoke-direct/range {v8 .. v13}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 433
    .line 434
    .line 435
    return-object v8

    .line 436
    :cond_20
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 437
    .line 438
    const-string v0, "Sample MIME type is null."

    .line 439
    .line 440
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    const/16 v0, 0xfa5

    .line 444
    .line 445
    invoke-virtual {p0, p1, v1, v2, v0}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    throw p0
.end method

.method public abstract b0(Lz3/r;Landroid/media/MediaFormat;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation
.end method

.method public c0(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public d0(J)V
    .locals 3

    .line 1
    iput-wide p1, p0, LO3/u;->b1:J

    .line 2
    .line 3
    :goto_0
    iget-object v0, p0, LO3/u;->d0:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LO3/u$c;

    .line 16
    .line 17
    iget-wide v1, v1, LO3/u$c;->a:J

    .line 18
    .line 19
    cmp-long v1, p1, v1

    .line 20
    .line 21
    if-ltz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, LO3/u$c;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, LO3/u;->p0(LO3/u$c;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LO3/u;->e0()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method public abstract e0()V
.end method

.method public f0(LH3/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final g0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget v0, p0, LO3/u;->P0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    iput-boolean v1, p0, LO3/u;->V0:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LO3/u;->k0()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const-string v0, "reinitializeCodec()"

    .line 19
    .line 20
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LO3/u;->j0()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LO3/u;->T()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    invoke-virtual {p0}, LO3/u;->H()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, LO3/u;->y0()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    invoke-virtual {p0}, LO3/u;->H()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public abstract h0(JJLO3/o;Ljava/nio/ByteBuffer;IIIJZZLz3/r;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation
.end method

.method public handleMessage(ILjava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    if-eq p1, v0, :cond_f

    .line 4
    .line 5
    const/16 v0, 0x15

    .line 6
    .line 7
    if-eq p1, v0, :cond_6

    .line 8
    .line 9
    const/16 v0, 0x16

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    check-cast p2, LUf/L;

    .line 21
    .line 22
    iget-object v0, p0, LO3/u;->i1:LUf/L;

    .line 23
    .line 24
    invoke-virtual {v0, p2}, LUf/L;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    const/16 v0, 0x1f

    .line 33
    .line 34
    if-lt p1, v0, :cond_5

    .line 35
    .line 36
    new-instance p1, Ljava/util/HashSet;

    .line 37
    .line 38
    invoke-direct {p1, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Ljava/util/HashSet;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, LO3/u;->i1:LUf/L;

    .line 47
    .line 48
    invoke-virtual {v1}, LUf/C;->r()LUf/z0;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p1, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_2

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object v1, p0, LO3/u;->p0:LO3/o;

    .line 75
    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_4

    .line 83
    .line 84
    new-instance v2, Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v1, v2}, LO3/o;->p(Ljava/util/ArrayList;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-nez v0, :cond_5

    .line 97
    .line 98
    new-instance v0, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v1, v0}, LO3/o;->o(Ljava/util/ArrayList;)V

    .line 104
    .line 105
    .line 106
    :cond_5
    iput-object p2, p0, LO3/u;->i1:LUf/L;

    .line 107
    .line 108
    return-void

    .line 109
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    check-cast p2, LI3/b;

    .line 113
    .line 114
    iput-object p2, p0, LO3/u;->g1:LI3/b;

    .line 115
    .line 116
    iget-object p0, p0, LO3/u;->p0:LO3/o;

    .line 117
    .line 118
    if-eqz p0, :cond_e

    .line 119
    .line 120
    new-instance p1, Landroid/os/Bundle;

    .line 121
    .line 122
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 123
    .line 124
    .line 125
    iget-object p2, p2, LI3/b;->a:Ljava/util/Map;

    .line 126
    .line 127
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    :cond_7
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_d

    .line 140
    .line 141
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Ljava/util/Map$Entry;

    .line 146
    .line 147
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    check-cast v1, Ljava/lang/String;

    .line 152
    .line 153
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-nez v0, :cond_8

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_8
    instance-of v2, v0, Ljava/lang/Integer;

    .line 161
    .line 162
    if-eqz v2, :cond_9

    .line 163
    .line 164
    check-cast v0, Ljava/lang/Integer;

    .line 165
    .line 166
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 171
    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_9
    instance-of v2, v0, Ljava/lang/Long;

    .line 175
    .line 176
    if-eqz v2, :cond_a

    .line 177
    .line 178
    check-cast v0, Ljava/lang/Long;

    .line 179
    .line 180
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 181
    .line 182
    .line 183
    move-result-wide v2

    .line 184
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_a
    instance-of v2, v0, Ljava/lang/Float;

    .line 189
    .line 190
    if-eqz v2, :cond_b

    .line 191
    .line 192
    check-cast v0, Ljava/lang/Float;

    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 199
    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_b
    instance-of v2, v0, Ljava/lang/String;

    .line 203
    .line 204
    if-eqz v2, :cond_c

    .line 205
    .line 206
    check-cast v0, Ljava/lang/String;

    .line 207
    .line 208
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_c
    instance-of v2, v0, Ljava/nio/ByteBuffer;

    .line 213
    .line 214
    if-eqz v2, :cond_7

    .line 215
    .line 216
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    new-array v2, v2, [B

    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1, v1, v2}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 232
    .line 233
    .line 234
    goto :goto_1

    .line 235
    :cond_d
    invoke-interface {p0, p1}, LO3/o;->b(Landroid/os/Bundle;)V

    .line 236
    .line 237
    .line 238
    :cond_e
    :goto_2
    return-void

    .line 239
    :cond_f
    check-cast p2, Landroidx/media3/exoplayer/j$a;

    .line 240
    .line 241
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    iput-object p2, p0, LO3/u;->k0:Landroidx/media3/exoplayer/j$a;

    .line 245
    .line 246
    return-void
.end method

.method public final i0(I)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->c:LI3/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/b0;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LO3/u;->Y:LH3/f;

    .line 7
    .line 8
    invoke-virtual {v1}, LH3/f;->g()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    or-int/2addr p1, v2

    .line 13
    invoke-virtual {p0, v0, v1, p1}, Landroidx/media3/exoplayer/a;->y(LI3/b0;LH3/f;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v3, -0x5

    .line 18
    const/4 v4, 0x1

    .line 19
    if-ne p1, v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, LO3/u;->a0(LI3/b0;)LI3/f;

    .line 22
    .line 23
    .line 24
    return v4

    .line 25
    :cond_0
    const/4 v0, -0x4

    .line 26
    if-ne p1, v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1, v2}, LH3/a;->e(I)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iput-boolean v4, p0, LO3/u;->U0:Z

    .line 35
    .line 36
    invoke-virtual {p0}, LO3/u;->g0()V

    .line 37
    .line 38
    .line 39
    :cond_1
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final j(JJ)J
    .locals 6

    .line 1
    iget-boolean v5, p0, LO3/u;->D0:Z

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    invoke-virtual/range {v0 .. v5}, LO3/u;->N(JJZ)J

    .line 7
    .line 8
    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public final j0()V
    .locals 3

    .line 1
    const-string v0, "releaseCodec()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    iget-object v1, p0, LO3/u;->p0:LO3/o;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v1}, LO3/o;->release()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, LO3/u;->Z0:LI3/e;

    .line 15
    .line 16
    iget v2, v1, LI3/e;->b:I

    .line 17
    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    iput v2, v1, LI3/e;->b:I

    .line 21
    .line 22
    iget-object v1, p0, LO3/u;->w0:LO3/r;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v1, v1, LO3/r;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, LO3/u;->Z(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_3

    .line 35
    :cond_0
    :goto_0
    iput-object v0, p0, LO3/u;->p0:LO3/o;

    .line 36
    .line 37
    :try_start_1
    iget-object v1, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/media/MediaCrypto;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_1
    move-exception v1

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    :goto_1
    iput-object v0, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 48
    .line 49
    invoke-virtual {p0, v0}, LO3/u;->o0(Landroidx/media3/exoplayer/drm/f;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, LO3/u;->n0()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :goto_2
    iput-object v0, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, LO3/u;->o0(Landroidx/media3/exoplayer/drm/f;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, LO3/u;->n0()V

    .line 62
    .line 63
    .line 64
    throw v1

    .line 65
    :goto_3
    iput-object v0, p0, LO3/u;->p0:LO3/o;

    .line 66
    .line 67
    :try_start_2
    iget-object v2, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 68
    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    invoke-virtual {v2}, Landroid/media/MediaCrypto;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 72
    .line 73
    .line 74
    goto :goto_4

    .line 75
    :catchall_2
    move-exception v1

    .line 76
    goto :goto_5

    .line 77
    :cond_2
    :goto_4
    iput-object v0, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 78
    .line 79
    invoke-virtual {p0, v0}, LO3/u;->o0(Landroidx/media3/exoplayer/drm/f;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, LO3/u;->n0()V

    .line 83
    .line 84
    .line 85
    throw v1

    .line 86
    :goto_5
    iput-object v0, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 87
    .line 88
    invoke-virtual {p0, v0}, LO3/u;->o0(Landroidx/media3/exoplayer/drm/f;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, LO3/u;->n0()V

    .line 92
    .line 93
    .line 94
    throw v1
.end method

.method public abstract k0()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation
.end method

.method public l(FF)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iput p1, p0, LO3/u;->n0:F

    .line 2
    .line 3
    iput p2, p0, LO3/u;->o0:F

    .line 4
    .line 5
    iget-object p1, p0, LO3/u;->q0:Lz3/r;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LO3/u;->x0(Lz3/r;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final l0()V
    .locals 3

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide v0, p0, LO3/u;->T0:J

    .line 7
    .line 8
    invoke-virtual {p0}, LO3/u;->O()LO3/u$c;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iput-wide v0, v2, LO3/u$c;->f:J

    .line 13
    .line 14
    iput-wide v0, p0, LO3/u;->b1:J

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, LO3/u;->L0:Z

    .line 18
    .line 19
    iget-object v1, p0, LO3/u;->b0:LO3/h;

    .line 20
    .line 21
    invoke-virtual {v1}, LO3/h;->g()V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LO3/u;->a0:LH3/f;

    .line 25
    .line 26
    invoke-virtual {v1}, LH3/f;->g()V

    .line 27
    .line 28
    .line 29
    iput-boolean v0, p0, LO3/u;->K0:Z

    .line 30
    .line 31
    iget-object p0, p0, LO3/u;->e0:LK3/S;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    sget-object v1, LA3/l;->a:Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    iput-object v1, p0, LK3/S;->a:Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    iput v0, p0, LK3/S;->c:I

    .line 41
    .line 42
    const/4 v0, 0x2

    .line 43
    iput v0, p0, LK3/S;->b:I

    .line 44
    .line 45
    return-void
.end method

.method public m0()V
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, LO3/u;->F0:I

    .line 3
    .line 4
    iget-object v1, p0, LO3/u;->Z:LH3/f;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iput-object v2, v1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    iput v0, p0, LO3/u;->G0:I

    .line 10
    .line 11
    iput-object v2, p0, LO3/u;->H0:Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    iput-wide v0, p0, LO3/u;->T0:J

    .line 19
    .line 20
    invoke-virtual {p0}, LO3/u;->O()LO3/u$c;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iput-wide v0, v2, LO3/u$c;->f:J

    .line 25
    .line 26
    iput-wide v0, p0, LO3/u;->b1:J

    .line 27
    .line 28
    iput-wide v0, p0, LO3/u;->E0:J

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    iput-boolean v2, p0, LO3/u;->R0:Z

    .line 32
    .line 33
    iput-wide v0, p0, LO3/u;->C0:J

    .line 34
    .line 35
    iput-boolean v2, p0, LO3/u;->Q0:Z

    .line 36
    .line 37
    iput-boolean v2, p0, LO3/u;->z0:Z

    .line 38
    .line 39
    iput-boolean v2, p0, LO3/u;->A0:Z

    .line 40
    .line 41
    iput-boolean v2, p0, LO3/u;->I0:Z

    .line 42
    .line 43
    iput v2, p0, LO3/u;->O0:I

    .line 44
    .line 45
    iput v2, p0, LO3/u;->P0:I

    .line 46
    .line 47
    iget-boolean v0, p0, LO3/u;->M0:Z

    .line 48
    .line 49
    iput v0, p0, LO3/u;->N0:I

    .line 50
    .line 51
    iput-boolean v2, p0, LO3/u;->e1:Z

    .line 52
    .line 53
    const-wide/16 v0, 0x0

    .line 54
    .line 55
    iput-wide v0, p0, LO3/u;->f1:J

    .line 56
    .line 57
    return-void
.end method

.method public final n0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LO3/u;->m0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LO3/u;->Y0:LI3/k;

    .line 6
    .line 7
    iput-object v0, p0, LO3/u;->u0:Ljava/util/ArrayDeque;

    .line 8
    .line 9
    iput-object v0, p0, LO3/u;->w0:LO3/r;

    .line 10
    .line 11
    iput-object v0, p0, LO3/u;->q0:Lz3/r;

    .line 12
    .line 13
    iput-object v0, p0, LO3/u;->r0:Landroid/media/MediaFormat;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, LO3/u;->s0:Z

    .line 17
    .line 18
    iput-boolean v0, p0, LO3/u;->S0:Z

    .line 19
    .line 20
    const/high16 v1, -0x40800000    # -1.0f

    .line 21
    .line 22
    iput v1, p0, LO3/u;->t0:F

    .line 23
    .line 24
    iput-boolean v0, p0, LO3/u;->x0:Z

    .line 25
    .line 26
    iput-boolean v0, p0, LO3/u;->y0:Z

    .line 27
    .line 28
    iput-boolean v0, p0, LO3/u;->B0:Z

    .line 29
    .line 30
    iput-boolean v0, p0, LO3/u;->D0:Z

    .line 31
    .line 32
    iput-boolean v0, p0, LO3/u;->M0:Z

    .line 33
    .line 34
    iput v0, p0, LO3/u;->N0:I

    .line 35
    .line 36
    return-void
.end method

.method public final o0(Landroidx/media3/exoplayer/drm/f;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v1, "setCodecDrmSession() sessionState: "

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, " uuid: "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 37
    .line 38
    if-ne v0, p1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v1, 0x0

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {p1, v1}, Landroidx/media3/exoplayer/drm/f;->c(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_0
    iput-object p1, p0, LO3/u;->i0:Landroidx/media3/exoplayer/drm/f;

    .line 53
    .line 54
    return-void
.end method

.method public p()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LO3/u;->g0:Lz3/r;

    .line 3
    .line 4
    sget-object v0, LO3/u$c;->g:LO3/u$c;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/u;->p0(LO3/u$c;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LO3/u;->d0:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p0, LO3/u;->J0:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, LO3/u;->J0:Z

    .line 20
    .line 21
    invoke-virtual {p0}, LO3/u;->l0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p0}, LO3/u;->I()Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final p0(LO3/u$c;)V
    .locals 4

    .line 1
    iput-object p1, p0, LO3/u;->a1:LO3/u$c;

    .line 2
    .line 3
    iget-wide v0, p1, LO3/u$c;->c:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, LO3/u;->c1:Z

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, LO3/u;->c0(J)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final q0(Landroidx/media3/exoplayer/drm/f;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v1, "setCodecDrmSession() sessionState: "

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, " uuid: "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/f;->a()Ljava/util/UUID;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 37
    .line 38
    if-ne v0, p1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v1, 0x0

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {p1, v1}, Landroidx/media3/exoplayer/drm/f;->c(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_0
    iput-object p1, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 53
    .line 54
    return-void
.end method

.method public r(JZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LO3/u;->d0:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->getLast()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, LO3/u$c;

    .line 14
    .line 15
    iput-object p2, p0, LO3/u;->a1:LO3/u$c;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 18
    .line 19
    .line 20
    if-nez p4, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    iput-boolean p1, p0, LO3/u;->U0:Z

    .line 25
    .line 26
    iput-boolean p1, p0, LO3/u;->V0:Z

    .line 27
    .line 28
    iput-boolean p1, p0, LO3/u;->X0:Z

    .line 29
    .line 30
    iget-boolean p2, p0, LO3/u;->J0:Z

    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, LO3/u;->l0()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-virtual {p0}, LO3/u;->I()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, LO3/u;->T()V

    .line 45
    .line 46
    .line 47
    :cond_3
    :goto_0
    iget-object p2, p0, LO3/u;->a1:LO3/u$c;

    .line 48
    .line 49
    iget-object p2, p2, LO3/u$c;->d:LC3/T;

    .line 50
    .line 51
    invoke-virtual {p2}, LC3/T;->h()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-lez p2, :cond_4

    .line 56
    .line 57
    const/4 p2, 0x1

    .line 58
    iput-boolean p2, p0, LO3/u;->W0:Z

    .line 59
    .line 60
    :cond_4
    iget-object p2, p0, LO3/u;->a1:LO3/u$c;

    .line 61
    .line 62
    iget-object p2, p2, LO3/u$c;->d:LC3/T;

    .line 63
    .line 64
    invoke-virtual {p2}, LC3/T;->b()V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, LO3/u;->a1:LO3/u$c;

    .line 68
    .line 69
    iput-boolean p1, p0, LO3/u$c;->e:Z

    .line 70
    .line 71
    return-void
.end method

.method public r0(LH3/f;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public render(JJ)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LO3/u;->X0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, LO3/u;->X0:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LO3/u;->g0()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LO3/u;->Y0:LI3/k;

    .line 12
    .line 13
    if-nez v0, :cond_11

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    :try_start_0
    iget-boolean v2, p0, LO3/u;->V0:Z

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, LO3/u;->k0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto/16 :goto_8

    .line 26
    .line 27
    :catch_1
    move-exception p1

    .line 28
    goto/16 :goto_b

    .line 29
    .line 30
    :cond_1
    iget-object v2, p0, LO3/u;->g0:Lz3/r;

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-virtual {p0, v2}, LO3/u;->i0(I)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    invoke-virtual {p0}, LO3/u;->T()V

    .line 43
    .line 44
    .line 45
    iget-boolean v2, p0, LO3/u;->J0:Z

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    const-string v2, "bypassRender"

    .line 50
    .line 51
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, LO3/u;->A(JJ)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_4
    iget-object v2, p0, LO3/u;->p0:LO3/o;

    .line 67
    .line 68
    if-eqz v2, :cond_b

    .line 69
    .line 70
    iget-object v2, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 76
    .line 77
    .line 78
    move-result-wide v2

    .line 79
    const-string v4, "drainAndFeed"

    .line 80
    .line 81
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :goto_1
    invoke-virtual {p0, p1, p2, p3, p4}, LO3/u;->F(JJ)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    if-eqz v4, :cond_7

    .line 94
    .line 95
    iget-wide v7, p0, LO3/u;->m0:J

    .line 96
    .line 97
    cmp-long v4, v7, v5

    .line 98
    .line 99
    if-eqz v4, :cond_6

    .line 100
    .line 101
    iget-object v4, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 107
    .line 108
    .line 109
    move-result-wide v9

    .line 110
    sub-long/2addr v9, v2

    .line 111
    cmp-long v4, v9, v7

    .line 112
    .line 113
    if-gez v4, :cond_5

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_5
    move v4, v1

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    :goto_2
    move v4, v0

    .line 119
    :goto_3
    if-eqz v4, :cond_7

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_7
    :goto_4
    invoke-virtual {p0}, LO3/u;->G()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_a

    .line 127
    .line 128
    iget-wide p1, p0, LO3/u;->m0:J

    .line 129
    .line 130
    cmp-long p3, p1, v5

    .line 131
    .line 132
    if-eqz p3, :cond_9

    .line 133
    .line 134
    iget-object p3, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 135
    .line 136
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 140
    .line 141
    .line 142
    move-result-wide p3

    .line 143
    sub-long/2addr p3, v2

    .line 144
    cmp-long p1, p3, p1

    .line 145
    .line 146
    if-gez p1, :cond_8

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_8
    move p1, v1

    .line 150
    goto :goto_6

    .line 151
    :cond_9
    :goto_5
    move p1, v0

    .line 152
    :goto_6
    if-eqz p1, :cond_a

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 156
    .line 157
    .line 158
    goto :goto_7

    .line 159
    :cond_b
    iget-object p3, p0, LO3/u;->Z0:LI3/e;

    .line 160
    .line 161
    iget p4, p3, LI3/e;->d:I

    .line 162
    .line 163
    iget-object v2, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    iget-wide v3, p0, Landroidx/media3/exoplayer/a;->l:J

    .line 169
    .line 170
    sub-long/2addr p1, v3

    .line 171
    invoke-interface {v2, p1, p2}, LR3/J;->skipData(J)I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    add-int/2addr p4, p1

    .line 176
    iput p4, p3, LI3/e;->d:I

    .line 177
    .line 178
    invoke-virtual {p0, v0}, LO3/u;->i0(I)Z

    .line 179
    .line 180
    .line 181
    :goto_7
    iget-object p1, p0, LO3/u;->Z0:LI3/e;

    .line 182
    .line 183
    monitor-enter p1

    .line 184
    monitor-exit p1
    :try_end_0
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 185
    return-void

    .line 186
    :goto_8
    instance-of p2, p1, Landroid/media/MediaCodec$CodecException;

    .line 187
    .line 188
    if-eqz p2, :cond_c

    .line 189
    .line 190
    goto :goto_9

    .line 191
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    array-length p4, p3

    .line 196
    if-lez p4, :cond_10

    .line 197
    .line 198
    aget-object p3, p3, v1

    .line 199
    .line 200
    invoke-virtual {p3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p3

    .line 204
    const-string p4, "android.media.MediaCodec"

    .line 205
    .line 206
    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p3

    .line 210
    if-eqz p3, :cond_10

    .line 211
    .line 212
    :goto_9
    invoke-virtual {p0, p1}, LO3/u;->W(Ljava/lang/Exception;)V

    .line 213
    .line 214
    .line 215
    if-eqz p2, :cond_d

    .line 216
    .line 217
    move-object p2, p1

    .line 218
    check-cast p2, Landroid/media/MediaCodec$CodecException;

    .line 219
    .line 220
    invoke-virtual {p2}, Landroid/media/MediaCodec$CodecException;->isRecoverable()Z

    .line 221
    .line 222
    .line 223
    move-result p2

    .line 224
    if-eqz p2, :cond_d

    .line 225
    .line 226
    move v1, v0

    .line 227
    :cond_d
    if-eqz v1, :cond_e

    .line 228
    .line 229
    invoke-virtual {p0}, LO3/u;->j0()V

    .line 230
    .line 231
    .line 232
    :cond_e
    iget-object p2, p0, LO3/u;->w0:LO3/r;

    .line 233
    .line 234
    invoke-virtual {p0, p1, p2}, LO3/u;->C(Ljava/lang/IllegalStateException;LO3/r;)LO3/q;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    iget p2, p1, LO3/q;->a:I

    .line 239
    .line 240
    const/16 p3, 0x44d

    .line 241
    .line 242
    if-ne p2, p3, :cond_f

    .line 243
    .line 244
    const/16 p2, 0xfa6

    .line 245
    .line 246
    goto :goto_a

    .line 247
    :cond_f
    const/16 p2, 0xfa3

    .line 248
    .line 249
    :goto_a
    iget-object p3, p0, LO3/u;->g0:Lz3/r;

    .line 250
    .line 251
    invoke-virtual {p0, p1, p3, v1, p2}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    throw p0

    .line 256
    :cond_10
    throw p1

    .line 257
    :goto_b
    iget-object p2, p0, LO3/u;->g0:Lz3/r;

    .line 258
    .line 259
    invoke-virtual {p1}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 260
    .line 261
    .line 262
    move-result p3

    .line 263
    invoke-static {p3}, LC3/d0;->w(I)I

    .line 264
    .line 265
    .line 266
    move-result p3

    .line 267
    invoke-virtual {p0, p1, p2, v1, p3}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    throw p0

    .line 272
    :cond_11
    const/4 p1, 0x0

    .line 273
    iput-object p1, p0, LO3/u;->Y0:LI3/k;

    .line 274
    .line 275
    throw v0
.end method

.method public s0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final supportsMixedMimeTypeAdaptation()I
    .locals 0

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    return p0
.end method

.method public t0(LO3/r;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public u0()Z
    .locals 3

    .line 1
    iget v0, p0, LO3/u;->P0:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_3

    .line 6
    .line 7
    iget-boolean v1, p0, LO3/u;->x0:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-boolean v1, p0, LO3/u;->S0:Z

    .line 12
    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    :cond_0
    iget-boolean v1, p0, LO3/u;->y0:Z

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-boolean v1, p0, LO3/u;->R0:Z

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v1, 0x2

    .line 25
    if-ne v0, v1, :cond_2

    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p0}, LO3/u;->y0()V
    :try_end_0
    .catch LI3/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p0

    .line 32
    const-string v0, "Failed to update the DRM session, releasing the codec instead."

    .line 33
    .line 34
    invoke-static {v0, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return v2

    .line 38
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_3
    :goto_1
    return v2
.end method

.method public v0(Lz3/r;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public w([Lz3/r;JJLR3/v$b;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LO3/u;->a1:LO3/u$c;

    .line 2
    .line 3
    iget-wide v0, p1, LO3/u$c;->c:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance v4, LO3/u$c;

    .line 15
    .line 16
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    move-wide v7, p2

    .line 22
    move-wide v9, p4

    .line 23
    invoke-direct/range {v4 .. v10}, LO3/u$c;-><init>(JJJ)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v4}, LO3/u;->p0(LO3/u$c;)V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, LO3/u;->d1:Z

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, LO3/u;->e0()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget-object p1, p0, LO3/u;->d0:Ljava/util/ArrayDeque;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    iget-wide v0, p0, LO3/u;->T0:J

    .line 46
    .line 47
    cmp-long v4, v0, v2

    .line 48
    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    iget-wide v4, p0, LO3/u;->b1:J

    .line 52
    .line 53
    cmp-long v6, v4, v2

    .line 54
    .line 55
    if-eqz v6, :cond_3

    .line 56
    .line 57
    cmp-long v0, v4, v0

    .line 58
    .line 59
    if-ltz v0, :cond_3

    .line 60
    .line 61
    :cond_1
    new-instance v4, LO3/u$c;

    .line 62
    .line 63
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    move-wide v7, p2

    .line 69
    move-wide v9, p4

    .line 70
    invoke-direct/range {v4 .. v10}, LO3/u$c;-><init>(JJJ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v4}, LO3/u;->p0(LO3/u$c;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, LO3/u;->a1:LO3/u$c;

    .line 77
    .line 78
    iget-wide p1, p1, LO3/u$c;->c:J

    .line 79
    .line 80
    cmp-long p1, p1, v2

    .line 81
    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    invoke-virtual {p0}, LO3/u;->e0()V

    .line 85
    .line 86
    .line 87
    :cond_2
    return-void

    .line 88
    :cond_3
    new-instance v0, LO3/u$c;

    .line 89
    .line 90
    iget-wide v1, p0, LO3/u;->T0:J

    .line 91
    .line 92
    move-wide v3, p2

    .line 93
    move-wide v5, p4

    .line 94
    invoke-direct/range {v0 .. v6}, LO3/u$c;-><init>(JJJ)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public abstract w0(LI/W;Lz3/r;)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation
.end method

.method public final x0(Lz3/r;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    iget v0, p0, LO3/u;->P0:I

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq v0, v2, :cond_4

    .line 10
    .line 11
    iget v0, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v0, p0, LO3/u;->o0:F

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Landroidx/media3/exoplayer/a;->k:[Lz3/r;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0, p1, v2}, LO3/u;->L(FLz3/r;[Lz3/r;)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iget v0, p0, LO3/u;->t0:F

    .line 31
    .line 32
    cmpl-float v2, v0, p1

    .line 33
    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/high16 v2, -0x40800000    # -1.0f

    .line 38
    .line 39
    cmpl-float v3, p1, v2

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, LO3/u;->D()V

    .line 44
    .line 45
    .line 46
    const/4 p0, 0x0

    .line 47
    return p0

    .line 48
    :cond_2
    cmpl-float v0, v0, v2

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    iget v0, p0, LO3/u;->X:F

    .line 53
    .line 54
    cmpl-float v0, p1, v0

    .line 55
    .line 56
    if-lez v0, :cond_4

    .line 57
    .line 58
    :cond_3
    new-instance v0, Landroid/os/Bundle;

    .line 59
    .line 60
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v2, "operating-rate"

    .line 64
    .line 65
    invoke-virtual {v0, v2, p1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, LO3/u;->p0:LO3/o;

    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-interface {v2, v0}, LO3/o;->b(Landroid/os/Bundle;)V

    .line 74
    .line 75
    .line 76
    iput p1, p0, LO3/u;->t0:F

    .line 77
    .line 78
    :cond_4
    :goto_0
    return v1
.end method

.method public final y0()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const-string v0, "updateDrmSessionV()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/f;->b()LH3/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Landroidx/media3/exoplayer/drm/q;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    :try_start_0
    iget-object v1, p0, LO3/u;->l0:Landroid/media/MediaCrypto;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    check-cast v0, Landroidx/media3/exoplayer/drm/q;

    .line 26
    .line 27
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/q;->b:[B

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/media/MediaCrypto;->setMediaDrmSession([B)V
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    iget-object v1, p0, LO3/u;->g0:Lz3/r;

    .line 35
    .line 36
    const/16 v3, 0x1776

    .line 37
    .line 38
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    throw p0

    .line 43
    :cond_0
    :goto_0
    iget-object v0, p0, LO3/u;->j0:Landroidx/media3/exoplayer/drm/f;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, LO3/u;->o0(Landroidx/media3/exoplayer/drm/f;)V

    .line 46
    .line 47
    .line 48
    iput v2, p0, LO3/u;->O0:I

    .line 49
    .line 50
    iput v2, p0, LO3/u;->P0:I

    .line 51
    .line 52
    return-void
.end method

.method public final z(Landroid/media/MediaFormat;)V
    .locals 4

    .line 1
    iget-object p0, p0, LO3/u;->g1:LI3/b;

    .line 2
    .line 3
    iget-object p0, p0, LI3/b;->a:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/util/Map$Entry;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-virtual {p1, v1, v0}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    instance-of v2, v0, Ljava/lang/Integer;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    check-cast v0, Ljava/lang/Integer;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p1, v1, v0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    instance-of v2, v0, Ljava/lang/Long;

    .line 57
    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    check-cast v0, Ljava/lang/Long;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide v2

    .line 66
    invoke-virtual {p1, v1, v2, v3}, Landroid/media/MediaFormat;->setLong(Ljava/lang/String;J)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    instance-of v2, v0, Ljava/lang/Float;

    .line 71
    .line 72
    if-eqz v2, :cond_4

    .line 73
    .line 74
    check-cast v0, Ljava/lang/Float;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-virtual {p1, v1, v0}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    instance-of v2, v0, Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    check-cast v0, Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {p1, v1, v0}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    instance-of v2, v0, Ljava/nio/ByteBuffer;

    .line 95
    .line 96
    if-eqz v2, :cond_0

    .line 97
    .line 98
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 99
    .line 100
    invoke-virtual {p1, v1, v0}, Landroid/media/MediaFormat;->setByteBuffer(Ljava/lang/String;Ljava/nio/ByteBuffer;)V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_6
    return-void
.end method

.method public final z0(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/u;->a1:LO3/u$c;

    .line 2
    .line 3
    iget-object v0, v0, LO3/u$c;->d:LC3/T;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, LC3/T;->f(J)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lz3/r;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-boolean p2, p0, LO3/u;->c1:Z

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, LO3/u;->r0:Landroid/media/MediaFormat;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, LO3/u;->a1:LO3/u$c;

    .line 22
    .line 23
    iget-object p1, p1, LO3/u$c;->d:LC3/T;

    .line 24
    .line 25
    invoke-virtual {p1}, LC3/T;->e()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lz3/r;

    .line 30
    .line 31
    :cond_0
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iput-object p1, p0, LO3/u;->h0:Lz3/r;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-boolean p1, p0, LO3/u;->s0:Z

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, LO3/u;->h0:Lz3/r;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, LO3/u;->h0:Lz3/r;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, LO3/u;->r0:Landroid/media/MediaFormat;

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2}, LO3/u;->b0(Lz3/r;Landroid/media/MediaFormat;)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p0, LO3/u;->s0:Z

    .line 56
    .line 57
    iput-boolean p1, p0, LO3/u;->c1:Z

    .line 58
    .line 59
    :cond_2
    return-void
.end method
