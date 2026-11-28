.class public final Lcom/apple/android/music/storeapi/bplist/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:[B

.field public static final b:[B


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    sput-object v1, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 6
    .line 7
    const/16 v1, 0x40

    .line 8
    .line 9
    new-array v1, v1, [B

    .line 10
    .line 11
    sput-object v1, Lcom/apple/android/music/storeapi/bplist/e;->b:[B

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    move v2, v1

    .line 15
    :goto_0
    if-ge v2, v0, :cond_0

    .line 16
    .line 17
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 18
    .line 19
    const/4 v4, -0x1

    .line 20
    aput-byte v4, v3, v2

    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v0, 0x5a

    .line 26
    .line 27
    :goto_1
    const/16 v2, 0x41

    .line 28
    .line 29
    if-lt v0, v2, :cond_1

    .line 30
    .line 31
    sget-object v2, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 32
    .line 33
    add-int/lit8 v3, v0, -0x41

    .line 34
    .line 35
    int-to-byte v3, v3

    .line 36
    aput-byte v3, v2, v0

    .line 37
    .line 38
    add-int/lit8 v0, v0, -0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v0, 0x7a

    .line 42
    .line 43
    :goto_2
    const/16 v2, 0x61

    .line 44
    .line 45
    if-lt v0, v2, :cond_2

    .line 46
    .line 47
    sget-object v2, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 48
    .line 49
    add-int/lit8 v3, v0, -0x47

    .line 50
    .line 51
    int-to-byte v3, v3

    .line 52
    aput-byte v3, v2, v0

    .line 53
    .line 54
    add-int/lit8 v0, v0, -0x1

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v0, 0x39

    .line 58
    .line 59
    :goto_3
    const/16 v2, 0x30

    .line 60
    .line 61
    if-lt v0, v2, :cond_3

    .line 62
    .line 63
    sget-object v2, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 64
    .line 65
    add-int/lit8 v3, v0, 0x4

    .line 66
    .line 67
    int-to-byte v3, v3

    .line 68
    aput-byte v3, v2, v0

    .line 69
    .line 70
    add-int/lit8 v0, v0, -0x1

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 74
    .line 75
    const/16 v2, 0x2b

    .line 76
    .line 77
    const/16 v3, 0x3e

    .line 78
    .line 79
    aput-byte v3, v0, v2

    .line 80
    .line 81
    const/16 v4, 0x2f

    .line 82
    .line 83
    const/16 v5, 0x3f

    .line 84
    .line 85
    aput-byte v5, v0, v4

    .line 86
    .line 87
    move v0, v1

    .line 88
    :goto_4
    const/16 v6, 0x19

    .line 89
    .line 90
    if-gt v0, v6, :cond_4

    .line 91
    .line 92
    sget-object v6, Lcom/apple/android/music/storeapi/bplist/e;->b:[B

    .line 93
    .line 94
    add-int/lit8 v7, v0, 0x41

    .line 95
    .line 96
    int-to-byte v7, v7

    .line 97
    aput-byte v7, v6, v0

    .line 98
    .line 99
    add-int/lit8 v0, v0, 0x1

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_4
    const/16 v0, 0x1a

    .line 103
    .line 104
    move v6, v1

    .line 105
    :goto_5
    const/16 v7, 0x33

    .line 106
    .line 107
    if-gt v0, v7, :cond_5

    .line 108
    .line 109
    sget-object v7, Lcom/apple/android/music/storeapi/bplist/e;->b:[B

    .line 110
    .line 111
    add-int/lit8 v8, v6, 0x61

    .line 112
    .line 113
    int-to-byte v8, v8

    .line 114
    aput-byte v8, v7, v0

    .line 115
    .line 116
    add-int/lit8 v0, v0, 0x1

    .line 117
    .line 118
    add-int/lit8 v6, v6, 0x1

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_5
    const/16 v0, 0x34

    .line 122
    .line 123
    :goto_6
    const/16 v6, 0x3d

    .line 124
    .line 125
    if-gt v0, v6, :cond_6

    .line 126
    .line 127
    sget-object v6, Lcom/apple/android/music/storeapi/bplist/e;->b:[B

    .line 128
    .line 129
    add-int/lit8 v7, v1, 0x30

    .line 130
    .line 131
    int-to-byte v7, v7

    .line 132
    aput-byte v7, v6, v0

    .line 133
    .line 134
    add-int/lit8 v0, v0, 0x1

    .line 135
    .line 136
    add-int/lit8 v1, v1, 0x1

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_6
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/e;->b:[B

    .line 140
    .line 141
    aput-byte v2, v0, v3

    .line 142
    .line 143
    aput-byte v4, v0, v5

    .line 144
    .line 145
    return-void
.end method

.method public static a([B)[B
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_2

    .line 5
    .line 6
    :cond_0
    array-length v1, p0

    .line 7
    rem-int/lit8 v1, v1, 0x4

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_1
    array-length v1, p0

    .line 14
    div-int/lit8 v1, v1, 0x4

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    new-array p0, v2, [B

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_2
    mul-int/lit8 v3, v1, 0x3

    .line 23
    .line 24
    new-array v3, v3, [B

    .line 25
    .line 26
    move v4, v2

    .line 27
    move v5, v4

    .line 28
    move v6, v5

    .line 29
    :goto_0
    add-int/lit8 v7, v1, -0x1

    .line 30
    .line 31
    sget-object v8, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 32
    .line 33
    if-ge v4, v7, :cond_4

    .line 34
    .line 35
    add-int/lit8 v7, v5, 0x1

    .line 36
    .line 37
    aget-byte v9, p0, v5

    .line 38
    .line 39
    invoke-static {v9}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 40
    .line 41
    .line 42
    move-result v10

    .line 43
    if-eqz v10, :cond_c

    .line 44
    .line 45
    add-int/lit8 v10, v5, 0x2

    .line 46
    .line 47
    aget-byte v7, p0, v7

    .line 48
    .line 49
    invoke-static {v7}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 50
    .line 51
    .line 52
    move-result v11

    .line 53
    if-eqz v11, :cond_c

    .line 54
    .line 55
    add-int/lit8 v11, v5, 0x3

    .line 56
    .line 57
    aget-byte v10, p0, v10

    .line 58
    .line 59
    invoke-static {v10}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    if-eqz v12, :cond_c

    .line 64
    .line 65
    add-int/lit8 v5, v5, 0x4

    .line 66
    .line 67
    aget-byte v11, p0, v11

    .line 68
    .line 69
    invoke-static {v11}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 70
    .line 71
    .line 72
    move-result v12

    .line 73
    if-nez v12, :cond_3

    .line 74
    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :cond_3
    aget-byte v9, v8, v9

    .line 78
    .line 79
    aget-byte v7, v8, v7

    .line 80
    .line 81
    aget-byte v10, v8, v10

    .line 82
    .line 83
    aget-byte v8, v8, v11

    .line 84
    .line 85
    add-int/lit8 v11, v6, 0x1

    .line 86
    .line 87
    shl-int/lit8 v9, v9, 0x2

    .line 88
    .line 89
    shr-int/lit8 v12, v7, 0x4

    .line 90
    .line 91
    or-int/2addr v9, v12

    .line 92
    int-to-byte v9, v9

    .line 93
    aput-byte v9, v3, v6

    .line 94
    .line 95
    add-int/lit8 v9, v6, 0x2

    .line 96
    .line 97
    and-int/lit8 v7, v7, 0xf

    .line 98
    .line 99
    shl-int/lit8 v7, v7, 0x4

    .line 100
    .line 101
    shr-int/lit8 v12, v10, 0x2

    .line 102
    .line 103
    and-int/lit8 v12, v12, 0xf

    .line 104
    .line 105
    or-int/2addr v7, v12

    .line 106
    int-to-byte v7, v7

    .line 107
    aput-byte v7, v3, v11

    .line 108
    .line 109
    add-int/lit8 v6, v6, 0x3

    .line 110
    .line 111
    shl-int/lit8 v7, v10, 0x6

    .line 112
    .line 113
    or-int/2addr v7, v8

    .line 114
    int-to-byte v7, v7

    .line 115
    aput-byte v7, v3, v9

    .line 116
    .line 117
    add-int/lit8 v4, v4, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    add-int/lit8 v1, v5, 0x1

    .line 121
    .line 122
    aget-byte v7, p0, v5

    .line 123
    .line 124
    invoke-static {v7}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 125
    .line 126
    .line 127
    move-result v9

    .line 128
    if-eqz v9, :cond_c

    .line 129
    .line 130
    add-int/lit8 v9, v5, 0x2

    .line 131
    .line 132
    aget-byte v1, p0, v1

    .line 133
    .line 134
    invoke-static {v1}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    if-nez v10, :cond_5

    .line 139
    .line 140
    goto/16 :goto_2

    .line 141
    .line 142
    :cond_5
    aget-byte v7, v8, v7

    .line 143
    .line 144
    aget-byte v1, v8, v1

    .line 145
    .line 146
    add-int/lit8 v5, v5, 0x3

    .line 147
    .line 148
    aget-byte v9, p0, v9

    .line 149
    .line 150
    aget-byte p0, p0, v5

    .line 151
    .line 152
    invoke-static {v9}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    if-eqz v5, :cond_7

    .line 157
    .line 158
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/e;->c(B)Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-nez v5, :cond_6

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_6
    aget-byte v0, v8, v9

    .line 166
    .line 167
    aget-byte p0, v8, p0

    .line 168
    .line 169
    add-int/lit8 v2, v6, 0x1

    .line 170
    .line 171
    shl-int/lit8 v4, v7, 0x2

    .line 172
    .line 173
    shr-int/lit8 v5, v1, 0x4

    .line 174
    .line 175
    or-int/2addr v4, v5

    .line 176
    int-to-byte v4, v4

    .line 177
    aput-byte v4, v3, v6

    .line 178
    .line 179
    add-int/lit8 v6, v6, 0x2

    .line 180
    .line 181
    and-int/lit8 v1, v1, 0xf

    .line 182
    .line 183
    shl-int/lit8 v1, v1, 0x4

    .line 184
    .line 185
    shr-int/lit8 v4, v0, 0x2

    .line 186
    .line 187
    and-int/lit8 v4, v4, 0xf

    .line 188
    .line 189
    or-int/2addr v1, v4

    .line 190
    int-to-byte v1, v1

    .line 191
    aput-byte v1, v3, v2

    .line 192
    .line 193
    shl-int/lit8 v0, v0, 0x6

    .line 194
    .line 195
    or-int/2addr p0, v0

    .line 196
    int-to-byte p0, p0

    .line 197
    aput-byte p0, v3, v6

    .line 198
    .line 199
    return-object v3

    .line 200
    :cond_7
    :goto_1
    const/16 v5, 0x3d

    .line 201
    .line 202
    if-ne v9, v5, :cond_9

    .line 203
    .line 204
    if-ne p0, v5, :cond_9

    .line 205
    .line 206
    and-int/lit8 p0, v1, 0xf

    .line 207
    .line 208
    if-eqz p0, :cond_8

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_8
    mul-int/lit8 v4, v4, 0x3

    .line 212
    .line 213
    add-int/lit8 p0, v4, 0x1

    .line 214
    .line 215
    new-array p0, p0, [B

    .line 216
    .line 217
    invoke-static {v3, v2, p0, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 218
    .line 219
    .line 220
    shl-int/lit8 v0, v7, 0x2

    .line 221
    .line 222
    shr-int/lit8 v1, v1, 0x4

    .line 223
    .line 224
    or-int/2addr v0, v1

    .line 225
    int-to-byte v0, v0

    .line 226
    aput-byte v0, p0, v6

    .line 227
    .line 228
    return-object p0

    .line 229
    :cond_9
    if-ne v9, v5, :cond_a

    .line 230
    .line 231
    return-object v0

    .line 232
    :cond_a
    if-ne p0, v5, :cond_c

    .line 233
    .line 234
    aget-byte p0, v8, v9

    .line 235
    .line 236
    and-int/lit8 v5, p0, 0x3

    .line 237
    .line 238
    if-eqz v5, :cond_b

    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_b
    mul-int/lit8 v4, v4, 0x3

    .line 242
    .line 243
    add-int/lit8 v0, v4, 0x2

    .line 244
    .line 245
    new-array v0, v0, [B

    .line 246
    .line 247
    invoke-static {v3, v2, v0, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 248
    .line 249
    .line 250
    add-int/lit8 v2, v6, 0x1

    .line 251
    .line 252
    shl-int/lit8 v3, v7, 0x2

    .line 253
    .line 254
    shr-int/lit8 v4, v1, 0x4

    .line 255
    .line 256
    or-int/2addr v3, v4

    .line 257
    int-to-byte v3, v3

    .line 258
    aput-byte v3, v0, v6

    .line 259
    .line 260
    and-int/lit8 v1, v1, 0xf

    .line 261
    .line 262
    shl-int/lit8 v1, v1, 0x4

    .line 263
    .line 264
    shr-int/lit8 p0, p0, 0x2

    .line 265
    .line 266
    and-int/lit8 p0, p0, 0xf

    .line 267
    .line 268
    or-int/2addr p0, v1

    .line 269
    int-to-byte p0, p0

    .line 270
    aput-byte p0, v0, v2

    .line 271
    .line 272
    :cond_c
    :goto_2
    return-object v0
.end method

.method public static b([B)[B
    .locals 13

    .line 1
    array-length v0, p0

    .line 2
    if-ltz v0, :cond_a

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    if-gt v0, v1, :cond_a

    .line 6
    .line 7
    if-ltz v0, :cond_a

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    mul-int/2addr v0, v1

    .line 12
    rem-int/lit8 v2, v0, 0x18

    .line 13
    .line 14
    div-int/lit8 v0, v0, 0x18

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    add-int/lit8 v3, v0, 0x1

    .line 19
    .line 20
    mul-int/lit8 v3, v3, 0x4

    .line 21
    .line 22
    new-array v3, v3, [B

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    mul-int/lit8 v3, v0, 0x4

    .line 26
    .line 27
    new-array v3, v3, [B

    .line 28
    .line 29
    :goto_0
    const/4 v4, 0x0

    .line 30
    :goto_1
    sget-object v5, Lcom/apple/android/music/storeapi/bplist/e;->b:[B

    .line 31
    .line 32
    if-ge v4, v0, :cond_4

    .line 33
    .line 34
    mul-int/lit8 v6, v4, 0x3

    .line 35
    .line 36
    aget-byte v7, p0, v6

    .line 37
    .line 38
    add-int/lit8 v8, v6, 0x1

    .line 39
    .line 40
    aget-byte v8, p0, v8

    .line 41
    .line 42
    add-int/lit8 v6, v6, 0x2

    .line 43
    .line 44
    aget-byte v6, p0, v6

    .line 45
    .line 46
    and-int/lit8 v9, v8, 0xf

    .line 47
    .line 48
    int-to-byte v9, v9

    .line 49
    and-int/lit8 v10, v7, 0x3

    .line 50
    .line 51
    int-to-byte v10, v10

    .line 52
    mul-int/lit8 v11, v4, 0x4

    .line 53
    .line 54
    and-int/lit8 v12, v7, -0x80

    .line 55
    .line 56
    shr-int/lit8 v7, v7, 0x2

    .line 57
    .line 58
    if-nez v12, :cond_1

    .line 59
    .line 60
    :goto_2
    int-to-byte v7, v7

    .line 61
    goto :goto_3

    .line 62
    :cond_1
    xor-int/lit16 v7, v7, 0xc0

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :goto_3
    and-int/lit8 v12, v8, -0x80

    .line 66
    .line 67
    shr-int/lit8 v8, v8, 0x4

    .line 68
    .line 69
    if-nez v12, :cond_2

    .line 70
    .line 71
    :goto_4
    int-to-byte v8, v8

    .line 72
    goto :goto_5

    .line 73
    :cond_2
    xor-int/lit16 v8, v8, 0xf0

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :goto_5
    and-int/lit8 v12, v6, -0x80

    .line 77
    .line 78
    if-nez v12, :cond_3

    .line 79
    .line 80
    shr-int/lit8 v12, v6, 0x6

    .line 81
    .line 82
    :goto_6
    int-to-byte v12, v12

    .line 83
    goto :goto_7

    .line 84
    :cond_3
    shr-int/lit8 v12, v6, 0x6

    .line 85
    .line 86
    xor-int/lit16 v12, v12, 0xfc

    .line 87
    .line 88
    goto :goto_6

    .line 89
    :goto_7
    aget-byte v7, v5, v7

    .line 90
    .line 91
    aput-byte v7, v3, v11

    .line 92
    .line 93
    add-int/lit8 v7, v11, 0x1

    .line 94
    .line 95
    shl-int/lit8 v10, v10, 0x4

    .line 96
    .line 97
    or-int/2addr v8, v10

    .line 98
    aget-byte v8, v5, v8

    .line 99
    .line 100
    aput-byte v8, v3, v7

    .line 101
    .line 102
    add-int/lit8 v7, v11, 0x2

    .line 103
    .line 104
    shl-int/lit8 v8, v9, 0x2

    .line 105
    .line 106
    or-int/2addr v8, v12

    .line 107
    aget-byte v8, v5, v8

    .line 108
    .line 109
    aput-byte v8, v3, v7

    .line 110
    .line 111
    add-int/lit8 v11, v11, 0x3

    .line 112
    .line 113
    and-int/lit8 v6, v6, 0x3f

    .line 114
    .line 115
    aget-byte v5, v5, v6

    .line 116
    .line 117
    aput-byte v5, v3, v11

    .line 118
    .line 119
    add-int/lit8 v4, v4, 0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    mul-int/lit8 v0, v4, 0x3

    .line 123
    .line 124
    mul-int/lit8 v4, v4, 0x4

    .line 125
    .line 126
    const/16 v6, 0x3d

    .line 127
    .line 128
    if-ne v2, v1, :cond_6

    .line 129
    .line 130
    aget-byte p0, p0, v0

    .line 131
    .line 132
    and-int/lit8 v0, p0, 0x3

    .line 133
    .line 134
    int-to-byte v0, v0

    .line 135
    and-int/lit8 v1, p0, -0x80

    .line 136
    .line 137
    shr-int/lit8 p0, p0, 0x2

    .line 138
    .line 139
    if-nez v1, :cond_5

    .line 140
    .line 141
    :goto_8
    int-to-byte p0, p0

    .line 142
    goto :goto_9

    .line 143
    :cond_5
    xor-int/lit16 p0, p0, 0xc0

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :goto_9
    aget-byte p0, v5, p0

    .line 147
    .line 148
    aput-byte p0, v3, v4

    .line 149
    .line 150
    add-int/lit8 p0, v4, 0x1

    .line 151
    .line 152
    shl-int/lit8 v0, v0, 0x4

    .line 153
    .line 154
    aget-byte v0, v5, v0

    .line 155
    .line 156
    aput-byte v0, v3, p0

    .line 157
    .line 158
    add-int/lit8 p0, v4, 0x2

    .line 159
    .line 160
    aput-byte v6, v3, p0

    .line 161
    .line 162
    add-int/lit8 v4, v4, 0x3

    .line 163
    .line 164
    aput-byte v6, v3, v4

    .line 165
    .line 166
    return-object v3

    .line 167
    :cond_6
    const/16 v1, 0x10

    .line 168
    .line 169
    if-ne v2, v1, :cond_9

    .line 170
    .line 171
    aget-byte v1, p0, v0

    .line 172
    .line 173
    add-int/lit8 v0, v0, 0x1

    .line 174
    .line 175
    aget-byte p0, p0, v0

    .line 176
    .line 177
    and-int/lit8 v0, p0, 0xf

    .line 178
    .line 179
    int-to-byte v0, v0

    .line 180
    and-int/lit8 v2, v1, 0x3

    .line 181
    .line 182
    int-to-byte v2, v2

    .line 183
    and-int/lit8 v7, v1, -0x80

    .line 184
    .line 185
    shr-int/lit8 v1, v1, 0x2

    .line 186
    .line 187
    if-nez v7, :cond_7

    .line 188
    .line 189
    :goto_a
    int-to-byte v1, v1

    .line 190
    goto :goto_b

    .line 191
    :cond_7
    xor-int/lit16 v1, v1, 0xc0

    .line 192
    .line 193
    goto :goto_a

    .line 194
    :goto_b
    and-int/lit8 v7, p0, -0x80

    .line 195
    .line 196
    shr-int/lit8 p0, p0, 0x4

    .line 197
    .line 198
    if-nez v7, :cond_8

    .line 199
    .line 200
    :goto_c
    int-to-byte p0, p0

    .line 201
    goto :goto_d

    .line 202
    :cond_8
    xor-int/lit16 p0, p0, 0xf0

    .line 203
    .line 204
    goto :goto_c

    .line 205
    :goto_d
    aget-byte v1, v5, v1

    .line 206
    .line 207
    aput-byte v1, v3, v4

    .line 208
    .line 209
    add-int/lit8 v1, v4, 0x1

    .line 210
    .line 211
    shl-int/lit8 v2, v2, 0x4

    .line 212
    .line 213
    or-int/2addr p0, v2

    .line 214
    aget-byte p0, v5, p0

    .line 215
    .line 216
    aput-byte p0, v3, v1

    .line 217
    .line 218
    add-int/lit8 p0, v4, 0x2

    .line 219
    .line 220
    shl-int/lit8 v0, v0, 0x2

    .line 221
    .line 222
    aget-byte v0, v5, v0

    .line 223
    .line 224
    aput-byte v0, v3, p0

    .line 225
    .line 226
    add-int/lit8 v4, v4, 0x3

    .line 227
    .line 228
    aput-byte v6, v3, v4

    .line 229
    .line 230
    :cond_9
    return-object v3

    .line 231
    :cond_a
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 232
    .line 233
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 234
    .line 235
    .line 236
    throw p0
.end method

.method public static c(B)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/e;->a:[B

    .line 2
    .line 3
    aget-byte p0, v0, p0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method
