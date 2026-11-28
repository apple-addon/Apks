.class public Ll9/g;
.super Ll9/j;
.source "SourceFile"


# static fields
.field public static final u:[C

.field public static final v:[C


# instance fields
.field public t:[Ll9/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll9/g;->u:[C

    .line 8
    .line 9
    const/4 v0, 0x5

    .line 10
    new-array v0, v0, [C

    .line 11
    .line 12
    fill-array-data v0, :array_1

    .line 13
    .line 14
    .line 15
    sput-object v0, Ll9/g;->v:[C

    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :array_0
    .array-data 2
        0x2es
        0x48s
        0x45s
        0x41s
        0x44s
        0x45s
        0x52s
    .end array-data

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    nop

    .line 31
    :array_1
    .array-data 2
        0x2es
        0x54s
        0x45s
        0x58s
        0x54s
    .end array-data
.end method

.method public constructor <init>(Lj9/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ll9/j;-><init>(Lj9/k;)V

    .line 2
    invoke-virtual {p0}, Ll9/g;->m()V

    return-void
.end method

.method public constructor <init>(Ll9/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Ll9/j;-><init>(Ll9/j;)V

    .line 4
    invoke-virtual {p0}, Ll9/g;->m()V

    return-void
.end method

.method public static L([Lj9/m;ILjava/lang/Class;)Ll9/m;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    array-length v3, p0

    .line 8
    if-lt v2, v3, :cond_1

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_1
    aget-object v3, p0, v2

    .line 12
    .line 13
    if-eqz v3, :cond_5

    .line 14
    .line 15
    instance-of v4, v3, Ll9/g;

    .line 16
    .line 17
    if-eqz v4, :cond_5

    .line 18
    .line 19
    check-cast v3, Ll9/g;

    .line 20
    .line 21
    invoke-virtual {v3}, Ll9/j;->F()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eq v3, p1, :cond_2

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    aget-object v3, p0, v2

    .line 29
    .line 30
    check-cast v3, Ll9/g;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    :goto_1
    iget-object v5, v3, Ll9/g;->t:[Ll9/m;

    .line 34
    .line 35
    array-length v6, v5

    .line 36
    if-lt v4, v6, :cond_3

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_3
    aget-object v5, v5, v4

    .line 40
    .line 41
    invoke-virtual {p2, v5}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_4

    .line 46
    .line 47
    iget-object p0, v3, Ll9/g;->t:[Ll9/m;

    .line 48
    .line 49
    aget-object p0, p0, v4

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_5
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_0
.end method


# virtual methods
.method public J(I)Ll9/m;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/g;->t:[Ll9/m;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public K(Ljava/lang/Class;)Ll9/m;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Ll9/g;->t:[Ll9/m;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-lt v0, v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    aget-object v1, v1, v0

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Ll9/g;->t:[Ll9/m;

    .line 18
    .line 19
    aget-object p1, p1, v0

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    goto :goto_0
.end method

.method public M()I
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/g;->t:[Ll9/m;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public final N([C)Z
    .locals 6

    .line 1
    array-length v0, p1

    .line 2
    iget v1, p0, Lj9/m;->a:I

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    if-lt v3, v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v4, p0, Lj9/m;->d:[B

    .line 11
    .line 12
    add-int/lit8 v5, v1, 0x1

    .line 13
    .line 14
    aget-byte v1, v4, v1

    .line 15
    .line 16
    int-to-char v1, v1

    .line 17
    invoke-static {v1}, Ljava/lang/Character;->toUpperCase(C)C

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    add-int/lit8 v4, v3, 0x1

    .line 22
    .line 23
    aget-char v3, p1, v3

    .line 24
    .line 25
    if-eq v1, v3, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    move v3, v4

    .line 29
    move v1, v5

    .line 30
    goto :goto_0
.end method

.method public final m()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lj9/m;->d:[B

    .line 5
    .line 6
    iget v1, p0, Lj9/m;->a:I

    .line 7
    .line 8
    aget-byte v0, v0, v1

    .line 9
    .line 10
    const/16 v1, 0x28

    .line 11
    .line 12
    if-ne v0, v1, :cond_f

    .line 13
    .line 14
    new-instance v0, Ljava/util/Vector;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    :cond_0
    iget v2, p0, Lj9/m;->a:I

    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    iput v2, p0, Lj9/m;->a:I

    .line 25
    .line 26
    iget v3, p0, Lj9/m;->c:I

    .line 27
    .line 28
    if-ge v2, v3, :cond_e

    .line 29
    .line 30
    iget-object v3, p0, Lj9/m;->d:[B

    .line 31
    .line 32
    aget-byte v2, v3, v2

    .line 33
    .line 34
    const/16 v3, 0x42

    .line 35
    .line 36
    if-eq v2, v3, :cond_9

    .line 37
    .line 38
    const/16 v3, 0x49

    .line 39
    .line 40
    if-eq v2, v3, :cond_8

    .line 41
    .line 42
    const/16 v3, 0x52

    .line 43
    .line 44
    if-eq v2, v3, :cond_4

    .line 45
    .line 46
    const/16 v3, 0x55

    .line 47
    .line 48
    if-eq v2, v3, :cond_3

    .line 49
    .line 50
    const/16 v3, 0x45

    .line 51
    .line 52
    if-eq v2, v3, :cond_2

    .line 53
    .line 54
    const/16 v3, 0x46

    .line 55
    .line 56
    if-eq v2, v3, :cond_1

    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_1
    sget-object v2, Ll9/f;->b:[C

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Ll9/g;->N([C)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_c

    .line 67
    .line 68
    iget v1, p0, Lj9/m;->a:I

    .line 69
    .line 70
    array-length v2, v2

    .line 71
    add-int/2addr v1, v2

    .line 72
    iput v1, p0, Lj9/m;->a:I

    .line 73
    .line 74
    new-instance v1, Ll9/f;

    .line 75
    .line 76
    invoke-direct {v1, p0}, Ll9/f;-><init>(Ll9/j;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_2

    .line 80
    .line 81
    :cond_2
    sget-object v2, Ll9/e;->l:[C

    .line 82
    .line 83
    invoke-virtual {p0, v2}, Ll9/g;->N([C)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_c

    .line 88
    .line 89
    iget v1, p0, Lj9/m;->a:I

    .line 90
    .line 91
    array-length v2, v2

    .line 92
    add-int/2addr v1, v2

    .line 93
    iput v1, p0, Lj9/m;->a:I

    .line 94
    .line 95
    new-instance v1, Ll9/e;

    .line 96
    .line 97
    invoke-direct {v1, p0}, Ll9/e;-><init>(Ll9/g;)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_2

    .line 101
    .line 102
    :cond_3
    sget-object v2, Ll9/w;->c:[C

    .line 103
    .line 104
    invoke-virtual {p0, v2}, Ll9/g;->N([C)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_c

    .line 109
    .line 110
    iget v1, p0, Lj9/m;->a:I

    .line 111
    .line 112
    array-length v2, v2

    .line 113
    add-int/2addr v1, v2

    .line 114
    iput v1, p0, Lj9/m;->a:I

    .line 115
    .line 116
    new-instance v1, Ll9/w;

    .line 117
    .line 118
    invoke-direct {v1, p0}, Ll9/w;-><init>(Ll9/g;)V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_2

    .line 122
    .line 123
    :cond_4
    sget-object v2, Ll9/s;->c:[C

    .line 124
    .line 125
    invoke-virtual {p0, v2}, Ll9/g;->N([C)Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-eqz v3, :cond_5

    .line 130
    .line 131
    iget v1, p0, Lj9/m;->a:I

    .line 132
    .line 133
    array-length v2, v2

    .line 134
    add-int/2addr v1, v2

    .line 135
    iput v1, p0, Lj9/m;->a:I

    .line 136
    .line 137
    new-instance v1, Ll9/s;

    .line 138
    .line 139
    invoke-direct {v1, p0}, Ll9/s;-><init>(Ll9/g;)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_2

    .line 143
    .line 144
    :cond_5
    sget-object v2, Ll9/r;->c:[C

    .line 145
    .line 146
    invoke-virtual {p0, v2}, Ll9/g;->N([C)Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-eqz v3, :cond_c

    .line 151
    .line 152
    iget v1, p0, Lj9/m;->a:I

    .line 153
    .line 154
    array-length v2, v2

    .line 155
    add-int/2addr v1, v2

    .line 156
    iput v1, p0, Lj9/m;->a:I

    .line 157
    .line 158
    sget-object v1, Ll9/g;->u:[C

    .line 159
    .line 160
    invoke-virtual {p0, v1}, Ll9/g;->N([C)Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_6

    .line 165
    .line 166
    iget v2, p0, Lj9/m;->a:I

    .line 167
    .line 168
    array-length v1, v1

    .line 169
    add-int/2addr v2, v1

    .line 170
    iput v2, p0, Lj9/m;->a:I

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_6
    sget-object v1, Ll9/g;->v:[C

    .line 174
    .line 175
    invoke-virtual {p0, v1}, Ll9/g;->N([C)Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-eqz v2, :cond_7

    .line 180
    .line 181
    iget v2, p0, Lj9/m;->a:I

    .line 182
    .line 183
    array-length v1, v1

    .line 184
    add-int/2addr v2, v1

    .line 185
    iput v2, p0, Lj9/m;->a:I

    .line 186
    .line 187
    :cond_7
    :goto_0
    new-instance v1, Ll9/r;

    .line 188
    .line 189
    invoke-direct {v1, p0}, Ll9/r;-><init>(Ll9/g;)V

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_8
    sget-object v2, Ll9/l;->c:[C

    .line 194
    .line 195
    invoke-virtual {p0, v2}, Ll9/g;->N([C)Z

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-eqz v3, :cond_c

    .line 200
    .line 201
    iget v1, p0, Lj9/m;->a:I

    .line 202
    .line 203
    array-length v2, v2

    .line 204
    add-int/2addr v1, v2

    .line 205
    iput v1, p0, Lj9/m;->a:I

    .line 206
    .line 207
    new-instance v1, Ll9/l;

    .line 208
    .line 209
    invoke-direct {v1, p0}, Ll9/l;-><init>(Ll9/g;)V

    .line 210
    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_9
    sget-object v2, Ll9/c;->e:[C

    .line 214
    .line 215
    invoke-virtual {p0, v2}, Ll9/g;->N([C)Z

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-eqz v3, :cond_c

    .line 220
    .line 221
    iget-object v1, p0, Lj9/m;->d:[B

    .line 222
    .line 223
    iget v3, p0, Lj9/m;->a:I

    .line 224
    .line 225
    add-int/lit8 v4, v3, 0x4

    .line 226
    .line 227
    aget-byte v1, v1, v4

    .line 228
    .line 229
    const/16 v4, 0x5b

    .line 230
    .line 231
    if-ne v1, v4, :cond_a

    .line 232
    .line 233
    array-length v1, v2

    .line 234
    add-int/2addr v3, v1

    .line 235
    iput v3, p0, Lj9/m;->a:I

    .line 236
    .line 237
    new-instance v1, Ll9/c;

    .line 238
    .line 239
    invoke-direct {v1, p0}, Ll9/c;-><init>(Ll9/g;)V

    .line 240
    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_a
    sget-object v1, Ll9/d;->r:[C

    .line 244
    .line 245
    invoke-virtual {p0, v1}, Ll9/g;->N([C)Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-eqz v3, :cond_b

    .line 250
    .line 251
    iget v2, p0, Lj9/m;->a:I

    .line 252
    .line 253
    array-length v1, v1

    .line 254
    add-int/2addr v2, v1

    .line 255
    iput v2, p0, Lj9/m;->a:I

    .line 256
    .line 257
    goto :goto_1

    .line 258
    :cond_b
    iget v1, p0, Lj9/m;->a:I

    .line 259
    .line 260
    array-length v2, v2

    .line 261
    add-int/2addr v1, v2

    .line 262
    iput v1, p0, Lj9/m;->a:I

    .line 263
    .line 264
    :goto_1
    new-instance v1, Ll9/d;

    .line 265
    .line 266
    invoke-direct {v1, p0}, Ll9/d;-><init>(Ll9/g;)V

    .line 267
    .line 268
    .line 269
    :cond_c
    :goto_2
    if-eqz v1, :cond_d

    .line 270
    .line 271
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_d
    iget-object v2, p0, Lj9/m;->d:[B

    .line 275
    .line 276
    iget v3, p0, Lj9/m;->a:I

    .line 277
    .line 278
    aget-byte v2, v2, v3

    .line 279
    .line 280
    const/16 v4, 0x29

    .line 281
    .line 282
    if-ne v2, v4, :cond_0

    .line 283
    .line 284
    add-int/lit8 v3, v3, 0x1

    .line 285
    .line 286
    iput v3, p0, Lj9/m;->a:I

    .line 287
    .line 288
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    new-array v1, v1, [Ll9/m;

    .line 293
    .line 294
    iput-object v1, p0, Ll9/g;->t:[Ll9/m;

    .line 295
    .line 296
    invoke-virtual {v0, v1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    return-void

    .line 300
    :cond_e
    new-instance v0, Lj9/j;

    .line 301
    .line 302
    new-instance v1, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    const-string v2, "error in FETCH parsing, ran off end of buffer, size "

    .line 305
    .line 306
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    iget v2, p0, Lj9/m;->c:I

    .line 310
    .line 311
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-direct {v0, v1}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    throw v0

    .line 322
    :cond_f
    new-instance v0, Lj9/j;

    .line 323
    .line 324
    new-instance v1, Ljava/lang/StringBuilder;

    .line 325
    .line 326
    const-string v2, "error in FETCH parsing, missing \'(\' at index "

    .line 327
    .line 328
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    iget v2, p0, Lj9/m;->a:I

    .line 332
    .line 333
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-direct {v0, v1}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    throw v0
.end method
