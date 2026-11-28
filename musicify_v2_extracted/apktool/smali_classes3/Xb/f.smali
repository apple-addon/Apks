.class public final LXb/f;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V
    .locals 30

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v0, p15

    move/from16 v1, p16

    const-string v4, "originalText"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "style"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x3f41c040

    move-object/from16 v5, p14

    .line 1
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v5, v1, 0x1

    if-eqz v5, :cond_0

    or-int/lit8 v8, v0, 0x6

    move v9, v8

    move-object/from16 v8, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v8, v0, 0x6

    if-nez v8, :cond_2

    move-object/from16 v8, p0

    invoke-virtual {v4, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1

    const/4 v9, 0x4

    goto :goto_0

    :cond_1
    const/4 v9, 0x2

    :goto_0
    or-int/2addr v9, v0

    goto :goto_1

    :cond_2
    move-object/from16 v8, p0

    move v9, v0

    :goto_1
    and-int/lit8 v10, v0, 0x30

    if-nez v10, :cond_4

    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    const/16 v10, 0x20

    goto :goto_2

    :cond_3
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v9, v10

    :cond_4
    and-int/lit16 v10, v0, 0x180

    if-nez v10, :cond_6

    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    const/16 v10, 0x100

    goto :goto_3

    :cond_5
    const/16 v10, 0x80

    :goto_3
    or-int/2addr v9, v10

    :cond_6
    and-int/lit8 v10, v1, 0x8

    if-eqz v10, :cond_8

    or-int/lit16 v9, v9, 0xc00

    :cond_7
    move/from16 v12, p3

    goto :goto_5

    :cond_8
    and-int/lit16 v12, v0, 0xc00

    if-nez v12, :cond_7

    move/from16 v12, p3

    invoke-virtual {v4, v12}, Lz0/q;->e(I)Z

    move-result v13

    if-eqz v13, :cond_9

    const/16 v13, 0x800

    goto :goto_4

    :cond_9
    const/16 v13, 0x400

    :goto_4
    or-int/2addr v9, v13

    :goto_5
    and-int/lit8 v13, v1, 0x10

    if-eqz v13, :cond_b

    or-int/lit16 v9, v9, 0x6000

    :cond_a
    move/from16 v14, p4

    goto :goto_7

    :cond_b
    and-int/lit16 v14, v0, 0x6000

    if-nez v14, :cond_a

    move/from16 v14, p4

    invoke-virtual {v4, v14}, Lz0/q;->e(I)Z

    move-result v15

    if-eqz v15, :cond_c

    const/16 v15, 0x4000

    goto :goto_6

    :cond_c
    const/16 v15, 0x2000

    :goto_6
    or-int/2addr v9, v15

    :goto_7
    const/high16 v15, 0x30000

    and-int/2addr v15, v0

    move-wide/from16 v11, p5

    if-nez v15, :cond_e

    invoke-virtual {v4, v11, v12}, Lz0/q;->f(J)Z

    move-result v15

    if-eqz v15, :cond_d

    const/high16 v15, 0x20000

    goto :goto_8

    :cond_d
    const/high16 v15, 0x10000

    :goto_8
    or-int/2addr v9, v15

    :cond_e
    const/high16 v15, 0x180000

    and-int v16, v0, v15

    if-nez v16, :cond_10

    and-int/lit8 v16, v1, 0x40

    move-wide/from16 v6, p7

    if-nez v16, :cond_f

    invoke-virtual {v4, v6, v7}, Lz0/q;->f(J)Z

    move-result v19

    if-eqz v19, :cond_f

    const/high16 v19, 0x100000

    goto :goto_9

    :cond_f
    const/high16 v19, 0x80000

    :goto_9
    or-int v9, v9, v19

    goto :goto_a

    :cond_10
    move-wide/from16 v6, p7

    :goto_a
    const/high16 v19, 0xc00000

    and-int v19, v0, v19

    if-nez v19, :cond_13

    move/from16 v19, v15

    and-int/lit16 v15, v1, 0x80

    if-nez v15, :cond_11

    move v15, v5

    move-wide/from16 v5, p9

    invoke-virtual {v4, v5, v6}, Lz0/q;->f(J)Z

    move-result v7

    if-eqz v7, :cond_12

    const/high16 v7, 0x800000

    goto :goto_b

    :cond_11
    move v15, v5

    move-wide/from16 v5, p9

    :cond_12
    const/high16 v7, 0x400000

    :goto_b
    or-int/2addr v9, v7

    goto :goto_c

    :cond_13
    move/from16 v19, v15

    move v15, v5

    move-wide/from16 v5, p9

    :goto_c
    and-int/lit16 v7, v1, 0x100

    const/high16 v20, 0x6000000

    if-eqz v7, :cond_14

    or-int v9, v9, v20

    move/from16 v0, p11

    goto :goto_e

    :cond_14
    and-int v20, v0, v20

    move/from16 v0, p11

    if-nez v20, :cond_16

    invoke-virtual {v4, v0}, Lz0/q;->c(Z)Z

    move-result v20

    if-eqz v20, :cond_15

    const/high16 v20, 0x4000000

    goto :goto_d

    :cond_15
    const/high16 v20, 0x2000000

    :goto_d
    or-int v9, v9, v20

    :cond_16
    :goto_e
    and-int/lit16 v0, v1, 0x200

    const/high16 v20, 0x30000000

    if-eqz v0, :cond_18

    or-int v9, v9, v20

    :cond_17
    move/from16 v20, v0

    move/from16 v0, p12

    goto :goto_10

    :cond_18
    and-int v20, p15, v20

    if-nez v20, :cond_17

    move/from16 v20, v0

    move/from16 v0, p12

    invoke-virtual {v4, v0}, Lz0/q;->c(Z)Z

    move-result v21

    if-eqz v21, :cond_19

    const/high16 v21, 0x20000000

    goto :goto_f

    :cond_19
    const/high16 v21, 0x10000000

    :goto_f
    or-int v9, v9, v21

    :goto_10
    and-int/lit16 v0, v1, 0x400

    if-eqz v0, :cond_1a

    const/16 v17, 0x6

    move/from16 v21, v0

    move-object/from16 v0, p13

    goto :goto_11

    :cond_1a
    move/from16 v21, v0

    move-object/from16 v0, p13

    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_1b

    const/16 v17, 0x4

    goto :goto_11

    :cond_1b
    const/16 v17, 0x2

    :goto_11
    const v22, 0x12492493

    and-int v0, v9, v22

    const v3, 0x12492492

    if-ne v0, v3, :cond_1d

    and-int/lit8 v0, v17, 0x3

    const/4 v3, 0x2

    if-ne v0, v3, :cond_1d

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_1c

    goto :goto_12

    .line 2
    :cond_1c
    invoke-virtual {v4}, Lz0/q;->I()V

    move/from16 v12, p11

    move/from16 v0, p12

    move-object/from16 v3, p13

    move-object v1, v4

    move v10, v14

    move/from16 v4, p3

    move-wide v13, v5

    move-object v5, v8

    move-wide/from16 v8, p7

    goto/16 :goto_21

    .line 3
    :cond_1d
    :goto_12
    invoke-virtual {v4}, Lz0/q;->z0()V

    and-int/lit8 v0, p15, 0x1

    const v17, -0x1c00001

    const v23, -0x380001

    if-eqz v0, :cond_21

    invoke-virtual {v4}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_1e

    goto :goto_14

    .line 4
    :cond_1e
    invoke-virtual {v4}, Lz0/q;->I()V

    and-int/lit8 v0, v1, 0x40

    if-eqz v0, :cond_1f

    and-int v9, v9, v23

    :cond_1f
    and-int/lit16 v0, v1, 0x80

    if-eqz v0, :cond_20

    and-int v9, v9, v17

    :cond_20
    move/from16 v15, p11

    move/from16 v0, p12

    move v3, v9

    move v10, v14

    move/from16 v9, p3

    move-wide v13, v5

    move-object v5, v8

    move-wide/from16 v6, p7

    :goto_13
    move-object/from16 v8, p13

    goto/16 :goto_1a

    :cond_21
    :goto_14
    if-eqz v15, :cond_22

    .line 5
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    goto :goto_15

    :cond_22
    move-object v0, v8

    :goto_15
    if-eqz v10, :cond_23

    const/4 v8, 0x1

    goto :goto_16

    :cond_23
    move/from16 v8, p3

    :goto_16
    if-eqz v13, :cond_24

    const/4 v14, 0x1

    :cond_24
    and-int/lit8 v10, v1, 0x40

    if-eqz v10, :cond_25

    .line 6
    invoke-static {v4}, LRb/a;->e(Lz0/n;)J

    move-result-wide v24

    and-int v9, v9, v23

    goto :goto_17

    :cond_25
    move-wide/from16 v24, p7

    :goto_17
    and-int/lit16 v10, v1, 0x80

    if-eqz v10, :cond_26

    .line 7
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 8
    invoke-virtual {v4, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 9
    check-cast v5, Lbc/a;

    .line 10
    iget-wide v5, v5, Lbc/a;->b:J

    and-int v9, v9, v17

    :cond_26
    if-eqz v7, :cond_27

    const/4 v7, 0x0

    goto :goto_18

    :cond_27
    move/from16 v7, p11

    :goto_18
    if-eqz v20, :cond_28

    const/4 v10, 0x0

    goto :goto_19

    :cond_28
    move/from16 v10, p12

    :goto_19
    if-eqz v21, :cond_29

    const/4 v13, 0x0

    move v15, v7

    move v3, v9

    move v9, v8

    move-object v8, v13

    move-wide/from16 v28, v5

    move-object v5, v0

    move v0, v10

    move v10, v14

    move-wide/from16 v6, v24

    move-wide/from16 v13, v28

    goto :goto_1a

    :cond_29
    move-wide/from16 v28, v5

    move-object v5, v0

    move v0, v10

    move v10, v14

    move-wide/from16 v13, v28

    move v15, v7

    move v3, v9

    move-wide/from16 v6, v24

    move v9, v8

    goto :goto_13

    .line 11
    :goto_1a
    invoke-virtual {v4}, Lz0/q;->Z()V

    if-gt v10, v9, :cond_37

    .line 12
    sget-object v20, Lja/L0;->q:Lai/t;

    invoke-virtual/range {v20 .. v20}, Lai/t;->getValue()Ljava/lang/Object;

    move-result-object v20

    move/from16 p0, v0

    move-object/from16 v0, v20

    check-cast v0, LQj/x0;

    .line 13
    invoke-static {v0, v4}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    move-result-object v0

    if-eqz p0, :cond_2b

    .line 14
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Ljava/lang/String;

    .line 15
    invoke-virtual/range {v20 .. v20}, Ljava/lang/String;->length()I

    move-result v20

    if-nez v20, :cond_2a

    goto :goto_1b

    :cond_2a
    const/4 v12, 0x1

    goto :goto_1c

    :cond_2b
    :goto_1b
    const/4 v12, 0x0

    :goto_1c
    const v11, 0x1c6ba91f

    invoke-virtual {v4, v11}, Lz0/q;->P(I)V

    const/high16 v11, 0x380000

    and-int/2addr v11, v3

    xor-int v11, v11, v19

    move-object/from16 p3, v0

    const/high16 v0, 0x100000

    if-le v11, v0, :cond_2c

    .line 16
    invoke-virtual {v4, v6, v7}, Lz0/q;->f(J)Z

    move-result v11

    if-nez v11, :cond_2d

    :cond_2c
    and-int v11, v3, v19

    if-ne v11, v0, :cond_2e

    :cond_2d
    const/4 v0, 0x1

    goto :goto_1d

    :cond_2e
    const/4 v0, 0x0

    .line 17
    :goto_1d
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v11

    move/from16 p4, v0

    .line 18
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez p4, :cond_30

    if-ne v11, v0, :cond_2f

    goto :goto_1e

    :cond_2f
    move/from16 p4, v3

    move-object/from16 p7, v5

    move-wide/from16 v18, v6

    const/4 v7, 0x1

    goto :goto_1f

    .line 19
    :cond_30
    :goto_1e
    new-instance v11, Lb0/L0;

    .line 20
    new-instance v18, Lz1/A;

    .line 21
    sget-wide v19, LXb/g;->b:J

    .line 22
    sget-wide v23, LXb/g;->a:J

    const/16 v21, 0x7

    move-object/from16 p7, v18

    move-wide/from16 p9, v19

    move/from16 p8, v21

    move-wide/from16 p11, v23

    .line 23
    invoke-direct/range {p7 .. p12}, Lz1/A;-><init>(IJJ)V

    move-object/from16 v1, p7

    move/from16 p4, v3

    .line 24
    new-instance v3, LXb/e;

    invoke-direct {v3, v6, v7}, LXb/e;-><init>(J)V

    move-object/from16 p7, v5

    .line 25
    new-instance v5, LH0/h;

    move-wide/from16 v18, v6

    const v6, 0x17633b85

    const/4 v7, 0x1

    invoke-direct {v5, v6, v3, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 26
    invoke-direct {v11, v1, v5}, Lb0/L0;-><init>(Lz1/A;LH0/h;)V

    .line 27
    new-instance v1, Lkotlin/Pair;

    const-string v3, "favorite_star_id"

    invoke-direct {v1, v3, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    invoke-static {v1}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v11

    .line 29
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 30
    :goto_1f
    check-cast v11, Ljava/util/Map;

    const/4 v1, 0x0

    .line 31
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    if-eqz v12, :cond_31

    .line 33
    invoke-interface/range {p3 .. p3}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 34
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v15, :cond_31

    .line 35
    const-string v3, "\u00a0"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_31
    if-eqz v15, :cond_32

    .line 36
    const-string v3, "\u2014"

    const/4 v5, 0x2

    invoke-static {v5, v3}, LGj/w;->A(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    :cond_32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "toString(...)"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const v5, 0x1c6c9092

    .line 39
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    and-int/lit8 v5, p4, 0x70

    const/16 v6, 0x20

    if-ne v5, v6, :cond_33

    move v5, v7

    goto :goto_20

    :cond_33
    const/4 v5, 0x0

    :goto_20
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    .line 40
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_34

    if-ne v6, v0, :cond_35

    .line 41
    :cond_34
    new-instance v6, LXb/b;

    const/4 v0, 0x0

    invoke-direct {v6, v2, v1, v3, v0}, LXb/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 42
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 43
    :cond_35
    move-object v0, v6

    check-cast v0, Loi/l;

    const/4 v1, 0x0

    .line 44
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    move-object v1, v3

    .line 45
    new-instance v3, LXb/d;

    move-object/from16 v16, p3

    move/from16 v26, p4

    move-object/from16 v5, p7

    move-object/from16 p10, v0

    move-object/from16 v17, v1

    move-object v1, v4

    move v0, v7

    move-object/from16 v4, p2

    move-wide/from16 v6, p5

    invoke-direct/range {v3 .. v16}, LXb/d;-><init>(Lz1/X;LO0/i;JLK1/h;IILjava/util/Map;ZJZLz0/t0;)V

    const v4, -0x63d96b4

    invoke-static {v4, v0, v3, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    move/from16 v3, v26

    shr-int/lit8 v4, v3, 0x3

    and-int/lit8 v4, v4, 0x70

    const v6, 0x30180

    or-int/2addr v4, v6

    and-int/lit16 v3, v3, 0x1c00

    or-int/2addr v3, v4

    move-object/from16 p8, p2

    move-object/from16 p11, v0

    move-object/from16 p12, v1

    move/from16 p13, v3

    move/from16 p9, v9

    move-object/from16 p7, v17

    .line 46
    invoke-static/range {p7 .. p13}, Lcom/apple/android/music/library3/librarypin/p;->b(Ljava/lang/String;Lz1/X;ILoi/l;LH0/h;Lz0/n;I)V

    move/from16 v0, p0

    move-object v3, v8

    move v4, v9

    move v12, v15

    move-wide/from16 v8, v18

    .line 47
    :goto_21
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    move-result-object v1

    if-eqz v1, :cond_36

    move-object v6, v1

    move-object v1, v5

    move v5, v10

    move-wide v10, v13

    move v13, v0

    new-instance v0, LXb/c;

    move/from16 v15, p15

    move/from16 v16, p16

    move-object v14, v3

    move-object/from16 v27, v6

    move-object/from16 v3, p2

    move-wide/from16 v6, p5

    invoke-direct/range {v0 .. v16}, LXb/c;-><init>(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;II)V

    move-object/from16 v6, v27

    .line 48
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    :cond_36
    return-void

    .line 49
    :cond_37
    const-string v0, "minLines ("

    const-string v1, ") must not exceed maxLines ("

    const-string v2, ")"

    .line 50
    invoke-static {v0, v10, v1, v9, v2}, LB3/b;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 51
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
