.class public final LTa/a0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;LTa/h;ILz0/n;I)V
    .locals 8

    .line 1
    const-string v0, "alphaValue"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x382a09c7

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/16 v1, 0x20

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    move v0, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v0, 0x10

    .line 24
    .line 25
    :goto_0
    or-int/2addr v0, p4

    .line 26
    invoke-virtual {p3, p2}, Lz0/q;->e(I)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/16 v3, 0x100

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    move v2, v3

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v2, 0x80

    .line 37
    .line 38
    :goto_1
    or-int/2addr v0, v2

    .line 39
    and-int/lit16 v2, v0, 0x93

    .line 40
    .line 41
    const/16 v4, 0x92

    .line 42
    .line 43
    if-ne v2, v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :cond_3
    :goto_2
    invoke-virtual {p3}, Lz0/q;->z0()V

    .line 58
    .line 59
    .line 60
    and-int/lit8 v2, p4, 0x1

    .line 61
    .line 62
    if-eqz v2, :cond_5

    .line 63
    .line 64
    invoke-virtual {p3}, Lz0/q;->g0()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_4

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 72
    .line 73
    .line 74
    :cond_5
    :goto_3
    invoke-virtual {p3}, Lz0/q;->Z()V

    .line 75
    .line 76
    .line 77
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 78
    .line 79
    const/high16 v4, 0x3f800000    # 1.0f

    .line 80
    .line 81
    invoke-static {v2, v4}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    const v4, 0xa9c5f00

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3, v4}, Lz0/q;->P(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 96
    .line 97
    if-ne v4, v5, :cond_6

    .line 98
    .line 99
    new-instance v4, LSb/j0;

    .line 100
    .line 101
    const/4 v6, 0x1

    .line 102
    invoke-direct {v4, p0, v6}, LSb/j0;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p3, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    check-cast v4, Loi/l;

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    invoke-virtual {p3, v6}, Lz0/q;->Y(Z)V

    .line 112
    .line 113
    .line 114
    invoke-static {v2, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    const v4, 0xa9c704b

    .line 119
    .line 120
    .line 121
    invoke-virtual {p3, v4}, Lz0/q;->P(I)V

    .line 122
    .line 123
    .line 124
    and-int/lit8 v4, v0, 0x70

    .line 125
    .line 126
    const/4 v7, 0x1

    .line 127
    if-ne v4, v1, :cond_7

    .line 128
    .line 129
    move v1, v7

    .line 130
    goto :goto_4

    .line 131
    :cond_7
    move v1, v6

    .line 132
    :goto_4
    and-int/lit16 v4, v0, 0x380

    .line 133
    .line 134
    xor-int/lit16 v4, v4, 0x180

    .line 135
    .line 136
    if-le v4, v3, :cond_8

    .line 137
    .line 138
    invoke-virtual {p3, p2}, Lz0/q;->e(I)Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-nez v4, :cond_a

    .line 143
    .line 144
    :cond_8
    and-int/lit16 v0, v0, 0x180

    .line 145
    .line 146
    if-ne v0, v3, :cond_9

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_9
    move v7, v6

    .line 150
    :cond_a
    :goto_5
    or-int v0, v1, v7

    .line 151
    .line 152
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    if-nez v0, :cond_b

    .line 157
    .line 158
    if-ne v1, v5, :cond_c

    .line 159
    .line 160
    :cond_b
    new-instance v1, LTa/U;

    .line 161
    .line 162
    invoke-direct {v1, p1, p2}, LTa/U;-><init>(LTa/h;I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p3, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_c
    check-cast v1, Loi/l;

    .line 169
    .line 170
    invoke-virtual {p3, v6}, Lz0/q;->Y(Z)V

    .line 171
    .line 172
    .line 173
    invoke-static {v2, v1}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-static {v0, p3, v6}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 178
    .line 179
    .line 180
    :goto_6
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 181
    .line 182
    .line 183
    move-result-object p3

    .line 184
    if-eqz p3, :cond_d

    .line 185
    .line 186
    new-instance v0, LTa/V;

    .line 187
    .line 188
    invoke-direct {v0, p0, p1, p2, p4}, LTa/V;-><init>(Loi/a;LTa/h;II)V

    .line 189
    .line 190
    .line 191
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 192
    .line 193
    :cond_d
    return-void
.end method

.method public static b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V
    .locals 18

    .line 1
    move/from16 v0, p10

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/high16 v1, 0x43b40000    # 360.0f

    .line 8
    .line 9
    move v6, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v6, p3

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    const-wide/16 v1, 0x0

    .line 18
    .line 19
    move-wide v8, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v8, p4

    .line 22
    .line 23
    :goto_1
    and-int/lit8 v1, v0, 0x20

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    sget-object v1, LX0/i;->a:LX0/i;

    .line 28
    .line 29
    move-object v13, v1

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-object/from16 v13, p7

    .line 32
    .line 33
    :goto_2
    and-int/lit16 v0, v0, 0x100

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-object/from16 v0, p9

    .line 40
    .line 41
    :goto_3
    const-string v1, "$this$colorBlob"

    .line 42
    .line 43
    move-object/from16 v2, p0

    .line 44
    .line 45
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "style"

    .line 49
    .line 50
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v2}, LX0/e;->E1()LX0/a$b;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, LX0/a$b;->d()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-interface {v5}, LV0/x;->save()V

    .line 66
    .line 67
    .line 68
    :try_start_0
    iget-object v5, v1, LX0/a$b;->a:LX0/b;

    .line 69
    .line 70
    move-object/from16 v7, p8

    .line 71
    .line 72
    invoke-interface {v7, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 73
    .line 74
    .line 75
    const/4 v5, 0x0

    .line 76
    const/4 v14, 0x3

    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    :try_start_1
    iget-wide v10, v0, LU0/f;->a:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 80
    .line 81
    const/4 v12, 0x0

    .line 82
    const/16 v15, 0x40

    .line 83
    .line 84
    move/from16 v7, p6

    .line 85
    .line 86
    move-wide/from16 v16, v3

    .line 87
    .line 88
    move-wide/from16 v3, p1

    .line 89
    .line 90
    :try_start_2
    invoke-static/range {v2 .. v15}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V

    .line 91
    .line 92
    .line 93
    :goto_4
    move-wide/from16 v2, v16

    .line 94
    .line 95
    goto :goto_6

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    :goto_5
    move-wide/from16 v2, v16

    .line 98
    .line 99
    goto :goto_7

    .line 100
    :catchall_1
    move-exception v0

    .line 101
    move-wide/from16 v16, v3

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_4
    move-wide/from16 v16, v3

    .line 105
    .line 106
    const/4 v12, 0x0

    .line 107
    const/16 v15, 0x60

    .line 108
    .line 109
    const-wide/16 v10, 0x0

    .line 110
    .line 111
    move-object/from16 v2, p0

    .line 112
    .line 113
    move-wide/from16 v3, p1

    .line 114
    .line 115
    move/from16 v7, p6

    .line 116
    .line 117
    invoke-static/range {v2 .. v15}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :goto_6
    invoke-static {v1, v2, v3}, LH/a;->i(LX0/a$b;J)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :catchall_2
    move-exception v0

    .line 126
    move-wide v2, v3

    .line 127
    :goto_7
    invoke-static {v1, v2, v3}, LH/a;->i(LX0/a$b;J)V

    .line 128
    .line 129
    .line 130
    throw v0
.end method

.method public static final c(FLandroid/graphics/Shader$TileMode;)LV0/n;
    .locals 2

    .line 1
    const-string v0, "edgeTreatment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    .line 8
    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-static {v1, p0, p1}, LJ3/q0;->a(FFLandroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string p1, "createBlurEffect(...)"

    .line 21
    .line 22
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, LV0/n;

    .line 26
    .line 27
    invoke-direct {p1, p0}, LV0/n;-><init>(Landroid/graphics/RenderEffect;)V

    .line 28
    .line 29
    .line 30
    return-object p1
.end method

.method public static final d(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 7
    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 11
    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 15
    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method public static final e(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->IDLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 7
    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->PRE_INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 11
    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 15
    .line 16
    if-eq p0, v0, :cond_1

    .line 17
    .line 18
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 19
    .line 20
    if-eq p0, v0, :cond_1

    .line 21
    .line 22
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->ERROR:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 23
    .line 24
    if-ne p0, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 30
    return p0
.end method

.method public static final f(Loi/a;LO1/c;Lz0/n;)LV0/b0;
    .locals 4

    .line 1
    sget-object v0, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 2
    .line 3
    const-string v1, "blurDp"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "density"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v1, 0x70108fbc

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v1}, Lz0/n;->P(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const v1, 0x5a9a240c

    .line 24
    .line 25
    .line 26
    invoke-interface {p2, v1}, Lz0/n;->P(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/high16 v2, 0x40a00000    # 5.0f

    .line 34
    .line 35
    invoke-interface {p2, v2}, Lz0/n;->d(F)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    or-int/2addr v1, v2

    .line 40
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 45
    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    if-ne v2, v3, :cond_1

    .line 49
    .line 50
    :cond_0
    new-instance v1, LTa/Y;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct {v1, p1, v2, p0}, LTa/Y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    check-cast v2, Lz0/D1;

    .line 64
    .line 65
    invoke-interface {p2}, Lz0/n;->J()V

    .line 66
    .line 67
    .line 68
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Ljava/lang/Number;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    const p1, 0x5a9a43fd

    .line 79
    .line 80
    .line 81
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p2, p0}, Lz0/n;->d(F)Z

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-nez p0, :cond_2

    .line 93
    .line 94
    if-ne p1, v3, :cond_3

    .line 95
    .line 96
    :cond_2
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    check-cast p0, Ljava/lang/Number;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    invoke-static {p0, v0}, LTa/a0;->c(FLandroid/graphics/Shader$TileMode;)LV0/n;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-interface {p2, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    check-cast p1, LV0/b0;

    .line 114
    .line 115
    invoke-interface {p2}, Lz0/n;->J()V

    .line 116
    .line 117
    .line 118
    invoke-interface {p2}, Lz0/n;->J()V

    .line 119
    .line 120
    .line 121
    return-object p1
.end method
