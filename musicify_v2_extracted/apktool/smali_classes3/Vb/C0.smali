.class public final LVb/C0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZILoi/a;Lz0/n;I)V
    .locals 38

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    move-object/from16 v3, p3

    move/from16 v4, p8

    move-object/from16 v5, p11

    move/from16 v6, p13

    const v7, 0x5fb86fab

    move-object/from16 v8, p12

    .line 1
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    move-result-object v12

    and-int/lit8 v7, v6, 0x6

    if-nez v7, :cond_1

    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x4

    goto :goto_0

    :cond_0
    const/4 v7, 0x2

    :goto_0
    or-int/2addr v7, v6

    goto :goto_1

    :cond_1
    move v7, v6

    :goto_1
    and-int/lit8 v8, v6, 0x30

    const/16 v9, 0x10

    const/16 v10, 0x20

    if-nez v8, :cond_3

    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    move v8, v10

    goto :goto_2

    :cond_2
    move v8, v9

    :goto_2
    or-int/2addr v7, v8

    :cond_3
    and-int/lit16 v8, v6, 0x180

    const/16 v11, 0x80

    if-nez v8, :cond_5

    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_3

    :cond_4
    move v8, v11

    :goto_3
    or-int/2addr v7, v8

    :cond_5
    and-int/lit16 v8, v6, 0xc00

    if-nez v8, :cond_7

    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    const/16 v8, 0x800

    goto :goto_4

    :cond_6
    const/16 v8, 0x400

    :goto_4
    or-int/2addr v7, v8

    :cond_7
    and-int/lit16 v8, v6, 0x6000

    if-nez v8, :cond_9

    move-object/from16 v8, p4

    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_8

    const/16 v14, 0x4000

    goto :goto_5

    :cond_8
    const/16 v14, 0x2000

    :goto_5
    or-int/2addr v7, v14

    goto :goto_6

    :cond_9
    move-object/from16 v8, p4

    :goto_6
    const/high16 v14, 0x30000

    and-int/2addr v14, v6

    if-nez v14, :cond_b

    move-object/from16 v14, p5

    invoke-virtual {v12, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_a

    const/high16 v16, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v16, 0x10000

    :goto_7
    or-int v7, v7, v16

    goto :goto_8

    :cond_b
    move-object/from16 v14, p5

    :goto_8
    const/high16 v16, 0x180000

    and-int v16, v6, v16

    move/from16 v15, p6

    if-nez v16, :cond_d

    invoke-virtual {v12, v15}, Lz0/q;->d(F)Z

    move-result v16

    if-eqz v16, :cond_c

    const/high16 v16, 0x100000

    goto :goto_9

    :cond_c
    const/high16 v16, 0x80000

    :goto_9
    or-int v7, v7, v16

    :cond_d
    const/high16 v16, 0xc00000

    and-int v16, v6, v16

    move-object/from16 v3, p7

    if-nez v16, :cond_f

    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_e

    const/high16 v16, 0x800000

    goto :goto_a

    :cond_e
    const/high16 v16, 0x400000

    :goto_a
    or-int v7, v7, v16

    :cond_f
    const/high16 v16, 0x6000000

    and-int v16, v6, v16

    if-nez v16, :cond_11

    invoke-virtual {v12, v4}, Lz0/q;->c(Z)Z

    move-result v16

    if-eqz v16, :cond_10

    const/high16 v16, 0x4000000

    goto :goto_b

    :cond_10
    const/high16 v16, 0x2000000

    :goto_b
    or-int v7, v7, v16

    :cond_11
    const/high16 v16, 0x30000000

    and-int v16, v6, v16

    move/from16 v3, p9

    if-nez v16, :cond_13

    invoke-virtual {v12, v3}, Lz0/q;->c(Z)Z

    move-result v16

    if-eqz v16, :cond_12

    const/high16 v16, 0x20000000

    goto :goto_c

    :cond_12
    const/high16 v16, 0x10000000

    :goto_c
    or-int v7, v7, v16

    :cond_13
    move/from16 v27, v7

    move/from16 v7, p10

    invoke-virtual {v12, v7}, Lz0/q;->e(I)Z

    move-result v16

    if-eqz v16, :cond_14

    move v9, v10

    :cond_14
    const/4 v10, 0x6

    or-int/2addr v9, v10

    invoke-virtual {v12, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_15

    const/16 v11, 0x100

    :cond_15
    or-int/2addr v9, v11

    const v11, 0x12492493

    and-int v11, v27, v11

    const v10, 0x12492492

    if-ne v11, v10, :cond_17

    and-int/lit16 v10, v9, 0x93

    const/16 v11, 0x92

    if-ne v10, v11, :cond_17

    invoke-virtual {v12}, Lz0/q;->j()Z

    move-result v10

    if-nez v10, :cond_16

    goto :goto_d

    .line 2
    :cond_16
    invoke-virtual {v12}, Lz0/q;->I()V

    move-object v1, v5

    goto/16 :goto_18

    :cond_17
    :goto_d
    const/high16 v10, 0x3f800000    # 1.0f

    .line 3
    invoke-static {v1, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v11

    .line 4
    sget-object v10, LS/e;->c:LS/e$l;

    .line 5
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    const/4 v3, 0x0

    .line 6
    invoke-static {v10, v13, v12, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v10

    .line 7
    iget-wide v3, v12, Lz0/q;->T:J

    .line 8
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 9
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    move-result-object v4

    .line 10
    invoke-static {v11, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v11

    .line 11
    sget-object v19, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v19, v13

    .line 12
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 13
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 14
    iget-boolean v0, v12, Lz0/q;->S:Z

    if-eqz v0, :cond_18

    .line 15
    invoke-virtual {v12, v13}, Lz0/q;->H(Loi/a;)V

    goto :goto_e

    .line 16
    :cond_18
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 17
    :goto_e
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 18
    invoke-static {v10, v0, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 19
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 20
    invoke-static {v4, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 22
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 23
    invoke-static {v12, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 24
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 25
    invoke-static {v12, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    move-object/from16 v20, v13

    .line 26
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 27
    invoke-static {v11, v13, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v11, -0x3ee618b3

    .line 28
    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    .line 29
    sget-object v28, LO0/i$a;->a:LO0/i$a;

    if-eqz p8, :cond_19

    .line 30
    sget v11, LVb/D0;->c:F

    sget v21, LVb/D0;->d:F

    add-float v29, v11, v21

    move-object/from16 v21, v10

    .line 31
    invoke-static {v12}, LRb/a;->c(Lz0/n;)J

    move-result-wide v10

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v30, 0x0

    const/16 v33, 0xe

    .line 32
    invoke-static/range {v28 .. v33}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v22

    move-object/from16 v6, v28

    const v1, 0x7f0701f0

    .line 33
    invoke-static {v12, v1}, LE1/M;->f(Lz0/n;I)F

    move-result v1

    move-object/from16 v23, v13

    const/4 v13, 0x6

    const/4 v14, 0x0

    move v7, v9

    move-object/from16 v35, v19

    move-object/from16 v2, v21

    move-object/from16 v8, v22

    move-object/from16 v5, v23

    const/16 v25, 0x6

    move v9, v1

    move-object/from16 v1, v20

    .line 34
    invoke-static/range {v8 .. v14}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    :goto_f
    const/4 v8, 0x0

    goto :goto_10

    :cond_19
    move v7, v9

    move-object v2, v10

    move-object v5, v13

    move-object/from16 v35, v19

    move-object/from16 v1, v20

    move-object/from16 v6, v28

    const/16 v25, 0x6

    goto :goto_f

    .line 35
    :goto_10
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 36
    sget v9, LVb/D0;->a:F

    const/4 v10, 0x0

    const/4 v11, 0x2

    invoke-static {v6, v9, v10, v11}, LS/f1;->h(LO0/i;FFI)LO0/i;

    move-result-object v9

    .line 37
    sget v13, LVb/D0;->b:F

    const/4 v14, 0x1

    invoke-static {v9, v10, v13, v14}, LS/O0;->h(LO0/i;FFI)LO0/i;

    move-result-object v9

    .line 38
    sget-object v13, LO0/c$a;->j:LO0/e$b;

    .line 39
    sget-object v8, LS/e;->a:LS/e$k;

    const/16 v10, 0x30

    .line 40
    invoke-static {v8, v13, v12, v10}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v8

    .line 41
    iget-wide v14, v12, Lz0/q;->T:J

    .line 42
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    .line 43
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    move-result-object v14

    .line 44
    invoke-static {v9, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v9

    .line 45
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 46
    iget-boolean v15, v12, Lz0/q;->S:Z

    if-eqz v15, :cond_1a

    .line 47
    invoke-virtual {v12, v1}, Lz0/q;->H(Loi/a;)V

    goto :goto_11

    .line 48
    :cond_1a
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 49
    :goto_11
    invoke-static {v8, v0, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 50
    invoke-static {v14, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 51
    invoke-static {v13, v12, v4, v12, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 52
    invoke-static {v9, v5, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 53
    sget v8, LVb/D0;->c:F

    move v9, v8

    invoke-static {v6, v9}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v8

    .line 54
    invoke-virtual/range {p7 .. p7}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v14

    .line 55
    sget-object v13, LRb/n;->f:Lz0/E1;

    .line 56
    invoke-virtual {v12, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v13

    .line 57
    check-cast v13, Lbc/f;

    .line 58
    iget-object v13, v13, Lbc/f;->f:La0/g;

    shr-int/lit8 v15, v27, 0x9

    and-int/lit8 v16, v15, 0x70

    or-int/lit8 v16, v16, 0x6

    and-int/lit16 v10, v15, 0x1c00

    or-int v10, v16, v10

    shl-int/lit8 v16, v27, 0x6

    const/high16 v18, 0x1c00000

    and-int v16, v16, v18

    or-int v21, v10, v16

    shr-int/lit8 v10, v7, 0x3

    and-int/lit8 v22, v10, 0xe

    const/4 v10, 0x1

    const/16 v17, 0x0

    const/16 v19, 0x0

    move/from16 v16, v10

    const/4 v10, 0x0

    move-object/from16 v23, v12

    move-object v12, v13

    const/4 v13, 0x0

    move/from16 v18, v16

    const/16 v16, 0x0

    move-object/from16 v20, v23

    const/16 v23, 0xb24

    move/from16 v11, p6

    move-object/from16 v29, v6

    move/from16 p12, v7

    move/from16 v36, v9

    move/from16 v31, v15

    move/from16 v6, v18

    const/4 v7, 0x0

    const/16 v24, 0x0

    move-object/from16 v9, p4

    move-object/from16 v15, p5

    move/from16 v18, p10

    .line 59
    invoke-static/range {v8 .. v23}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move-object/from16 v12, v20

    const/high16 v8, 0x3f800000    # 1.0f

    float-to-double v9, v8

    const-wide/16 v13, 0x0

    cmpl-double v9, v9, v13

    if-lez v9, :cond_1b

    goto :goto_12

    .line 60
    :cond_1b
    const-string v9, "invalid weight; must be greater than zero"

    .line 61
    invoke-static {v9}, LT/a;->a(Ljava/lang/String;)V

    .line 62
    :goto_12
    new-instance v9, LS/x0;

    invoke-direct {v9, v8, v6}, LS/x0;-><init>(FZ)V

    move/from16 v8, v36

    const/4 v11, 0x2

    .line 63
    invoke-static {v9, v8, v7, v11}, LS/f1;->h(LO0/i;FFI)LO0/i;

    move-result-object v8

    .line 64
    sget v9, LVb/D0;->d:F

    invoke-static {v8, v9, v7, v11}, LS/O0;->h(LO0/i;FFI)LO0/i;

    move-result-object v7

    .line 65
    sget-object v8, LS/e;->e:LS/e$c;

    move/from16 v9, v25

    move-object/from16 v10, v35

    .line 66
    invoke-static {v8, v10, v12, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v8

    .line 67
    iget-wide v9, v12, Lz0/q;->T:J

    .line 68
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    .line 69
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    move-result-object v10

    .line 70
    invoke-static {v7, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v7

    .line 71
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 72
    iget-boolean v11, v12, Lz0/q;->S:Z

    if-eqz v11, :cond_1c

    .line 73
    invoke-virtual {v12, v1}, Lz0/q;->H(Loi/a;)V

    goto :goto_13

    .line 74
    :cond_1c
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 75
    :goto_13
    invoke-static {v8, v0, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 76
    invoke-static {v10, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 77
    invoke-static {v9, v12, v4, v12, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 78
    invoke-static {v7, v5, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v0, 0x35b43da2

    .line 79
    invoke-virtual {v12, v0}, Lz0/q;->P(I)V

    const-wide/16 v0, 0x0

    if-eqz p1, :cond_1d

    .line 80
    invoke-static {v0, v1, v12, v6}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v4

    .line 81
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 82
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 83
    check-cast v2, Lbc/g;

    .line 84
    iget-object v2, v2, Lbc/g;->C:Lg8/a;

    .line 85
    invoke-virtual {v2, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    shr-int/lit8 v2, v27, 0x3

    and-int/lit8 v2, v2, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/4 v3, 0x0

    move v10, v6

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move/from16 v18, v10

    const/4 v10, 0x0

    move-object/from16 v23, v12

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x2

    move/from16 v19, v18

    const/16 v18, 0x0

    move/from16 v25, v19

    const/16 v19, 0x1

    move/from16 v26, v25

    const/16 v25, 0x6180

    move/from16 v30, v26

    const v26, 0x1affa

    move-object/from16 v1, p11

    move/from16 v37, p12

    move/from16 v0, v24

    move/from16 v24, v2

    move-object/from16 v2, p1

    .line 86
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v12, v23

    goto :goto_14

    :cond_1d
    move-object/from16 v1, p11

    move/from16 v37, p12

    move/from16 v0, v24

    .line 87
    :goto_14
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    const v2, 0x35b46ed8

    .line 88
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    if-eqz p2, :cond_1e

    .line 89
    invoke-static {v12}, LRb/a;->f(Lz0/n;)J

    move-result-wide v7

    .line 90
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 91
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 92
    check-cast v2, Lbc/g;

    .line 93
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 94
    invoke-virtual {v2, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v4

    move-object/from16 v23, v12

    .line 95
    invoke-static/range {v23 .. v23}, LRb/a;->d(Lz0/n;)J

    move-result-wide v11

    .line 96
    invoke-static/range {v23 .. v23}, LRb/a;->e(Lz0/n;)J

    move-result-wide v9

    shr-int/lit8 v2, v27, 0x3

    and-int/lit8 v2, v2, 0x70

    or-int/lit16 v2, v2, 0xc00

    const/high16 v3, 0x70000000

    and-int v3, v27, v3

    or-int v17, v2, v3

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/16 v18, 0x511

    move-object/from16 v3, p2

    move/from16 v14, p9

    move-object/from16 v16, v23

    .line 97
    invoke-static/range {v2 .. v18}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    move-object/from16 v12, v16

    .line 98
    :cond_1e
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    const v2, 0x35b4adde

    .line 99
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    if-eqz p3, :cond_1f

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    .line 100
    invoke-static {v3, v4, v12, v2}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v5

    .line 101
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 102
    invoke-virtual {v12, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 103
    check-cast v3, Lbc/g;

    .line 104
    iget-object v3, v3, Lbc/g;->w:Lg8/a;

    .line 105
    invoke-virtual {v3, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    and-int/lit8 v24, v31, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/4 v3, 0x0

    move-wide v4, v5

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v23, v12

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v25, 0x6180

    const v26, 0x1affa

    move-object/from16 v2, p3

    .line 106
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v12, v23

    .line 107
    :cond_1f
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    const/4 v2, 0x1

    .line 108
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    const v3, 0x1ad91fb6

    .line 109
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    if-eqz v1, :cond_26

    const v3, 0x7f140251

    .line 110
    invoke-static {v12, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v3

    const v4, 0x1ad93916

    .line 111
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 112
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    .line 113
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v4, v5, :cond_20

    .line 114
    invoke-static {v12}, LJ3/j;->c(Lz0/q;)LQ/l;

    move-result-object v4

    .line 115
    :cond_20
    check-cast v4, LQ/k;

    .line 116
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    const v6, 0x1ad94652

    .line 117
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    move/from16 v7, v37

    and-int/lit16 v6, v7, 0x380

    const/16 v7, 0x100

    if-ne v6, v7, :cond_21

    move v6, v2

    goto :goto_15

    :cond_21
    move v6, v0

    .line 118
    :goto_15
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_22

    if-ne v7, v5, :cond_23

    .line 119
    :cond_22
    new-instance v7, LVb/z0;

    const/4 v6, 0x0

    invoke-direct {v7, v6, v1}, LVb/z0;-><init>(ILoi/a;)V

    .line 120
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 121
    :cond_23
    move-object/from16 v33, v7

    check-cast v33, Loi/a;

    .line 122
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v30, 0x0

    const/16 v34, 0x1c

    move-object/from16 v28, v29

    move-object/from16 v29, v4

    .line 123
    invoke-static/range {v28 .. v34}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    move-result-object v4

    const v6, 0x1ad952f1

    .line 124
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    .line 125
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_24

    if-ne v7, v5, :cond_25

    .line 126
    :cond_24
    new-instance v7, LVb/A0;

    const/4 v5, 0x0

    invoke-direct {v7, v3, v5}, LVb/A0;-><init>(Ljava/lang/Object;I)V

    .line 127
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    :cond_25
    check-cast v7, Loi/l;

    .line 129
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 130
    invoke-static {v4, v0, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v28

    :goto_16
    move-object/from16 v3, v28

    goto :goto_17

    :cond_26
    move-object/from16 v28, v29

    goto :goto_16

    .line 131
    :goto_17
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 132
    new-instance v0, LS/r1;

    invoke-direct {v0}, LS/r1;-><init>()V

    .line 133
    invoke-interface {v0, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v10

    const v0, 0x7f0804c2

    const/16 v3, 0x36

    .line 134
    invoke-static {v0, v12, v3}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    move-result-object v8

    const-wide/16 v3, 0x0

    .line 135
    invoke-static {v3, v4, v12, v2}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v3

    const/4 v15, 0x0

    const/4 v9, 0x0

    const/16 v14, 0x30

    move-object v13, v12

    move-wide v11, v3

    .line 136
    invoke-static/range {v8 .. v15}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    move-object v12, v13

    .line 137
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 138
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 139
    :goto_18
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    move-result-object v14

    if-eqz v14, :cond_27

    new-instance v0, LVb/B0;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move/from16 v11, p10

    move/from16 v13, p13

    move-object v12, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v13}, LVb/B0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZILoi/a;I)V

    .line 140
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    :cond_27
    return-void
.end method
