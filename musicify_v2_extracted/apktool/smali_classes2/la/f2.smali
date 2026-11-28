.class public final Lla/f2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LW8/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LW8/c;->a:LW8/c;

    .line 2
    .line 3
    sput-object v0, Lla/f2;->a:LW8/c;

    .line 4
    .line 5
    return-void
.end method

.method public static final a(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, 0x5f121b8b

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    invoke-virtual {v9, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    const/4 p2, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p2, 0x2

    .line 17
    :goto_0
    or-int/2addr p2, p3

    .line 18
    invoke-virtual {v9, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p2, v0

    .line 30
    and-int/lit8 v0, p2, 0x13

    .line 31
    .line 32
    const/16 v1, 0x12

    .line 33
    .line 34
    if-ne v0, v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    move-object v1, p1

    .line 47
    goto/16 :goto_5

    .line 48
    .line 49
    :cond_3
    :goto_2
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 50
    .line 51
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-nez v5, :cond_4

    .line 62
    .line 63
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-eqz p2, :cond_9

    .line 68
    .line 69
    new-instance v0, Li0/b;

    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    invoke-direct {v0, p3, v1, p0, p1}, Li0/b;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 76
    .line 77
    return-void

    .line 78
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Concert;->getZoneId()Ljava/time/ZoneId;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-nez v1, :cond_5

    .line 83
    .line 84
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    if-eqz p2, :cond_9

    .line 89
    .line 90
    new-instance v0, Lla/Y1;

    .line 91
    .line 92
    invoke-direct {v0, p0, p1, p3}, Lla/Y1;-><init>(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;I)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 96
    .line 97
    return-void

    .line 98
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Concert;->getArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const/4 v4, 0x0

    .line 107
    if-eqz v3, :cond_6

    .line 108
    .line 109
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    if-eqz v6, :cond_6

    .line 114
    .line 115
    invoke-static {v6}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    invoke-static {v6}, LF3/m;->c(I)J

    .line 120
    .line 121
    .line 122
    move-result-wide v6

    .line 123
    new-instance v8, LV0/y;

    .line 124
    .line 125
    invoke-direct {v8, v6, v7}, LV0/y;-><init>(J)V

    .line 126
    .line 127
    .line 128
    move-object v7, v8

    .line 129
    goto :goto_3

    .line 130
    :cond_6
    move-object v7, v4

    .line 131
    :goto_3
    invoke-virtual {v5, v1}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    invoke-interface {v6}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-static {v6}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    move-object v8, v2

    .line 144
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/h0;->f(Lcom/apple/android/music/mediaapi/models/Concert;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    if-eqz v8, :cond_7

    .line 149
    .line 150
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    goto :goto_4

    .line 155
    :cond_7
    move-object v8, v4

    .line 156
    :goto_4
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v0, v6, v1}, Lcom/apple/android/music/utils/J;->t(Landroid/content/Context;Ljava/util/Date;Ljava/time/ZoneId;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    if-eqz v3, :cond_8

    .line 164
    .line 165
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    :cond_8
    move-object v6, v4

    .line 170
    move-object v3, v8

    .line 171
    invoke-static {p0}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    shr-int/lit8 p2, p2, 0x3

    .line 176
    .line 177
    and-int/lit8 v10, p2, 0xe

    .line 178
    .line 179
    move-object v1, p1

    .line 180
    move-object v4, v0

    .line 181
    invoke-static/range {v1 .. v10}, Lla/f2;->b(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;ILz0/n;I)V

    .line 182
    .line 183
    .line 184
    :goto_5
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    if-eqz p1, :cond_9

    .line 189
    .line 190
    new-instance p2, LO9/l;

    .line 191
    .line 192
    const/4 v0, 0x1

    .line 193
    invoke-direct {p2, p3, v0, p0, v1}, LO9/l;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    .line 197
    .line 198
    :cond_9
    return-void
.end method

.method public static final b(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;ILz0/n;I)V
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p9

    .line 10
    .line 11
    const v5, -0x3444e28

    .line 12
    .line 13
    .line 14
    move-object/from16 v6, p8

    .line 15
    .line 16
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v10

    .line 20
    and-int/lit8 v5, v4, 0x6

    .line 21
    .line 22
    if-nez v5, :cond_1

    .line 23
    .line 24
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_0

    .line 29
    .line 30
    const/4 v5, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v5, 0x2

    .line 33
    :goto_0
    or-int/2addr v5, v4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v5, v4

    .line 36
    :goto_1
    and-int/lit8 v6, v4, 0x30

    .line 37
    .line 38
    if-nez v6, :cond_3

    .line 39
    .line 40
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    const/16 v6, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v6, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v5, v6

    .line 52
    :cond_3
    and-int/lit16 v6, v4, 0x180

    .line 53
    .line 54
    if-nez v6, :cond_5

    .line 55
    .line 56
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-eqz v6, :cond_4

    .line 61
    .line 62
    const/16 v6, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v6, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v5, v6

    .line 68
    :cond_5
    and-int/lit16 v6, v4, 0xc00

    .line 69
    .line 70
    if-nez v6, :cond_7

    .line 71
    .line 72
    invoke-virtual {v10, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_6

    .line 77
    .line 78
    const/16 v6, 0x800

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v6, 0x400

    .line 82
    .line 83
    :goto_4
    or-int/2addr v5, v6

    .line 84
    :cond_7
    and-int/lit16 v6, v4, 0x6000

    .line 85
    .line 86
    if-nez v6, :cond_9

    .line 87
    .line 88
    move-object/from16 v6, p4

    .line 89
    .line 90
    invoke-virtual {v10, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_8

    .line 95
    .line 96
    const/16 v7, 0x4000

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v7, 0x2000

    .line 100
    .line 101
    :goto_5
    or-int/2addr v5, v7

    .line 102
    goto :goto_6

    .line 103
    :cond_9
    move-object/from16 v6, p4

    .line 104
    .line 105
    :goto_6
    const/high16 v7, 0x30000

    .line 106
    .line 107
    and-int/2addr v7, v4

    .line 108
    if-nez v7, :cond_b

    .line 109
    .line 110
    move-object/from16 v7, p5

    .line 111
    .line 112
    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-eqz v8, :cond_a

    .line 117
    .line 118
    const/high16 v8, 0x20000

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_a
    const/high16 v8, 0x10000

    .line 122
    .line 123
    :goto_7
    or-int/2addr v5, v8

    .line 124
    goto :goto_8

    .line 125
    :cond_b
    move-object/from16 v7, p5

    .line 126
    .line 127
    :goto_8
    const/high16 v8, 0x180000

    .line 128
    .line 129
    and-int/2addr v8, v4

    .line 130
    move-object/from16 v13, p6

    .line 131
    .line 132
    if-nez v8, :cond_d

    .line 133
    .line 134
    invoke-virtual {v10, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_c

    .line 139
    .line 140
    const/high16 v8, 0x100000

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_c
    const/high16 v8, 0x80000

    .line 144
    .line 145
    :goto_9
    or-int/2addr v5, v8

    .line 146
    :cond_d
    const/high16 v8, 0xc00000

    .line 147
    .line 148
    and-int/2addr v8, v4

    .line 149
    if-nez v8, :cond_f

    .line 150
    .line 151
    move/from16 v8, p7

    .line 152
    .line 153
    invoke-virtual {v10, v8}, Lz0/q;->e(I)Z

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    if-eqz v9, :cond_e

    .line 158
    .line 159
    const/high16 v9, 0x800000

    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_e
    const/high16 v9, 0x400000

    .line 163
    .line 164
    :goto_a
    or-int/2addr v5, v9

    .line 165
    :goto_b
    move/from16 v27, v5

    .line 166
    .line 167
    goto :goto_c

    .line 168
    :cond_f
    move/from16 v8, p7

    .line 169
    .line 170
    goto :goto_b

    .line 171
    :goto_c
    const v5, 0x492493

    .line 172
    .line 173
    .line 174
    and-int v5, v27, v5

    .line 175
    .line 176
    const v9, 0x492492

    .line 177
    .line 178
    .line 179
    if-ne v5, v9, :cond_11

    .line 180
    .line 181
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    if-nez v5, :cond_10

    .line 186
    .line 187
    goto :goto_d

    .line 188
    :cond_10
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_14

    .line 192
    .line 193
    :cond_11
    :goto_d
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 194
    .line 195
    invoke-virtual {v10, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v9

    .line 199
    check-cast v9, Lbc/g;

    .line 200
    .line 201
    iget-object v9, v9, Lbc/g;->u:Lg8/a;

    .line 202
    .line 203
    invoke-virtual {v9, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 204
    .line 205
    .line 206
    move-result-object v22

    .line 207
    invoke-virtual {v10, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    check-cast v5, Lbc/g;

    .line 212
    .line 213
    iget-object v5, v5, Lbc/g;->w:Lg8/a;

    .line 214
    .line 215
    invoke-virtual {v5, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 216
    .line 217
    .line 218
    move-result-object v28

    .line 219
    invoke-static {v10}, LRb/a;->f(Lz0/n;)J

    .line 220
    .line 221
    .line 222
    move-result-wide v4

    .line 223
    const-wide/16 v11, 0x0

    .line 224
    .line 225
    const/4 v9, 0x1

    .line 226
    invoke-static {v11, v12, v10, v9}, LRb/a;->g(JLz0/n;I)J

    .line 227
    .line 228
    .line 229
    move-result-wide v29

    .line 230
    invoke-static {v10}, LSb/V;->a(Lz0/n;)LSb/V$a;

    .line 231
    .line 232
    .line 233
    move-result-object v23

    .line 234
    const/high16 v11, 0x3f800000    # 1.0f

    .line 235
    .line 236
    invoke-static {v1, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    sget-object v14, LO0/c$a;->k:LO0/e$b;

    .line 241
    .line 242
    sget-object v15, LS/e;->a:LS/e$k;

    .line 243
    .line 244
    const/16 v9, 0x30

    .line 245
    .line 246
    invoke-static {v15, v14, v10, v9}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    iget-wide v14, v10, Lz0/q;->T:J

    .line 251
    .line 252
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 253
    .line 254
    .line 255
    move-result v14

    .line 256
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 257
    .line 258
    .line 259
    move-result-object v15

    .line 260
    invoke-static {v12, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 261
    .line 262
    .line 263
    move-result-object v12

    .line 264
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 265
    .line 266
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 270
    .line 271
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 272
    .line 273
    .line 274
    iget-boolean v11, v10, Lz0/q;->S:Z

    .line 275
    .line 276
    if-eqz v11, :cond_12

    .line 277
    .line 278
    invoke-virtual {v10, v8}, Lz0/q;->H(Loi/a;)V

    .line 279
    .line 280
    .line 281
    goto :goto_e

    .line 282
    :cond_12
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 283
    .line 284
    .line 285
    :goto_e
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 286
    .line 287
    invoke-static {v9, v11, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 288
    .line 289
    .line 290
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 291
    .line 292
    invoke-static {v15, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 293
    .line 294
    .line 295
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 296
    .line 297
    .line 298
    move-result-object v14

    .line 299
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 300
    .line 301
    invoke-static {v10, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 302
    .line 303
    .line 304
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 305
    .line 306
    invoke-static {v10, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 307
    .line 308
    .line 309
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 310
    .line 311
    invoke-static {v12, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 312
    .line 313
    .line 314
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 315
    .line 316
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 317
    .line 318
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    check-cast v1, Lbc/l;

    .line 323
    .line 324
    iget v1, v1, Lbc/l;->b:F

    .line 325
    .line 326
    invoke-static {v12, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    invoke-static {v1, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 331
    .line 332
    .line 333
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 334
    .line 335
    const/4 v3, 0x0

    .line 336
    invoke-static {v1, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    move-wide/from16 v24, v4

    .line 341
    .line 342
    iget-wide v3, v10, Lz0/q;->T:J

    .line 343
    .line 344
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 345
    .line 346
    .line 347
    move-result v3

    .line 348
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    invoke-static {v12, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 353
    .line 354
    .line 355
    move-result-object v5

    .line 356
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 357
    .line 358
    .line 359
    iget-boolean v2, v10, Lz0/q;->S:Z

    .line 360
    .line 361
    if-eqz v2, :cond_13

    .line 362
    .line 363
    invoke-virtual {v10, v8}, Lz0/q;->H(Loi/a;)V

    .line 364
    .line 365
    .line 366
    goto :goto_f

    .line 367
    :cond_13
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 368
    .line 369
    .line 370
    :goto_f
    invoke-static {v1, v11, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 371
    .line 372
    .line 373
    invoke-static {v4, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 374
    .line 375
    .line 376
    invoke-static {v3, v10, v15, v10, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 377
    .line 378
    .line 379
    invoke-static {v5, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 380
    .line 381
    .line 382
    sget-object v1, LS/q;->a:LS/q;

    .line 383
    .line 384
    sget v2, Lla/I1;->a:F

    .line 385
    .line 386
    invoke-static {v12, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    move-object/from16 v18, v10

    .line 391
    .line 392
    sget-object v10, La0/h;->a:La0/g;

    .line 393
    .line 394
    shr-int/lit8 v3, v27, 0xc

    .line 395
    .line 396
    and-int/lit8 v3, v3, 0x70

    .line 397
    .line 398
    or-int/lit16 v3, v3, 0xc06

    .line 399
    .line 400
    shl-int/lit8 v4, v27, 0x3

    .line 401
    .line 402
    const/high16 v5, 0x1c00000

    .line 403
    .line 404
    and-int/2addr v4, v5

    .line 405
    or-int v19, v3, v4

    .line 406
    .line 407
    shr-int/lit8 v3, v27, 0x15

    .line 408
    .line 409
    and-int/lit8 v20, v3, 0xe

    .line 410
    .line 411
    move-object v3, v15

    .line 412
    const/4 v15, 0x0

    .line 413
    const/16 v17, 0x0

    .line 414
    .line 415
    move-object v4, v8

    .line 416
    const/4 v8, 0x0

    .line 417
    move-object v5, v9

    .line 418
    const/high16 v9, 0x3f800000    # 1.0f

    .line 419
    .line 420
    move-object/from16 v21, v11

    .line 421
    .line 422
    const/4 v11, 0x0

    .line 423
    move-object/from16 v31, v12

    .line 424
    .line 425
    const/4 v12, 0x0

    .line 426
    move-object/from16 v32, v14

    .line 427
    .line 428
    const/4 v14, 0x0

    .line 429
    move-object/from16 v33, v21

    .line 430
    .line 431
    const/16 v21, 0xb64

    .line 432
    .line 433
    move/from16 v16, p7

    .line 434
    .line 435
    move-object v6, v2

    .line 436
    move-object/from16 v35, v3

    .line 437
    .line 438
    move-object/from16 v34, v5

    .line 439
    .line 440
    move-object/from16 v3, v31

    .line 441
    .line 442
    move-object/from16 v36, v32

    .line 443
    .line 444
    move-object/from16 v5, v33

    .line 445
    .line 446
    const/4 v2, 0x1

    .line 447
    invoke-static/range {v6 .. v21}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 448
    .line 449
    .line 450
    sget-object v6, LO0/c$a;->i:LO0/e;

    .line 451
    .line 452
    invoke-virtual {v1, v3, v6}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    sget v6, Lla/I1;->b:F

    .line 457
    .line 458
    invoke-static {v1, v6, v6}, LS/D0;->b(LO0/i;FF)LO0/i;

    .line 459
    .line 460
    .line 461
    move-result-object v6

    .line 462
    shr-int/lit8 v1, v27, 0x9

    .line 463
    .line 464
    and-int/lit8 v7, v1, 0x70

    .line 465
    .line 466
    or-int/lit16 v11, v7, 0xc00

    .line 467
    .line 468
    const/4 v12, 0x0

    .line 469
    const/4 v9, 0x1

    .line 470
    move-object/from16 v7, p4

    .line 471
    .line 472
    move-object/from16 v10, v18

    .line 473
    .line 474
    move-object/from16 v8, v23

    .line 475
    .line 476
    invoke-static/range {v6 .. v12}, LSb/U;->a(LO0/i;Ljava/time/LocalDateTime;LSb/V$a;ZLz0/n;II)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 480
    .line 481
    .line 482
    sget v6, Lla/I1;->c:F

    .line 483
    .line 484
    invoke-static {v3, v6}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    invoke-static {v6, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 489
    .line 490
    .line 491
    const/high16 v6, 0x3f800000    # 1.0f

    .line 492
    .line 493
    float-to-double v7, v6

    .line 494
    const-wide/16 v11, 0x0

    .line 495
    .line 496
    cmpl-double v7, v7, v11

    .line 497
    .line 498
    if-lez v7, :cond_14

    .line 499
    .line 500
    goto :goto_10

    .line 501
    :cond_14
    const-string v7, "invalid weight; must be greater than zero"

    .line 502
    .line 503
    invoke-static {v7}, LT/a;->a(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    :goto_10
    new-instance v7, LS/x0;

    .line 507
    .line 508
    invoke-direct {v7, v6, v2}, LS/x0;-><init>(FZ)V

    .line 509
    .line 510
    .line 511
    sget-object v6, LS/e;->e:LS/e$c;

    .line 512
    .line 513
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 514
    .line 515
    const/4 v9, 0x6

    .line 516
    invoke-static {v6, v8, v10, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    iget-wide v11, v10, Lz0/q;->T:J

    .line 521
    .line 522
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 523
    .line 524
    .line 525
    move-result v8

    .line 526
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 527
    .line 528
    .line 529
    move-result-object v11

    .line 530
    invoke-static {v7, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 531
    .line 532
    .line 533
    move-result-object v7

    .line 534
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 535
    .line 536
    .line 537
    iget-boolean v12, v10, Lz0/q;->S:Z

    .line 538
    .line 539
    if-eqz v12, :cond_15

    .line 540
    .line 541
    invoke-virtual {v10, v4}, Lz0/q;->H(Loi/a;)V

    .line 542
    .line 543
    .line 544
    goto :goto_11

    .line 545
    :cond_15
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 546
    .line 547
    .line 548
    :goto_11
    invoke-static {v6, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 549
    .line 550
    .line 551
    move-object/from16 v5, v34

    .line 552
    .line 553
    invoke-static {v11, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 554
    .line 555
    .line 556
    move-object/from16 v4, v35

    .line 557
    .line 558
    move-object/from16 v5, v36

    .line 559
    .line 560
    invoke-static {v8, v10, v4, v10, v5}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 561
    .line 562
    .line 563
    invoke-static {v7, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 564
    .line 565
    .line 566
    const v0, -0x297917c5

    .line 567
    .line 568
    .line 569
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 570
    .line 571
    .line 572
    if-eqz p1, :cond_16

    .line 573
    .line 574
    shr-int/lit8 v0, v27, 0x3

    .line 575
    .line 576
    and-int/lit8 v0, v0, 0xe

    .line 577
    .line 578
    const/16 v20, 0x0

    .line 579
    .line 580
    const/16 v21, 0x0

    .line 581
    .line 582
    move-object/from16 v31, v3

    .line 583
    .line 584
    const/4 v3, 0x0

    .line 585
    const-wide/16 v6, 0x0

    .line 586
    .line 587
    const/4 v8, 0x0

    .line 588
    move v4, v9

    .line 589
    const/4 v9, 0x0

    .line 590
    move-object/from16 v23, v10

    .line 591
    .line 592
    const/4 v10, 0x0

    .line 593
    const-wide/16 v11, 0x0

    .line 594
    .line 595
    const/4 v13, 0x0

    .line 596
    const/4 v14, 0x0

    .line 597
    const-wide/16 v15, 0x0

    .line 598
    .line 599
    const/16 v17, 0x2

    .line 600
    .line 601
    const/16 v18, 0x0

    .line 602
    .line 603
    const/16 v19, 0x2

    .line 604
    .line 605
    move-wide/from16 v38, v24

    .line 606
    .line 607
    move/from16 v24, v4

    .line 608
    .line 609
    move-wide/from16 v4, v38

    .line 610
    .line 611
    const/16 v25, 0x6180

    .line 612
    .line 613
    const/16 v32, 0x0

    .line 614
    .line 615
    const v26, 0x1affa

    .line 616
    .line 617
    .line 618
    move-object/from16 v2, p1

    .line 619
    .line 620
    move-object/from16 v37, v31

    .line 621
    .line 622
    move/from16 v31, v24

    .line 623
    .line 624
    move/from16 v24, v0

    .line 625
    .line 626
    move/from16 v0, v32

    .line 627
    .line 628
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 629
    .line 630
    .line 631
    move-object/from16 v10, v23

    .line 632
    .line 633
    goto :goto_12

    .line 634
    :cond_16
    move-object/from16 v37, v3

    .line 635
    .line 636
    move/from16 v31, v9

    .line 637
    .line 638
    const/4 v0, 0x0

    .line 639
    :goto_12
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 640
    .line 641
    .line 642
    const v2, -0x2978f375

    .line 643
    .line 644
    .line 645
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 646
    .line 647
    .line 648
    if-eqz p2, :cond_17

    .line 649
    .line 650
    shr-int/lit8 v2, v27, 0x6

    .line 651
    .line 652
    and-int/lit8 v24, v2, 0xe

    .line 653
    .line 654
    const/16 v20, 0x0

    .line 655
    .line 656
    const/16 v21, 0x0

    .line 657
    .line 658
    const/4 v3, 0x0

    .line 659
    const-wide/16 v6, 0x0

    .line 660
    .line 661
    const/4 v8, 0x0

    .line 662
    const/4 v9, 0x0

    .line 663
    move-object/from16 v23, v10

    .line 664
    .line 665
    const/4 v10, 0x0

    .line 666
    const-wide/16 v11, 0x0

    .line 667
    .line 668
    const/4 v13, 0x0

    .line 669
    const/4 v14, 0x0

    .line 670
    const-wide/16 v15, 0x0

    .line 671
    .line 672
    const/16 v17, 0x2

    .line 673
    .line 674
    const/16 v18, 0x0

    .line 675
    .line 676
    const/16 v19, 0x1

    .line 677
    .line 678
    const/16 v25, 0x6180

    .line 679
    .line 680
    const v26, 0x1affa

    .line 681
    .line 682
    .line 683
    move-object/from16 v2, p2

    .line 684
    .line 685
    move-object/from16 v22, v28

    .line 686
    .line 687
    move-wide/from16 v4, v29

    .line 688
    .line 689
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 690
    .line 691
    .line 692
    move-object/from16 v10, v23

    .line 693
    .line 694
    goto :goto_13

    .line 695
    :cond_17
    move-object/from16 v22, v28

    .line 696
    .line 697
    move-wide/from16 v4, v29

    .line 698
    .line 699
    :goto_13
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 700
    .line 701
    .line 702
    const v2, -0x2978cd35

    .line 703
    .line 704
    .line 705
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 706
    .line 707
    .line 708
    if-eqz p3, :cond_18

    .line 709
    .line 710
    and-int/lit8 v24, v1, 0xe

    .line 711
    .line 712
    const/16 v20, 0x0

    .line 713
    .line 714
    const/16 v21, 0x0

    .line 715
    .line 716
    const/4 v3, 0x0

    .line 717
    const-wide/16 v6, 0x0

    .line 718
    .line 719
    const/4 v8, 0x0

    .line 720
    const/4 v9, 0x0

    .line 721
    move-object/from16 v23, v10

    .line 722
    .line 723
    const/4 v10, 0x0

    .line 724
    const-wide/16 v11, 0x0

    .line 725
    .line 726
    const/4 v13, 0x0

    .line 727
    const/4 v14, 0x0

    .line 728
    const-wide/16 v15, 0x0

    .line 729
    .line 730
    const/16 v17, 0x2

    .line 731
    .line 732
    const/16 v18, 0x0

    .line 733
    .line 734
    const/16 v19, 0x1

    .line 735
    .line 736
    const/16 v25, 0x6180

    .line 737
    .line 738
    const v26, 0x1affa

    .line 739
    .line 740
    .line 741
    move-object/from16 v2, p3

    .line 742
    .line 743
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 744
    .line 745
    .line 746
    move-object/from16 v10, v23

    .line 747
    .line 748
    :cond_18
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 749
    .line 750
    .line 751
    const/4 v2, 0x1

    .line 752
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 753
    .line 754
    .line 755
    sget v0, Lla/I1;->d:F

    .line 756
    .line 757
    move-object/from16 v3, v37

    .line 758
    .line 759
    invoke-static {v3, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 760
    .line 761
    .line 762
    move-result-object v0

    .line 763
    invoke-static {v0, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 764
    .line 765
    .line 766
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 767
    .line 768
    .line 769
    :goto_14
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 770
    .line 771
    .line 772
    move-result-object v10

    .line 773
    if-eqz v10, :cond_19

    .line 774
    .line 775
    new-instance v0, Lla/b2;

    .line 776
    .line 777
    move-object/from16 v1, p0

    .line 778
    .line 779
    move-object/from16 v2, p1

    .line 780
    .line 781
    move-object/from16 v3, p2

    .line 782
    .line 783
    move-object/from16 v4, p3

    .line 784
    .line 785
    move-object/from16 v5, p4

    .line 786
    .line 787
    move-object/from16 v6, p5

    .line 788
    .line 789
    move-object/from16 v7, p6

    .line 790
    .line 791
    move/from16 v8, p7

    .line 792
    .line 793
    move/from16 v9, p9

    .line 794
    .line 795
    invoke-direct/range {v0 .. v9}, Lla/b2;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;II)V

    .line 796
    .line 797
    .line 798
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 799
    .line 800
    :cond_19
    return-void
.end method

.method public static final c(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;LRb/A;Loi/l;Loi/a;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v6, p6

    .line 8
    .line 9
    const v0, -0x5eb0a67d

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p5

    .line 13
    .line 14
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v14

    .line 18
    and-int/lit8 v0, v6, 0x6

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v6

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v6

    .line 34
    :goto_1
    and-int/lit8 v2, v6, 0x30

    .line 35
    .line 36
    if-nez v2, :cond_3

    .line 37
    .line 38
    move-object/from16 v2, p1

    .line 39
    .line 40
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v0, v5

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v2, p1

    .line 54
    .line 55
    :goto_3
    and-int/lit16 v5, v6, 0x180

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    if-nez v5, :cond_5

    .line 59
    .line 60
    invoke-virtual {v14, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_4

    .line 65
    .line 66
    const/16 v5, 0x100

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    const/16 v5, 0x80

    .line 70
    .line 71
    :goto_4
    or-int/2addr v0, v5

    .line 72
    :cond_5
    and-int/lit16 v5, v6, 0xc00

    .line 73
    .line 74
    if-nez v5, :cond_7

    .line 75
    .line 76
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_6

    .line 81
    .line 82
    const/16 v5, 0x800

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_6
    const/16 v5, 0x400

    .line 86
    .line 87
    :goto_5
    or-int/2addr v0, v5

    .line 88
    :cond_7
    and-int/lit16 v5, v6, 0x6000

    .line 89
    .line 90
    const/16 v8, 0x4000

    .line 91
    .line 92
    if-nez v5, :cond_9

    .line 93
    .line 94
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_8

    .line 99
    .line 100
    move v5, v8

    .line 101
    goto :goto_6

    .line 102
    :cond_8
    const/16 v5, 0x2000

    .line 103
    .line 104
    :goto_6
    or-int/2addr v0, v5

    .line 105
    :cond_9
    const/high16 v5, 0x30000

    .line 106
    .line 107
    and-int/2addr v5, v6

    .line 108
    if-nez v5, :cond_b

    .line 109
    .line 110
    move-object/from16 v5, p4

    .line 111
    .line 112
    invoke-virtual {v14, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    if-eqz v9, :cond_a

    .line 117
    .line 118
    const/high16 v9, 0x20000

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_a
    const/high16 v9, 0x10000

    .line 122
    .line 123
    :goto_7
    or-int/2addr v0, v9

    .line 124
    goto :goto_8

    .line 125
    :cond_b
    move-object/from16 v5, p4

    .line 126
    .line 127
    :goto_8
    const v9, 0x12493

    .line 128
    .line 129
    .line 130
    and-int/2addr v9, v0

    .line 131
    const v10, 0x12492

    .line 132
    .line 133
    .line 134
    if-ne v9, v10, :cond_d

    .line 135
    .line 136
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 137
    .line 138
    .line 139
    move-result v9

    .line 140
    if-nez v9, :cond_c

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_c
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_b

    .line 147
    .line 148
    :cond_d
    :goto_9
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 149
    .line 150
    invoke-virtual {v14, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    check-cast v9, Landroid/content/Context;

    .line 155
    .line 156
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    if-nez v1, :cond_e

    .line 161
    .line 162
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    if-eqz v7, :cond_13

    .line 167
    .line 168
    new-instance v0, Lla/P1;

    .line 169
    .line 170
    move-object/from16 v1, p0

    .line 171
    .line 172
    invoke-direct/range {v0 .. v6}, Lla/P1;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;LRb/A;Loi/l;Loi/a;I)V

    .line 173
    .line 174
    .line 175
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 176
    .line 177
    return-void

    .line 178
    :cond_e
    move-object/from16 v2, p0

    .line 179
    .line 180
    invoke-static {v14}, LRb/I;->a(Lz0/n;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    invoke-static {v9, v2, v7, v3, v5}, Lla/B1;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;LRb/A;Z)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    invoke-static {v9, v2, v3}, Lla/B1;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;LRb/A;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    if-eqz v6, :cond_f

    .line 197
    .line 198
    invoke-static {v6}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    invoke-static {v6}, LF3/m;->c(I)J

    .line 203
    .line 204
    .line 205
    move-result-wide v6

    .line 206
    new-instance v9, LV0/y;

    .line 207
    .line 208
    invoke-direct {v9, v6, v7}, LV0/y;-><init>(J)V

    .line 209
    .line 210
    .line 211
    move-object v7, v9

    .line 212
    :cond_f
    and-int/lit8 v6, v0, 0xe

    .line 213
    .line 214
    invoke-static {v2, v14, v6}, Lla/B1;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)LSb/i5;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    move-object v9, v5

    .line 227
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 228
    .line 229
    .line 230
    move-result v5

    .line 231
    move v12, v6

    .line 232
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    move-object v13, v7

    .line 237
    invoke-static {v2}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 238
    .line 239
    .line 240
    move-result v7

    .line 241
    const v15, 0x6d706fd6

    .line 242
    .line 243
    .line 244
    invoke-virtual {v14, v15}, Lz0/q;->P(I)V

    .line 245
    .line 246
    .line 247
    const v15, 0xe000

    .line 248
    .line 249
    .line 250
    and-int/2addr v15, v0

    .line 251
    move/from16 p5, v0

    .line 252
    .line 253
    const/4 v0, 0x0

    .line 254
    if-ne v15, v8, :cond_10

    .line 255
    .line 256
    const/4 v8, 0x1

    .line 257
    goto :goto_a

    .line 258
    :cond_10
    move v8, v0

    .line 259
    :goto_a
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v15

    .line 263
    or-int/2addr v8, v15

    .line 264
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v15

    .line 268
    or-int/2addr v8, v15

    .line 269
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v15

    .line 273
    if-nez v8, :cond_11

    .line 274
    .line 275
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 276
    .line 277
    if-ne v15, v8, :cond_12

    .line 278
    .line 279
    :cond_11
    new-instance v15, Lcom/apple/android/music/player2/x;

    .line 280
    .line 281
    const/4 v8, 0x1

    .line 282
    invoke-direct {v15, v4, v11, v2, v8}, Lcom/apple/android/music/player2/x;-><init>(Lai/f;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v14, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    :cond_12
    check-cast v15, Loi/a;

    .line 289
    .line 290
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 291
    .line 292
    .line 293
    move v4, v12

    .line 294
    move-object v12, v15

    .line 295
    and-int/lit8 v15, p5, 0x70

    .line 296
    .line 297
    shr-int/lit8 v0, p5, 0x9

    .line 298
    .line 299
    and-int/lit16 v0, v0, 0x380

    .line 300
    .line 301
    move-object/from16 v2, p1

    .line 302
    .line 303
    move/from16 v16, v0

    .line 304
    .line 305
    move-object v8, v13

    .line 306
    move-object/from16 v13, p4

    .line 307
    .line 308
    invoke-static/range {v1 .. v16}, LVb/o;->a(Ljava/lang/String;LO0/i;Ljava/lang/String;FZZILV0/y;Ljava/lang/String;Ljava/lang/String;LSb/i5;Loi/a;Loi/a;Lz0/n;II)V

    .line 309
    .line 310
    .line 311
    :goto_b
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    if-eqz v7, :cond_13

    .line 316
    .line 317
    new-instance v0, Lla/X1;

    .line 318
    .line 319
    move-object/from16 v1, p0

    .line 320
    .line 321
    move-object/from16 v2, p1

    .line 322
    .line 323
    move-object/from16 v3, p2

    .line 324
    .line 325
    move-object/from16 v4, p3

    .line 326
    .line 327
    move-object/from16 v5, p4

    .line 328
    .line 329
    move/from16 v6, p6

    .line 330
    .line 331
    invoke-direct/range {v0 .. v6}, Lla/X1;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;LRb/A;Loi/l;Loi/a;I)V

    .line 332
    .line 333
    .line 334
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 335
    .line 336
    :cond_13
    return-void
.end method

.method public static final d(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    const v0, 0x78586d88

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p6

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    move-object/from16 v1, p0

    .line 15
    .line 16
    invoke-virtual {v6, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x2

    .line 25
    :goto_0
    or-int v0, p7, v0

    .line 26
    .line 27
    move-object/from16 v2, p1

    .line 28
    .line 29
    invoke-virtual {v6, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    const/16 v5, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v5, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v5

    .line 41
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/16 v7, 0x100

    .line 46
    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    move v5, v7

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v5, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v5

    .line 54
    invoke-virtual {v6, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    const/16 v8, 0x800

    .line 59
    .line 60
    if-eqz v5, :cond_3

    .line 61
    .line 62
    move v5, v8

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v5, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v5

    .line 67
    move-object/from16 v5, p4

    .line 68
    .line 69
    invoke-virtual {v6, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    if-eqz v9, :cond_4

    .line 74
    .line 75
    const/16 v9, 0x4000

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/16 v9, 0x2000

    .line 79
    .line 80
    :goto_4
    or-int/2addr v0, v9

    .line 81
    move-object/from16 v9, p5

    .line 82
    .line 83
    invoke-virtual {v6, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-eqz v10, :cond_5

    .line 88
    .line 89
    const/high16 v10, 0x20000

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    const/high16 v10, 0x10000

    .line 93
    .line 94
    :goto_5
    or-int/2addr v0, v10

    .line 95
    const v10, 0x12493

    .line 96
    .line 97
    .line 98
    and-int/2addr v10, v0

    .line 99
    const v11, 0x12492

    .line 100
    .line 101
    .line 102
    if-ne v10, v11, :cond_7

    .line 103
    .line 104
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    if-nez v10, :cond_6

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_6
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 112
    .line 113
    .line 114
    move-object v9, v3

    .line 115
    move-object v11, v4

    .line 116
    goto/16 :goto_9

    .line 117
    .line 118
    :cond_7
    :goto_6
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    if-nez v10, :cond_8

    .line 123
    .line 124
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    if-eqz v8, :cond_14

    .line 129
    .line 130
    new-instance v0, Lla/U1;

    .line 131
    .line 132
    move/from16 v7, p7

    .line 133
    .line 134
    move-object v6, v9

    .line 135
    invoke-direct/range {v0 .. v7}, Lla/U1;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;I)V

    .line 136
    .line 137
    .line 138
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 139
    .line 140
    return-void

    .line 141
    :cond_8
    invoke-static {v10}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 146
    .line 147
    if-nez v1, :cond_9

    .line 148
    .line 149
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    if-eqz v8, :cond_14

    .line 154
    .line 155
    new-instance v0, Lla/V1;

    .line 156
    .line 157
    move-object/from16 v1, p0

    .line 158
    .line 159
    move-object/from16 v2, p1

    .line 160
    .line 161
    move-object/from16 v3, p2

    .line 162
    .line 163
    move-object/from16 v4, p3

    .line 164
    .line 165
    move-object/from16 v5, p4

    .line 166
    .line 167
    move-object/from16 v6, p5

    .line 168
    .line 169
    move/from16 v7, p7

    .line 170
    .line 171
    invoke-direct/range {v0 .. v7}, Lla/V1;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;I)V

    .line 172
    .line 173
    .line 174
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 175
    .line 176
    return-void

    .line 177
    :cond_9
    move-object/from16 v9, p2

    .line 178
    .line 179
    move-object/from16 v11, p3

    .line 180
    .line 181
    const v2, -0x7537bf29

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 196
    .line 197
    if-nez v2, :cond_a

    .line 198
    .line 199
    if-ne v3, v4, :cond_b

    .line 200
    .line 201
    :cond_a
    invoke-static {v10}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v6, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_b
    check-cast v3, Ljava/util/List;

    .line 209
    .line 210
    const/4 v10, 0x0

    .line 211
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    sget-object v2, Lp1/o0;->l:Lz0/E1;

    .line 215
    .line 216
    invoke-virtual {v6, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Ld1/a;

    .line 221
    .line 222
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 223
    .line 224
    const v5, -0x75378d0a

    .line 225
    .line 226
    .line 227
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    if-ne v5, v4, :cond_c

    .line 235
    .line 236
    invoke-static {v6}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    :cond_c
    move-object v13, v5

    .line 241
    check-cast v13, LQ/k;

    .line 242
    .line 243
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 244
    .line 245
    .line 246
    const v5, -0x7537a1e9

    .line 247
    .line 248
    .line 249
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v6, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    and-int/lit16 v14, v0, 0x1c00

    .line 257
    .line 258
    const/4 v15, 0x1

    .line 259
    if-ne v14, v8, :cond_d

    .line 260
    .line 261
    move v8, v15

    .line 262
    goto :goto_7

    .line 263
    :cond_d
    move v8, v10

    .line 264
    :goto_7
    or-int/2addr v5, v8

    .line 265
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v8

    .line 269
    or-int/2addr v5, v8

    .line 270
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v8

    .line 274
    if-nez v5, :cond_e

    .line 275
    .line 276
    if-ne v8, v4, :cond_f

    .line 277
    .line 278
    :cond_e
    new-instance v8, Lcom/apple/android/music/player/K0;

    .line 279
    .line 280
    const/4 v5, 0x1

    .line 281
    invoke-direct {v8, v2, v11, v3, v5}, Lcom/apple/android/music/player/K0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v6, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :cond_f
    move-object/from16 v16, v8

    .line 288
    .line 289
    check-cast v16, Loi/a;

    .line 290
    .line 291
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 292
    .line 293
    .line 294
    const v2, -0x7537a955

    .line 295
    .line 296
    .line 297
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 298
    .line 299
    .line 300
    and-int/lit16 v2, v0, 0x380

    .line 301
    .line 302
    if-ne v2, v7, :cond_10

    .line 303
    .line 304
    goto :goto_8

    .line 305
    :cond_10
    move v15, v10

    .line 306
    :goto_8
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    or-int/2addr v2, v15

    .line 311
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    if-nez v2, :cond_11

    .line 316
    .line 317
    if-ne v5, v4, :cond_12

    .line 318
    .line 319
    :cond_11
    new-instance v5, LL1/i;

    .line 320
    .line 321
    const/4 v2, 0x6

    .line 322
    invoke-direct {v5, v9, v2, v3}, LL1/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v6, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    :cond_12
    move-object/from16 v17, v5

    .line 329
    .line 330
    check-cast v17, Loi/a;

    .line 331
    .line 332
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 333
    .line 334
    .line 335
    const/4 v14, 0x0

    .line 336
    const/4 v15, 0x0

    .line 337
    const/16 v18, 0x1bc

    .line 338
    .line 339
    invoke-static/range {v12 .. v18}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    instance-of v3, v1, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 344
    .line 345
    if-eqz v3, :cond_13

    .line 346
    .line 347
    const v0, -0x31b867c6

    .line 348
    .line 349
    .line 350
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 351
    .line 352
    .line 353
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 354
    .line 355
    invoke-static {v1, v2, v6, v10}, Lla/f2;->a(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;Lz0/n;I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 359
    .line 360
    .line 361
    goto :goto_9

    .line 362
    :cond_13
    const v3, -0x31b75886

    .line 363
    .line 364
    .line 365
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 366
    .line 367
    .line 368
    shl-int/lit8 v3, v0, 0x6

    .line 369
    .line 370
    and-int/lit16 v3, v3, 0x1c00

    .line 371
    .line 372
    or-int/lit16 v3, v3, 0x180

    .line 373
    .line 374
    const v4, 0xe000

    .line 375
    .line 376
    .line 377
    and-int/2addr v4, v0

    .line 378
    or-int/2addr v3, v4

    .line 379
    const/high16 v4, 0x70000

    .line 380
    .line 381
    and-int/2addr v0, v4

    .line 382
    or-int v7, v3, v0

    .line 383
    .line 384
    move-object/from16 v3, p1

    .line 385
    .line 386
    move-object/from16 v4, p4

    .line 387
    .line 388
    move-object/from16 v5, p5

    .line 389
    .line 390
    invoke-static/range {v1 .. v7}, Lla/f2;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;LRb/A;Loi/l;Loi/a;Lz0/n;I)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 394
    .line 395
    .line 396
    :goto_9
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 397
    .line 398
    .line 399
    move-result-object v8

    .line 400
    if-eqz v8, :cond_14

    .line 401
    .line 402
    new-instance v0, Lla/W1;

    .line 403
    .line 404
    move-object/from16 v1, p0

    .line 405
    .line 406
    move-object/from16 v2, p1

    .line 407
    .line 408
    move-object/from16 v5, p4

    .line 409
    .line 410
    move-object/from16 v6, p5

    .line 411
    .line 412
    move/from16 v7, p7

    .line 413
    .line 414
    move-object v3, v9

    .line 415
    move-object v4, v11

    .line 416
    invoke-direct/range {v0 .. v7}, Lla/W1;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;I)V

    .line 417
    .line 418
    .line 419
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 420
    .line 421
    :cond_14
    return-void
.end method

.method public static final e(Lla/k2;Lz0/n;I)V
    .locals 34

    .line 1
    move-object/from16 v12, p0

    .line 2
    .line 3
    move/from16 v13, p2

    .line 4
    .line 5
    const-string v0, "callbacks"

    .line 6
    .line 7
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, -0x536c1893

    .line 11
    .line 12
    .line 13
    move-object/from16 v1, p1

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    invoke-virtual {v6, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x2

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v1

    .line 29
    :goto_0
    or-int/2addr v0, v13

    .line 30
    const/4 v7, 0x3

    .line 31
    and-int/2addr v0, v7

    .line 32
    if-ne v0, v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 42
    .line 43
    .line 44
    move-object v14, v6

    .line 45
    goto/16 :goto_19

    .line 46
    .line 47
    :cond_2
    :goto_1
    const-string v0, "contents"

    .line 48
    .line 49
    iget-object v1, v12, Lla/k2;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    if-eqz v1, :cond_6

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_6

    .line 58
    .line 59
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 64
    .line 65
    if-eqz v2, :cond_6

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    const/4 v3, 0x0

    .line 81
    :goto_2
    if-eqz v3, :cond_4

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    const/4 v2, 0x0

    .line 85
    :goto_3
    if-eqz v2, :cond_6

    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v3, :cond_5

    .line 92
    .line 93
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    const/4 v3, 0x0

    .line 101
    :goto_4
    invoke-static {v3}, LHj/d;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_6

    .line 106
    .line 107
    move-object v10, v2

    .line 108
    goto :goto_5

    .line 109
    :cond_6
    const/4 v10, 0x0

    .line 110
    :goto_5
    const v2, -0x6eb75d42

    .line 111
    .line 112
    .line 113
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 114
    .line 115
    .line 116
    iget-object v11, v12, Lla/k2;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 117
    .line 118
    invoke-virtual {v6, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 127
    .line 128
    if-nez v2, :cond_7

    .line 129
    .line 130
    if-ne v3, v14, :cond_9

    .line 131
    .line 132
    :cond_7
    if-eqz v11, :cond_8

    .line 133
    .line 134
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    if-eqz v2, :cond_8

    .line 139
    .line 140
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 145
    .line 146
    goto :goto_6

    .line 147
    :cond_8
    const/4 v0, 0x0

    .line 148
    :goto_6
    invoke-static {v0}, Lla/I;->k(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v6, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_9
    move-object v0, v3

    .line 156
    check-cast v0, Ljava/util/List;

    .line 157
    .line 158
    const/4 v15, 0x0

    .line 159
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    .line 160
    .line 161
    .line 162
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 163
    .line 164
    invoke-virtual {v6, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    check-cast v2, Lbc/l;

    .line 169
    .line 170
    iget v2, v2, Lbc/l;->b:F

    .line 171
    .line 172
    if-eqz v1, :cond_b

    .line 173
    .line 174
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    if-eqz v3, :cond_b

    .line 179
    .line 180
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    if-eqz v3, :cond_b

    .line 185
    .line 186
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    if-nez v3, :cond_a

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_a
    :goto_7
    move-object/from16 v22, v3

    .line 194
    .line 195
    goto :goto_9

    .line 196
    :cond_b
    :goto_8
    const-string v3, ""

    .line 197
    .line 198
    goto :goto_7

    .line 199
    :goto_9
    const v3, -0x6eb719f2

    .line 200
    .line 201
    .line 202
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    if-nez v3, :cond_c

    .line 214
    .line 215
    if-ne v4, v14, :cond_10

    .line 216
    .line 217
    :cond_c
    new-instance v4, LRb/A;

    .line 218
    .line 219
    if-eqz v1, :cond_d

    .line 220
    .line 221
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    if-eqz v3, :cond_d

    .line 226
    .line 227
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    goto :goto_a

    .line 232
    :cond_d
    const/4 v3, 0x0

    .line 233
    :goto_a
    if-eqz v1, :cond_e

    .line 234
    .line 235
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    if-eqz v1, :cond_e

    .line 240
    .line 241
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    if-eqz v1, :cond_e

    .line 246
    .line 247
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getVariants()Ljava/util/Map;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    goto :goto_b

    .line 252
    :cond_e
    const/4 v1, 0x0

    .line 253
    :goto_b
    if-nez v1, :cond_f

    .line 254
    .line 255
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 256
    .line 257
    :cond_f
    invoke-direct {v4, v3, v1}, LRb/A;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v6, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_10
    move-object/from16 v23, v4

    .line 264
    .line 265
    check-cast v23, LRb/A;

    .line 266
    .line 267
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    .line 268
    .line 269
    .line 270
    sget-object v1, LW8/e;->a:LW8/e;

    .line 271
    .line 272
    move/from16 v17, v2

    .line 273
    .line 274
    sget-object v2, LW8/d;->Swiping:LW8/d;

    .line 275
    .line 276
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    sget-object v1, Lla/f2;->a:LW8/c;

    .line 280
    .line 281
    const/4 v3, 0x0

    .line 282
    const/16 v5, 0xc36

    .line 283
    .line 284
    move-object v4, v6

    .line 285
    const/4 v6, 0x4

    .line 286
    invoke-static/range {v1 .. v6}, LW8/e;->b(LW8/c;LW8/d;ZLz0/n;II)F

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    move-object v6, v4

    .line 291
    const v3, -0x6eb6de40

    .line 292
    .line 293
    .line 294
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 302
    .line 303
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 304
    .line 305
    const/4 v9, 0x1

    .line 306
    if-eqz v3, :cond_13

    .line 307
    .line 308
    if-eqz v10, :cond_12

    .line 309
    .line 310
    invoke-static {v5, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    sget-object v1, LS/e;->c:LS/e$l;

    .line 315
    .line 316
    invoke-static {v1, v4, v6, v15}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    iget-wide v2, v6, Lz0/q;->T:J

    .line 321
    .line 322
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 323
    .line 324
    .line 325
    move-result v2

    .line 326
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    invoke-static {v0, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 335
    .line 336
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 337
    .line 338
    .line 339
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 340
    .line 341
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 342
    .line 343
    .line 344
    iget-boolean v7, v6, Lz0/q;->S:Z

    .line 345
    .line 346
    if-eqz v7, :cond_11

    .line 347
    .line 348
    invoke-virtual {v6, v4}, Lz0/q;->H(Loi/a;)V

    .line 349
    .line 350
    .line 351
    goto :goto_c

    .line 352
    :cond_11
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 353
    .line 354
    .line 355
    :goto_c
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 356
    .line 357
    invoke-static {v1, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 358
    .line 359
    .line 360
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 361
    .line 362
    invoke-static {v3, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 363
    .line 364
    .line 365
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 370
    .line 371
    invoke-static {v6, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 372
    .line 373
    .line 374
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 375
    .line 376
    invoke-static {v6, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 377
    .line 378
    .line 379
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 380
    .line 381
    invoke-static {v0, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 382
    .line 383
    .line 384
    const/16 v19, 0x0

    .line 385
    .line 386
    const/16 v20, 0x0

    .line 387
    .line 388
    const/16 v18, 0x0

    .line 389
    .line 390
    const/16 v21, 0xe

    .line 391
    .line 392
    move-object/from16 v16, v5

    .line 393
    .line 394
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    const/4 v4, 0x0

    .line 399
    const/4 v5, 0x0

    .line 400
    const/4 v3, 0x0

    .line 401
    const v7, 0x36000

    .line 402
    .line 403
    .line 404
    const/16 v8, 0xc

    .line 405
    .line 406
    move-object/from16 v2, v22

    .line 407
    .line 408
    invoke-static/range {v1 .. v8}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 409
    .line 410
    .line 411
    iget-object v3, v12, Lla/k2;->c:La9/q;

    .line 412
    .line 413
    iget-object v4, v12, Lla/k2;->d:Lcb/b1;

    .line 414
    .line 415
    iget-object v5, v12, Lla/k2;->e:LU5/G;

    .line 416
    .line 417
    move-object v7, v6

    .line 418
    iget-object v6, v12, Lla/k2;->f:LF7/m;

    .line 419
    .line 420
    const/4 v8, 0x0

    .line 421
    move-object v1, v10

    .line 422
    move-object/from16 v2, v23

    .line 423
    .line 424
    invoke-static/range {v1 .. v8}, Lla/f2;->d(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;Lz0/n;I)V

    .line 425
    .line 426
    .line 427
    move-object v6, v7

    .line 428
    invoke-virtual {v6, v9}, Lz0/q;->Y(Z)V

    .line 429
    .line 430
    .line 431
    :cond_12
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    if-eqz v0, :cond_2b

    .line 439
    .line 440
    new-instance v1, Lcom/apple/android/music/collection2/fragment/i;

    .line 441
    .line 442
    const/4 v2, 0x1

    .line 443
    invoke-direct {v1, v13, v2, v12}, Lcom/apple/android/music/collection2/fragment/i;-><init>(IILjava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 447
    .line 448
    return-void

    .line 449
    :cond_13
    move-object/from16 v16, v11

    .line 450
    .line 451
    move/from16 v3, v17

    .line 452
    .line 453
    move-object/from16 v17, v22

    .line 454
    .line 455
    move-object/from16 v11, v23

    .line 456
    .line 457
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v6, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v18

    .line 464
    move-object/from16 v9, v18

    .line 465
    .line 466
    check-cast v9, Lbc/l;

    .line 467
    .line 468
    iget v9, v9, Lbc/l;->e:F

    .line 469
    .line 470
    invoke-virtual {v6, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v8

    .line 474
    check-cast v8, Lbc/l;

    .line 475
    .line 476
    iget-object v8, v8, Lbc/l;->D:Lbc/z;

    .line 477
    .line 478
    iget v8, v8, Lbc/z;->a:I

    .line 479
    .line 480
    if-eqz v10, :cond_14

    .line 481
    .line 482
    const/4 v7, 0x1

    .line 483
    goto :goto_d

    .line 484
    :cond_14
    move v7, v15

    .line 485
    :goto_d
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 486
    .line 487
    .line 488
    move-result v15

    .line 489
    int-to-float v15, v15

    .line 490
    move-object/from16 v24, v0

    .line 491
    .line 492
    int-to-float v0, v8

    .line 493
    div-float/2addr v15, v0

    .line 494
    move-object v0, v10

    .line 495
    move-object/from16 v25, v11

    .line 496
    .line 497
    float-to-double v10, v15

    .line 498
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 499
    .line 500
    .line 501
    move-result-wide v10

    .line 502
    double-to-float v10, v10

    .line 503
    float-to-int v10, v10

    .line 504
    const v11, -0x6eb64397

    .line 505
    .line 506
    .line 507
    invoke-virtual {v6, v11}, Lz0/q;->P(I)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v6, v7}, Lz0/q;->e(I)Z

    .line 511
    .line 512
    .line 513
    move-result v11

    .line 514
    invoke-virtual {v6, v10}, Lz0/q;->e(I)Z

    .line 515
    .line 516
    .line 517
    move-result v15

    .line 518
    or-int/2addr v11, v15

    .line 519
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v15

    .line 523
    if-nez v11, :cond_15

    .line 524
    .line 525
    if-ne v15, v14, :cond_16

    .line 526
    .line 527
    :cond_15
    new-instance v15, Lla/Q1;

    .line 528
    .line 529
    invoke-direct {v15, v7, v10}, Lla/Q1;-><init>(II)V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v6, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 533
    .line 534
    .line 535
    :cond_16
    check-cast v15, Loi/a;

    .line 536
    .line 537
    const/4 v10, 0x0

    .line 538
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 539
    .line 540
    .line 541
    const/4 v11, 0x6

    .line 542
    invoke-static {v15, v10, v6, v11}, LX/X;->b(Loi/a;ILz0/n;I)LX/d;

    .line 543
    .line 544
    .line 545
    move-result-object v15

    .line 546
    sget-object v10, Lp1/o0;->h:Lz0/E1;

    .line 547
    .line 548
    invoke-virtual {v6, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v10

    .line 552
    check-cast v10, LO1/c;

    .line 553
    .line 554
    invoke-interface {v10, v3}, LO1/c;->x0(F)I

    .line 555
    .line 556
    .line 557
    move-result v11

    .line 558
    move-object/from16 v26, v0

    .line 559
    .line 560
    invoke-interface {v10, v2}, LO1/c;->A1(F)F

    .line 561
    .line 562
    .line 563
    move-result v0

    .line 564
    float-to-int v0, v0

    .line 565
    invoke-interface {v10, v9}, LO1/c;->x0(F)I

    .line 566
    .line 567
    .line 568
    move-result v10

    .line 569
    add-int/2addr v10, v0

    .line 570
    int-to-float v0, v10

    .line 571
    const v10, -0x6eb5fbaf

    .line 572
    .line 573
    .line 574
    invoke-virtual {v6, v10}, Lz0/q;->P(I)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {v6, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v10

    .line 581
    invoke-virtual {v6, v0}, Lz0/q;->d(F)Z

    .line 582
    .line 583
    .line 584
    move-result v20

    .line 585
    or-int v10, v10, v20

    .line 586
    .line 587
    move/from16 v20, v3

    .line 588
    .line 589
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    if-nez v10, :cond_17

    .line 594
    .line 595
    if-ne v3, v14, :cond_18

    .line 596
    .line 597
    :cond_17
    new-instance v3, Lla/R1;

    .line 598
    .line 599
    invoke-direct {v3, v15, v0}, Lla/R1;-><init>(LX/d;F)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v6, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 603
    .line 604
    .line 605
    :cond_18
    move-object v0, v3

    .line 606
    check-cast v0, Loi/l;

    .line 607
    .line 608
    const/4 v10, 0x0

    .line 609
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 610
    .line 611
    .line 612
    const v3, -0x6eb5ef65

    .line 613
    .line 614
    .line 615
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 616
    .line 617
    .line 618
    invoke-virtual {v6, v2}, Lz0/q;->d(F)Z

    .line 619
    .line 620
    .line 621
    move-result v3

    .line 622
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v10

    .line 626
    if-nez v3, :cond_19

    .line 627
    .line 628
    if-ne v10, v14, :cond_1a

    .line 629
    .line 630
    :cond_19
    new-instance v10, Lla/f2$b;

    .line 631
    .line 632
    invoke-direct {v10, v2}, Lla/f2$b;-><init>(F)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v6, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    :cond_1a
    check-cast v10, Lla/f2$b;

    .line 639
    .line 640
    const/4 v3, 0x0

    .line 641
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 642
    .line 643
    .line 644
    const/16 v3, 0x36

    .line 645
    .line 646
    invoke-static {v1, v6, v3}, LW8/e;->c(LW8/c;Lz0/n;I)I

    .line 647
    .line 648
    .line 649
    move-result v1

    .line 650
    if-ltz v1, :cond_1b

    .line 651
    .line 652
    move/from16 v27, v9

    .line 653
    .line 654
    goto :goto_e

    .line 655
    :cond_1b
    new-instance v3, Ljava/lang/StringBuilder;

    .line 656
    .line 657
    move/from16 v27, v9

    .line 658
    .line 659
    const-string v9, "pages should be greater than or equal to 0. You have used "

    .line 660
    .line 661
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    const/16 v9, 0x2e

    .line 668
    .line 669
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 673
    .line 674
    .line 675
    move-result-object v3

    .line 676
    invoke-static {v3}, LR/d;->a(Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    :goto_e
    new-instance v3, LX/O;

    .line 680
    .line 681
    invoke-direct {v3, v1}, LX/O;-><init>(I)V

    .line 682
    .line 683
    .line 684
    const/16 v1, 0x1c

    .line 685
    .line 686
    const/4 v9, 0x0

    .line 687
    invoke-static {v15, v3, v6, v9, v1}, LEg/b;->c(LX/d;LX/O;Lz0/n;II)LO/v1;

    .line 688
    .line 689
    .line 690
    move-result-object v28

    .line 691
    const v1, -0x6eb572d9

    .line 692
    .line 693
    .line 694
    invoke-virtual {v6, v1}, Lz0/q;->P(I)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v6, v2}, Lz0/q;->d(F)Z

    .line 698
    .line 699
    .line 700
    move-result v1

    .line 701
    invoke-virtual {v6, v8}, Lz0/q;->e(I)Z

    .line 702
    .line 703
    .line 704
    move-result v3

    .line 705
    or-int/2addr v1, v3

    .line 706
    invoke-virtual {v6, v7}, Lz0/q;->e(I)Z

    .line 707
    .line 708
    .line 709
    move-result v3

    .line 710
    or-int/2addr v1, v3

    .line 711
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v3

    .line 715
    if-nez v1, :cond_1c

    .line 716
    .line 717
    if-ne v3, v14, :cond_1d

    .line 718
    .line 719
    :cond_1c
    new-instance v3, Lla/l2;

    .line 720
    .line 721
    invoke-direct {v3}, Lla/l2;-><init>()V

    .line 722
    .line 723
    .line 724
    invoke-virtual {v6, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 725
    .line 726
    .line 727
    :cond_1d
    move-object v9, v3

    .line 728
    check-cast v9, Lla/l2;

    .line 729
    .line 730
    const v1, -0x6eb5541c

    .line 731
    .line 732
    .line 733
    const/4 v3, 0x0

    .line 734
    invoke-static {v1, v6, v3}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object v1

    .line 738
    if-ne v1, v14, :cond_1e

    .line 739
    .line 740
    new-instance v1, LRb/A;

    .line 741
    .line 742
    move/from16 v18, v7

    .line 743
    .line 744
    const/4 v3, 0x3

    .line 745
    const/4 v7, 0x0

    .line 746
    invoke-direct {v1, v7, v3}, LRb/A;-><init>(Ljava/lang/String;I)V

    .line 747
    .line 748
    .line 749
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 750
    .line 751
    .line 752
    goto :goto_f

    .line 753
    :cond_1e
    move/from16 v18, v7

    .line 754
    .line 755
    const/4 v7, 0x0

    .line 756
    :goto_f
    check-cast v1, LRb/A;

    .line 757
    .line 758
    const/4 v3, 0x0

    .line 759
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 760
    .line 761
    .line 762
    sget-object v7, LS/e;->c:LS/e$l;

    .line 763
    .line 764
    invoke-static {v7, v4, v6, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 765
    .line 766
    .line 767
    move-result-object v4

    .line 768
    move-object v7, v1

    .line 769
    move v3, v2

    .line 770
    iget-wide v1, v6, Lz0/q;->T:J

    .line 771
    .line 772
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 773
    .line 774
    .line 775
    move-result v1

    .line 776
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 777
    .line 778
    .line 779
    move-result-object v2

    .line 780
    move/from16 v21, v1

    .line 781
    .line 782
    invoke-static {v5, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 783
    .line 784
    .line 785
    move-result-object v1

    .line 786
    sget-object v29, Lo1/g;->I:Lo1/g$a;

    .line 787
    .line 788
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 789
    .line 790
    .line 791
    move/from16 v29, v3

    .line 792
    .line 793
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 794
    .line 795
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 796
    .line 797
    .line 798
    move-object/from16 v30, v7

    .line 799
    .line 800
    iget-boolean v7, v6, Lz0/q;->S:Z

    .line 801
    .line 802
    if-eqz v7, :cond_1f

    .line 803
    .line 804
    invoke-virtual {v6, v3}, Lz0/q;->H(Loi/a;)V

    .line 805
    .line 806
    .line 807
    goto :goto_10

    .line 808
    :cond_1f
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 809
    .line 810
    .line 811
    :goto_10
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 812
    .line 813
    invoke-static {v4, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 814
    .line 815
    .line 816
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 817
    .line 818
    invoke-static {v2, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 819
    .line 820
    .line 821
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 822
    .line 823
    .line 824
    move-result-object v2

    .line 825
    move/from16 v21, v8

    .line 826
    .line 827
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 828
    .line 829
    invoke-static {v6, v2, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 830
    .line 831
    .line 832
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 833
    .line 834
    invoke-static {v6, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 835
    .line 836
    .line 837
    move-object/from16 v31, v9

    .line 838
    .line 839
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 840
    .line 841
    invoke-static {v1, v9, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 842
    .line 843
    .line 844
    const/high16 v1, 0x3f800000    # 1.0f

    .line 845
    .line 846
    invoke-static {v5, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 847
    .line 848
    .line 849
    move-result-object v1

    .line 850
    invoke-static {v1}, LKf/f;->g(LO0/i;)LO0/i;

    .line 851
    .line 852
    .line 853
    move-result-object v1

    .line 854
    move-object/from16 v32, v10

    .line 855
    .line 856
    sget-object v10, LO0/c$a;->a:LO0/e;

    .line 857
    .line 858
    move-object/from16 v33, v15

    .line 859
    .line 860
    const/4 v15, 0x0

    .line 861
    invoke-static {v10, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 862
    .line 863
    .line 864
    move-result-object v10

    .line 865
    iget-wide v12, v6, Lz0/q;->T:J

    .line 866
    .line 867
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 868
    .line 869
    .line 870
    move-result v12

    .line 871
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 872
    .line 873
    .line 874
    move-result-object v13

    .line 875
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 876
    .line 877
    .line 878
    move-result-object v1

    .line 879
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 880
    .line 881
    .line 882
    iget-boolean v15, v6, Lz0/q;->S:Z

    .line 883
    .line 884
    if-eqz v15, :cond_20

    .line 885
    .line 886
    invoke-virtual {v6, v3}, Lz0/q;->H(Loi/a;)V

    .line 887
    .line 888
    .line 889
    goto :goto_11

    .line 890
    :cond_20
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 891
    .line 892
    .line 893
    :goto_11
    invoke-static {v10, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 894
    .line 895
    .line 896
    invoke-static {v13, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 897
    .line 898
    .line 899
    invoke-static {v12, v6, v8, v6, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 900
    .line 901
    .line 902
    invoke-static {v1, v9, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 903
    .line 904
    .line 905
    const v1, 0x5ce41698

    .line 906
    .line 907
    .line 908
    invoke-virtual {v6, v1}, Lz0/q;->P(I)V

    .line 909
    .line 910
    .line 911
    if-eqz v26, :cond_23

    .line 912
    .line 913
    sub-float v2, v29, v20

    .line 914
    .line 915
    const/4 v1, 0x0

    .line 916
    const/4 v3, 0x1

    .line 917
    invoke-static {v5, v1, v2, v3}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 918
    .line 919
    .line 920
    move-result-object v1

    .line 921
    const v2, 0x5ce443de

    .line 922
    .line 923
    .line 924
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 925
    .line 926
    .line 927
    invoke-virtual {v6, v11}, Lz0/q;->e(I)Z

    .line 928
    .line 929
    .line 930
    move-result v2

    .line 931
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 932
    .line 933
    .line 934
    move-result v3

    .line 935
    or-int/2addr v2, v3

    .line 936
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v3

    .line 940
    if-nez v2, :cond_21

    .line 941
    .line 942
    if-ne v3, v14, :cond_22

    .line 943
    .line 944
    :cond_21
    new-instance v3, Lla/S1;

    .line 945
    .line 946
    invoke-direct {v3, v0, v11}, Lla/S1;-><init>(Loi/l;I)V

    .line 947
    .line 948
    .line 949
    invoke-virtual {v6, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 950
    .line 951
    .line 952
    :cond_22
    check-cast v3, Loi/l;

    .line 953
    .line 954
    const/4 v10, 0x0

    .line 955
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 956
    .line 957
    .line 958
    invoke-static {v1, v3}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 959
    .line 960
    .line 961
    move-result-object v1

    .line 962
    const/4 v4, 0x0

    .line 963
    move-object v2, v5

    .line 964
    const/4 v5, 0x0

    .line 965
    const/4 v3, 0x0

    .line 966
    const v7, 0x36000

    .line 967
    .line 968
    .line 969
    const/16 v8, 0xc

    .line 970
    .line 971
    move-object/from16 v12, v16

    .line 972
    .line 973
    move/from16 v15, v18

    .line 974
    .line 975
    move/from16 v13, v21

    .line 976
    .line 977
    move-object/from16 v9, v30

    .line 978
    .line 979
    move-object/from16 v16, v2

    .line 980
    .line 981
    move-object/from16 v2, v17

    .line 982
    .line 983
    move/from16 v17, v20

    .line 984
    .line 985
    invoke-static/range {v1 .. v8}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 986
    .line 987
    .line 988
    goto :goto_12

    .line 989
    :cond_23
    move-object/from16 v12, v16

    .line 990
    .line 991
    move/from16 v15, v18

    .line 992
    .line 993
    move/from16 v17, v20

    .line 994
    .line 995
    move/from16 v13, v21

    .line 996
    .line 997
    move-object/from16 v9, v30

    .line 998
    .line 999
    const/4 v10, 0x0

    .line 1000
    move-object/from16 v16, v5

    .line 1001
    .line 1002
    :goto_12
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 1003
    .line 1004
    .line 1005
    if-eqz v12, :cond_24

    .line 1006
    .line 1007
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v1

    .line 1011
    if-eqz v1, :cond_24

    .line 1012
    .line 1013
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v1

    .line 1017
    if-eqz v1, :cond_24

    .line 1018
    .line 1019
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v7

    .line 1023
    move-object v2, v7

    .line 1024
    goto :goto_13

    .line 1025
    :cond_24
    const/4 v2, 0x0

    .line 1026
    :goto_13
    const v1, 0x5ce46f6b

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {v6, v1}, Lz0/q;->P(I)V

    .line 1030
    .line 1031
    .line 1032
    if-eqz v2, :cond_2a

    .line 1033
    .line 1034
    invoke-interface/range {v24 .. v24}, Ljava/util/List;->size()I

    .line 1035
    .line 1036
    .line 1037
    move-result v1

    .line 1038
    const/4 v3, 0x6

    .line 1039
    if-lt v1, v3, :cond_25

    .line 1040
    .line 1041
    const/4 v10, 0x1

    .line 1042
    goto :goto_14

    .line 1043
    :cond_25
    const/4 v10, 0x0

    .line 1044
    :goto_14
    const/16 v18, 0x0

    .line 1045
    .line 1046
    const/16 v20, 0x0

    .line 1047
    .line 1048
    move/from16 v3, v17

    .line 1049
    .line 1050
    const/16 v17, 0x0

    .line 1051
    .line 1052
    const/16 v21, 0xb

    .line 1053
    .line 1054
    move/from16 v19, v3

    .line 1055
    .line 1056
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v1

    .line 1060
    move/from16 v17, v19

    .line 1061
    .line 1062
    const v3, 0x5ce4a5db

    .line 1063
    .line 1064
    .line 1065
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 1066
    .line 1067
    .line 1068
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1069
    .line 1070
    .line 1071
    move-result v3

    .line 1072
    invoke-virtual {v6, v15}, Lz0/q;->e(I)Z

    .line 1073
    .line 1074
    .line 1075
    move-result v4

    .line 1076
    or-int/2addr v3, v4

    .line 1077
    invoke-virtual {v6, v11}, Lz0/q;->e(I)Z

    .line 1078
    .line 1079
    .line 1080
    move-result v4

    .line 1081
    or-int/2addr v3, v4

    .line 1082
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v4

    .line 1086
    if-nez v3, :cond_26

    .line 1087
    .line 1088
    if-ne v4, v14, :cond_27

    .line 1089
    .line 1090
    :cond_26
    new-instance v4, Lla/T1;

    .line 1091
    .line 1092
    invoke-direct {v4, v0, v15, v11}, Lla/T1;-><init>(Loi/l;II)V

    .line 1093
    .line 1094
    .line 1095
    invoke-virtual {v6, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1096
    .line 1097
    .line 1098
    :cond_27
    check-cast v4, Loi/l;

    .line 1099
    .line 1100
    const/4 v3, 0x0

    .line 1101
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 1102
    .line 1103
    .line 1104
    invoke-static {v1, v4}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v1

    .line 1108
    move-object/from16 v12, p0

    .line 1109
    .line 1110
    iget-object v0, v12, Lla/k2;->i:Lla/J;

    .line 1111
    .line 1112
    if-eqz v10, :cond_28

    .line 1113
    .line 1114
    if-eqz v0, :cond_28

    .line 1115
    .line 1116
    const/4 v4, 0x1

    .line 1117
    goto :goto_15

    .line 1118
    :cond_28
    const/4 v4, 0x0

    .line 1119
    :goto_15
    if-eqz v10, :cond_29

    .line 1120
    .line 1121
    move-object v5, v0

    .line 1122
    goto :goto_16

    .line 1123
    :cond_29
    const/4 v5, 0x0

    .line 1124
    :goto_16
    const/16 v8, 0xc

    .line 1125
    .line 1126
    const/4 v3, 0x0

    .line 1127
    const/4 v7, 0x0

    .line 1128
    invoke-static/range {v1 .. v8}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 1129
    .line 1130
    .line 1131
    :goto_17
    move-object v14, v6

    .line 1132
    const/4 v3, 0x0

    .line 1133
    goto :goto_18

    .line 1134
    :cond_2a
    move-object/from16 v12, p0

    .line 1135
    .line 1136
    goto :goto_17

    .line 1137
    :goto_18
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 1138
    .line 1139
    .line 1140
    const/4 v3, 0x1

    .line 1141
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 1142
    .line 1143
    .line 1144
    sget-object v0, LRb/n;->o:Lz0/E1;

    .line 1145
    .line 1146
    invoke-virtual {v0, v9}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v0

    .line 1150
    move-object v1, v0

    .line 1151
    new-instance v0, Lla/f2$a;

    .line 1152
    .line 1153
    move v9, v13

    .line 1154
    move v8, v15

    .line 1155
    move/from16 v2, v17

    .line 1156
    .line 1157
    move-object/from16 v10, v24

    .line 1158
    .line 1159
    move-object/from16 v11, v25

    .line 1160
    .line 1161
    move-object/from16 v7, v26

    .line 1162
    .line 1163
    move/from16 v5, v27

    .line 1164
    .line 1165
    move-object/from16 v6, v28

    .line 1166
    .line 1167
    move-object/from16 v4, v32

    .line 1168
    .line 1169
    move-object v15, v1

    .line 1170
    move v13, v3

    .line 1171
    move-object/from16 v1, v31

    .line 1172
    .line 1173
    move-object/from16 v3, v33

    .line 1174
    .line 1175
    invoke-direct/range {v0 .. v12}, Lla/f2$a;-><init>(Lla/l2;FLX/d;Lla/f2$b;FLO/v1;Lcom/apple/android/music/mediaapi/models/internals/Relationship;IILjava/util/List;LRb/A;Lla/k2;)V

    .line 1176
    .line 1177
    .line 1178
    const v1, -0x6ac9d2dd

    .line 1179
    .line 1180
    .line 1181
    invoke-static {v1, v13, v0, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v0

    .line 1185
    const/16 v1, 0x38

    .line 1186
    .line 1187
    invoke-static {v15, v0, v14, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 1188
    .line 1189
    .line 1190
    invoke-virtual {v14, v13}, Lz0/q;->Y(Z)V

    .line 1191
    .line 1192
    .line 1193
    :goto_19
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v0

    .line 1197
    if-eqz v0, :cond_2b

    .line 1198
    .line 1199
    new-instance v1, Lcom/apple/android/music/library3/O;

    .line 1200
    .line 1201
    const/4 v2, 0x1

    .line 1202
    move/from16 v13, p2

    .line 1203
    .line 1204
    invoke-direct {v1, v13, v2, v12}, Lcom/apple/android/music/library3/O;-><init>(IILjava/lang/Object;)V

    .line 1205
    .line 1206
    .line 1207
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 1208
    .line 1209
    :cond_2b
    return-void
.end method

.method public static final f(Ljava/util/List;IILjava/lang/String;LZ2/c;Lla/K;Lz0/n;I)V
    .locals 17

    .line 1
    move/from16 v2, p1

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    const v0, 0x418f6c9c

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p6

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    move-object/from16 v1, p0

    .line 17
    .line 18
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int v0, p7, v0

    .line 28
    .line 29
    invoke-virtual {v11, v2}, Lz0/q;->e(I)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    const/16 v4, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v4, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v4

    .line 41
    invoke-virtual {v11, v3}, Lz0/q;->e(I)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    const/16 v4, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v4, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v4

    .line 53
    move-object/from16 v4, p3

    .line 54
    .line 55
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_3

    .line 60
    .line 61
    const/16 v6, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v6, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v6

    .line 67
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    const/16 v13, 0x4000

    .line 72
    .line 73
    if-eqz v6, :cond_4

    .line 74
    .line 75
    move v6, v13

    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/16 v6, 0x2000

    .line 78
    .line 79
    :goto_4
    or-int/2addr v0, v6

    .line 80
    move-object/from16 v6, p5

    .line 81
    .line 82
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_5

    .line 87
    .line 88
    const/high16 v7, 0x20000

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_5
    const/high16 v7, 0x10000

    .line 92
    .line 93
    :goto_5
    or-int/2addr v0, v7

    .line 94
    const v7, 0x12493

    .line 95
    .line 96
    .line 97
    and-int/2addr v7, v0

    .line 98
    const v8, 0x12492

    .line 99
    .line 100
    .line 101
    if-ne v7, v8, :cond_7

    .line 102
    .line 103
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    if-nez v7, :cond_6

    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_6
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_c

    .line 114
    .line 115
    :cond_7
    :goto_6
    add-int v7, v2, v3

    .line 116
    .line 117
    const/4 v14, 0x1

    .line 118
    sub-int/2addr v7, v14

    .line 119
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 120
    .line 121
    .line 122
    move-result v8

    .line 123
    if-le v7, v8, :cond_8

    .line 124
    .line 125
    move v15, v8

    .line 126
    goto :goto_7

    .line 127
    :cond_8
    move v15, v7

    .line 128
    :goto_7
    if-le v2, v15, :cond_9

    .line 129
    .line 130
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    if-eqz v8, :cond_11

    .line 135
    .line 136
    new-instance v0, LSb/T2;

    .line 137
    .line 138
    move/from16 v7, p7

    .line 139
    .line 140
    invoke-direct/range {v0 .. v7}, LSb/T2;-><init>(Ljava/util/List;IILjava/lang/String;LZ2/c;Lla/K;I)V

    .line 141
    .line 142
    .line 143
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 144
    .line 145
    return-void

    .line 146
    :cond_9
    move v1, v2

    .line 147
    move-object v2, v5

    .line 148
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 149
    .line 150
    sget-object v4, LS/e;->c:LS/e$l;

    .line 151
    .line 152
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 153
    .line 154
    const/4 v6, 0x0

    .line 155
    invoke-static {v4, v5, v11, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    iget-wide v7, v11, Lz0/q;->T:J

    .line 160
    .line 161
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    invoke-static {v3, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 174
    .line 175
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 179
    .line 180
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 181
    .line 182
    .line 183
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 184
    .line 185
    if-eqz v10, :cond_a

    .line 186
    .line 187
    invoke-virtual {v11, v9}, Lz0/q;->H(Loi/a;)V

    .line 188
    .line 189
    .line 190
    goto :goto_8

    .line 191
    :cond_a
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 192
    .line 193
    .line 194
    :goto_8
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 195
    .line 196
    invoke-static {v4, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 200
    .line 201
    invoke-static {v7, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 202
    .line 203
    .line 204
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 209
    .line 210
    invoke-static {v11, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 211
    .line 212
    .line 213
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 214
    .line 215
    invoke-static {v11, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 216
    .line 217
    .line 218
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 219
    .line 220
    invoke-static {v8, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 221
    .line 222
    .line 223
    const v4, -0x381e600

    .line 224
    .line 225
    .line 226
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 227
    .line 228
    .line 229
    if-gt v1, v15, :cond_f

    .line 230
    .line 231
    move-object v4, v3

    .line 232
    move v3, v1

    .line 233
    :goto_9
    sget-object v5, LRb/n;->h:Lz0/E1;

    .line 234
    .line 235
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    check-cast v5, LZb/g;

    .line 240
    .line 241
    move-object v7, v5

    .line 242
    sget-object v5, LW8/d;->Swiping:LW8/d;

    .line 243
    .line 244
    if-le v3, v1, :cond_b

    .line 245
    .line 246
    move v8, v14

    .line 247
    goto :goto_a

    .line 248
    :cond_b
    move v8, v6

    .line 249
    :goto_a
    const v9, -0x381b9e8

    .line 250
    .line 251
    .line 252
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 253
    .line 254
    .line 255
    const v9, 0xe000

    .line 256
    .line 257
    .line 258
    and-int/2addr v9, v0

    .line 259
    if-ne v9, v13, :cond_c

    .line 260
    .line 261
    move v9, v14

    .line 262
    goto :goto_b

    .line 263
    :cond_c
    move v9, v6

    .line 264
    :goto_b
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    if-nez v9, :cond_d

    .line 269
    .line 270
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 271
    .line 272
    if-ne v10, v9, :cond_e

    .line 273
    .line 274
    :cond_d
    new-instance v10, Lla/Z1;

    .line 275
    .line 276
    invoke-direct {v10, v2}, Lla/Z1;-><init>(LZ2/c;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    check-cast v10, Loi/q;

    .line 283
    .line 284
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 285
    .line 286
    .line 287
    shl-int/lit8 v9, v0, 0x6

    .line 288
    .line 289
    and-int/lit16 v12, v9, 0x380

    .line 290
    .line 291
    const v16, 0x6000c06

    .line 292
    .line 293
    .line 294
    or-int v12, v12, v16

    .line 295
    .line 296
    const/high16 v16, 0x70000

    .line 297
    .line 298
    and-int v16, v9, v16

    .line 299
    .line 300
    or-int v12, v12, v16

    .line 301
    .line 302
    const/high16 v16, 0x1c00000

    .line 303
    .line 304
    and-int v9, v9, v16

    .line 305
    .line 306
    or-int/2addr v12, v9

    .line 307
    move v9, v6

    .line 308
    move v6, v8

    .line 309
    move-object v8, v10

    .line 310
    const/4 v10, 0x0

    .line 311
    move-object v2, v4

    .line 312
    move-object v1, v7

    .line 313
    move v13, v9

    .line 314
    move-object/from16 v4, p0

    .line 315
    .line 316
    move-object/from16 v7, p3

    .line 317
    .line 318
    move-object/from16 v9, p5

    .line 319
    .line 320
    invoke-interface/range {v1 .. v12}, LZb/g;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 321
    .line 322
    .line 323
    if-eq v3, v15, :cond_10

    .line 324
    .line 325
    add-int/lit8 v3, v3, 0x1

    .line 326
    .line 327
    move/from16 v1, p1

    .line 328
    .line 329
    move-object v4, v2

    .line 330
    move v6, v13

    .line 331
    const/16 v13, 0x4000

    .line 332
    .line 333
    move-object/from16 v2, p4

    .line 334
    .line 335
    goto :goto_9

    .line 336
    :cond_f
    move v13, v6

    .line 337
    :cond_10
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 341
    .line 342
    .line 343
    :goto_c
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 344
    .line 345
    .line 346
    move-result-object v8

    .line 347
    if-eqz v8, :cond_11

    .line 348
    .line 349
    new-instance v0, Lla/a2;

    .line 350
    .line 351
    move-object/from16 v1, p0

    .line 352
    .line 353
    move/from16 v2, p1

    .line 354
    .line 355
    move/from16 v3, p2

    .line 356
    .line 357
    move-object/from16 v4, p3

    .line 358
    .line 359
    move-object/from16 v5, p4

    .line 360
    .line 361
    move-object/from16 v6, p5

    .line 362
    .line 363
    move/from16 v7, p7

    .line 364
    .line 365
    invoke-direct/range {v0 .. v7}, Lla/a2;-><init>(Ljava/util/List;IILjava/lang/String;LZ2/c;Lla/K;I)V

    .line 366
    .line 367
    .line 368
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 369
    .line 370
    :cond_11
    return-void
.end method
