.class public final LSb/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LO0/i;LV0/f0;LS/T0;LV0/y;LO1/h;La0/g;LSb/U4;Lz0/n;II)V
    .locals 26

    move-object/from16 v4, p0

    move-object/from16 v11, p4

    move/from16 v13, p13

    const-string v0, "onCloseToolTip"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x302d84ba

    move-object/from16 v1, p11

    .line 1
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v7

    invoke-virtual {v7, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p12, v0

    move-object/from16 v3, p1

    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v0, v5

    move-object/from16 v6, p2

    invoke-virtual {v7, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v0, v5

    move-object/from16 v5, p3

    invoke-virtual {v7, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    const/16 v8, 0x800

    goto :goto_3

    :cond_3
    const/16 v8, 0x400

    :goto_3
    or-int/2addr v0, v8

    invoke-virtual {v7, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x4000

    goto :goto_4

    :cond_4
    const/16 v8, 0x2000

    :goto_4
    or-int/2addr v0, v8

    and-int/lit8 v8, v13, 0x20

    if-nez v8, :cond_5

    move-object/from16 v8, p5

    invoke-virtual {v7, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_6

    const/high16 v9, 0x20000

    goto :goto_5

    :cond_5
    move-object/from16 v8, p5

    :cond_6
    const/high16 v9, 0x10000

    :goto_5
    or-int/2addr v0, v9

    and-int/lit8 v9, v13, 0x40

    if-eqz v9, :cond_7

    const/high16 v10, 0x180000

    or-int/2addr v0, v10

    move-object/from16 v10, p6

    goto :goto_7

    :cond_7
    move-object/from16 v10, p6

    invoke-virtual {v7, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_8

    const/high16 v12, 0x100000

    goto :goto_6

    :cond_8
    const/high16 v12, 0x80000

    :goto_6
    or-int/2addr v0, v12

    :goto_7
    and-int/lit16 v12, v13, 0x80

    if-nez v12, :cond_9

    move-object/from16 v12, p7

    invoke-virtual {v7, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_a

    const/high16 v14, 0x800000

    goto :goto_8

    :cond_9
    move-object/from16 v12, p7

    :cond_a
    const/high16 v14, 0x400000

    :goto_8
    or-int/2addr v0, v14

    and-int/lit16 v14, v13, 0x100

    if-eqz v14, :cond_b

    const/high16 v15, 0x6000000

    or-int/2addr v0, v15

    move-object/from16 v15, p8

    goto :goto_a

    :cond_b
    move-object/from16 v15, p8

    invoke-virtual {v7, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_c

    const/high16 v16, 0x4000000

    goto :goto_9

    :cond_c
    const/high16 v16, 0x2000000

    :goto_9
    or-int v0, v0, v16

    :goto_a
    and-int/lit16 v1, v13, 0x200

    if-eqz v1, :cond_d

    const/high16 v16, 0x30000000

    or-int v0, v0, v16

    move-object/from16 v2, p9

    goto :goto_c

    :cond_d
    move-object/from16 v2, p9

    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_e

    const/high16 v17, 0x20000000

    goto :goto_b

    :cond_e
    const/high16 v17, 0x10000000

    :goto_b
    or-int v0, v0, v17

    :goto_c
    move/from16 v17, v0

    and-int/lit16 v0, v13, 0x400

    if-eqz v0, :cond_f

    const/16 v18, 0x6

    move/from16 v19, v0

    move-object/from16 v0, p10

    goto :goto_d

    :cond_f
    move/from16 v19, v0

    move-object/from16 v0, p10

    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_10

    const/16 v18, 0x4

    goto :goto_d

    :cond_10
    const/16 v18, 0x2

    :goto_d
    const v20, 0x12492493

    and-int v0, v17, v20

    move/from16 v20, v1

    const v1, 0x12492492

    if-ne v0, v1, :cond_12

    and-int/lit8 v0, v18, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_12

    invoke-virtual {v7}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_11

    goto :goto_e

    .line 2
    :cond_11
    invoke-virtual {v7}, Lz0/q;->I()V

    move-object/from16 v11, p10

    move-object v0, v7

    move-object v6, v8

    move-object v7, v10

    move-object v8, v12

    move-object v9, v15

    move-object v10, v2

    goto/16 :goto_1c

    .line 3
    :cond_12
    :goto_e
    invoke-virtual {v7}, Lz0/q;->z0()V

    and-int/lit8 v0, p12, 0x1

    const/4 v1, 0x0

    const v16, -0x1c00001

    const v18, -0x70001

    const/16 v21, 0x0

    if-eqz v0, :cond_16

    invoke-virtual {v7}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_13

    goto :goto_10

    .line 4
    :cond_13
    invoke-virtual {v7}, Lz0/q;->I()V

    and-int/lit8 v0, v13, 0x20

    if-eqz v0, :cond_14

    and-int v0, v17, v18

    goto :goto_f

    :cond_14
    move/from16 v0, v17

    :goto_f
    and-int/lit16 v9, v13, 0x80

    if-eqz v9, :cond_15

    and-int v0, v0, v16

    :cond_15
    move-object/from16 v1, p10

    move v14, v0

    move-object v9, v2

    move-object v2, v10

    move-object v10, v12

    move-object v12, v8

    move-object v8, v15

    goto :goto_14

    :cond_16
    :goto_10
    and-int/lit8 v0, v13, 0x20

    if-eqz v0, :cond_17

    .line 5
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 6
    invoke-virtual {v7, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 7
    check-cast v0, Lbc/f;

    .line 8
    iget-object v0, v0, Lbc/f;->h:La0/g;

    and-int v8, v17, v18

    move/from16 v24, v8

    move-object v8, v0

    move/from16 v0, v24

    goto :goto_11

    :cond_17
    move/from16 v0, v17

    :goto_11
    if-eqz v9, :cond_18

    int-to-float v9, v1

    .line 9
    new-instance v10, LS/T0;

    invoke-direct {v10, v9, v9, v9, v9}, LS/T0;-><init>(FFFF)V

    :cond_18
    and-int/lit16 v9, v13, 0x80

    if-eqz v9, :cond_19

    .line 10
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 11
    invoke-virtual {v7, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v9

    .line 12
    check-cast v9, Lbc/a;

    .line 13
    iget-wide v1, v9, Lbc/a;->A:J

    .line 14
    new-instance v9, LV0/y;

    invoke-direct {v9, v1, v2}, LV0/y;-><init>(J)V

    and-int v0, v0, v16

    goto :goto_12

    :cond_19
    move-object v9, v12

    :goto_12
    if-eqz v14, :cond_1a

    move-object/from16 v15, v21

    :cond_1a
    if-eqz v20, :cond_1b

    move-object/from16 v1, v21

    goto :goto_13

    :cond_1b
    move-object/from16 v1, p9

    :goto_13
    move v14, v0

    move-object v12, v8

    move-object v2, v10

    move-object v8, v15

    move-object v10, v9

    move-object v9, v1

    if-eqz v19, :cond_1c

    move-object/from16 v1, v21

    goto :goto_14

    :cond_1c
    move-object/from16 v1, p10

    .line 15
    :goto_14
    invoke-virtual {v7}, Lz0/q;->Z()V

    const v0, 0x7f0705f6

    .line 16
    invoke-static {v7, v0}, LE1/M;->f(Lz0/n;I)F

    move-result v0

    if-eqz v1, :cond_1d

    const/4 v3, 0x1

    goto :goto_15

    :cond_1d
    const/4 v3, 0x0

    :goto_15
    if-eqz v3, :cond_1e

    .line 17
    invoke-static {v11, v0, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->d(LO0/i;FLV0/f0;)LO0/i;

    move-result-object v16

    goto :goto_16

    :cond_1e
    move-object/from16 v16, v11

    :goto_16
    const v15, 0x7a42f7e9

    .line 18
    invoke-virtual {v7, v15}, Lz0/q;->P(I)V

    if-eqz v3, :cond_1f

    .line 19
    sget-wide v19, LV0/y;->h:J

    move-wide/from16 v24, v19

    move/from16 v20, v0

    move-object/from16 v19, v1

    move-wide/from16 v0, v24

    :goto_17
    const/4 v15, 0x0

    goto :goto_18

    .line 20
    :cond_1f
    sget-object v15, LRb/n;->d:Lz0/E1;

    .line 21
    invoke-virtual {v7, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v15

    .line 22
    check-cast v15, Lbc/a;

    move/from16 v20, v0

    move-object/from16 v19, v1

    .line 23
    iget-wide v0, v15, Lbc/a;->Y:J

    goto :goto_17

    .line 24
    :goto_18
    invoke-virtual {v7, v15}, Lz0/q;->Y(Z)V

    .line 25
    sget-object v15, LRb/n;->d:Lz0/E1;

    .line 26
    invoke-virtual {v7, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v22

    move-wide/from16 p5, v0

    .line 27
    move-object/from16 v0, v22

    check-cast v0, Lbc/a;

    .line 28
    iget-wide v0, v0, Lbc/a;->Y:J

    const/16 v22, 0x0

    const/16 v23, 0xc

    move-wide/from16 p7, v0

    move-object/from16 p9, v7

    move/from16 p10, v22

    move/from16 p11, v23

    .line 29
    invoke-static/range {p5 .. p11}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    move-result-object v22

    move-object/from16 v0, p9

    const v1, 0x7a43337a

    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    if-eqz v3, :cond_20

    const v1, 0x7f070062

    .line 30
    invoke-static {v0, v1}, LE1/M;->f(Lz0/n;I)F

    move-result v1

    .line 31
    invoke-virtual {v0, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v7

    .line 32
    check-cast v7, Lbc/a;

    move-object/from16 p5, v2

    move/from16 p6, v3

    .line 33
    iget-wide v2, v7, Lbc/a;->T:J

    .line 34
    invoke-static {v2, v3, v1}, LBd/c;->b(JF)LK/M;

    move-result-object v21

    :goto_19
    const/4 v15, 0x0

    goto :goto_1a

    :cond_20
    move-object/from16 p5, v2

    move/from16 p6, v3

    goto :goto_19

    .line 35
    :goto_1a
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    if-eqz p6, :cond_21

    int-to-float v1, v15

    goto :goto_1b

    :cond_21
    move/from16 v1, v20

    :goto_1b
    const/16 v2, 0x3e

    .line 36
    invoke-static {v1, v2}, Lw0/O;->b(FI)Lw0/P;

    move-result-object v15

    move-object v7, v0

    .line 37
    new-instance v0, LSb/C0;

    move-object/from16 v2, p5

    move/from16 v3, p6

    move-object v11, v7

    move-object/from16 v1, v19

    move-object/from16 v7, p1

    invoke-direct/range {v0 .. v10}, LSb/C0;-><init>(LSb/U4;LS/T0;ZLoi/a;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;LO1/h;La0/g;LV0/y;)V

    move-object/from16 v17, v9

    move-object/from16 v20, v10

    move-object v1, v0

    move-object v10, v2

    move-object v0, v8

    const v2, 0x65b40108

    const/4 v3, 0x1

    invoke-static {v2, v3, v1, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v6

    shr-int/lit8 v1, v14, 0xc

    and-int/lit8 v1, v1, 0x70

    const/high16 v2, 0x30000

    or-int v8, v1, v2

    const/4 v9, 0x0

    move-object v7, v11

    move-object v2, v12

    move-object v4, v15

    move-object/from16 v1, v16

    move-object/from16 v5, v21

    move-object/from16 v3, v22

    .line 38
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    move-object v9, v0

    move-object v6, v2

    move-object v0, v7

    move-object v7, v10

    move-object/from16 v10, v17

    move-object/from16 v11, v19

    move-object/from16 v8, v20

    .line 39
    :goto_1c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    move-result-object v14

    if-eqz v14, :cond_22

    new-instance v0, LSb/q0;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v12, p12

    invoke-direct/range {v0 .. v13}, LSb/q0;-><init>(Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LO0/i;LV0/f0;LS/T0;LV0/y;LO1/h;La0/g;LSb/U4;II)V

    .line 40
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    :cond_22
    return-void
.end method

.method public static final b(Loi/a;LO0/i;JJLz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    const v0, -0x2c574257

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p6

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v7

    .line 12
    move-object/from16 v12, p0

    .line 13
    .line 14
    invoke-virtual {v7, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x2

    .line 23
    :goto_0
    or-int v0, p7, v0

    .line 24
    .line 25
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/16 v1, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v1, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v0, v1

    .line 37
    or-int/lit16 v0, v0, 0x480

    .line 38
    .line 39
    and-int/lit16 v0, v0, 0x493

    .line 40
    .line 41
    const/16 v1, 0x492

    .line 42
    .line 43
    if-ne v0, v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    move-wide/from16 v5, p4

    .line 56
    .line 57
    :goto_2
    move-wide/from16 v3, p2

    .line 58
    .line 59
    goto/16 :goto_8

    .line 60
    .line 61
    :cond_3
    :goto_3
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 62
    .line 63
    .line 64
    and-int/lit8 v0, p7, 0x1

    .line 65
    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_4
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 76
    .line 77
    .line 78
    move-wide/from16 v0, p2

    .line 79
    .line 80
    move-wide/from16 v14, p4

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_5
    :goto_4
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 84
    .line 85
    invoke-virtual {v7, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lbc/a;

    .line 90
    .line 91
    iget-wide v3, v1, Lbc/a;->y:J

    .line 92
    .line 93
    invoke-virtual {v7, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lbc/a;

    .line 98
    .line 99
    iget-wide v0, v0, Lbc/a;->A:J

    .line 100
    .line 101
    move-wide v14, v0

    .line 102
    move-wide v0, v3

    .line 103
    :goto_5
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 104
    .line 105
    .line 106
    sget v3, LSb/V4;->h:F

    .line 107
    .line 108
    invoke-static {v2, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    new-instance v11, Lw1/l;

    .line 113
    .line 114
    const/4 v3, 0x0

    .line 115
    invoke-direct {v11, v3}, Lw1/l;-><init>(I)V

    .line 116
    .line 117
    .line 118
    const/4 v9, 0x0

    .line 119
    const/4 v10, 0x0

    .line 120
    const/16 v13, 0xb

    .line 121
    .line 122
    invoke-static/range {v8 .. v13}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 127
    .line 128
    invoke-static {v5, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    iget-wide v8, v7, Lz0/q;->T:J

    .line 133
    .line 134
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    invoke-static {v4, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 147
    .line 148
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 152
    .line 153
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 154
    .line 155
    .line 156
    iget-boolean v11, v7, Lz0/q;->S:Z

    .line 157
    .line 158
    if-eqz v11, :cond_6

    .line 159
    .line 160
    invoke-virtual {v7, v10}, Lz0/q;->H(Loi/a;)V

    .line 161
    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_6
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 165
    .line 166
    .line 167
    :goto_6
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 168
    .line 169
    invoke-static {v6, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 173
    .line 174
    invoke-static {v9, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 175
    .line 176
    .line 177
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 182
    .line 183
    invoke-static {v7, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 184
    .line 185
    .line 186
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 187
    .line 188
    invoke-static {v7, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 189
    .line 190
    .line 191
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 192
    .line 193
    invoke-static {v4, v12, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 194
    .line 195
    .line 196
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 197
    .line 198
    sget v13, LSb/V4;->f:F

    .line 199
    .line 200
    invoke-static {v4, v13}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 201
    .line 202
    .line 203
    move-result-object v13

    .line 204
    sget-object v3, La0/h;->a:La0/g;

    .line 205
    .line 206
    invoke-static {v13, v0, v1, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    const/4 v13, 0x0

    .line 211
    invoke-static {v5, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    move-wide/from16 p2, v0

    .line 216
    .line 217
    iget-wide v0, v7, Lz0/q;->T:J

    .line 218
    .line 219
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-static {v3, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 232
    .line 233
    .line 234
    iget-boolean v13, v7, Lz0/q;->S:Z

    .line 235
    .line 236
    if-eqz v13, :cond_7

    .line 237
    .line 238
    invoke-virtual {v7, v10}, Lz0/q;->H(Loi/a;)V

    .line 239
    .line 240
    .line 241
    goto :goto_7

    .line 242
    :cond_7
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 243
    .line 244
    .line 245
    :goto_7
    invoke-static {v5, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 246
    .line 247
    .line 248
    invoke-static {v1, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    invoke-static {v0, v7, v9, v7, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v3, v12, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    const v0, 0x7f080857

    .line 258
    .line 259
    .line 260
    const/16 v1, 0x36

    .line 261
    .line 262
    invoke-static {v0, v7, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    sget v0, LSb/V4;->g:F

    .line 267
    .line 268
    invoke-static {v4, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    const v0, 0x7f140231

    .line 273
    .line 274
    .line 275
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    new-instance v6, LV0/r;

    .line 280
    .line 281
    const/4 v0, 0x5

    .line 282
    invoke-direct {v6, v14, v15, v0}, LV0/r;-><init>(JI)V

    .line 283
    .line 284
    .line 285
    const/16 v8, 0x180

    .line 286
    .line 287
    const/16 v9, 0x38

    .line 288
    .line 289
    invoke-static/range {v3 .. v9}, LK/A0;->b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V

    .line 290
    .line 291
    .line 292
    const/4 v0, 0x1

    .line 293
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 297
    .line 298
    .line 299
    move-wide v5, v14

    .line 300
    goto/16 :goto_2

    .line 301
    .line 302
    :goto_8
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 303
    .line 304
    .line 305
    move-result-object v8

    .line 306
    if-eqz v8, :cond_8

    .line 307
    .line 308
    new-instance v0, LSb/r0;

    .line 309
    .line 310
    move-object/from16 v1, p0

    .line 311
    .line 312
    move/from16 v7, p7

    .line 313
    .line 314
    invoke-direct/range {v0 .. v7}, LSb/r0;-><init>(Loi/a;LO0/i;JJI)V

    .line 315
    .line 316
    .line 317
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 318
    .line 319
    :cond_8
    return-void
.end method
