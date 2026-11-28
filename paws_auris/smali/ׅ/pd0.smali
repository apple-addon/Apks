.class public final Lׅ/pd0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field public static final x:Ljava/util/logging/Logger;


# instance fields
.field public final A:Lׅ/od0;

.field public final B:Lokio/BufferedSource;

.field public final X:Lׅ/vb0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lׅ/bd0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lׅ/pd0;->x:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lokio/BufferedSource;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 10
    .line 11
    new-instance v0, Lׅ/od0;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lׅ/od0;-><init>(Lokio/BufferedSource;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/pd0;->A:Lׅ/od0;

    .line 17
    .line 18
    new-instance p1, Lׅ/vb0;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Lׅ/vb0;-><init>(Lׅ/od0;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lׅ/pd0;->X:Lׅ/vb0;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final A(IIII)Ljava/util/List;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/pd0;->A:Lׅ/od0;

    .line 2
    .line 3
    iput p1, v0, Lׅ/od0;->y:I

    .line 4
    .line 5
    iput p1, v0, Lׅ/od0;->A:I

    .line 6
    .line 7
    iput p2, v0, Lׅ/od0;->K:I

    .line 8
    .line 9
    iput p3, v0, Lׅ/od0;->X:I

    .line 10
    .line 11
    iput p4, v0, Lׅ/od0;->x:I

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/pd0;->X:Lׅ/vb0;

    .line 14
    .line 15
    iget-object p2, p1, Lׅ/vb0;->А:Lokio/BufferedSource;

    .line 16
    .line 17
    iget-object p3, p1, Lׅ/vb0;->B:Ljava/util/ArrayList;

    .line 18
    .line 19
    :cond_0
    :goto_0
    invoke-interface {p2}, Lokio/BufferedSource;->exhausted()Z

    .line 20
    .line 21
    .line 22
    move-result p4

    .line 23
    if-nez p4, :cond_c

    .line 24
    .line 25
    invoke-interface {p2}, Lokio/BufferedSource;->readByte()B

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    sget-object v0, Lׅ/fc2;->В:[B

    .line 30
    .line 31
    and-int/lit16 v0, p4, 0xff

    .line 32
    .line 33
    const/16 v1, 0x80

    .line 34
    .line 35
    if-eq v0, v1, :cond_b

    .line 36
    .line 37
    and-int/lit16 v2, p4, 0x80

    .line 38
    .line 39
    if-ne v2, v1, :cond_3

    .line 40
    .line 41
    const/16 p4, 0x7f

    .line 42
    .line 43
    invoke-virtual {p1, v0, p4}, Lׅ/vb0;->х(II)I

    .line 44
    .line 45
    .line 46
    move-result p4

    .line 47
    add-int/lit8 v0, p4, -0x1

    .line 48
    .line 49
    if-ltz v0, :cond_1

    .line 50
    .line 51
    sget-object v1, Lׅ/wb0;->В:[Lׅ/jb0;

    .line 52
    .line 53
    array-length v2, v1

    .line 54
    add-int/lit8 v2, v2, -0x1

    .line 55
    .line 56
    if-gt v0, v2, :cond_1

    .line 57
    .line 58
    aget-object p4, v1, v0

    .line 59
    .line 60
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    sget-object v1, Lׅ/wb0;->В:[Lׅ/jb0;

    .line 65
    .line 66
    array-length v1, v1

    .line 67
    sub-int/2addr v0, v1

    .line 68
    iget v1, p1, Lׅ/vb0;->х:I

    .line 69
    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 71
    .line 72
    add-int/2addr v1, v0

    .line 73
    if-ltz v1, :cond_2

    .line 74
    .line 75
    iget-object v0, p1, Lׅ/vb0;->A:[Lׅ/jb0;

    .line 76
    .line 77
    array-length v2, v0

    .line 78
    if-ge v1, v2, :cond_2

    .line 79
    .line 80
    aget-object p4, v0, v1

    .line 81
    .line 82
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 90
    .line 91
    const-string p2, "Header index too large "

    .line 92
    .line 93
    invoke-static {p4, p2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_3
    const/16 v1, 0x40

    .line 102
    .line 103
    if-ne v0, v1, :cond_4

    .line 104
    .line 105
    sget-object p4, Lׅ/wb0;->В:[Lׅ/jb0;

    .line 106
    .line 107
    invoke-virtual {p1}, Lׅ/vb0;->A()Lokio/ByteString;

    .line 108
    .line 109
    .line 110
    move-result-object p4

    .line 111
    invoke-static {p4}, Lׅ/wb0;->В(Lokio/ByteString;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Lׅ/vb0;->A()Lokio/ByteString;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    new-instance v1, Lׅ/jb0;

    .line 119
    .line 120
    invoke-direct {v1, p4, v0}, Lׅ/jb0;-><init>(Lokio/ByteString;Lokio/ByteString;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v1}, Lׅ/vb0;->А(Lׅ/jb0;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_4
    and-int/lit8 v2, p4, 0x40

    .line 128
    .line 129
    if-ne v2, v1, :cond_5

    .line 130
    .line 131
    const/16 p4, 0x3f

    .line 132
    .line 133
    invoke-virtual {p1, v0, p4}, Lׅ/vb0;->х(II)I

    .line 134
    .line 135
    .line 136
    move-result p4

    .line 137
    add-int/lit8 p4, p4, -0x1

    .line 138
    .line 139
    invoke-virtual {p1, p4}, Lׅ/vb0;->B(I)Lokio/ByteString;

    .line 140
    .line 141
    .line 142
    move-result-object p4

    .line 143
    invoke-virtual {p1}, Lׅ/vb0;->A()Lokio/ByteString;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    new-instance v1, Lׅ/jb0;

    .line 148
    .line 149
    invoke-direct {v1, p4, v0}, Lׅ/jb0;-><init>(Lokio/ByteString;Lokio/ByteString;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v1}, Lׅ/vb0;->А(Lׅ/jb0;)V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_0

    .line 156
    .line 157
    :cond_5
    and-int/lit8 p4, p4, 0x20

    .line 158
    .line 159
    const/16 v1, 0x20

    .line 160
    .line 161
    if-ne p4, v1, :cond_8

    .line 162
    .line 163
    const/16 p4, 0x1f

    .line 164
    .line 165
    invoke-virtual {p1, v0, p4}, Lׅ/vb0;->х(II)I

    .line 166
    .line 167
    .line 168
    move-result p4

    .line 169
    iput p4, p1, Lׅ/vb0;->В:I

    .line 170
    .line 171
    if-ltz p4, :cond_7

    .line 172
    .line 173
    const/16 v0, 0x1000

    .line 174
    .line 175
    if-gt p4, v0, :cond_7

    .line 176
    .line 177
    iget v0, p1, Lׅ/vb0;->X:I

    .line 178
    .line 179
    if-ge p4, v0, :cond_0

    .line 180
    .line 181
    if-nez p4, :cond_6

    .line 182
    .line 183
    iget-object p4, p1, Lׅ/vb0;->A:[Lׅ/jb0;

    .line 184
    .line 185
    array-length v0, p4

    .line 186
    const/4 v1, 0x0

    .line 187
    invoke-static {v1, v0, p4}, Lkotlin/collections/ArraysKt;->K(II[Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    iget-object p4, p1, Lׅ/vb0;->A:[Lׅ/jb0;

    .line 191
    .line 192
    array-length p4, p4

    .line 193
    add-int/lit8 p4, p4, -0x1

    .line 194
    .line 195
    iput p4, p1, Lׅ/vb0;->х:I

    .line 196
    .line 197
    iput v1, p1, Lׅ/vb0;->Х:I

    .line 198
    .line 199
    iput v1, p1, Lׅ/vb0;->X:I

    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :cond_6
    sub-int/2addr v0, p4

    .line 204
    invoke-virtual {p1, v0}, Lׅ/vb0;->В(I)I

    .line 205
    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_7
    new-instance p2, Ljava/io/IOException;

    .line 210
    .line 211
    new-instance p3, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    const-string p4, "Invalid dynamic table size update "

    .line 214
    .line 215
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    iget p1, p1, Lׅ/vb0;->В:I

    .line 219
    .line 220
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    throw p2

    .line 231
    :cond_8
    const/16 p4, 0x10

    .line 232
    .line 233
    if-eq v0, p4, :cond_a

    .line 234
    .line 235
    if-nez v0, :cond_9

    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_9
    const/16 p4, 0xf

    .line 239
    .line 240
    invoke-virtual {p1, v0, p4}, Lׅ/vb0;->х(II)I

    .line 241
    .line 242
    .line 243
    move-result p4

    .line 244
    add-int/lit8 p4, p4, -0x1

    .line 245
    .line 246
    invoke-virtual {p1, p4}, Lׅ/vb0;->B(I)Lokio/ByteString;

    .line 247
    .line 248
    .line 249
    move-result-object p4

    .line 250
    invoke-virtual {p1}, Lׅ/vb0;->A()Lokio/ByteString;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    new-instance v1, Lׅ/jb0;

    .line 255
    .line 256
    invoke-direct {v1, p4, v0}, Lׅ/jb0;-><init>(Lokio/ByteString;Lokio/ByteString;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    goto/16 :goto_0

    .line 263
    .line 264
    :cond_a
    :goto_1
    sget-object p4, Lׅ/wb0;->В:[Lׅ/jb0;

    .line 265
    .line 266
    invoke-virtual {p1}, Lׅ/vb0;->A()Lokio/ByteString;

    .line 267
    .line 268
    .line 269
    move-result-object p4

    .line 270
    invoke-static {p4}, Lׅ/wb0;->В(Lokio/ByteString;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p1}, Lׅ/vb0;->A()Lokio/ByteString;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    new-instance v1, Lׅ/jb0;

    .line 278
    .line 279
    invoke-direct {v1, p4, v0}, Lׅ/jb0;-><init>(Lokio/ByteString;Lokio/ByteString;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    goto/16 :goto_0

    .line 286
    .line 287
    :cond_b
    new-instance p1, Ljava/io/IOException;

    .line 288
    .line 289
    const-string p2, "index == 0"

    .line 290
    .line 291
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    throw p1

    .line 295
    :cond_c
    invoke-static {p3}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-virtual {p3}, Ljava/util/ArrayList;->clear()V

    .line 300
    .line 301
    .line 302
    return-object p1
.end method

.method public final B(Lׅ/ld0;III)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v4, p4

    .line 8
    .line 9
    if-eqz v4, :cond_e

    .line 10
    .line 11
    and-int/lit8 v3, v2, 0x1

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    const/4 v7, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v7, 0x0

    .line 19
    :goto_0
    and-int/lit8 v3, v2, 0x20

    .line 20
    .line 21
    if-nez v3, :cond_d

    .line 22
    .line 23
    and-int/lit8 v3, v2, 0x8

    .line 24
    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    iget-object v3, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 28
    .line 29
    invoke-interface {v3}, Lokio/BufferedSource;->readByte()B

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    sget-object v8, Lׅ/fc2;->В:[B

    .line 34
    .line 35
    and-int/lit16 v3, v3, 0xff

    .line 36
    .line 37
    move v8, v3

    .line 38
    :goto_1
    move/from16 v3, p2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    const/4 v8, 0x0

    .line 42
    goto :goto_1

    .line 43
    :goto_2
    invoke-static {v3, v2, v8}, Lׅ/cm2;->d(III)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    iget-object v3, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 48
    .line 49
    const-string v9, "source"

    .line 50
    .line 51
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v9, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 55
    .line 56
    if-eqz v4, :cond_2

    .line 57
    .line 58
    and-int/lit8 v10, v4, 0x1

    .line 59
    .line 60
    if-nez v10, :cond_2

    .line 61
    .line 62
    new-instance v5, Lokio/Buffer;

    .line 63
    .line 64
    invoke-direct {v5}, Lokio/Buffer;-><init>()V

    .line 65
    .line 66
    .line 67
    int-to-long v10, v2

    .line 68
    invoke-interface {v3, v10, v11}, Lokio/BufferedSource;->require(J)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v3, v5, v10, v11}, Lokio/Source;->read(Lokio/Buffer;J)J

    .line 72
    .line 73
    .line 74
    iget-object v12, v9, Lׅ/md0;->P:Lׅ/d02;

    .line 75
    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    iget-object v3, v9, Lׅ/md0;->X:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const/16 v3, 0x5b

    .line 87
    .line 88
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v3, "] onData"

    .line 95
    .line 96
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    new-instance v16, Lׅ/fd0;

    .line 104
    .line 105
    move v6, v2

    .line 106
    move-object v3, v9

    .line 107
    move-object/from16 v2, v16

    .line 108
    .line 109
    invoke-direct/range {v2 .. v7}, Lׅ/fd0;-><init>(Lׅ/md0;ILokio/Buffer;IZ)V

    .line 110
    .line 111
    .line 112
    const/16 v17, 0x6

    .line 113
    .line 114
    const-wide/16 v14, 0x0

    .line 115
    .line 116
    invoke-static/range {v12 .. v17}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_9

    .line 120
    .line 121
    :cond_2
    invoke-virtual {v9, v4}, Lׅ/md0;->B(I)Lׅ/td0;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    if-nez v9, :cond_3

    .line 126
    .line 127
    iget-object v5, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 128
    .line 129
    sget-object v6, Lׅ/t10;->x:Lׅ/t10;

    .line 130
    .line 131
    invoke-virtual {v5, v4, v6}, Lׅ/md0;->x(ILׅ/t10;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 135
    .line 136
    int-to-long v4, v2

    .line 137
    invoke-virtual {v0, v4, v5}, Lׅ/md0;->Х(J)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v3, v4, v5}, Lokio/BufferedSource;->skip(J)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_9

    .line 144
    .line 145
    :cond_3
    sget-object v0, Lׅ/hc2;->В:Ljava/util/TimeZone;

    .line 146
    .line 147
    iget-object v0, v9, Lׅ/td0;->Р:Lׅ/rd0;

    .line 148
    .line 149
    int-to-long v10, v2

    .line 150
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    move-wide v12, v10

    .line 154
    :goto_3
    const-wide/16 v14, 0x0

    .line 155
    .line 156
    cmp-long v2, v12, v14

    .line 157
    .line 158
    if-lez v2, :cond_b

    .line 159
    .line 160
    iget-object v2, v0, Lׅ/rd0;->H:Lׅ/td0;

    .line 161
    .line 162
    monitor-enter v2

    .line 163
    :try_start_0
    iget-boolean v4, v0, Lׅ/rd0;->A:Z

    .line 164
    .line 165
    iget-object v5, v0, Lׅ/rd0;->x:Lokio/Buffer;

    .line 166
    .line 167
    invoke-virtual {v5}, Lokio/Buffer;->size()J

    .line 168
    .line 169
    .line 170
    move-result-wide v17

    .line 171
    add-long v17, v12, v17

    .line 172
    .line 173
    move-wide/from16 p1, v14

    .line 174
    .line 175
    iget-wide v14, v0, Lׅ/rd0;->B:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 176
    .line 177
    cmp-long v5, v17, v14

    .line 178
    .line 179
    if-lez v5, :cond_4

    .line 180
    .line 181
    const/4 v5, 0x1

    .line 182
    goto :goto_4

    .line 183
    :cond_4
    const/4 v5, 0x0

    .line 184
    :goto_4
    monitor-exit v2

    .line 185
    if-eqz v5, :cond_5

    .line 186
    .line 187
    invoke-interface {v3, v12, v13}, Lokio/BufferedSource;->skip(J)V

    .line 188
    .line 189
    .line 190
    iget-object v0, v0, Lׅ/rd0;->H:Lׅ/td0;

    .line 191
    .line 192
    sget-object v2, Lׅ/t10;->K:Lׅ/t10;

    .line 193
    .line 194
    invoke-virtual {v0, v2}, Lׅ/td0;->х(Lׅ/t10;)V

    .line 195
    .line 196
    .line 197
    goto :goto_8

    .line 198
    :cond_5
    if-eqz v4, :cond_6

    .line 199
    .line 200
    invoke-interface {v3, v12, v13}, Lokio/BufferedSource;->skip(J)V

    .line 201
    .line 202
    .line 203
    goto :goto_8

    .line 204
    :cond_6
    iget-object v2, v0, Lׅ/rd0;->X:Lokio/Buffer;

    .line 205
    .line 206
    invoke-interface {v3, v2, v12, v13}, Lokio/Source;->read(Lokio/Buffer;J)J

    .line 207
    .line 208
    .line 209
    move-result-wide v4

    .line 210
    const-wide/16 v14, -0x1

    .line 211
    .line 212
    cmp-long v2, v4, v14

    .line 213
    .line 214
    if-eqz v2, :cond_a

    .line 215
    .line 216
    sub-long/2addr v12, v4

    .line 217
    iget-object v2, v0, Lׅ/rd0;->H:Lׅ/td0;

    .line 218
    .line 219
    monitor-enter v2

    .line 220
    :try_start_1
    iget-boolean v4, v0, Lׅ/rd0;->K:Z

    .line 221
    .line 222
    if-eqz v4, :cond_7

    .line 223
    .line 224
    iget-object v4, v0, Lׅ/rd0;->X:Lokio/Buffer;

    .line 225
    .line 226
    invoke-virtual {v4}, Lokio/Buffer;->clear()V

    .line 227
    .line 228
    .line 229
    goto :goto_6

    .line 230
    :catchall_0
    move-exception v0

    .line 231
    goto :goto_7

    .line 232
    :cond_7
    iget-object v4, v0, Lׅ/rd0;->x:Lokio/Buffer;

    .line 233
    .line 234
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    .line 235
    .line 236
    .line 237
    move-result-wide v4

    .line 238
    cmp-long v14, v4, p1

    .line 239
    .line 240
    if-nez v14, :cond_8

    .line 241
    .line 242
    const/4 v4, 0x1

    .line 243
    goto :goto_5

    .line 244
    :cond_8
    const/4 v4, 0x0

    .line 245
    :goto_5
    iget-object v5, v0, Lׅ/rd0;->x:Lokio/Buffer;

    .line 246
    .line 247
    iget-object v14, v0, Lׅ/rd0;->X:Lokio/Buffer;

    .line 248
    .line 249
    invoke-virtual {v5, v14}, Lokio/Buffer;->writeAll(Lokio/Source;)J

    .line 250
    .line 251
    .line 252
    if-eqz v4, :cond_9

    .line 253
    .line 254
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 255
    .line 256
    .line 257
    :cond_9
    :goto_6
    monitor-exit v2

    .line 258
    goto :goto_3

    .line 259
    :goto_7
    monitor-exit v2

    .line 260
    throw v0

    .line 261
    :cond_a
    new-instance v0, Ljava/io/EOFException;

    .line 262
    .line 263
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 264
    .line 265
    .line 266
    throw v0

    .line 267
    :catchall_1
    move-exception v0

    .line 268
    monitor-exit v2

    .line 269
    throw v0

    .line 270
    :cond_b
    iget-object v2, v0, Lׅ/rd0;->H:Lׅ/td0;

    .line 271
    .line 272
    sget-object v3, Lׅ/hc2;->В:Ljava/util/TimeZone;

    .line 273
    .line 274
    iget-object v2, v2, Lׅ/td0;->A:Lׅ/md0;

    .line 275
    .line 276
    invoke-virtual {v2, v10, v11}, Lׅ/md0;->Х(J)V

    .line 277
    .line 278
    .line 279
    iget-object v2, v0, Lׅ/rd0;->H:Lׅ/td0;

    .line 280
    .line 281
    iget-object v2, v2, Lׅ/td0;->A:Lׅ/md0;

    .line 282
    .line 283
    iget-object v2, v2, Lׅ/md0;->С:Lׅ/u50;

    .line 284
    .line 285
    iget-object v0, v0, Lׅ/rd0;->x:Lokio/Buffer;

    .line 286
    .line 287
    invoke-virtual {v0}, Lokio/Buffer;->size()J

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 291
    .line 292
    .line 293
    :goto_8
    if-eqz v7, :cond_c

    .line 294
    .line 295
    sget-object v0, Lokhttp3/Headers;->EMPTY:Lokhttp3/Headers;

    .line 296
    .line 297
    invoke-virtual {v9, v0, v6}, Lׅ/td0;->y(Lokhttp3/Headers;Z)V

    .line 298
    .line 299
    .line 300
    :cond_c
    :goto_9
    iget-object v0, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 301
    .line 302
    int-to-long v2, v8

    .line 303
    invoke-interface {v0, v2, v3}, Lokio/BufferedSource;->skip(J)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :cond_d
    new-instance v0, Ljava/io/IOException;

    .line 308
    .line 309
    const-string v2, "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"

    .line 310
    .line 311
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    throw v0

    .line 315
    :cond_e
    new-instance v0, Ljava/io/IOException;

    .line 316
    .line 317
    const-string v2, "PROTOCOL_ERROR: TYPE_DATA streamId == 0"

    .line 318
    .line 319
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw v0
.end method

.method public final X(Lׅ/ld0;III)V
    .locals 9

    .line 1
    if-eqz p4, :cond_2

    .line 2
    .line 3
    and-int/lit8 v0, p3, 0x8

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 9
    .line 10
    invoke-interface {v0}, Lokio/BufferedSource;->readByte()B

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sget-object v2, Lׅ/fc2;->В:[B

    .line 15
    .line 16
    and-int/lit16 v0, v0, 0xff

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v2, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 21
    .line 22
    invoke-interface {v2}, Lokio/BufferedSource;->readInt()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const v3, 0x7fffffff

    .line 27
    .line 28
    .line 29
    and-int/2addr v2, v3

    .line 30
    add-int/lit8 p2, p2, -0x4

    .line 31
    .line 32
    invoke-static {p2, p3, v0}, Lׅ/cm2;->d(III)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-virtual {p0, p2, v0, p3, p4}, Lׅ/pd0;->A(IIII)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iget-object p1, p1, Lׅ/ld0;->A:Lׅ/md0;

    .line 41
    .line 42
    monitor-enter p1

    .line 43
    :try_start_0
    iget-object p3, p1, Lׅ/md0;->h:Ljava/util/LinkedHashSet;

    .line 44
    .line 45
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p4

    .line 49
    invoke-interface {p3, p4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    if-eqz p3, :cond_1

    .line 54
    .line 55
    sget-object p2, Lׅ/t10;->x:Lׅ/t10;

    .line 56
    .line 57
    invoke-virtual {p1, v2, p2}, Lׅ/md0;->x(ILׅ/t10;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    monitor-exit p1

    .line 61
    return-void

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    move-object p2, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    :try_start_1
    iget-object p3, p1, Lׅ/md0;->h:Ljava/util/LinkedHashSet;

    .line 66
    .line 67
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p4

    .line 71
    invoke-interface {p3, p4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    monitor-exit p1

    .line 75
    iget-object v3, p1, Lׅ/md0;->P:Lׅ/d02;

    .line 76
    .line 77
    new-instance p3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object p4, p1, Lׅ/md0;->X:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const/16 p4, 0x5b

    .line 88
    .line 89
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string p4, "] onRequest"

    .line 96
    .line 97
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    new-instance v7, Lׅ/gd0;

    .line 105
    .line 106
    invoke-direct {v7, p1, v2, p2, v1}, Lׅ/gd0;-><init>(Lׅ/md0;ILjava/lang/Object;I)V

    .line 107
    .line 108
    .line 109
    const/4 v8, 0x6

    .line 110
    const-wide/16 v5, 0x0

    .line 111
    .line 112
    invoke-static/range {v3 .. v8}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :goto_1
    monitor-exit p1

    .line 117
    throw p2

    .line 118
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 119
    .line 120
    const-string p2, "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"

    .line 121
    .line 122
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p1
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 2
    .line 3
    invoke-interface {v0}, Lokio/Source;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final А(Lׅ/ld0;II)V
    .locals 7

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-lt p2, v0, :cond_7

    .line 4
    .line 5
    if-nez p3, :cond_6

    .line 6
    .line 7
    iget-object p3, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 8
    .line 9
    invoke-interface {p3}, Lokio/BufferedSource;->readInt()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    iget-object v1, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 14
    .line 15
    invoke-interface {v1}, Lokio/BufferedSource;->readInt()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sub-int/2addr p2, v0

    .line 20
    sget-object v0, Lׅ/t10;->A:Lׅ/qc0;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lׅ/t10;->values()[Lׅ/t10;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    array-length v2, v0

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    :goto_0
    if-ge v4, v2, :cond_1

    .line 33
    .line 34
    aget-object v5, v0, v4

    .line 35
    .line 36
    iget v6, v5, Lׅ/t10;->B:I

    .line 37
    .line 38
    if-ne v6, v1, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v5, 0x0

    .line 45
    :goto_1
    if-eqz v5, :cond_5

    .line 46
    .line 47
    sget-object v0, Lokio/ByteString;->EMPTY:Lokio/ByteString;

    .line 48
    .line 49
    if-lez p2, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 52
    .line 53
    int-to-long v1, p2

    .line 54
    invoke-interface {v0, v1, v2}, Lokio/BufferedSource;->readByteString(J)Lokio/ByteString;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :cond_2
    const-string p2, "debugData"

    .line 59
    .line 60
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Lokio/ByteString;->size()I

    .line 64
    .line 65
    .line 66
    iget-object p2, p1, Lׅ/ld0;->A:Lׅ/md0;

    .line 67
    .line 68
    monitor-enter p2

    .line 69
    :try_start_0
    iget-object v0, p2, Lׅ/md0;->A:Ljava/util/LinkedHashMap;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-array v1, v3, [Lׅ/td0;

    .line 76
    .line 77
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const/4 v1, 0x1

    .line 82
    iput-boolean v1, p2, Lׅ/md0;->K:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    monitor-exit p2

    .line 85
    check-cast v0, [Lׅ/td0;

    .line 86
    .line 87
    array-length p2, v0

    .line 88
    :goto_2
    if-ge v3, p2, :cond_4

    .line 89
    .line 90
    aget-object v1, v0, v3

    .line 91
    .line 92
    iget v2, v1, Lׅ/td0;->B:I

    .line 93
    .line 94
    if-le v2, p3, :cond_3

    .line 95
    .line 96
    invoke-virtual {v1}, Lׅ/td0;->X()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_3

    .line 101
    .line 102
    sget-object v2, Lׅ/t10;->H:Lׅ/t10;

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Lׅ/td0;->у(Lׅ/t10;)V

    .line 105
    .line 106
    .line 107
    iget-object v2, p1, Lׅ/ld0;->A:Lׅ/md0;

    .line 108
    .line 109
    iget v1, v1, Lׅ/td0;->B:I

    .line 110
    .line 111
    invoke-virtual {v2, v1}, Lׅ/md0;->A(I)Lׅ/td0;

    .line 112
    .line 113
    .line 114
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    return-void

    .line 118
    :catchall_0
    move-exception p1

    .line 119
    monitor-exit p2

    .line 120
    throw p1

    .line 121
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 122
    .line 123
    const-string p2, "TYPE_GOAWAY unexpected error code: "

    .line 124
    .line 125
    invoke-static {v1, p2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p1

    .line 133
    :cond_6
    new-instance p1, Ljava/io/IOException;

    .line 134
    .line 135
    const-string p2, "TYPE_GOAWAY streamId != 0"

    .line 136
    .line 137
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p1

    .line 141
    :cond_7
    new-instance p1, Ljava/io/IOException;

    .line 142
    .line 143
    const-string p3, "TYPE_GOAWAY length < 8: "

    .line 144
    .line 145
    invoke-static {p2, p3}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p1
.end method

.method public final В(ZLׅ/ld0;)Z
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    iget-object v3, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 7
    .line 8
    const-wide/16 v4, 0x9

    .line 9
    .line 10
    invoke-interface {v3, v4, v5}, Lokio/BufferedSource;->require(J)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_1

    .line 11
    .line 12
    .line 13
    iget-object v3, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 14
    .line 15
    invoke-static {v3}, Lׅ/fc2;->Р(Lokio/BufferedSource;)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/16 v4, 0x4000

    .line 20
    .line 21
    if-gt v3, v4, :cond_1f

    .line 22
    .line 23
    iget-object v5, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 24
    .line 25
    invoke-interface {v5}, Lokio/BufferedSource;->readByte()B

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    and-int/lit16 v5, v5, 0xff

    .line 30
    .line 31
    iget-object v6, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 32
    .line 33
    invoke-interface {v6}, Lokio/BufferedSource;->readByte()B

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    and-int/lit16 v7, v6, 0xff

    .line 38
    .line 39
    iget-object v8, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 40
    .line 41
    invoke-interface {v8}, Lokio/BufferedSource;->readInt()I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    const v9, 0x7fffffff

    .line 46
    .line 47
    .line 48
    and-int/2addr v9, v8

    .line 49
    const/16 v10, 0x8

    .line 50
    .line 51
    const/4 v11, 0x1

    .line 52
    if-eq v5, v10, :cond_0

    .line 53
    .line 54
    sget-object v12, Lׅ/pd0;->x:Ljava/util/logging/Logger;

    .line 55
    .line 56
    sget-object v13, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 57
    .line 58
    invoke-virtual {v12, v13}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 59
    .line 60
    .line 61
    move-result v13

    .line 62
    if-eqz v13, :cond_0

    .line 63
    .line 64
    invoke-static {v11, v9, v3, v5, v7}, Lׅ/bd0;->B(ZIIII)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v13

    .line 68
    invoke-virtual {v12, v13}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    const/4 v12, 0x4

    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    if-ne v5, v12, :cond_1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 78
    .line 79
    new-instance v2, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    const-string v3, "Expected a SETTINGS frame but was "

    .line 82
    .line 83
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v5}, Lׅ/bd0;->В(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v0

    .line 101
    :cond_2
    :goto_0
    const/4 v13, 0x5

    .line 102
    packed-switch v5, :pswitch_data_0

    .line 103
    .line 104
    .line 105
    iget-object v0, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 106
    .line 107
    int-to-long v2, v3

    .line 108
    invoke-interface {v0, v2, v3}, Lokio/BufferedSource;->skip(J)V

    .line 109
    .line 110
    .line 111
    return v11

    .line 112
    :pswitch_0
    const-string v2, "TYPE_WINDOW_UPDATE length !=4: "

    .line 113
    .line 114
    if-ne v3, v12, :cond_7

    .line 115
    .line 116
    :try_start_1
    iget-object v2, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 117
    .line 118
    invoke-interface {v2}, Lokio/BufferedSource;->readInt()I

    .line 119
    .line 120
    .line 121
    move-result v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 122
    const-wide/32 v4, 0x7fffffff

    .line 123
    .line 124
    .line 125
    int-to-long v12, v2

    .line 126
    and-long/2addr v4, v12

    .line 127
    const-wide/16 v12, 0x0

    .line 128
    .line 129
    cmp-long v2, v4, v12

    .line 130
    .line 131
    if-eqz v2, :cond_6

    .line 132
    .line 133
    sget-object v6, Lׅ/pd0;->x:Ljava/util/logging/Logger;

    .line 134
    .line 135
    sget-object v7, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 136
    .line 137
    invoke-virtual {v6, v7}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-eqz v7, :cond_3

    .line 142
    .line 143
    invoke-static {v11, v9, v3, v4, v5}, Lׅ/bd0;->А(ZIIJ)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v6, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_3
    if-nez v9, :cond_4

    .line 151
    .line 152
    iget-object v2, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 153
    .line 154
    monitor-enter v2

    .line 155
    :try_start_2
    iget-wide v6, v2, Lׅ/md0;->d:J

    .line 156
    .line 157
    add-long/2addr v6, v4

    .line 158
    iput-wide v6, v2, Lׅ/md0;->d:J

    .line 159
    .line 160
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 161
    .line 162
    .line 163
    monitor-exit v2

    .line 164
    return v11

    .line 165
    :catchall_0
    move-exception v0

    .line 166
    monitor-exit v2

    .line 167
    throw v0

    .line 168
    :cond_4
    iget-object v0, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 169
    .line 170
    invoke-virtual {v0, v9}, Lׅ/md0;->B(I)Lׅ/td0;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    if-eqz v3, :cond_19

    .line 175
    .line 176
    monitor-enter v3

    .line 177
    :try_start_3
    iget-wide v6, v3, Lׅ/td0;->y:J

    .line 178
    .line 179
    add-long/2addr v6, v4

    .line 180
    iput-wide v6, v3, Lׅ/td0;->y:J

    .line 181
    .line 182
    if-lez v2, :cond_5

    .line 183
    .line 184
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 185
    .line 186
    .line 187
    :cond_5
    monitor-exit v3

    .line 188
    return v11

    .line 189
    :catchall_1
    move-exception v0

    .line 190
    monitor-exit v3

    .line 191
    throw v0

    .line 192
    :cond_6
    :try_start_4
    new-instance v0, Ljava/io/IOException;

    .line 193
    .line 194
    const-string v2, "windowSizeIncrement was 0"

    .line 195
    .line 196
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw v0

    .line 200
    :catch_0
    move-exception v0

    .line 201
    goto :goto_1

    .line 202
    :cond_7
    new-instance v0, Ljava/io/IOException;

    .line 203
    .line 204
    new-instance v4, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 220
    :goto_1
    sget-object v2, Lׅ/pd0;->x:Ljava/util/logging/Logger;

    .line 221
    .line 222
    invoke-static {v11, v9, v3, v10, v7}, Lׅ/bd0;->B(ZIIII)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v2, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw v0

    .line 230
    :pswitch_1
    invoke-virtual {v1, v0, v3, v9}, Lׅ/pd0;->А(Lׅ/ld0;II)V

    .line 231
    .line 232
    .line 233
    return v11

    .line 234
    :pswitch_2
    invoke-virtual {v1, v0, v3, v7, v9}, Lׅ/pd0;->Х(Lׅ/ld0;III)V

    .line 235
    .line 236
    .line 237
    return v11

    .line 238
    :pswitch_3
    invoke-virtual {v1, v0, v3, v7, v9}, Lׅ/pd0;->X(Lׅ/ld0;III)V

    .line 239
    .line 240
    .line 241
    return v11

    .line 242
    :pswitch_4
    iget-object v5, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 243
    .line 244
    if-nez v9, :cond_15

    .line 245
    .line 246
    and-int/2addr v6, v11

    .line 247
    if-eqz v6, :cond_9

    .line 248
    .line 249
    if-nez v3, :cond_8

    .line 250
    .line 251
    goto/16 :goto_6

    .line 252
    .line 253
    :cond_8
    new-instance v0, Ljava/io/IOException;

    .line 254
    .line 255
    const-string v2, "FRAME_SIZE_ERROR ack frame should be empty!"

    .line 256
    .line 257
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    throw v0

    .line 261
    :cond_9
    rem-int/lit8 v6, v3, 0x6

    .line 262
    .line 263
    if-nez v6, :cond_14

    .line 264
    .line 265
    new-instance v6, Lׅ/qp1;

    .line 266
    .line 267
    invoke-direct {v6}, Lׅ/qp1;-><init>()V

    .line 268
    .line 269
    .line 270
    invoke-static {v2, v3}, Lkotlin/text/CharsKt;->y(II)Lkotlin/ranges/IntRange;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    const/4 v3, 0x6

    .line 275
    invoke-static {v2, v3}, Lkotlin/text/CharsKt;->X(Lkotlin/ranges/IntRange;I)Lkotlin/ranges/IntProgression;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->getFirst()I

    .line 280
    .line 281
    .line 282
    move-result v3

    .line 283
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->getLast()I

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->getStep()I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-lez v2, :cond_a

    .line 292
    .line 293
    if-le v3, v7, :cond_b

    .line 294
    .line 295
    :cond_a
    if-gez v2, :cond_13

    .line 296
    .line 297
    if-gt v7, v3, :cond_13

    .line 298
    .line 299
    :cond_b
    :goto_2
    invoke-interface {v5}, Lokio/BufferedSource;->readShort()S

    .line 300
    .line 301
    .line 302
    move-result v8

    .line 303
    sget-object v9, Lׅ/fc2;->В:[B

    .line 304
    .line 305
    const v9, 0xffff

    .line 306
    .line 307
    .line 308
    and-int/2addr v8, v9

    .line 309
    invoke-interface {v5}, Lokio/BufferedSource;->readInt()I

    .line 310
    .line 311
    .line 312
    move-result v9

    .line 313
    const/4 v10, 0x2

    .line 314
    if-eq v8, v10, :cond_10

    .line 315
    .line 316
    if-eq v8, v12, :cond_e

    .line 317
    .line 318
    if-eq v8, v13, :cond_c

    .line 319
    .line 320
    goto :goto_3

    .line 321
    :cond_c
    if-lt v9, v4, :cond_d

    .line 322
    .line 323
    const v10, 0xffffff

    .line 324
    .line 325
    .line 326
    if-gt v9, v10, :cond_d

    .line 327
    .line 328
    goto :goto_3

    .line 329
    :cond_d
    new-instance v0, Ljava/io/IOException;

    .line 330
    .line 331
    const-string v2, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "

    .line 332
    .line 333
    invoke-static {v9, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    throw v0

    .line 341
    :cond_e
    if-ltz v9, :cond_f

    .line 342
    .line 343
    goto :goto_3

    .line 344
    :cond_f
    new-instance v0, Ljava/io/IOException;

    .line 345
    .line 346
    const-string v2, "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"

    .line 347
    .line 348
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    throw v0

    .line 352
    :cond_10
    if-eqz v9, :cond_12

    .line 353
    .line 354
    if-ne v9, v11, :cond_11

    .line 355
    .line 356
    goto :goto_3

    .line 357
    :cond_11
    new-instance v0, Ljava/io/IOException;

    .line 358
    .line 359
    const-string v2, "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"

    .line 360
    .line 361
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    throw v0

    .line 365
    :cond_12
    :goto_3
    invoke-virtual {v6, v8, v9}, Lׅ/qp1;->А(II)V

    .line 366
    .line 367
    .line 368
    if-eq v3, v7, :cond_13

    .line 369
    .line 370
    add-int/2addr v3, v2

    .line 371
    goto :goto_2

    .line 372
    :cond_13
    iget-object v2, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 373
    .line 374
    iget-object v12, v2, Lׅ/md0;->Р:Lׅ/d02;

    .line 375
    .line 376
    new-instance v3, Ljava/lang/StringBuilder;

    .line 377
    .line 378
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 379
    .line 380
    .line 381
    iget-object v2, v2, Lׅ/md0;->X:Ljava/lang/String;

    .line 382
    .line 383
    const-string v4, " applyAndAckSettings"

    .line 384
    .line 385
    invoke-static {v3, v2, v4}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v13

    .line 389
    new-instance v2, Lׅ/kd0;

    .line 390
    .line 391
    invoke-direct {v2, v0, v11, v6}, Lׅ/kd0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    const/16 v17, 0x6

    .line 395
    .line 396
    const-wide/16 v14, 0x0

    .line 397
    .line 398
    move-object/from16 v16, v2

    .line 399
    .line 400
    invoke-static/range {v12 .. v17}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V

    .line 401
    .line 402
    .line 403
    return v11

    .line 404
    :cond_14
    new-instance v0, Ljava/io/IOException;

    .line 405
    .line 406
    const-string v2, "TYPE_SETTINGS length % 6 != 0: "

    .line 407
    .line 408
    invoke-static {v3, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    throw v0

    .line 416
    :cond_15
    new-instance v0, Ljava/io/IOException;

    .line 417
    .line 418
    const-string v2, "TYPE_SETTINGS streamId != 0"

    .line 419
    .line 420
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    throw v0

    .line 424
    :pswitch_5
    if-ne v3, v12, :cond_1c

    .line 425
    .line 426
    if-eqz v9, :cond_1b

    .line 427
    .line 428
    iget-object v3, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 429
    .line 430
    invoke-interface {v3}, Lokio/BufferedSource;->readInt()I

    .line 431
    .line 432
    .line 433
    move-result v3

    .line 434
    sget-object v4, Lׅ/t10;->A:Lׅ/qc0;

    .line 435
    .line 436
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 437
    .line 438
    .line 439
    invoke-static {}, Lׅ/t10;->values()[Lׅ/t10;

    .line 440
    .line 441
    .line 442
    move-result-object v4

    .line 443
    array-length v5, v4

    .line 444
    :goto_4
    if-ge v2, v5, :cond_17

    .line 445
    .line 446
    aget-object v6, v4, v2

    .line 447
    .line 448
    iget v7, v6, Lׅ/t10;->B:I

    .line 449
    .line 450
    if-ne v7, v3, :cond_16

    .line 451
    .line 452
    goto :goto_5

    .line 453
    :cond_16
    add-int/lit8 v2, v2, 0x1

    .line 454
    .line 455
    goto :goto_4

    .line 456
    :cond_17
    const/4 v6, 0x0

    .line 457
    :goto_5
    if-eqz v6, :cond_1a

    .line 458
    .line 459
    iget-object v0, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 460
    .line 461
    if-eqz v9, :cond_18

    .line 462
    .line 463
    and-int/lit8 v2, v8, 0x1

    .line 464
    .line 465
    if-nez v2, :cond_18

    .line 466
    .line 467
    iget-object v12, v0, Lׅ/md0;->P:Lׅ/d02;

    .line 468
    .line 469
    new-instance v2, Ljava/lang/StringBuilder;

    .line 470
    .line 471
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 472
    .line 473
    .line 474
    iget-object v3, v0, Lׅ/md0;->X:Ljava/lang/String;

    .line 475
    .line 476
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 477
    .line 478
    .line 479
    const/16 v3, 0x5b

    .line 480
    .line 481
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 485
    .line 486
    .line 487
    const-string v3, "] onReset"

    .line 488
    .line 489
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v13

    .line 496
    new-instance v2, Lׅ/gd0;

    .line 497
    .line 498
    invoke-direct {v2, v0, v9, v6, v11}, Lׅ/gd0;-><init>(Lׅ/md0;ILjava/lang/Object;I)V

    .line 499
    .line 500
    .line 501
    const/16 v17, 0x6

    .line 502
    .line 503
    const-wide/16 v14, 0x0

    .line 504
    .line 505
    move-object/from16 v16, v2

    .line 506
    .line 507
    invoke-static/range {v12 .. v17}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V

    .line 508
    .line 509
    .line 510
    return v11

    .line 511
    :cond_18
    invoke-virtual {v0, v9}, Lׅ/md0;->A(I)Lׅ/td0;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    if-eqz v0, :cond_19

    .line 516
    .line 517
    invoke-virtual {v0, v6}, Lׅ/td0;->у(Lׅ/t10;)V

    .line 518
    .line 519
    .line 520
    :cond_19
    :goto_6
    return v11

    .line 521
    :cond_1a
    new-instance v0, Ljava/io/IOException;

    .line 522
    .line 523
    const-string v2, "TYPE_RST_STREAM unexpected error code: "

    .line 524
    .line 525
    invoke-static {v3, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    throw v0

    .line 533
    :cond_1b
    new-instance v0, Ljava/io/IOException;

    .line 534
    .line 535
    const-string v2, "TYPE_RST_STREAM streamId == 0"

    .line 536
    .line 537
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    throw v0

    .line 541
    :cond_1c
    new-instance v0, Ljava/io/IOException;

    .line 542
    .line 543
    const-string v2, "TYPE_RST_STREAM length: "

    .line 544
    .line 545
    const-string v4, " != 4"

    .line 546
    .line 547
    invoke-static {v3, v2, v4}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    throw v0

    .line 555
    :pswitch_6
    if-ne v3, v13, :cond_1e

    .line 556
    .line 557
    if-eqz v9, :cond_1d

    .line 558
    .line 559
    iget-object v0, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 560
    .line 561
    invoke-interface {v0}, Lokio/BufferedSource;->readInt()I

    .line 562
    .line 563
    .line 564
    invoke-interface {v0}, Lokio/BufferedSource;->readByte()B

    .line 565
    .line 566
    .line 567
    return v11

    .line 568
    :cond_1d
    new-instance v0, Ljava/io/IOException;

    .line 569
    .line 570
    const-string v2, "TYPE_PRIORITY streamId == 0"

    .line 571
    .line 572
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    throw v0

    .line 576
    :cond_1e
    new-instance v0, Ljava/io/IOException;

    .line 577
    .line 578
    const-string v2, "TYPE_PRIORITY length: "

    .line 579
    .line 580
    const-string v4, " != 5"

    .line 581
    .line 582
    invoke-static {v3, v2, v4}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v2

    .line 586
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    throw v0

    .line 590
    :pswitch_7
    invoke-virtual {v1, v0, v3, v7, v9}, Lׅ/pd0;->х(Lׅ/ld0;III)V

    .line 591
    .line 592
    .line 593
    return v11

    .line 594
    :pswitch_8
    invoke-virtual {v1, v0, v3, v7, v9}, Lׅ/pd0;->B(Lׅ/ld0;III)V

    .line 595
    .line 596
    .line 597
    return v11

    .line 598
    :cond_1f
    new-instance v0, Ljava/io/IOException;

    .line 599
    .line 600
    const-string v2, "FRAME_SIZE_ERROR: "

    .line 601
    .line 602
    invoke-static {v3, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    throw v0

    .line 610
    :catch_1
    return v2

    .line 611
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Х(Lׅ/ld0;III)V
    .locals 6

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-ne p2, v0, :cond_6

    .line 4
    .line 5
    if-nez p4, :cond_5

    .line 6
    .line 7
    iget-object p2, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 8
    .line 9
    invoke-interface {p2}, Lokio/BufferedSource;->readInt()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget-object p4, p0, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 14
    .line 15
    invoke-interface {p4}, Lokio/BufferedSource;->readInt()I

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    const/4 v0, 0x1

    .line 20
    and-int/2addr p3, v0

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    const/4 p3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p3, 0x0

    .line 26
    :goto_0
    if-eqz p3, :cond_4

    .line 27
    .line 28
    iget-object p1, p1, Lׅ/ld0;->A:Lׅ/md0;

    .line 29
    .line 30
    monitor-enter p1

    .line 31
    const-wide/16 p3, 0x1

    .line 32
    .line 33
    if-eq p2, v0, :cond_3

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    if-eq p2, v0, :cond_2

    .line 37
    .line 38
    const/4 p3, 0x3

    .line 39
    if-eq p2, p3, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p2, v0

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    iget-wide v0, p1, Lׅ/md0;->o:J

    .line 50
    .line 51
    add-long/2addr v0, p3

    .line 52
    iput-wide v0, p1, Lׅ/md0;->o:J

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    iget-wide v0, p1, Lׅ/md0;->O:J

    .line 56
    .line 57
    add-long/2addr v0, p3

    .line 58
    iput-wide v0, p1, Lׅ/md0;->O:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    :goto_1
    monitor-exit p1

    .line 61
    return-void

    .line 62
    :goto_2
    monitor-exit p1

    .line 63
    throw p2

    .line 64
    :cond_4
    iget-object p3, p1, Lׅ/ld0;->A:Lׅ/md0;

    .line 65
    .line 66
    iget-object v0, p3, Lׅ/md0;->Р:Lׅ/d02;

    .line 67
    .line 68
    new-instance p3, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v1, p1, Lׅ/ld0;->A:Lׅ/md0;

    .line 74
    .line 75
    iget-object v1, v1, Lׅ/md0;->X:Ljava/lang/String;

    .line 76
    .line 77
    const-string v2, " ping"

    .line 78
    .line 79
    invoke-static {p3, v1, v2}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iget-object p1, p1, Lׅ/ld0;->A:Lׅ/md0;

    .line 84
    .line 85
    new-instance v4, Lׅ/jd0;

    .line 86
    .line 87
    invoke-direct {v4, p1, p2, p4}, Lׅ/jd0;-><init>(Lׅ/md0;II)V

    .line 88
    .line 89
    .line 90
    const/4 v5, 0x6

    .line 91
    const-wide/16 v2, 0x0

    .line 92
    .line 93
    invoke-static/range {v0 .. v5}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 98
    .line 99
    const-string p2, "TYPE_PING streamId != 0"

    .line 100
    .line 101
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :cond_6
    new-instance p1, Ljava/io/IOException;

    .line 106
    .line 107
    const-string p3, "TYPE_PING length != 8: "

    .line 108
    .line 109
    invoke-static {p2, p3}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1
.end method

.method public final х(Lׅ/ld0;III)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p3

    .line 4
    .line 5
    move/from16 v3, p4

    .line 6
    .line 7
    if-eqz v3, :cond_8

    .line 8
    .line 9
    and-int/lit8 v2, v0, 0x1

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v6, 0x0

    .line 18
    :goto_0
    and-int/lit8 v2, v0, 0x8

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v2, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 23
    .line 24
    invoke-interface {v2}, Lokio/BufferedSource;->readByte()B

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    sget-object v4, Lׅ/fc2;->В:[B

    .line 29
    .line 30
    and-int/lit16 v2, v2, 0xff

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v2, 0x0

    .line 34
    :goto_1
    and-int/lit8 v4, v0, 0x20

    .line 35
    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    iget-object v4, v1, Lׅ/pd0;->B:Lokio/BufferedSource;

    .line 39
    .line 40
    invoke-interface {v4}, Lokio/BufferedSource;->readInt()I

    .line 41
    .line 42
    .line 43
    invoke-interface {v4}, Lokio/BufferedSource;->readByte()B

    .line 44
    .line 45
    .line 46
    sget-object v4, Lׅ/fc2;->В:[B

    .line 47
    .line 48
    add-int/lit8 v4, p2, -0x5

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move/from16 v4, p2

    .line 52
    .line 53
    :goto_2
    invoke-static {v4, v0, v2}, Lׅ/cm2;->d(III)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-virtual {v1, v4, v2, v0, v3}, Lׅ/pd0;->A(IIII)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    move-object/from16 v2, p1

    .line 62
    .line 63
    iget-object v4, v2, Lׅ/ld0;->A:Lׅ/md0;

    .line 64
    .line 65
    const/16 v9, 0x5b

    .line 66
    .line 67
    if-eqz v3, :cond_3

    .line 68
    .line 69
    and-int/lit8 v2, v3, 0x1

    .line 70
    .line 71
    if-nez v2, :cond_3

    .line 72
    .line 73
    iget-object v10, v4, Lׅ/md0;->P:Lׅ/d02;

    .line 74
    .line 75
    new-instance v2, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    iget-object v5, v4, Lׅ/md0;->X:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v5, "] onHeaders"

    .line 92
    .line 93
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    new-instance v14, Lׅ/gd0;

    .line 101
    .line 102
    invoke-direct {v14, v4, v3, v0, v6}, Lׅ/gd0;-><init>(Lׅ/md0;ILjava/util/List;Z)V

    .line 103
    .line 104
    .line 105
    const/4 v15, 0x6

    .line 106
    const-wide/16 v12, 0x0

    .line 107
    .line 108
    invoke-static/range {v10 .. v15}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_3
    monitor-enter v4

    .line 113
    :try_start_0
    invoke-virtual {v4, v3}, Lׅ/md0;->B(I)Lׅ/td0;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-nez v2, :cond_7

    .line 118
    .line 119
    iget-boolean v2, v4, Lׅ/md0;->K:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    .line 121
    if-eqz v2, :cond_4

    .line 122
    .line 123
    monitor-exit v4

    .line 124
    return-void

    .line 125
    :cond_4
    :try_start_1
    iget v2, v4, Lׅ/md0;->x:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    .line 127
    if-gt v3, v2, :cond_5

    .line 128
    .line 129
    monitor-exit v4

    .line 130
    return-void

    .line 131
    :cond_5
    :try_start_2
    rem-int/lit8 v2, v3, 0x2

    .line 132
    .line 133
    iget v5, v4, Lׅ/md0;->y:I

    .line 134
    .line 135
    rem-int/lit8 v5, v5, 0x2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 136
    .line 137
    if-ne v2, v5, :cond_6

    .line 138
    .line 139
    monitor-exit v4

    .line 140
    return-void

    .line 141
    :cond_6
    :try_start_3
    invoke-static {v0}, Lׅ/hc2;->у(Ljava/util/List;)Lokhttp3/Headers;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    new-instance v2, Lׅ/td0;

    .line 146
    .line 147
    const/4 v5, 0x0

    .line 148
    invoke-direct/range {v2 .. v7}, Lׅ/td0;-><init>(ILׅ/md0;ZZLokhttp3/Headers;)V

    .line 149
    .line 150
    .line 151
    iput v3, v4, Lׅ/md0;->x:I

    .line 152
    .line 153
    iget-object v0, v4, Lׅ/md0;->A:Ljava/util/LinkedHashMap;

    .line 154
    .line 155
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-interface {v0, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    iget-object v0, v4, Lׅ/md0;->H:Lׅ/e02;

    .line 163
    .line 164
    invoke-virtual {v0}, Lׅ/e02;->A()Lׅ/d02;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    new-instance v0, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    iget-object v5, v4, Lׅ/md0;->X:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v3, "] onStream"

    .line 185
    .line 186
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    new-instance v14, Lׅ/kd0;

    .line 194
    .line 195
    invoke-direct {v14, v4, v8, v2}, Lׅ/kd0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    const/4 v15, 0x6

    .line 199
    const-wide/16 v12, 0x0

    .line 200
    .line 201
    invoke-static/range {v10 .. v15}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 202
    .line 203
    .line 204
    monitor-exit v4

    .line 205
    return-void

    .line 206
    :catchall_0
    move-exception v0

    .line 207
    goto :goto_3

    .line 208
    :cond_7
    monitor-exit v4

    .line 209
    invoke-static {v0}, Lׅ/hc2;->у(Ljava/util/List;)Lokhttp3/Headers;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v2, v0, v6}, Lׅ/td0;->y(Lokhttp3/Headers;Z)V

    .line 214
    .line 215
    .line 216
    return-void

    .line 217
    :goto_3
    monitor-exit v4

    .line 218
    throw v0

    .line 219
    :cond_8
    new-instance v0, Ljava/io/IOException;

    .line 220
    .line 221
    const-string v2, "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"

    .line 222
    .line 223
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw v0
.end method
