.class public final LXb/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;Lz0/n;III)V
    .locals 31

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v0, p16

    move/from16 v1, p17

    move/from16 v4, p18

    const-string v5, "value"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "onValueChange"

    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v5, -0x7216c23d

    move-object/from16 v6, p15

    .line 1
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    move-result-object v5

    and-int/lit8 v6, v0, 0x6

    move-object/from16 v10, p0

    if-nez v6, :cond_1

    invoke-virtual {v5, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x4

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v0

    goto :goto_1

    :cond_1
    move v6, v0

    :goto_1
    and-int/lit8 v9, v0, 0x30

    if-nez v9, :cond_3

    invoke-virtual {v5, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2

    const/16 v9, 0x20

    goto :goto_2

    :cond_2
    const/16 v9, 0x10

    :goto_2
    or-int/2addr v6, v9

    :cond_3
    and-int/lit16 v9, v0, 0x180

    if-nez v9, :cond_5

    invoke-virtual {v5, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    const/16 v9, 0x100

    goto :goto_3

    :cond_4
    const/16 v9, 0x80

    :goto_3
    or-int/2addr v6, v9

    :cond_5
    and-int/lit16 v9, v0, 0xc00

    const/16 v16, 0x400

    if-nez v9, :cond_7

    move-object/from16 v9, p3

    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_6

    const/16 v17, 0x800

    goto :goto_4

    :cond_6
    move/from16 v17, v16

    :goto_4
    or-int v6, v6, v17

    goto :goto_5

    :cond_7
    move-object/from16 v9, p3

    :goto_5
    or-int/lit16 v7, v6, 0x6000

    and-int/lit8 v17, v4, 0x20

    if-eqz v17, :cond_9

    const v7, 0x36000

    or-int/2addr v7, v6

    :cond_8
    move-object/from16 v6, p5

    goto :goto_7

    :cond_9
    const/high16 v6, 0x30000

    and-int/2addr v6, v0

    if-nez v6, :cond_8

    move-object/from16 v6, p5

    invoke-virtual {v5, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_a

    const/high16 v18, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v18, 0x10000

    :goto_6
    or-int v7, v7, v18

    :goto_7
    and-int/lit8 v18, v4, 0x40

    const/high16 v19, 0x180000

    if-eqz v18, :cond_b

    or-int v7, v7, v19

    move-object/from16 v8, p6

    goto :goto_9

    :cond_b
    and-int v19, v0, v19

    move-object/from16 v8, p6

    if-nez v19, :cond_d

    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_c

    const/high16 v20, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v20, 0x80000

    :goto_8
    or-int v7, v7, v20

    :cond_d
    :goto_9
    and-int/lit16 v11, v4, 0x80

    const/high16 v21, 0xc00000

    if-eqz v11, :cond_e

    or-int v7, v7, v21

    move/from16 v12, p7

    goto :goto_b

    :cond_e
    and-int v21, v0, v21

    move/from16 v12, p7

    if-nez v21, :cond_10

    invoke-virtual {v5, v12}, Lz0/q;->c(Z)Z

    move-result v22

    if-eqz v22, :cond_f

    const/high16 v22, 0x800000

    goto :goto_a

    :cond_f
    const/high16 v22, 0x400000

    :goto_a
    or-int v7, v7, v22

    :cond_10
    :goto_b
    and-int/lit16 v13, v4, 0x100

    const/high16 v23, 0x6000000

    if-eqz v13, :cond_11

    or-int v7, v7, v23

    move/from16 v14, p8

    goto :goto_d

    :cond_11
    and-int v23, v0, v23

    move/from16 v14, p8

    if-nez v23, :cond_13

    invoke-virtual {v5, v14}, Lz0/q;->c(Z)Z

    move-result v24

    if-eqz v24, :cond_12

    const/high16 v24, 0x4000000

    goto :goto_c

    :cond_12
    const/high16 v24, 0x2000000

    :goto_c
    or-int v7, v7, v24

    :cond_13
    :goto_d
    and-int/lit16 v15, v4, 0x200

    const/high16 v25, 0x30000000

    if-eqz v15, :cond_14

    or-int v7, v7, v25

    move/from16 v0, p9

    goto :goto_f

    :cond_14
    and-int v25, v0, v25

    move/from16 v0, p9

    if-nez v25, :cond_16

    invoke-virtual {v5, v0}, Lz0/q;->c(Z)Z

    move-result v25

    if-eqz v25, :cond_15

    const/high16 v25, 0x20000000

    goto :goto_e

    :cond_15
    const/high16 v25, 0x10000000

    :goto_e
    or-int v7, v7, v25

    :cond_16
    :goto_f
    and-int/lit16 v0, v4, 0x400

    if-eqz v0, :cond_17

    or-int/lit8 v19, v1, 0x6

    move/from16 v25, v0

    move/from16 v0, p10

    goto :goto_11

    :cond_17
    and-int/lit8 v25, v1, 0x6

    if-nez v25, :cond_19

    move/from16 v25, v0

    move/from16 v0, p10

    invoke-virtual {v5, v0}, Lz0/q;->e(I)Z

    move-result v26

    if-eqz v26, :cond_18

    const/16 v19, 0x4

    goto :goto_10

    :cond_18
    const/16 v19, 0x2

    :goto_10
    or-int v19, v1, v19

    goto :goto_11

    :cond_19
    move/from16 v25, v0

    move/from16 v0, p10

    move/from16 v19, v1

    :goto_11
    and-int/lit16 v0, v4, 0x800

    if-eqz v0, :cond_1a

    or-int/lit8 v19, v19, 0x30

    move/from16 v26, v0

    :goto_12
    move/from16 v0, v19

    goto :goto_14

    :cond_1a
    and-int/lit8 v26, v1, 0x30

    if-nez v26, :cond_1c

    move/from16 v26, v0

    move/from16 v0, p11

    invoke-virtual {v5, v0}, Lz0/q;->e(I)Z

    move-result v27

    if-eqz v27, :cond_1b

    const/16 v20, 0x20

    goto :goto_13

    :cond_1b
    const/16 v20, 0x10

    :goto_13
    or-int v19, v19, v20

    goto :goto_12

    :cond_1c
    move/from16 v26, v0

    move/from16 v0, p11

    goto :goto_12

    :goto_14
    and-int/lit16 v2, v4, 0x1000

    if-eqz v2, :cond_1d

    or-int/lit16 v0, v0, 0x180

    goto :goto_17

    :cond_1d
    move/from16 v19, v0

    and-int/lit16 v0, v1, 0x180

    if-nez v0, :cond_1f

    move-object/from16 v0, p12

    invoke-virtual {v5, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_1e

    const/16 v22, 0x100

    goto :goto_15

    :cond_1e
    const/16 v22, 0x80

    :goto_15
    or-int v19, v19, v22

    :goto_16
    move/from16 v0, v19

    goto :goto_17

    :cond_1f
    move-object/from16 v0, p12

    goto :goto_16

    :goto_17
    move/from16 v19, v2

    and-int/lit16 v2, v4, 0x2000

    if-eqz v2, :cond_20

    or-int/lit16 v0, v0, 0xc00

    move/from16 v16, v0

    move-object/from16 v0, p13

    goto :goto_18

    :cond_20
    move/from16 v20, v0

    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_22

    move-object/from16 v0, p13

    invoke-virtual {v5, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_21

    const/16 v16, 0x800

    :cond_21
    or-int v16, v20, v16

    goto :goto_18

    :cond_22
    move-object/from16 v0, p13

    move/from16 v16, v20

    :goto_18
    and-int/lit16 v0, v1, 0x6000

    if-nez v0, :cond_25

    and-int/lit16 v0, v4, 0x4000

    if-nez v0, :cond_23

    move-object/from16 v0, p14

    invoke-virtual {v5, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_24

    const/16 v20, 0x4000

    goto :goto_19

    :cond_23
    move-object/from16 v0, p14

    :cond_24
    const/16 v20, 0x2000

    :goto_19
    or-int v16, v16, v20

    :goto_1a
    move/from16 v0, v16

    goto :goto_1b

    :cond_25
    move-object/from16 v0, p14

    goto :goto_1a

    :goto_1b
    const v16, 0x12492493

    and-int v7, v7, v16

    const v1, 0x12492492

    if-ne v7, v1, :cond_27

    and-int/lit16 v0, v0, 0x2493

    const/16 v1, 0x2492

    if-ne v0, v1, :cond_27

    invoke-virtual {v5}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_26

    goto :goto_1c

    .line 2
    :cond_26
    invoke-virtual {v5}, Lz0/q;->I()V

    move/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v13, p12

    move-object/from16 v15, p14

    move-object/from16 v28, v5

    move-object v7, v8

    move v8, v12

    move v9, v14

    move/from16 v5, p4

    move/from16 v12, p11

    move-object/from16 v14, p13

    goto/16 :goto_27

    .line 3
    :cond_27
    :goto_1c
    invoke-virtual {v5}, Lz0/q;->z0()V

    and-int/lit8 v0, p16, 0x1

    const/4 v1, 0x1

    const/4 v7, 0x0

    if-eqz v0, :cond_29

    invoke-virtual {v5}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_28

    goto :goto_1d

    .line 4
    :cond_28
    invoke-virtual {v5}, Lz0/q;->I()V

    move/from16 v17, p4

    move/from16 v18, p9

    move/from16 v2, p11

    move-object/from16 v19, p12

    move-object/from16 v16, p13

    move-object/from16 v0, p14

    move-object v13, v6

    move v11, v12

    move v6, v14

    move-object v14, v8

    move v8, v1

    move/from16 v1, p10

    goto/16 :goto_23

    :cond_29
    :goto_1d
    const/4 v0, 0x0

    if-eqz v17, :cond_2a

    move-object v6, v0

    :cond_2a
    if-eqz v18, :cond_2b

    .line 5
    sget-object v8, LXb/a;->a:LH0/h;

    :cond_2b
    if-eqz v11, :cond_2c

    move v12, v1

    :cond_2c
    if-eqz v13, :cond_2d

    move v14, v7

    :cond_2d
    if-eqz v15, :cond_2e

    move v11, v7

    goto :goto_1e

    :cond_2e
    move/from16 v11, p9

    :goto_1e
    if-eqz v25, :cond_2f

    move v13, v1

    goto :goto_1f

    :cond_2f
    move/from16 v13, p10

    :goto_1f
    if-eqz v26, :cond_30

    const/4 v15, 0x7

    goto :goto_20

    :cond_30
    move/from16 v15, p11

    :goto_20
    if-eqz v19, :cond_31

    move-object/from16 v16, v0

    goto :goto_21

    :cond_31
    move-object/from16 v16, p12

    :goto_21
    if-eqz v2, :cond_32

    goto :goto_22

    :cond_32
    move-object/from16 v0, p13

    :goto_22
    and-int/lit16 v2, v4, 0x4000

    const/16 v17, 0x6

    if-eqz v2, :cond_33

    .line 6
    invoke-static {v5}, LXb/m;->b(Lz0/n;)Lw0/u5;

    move-result-object v2

    move-object/from16 v18, v8

    move v8, v1

    move v1, v13

    move-object v13, v6

    move v6, v14

    move-object/from16 v14, v18

    move/from16 v18, v11

    move v11, v12

    move-object/from16 v19, v16

    move-object/from16 v16, v0

    move-object v0, v2

    move v2, v15

    goto :goto_23

    :cond_33
    move-object v2, v8

    move v8, v1

    move v1, v13

    move-object v13, v6

    move v6, v14

    move-object v14, v2

    move/from16 v18, v11

    move v11, v12

    move v2, v15

    move-object/from16 v19, v16

    move-object/from16 v16, v0

    move-object/from16 v0, p14

    :goto_23
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 7
    sget-object v12, Lp1/o0;->i:Lz0/E1;

    .line 8
    invoke-virtual {v5, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v12

    .line 9
    check-cast v12, LT0/o;

    const v15, 0x7f98e74b

    invoke-virtual {v5, v15}, Lz0/q;->P(I)V

    .line 10
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v15

    .line 11
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v15, v8, :cond_34

    .line 12
    invoke-static {v5}, LJ3/j;->c(Lz0/q;)LQ/l;

    move-result-object v15

    .line 13
    :cond_34
    check-cast v15, LQ/k;

    .line 14
    invoke-virtual {v5, v7}, Lz0/q;->Y(Z)V

    const v7, 0x7f98fb34

    .line 15
    invoke-virtual {v5, v7}, Lz0/q;->P(I)V

    if-nez v19, :cond_37

    const v7, 0x7f98fd05

    invoke-virtual {v5, v7}, Lz0/q;->P(I)V

    invoke-virtual {v5, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v7

    move/from16 p5, v1

    .line 16
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v1

    if-nez v7, :cond_35

    if-ne v1, v8, :cond_36

    .line 17
    :cond_35
    new-instance v1, LO/l;

    const/4 v7, 0x2

    invoke-direct {v1, v12, v7}, LO/l;-><init>(Ljava/lang/Object;I)V

    .line 18
    invoke-virtual {v5, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 19
    :cond_36
    check-cast v1, Loi/a;

    const/4 v7, 0x0

    .line 20
    invoke-virtual {v5, v7}, Lz0/q;->Y(Z)V

    goto :goto_24

    :cond_37
    move/from16 p5, v1

    const/4 v7, 0x0

    move-object/from16 v1, v19

    :goto_24
    invoke-virtual {v5, v7}, Lz0/q;->Y(Z)V

    if-eqz v18, :cond_38

    .line 21
    new-instance v8, LE1/D;

    invoke-direct {v8, v7}, LE1/D;-><init>(I)V

    :goto_25
    move-object v12, v8

    goto :goto_26

    .line 22
    :cond_38
    sget-object v8, LE1/Z$a;->a:LA/c;

    goto :goto_25

    .line 23
    :goto_26
    sget-object v7, Lp0/B0;->a:Lz0/T;

    .line 24
    iget-object v8, v0, Lw0/u5;->k:Lp0/A0;

    .line 25
    invoke-virtual {v7, v8}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object v7

    move-object v8, v5

    move-object v5, v0

    .line 26
    new-instance v0, LXb/l;

    move-object/from16 v29, v7

    move-object/from16 v28, v8

    move-object v4, v9

    move/from16 v7, v17

    move-object/from16 v8, p1

    move-object v9, v3

    move-object v3, v1

    move/from16 v1, p5

    invoke-direct/range {v0 .. v16}, LXb/l;-><init>(IILoi/a;Lz1/X;Lw0/u5;ZILjava/lang/String;Loi/l;LO0/i;ZLE1/Z;Ljava/lang/String;LH0/h;LQ/k;Loi/p;)V

    const v3, -0x369d1efd

    move-object/from16 v8, v28

    const/4 v4, 0x1

    invoke-static {v3, v4, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    const/16 v3, 0x38

    move-object/from16 v4, v29

    .line 27
    invoke-static {v4, v0, v8, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    move v12, v2

    move-object v15, v5

    move v9, v6

    move v5, v7

    move-object/from16 v28, v8

    move v8, v11

    move-object v6, v13

    move-object v7, v14

    move-object/from16 v14, v16

    move/from16 v10, v18

    move-object/from16 v13, v19

    move v11, v1

    .line 28
    :goto_27
    invoke-virtual/range {v28 .. v28}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_39

    move-object v1, v0

    new-instance v0, LXb/h;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v16, p16

    move/from16 v17, p17

    move/from16 v18, p18

    move-object/from16 v30, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v18}, LXb/h;-><init>(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;III)V

    move-object/from16 v1, v30

    .line 29
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_39
    return-void
.end method

.method public static final b(Lz0/n;)Lw0/u5;
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, -0x6fcb4eab

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lw0/B5;->a:Lw0/B5;

    .line 10
    .line 11
    sget-wide v5, LV0/y;->h:J

    .line 12
    .line 13
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lbc/a;

    .line 20
    .line 21
    iget-wide v2, v2, Lbc/a;->z:J

    .line 22
    .line 23
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Lbc/a;

    .line 28
    .line 29
    iget-wide v7, v4, Lbc/a;->z:J

    .line 30
    .line 31
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lbc/a;

    .line 36
    .line 37
    iget-wide v9, v4, Lbc/a;->C:J

    .line 38
    .line 39
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Lbc/a;

    .line 44
    .line 45
    iget-wide v11, v4, Lbc/a;->C:J

    .line 46
    .line 47
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lbc/a;

    .line 52
    .line 53
    iget-wide v13, v1, Lbc/a;->J:J

    .line 54
    .line 55
    const-wide/16 v31, 0x0

    .line 56
    .line 57
    const-wide/16 v33, 0x0

    .line 58
    .line 59
    move-wide/from16 v27, v9

    .line 60
    .line 61
    const-wide/16 v9, 0x0

    .line 62
    .line 63
    move-wide/from16 v29, v11

    .line 64
    .line 65
    const-wide/16 v11, 0x0

    .line 66
    .line 67
    const-wide/16 v21, 0x0

    .line 68
    .line 69
    const-wide/16 v23, 0x0

    .line 70
    .line 71
    const-wide/16 v25, 0x0

    .line 72
    .line 73
    const v36, 0x67ffc6cc

    .line 74
    .line 75
    .line 76
    const/16 v37, 0xfff

    .line 77
    .line 78
    move-wide v1, v2

    .line 79
    move-wide v3, v7

    .line 80
    move-wide v7, v5

    .line 81
    move-wide v15, v5

    .line 82
    move-wide/from16 v17, v5

    .line 83
    .line 84
    move-wide/from16 v19, v5

    .line 85
    .line 86
    move-object/from16 v35, v0

    .line 87
    .line 88
    invoke-static/range {v1 .. v37}, Lw0/B5;->d(JJJJJJJJJJJJJJJJJLz0/n;II)Lw0/u5;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface/range {p0 .. p0}, Lz0/n;->J()V

    .line 93
    .line 94
    .line 95
    return-object v0
.end method
