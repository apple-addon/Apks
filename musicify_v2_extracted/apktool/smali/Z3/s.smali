.class public final LZ3/s;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ3/s$a;
    }
.end annotation


# direct methods
.method public static a(LC3/K;LZ3/v;ILZ3/s$a;)Z
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v2, 0xa

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget v4, v0, LC3/K;->b:I

    .line 9
    .line 10
    invoke-virtual {v0}, LC3/K;->C()J

    .line 11
    .line 12
    .line 13
    move-result-wide v5

    .line 14
    const/16 v7, 0x10

    .line 15
    .line 16
    ushr-long v7, v5, v7

    .line 17
    .line 18
    move/from16 v9, p2

    .line 19
    .line 20
    int-to-long v9, v9

    .line 21
    cmp-long v9, v7, v9

    .line 22
    .line 23
    const/4 v10, 0x0

    .line 24
    if-eqz v9, :cond_0

    .line 25
    .line 26
    goto/16 :goto_a

    .line 27
    .line 28
    :cond_0
    const-wide/16 v11, 0x1

    .line 29
    .line 30
    and-long/2addr v7, v11

    .line 31
    cmp-long v7, v7, v11

    .line 32
    .line 33
    if-nez v7, :cond_1

    .line 34
    .line 35
    move v7, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v7, v10

    .line 38
    :goto_0
    const/16 v8, 0xc

    .line 39
    .line 40
    shr-long v13, v5, v8

    .line 41
    .line 42
    const-wide/16 v15, 0xf

    .line 43
    .line 44
    and-long/2addr v13, v15

    .line 45
    long-to-int v9, v13

    .line 46
    const/16 v13, 0x8

    .line 47
    .line 48
    shr-long v13, v5, v13

    .line 49
    .line 50
    and-long/2addr v13, v15

    .line 51
    long-to-int v13, v13

    .line 52
    const/4 v14, 0x4

    .line 53
    shr-long v17, v5, v14

    .line 54
    .line 55
    and-long v14, v17, v15

    .line 56
    .line 57
    long-to-int v14, v14

    .line 58
    shr-long v15, v5, v3

    .line 59
    .line 60
    const-wide/16 v17, 0x7

    .line 61
    .line 62
    move/from16 v19, v3

    .line 63
    .line 64
    move/from16 v20, v4

    .line 65
    .line 66
    and-long v3, v15, v17

    .line 67
    .line 68
    long-to-int v3, v3

    .line 69
    and-long v4, v5, v11

    .line 70
    .line 71
    cmp-long v4, v4, v11

    .line 72
    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    move/from16 v4, v19

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    move v4, v10

    .line 79
    :goto_1
    const/4 v5, 0x2

    .line 80
    const/4 v6, 0x7

    .line 81
    if-gt v14, v6, :cond_3

    .line 82
    .line 83
    iget v11, v1, LZ3/v;->g:I

    .line 84
    .line 85
    add-int/lit8 v11, v11, -0x1

    .line 86
    .line 87
    if-ne v14, v11, :cond_14

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    if-gt v14, v2, :cond_14

    .line 91
    .line 92
    iget v11, v1, LZ3/v;->g:I

    .line 93
    .line 94
    if-ne v11, v5, :cond_14

    .line 95
    .line 96
    :goto_2
    if-nez v3, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    iget v11, v1, LZ3/v;->i:I

    .line 100
    .line 101
    if-ne v3, v11, :cond_14

    .line 102
    .line 103
    :goto_3
    if-nez v4, :cond_14

    .line 104
    .line 105
    :try_start_0
    invoke-virtual {v0}, LC3/K;->I()J

    .line 106
    .line 107
    .line 108
    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    if-eqz v7, :cond_5

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_5
    iget v7, v1, LZ3/v;->b:I

    .line 113
    .line 114
    int-to-long v11, v7

    .line 115
    mul-long/2addr v3, v11

    .line 116
    :goto_4
    iget-wide v11, v1, LZ3/v;->j:J

    .line 117
    .line 118
    const-wide/16 v14, 0x0

    .line 119
    .line 120
    cmp-long v7, v11, v14

    .line 121
    .line 122
    if-eqz v7, :cond_6

    .line 123
    .line 124
    cmp-long v7, v3, v11

    .line 125
    .line 126
    if-lez v7, :cond_6

    .line 127
    .line 128
    goto/16 :goto_a

    .line 129
    .line 130
    :cond_6
    move-object/from16 v7, p3

    .line 131
    .line 132
    iput-wide v3, v7, LZ3/s$a;->a:J

    .line 133
    .line 134
    invoke-static {v9, v0}, LZ3/s;->b(ILC3/K;)I

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    iget-wide v11, v1, LZ3/v;->j:J

    .line 139
    .line 140
    cmp-long v9, v11, v14

    .line 141
    .line 142
    if-eqz v9, :cond_8

    .line 143
    .line 144
    int-to-long v14, v7

    .line 145
    add-long/2addr v3, v14

    .line 146
    cmp-long v3, v3, v11

    .line 147
    .line 148
    if-ltz v3, :cond_7

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_7
    move v3, v10

    .line 152
    goto :goto_6

    .line 153
    :cond_8
    :goto_5
    move/from16 v3, v19

    .line 154
    .line 155
    :goto_6
    const/4 v4, -0x1

    .line 156
    if-eq v7, v4, :cond_14

    .line 157
    .line 158
    if-nez v3, :cond_9

    .line 159
    .line 160
    iget v3, v1, LZ3/v;->a:I

    .line 161
    .line 162
    if-lt v7, v3, :cond_14

    .line 163
    .line 164
    :cond_9
    iget v3, v1, LZ3/v;->b:I

    .line 165
    .line 166
    if-gt v7, v3, :cond_14

    .line 167
    .line 168
    if-nez v13, :cond_a

    .line 169
    .line 170
    goto :goto_7

    .line 171
    :cond_a
    const/16 v3, 0xb

    .line 172
    .line 173
    if-gt v13, v3, :cond_b

    .line 174
    .line 175
    iget v1, v1, LZ3/v;->f:I

    .line 176
    .line 177
    if-ne v13, v1, :cond_14

    .line 178
    .line 179
    goto :goto_7

    .line 180
    :cond_b
    iget v1, v1, LZ3/v;->e:I

    .line 181
    .line 182
    if-ne v13, v8, :cond_c

    .line 183
    .line 184
    invoke-virtual {v0}, LC3/K;->A()I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    mul-int/lit16 v2, v2, 0x3e8

    .line 189
    .line 190
    if-ne v2, v1, :cond_14

    .line 191
    .line 192
    goto :goto_7

    .line 193
    :cond_c
    const/16 v3, 0xe

    .line 194
    .line 195
    if-gt v13, v3, :cond_14

    .line 196
    .line 197
    invoke-virtual {v0}, LC3/K;->H()I

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    if-ne v13, v3, :cond_d

    .line 202
    .line 203
    mul-int/2addr v4, v2

    .line 204
    :cond_d
    if-ne v4, v1, :cond_14

    .line 205
    .line 206
    :goto_7
    invoke-virtual {v0}, LC3/K;->A()I

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    iget v2, v0, LC3/K;->b:I

    .line 211
    .line 212
    iget-object v3, v0, LC3/K;->a:[B

    .line 213
    .line 214
    add-int/lit8 v2, v2, -0x1

    .line 215
    .line 216
    sget v4, LC3/d0;->a:I

    .line 217
    .line 218
    move v7, v10

    .line 219
    move/from16 v4, v20

    .line 220
    .line 221
    :goto_8
    if-ge v4, v2, :cond_e

    .line 222
    .line 223
    aget-byte v8, v3, v4

    .line 224
    .line 225
    and-int/lit16 v8, v8, 0xff

    .line 226
    .line 227
    xor-int/2addr v7, v8

    .line 228
    sget-object v8, LC3/d0;->p:[I

    .line 229
    .line 230
    aget v7, v8, v7

    .line 231
    .line 232
    add-int/lit8 v4, v4, 0x1

    .line 233
    .line 234
    goto :goto_8

    .line 235
    :cond_e
    if-ne v1, v7, :cond_14

    .line 236
    .line 237
    invoke-virtual {v0}, LC3/K;->a()I

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-nez v1, :cond_f

    .line 242
    .line 243
    goto :goto_9

    .line 244
    :cond_f
    invoke-virtual {v0}, LC3/K;->j()I

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    and-int/lit16 v1, v0, 0x80

    .line 249
    .line 250
    if-eqz v1, :cond_10

    .line 251
    .line 252
    goto :goto_a

    .line 253
    :cond_10
    and-int/lit8 v0, v0, 0x7e

    .line 254
    .line 255
    shr-int/lit8 v0, v0, 0x1

    .line 256
    .line 257
    if-lt v0, v5, :cond_11

    .line 258
    .line 259
    if-le v0, v6, :cond_12

    .line 260
    .line 261
    :cond_11
    const/16 v1, 0xd

    .line 262
    .line 263
    if-lt v0, v1, :cond_13

    .line 264
    .line 265
    const/16 v1, 0x1f

    .line 266
    .line 267
    if-gt v0, v1, :cond_13

    .line 268
    .line 269
    :cond_12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    const-string v2, "Ignoring frame where first subframe has a reserved type: "

    .line 272
    .line 273
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-static {v0}, LC3/x;->f(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    return v10

    .line 287
    :cond_13
    :goto_9
    return v19

    .line 288
    :catch_0
    :cond_14
    :goto_a
    return v10
.end method

.method public static b(ILC3/K;)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, -0x1

    .line 5
    return p0

    .line 6
    :pswitch_0
    add-int/lit8 p0, p0, -0x8

    .line 7
    .line 8
    const/16 p1, 0x100

    .line 9
    .line 10
    shl-int p0, p1, p0

    .line 11
    .line 12
    return p0

    .line 13
    :pswitch_1
    invoke-virtual {p1}, LC3/K;->H()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    add-int/lit8 p0, p0, 0x1

    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_2
    invoke-virtual {p1}, LC3/K;->A()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    add-int/lit8 p0, p0, 0x1

    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_3
    add-int/lit8 p0, p0, -0x2

    .line 28
    .line 29
    const/16 p1, 0x240

    .line 30
    .line 31
    shl-int p0, p1, p0

    .line 32
    .line 33
    return p0

    .line 34
    :pswitch_4
    const/16 p0, 0xc0

    .line 35
    .line 36
    return p0

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
