.class public final LVb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V
    .locals 38

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move/from16 v0, p14

    move/from16 v2, p15

    const v4, -0x507236be

    move-object/from16 v5, p13

    .line 1
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v5, v0, 0x6

    if-nez v5, :cond_1

    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v0

    goto :goto_1

    :cond_1
    move v5, v0

    :goto_1
    and-int/lit8 v8, v2, 0x2

    if-eqz v8, :cond_3

    or-int/lit8 v5, v5, 0x30

    :cond_2
    move-object/from16 v9, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v9, v0, 0x30

    if-nez v9, :cond_2

    move-object/from16 v9, p1

    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    const/16 v10, 0x20

    goto :goto_2

    :cond_4
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v5, v10

    :goto_3
    and-int/lit16 v10, v0, 0x180

    if-nez v10, :cond_6

    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    const/16 v10, 0x100

    goto :goto_4

    :cond_5
    const/16 v10, 0x80

    :goto_4
    or-int/2addr v5, v10

    :cond_6
    and-int/lit16 v10, v0, 0xc00

    if-nez v10, :cond_8

    move-object/from16 v10, p3

    invoke-virtual {v4, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_7

    const/16 v11, 0x800

    goto :goto_5

    :cond_7
    const/16 v11, 0x400

    :goto_5
    or-int/2addr v5, v11

    goto :goto_6

    :cond_8
    move-object/from16 v10, p3

    :goto_6
    and-int/lit16 v11, v0, 0x6000

    move-object/from16 v12, p4

    if-nez v11, :cond_a

    invoke-virtual {v4, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    const/16 v11, 0x4000

    goto :goto_7

    :cond_9
    const/16 v11, 0x2000

    :goto_7
    or-int/2addr v5, v11

    :cond_a
    and-int/lit8 v11, v2, 0x20

    const/high16 v13, 0x30000

    if-eqz v11, :cond_c

    or-int/2addr v5, v13

    :cond_b
    move/from16 v13, p5

    goto :goto_9

    :cond_c
    and-int/2addr v13, v0

    if-nez v13, :cond_b

    move/from16 v13, p5

    invoke-virtual {v4, v13}, Lz0/q;->c(Z)Z

    move-result v14

    if-eqz v14, :cond_d

    const/high16 v14, 0x20000

    goto :goto_8

    :cond_d
    const/high16 v14, 0x10000

    :goto_8
    or-int/2addr v5, v14

    :goto_9
    const/high16 v14, 0x180000

    or-int/2addr v5, v14

    const/high16 v14, 0xc00000

    and-int/2addr v14, v0

    move/from16 v15, p7

    if-nez v14, :cond_f

    invoke-virtual {v4, v15}, Lz0/q;->e(I)Z

    move-result v14

    if-eqz v14, :cond_e

    const/high16 v14, 0x800000

    goto :goto_a

    :cond_e
    const/high16 v14, 0x400000

    :goto_a
    or-int/2addr v5, v14

    :cond_f
    and-int/lit16 v14, v2, 0x100

    const/high16 v16, 0x6000000

    if-eqz v14, :cond_10

    or-int v5, v5, v16

    move/from16 v6, p8

    goto :goto_c

    :cond_10
    and-int v16, v0, v16

    move/from16 v6, p8

    if-nez v16, :cond_12

    invoke-virtual {v4, v6}, Lz0/q;->c(Z)Z

    move-result v16

    if-eqz v16, :cond_11

    const/high16 v16, 0x4000000

    goto :goto_b

    :cond_11
    const/high16 v16, 0x2000000

    :goto_b
    or-int v5, v5, v16

    :cond_12
    :goto_c
    const/high16 v16, 0x30000000

    and-int v16, v0, v16

    if-nez v16, :cond_13

    const/high16 v16, 0x10000000

    or-int v5, v5, v16

    :cond_13
    and-int/lit16 v7, v2, 0x400

    if-nez v7, :cond_14

    move-object/from16 v7, p10

    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_15

    const/4 v0, 0x4

    goto :goto_d

    :cond_14
    move-object/from16 v7, p10

    :cond_15
    const/4 v0, 0x2

    :goto_d
    or-int/lit16 v0, v0, 0x90

    const v17, 0x12492493

    and-int v3, v5, v17

    move/from16 p13, v5

    const v5, 0x12492492

    if-ne v3, v5, :cond_17

    and-int/lit16 v0, v0, 0x93

    const/16 v3, 0x92

    if-ne v0, v3, :cond_17

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_16

    goto :goto_e

    .line 2
    :cond_16
    invoke-virtual {v4}, Lz0/q;->I()V

    move-object/from16 v10, p9

    move-object/from16 v12, p11

    move-object v5, v4

    move-object v11, v7

    move-object v2, v9

    move-object/from16 v7, p6

    move v9, v6

    move v6, v13

    move/from16 v13, p12

    goto/16 :goto_19

    .line 3
    :cond_17
    :goto_e
    invoke-virtual {v4}, Lz0/q;->z0()V

    and-int/lit8 v0, p14, 0x1

    const v3, -0x70000001

    const/4 v5, 0x0

    if-eqz v0, :cond_19

    invoke-virtual {v4}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_18

    goto :goto_10

    .line 4
    :cond_18
    invoke-virtual {v4}, Lz0/q;->I()V

    and-int v0, p13, v3

    move-object/from16 v30, p6

    move-object/from16 v31, p11

    move/from16 v32, p12

    move/from16 v33, v0

    move-object v0, v9

    move-object/from16 v9, p9

    :goto_f
    move v3, v6

    move v10, v13

    goto :goto_14

    :cond_19
    :goto_10
    if-eqz v8, :cond_1a

    const/4 v0, 0x0

    goto :goto_11

    :cond_1a
    move-object v0, v9

    :goto_11
    if-eqz v11, :cond_1b

    const/4 v13, 0x1

    .line 5
    :cond_1b
    sget-object v8, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    if-eqz v14, :cond_1c

    move v6, v5

    .line 6
    :cond_1c
    sget-object v9, La0/h;->a:La0/g;

    and-int v3, p13, v3

    and-int/lit16 v11, v2, 0x400

    if-eqz v11, :cond_1d

    .line 7
    invoke-static {v4}, LVb/J;->a(Lz0/n;)LVb/I;

    move-result-object v7

    :cond_1d
    if-nez v0, :cond_1e

    const v11, 0x39a037ea

    .line 8
    invoke-virtual {v4, v11}, Lz0/q;->P(I)V

    .line 9
    sget-object v11, LRb/n;->e:Lz0/E1;

    .line 10
    invoke-virtual {v4, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v11

    .line 11
    check-cast v11, Lbc/g;

    .line 12
    iget-object v11, v11, Lbc/g;->t:Lg8/a;

    .line 13
    invoke-virtual {v11, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v11

    .line 14
    invoke-virtual {v4, v5}, Lz0/q;->Y(Z)V

    goto :goto_12

    :cond_1e
    const v11, 0x39a15b06

    .line 15
    invoke-virtual {v4, v11}, Lz0/q;->P(I)V

    .line 16
    sget-object v11, LRb/n;->e:Lz0/E1;

    .line 17
    invoke-virtual {v4, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v11

    .line 18
    check-cast v11, Lbc/g;

    .line 19
    iget-object v11, v11, Lbc/g;->u:Lg8/a;

    .line 20
    invoke-virtual {v11, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v11

    .line 21
    invoke-virtual {v4, v5}, Lz0/q;->Y(Z)V

    :goto_12
    if-nez v0, :cond_1f

    const/16 v16, 0x2

    goto :goto_13

    :cond_1f
    const/16 v16, 0x1

    :goto_13
    move/from16 v33, v3

    move-object/from16 v30, v8

    move-object/from16 v31, v11

    move/from16 v32, v16

    goto :goto_f

    .line 22
    :goto_14
    invoke-virtual {v4}, Lz0/q;->Z()V

    .line 23
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    .line 24
    sget-object v8, LS/e;->c:LS/e$l;

    const/16 v11, 0x30

    .line 25
    invoke-static {v8, v6, v4, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v6

    .line 26
    iget-wide v13, v4, Lz0/q;->T:J

    .line 27
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    .line 28
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    move-result-object v13

    .line 29
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v14

    .line 30
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 32
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 33
    iget-boolean v11, v4, Lz0/q;->S:Z

    if-eqz v11, :cond_20

    .line 34
    invoke-virtual {v4, v5}, Lz0/q;->H(Loi/a;)V

    goto :goto_15

    .line 35
    :cond_20
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 36
    :goto_15
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 37
    invoke-static {v6, v5, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 38
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 39
    invoke-static {v13, v5, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 40
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 41
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 42
    invoke-static {v4, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 43
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 44
    invoke-static {v4, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 45
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 46
    invoke-static {v14, v5, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 47
    invoke-virtual/range {v30 .. v30}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v11

    shr-int/lit8 v5, v33, 0x6

    and-int/lit8 v5, v5, 0x70

    or-int/lit16 v5, v5, 0xc00

    const/high16 v6, 0x70000

    and-int v6, v33, v6

    or-int/2addr v5, v6

    shl-int/lit8 v6, v33, 0x9

    const/high16 v8, 0x1c00000

    and-int/2addr v6, v8

    or-int v18, v5, v6

    shr-int/lit8 v5, v33, 0x15

    and-int/lit8 v19, v5, 0xe

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/4 v5, 0x0

    move-object v6, v7

    const/4 v7, 0x0

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v13, 0x0

    const/16 v20, 0xb05

    move-object/from16 v17, v4

    move-object v2, v6

    const/4 v4, 0x1

    const/16 v21, 0x30

    move-object/from16 v6, p3

    .line 48
    invoke-static/range {v5 .. v20}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move-object/from16 v34, v9

    move/from16 v35, v10

    move-object/from16 v5, v17

    const v6, 0x75ff76fa

    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 49
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    if-eqz v0, :cond_21

    .line 50
    sget v9, LVb/c;->a:F

    .line 51
    sget v11, LVb/c;->b:F

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x5

    .line 52
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v6

    move-object v9, v7

    .line 53
    iget-wide v7, v2, LVb/I;->b:J

    .line 54
    sget-object v10, LRb/n;->e:Lz0/E1;

    .line 55
    invoke-virtual {v5, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v10

    .line 56
    check-cast v10, Lbc/g;

    .line 57
    iget-object v10, v10, Lbc/g;->C:Lg8/a;

    .line 58
    invoke-virtual {v10, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v25

    shr-int/lit8 v10, v33, 0x3

    and-int/lit8 v10, v10, 0xe

    or-int/lit8 v27, v10, 0x30

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object v11, v9

    const-wide/16 v9, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    move-object v13, v12

    const/4 v12, 0x0

    move-object v14, v13

    const/4 v13, 0x0

    move-object/from16 v16, v14

    const-wide/16 v14, 0x0

    move-object/from16 v17, v16

    const/16 v16, 0x0

    move-object/from16 v18, v17

    const/16 v17, 0x0

    move-object/from16 v20, v18

    const-wide/16 v18, 0x0

    move-object/from16 v21, v20

    const/16 v20, 0x0

    move-object/from16 v22, v21

    const/16 v21, 0x0

    move-object/from16 v26, v22

    const/16 v22, 0x0

    const/16 v28, 0x0

    const v29, 0x1fff8

    move-object/from16 v37, v5

    move-object v5, v0

    move-object/from16 v0, v26

    move-object/from16 v26, v37

    .line 59
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v19, v5

    move-object/from16 v5, v26

    :goto_16
    const/4 v6, 0x0

    goto :goto_17

    :cond_21
    move-object/from16 v19, v0

    move-object v0, v7

    goto :goto_16

    .line 60
    :goto_17
    invoke-virtual {v5, v6}, Lz0/q;->Y(Z)V

    const v6, 0x75ffb19d

    .line 61
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    if-eqz p2, :cond_23

    const v6, 0x75ffb44e

    .line 62
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    if-nez v19, :cond_22

    .line 63
    sget v6, LVb/c;->c:F

    invoke-static {v0, v6}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v0

    invoke-static {v0, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    :cond_22
    const/4 v6, 0x0

    .line 64
    invoke-virtual {v5, v6}, Lz0/q;->Y(Z)V

    .line 65
    iget-wide v9, v2, LVb/I;->d:J

    .line 66
    new-instance v15, LK1/h;

    const/4 v0, 0x3

    invoke-direct {v15, v0}, LK1/h;-><init>(I)V

    shr-int/lit8 v0, v33, 0x3

    and-int/lit8 v0, v0, 0x70

    const/high16 v7, 0xe000000

    and-int v7, v33, v7

    or-int v17, v0, v7

    const-wide/16 v11, 0x0

    const/4 v14, 0x0

    const/4 v0, 0x0

    .line 67
    iget-wide v7, v2, LVb/I;->a:J

    const/16 v18, 0x281

    move v13, v6

    move/from16 v6, v32

    move-object/from16 v21, v2

    move-object/from16 v16, v5

    move-object/from16 v4, v31

    move/from16 v5, v32

    move-object v2, v0

    move v0, v13

    move v13, v3

    move-object/from16 v3, p2

    invoke-static/range {v2 .. v18}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    move-object/from16 v37, v16

    move/from16 v16, v5

    move-object/from16 v5, v37

    goto :goto_18

    :cond_23
    move-object/from16 v21, v2

    move v13, v3

    move-object/from16 v4, v31

    move/from16 v16, v32

    const/4 v0, 0x0

    .line 68
    :goto_18
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    const/4 v0, 0x1

    .line 69
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    move-object v12, v4

    move v9, v13

    move/from16 v13, v16

    move-object/from16 v2, v19

    move-object/from16 v11, v21

    move-object/from16 v7, v30

    move-object/from16 v10, v34

    move/from16 v6, v35

    .line 70
    :goto_19
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_24

    move-object v3, v0

    new-instance v0, LVb/a;

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v8, p7

    move/from16 v14, p14

    move/from16 v15, p15

    move-object/from16 v36, v3

    move-object/from16 v3, p2

    invoke-direct/range {v0 .. v15}, LVb/a;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;III)V

    move-object/from16 v3, v36

    .line 71
    iput-object v0, v3, Lz0/S0;->d:Loi/p;

    :cond_24
    return-void
.end method
