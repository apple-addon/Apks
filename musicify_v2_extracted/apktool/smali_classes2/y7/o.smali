.class public final Ly7/o;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LU/L;LWb/s;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x5e25db78

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    move v0, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    :goto_0
    or-int/2addr v0, p3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p3

    .line 25
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 26
    .line 27
    const/16 v3, 0x20

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    move v2, v3

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v2, 0x10

    .line 40
    .line 41
    :goto_2
    or-int/2addr v0, v2

    .line 42
    :cond_3
    and-int/lit8 v2, v0, 0x13

    .line 43
    .line 44
    const/16 v4, 0x12

    .line 45
    .line 46
    if-ne v2, v4, :cond_5

    .line 47
    .line 48
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_4
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto :goto_6

    .line 59
    :cond_5
    :goto_3
    iget-object v2, p0, LU/L;->i:LO/D;

    .line 60
    .line 61
    invoke-virtual {v2}, LO/D;->b()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const v4, 0x7d2db73f

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v4}, Lz0/q;->P(I)V

    .line 73
    .line 74
    .line 75
    and-int/lit8 v4, v0, 0xe

    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    const/4 v6, 0x1

    .line 79
    if-ne v4, v1, :cond_6

    .line 80
    .line 81
    move v1, v6

    .line 82
    goto :goto_4

    .line 83
    :cond_6
    move v1, v5

    .line 84
    :goto_4
    and-int/lit8 v0, v0, 0x70

    .line 85
    .line 86
    if-ne v0, v3, :cond_7

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_7
    move v6, v5

    .line 90
    :goto_5
    or-int v0, v1, v6

    .line 91
    .line 92
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-nez v0, :cond_8

    .line 97
    .line 98
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 99
    .line 100
    if-ne v1, v0, :cond_9

    .line 101
    .line 102
    :cond_8
    new-instance v1, Ly7/o$a;

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    invoke-direct {v1, p0, p1, v0}, Ly7/o$a;-><init>(LU/L;LWb/s;Lkotlin/coroutines/Continuation;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_9
    check-cast v1, Loi/p;

    .line 112
    .line 113
    invoke-virtual {p2, v5}, Lz0/q;->Y(Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {v2, v1, p2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    :goto_6
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    if-eqz p2, :cond_a

    .line 124
    .line 125
    new-instance v0, LI/z0;

    .line 126
    .line 127
    const/4 v1, 0x2

    .line 128
    invoke-direct {v0, p3, v1, p0, p1}, LI/z0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 132
    .line 133
    :cond_a
    return-void
.end method

.method public static final b(LO0/i$a;LS/T0;LU/L;LQj/g;Lz0/t0;LD7/q;LD7/r;ZLt7/i;Loi/l;Loi/p;Loi/p;LH0/h;LH0/h;Loi/p;Loi/l;LH0/h;Lz0/n;II)V
    .locals 32

    move-object/from16 v1, p2

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    move-object/from16 v0, p8

    move-object/from16 v10, p9

    move-object/from16 v12, p10

    move-object/from16 v13, p11

    move-object/from16 v8, p12

    move-object/from16 v9, p13

    move-object/from16 v11, p15

    move/from16 v14, p18

    move/from16 v15, p19

    const-string v2, "trackListFlow"

    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "trackStates"

    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onEvent"

    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onLibraryAction"

    invoke-static {v12, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onQueueAction"

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "relatedContent"

    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, 0x1e441f2a

    move-object/from16 v3, p17

    .line 1
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    or-int/lit8 v2, v14, 0x6

    and-int/lit8 v3, v14, 0x30

    const/16 v16, 0x20

    if-nez v3, :cond_1

    move-object/from16 v3, p1

    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_0

    move/from16 v17, v16

    goto :goto_0

    :cond_0
    const/16 v17, 0x10

    :goto_0
    or-int v2, v2, v17

    goto :goto_1

    :cond_1
    move-object/from16 v3, p1

    :goto_1
    and-int/lit16 v5, v14, 0x180

    const/16 v17, 0x80

    const/16 v18, 0x100

    if-nez v5, :cond_3

    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    move/from16 v5, v18

    goto :goto_2

    :cond_2
    move/from16 v5, v17

    :goto_2
    or-int/2addr v2, v5

    :cond_3
    and-int/lit16 v5, v14, 0xc00

    const/16 v19, 0x400

    const/16 v20, 0x800

    if-nez v5, :cond_5

    invoke-virtual {v4, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    move/from16 v5, v20

    goto :goto_3

    :cond_4
    move/from16 v5, v19

    :goto_3
    or-int/2addr v2, v5

    :cond_5
    and-int/lit16 v5, v14, 0x6000

    const/16 v21, 0x2000

    const/16 v22, 0x4000

    if-nez v5, :cond_7

    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    move/from16 v5, v22

    goto :goto_4

    :cond_6
    move/from16 v5, v21

    :goto_4
    or-int/2addr v2, v5

    :cond_7
    const/high16 v5, 0x30000

    and-int v23, v14, v5

    const/high16 v24, 0x20000

    const/high16 v25, 0x10000

    move-object/from16 v7, p5

    if-nez v23, :cond_9

    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_8

    move/from16 v23, v24

    goto :goto_5

    :cond_8
    move/from16 v23, v25

    :goto_5
    or-int v2, v2, v23

    :cond_9
    const/high16 v23, 0x180000

    and-int v26, v14, v23

    const/high16 v27, 0x80000

    const/high16 v28, 0x100000

    move-object/from16 v7, p6

    if-nez v26, :cond_b

    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_a

    move/from16 v26, v28

    goto :goto_6

    :cond_a
    move/from16 v26, v27

    :goto_6
    or-int v2, v2, v26

    :cond_b
    const/high16 v26, 0xc00000

    and-int v26, v14, v26

    move/from16 v7, p7

    if-nez v26, :cond_d

    invoke-virtual {v4, v7}, Lz0/q;->c(Z)Z

    move-result v26

    if-eqz v26, :cond_c

    const/high16 v26, 0x800000

    goto :goto_7

    :cond_c
    const/high16 v26, 0x400000

    :goto_7
    or-int v2, v2, v26

    :cond_d
    const/high16 v26, 0x6000000

    and-int v26, v14, v26

    if-nez v26, :cond_f

    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_e

    const/high16 v26, 0x4000000

    goto :goto_8

    :cond_e
    const/high16 v26, 0x2000000

    :goto_8
    or-int v2, v2, v26

    :cond_f
    const/high16 v26, 0x30000000

    and-int v26, v14, v26

    if-nez v26, :cond_11

    invoke-virtual {v4, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_10

    const/high16 v26, 0x20000000

    goto :goto_9

    :cond_10
    const/high16 v26, 0x10000000

    :goto_9
    or-int v2, v2, v26

    :cond_11
    and-int/lit8 v26, v15, 0x6

    if-nez v26, :cond_13

    invoke-virtual {v4, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_12

    const/16 v26, 0x4

    goto :goto_a

    :cond_12
    const/16 v26, 0x2

    :goto_a
    or-int v26, v15, v26

    goto :goto_b

    :cond_13
    move/from16 v26, v15

    :goto_b
    and-int/lit8 v29, v15, 0x30

    if-nez v29, :cond_15

    invoke-virtual {v4, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v29

    if-eqz v29, :cond_14

    goto :goto_c

    :cond_14
    const/16 v16, 0x10

    :goto_c
    or-int v26, v26, v16

    :cond_15
    move/from16 p17, v5

    and-int/lit16 v5, v15, 0x180

    if-nez v5, :cond_17

    invoke-virtual {v4, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_16

    move/from16 v17, v18

    :cond_16
    or-int v26, v26, v17

    :cond_17
    and-int/lit16 v5, v15, 0xc00

    if-nez v5, :cond_19

    invoke-virtual {v4, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_18

    move/from16 v19, v20

    :cond_18
    or-int v26, v26, v19

    :cond_19
    and-int/lit16 v5, v15, 0x6000

    if-nez v5, :cond_1b

    move-object/from16 v5, p14

    invoke-virtual {v4, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_1a

    move/from16 v21, v22

    :cond_1a
    or-int v26, v26, v21

    goto :goto_d

    :cond_1b
    move-object/from16 v5, p14

    :goto_d
    and-int v16, v15, p17

    if-nez v16, :cond_1d

    invoke-virtual {v4, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_1c

    goto :goto_e

    :cond_1c
    move/from16 v24, v25

    :goto_e
    or-int v26, v26, v24

    :cond_1d
    and-int v16, v15, v23

    move-object/from16 v7, p16

    if-nez v16, :cond_1f

    invoke-virtual {v4, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_1e

    move/from16 v27, v28

    :cond_1e
    or-int v26, v26, v27

    :cond_1f
    const v16, 0x12492493

    and-int v0, v2, v16

    const v1, 0x12492492

    if-ne v0, v1, :cond_21

    const v0, 0x92493

    and-int v0, v26, v0

    const v1, 0x92492

    if-ne v0, v1, :cond_21

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_20

    goto :goto_f

    .line 2
    :cond_20
    invoke-virtual {v4}, Lz0/q;->I()V

    move-object/from16 v1, p0

    move-object/from16 v30, v4

    goto/16 :goto_13

    .line 3
    :cond_21
    :goto_f
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 4
    sget-object v1, LU4/h;->a:Landroidx/paging/y;

    const v1, 0x172138fe

    .line 5
    invoke-virtual {v4, v1}, Lz0/q;->z(I)V

    .line 6
    sget-object v1, Lei/f;->a:Lei/f;

    move-object/from16 p0, v0

    const v0, 0x3e5fc273

    .line 7
    invoke-virtual {v4, v0}, Lz0/q;->z(I)V

    .line 8
    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    move/from16 p17, v0

    .line 9
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v0

    .line 10
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez p17, :cond_22

    if-ne v0, v7, :cond_23

    .line 11
    :cond_22
    new-instance v0, LU4/e;

    invoke-direct {v0, v6}, LU4/e;-><init>(LQj/g;)V

    .line 12
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 13
    :cond_23
    check-cast v0, LU4/e;

    const/4 v6, 0x0

    .line 14
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    const v6, 0x3e5fc2c1

    .line 15
    invoke-virtual {v4, v6}, Lz0/q;->z(I)V

    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    or-int v6, v6, v16

    .line 16
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    const/4 v5, 0x0

    if-nez v6, :cond_24

    if-ne v3, v7, :cond_25

    .line 17
    :cond_24
    new-instance v3, LU4/f;

    invoke-direct {v3, v1, v0, v5}, LU4/f;-><init>(Lei/e;LU4/e;Lkotlin/coroutines/Continuation;)V

    .line 18
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 19
    :cond_25
    check-cast v3, Loi/p;

    const/4 v6, 0x0

    .line 20
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 21
    invoke-static {v0, v3, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v3, 0x3e5fc3ce

    .line 22
    invoke-virtual {v4, v3}, Lz0/q;->z(I)V

    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    .line 23
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_26

    if-ne v6, v7, :cond_27

    .line 24
    :cond_26
    new-instance v6, LU4/g;

    invoke-direct {v6, v1, v0, v5}, LU4/g;-><init>(Lei/e;LU4/e;Lkotlin/coroutines/Continuation;)V

    .line 25
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 26
    :cond_27
    check-cast v6, Loi/p;

    const/4 v1, 0x0

    .line 27
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 28
    invoke-static {v0, v6, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 29
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    if-eqz v8, :cond_28

    .line 30
    new-instance v1, Lkotlin/Pair;

    const-string v3, "banner"

    invoke-direct {v1, v3, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_10

    :cond_28
    move-object v1, v5

    :goto_10
    if-eqz v9, :cond_29

    .line 31
    new-instance v5, Lkotlin/Pair;

    const-string v3, "header"

    invoke-direct {v5, v3, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    :cond_29
    filled-new-array {v1, v5}, [Lkotlin/Pair;

    move-result-object v1

    .line 33
    invoke-static {v1}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    const v1, -0x42910dbf    # -0.0583365f

    .line 34
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    if-eqz p8, :cond_2a

    .line 35
    move-object v1, v6

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    shr-int/lit8 v1, v2, 0x18

    and-int/lit8 v1, v1, 0xe

    or-int/lit8 v1, v1, 0x40

    and-int/lit16 v5, v2, 0x380

    or-int/2addr v5, v1

    move-object v1, v6

    move-object/from16 v6, p0

    move-object/from16 p0, v1

    move-object v1, v0

    move/from16 v16, v2

    move-object/from16 v2, p2

    move-object/from16 v0, p8

    .line 36
    invoke-static/range {v0 .. v5}, LKf/f;->d(Lt7/i;LU4/e;LU/L;ILz0/n;I)V

    move-object v0, v4

    move-object v4, v1

    move-object v1, v2

    :goto_11
    const/4 v2, 0x0

    goto :goto_12

    :cond_2a
    move-object v1, v6

    move-object/from16 v6, p0

    move-object/from16 p0, v1

    move-object v1, v4

    move-object v4, v0

    move-object v0, v1

    move-object/from16 v1, p2

    move/from16 v16, v2

    goto :goto_11

    .line 37
    :goto_12
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 38
    invoke-static {v0}, LRb/c;->b(Lz0/n;)LRb/d;

    move-result-object v2

    const v3, 0x2d0336db

    .line 39
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    const v3, -0x695b7ba3

    .line 40
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 41
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v7, :cond_2b

    .line 42
    new-instance v3, LWb/s;

    invoke-direct {v3}, LWb/s;-><init>()V

    .line 43
    invoke-virtual {v0, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 44
    :cond_2b
    check-cast v3, LWb/s;

    const/4 v5, 0x0

    .line 45
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    shr-int/lit8 v5, v16, 0x6

    and-int/lit8 v5, v5, 0xe

    .line 46
    invoke-static {v1, v3, v0, v5}, Ly7/o;->a(LU/L;LWb/s;Lz0/n;I)V

    const/high16 v5, 0x3f800000    # 1.0f

    .line 47
    invoke-static {v6, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v17

    move-object v5, v0

    .line 48
    new-instance v0, Ly7/t;

    iget-object v7, v2, LRb/d;->f:LSb/z5;

    move-object/from16 v2, p1

    move-object/from16 v9, p5

    move/from16 v8, p7

    move-object/from16 v14, p14

    move-object/from16 v15, p16

    move-object/from16 v30, v5

    move-object/from16 v18, v6

    move-object/from16 v16, v11

    move-object/from16 v5, p4

    move-object v6, v3

    move-object v11, v10

    move-object/from16 v3, p0

    move-object/from16 v10, p6

    invoke-direct/range {v0 .. v16}, Ly7/t;-><init>(LU/L;LS/T0;Ljava/util/List;LU4/e;Lz0/t0;LWb/s;LSb/z5;ZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Loi/p;LH0/h;Loi/l;)V

    const v1, -0x5ccd996c

    const/4 v2, 0x1

    move-object/from16 v4, v30

    invoke-static {v1, v2, v0, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v5

    const/4 v8, 0x6

    const/4 v4, 0x0

    const/16 v7, 0xc00

    move-object/from16 v3, v17

    move-object/from16 v6, v30

    invoke-static/range {v3 .. v8}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    move-object/from16 v1, v18

    .line 49
    :goto_13
    invoke-virtual/range {v30 .. v30}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_2c

    move-object v2, v0

    new-instance v0, Ly7/n;

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move/from16 v18, p18

    move/from16 v19, p19

    move-object/from16 v31, v2

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v19}, Ly7/n;-><init>(LO0/i$a;LS/T0;LU/L;LQj/g;Lz0/t0;LD7/q;LD7/r;ZLt7/i;Loi/l;Loi/p;Loi/p;LH0/h;LH0/h;Loi/p;Loi/l;LH0/h;II)V

    move-object/from16 v2, v31

    .line 50
    iput-object v0, v2, Lz0/S0;->d:Loi/p;

    :cond_2c
    return-void
.end method
