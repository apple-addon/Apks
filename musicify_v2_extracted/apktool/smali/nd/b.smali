.class public final Lnd/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lnd/i;

.field public static final b:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/ref/SoftReference<",
            "Lnd/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final c:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/ref/SoftReference<",
            "Ljd/b;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "true"

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lnd/i$a;->a:Lnd/i;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    sput-object v0, Lnd/b;->a:Lnd/i;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lnd/b;->b:Ljava/lang/ThreadLocal;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lnd/b;->c:Ljava/lang/ThreadLocal;

    .line 34
    .line 35
    return-void
.end method

.method public static a()Ljd/b;
    .locals 3

    .line 1
    sget-object v0, Lnd/b;->c:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/ref/SoftReference;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v1}, Ljava/lang/ref/SoftReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljd/b;

    .line 18
    .line 19
    :goto_0
    if-nez v1, :cond_1

    .line 20
    .line 21
    new-instance v1, Ljd/b;

    .line 22
    .line 23
    invoke-direct {v1}, Ljd/b;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v2, Ljava/lang/ref/SoftReference;

    .line 27
    .line 28
    invoke-direct {v2, v1}, Ljava/lang/ref/SoftReference;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-object v1
.end method

.method public static b(Ljava/lang/String;)[B
    .locals 13

    .line 1
    invoke-static {}, Lnd/b;->a()Ljd/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Ljd/b;->b:Lnd/c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    new-instance v1, Lnd/c;

    .line 11
    .line 12
    invoke-direct {v1, v2}, Lnd/c;-><init>(Lnd/a;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, v0, Ljd/b;->b:Lnd/c;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v1}, Lnd/c;->reset()V

    .line 22
    .line 23
    .line 24
    iget-object v4, v1, Lnd/c;->d:[B

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    move v6, v5

    .line 28
    move v7, v6

    .line 29
    :goto_0
    if-ge v6, v3, :cond_13

    .line 30
    .line 31
    sget-object v8, Ljd/a;->d:[I

    .line 32
    .line 33
    :goto_1
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    const/16 v10, 0x7f

    .line 38
    .line 39
    if-gt v9, v10, :cond_4

    .line 40
    .line 41
    aget v11, v8, v9

    .line 42
    .line 43
    if-eqz v11, :cond_1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    array-length v10, v4

    .line 47
    if-lt v7, v10, :cond_2

    .line 48
    .line 49
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 50
    .line 51
    .line 52
    iget-object v4, v1, Lnd/c;->d:[B

    .line 53
    .line 54
    move v7, v5

    .line 55
    :cond_2
    add-int/lit8 v10, v7, 0x1

    .line 56
    .line 57
    int-to-byte v9, v9

    .line 58
    aput-byte v9, v4, v7

    .line 59
    .line 60
    add-int/lit8 v6, v6, 0x1

    .line 61
    .line 62
    if-lt v6, v3, :cond_3

    .line 63
    .line 64
    move v7, v10

    .line 65
    goto/16 :goto_9

    .line 66
    .line 67
    :cond_3
    move v7, v10

    .line 68
    goto :goto_1

    .line 69
    :cond_4
    :goto_2
    array-length v9, v4

    .line 70
    if-lt v7, v9, :cond_5

    .line 71
    .line 72
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 73
    .line 74
    .line 75
    iget-object v4, v1, Lnd/c;->d:[B

    .line 76
    .line 77
    move v7, v5

    .line 78
    :cond_5
    add-int/lit8 v9, v6, 0x1

    .line 79
    .line 80
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    if-gt v11, v10, :cond_8

    .line 85
    .line 86
    aget v4, v8, v11

    .line 87
    .line 88
    iput v7, v1, Lnd/c;->e:I

    .line 89
    .line 90
    const/16 v6, 0x5c

    .line 91
    .line 92
    invoke-virtual {v1, v6}, Lnd/c;->b(I)V

    .line 93
    .line 94
    .line 95
    if-gez v4, :cond_7

    .line 96
    .line 97
    const/16 v4, 0x75

    .line 98
    .line 99
    invoke-virtual {v1, v4}, Lnd/c;->b(I)V

    .line 100
    .line 101
    .line 102
    sget-object v4, Ljd/b;->e:[B

    .line 103
    .line 104
    const/16 v6, 0xff

    .line 105
    .line 106
    if-le v11, v6, :cond_6

    .line 107
    .line 108
    shr-int/lit8 v6, v11, 0x8

    .line 109
    .line 110
    shr-int/lit8 v7, v11, 0xc

    .line 111
    .line 112
    aget-byte v7, v4, v7

    .line 113
    .line 114
    invoke-virtual {v1, v7}, Lnd/c;->b(I)V

    .line 115
    .line 116
    .line 117
    and-int/lit8 v6, v6, 0xf

    .line 118
    .line 119
    aget-byte v6, v4, v6

    .line 120
    .line 121
    invoke-virtual {v1, v6}, Lnd/c;->b(I)V

    .line 122
    .line 123
    .line 124
    and-int/lit16 v11, v11, 0xff

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_6
    const/16 v6, 0x30

    .line 128
    .line 129
    invoke-virtual {v1, v6}, Lnd/c;->b(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v6}, Lnd/c;->b(I)V

    .line 133
    .line 134
    .line 135
    :goto_3
    shr-int/lit8 v6, v11, 0x4

    .line 136
    .line 137
    aget-byte v6, v4, v6

    .line 138
    .line 139
    invoke-virtual {v1, v6}, Lnd/c;->b(I)V

    .line 140
    .line 141
    .line 142
    and-int/lit8 v6, v11, 0xf

    .line 143
    .line 144
    aget-byte v4, v4, v6

    .line 145
    .line 146
    invoke-virtual {v1, v4}, Lnd/c;->b(I)V

    .line 147
    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_7
    int-to-byte v4, v4

    .line 151
    invoke-virtual {v1, v4}, Lnd/c;->b(I)V

    .line 152
    .line 153
    .line 154
    :goto_4
    iget v7, v1, Lnd/c;->e:I

    .line 155
    .line 156
    iget-object v4, v1, Lnd/c;->d:[B

    .line 157
    .line 158
    :goto_5
    move v6, v9

    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_8
    const/16 v8, 0x7ff

    .line 162
    .line 163
    if-gt v11, v8, :cond_9

    .line 164
    .line 165
    add-int/lit8 v6, v7, 0x1

    .line 166
    .line 167
    shr-int/lit8 v8, v11, 0x6

    .line 168
    .line 169
    or-int/lit16 v8, v8, 0xc0

    .line 170
    .line 171
    int-to-byte v8, v8

    .line 172
    aput-byte v8, v4, v7

    .line 173
    .line 174
    and-int/lit8 v7, v11, 0x3f

    .line 175
    .line 176
    or-int/lit16 v7, v7, 0x80

    .line 177
    .line 178
    goto/16 :goto_8

    .line 179
    .line 180
    :cond_9
    const v8, 0xd800

    .line 181
    .line 182
    .line 183
    if-lt v11, v8, :cond_10

    .line 184
    .line 185
    const v8, 0xdfff

    .line 186
    .line 187
    .line 188
    if-le v11, v8, :cond_a

    .line 189
    .line 190
    goto :goto_7

    .line 191
    :cond_a
    const v8, 0xdbff

    .line 192
    .line 193
    .line 194
    if-gt v11, v8, :cond_f

    .line 195
    .line 196
    if-ge v9, v3, :cond_e

    .line 197
    .line 198
    add-int/lit8 v6, v6, 0x2

    .line 199
    .line 200
    invoke-virtual {p0, v9}, Ljava/lang/String;->charAt(I)C

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    invoke-static {v11, v8}, Ljd/b;->a(II)I

    .line 205
    .line 206
    .line 207
    move-result v8

    .line 208
    const v9, 0x10ffff

    .line 209
    .line 210
    .line 211
    if-gt v8, v9, :cond_d

    .line 212
    .line 213
    add-int/lit8 v9, v7, 0x1

    .line 214
    .line 215
    shr-int/lit8 v10, v8, 0x12

    .line 216
    .line 217
    or-int/lit16 v10, v10, 0xf0

    .line 218
    .line 219
    int-to-byte v10, v10

    .line 220
    aput-byte v10, v4, v7

    .line 221
    .line 222
    array-length v7, v4

    .line 223
    if-lt v9, v7, :cond_b

    .line 224
    .line 225
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 226
    .line 227
    .line 228
    iget-object v4, v1, Lnd/c;->d:[B

    .line 229
    .line 230
    move v9, v5

    .line 231
    :cond_b
    add-int/lit8 v7, v9, 0x1

    .line 232
    .line 233
    shr-int/lit8 v10, v8, 0xc

    .line 234
    .line 235
    and-int/lit8 v10, v10, 0x3f

    .line 236
    .line 237
    or-int/lit16 v10, v10, 0x80

    .line 238
    .line 239
    int-to-byte v10, v10

    .line 240
    aput-byte v10, v4, v9

    .line 241
    .line 242
    array-length v9, v4

    .line 243
    if-lt v7, v9, :cond_c

    .line 244
    .line 245
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 246
    .line 247
    .line 248
    iget-object v4, v1, Lnd/c;->d:[B

    .line 249
    .line 250
    move v7, v5

    .line 251
    :cond_c
    add-int/lit8 v9, v7, 0x1

    .line 252
    .line 253
    shr-int/lit8 v10, v8, 0x6

    .line 254
    .line 255
    and-int/lit8 v10, v10, 0x3f

    .line 256
    .line 257
    or-int/lit16 v10, v10, 0x80

    .line 258
    .line 259
    int-to-byte v10, v10

    .line 260
    aput-byte v10, v4, v7

    .line 261
    .line 262
    and-int/lit8 v7, v8, 0x3f

    .line 263
    .line 264
    or-int/lit16 v7, v7, 0x80

    .line 265
    .line 266
    move v12, v9

    .line 267
    move v9, v6

    .line 268
    :goto_6
    move v6, v12

    .line 269
    goto :goto_8

    .line 270
    :cond_d
    invoke-static {v8}, Ljd/b;->b(I)V

    .line 271
    .line 272
    .line 273
    throw v2

    .line 274
    :cond_e
    invoke-static {v11}, Ljd/b;->b(I)V

    .line 275
    .line 276
    .line 277
    throw v2

    .line 278
    :cond_f
    invoke-static {v11}, Ljd/b;->b(I)V

    .line 279
    .line 280
    .line 281
    throw v2

    .line 282
    :cond_10
    :goto_7
    add-int/lit8 v6, v7, 0x1

    .line 283
    .line 284
    shr-int/lit8 v8, v11, 0xc

    .line 285
    .line 286
    or-int/lit16 v8, v8, 0xe0

    .line 287
    .line 288
    int-to-byte v8, v8

    .line 289
    aput-byte v8, v4, v7

    .line 290
    .line 291
    array-length v7, v4

    .line 292
    if-lt v6, v7, :cond_11

    .line 293
    .line 294
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 295
    .line 296
    .line 297
    iget-object v4, v1, Lnd/c;->d:[B

    .line 298
    .line 299
    move v6, v5

    .line 300
    :cond_11
    add-int/lit8 v7, v6, 0x1

    .line 301
    .line 302
    shr-int/lit8 v8, v11, 0x6

    .line 303
    .line 304
    and-int/lit8 v8, v8, 0x3f

    .line 305
    .line 306
    or-int/lit16 v8, v8, 0x80

    .line 307
    .line 308
    int-to-byte v8, v8

    .line 309
    aput-byte v8, v4, v6

    .line 310
    .line 311
    and-int/lit8 v6, v11, 0x3f

    .line 312
    .line 313
    or-int/lit16 v6, v6, 0x80

    .line 314
    .line 315
    move v12, v7

    .line 316
    move v7, v6

    .line 317
    goto :goto_6

    .line 318
    :goto_8
    array-length v8, v4

    .line 319
    if-lt v6, v8, :cond_12

    .line 320
    .line 321
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 322
    .line 323
    .line 324
    iget-object v4, v1, Lnd/c;->d:[B

    .line 325
    .line 326
    move v6, v5

    .line 327
    :cond_12
    add-int/lit8 v8, v6, 0x1

    .line 328
    .line 329
    int-to-byte v7, v7

    .line 330
    aput-byte v7, v4, v6

    .line 331
    .line 332
    move v7, v8

    .line 333
    goto/16 :goto_5

    .line 334
    .line 335
    :cond_13
    :goto_9
    iget-object p0, v0, Ljd/b;->b:Lnd/c;

    .line 336
    .line 337
    iput v7, p0, Lnd/c;->e:I

    .line 338
    .line 339
    invoke-virtual {p0}, Lnd/c;->c()[B

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    return-object p0
.end method
