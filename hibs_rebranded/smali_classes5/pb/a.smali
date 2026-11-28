.class public abstract Lpb/a;
.super Lpb/c;
.source "SourceFile"


# static fields
.field public static final I4:I = 0x3

.field public static final V3:Lorg/slf4j/Logger;

.field public static final b4:I = 0x1

.field public static final h4:I = 0x2


# instance fields
.field public V2:B

.field public h3:I

.field public q3:Lpb/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lpb/a;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lpb/a;->V3:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lpb/a;-><init>(Ldb/i;Lpb/c;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;B)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0}, Lpb/a;-><init>(Ldb/i;BLpb/c;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;BLjava/lang/String;Lpb/c;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lpb/c;-><init>(Ldb/i;BLjava/lang/String;)V

    const/4 p1, -0x1

    .line 6
    iput-byte p1, p0, Lpb/a;->V2:B

    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lpb/a;->h3:I

    .line 8
    iput-object p4, p0, Lpb/a;->q3:Lpb/c;

    if-eqz p4, :cond_0

    .line 9
    invoke-virtual {p4}, Lpb/c;->X()I

    move-result p1

    int-to-byte p1, p1

    iput-byte p1, p0, Lpb/a;->V2:B

    :cond_0
    return-void
.end method

.method public constructor <init>(Ldb/i;BLpb/c;)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2}, Lpb/c;-><init>(Ldb/i;B)V

    const/4 p1, -0x1

    .line 11
    iput-byte p1, p0, Lpb/a;->V2:B

    const/4 p1, 0x0

    .line 12
    iput p1, p0, Lpb/a;->h3:I

    .line 13
    iput-object p3, p0, Lpb/a;->q3:Lpb/c;

    if-eqz p3, :cond_0

    .line 14
    invoke-virtual {p3}, Lpb/c;->X()I

    move-result p1

    int-to-byte p1, p1

    iput-byte p1, p0, Lpb/a;->V2:B

    :cond_0
    return-void
.end method

.method public constructor <init>(Ldb/i;Lpb/c;)V
    .locals 0

    .line 15
    invoke-direct {p0, p1}, Lpb/c;-><init>(Ldb/i;)V

    const/4 p1, -0x1

    .line 16
    iput-byte p1, p0, Lpb/a;->V2:B

    const/4 p1, 0x0

    .line 17
    iput p1, p0, Lpb/a;->h3:I

    .line 18
    iput-object p2, p0, Lpb/a;->q3:Lpb/c;

    if-eqz p2, :cond_0

    .line 19
    invoke-virtual {p2}, Lpb/c;->X()I

    move-result p1

    int-to-byte p1, p1

    iput-byte p1, p0, Lpb/a;->V2:B

    :cond_0
    return-void
.end method


# virtual methods
.method public final Y0()Lpb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public Z0(Ldb/i;B)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public a1()Lpb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public b1([BI)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    aget-byte v1, p1, p2

    .line 4
    .line 5
    iput v1, p0, Lpb/c;->k:I

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    aget-byte v1, p1, v0

    .line 12
    .line 13
    iput-byte v1, p0, Lpb/a;->V2:B

    .line 14
    .line 15
    add-int/lit8 v1, p2, 0x3

    .line 16
    .line 17
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iput v1, p0, Lpb/a;->h3:I

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iput-byte v2, p0, Lpb/a;->V2:B

    .line 26
    .line 27
    :cond_0
    iget v1, p0, Lpb/c;->k:I

    .line 28
    .line 29
    if-le v1, v3, :cond_1

    .line 30
    .line 31
    add-int/lit8 v1, p2, 0x5

    .line 32
    .line 33
    invoke-virtual {p0, p1, v1}, Lpb/c;->F0([BI)I

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/16 v4, -0x5e

    .line 41
    .line 42
    if-ne v1, v4, :cond_1

    .line 43
    .line 44
    move-object v1, p0

    .line 45
    check-cast v1, Lqb/l;

    .line 46
    .line 47
    invoke-virtual {v1}, Lqb/l;->m1()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1}, Lqb/l;->k1()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    const/4 v4, 0x1

    .line 58
    if-eq v1, v4, :cond_1

    .line 59
    .line 60
    iget v1, p0, Lpb/c;->k:I

    .line 61
    .line 62
    add-int/lit8 v1, v1, 0x8

    .line 63
    .line 64
    iput v1, p0, Lpb/c;->k:I

    .line 65
    .line 66
    :cond_1
    iget v1, p0, Lpb/c;->k:I

    .line 67
    .line 68
    mul-int/lit8 v1, v1, 0x2

    .line 69
    .line 70
    add-int/2addr v0, v1

    .line 71
    :cond_2
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    iput v1, p0, Lpb/c;->l:I

    .line 76
    .line 77
    add-int/2addr v0, v3

    .line 78
    if-eqz v1, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0, p1, v0}, Lpb/c;->D0([BI)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    iget v4, p0, Lpb/c;->l:I

    .line 85
    .line 86
    if-eq v1, v4, :cond_3

    .line 87
    .line 88
    sget-object v4, Lpb/a;->V3:Lorg/slf4j/Logger;

    .line 89
    .line 90
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-eqz v5, :cond_3

    .line 95
    .line 96
    new-instance v5, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const-string v6, "Short read, have "

    .line 102
    .line 103
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v1, ", want "

    .line 110
    .line 111
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget v1, p0, Lpb/c;->l:I

    .line 115
    .line 116
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v4, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_3
    iget v1, p0, Lpb/c;->l:I

    .line 127
    .line 128
    add-int/2addr v0, v1

    .line 129
    :cond_4
    iget v1, p0, Lpb/c;->f:I

    .line 130
    .line 131
    if-nez v1, :cond_a

    .line 132
    .line 133
    iget-byte v1, p0, Lpb/a;->V2:B

    .line 134
    .line 135
    if-ne v1, v2, :cond_5

    .line 136
    .line 137
    goto/16 :goto_1

    .line 138
    .line 139
    :cond_5
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 140
    .line 141
    if-eqz v0, :cond_9

    .line 142
    .line 143
    iget v2, p0, Lpb/c;->c:I

    .line 144
    .line 145
    iget v4, p0, Lpb/a;->h3:I

    .line 146
    .line 147
    add-int/2addr v4, v2

    .line 148
    iput v2, v0, Lpb/c;->c:I

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Lpb/c;->h0(I)V

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 154
    .line 155
    invoke-virtual {p0}, Lpb/c;->U()I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {v0, v1}, Lpb/c;->L0(I)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 163
    .line 164
    invoke-virtual {p0}, Lpb/c;->r0()B

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    invoke-virtual {v0, v1}, Lpb/c;->M0(B)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 172
    .line 173
    invoke-virtual {p0}, Lpb/c;->s0()I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    invoke-virtual {v0, v1}, Lpb/c;->N0(I)V

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 181
    .line 182
    invoke-virtual {p0}, Lpb/c;->k0()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-virtual {v0, v1}, Lpb/c;->c0(I)V

    .line 187
    .line 188
    .line 189
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 190
    .line 191
    invoke-virtual {p0}, Lpb/c;->v0()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-virtual {v0, v1}, Lpb/c;->P0(I)V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 199
    .line 200
    invoke-virtual {p0}, Lpb/c;->y0()I

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    invoke-virtual {v0, v1}, Lpb/c;->G(I)V

    .line 205
    .line 206
    .line 207
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 208
    .line 209
    invoke-virtual {p0}, Lpb/c;->b()J

    .line 210
    .line 211
    .line 212
    move-result-wide v1

    .line 213
    invoke-virtual {v0, v1, v2}, Lpb/c;->c(J)V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 217
    .line 218
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-virtual {v0, v1}, Lpb/c;->R0(Z)V

    .line 223
    .line 224
    .line 225
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 226
    .line 227
    instance-of v1, v0, Lpb/a;

    .line 228
    .line 229
    if-eqz v1, :cond_6

    .line 230
    .line 231
    check-cast v0, Lpb/a;

    .line 232
    .line 233
    invoke-virtual {v0, p1, v4}, Lpb/a;->b1([BI)I

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    add-int/2addr v4, p1

    .line 238
    move v0, v4

    .line 239
    goto :goto_0

    .line 240
    :cond_6
    add-int/lit8 v1, v4, 0x1

    .line 241
    .line 242
    iget v2, v0, Lpb/c;->k:I

    .line 243
    .line 244
    and-int/lit16 v5, v2, 0xff

    .line 245
    .line 246
    int-to-byte v5, v5

    .line 247
    aput-byte v5, p1, v4

    .line 248
    .line 249
    if-eqz v2, :cond_7

    .line 250
    .line 251
    if-le v2, v3, :cond_7

    .line 252
    .line 253
    invoke-virtual {v0, p1, v1}, Lpb/c;->F0([BI)I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    add-int/2addr v1, v0

    .line 258
    :cond_7
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 259
    .line 260
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    iput v2, v0, Lpb/c;->l:I

    .line 265
    .line 266
    add-int/2addr v1, v3

    .line 267
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 268
    .line 269
    iget v2, v0, Lpb/c;->l:I

    .line 270
    .line 271
    if-eqz v2, :cond_8

    .line 272
    .line 273
    invoke-virtual {v0, p1, v1}, Lpb/c;->D0([BI)I

    .line 274
    .line 275
    .line 276
    iget-object p1, p0, Lpb/a;->q3:Lpb/c;

    .line 277
    .line 278
    iget p1, p1, Lpb/c;->l:I

    .line 279
    .line 280
    add-int/2addr v1, p1

    .line 281
    :cond_8
    move v0, v1

    .line 282
    :goto_0
    iget-object p1, p0, Lpb/a;->q3:Lpb/c;

    .line 283
    .line 284
    invoke-virtual {p1}, Lpb/c;->w()V

    .line 285
    .line 286
    .line 287
    goto :goto_2

    .line 288
    :cond_9
    iput-byte v2, p0, Lpb/a;->V2:B

    .line 289
    .line 290
    new-instance p1, Ldb/x;

    .line 291
    .line 292
    const-string p2, "no andx command supplied with response"

    .line 293
    .line 294
    invoke-direct {p1, p2}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw p1

    .line 298
    :cond_a
    :goto_1
    iput-byte v2, p0, Lpb/a;->V2:B

    .line 299
    .line 300
    const/4 p1, 0x0

    .line 301
    iput-object p1, p0, Lpb/a;->q3:Lpb/c;

    .line 302
    .line 303
    :goto_2
    sub-int/2addr v0, p2

    .line 304
    return v0
.end method

.method public c1([BI)I
    .locals 6

    .line 1
    add-int/lit8 v0, p2, 0x3

    .line 2
    .line 3
    add-int/lit8 v1, p2, 0x5

    .line 4
    .line 5
    invoke-virtual {p0, p1, v1}, Lpb/c;->V0([BI)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v2, v1, 0x4

    .line 10
    .line 11
    add-int/lit8 v1, v1, 0x5

    .line 12
    .line 13
    add-int/2addr v1, p2

    .line 14
    div-int/lit8 v2, v2, 0x2

    .line 15
    .line 16
    iput v2, p0, Lpb/c;->k:I

    .line 17
    .line 18
    and-int/lit16 v2, v2, 0xff

    .line 19
    .line 20
    int-to-byte v2, v2

    .line 21
    aput-byte v2, p1, p2

    .line 22
    .line 23
    add-int/lit8 v2, v1, 0x2

    .line 24
    .line 25
    invoke-virtual {p0, p1, v2}, Lpb/c;->T0([BI)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iput v2, p0, Lpb/c;->l:I

    .line 30
    .line 31
    add-int/lit8 v3, v1, 0x1

    .line 32
    .line 33
    and-int/lit16 v4, v2, 0xff

    .line 34
    .line 35
    int-to-byte v4, v4

    .line 36
    aput-byte v4, p1, v1

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x2

    .line 39
    .line 40
    shr-int/lit8 v4, v2, 0x8

    .line 41
    .line 42
    and-int/lit16 v4, v4, 0xff

    .line 43
    .line 44
    int-to-byte v4, v4

    .line 45
    aput-byte v4, p1, v3

    .line 46
    .line 47
    add-int/2addr v1, v2

    .line 48
    iget-object v2, p0, Lpb/a;->q3:Lpb/c;

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-interface {v2}, Ldb/i;->G()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    iget v2, p0, Lpb/c;->e:I

    .line 64
    .line 65
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    iget-object v5, p0, Lpb/a;->q3:Lpb/c;

    .line 70
    .line 71
    invoke-virtual {v5}, Lpb/c;->X()I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    int-to-byte v5, v5

    .line 76
    invoke-virtual {p0, v4, v5}, Lpb/a;->Z0(Ldb/i;B)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-lt v2, v4, :cond_0

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_0
    iget-object v2, p0, Lpb/a;->q3:Lpb/c;

    .line 84
    .line 85
    iget v4, p0, Lpb/c;->e:I

    .line 86
    .line 87
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    iput v4, v2, Lpb/c;->e:I

    .line 90
    .line 91
    add-int/lit8 v2, p2, 0x1

    .line 92
    .line 93
    iget-byte v4, p0, Lpb/a;->V2:B

    .line 94
    .line 95
    aput-byte v4, p1, v2

    .line 96
    .line 97
    add-int/lit8 v2, p2, 0x2

    .line 98
    .line 99
    aput-byte v3, p1, v2

    .line 100
    .line 101
    iget v2, p0, Lpb/c;->c:I

    .line 102
    .line 103
    sub-int v2, v1, v2

    .line 104
    .line 105
    iput v2, p0, Lpb/a;->h3:I

    .line 106
    .line 107
    int-to-long v2, v2

    .line 108
    invoke-static {v2, v3, p1, v0}, LFb/a;->f(J[BI)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 112
    .line 113
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    invoke-virtual {v0, v2}, Lpb/c;->R0(Z)V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 121
    .line 122
    instance-of v2, v0, Lpb/a;

    .line 123
    .line 124
    if-eqz v2, :cond_1

    .line 125
    .line 126
    iget v2, p0, Lpb/c;->i:I

    .line 127
    .line 128
    iput v2, v0, Lpb/c;->i:I

    .line 129
    .line 130
    check-cast v0, Lpb/a;

    .line 131
    .line 132
    invoke-virtual {v0, p1, v1}, Lpb/a;->c1([BI)I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    add-int/2addr v1, p1

    .line 137
    goto :goto_0

    .line 138
    :cond_1
    invoke-virtual {v0, p1, v1}, Lpb/c;->V0([BI)I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    iput v2, v0, Lpb/c;->k:I

    .line 143
    .line 144
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 145
    .line 146
    iget v2, v0, Lpb/c;->k:I

    .line 147
    .line 148
    add-int/lit8 v3, v2, 0x1

    .line 149
    .line 150
    add-int/2addr v3, v1

    .line 151
    div-int/lit8 v2, v2, 0x2

    .line 152
    .line 153
    iput v2, v0, Lpb/c;->k:I

    .line 154
    .line 155
    and-int/lit16 v2, v2, 0xff

    .line 156
    .line 157
    int-to-byte v2, v2

    .line 158
    aput-byte v2, p1, v1

    .line 159
    .line 160
    add-int/lit8 v1, v3, 0x2

    .line 161
    .line 162
    invoke-virtual {v0, p1, v1}, Lpb/c;->T0([BI)I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    iput v1, v0, Lpb/c;->l:I

    .line 167
    .line 168
    add-int/lit8 v0, v3, 0x1

    .line 169
    .line 170
    iget-object v1, p0, Lpb/a;->q3:Lpb/c;

    .line 171
    .line 172
    iget v1, v1, Lpb/c;->l:I

    .line 173
    .line 174
    and-int/lit16 v2, v1, 0xff

    .line 175
    .line 176
    int-to-byte v2, v2

    .line 177
    aput-byte v2, p1, v3

    .line 178
    .line 179
    add-int/lit8 v3, v3, 0x2

    .line 180
    .line 181
    shr-int/lit8 v2, v1, 0x8

    .line 182
    .line 183
    and-int/lit16 v2, v2, 0xff

    .line 184
    .line 185
    int-to-byte v2, v2

    .line 186
    aput-byte v2, p1, v0

    .line 187
    .line 188
    add-int/2addr v1, v3

    .line 189
    :goto_0
    sub-int/2addr v1, p2

    .line 190
    return v1

    .line 191
    :cond_2
    :goto_1
    const/4 v2, -0x1

    .line 192
    iput-byte v2, p0, Lpb/a;->V2:B

    .line 193
    .line 194
    const/4 v4, 0x0

    .line 195
    iput-object v4, p0, Lpb/a;->q3:Lpb/c;

    .line 196
    .line 197
    add-int/lit8 v4, p2, 0x1

    .line 198
    .line 199
    aput-byte v2, p1, v4

    .line 200
    .line 201
    add-int/lit8 v2, p2, 0x2

    .line 202
    .line 203
    aput-byte v3, p1, v2

    .line 204
    .line 205
    const/16 v2, -0x22

    .line 206
    .line 207
    aput-byte v2, p1, v0

    .line 208
    .line 209
    add-int/lit8 v0, p2, 0x4

    .line 210
    .line 211
    aput-byte v2, p1, v0

    .line 212
    .line 213
    sub-int/2addr v1, p2

    .line 214
    return v1
.end method

.method public bridge synthetic e()LOb/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lpb/a;->a1()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic e()Llb/d;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lpb/a;->a1()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getNext()LOb/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lpb/a;->u0()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getNext()Llb/c;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lpb/a;->u0()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public i0([BI)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    iput p2, p0, Lpb/c;->c:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lpb/c;->E0([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-virtual {p0, p1, v0}, Lpb/a;->b1([BI)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/2addr v0, v1

    .line 13
    sub-int/2addr v0, p2

    .line 14
    iput v0, p0, Lpb/c;->d:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lpb/c;->z()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    const/4 v1, 0x4

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    new-array p2, v0, [B

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-static {p1, v1, p2, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lpb/c;->I([B)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0, p1, v1, v0}, Lpb/c;->y([BII)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    return v0

    .line 39
    :cond_1
    new-instance p1, Llb/h;

    .line 40
    .line 41
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v0, "Signature verification failed for "

    .line 47
    .line 48
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method public k([BI)I
    .locals 7

    .line 1
    iput p2, p0, Lpb/c;->c:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lpb/c;->U0([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-virtual {p0, p1, v0}, Lpb/a;->c1([BI)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/2addr v0, v1

    .line 13
    sub-int v4, v0, p2

    .line 14
    .line 15
    iput v4, p0, Lpb/c;->d:I

    .line 16
    .line 17
    iget-object v1, p0, Lpb/c;->u:Lpb/b;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget v3, p0, Lpb/c;->c:I

    .line 22
    .line 23
    invoke-virtual {p0}, Lpb/c;->w0()Lpb/c;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    move-object v2, p1

    .line 28
    move-object v5, p0

    .line 29
    invoke-virtual/range {v1 .. v6}, Lpb/b;->b([BIILlb/b;Llb/b;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget p1, p0, Lpb/c;->d:I

    .line 33
    .line 34
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Lpb/c;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ",andxCommand=0x"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-byte v2, p0, Lpb/a;->V2:B

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",andxOffset="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lpb/a;->h3:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public u0()Lpb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/a;->q3:Lpb/c;

    .line 2
    .line 3
    return-object v0
.end method
