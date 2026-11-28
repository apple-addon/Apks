.class public final LU3/a;
.super LU3/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU3/a$a;,
        LU3/a$b;
    }
.end annotation


# instance fields
.field public final g:LV3/d;

.field public final h:J

.field public final i:J

.field public final j:J

.field public final k:I

.field public final l:I

.field public final m:F

.field public final n:F

.field public final o:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LU3/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public final p:LC3/Q;

.field public q:F

.field public r:I

.field public s:I

.field public t:J

.field public u:LS3/d;


# direct methods
.method public constructor <init>(Lz3/N;[ILV3/d;JJJLUf/E;)V
    .locals 1

    .line 1
    sget-object v0, LC3/j;->a:LC3/Q;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LU3/c;-><init>(Lz3/N;[I)V

    .line 4
    .line 5
    .line 6
    cmp-long p1, p8, p4

    .line 7
    .line 8
    if-gez p1, :cond_0

    .line 9
    .line 10
    const-string p1, "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs"

    .line 11
    .line 12
    invoke-static {p1}, LC3/x;->g(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    move-wide p8, p4

    .line 16
    :cond_0
    iput-object p3, p0, LU3/a;->g:LV3/d;

    .line 17
    .line 18
    const-wide/16 p1, 0x3e8

    .line 19
    .line 20
    mul-long/2addr p4, p1

    .line 21
    iput-wide p4, p0, LU3/a;->h:J

    .line 22
    .line 23
    mul-long/2addr p6, p1

    .line 24
    iput-wide p6, p0, LU3/a;->i:J

    .line 25
    .line 26
    mul-long/2addr p8, p1

    .line 27
    iput-wide p8, p0, LU3/a;->j:J

    .line 28
    .line 29
    const/16 p1, 0x4ff

    .line 30
    .line 31
    iput p1, p0, LU3/a;->k:I

    .line 32
    .line 33
    const/16 p1, 0x2cf

    .line 34
    .line 35
    iput p1, p0, LU3/a;->l:I

    .line 36
    .line 37
    const p1, 0x3f333333    # 0.7f

    .line 38
    .line 39
    .line 40
    iput p1, p0, LU3/a;->m:F

    .line 41
    .line 42
    const/high16 p1, 0x3f400000    # 0.75f

    .line 43
    .line 44
    iput p1, p0, LU3/a;->n:F

    .line 45
    .line 46
    invoke-static {p10}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, LU3/a;->o:LUf/E;

    .line 51
    .line 52
    iput-object v0, p0, LU3/a;->p:LC3/Q;

    .line 53
    .line 54
    const/high16 p1, 0x3f800000    # 1.0f

    .line 55
    .line 56
    iput p1, p0, LU3/a;->q:F

    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    iput p1, p0, LU3/a;->s:I

    .line 60
    .line 61
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    iput-wide p1, p0, LU3/a;->t:J

    .line 67
    .line 68
    return-void
.end method

.method public static g(Ljava/util/ArrayList;[J)V
    .locals 7

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    move v3, v2

    .line 5
    :goto_0
    array-length v4, p1

    .line 6
    if-ge v3, v4, :cond_0

    .line 7
    .line 8
    aget-wide v4, p1, v3

    .line 9
    .line 10
    add-long/2addr v0, v4

    .line 11
    add-int/lit8 v3, v3, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    :goto_1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, LUf/E$a;

    .line 25
    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    new-instance v4, LU3/a$a;

    .line 30
    .line 31
    aget-wide v5, p1, v2

    .line 32
    .line 33
    invoke-direct {v4, v0, v1, v5, v6}, LU3/a$a;-><init>(JJ)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    return-void
.end method

.method public static i(Ljava/util/List;)J
    .locals 7

    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {p0}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LS3/d;

    .line 18
    .line 19
    iget-wide v3, p0, LS3/b;->g:J

    .line 20
    .line 21
    cmp-long v0, v3, v1

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-wide v5, p0, LS3/b;->h:J

    .line 26
    .line 27
    cmp-long p0, v5, v1

    .line 28
    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    sub-long/2addr v5, v3

    .line 32
    return-wide v5

    .line 33
    :cond_1
    :goto_0
    return-wide v1
.end method


# virtual methods
.method public final b(JJJLjava/util/List;[LS3/e;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJ",
            "Ljava/util/List<",
            "+",
            "LS3/d;",
            ">;[",
            "LS3/e;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p3

    .line 4
    .line 5
    move-wide/from16 v3, p5

    .line 6
    .line 7
    move-object/from16 v5, p8

    .line 8
    .line 9
    new-instance v6, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v7, "updateSelectedTrack() "

    .line 12
    .line 13
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v7, v0, LU3/c;->a:Lz3/N;

    .line 17
    .line 18
    iget-object v7, v7, Lz3/N;->b:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v7, " reason: "

    .line 24
    .line 25
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v7, v0, LU3/a;->s:I

    .line 29
    .line 30
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v7, " playbackPositionUs: "

    .line 34
    .line 35
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    move-wide/from16 v7, p1

    .line 39
    .line 40
    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v7, " bufferedDurationUs: "

    .line 44
    .line 45
    const-string v8, " availableDurationUs: "

    .line 46
    .line 47
    invoke-static {v6, v7, v1, v2, v8}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-static {v6}, LC3/x;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object v6, v0, LU3/a;->p:LC3/Q;

    .line 61
    .line 62
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 66
    .line 67
    .line 68
    move-result-wide v6

    .line 69
    iget v8, v0, LU3/a;->r:I

    .line 70
    .line 71
    array-length v9, v5

    .line 72
    const/4 v10, 0x0

    .line 73
    if-ge v8, v9, :cond_0

    .line 74
    .line 75
    aget-object v8, v5, v8

    .line 76
    .line 77
    invoke-interface {v8}, LS3/e;->next()Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_0

    .line 82
    .line 83
    iget v8, v0, LU3/a;->r:I

    .line 84
    .line 85
    aget-object v5, v5, v8

    .line 86
    .line 87
    invoke-interface {v5}, LS3/e;->getChunkEndTimeUs()J

    .line 88
    .line 89
    .line 90
    move-result-wide v8

    .line 91
    invoke-interface {v5}, LS3/e;->getChunkStartTimeUs()J

    .line 92
    .line 93
    .line 94
    move-result-wide v11

    .line 95
    :goto_0
    sub-long/2addr v8, v11

    .line 96
    goto :goto_2

    .line 97
    :cond_0
    array-length v8, v5

    .line 98
    move v9, v10

    .line 99
    :goto_1
    if-ge v9, v8, :cond_2

    .line 100
    .line 101
    aget-object v11, v5, v9

    .line 102
    .line 103
    invoke-interface {v11}, LS3/e;->next()Z

    .line 104
    .line 105
    .line 106
    move-result v12

    .line 107
    if-eqz v12, :cond_1

    .line 108
    .line 109
    invoke-interface {v11}, LS3/e;->getChunkEndTimeUs()J

    .line 110
    .line 111
    .line 112
    move-result-wide v8

    .line 113
    invoke-interface {v11}, LS3/e;->getChunkStartTimeUs()J

    .line 114
    .line 115
    .line 116
    move-result-wide v11

    .line 117
    goto :goto_0

    .line 118
    :cond_1
    add-int/lit8 v9, v9, 0x1

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_2
    invoke-static/range {p7 .. p7}, LU3/a;->i(Ljava/util/List;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v8

    .line 125
    :goto_2
    iget v5, v0, LU3/a;->s:I

    .line 126
    .line 127
    iget-object v11, v0, LU3/c;->d:[Lz3/r;

    .line 128
    .line 129
    const-string v12, " "

    .line 130
    .line 131
    if-nez v5, :cond_3

    .line 132
    .line 133
    const/4 v1, 0x1

    .line 134
    iput v1, v0, LU3/a;->s:I

    .line 135
    .line 136
    invoke-virtual {v0, v6, v7, v8, v9}, LU3/a;->h(JJ)I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    iput v1, v0, LU3/a;->r:I

    .line 141
    .line 142
    new-instance v1, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    const-string v2, "updateSelectedTrack() selectedIndex: "

    .line 145
    .line 146
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget v2, v0, LU3/a;->r:I

    .line 150
    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    iget v0, v0, LU3/a;->r:I

    .line 158
    .line 159
    aget-object v0, v11, v0

    .line 160
    .line 161
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :cond_3
    iget v13, v0, LU3/a;->r:I

    .line 173
    .line 174
    invoke-interface/range {p7 .. p7}, Ljava/util/List;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result v14

    .line 178
    if-eqz v14, :cond_5

    .line 179
    .line 180
    :cond_4
    const/4 v10, -0x1

    .line 181
    :goto_3
    const/4 v14, -0x1

    .line 182
    goto :goto_5

    .line 183
    :cond_5
    invoke-static/range {p7 .. p7}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v14

    .line 187
    check-cast v14, LS3/d;

    .line 188
    .line 189
    iget-object v14, v14, LS3/b;->d:Lz3/r;

    .line 190
    .line 191
    :goto_4
    iget v15, v0, LU3/c;->b:I

    .line 192
    .line 193
    if-ge v10, v15, :cond_4

    .line 194
    .line 195
    aget-object v15, v11, v10

    .line 196
    .line 197
    if-ne v15, v14, :cond_6

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_6
    add-int/lit8 v10, v10, 0x1

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :goto_5
    if-eq v10, v14, :cond_7

    .line 204
    .line 205
    invoke-static/range {p7 .. p7}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    check-cast v5, LS3/d;

    .line 210
    .line 211
    iget v5, v5, LS3/b;->e:I

    .line 212
    .line 213
    move v13, v10

    .line 214
    :cond_7
    invoke-virtual {v0, v6, v7, v8, v9}, LU3/a;->h(JJ)I

    .line 215
    .line 216
    .line 217
    move-result v10

    .line 218
    if-eq v10, v13, :cond_b

    .line 219
    .line 220
    invoke-virtual {v0, v13, v6, v7}, LU3/c;->a(IJ)Z

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    if-nez v6, :cond_b

    .line 225
    .line 226
    aget-object v6, v11, v13

    .line 227
    .line 228
    aget-object v7, v11, v10

    .line 229
    .line 230
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    cmp-long v16, v3, v14

    .line 236
    .line 237
    move-wide/from16 p1, v14

    .line 238
    .line 239
    iget-wide v14, v0, LU3/a;->h:J

    .line 240
    .line 241
    if-nez v16, :cond_8

    .line 242
    .line 243
    goto :goto_6

    .line 244
    :cond_8
    cmp-long v16, v8, p1

    .line 245
    .line 246
    if-eqz v16, :cond_9

    .line 247
    .line 248
    sub-long/2addr v3, v8

    .line 249
    :cond_9
    long-to-float v3, v3

    .line 250
    iget v4, v0, LU3/a;->n:F

    .line 251
    .line 252
    mul-float/2addr v3, v4

    .line 253
    float-to-long v3, v3

    .line 254
    invoke-static {v3, v4, v14, v15}, Ljava/lang/Math;->min(JJ)J

    .line 255
    .line 256
    .line 257
    move-result-wide v14

    .line 258
    :goto_6
    iget v3, v7, Lz3/r;->j:I

    .line 259
    .line 260
    iget v4, v6, Lz3/r;->j:I

    .line 261
    .line 262
    if-le v3, v4, :cond_a

    .line 263
    .line 264
    cmp-long v6, v1, v14

    .line 265
    .line 266
    if-gez v6, :cond_a

    .line 267
    .line 268
    goto :goto_7

    .line 269
    :cond_a
    if-ge v3, v4, :cond_b

    .line 270
    .line 271
    iget-wide v3, v0, LU3/a;->i:J

    .line 272
    .line 273
    cmp-long v1, v1, v3

    .line 274
    .line 275
    if-ltz v1, :cond_b

    .line 276
    .line 277
    :goto_7
    move v10, v13

    .line 278
    :cond_b
    const/4 v1, 0x3

    .line 279
    if-ne v10, v13, :cond_c

    .line 280
    .line 281
    goto :goto_8

    .line 282
    :cond_c
    move v5, v1

    .line 283
    :goto_8
    iput v5, v0, LU3/a;->s:I

    .line 284
    .line 285
    iput v10, v0, LU3/a;->r:I

    .line 286
    .line 287
    if-ne v5, v1, :cond_d

    .line 288
    .line 289
    if-eq v10, v13, :cond_d

    .line 290
    .line 291
    const-string v0, "updateSelectedTrack() SELECTION_REASON_ADAPTIVE newSelectedIndex: "

    .line 292
    .line 293
    invoke-static {v10, v0, v12}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    aget-object v1, v11, v10

    .line 298
    .line 299
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    :cond_d
    return-void
.end method

.method public final disable()V
    .locals 1

    .line 1
    const-string v0, "disable()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LU3/a;->u:LS3/d;

    .line 8
    .line 9
    return-void
.end method

.method public final enable()V
    .locals 2

    .line 1
    const-string v0, "enable()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, LU3/a;->t:J

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, LU3/a;->u:LS3/d;

    .line 15
    .line 16
    return-void
.end method

.method public final evaluateQueueSize(JLjava/util/List;)I
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "LS3/d;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU3/a;->p:LC3/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-wide v2, p0, LU3/a;->t:J

    .line 11
    .line 12
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    cmp-long v4, v2, v4

    .line 18
    .line 19
    if-eqz v4, :cond_1

    .line 20
    .line 21
    sub-long v2, v0, v2

    .line 22
    .line 23
    const-wide/16 v4, 0x3e8

    .line 24
    .line 25
    cmp-long v2, v2, v4

    .line 26
    .line 27
    if-gez v2, :cond_1

    .line 28
    .line 29
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    invoke-static {p3}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LS3/d;

    .line 40
    .line 41
    iget-object v3, p0, LU3/a;->u:LS3/d;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    return p0

    .line 55
    :cond_1
    :goto_0
    iput-wide v0, p0, LU3/a;->t:J

    .line 56
    .line 57
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    invoke-static {p3}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, LS3/d;

    .line 70
    .line 71
    :goto_1
    iput-object v2, p0, LU3/a;->u:LS3/d;

    .line 72
    .line 73
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    const/4 v3, 0x0

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    return v3

    .line 81
    :cond_3
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    add-int/lit8 v4, v2, -0x1

    .line 86
    .line 87
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, LS3/d;

    .line 92
    .line 93
    iget-wide v4, v4, LS3/b;->g:J

    .line 94
    .line 95
    sub-long/2addr v4, p1

    .line 96
    iget v6, p0, LU3/a;->q:F

    .line 97
    .line 98
    invoke-static {v4, v5, v6}, LC3/d0;->B(JF)J

    .line 99
    .line 100
    .line 101
    move-result-wide v4

    .line 102
    iget-wide v6, p0, LU3/a;->j:J

    .line 103
    .line 104
    cmp-long v4, v4, v6

    .line 105
    .line 106
    if-gez v4, :cond_4

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    invoke-static {p3}, LU3/a;->i(Ljava/util/List;)J

    .line 110
    .line 111
    .line 112
    move-result-wide v4

    .line 113
    invoke-virtual {p0, v0, v1, v4, v5}, LU3/a;->h(JJ)I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iget-object v1, p0, LU3/c;->d:[Lz3/r;

    .line 118
    .line 119
    aget-object v0, v1, v0

    .line 120
    .line 121
    :goto_2
    if-ge v3, v2, :cond_6

    .line 122
    .line 123
    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, LS3/d;

    .line 128
    .line 129
    iget-object v4, v1, LS3/b;->d:Lz3/r;

    .line 130
    .line 131
    iget-wide v8, v1, LS3/b;->g:J

    .line 132
    .line 133
    sub-long/2addr v8, p1

    .line 134
    iget v1, p0, LU3/a;->q:F

    .line 135
    .line 136
    invoke-static {v8, v9, v1}, LC3/d0;->B(JF)J

    .line 137
    .line 138
    .line 139
    move-result-wide v8

    .line 140
    cmp-long v1, v8, v6

    .line 141
    .line 142
    if-ltz v1, :cond_5

    .line 143
    .line 144
    iget v1, v4, Lz3/r;->j:I

    .line 145
    .line 146
    iget v5, v0, Lz3/r;->j:I

    .line 147
    .line 148
    if-ge v1, v5, :cond_5

    .line 149
    .line 150
    const/4 v1, -0x1

    .line 151
    iget v5, v4, Lz3/r;->w:I

    .line 152
    .line 153
    if-eq v5, v1, :cond_5

    .line 154
    .line 155
    iget v8, p0, LU3/a;->l:I

    .line 156
    .line 157
    if-gt v5, v8, :cond_5

    .line 158
    .line 159
    iget v4, v4, Lz3/r;->v:I

    .line 160
    .line 161
    if-eq v4, v1, :cond_5

    .line 162
    .line 163
    iget v1, p0, LU3/a;->k:I

    .line 164
    .line 165
    if-gt v4, v1, :cond_5

    .line 166
    .line 167
    iget v1, v0, Lz3/r;->w:I

    .line 168
    .line 169
    if-ge v5, v1, :cond_5

    .line 170
    .line 171
    return v3

    .line 172
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_6
    :goto_3
    return v2
.end method

.method public final getSelectedIndex()I
    .locals 0

    .line 1
    iget p0, p0, LU3/a;->r:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSelectionData()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getSelectionReason()I
    .locals 0

    .line 1
    iget p0, p0, LU3/a;->s:I

    .line 2
    .line 3
    return p0
.end method

.method public final h(JJ)I
    .locals 9

    .line 1
    iget-object p3, p0, LU3/a;->g:LV3/d;

    .line 2
    .line 3
    invoke-interface {p3}, LV3/d;->getBitrateEstimate()J

    .line 4
    .line 5
    .line 6
    move-result-wide p3

    .line 7
    long-to-float p3, p3

    .line 8
    iget p4, p0, LU3/a;->m:F

    .line 9
    .line 10
    mul-float/2addr p3, p4

    .line 11
    float-to-long p3, p3

    .line 12
    long-to-float p3, p3

    .line 13
    iget p4, p0, LU3/a;->q:F

    .line 14
    .line 15
    div-float/2addr p3, p4

    .line 16
    float-to-long p3, p3

    .line 17
    iget-object v0, p0, LU3/a;->o:LUf/E;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const/4 v1, 0x1

    .line 27
    move v2, v1

    .line 28
    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    sub-int/2addr v3, v1

    .line 33
    if-ge v2, v3, :cond_1

    .line 34
    .line 35
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, LU3/a$a;

    .line 40
    .line 41
    iget-wide v3, v3, LU3/a$a;->a:J

    .line 42
    .line 43
    cmp-long v3, v3, p3

    .line 44
    .line 45
    if-gez v3, :cond_1

    .line 46
    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    add-int/lit8 v1, v2, -0x1

    .line 51
    .line 52
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, LU3/a$a;

    .line 57
    .line 58
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, LU3/a$a;

    .line 63
    .line 64
    iget-wide v2, v1, LU3/a$a;->a:J

    .line 65
    .line 66
    sub-long/2addr p3, v2

    .line 67
    long-to-float p3, p3

    .line 68
    iget-wide v4, v0, LU3/a$a;->a:J

    .line 69
    .line 70
    sub-long/2addr v4, v2

    .line 71
    long-to-float p4, v4

    .line 72
    div-float/2addr p3, p4

    .line 73
    iget-wide v2, v0, LU3/a$a;->b:J

    .line 74
    .line 75
    iget-wide v0, v1, LU3/a$a;->b:J

    .line 76
    .line 77
    sub-long/2addr v2, v0

    .line 78
    long-to-float p4, v2

    .line 79
    mul-float/2addr p3, p4

    .line 80
    float-to-long p3, p3

    .line 81
    add-long/2addr p3, v0

    .line 82
    :goto_1
    iget v0, p0, LU3/a;->r:I

    .line 83
    .line 84
    iget-object v1, p0, LU3/c;->d:[Lz3/r;

    .line 85
    .line 86
    aget-object v0, v1, v0

    .line 87
    .line 88
    iget-object v0, v0, Lz3/r;->U:Ljava/lang/String;

    .line 89
    .line 90
    const-wide/high16 v2, -0x8000000000000000L

    .line 91
    .line 92
    iget v4, p0, LU3/c;->b:I

    .line 93
    .line 94
    const/4 v5, 0x0

    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-nez v6, :cond_4

    .line 102
    .line 103
    move v6, v5

    .line 104
    :goto_2
    if-ge v6, v4, :cond_4

    .line 105
    .line 106
    cmp-long v7, p1, v2

    .line 107
    .line 108
    if-eqz v7, :cond_2

    .line 109
    .line 110
    invoke-virtual {p0, v6, p1, p2}, LU3/c;->a(IJ)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-nez v7, :cond_3

    .line 115
    .line 116
    :cond_2
    aget-object v7, v1, v6

    .line 117
    .line 118
    iget-object v8, v7, Lz3/r;->U:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v0, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 121
    .line 122
    .line 123
    move-result v8

    .line 124
    if-eqz v8, :cond_3

    .line 125
    .line 126
    iget v7, v7, Lz3/r;->j:I

    .line 127
    .line 128
    int-to-long v7, v7

    .line 129
    cmp-long v7, v7, p3

    .line 130
    .line 131
    if-gtz v7, :cond_3

    .line 132
    .line 133
    return v6

    .line 134
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_4
    move v0, v5

    .line 138
    :goto_3
    if-ge v5, v4, :cond_8

    .line 139
    .line 140
    cmp-long v6, p1, v2

    .line 141
    .line 142
    if-eqz v6, :cond_5

    .line 143
    .line 144
    invoke-virtual {p0, v5, p1, p2}, LU3/c;->a(IJ)Z

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    if-nez v6, :cond_7

    .line 149
    .line 150
    :cond_5
    aget-object v0, v1, v5

    .line 151
    .line 152
    iget v0, v0, Lz3/r;->j:I

    .line 153
    .line 154
    int-to-long v6, v0

    .line 155
    cmp-long v0, v6, p3

    .line 156
    .line 157
    if-gtz v0, :cond_6

    .line 158
    .line 159
    return v5

    .line 160
    :cond_6
    move v0, v5

    .line 161
    :cond_7
    add-int/lit8 v5, v5, 0x1

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_8
    return v0
.end method

.method public final onPlaybackSpeed(F)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "onPlaybackSpeed() playbackSpeed: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput p1, p0, LU3/a;->q:F

    .line 19
    .line 20
    return-void
.end method
