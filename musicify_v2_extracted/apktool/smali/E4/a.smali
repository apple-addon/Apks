.class public final LE4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw4/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE4/a$a;
    }
.end annotation


# static fields
.field public static final e:Lw4/c;


# instance fields
.field public final a:LC3/K;

.field public final b:LC3/K;

.field public final c:LE4/a$a;

.field public d:Ljava/util/zip/Inflater;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lw4/c;

    .line 2
    .line 3
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 4
    .line 5
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 6
    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    invoke-direct/range {v0 .. v5}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LE4/a;->e:Lw4/c;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    new-instance v1, LC3/K;

    .line 6
    .line 7
    invoke-direct {v1}, LC3/K;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, LE4/a;->a:LC3/K;

    .line 11
    .line 12
    new-instance v1, LC3/K;

    .line 13
    .line 14
    invoke-direct {v1}, LC3/K;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LE4/a;->b:LC3/K;

    .line 18
    .line 19
    new-instance v1, LE4/a$a;

    .line 20
    .line 21
    invoke-direct {v1}, LE4/a$a;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, LE4/a;->c:LE4/a$a;

    .line 25
    .line 26
    new-instance p0, Ljava/lang/String;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, [B

    .line 34
    .line 35
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 36
    .line 37
    invoke-direct {p0, p1, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget p1, LC3/d0;->a:I

    .line 45
    .line 46
    const-string p1, "\\r?\\n"

    .line 47
    .line 48
    const/4 v3, -0x1

    .line 49
    invoke-virtual {p0, p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    array-length p1, p0

    .line 54
    move v4, v2

    .line 55
    :goto_0
    if-ge v4, p1, :cond_3

    .line 56
    .line 57
    aget-object v5, p0, v4

    .line 58
    .line 59
    const-string v6, "palette: "

    .line 60
    .line 61
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-eqz v6, :cond_0

    .line 66
    .line 67
    const/16 v6, 0x9

    .line 68
    .line 69
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    const-string v6, ","

    .line 74
    .line 75
    invoke-virtual {v5, v6, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    array-length v6, v5

    .line 80
    new-array v6, v6, [I

    .line 81
    .line 82
    iput-object v6, v1, LE4/a$a;->f:[I

    .line 83
    .line 84
    move v6, v2

    .line 85
    :goto_1
    array-length v7, v5

    .line 86
    if-ge v6, v7, :cond_2

    .line 87
    .line 88
    iget-object v7, v1, LE4/a$a;->f:[I

    .line 89
    .line 90
    aget-object v8, v5, v6

    .line 91
    .line 92
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    const/16 v9, 0x10

    .line 97
    .line 98
    :try_start_0
    invoke-static {v8, v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 99
    .line 100
    .line 101
    move-result v8
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    goto :goto_2

    .line 103
    :catch_0
    move-exception v8

    .line 104
    const-string v9, "Parsing color failed"

    .line 105
    .line 106
    invoke-static {v9, v8}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    move v8, v2

    .line 110
    :goto_2
    aput v8, v7, v6

    .line 111
    .line 112
    add-int/2addr v6, v0

    .line 113
    goto :goto_1

    .line 114
    :cond_0
    const-string v6, "size: "

    .line 115
    .line 116
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_2

    .line 121
    .line 122
    const/4 v6, 0x6

    .line 123
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    const-string v7, "x"

    .line 132
    .line 133
    invoke-virtual {v6, v7, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    array-length v7, v6

    .line 138
    const/4 v8, 0x2

    .line 139
    if-eq v7, v8, :cond_1

    .line 140
    .line 141
    new-instance v6, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    const-string v7, "Ignoring malformed IDX size line: \'"

    .line 144
    .line 145
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v5, "\'"

    .line 152
    .line 153
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    invoke-static {v5}, LC3/x;->g(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_1
    :try_start_1
    aget-object v5, v6, v2

    .line 165
    .line 166
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    iput v5, v1, LE4/a$a;->g:I

    .line 171
    .line 172
    aget-object v5, v6, v0

    .line 173
    .line 174
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    iput v5, v1, LE4/a$a;->h:I

    .line 179
    .line 180
    iput-boolean v0, v1, LE4/a$a;->d:Z
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :catch_1
    move-exception v5

    .line 184
    const-string v6, "Parsing IDX failed"

    .line 185
    .line 186
    invoke-static {v6, v5}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    :cond_2
    :goto_3
    add-int/2addr v4, v0

    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :cond_3
    return-void
.end method


# virtual methods
.method public final b([BIILw4/n$b;LC3/o;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    add-int v3, v1, p3

    .line 7
    .line 8
    iget-object v4, v0, LE4/a;->a:LC3/K;

    .line 9
    .line 10
    move-object/from16 v5, p1

    .line 11
    .line 12
    invoke-virtual {v4, v5, v3}, LC3/K;->L([BI)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v4, v1}, LC3/K;->N(I)V

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, LE4/a;->d:Ljava/util/zip/Inflater;

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    new-instance v1, Ljava/util/zip/Inflater;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/util/zip/Inflater;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v1, v0, LE4/a;->d:Ljava/util/zip/Inflater;

    .line 28
    .line 29
    :cond_0
    iget-object v1, v0, LE4/a;->d:Ljava/util/zip/Inflater;

    .line 30
    .line 31
    sget v3, LC3/d0;->a:I

    .line 32
    .line 33
    invoke-virtual {v4}, LC3/K;->a()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-lez v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {v4}, LC3/K;->j()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/16 v5, 0x78

    .line 44
    .line 45
    if-ne v3, v5, :cond_1

    .line 46
    .line 47
    iget-object v3, v0, LE4/a;->b:LC3/K;

    .line 48
    .line 49
    invoke-static {v4, v3, v1}, LC3/d0;->G(LC3/K;LC3/K;Ljava/util/zip/Inflater;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    iget-object v1, v3, LC3/K;->a:[B

    .line 56
    .line 57
    iget v3, v3, LC3/K;->c:I

    .line 58
    .line 59
    invoke-virtual {v4, v1, v3}, LC3/K;->L([BI)V

    .line 60
    .line 61
    .line 62
    :cond_1
    iget-object v0, v0, LE4/a;->c:LE4/a$a;

    .line 63
    .line 64
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    iput-wide v5, v0, LE4/a$a;->b:J

    .line 70
    .line 71
    iput-wide v5, v0, LE4/a$a;->c:J

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    iput-boolean v1, v0, LE4/a$a;->e:Z

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    iput-object v3, v0, LE4/a$a;->i:Landroid/graphics/Rect;

    .line 78
    .line 79
    const/4 v7, -0x1

    .line 80
    iput v7, v0, LE4/a$a;->j:I

    .line 81
    .line 82
    iput v7, v0, LE4/a$a;->k:I

    .line 83
    .line 84
    invoke-virtual {v4}, LC3/K;->a()I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    const/4 v9, 0x2

    .line 89
    if-lt v8, v9, :cond_16

    .line 90
    .line 91
    invoke-virtual {v4}, LC3/K;->H()I

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    if-eq v10, v8, :cond_2

    .line 96
    .line 97
    goto/16 :goto_10

    .line 98
    .line 99
    :cond_2
    iget-object v8, v0, LE4/a$a;->f:[I

    .line 100
    .line 101
    const/4 v10, 0x1

    .line 102
    if-nez v8, :cond_3

    .line 103
    .line 104
    const-string v2, "Skipping SPU (no palette)"

    .line 105
    .line 106
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    move-wide/from16 p0, v5

    .line 110
    .line 111
    goto/16 :goto_a

    .line 112
    .line 113
    :cond_3
    iget-boolean v8, v0, LE4/a$a;->d:Z

    .line 114
    .line 115
    if-nez v8, :cond_4

    .line 116
    .line 117
    const-string v2, "Skipping SPU (no plane)"

    .line 118
    .line 119
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    iget v8, v4, LC3/K;->b:I

    .line 124
    .line 125
    sub-int/2addr v8, v9

    .line 126
    invoke-virtual {v4}, LC3/K;->H()I

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    add-int/2addr v11, v8

    .line 131
    invoke-virtual {v4, v11}, LC3/K;->N(I)V

    .line 132
    .line 133
    .line 134
    :goto_1
    invoke-virtual {v4}, LC3/K;->a()I

    .line 135
    .line 136
    .line 137
    move-result v11

    .line 138
    if-ge v11, v2, :cond_5

    .line 139
    .line 140
    move v11, v1

    .line 141
    move/from16 p4, v2

    .line 142
    .line 143
    move-wide/from16 p0, v5

    .line 144
    .line 145
    goto/16 :goto_9

    .line 146
    .line 147
    :cond_5
    iget v11, v4, LC3/K;->b:I

    .line 148
    .line 149
    invoke-virtual {v4}, LC3/K;->H()I

    .line 150
    .line 151
    .line 152
    move-result v12

    .line 153
    mul-int/lit16 v12, v12, 0x2710

    .line 154
    .line 155
    invoke-virtual {v4}, LC3/K;->H()I

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    add-int/2addr v13, v8

    .line 160
    if-eq v13, v11, :cond_6

    .line 161
    .line 162
    iget v11, v4, LC3/K;->c:I

    .line 163
    .line 164
    if-ge v13, v11, :cond_6

    .line 165
    .line 166
    move v11, v10

    .line 167
    goto :goto_2

    .line 168
    :cond_6
    move v11, v1

    .line 169
    :goto_2
    if-eqz v11, :cond_7

    .line 170
    .line 171
    move v14, v13

    .line 172
    goto :goto_3

    .line 173
    :cond_7
    iget v14, v4, LC3/K;->c:I

    .line 174
    .line 175
    :goto_3
    move-wide/from16 p0, v5

    .line 176
    .line 177
    move v15, v10

    .line 178
    :goto_4
    iget v5, v4, LC3/K;->b:I

    .line 179
    .line 180
    if-ge v5, v14, :cond_e

    .line 181
    .line 182
    if-eqz v15, :cond_e

    .line 183
    .line 184
    int-to-long v5, v12

    .line 185
    invoke-virtual {v4}, LC3/K;->A()I

    .line 186
    .line 187
    .line 188
    move-result v15

    .line 189
    const/16 v3, 0xff

    .line 190
    .line 191
    if-eq v15, v3, :cond_d

    .line 192
    .line 193
    iget-object v3, v0, LE4/a$a;->a:[I

    .line 194
    .line 195
    const/16 v16, 0x3

    .line 196
    .line 197
    packed-switch v15, :pswitch_data_0

    .line 198
    .line 199
    .line 200
    const-string v3, "Unrecognized command: "

    .line 201
    .line 202
    invoke-static {v15, v3}, LA3/f;->f(ILjava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :goto_5
    move v15, v1

    .line 206
    move/from16 p4, v2

    .line 207
    .line 208
    goto/16 :goto_8

    .line 209
    .line 210
    :pswitch_0
    invoke-virtual {v4}, LC3/K;->a()I

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-ge v3, v2, :cond_8

    .line 215
    .line 216
    const-string v3, "Incomplete offsets command"

    .line 217
    .line 218
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_8
    invoke-virtual {v4}, LC3/K;->H()I

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    iput v3, v0, LE4/a$a;->j:I

    .line 227
    .line 228
    invoke-virtual {v4}, LC3/K;->H()I

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    iput v3, v0, LE4/a$a;->k:I

    .line 233
    .line 234
    :pswitch_1
    move/from16 p4, v2

    .line 235
    .line 236
    :goto_6
    move v15, v10

    .line 237
    goto/16 :goto_8

    .line 238
    .line 239
    :pswitch_2
    invoke-virtual {v4}, LC3/K;->a()I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    const/4 v5, 0x6

    .line 244
    if-ge v3, v5, :cond_9

    .line 245
    .line 246
    const-string v3, "Incomplete area command"

    .line 247
    .line 248
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_9
    invoke-virtual {v4}, LC3/K;->A()I

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    invoke-virtual {v4}, LC3/K;->A()I

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    invoke-virtual {v4}, LC3/K;->A()I

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    shl-int/2addr v3, v2

    .line 265
    shr-int/lit8 v15, v5, 0x4

    .line 266
    .line 267
    or-int/2addr v3, v15

    .line 268
    and-int/lit8 v5, v5, 0xf

    .line 269
    .line 270
    shl-int/lit8 v5, v5, 0x8

    .line 271
    .line 272
    or-int/2addr v5, v6

    .line 273
    invoke-virtual {v4}, LC3/K;->A()I

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    invoke-virtual {v4}, LC3/K;->A()I

    .line 278
    .line 279
    .line 280
    move-result v15

    .line 281
    invoke-virtual {v4}, LC3/K;->A()I

    .line 282
    .line 283
    .line 284
    move-result v16

    .line 285
    shl-int/2addr v6, v2

    .line 286
    shr-int/lit8 v17, v15, 0x4

    .line 287
    .line 288
    or-int v6, v6, v17

    .line 289
    .line 290
    and-int/lit8 v15, v15, 0xf

    .line 291
    .line 292
    shl-int/lit8 v15, v15, 0x8

    .line 293
    .line 294
    or-int v15, v15, v16

    .line 295
    .line 296
    move/from16 p4, v2

    .line 297
    .line 298
    new-instance v2, Landroid/graphics/Rect;

    .line 299
    .line 300
    add-int/2addr v5, v10

    .line 301
    add-int/2addr v15, v10

    .line 302
    invoke-direct {v2, v3, v6, v5, v15}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 303
    .line 304
    .line 305
    iput-object v2, v0, LE4/a$a;->i:Landroid/graphics/Rect;

    .line 306
    .line 307
    goto :goto_6

    .line 308
    :pswitch_3
    move/from16 p4, v2

    .line 309
    .line 310
    invoke-virtual {v4}, LC3/K;->a()I

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    if-ge v2, v9, :cond_a

    .line 315
    .line 316
    const-string v2, "Incomplete alpha command"

    .line 317
    .line 318
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :goto_7
    move v15, v1

    .line 322
    goto/16 :goto_8

    .line 323
    .line 324
    :cond_a
    iget-boolean v2, v0, LE4/a$a;->e:Z

    .line 325
    .line 326
    if-nez v2, :cond_b

    .line 327
    .line 328
    const-string v2, "Ignoring alpha command before color command"

    .line 329
    .line 330
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    goto :goto_7

    .line 334
    :cond_b
    invoke-virtual {v4}, LC3/K;->A()I

    .line 335
    .line 336
    .line 337
    move-result v2

    .line 338
    invoke-virtual {v4}, LC3/K;->A()I

    .line 339
    .line 340
    .line 341
    move-result v5

    .line 342
    aget v6, v3, v16

    .line 343
    .line 344
    shr-int/lit8 v15, v2, 0x4

    .line 345
    .line 346
    invoke-static {v6, v15}, LE4/a$a;->c(II)I

    .line 347
    .line 348
    .line 349
    move-result v6

    .line 350
    aput v6, v3, v16

    .line 351
    .line 352
    aget v6, v3, v9

    .line 353
    .line 354
    and-int/lit8 v2, v2, 0xf

    .line 355
    .line 356
    invoke-static {v6, v2}, LE4/a$a;->c(II)I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    aput v2, v3, v9

    .line 361
    .line 362
    aget v2, v3, v10

    .line 363
    .line 364
    shr-int/lit8 v6, v5, 0x4

    .line 365
    .line 366
    invoke-static {v2, v6}, LE4/a$a;->c(II)I

    .line 367
    .line 368
    .line 369
    move-result v2

    .line 370
    aput v2, v3, v10

    .line 371
    .line 372
    aget v2, v3, v1

    .line 373
    .line 374
    and-int/lit8 v5, v5, 0xf

    .line 375
    .line 376
    invoke-static {v2, v5}, LE4/a$a;->c(II)I

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    aput v2, v3, v1

    .line 381
    .line 382
    goto/16 :goto_6

    .line 383
    .line 384
    :pswitch_4
    move/from16 p4, v2

    .line 385
    .line 386
    invoke-virtual {v4}, LC3/K;->a()I

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    if-ge v2, v9, :cond_c

    .line 391
    .line 392
    const-string v2, "Incomplete color command"

    .line 393
    .line 394
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    goto :goto_7

    .line 398
    :cond_c
    invoke-virtual {v4}, LC3/K;->A()I

    .line 399
    .line 400
    .line 401
    move-result v2

    .line 402
    invoke-virtual {v4}, LC3/K;->A()I

    .line 403
    .line 404
    .line 405
    move-result v5

    .line 406
    iget-object v6, v0, LE4/a$a;->f:[I

    .line 407
    .line 408
    shr-int/lit8 v15, v2, 0x4

    .line 409
    .line 410
    invoke-static {v15, v6}, LE4/a$a;->a(I[I)I

    .line 411
    .line 412
    .line 413
    move-result v6

    .line 414
    aput v6, v3, v16

    .line 415
    .line 416
    iget-object v6, v0, LE4/a$a;->f:[I

    .line 417
    .line 418
    and-int/lit8 v2, v2, 0xf

    .line 419
    .line 420
    invoke-static {v2, v6}, LE4/a$a;->a(I[I)I

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    aput v2, v3, v9

    .line 425
    .line 426
    iget-object v2, v0, LE4/a$a;->f:[I

    .line 427
    .line 428
    shr-int/lit8 v6, v5, 0x4

    .line 429
    .line 430
    invoke-static {v6, v2}, LE4/a$a;->a(I[I)I

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    aput v2, v3, v10

    .line 435
    .line 436
    iget-object v2, v0, LE4/a$a;->f:[I

    .line 437
    .line 438
    and-int/lit8 v5, v5, 0xf

    .line 439
    .line 440
    invoke-static {v5, v2}, LE4/a$a;->a(I[I)I

    .line 441
    .line 442
    .line 443
    move-result v2

    .line 444
    aput v2, v3, v1

    .line 445
    .line 446
    iput-boolean v10, v0, LE4/a$a;->e:Z

    .line 447
    .line 448
    goto/16 :goto_6

    .line 449
    .line 450
    :pswitch_5
    move/from16 p4, v2

    .line 451
    .line 452
    iput-wide v5, v0, LE4/a$a;->c:J

    .line 453
    .line 454
    goto/16 :goto_6

    .line 455
    .line 456
    :pswitch_6
    move/from16 p4, v2

    .line 457
    .line 458
    iput-wide v5, v0, LE4/a$a;->b:J

    .line 459
    .line 460
    goto/16 :goto_6

    .line 461
    .line 462
    :cond_d
    move/from16 p4, v2

    .line 463
    .line 464
    goto/16 :goto_7

    .line 465
    .line 466
    :goto_8
    move/from16 v2, p4

    .line 467
    .line 468
    const/4 v3, 0x0

    .line 469
    goto/16 :goto_4

    .line 470
    .line 471
    :cond_e
    move/from16 p4, v2

    .line 472
    .line 473
    if-eqz v11, :cond_f

    .line 474
    .line 475
    invoke-virtual {v4, v13}, LC3/K;->N(I)V

    .line 476
    .line 477
    .line 478
    :cond_f
    :goto_9
    if-nez v11, :cond_15

    .line 479
    .line 480
    :goto_a
    iget-object v2, v0, LE4/a$a;->f:[I

    .line 481
    .line 482
    if-eqz v2, :cond_10

    .line 483
    .line 484
    iget-boolean v2, v0, LE4/a$a;->d:Z

    .line 485
    .line 486
    if-eqz v2, :cond_10

    .line 487
    .line 488
    iget-boolean v2, v0, LE4/a$a;->e:Z

    .line 489
    .line 490
    if-eqz v2, :cond_10

    .line 491
    .line 492
    iget-object v2, v0, LE4/a$a;->i:Landroid/graphics/Rect;

    .line 493
    .line 494
    if-eqz v2, :cond_10

    .line 495
    .line 496
    iget v3, v0, LE4/a$a;->j:I

    .line 497
    .line 498
    if-eq v3, v7, :cond_10

    .line 499
    .line 500
    iget v3, v0, LE4/a$a;->k:I

    .line 501
    .line 502
    if-eq v3, v7, :cond_10

    .line 503
    .line 504
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 505
    .line 506
    .line 507
    move-result v2

    .line 508
    if-lt v2, v9, :cond_10

    .line 509
    .line 510
    iget-object v2, v0, LE4/a$a;->i:Landroid/graphics/Rect;

    .line 511
    .line 512
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 513
    .line 514
    .line 515
    move-result v2

    .line 516
    if-ge v2, v9, :cond_11

    .line 517
    .line 518
    :cond_10
    const/4 v3, 0x0

    .line 519
    goto :goto_b

    .line 520
    :cond_11
    iget-object v2, v0, LE4/a$a;->i:Landroid/graphics/Rect;

    .line 521
    .line 522
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 523
    .line 524
    .line 525
    move-result v3

    .line 526
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 527
    .line 528
    .line 529
    move-result v5

    .line 530
    mul-int/2addr v5, v3

    .line 531
    new-array v3, v5, [I

    .line 532
    .line 533
    new-instance v5, LC3/I;

    .line 534
    .line 535
    invoke-direct {v5}, LC3/I;-><init>()V

    .line 536
    .line 537
    .line 538
    iget v6, v0, LE4/a$a;->j:I

    .line 539
    .line 540
    invoke-virtual {v4, v6}, LC3/K;->N(I)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v5, v4}, LC3/I;->k(LC3/K;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v0, v5, v10, v2, v3}, LE4/a$a;->b(LC3/I;ZLandroid/graphics/Rect;[I)V

    .line 547
    .line 548
    .line 549
    iget v6, v0, LE4/a$a;->k:I

    .line 550
    .line 551
    invoke-virtual {v4, v6}, LC3/K;->N(I)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v5, v4}, LC3/I;->k(LC3/K;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v0, v5, v1, v2, v3}, LE4/a$a;->b(LC3/I;ZLandroid/graphics/Rect;[I)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 561
    .line 562
    .line 563
    move-result v4

    .line 564
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 565
    .line 566
    .line 567
    move-result v5

    .line 568
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 569
    .line 570
    invoke-static {v3, v4, v5, v6}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 571
    .line 572
    .line 573
    move-result-object v3

    .line 574
    new-instance v4, LB3/a$a;

    .line 575
    .line 576
    invoke-direct {v4}, LB3/a$a;-><init>()V

    .line 577
    .line 578
    .line 579
    iput-object v3, v4, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 580
    .line 581
    const/4 v3, 0x0

    .line 582
    iput-object v3, v4, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 583
    .line 584
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 585
    .line 586
    int-to-float v3, v3

    .line 587
    iget v5, v0, LE4/a$a;->g:I

    .line 588
    .line 589
    int-to-float v5, v5

    .line 590
    div-float/2addr v3, v5

    .line 591
    iput v3, v4, LB3/a$a;->h:F

    .line 592
    .line 593
    iput v1, v4, LB3/a$a;->i:I

    .line 594
    .line 595
    iget v3, v2, Landroid/graphics/Rect;->top:I

    .line 596
    .line 597
    int-to-float v3, v3

    .line 598
    iget v5, v0, LE4/a$a;->h:I

    .line 599
    .line 600
    int-to-float v5, v5

    .line 601
    div-float/2addr v3, v5

    .line 602
    iput v3, v4, LB3/a$a;->e:F

    .line 603
    .line 604
    iput v1, v4, LB3/a$a;->f:I

    .line 605
    .line 606
    iput v1, v4, LB3/a$a;->g:I

    .line 607
    .line 608
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    int-to-float v1, v1

    .line 613
    iget v3, v0, LE4/a$a;->g:I

    .line 614
    .line 615
    int-to-float v3, v3

    .line 616
    div-float/2addr v1, v3

    .line 617
    iput v1, v4, LB3/a$a;->l:F

    .line 618
    .line 619
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 620
    .line 621
    .line 622
    move-result v1

    .line 623
    int-to-float v1, v1

    .line 624
    iget v2, v0, LE4/a$a;->h:I

    .line 625
    .line 626
    int-to-float v2, v2

    .line 627
    div-float/2addr v1, v2

    .line 628
    iput v1, v4, LB3/a$a;->m:F

    .line 629
    .line 630
    invoke-virtual {v4}, LB3/a$a;->a()LB3/a;

    .line 631
    .line 632
    .line 633
    move-result-object v3

    .line 634
    :goto_b
    iget-wide v1, v0, LE4/a$a;->c:J

    .line 635
    .line 636
    cmp-long v4, v1, p0

    .line 637
    .line 638
    if-eqz v4, :cond_13

    .line 639
    .line 640
    iget-wide v4, v0, LE4/a$a;->b:J

    .line 641
    .line 642
    cmp-long v6, v4, p0

    .line 643
    .line 644
    if-eqz v6, :cond_12

    .line 645
    .line 646
    cmp-long v6, v1, v4

    .line 647
    .line 648
    if-lez v6, :cond_12

    .line 649
    .line 650
    sub-long v5, v1, v4

    .line 651
    .line 652
    move-wide v11, v5

    .line 653
    goto :goto_c

    .line 654
    :cond_12
    move-wide v11, v1

    .line 655
    goto :goto_c

    .line 656
    :cond_13
    move-wide/from16 v11, p0

    .line 657
    .line 658
    :goto_c
    new-instance v7, Lw4/c;

    .line 659
    .line 660
    if-eqz v3, :cond_14

    .line 661
    .line 662
    invoke-static {v3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 663
    .line 664
    .line 665
    move-result-object v1

    .line 666
    :goto_d
    move-object v8, v1

    .line 667
    goto :goto_e

    .line 668
    :cond_14
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 669
    .line 670
    goto :goto_d

    .line 671
    :goto_e
    iget-wide v9, v0, LE4/a$a;->b:J

    .line 672
    .line 673
    invoke-direct/range {v7 .. v12}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 674
    .line 675
    .line 676
    :goto_f
    move-object/from16 v0, p5

    .line 677
    .line 678
    goto :goto_11

    .line 679
    :cond_15
    const/4 v3, 0x0

    .line 680
    move-wide/from16 v5, p0

    .line 681
    .line 682
    move/from16 v2, p4

    .line 683
    .line 684
    goto/16 :goto_1

    .line 685
    .line 686
    :cond_16
    :goto_10
    sget-object v7, LE4/a;->e:Lw4/c;

    .line 687
    .line 688
    goto :goto_f

    .line 689
    :goto_11
    invoke-interface {v0, v7}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 690
    .line 691
    .line 692
    return-void

    .line 693
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method
