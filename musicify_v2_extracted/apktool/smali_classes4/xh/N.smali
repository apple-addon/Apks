.class public final Lxh/N;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lxh/P;LH0/h;LO0/i;FLV0/f0;JJFFLH0/h;ZLH0/h;LH0/h;JJLH0/h;Lz0/n;III)V
    .locals 30

    move-object/from16 v1, p0

    move-wide/from16 v6, p5

    move-wide/from16 v14, p15

    move/from16 v0, p21

    move/from16 v2, p22

    move/from16 v3, p23

    const/16 v4, 0x800

    const/16 v5, 0x400

    const/4 v8, 0x4

    const-string v10, "scaffoldState"

    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v10, -0x4bd69375

    move-object/from16 v11, p20

    .line 1
    invoke-interface {v11, v10}, Lz0/n;->i(I)Lz0/q;

    move-result-object v10

    and-int/lit8 v11, v0, 0xe

    if-nez v11, :cond_1

    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_0

    move v11, v8

    goto :goto_0

    :cond_0
    const/4 v11, 0x2

    :goto_0
    or-int/2addr v11, v0

    goto :goto_1

    :cond_1
    move v11, v0

    :goto_1
    and-int/lit8 v12, v0, 0x70

    const/16 v16, 0x20

    if-nez v12, :cond_3

    move-object/from16 v12, p1

    invoke-virtual {v10, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_2

    move/from16 v17, v16

    goto :goto_2

    :cond_2
    const/16 v17, 0x10

    :goto_2
    or-int v11, v11, v17

    goto :goto_3

    :cond_3
    move-object/from16 v12, p1

    :goto_3
    and-int/2addr v8, v3

    if-eqz v8, :cond_4

    or-int/lit16 v11, v11, 0x180

    move-object/from16 v9, p2

    const/16 v17, 0x1

    goto :goto_5

    :cond_4
    const/16 v17, 0x1

    and-int/lit16 v9, v0, 0x380

    if-nez v9, :cond_6

    move-object/from16 v9, p2

    invoke-virtual {v10, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_5

    const/16 v18, 0x100

    goto :goto_4

    :cond_5
    const/16 v18, 0x80

    :goto_4
    or-int v11, v11, v18

    goto :goto_5

    :cond_6
    move-object/from16 v9, p2

    :goto_5
    and-int/lit16 v13, v0, 0x1c00

    if-nez v13, :cond_7

    or-int/2addr v11, v5

    :cond_7
    const v13, 0xe000

    and-int v18, v0, v13

    if-nez v18, :cond_8

    or-int/lit16 v11, v11, 0x2000

    :cond_8
    const/high16 v18, 0x70000

    and-int v19, v0, v18

    const/high16 v20, 0x10000

    const/high16 v21, 0x20000

    if-nez v19, :cond_a

    invoke-virtual {v10, v6, v7}, Lz0/q;->f(J)Z

    move-result v19

    if-eqz v19, :cond_9

    move/from16 v19, v21

    goto :goto_6

    :cond_9
    move/from16 v19, v20

    :goto_6
    or-int v11, v11, v19

    :cond_a
    const/high16 v19, 0x380000

    and-int v22, v0, v19

    if-nez v22, :cond_b

    const/high16 v22, 0x80000

    or-int v11, v11, v22

    :cond_b
    const/high16 v22, 0x1c00000

    and-int v22, v0, v22

    if-nez v22, :cond_c

    const/high16 v22, 0x400000

    or-int v11, v11, v22

    :cond_c
    const/high16 v22, 0xe000000

    and-int v22, v0, v22

    if-nez v22, :cond_d

    const/high16 v22, 0x2000000

    or-int v11, v11, v22

    :cond_d
    const/high16 v22, 0x70000000

    and-int v22, v0, v22

    move-object/from16 v5, p11

    if-nez v22, :cond_f

    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_e

    const/high16 v23, 0x20000000

    goto :goto_7

    :cond_e
    const/high16 v23, 0x10000000

    :goto_7
    or-int v11, v11, v23

    :cond_f
    or-int/lit8 v23, v2, 0x6

    move/from16 v24, v13

    and-int/lit16 v13, v3, 0x800

    if-eqz v13, :cond_11

    or-int/lit8 v23, v2, 0x36

    move-object/from16 v4, p13

    :cond_10
    :goto_8
    move/from16 v0, v23

    goto :goto_a

    :cond_11
    and-int/lit8 v25, v2, 0x70

    move-object/from16 v4, p13

    if-nez v25, :cond_10

    invoke-virtual {v10, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_12

    goto :goto_9

    :cond_12
    const/16 v16, 0x10

    :goto_9
    or-int v23, v23, v16

    goto :goto_8

    :goto_a
    or-int/lit16 v0, v0, 0x180

    move/from16 v16, v0

    and-int/lit16 v0, v2, 0x1c00

    if-nez v0, :cond_14

    invoke-virtual {v10, v14, v15}, Lz0/q;->f(J)Z

    move-result v0

    if-eqz v0, :cond_13

    const/16 v25, 0x800

    goto :goto_b

    :cond_13
    const/16 v25, 0x400

    :goto_b
    or-int v0, v16, v25

    goto :goto_c

    :cond_14
    move/from16 v0, v16

    :goto_c
    and-int v16, v2, v24

    if-nez v16, :cond_15

    or-int/lit16 v0, v0, 0x2000

    :cond_15
    and-int v16, v2, v18

    move/from16 p20, v0

    move-object/from16 v0, p19

    if-nez v16, :cond_17

    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_16

    move/from16 v20, v21

    :cond_16
    or-int v16, p20, v20

    goto :goto_d

    :cond_17
    move/from16 v16, p20

    :goto_d
    const v18, 0x5b6db6db

    and-int v0, v11, v18

    const v1, 0x12492492

    if-ne v0, v1, :cond_19

    const v0, 0x5b6db

    and-int v0, v16, v0

    const v1, 0x12492

    if-ne v0, v1, :cond_19

    invoke-virtual {v10}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_18

    goto :goto_e

    .line 2
    :cond_18
    invoke-virtual {v10}, Lz0/q;->I()V

    move-object/from16 v12, p0

    move-object/from16 v5, p4

    move/from16 v11, p10

    move/from16 v13, p12

    move-object/from16 v15, p14

    move-wide/from16 v18, p17

    move-object v14, v4

    move-object v3, v9

    move-object v0, v10

    move/from16 v4, p3

    move-wide/from16 v8, p7

    move/from16 v10, p9

    goto/16 :goto_11

    .line 3
    :cond_19
    :goto_e
    invoke-virtual {v10}, Lz0/q;->z0()V

    and-int/lit8 v0, p21, 0x1

    const v1, -0xff8fc01

    const v18, -0xe001

    if-eqz v0, :cond_1b

    invoke-virtual {v10}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_1a

    goto :goto_f

    .line 4
    :cond_1a
    invoke-virtual {v10}, Lz0/q;->I()V

    and-int v0, v11, v1

    and-int v1, v16, v18

    move/from16 v3, p3

    move-object/from16 v5, p4

    move/from16 v22, p9

    move/from16 v11, p10

    move-wide/from16 v23, p17

    move/from16 v20, v0

    move/from16 v21, v1

    move-object/from16 v18, v4

    move-object/from16 v16, v9

    move-wide/from16 v8, p7

    move/from16 v4, p12

    move-object/from16 v0, p14

    goto :goto_10

    :cond_1b
    :goto_f
    if-eqz v8, :cond_1c

    .line 5
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    move-object v9, v0

    .line 6
    :cond_1c
    sget v0, Lw0/A;->c:F

    .line 7
    sget-object v8, Lw0/A;->a:Lw0/A;

    .line 8
    sget-object v8, Ly0/L;->b:Ly0/J;

    .line 9
    invoke-static {v8, v10}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    move-result-object v8

    .line 10
    invoke-static {v6, v7, v10}, Lw0/q0;->b(JLz0/n;)J

    move-result-wide v20

    .line 11
    sget v22, Lw0/A;->b:F

    and-int/2addr v1, v11

    if-eqz v13, :cond_1d

    const/4 v4, 0x0

    .line 12
    :cond_1d
    sget-object v11, Lxh/X;->a:LH0/h;

    .line 13
    invoke-static {v14, v15, v10}, Lw0/q0;->b(JLz0/n;)J

    move-result-wide v23

    and-int v13, v16, v18

    move v3, v0

    move-object/from16 v18, v4

    move-object v5, v8

    move-object/from16 v16, v9

    move-object v0, v11

    move/from16 v4, v17

    move-wide/from16 v8, v20

    move/from16 v11, v22

    move/from16 v20, v1

    move/from16 v21, v13

    :goto_10
    invoke-virtual {v10}, Lz0/q;->Z()V

    .line 14
    sget-object v1, Lp1/o0;->h:Lz0/E1;

    .line 15
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 16
    check-cast v1, LO1/c;

    move-object v13, v0

    .line 17
    new-instance v0, Lxh/w;

    move-object v2, v1

    move-object v14, v10

    move-object v15, v13

    move/from16 v10, v22

    move-object/from16 v1, p0

    move-object v13, v12

    move-object/from16 v12, p11

    invoke-direct/range {v0 .. v13}, Lxh/w;-><init>(Lxh/P;LO1/c;FZLV0/f0;JJFFLH0/h;LH0/h;)V

    move-object v12, v1

    move v13, v3

    move/from16 v28, v4

    move-object/from16 v17, v5

    move-wide/from16 v25, v8

    move/from16 v27, v11

    const v1, -0x5d19cfb6

    invoke-static {v14, v1, v0}, LH0/i;->b(Lz0/n;ILkotlin/jvm/internal/n;)LH0/h;

    move-result-object v3

    .line 18
    new-instance v0, Lxh/x;

    invoke-direct {v0, v15, v12}, Lxh/x;-><init>(LH0/h;Lxh/P;)V

    const v1, -0x266c7b50

    invoke-static {v14, v1, v0}, LH0/i;->b(Lz0/n;ILkotlin/jvm/internal/n;)LH0/h;

    move-result-object v4

    const v0, -0x6bf7f693

    invoke-virtual {v14, v0}, Lz0/q;->z(I)V

    invoke-virtual {v14, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    .line 19
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1e

    .line 20
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v1, v0, :cond_1f

    .line 21
    :cond_1e
    new-instance v1, Lcom/apple/android/music/common/g0;

    const/4 v0, 0x1

    invoke-direct {v1, v12, v0}, Lcom/apple/android/music/common/g0;-><init>(Ljava/lang/Object;I)V

    .line 22
    invoke-virtual {v14, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 23
    :cond_1f
    move-object v5, v1

    check-cast v5, Loi/a;

    const/4 v0, 0x0

    .line 24
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    shr-int/lit8 v0, v20, 0x6

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x6c00

    and-int/lit8 v1, v21, 0x70

    or-int/2addr v0, v1

    shr-int/lit8 v1, v21, 0x9

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    shl-int/lit8 v1, v21, 0x9

    and-int v1, v1, v19

    or-int v11, v0, v1

    move-wide/from16 v6, p15

    move-object/from16 v2, p19

    move-object v10, v14

    move-object/from16 v0, v16

    move-object/from16 v1, v18

    move-wide/from16 v8, v23

    .line 25
    invoke-static/range {v0 .. v11}, Lxh/N;->b(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;JJLz0/n;I)V

    move-object v3, v0

    move-object v14, v1

    move-wide/from16 v18, v8

    move-object v0, v10

    move v4, v13

    move-object/from16 v5, v17

    move/from16 v10, v22

    move-wide/from16 v8, v25

    move/from16 v11, v27

    move/from16 v13, v28

    .line 26
    :goto_11
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_20

    move-object v1, v0

    new-instance v0, Lxh/y;

    move-object/from16 v2, p1

    move-wide/from16 v6, p5

    move-wide/from16 v16, p15

    move-object/from16 v20, p19

    move/from16 v21, p21

    move/from16 v22, p22

    move/from16 v23, p23

    move-object/from16 v29, v1

    move-object v1, v12

    move-object/from16 v12, p11

    invoke-direct/range {v0 .. v23}, Lxh/y;-><init>(Lxh/P;LH0/h;LO0/i;FLV0/f0;JJFFLH0/h;ZLH0/h;LH0/h;JJLH0/h;III)V

    move-object/from16 v1, v29

    .line 27
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_20
    return-void
.end method

.method public static final b(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;JJLz0/n;I)V
    .locals 15

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v9, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v6, p5

    .line 10
    .line 11
    move-wide/from16 v7, p6

    .line 12
    .line 13
    move-wide/from16 v10, p8

    .line 14
    .line 15
    move/from16 v12, p11

    .line 16
    .line 17
    const-string v0, "modifier"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "sheetOffset"

    .line 23
    .line 24
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const v0, 0xffbce3a

    .line 28
    .line 29
    .line 30
    move-object/from16 v2, p10

    .line 31
    .line 32
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 33
    .line 34
    .line 35
    move-result-object v13

    .line 36
    and-int/lit8 v0, v12, 0xe

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v13, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    const/4 v0, 0x4

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v0, 0x2

    .line 49
    :goto_0
    or-int/2addr v0, v12

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v0, v12

    .line 52
    :goto_1
    and-int/lit8 v2, v12, 0x70

    .line 53
    .line 54
    if-nez v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    const/16 v2, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/16 v2, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v0, v2

    .line 68
    :cond_3
    and-int/lit16 v2, v12, 0x380

    .line 69
    .line 70
    if-nez v2, :cond_5

    .line 71
    .line 72
    invoke-virtual {v13, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    const/16 v2, 0x100

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    const/16 v2, 0x80

    .line 82
    .line 83
    :goto_3
    or-int/2addr v0, v2

    .line 84
    :cond_5
    and-int/lit16 v2, v12, 0x1c00

    .line 85
    .line 86
    if-nez v2, :cond_7

    .line 87
    .line 88
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_6

    .line 93
    .line 94
    const/16 v2, 0x800

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_6
    const/16 v2, 0x400

    .line 98
    .line 99
    :goto_4
    or-int/2addr v0, v2

    .line 100
    :cond_7
    const v2, 0xe000

    .line 101
    .line 102
    .line 103
    and-int/2addr v2, v12

    .line 104
    if-nez v2, :cond_9

    .line 105
    .line 106
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_8

    .line 111
    .line 112
    const/16 v2, 0x4000

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_8
    const/16 v2, 0x2000

    .line 116
    .line 117
    :goto_5
    or-int/2addr v0, v2

    .line 118
    :cond_9
    const/high16 v2, 0x70000

    .line 119
    .line 120
    and-int/2addr v2, v12

    .line 121
    if-nez v2, :cond_b

    .line 122
    .line 123
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_a

    .line 128
    .line 129
    const/high16 v2, 0x20000

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_a
    const/high16 v2, 0x10000

    .line 133
    .line 134
    :goto_6
    or-int/2addr v0, v2

    .line 135
    :cond_b
    const/high16 v2, 0x380000

    .line 136
    .line 137
    and-int/2addr v2, v12

    .line 138
    if-nez v2, :cond_d

    .line 139
    .line 140
    invoke-virtual {v13, v7, v8}, Lz0/q;->f(J)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_c

    .line 145
    .line 146
    const/high16 v2, 0x100000

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_c
    const/high16 v2, 0x80000

    .line 150
    .line 151
    :goto_7
    or-int/2addr v0, v2

    .line 152
    :cond_d
    const/high16 v2, 0x1c00000

    .line 153
    .line 154
    and-int/2addr v2, v12

    .line 155
    if-nez v2, :cond_f

    .line 156
    .line 157
    invoke-virtual {v13, v10, v11}, Lz0/q;->f(J)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_e

    .line 162
    .line 163
    const/high16 v2, 0x800000

    .line 164
    .line 165
    goto :goto_8

    .line 166
    :cond_e
    const/high16 v2, 0x400000

    .line 167
    .line 168
    :goto_8
    or-int/2addr v0, v2

    .line 169
    :cond_f
    const v2, 0x16db6db

    .line 170
    .line 171
    .line 172
    and-int/2addr v0, v2

    .line 173
    const v2, 0x492492

    .line 174
    .line 175
    .line 176
    if-ne v0, v2, :cond_11

    .line 177
    .line 178
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-nez v0, :cond_10

    .line 183
    .line 184
    goto :goto_9

    .line 185
    :cond_10
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 186
    .line 187
    .line 188
    goto :goto_a

    .line 189
    :cond_11
    :goto_9
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 190
    .line 191
    invoke-virtual {v13, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, LO1/c;

    .line 196
    .line 197
    const v2, -0x6bf7ef07

    .line 198
    .line 199
    .line 200
    invoke-virtual {v13, v2}, Lz0/q;->z(I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v14

    .line 211
    or-int/2addr v2, v14

    .line 212
    invoke-virtual {v13, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v14

    .line 216
    or-int/2addr v2, v14

    .line 217
    invoke-virtual {v13, v7, v8}, Lz0/q;->f(J)Z

    .line 218
    .line 219
    .line 220
    move-result v14

    .line 221
    or-int/2addr v2, v14

    .line 222
    invoke-virtual {v13, v10, v11}, Lz0/q;->f(J)Z

    .line 223
    .line 224
    .line 225
    move-result v14

    .line 226
    or-int/2addr v2, v14

    .line 227
    invoke-virtual {v13, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v14

    .line 231
    or-int/2addr v2, v14

    .line 232
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v14

    .line 236
    or-int/2addr v2, v14

    .line 237
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v14

    .line 241
    or-int/2addr v2, v14

    .line 242
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v14

    .line 246
    or-int/2addr v2, v14

    .line 247
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v14

    .line 251
    if-nez v2, :cond_12

    .line 252
    .line 253
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 254
    .line 255
    if-ne v14, v2, :cond_13

    .line 256
    .line 257
    :cond_12
    move-object v10, v0

    .line 258
    new-instance v0, Lxh/D;

    .line 259
    .line 260
    move-object v4, p0

    .line 261
    move-object v2, v5

    .line 262
    move-object v11, v6

    .line 263
    move-wide v5, v7

    .line 264
    move-wide/from16 v7, p8

    .line 265
    .line 266
    invoke-direct/range {v0 .. v11}, Lxh/D;-><init>(LH0/h;LH0/h;LH0/h;LO0/i;JJLH0/h;LO1/c;Loi/a;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    move-object v14, v0

    .line 273
    :cond_13
    check-cast v14, Loi/p;

    .line 274
    .line 275
    const/4 v0, 0x0

    .line 276
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 277
    .line 278
    .line 279
    const/4 v1, 0x1

    .line 280
    const/4 v2, 0x0

    .line 281
    invoke-static {v2, v14, v13, v0, v1}, Lm1/K0;->a(LO0/i;Loi/p;Lz0/n;II)V

    .line 282
    .line 283
    .line 284
    :goto_a
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 285
    .line 286
    .line 287
    move-result-object v13

    .line 288
    if-eqz v13, :cond_14

    .line 289
    .line 290
    new-instance v0, Lxh/E;

    .line 291
    .line 292
    move-object v1, p0

    .line 293
    move-object/from16 v2, p1

    .line 294
    .line 295
    move-object/from16 v3, p2

    .line 296
    .line 297
    move-object/from16 v4, p3

    .line 298
    .line 299
    move-object/from16 v5, p4

    .line 300
    .line 301
    move-object/from16 v6, p5

    .line 302
    .line 303
    move-wide/from16 v7, p6

    .line 304
    .line 305
    move-wide/from16 v9, p8

    .line 306
    .line 307
    move v11, v12

    .line 308
    invoke-direct/range {v0 .. v11}, Lxh/E;-><init>(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;JJI)V

    .line 309
    .line 310
    .line 311
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 312
    .line 313
    :cond_14
    return-void
.end method

.method public static final c(Lxh/Q;Loi/l;FZLV0/f0;JJFFLH0/h;LH0/h;Lz0/n;I)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v0, p11

    .line 10
    .line 11
    move-object/from16 v4, p12

    .line 12
    .line 13
    const-string v6, "state"

    .line 14
    .line 15
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v6, "calculateAnchors"

    .line 19
    .line 20
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v6, "shape"

    .line 24
    .line 25
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const v6, -0x4d6c5228

    .line 29
    .line 30
    .line 31
    move-object/from16 v7, p13

    .line 32
    .line 33
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 34
    .line 35
    .line 36
    move-result-object v14

    .line 37
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-eqz v6, :cond_0

    .line 42
    .line 43
    const/4 v6, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v6, 0x2

    .line 46
    :goto_0
    or-int v6, p14, v6

    .line 47
    .line 48
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    if-eqz v9, :cond_1

    .line 53
    .line 54
    const/16 v9, 0x20

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    const/16 v9, 0x10

    .line 58
    .line 59
    :goto_1
    or-int/2addr v6, v9

    .line 60
    invoke-virtual {v14, v3}, Lz0/q;->d(F)Z

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_2

    .line 65
    .line 66
    const/16 v9, 0x100

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    const/16 v9, 0x80

    .line 70
    .line 71
    :goto_2
    or-int/2addr v6, v9

    .line 72
    move/from16 v9, p3

    .line 73
    .line 74
    invoke-virtual {v14, v9}, Lz0/q;->c(Z)Z

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    if-eqz v10, :cond_3

    .line 79
    .line 80
    const/16 v10, 0x800

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    const/16 v10, 0x400

    .line 84
    .line 85
    :goto_3
    or-int/2addr v6, v10

    .line 86
    invoke-virtual {v14, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    if-eqz v10, :cond_4

    .line 91
    .line 92
    const/16 v10, 0x4000

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_4
    const/16 v10, 0x2000

    .line 96
    .line 97
    :goto_4
    or-int/2addr v6, v10

    .line 98
    move-wide/from16 v10, p5

    .line 99
    .line 100
    invoke-virtual {v14, v10, v11}, Lz0/q;->f(J)Z

    .line 101
    .line 102
    .line 103
    move-result v12

    .line 104
    if-eqz v12, :cond_5

    .line 105
    .line 106
    const/high16 v12, 0x20000

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_5
    const/high16 v12, 0x10000

    .line 110
    .line 111
    :goto_5
    or-int/2addr v6, v12

    .line 112
    move-wide/from16 v12, p7

    .line 113
    .line 114
    invoke-virtual {v14, v12, v13}, Lz0/q;->f(J)Z

    .line 115
    .line 116
    .line 117
    move-result v15

    .line 118
    if-eqz v15, :cond_6

    .line 119
    .line 120
    const/high16 v15, 0x100000

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_6
    const/high16 v15, 0x80000

    .line 124
    .line 125
    :goto_6
    or-int/2addr v6, v15

    .line 126
    move/from16 v15, p9

    .line 127
    .line 128
    invoke-virtual {v14, v15}, Lz0/q;->d(F)Z

    .line 129
    .line 130
    .line 131
    move-result v16

    .line 132
    if-eqz v16, :cond_7

    .line 133
    .line 134
    const/high16 v16, 0x800000

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_7
    const/high16 v16, 0x400000

    .line 138
    .line 139
    :goto_7
    or-int v6, v6, v16

    .line 140
    .line 141
    move/from16 v7, p10

    .line 142
    .line 143
    invoke-virtual {v14, v7}, Lz0/q;->d(F)Z

    .line 144
    .line 145
    .line 146
    move-result v16

    .line 147
    if-eqz v16, :cond_8

    .line 148
    .line 149
    const/high16 v16, 0x4000000

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_8
    const/high16 v16, 0x2000000

    .line 153
    .line 154
    :goto_8
    or-int v6, v6, v16

    .line 155
    .line 156
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v16

    .line 160
    if-eqz v16, :cond_9

    .line 161
    .line 162
    const/high16 v16, 0x20000000

    .line 163
    .line 164
    goto :goto_9

    .line 165
    :cond_9
    const/high16 v16, 0x10000000

    .line 166
    .line 167
    :goto_9
    or-int v6, v6, v16

    .line 168
    .line 169
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v16

    .line 173
    if-eqz v16, :cond_a

    .line 174
    .line 175
    const/16 v16, 0x4

    .line 176
    .line 177
    goto :goto_a

    .line 178
    :cond_a
    const/16 v16, 0x2

    .line 179
    .line 180
    :goto_a
    const v17, 0x5b6db6db

    .line 181
    .line 182
    .line 183
    and-int v8, v6, v17

    .line 184
    .line 185
    const v5, 0x12492492

    .line 186
    .line 187
    .line 188
    if-ne v8, v5, :cond_c

    .line 189
    .line 190
    and-int/lit8 v5, v16, 0xb

    .line 191
    .line 192
    const/4 v8, 0x2

    .line 193
    if-ne v5, v8, :cond_c

    .line 194
    .line 195
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    if-nez v5, :cond_b

    .line 200
    .line 201
    goto :goto_b

    .line 202
    :cond_b
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_11

    .line 206
    .line 207
    :cond_c
    :goto_b
    const v5, 0x2e20b340

    .line 208
    .line 209
    .line 210
    invoke-virtual {v14, v5}, Lz0/q;->z(I)V

    .line 211
    .line 212
    .line 213
    const v5, -0x1d58f75c

    .line 214
    .line 215
    .line 216
    invoke-virtual {v14, v5}, Lz0/q;->z(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 224
    .line 225
    if-ne v5, v8, :cond_d

    .line 226
    .line 227
    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 228
    .line 229
    invoke-virtual {v14}, Lz0/q;->p()Lei/e;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    move/from16 p13, v6

    .line 234
    .line 235
    new-instance v6, Lz0/e1;

    .line 236
    .line 237
    invoke-direct {v6, v5}, Lz0/e1;-><init>(Lei/e;)V

    .line 238
    .line 239
    .line 240
    new-instance v5, Lz0/I;

    .line 241
    .line 242
    invoke-direct {v5, v6}, Lz0/I;-><init>(LNj/G;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v14, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    goto :goto_c

    .line 249
    :cond_d
    move/from16 p13, v6

    .line 250
    .line 251
    :goto_c
    const/4 v6, 0x0

    .line 252
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 253
    .line 254
    .line 255
    check-cast v5, Lz0/I;

    .line 256
    .line 257
    iget-object v5, v5, Lz0/I;->a:LNj/G;

    .line 258
    .line 259
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 260
    .line 261
    .line 262
    sget-object v6, LO/D0;->Vertical:LO/D0;

    .line 263
    .line 264
    new-instance v7, Lxh/H;

    .line 265
    .line 266
    invoke-direct {v7, v5, v2, v1}, Lxh/H;-><init>(LNj/G;Loi/l;Lxh/Q;)V

    .line 267
    .line 268
    .line 269
    invoke-static {v1, v7, v14}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 270
    .line 271
    .line 272
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 273
    .line 274
    const/4 v9, 0x0

    .line 275
    const/4 v10, 0x1

    .line 276
    invoke-static {v7, v9, v3, v10}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    const/high16 v9, 0x3f800000    # 1.0f

    .line 281
    .line 282
    invoke-static {v7, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    const v9, 0x44faf204

    .line 287
    .line 288
    .line 289
    invoke-virtual {v14, v9}, Lz0/q;->z(I)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v9

    .line 296
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v11

    .line 300
    const-string v10, "orientation"

    .line 301
    .line 302
    iget-object v3, v1, Lxh/Q;->a:Lxh/o;

    .line 303
    .line 304
    if-nez v9, :cond_f

    .line 305
    .line 306
    if-ne v11, v8, :cond_e

    .line 307
    .line 308
    goto :goto_e

    .line 309
    :cond_e
    :goto_d
    const/4 v5, 0x0

    .line 310
    goto :goto_f

    .line 311
    :cond_f
    :goto_e
    new-instance v9, Lxh/J;

    .line 312
    .line 313
    invoke-direct {v9, v5, v1}, Lxh/J;-><init>(LNj/G;Lxh/Q;)V

    .line 314
    .line 315
    .line 316
    const-string v5, "draggableState"

    .line 317
    .line 318
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v6, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    new-instance v11, Lxh/s;

    .line 325
    .line 326
    invoke-direct {v11, v3, v9, v6}, Lxh/s;-><init>(Lxh/o;Lxh/J;LO/D0;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v14, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    goto :goto_d

    .line 333
    :goto_f
    invoke-virtual {v14, v5}, Lz0/q;->Y(Z)V

    .line 334
    .line 335
    .line 336
    check-cast v11, Lh1/a;

    .line 337
    .line 338
    const/4 v5, 0x0

    .line 339
    invoke-static {v7, v11, v5}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v7

    .line 343
    iget-object v9, v3, Lxh/o;->l:Lz0/C0;

    .line 344
    .line 345
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v9

    .line 349
    if-eqz v9, :cond_10

    .line 350
    .line 351
    const/16 v20, 0x1

    .line 352
    .line 353
    goto :goto_10

    .line 354
    :cond_10
    const/16 v20, 0x0

    .line 355
    .line 356
    :goto_10
    const-string v9, "<this>"

    .line 357
    .line 358
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-static {v6, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    new-instance v9, Lxh/e;

    .line 365
    .line 366
    invoke-direct {v9, v3, v5}, Lxh/e;-><init>(Lxh/o;Lkotlin/coroutines/Continuation;)V

    .line 367
    .line 368
    .line 369
    const/16 v19, 0x0

    .line 370
    .line 371
    const/16 v22, 0x0

    .line 372
    .line 373
    iget-object v3, v3, Lxh/o;->f:Lxh/o$c;

    .line 374
    .line 375
    const/16 v23, 0x20

    .line 376
    .line 377
    move/from16 v18, p3

    .line 378
    .line 379
    move-object/from16 v16, v3

    .line 380
    .line 381
    move-object/from16 v17, v6

    .line 382
    .line 383
    move-object v15, v7

    .line 384
    move-object/from16 v21, v9

    .line 385
    .line 386
    invoke-static/range {v15 .. v23}, LO/a0;->a(LO0/i;LO/e0;LO/D0;ZLQ/k;ZLoi/q;ZI)LO0/i;

    .line 387
    .line 388
    .line 389
    move-result-object v3

    .line 390
    const v5, -0x6bf7df56

    .line 391
    .line 392
    .line 393
    invoke-virtual {v14, v5}, Lz0/q;->z(I)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    move-result v5

    .line 400
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v6

    .line 404
    or-int/2addr v5, v6

    .line 405
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    if-nez v5, :cond_11

    .line 410
    .line 411
    if-ne v6, v8, :cond_12

    .line 412
    .line 413
    :cond_11
    new-instance v6, Lxh/K;

    .line 414
    .line 415
    invoke-direct {v6, v1, v2}, Lxh/K;-><init>(Lxh/Q;Loi/l;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v14, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    :cond_12
    check-cast v6, Loi/l;

    .line 422
    .line 423
    const/4 v5, 0x0

    .line 424
    invoke-virtual {v14, v5}, Lz0/q;->Y(Z)V

    .line 425
    .line 426
    .line 427
    invoke-static {v3, v6}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    new-instance v5, Lxh/L;

    .line 432
    .line 433
    invoke-direct {v5, v0, v4}, Lxh/L;-><init>(LH0/h;LH0/h;)V

    .line 434
    .line 435
    .line 436
    const v6, 0x4ca9f69d    # 8.9109736E7f

    .line 437
    .line 438
    .line 439
    invoke-static {v14, v6, v5}, LH0/i;->b(Lz0/n;ILkotlin/jvm/internal/n;)LH0/h;

    .line 440
    .line 441
    .line 442
    move-result-object v5

    .line 443
    shr-int/lit8 v6, p13, 0x9

    .line 444
    .line 445
    and-int/lit8 v7, v6, 0x70

    .line 446
    .line 447
    const/high16 v8, 0xc00000

    .line 448
    .line 449
    or-int/2addr v7, v8

    .line 450
    and-int/lit16 v8, v6, 0x380

    .line 451
    .line 452
    or-int/2addr v7, v8

    .line 453
    and-int/lit16 v8, v6, 0x1c00

    .line 454
    .line 455
    or-int/2addr v7, v8

    .line 456
    const v8, 0xe000

    .line 457
    .line 458
    .line 459
    and-int/2addr v8, v6

    .line 460
    or-int/2addr v7, v8

    .line 461
    const/high16 v8, 0x70000

    .line 462
    .line 463
    and-int/2addr v6, v8

    .line 464
    or-int v15, v7, v6

    .line 465
    .line 466
    const/16 v16, 0x40

    .line 467
    .line 468
    const/4 v12, 0x0

    .line 469
    move-wide/from16 v6, p5

    .line 470
    .line 471
    move-wide/from16 v8, p7

    .line 472
    .line 473
    move/from16 v10, p9

    .line 474
    .line 475
    move/from16 v11, p10

    .line 476
    .line 477
    move-object v4, v3

    .line 478
    move-object v13, v5

    .line 479
    move-object/from16 v5, p4

    .line 480
    .line 481
    invoke-static/range {v4 .. v16}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 482
    .line 483
    .line 484
    :goto_11
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 485
    .line 486
    .line 487
    move-result-object v15

    .line 488
    if-eqz v15, :cond_13

    .line 489
    .line 490
    new-instance v0, Lxh/M;

    .line 491
    .line 492
    move/from16 v3, p2

    .line 493
    .line 494
    move/from16 v4, p3

    .line 495
    .line 496
    move-object/from16 v5, p4

    .line 497
    .line 498
    move-wide/from16 v6, p5

    .line 499
    .line 500
    move-wide/from16 v8, p7

    .line 501
    .line 502
    move/from16 v10, p9

    .line 503
    .line 504
    move/from16 v11, p10

    .line 505
    .line 506
    move-object/from16 v12, p11

    .line 507
    .line 508
    move-object/from16 v13, p12

    .line 509
    .line 510
    move/from16 v14, p14

    .line 511
    .line 512
    invoke-direct/range {v0 .. v14}, Lxh/M;-><init>(Lxh/Q;Loi/l;FZLV0/f0;JJFFLH0/h;LH0/h;I)V

    .line 513
    .line 514
    .line 515
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 516
    .line 517
    :cond_13
    return-void
.end method

.method public static final d(Lxh/Q;Lz0/n;)Lxh/P;
    .locals 4

    .line 1
    const-string v0, "sheetState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x736dd999

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->z(I)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 13
    .line 14
    const v1, -0x1d58f75c

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v1}, Lz0/n;->z(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-ne v1, v0, :cond_0

    .line 25
    .line 26
    new-instance v1, Lw0/W4;

    .line 27
    .line 28
    invoke-direct {v1}, Lw0/W4;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-interface {p1}, Lz0/n;->N()V

    .line 35
    .line 36
    .line 37
    check-cast v1, Lw0/W4;

    .line 38
    .line 39
    const v2, 0x1e7b2b64

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v2}, Lz0/n;->z(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    or-int/2addr v2, v3

    .line 54
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-nez v2, :cond_1

    .line 59
    .line 60
    if-ne v3, v0, :cond_2

    .line 61
    .line 62
    :cond_1
    new-instance v3, Lxh/P;

    .line 63
    .line 64
    invoke-direct {v3, p0, v1}, Lxh/P;-><init>(Lxh/Q;Lw0/W4;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-interface {p1}, Lz0/n;->N()V

    .line 71
    .line 72
    .line 73
    check-cast v3, Lxh/P;

    .line 74
    .line 75
    invoke-interface {p1}, Lz0/n;->N()V

    .line 76
    .line 77
    .line 78
    return-object v3
.end method
