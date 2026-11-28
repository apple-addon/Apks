.class public Lqb/x;
.super Lpb/a;
.source "SourceFile"


# instance fields
.field public R4:[B

.field public R8:Ljava/lang/String;

.field public Sa:Lqb/n;

.field public Ta:I

.field public ba:Ljava/lang/String;

.field public h5:[B

.field public h6:[B


# direct methods
.method public constructor <init>(Ldb/d;Lqb/n;Lpb/c;Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;,
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x73

    .line 6
    .line 7
    invoke-direct {p0, v0, v1, p3}, Lpb/a;-><init>(Ldb/i;BLpb/c;)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    iput-object p3, p0, Lqb/x;->h6:[B

    .line 12
    .line 13
    iput-object p2, p0, Lqb/x;->Sa:Lqb/n;

    .line 14
    .line 15
    invoke-virtual {p2}, Lqb/n;->Z0()I

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    iput p3, p0, Lqb/x;->Ta:I

    .line 20
    .line 21
    invoke-virtual {p2}, Lqb/n;->e1()Lqb/b;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget p3, p2, Lqb/b;->i:I

    .line 26
    .line 27
    const-string v0, "?"

    .line 28
    .line 29
    const-string v1, ""

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-ne p3, v3, :cond_c

    .line 34
    .line 35
    instance-of p3, p4, LLb/z;

    .line 36
    .line 37
    if-eqz p3, :cond_9

    .line 38
    .line 39
    check-cast p4, LLb/z;

    .line 40
    .line 41
    invoke-virtual {p4}, LLb/z;->c()Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    if-eqz p3, :cond_3

    .line 46
    .line 47
    new-array p1, v2, [B

    .line 48
    .line 49
    iput-object p1, p0, Lqb/x;->R4:[B

    .line 50
    .line 51
    new-array p1, v2, [B

    .line 52
    .line 53
    iput-object p1, p0, Lqb/x;->h5:[B

    .line 54
    .line 55
    iget p1, p0, Lqb/x;->Ta:I

    .line 56
    .line 57
    const p2, 0x7fffffff

    .line 58
    .line 59
    .line 60
    and-int/2addr p1, p2

    .line 61
    iput p1, p0, Lqb/x;->Ta:I

    .line 62
    .line 63
    invoke-virtual {p4}, LLb/z;->d()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_2

    .line 68
    .line 69
    invoke-virtual {p4}, LLb/z;->o()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_0

    .line 80
    .line 81
    iget-object p1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 88
    .line 89
    :cond_0
    invoke-virtual {p4}, LLb/z;->b()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_1

    .line 94
    .line 95
    invoke-virtual {p4}, LLb/z;->b()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :cond_1
    iput-object v0, p0, Lqb/x;->ba:Ljava/lang/String;

    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_2
    iput-object v1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 108
    .line 109
    iput-object v1, p0, Lqb/x;->ba:Ljava/lang/String;

    .line 110
    .line 111
    goto/16 :goto_1

    .line 112
    .line 113
    :cond_3
    invoke-virtual {p4}, LLb/z;->o()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    iput-object p3, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 120
    .line 121
    .line 122
    move-result p3

    .line 123
    if-eqz p3, :cond_4

    .line 124
    .line 125
    iget-object p3, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {p3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    iput-object p3, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 132
    .line 133
    :cond_4
    invoke-virtual {p4}, LLb/z;->b()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p3

    .line 137
    if-eqz p3, :cond_5

    .line 138
    .line 139
    invoke-virtual {p4}, LLb/z;->b()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    invoke-virtual {p3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    :cond_5
    iput-object v0, p0, Lqb/x;->ba:Ljava/lang/String;

    .line 148
    .line 149
    iget-boolean p3, p2, Lqb/b;->j:Z

    .line 150
    .line 151
    if-eqz p3, :cond_7

    .line 152
    .line 153
    iget-object p3, p2, Lqb/b;->r:[B

    .line 154
    .line 155
    invoke-virtual {p4, p1, p3}, LLb/z;->g(Ldb/d;[B)[B

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    iput-object p3, p0, Lqb/x;->R4:[B

    .line 160
    .line 161
    iget-object p2, p2, Lqb/b;->r:[B

    .line 162
    .line 163
    invoke-virtual {p4, p1, p2}, LLb/z;->l(Ldb/d;[B)[B

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iput-object p1, p0, Lqb/x;->h5:[B

    .line 168
    .line 169
    iget-object p2, p0, Lqb/x;->R4:[B

    .line 170
    .line 171
    array-length p2, p2

    .line 172
    if-nez p2, :cond_10

    .line 173
    .line 174
    array-length p1, p1

    .line 175
    if-eqz p1, :cond_6

    .line 176
    .line 177
    goto/16 :goto_1

    .line 178
    .line 179
    :cond_6
    new-instance p1, Ljava/lang/RuntimeException;

    .line 180
    .line 181
    const-string p2, "Null setup prohibited."

    .line 182
    .line 183
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :cond_7
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-interface {p1}, Ldb/i;->i()Z

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    if-nez p1, :cond_8

    .line 196
    .line 197
    invoke-virtual {p4}, LLb/z;->i()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    add-int/2addr p2, v3

    .line 206
    mul-int/lit8 p2, p2, 0x2

    .line 207
    .line 208
    new-array p2, p2, [B

    .line 209
    .line 210
    iput-object p2, p0, Lqb/x;->R4:[B

    .line 211
    .line 212
    new-array p3, v2, [B

    .line 213
    .line 214
    iput-object p3, p0, Lqb/x;->h5:[B

    .line 215
    .line 216
    invoke-virtual {p0, p1, p2, v2}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 217
    .line 218
    .line 219
    goto/16 :goto_1

    .line 220
    .line 221
    :cond_8
    new-instance p1, Ljava/lang/RuntimeException;

    .line 222
    .line 223
    const-string p2, "Plain text passwords are disabled"

    .line 224
    .line 225
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw p1

    .line 229
    :cond_9
    instance-of p1, p4, [B

    .line 230
    .line 231
    if-eqz p1, :cond_a

    .line 232
    .line 233
    check-cast p4, [B

    .line 234
    .line 235
    iput-object p4, p0, Lqb/x;->h6:[B

    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_a
    new-instance p1, LLb/O;

    .line 239
    .line 240
    new-instance p2, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    const-string p3, "Unsupported credential type "

    .line 246
    .line 247
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    if-eqz p4, :cond_b

    .line 251
    .line 252
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    move-result-object p3

    .line 256
    goto :goto_0

    .line 257
    :cond_b
    const-string p3, "NULL"

    .line 258
    .line 259
    :goto_0
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw p1

    .line 270
    :cond_c
    if-nez p3, :cond_12

    .line 271
    .line 272
    instance-of p1, p4, LLb/z;

    .line 273
    .line 274
    if-eqz p1, :cond_11

    .line 275
    .line 276
    check-cast p4, LLb/z;

    .line 277
    .line 278
    new-array p1, v2, [B

    .line 279
    .line 280
    iput-object p1, p0, Lqb/x;->R4:[B

    .line 281
    .line 282
    new-array p1, v2, [B

    .line 283
    .line 284
    iput-object p1, p0, Lqb/x;->h5:[B

    .line 285
    .line 286
    invoke-virtual {p4}, LLb/z;->c()Z

    .line 287
    .line 288
    .line 289
    move-result p1

    .line 290
    if-nez p1, :cond_f

    .line 291
    .line 292
    invoke-virtual {p4}, LLb/z;->o()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    iput-object p1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 299
    .line 300
    .line 301
    move-result p1

    .line 302
    if-eqz p1, :cond_d

    .line 303
    .line 304
    iget-object p1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 305
    .line 306
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    iput-object p1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 311
    .line 312
    :cond_d
    invoke-virtual {p4}, LLb/z;->b()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    if-eqz p1, :cond_e

    .line 317
    .line 318
    invoke-virtual {p4}, LLb/z;->b()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    :cond_e
    iput-object v0, p0, Lqb/x;->ba:Ljava/lang/String;

    .line 327
    .line 328
    goto :goto_1

    .line 329
    :cond_f
    iput-object v1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 330
    .line 331
    iput-object v1, p0, Lqb/x;->ba:Ljava/lang/String;

    .line 332
    .line 333
    :cond_10
    :goto_1
    return-void

    .line 334
    :cond_11
    new-instance p1, LLb/O;

    .line 335
    .line 336
    const-string p2, "Unsupported credential type"

    .line 337
    .line 338
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    throw p1

    .line 342
    :cond_12
    new-instance p1, LLb/O;

    .line 343
    .line 344
    const-string p2, "Unsupported"

    .line 345
    .line 346
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw p1
.end method


# virtual methods
.method public D0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public T0([BI)I
    .locals 4

    .line 1
    iget-object v0, p0, Lqb/x;->h6:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    array-length v2, v0

    .line 7
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lqb/x;->h6:[B

    .line 11
    .line 12
    array-length v0, v0

    .line 13
    add-int/2addr v0, p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lqb/x;->R4:[B

    .line 16
    .line 17
    array-length v2, v0

    .line 18
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lqb/x;->R4:[B

    .line 22
    .line 23
    array-length v0, v0

    .line 24
    add-int/2addr v0, p2

    .line 25
    iget-object v2, p0, Lqb/x;->h5:[B

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    invoke-static {v2, v1, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lqb/x;->h5:[B

    .line 32
    .line 33
    array-length v1, v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    iget-object v1, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, v1, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    add-int/2addr v0, v1

    .line 42
    iget-object v1, p0, Lqb/x;->ba:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p0, v1, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v0, v1

    .line 49
    :goto_0
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {v1}, Ldb/i;->J()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p0, v1, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v1}, Ldb/i;->z0()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p0, v1, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    add-int/2addr v0, p1

    .line 75
    sub-int/2addr v0, p2

    .line 76
    return v0
.end method

.method public V0([BI)I
    .locals 4

    .line 1
    iget-object v0, p0, Lqb/x;->Sa:Lqb/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lqb/n;->c1()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 9
    .line 10
    .line 11
    add-int/lit8 v0, p2, 0x2

    .line 12
    .line 13
    iget-object v1, p0, Lqb/x;->Sa:Lqb/n;

    .line 14
    .line 15
    invoke-virtual {v1}, Lqb/n;->b1()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x4

    .line 24
    .line 25
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ldb/i;->y0()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    int-to-long v1, v1

    .line 34
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v0, p2, 0x6

    .line 38
    .line 39
    iget-object v1, p0, Lqb/x;->Sa:Lqb/n;

    .line 40
    .line 41
    invoke-virtual {v1}, Lqb/n;->d1()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    int-to-long v1, v1

    .line 46
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v0, p2, 0xa

    .line 50
    .line 51
    iget-object v1, p0, Lqb/x;->h6:[B

    .line 52
    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    array-length v1, v1

    .line 56
    int-to-long v1, v1

    .line 57
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v0, p2, 0xc

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object v1, p0, Lqb/x;->R4:[B

    .line 64
    .line 65
    array-length v1, v1

    .line 66
    int-to-long v1, v1

    .line 67
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v0, p2, 0xc

    .line 71
    .line 72
    iget-object v1, p0, Lqb/x;->h5:[B

    .line 73
    .line 74
    array-length v1, v1

    .line 75
    int-to-long v1, v1

    .line 76
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 77
    .line 78
    .line 79
    add-int/lit8 v0, p2, 0xe

    .line 80
    .line 81
    :goto_0
    add-int/lit8 v1, v0, 0x1

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    aput-byte v2, p1, v0

    .line 85
    .line 86
    add-int/lit8 v3, v0, 0x2

    .line 87
    .line 88
    aput-byte v2, p1, v1

    .line 89
    .line 90
    add-int/lit8 v1, v0, 0x3

    .line 91
    .line 92
    aput-byte v2, p1, v3

    .line 93
    .line 94
    add-int/lit8 v3, v0, 0x4

    .line 95
    .line 96
    aput-byte v2, p1, v1

    .line 97
    .line 98
    iget v1, p0, Lqb/x;->Ta:I

    .line 99
    .line 100
    int-to-long v1, v1

    .line 101
    invoke-static {v1, v2, p1, v3}, LFb/a;->g(J[BI)V

    .line 102
    .line 103
    .line 104
    add-int/lit8 v0, v0, 0x8

    .line 105
    .line 106
    sub-int/2addr v0, p2

    .line 107
    return v0
.end method

.method public Z0(Ldb/i;B)I
    .locals 1

    .line 1
    const/16 v0, 0x75

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const-string p2, "SessionSetupAndX.TreeConnectAndX"

    .line 6
    .line 7
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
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
    const-string v2, "SmbComSessionSetupAndX["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lpb/a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",snd_buf_size="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lqb/x;->Sa:Lqb/n;

    .line 26
    .line 27
    invoke-virtual {v2}, Lqb/n;->c1()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ",maxMpxCount="

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, Lqb/x;->Sa:Lqb/n;

    .line 40
    .line 41
    invoke-virtual {v2}, Lqb/n;->b1()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v2, ",VC_NUMBER="

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-interface {v2}, Ldb/i;->y0()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, ",sessionKey="

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lqb/x;->Sa:Lqb/n;

    .line 70
    .line 71
    invoke-virtual {v2}, Lqb/n;->d1()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, ",lmHash.length="

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, Lqb/x;->R4:[B

    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    if-nez v2, :cond_0

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    goto :goto_0

    .line 90
    :cond_0
    array-length v2, v2

    .line 91
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v2, ",ntHash.length="

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget-object v2, p0, Lqb/x;->h5:[B

    .line 100
    .line 101
    if-nez v2, :cond_1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    array-length v3, v2

    .line 105
    :goto_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v2, ",capabilities="

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget v2, p0, Lqb/x;->Ta:I

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v2, ",accountName="

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    iget-object v2, p0, Lqb/x;->R8:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, ",primaryDomain="

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    iget-object v2, p0, Lqb/x;->ba:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v2, ",NATIVE_OS="

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-interface {v2}, Ldb/i;->J()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const-string v2, ",NATIVE_LANMAN="

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-interface {v2}, Ldb/i;->z0()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v2, "]"

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    return-object v0
.end method
