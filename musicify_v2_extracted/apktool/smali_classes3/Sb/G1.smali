.class public final LSb/G1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V
    .locals 28
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            "F",
            "LV0/f0;",
            "Z",
            "Ljava/lang/String;",
            "LV0/y;",
            "Ljava/lang/String;",
            "Lm1/k;",
            "I",
            "Loi/l<",
            "-",
            "LY5/b$b$b;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "III)V"
        }
    .end annotation

    move/from16 v4, p3

    move/from16 v13, p13

    move/from16 v15, p15

    const v0, -0x51210240

    move-object/from16 v1, p12

    .line 1
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v0

    and-int/lit8 v1, v15, 0x1

    if-eqz v1, :cond_0

    or-int/lit8 v5, v13, 0x6

    move v6, v5

    move-object/from16 v5, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v5, v13, 0x6

    if-nez v5, :cond_2

    move-object/from16 v5, p0

    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v6, 0x4

    goto :goto_0

    :cond_1
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v13

    goto :goto_1

    :cond_2
    move-object/from16 v5, p0

    move v6, v13

    :goto_1
    and-int/lit8 v7, v13, 0x30

    if-nez v7, :cond_4

    move-object/from16 v7, p1

    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    const/16 v10, 0x20

    goto :goto_2

    :cond_3
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v6, v10

    goto :goto_3

    :cond_4
    move-object/from16 v7, p1

    :goto_3
    and-int/lit8 v10, v15, 0x4

    if-eqz v10, :cond_6

    or-int/lit16 v6, v6, 0x180

    :cond_5
    move-object/from16 v11, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v11, v13, 0x180

    if-nez v11, :cond_5

    move-object/from16 v11, p2

    invoke-virtual {v0, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_7

    const/16 v12, 0x100

    goto :goto_4

    :cond_7
    const/16 v12, 0x80

    :goto_4
    or-int/2addr v6, v12

    :goto_5
    and-int/lit16 v12, v13, 0xc00

    if-nez v12, :cond_9

    invoke-virtual {v0, v4}, Lz0/q;->d(F)Z

    move-result v12

    if-eqz v12, :cond_8

    const/16 v12, 0x800

    goto :goto_6

    :cond_8
    const/16 v12, 0x400

    :goto_6
    or-int/2addr v6, v12

    :cond_9
    and-int/lit8 v12, v15, 0x10

    if-eqz v12, :cond_b

    or-int/lit16 v6, v6, 0x6000

    :cond_a
    move-object/from16 v14, p4

    goto :goto_8

    :cond_b
    and-int/lit16 v14, v13, 0x6000

    if-nez v14, :cond_a

    move-object/from16 v14, p4

    invoke-virtual {v0, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_c

    const/16 v16, 0x4000

    goto :goto_7

    :cond_c
    const/16 v16, 0x2000

    :goto_7
    or-int v6, v6, v16

    :goto_8
    and-int/lit8 v16, v15, 0x20

    const/high16 v17, 0x30000

    if-eqz v16, :cond_d

    or-int v6, v6, v17

    move/from16 v2, p5

    goto :goto_a

    :cond_d
    and-int v17, v13, v17

    move/from16 v2, p5

    if-nez v17, :cond_f

    invoke-virtual {v0, v2}, Lz0/q;->c(Z)Z

    move-result v17

    if-eqz v17, :cond_e

    const/high16 v17, 0x20000

    goto :goto_9

    :cond_e
    const/high16 v17, 0x10000

    :goto_9
    or-int v6, v6, v17

    :cond_f
    :goto_a
    and-int/lit8 v17, v15, 0x40

    const/high16 v18, 0x180000

    if-eqz v17, :cond_10

    or-int v6, v6, v18

    move-object/from16 v3, p6

    goto :goto_c

    :cond_10
    and-int v18, v13, v18

    move-object/from16 v3, p6

    if-nez v18, :cond_12

    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_11

    const/high16 v19, 0x100000

    goto :goto_b

    :cond_11
    const/high16 v19, 0x80000

    :goto_b
    or-int v6, v6, v19

    :cond_12
    :goto_c
    and-int/lit16 v8, v15, 0x80

    const/high16 v20, 0xc00000

    if-eqz v8, :cond_13

    or-int v6, v6, v20

    move-object/from16 v9, p7

    goto :goto_e

    :cond_13
    and-int v20, v13, v20

    move-object/from16 v9, p7

    if-nez v20, :cond_15

    invoke-virtual {v0, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_14

    const/high16 v21, 0x800000

    goto :goto_d

    :cond_14
    const/high16 v21, 0x400000

    :goto_d
    or-int v6, v6, v21

    :cond_15
    :goto_e
    const/high16 v21, 0x6000000

    or-int v21, v6, v21

    move/from16 v22, v1

    and-int/lit16 v1, v15, 0x200

    if-eqz v1, :cond_17

    const/high16 v21, 0x36000000

    or-int v21, v6, v21

    :cond_16
    move-object/from16 v6, p9

    goto :goto_10

    :cond_17
    const/high16 v6, 0x30000000

    and-int/2addr v6, v13

    if-nez v6, :cond_16

    move-object/from16 v6, p9

    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_18

    const/high16 v23, 0x20000000

    goto :goto_f

    :cond_18
    const/high16 v23, 0x10000000

    :goto_f
    or-int v21, v21, v23

    :goto_10
    move/from16 v23, v1

    and-int/lit16 v1, v15, 0x400

    if-eqz v1, :cond_19

    or-int/lit8 v18, p14, 0x6

    move/from16 v24, v1

    move/from16 v1, p10

    goto :goto_12

    :cond_19
    and-int/lit8 v24, p14, 0x6

    if-nez v24, :cond_1b

    move/from16 v24, v1

    move/from16 v1, p10

    invoke-virtual {v0, v1}, Lz0/q;->e(I)Z

    move-result v25

    if-eqz v25, :cond_1a

    const/16 v18, 0x4

    goto :goto_11

    :cond_1a
    const/16 v18, 0x2

    :goto_11
    or-int v18, p14, v18

    goto :goto_12

    :cond_1b
    move/from16 v24, v1

    move/from16 v1, p10

    move/from16 v18, p14

    :goto_12
    and-int/lit16 v1, v15, 0x800

    if-eqz v1, :cond_1d

    or-int/lit8 v18, v18, 0x30

    :cond_1c
    move/from16 v25, v1

    move-object/from16 v1, p11

    goto :goto_14

    :cond_1d
    and-int/lit8 v25, p14, 0x30

    if-nez v25, :cond_1c

    move/from16 v25, v1

    move-object/from16 v1, p11

    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_1e

    const/16 v19, 0x20

    goto :goto_13

    :cond_1e
    const/16 v19, 0x10

    :goto_13
    or-int v18, v18, v19

    :goto_14
    const v19, 0x12492493

    and-int v1, v21, v19

    const v2, 0x12492492

    if-ne v1, v2, :cond_20

    and-int/lit8 v1, v18, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_20

    invoke-virtual {v0}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_1f

    goto :goto_16

    .line 2
    :cond_1f
    invoke-virtual {v0}, Lz0/q;->I()V

    move-object/from16 v12, p11

    move-object v7, v3

    move-object v1, v5

    move-object v10, v6

    move-object v8, v9

    move-object v3, v11

    move/from16 v6, p5

    move-object/from16 v9, p8

    move/from16 v11, p10

    :goto_15
    move-object v5, v14

    goto/16 :goto_1f

    :cond_20
    :goto_16
    if-eqz v22, :cond_21

    .line 3
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    goto :goto_17

    :cond_21
    move-object v1, v5

    :goto_17
    if-eqz v10, :cond_22

    const/4 v11, 0x0

    :cond_22
    if-eqz v12, :cond_23

    const/4 v14, 0x0

    :cond_23
    if-eqz v16, :cond_24

    const/4 v12, 0x1

    goto :goto_18

    :cond_24
    move/from16 v12, p5

    :goto_18
    if-eqz v17, :cond_25

    const/4 v3, 0x0

    :cond_25
    if-eqz v8, :cond_26

    const/4 v9, 0x0

    .line 4
    :cond_26
    sget-object v5, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    invoke-virtual {v5}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    move-result-object v5

    if-eqz v23, :cond_27

    .line 5
    sget-object v6, Lm1/k$a;->b:Lm1/k$a$e;

    :cond_27
    move-object v8, v6

    if-eqz v24, :cond_28

    const/4 v6, -0x1

    goto :goto_19

    :cond_28
    move/from16 v6, p10

    :goto_19
    if-eqz v25, :cond_29

    const/16 v16, 0x0

    goto :goto_1a

    :cond_29
    move-object/from16 v16, p11

    :goto_1a
    const v2, -0x6a95eaa5

    .line 6
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    const/4 v2, 0x0

    if-nez v9, :cond_2a

    .line 7
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 8
    invoke-virtual {v0, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v10

    .line 9
    check-cast v10, Lbc/a;

    move-object/from16 p12, v5

    move/from16 v17, v6

    .line 10
    iget-wide v5, v10, Lbc/a;->p:J

    .line 11
    invoke-static {v5, v6, v0, v2}, LRb/a;->a(JLz0/n;I)J

    move-result-wide v5

    goto :goto_1b

    :cond_2a
    move-object/from16 p12, v5

    move/from16 v17, v6

    iget-wide v5, v9, LV0/y;->a:J

    .line 12
    :goto_1b
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    const v10, -0x6a95daeb

    .line 13
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    if-eqz v12, :cond_2b

    const v10, 0x7f0701bf

    .line 14
    invoke-static {v0, v10}, LE1/M;->f(Lz0/n;I)F

    move-result v10

    .line 15
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 16
    invoke-virtual {v0, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 17
    check-cast v2, Lbc/a;

    move-object/from16 v18, v3

    .line 18
    iget-wide v2, v2, Lbc/a;->P:J

    .line 19
    invoke-static {v2, v3, v10}, LBd/c;->b(JF)LK/M;

    move-result-object v2

    move-object v10, v2

    const/4 v2, 0x0

    goto :goto_1c

    :cond_2b
    move-object/from16 v18, v3

    const/4 v10, 0x0

    .line 20
    :goto_1c
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    const/16 v3, 0xe

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    move-object/from16 p8, v0

    move/from16 p10, v3

    move-wide/from16 p4, v5

    move-wide/from16 p6, v19

    move/from16 p9, v21

    .line 21
    invoke-static/range {p4 .. p10}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    move-result-object v19

    .line 22
    invoke-static {v1, v4, v2}, LS/J0;->a(LO0/i;FZ)LO0/i;

    move-result-object v20

    if-nez v14, :cond_2c

    .line 23
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    move-object/from16 v21, v2

    :goto_1d
    move-object v2, v0

    goto :goto_1e

    :cond_2c
    move-object/from16 v21, v14

    goto :goto_1d

    .line 24
    :goto_1e
    new-instance v0, LSb/G1$a;

    move-object v5, v7

    move-object v3, v9

    move-object/from16 v9, v16

    move-object/from16 v6, v18

    move-object/from16 v7, p12

    move-object/from16 v16, v1

    move-object v1, v11

    move-object v11, v2

    move/from16 v2, v17

    invoke-direct/range {v0 .. v9}, LSb/G1$a;-><init>(Landroid/graphics/Bitmap;ILV0/y;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Loi/l;)V

    const v2, -0x706f404e

    const/4 v4, 0x1

    invoke-static {v2, v4, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    const/16 v2, 0x8

    const/4 v4, 0x0

    const/high16 v5, 0x30000

    move-object/from16 p9, v0

    move/from16 p12, v2

    move-object/from16 p7, v4

    move/from16 p11, v5

    move-object/from16 p8, v10

    move-object/from16 p10, v11

    move-object/from16 p6, v19

    move-object/from16 p4, v20

    move-object/from16 p5, v21

    .line 25
    invoke-static/range {p4 .. p12}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    move-object/from16 v0, p10

    move-object v10, v8

    move v6, v12

    move/from16 v11, v17

    move-object v8, v3

    move-object v12, v9

    move-object v3, v1

    move-object v9, v7

    move-object/from16 v1, v16

    move-object/from16 v7, v18

    goto/16 :goto_15

    .line 26
    :goto_1f
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_2d

    move-object v2, v0

    new-instance v0, LSb/F1;

    move/from16 v4, p3

    move/from16 v14, p14

    move-object/from16 v27, v2

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v15}, LSb/F1;-><init>(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;III)V

    move-object/from16 v2, v27

    .line 27
    iput-object v0, v2, Lz0/S0;->d:Loi/p;

    :cond_2d
    return-void
.end method
