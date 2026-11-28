.class public Lwb/e;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Llb/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lwb/f;",
        ">;",
        "Llb/g;"
    }
.end annotation


# static fields
.field public static final I4:B = 0x0t

.field public static final R4:B = 0x1t

.field public static final R8:B = -0x1t

.field public static final Sa:I = 0x1

.field public static final Ta:I = 0x2

.field public static final Ua:I = 0x3

.field public static final Va:I = 0x1

.field public static final Wa:I = 0x2

.field public static final Xa:I = 0x4

.field public static final Ya:I = 0x0

.field public static final Za:I = 0x1

.field public static final ab:I = 0x2

.field public static final ba:I = 0x0

.field public static final bb:I = 0x3

.field public static final cb:I = 0x4

.field public static final db:I = 0x5

.field public static final eb:I = 0x1

.field public static final fb:I = 0x2

.field public static final gb:I = 0x4

.field public static final h4:Lorg/slf4j/Logger;

.field public static final h5:B = 0x8t

.field public static final h6:B = 0x9t

.field public static final hb:I = 0x8

.field public static final ib:I = 0x10

.field public static final jb:I = 0x20

.field public static final kb:I = 0x40

.field public static final lb:I = 0x100

.field public static final mb:I = 0x200

.field public static final nb:I = 0x400

.field public static final ob:I = 0x800

.field public static final pb:I = 0x1000

.field public static final qb:I = 0x2000

.field public static final rb:I = 0x4000

.field public static final sb:I = 0x8000

.field public static final tb:I = 0x10000

.field public static final ub:I = 0x20000

.field public static final vb:I = 0x100000

.field public static final wb:I = 0x200000

.field public static final xb:I = 0x400000

.field public static final yb:I = 0x800000


# instance fields
.field public C2:I

.field public I2:Ljava/lang/String;

.field public V1:B

.field public V2:[Lwb/a;

.field public V3:Ljava/lang/String;

.field public b2:B

.field public b4:Z

.field public g2:I

.field public h2:J

.field public h3:Ljava/lang/String;

.field public p2:I

.field public q2:I

.field public q3:Ljava/lang/String;

.field public x2:I

.field public y2:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lwb/e;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lwb/e;->h4:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-byte p1, p0, Lwb/e;->b2:B

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    iput v0, p0, Lwb/e;->g2:I

    .line 10
    .line 11
    const v0, 0x120089

    .line 12
    .line 13
    .line 14
    iput v0, p0, Lwb/e;->p2:I

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    iput v0, p0, Lwb/e;->x2:I

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput v0, p0, Lwb/e;->y2:I

    .line 21
    .line 22
    iput p1, p0, Lwb/e;->C2:I

    .line 23
    .line 24
    invoke-virtual {p0, p2}, Lwb/e;->setPath(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public A(Z)V
    .locals 1

    .line 1
    const/high16 v0, 0x10000000

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lvb/b;->o0(I)V

    .line 4
    .line 5
    .line 6
    iput-boolean p1, p0, Lwb/e;->b4:Z

    .line 7
    .line 8
    return-void
.end method

.method public B()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lwb/e;->b4:Z

    .line 2
    .line 3
    return v0
.end method

.method public F()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/e;->h3:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    sget-object v3, Lwb/e;->h4:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v5, "Opening "

    .line 21
    .line 22
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v5, v0, Lwb/e;->I2:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v5, "Flags are "

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual/range {p0 .. p0}, Lvb/b;->z0()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    const/4 v6, 0x4

    .line 52
    invoke-static {v5, v6}, LNb/e;->c(II)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    const-wide/16 v3, 0x39

    .line 67
    .line 68
    invoke-static {v3, v4, v1, v2}, LFb/a;->f(J[BI)V

    .line 69
    .line 70
    .line 71
    add-int/lit8 v3, v2, 0x2

    .line 72
    .line 73
    iget-byte v4, v0, Lwb/e;->V1:B

    .line 74
    .line 75
    aput-byte v4, v1, v3

    .line 76
    .line 77
    add-int/lit8 v3, v2, 0x3

    .line 78
    .line 79
    iget-byte v4, v0, Lwb/e;->b2:B

    .line 80
    .line 81
    aput-byte v4, v1, v3

    .line 82
    .line 83
    add-int/lit8 v3, v2, 0x4

    .line 84
    .line 85
    iget v4, v0, Lwb/e;->g2:I

    .line 86
    .line 87
    int-to-long v4, v4

    .line 88
    invoke-static {v4, v5, v1, v3}, LFb/a;->g(J[BI)V

    .line 89
    .line 90
    .line 91
    add-int/lit8 v3, v2, 0x8

    .line 92
    .line 93
    iget-wide v4, v0, Lwb/e;->h2:J

    .line 94
    .line 95
    invoke-static {v4, v5, v1, v3}, LFb/a;->h(J[BI)V

    .line 96
    .line 97
    .line 98
    add-int/lit8 v3, v2, 0x18

    .line 99
    .line 100
    iget v4, v0, Lwb/e;->p2:I

    .line 101
    .line 102
    int-to-long v4, v4

    .line 103
    invoke-static {v4, v5, v1, v3}, LFb/a;->g(J[BI)V

    .line 104
    .line 105
    .line 106
    add-int/lit8 v3, v2, 0x1c

    .line 107
    .line 108
    iget v4, v0, Lwb/e;->q2:I

    .line 109
    .line 110
    int-to-long v4, v4

    .line 111
    invoke-static {v4, v5, v1, v3}, LFb/a;->g(J[BI)V

    .line 112
    .line 113
    .line 114
    add-int/lit8 v3, v2, 0x20

    .line 115
    .line 116
    iget v4, v0, Lwb/e;->x2:I

    .line 117
    .line 118
    int-to-long v4, v4

    .line 119
    invoke-static {v4, v5, v1, v3}, LFb/a;->g(J[BI)V

    .line 120
    .line 121
    .line 122
    add-int/lit8 v3, v2, 0x24

    .line 123
    .line 124
    iget v4, v0, Lwb/e;->y2:I

    .line 125
    .line 126
    int-to-long v4, v4

    .line 127
    invoke-static {v4, v5, v1, v3}, LFb/a;->g(J[BI)V

    .line 128
    .line 129
    .line 130
    add-int/lit8 v3, v2, 0x28

    .line 131
    .line 132
    iget v4, v0, Lwb/e;->C2:I

    .line 133
    .line 134
    int-to-long v4, v4

    .line 135
    invoke-static {v4, v5, v1, v3}, LFb/a;->g(J[BI)V

    .line 136
    .line 137
    .line 138
    add-int/lit8 v3, v2, 0x2c

    .line 139
    .line 140
    iget-object v4, v0, Lwb/e;->I2:Ljava/lang/String;

    .line 141
    .line 142
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 143
    .line 144
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    array-length v5, v4

    .line 149
    int-to-long v5, v5

    .line 150
    add-int/lit8 v7, v2, 0x2e

    .line 151
    .line 152
    invoke-static {v5, v6, v1, v7}, LFb/a;->f(J[BI)V

    .line 153
    .line 154
    .line 155
    add-int/lit8 v5, v2, 0x30

    .line 156
    .line 157
    add-int/lit8 v6, v2, 0x34

    .line 158
    .line 159
    add-int/lit8 v7, v2, 0x38

    .line 160
    .line 161
    invoke-virtual/range {p0 .. p0}, Lvb/b;->A0()I

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    sub-int v8, v7, v8

    .line 166
    .line 167
    int-to-long v8, v8

    .line 168
    invoke-static {v8, v9, v1, v3}, LFb/a;->f(J[BI)V

    .line 169
    .line 170
    .line 171
    array-length v3, v4

    .line 172
    const/4 v8, 0x0

    .line 173
    invoke-static {v4, v8, v1, v7, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 174
    .line 175
    .line 176
    array-length v3, v4

    .line 177
    if-nez v3, :cond_1

    .line 178
    .line 179
    add-int/lit8 v3, v2, 0x39

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_1
    array-length v3, v4

    .line 183
    add-int/2addr v3, v7

    .line 184
    :goto_0
    invoke-virtual {v0, v3}, Lvb/b;->L0(I)I

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    add-int/2addr v3, v4

    .line 189
    iget-object v4, v0, Lwb/e;->V2:[Lwb/a;

    .line 190
    .line 191
    const-wide/16 v9, 0x0

    .line 192
    .line 193
    if-eqz v4, :cond_3

    .line 194
    .line 195
    array-length v4, v4

    .line 196
    if-nez v4, :cond_2

    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_2
    invoke-virtual/range {p0 .. p0}, Lvb/b;->A0()I

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    sub-int v4, v3, v4

    .line 204
    .line 205
    int-to-long v11, v4

    .line 206
    invoke-static {v11, v12, v1, v5}, LFb/a;->g(J[BI)V

    .line 207
    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_3
    :goto_1
    invoke-static {v9, v10, v1, v5}, LFb/a;->g(J[BI)V

    .line 211
    .line 212
    .line 213
    :goto_2
    iget-object v4, v0, Lwb/e;->V2:[Lwb/a;

    .line 214
    .line 215
    if-eqz v4, :cond_6

    .line 216
    .line 217
    array-length v5, v4

    .line 218
    const/4 v7, -0x1

    .line 219
    const/4 v11, 0x0

    .line 220
    const/4 v12, 0x0

    .line 221
    :goto_3
    if-ge v11, v5, :cond_5

    .line 222
    .line 223
    aget-object v13, v4, v11

    .line 224
    .line 225
    invoke-static {v9, v10, v1, v3}, LFb/a;->g(J[BI)V

    .line 226
    .line 227
    .line 228
    if-lez v7, :cond_4

    .line 229
    .line 230
    sub-int v14, v3, v3

    .line 231
    .line 232
    int-to-long v14, v14

    .line 233
    invoke-static {v14, v15, v1, v7}, LFb/a;->g(J[BI)V

    .line 234
    .line 235
    .line 236
    :cond_4
    add-int/lit8 v7, v3, 0x4

    .line 237
    .line 238
    invoke-interface {v13}, Lwb/a;->getName()[B

    .line 239
    .line 240
    .line 241
    move-result-object v14

    .line 242
    array-length v15, v14

    .line 243
    int-to-long v9, v15

    .line 244
    add-int/lit8 v15, v3, 0x6

    .line 245
    .line 246
    invoke-static {v9, v10, v1, v15}, LFb/a;->f(J[BI)V

    .line 247
    .line 248
    .line 249
    add-int/lit8 v9, v3, 0xa

    .line 250
    .line 251
    add-int/lit8 v10, v3, 0xc

    .line 252
    .line 253
    add-int/lit8 v15, v3, 0x10

    .line 254
    .line 255
    sub-int v8, v15, v3

    .line 256
    .line 257
    move-object/from16 v16, v4

    .line 258
    .line 259
    move/from16 v17, v5

    .line 260
    .line 261
    int-to-long v4, v8

    .line 262
    invoke-static {v4, v5, v1, v7}, LFb/a;->f(J[BI)V

    .line 263
    .line 264
    .line 265
    array-length v4, v14

    .line 266
    const/4 v5, 0x0

    .line 267
    invoke-static {v14, v5, v1, v15, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 268
    .line 269
    .line 270
    array-length v4, v14

    .line 271
    add-int/2addr v15, v4

    .line 272
    invoke-virtual {v0, v15}, Lvb/b;->L0(I)I

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    add-int/2addr v15, v4

    .line 277
    sub-int v4, v15, v3

    .line 278
    .line 279
    int-to-long v7, v4

    .line 280
    invoke-static {v7, v8, v1, v9}, LFb/a;->f(J[BI)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v13, v1, v15}, Ldb/p;->k([BI)I

    .line 284
    .line 285
    .line 286
    move-result v4

    .line 287
    int-to-long v7, v4

    .line 288
    invoke-static {v7, v8, v1, v10}, LFb/a;->g(J[BI)V

    .line 289
    .line 290
    .line 291
    add-int/2addr v15, v4

    .line 292
    invoke-virtual {v0, v15}, Lvb/b;->L0(I)I

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    add-int/2addr v4, v7

    .line 297
    add-int/2addr v12, v4

    .line 298
    add-int v4, v15, v7

    .line 299
    .line 300
    add-int/lit8 v11, v11, 0x1

    .line 301
    .line 302
    move v7, v3

    .line 303
    move v3, v4

    .line 304
    move-object/from16 v4, v16

    .line 305
    .line 306
    move/from16 v5, v17

    .line 307
    .line 308
    const/4 v8, 0x0

    .line 309
    const-wide/16 v9, 0x0

    .line 310
    .line 311
    goto :goto_3

    .line 312
    :cond_5
    move v8, v12

    .line 313
    goto :goto_4

    .line 314
    :cond_6
    const/4 v5, 0x0

    .line 315
    const/4 v8, 0x0

    .line 316
    :goto_4
    int-to-long v4, v8

    .line 317
    invoke-static {v4, v5, v1, v6}, LFb/a;->g(J[BI)V

    .line 318
    .line 319
    .line 320
    sub-int/2addr v3, v2

    .line 321
    return v3
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lwb/e;->e1(Ldb/d;Lvb/c;)Lwb/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lwb/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lwb/f;",
            ">;)",
            "Lwb/f;"
        }
    .end annotation

    .line 1
    new-instance p2, Lwb/f;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lwb/e;->I2:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p2, p1, v0}, Lwb/f;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p2
.end method

.method public f1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lwb/e;->y2:I

    .line 2
    .line 3
    return-void
.end method

.method public g1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lwb/e;->C2:I

    .line 2
    .line 3
    return-void
.end method

.method public getDomain()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/e;->q3:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x5c

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lwb/e;->I2:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public getServer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/e;->V3:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lwb/e;->p2:I

    .line 2
    .line 3
    return-void
.end method

.method public i1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lwb/e;->q2:I

    .line 2
    .line 3
    return-void
.end method

.method public j1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lwb/e;->g2:I

    .line 2
    .line 3
    return-void
.end method

.method public k1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lwb/e;->b2:B

    .line 2
    .line 3
    return-void
.end method

.method public l1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lwb/e;->V1:B

    .line 2
    .line 3
    return-void
.end method

.method public m1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lwb/e;->x2:I

    .line 2
    .line 3
    return-void
.end method

.method public n1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lwb/e;->h2:J

    .line 2
    .line 3
    return-void
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwb/e;->q3:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lwb/e;->V3:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lwb/e;->h3:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method public setPath(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x5c

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-le v0, v3, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    sub-int/2addr v0, v3

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-ne v0, v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    sub-int/2addr v0, v3

    .line 43
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :cond_1
    iput-object p1, p0, Lwb/e;->I2:Ljava/lang/String;

    .line 48
    .line 49
    return-void
.end method

.method public size()I
    .locals 5

    .line 1
    iget-object v0, p0, Lwb/e;->I2:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    :cond_0
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/16 v1, 0x78

    .line 18
    .line 19
    add-int/2addr v1, v0

    .line 20
    iget-object v0, p0, Lwb/e;->V2:[Lwb/a;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    array-length v2, v0

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-ge v3, v2, :cond_1

    .line 27
    .line 28
    aget-object v4, v0, v3

    .line 29
    .line 30
    invoke-interface {v4}, Ldb/p;->size()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    invoke-static {v4}, Lvb/b;->U0(I)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    add-int/2addr v1, v4

    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {v1}, Lvb/b;->U0(I)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lvb/b;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ",name="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lwb/e;->I2:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ",resolveDfs="

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget-boolean v1, p0, Lwb/e;->b4:Z

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v1, "]"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
