.class public final LVb/L;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZZIZLz0/n;III)V
    .locals 57

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v7, p7

    move/from16 v0, p9

    move/from16 v3, p10

    move/from16 v4, p14

    move/from16 v5, p15

    move/from16 v6, p16

    const/16 v9, 0x8

    const/16 v10, 0x30

    const/4 v11, 0x4

    const-string v12, "artworkShape"

    invoke-static {v7, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, -0x3350a01e    # -9.194677E7f

    move-object/from16 v13, p13

    .line 1
    invoke-interface {v13, v12}, Lz0/n;->i(I)Lz0/q;

    move-result-object v15

    and-int/lit8 v12, v4, 0x6

    if-nez v12, :cond_1

    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_0

    move v12, v11

    goto :goto_0

    :cond_0
    const/4 v12, 0x2

    :goto_0
    or-int/2addr v12, v4

    goto :goto_1

    :cond_1
    move v12, v4

    :goto_1
    and-int/lit8 v14, v4, 0x30

    const/16 v16, 0x10

    const/16 v17, 0x20

    if-nez v14, :cond_3

    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_2

    move/from16 v14, v17

    goto :goto_2

    :cond_2
    move/from16 v14, v16

    :goto_2
    or-int/2addr v12, v14

    :cond_3
    and-int/lit8 v14, v6, 0x4

    const/16 v18, 0x80

    const/16 v19, 0x100

    if-eqz v14, :cond_4

    or-int/lit16 v12, v12, 0x180

    move-object/from16 v8, p2

    const/16 v23, 0x3

    goto :goto_4

    :cond_4
    const/16 v23, 0x3

    and-int/lit16 v8, v4, 0x180

    if-nez v8, :cond_6

    move-object/from16 v8, p2

    invoke-virtual {v15, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_5

    move/from16 v20, v19

    goto :goto_3

    :cond_5
    move/from16 v20, v18

    :goto_3
    or-int v12, v12, v20

    goto :goto_4

    :cond_6
    move-object/from16 v8, p2

    :goto_4
    and-int/lit8 v20, v6, 0x8

    if-eqz v20, :cond_8

    or-int/lit16 v12, v12, 0xc00

    :cond_7
    move-object/from16 v11, p3

    goto :goto_6

    :cond_8
    and-int/lit16 v11, v4, 0xc00

    if-nez v11, :cond_7

    move-object/from16 v11, p3

    invoke-virtual {v15, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_9

    const/16 v22, 0x800

    goto :goto_5

    :cond_9
    const/16 v22, 0x400

    :goto_5
    or-int v12, v12, v22

    :goto_6
    and-int/lit16 v13, v4, 0x6000

    if-nez v13, :cond_b

    move-object/from16 v13, p4

    invoke-virtual {v15, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_a

    const/16 v22, 0x4000

    goto :goto_7

    :cond_a
    const/16 v22, 0x2000

    :goto_7
    or-int v12, v12, v22

    goto :goto_8

    :cond_b
    move-object/from16 v13, p4

    :goto_8
    const/high16 v22, 0x30000

    and-int v22, v4, v22

    move-object/from16 v10, p5

    if-nez v22, :cond_d

    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_c

    const/high16 v24, 0x20000

    goto :goto_9

    :cond_c
    const/high16 v24, 0x10000

    :goto_9
    or-int v12, v12, v24

    :cond_d
    const/high16 v24, 0x180000

    or-int v12, v12, v24

    const/high16 v24, 0xc00000

    and-int v24, v4, v24

    if-nez v24, :cond_f

    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_e

    const/high16 v24, 0x800000

    goto :goto_a

    :cond_e
    const/high16 v24, 0x400000

    :goto_a
    or-int v12, v12, v24

    :cond_f
    const/high16 v24, 0x6000000

    or-int v12, v12, v24

    const/high16 v24, 0x30000000

    and-int v24, v4, v24

    if-nez v24, :cond_11

    invoke-virtual {v15, v0}, Lz0/q;->c(Z)Z

    move-result v24

    if-eqz v24, :cond_10

    const/high16 v24, 0x20000000

    goto :goto_b

    :cond_10
    const/high16 v24, 0x10000000

    :goto_b
    or-int v12, v12, v24

    :cond_11
    move/from16 v38, v12

    invoke-virtual {v15, v3}, Lz0/q;->c(Z)Z

    move-result v12

    if-eqz v12, :cond_12

    const/16 v21, 0x4

    goto :goto_c

    :cond_12
    const/16 v21, 0x2

    :goto_c
    or-int v12, v5, v21

    move/from16 v9, p11

    invoke-virtual {v15, v9}, Lz0/q;->e(I)Z

    move-result v24

    if-eqz v24, :cond_13

    move/from16 v16, v17

    :cond_13
    or-int v12, v12, v16

    and-int/lit16 v0, v6, 0x1000

    if-eqz v0, :cond_15

    or-int/lit16 v12, v12, 0x180

    move/from16 v16, v0

    :cond_14
    move/from16 v0, p12

    goto :goto_d

    :cond_15
    move/from16 v16, v0

    and-int/lit16 v0, v5, 0x180

    if-nez v0, :cond_14

    move/from16 v0, p12

    invoke-virtual {v15, v0}, Lz0/q;->c(Z)Z

    move-result v17

    if-eqz v17, :cond_16

    move/from16 v18, v19

    :cond_16
    or-int v12, v12, v18

    :goto_d
    const v17, 0x12492493

    and-int v0, v38, v17

    const v2, 0x12492492

    if-ne v0, v2, :cond_18

    and-int/lit16 v0, v12, 0x93

    const/16 v2, 0x92

    if-ne v0, v2, :cond_18

    invoke-virtual {v15}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_17

    goto :goto_e

    .line 2
    :cond_17
    invoke-virtual {v15}, Lz0/q;->I()V

    move/from16 v7, p6

    move-object/from16 v9, p8

    move/from16 v13, p12

    move-object v3, v8

    move-object v4, v11

    goto/16 :goto_22

    :cond_18
    :goto_e
    const/4 v0, 0x0

    if-eqz v14, :cond_19

    move-object/from16 v39, v0

    goto :goto_f

    :cond_19
    move-object/from16 v39, v8

    :goto_f
    if-eqz v20, :cond_1a

    goto :goto_10

    :cond_1a
    move-object v0, v11

    .line 3
    :goto_10
    sget v2, LVb/M;->a:F

    .line 4
    sget-object v40, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    const/4 v2, 0x0

    if-eqz v16, :cond_1b

    move/from16 v41, v2

    goto :goto_11

    :cond_1b
    move/from16 v41, p12

    .line 5
    :goto_11
    sget-object v8, Lp1/o0;->h:Lz0/E1;

    .line 6
    invoke-virtual {v15, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LO1/c;

    .line 7
    invoke-interface {v8}, LO1/c;->y1()F

    move-result v42

    const/high16 v8, 0x3f800000    # 1.0f

    .line 8
    invoke-static {v1, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v11

    .line 9
    sget v14, LVb/M;->a:F

    invoke-static {v11, v14}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v11

    .line 10
    sget-object v14, LS/e;->c:LS/e$l;

    .line 11
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 12
    invoke-static {v14, v5, v15, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v8

    .line 13
    iget-wide v2, v15, Lz0/q;->T:J

    .line 14
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    .line 15
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    move-result-object v3

    .line 16
    invoke-static {v11, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v11

    .line 17
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 p6, v5

    .line 18
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 19
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 20
    iget-boolean v1, v15, Lz0/q;->S:Z

    if-eqz v1, :cond_1c

    .line 21
    invoke-virtual {v15, v5}, Lz0/q;->H(Loi/a;)V

    goto :goto_12

    .line 22
    :cond_1c
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 23
    :goto_12
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 24
    invoke-static {v8, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 25
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 26
    invoke-static {v3, v8, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 27
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 28
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 29
    invoke-static {v15, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 30
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 31
    invoke-static {v15, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 32
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 33
    invoke-static {v11, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v11, 0x3e52f813

    .line 34
    invoke-virtual {v15, v11}, Lz0/q;->P(I)V

    .line 35
    sget-object v24, LO0/i$a;->a:LO0/i$a;

    if-eqz p9, :cond_1d

    .line 36
    sget-object v11, LRb/n;->c:Lz0/E1;

    .line 37
    invoke-virtual {v15, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v11

    .line 38
    check-cast v11, Lbc/l;

    .line 39
    iget v11, v11, Lbc/l;->b:F

    .line 40
    sget v16, LVb/M;->b:F

    add-float v11, v11, v16

    sget v16, LVb/M;->d:F

    add-float v25, v11, v16

    .line 41
    invoke-static {v15}, LRb/a;->c(Lz0/n;)J

    move-result-wide v16

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v26, 0x0

    const/16 v29, 0xe

    .line 42
    invoke-static/range {v24 .. v29}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v11

    move/from16 v25, v12

    move-object/from16 v12, v24

    const v4, 0x7f0701f0

    .line 43
    invoke-static {v15, v4}, LE1/M;->f(Lz0/n;I)F

    move-result v4

    invoke-static {v11, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v4

    const/16 v19, 0x2

    move-object v11, v14

    const/4 v14, 0x0

    const/16 v18, 0x0

    move-wide/from16 v55, v16

    move-object/from16 v17, v15

    move-wide/from16 v15, v55

    move-object v13, v4

    .line 44
    invoke-static/range {v13 .. v19}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    move-object/from16 v15, v17

    :goto_13
    const/4 v4, 0x0

    goto :goto_14

    :cond_1d
    move/from16 v25, v12

    move-object v11, v14

    move-object/from16 v12, v24

    goto :goto_13

    .line 45
    :goto_14
    invoke-virtual {v15, v4}, Lz0/q;->Y(Z)V

    const/16 v4, 0x8

    int-to-float v4, v4

    .line 46
    invoke-static {v12, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v4

    invoke-static {v4, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 47
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 48
    sget-object v13, LS/e;->a:LS/e$k;

    const/16 v14, 0x30

    .line 49
    invoke-static {v13, v4, v15, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v4

    .line 50
    iget-wide v9, v15, Lz0/q;->T:J

    .line 51
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    .line 52
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    move-result-object v10

    .line 53
    invoke-static {v12, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v14

    .line 54
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 55
    iget-boolean v7, v15, Lz0/q;->S:Z

    if-eqz v7, :cond_1e

    .line 56
    invoke-virtual {v15, v5}, Lz0/q;->H(Loi/a;)V

    goto :goto_15

    .line 57
    :cond_1e
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 58
    :goto_15
    invoke-static {v4, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 59
    invoke-static {v10, v8, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 60
    invoke-static {v9, v15, v3, v15, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 61
    invoke-static {v14, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 62
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 63
    invoke-virtual {v15, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 64
    check-cast v4, Lbc/l;

    .line 65
    iget v4, v4, Lbc/l;->b:F

    .line 66
    invoke-static {v12, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v4

    move/from16 v7, p10

    move-object/from16 v34, v15

    const/4 v9, 0x0

    .line 67
    invoke-static {v9, v7}, LSb/z3;->d(ZZ)LSb/A3;

    move-result-object v15

    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const/4 v14, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1a

    move-object/from16 v20, v13

    move-object v13, v4

    move-object/from16 v4, v20

    move-object/from16 v20, v34

    .line 68
    invoke-static/range {v13 .. v22}, LSb/z3;->c(LO0/i;LO0/i;LSb/A3;JJLz0/n;II)V

    .line 69
    sget v9, LVb/M;->b:F

    invoke-static {v12, v9}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v9

    move-object v10, v3

    move-object v3, v9

    .line 70
    invoke-virtual/range {v40 .. v40}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v9

    shr-int/lit8 v13, v38, 0x9

    and-int/lit8 v14, v13, 0x70

    or-int/lit8 v14, v14, 0x6

    and-int/lit16 v15, v13, 0x1c00

    or-int/2addr v14, v15

    const v15, 0xe000

    and-int/2addr v13, v15

    or-int/2addr v13, v14

    shl-int/lit8 v14, v38, 0x6

    const/high16 v15, 0x1c00000

    and-int/2addr v14, v15

    or-int v16, v13, v14

    shr-int/lit8 v13, v25, 0x3

    and-int/lit8 v17, v13, 0xe

    move-object/from16 v24, v12

    const/4 v12, 0x0

    const/4 v14, 0x0

    move-object v13, v5

    const/4 v5, 0x0

    move-object v15, v6

    const/high16 v6, 0x3f800000    # 1.0f

    move-object/from16 v18, v8

    const/4 v8, 0x0

    move-object/from16 v19, v11

    const/4 v11, 0x0

    move-object/from16 v20, v18

    const/16 v18, 0xb24

    move-object/from16 p2, v2

    move-object/from16 v2, p6

    move-object/from16 p6, p2

    move-object/from16 v7, p7

    move-object/from16 p2, v0

    move-object/from16 p8, v1

    move-object/from16 v47, v4

    move-object/from16 v45, v10

    move-object/from16 p12, v13

    move-object/from16 v46, v15

    move-object/from16 v0, v19

    move-object/from16 v44, v20

    move-object/from16 v1, v24

    move-object/from16 v15, v34

    move-object/from16 v4, p4

    move-object/from16 v10, p5

    move/from16 v13, p11

    .line 71
    invoke-static/range {v3 .. v18}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move/from16 v48, v6

    const/4 v4, 0x0

    .line 72
    invoke-static {v0, v2, v15, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v0

    .line 73
    iget-wide v2, v15, Lz0/q;->T:J

    .line 74
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    .line 75
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    move-result-object v3

    .line 76
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v4

    .line 77
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 78
    iget-boolean v5, v15, Lz0/q;->S:Z

    if-eqz v5, :cond_1f

    move-object/from16 v5, p12

    .line 79
    invoke-virtual {v15, v5}, Lz0/q;->H(Loi/a;)V

    :goto_16
    move-object/from16 v6, p8

    goto :goto_17

    :cond_1f
    move-object/from16 v5, p12

    .line 80
    invoke-virtual {v15}, Lz0/q;->r()V

    goto :goto_16

    .line 81
    :goto_17
    invoke-static {v0, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v0, v44

    .line 82
    invoke-static {v3, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v7, p6

    move-object/from16 v3, v45

    .line 83
    invoke-static {v2, v15, v3, v15, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    move-object/from16 v2, v46

    .line 84
    invoke-static {v4, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    sget-object v4, LO0/c$a;->j:LO0/e$b;

    move-object/from16 v8, v47

    const/4 v9, 0x0

    .line 86
    invoke-static {v8, v4, v15, v9}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v4

    .line 87
    iget-wide v8, v15, Lz0/q;->T:J

    .line 88
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    .line 89
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    move-result-object v9

    .line 90
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v10

    .line 91
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 92
    iget-boolean v11, v15, Lz0/q;->S:Z

    if-eqz v11, :cond_20

    .line 93
    invoke-virtual {v15, v5}, Lz0/q;->H(Loi/a;)V

    goto :goto_18

    .line 94
    :cond_20
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 95
    :goto_18
    invoke-static {v4, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 96
    invoke-static {v9, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 97
    invoke-static {v8, v15, v3, v15, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 98
    invoke-static {v10, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    if-eqz p2, :cond_21

    const v4, -0x5cc14833

    .line 99
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 100
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    invoke-static {v4}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v4

    move-object/from16 v8, p2

    .line 101
    invoke-virtual {v4, v8}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    .line 102
    sget v4, LVb/M;->c:F

    invoke-static {v1, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v4

    .line 103
    sget-object v9, Lm1/b;->a:Lm1/o;

    .line 104
    new-instance v10, LS/D1;

    invoke-direct {v10, v9}, LS/D1;-><init>(Lm1/o;)V

    invoke-interface {v4, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v14

    .line 105
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 106
    invoke-static {v15}, LRb/a;->f(Lz0/n;)J

    move-result-wide v9

    .line 107
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 108
    invoke-virtual {v15, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 109
    check-cast v4, Lbc/g;

    .line 110
    iget-object v4, v4, Lbc/g;->n:Lg8/a;

    .line 111
    invoke-virtual {v4, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v33

    .line 112
    new-instance v4, LK1/h;

    const/4 v11, 0x3

    invoke-direct {v4, v11}, LK1/h;-><init>(I)V

    const/16 v32, 0x0

    const/16 v35, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x1

    const/16 v31, 0x0

    const/16 v36, 0x6000

    const v37, 0x1bbf8

    move-object/from16 v25, v4

    move-object/from16 v34, v15

    move-wide v15, v9

    .line 113
    invoke-static/range {v13 .. v37}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v15, v34

    const/4 v4, 0x0

    .line 114
    invoke-virtual {v15, v4}, Lz0/q;->Y(Z)V

    goto :goto_19

    :cond_21
    move-object/from16 v8, p2

    const/4 v4, 0x0

    const/4 v11, 0x3

    const v9, -0x5cb66dd3

    .line 115
    invoke-virtual {v15, v9}, Lz0/q;->P(I)V

    .line 116
    sget v9, LVb/M;->d:F

    invoke-static {v1, v9}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v9

    invoke-static {v9, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 117
    invoke-virtual {v15, v4}, Lz0/q;->Y(Z)V

    :goto_19
    const v9, -0x3489f032    # -1.6125902E7f

    .line 118
    invoke-virtual {v15, v9}, Lz0/q;->P(I)V

    const/4 v9, 0x1

    if-eqz p1, :cond_24

    .line 119
    sget-object v10, Lm1/b;->a:Lm1/o;

    .line 120
    new-instance v12, LS/D1;

    invoke-direct {v12, v10}, LS/D1;-><init>(Lm1/o;)V

    const/high16 v10, 0x3f800000    # 1.0f

    float-to-double v13, v10

    const-wide/16 v16, 0x0

    cmpl-double v13, v13, v16

    if-lez v13, :cond_22

    goto :goto_1a

    .line 121
    :cond_22
    const-string v13, "invalid weight; must be greater than zero"

    .line 122
    invoke-static {v13}, LT/a;->a(Ljava/lang/String;)V

    .line 123
    :goto_1a
    new-instance v13, LS/x0;

    const v14, 0x7f7fffff    # Float.MAX_VALUE

    cmpl-float v16, v10, v14

    if-lez v16, :cond_23

    move v10, v14

    :cond_23
    invoke-direct {v13, v10, v9}, LS/x0;-><init>(FZ)V

    .line 124
    invoke-interface {v12, v13}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v10

    move v12, v4

    move-object v13, v5

    .line 125
    invoke-static {v15}, LRb/a;->f(Lz0/n;)J

    move-result-wide v4

    .line 126
    sget-object v14, LRb/n;->e:Lz0/E1;

    .line 127
    invoke-virtual {v15, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v14

    .line 128
    check-cast v14, Lbc/g;

    .line 129
    iget-object v14, v14, Lbc/g;->q:Lg8/a;

    .line 130
    invoke-virtual {v14, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    shr-int/lit8 v11, v38, 0x3

    and-int/lit8 v24, v11, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object v11, v6

    move-object v14, v7

    const-wide/16 v6, 0x0

    move-object/from16 v16, v8

    const/4 v8, 0x0

    move/from16 v17, v9

    const/4 v9, 0x0

    move-object/from16 v45, v3

    move-object v3, v10

    const/4 v10, 0x0

    move-object/from16 v19, v11

    move/from16 v18, v12

    const-wide/16 v11, 0x0

    move-object/from16 v23, v13

    const/4 v13, 0x0

    move-object/from16 v25, v14

    const/4 v14, 0x0

    move-object/from16 v34, v15

    move-object/from16 v26, v16

    const-wide/16 v15, 0x0

    move/from16 v27, v17

    const/16 v17, 0x0

    move/from16 v28, v18

    const/16 v18, 0x0

    move-object/from16 v29, v19

    const/16 v19, 0x2

    move-object/from16 v30, v25

    const/16 v25, 0x6000

    move-object/from16 v31, v26

    const v26, 0x1bff8

    move-object/from16 v44, v0

    move-object/from16 v53, v2

    move-object/from16 v49, v23

    move/from16 v0, v28

    move-object/from16 v50, v29

    move-object/from16 v52, v30

    move-object/from16 v43, v31

    move-object/from16 v23, v34

    move-object/from16 v51, v45

    move-object/from16 v2, p1

    .line 131
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v15, v23

    goto :goto_1b

    :cond_24
    move-object/from16 v44, v0

    move-object/from16 v53, v2

    move-object/from16 v51, v3

    move v0, v4

    move-object/from16 v49, v5

    move-object/from16 v50, v6

    move-object/from16 v52, v7

    move-object/from16 v43, v8

    .line 132
    :goto_1b
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    const v2, -0x3489b204    # -1.614182E7f

    .line 133
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    const-wide/16 v2, 0x0

    if-eqz v41, :cond_26

    .line 134
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 135
    invoke-static {v4, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v4

    .line 136
    iget-wide v5, v15, Lz0/q;->T:J

    .line 137
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 138
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    move-result-object v6

    .line 139
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v7

    .line 140
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 141
    iget-boolean v8, v15, Lz0/q;->S:Z

    if-eqz v8, :cond_25

    move-object/from16 v13, v49

    .line 142
    invoke-virtual {v15, v13}, Lz0/q;->H(Loi/a;)V

    :goto_1c
    move-object/from16 v11, v50

    goto :goto_1d

    .line 143
    :cond_25
    invoke-virtual {v15}, Lz0/q;->r()V

    goto :goto_1c

    .line 144
    :goto_1d
    invoke-static {v4, v11, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v4, v44

    .line 145
    invoke-static {v6, v4, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v10, v51

    move-object/from16 v14, v52

    .line 146
    invoke-static {v5, v15, v10, v15, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    move-object/from16 v4, v53

    .line 147
    invoke-static {v7, v4, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 148
    sget-object v4, LS/q;->a:LS/q;

    const v5, 0x7f0804f2

    const/16 v6, 0x36

    .line 149
    invoke-static {v5, v15, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    move-result-object v13

    .line 150
    iget v5, v13, Lb1/d;->c:F

    mul-float v5, v5, v42

    .line 151
    invoke-static {v1, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v5

    .line 152
    sget-object v6, LO0/c$a;->f:LO0/e;

    invoke-virtual {v4, v5, v6}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    move-result-object v4

    .line 153
    sget v5, LSb/a4;->c:F

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-static {v4, v6, v5, v7}, LS/D0;->c(LO0/i;FFI)LO0/i;

    move-result-object v4

    .line 154
    invoke-static {v2, v3, v15, v7}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v16

    const/16 v20, 0x0

    const/4 v14, 0x0

    const/16 v19, 0x30

    move-object/from16 v18, v15

    move-object v15, v4

    .line 155
    invoke-static/range {v13 .. v20}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    move-object/from16 v15, v18

    .line 156
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    goto :goto_1e

    :cond_26
    const/4 v7, 0x1

    .line 157
    :goto_1e
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 158
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    const v4, 0x3cd205ba

    .line 159
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    if-eqz v39, :cond_28

    if-eqz v43, :cond_27

    .line 160
    sget v4, LVb/M;->c:F

    :goto_1f
    move/from16 v25, v4

    goto :goto_20

    :cond_27
    sget v4, LVb/M;->d:F

    goto :goto_1f

    :goto_20
    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v26, 0x0

    const/16 v29, 0xe

    move-object/from16 v24, v1

    invoke-static/range {v24 .. v29}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v14

    .line 161
    invoke-static {v2, v3, v15, v7}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v1

    .line 162
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 163
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 164
    check-cast v3, Lbc/g;

    .line 165
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 166
    invoke-virtual {v3, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v33

    shr-int/lit8 v3, v38, 0x6

    and-int/lit8 v35, v3, 0xe

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x1

    const/16 v36, 0x6000

    const v37, 0x1bff8

    move-object/from16 v34, v15

    move-object/from16 v13, v39

    move-wide v15, v1

    .line 167
    invoke-static/range {v13 .. v37}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v15, v34

    goto :goto_21

    :cond_28
    move-object/from16 v13, v39

    .line 168
    :goto_21
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 169
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 170
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 171
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    move-object v3, v13

    move-object/from16 v9, v40

    move/from16 v13, v41

    move-object/from16 v4, v43

    move/from16 v7, v48

    .line 172
    :goto_22
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_29

    move-object v1, v0

    new-instance v0, LVb/K;

    move-object/from16 v2, p1

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v8, p7

    move/from16 v10, p9

    move/from16 v11, p10

    move/from16 v12, p11

    move/from16 v14, p14

    move/from16 v15, p15

    move/from16 v16, p16

    move-object/from16 v54, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v16}, LVb/K;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZZIZIII)V

    move-object/from16 v1, v54

    .line 173
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_29
    return-void
.end method
