.class public final LVb/D;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V
    .locals 47
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LV0/y;",
            "F",
            "La0/g;",
            "Lj7/a;",
            "ZI",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "ZZ",
            "Lz0/n;",
            "III)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    move/from16 v3, p9

    move-object/from16 v4, p11

    move/from16 v5, p16

    move/from16 v6, p17

    move/from16 v7, p18

    const v8, -0x105bf78b

    move-object/from16 v9, p15

    .line 1
    invoke-interface {v9, v8}, Lz0/n;->i(I)Lz0/q;

    move-result-object v13

    and-int/lit8 v8, v5, 0x6

    if-nez v8, :cond_1

    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x4

    goto :goto_0

    :cond_0
    const/4 v8, 0x2

    :goto_0
    or-int/2addr v8, v5

    goto :goto_1

    :cond_1
    move v8, v5

    :goto_1
    and-int/lit8 v11, v5, 0x30

    if-nez v11, :cond_3

    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2

    const/16 v11, 0x20

    goto :goto_2

    :cond_2
    const/16 v11, 0x10

    :goto_2
    or-int/2addr v8, v11

    :cond_3
    and-int/lit16 v11, v5, 0x180

    const/16 v16, 0x100

    if-nez v11, :cond_5

    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    move/from16 v11, v16

    goto :goto_3

    :cond_4
    const/16 v11, 0x80

    :goto_3
    or-int/2addr v8, v11

    :cond_5
    and-int/lit8 v11, v7, 0x8

    const/16 v17, 0x400

    const/16 v18, 0x800

    if-eqz v11, :cond_7

    or-int/lit16 v8, v8, 0xc00

    :cond_6
    move-object/from16 v10, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v10, v5, 0xc00

    if-nez v10, :cond_6

    move-object/from16 v10, p3

    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_8

    move/from16 v19, v18

    goto :goto_4

    :cond_8
    move/from16 v19, v17

    :goto_4
    or-int v8, v8, v19

    :goto_5
    and-int/lit16 v12, v5, 0x6000

    const/16 v20, 0x4000

    const/16 v21, 0x2000

    if-nez v12, :cond_a

    move-object/from16 v12, p4

    invoke-virtual {v13, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_9

    move/from16 v22, v20

    goto :goto_6

    :cond_9
    move/from16 v22, v21

    :goto_6
    or-int v8, v8, v22

    goto :goto_7

    :cond_a
    move-object/from16 v12, p4

    :goto_7
    const/high16 v22, 0x30000

    and-int v22, v5, v22

    move-object/from16 v10, p5

    if-nez v22, :cond_c

    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_b

    const/high16 v22, 0x20000

    goto :goto_8

    :cond_b
    const/high16 v22, 0x10000

    :goto_8
    or-int v8, v8, v22

    :cond_c
    const/high16 v22, 0x180000

    or-int v8, v8, v22

    const/high16 v22, 0xc00000

    and-int v22, v5, v22

    if-nez v22, :cond_f

    and-int/lit16 v14, v7, 0x80

    if-nez v14, :cond_d

    move-object/from16 v14, p7

    invoke-virtual {v13, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_e

    const/high16 v23, 0x800000

    goto :goto_9

    :cond_d
    move-object/from16 v14, p7

    :cond_e
    const/high16 v23, 0x400000

    :goto_9
    or-int v8, v8, v23

    goto :goto_a

    :cond_f
    move-object/from16 v14, p7

    :goto_a
    const/high16 v23, 0x6000000

    or-int v8, v8, v23

    const/high16 v23, 0x30000000

    and-int v23, v5, v23

    if-nez v23, :cond_11

    invoke-virtual {v13, v3}, Lz0/q;->c(Z)Z

    move-result v23

    if-eqz v23, :cond_10

    const/high16 v23, 0x20000000

    goto :goto_b

    :cond_10
    const/high16 v23, 0x10000000

    :goto_b
    or-int v8, v8, v23

    :cond_11
    move/from16 v10, p10

    invoke-virtual {v13, v10}, Lz0/q;->e(I)Z

    move-result v23

    if-eqz v23, :cond_12

    const/16 v23, 0x4

    goto :goto_c

    :cond_12
    const/16 v23, 0x2

    :goto_c
    or-int v23, v6, v23

    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_13

    const/16 v19, 0x20

    goto :goto_d

    :cond_13
    const/16 v19, 0x10

    :goto_d
    or-int v15, v23, v19

    and-int/lit16 v9, v7, 0x1000

    if-eqz v9, :cond_14

    or-int/lit16 v15, v15, 0x180

    move-object/from16 v0, p12

    goto :goto_f

    :cond_14
    move-object/from16 v0, p12

    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_15

    goto :goto_e

    :cond_15
    const/16 v16, 0x80

    :goto_e
    or-int v15, v15, v16

    :goto_f
    and-int/lit16 v0, v7, 0x2000

    if-eqz v0, :cond_17

    or-int/lit16 v15, v15, 0xc00

    move/from16 v16, v0

    :cond_16
    move/from16 v0, p13

    goto :goto_10

    :cond_17
    move/from16 v16, v0

    and-int/lit16 v0, v6, 0xc00

    if-nez v0, :cond_16

    move/from16 v0, p13

    invoke-virtual {v13, v0}, Lz0/q;->c(Z)Z

    move-result v23

    if-eqz v23, :cond_18

    move/from16 v17, v18

    :cond_18
    or-int v15, v15, v17

    :goto_10
    and-int/lit16 v0, v7, 0x4000

    if-eqz v0, :cond_19

    or-int/lit16 v15, v15, 0x6000

    move/from16 v17, v0

    move/from16 v0, p14

    goto :goto_12

    :cond_19
    move/from16 v17, v0

    move/from16 v0, p14

    invoke-virtual {v13, v0}, Lz0/q;->c(Z)Z

    move-result v18

    if-eqz v18, :cond_1a

    goto :goto_11

    :cond_1a
    move/from16 v20, v21

    :goto_11
    or-int v15, v15, v20

    :goto_12
    const v18, 0x12492493

    and-int v0, v8, v18

    const v2, 0x12492492

    if-ne v0, v2, :cond_1c

    and-int/lit16 v0, v15, 0x2493

    const/16 v2, 0x2492

    if-ne v0, v2, :cond_1c

    invoke-virtual {v13}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_1b

    goto :goto_13

    .line 2
    :cond_1b
    invoke-virtual {v13}, Lz0/q;->I()V

    move/from16 v7, p6

    move-object/from16 v9, p8

    move/from16 v15, p14

    move-object v6, v4

    move-object/from16 v30, v13

    move-object v8, v14

    move-object/from16 v4, p3

    move-object/from16 v13, p12

    move/from16 v14, p13

    goto/16 :goto_2b

    .line 3
    :cond_1c
    :goto_13
    invoke-virtual {v13}, Lz0/q;->z0()V

    and-int/lit8 v0, v5, 0x1

    const p15, -0x1c00001

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    if-eqz v0, :cond_1f

    invoke-virtual {v13}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_1d

    goto :goto_14

    .line 4
    :cond_1d
    invoke-virtual {v13}, Lz0/q;->I()V

    and-int/lit16 v0, v7, 0x80

    if-eqz v0, :cond_1e

    and-int v8, v8, p15

    :cond_1e
    move-object/from16 v0, p3

    move-object/from16 v34, p8

    move-object/from16 v25, p12

    move/from16 v35, p13

    move/from16 v36, p14

    move/from16 v37, v8

    move-object/from16 v16, v14

    move/from16 v8, p6

    goto :goto_19

    :cond_1f
    :goto_14
    if-eqz v11, :cond_20

    const/4 v11, 0x0

    goto :goto_15

    :cond_20
    move-object/from16 v11, p3

    :goto_15
    and-int/lit16 v0, v7, 0x80

    if-eqz v0, :cond_21

    const/4 v0, 0x4

    int-to-float v0, v0

    .line 5
    invoke-static {v0}, La0/h;->a(F)La0/g;

    move-result-object v0

    and-int v8, v8, p15

    move-object v14, v0

    .line 6
    :cond_21
    sget-object v0, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    if-eqz v9, :cond_22

    const/4 v9, 0x0

    goto :goto_16

    :cond_22
    move-object/from16 v9, p12

    :goto_16
    if-eqz v16, :cond_23

    move/from16 v16, v5

    goto :goto_17

    :cond_23
    move/from16 v16, p13

    :goto_17
    if-eqz v17, :cond_24

    move-object/from16 v34, v0

    move/from16 v36, v5

    :goto_18
    move/from16 v37, v8

    move-object/from16 v25, v9

    move-object v0, v11

    move/from16 v35, v16

    move v8, v2

    move-object/from16 v16, v14

    goto :goto_19

    :cond_24
    move/from16 v36, p14

    move-object/from16 v34, v0

    goto :goto_18

    .line 7
    :goto_19
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 8
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v9

    .line 9
    sget-object v11, LS/e;->c:LS/e$l;

    .line 10
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 11
    invoke-static {v11, v14, v13, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v2

    .line 12
    iget-wide v5, v13, Lz0/q;->T:J

    .line 13
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 14
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v6

    .line 15
    invoke-static {v9, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v9

    .line 16
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 18
    invoke-virtual {v13}, Lz0/q;->G()V

    move-object/from16 p3, v0

    .line 19
    iget-boolean v0, v13, Lz0/q;->S:Z

    if-eqz v0, :cond_25

    .line 20
    invoke-virtual {v13, v10}, Lz0/q;->H(Loi/a;)V

    goto :goto_1a

    .line 21
    :cond_25
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 22
    :goto_1a
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 23
    invoke-static {v2, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 24
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 25
    invoke-static {v6, v2, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 26
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 27
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 28
    invoke-static {v13, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 29
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 30
    invoke-static {v13, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    move-object/from16 p6, v10

    .line 31
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 32
    invoke-static {v9, v10, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v9, 0x376c58e0

    .line 33
    invoke-virtual {v13, v9}, Lz0/q;->P(I)V

    .line 34
    sget-object v26, LO0/i$a;->a:LO0/i$a;

    if-eqz v3, :cond_26

    .line 35
    sget v9, LVb/E;->a:F

    sget v17, LVb/E;->b:F

    add-float v27, v9, v17

    move-object v9, v11

    .line 36
    invoke-static {v13}, LRb/a;->c(Lz0/n;)J

    move-result-wide v11

    .line 37
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 38
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 39
    check-cast v1, Lbc/l;

    .line 40
    iget v1, v1, Lbc/l;->b:F

    const/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0xa

    move/from16 v29, v1

    .line 41
    invoke-static/range {v26 .. v31}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v1

    move-object/from16 v39, v26

    const v3, 0x7f0701f0

    .line 42
    invoke-static {v13, v3}, LE1/M;->f(Lz0/n;I)F

    move-result v3

    invoke-static {v1, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v1

    move v3, v15

    const/4 v15, 0x2

    move-object/from16 v17, v10

    const/4 v10, 0x0

    move-object/from16 v18, v14

    const/4 v14, 0x0

    move-object/from16 v4, p6

    move/from16 v40, v3

    move-object v3, v9

    move-object/from16 v7, v17

    move-object v9, v1

    move-object/from16 v1, v18

    .line 43
    invoke-static/range {v9 .. v15}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    :goto_1b
    const/4 v9, 0x0

    goto :goto_1c

    :cond_26
    move-object/from16 v4, p6

    move-object v7, v10

    move-object v3, v11

    move-object v1, v14

    move/from16 v40, v15

    move-object/from16 v39, v26

    goto :goto_1b

    .line 44
    :goto_1c
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    const/16 v9, 0x8

    int-to-float v9, v9

    move-object/from16 v10, v39

    .line 45
    invoke-static {v10, v9}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v11

    invoke-static {v11, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 46
    sget-object v11, LO0/c$a;->k:LO0/e$b;

    .line 47
    sget-object v12, LS/e;->a:LS/e$k;

    const/16 v14, 0x30

    .line 48
    invoke-static {v12, v11, v13, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v11

    .line 49
    iget-wide v14, v13, Lz0/q;->T:J

    .line 50
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    .line 51
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v15

    move/from16 p7, v8

    .line 52
    invoke-static {v10, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v8

    .line 53
    invoke-virtual {v13}, Lz0/q;->G()V

    move/from16 v17, v9

    .line 54
    iget-boolean v9, v13, Lz0/q;->S:Z

    if-eqz v9, :cond_27

    .line 55
    invoke-virtual {v13, v4}, Lz0/q;->H(Loi/a;)V

    goto :goto_1d

    .line 56
    :cond_27
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 57
    :goto_1d
    invoke-static {v11, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 58
    invoke-static {v15, v2, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 59
    invoke-static {v14, v13, v6, v13, v5}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 60
    invoke-static {v8, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 61
    sget v8, LVb/E;->a:F

    invoke-static {v10, v8}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v9

    .line 62
    invoke-virtual/range {v34 .. v34}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v15

    shr-int/lit8 v8, v37, 0x9

    and-int/lit8 v11, v8, 0x70

    const v14, 0x30006

    or-int/2addr v11, v14

    and-int/lit16 v14, v8, 0x1c00

    or-int/2addr v11, v14

    const v14, 0xe000

    and-int/2addr v14, v8

    or-int/2addr v11, v14

    shl-int/lit8 v14, v37, 0x6

    const/high16 v18, 0x1c00000

    and-int v14, v14, v18

    or-int v22, v11, v14

    and-int/lit8 v23, v40, 0xe

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/4 v11, 0x0

    const/4 v14, 0x1

    move/from16 v19, v17

    const/16 v17, 0x0

    const/16 v24, 0xb04

    move/from16 p8, v8

    move-object v8, v10

    move-object/from16 v42, v12

    move-object/from16 v21, v13

    move-object/from16 v13, v16

    move/from16 v41, v19

    move-object/from16 v10, p4

    move-object/from16 v16, p5

    move/from16 v12, p7

    move/from16 v19, p10

    .line 63
    invoke-static/range {v9 .. v24}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move/from16 v39, v12

    move-object/from16 v43, v13

    move-object/from16 v13, v21

    .line 64
    sget v9, LVb/E;->b:F

    invoke-static {v8, v9}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v9

    invoke-static {v9, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    const/high16 v9, 0x3f800000    # 1.0f

    float-to-double v10, v9

    const-wide/16 v14, 0x0

    cmpl-double v10, v10, v14

    if-lez v10, :cond_28

    goto :goto_1e

    .line 65
    :cond_28
    const-string v10, "invalid weight; must be greater than zero"

    .line 66
    invoke-static {v10}, LT/a;->a(Ljava/lang/String;)V

    .line 67
    :goto_1e
    new-instance v10, LS/x0;

    const/4 v11, 0x1

    invoke-direct {v10, v9, v11}, LS/x0;-><init>(FZ)V

    const/4 v9, 0x0

    .line 68
    invoke-static {v3, v1, v13, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v1

    .line 69
    iget-wide v14, v13, Lz0/q;->T:J

    .line 70
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 71
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v9

    .line 72
    invoke-static {v10, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v10

    .line 73
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 74
    iget-boolean v12, v13, Lz0/q;->S:Z

    if-eqz v12, :cond_29

    .line 75
    invoke-virtual {v13, v4}, Lz0/q;->H(Loi/a;)V

    goto :goto_1f

    .line 76
    :cond_29
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 77
    :goto_1f
    invoke-static {v1, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 78
    invoke-static {v9, v2, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 79
    invoke-static {v3, v13, v6, v13, v5}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 80
    invoke-static {v10, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v1, 0x6a29514c

    .line 81
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    const-wide/16 v9, 0x0

    if-nez v25, :cond_2b

    if-eqz v35, :cond_2a

    goto :goto_20

    :cond_2a
    move-wide v1, v9

    move v0, v11

    move-object/from16 v42, v25

    const/4 v9, 0x0

    goto/16 :goto_26

    .line 82
    :cond_2b
    :goto_20
    sget-object v1, LO0/c$a;->j:LO0/e$b;

    move-object/from16 v12, v42

    const/4 v3, 0x0

    .line 83
    invoke-static {v12, v1, v13, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v1

    .line 84
    iget-wide v14, v13, Lz0/q;->T:J

    .line 85
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 86
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v12

    .line 87
    invoke-static {v8, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v14

    .line 88
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 89
    iget-boolean v15, v13, Lz0/q;->S:Z

    if-eqz v15, :cond_2c

    .line 90
    invoke-virtual {v13, v4}, Lz0/q;->H(Loi/a;)V

    goto :goto_21

    .line 91
    :cond_2c
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 92
    :goto_21
    invoke-static {v1, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 93
    invoke-static {v12, v2, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 94
    invoke-static {v3, v13, v6, v13, v5}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 95
    invoke-static {v14, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v0, 0x20593a65    # 1.8399936E-19f

    .line 96
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    if-eqz v35, :cond_2d

    const v0, 0x7f14079e

    .line 97
    invoke-static {v13, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v30, v13

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    move-wide v1, v9

    const/4 v9, 0x0

    move v3, v11

    const/4 v11, 0x0

    const/16 v17, 0x0

    move-object v10, v0

    move v0, v3

    move-object/from16 v16, v30

    invoke-static/range {v9 .. v17}, LSb/p3;->a(LO0/i;Ljava/lang/String;La0/g;JJLz0/n;I)V

    move-object/from16 v13, v16

    .line 98
    sget v3, LVb/E;->c:F

    invoke-static {v8, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v3

    invoke-static {v3, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    :goto_22
    const/4 v9, 0x0

    goto :goto_23

    :cond_2d
    move-wide v1, v9

    move v0, v11

    goto :goto_22

    .line 99
    :goto_23
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    const v3, 0x20595c47

    .line 100
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    if-eqz v25, :cond_2e

    .line 101
    invoke-static {v1, v2, v13, v0}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v11

    .line 102
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 103
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 104
    check-cast v3, Lbc/g;

    .line 105
    iget-object v3, v3, Lbc/g;->C:Lg8/a;

    .line 106
    invoke-virtual {v3, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v29

    shr-int/lit8 v3, v40, 0x6

    and-int/lit8 v31, v3, 0xe

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/4 v10, 0x0

    move-object/from16 v30, v13

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x2

    move-object/from16 v9, v25

    const/16 v25, 0x0

    const/16 v26, 0x1

    const/16 v32, 0x6180

    const v33, 0x1affa

    .line 107
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v42, v9

    move-object/from16 v13, v30

    :goto_24
    const/4 v9, 0x0

    goto :goto_25

    :cond_2e
    move-object/from16 v42, v25

    goto :goto_24

    .line 108
    :goto_25
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 109
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 110
    :goto_26
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    const v3, 0x6a29b8ff

    .line 111
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    if-eqz p1, :cond_2f

    .line 112
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 113
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 114
    check-cast v3, Lbc/g;

    .line 115
    iget-object v3, v3, Lbc/g;->q:Lg8/a;

    .line 116
    invoke-virtual {v3, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v4

    move-object/from16 v26, v8

    .line 117
    invoke-static {v13}, LRb/a;->f(Lz0/n;)J

    move-result-wide v7

    .line 118
    invoke-static {v13}, LRb/a;->d(Lz0/n;)J

    move-result-wide v11

    move/from16 v38, v9

    .line 119
    invoke-static {v13}, LRb/a;->e(Lz0/n;)J

    move-result-wide v9

    and-int/lit8 v3, v37, 0x70

    or-int/lit16 v3, v3, 0xc00

    shl-int/lit8 v5, v40, 0xf

    const/high16 v6, 0x70000000

    and-int/2addr v5, v6

    or-int v17, v3, v5

    move-object/from16 v30, v13

    const/4 v13, 0x0

    const/4 v15, 0x0

    move-wide v5, v1

    const/4 v2, 0x0

    move-wide/from16 v18, v5

    const/4 v5, 0x2

    const/4 v6, 0x0

    move-wide/from16 v19, v18

    const/16 v18, 0x511

    move-object/from16 v3, p1

    move/from16 v27, p8

    move-object/from16 v16, v30

    move/from16 v14, v36

    move/from16 v1, v38

    move-object/from16 v36, v26

    .line 120
    invoke-static/range {v2 .. v18}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    move/from16 v38, v14

    move-object/from16 v13, v16

    goto :goto_27

    :cond_2f
    move/from16 v27, p8

    move v1, v9

    move/from16 v38, v36

    move-object/from16 v36, v8

    .line 121
    :goto_27
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    const v2, 0x6a29f7e5

    .line 122
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    if-eqz p2, :cond_30

    const-wide/16 v2, 0x0

    .line 123
    invoke-static {v2, v3, v13, v0}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v4

    .line 124
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 125
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v6

    .line 126
    check-cast v6, Lbc/g;

    .line 127
    iget-object v6, v6, Lbc/g;->t:Lg8/a;

    .line 128
    invoke-virtual {v6, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    shr-int/lit8 v6, v37, 0x6

    and-int/lit8 v24, v6, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-wide/from16 v18, v2

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    move-object/from16 v30, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x2

    move-wide/from16 v44, v18

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v25, 0x6180

    const v26, 0x1affa

    move-object/from16 v2, p2

    move-object/from16 v23, v30

    .line 129
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v13, v23

    .line 130
    :cond_30
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    const v2, 0x6a2a2806

    .line 131
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    if-eqz p3, :cond_31

    const-wide/16 v2, 0x0

    .line 132
    invoke-static {v2, v3, v13, v0}, LRb/a;->h(JLz0/n;I)J

    move-result-wide v11

    .line 133
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 134
    invoke-virtual {v13, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 135
    check-cast v4, Lbc/g;

    .line 136
    iget-object v4, v4, Lbc/g;->w:Lg8/a;

    .line 137
    invoke-virtual {v4, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v29

    and-int/lit8 v31, v27, 0xe

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/4 v10, 0x0

    move-object/from16 v30, v13

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x2

    const/16 v25, 0x0

    const/16 v26, 0x1

    const/16 v32, 0x6180

    const v33, 0x1affa

    move-object/from16 v9, p3

    .line 138
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object v4, v9

    move-object/from16 v13, v30

    goto :goto_28

    :cond_31
    move-object/from16 v4, p3

    const-wide/16 v2, 0x0

    .line 139
    :goto_28
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    .line 140
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    const v5, 0x7f140251

    .line 141
    invoke-static {v13, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v5

    const v6, 0x41f847a6

    invoke-virtual {v13, v6}, Lz0/q;->P(I)V

    move-object/from16 v6, p11

    if-eqz v6, :cond_38

    const v7, 0x41f857be

    .line 142
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 143
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    .line 144
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v7, v8, :cond_32

    .line 145
    invoke-static {v13}, LJ3/j;->c(Lz0/q;)LQ/l;

    move-result-object v7

    .line 146
    :cond_32
    move-object/from16 v27, v7

    check-cast v27, LQ/k;

    .line 147
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    const v7, 0x41f86609

    .line 148
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    and-int/lit8 v7, v40, 0x70

    const/16 v9, 0x20

    if-ne v7, v9, :cond_33

    move v7, v0

    goto :goto_29

    :cond_33
    move v7, v1

    .line 149
    :goto_29
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v7, :cond_34

    if-ne v9, v8, :cond_35

    .line 150
    :cond_34
    new-instance v9, LVb/A;

    const/4 v7, 0x0

    invoke-direct {v9, v7, v6}, LVb/A;-><init>(ILoi/a;)V

    .line 151
    invoke-virtual {v13, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 152
    :cond_35
    move-object/from16 v31, v9

    check-cast v31, Loi/a;

    .line 153
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v28, 0x0

    const/16 v32, 0x1c

    move-object/from16 v26, v36

    .line 154
    invoke-static/range {v26 .. v32}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    move-result-object v7

    const v9, 0x41f87505

    .line 155
    invoke-virtual {v13, v9}, Lz0/q;->P(I)V

    invoke-virtual {v13, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    .line 156
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_36

    if-ne v10, v8, :cond_37

    .line 157
    :cond_36
    new-instance v10, LVb/B;

    const/4 v8, 0x0

    invoke-direct {v10, v5, v8}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 158
    invoke-virtual {v13, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 159
    :cond_37
    check-cast v10, Loi/l;

    .line 160
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    .line 161
    invoke-static {v7, v1, v10}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v5

    move-object v11, v5

    goto :goto_2a

    :cond_38
    move-object/from16 v26, v36

    move-object/from16 v11, v26

    .line 162
    :goto_2a
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    const v1, 0x7f0804c2

    const/16 v5, 0x36

    .line 163
    invoke-static {v1, v13, v5}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    move-result-object v9

    .line 164
    invoke-static {v2, v3, v13, v0}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v1

    const/16 v16, 0x0

    const/4 v10, 0x0

    const/16 v15, 0x30

    move-object v14, v13

    move-object/from16 v8, v26

    move-wide v12, v1

    .line 165
    invoke-static/range {v9 .. v16}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    move-object v13, v14

    .line 166
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 167
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 168
    check-cast v1, Lbc/l;

    .line 169
    iget v1, v1, Lbc/l;->b:F

    .line 170
    invoke-static {v8, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v1

    invoke-static {v1, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 171
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 172
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    move/from16 v0, v41

    .line 173
    invoke-static {v8, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v0

    invoke-static {v0, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    move-object/from16 v30, v13

    move-object/from16 v9, v34

    move/from16 v14, v35

    move/from16 v15, v38

    move/from16 v7, v39

    move-object/from16 v13, v42

    move-object/from16 v8, v43

    .line 174
    :goto_2b
    invoke-virtual/range {v30 .. v30}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_39

    move-object v1, v0

    new-instance v0, LVb/C;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v10, p9

    move/from16 v11, p10

    move/from16 v16, p16

    move/from16 v17, p17

    move/from16 v18, p18

    move-object/from16 v46, v1

    move-object v12, v6

    move-object/from16 v1, p0

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v18}, LVb/C;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZIII)V

    move-object/from16 v1, v46

    .line 175
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_39
    return-void
.end method
