.class public final Lh4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:LC3/K;

.field public b:LZ3/p;

.field public c:I

.field public d:I

.field public e:I

.field public f:J

.field public g:Li4/b;

.field public h:LZ3/j;

.field public i:LZ3/K;

.field public j:Lt4/g;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lh4/b;->a:LC3/K;

    .line 11
    .line 12
    const-wide/16 v0, -0x1

    .line 13
    .line 14
    iput-wide v0, p0, Lh4/b;->f:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh4/b;->b:LZ3/p;

    .line 2
    .line 3
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LZ3/j;

    .line 2
    .line 3
    iget-object v0, p0, Lh4/b;->a:LC3/K;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-virtual {v0, v1}, LC3/K;->K(I)V

    .line 7
    .line 8
    .line 9
    iget-object v2, v0, LC3/K;->a:[B

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {p1, v2, v3, v1, v3}, LZ3/j;->peekFully([BIIZ)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, LC3/K;->H()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const v4, 0xffd8

    .line 20
    .line 21
    .line 22
    if-eq v2, v4, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    invoke-virtual {v0, v1}, LC3/K;->K(I)V

    .line 26
    .line 27
    .line 28
    iget-object v2, v0, LC3/K;->a:[B

    .line 29
    .line 30
    invoke-virtual {p1, v2, v3, v1, v3}, LZ3/j;->peekFully([BIIZ)Z

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LC3/K;->H()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    iput v2, p0, Lh4/b;->d:I

    .line 38
    .line 39
    const v4, 0xffda

    .line 40
    .line 41
    .line 42
    if-ne v2, v4, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v0, v1}, LC3/K;->K(I)V

    .line 46
    .line 47
    .line 48
    iget-object v2, v0, LC3/K;->a:[B

    .line 49
    .line 50
    invoke-virtual {p1, v2, v3, v1, v3}, LZ3/j;->peekFully([BIIZ)Z

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, LC3/K;->H()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    sub-int/2addr v2, v1

    .line 58
    if-gez v2, :cond_2

    .line 59
    .line 60
    :goto_1
    return v3

    .line 61
    :cond_2
    iget v4, p0, Lh4/b;->d:I

    .line 62
    .line 63
    const v5, 0xffe1

    .line 64
    .line 65
    .line 66
    if-eq v4, v5, :cond_3

    .line 67
    .line 68
    invoke-virtual {p1, v2, v3}, LZ3/j;->c(IZ)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    invoke-virtual {v0, v2}, LC3/K;->K(I)V

    .line 73
    .line 74
    .line 75
    iget-object v4, v0, LC3/K;->a:[B

    .line 76
    .line 77
    invoke-virtual {p1, v4, v3, v2, v3}, LZ3/j;->peekFully([BIIZ)Z

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, LC3/K;->v()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const-string v4, "http://ns.adobe.com/xap/1.0/"

    .line 85
    .line 86
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-nez v2, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-virtual {v0}, LC3/K;->v()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    if-nez v2, :cond_5

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    sget-object v4, Lh4/d;->a:[Ljava/lang/String;

    .line 101
    .line 102
    move v5, v3

    .line 103
    :goto_2
    const/4 v6, 0x4

    .line 104
    if-ge v5, v6, :cond_0

    .line 105
    .line 106
    aget-object v6, v4, v5

    .line 107
    .line 108
    new-instance v7, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v6, "=\"1\""

    .line 117
    .line 118
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_6

    .line 130
    .line 131
    const/4 p0, 0x1

    .line 132
    return p0

    .line 133
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 134
    .line 135
    goto :goto_2
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, -0x1

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    iget v6, v0, Lh4/b;->c:I

    .line 11
    .line 12
    const/4 v7, 0x2

    .line 13
    const-wide/16 v8, -0x1

    .line 14
    .line 15
    iget-object v10, v0, Lh4/b;->a:LC3/K;

    .line 16
    .line 17
    const/4 v11, 0x4

    .line 18
    if-eqz v6, :cond_19

    .line 19
    .line 20
    if-eq v6, v4, :cond_18

    .line 21
    .line 22
    if-eq v6, v7, :cond_a

    .line 23
    .line 24
    const/4 v7, 0x5

    .line 25
    if-eq v6, v11, :cond_5

    .line 26
    .line 27
    if-eq v6, v7, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x6

    .line 30
    if-ne v6, v0, :cond_0

    .line 31
    .line 32
    return v3

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :cond_1
    iget-object v3, v0, Lh4/b;->i:LZ3/K;

    .line 40
    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    iget-object v3, v0, Lh4/b;->h:LZ3/j;

    .line 44
    .line 45
    if-eq v1, v3, :cond_3

    .line 46
    .line 47
    :cond_2
    check-cast v1, LZ3/j;

    .line 48
    .line 49
    iput-object v1, v0, Lh4/b;->h:LZ3/j;

    .line 50
    .line 51
    new-instance v3, LZ3/K;

    .line 52
    .line 53
    iget-wide v5, v0, Lh4/b;->f:J

    .line 54
    .line 55
    invoke-direct {v3, v1, v5, v6}, LZ3/K;-><init>(LZ3/j;J)V

    .line 56
    .line 57
    .line 58
    iput-object v3, v0, Lh4/b;->i:LZ3/K;

    .line 59
    .line 60
    :cond_3
    iget-object v1, v0, Lh4/b;->j:Lt4/g;

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iget-object v3, v0, Lh4/b;->i:LZ3/K;

    .line 66
    .line 67
    invoke-virtual {v1, v3, v2}, Lt4/g;->c(LZ3/o;LZ3/E;)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-ne v1, v4, :cond_4

    .line 72
    .line 73
    iget-wide v3, v2, LZ3/E;->a:J

    .line 74
    .line 75
    iget-wide v5, v0, Lh4/b;->f:J

    .line 76
    .line 77
    add-long/2addr v3, v5

    .line 78
    iput-wide v3, v2, LZ3/E;->a:J

    .line 79
    .line 80
    :cond_4
    return v1

    .line 81
    :cond_5
    move-object v3, v1

    .line 82
    check-cast v3, LZ3/j;

    .line 83
    .line 84
    iget-wide v8, v3, LZ3/j;->d:J

    .line 85
    .line 86
    iget-wide v12, v0, Lh4/b;->f:J

    .line 87
    .line 88
    cmp-long v3, v8, v12

    .line 89
    .line 90
    if-eqz v3, :cond_6

    .line 91
    .line 92
    iput-wide v12, v2, LZ3/E;->a:J

    .line 93
    .line 94
    return v4

    .line 95
    :cond_6
    iget-object v2, v10, LC3/K;->a:[B

    .line 96
    .line 97
    check-cast v1, LZ3/j;

    .line 98
    .line 99
    invoke-virtual {v1, v2, v5, v4, v4}, LZ3/j;->peekFully([BIIZ)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-nez v2, :cond_7

    .line 104
    .line 105
    invoke-virtual {v0}, Lh4/b;->f()V

    .line 106
    .line 107
    .line 108
    return v5

    .line 109
    :cond_7
    iput v5, v1, LZ3/j;->f:I

    .line 110
    .line 111
    iget-object v2, v0, Lh4/b;->j:Lt4/g;

    .line 112
    .line 113
    if-nez v2, :cond_8

    .line 114
    .line 115
    new-instance v2, Lt4/g;

    .line 116
    .line 117
    sget-object v3, Lw4/n$a;->a:Lw4/n$a$a;

    .line 118
    .line 119
    const/16 v6, 0x8

    .line 120
    .line 121
    invoke-direct {v2, v3, v6}, Lt4/g;-><init>(Lw4/n$a;I)V

    .line 122
    .line 123
    .line 124
    iput-object v2, v0, Lh4/b;->j:Lt4/g;

    .line 125
    .line 126
    :cond_8
    new-instance v2, LZ3/K;

    .line 127
    .line 128
    iget-wide v8, v0, Lh4/b;->f:J

    .line 129
    .line 130
    invoke-direct {v2, v1, v8, v9}, LZ3/K;-><init>(LZ3/j;J)V

    .line 131
    .line 132
    .line 133
    iput-object v2, v0, Lh4/b;->i:LZ3/K;

    .line 134
    .line 135
    iget-object v1, v0, Lh4/b;->j:Lt4/g;

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Lt4/g;->b(LZ3/o;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_9

    .line 142
    .line 143
    iget-object v1, v0, Lh4/b;->j:Lt4/g;

    .line 144
    .line 145
    new-instance v2, LZ3/L;

    .line 146
    .line 147
    iget-wide v8, v0, Lh4/b;->f:J

    .line 148
    .line 149
    iget-object v3, v0, Lh4/b;->b:LZ3/p;

    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    invoke-direct {v2, v8, v9, v3}, LZ3/L;-><init>(JLZ3/p;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1, v2}, Lt4/g;->a(LZ3/p;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, v0, Lh4/b;->g:Li4/b;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    iget-object v2, v0, Lh4/b;->b:LZ3/p;

    .line 166
    .line 167
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    const/16 v3, 0x400

    .line 171
    .line 172
    invoke-interface {v2, v3, v11}, LZ3/p;->track(II)LZ3/M;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    new-instance v3, Lz3/r$a;

    .line 177
    .line 178
    invoke-direct {v3}, Lz3/r$a;-><init>()V

    .line 179
    .line 180
    .line 181
    const-string v6, "image/jpeg"

    .line 182
    .line 183
    invoke-static {v6}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    iput-object v6, v3, Lz3/r$a;->m:Ljava/lang/String;

    .line 188
    .line 189
    new-instance v6, Lz3/z;

    .line 190
    .line 191
    new-array v4, v4, [Lz3/z$a;

    .line 192
    .line 193
    aput-object v1, v4, v5

    .line 194
    .line 195
    invoke-direct {v6, v4}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 196
    .line 197
    .line 198
    iput-object v6, v3, Lz3/r$a;->k:Lz3/z;

    .line 199
    .line 200
    invoke-static {v3, v2}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 201
    .line 202
    .line 203
    iput v7, v0, Lh4/b;->c:I

    .line 204
    .line 205
    return v5

    .line 206
    :cond_9
    invoke-virtual {v0}, Lh4/b;->f()V

    .line 207
    .line 208
    .line 209
    return v5

    .line 210
    :cond_a
    iget v2, v0, Lh4/b;->d:I

    .line 211
    .line 212
    const v6, 0xffe1

    .line 213
    .line 214
    .line 215
    if-ne v2, v6, :cond_16

    .line 216
    .line 217
    new-instance v2, LC3/K;

    .line 218
    .line 219
    iget v6, v0, Lh4/b;->e:I

    .line 220
    .line 221
    invoke-direct {v2, v6}, LC3/K;-><init>(I)V

    .line 222
    .line 223
    .line 224
    iget-object v6, v2, LC3/K;->a:[B

    .line 225
    .line 226
    iget v10, v0, Lh4/b;->e:I

    .line 227
    .line 228
    move-object v11, v1

    .line 229
    check-cast v11, LZ3/j;

    .line 230
    .line 231
    invoke-virtual {v11, v6, v5, v10, v5}, LZ3/j;->readFully([BIIZ)Z

    .line 232
    .line 233
    .line 234
    iget-object v6, v0, Lh4/b;->g:Li4/b;

    .line 235
    .line 236
    if-nez v6, :cond_17

    .line 237
    .line 238
    const-string v6, "http://ns.adobe.com/xap/1.0/"

    .line 239
    .line 240
    invoke-virtual {v2}, LC3/K;->v()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v10

    .line 244
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-eqz v6, :cond_17

    .line 249
    .line 250
    invoke-virtual {v2}, LC3/K;->v()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    if-eqz v2, :cond_17

    .line 255
    .line 256
    check-cast v1, LZ3/j;

    .line 257
    .line 258
    iget-wide v10, v1, LZ3/j;->c:J

    .line 259
    .line 260
    cmp-long v1, v10, v8

    .line 261
    .line 262
    if-nez v1, :cond_c

    .line 263
    .line 264
    :cond_b
    :goto_0
    const/4 v6, 0x0

    .line 265
    goto/16 :goto_7

    .line 266
    .line 267
    :cond_c
    :try_start_0
    invoke-static {v2}, Lh4/d;->a(Ljava/lang/String;)Lh4/c;

    .line 268
    .line 269
    .line 270
    move-result-object v1
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lz3/B; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 271
    goto :goto_1

    .line 272
    :catch_0
    const-string v1, "Ignoring unexpected XMP metadata"

    .line 273
    .line 274
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    const/4 v1, 0x0

    .line 278
    :goto_1
    if-nez v1, :cond_d

    .line 279
    .line 280
    goto :goto_0

    .line 281
    :cond_d
    iget-object v2, v1, Lh4/c;->b:LUf/l0;

    .line 282
    .line 283
    iget v12, v2, LUf/l0;->d:I

    .line 284
    .line 285
    if-ge v12, v7, :cond_e

    .line 286
    .line 287
    goto :goto_0

    .line 288
    :cond_e
    sub-int/2addr v12, v4

    .line 289
    move-wide v14, v8

    .line 290
    move-wide/from16 v16, v14

    .line 291
    .line 292
    move-wide/from16 v20, v16

    .line 293
    .line 294
    move-wide/from16 v22, v20

    .line 295
    .line 296
    :goto_2
    if-ltz v12, :cond_14

    .line 297
    .line 298
    invoke-virtual {v2, v12}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    check-cast v7, Lh4/c$a;

    .line 303
    .line 304
    iget-object v13, v7, Lh4/c$a;->a:Ljava/lang/String;

    .line 305
    .line 306
    move/from16 v18, v3

    .line 307
    .line 308
    const-string v3, "video/mp4"

    .line 309
    .line 310
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    if-nez v3, :cond_10

    .line 315
    .line 316
    const-string v3, "video/quicktime"

    .line 317
    .line 318
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-eqz v3, :cond_f

    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_f
    move v3, v5

    .line 326
    goto :goto_4

    .line 327
    :cond_10
    :goto_3
    move v3, v4

    .line 328
    :goto_4
    if-nez v12, :cond_11

    .line 329
    .line 330
    iget-wide v6, v7, Lh4/c$a;->c:J

    .line 331
    .line 332
    sub-long/2addr v10, v6

    .line 333
    const-wide/16 v6, 0x0

    .line 334
    .line 335
    :goto_5
    move-wide/from16 v24, v10

    .line 336
    .line 337
    move-wide v10, v6

    .line 338
    move-wide/from16 v6, v24

    .line 339
    .line 340
    goto :goto_6

    .line 341
    :cond_11
    iget-wide v6, v7, Lh4/c$a;->b:J

    .line 342
    .line 343
    sub-long v6, v10, v6

    .line 344
    .line 345
    goto :goto_5

    .line 346
    :goto_6
    if-eqz v3, :cond_12

    .line 347
    .line 348
    cmp-long v3, v10, v6

    .line 349
    .line 350
    if-eqz v3, :cond_12

    .line 351
    .line 352
    sub-long v22, v6, v10

    .line 353
    .line 354
    move-wide/from16 v20, v10

    .line 355
    .line 356
    :cond_12
    if-nez v12, :cond_13

    .line 357
    .line 358
    move-wide/from16 v16, v6

    .line 359
    .line 360
    move-wide v14, v10

    .line 361
    :cond_13
    add-int/lit8 v12, v12, -0x1

    .line 362
    .line 363
    move/from16 v3, v18

    .line 364
    .line 365
    goto :goto_2

    .line 366
    :cond_14
    cmp-long v2, v20, v8

    .line 367
    .line 368
    if-eqz v2, :cond_b

    .line 369
    .line 370
    cmp-long v2, v22, v8

    .line 371
    .line 372
    if-eqz v2, :cond_b

    .line 373
    .line 374
    cmp-long v2, v14, v8

    .line 375
    .line 376
    if-eqz v2, :cond_b

    .line 377
    .line 378
    cmp-long v2, v16, v8

    .line 379
    .line 380
    if-nez v2, :cond_15

    .line 381
    .line 382
    goto :goto_0

    .line 383
    :cond_15
    new-instance v13, Li4/b;

    .line 384
    .line 385
    iget-wide v1, v1, Lh4/c;->a:J

    .line 386
    .line 387
    move-wide/from16 v18, v1

    .line 388
    .line 389
    invoke-direct/range {v13 .. v23}, Lo4/a;-><init>(JJJJJ)V

    .line 390
    .line 391
    .line 392
    move-object v6, v13

    .line 393
    :goto_7
    iput-object v6, v0, Lh4/b;->g:Li4/b;

    .line 394
    .line 395
    if-eqz v6, :cond_17

    .line 396
    .line 397
    iget-wide v1, v6, Lo4/a;->d:J

    .line 398
    .line 399
    iput-wide v1, v0, Lh4/b;->f:J

    .line 400
    .line 401
    goto :goto_8

    .line 402
    :cond_16
    iget v2, v0, Lh4/b;->e:I

    .line 403
    .line 404
    check-cast v1, LZ3/j;

    .line 405
    .line 406
    invoke-virtual {v1, v2, v5}, LZ3/j;->h(IZ)Z

    .line 407
    .line 408
    .line 409
    :cond_17
    :goto_8
    iput v5, v0, Lh4/b;->c:I

    .line 410
    .line 411
    goto :goto_9

    .line 412
    :cond_18
    check-cast v1, LZ3/j;

    .line 413
    .line 414
    invoke-virtual {v10, v7}, LC3/K;->K(I)V

    .line 415
    .line 416
    .line 417
    iget-object v2, v10, LC3/K;->a:[B

    .line 418
    .line 419
    invoke-virtual {v1, v2, v5, v7, v5}, LZ3/j;->peekFully([BIIZ)Z

    .line 420
    .line 421
    .line 422
    invoke-virtual {v10}, LC3/K;->H()I

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    sub-int/2addr v2, v7

    .line 427
    iput v2, v0, Lh4/b;->e:I

    .line 428
    .line 429
    invoke-virtual {v1, v7, v5}, LZ3/j;->h(IZ)Z

    .line 430
    .line 431
    .line 432
    iput v7, v0, Lh4/b;->c:I

    .line 433
    .line 434
    return v5

    .line 435
    :cond_19
    invoke-virtual {v10, v7}, LC3/K;->K(I)V

    .line 436
    .line 437
    .line 438
    iget-object v2, v10, LC3/K;->a:[B

    .line 439
    .line 440
    check-cast v1, LZ3/j;

    .line 441
    .line 442
    invoke-virtual {v1, v2, v5, v7, v5}, LZ3/j;->readFully([BIIZ)Z

    .line 443
    .line 444
    .line 445
    invoke-virtual {v10}, LC3/K;->H()I

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    iput v1, v0, Lh4/b;->d:I

    .line 450
    .line 451
    const v2, 0xffda

    .line 452
    .line 453
    .line 454
    if-ne v1, v2, :cond_1b

    .line 455
    .line 456
    iget-wide v1, v0, Lh4/b;->f:J

    .line 457
    .line 458
    cmp-long v1, v1, v8

    .line 459
    .line 460
    if-eqz v1, :cond_1a

    .line 461
    .line 462
    iput v11, v0, Lh4/b;->c:I

    .line 463
    .line 464
    return v5

    .line 465
    :cond_1a
    invoke-virtual {v0}, Lh4/b;->f()V

    .line 466
    .line 467
    .line 468
    return v5

    .line 469
    :cond_1b
    const v2, 0xffd0

    .line 470
    .line 471
    .line 472
    if-lt v1, v2, :cond_1c

    .line 473
    .line 474
    const v2, 0xffd9

    .line 475
    .line 476
    .line 477
    if-le v1, v2, :cond_1d

    .line 478
    .line 479
    :cond_1c
    const v2, 0xff01

    .line 480
    .line 481
    .line 482
    if-eq v1, v2, :cond_1d

    .line 483
    .line 484
    iput v4, v0, Lh4/b;->c:I

    .line 485
    .line 486
    :cond_1d
    :goto_9
    return v5
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object v0, p0, Lh4/b;->b:LZ3/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, LZ3/p;->endTracks()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lh4/b;->b:LZ3/p;

    .line 10
    .line 11
    new-instance v1, LZ3/F$b;

    .line 12
    .line 13
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2, v3}, LZ3/F$b;-><init>(J)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, LZ3/p;->b(LZ3/F;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x6

    .line 25
    iput v0, p0, Lh4/b;->c:I

    .line 26
    .line 27
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/b;->j:Lt4/g;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final seek(JJ)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lh4/b;->c:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lh4/b;->j:Lt4/g;

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget v0, p0, Lh4/b;->c:I

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Lh4/b;->j:Lt4/g;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1, p2, p3, p4}, Lt4/g;->seek(JJ)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method
