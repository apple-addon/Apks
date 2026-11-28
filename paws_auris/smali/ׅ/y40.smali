.class public abstract Lׅ/y40;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/l3;


# static fields
.field public static y:Ljava/io/File;

.field public static К:Ljava/lang/ref/WeakReference;

.field public static у:Z


# instance fields
.field public A:I

.field public B:I

.field public final X:Ljava/io/File;

.field public x:Lׅ/x40;

.field public final А:Lׅ/k30;

.field public final В:Ljava/lang/String;

.field public final Х:Ljava/util/ArrayList;

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/y40;->В:Ljava/lang/String;

    .line 5
    .line 6
    new-instance v0, Lׅ/k30;

    .line 7
    .line 8
    invoke-direct {v0}, Lׅ/k30;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/y40;->х:Ljava/lang/Object;

    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/y40;->X:Ljava/io/File;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    sget-object v0, Lׅ/y40;->y:Ljava/io/File;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    new-instance v2, Ljava/io/File;

    .line 37
    .line 38
    invoke-direct {v2, v0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    move-object v0, v2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v0, v1

    .line 44
    :cond_1
    :goto_0
    iput-object v0, p0, Lׅ/y40;->X:Ljava/io/File;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    new-instance v1, Lׅ/x40;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Lׅ/x40;-><init>(Ljava/io/File;)V

    .line 51
    .line 52
    .line 53
    iget p1, v1, Lׅ/x40;->x:I

    .line 54
    .line 55
    iput p1, p0, Lׅ/y40;->B:I

    .line 56
    .line 57
    :cond_2
    iput-object v1, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 58
    .line 59
    return-void
.end method

.method public static О(Lׅ/y40;Ljava/lang/String;)Lׅ/wi0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/wi0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lׅ/wi0;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static о(Lׅ/y40;Ljava/lang/String;)Lׅ/ui0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ui0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lׅ/ui0;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static у(Lׅ/rr;Ljava/lang/String;)Lׅ/ri0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ri0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lׅ/ri0;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lׅ/y40;->C(ZZ)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public final C(ZZ)Z
    .locals 13

    .line 1
    const-string v0, "loadingDone not called me="

    .line 2
    .line 3
    sget-object v1, Lׅ/y40;->y:Ljava/io/File;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->X:Ljava/io/File;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v1, :cond_15

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto/16 :goto_a

    .line 13
    .line 14
    :cond_0
    iget-object v4, p0, Lׅ/y40;->х:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v4

    .line 17
    :try_start_0
    iget-object v5, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 18
    .line 19
    iget v5, v5, Lׅ/k30;->В:I

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    iget p1, p0, Lׅ/y40;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    if-ne p1, v5, :cond_1

    .line 26
    .line 27
    monitor-exit v4

    .line 28
    return v3

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    move-object p1, v0

    .line 31
    goto/16 :goto_9

    .line 32
    .line 33
    :cond_1
    :try_start_1
    iput v5, p0, Lׅ/y40;->A:I

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    iget-object p1, p1, Lׅ/x40;->A:Ljava/nio/MappedByteBuffer;

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 45
    .line 46
    new-instance p2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_3
    :goto_0
    new-instance p1, Lׅ/pw0;

    .line 63
    .line 64
    invoke-direct {p1}, Lׅ/pw0;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    .line 66
    .line 67
    const v0, -0xa10edcc

    .line 68
    .line 69
    .line 70
    :try_start_2
    invoke-virtual {p1, v0}, Lׅ/pw0;->A(I)V

    .line 71
    .line 72
    .line 73
    iget v0, p0, Lׅ/y40;->B:I

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Lׅ/pw0;->A(I)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    const/4 v6, 0x0

    .line 85
    :cond_4
    :goto_1
    if-ge v6, v5, :cond_e

    .line 86
    .line 87
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    add-int/lit8 v6, v6, 0x1

    .line 92
    .line 93
    check-cast v7, Lׅ/ce;

    .line 94
    .line 95
    instance-of v8, v7, Lׅ/qg0;

    .line 96
    .line 97
    if-eqz v8, :cond_5

    .line 98
    .line 99
    check-cast v7, Lׅ/qg0;

    .line 100
    .line 101
    iget v7, v7, Lׅ/qg0;->А:I

    .line 102
    .line 103
    invoke-virtual {p1, v7}, Lׅ/pw0;->A(I)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :catchall_1
    move-exception v0

    .line 108
    move-object p1, v0

    .line 109
    goto/16 :goto_7

    .line 110
    .line 111
    :catch_0
    move-exception v0

    .line 112
    move-object p1, v0

    .line 113
    goto/16 :goto_8

    .line 114
    .line 115
    :cond_5
    instance-of v8, v7, Lׅ/ih;

    .line 116
    .line 117
    if-eqz v8, :cond_6

    .line 118
    .line 119
    check-cast v7, Lׅ/ih;

    .line 120
    .line 121
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 122
    .line 123
    invoke-virtual {p1, v7}, Lׅ/pw0;->A(I)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_6
    instance-of v8, v7, Lׅ/t50;

    .line 128
    .line 129
    if-eqz v8, :cond_7

    .line 130
    .line 131
    check-cast v7, Lׅ/t50;

    .line 132
    .line 133
    iget v7, v7, Lׅ/t50;->А:F

    .line 134
    .line 135
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    invoke-virtual {p1, v7}, Lׅ/pw0;->A(I)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_7
    instance-of v8, v7, Lׅ/zn0;

    .line 144
    .line 145
    if-eqz v8, :cond_8

    .line 146
    .line 147
    check-cast v7, Lׅ/zn0;

    .line 148
    .line 149
    iget-wide v7, v7, Lׅ/zn0;->B:J

    .line 150
    .line 151
    invoke-virtual {p1, v7, v8}, Lׅ/pw0;->х(J)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_8
    instance-of v8, v7, Lׅ/fy1;

    .line 156
    .line 157
    if-eqz v8, :cond_c

    .line 158
    .line 159
    check-cast v7, Lׅ/fy1;

    .line 160
    .line 161
    iget-object v7, v7, Lׅ/fy1;->А:Ljava/lang/String;

    .line 162
    .line 163
    if-eqz v7, :cond_b

    .line 164
    .line 165
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    if-lez v8, :cond_a

    .line 170
    .line 171
    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 172
    .line 173
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    array-length v8, v7

    .line 178
    const/high16 v9, 0x100000

    .line 179
    .line 180
    if-le v8, v9, :cond_9

    .line 181
    .line 182
    const/high16 v8, 0x100000

    .line 183
    .line 184
    :cond_9
    invoke-virtual {p1, v8}, Lׅ/pw0;->A(I)V

    .line 185
    .line 186
    .line 187
    if-lez v8, :cond_4

    .line 188
    .line 189
    invoke-virtual {p1, v7, v8}, Lׅ/pw0;->А([BI)V

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_a
    invoke-virtual {p1, v3}, Lׅ/pw0;->A(I)V

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_b
    const/4 v7, -0x1

    .line 198
    invoke-virtual {p1, v7}, Lׅ/pw0;->A(I)V

    .line 199
    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_c
    instance-of v8, v7, Lׅ/im1;

    .line 203
    .line 204
    if-eqz v8, :cond_d

    .line 205
    .line 206
    check-cast v7, Lׅ/im1;

    .line 207
    .line 208
    invoke-interface {v7, p1}, Lׅ/im1;->А(Lׅ/pw0;)V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_d
    new-instance p1, Ljava/lang/AssertionError;

    .line 213
    .line 214
    invoke-direct {p1, v7}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    throw p1

    .line 218
    :cond_e
    const v0, -0x1000bcdf    # -1.5799966E29f

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1, v0}, Lׅ/pw0;->A(I)V

    .line 222
    .line 223
    .line 224
    sget-boolean v0, Lׅ/y40;->у:Z

    .line 225
    .line 226
    const/4 v5, 0x1

    .line 227
    if-nez v0, :cond_f

    .line 228
    .line 229
    sput-boolean v5, Lׅ/y40;->у:Z

    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 232
    .line 233
    .line 234
    :cond_f
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-nez v0, :cond_10

    .line 239
    .line 240
    if-eqz p2, :cond_10

    .line 241
    .line 242
    const-wide/16 v6, 0x5

    .line 243
    .line 244
    invoke-static {v6, v7}, Landroid/os/SystemClock;->sleep(J)V

    .line 245
    .line 246
    .line 247
    :cond_10
    new-instance p2, Ljava/io/File;

    .line 248
    .line 249
    iget-object v0, p0, Lׅ/y40;->В:Ljava/lang/String;

    .line 250
    .line 251
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 252
    .line 253
    .line 254
    move-result-wide v6

    .line 255
    new-instance v8, Ljava/lang/StringBuilder;

    .line 256
    .line 257
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-direct {p2, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    :goto_2
    invoke-virtual {p2}, Ljava/io/File;->createNewFile()Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-nez v0, :cond_11

    .line 278
    .line 279
    new-instance p2, Ljava/io/File;

    .line 280
    .line 281
    iget-object v0, p0, Lׅ/y40;->В:Ljava/lang/String;

    .line 282
    .line 283
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 284
    .line 285
    .line 286
    move-result-wide v6

    .line 287
    new-instance v8, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-direct {p2, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    goto :goto_2

    .line 306
    :cond_11
    new-instance v6, Ljava/io/RandomAccessFile;

    .line 307
    .line 308
    const-string v0, "rw"

    .line 309
    .line 310
    invoke-direct {v6, p2, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 311
    .line 312
    .line 313
    :try_start_3
    invoke-virtual {v6}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 314
    .line 315
    .line 316
    move-result-object v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 317
    if-eqz v7, :cond_13

    .line 318
    .line 319
    :try_start_4
    sget-object v8, Ljava/nio/channels/FileChannel$MapMode;->READ_WRITE:Ljava/nio/channels/FileChannel$MapMode;

    .line 320
    .line 321
    iget v0, p1, Lׅ/pw0;->B:I

    .line 322
    .line 323
    int-to-long v11, v0

    .line 324
    const-wide/16 v9, 0x0

    .line 325
    .line 326
    invoke-virtual/range {v7 .. v12}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    if-eqz v0, :cond_12

    .line 331
    .line 332
    iget-object v8, p1, Lׅ/pw0;->В:[B

    .line 333
    .line 334
    iget p1, p1, Lׅ/pw0;->B:I

    .line 335
    .line 336
    invoke-virtual {v0, v8, v3, p1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0}, Ljava/nio/MappedByteBuffer;->force()Ljava/nio/MappedByteBuffer;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 340
    .line 341
    .line 342
    goto :goto_3

    .line 343
    :catchall_2
    move-exception v0

    .line 344
    move-object p1, v0

    .line 345
    goto :goto_4

    .line 346
    :cond_12
    :goto_3
    :try_start_5
    invoke-interface {v7}, Ljava/io/Closeable;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 347
    .line 348
    .line 349
    goto :goto_5

    .line 350
    :catchall_3
    move-exception v0

    .line 351
    move-object p1, v0

    .line 352
    goto :goto_6

    .line 353
    :goto_4
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 354
    :catchall_4
    move-exception v0

    .line 355
    move-object p2, v0

    .line 356
    :try_start_7
    invoke-static {v7, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 357
    .line 358
    .line 359
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 360
    :cond_13
    :goto_5
    :try_start_8
    invoke-virtual {v6}, Ljava/io/RandomAccessFile;->close()V

    .line 361
    .line 362
    .line 363
    invoke-virtual {p2, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 364
    .line 365
    .line 366
    move-result p1

    .line 367
    if-nez p1, :cond_14

    .line 368
    .line 369
    const-string p1, "FastStaticPrefs"

    .line 370
    .line 371
    iget-object v0, p0, Lׅ/y40;->В:Ljava/lang/String;

    .line 372
    .line 373
    new-instance v5, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 376
    .line 377
    .line 378
    const-string v6, "failed rename prefs.name="

    .line 379
    .line 380
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    const-string v0, " tmpFile="

    .line 387
    .line 388
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    const-string p2, " file="

    .line 395
    .line 396
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object p2

    .line 406
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_8
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 407
    .line 408
    .line 409
    monitor-exit v4

    .line 410
    return v3

    .line 411
    :cond_14
    monitor-exit v4

    .line 412
    return v5

    .line 413
    :goto_6
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 414
    :catchall_5
    move-exception v0

    .line 415
    move-object p2, v0

    .line 416
    :try_start_a
    invoke-static {v6, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 417
    .line 418
    .line 419
    throw p2
    :try_end_a
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 420
    :goto_7
    :try_start_b
    const-string p2, "FastStaticPrefs"

    .line 421
    .line 422
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    iget-object v1, p0, Lׅ/y40;->В:Ljava/lang/String;

    .line 427
    .line 428
    new-instance v2, Ljava/lang/StringBuilder;

    .line 429
    .line 430
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    const-string v0, "/"

    .line 437
    .line 438
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 449
    .line 450
    .line 451
    monitor-exit v4

    .line 452
    return v3

    .line 453
    :goto_8
    :try_start_c
    const-string p2, "FastStaticPrefs"

    .line 454
    .line 455
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    iget-object v1, p0, Lׅ/y40;->В:Ljava/lang/String;

    .line 460
    .line 461
    new-instance v2, Ljava/lang/StringBuilder;

    .line 462
    .line 463
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    const-string v0, "/"

    .line 470
    .line 471
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 482
    .line 483
    .line 484
    monitor-exit v4

    .line 485
    return v3

    .line 486
    :goto_9
    monitor-exit v4

    .line 487
    throw p1

    .line 488
    :cond_15
    :goto_a
    return v3
.end method

.method public final H()Ljava/util/LinkedHashMap;
    .locals 5

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lkotlin/collections/CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lkotlin/collections/CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;-><init>(Ljava/lang/Iterable;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lׅ/y9;

    .line 14
    .line 15
    const/16 v2, 0xb

    .line 16
    .line 17
    invoke-direct {v1, v2}, Lׅ/y9;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lkotlin/sequences/FilteringSequence;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, v0, v1, v3}, Lkotlin/sequences/FilteringSequence;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;I)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lkotlin/sequences/FilteringSequence$iterator$1;

    .line 32
    .line 33
    invoke-direct {v1, v2}, Lkotlin/sequences/FilteringSequence$iterator$1;-><init>(Lkotlin/sequences/FilteringSequence;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {v1}, Lkotlin/sequences/FilteringSequence$iterator$1;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Lkotlin/sequences/FilteringSequence$iterator$1;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    move-object v3, v2

    .line 47
    check-cast v3, Lׅ/ce;

    .line 48
    .line 49
    const-string v4, "null cannot be cast to non-null type com.auris.preference.fastprefs.KeyedPref"

    .line 50
    .line 51
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v3, Lׅ/vi0;

    .line 55
    .line 56
    invoke-interface {v3}, Lׅ/vi0;->getKey()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    return-object v0
.end method

.method public final K()Lׅ/hh;
    .locals 4

    .line 1
    new-instance v0, Lׅ/hh;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lׅ/ih;-><init>(Lׅ/k30;Lׅ/x40;Z)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final O()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, v0, Lׅ/x40;->A:Ljava/nio/MappedByteBuffer;

    .line 7
    .line 8
    iput-object v1, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 9
    .line 10
    :cond_0
    iget v0, p0, Lׅ/y40;->B:I

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lׅ/y40;->x(I)Lׅ/u81;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    sget-object v2, Lׅ/y40;->К:Ljava/lang/ref/WeakReference;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroid/content/Context;

    .line 27
    .line 28
    :cond_1
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {v0, v1}, Lׅ/u81;->B(Landroid/content/Context;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v1, p0, Lׅ/y40;->B:I

    .line 35
    .line 36
    if-eq v0, v1, :cond_2

    .line 37
    .line 38
    iput v0, p0, Lׅ/y40;->B:I

    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method public final P()Lׅ/ey1;
    .locals 4

    .line 1
    new-instance v0, Lׅ/ey1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v3, v1, v2}, Lׅ/fy1;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final X(Ljava/lang/String;Z)Lׅ/qi0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/qi0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/qi0;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final a(ILjava/lang/String;)Lׅ/av1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/av1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2, p1}, Lׅ/av1;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;)Lׅ/dv1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/dv1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/dv1;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final c(Ljava/lang/String;Z)Lׅ/xu1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/xu1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/xu1;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final o(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_5

    .line 14
    .line 15
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    check-cast v3, Lׅ/ce;

    .line 22
    .line 23
    :try_start_0
    instance-of v4, v3, Lׅ/ti0;

    .line 24
    .line 25
    if-eqz v4, :cond_1

    .line 26
    .line 27
    move-object v4, v3

    .line 28
    check-cast v4, Lׅ/ti0;

    .line 29
    .line 30
    move-object v5, v3

    .line 31
    check-cast v5, Lׅ/ti0;

    .line 32
    .line 33
    iget-object v5, v5, Lׅ/ti0;->A:Ljava/lang/String;

    .line 34
    .line 35
    move-object v6, v3

    .line 36
    check-cast v6, Lׅ/ti0;

    .line 37
    .line 38
    iget v6, v6, Lׅ/qg0;->B:I

    .line 39
    .line 40
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    invoke-virtual {v4, v5}, Lׅ/qg0;->у(I)V

    .line 45
    .line 46
    .line 47
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception v4

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    instance-of v4, v3, Lׅ/qi0;

    .line 53
    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    move-object v4, v3

    .line 57
    check-cast v4, Lׅ/qi0;

    .line 58
    .line 59
    move-object v5, v3

    .line 60
    check-cast v5, Lׅ/qi0;

    .line 61
    .line 62
    iget-object v5, v5, Lׅ/qi0;->A:Ljava/lang/String;

    .line 63
    .line 64
    move-object v6, v3

    .line 65
    check-cast v6, Lׅ/qi0;

    .line 66
    .line 67
    iget-boolean v6, v6, Lׅ/ih;->B:Z

    .line 68
    .line 69
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-virtual {v4, v5}, Lׅ/ih;->у(Z)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    instance-of v4, v3, Lׅ/ui0;

    .line 78
    .line 79
    if-eqz v4, :cond_3

    .line 80
    .line 81
    move-object v4, v3

    .line 82
    check-cast v4, Lׅ/ui0;

    .line 83
    .line 84
    move-object v5, v3

    .line 85
    check-cast v5, Lׅ/ui0;

    .line 86
    .line 87
    iget-object v5, v5, Lׅ/ui0;->А:Ljava/lang/String;

    .line 88
    .line 89
    const-wide/16 v6, 0x0

    .line 90
    .line 91
    invoke-interface {p1, v5, v6, v7}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 92
    .line 93
    .line 94
    move-result-wide v5

    .line 95
    invoke-virtual {v4, v5, v6}, Lׅ/zn0;->у(J)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    instance-of v4, v3, Lׅ/ri0;

    .line 100
    .line 101
    if-eqz v4, :cond_4

    .line 102
    .line 103
    move-object v4, v3

    .line 104
    check-cast v4, Lׅ/ri0;

    .line 105
    .line 106
    move-object v5, v3

    .line 107
    check-cast v5, Lׅ/ri0;

    .line 108
    .line 109
    iget-object v5, v5, Lׅ/ri0;->A:Ljava/lang/String;

    .line 110
    .line 111
    move-object v6, v3

    .line 112
    check-cast v6, Lׅ/ri0;

    .line 113
    .line 114
    iget v6, v6, Lׅ/t50;->B:F

    .line 115
    .line 116
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    invoke-virtual {v4, v5}, Lׅ/t50;->у(F)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_4
    instance-of v4, v3, Lׅ/wi0;

    .line 125
    .line 126
    if-eqz v4, :cond_0

    .line 127
    .line 128
    move-object v4, v3

    .line 129
    check-cast v4, Lׅ/wi0;

    .line 130
    .line 131
    move-object v5, v3

    .line 132
    check-cast v5, Lׅ/wi0;

    .line 133
    .line 134
    iget-object v5, v5, Lׅ/wi0;->A:Ljava/lang/String;

    .line 135
    .line 136
    move-object v6, v3

    .line 137
    check-cast v6, Lׅ/wi0;

    .line 138
    .line 139
    iget-object v6, v6, Lׅ/fy1;->B:Ljava/lang/String;

    .line 140
    .line 141
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {v4, v5}, Lׅ/fy1;->у(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :goto_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    const-string v6, "pref="

    .line 152
    .line 153
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    const-string v5, "FastStaticPrefs"

    .line 164
    .line 165
    invoke-static {v5, v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 166
    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    new-instance v0, Lkotlin/Pair;

    .line 175
    .line 176
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    return-object v0
.end method

.method public final p(ILjava/lang/String;)Lׅ/ti0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ti0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2, p1}, Lׅ/ti0;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v0, " name="

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/y40;->В:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, " file="

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lׅ/y40;->X:Ljava/io/File;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public x(I)Lׅ/u81;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final y()Lׅ/s50;
    .locals 4

    .line 1
    new-instance v0, Lׅ/s50;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    const/high16 v3, -0x40800000    # -1.0f

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lׅ/t50;-><init>(Lׅ/k30;Lׅ/x40;F)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final А()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 2
    .line 3
    iget v1, v0, Lׅ/k30;->В:I

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    if-ge v5, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    add-int/lit8 v5, v5, 0x1

    .line 20
    .line 21
    check-cast v6, Lׅ/ce;

    .line 22
    .line 23
    invoke-virtual {v6}, Lׅ/ce;->y()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget v0, v0, Lׅ/k30;->В:I

    .line 28
    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :cond_1
    return v4
.end method

.method public final К(Z)Ljava/util/LinkedHashMap;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    check-cast v4, Lׅ/ce;

    .line 22
    .line 23
    instance-of v5, v4, Lׅ/vi0;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {v4}, Lׅ/ce;->x()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    :cond_1
    check-cast v4, Lׅ/vi0;

    .line 36
    .line 37
    invoke-interface {v4}, Lׅ/vi0;->getKey()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return-object v0
.end method

.method public final Н()Lׅ/pg0;
    .locals 4

    .line 1
    new-instance v0, Lׅ/pg0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lׅ/qg0;-><init>(Lׅ/k30;Lׅ/x40;I)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final Р()Lׅ/yn0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/yn0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lׅ/zn0;-><init>(Lׅ/k30;Lׅ/x40;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final С(Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 4
    .line 5
    new-instance v0, Lׅ/w40;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lׅ/w40;-><init>(Lׅ/y40;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object p1, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 16
    .line 17
    new-instance v0, Lׅ/w40;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, p0, v1}, Lׅ/w40;-><init>(Lׅ/y40;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final р(I)Lׅ/pg0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/pg0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lׅ/qg0;-><init>(Lׅ/k30;Lׅ/x40;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final с(Ljava/lang/String;F)Lׅ/zu1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/zu1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y40;->А:Lׅ/k30;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/y40;->x:Lׅ/x40;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/zu1;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;F)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final х(Lj$/util/concurrent/ConcurrentHashMap;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/ce;

    .line 17
    .line 18
    instance-of v4, v3, Lׅ/cv1;

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    move-object v4, v3

    .line 23
    check-cast v4, Lׅ/vi0;

    .line 24
    .line 25
    invoke-interface {v4}, Lׅ/vi0;->getKey()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {p1, v5, v3}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lׅ/k3;

    .line 34
    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    invoke-interface {v4}, Lׅ/vi0;->getKey()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "FAIL key exists="

    .line 42
    .line 43
    invoke-static {v4, v3}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const-string v4, "FastStaticPrefs"

    .line 48
    .line 49
    invoke-static {v4, v3}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    return-void
.end method
