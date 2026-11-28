.class public final Lcom/apple/android/music/player2/G;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "I",
            "Lcom/apple/android/music/player2/H$a;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;Z",
            "Ljava/lang/String;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p5

    .line 2
    .line 3
    move/from16 v8, p7

    .line 4
    .line 5
    const-string v0, "contentDescription"

    .line 6
    .line 7
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, -0x7946825e

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p6

    .line 14
    .line 15
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    and-int/lit8 v0, p8, 0x1

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    or-int/lit8 v2, v8, 0x6

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v2, 0x2

    .line 39
    :goto_0
    or-int/2addr v2, v8

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move v2, v8

    .line 42
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 43
    .line 44
    if-nez v3, :cond_4

    .line 45
    .line 46
    invoke-virtual {v5, p1}, Lz0/q;->e(I)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    const/16 v3, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    const/16 v3, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v2, v3

    .line 58
    :cond_4
    and-int/lit16 v3, v8, 0x180

    .line 59
    .line 60
    if-nez v3, :cond_6

    .line 61
    .line 62
    invoke-virtual {v5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_5

    .line 67
    .line 68
    const/16 v3, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_5
    const/16 v3, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v2, v3

    .line 74
    :cond_6
    and-int/lit8 v3, p8, 0x8

    .line 75
    .line 76
    if-eqz v3, :cond_7

    .line 77
    .line 78
    or-int/lit16 v2, v2, 0xc00

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_7
    and-int/lit16 v4, v8, 0xc00

    .line 82
    .line 83
    if-nez v4, :cond_9

    .line 84
    .line 85
    invoke-virtual {v5, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_8

    .line 90
    .line 91
    const/16 v6, 0x800

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_8
    const/16 v6, 0x400

    .line 95
    .line 96
    :goto_4
    or-int/2addr v2, v6

    .line 97
    :cond_9
    :goto_5
    and-int/lit8 v6, p8, 0x10

    .line 98
    .line 99
    if-eqz v6, :cond_b

    .line 100
    .line 101
    or-int/lit16 v2, v2, 0x6000

    .line 102
    .line 103
    :cond_a
    move/from16 v9, p4

    .line 104
    .line 105
    goto :goto_7

    .line 106
    :cond_b
    and-int/lit16 v9, v8, 0x6000

    .line 107
    .line 108
    if-nez v9, :cond_a

    .line 109
    .line 110
    move/from16 v9, p4

    .line 111
    .line 112
    invoke-virtual {v5, v9}, Lz0/q;->c(Z)Z

    .line 113
    .line 114
    .line 115
    move-result v10

    .line 116
    if-eqz v10, :cond_c

    .line 117
    .line 118
    const/16 v10, 0x4000

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_c
    const/16 v10, 0x2000

    .line 122
    .line 123
    :goto_6
    or-int/2addr v2, v10

    .line 124
    :goto_7
    const/high16 v10, 0x30000

    .line 125
    .line 126
    and-int/2addr v10, v8

    .line 127
    if-nez v10, :cond_e

    .line 128
    .line 129
    invoke-virtual {v5, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    if-eqz v10, :cond_d

    .line 134
    .line 135
    const/high16 v10, 0x20000

    .line 136
    .line 137
    goto :goto_8

    .line 138
    :cond_d
    const/high16 v10, 0x10000

    .line 139
    .line 140
    :goto_8
    or-int/2addr v2, v10

    .line 141
    :cond_e
    const v10, 0x12493

    .line 142
    .line 143
    .line 144
    and-int/2addr v10, v2

    .line 145
    const v11, 0x12492

    .line 146
    .line 147
    .line 148
    if-ne v10, v11, :cond_10

    .line 149
    .line 150
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-nez v10, :cond_f

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_f
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 158
    .line 159
    .line 160
    move-object v1, p0

    .line 161
    move-object v4, p3

    .line 162
    move-object p0, v5

    .line 163
    move v5, v9

    .line 164
    goto :goto_b

    .line 165
    :cond_10
    :goto_9
    if-eqz v0, :cond_11

    .line 166
    .line 167
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 168
    .line 169
    :cond_11
    move-object v0, p0

    .line 170
    if-eqz v3, :cond_12

    .line 171
    .line 172
    const/4 p0, 0x0

    .line 173
    goto :goto_a

    .line 174
    :cond_12
    move-object p0, p3

    .line 175
    :goto_a
    const/4 v3, 0x1

    .line 176
    if-eqz v6, :cond_13

    .line 177
    .line 178
    move v9, v3

    .line 179
    :cond_13
    new-instance v4, Lcom/apple/android/music/player2/G$a;

    .line 180
    .line 181
    invoke-direct {v4, p1, v9, p2, v7}, Lcom/apple/android/music/player2/G$a;-><init>(IZLcom/apple/android/music/player2/H$a;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    const v6, -0x5fb7e9a

    .line 185
    .line 186
    .line 187
    invoke-static {v6, v3, v4, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    and-int/lit8 v3, v2, 0xe

    .line 192
    .line 193
    or-int/lit16 v3, v3, 0x6000

    .line 194
    .line 195
    shr-int/lit8 v2, v2, 0x3

    .line 196
    .line 197
    and-int/lit8 v6, v2, 0x70

    .line 198
    .line 199
    or-int/2addr v3, v6

    .line 200
    and-int/lit16 v6, v2, 0x380

    .line 201
    .line 202
    or-int/2addr v3, v6

    .line 203
    and-int/lit16 v2, v2, 0x1c00

    .line 204
    .line 205
    or-int v6, v3, v2

    .line 206
    .line 207
    move-object v2, p0

    .line 208
    move-object v1, p2

    .line 209
    move v3, v9

    .line 210
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/player2/G;->c(LO0/i;Lcom/apple/android/music/player2/H$a;Loi/a;ZLH0/h;Lz0/n;I)V

    .line 211
    .line 212
    .line 213
    move-object v1, v0

    .line 214
    move-object v4, v2

    .line 215
    move-object p0, v5

    .line 216
    move v5, v3

    .line 217
    :goto_b
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    if-eqz p0, :cond_14

    .line 222
    .line 223
    new-instance v0, Lcom/apple/android/music/player2/D;

    .line 224
    .line 225
    move v2, p1

    .line 226
    move-object v3, p2

    .line 227
    move-object v6, v7

    .line 228
    move v7, v8

    .line 229
    move/from16 v8, p8

    .line 230
    .line 231
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/player2/D;-><init>(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;II)V

    .line 232
    .line 233
    .line 234
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 235
    .line 236
    :cond_14
    return-void
.end method

.method public static final b(LO0/i;Lcom/apple/android/music/player2/H$a;Loi/a;ZLH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const-string v0, "onClick"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x638679bb

    .line 7
    .line 8
    .line 9
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    and-int/lit8 p5, p6, 0x6

    .line 14
    .line 15
    if-nez p5, :cond_1

    .line 16
    .line 17
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p5

    .line 21
    if-eqz p5, :cond_0

    .line 22
    .line 23
    const/4 p5, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p5, 0x2

    .line 26
    :goto_0
    or-int/2addr p5, p6

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move p5, p6

    .line 29
    :goto_1
    and-int/lit8 v0, p6, 0x30

    .line 30
    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const/16 v0, 0x20

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/16 v0, 0x10

    .line 43
    .line 44
    :goto_2
    or-int/2addr p5, v0

    .line 45
    :cond_3
    and-int/lit16 v0, p6, 0x180

    .line 46
    .line 47
    if-nez v0, :cond_5

    .line 48
    .line 49
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    const/16 v0, 0x100

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    const/16 v0, 0x80

    .line 59
    .line 60
    :goto_3
    or-int/2addr p5, v0

    .line 61
    :cond_5
    and-int/lit16 v0, p6, 0xc00

    .line 62
    .line 63
    if-nez v0, :cond_7

    .line 64
    .line 65
    invoke-virtual {v6, p3}, Lz0/q;->c(Z)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    const/16 v0, 0x800

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_6
    const/16 v0, 0x400

    .line 75
    .line 76
    :goto_4
    or-int/2addr p5, v0

    .line 77
    :cond_7
    and-int/lit16 v0, p6, 0x6000

    .line 78
    .line 79
    if-nez v0, :cond_9

    .line 80
    .line 81
    invoke-virtual {v6, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_8

    .line 86
    .line 87
    const/16 v0, 0x4000

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_8
    const/16 v0, 0x2000

    .line 91
    .line 92
    :goto_5
    or-int/2addr p5, v0

    .line 93
    :cond_9
    and-int/lit16 v0, p5, 0x2493

    .line 94
    .line 95
    const/16 v1, 0x2492

    .line 96
    .line 97
    if-ne v0, v1, :cond_b

    .line 98
    .line 99
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_a

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_a
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 107
    .line 108
    .line 109
    move v4, p3

    .line 110
    move-object p3, p2

    .line 111
    move-object p2, p1

    .line 112
    move-object p1, p0

    .line 113
    goto :goto_7

    .line 114
    :cond_b
    :goto_6
    new-instance v0, Lcom/apple/android/music/player2/F;

    .line 115
    .line 116
    invoke-direct {v0, p4}, Lcom/apple/android/music/player2/F;-><init>(LH0/h;)V

    .line 117
    .line 118
    .line 119
    const v1, -0x6de380ff

    .line 120
    .line 121
    .line 122
    const/4 v2, 0x1

    .line 123
    invoke-static {v1, v2, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    and-int/lit8 v0, p5, 0xe

    .line 128
    .line 129
    or-int/lit16 v0, v0, 0x6000

    .line 130
    .line 131
    and-int/lit8 v1, p5, 0x70

    .line 132
    .line 133
    or-int/2addr v0, v1

    .line 134
    and-int/lit16 v1, p5, 0x380

    .line 135
    .line 136
    or-int/2addr v0, v1

    .line 137
    and-int/lit16 p5, p5, 0x1c00

    .line 138
    .line 139
    or-int v7, v0, p5

    .line 140
    .line 141
    move-object v1, p0

    .line 142
    move-object v2, p1

    .line 143
    move-object v3, p2

    .line 144
    move v4, p3

    .line 145
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/player2/G;->c(LO0/i;Lcom/apple/android/music/player2/H$a;Loi/a;ZLH0/h;Lz0/n;I)V

    .line 146
    .line 147
    .line 148
    move-object p1, v1

    .line 149
    move-object p2, v2

    .line 150
    move-object p3, v3

    .line 151
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_c

    .line 156
    .line 157
    new-instance p0, Lcom/apple/android/music/player2/C;

    .line 158
    .line 159
    move-object p5, p4

    .line 160
    move p4, v4

    .line 161
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/player2/C;-><init>(LO0/i;Lcom/apple/android/music/player2/H$a;Loi/a;ZLH0/h;I)V

    .line 162
    .line 163
    .line 164
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 165
    .line 166
    :cond_c
    return-void
.end method

.method public static final c(LO0/i;Lcom/apple/android/music/player2/H$a;Loi/a;ZLH0/h;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v0, p4

    .line 10
    .line 11
    move/from16 v10, p6

    .line 12
    .line 13
    const v5, -0x42c291de

    .line 14
    .line 15
    .line 16
    move-object/from16 v6, p5

    .line 17
    .line 18
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v11

    .line 22
    and-int/lit8 v5, v10, 0x6

    .line 23
    .line 24
    const/4 v6, 0x2

    .line 25
    if-nez v5, :cond_1

    .line 26
    .line 27
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    const/4 v5, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v5, v6

    .line 36
    :goto_0
    or-int/2addr v5, v10

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v5, v10

    .line 39
    :goto_1
    and-int/lit8 v7, v10, 0x30

    .line 40
    .line 41
    if-nez v7, :cond_3

    .line 42
    .line 43
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_2

    .line 48
    .line 49
    const/16 v7, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v7, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v5, v7

    .line 55
    :cond_3
    and-int/lit16 v7, v10, 0x180

    .line 56
    .line 57
    if-nez v7, :cond_5

    .line 58
    .line 59
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_4

    .line 64
    .line 65
    const/16 v7, 0x100

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v7, 0x80

    .line 69
    .line 70
    :goto_3
    or-int/2addr v5, v7

    .line 71
    :cond_5
    and-int/lit16 v7, v10, 0xc00

    .line 72
    .line 73
    if-nez v7, :cond_7

    .line 74
    .line 75
    invoke-virtual {v11, v4}, Lz0/q;->c(Z)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_6

    .line 80
    .line 81
    const/16 v7, 0x800

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    const/16 v7, 0x400

    .line 85
    .line 86
    :goto_4
    or-int/2addr v5, v7

    .line 87
    :cond_7
    and-int/lit16 v7, v10, 0x6000

    .line 88
    .line 89
    if-nez v7, :cond_9

    .line 90
    .line 91
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_8

    .line 96
    .line 97
    const/16 v7, 0x4000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v7, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v5, v7

    .line 103
    :cond_9
    move v12, v5

    .line 104
    and-int/lit16 v5, v12, 0x2493

    .line 105
    .line 106
    const/16 v7, 0x2492

    .line 107
    .line 108
    if-ne v5, v7, :cond_b

    .line 109
    .line 110
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-nez v5, :cond_a

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_a
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_9

    .line 121
    .line 122
    :cond_b
    :goto_6
    sget-object v13, LO0/c$a;->e:LO0/e;

    .line 123
    .line 124
    sget-object v14, La0/h;->a:La0/g;

    .line 125
    .line 126
    invoke-static {v1, v14}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    const/4 v15, 0x0

    .line 131
    if-eqz p2, :cond_d

    .line 132
    .line 133
    const/4 v5, 0x0

    .line 134
    iget-wide v7, v2, Lcom/apple/android/music/player2/H$a;->c:J

    .line 135
    .line 136
    invoke-static {v5, v6, v7, v8, v15}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    const v6, 0x3346941f

    .line 141
    .line 142
    .line 143
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 151
    .line 152
    if-ne v6, v7, :cond_c

    .line 153
    .line 154
    invoke-static {v11}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    :cond_c
    check-cast v6, LQ/k;

    .line 159
    .line 160
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 161
    .line 162
    .line 163
    const/16 v9, 0x18

    .line 164
    .line 165
    const/4 v7, 0x0

    .line 166
    move-object v8, v6

    .line 167
    move v6, v4

    .line 168
    move-object v4, v8

    .line 169
    move-object/from16 v8, p2

    .line 170
    .line 171
    invoke-static/range {v3 .. v9}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    :cond_d
    iget-object v4, v2, Lcom/apple/android/music/player2/H$a;->e:LV0/y;

    .line 176
    .line 177
    iget-object v5, v2, Lcom/apple/android/music/player2/H$a;->f:LV0/y;

    .line 178
    .line 179
    if-eqz p3, :cond_e

    .line 180
    .line 181
    iget-wide v4, v4, LV0/y;->a:J

    .line 182
    .line 183
    goto :goto_7

    .line 184
    :cond_e
    iget-wide v4, v5, LV0/y;->a:J

    .line 185
    .line 186
    :goto_7
    invoke-static {v3, v4, v5, v14}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    iget v4, v2, Lcom/apple/android/music/player2/H$a;->a:F

    .line 191
    .line 192
    invoke-static {v3, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-static {v13, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    iget-wide v5, v11, Lz0/q;->T:J

    .line 201
    .line 202
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    invoke-static {v3, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 215
    .line 216
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 220
    .line 221
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 222
    .line 223
    .line 224
    iget-boolean v8, v11, Lz0/q;->S:Z

    .line 225
    .line 226
    if-eqz v8, :cond_f

    .line 227
    .line 228
    invoke-virtual {v11, v7}, Lz0/q;->H(Loi/a;)V

    .line 229
    .line 230
    .line 231
    goto :goto_8

    .line 232
    :cond_f
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 233
    .line 234
    .line 235
    :goto_8
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 236
    .line 237
    invoke-static {v4, v7, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 238
    .line 239
    .line 240
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 241
    .line 242
    invoke-static {v6, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 243
    .line 244
    .line 245
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 250
    .line 251
    invoke-static {v11, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 252
    .line 253
    .line 254
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 255
    .line 256
    invoke-static {v11, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 257
    .line 258
    .line 259
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 260
    .line 261
    invoke-static {v3, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 262
    .line 263
    .line 264
    shr-int/lit8 v3, v12, 0xc

    .line 265
    .line 266
    and-int/lit8 v3, v3, 0xe

    .line 267
    .line 268
    const/4 v4, 0x1

    .line 269
    invoke-static {v3, v0, v11, v4}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 270
    .line 271
    .line 272
    :goto_9
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    if-eqz v7, :cond_10

    .line 277
    .line 278
    new-instance v0, Lcom/apple/android/music/player2/E;

    .line 279
    .line 280
    move-object/from16 v3, p2

    .line 281
    .line 282
    move/from16 v4, p3

    .line 283
    .line 284
    move-object/from16 v5, p4

    .line 285
    .line 286
    move v6, v10

    .line 287
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player2/E;-><init>(LO0/i;Lcom/apple/android/music/player2/H$a;Loi/a;ZLH0/h;I)V

    .line 288
    .line 289
    .line 290
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 291
    .line 292
    :cond_10
    return-void
.end method
