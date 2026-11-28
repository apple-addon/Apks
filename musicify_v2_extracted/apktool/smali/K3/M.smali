.class public final LK3/M;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/M$d;,
        LK3/M$a;,
        LK3/M$c;,
        LK3/M$f;,
        LK3/M$g;,
        LK3/M$b;,
        LK3/M$e;
    }
.end annotation


# static fields
.field public static final c0:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public A:J

.field public B:J

.field public C:J

.field public D:I

.field public E:Z

.field public F:Z

.field public G:J

.field public H:F

.field public I:Ljava/nio/ByteBuffer;

.field public J:I

.field public K:Ljava/nio/ByteBuffer;

.field public L:Z

.field public M:Z

.field public N:Z

.field public O:Z

.field public P:Z

.field public Q:I

.field public R:Z

.field public S:Lz3/g;

.field public T:Landroid/media/AudioDeviceInfo;

.field public U:I

.field public V:Z

.field public W:J

.field public X:Z

.field public Y:Z

.field public Z:J

.field public final a:Landroid/content/Context;

.field public a0:J

.field public final b:LK3/M$e;

.field public b0:Landroid/os/Handler;

.field public final c:LK3/G;

.field public final d:LK3/X;

.field public final e:LA3/p;

.field public final f:LK3/W;

.field public final g:LUf/l0;

.field public final h:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "LK3/M$f;",
            ">;"
        }
    .end annotation
.end field

.field public i:I

.field public j:LK3/M$a;

.field public final k:LK3/M$g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK3/M$g<",
            "LK3/s;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LK3/M$g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK3/M$g<",
            "LK3/u;",
            ">;"
        }
    .end annotation
.end field

.field public m:LJ3/R0;

.field public n:LK3/Q$a;

.field public o:LK3/M$d;

.field public p:LK3/M$d;

.field public q:LA3/k;

.field public r:LK3/i;

.field public s:LK3/K;

.field public t:LK3/h;

.field public u:Lz3/f;

.field public v:LK3/M$f;

.field public w:LK3/M$f;

.field public x:Lz3/E;

.field public y:Z

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK3/M;->c0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LK3/M$c;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LK3/M$c;->a:Landroid/content/Context;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :goto_0
    iput-object v1, p0, LK3/M;->a:Landroid/content/Context;

    .line 15
    .line 16
    sget-object v1, Lz3/f;->i:Lz3/f;

    .line 17
    .line 18
    iput-object v1, p0, LK3/M;->u:Lz3/f;

    .line 19
    .line 20
    iget-object v1, p1, LK3/M$c;->c:LK3/M$e;

    .line 21
    .line 22
    iput-object v1, p0, LK3/M;->b:LK3/M$e;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    iput v1, p0, LK3/M;->i:I

    .line 26
    .line 27
    iget-object p1, p1, LK3/M$c;->f:LK3/E;

    .line 28
    .line 29
    iput-object p1, p0, LK3/M;->r:LK3/i;

    .line 30
    .line 31
    new-instance p1, LK3/G;

    .line 32
    .line 33
    invoke-direct {p1}, LA3/m;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LK3/M;->c:LK3/G;

    .line 37
    .line 38
    new-instance v2, LK3/X;

    .line 39
    .line 40
    invoke-direct {v2}, LA3/m;-><init>()V

    .line 41
    .line 42
    .line 43
    sget-object v3, LC3/d0;->f:[B

    .line 44
    .line 45
    iput-object v3, v2, LK3/X;->m:[B

    .line 46
    .line 47
    iput-object v2, p0, LK3/M;->d:LK3/X;

    .line 48
    .line 49
    new-instance v3, LA3/p;

    .line 50
    .line 51
    invoke-direct {v3}, LA3/m;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v3, p0, LK3/M;->e:LA3/p;

    .line 55
    .line 56
    new-instance v3, LK3/W;

    .line 57
    .line 58
    invoke-direct {v3}, LA3/m;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object v3, p0, LK3/M;->f:LK3/W;

    .line 62
    .line 63
    invoke-static {v2, p1}, LUf/E;->F(Ljava/lang/Object;Ljava/lang/Object;)LUf/l0;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, LK3/M;->g:LUf/l0;

    .line 68
    .line 69
    const/high16 p1, 0x3f800000    # 1.0f

    .line 70
    .line 71
    iput p1, p0, LK3/M;->H:F

    .line 72
    .line 73
    iput v1, p0, LK3/M;->Q:I

    .line 74
    .line 75
    new-instance p1, Lz3/g;

    .line 76
    .line 77
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, LK3/M;->S:Lz3/g;

    .line 81
    .line 82
    new-instance v2, LK3/M$f;

    .line 83
    .line 84
    sget-object v3, Lz3/E;->d:Lz3/E;

    .line 85
    .line 86
    const-wide/16 v4, 0x0

    .line 87
    .line 88
    const-wide/16 v6, 0x0

    .line 89
    .line 90
    invoke-direct/range {v2 .. v7}, LK3/M$f;-><init>(Lz3/E;JJ)V

    .line 91
    .line 92
    .line 93
    iput-object v2, p0, LK3/M;->w:LK3/M$f;

    .line 94
    .line 95
    iput-object v3, p0, LK3/M;->x:Lz3/E;

    .line 96
    .line 97
    iput-boolean v1, p0, LK3/M;->y:Z

    .line 98
    .line 99
    new-instance p1, Ljava/util/ArrayDeque;

    .line 100
    .line 101
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object p1, p0, LK3/M;->h:Ljava/util/ArrayDeque;

    .line 105
    .line 106
    new-instance p1, LK3/M$g;

    .line 107
    .line 108
    invoke-direct {p1}, LK3/M$g;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p1, p0, LK3/M;->k:LK3/M$g;

    .line 112
    .line 113
    new-instance p1, LK3/M$g;

    .line 114
    .line 115
    invoke-direct {p1}, LK3/M$g;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, LK3/M;->l:LK3/M$g;

    .line 119
    .line 120
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 121
    .line 122
    const/16 v1, 0x22

    .line 123
    .line 124
    const/4 v2, -0x1

    .line 125
    if-lt p1, v1, :cond_2

    .line 126
    .line 127
    if-nez v0, :cond_1

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_1
    invoke-static {v0}, LK3/B;->a(Landroid/content/Context;)I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-eqz p1, :cond_2

    .line 135
    .line 136
    if-eq p1, v2, :cond_2

    .line 137
    .line 138
    move v2, p1

    .line 139
    :cond_2
    :goto_1
    iput v2, p0, LK3/M;->U:I

    .line 140
    .line 141
    return-void
.end method

.method public static i(ILjava/nio/ByteBuffer;)I
    .locals 10

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x2

    .line 6
    const/16 v4, 0x14

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    if-eq p0, v4, :cond_19

    .line 10
    .line 11
    const/16 v0, 0x1e

    .line 12
    .line 13
    const/4 v4, -0x2

    .line 14
    const/4 v6, -0x1

    .line 15
    if-eq p0, v0, :cond_12

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    const/16 v7, 0xa

    .line 19
    .line 20
    packed-switch p0, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    const/16 v3, 0x10

    .line 24
    .line 25
    packed-switch p0, :pswitch_data_1

    .line 26
    .line 27
    .line 28
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v0, "Unexpected audio encoding: "

    .line 31
    .line 32
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :pswitch_0
    new-array p0, v3, [B

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 50
    .line 51
    .line 52
    new-instance p1, LC3/I;

    .line 53
    .line 54
    invoke-direct {p1, p0, v3}, LC3/I;-><init>([BI)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, LZ3/c;->b(LC3/I;)LZ3/c$b;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iget p0, p0, LZ3/c$b;->c:I

    .line 62
    .line 63
    return p0

    .line 64
    :pswitch_1
    const/16 p0, 0x200

    .line 65
    .line 66
    return p0

    .line 67
    :pswitch_2
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    sub-int/2addr v0, v7

    .line 76
    move v1, p0

    .line 77
    :goto_0
    if-gt v1, v0, :cond_2

    .line 78
    .line 79
    add-int/lit8 v7, v1, 0x4

    .line 80
    .line 81
    sget v8, LC3/d0;->a:I

    .line 82
    .line 83
    invoke-virtual {p1, v7}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    sget-object v9, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 92
    .line 93
    if-ne v8, v9, :cond_0

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_0
    invoke-static {v7}, Ljava/lang/Integer;->reverseBytes(I)I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    :goto_1
    and-int/2addr v7, v4

    .line 101
    const v8, -0x78d9046

    .line 102
    .line 103
    .line 104
    if-ne v7, v8, :cond_1

    .line 105
    .line 106
    sub-int/2addr v1, p0

    .line 107
    goto :goto_2

    .line 108
    :cond_1
    add-int/2addr v1, v2

    .line 109
    goto :goto_0

    .line 110
    :cond_2
    move v1, v6

    .line 111
    :goto_2
    if-ne v1, v6, :cond_3

    .line 112
    .line 113
    return v5

    .line 114
    :cond_3
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    add-int/2addr p0, v1

    .line 119
    add-int/lit8 p0, p0, 0x7

    .line 120
    .line 121
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    and-int/lit16 p0, p0, 0xff

    .line 126
    .line 127
    const/16 v0, 0xbb

    .line 128
    .line 129
    if-ne p0, v0, :cond_4

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_4
    move v2, v5

    .line 133
    :goto_3
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    add-int/2addr p0, v1

    .line 138
    if-eqz v2, :cond_5

    .line 139
    .line 140
    const/16 v0, 0x9

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_5
    const/16 v0, 0x8

    .line 144
    .line 145
    :goto_4
    add-int/2addr p0, v0

    .line 146
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    shr-int/lit8 p0, p0, 0x4

    .line 151
    .line 152
    and-int/lit8 p0, p0, 0x7

    .line 153
    .line 154
    const/16 p1, 0x28

    .line 155
    .line 156
    shl-int p0, p1, p0

    .line 157
    .line 158
    mul-int/2addr p0, v3

    .line 159
    return p0

    .line 160
    :pswitch_3
    const/16 p0, 0x800

    .line 161
    .line 162
    return p0

    .line 163
    :pswitch_4
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    sget v1, LC3/d0;->a:I

    .line 168
    .line 169
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 178
    .line 179
    if-ne p1, v1, :cond_6

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_6
    invoke-static {p0}, Ljava/lang/Integer;->reverseBytes(I)I

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    :goto_5
    const/high16 p1, -0x200000

    .line 187
    .line 188
    and-int v1, p0, p1

    .line 189
    .line 190
    if-ne v1, p1, :cond_7

    .line 191
    .line 192
    ushr-int/lit8 p1, p0, 0x13

    .line 193
    .line 194
    and-int/2addr p1, v0

    .line 195
    if-ne p1, v2, :cond_8

    .line 196
    .line 197
    :cond_7
    :goto_6
    move p0, v6

    .line 198
    goto :goto_7

    .line 199
    :cond_8
    ushr-int/lit8 v1, p0, 0x11

    .line 200
    .line 201
    and-int/2addr v1, v0

    .line 202
    if-nez v1, :cond_9

    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_9
    ushr-int/lit8 v4, p0, 0xc

    .line 206
    .line 207
    const/16 v5, 0xf

    .line 208
    .line 209
    and-int/2addr v4, v5

    .line 210
    ushr-int/2addr p0, v7

    .line 211
    and-int/2addr p0, v0

    .line 212
    if-eqz v4, :cond_7

    .line 213
    .line 214
    if-eq v4, v5, :cond_7

    .line 215
    .line 216
    if-ne p0, v0, :cond_a

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_a
    const/16 p0, 0x480

    .line 220
    .line 221
    if-eq v1, v2, :cond_c

    .line 222
    .line 223
    if-eq v1, v3, :cond_e

    .line 224
    .line 225
    if-ne v1, v0, :cond_b

    .line 226
    .line 227
    const/16 p0, 0x180

    .line 228
    .line 229
    goto :goto_7

    .line 230
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 231
    .line 232
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 233
    .line 234
    .line 235
    throw p0

    .line 236
    :cond_c
    if-ne p1, v0, :cond_d

    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_d
    const/16 p0, 0x240

    .line 240
    .line 241
    :cond_e
    :goto_7
    if-eq p0, v6, :cond_f

    .line 242
    .line 243
    return p0

    .line 244
    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 245
    .line 246
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :pswitch_5
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 251
    .line 252
    .line 253
    move-result p0

    .line 254
    add-int/2addr p0, v1

    .line 255
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 256
    .line 257
    .line 258
    move-result p0

    .line 259
    and-int/lit16 p0, p0, 0xf8

    .line 260
    .line 261
    shr-int/2addr p0, v0

    .line 262
    if-le p0, v7, :cond_11

    .line 263
    .line 264
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 265
    .line 266
    .line 267
    move-result p0

    .line 268
    add-int/lit8 p0, p0, 0x4

    .line 269
    .line 270
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 271
    .line 272
    .line 273
    move-result p0

    .line 274
    and-int/lit16 p0, p0, 0xc0

    .line 275
    .line 276
    shr-int/lit8 p0, p0, 0x6

    .line 277
    .line 278
    if-ne p0, v0, :cond_10

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_10
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 282
    .line 283
    .line 284
    move-result p0

    .line 285
    add-int/lit8 p0, p0, 0x4

    .line 286
    .line 287
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 288
    .line 289
    .line 290
    move-result p0

    .line 291
    and-int/lit8 p0, p0, 0x30

    .line 292
    .line 293
    shr-int/lit8 v0, p0, 0x4

    .line 294
    .line 295
    :goto_8
    sget-object p0, LZ3/b;->a:[I

    .line 296
    .line 297
    aget p0, p0, v0

    .line 298
    .line 299
    mul-int/lit16 p0, p0, 0x100

    .line 300
    .line 301
    return p0

    .line 302
    :cond_11
    const/16 p0, 0x600

    .line 303
    .line 304
    return p0

    .line 305
    :cond_12
    :pswitch_6
    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 306
    .line 307
    .line 308
    move-result p0

    .line 309
    const v0, -0xde4bec0

    .line 310
    .line 311
    .line 312
    if-eq p0, v0, :cond_18

    .line 313
    .line 314
    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 315
    .line 316
    .line 317
    move-result p0

    .line 318
    const v0, -0x17bd3b8f

    .line 319
    .line 320
    .line 321
    if-ne p0, v0, :cond_13

    .line 322
    .line 323
    goto :goto_d

    .line 324
    :cond_13
    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 325
    .line 326
    .line 327
    move-result p0

    .line 328
    const v0, 0x25205864

    .line 329
    .line 330
    .line 331
    if-ne p0, v0, :cond_14

    .line 332
    .line 333
    const/16 p0, 0x1000

    .line 334
    .line 335
    return p0

    .line 336
    :cond_14
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 337
    .line 338
    .line 339
    move-result p0

    .line 340
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-eq v0, v4, :cond_17

    .line 345
    .line 346
    if-eq v0, v6, :cond_16

    .line 347
    .line 348
    const/16 v4, 0x1f

    .line 349
    .line 350
    if-eq v0, v4, :cond_15

    .line 351
    .line 352
    add-int/lit8 v0, p0, 0x4

    .line 353
    .line 354
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    and-int/2addr v0, v2

    .line 359
    shl-int/lit8 v0, v0, 0x6

    .line 360
    .line 361
    add-int/2addr p0, v1

    .line 362
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 363
    .line 364
    .line 365
    move-result p0

    .line 366
    :goto_9
    and-int/lit16 p0, p0, 0xfc

    .line 367
    .line 368
    :goto_a
    shr-int/2addr p0, v3

    .line 369
    or-int/2addr p0, v0

    .line 370
    goto :goto_c

    .line 371
    :cond_15
    add-int/2addr v1, p0

    .line 372
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->get(I)B

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    and-int/lit8 v0, v0, 0x7

    .line 377
    .line 378
    shl-int/lit8 v0, v0, 0x4

    .line 379
    .line 380
    add-int/lit8 p0, p0, 0x6

    .line 381
    .line 382
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 383
    .line 384
    .line 385
    move-result p0

    .line 386
    :goto_b
    and-int/lit8 p0, p0, 0x3c

    .line 387
    .line 388
    goto :goto_a

    .line 389
    :cond_16
    add-int/lit8 v0, p0, 0x4

    .line 390
    .line 391
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 392
    .line 393
    .line 394
    move-result v0

    .line 395
    and-int/lit8 v0, v0, 0x7

    .line 396
    .line 397
    shl-int/lit8 v0, v0, 0x4

    .line 398
    .line 399
    add-int/lit8 p0, p0, 0x7

    .line 400
    .line 401
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 402
    .line 403
    .line 404
    move-result p0

    .line 405
    goto :goto_b

    .line 406
    :cond_17
    add-int/2addr v1, p0

    .line 407
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->get(I)B

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    and-int/2addr v0, v2

    .line 412
    shl-int/lit8 v0, v0, 0x6

    .line 413
    .line 414
    add-int/lit8 p0, p0, 0x4

    .line 415
    .line 416
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 417
    .line 418
    .line 419
    move-result p0

    .line 420
    goto :goto_9

    .line 421
    :goto_c
    add-int/2addr p0, v2

    .line 422
    mul-int/lit8 p0, p0, 0x20

    .line 423
    .line 424
    return p0

    .line 425
    :cond_18
    :goto_d
    :pswitch_7
    const/16 p0, 0x400

    .line 426
    .line 427
    return p0

    .line 428
    :cond_19
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->get(I)B

    .line 429
    .line 430
    .line 431
    move-result p0

    .line 432
    and-int/2addr p0, v3

    .line 433
    if-nez p0, :cond_1a

    .line 434
    .line 435
    move v4, v5

    .line 436
    goto :goto_10

    .line 437
    :cond_1a
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 438
    .line 439
    .line 440
    move-result p0

    .line 441
    const/16 v1, 0x1c

    .line 442
    .line 443
    move v4, v1

    .line 444
    move v3, v5

    .line 445
    :goto_e
    if-ge v3, p0, :cond_1b

    .line 446
    .line 447
    add-int/lit8 v6, v3, 0x1b

    .line 448
    .line 449
    invoke-virtual {p1, v6}, Ljava/nio/ByteBuffer;->get(I)B

    .line 450
    .line 451
    .line 452
    move-result v6

    .line 453
    add-int/2addr v4, v6

    .line 454
    add-int/2addr v3, v2

    .line 455
    goto :goto_e

    .line 456
    :cond_1b
    add-int/lit8 p0, v4, 0x1a

    .line 457
    .line 458
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 459
    .line 460
    .line 461
    move-result p0

    .line 462
    move v3, v5

    .line 463
    :goto_f
    if-ge v3, p0, :cond_1c

    .line 464
    .line 465
    add-int/lit8 v6, v4, 0x1b

    .line 466
    .line 467
    add-int/2addr v6, v3

    .line 468
    invoke-virtual {p1, v6}, Ljava/nio/ByteBuffer;->get(I)B

    .line 469
    .line 470
    .line 471
    move-result v6

    .line 472
    add-int/2addr v1, v6

    .line 473
    add-int/2addr v3, v2

    .line 474
    goto :goto_f

    .line 475
    :cond_1c
    add-int/2addr v4, v1

    .line 476
    :goto_10
    add-int/2addr v0, v4

    .line 477
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 478
    .line 479
    .line 480
    move-result p0

    .line 481
    add-int/lit8 p0, p0, 0x1b

    .line 482
    .line 483
    add-int/2addr p0, v4

    .line 484
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    sub-int/2addr v1, p0

    .line 493
    if-le v1, v2, :cond_1d

    .line 494
    .line 495
    add-int/2addr p0, v2

    .line 496
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 497
    .line 498
    .line 499
    move-result v5

    .line 500
    :cond_1d
    invoke-static {v0, v5}, LNj/K;->f(BB)J

    .line 501
    .line 502
    .line 503
    move-result-wide p0

    .line 504
    const-wide/32 v0, 0xbb80

    .line 505
    .line 506
    .line 507
    mul-long/2addr p0, v0

    .line 508
    const-wide/32 v0, 0xf4240

    .line 509
    .line 510
    .line 511
    div-long/2addr p0, v0

    .line 512
    long-to-int p0, p0

    .line 513
    return p0

    .line 514
    nop

    .line 515
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_5
        :pswitch_5
        :pswitch_6
        :pswitch_6
        :pswitch_4
        :pswitch_7
        :pswitch_3
        :pswitch_3
    .end packed-switch

    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    :pswitch_data_1
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_7
        :pswitch_0
        :pswitch_5
    .end packed-switch
.end method


# virtual methods
.method public final a(J)V
    .locals 9

    .line 1
    invoke-virtual {p0}, LK3/M;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, LK3/M;->b:LK3/M$e;

    .line 7
    .line 8
    if-nez v0, :cond_5

    .line 9
    .line 10
    iget-boolean v0, p0, LK3/M;->V:Z

    .line 11
    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 15
    .line 16
    invoke-static {v0}, LK3/M$d;->a(LK3/M$d;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 23
    .line 24
    iget-object v0, v0, LK3/M$d;->a:Lz3/r;

    .line 25
    .line 26
    iget v0, v0, Lz3/r;->I:I

    .line 27
    .line 28
    iget-object v0, p0, LK3/M;->x:Lz3/E;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v3, v0, Lz3/E;->a:F

    .line 34
    .line 35
    iget-object v4, v2, LK3/M$e;->c:LA3/o;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    cmpl-float v6, v3, v5

    .line 42
    .line 43
    const/4 v7, 0x1

    .line 44
    if-lez v6, :cond_0

    .line 45
    .line 46
    move v6, v7

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v6, v1

    .line 49
    :goto_0
    invoke-static {v6}, LF3/m;->n(Z)V

    .line 50
    .line 51
    .line 52
    iget v6, v4, LA3/o;->c:F

    .line 53
    .line 54
    cmpl-float v6, v6, v3

    .line 55
    .line 56
    if-eqz v6, :cond_1

    .line 57
    .line 58
    iput v3, v4, LA3/o;->c:F

    .line 59
    .line 60
    iput-boolean v7, v4, LA3/o;->i:Z

    .line 61
    .line 62
    :cond_1
    iget v3, v0, Lz3/E;->b:F

    .line 63
    .line 64
    cmpl-float v5, v3, v5

    .line 65
    .line 66
    if-lez v5, :cond_2

    .line 67
    .line 68
    move v5, v7

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move v5, v1

    .line 71
    :goto_1
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 72
    .line 73
    .line 74
    iget v5, v4, LA3/o;->d:F

    .line 75
    .line 76
    cmpl-float v5, v5, v3

    .line 77
    .line 78
    if-eqz v5, :cond_4

    .line 79
    .line 80
    iput v3, v4, LA3/o;->d:F

    .line 81
    .line 82
    iput-boolean v7, v4, LA3/o;->i:Z

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    sget-object v0, Lz3/E;->d:Lz3/E;

    .line 86
    .line 87
    :cond_4
    :goto_2
    iput-object v0, p0, LK3/M;->x:Lz3/E;

    .line 88
    .line 89
    :goto_3
    move-object v4, v0

    .line 90
    goto :goto_4

    .line 91
    :cond_5
    sget-object v0, Lz3/E;->d:Lz3/E;

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :goto_4
    iget-boolean v0, p0, LK3/M;->V:Z

    .line 95
    .line 96
    if-nez v0, :cond_6

    .line 97
    .line 98
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 99
    .line 100
    invoke-static {v0}, LK3/M$d;->a(LK3/M$d;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 107
    .line 108
    iget-object v0, v0, LK3/M$d;->a:Lz3/r;

    .line 109
    .line 110
    iget v0, v0, Lz3/r;->I:I

    .line 111
    .line 112
    iget-boolean v1, p0, LK3/M;->y:Z

    .line 113
    .line 114
    iget-object v0, v2, LK3/M$e;->b:LK3/T;

    .line 115
    .line 116
    iput-boolean v1, v0, LK3/T;->o:Z

    .line 117
    .line 118
    :cond_6
    iput-boolean v1, p0, LK3/M;->y:Z

    .line 119
    .line 120
    iget-object v0, p0, LK3/M;->h:Ljava/util/ArrayDeque;

    .line 121
    .line 122
    new-instance v3, LK3/M$f;

    .line 123
    .line 124
    const-wide/16 v1, 0x0

    .line 125
    .line 126
    invoke-static {v1, v2, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 127
    .line 128
    .line 129
    move-result-wide v5

    .line 130
    iget-object p1, p0, LK3/M;->p:LK3/M$d;

    .line 131
    .line 132
    invoke-virtual {p0}, LK3/M;->j()J

    .line 133
    .line 134
    .line 135
    move-result-wide v1

    .line 136
    iget-object p1, p1, LK3/M$d;->e:LK3/i$f;

    .line 137
    .line 138
    iget p1, p1, LK3/i$f;->b:I

    .line 139
    .line 140
    invoke-static {p1, v1, v2}, LC3/d0;->T(IJ)J

    .line 141
    .line 142
    .line 143
    move-result-wide v7

    .line 144
    invoke-direct/range {v3 .. v8}, LK3/M$f;-><init>(Lz3/E;JJ)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    iget-object p1, p0, LK3/M;->p:LK3/M$d;

    .line 151
    .line 152
    iget-object p1, p1, LK3/M$d;->f:LA3/k;

    .line 153
    .line 154
    iput-object p1, p0, LK3/M;->q:LA3/k;

    .line 155
    .line 156
    invoke-virtual {p1}, LA3/k;->b()V

    .line 157
    .line 158
    .line 159
    iget-object p1, p0, LK3/M;->n:LK3/Q$a;

    .line 160
    .line 161
    if-eqz p1, :cond_7

    .line 162
    .line 163
    iget-boolean p0, p0, LK3/M;->y:Z

    .line 164
    .line 165
    iget-object p1, p1, LK3/Q$a;->a:LK3/Q;

    .line 166
    .line 167
    iget-object p1, p1, LK3/Q;->l1:LK3/q;

    .line 168
    .line 169
    iget-object p2, p1, LK3/q;->a:Landroid/os/Handler;

    .line 170
    .line 171
    if-eqz p2, :cond_7

    .line 172
    .line 173
    new-instance v0, LK3/p;

    .line 174
    .line 175
    invoke-direct {v0, p1, p0}, LK3/p;-><init>(LK3/q;Z)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 179
    .line 180
    .line 181
    :cond_7
    return-void
.end method

.method public final b(LK3/i$f;)LK3/h;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/s;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LK3/M;->r:LK3/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK3/i;->c(LK3/i$f;)LK3/x;

    .line 4
    .line 5
    .line 6
    move-result-object p0
    :try_end_0
    .catch LK3/i$d; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    move-object v8, v0

    .line 10
    new-instance v1, LK3/s;

    .line 11
    .line 12
    iget v2, p1, LK3/i$f;->b:I

    .line 13
    .line 14
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 15
    .line 16
    iget-object v6, v0, LK3/M$d;->a:Lz3/r;

    .line 17
    .line 18
    iget v4, p1, LK3/i$f;->a:I

    .line 19
    .line 20
    iget v5, p1, LK3/i$f;->f:I

    .line 21
    .line 22
    iget v3, p1, LK3/i$f;->c:I

    .line 23
    .line 24
    iget-boolean v7, p1, LK3/i$f;->e:Z

    .line 25
    .line 26
    invoke-direct/range {v1 .. v8}, LK3/s;-><init>(IIIILz3/r;ZLK3/i$d;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, LK3/M;->n:LK3/Q$a;

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v1}, LK3/Q$a;->a(Ljava/lang/Exception;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    throw v1
.end method

.method public final c(Lz3/r;[I)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/r;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/M;->s:LK3/K;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LK3/M;->a:Landroid/content/Context;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, LK3/K;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LK3/K;-><init>(LK3/M;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LK3/M;->s:LK3/K;

    .line 15
    .line 16
    iget-object v1, p0, LK3/M;->r:LK3/i;

    .line 17
    .line 18
    invoke-interface {v1, v0}, LK3/i;->b(LK3/K;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 22
    .line 23
    const-string v1, "audio/raw"

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget v0, p1, Lz3/r;->I:I

    .line 32
    .line 33
    invoke-static {v0}, LC3/d0;->I(I)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, LC3/d0;->s(I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget v2, p1, Lz3/r;->G:I

    .line 45
    .line 46
    mul-int/2addr v1, v2

    .line 47
    new-instance v3, LUf/E$a;

    .line 48
    .line 49
    invoke-direct {v3}, LUf/E$a;-><init>()V

    .line 50
    .line 51
    .line 52
    iget-object v4, p0, LK3/M;->g:LUf/l0;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 55
    .line 56
    .line 57
    iget-object v4, p0, LK3/M;->e:LA3/p;

    .line 58
    .line 59
    invoke-virtual {v3, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v4, p0, LK3/M;->b:LK3/M$e;

    .line 63
    .line 64
    iget-object v4, v4, LK3/M$e;->a:[LA3/l;

    .line 65
    .line 66
    invoke-virtual {v3, v4}, LUf/C$a;->d([Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance v4, LA3/k;

    .line 70
    .line 71
    invoke-virtual {v3}, LUf/E$a;->g()LUf/l0;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-direct {v4, v3}, LA3/k;-><init>(LUf/l0;)V

    .line 76
    .line 77
    .line 78
    iget-object v3, p0, LK3/M;->q:LA3/k;

    .line 79
    .line 80
    invoke-virtual {v4, v3}, LA3/k;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_1

    .line 85
    .line 86
    iget-object v4, p0, LK3/M;->q:LA3/k;

    .line 87
    .line 88
    :cond_1
    iget v3, p1, Lz3/r;->J:I

    .line 89
    .line 90
    iget-object v5, p0, LK3/M;->d:LK3/X;

    .line 91
    .line 92
    iput v3, v5, LK3/X;->i:I

    .line 93
    .line 94
    iget v3, p1, Lz3/r;->K:I

    .line 95
    .line 96
    iput v3, v5, LK3/X;->j:I

    .line 97
    .line 98
    iget-object v3, p0, LK3/M;->c:LK3/G;

    .line 99
    .line 100
    iput-object p2, v3, LK3/G;->i:[I

    .line 101
    .line 102
    new-instance p2, LA3/l$a;

    .line 103
    .line 104
    iget v3, p1, Lz3/r;->H:I

    .line 105
    .line 106
    invoke-direct {p2, v3, v2, v0}, LA3/l$a;-><init>(III)V

    .line 107
    .line 108
    .line 109
    :try_start_0
    invoke-virtual {v4, p2}, LA3/k;->a(LA3/l$a;)LA3/l$a;

    .line 110
    .line 111
    .line 112
    move-result-object p2
    :try_end_0
    .catch LA3/l$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    invoke-virtual {p1}, Lz3/r;->a()Lz3/r$a;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iget v2, p2, LA3/l$a;->c:I

    .line 118
    .line 119
    iput v2, v0, Lz3/r$a;->H:I

    .line 120
    .line 121
    iget v3, p2, LA3/l$a;->a:I

    .line 122
    .line 123
    iput v3, v0, Lz3/r$a;->G:I

    .line 124
    .line 125
    iget p2, p2, LA3/l$a;->b:I

    .line 126
    .line 127
    iput p2, v0, Lz3/r$a;->F:I

    .line 128
    .line 129
    new-instance v3, Lz3/r;

    .line 130
    .line 131
    invoke-direct {v3, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v2}, LC3/d0;->s(I)I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    mul-int/2addr v0, p2

    .line 139
    move v9, v0

    .line 140
    move v8, v1

    .line 141
    move-object v7, v3

    .line 142
    :goto_0
    move-object v11, v4

    .line 143
    goto :goto_1

    .line 144
    :catch_0
    move-exception v0

    .line 145
    move-object p0, v0

    .line 146
    new-instance p2, LK3/r;

    .line 147
    .line 148
    invoke-direct {p2, p0, p1}, LK3/r;-><init>(Ljava/lang/Exception;Lz3/r;)V

    .line 149
    .line 150
    .line 151
    throw p2

    .line 152
    :cond_2
    new-instance v4, LA3/k;

    .line 153
    .line 154
    sget-object p2, LUf/l0;->e:LUf/l0;

    .line 155
    .line 156
    invoke-direct {v4, p2}, LA3/k;-><init>(LUf/l0;)V

    .line 157
    .line 158
    .line 159
    const/4 v1, -0x1

    .line 160
    move-object v7, p1

    .line 161
    move v8, v1

    .line 162
    move v9, v8

    .line 163
    goto :goto_0

    .line 164
    :goto_1
    invoke-virtual {p0, v7}, LK3/M;->g(Lz3/r;)LK3/i$b;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    :try_start_1
    iget-object v0, p0, LK3/M;->r:LK3/i;

    .line 169
    .line 170
    invoke-interface {v0, p2}, LK3/i;->d(LK3/i$b;)LK3/i$f;

    .line 171
    .line 172
    .line 173
    move-result-object v10
    :try_end_1
    .catch LK3/i$a; {:try_start_1 .. :try_end_1} :catch_1

    .line 174
    iget v0, v10, LK3/i$f;->a:I

    .line 175
    .line 176
    const-string v1, ")"

    .line 177
    .line 178
    iget-object p2, p2, LK3/i$b;->a:Lz3/r;

    .line 179
    .line 180
    iget-boolean v2, v10, LK3/i$f;->e:Z

    .line 181
    .line 182
    if-eqz v0, :cond_5

    .line 183
    .line 184
    iget v0, v10, LK3/i$f;->c:I

    .line 185
    .line 186
    if-eqz v0, :cond_4

    .line 187
    .line 188
    const/4 p2, 0x0

    .line 189
    iput-boolean p2, p0, LK3/M;->X:Z

    .line 190
    .line 191
    new-instance v5, LK3/M$d;

    .line 192
    .line 193
    move-object v6, p1

    .line 194
    invoke-direct/range {v5 .. v11}, LK3/M$d;-><init>(Lz3/r;Lz3/r;IILK3/i$f;LA3/k;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    if-eqz p1, :cond_3

    .line 202
    .line 203
    iput-object v5, p0, LK3/M;->o:LK3/M$d;

    .line 204
    .line 205
    return-void

    .line 206
    :cond_3
    iput-object v5, p0, LK3/M;->p:LK3/M$d;

    .line 207
    .line 208
    return-void

    .line 209
    :cond_4
    new-instance p0, LK3/r;

    .line 210
    .line 211
    new-instance p1, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    const-string v0, "Invalid output channel config (isOffload="

    .line 214
    .line 215
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-direct {p0, p1, p2}, LK3/r;-><init>(Ljava/lang/String;Lz3/r;)V

    .line 229
    .line 230
    .line 231
    throw p0

    .line 232
    :cond_5
    new-instance p0, LK3/r;

    .line 233
    .line 234
    new-instance p1, Ljava/lang/StringBuilder;

    .line 235
    .line 236
    const-string v0, "Invalid output encoding (isOffload="

    .line 237
    .line 238
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-direct {p0, p1, p2}, LK3/r;-><init>(Ljava/lang/String;Lz3/r;)V

    .line 252
    .line 253
    .line 254
    throw p0

    .line 255
    :catch_1
    move-exception v0

    .line 256
    move-object v6, p1

    .line 257
    move-object p0, v0

    .line 258
    new-instance p1, LK3/r;

    .line 259
    .line 260
    invoke-direct {p1, p0, v6}, LK3/r;-><init>(Ljava/lang/Exception;Lz3/r;)V

    .line 261
    .line 262
    .line 263
    throw p1
.end method

.method public final d(J)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/u;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, LK3/M;->l:LK3/M$g;

    .line 8
    .line 9
    iget-object v1, v0, LK3/M$g;->a:Ljava/lang/Exception;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    sget-object v1, LK3/M;->c0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-lez v1, :cond_2

    .line 21
    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    iget-wide v3, v0, LK3/M$g;->c:J

    .line 29
    .line 30
    cmp-long v1, v1, v3

    .line 31
    .line 32
    if-gez v1, :cond_3

    .line 33
    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :cond_3
    :goto_0
    iget-object v1, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x1

    .line 43
    const-wide/16 v3, 0x0

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    :try_start_0
    iget-object v6, p0, LK3/M;->t:LK3/h;

    .line 47
    .line 48
    iget-object v7, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    iget v8, p0, LK3/M;->J:I

    .line 51
    .line 52
    invoke-interface {v6, p1, p2, v8, v7}, LK3/h;->h(JILjava/nio/ByteBuffer;)Z

    .line 53
    .line 54
    .line 55
    move-result p1
    :try_end_0
    .catch LK3/h$b; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 57
    .line 58
    .line 59
    move-result-wide v6

    .line 60
    iput-wide v6, p0, LK3/M;->W:J

    .line 61
    .line 62
    const/4 p2, 0x0

    .line 63
    iput-object p2, v0, LK3/M$g;->a:Ljava/lang/Exception;

    .line 64
    .line 65
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    iput-wide v6, v0, LK3/M$g;->b:J

    .line 71
    .line 72
    iput-wide v6, v0, LK3/M$g;->c:J

    .line 73
    .line 74
    iget-object v0, p0, LK3/M;->t:LK3/h;

    .line 75
    .line 76
    invoke-interface {v0}, LK3/h;->g()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    iget-wide v6, p0, LK3/M;->C:J

    .line 83
    .line 84
    cmp-long v0, v6, v3

    .line 85
    .line 86
    if-lez v0, :cond_4

    .line 87
    .line 88
    iput-boolean v5, p0, LK3/M;->Y:Z

    .line 89
    .line 90
    :cond_4
    iget-boolean v0, p0, LK3/M;->O:Z

    .line 91
    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    iget-object v0, p0, LK3/M;->n:LK3/Q$a;

    .line 95
    .line 96
    if-eqz v0, :cond_5

    .line 97
    .line 98
    if-nez p1, :cond_5

    .line 99
    .line 100
    iget-boolean v3, p0, LK3/M;->Y:Z

    .line 101
    .line 102
    if-nez v3, :cond_5

    .line 103
    .line 104
    iget-object v0, v0, LK3/Q$a;->a:LK3/Q;

    .line 105
    .line 106
    iget-object v0, v0, LO3/u;->k0:Landroidx/media3/exoplayer/j$a;

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    invoke-interface {v0}, Landroidx/media3/exoplayer/j$a;->a()V

    .line 111
    .line 112
    .line 113
    :cond_5
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 114
    .line 115
    invoke-static {v0}, LK3/M$d;->a(LK3/M$d;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_6

    .line 120
    .line 121
    iget-wide v3, p0, LK3/M;->B:J

    .line 122
    .line 123
    iget-object v0, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    sub-int/2addr v1, v0

    .line 130
    int-to-long v0, v1

    .line 131
    add-long/2addr v3, v0

    .line 132
    iput-wide v3, p0, LK3/M;->B:J

    .line 133
    .line 134
    :cond_6
    if-eqz p1, :cond_9

    .line 135
    .line 136
    iget-object p1, p0, LK3/M;->p:LK3/M$d;

    .line 137
    .line 138
    invoke-static {p1}, LK3/M$d;->a(LK3/M$d;)Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-nez p1, :cond_8

    .line 143
    .line 144
    iget-object p1, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 145
    .line 146
    iget-object v0, p0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 147
    .line 148
    if-ne p1, v0, :cond_7

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_7
    move v2, v5

    .line 152
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 153
    .line 154
    .line 155
    iget-wide v0, p0, LK3/M;->C:J

    .line 156
    .line 157
    iget p1, p0, LK3/M;->D:I

    .line 158
    .line 159
    int-to-long v2, p1

    .line 160
    iget p1, p0, LK3/M;->J:I

    .line 161
    .line 162
    int-to-long v4, p1

    .line 163
    mul-long/2addr v2, v4

    .line 164
    add-long/2addr v2, v0

    .line 165
    iput-wide v2, p0, LK3/M;->C:J

    .line 166
    .line 167
    :cond_8
    iput-object p2, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 168
    .line 169
    :cond_9
    :goto_2
    return-void

    .line 170
    :catch_0
    move-exception p1

    .line 171
    iget-boolean p2, p1, LK3/h$b;->b:Z

    .line 172
    .line 173
    if-eqz p2, :cond_c

    .line 174
    .line 175
    invoke-virtual {p0}, LK3/M;->j()J

    .line 176
    .line 177
    .line 178
    move-result-wide v6

    .line 179
    cmp-long v1, v6, v3

    .line 180
    .line 181
    if-lez v1, :cond_a

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_a
    iget-object v1, p0, LK3/M;->t:LK3/h;

    .line 185
    .line 186
    invoke-interface {v1}, LK3/h;->g()Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_c

    .line 191
    .line 192
    iget-object v1, p0, LK3/M;->p:LK3/M$d;

    .line 193
    .line 194
    iget-object v1, v1, LK3/M$d;->e:LK3/i$f;

    .line 195
    .line 196
    iget-boolean v1, v1, LK3/i$f;->e:Z

    .line 197
    .line 198
    if-nez v1, :cond_b

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_b
    iput-boolean v2, p0, LK3/M;->X:Z

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_c
    move v2, v5

    .line 205
    :goto_3
    new-instance v1, LK3/u;

    .line 206
    .line 207
    iget-object v3, p0, LK3/M;->p:LK3/M$d;

    .line 208
    .line 209
    iget-object v3, v3, LK3/M$d;->a:Lz3/r;

    .line 210
    .line 211
    iget p1, p1, LK3/h$b;->a:I

    .line 212
    .line 213
    invoke-direct {v1, p1, v3, v2}, LK3/u;-><init>(ILz3/r;Z)V

    .line 214
    .line 215
    .line 216
    iget-object p0, p0, LK3/M;->n:LK3/Q$a;

    .line 217
    .line 218
    if-eqz p0, :cond_d

    .line 219
    .line 220
    invoke-virtual {p0, v1}, LK3/Q$a;->a(Ljava/lang/Exception;)V

    .line 221
    .line 222
    .line 223
    :cond_d
    if-nez p2, :cond_e

    .line 224
    .line 225
    invoke-virtual {v0, v1}, LK3/M$g;->a(Ljava/lang/Exception;)V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_e
    throw v1
.end method

.method public final e()Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/u;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/M;->q:LA3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LA3/k;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-wide/high16 v1, -0x8000000000000000L

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v1, v2}, LK3/M;->d(J)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    if-nez p0, :cond_4

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v0, p0, LK3/M;->q:LA3/k;

    .line 22
    .line 23
    invoke-virtual {v0}, LA3/k;->e()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_2

    .line 28
    .line 29
    iget-boolean v5, v0, LA3/k;->d:Z

    .line 30
    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iput-boolean v4, v0, LA3/k;->d:Z

    .line 35
    .line 36
    iget-object v0, v0, LA3/k;->b:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, LA3/l;

    .line 43
    .line 44
    invoke-interface {v0}, LA3/l;->queueEndOfStream()V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    invoke-virtual {p0, v1, v2}, LK3/M;->p(J)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, LK3/M;->q:LA3/k;

    .line 51
    .line 52
    invoke-virtual {v0}, LA3/k;->d()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    iget-object p0, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 59
    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-nez p0, :cond_4

    .line 67
    .line 68
    :cond_3
    :goto_1
    return v4

    .line 69
    :cond_4
    return v3
.end method

.method public final f()V
    .locals 10

    .line 1
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iput-wide v1, p0, LK3/M;->z:J

    .line 11
    .line 12
    iput-wide v1, p0, LK3/M;->A:J

    .line 13
    .line 14
    iput-wide v1, p0, LK3/M;->B:J

    .line 15
    .line 16
    iput-wide v1, p0, LK3/M;->C:J

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, LK3/M;->Y:Z

    .line 20
    .line 21
    iput v0, p0, LK3/M;->D:I

    .line 22
    .line 23
    new-instance v4, LK3/M$f;

    .line 24
    .line 25
    iget-object v5, p0, LK3/M;->x:Lz3/E;

    .line 26
    .line 27
    const-wide/16 v6, 0x0

    .line 28
    .line 29
    const-wide/16 v8, 0x0

    .line 30
    .line 31
    invoke-direct/range {v4 .. v9}, LK3/M$f;-><init>(Lz3/E;JJ)V

    .line 32
    .line 33
    .line 34
    iput-object v4, p0, LK3/M;->w:LK3/M$f;

    .line 35
    .line 36
    iput-wide v1, p0, LK3/M;->G:J

    .line 37
    .line 38
    iput-object v3, p0, LK3/M;->v:LK3/M$f;

    .line 39
    .line 40
    iget-object v4, p0, LK3/M;->h:Ljava/util/ArrayDeque;

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/util/ArrayDeque;->clear()V

    .line 43
    .line 44
    .line 45
    iput-object v3, p0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    iput v0, p0, LK3/M;->J:I

    .line 48
    .line 49
    iput-object v3, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 50
    .line 51
    iput-boolean v0, p0, LK3/M;->M:Z

    .line 52
    .line 53
    iput-boolean v0, p0, LK3/M;->L:Z

    .line 54
    .line 55
    iput-boolean v0, p0, LK3/M;->N:Z

    .line 56
    .line 57
    iget-object v0, p0, LK3/M;->d:LK3/X;

    .line 58
    .line 59
    iput-wide v1, v0, LK3/X;->o:J

    .line 60
    .line 61
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 62
    .line 63
    iget-object v0, v0, LK3/M$d;->f:LA3/k;

    .line 64
    .line 65
    iput-object v0, p0, LK3/M;->q:LA3/k;

    .line 66
    .line 67
    invoke-virtual {v0}, LA3/k;->b()V

    .line 68
    .line 69
    .line 70
    iput-object v3, p0, LK3/M;->j:LK3/M$a;

    .line 71
    .line 72
    iget-object v0, p0, LK3/M;->o:LK3/M$d;

    .line 73
    .line 74
    if-eqz v0, :cond_0

    .line 75
    .line 76
    iput-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 77
    .line 78
    iput-object v3, p0, LK3/M;->o:LK3/M$d;

    .line 79
    .line 80
    :cond_0
    sget-object v0, LK3/M;->c0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, LK3/M;->t:LK3/h;

    .line 86
    .line 87
    invoke-interface {v0}, LK3/h;->release()V

    .line 88
    .line 89
    .line 90
    iput-object v3, p0, LK3/M;->t:LK3/h;

    .line 91
    .line 92
    :cond_1
    iget-object v0, p0, LK3/M;->l:LK3/M$g;

    .line 93
    .line 94
    iput-object v3, v0, LK3/M$g;->a:Ljava/lang/Exception;

    .line 95
    .line 96
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    iput-wide v4, v0, LK3/M$g;->b:J

    .line 102
    .line 103
    iput-wide v4, v0, LK3/M$g;->c:J

    .line 104
    .line 105
    iget-object v0, p0, LK3/M;->k:LK3/M$g;

    .line 106
    .line 107
    iput-object v3, v0, LK3/M$g;->a:Ljava/lang/Exception;

    .line 108
    .line 109
    iput-wide v4, v0, LK3/M$g;->b:J

    .line 110
    .line 111
    iput-wide v4, v0, LK3/M$g;->c:J

    .line 112
    .line 113
    iput-wide v1, p0, LK3/M;->Z:J

    .line 114
    .line 115
    iput-wide v1, p0, LK3/M;->a0:J

    .line 116
    .line 117
    iget-object p0, p0, LK3/M;->b0:Landroid/os/Handler;

    .line 118
    .line 119
    if-eqz p0, :cond_2

    .line 120
    .line 121
    invoke-virtual {p0, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_2
    return-void
.end method

.method public final g(Lz3/r;)LK3/i$b;
    .locals 1

    .line 1
    new-instance v0, LK3/i$b$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LK3/i$b$a;-><init>(Lz3/r;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LK3/M;->u:Lz3/f;

    .line 7
    .line 8
    iput-object p1, v0, LK3/i$b$a;->b:Lz3/f;

    .line 9
    .line 10
    iget p1, p0, LK3/M;->i:I

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-boolean p1, v0, LK3/i$b$a;->d:Z

    .line 18
    .line 19
    iget-object p1, p0, LK3/M;->T:Landroid/media/AudioDeviceInfo;

    .line 20
    .line 21
    iput-object p1, v0, LK3/i$b$a;->c:Landroid/media/AudioDeviceInfo;

    .line 22
    .line 23
    iget p1, p0, LK3/M;->Q:I

    .line 24
    .line 25
    iput p1, v0, LK3/i$b$a;->e:I

    .line 26
    .line 27
    iget-boolean p1, p0, LK3/M;->V:Z

    .line 28
    .line 29
    iput-boolean p1, v0, LK3/i$b$a;->g:Z

    .line 30
    .line 31
    const/4 p1, -0x1

    .line 32
    iput p1, v0, LK3/i$b$a;->h:I

    .line 33
    .line 34
    iget p0, p0, LK3/M;->U:I

    .line 35
    .line 36
    iput p0, v0, LK3/i$b$a;->f:I

    .line 37
    .line 38
    new-instance p0, LK3/i$b;

    .line 39
    .line 40
    invoke-direct {p0, v0}, LK3/i$b;-><init>(LK3/i$b$a;)V

    .line 41
    .line 42
    .line 43
    return-object p0
.end method

.method public final h(Lz3/r;)I
    .locals 5

    .line 1
    iget v0, p1, Lz3/r;->I:I

    .line 2
    .line 3
    invoke-static {v0}, LC3/d0;->I(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget v0, p1, Lz3/r;->I:I

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lz3/r;->a()Lz3/r$a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput v1, p1, Lz3/r$a;->H:I

    .line 21
    .line 22
    new-instance v0, Lz3/r;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 25
    .line 26
    .line 27
    move-object p1, v0

    .line 28
    move v0, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v0, v3

    .line 31
    :goto_0
    iget-object v4, p0, LK3/M;->r:LK3/i;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, LK3/M;->g(Lz3/r;)LK3/i$b;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {v4, p0}, LK3/i;->a(LK3/i$b;)LK3/i$c;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget p0, p0, LK3/i$c;->d:I

    .line 42
    .line 43
    if-eq p0, v2, :cond_3

    .line 44
    .line 45
    if-eq p0, v1, :cond_1

    .line 46
    .line 47
    return v3

    .line 48
    :cond_1
    if-eqz v0, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    return v1

    .line 52
    :cond_3
    :goto_1
    return v2
.end method

.method public final j()J
    .locals 6

    .line 1
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 2
    .line 3
    invoke-static {v0}, LK3/M$d;->a(LK3/M$d;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, LK3/M;->B:J

    .line 10
    .line 11
    iget-object p0, p0, LK3/M;->p:LK3/M$d;

    .line 12
    .line 13
    iget p0, p0, LK3/M$d;->d:I

    .line 14
    .line 15
    int-to-long v2, p0

    .line 16
    add-long/2addr v0, v2

    .line 17
    const-wide/16 v4, 0x1

    .line 18
    .line 19
    sub-long/2addr v0, v4

    .line 20
    div-long/2addr v0, v2

    .line 21
    return-wide v0

    .line 22
    :cond_0
    iget-wide v0, p0, LK3/M;->C:J

    .line 23
    .line 24
    return-wide v0
.end method

.method public final k(JILjava/nio/ByteBuffer;)Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/s;,
            LK3/u;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    iget-object v5, v0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    const/4 v6, 0x1

    .line 12
    const/4 v7, 0x0

    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    if-ne v4, v5, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v5, v7

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v5, v6

    .line 21
    :goto_1
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v5, v0, LK3/M;->o:LK3/M$d;

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    if-eqz v5, :cond_8

    .line 28
    .line 29
    invoke-virtual {v0}, LK3/M;->e()Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-nez v5, :cond_2

    .line 34
    .line 35
    goto/16 :goto_7

    .line 36
    .line 37
    :cond_2
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 38
    .line 39
    if-eqz v5, :cond_6

    .line 40
    .line 41
    iget-object v5, v0, LK3/M;->p:LK3/M$d;

    .line 42
    .line 43
    iget-object v5, v5, LK3/M$d;->e:LK3/i$f;

    .line 44
    .line 45
    iget-object v9, v0, LK3/M;->o:LK3/M$d;

    .line 46
    .line 47
    iget-object v9, v9, LK3/M$d;->b:Lz3/r;

    .line 48
    .line 49
    invoke-virtual {v0, v9}, LK3/M;->g(Lz3/r;)LK3/i$b;

    .line 50
    .line 51
    .line 52
    iget-object v9, v0, LK3/M;->o:LK3/M$d;

    .line 53
    .line 54
    iget-object v9, v9, LK3/M$d;->e:LK3/i$f;

    .line 55
    .line 56
    invoke-virtual {v9, v5}, LK3/i$f;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-nez v5, :cond_6

    .line 61
    .line 62
    iget-boolean v5, v0, LK3/M;->M:Z

    .line 63
    .line 64
    if-nez v5, :cond_4

    .line 65
    .line 66
    iput-boolean v6, v0, LK3/M;->M:Z

    .line 67
    .line 68
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 69
    .line 70
    invoke-interface {v5}, LK3/h;->g()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_3

    .line 75
    .line 76
    iput-boolean v7, v0, LK3/M;->N:Z

    .line 77
    .line 78
    :cond_3
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 79
    .line 80
    invoke-interface {v5}, LK3/h;->stop()V

    .line 81
    .line 82
    .line 83
    :cond_4
    invoke-virtual {v0}, LK3/M;->l()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_5

    .line 88
    .line 89
    goto/16 :goto_7

    .line 90
    .line 91
    :cond_5
    invoke-virtual {v0}, LK3/M;->f()V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_6
    iget-object v5, v0, LK3/M;->o:LK3/M$d;

    .line 96
    .line 97
    iput-object v5, v0, LK3/M;->p:LK3/M$d;

    .line 98
    .line 99
    iput-object v8, v0, LK3/M;->o:LK3/M$d;

    .line 100
    .line 101
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 102
    .line 103
    if-eqz v5, :cond_7

    .line 104
    .line 105
    invoke-interface {v5}, LK3/h;->g()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_7

    .line 110
    .line 111
    iget-object v5, v0, LK3/M;->p:LK3/M$d;

    .line 112
    .line 113
    iget-object v5, v5, LK3/M$d;->e:LK3/i$f;

    .line 114
    .line 115
    iget-boolean v5, v5, LK3/i$f;->k:Z

    .line 116
    .line 117
    if-eqz v5, :cond_7

    .line 118
    .line 119
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 120
    .line 121
    invoke-interface {v5}, LK3/h;->d()V

    .line 122
    .line 123
    .line 124
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 125
    .line 126
    iget-object v9, v0, LK3/M;->p:LK3/M$d;

    .line 127
    .line 128
    iget-object v9, v9, LK3/M$d;->a:Lz3/r;

    .line 129
    .line 130
    iget v10, v9, Lz3/r;->J:I

    .line 131
    .line 132
    iget v9, v9, Lz3/r;->K:I

    .line 133
    .line 134
    invoke-interface {v5, v10, v9}, LK3/h;->f(II)V

    .line 135
    .line 136
    .line 137
    iput-boolean v6, v0, LK3/M;->Y:Z

    .line 138
    .line 139
    :cond_7
    :goto_2
    invoke-virtual/range {p0 .. p2}, LK3/M;->a(J)V

    .line 140
    .line 141
    .line 142
    :cond_8
    invoke-virtual {v0}, LK3/M;->n()Z

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    iget-object v9, v0, LK3/M;->k:LK3/M$g;

    .line 147
    .line 148
    if-nez v5, :cond_a

    .line 149
    .line 150
    :try_start_0
    invoke-virtual {v0}, LK3/M;->m()Z

    .line 151
    .line 152
    .line 153
    move-result v5
    :try_end_0
    .catch LK3/s; {:try_start_0 .. :try_end_0} :catch_0

    .line 154
    if-nez v5, :cond_a

    .line 155
    .line 156
    goto/16 :goto_7

    .line 157
    .line 158
    :catch_0
    move-exception v0

    .line 159
    iget-boolean v1, v0, LK3/s;->a:Z

    .line 160
    .line 161
    if-nez v1, :cond_9

    .line 162
    .line 163
    invoke-virtual {v9, v0}, LK3/M$g;->a(Ljava/lang/Exception;)V

    .line 164
    .line 165
    .line 166
    return v7

    .line 167
    :cond_9
    throw v0

    .line 168
    :cond_a
    iput-object v8, v9, LK3/M$g;->a:Ljava/lang/Exception;

    .line 169
    .line 170
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    iput-wide v10, v9, LK3/M$g;->b:J

    .line 176
    .line 177
    iput-wide v10, v9, LK3/M$g;->c:J

    .line 178
    .line 179
    iget-boolean v5, v0, LK3/M;->F:Z

    .line 180
    .line 181
    const-wide/16 v9, 0x0

    .line 182
    .line 183
    if-eqz v5, :cond_c

    .line 184
    .line 185
    invoke-static {v9, v10, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 186
    .line 187
    .line 188
    move-result-wide v11

    .line 189
    iput-wide v11, v0, LK3/M;->G:J

    .line 190
    .line 191
    iput-boolean v7, v0, LK3/M;->E:Z

    .line 192
    .line 193
    iput-boolean v7, v0, LK3/M;->F:Z

    .line 194
    .line 195
    invoke-virtual {v0}, LK3/M;->t()Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    if-eqz v5, :cond_b

    .line 200
    .line 201
    invoke-virtual {v0}, LK3/M;->n()Z

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    if-eqz v5, :cond_b

    .line 206
    .line 207
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 208
    .line 209
    iget-object v11, v0, LK3/M;->x:Lz3/E;

    .line 210
    .line 211
    invoke-interface {v5, v11}, LK3/h;->b(Lz3/E;)V

    .line 212
    .line 213
    .line 214
    iget-object v5, v0, LK3/M;->t:LK3/h;

    .line 215
    .line 216
    invoke-interface {v5}, LK3/h;->getPlaybackParameters()Lz3/E;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    iput-object v5, v0, LK3/M;->x:Lz3/E;

    .line 221
    .line 222
    :cond_b
    invoke-virtual/range {p0 .. p2}, LK3/M;->a(J)V

    .line 223
    .line 224
    .line 225
    iget-boolean v5, v0, LK3/M;->O:Z

    .line 226
    .line 227
    if-eqz v5, :cond_c

    .line 228
    .line 229
    invoke-virtual {v0}, LK3/M;->o()V

    .line 230
    .line 231
    .line 232
    :cond_c
    iget-object v5, v0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 233
    .line 234
    if-nez v5, :cond_18

    .line 235
    .line 236
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    sget-object v11, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 241
    .line 242
    if-ne v5, v11, :cond_d

    .line 243
    .line 244
    move v5, v6

    .line 245
    goto :goto_3

    .line 246
    :cond_d
    move v5, v7

    .line 247
    :goto_3
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v4}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-nez v5, :cond_e

    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_e
    iget-object v5, v0, LK3/M;->p:LK3/M$d;

    .line 258
    .line 259
    invoke-static {v5}, LK3/M$d;->a(LK3/M$d;)Z

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    if-nez v5, :cond_f

    .line 264
    .line 265
    iget v5, v0, LK3/M;->D:I

    .line 266
    .line 267
    if-nez v5, :cond_f

    .line 268
    .line 269
    iget-object v5, v0, LK3/M;->p:LK3/M$d;

    .line 270
    .line 271
    iget-object v5, v5, LK3/M$d;->e:LK3/i$f;

    .line 272
    .line 273
    iget v5, v5, LK3/i$f;->a:I

    .line 274
    .line 275
    invoke-static {v5, v4}, LK3/M;->i(ILjava/nio/ByteBuffer;)I

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    iput v5, v0, LK3/M;->D:I

    .line 280
    .line 281
    if-nez v5, :cond_f

    .line 282
    .line 283
    :goto_4
    return v6

    .line 284
    :cond_f
    iget-object v5, v0, LK3/M;->v:LK3/M$f;

    .line 285
    .line 286
    if-eqz v5, :cond_11

    .line 287
    .line 288
    invoke-virtual {v0}, LK3/M;->e()Z

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    if-nez v5, :cond_10

    .line 293
    .line 294
    goto/16 :goto_7

    .line 295
    .line 296
    :cond_10
    invoke-virtual/range {p0 .. p2}, LK3/M;->a(J)V

    .line 297
    .line 298
    .line 299
    iput-object v8, v0, LK3/M;->v:LK3/M$f;

    .line 300
    .line 301
    :cond_11
    iget-wide v11, v0, LK3/M;->G:J

    .line 302
    .line 303
    iget-object v5, v0, LK3/M;->p:LK3/M$d;

    .line 304
    .line 305
    invoke-static {v5}, LK3/M$d;->a(LK3/M$d;)Z

    .line 306
    .line 307
    .line 308
    move-result v13

    .line 309
    if-eqz v13, :cond_12

    .line 310
    .line 311
    iget-wide v13, v0, LK3/M;->z:J

    .line 312
    .line 313
    iget-object v15, v0, LK3/M;->p:LK3/M$d;

    .line 314
    .line 315
    iget v15, v15, LK3/M$d;->c:I

    .line 316
    .line 317
    move-wide/from16 v16, v9

    .line 318
    .line 319
    int-to-long v9, v15

    .line 320
    div-long/2addr v13, v9

    .line 321
    goto :goto_5

    .line 322
    :cond_12
    move-wide/from16 v16, v9

    .line 323
    .line 324
    iget-wide v13, v0, LK3/M;->A:J

    .line 325
    .line 326
    :goto_5
    iget-object v9, v0, LK3/M;->d:LK3/X;

    .line 327
    .line 328
    iget-wide v9, v9, LK3/X;->o:J

    .line 329
    .line 330
    sub-long/2addr v13, v9

    .line 331
    iget-object v5, v5, LK3/M$d;->a:Lz3/r;

    .line 332
    .line 333
    iget v5, v5, Lz3/r;->H:I

    .line 334
    .line 335
    invoke-static {v5, v13, v14}, LC3/d0;->T(IJ)J

    .line 336
    .line 337
    .line 338
    move-result-wide v9

    .line 339
    add-long/2addr v9, v11

    .line 340
    iget-boolean v5, v0, LK3/M;->E:Z

    .line 341
    .line 342
    if-nez v5, :cond_14

    .line 343
    .line 344
    sub-long v11, v9, v1

    .line 345
    .line 346
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(J)J

    .line 347
    .line 348
    .line 349
    move-result-wide v11

    .line 350
    const-wide/32 v13, 0x30d40

    .line 351
    .line 352
    .line 353
    cmp-long v5, v11, v13

    .line 354
    .line 355
    if-lez v5, :cond_14

    .line 356
    .line 357
    iget-object v5, v0, LK3/M;->n:LK3/Q$a;

    .line 358
    .line 359
    if-eqz v5, :cond_13

    .line 360
    .line 361
    new-instance v11, LK3/t;

    .line 362
    .line 363
    const-string v12, "Unexpected audio track timestamp discontinuity: expected "

    .line 364
    .line 365
    const-string v13, ", got "

    .line 366
    .line 367
    invoke-static {v9, v10, v12, v13}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    move-result-object v12

    .line 371
    invoke-virtual {v12, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v12

    .line 378
    invoke-direct {v11, v12}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v5, v11}, LK3/Q$a;->a(Ljava/lang/Exception;)V

    .line 382
    .line 383
    .line 384
    :cond_13
    iput-boolean v6, v0, LK3/M;->E:Z

    .line 385
    .line 386
    :cond_14
    iget-boolean v5, v0, LK3/M;->E:Z

    .line 387
    .line 388
    if-eqz v5, :cond_16

    .line 389
    .line 390
    invoke-virtual {v0}, LK3/M;->e()Z

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    if-nez v5, :cond_15

    .line 395
    .line 396
    goto :goto_7

    .line 397
    :cond_15
    sub-long v9, v1, v9

    .line 398
    .line 399
    iget-wide v11, v0, LK3/M;->G:J

    .line 400
    .line 401
    add-long/2addr v11, v9

    .line 402
    iput-wide v11, v0, LK3/M;->G:J

    .line 403
    .line 404
    iput-boolean v7, v0, LK3/M;->E:Z

    .line 405
    .line 406
    invoke-virtual/range {p0 .. p2}, LK3/M;->a(J)V

    .line 407
    .line 408
    .line 409
    iget-object v5, v0, LK3/M;->n:LK3/Q$a;

    .line 410
    .line 411
    if-eqz v5, :cond_16

    .line 412
    .line 413
    cmp-long v9, v9, v16

    .line 414
    .line 415
    if-eqz v9, :cond_16

    .line 416
    .line 417
    iget-object v5, v5, LK3/Q$a;->a:LK3/Q;

    .line 418
    .line 419
    iput-boolean v6, v5, LK3/Q;->t1:Z

    .line 420
    .line 421
    :cond_16
    iget-object v5, v0, LK3/M;->p:LK3/M$d;

    .line 422
    .line 423
    invoke-static {v5}, LK3/M$d;->a(LK3/M$d;)Z

    .line 424
    .line 425
    .line 426
    move-result v5

    .line 427
    if-eqz v5, :cond_17

    .line 428
    .line 429
    iget-wide v9, v0, LK3/M;->z:J

    .line 430
    .line 431
    invoke-virtual {v4}, Ljava/nio/Buffer;->remaining()I

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    int-to-long v11, v5

    .line 436
    add-long/2addr v9, v11

    .line 437
    iput-wide v9, v0, LK3/M;->z:J

    .line 438
    .line 439
    goto :goto_6

    .line 440
    :cond_17
    iget-wide v9, v0, LK3/M;->A:J

    .line 441
    .line 442
    iget v5, v0, LK3/M;->D:I

    .line 443
    .line 444
    int-to-long v11, v5

    .line 445
    int-to-long v13, v3

    .line 446
    mul-long/2addr v11, v13

    .line 447
    add-long/2addr v11, v9

    .line 448
    iput-wide v11, v0, LK3/M;->A:J

    .line 449
    .line 450
    :goto_6
    iput-object v4, v0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 451
    .line 452
    iput v3, v0, LK3/M;->J:I

    .line 453
    .line 454
    :cond_18
    invoke-virtual/range {p0 .. p2}, LK3/M;->p(J)V

    .line 455
    .line 456
    .line 457
    iget-object v1, v0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 458
    .line 459
    invoke-virtual {v1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    if-nez v1, :cond_19

    .line 464
    .line 465
    iput-object v8, v0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 466
    .line 467
    iput v7, v0, LK3/M;->J:I

    .line 468
    .line 469
    return v6

    .line 470
    :cond_19
    iget-object v1, v0, LK3/M;->t:LK3/h;

    .line 471
    .line 472
    invoke-interface {v1}, LK3/h;->c()Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-eqz v1, :cond_1a

    .line 477
    .line 478
    const-string v1, "Resetting stalled audio output"

    .line 479
    .line 480
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v0}, LK3/M;->f()V

    .line 484
    .line 485
    .line 486
    return v6

    .line 487
    :cond_1a
    :goto_7
    return v7
.end method

.method public final l()Z
    .locals 10

    .line 1
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LK3/M;->t:LK3/h;

    .line 8
    .line 9
    invoke-interface {v0}, LK3/h;->g()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-boolean v0, p0, LK3/M;->N:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, LK3/M;->j()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iget-object v2, p0, LK3/M;->t:LK3/h;

    .line 24
    .line 25
    invoke-interface {v2}, LK3/h;->getPositionUs()J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    iget-object p0, p0, LK3/M;->t:LK3/h;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-interface {p0}, LK3/h;->getSampleRate()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    int-to-long v5, p0

    .line 39
    const-wide/32 v7, 0xf4240

    .line 40
    .line 41
    .line 42
    sget-object v9, Ljava/math/RoundingMode;->UP:Ljava/math/RoundingMode;

    .line 43
    .line 44
    invoke-static/range {v3 .. v9}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    cmp-long p0, v0, v2

    .line 49
    .line 50
    if-lez p0, :cond_1

    .line 51
    .line 52
    const/4 p0, 0x1

    .line 53
    return p0

    .line 54
    :cond_1
    const/4 p0, 0x0

    .line 55
    return p0
.end method

.method public final m()Z
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/s;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/M;->k:LK3/M$g;

    .line 2
    .line 3
    iget-object v1, v0, LK3/M$g;->a:Ljava/lang/Exception;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    sget-object v1, LK3/M;->c0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 20
    .line 21
    .line 22
    move-result-wide v4

    .line 23
    iget-wide v0, v0, LK3/M$g;->c:J

    .line 24
    .line 25
    cmp-long v0, v4, v0

    .line 26
    .line 27
    if-gez v0, :cond_2

    .line 28
    .line 29
    :goto_0
    move v0, v3

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    :goto_1
    move v0, v2

    .line 32
    :goto_2
    if-eqz v0, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    :try_start_0
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 36
    .line 37
    iget-object v0, v0, LK3/M$d;->e:LK3/i$f;

    .line 38
    .line 39
    invoke-virtual {p0, v0}, LK3/M;->b(LK3/i$f;)LK3/h;

    .line 40
    .line 41
    .line 42
    move-result-object v0
    :try_end_0
    .catch LK3/s; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    goto :goto_6

    .line 44
    :catch_0
    move-exception v0

    .line 45
    move-object v1, v0

    .line 46
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 47
    .line 48
    iget-object v0, v0, LK3/M$d;->e:LK3/i$f;

    .line 49
    .line 50
    iget v0, v0, LK3/i$f;->f:I

    .line 51
    .line 52
    :goto_3
    const v4, 0xf4240

    .line 53
    .line 54
    .line 55
    if-le v0, v4, :cond_f

    .line 56
    .line 57
    div-int/lit8 v0, v0, 0x2

    .line 58
    .line 59
    iget-object v4, p0, LK3/M;->p:LK3/M$d;

    .line 60
    .line 61
    iget v5, v4, LK3/M$d;->d:I

    .line 62
    .line 63
    const/4 v6, -0x1

    .line 64
    if-eq v5, v6, :cond_4

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    move v5, v3

    .line 68
    :goto_4
    rem-int v6, v0, v5

    .line 69
    .line 70
    if-eqz v6, :cond_5

    .line 71
    .line 72
    sub-int/2addr v5, v6

    .line 73
    add-int/2addr v5, v0

    .line 74
    goto :goto_5

    .line 75
    :cond_5
    move v5, v0

    .line 76
    :goto_5
    iget-object v0, v4, LK3/M$d;->e:LK3/i$f;

    .line 77
    .line 78
    invoke-virtual {v0}, LK3/i$f;->a()LK3/i$f$a;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput v5, v0, LK3/i$f$a;->f:I

    .line 83
    .line 84
    new-instance v11, LK3/i$f;

    .line 85
    .line 86
    invoke-direct {v11, v0}, LK3/i$f;-><init>(LK3/i$f$a;)V

    .line 87
    .line 88
    .line 89
    :try_start_1
    invoke-virtual {p0, v11}, LK3/M;->b(LK3/i$f;)LK3/h;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v4, p0, LK3/M;->p:LK3/M$d;

    .line 94
    .line 95
    new-instance v6, LK3/M$d;

    .line 96
    .line 97
    iget v10, v4, LK3/M$d;->d:I

    .line 98
    .line 99
    iget-object v7, v4, LK3/M$d;->a:Lz3/r;

    .line 100
    .line 101
    iget-object v12, v4, LK3/M$d;->f:LA3/k;

    .line 102
    .line 103
    iget-object v8, v4, LK3/M$d;->b:Lz3/r;

    .line 104
    .line 105
    iget v9, v4, LK3/M$d;->c:I

    .line 106
    .line 107
    invoke-direct/range {v6 .. v12}, LK3/M$d;-><init>(Lz3/r;Lz3/r;IILK3/i$f;LA3/k;)V

    .line 108
    .line 109
    .line 110
    iput-object v6, p0, LK3/M;->p:LK3/M$d;
    :try_end_1
    .catch LK3/s; {:try_start_1 .. :try_end_1} :catch_1

    .line 111
    .line 112
    :goto_6
    iput-object v0, p0, LK3/M;->t:LK3/h;

    .line 113
    .line 114
    new-instance v1, LK3/M$a;

    .line 115
    .line 116
    iget-object v4, p0, LK3/M;->p:LK3/M$d;

    .line 117
    .line 118
    iget-object v4, v4, LK3/M$d;->e:LK3/i$f;

    .line 119
    .line 120
    invoke-direct {v1, p0, v4}, LK3/M$a;-><init>(LK3/M;LK3/i$f;)V

    .line 121
    .line 122
    .line 123
    iput-object v1, p0, LK3/M;->j:LK3/M$a;

    .line 124
    .line 125
    check-cast v0, LK3/x;

    .line 126
    .line 127
    iget-object v0, v0, LK3/x;->j:LC3/w;

    .line 128
    .line 129
    invoke-virtual {v0, v1}, LC3/w;->a(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, LK3/M;->t:LK3/h;

    .line 133
    .line 134
    invoke-interface {v0}, LK3/h;->g()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_6

    .line 139
    .line 140
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 141
    .line 142
    iget-object v1, v0, LK3/M$d;->e:LK3/i$f;

    .line 143
    .line 144
    iget-boolean v1, v1, LK3/i$f;->k:Z

    .line 145
    .line 146
    if-eqz v1, :cond_6

    .line 147
    .line 148
    iget-object v1, p0, LK3/M;->t:LK3/h;

    .line 149
    .line 150
    iget-object v0, v0, LK3/M$d;->a:Lz3/r;

    .line 151
    .line 152
    iget v4, v0, Lz3/r;->J:I

    .line 153
    .line 154
    iget v0, v0, Lz3/r;->K:I

    .line 155
    .line 156
    invoke-interface {v1, v4, v0}, LK3/h;->f(II)V

    .line 157
    .line 158
    .line 159
    :cond_6
    iget-object v0, p0, LK3/M;->m:LJ3/R0;

    .line 160
    .line 161
    if-eqz v0, :cond_7

    .line 162
    .line 163
    iget-object v1, p0, LK3/M;->t:LK3/h;

    .line 164
    .line 165
    invoke-interface {v1, v0}, LK3/h;->e(LJ3/R0;)V

    .line 166
    .line 167
    .line 168
    :cond_7
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_8

    .line 173
    .line 174
    iget-object v0, p0, LK3/M;->t:LK3/h;

    .line 175
    .line 176
    iget v1, p0, LK3/M;->H:F

    .line 177
    .line 178
    invoke-interface {v0, v1}, LK3/h;->setVolume(F)V

    .line 179
    .line 180
    .line 181
    :cond_8
    iget-object v0, p0, LK3/M;->S:Lz3/g;

    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    iget-object v0, p0, LK3/M;->T:Landroid/media/AudioDeviceInfo;

    .line 187
    .line 188
    if-eqz v0, :cond_9

    .line 189
    .line 190
    iget-object v1, p0, LK3/M;->t:LK3/h;

    .line 191
    .line 192
    invoke-interface {v1, v0}, LK3/h;->a(Landroid/media/AudioDeviceInfo;)V

    .line 193
    .line 194
    .line 195
    :cond_9
    iput-boolean v3, p0, LK3/M;->F:Z

    .line 196
    .line 197
    iget-object v0, p0, LK3/M;->t:LK3/h;

    .line 198
    .line 199
    invoke-interface {v0}, LK3/h;->getAudioSessionId()I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    iget v1, p0, LK3/M;->Q:I

    .line 204
    .line 205
    if-eq v0, v1, :cond_a

    .line 206
    .line 207
    move v2, v3

    .line 208
    :cond_a
    iput v0, p0, LK3/M;->Q:I

    .line 209
    .line 210
    iget-object v0, p0, LK3/M;->n:LK3/Q$a;

    .line 211
    .line 212
    if-eqz v0, :cond_e

    .line 213
    .line 214
    iget-object v1, p0, LK3/M;->p:LK3/M$d;

    .line 215
    .line 216
    new-instance v4, LC4/f;

    .line 217
    .line 218
    iget-object v1, v1, LK3/M$d;->e:LK3/i$f;

    .line 219
    .line 220
    iget v1, v1, LK3/i$f;->a:I

    .line 221
    .line 222
    const/4 v1, 0x1

    .line 223
    invoke-direct {v4, v1}, LC4/f;-><init>(I)V

    .line 224
    .line 225
    .line 226
    iget-object v0, v0, LK3/Q$a;->a:LK3/Q;

    .line 227
    .line 228
    iget-object v0, v0, LK3/Q;->l1:LK3/q;

    .line 229
    .line 230
    iget-object v1, v0, LK3/q;->a:Landroid/os/Handler;

    .line 231
    .line 232
    if-eqz v1, :cond_b

    .line 233
    .line 234
    new-instance v5, LC3/h0;

    .line 235
    .line 236
    const/4 v6, 0x1

    .line 237
    invoke-direct {v5, v0, v6, v4}, LC3/h0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 241
    .line 242
    .line 243
    :cond_b
    if-eqz v2, :cond_e

    .line 244
    .line 245
    iput-boolean v3, p0, LK3/M;->R:Z

    .line 246
    .line 247
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 248
    .line 249
    iget-object v1, v0, LK3/M$d;->e:LK3/i$f;

    .line 250
    .line 251
    invoke-virtual {v1}, LK3/i$f;->a()LK3/i$f$a;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    iget v2, p0, LK3/M;->Q:I

    .line 256
    .line 257
    iput v2, v1, LK3/i$f$a;->h:I

    .line 258
    .line 259
    new-instance v9, LK3/i$f;

    .line 260
    .line 261
    invoke-direct {v9, v1}, LK3/i$f;-><init>(LK3/i$f$a;)V

    .line 262
    .line 263
    .line 264
    new-instance v4, LK3/M$d;

    .line 265
    .line 266
    iget-object v6, v0, LK3/M$d;->b:Lz3/r;

    .line 267
    .line 268
    iget v7, v0, LK3/M$d;->c:I

    .line 269
    .line 270
    iget-object v5, v0, LK3/M$d;->a:Lz3/r;

    .line 271
    .line 272
    iget v8, v0, LK3/M$d;->d:I

    .line 273
    .line 274
    iget-object v10, v0, LK3/M$d;->f:LA3/k;

    .line 275
    .line 276
    invoke-direct/range {v4 .. v10}, LK3/M$d;-><init>(Lz3/r;Lz3/r;IILK3/i$f;LA3/k;)V

    .line 277
    .line 278
    .line 279
    iput-object v4, p0, LK3/M;->p:LK3/M$d;

    .line 280
    .line 281
    iget-object v0, p0, LK3/M;->o:LK3/M$d;

    .line 282
    .line 283
    if-eqz v0, :cond_c

    .line 284
    .line 285
    iget-object v1, v0, LK3/M$d;->e:LK3/i$f;

    .line 286
    .line 287
    invoke-virtual {v1}, LK3/i$f;->a()LK3/i$f$a;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    iget v2, p0, LK3/M;->Q:I

    .line 292
    .line 293
    iput v2, v1, LK3/i$f$a;->h:I

    .line 294
    .line 295
    new-instance v9, LK3/i$f;

    .line 296
    .line 297
    invoke-direct {v9, v1}, LK3/i$f;-><init>(LK3/i$f$a;)V

    .line 298
    .line 299
    .line 300
    new-instance v4, LK3/M$d;

    .line 301
    .line 302
    iget-object v6, v0, LK3/M$d;->b:Lz3/r;

    .line 303
    .line 304
    iget v7, v0, LK3/M$d;->c:I

    .line 305
    .line 306
    iget-object v5, v0, LK3/M$d;->a:Lz3/r;

    .line 307
    .line 308
    iget v8, v0, LK3/M$d;->d:I

    .line 309
    .line 310
    iget-object v10, v0, LK3/M$d;->f:LA3/k;

    .line 311
    .line 312
    invoke-direct/range {v4 .. v10}, LK3/M$d;-><init>(Lz3/r;Lz3/r;IILK3/i$f;LA3/k;)V

    .line 313
    .line 314
    .line 315
    iput-object v4, p0, LK3/M;->o:LK3/M$d;

    .line 316
    .line 317
    :cond_c
    iget-object v0, p0, LK3/M;->n:LK3/Q$a;

    .line 318
    .line 319
    iget p0, p0, LK3/M;->Q:I

    .line 320
    .line 321
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 322
    .line 323
    iget-object v0, v0, LK3/Q$a;->a:LK3/Q;

    .line 324
    .line 325
    const/16 v2, 0x23

    .line 326
    .line 327
    if-lt v1, v2, :cond_d

    .line 328
    .line 329
    iget-object v1, v0, LK3/Q;->n1:LO3/n;

    .line 330
    .line 331
    if-eqz v1, :cond_d

    .line 332
    .line 333
    invoke-virtual {v1, p0}, LO3/n;->b(I)V

    .line 334
    .line 335
    .line 336
    :cond_d
    iget-object v0, v0, LK3/Q;->l1:LK3/q;

    .line 337
    .line 338
    iget-object v1, v0, LK3/q;->a:Landroid/os/Handler;

    .line 339
    .line 340
    if-eqz v1, :cond_e

    .line 341
    .line 342
    new-instance v2, LJ4/U0;

    .line 343
    .line 344
    const/4 v4, 0x1

    .line 345
    invoke-direct {v2, p0, v4, v0}, LJ4/U0;-><init>(IILjava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 349
    .line 350
    .line 351
    :cond_e
    return v3

    .line 352
    :catch_1
    move-exception v0

    .line 353
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    move v0, v5

    .line 357
    goto/16 :goto_3

    .line 358
    .line 359
    :cond_f
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 360
    .line 361
    iget-object v0, v0, LK3/M$d;->e:LK3/i$f;

    .line 362
    .line 363
    iget-boolean v0, v0, LK3/i$f;->e:Z

    .line 364
    .line 365
    if-nez v0, :cond_10

    .line 366
    .line 367
    goto :goto_7

    .line 368
    :cond_10
    iput-boolean v3, p0, LK3/M;->X:Z

    .line 369
    .line 370
    :goto_7
    throw v1
.end method

.method public final n()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK3/M;->t:LK3/h;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final o()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LK3/M;->O:Z

    .line 3
    .line 4
    invoke-virtual {p0}, LK3/M;->n()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LK3/M;->t:LK3/h;

    .line 11
    .line 12
    invoke-interface {p0}, LK3/h;->play()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final p(J)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/u;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LK3/M;->d(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LK3/M;->q:LA3/k;

    .line 11
    .line 12
    invoke-virtual {v0}, LA3/k;->e()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    if-eqz v0, :cond_8

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LK3/M;->s(Ljava/nio/ByteBuffer;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1, p2}, LK3/M;->d(J)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    :goto_0
    iget-object v0, p0, LK3/M;->q:LA3/k;

    .line 30
    .line 31
    invoke-virtual {v0}, LA3/k;->d()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_8

    .line 36
    .line 37
    :cond_2
    iget-object v0, p0, LK3/M;->q:LA3/k;

    .line 38
    .line 39
    invoke-virtual {v0}, LA3/k;->e()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    sget-object v0, LA3/l;->a:Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    iget-object v1, v0, LA3/k;->c:[Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    invoke-virtual {v0}, LA3/k;->c()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    aget-object v1, v1, v2

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_4

    .line 61
    .line 62
    move-object v0, v1

    .line 63
    goto :goto_1

    .line 64
    :cond_4
    sget-object v1, LA3/l;->a:Ljava/nio/ByteBuffer;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, LA3/k;->f(Ljava/nio/ByteBuffer;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v0, LA3/k;->c:[Ljava/nio/ByteBuffer;

    .line 70
    .line 71
    invoke-virtual {v0}, LA3/k;->c()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    aget-object v0, v1, v0

    .line 76
    .line 77
    :goto_1
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    invoke-virtual {p0, v0}, LK3/M;->s(Ljava/nio/ByteBuffer;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1, p2}, LK3/M;->d(J)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 90
    .line 91
    if-eqz v0, :cond_2

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    iget-object v0, p0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 95
    .line 96
    if-eqz v0, :cond_8

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_6

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_6
    iget-object v0, p0, LK3/M;->q:LA3/k;

    .line 106
    .line 107
    iget-object v1, p0, LK3/M;->I:Ljava/nio/ByteBuffer;

    .line 108
    .line 109
    invoke-virtual {v0}, LA3/k;->e()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_1

    .line 114
    .line 115
    iget-boolean v2, v0, LA3/k;->d:Z

    .line 116
    .line 117
    if-eqz v2, :cond_7

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    invoke-virtual {v0, v1}, LA3/k;->f(Ljava/nio/ByteBuffer;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_8
    :goto_2
    return-void
.end method

.method public final q()V
    .locals 9

    .line 1
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LK3/M;->o:LK3/M$d;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LK3/M;->o:LK3/M$d;

    .line 13
    .line 14
    :cond_0
    :try_start_0
    iget-object v0, p0, LK3/M;->r:LK3/i;

    .line 15
    .line 16
    iget-object v1, p0, LK3/M;->p:LK3/M$d;

    .line 17
    .line 18
    iget-object v1, v1, LK3/M$d;->b:Lz3/r;

    .line 19
    .line 20
    invoke-virtual {p0, v1}, LK3/M;->g(Lz3/r;)LK3/i$b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, v1}, LK3/i;->d(LK3/i$b;)LK3/i$f;

    .line 25
    .line 26
    .line 27
    move-result-object v7
    :try_end_0
    .catch LK3/i$a; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    new-instance v2, LK3/M$d;

    .line 29
    .line 30
    iget-object v0, p0, LK3/M;->p:LK3/M$d;

    .line 31
    .line 32
    iget-object v3, v0, LK3/M$d;->a:Lz3/r;

    .line 33
    .line 34
    iget-object v4, v0, LK3/M$d;->b:Lz3/r;

    .line 35
    .line 36
    iget v5, v0, LK3/M$d;->c:I

    .line 37
    .line 38
    iget v6, v0, LK3/M$d;->d:I

    .line 39
    .line 40
    iget-object v8, v0, LK3/M$d;->f:LA3/k;

    .line 41
    .line 42
    invoke-direct/range {v2 .. v8}, LK3/M$d;-><init>(Lz3/r;Lz3/r;IILK3/i$f;LA3/k;)V

    .line 43
    .line 44
    .line 45
    iput-object v2, p0, LK3/M;->p:LK3/M$d;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception v0

    .line 49
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    new-instance v2, LK3/r;

    .line 52
    .line 53
    iget-object p0, p0, LK3/M;->p:LK3/M$d;

    .line 54
    .line 55
    iget-object p0, p0, LK3/M$d;->a:Lz3/r;

    .line 56
    .line 57
    invoke-direct {v2, v0, p0}, LK3/r;-><init>(Ljava/lang/Exception;Lz3/r;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    throw v1

    .line 64
    :cond_1
    :goto_0
    invoke-virtual {p0}, LK3/M;->f()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final r()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, LK3/M;->f()V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, LK3/M;->g:LUf/l0;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, LUf/E;->B(I)LUf/E$b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    invoke-virtual {v1}, LUf/a;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, LUf/a;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LA3/l;

    .line 22
    .line 23
    invoke-interface {v2}, LA3/l;->reset()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v1, p0, LK3/M;->e:LA3/p;

    .line 28
    .line 29
    invoke-virtual {v1}, LA3/m;->reset()V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LK3/M;->f:LK3/W;

    .line 33
    .line 34
    invoke-virtual {v1}, LA3/m;->reset()V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, LK3/M;->q:LA3/k;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    move v2, v0

    .line 42
    :goto_1
    iget-object v3, v1, LA3/k;->a:LUf/l0;

    .line 43
    .line 44
    iget v4, v3, LUf/l0;->d:I

    .line 45
    .line 46
    if-ge v2, v4, :cond_1

    .line 47
    .line 48
    invoke-virtual {v3, v2}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, LA3/l;

    .line 53
    .line 54
    sget-object v4, LA3/l$b;->b:LA3/l$b;

    .line 55
    .line 56
    invoke-interface {v3, v4}, LA3/l;->c(LA3/l$b;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v3}, LA3/l;->reset()V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    iget-object v2, v1, LA3/k;->b:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 68
    .line 69
    .line 70
    new-array v2, v0, [Ljava/nio/ByteBuffer;

    .line 71
    .line 72
    iput-object v2, v1, LA3/k;->c:[Ljava/nio/ByteBuffer;

    .line 73
    .line 74
    sget-object v2, LA3/l$a;->e:LA3/l$a;

    .line 75
    .line 76
    iput-boolean v0, v1, LA3/k;->d:Z

    .line 77
    .line 78
    :cond_2
    iput-boolean v0, p0, LK3/M;->O:Z

    .line 79
    .line 80
    iput-boolean v0, p0, LK3/M;->X:Z

    .line 81
    .line 82
    return-void
.end method

.method public final s(Ljava/nio/ByteBuffer;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v1, v0, LK3/M;->p:LK3/M$d;

    .line 21
    .line 22
    invoke-static {v1}, LK3/M$d;->a(LK3/M$d;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    const-wide/16 v1, 0x14

    .line 30
    .line 31
    invoke-static {v1, v2}, LC3/d0;->N(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    iget-object v1, v0, LK3/M;->p:LK3/M$d;

    .line 36
    .line 37
    iget-object v1, v1, LK3/M$d;->e:LK3/i$f;

    .line 38
    .line 39
    iget v1, v1, LK3/i$f;->b:I

    .line 40
    .line 41
    int-to-long v5, v1

    .line 42
    const-wide/32 v7, 0xf4240

    .line 43
    .line 44
    .line 45
    sget-object v9, Ljava/math/RoundingMode;->UP:Ljava/math/RoundingMode;

    .line 46
    .line 47
    invoke-static/range {v3 .. v9}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    long-to-int v1, v1

    .line 52
    invoke-virtual {v0}, LK3/M;->j()J

    .line 53
    .line 54
    .line 55
    move-result-wide v2

    .line 56
    int-to-long v4, v1

    .line 57
    cmp-long v6, v2, v4

    .line 58
    .line 59
    if-ltz v6, :cond_3

    .line 60
    .line 61
    :goto_1
    move-object/from16 v3, p1

    .line 62
    .line 63
    goto/16 :goto_9

    .line 64
    .line 65
    :cond_3
    iget-object v6, v0, LK3/M;->p:LK3/M$d;

    .line 66
    .line 67
    iget-object v7, v6, LK3/M$d;->e:LK3/i$f;

    .line 68
    .line 69
    iget v7, v7, LK3/i$f;->a:I

    .line 70
    .line 71
    long-to-int v2, v2

    .line 72
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->remaining()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    invoke-virtual {v3, v8}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->position()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    :cond_4
    :goto_2
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    if-eqz v9, :cond_1b

    .line 97
    .line 98
    if-ge v2, v1, :cond_1b

    .line 99
    .line 100
    const/high16 v16, 0x4f000000

    .line 101
    .line 102
    const/high16 v17, -0x31000000

    .line 103
    .line 104
    const/high16 v10, 0x50000000

    .line 105
    .line 106
    const-wide v18, 0x41dfffffffc00000L    # 2.147483647E9

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    const/high16 v11, 0x10000000

    .line 112
    .line 113
    const/16 v12, 0x16

    .line 114
    .line 115
    const-wide/high16 v20, -0x3e20000000000000L    # -2.147483648E9

    .line 116
    .line 117
    const/16 v13, 0x15

    .line 118
    .line 119
    const/4 v14, 0x4

    .line 120
    const/4 v15, 0x3

    .line 121
    const/4 v9, 0x2

    .line 122
    if-eq v7, v9, :cond_f

    .line 123
    .line 124
    if-eq v7, v15, :cond_e

    .line 125
    .line 126
    if-eq v7, v14, :cond_c

    .line 127
    .line 128
    if-eq v7, v13, :cond_b

    .line 129
    .line 130
    if-eq v7, v12, :cond_a

    .line 131
    .line 132
    if-eq v7, v11, :cond_9

    .line 133
    .line 134
    if-eq v7, v10, :cond_8

    .line 135
    .line 136
    const/high16 v10, 0x60000000

    .line 137
    .line 138
    if-eq v7, v10, :cond_7

    .line 139
    .line 140
    const/high16 v10, 0x70000000

    .line 141
    .line 142
    if-ne v7, v10, :cond_6

    .line 143
    .line 144
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getDouble()D

    .line 145
    .line 146
    .line 147
    move-result-wide v11

    .line 148
    const-wide/high16 v13, 0x3ff0000000000000L    # 1.0

    .line 149
    .line 150
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->min(DD)D

    .line 151
    .line 152
    .line 153
    move-result-wide v11

    .line 154
    const-wide/high16 v13, -0x4010000000000000L    # -1.0

    .line 155
    .line 156
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->max(DD)D

    .line 157
    .line 158
    .line 159
    move-result-wide v11

    .line 160
    const-wide/16 v13, 0x0

    .line 161
    .line 162
    cmpg-double v13, v11, v13

    .line 163
    .line 164
    if-gez v13, :cond_5

    .line 165
    .line 166
    neg-double v11, v11

    .line 167
    mul-double v11, v11, v20

    .line 168
    .line 169
    :goto_3
    double-to-int v11, v11

    .line 170
    goto/16 :goto_7

    .line 171
    .line 172
    :cond_5
    mul-double v11, v11, v18

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 176
    .line 177
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 178
    .line 179
    .line 180
    throw v0

    .line 181
    :cond_7
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 182
    .line 183
    .line 184
    move-result v11

    .line 185
    and-int/lit16 v11, v11, 0xff

    .line 186
    .line 187
    shl-int/lit8 v11, v11, 0x18

    .line 188
    .line 189
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 190
    .line 191
    .line 192
    move-result v12

    .line 193
    and-int/lit16 v12, v12, 0xff

    .line 194
    .line 195
    shl-int/lit8 v12, v12, 0x10

    .line 196
    .line 197
    or-int/2addr v11, v12

    .line 198
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 199
    .line 200
    .line 201
    move-result v12

    .line 202
    and-int/lit16 v12, v12, 0xff

    .line 203
    .line 204
    shl-int/lit8 v12, v12, 0x8

    .line 205
    .line 206
    or-int/2addr v11, v12

    .line 207
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 208
    .line 209
    .line 210
    move-result v12

    .line 211
    and-int/lit16 v12, v12, 0xff

    .line 212
    .line 213
    :goto_4
    or-int/2addr v11, v12

    .line 214
    goto/16 :goto_7

    .line 215
    .line 216
    :cond_8
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 217
    .line 218
    .line 219
    move-result v11

    .line 220
    and-int/lit16 v11, v11, 0xff

    .line 221
    .line 222
    shl-int/lit8 v11, v11, 0x18

    .line 223
    .line 224
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    and-int/lit16 v12, v12, 0xff

    .line 229
    .line 230
    shl-int/lit8 v12, v12, 0x10

    .line 231
    .line 232
    or-int/2addr v11, v12

    .line 233
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 234
    .line 235
    .line 236
    move-result v12

    .line 237
    and-int/lit16 v12, v12, 0xff

    .line 238
    .line 239
    shl-int/lit8 v12, v12, 0x8

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_9
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 243
    .line 244
    .line 245
    move-result v11

    .line 246
    and-int/lit16 v11, v11, 0xff

    .line 247
    .line 248
    shl-int/lit8 v11, v11, 0x18

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 251
    .line 252
    .line 253
    move-result v12

    .line 254
    and-int/lit16 v12, v12, 0xff

    .line 255
    .line 256
    shl-int/lit8 v12, v12, 0x10

    .line 257
    .line 258
    goto :goto_4

    .line 259
    :cond_a
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 260
    .line 261
    .line 262
    move-result v11

    .line 263
    and-int/lit16 v11, v11, 0xff

    .line 264
    .line 265
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 266
    .line 267
    .line 268
    move-result v12

    .line 269
    and-int/lit16 v12, v12, 0xff

    .line 270
    .line 271
    shl-int/lit8 v12, v12, 0x8

    .line 272
    .line 273
    or-int/2addr v11, v12

    .line 274
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 275
    .line 276
    .line 277
    move-result v12

    .line 278
    and-int/lit16 v12, v12, 0xff

    .line 279
    .line 280
    shl-int/lit8 v12, v12, 0x10

    .line 281
    .line 282
    or-int/2addr v11, v12

    .line 283
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 284
    .line 285
    .line 286
    move-result v12

    .line 287
    :goto_5
    and-int/lit16 v12, v12, 0xff

    .line 288
    .line 289
    shl-int/lit8 v12, v12, 0x18

    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_b
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 293
    .line 294
    .line 295
    move-result v11

    .line 296
    and-int/lit16 v11, v11, 0xff

    .line 297
    .line 298
    shl-int/lit8 v11, v11, 0x8

    .line 299
    .line 300
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 301
    .line 302
    .line 303
    move-result v12

    .line 304
    and-int/lit16 v12, v12, 0xff

    .line 305
    .line 306
    shl-int/lit8 v12, v12, 0x10

    .line 307
    .line 308
    or-int/2addr v11, v12

    .line 309
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 310
    .line 311
    .line 312
    move-result v12

    .line 313
    goto :goto_5

    .line 314
    :cond_c
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 315
    .line 316
    .line 317
    move-result v11

    .line 318
    const/high16 v12, -0x40800000    # -1.0f

    .line 319
    .line 320
    const/high16 v13, 0x3f800000    # 1.0f

    .line 321
    .line 322
    invoke-static {v11, v12, v13}, LC3/d0;->i(FFF)F

    .line 323
    .line 324
    .line 325
    move-result v11

    .line 326
    const/4 v12, 0x0

    .line 327
    cmpg-float v12, v11, v12

    .line 328
    .line 329
    if-gez v12, :cond_d

    .line 330
    .line 331
    neg-float v11, v11

    .line 332
    mul-float v11, v11, v17

    .line 333
    .line 334
    :goto_6
    float-to-int v11, v11

    .line 335
    goto :goto_7

    .line 336
    :cond_d
    mul-float v11, v11, v16

    .line 337
    .line 338
    goto :goto_6

    .line 339
    :cond_e
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 340
    .line 341
    .line 342
    move-result v11

    .line 343
    and-int/lit16 v11, v11, 0xff

    .line 344
    .line 345
    shl-int/lit8 v11, v11, 0x18

    .line 346
    .line 347
    goto :goto_7

    .line 348
    :cond_f
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 349
    .line 350
    .line 351
    move-result v11

    .line 352
    and-int/lit16 v11, v11, 0xff

    .line 353
    .line 354
    shl-int/lit8 v11, v11, 0x10

    .line 355
    .line 356
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 357
    .line 358
    .line 359
    move-result v12

    .line 360
    goto :goto_5

    .line 361
    :goto_7
    int-to-long v11, v11

    .line 362
    int-to-long v13, v2

    .line 363
    mul-long/2addr v11, v13

    .line 364
    div-long/2addr v11, v4

    .line 365
    long-to-int v11, v11

    .line 366
    if-eq v7, v9, :cond_1a

    .line 367
    .line 368
    if-eq v7, v15, :cond_19

    .line 369
    .line 370
    const/4 v9, 0x4

    .line 371
    if-eq v7, v9, :cond_17

    .line 372
    .line 373
    const/16 v9, 0x15

    .line 374
    .line 375
    if-eq v7, v9, :cond_16

    .line 376
    .line 377
    const/16 v9, 0x16

    .line 378
    .line 379
    if-eq v7, v9, :cond_15

    .line 380
    .line 381
    const/high16 v10, 0x10000000

    .line 382
    .line 383
    if-eq v7, v10, :cond_14

    .line 384
    .line 385
    const/high16 v9, 0x50000000

    .line 386
    .line 387
    if-eq v7, v9, :cond_13

    .line 388
    .line 389
    const/high16 v10, 0x60000000

    .line 390
    .line 391
    if-eq v7, v10, :cond_12

    .line 392
    .line 393
    const/high16 v10, 0x70000000

    .line 394
    .line 395
    if-ne v7, v10, :cond_11

    .line 396
    .line 397
    if-gez v11, :cond_10

    .line 398
    .line 399
    int-to-double v9, v11

    .line 400
    neg-double v9, v9

    .line 401
    div-double v9, v9, v20

    .line 402
    .line 403
    invoke-virtual {v3, v9, v10}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 404
    .line 405
    .line 406
    goto/16 :goto_8

    .line 407
    .line 408
    :cond_10
    int-to-double v9, v11

    .line 409
    div-double v9, v9, v18

    .line 410
    .line 411
    invoke-virtual {v3, v9, v10}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 412
    .line 413
    .line 414
    goto/16 :goto_8

    .line 415
    .line 416
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 417
    .line 418
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 419
    .line 420
    .line 421
    throw v0

    .line 422
    :cond_12
    shr-int/lit8 v9, v11, 0x18

    .line 423
    .line 424
    int-to-byte v9, v9

    .line 425
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 426
    .line 427
    .line 428
    shr-int/lit8 v9, v11, 0x10

    .line 429
    .line 430
    int-to-byte v9, v9

    .line 431
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 432
    .line 433
    .line 434
    shr-int/lit8 v9, v11, 0x8

    .line 435
    .line 436
    int-to-byte v9, v9

    .line 437
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 438
    .line 439
    .line 440
    int-to-byte v9, v11

    .line 441
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 442
    .line 443
    .line 444
    goto/16 :goto_8

    .line 445
    .line 446
    :cond_13
    shr-int/lit8 v9, v11, 0x18

    .line 447
    .line 448
    int-to-byte v9, v9

    .line 449
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 450
    .line 451
    .line 452
    shr-int/lit8 v9, v11, 0x10

    .line 453
    .line 454
    int-to-byte v9, v9

    .line 455
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 456
    .line 457
    .line 458
    shr-int/lit8 v9, v11, 0x8

    .line 459
    .line 460
    int-to-byte v9, v9

    .line 461
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 462
    .line 463
    .line 464
    goto :goto_8

    .line 465
    :cond_14
    shr-int/lit8 v9, v11, 0x18

    .line 466
    .line 467
    int-to-byte v9, v9

    .line 468
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 469
    .line 470
    .line 471
    shr-int/lit8 v9, v11, 0x10

    .line 472
    .line 473
    int-to-byte v9, v9

    .line 474
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 475
    .line 476
    .line 477
    goto :goto_8

    .line 478
    :cond_15
    int-to-byte v9, v11

    .line 479
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 480
    .line 481
    .line 482
    shr-int/lit8 v9, v11, 0x8

    .line 483
    .line 484
    int-to-byte v9, v9

    .line 485
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 486
    .line 487
    .line 488
    shr-int/lit8 v9, v11, 0x10

    .line 489
    .line 490
    int-to-byte v9, v9

    .line 491
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 492
    .line 493
    .line 494
    shr-int/lit8 v9, v11, 0x18

    .line 495
    .line 496
    int-to-byte v9, v9

    .line 497
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 498
    .line 499
    .line 500
    goto :goto_8

    .line 501
    :cond_16
    shr-int/lit8 v9, v11, 0x8

    .line 502
    .line 503
    int-to-byte v9, v9

    .line 504
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 505
    .line 506
    .line 507
    shr-int/lit8 v9, v11, 0x10

    .line 508
    .line 509
    int-to-byte v9, v9

    .line 510
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 511
    .line 512
    .line 513
    shr-int/lit8 v9, v11, 0x18

    .line 514
    .line 515
    int-to-byte v9, v9

    .line 516
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 517
    .line 518
    .line 519
    goto :goto_8

    .line 520
    :cond_17
    if-gez v11, :cond_18

    .line 521
    .line 522
    int-to-float v9, v11

    .line 523
    neg-float v9, v9

    .line 524
    div-float v9, v9, v17

    .line 525
    .line 526
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 527
    .line 528
    .line 529
    goto :goto_8

    .line 530
    :cond_18
    int-to-float v9, v11

    .line 531
    div-float v9, v9, v16

    .line 532
    .line 533
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 534
    .line 535
    .line 536
    goto :goto_8

    .line 537
    :cond_19
    shr-int/lit8 v9, v11, 0x18

    .line 538
    .line 539
    int-to-byte v9, v9

    .line 540
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 541
    .line 542
    .line 543
    goto :goto_8

    .line 544
    :cond_1a
    shr-int/lit8 v9, v11, 0x10

    .line 545
    .line 546
    int-to-byte v9, v9

    .line 547
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 548
    .line 549
    .line 550
    shr-int/lit8 v9, v11, 0x18

    .line 551
    .line 552
    int-to-byte v9, v9

    .line 553
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 554
    .line 555
    .line 556
    :goto_8
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->position()I

    .line 557
    .line 558
    .line 559
    move-result v9

    .line 560
    iget v10, v6, LK3/M$d;->d:I

    .line 561
    .line 562
    add-int/2addr v10, v8

    .line 563
    if-ne v9, v10, :cond_4

    .line 564
    .line 565
    add-int/lit8 v2, v2, 0x1

    .line 566
    .line 567
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->position()I

    .line 568
    .line 569
    .line 570
    move-result v8

    .line 571
    goto/16 :goto_2

    .line 572
    .line 573
    :cond_1b
    move-object/from16 v1, p1

    .line 574
    .line 575
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 576
    .line 577
    .line 578
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 579
    .line 580
    .line 581
    :goto_9
    iput-object v3, v0, LK3/M;->K:Ljava/nio/ByteBuffer;

    .line 582
    .line 583
    return-void
.end method

.method public final t()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK3/M;->p:LK3/M$d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LK3/M$d;->e:LK3/i$f;

    .line 6
    .line 7
    iget-boolean p0, p0, LK3/i$f;->j:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method
