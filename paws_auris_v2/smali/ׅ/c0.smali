.class public final Lׅ/c0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static volatile A:I

.field public static final B:Lkotlin/Lazy;

.field public static final А:Lkotlin/Lazy;

.field public static final В:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x25

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v0, Landroid/os/Build$VERSION;->SECURITY_PATCH:Ljava/lang/String;

    .line 8
    .line 9
    const-string v1, "2026-11-01"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-gez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 21
    :goto_1
    sput-boolean v0, Lׅ/c0;->В:Z

    .line 22
    .line 23
    new-instance v0, Lׅ/b0;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lׅ/c0;->B:Lkotlin/Lazy;

    .line 34
    .line 35
    new-instance v0, Lׅ/b0;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lׅ/c0;->А:Lkotlin/Lazy;

    .line 46
    .line 47
    return-void
.end method

.method public static A([BI)I
    .locals 2

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    shl-int/lit8 v0, v0, 0x18

    .line 6
    .line 7
    add-int/lit8 v1, p1, 0x1

    .line 8
    .line 9
    aget-byte v1, p0, v1

    .line 10
    .line 11
    and-int/lit16 v1, v1, 0xff

    .line 12
    .line 13
    shl-int/lit8 v1, v1, 0x10

    .line 14
    .line 15
    or-int/2addr v0, v1

    .line 16
    add-int/lit8 v1, p1, 0x2

    .line 17
    .line 18
    aget-byte v1, p0, v1

    .line 19
    .line 20
    and-int/lit16 v1, v1, 0xff

    .line 21
    .line 22
    shl-int/lit8 v1, v1, 0x8

    .line 23
    .line 24
    or-int/2addr v0, v1

    .line 25
    add-int/lit8 p1, p1, 0x3

    .line 26
    .line 27
    aget-byte p0, p0, p1

    .line 28
    .line 29
    and-int/lit16 p0, p0, 0xff

    .line 30
    .line 31
    or-int/2addr p0, v0

    .line 32
    return p0
.end method

.method public static B([BI)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-static {p0, v1, p1}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Landroid/graphics/ImageDecoder;->createSource(Ljava/nio/ByteBuffer;)Landroid/graphics/ImageDecoder$Source;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance p1, Lׅ/a0;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1}, Landroid/graphics/ImageDecoder;->decodeBitmap(Landroid/graphics/ImageDecoder$Source;Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    :try_start_1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getColorSpace()Landroid/graphics/ColorSpace;

    .line 21
    .line 22
    .line 23
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    :cond_0
    :try_start_2
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 28
    .line 29
    .line 30
    return v1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 33
    .line 34
    .line 35
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 36
    :catchall_1
    return v0
.end method

.method public static А([BI)I
    .locals 14

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x2

    .line 6
    if-lt p1, v3, :cond_9

    .line 7
    .line 8
    aget-byte v4, p0, v2

    .line 9
    .line 10
    if-ne v4, v1, :cond_9

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    aget-byte v5, p0, v4

    .line 14
    .line 15
    const/16 v6, -0x28

    .line 16
    .line 17
    if-ne v5, v6, :cond_9

    .line 18
    .line 19
    const/4 v5, 0x2

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    :goto_0
    add-int/lit8 v8, v5, 0x4

    .line 23
    .line 24
    if-gt v8, p1, :cond_e

    .line 25
    .line 26
    aget-byte v9, p0, v5

    .line 27
    .line 28
    if-eq v9, v1, :cond_0

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_0
    add-int/lit8 v9, v5, 0x1

    .line 33
    .line 34
    aget-byte v10, p0, v9

    .line 35
    .line 36
    const/16 v11, 0xff

    .line 37
    .line 38
    and-int/2addr v10, v11

    .line 39
    if-ne v10, v11, :cond_2

    .line 40
    .line 41
    :cond_1
    :goto_1
    move v5, v9

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/16 v9, 0xda

    .line 44
    .line 45
    if-ne v10, v9, :cond_4

    .line 46
    .line 47
    if-nez v6, :cond_3

    .line 48
    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_3
    if-eqz v7, :cond_e

    .line 52
    .line 53
    return v6

    .line 54
    :cond_4
    add-int/lit8 v9, v5, 0x2

    .line 55
    .line 56
    aget-byte v12, p0, v9

    .line 57
    .line 58
    and-int/2addr v12, v11

    .line 59
    shl-int/2addr v12, v0

    .line 60
    add-int/lit8 v13, v5, 0x3

    .line 61
    .line 62
    aget-byte v13, p0, v13

    .line 63
    .line 64
    and-int/2addr v11, v13

    .line 65
    or-int/2addr v11, v12

    .line 66
    add-int/2addr v9, v11

    .line 67
    if-lt v11, v3, :cond_e

    .line 68
    .line 69
    if-le v9, p1, :cond_5

    .line 70
    .line 71
    goto/16 :goto_5

    .line 72
    .line 73
    :cond_5
    const/16 v12, 0xc0

    .line 74
    .line 75
    if-gt v12, v10, :cond_8

    .line 76
    .line 77
    const/16 v12, 0xd0

    .line 78
    .line 79
    if-ge v10, v12, :cond_8

    .line 80
    .line 81
    const/16 v12, 0xc4

    .line 82
    .line 83
    if-eq v10, v12, :cond_8

    .line 84
    .line 85
    const/16 v12, 0xc8

    .line 86
    .line 87
    if-eq v10, v12, :cond_8

    .line 88
    .line 89
    const/16 v12, 0xcc

    .line 90
    .line 91
    if-eq v10, v12, :cond_8

    .line 92
    .line 93
    if-ge v11, v0, :cond_6

    .line 94
    .line 95
    goto/16 :goto_5

    .line 96
    .line 97
    :cond_6
    aget-byte v7, p0, v8

    .line 98
    .line 99
    if-ne v7, v0, :cond_7

    .line 100
    .line 101
    add-int/lit8 v5, v5, 0x9

    .line 102
    .line 103
    aget-byte v5, p0, v5

    .line 104
    .line 105
    const/4 v7, 0x3

    .line 106
    if-ne v5, v7, :cond_7

    .line 107
    .line 108
    const/4 v5, 0x1

    .line 109
    goto :goto_2

    .line 110
    :cond_7
    const/4 v5, 0x0

    .line 111
    :goto_2
    move v7, v5

    .line 112
    goto :goto_1

    .line 113
    :cond_8
    const/16 v12, 0xe2

    .line 114
    .line 115
    if-ne v10, v12, :cond_1

    .line 116
    .line 117
    const/16 v10, 0x10

    .line 118
    .line 119
    if-lt v11, v10, :cond_1

    .line 120
    .line 121
    invoke-static {p0, v8}, Lׅ/c0;->A([BI)I

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    const v10, 0x4943435f

    .line 126
    .line 127
    .line 128
    if-ne v8, v10, :cond_1

    .line 129
    .line 130
    add-int/lit8 v8, v5, 0x8

    .line 131
    .line 132
    invoke-static {p0, v8}, Lׅ/c0;->A([BI)I

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    const v10, 0x50524f46

    .line 137
    .line 138
    .line 139
    if-ne v8, v10, :cond_1

    .line 140
    .line 141
    add-int/lit8 v8, v5, 0xc

    .line 142
    .line 143
    invoke-static {p0, v8}, Lׅ/c0;->A([BI)I

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    const v10, 0x494c4500    # 836688.0f

    .line 148
    .line 149
    .line 150
    if-ne v8, v10, :cond_1

    .line 151
    .line 152
    add-int/lit8 v8, v6, 0x2

    .line 153
    .line 154
    sub-int v10, v9, v5

    .line 155
    .line 156
    invoke-static {p0, v5, p0, v8, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 157
    .line 158
    .line 159
    add-int/2addr v6, v10

    .line 160
    goto :goto_1

    .line 161
    :cond_9
    if-lt p1, v0, :cond_b

    .line 162
    .line 163
    invoke-static {p0, v2}, Lׅ/c0;->A([BI)I

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    const v4, -0x76afb1b9

    .line 168
    .line 169
    .line 170
    if-ne v3, v4, :cond_b

    .line 171
    .line 172
    const/4 v3, 0x4

    .line 173
    invoke-static {p0, v3}, Lׅ/c0;->A([BI)I

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    const v4, 0xd0a1a0a

    .line 178
    .line 179
    .line 180
    if-ne v3, v4, :cond_b

    .line 181
    .line 182
    :goto_3
    add-int/lit8 v3, v0, 0x8

    .line 183
    .line 184
    if-gt v3, p1, :cond_e

    .line 185
    .line 186
    invoke-static {p0, v0}, Lׅ/c0;->A([BI)I

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    add-int/lit8 v4, v0, 0x4

    .line 191
    .line 192
    invoke-static {p0, v4}, Lׅ/c0;->A([BI)I

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    const v5, 0x49444154    # 803861.25f

    .line 197
    .line 198
    .line 199
    if-eq v4, v5, :cond_d

    .line 200
    .line 201
    const v5, 0x69434350

    .line 202
    .line 203
    .line 204
    if-eq v4, v5, :cond_e

    .line 205
    .line 206
    if-ltz v3, :cond_e

    .line 207
    .line 208
    if-le v3, p1, :cond_a

    .line 209
    .line 210
    goto :goto_5

    .line 211
    :cond_a
    add-int/lit8 v3, v3, 0xc

    .line 212
    .line 213
    add-int/2addr v0, v3

    .line 214
    goto :goto_3

    .line 215
    :cond_b
    const/16 v3, 0x15

    .line 216
    .line 217
    if-lt p1, v3, :cond_e

    .line 218
    .line 219
    invoke-static {p0, v2}, Lׅ/c0;->A([BI)I

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    const v3, 0x52494646

    .line 224
    .line 225
    .line 226
    if-ne p1, v3, :cond_e

    .line 227
    .line 228
    invoke-static {p0, v0}, Lׅ/c0;->A([BI)I

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    const v0, 0x57454250

    .line 233
    .line 234
    .line 235
    if-ne p1, v0, :cond_e

    .line 236
    .line 237
    const/16 p1, 0xc

    .line 238
    .line 239
    invoke-static {p0, p1}, Lׅ/c0;->A([BI)I

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    const v0, 0x56503820

    .line 244
    .line 245
    .line 246
    if-eq p1, v0, :cond_d

    .line 247
    .line 248
    const v0, 0x5650384c

    .line 249
    .line 250
    .line 251
    if-eq p1, v0, :cond_d

    .line 252
    .line 253
    const v0, 0x56503858

    .line 254
    .line 255
    .line 256
    if-eq p1, v0, :cond_c

    .line 257
    .line 258
    goto :goto_5

    .line 259
    :cond_c
    const/16 p1, 0x14

    .line 260
    .line 261
    aget-byte p0, p0, p1

    .line 262
    .line 263
    and-int/lit8 p0, p0, 0x20

    .line 264
    .line 265
    if-eqz p0, :cond_d

    .line 266
    .line 267
    goto :goto_5

    .line 268
    :cond_d
    :goto_4
    return v2

    .line 269
    :cond_e
    :goto_5
    return v1
.end method

.method public static В(Landroid/graphics/ImageDecoder;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/graphics/ImageDecoder;->setAllocator(I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, v0, v0}, Landroid/graphics/ImageDecoder;->setTargetSize(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
