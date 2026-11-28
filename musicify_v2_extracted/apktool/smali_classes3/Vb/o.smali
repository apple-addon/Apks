.class public final LVb/o;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;LO0/i;Ljava/lang/String;FZZILV0/y;Ljava/lang/String;Ljava/lang/String;LSb/i5;Loi/a;Loi/a;Lz0/n;II)V
    .locals 34

    move-object/from16 v2, p1

    move/from16 v5, p4

    move-object/from16 v6, p8

    move-object/from16 v0, p9

    move-object/from16 v1, p10

    move/from16 v3, p14

    move/from16 v4, p15

    const v7, -0x7bc53fff

    move-object/from16 v8, p13

    .line 1
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    move-result-object v13

    and-int/lit8 v7, v3, 0x6

    if-nez v7, :cond_1

    move-object/from16 v7, p0

    invoke-virtual {v13, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_0

    const/4 v10, 0x4

    goto :goto_0

    :cond_0
    const/4 v10, 0x2

    :goto_0
    or-int/2addr v10, v3

    goto :goto_1

    :cond_1
    move-object/from16 v7, p0

    move v10, v3

    :goto_1
    and-int/lit8 v11, v3, 0x30

    const/16 v12, 0x10

    const/16 v14, 0x20

    if-nez v11, :cond_3

    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2

    move v11, v14

    goto :goto_2

    :cond_2
    move v11, v12

    :goto_2
    or-int/2addr v10, v11

    :cond_3
    and-int/lit16 v11, v3, 0x180

    const/16 v15, 0x80

    const/16 v16, 0x100

    if-nez v11, :cond_5

    move-object/from16 v11, p2

    invoke-virtual {v13, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_4

    move/from16 v17, v16

    goto :goto_3

    :cond_4
    move/from16 v17, v15

    :goto_3
    or-int v10, v10, v17

    goto :goto_4

    :cond_5
    move-object/from16 v11, p2

    :goto_4
    and-int/lit16 v8, v3, 0xc00

    if-nez v8, :cond_7

    move/from16 v8, p3

    invoke-virtual {v13, v8}, Lz0/q;->d(F)Z

    move-result v17

    if-eqz v17, :cond_6

    const/16 v17, 0x800

    goto :goto_5

    :cond_6
    const/16 v17, 0x400

    :goto_5
    or-int v10, v10, v17

    goto :goto_6

    :cond_7
    move/from16 v8, p3

    :goto_6
    and-int/lit16 v9, v3, 0x6000

    if-nez v9, :cond_9

    invoke-virtual {v13, v5}, Lz0/q;->c(Z)Z

    move-result v9

    if-eqz v9, :cond_8

    const/16 v9, 0x4000

    goto :goto_7

    :cond_8
    const/16 v9, 0x2000

    :goto_7
    or-int/2addr v10, v9

    :cond_9
    const/high16 v9, 0x30000

    and-int/2addr v9, v3

    if-nez v9, :cond_b

    move/from16 v9, p5

    invoke-virtual {v13, v9}, Lz0/q;->c(Z)Z

    move-result v18

    if-eqz v18, :cond_a

    const/high16 v18, 0x20000

    goto :goto_8

    :cond_a
    const/high16 v18, 0x10000

    :goto_8
    or-int v10, v10, v18

    goto :goto_9

    :cond_b
    move/from16 v9, p5

    :goto_9
    const/high16 v18, 0x180000

    and-int v18, v3, v18

    if-nez v18, :cond_d

    move/from16 v18, v10

    move/from16 v10, p6

    invoke-virtual {v13, v10}, Lz0/q;->e(I)Z

    move-result v19

    if-eqz v19, :cond_c

    const/high16 v19, 0x100000

    goto :goto_a

    :cond_c
    const/high16 v19, 0x80000

    :goto_a
    or-int v18, v18, v19

    goto :goto_b

    :cond_d
    move/from16 v18, v10

    move/from16 v10, p6

    :goto_b
    const/high16 v19, 0xc00000

    and-int v19, v3, v19

    move-object/from16 v10, p7

    if-nez v19, :cond_f

    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_e

    const/high16 v19, 0x800000

    goto :goto_c

    :cond_e
    const/high16 v19, 0x400000

    :goto_c
    or-int v18, v18, v19

    :cond_f
    const/high16 v19, 0x6000000

    and-int v19, v3, v19

    if-nez v19, :cond_11

    invoke-virtual {v13, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_10

    const/high16 v19, 0x4000000

    goto :goto_d

    :cond_10
    const/high16 v19, 0x2000000

    :goto_d
    or-int v18, v18, v19

    :cond_11
    const/high16 v19, 0x30000000

    and-int v19, v3, v19

    if-nez v19, :cond_13

    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_12

    const/high16 v19, 0x20000000

    goto :goto_e

    :cond_12
    const/high16 v19, 0x10000000

    :goto_e
    or-int v18, v18, v19

    :cond_13
    move/from16 v7, v18

    and-int/lit8 v18, v4, 0x6

    if-nez v18, :cond_15

    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_14

    const/16 v17, 0x4

    goto :goto_f

    :cond_14
    const/16 v17, 0x2

    :goto_f
    or-int v17, v4, v17

    goto :goto_10

    :cond_15
    move/from16 v17, v4

    :goto_10
    and-int/lit8 v18, v4, 0x30

    move-object/from16 v10, p11

    if-nez v18, :cond_17

    invoke-virtual {v13, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_16

    move v12, v14

    :cond_16
    or-int v17, v17, v12

    :cond_17
    and-int/lit16 v12, v4, 0x180

    if-nez v12, :cond_19

    move-object/from16 v12, p12

    invoke-virtual {v13, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_18

    move/from16 v15, v16

    :cond_18
    or-int v17, v17, v15

    :goto_11
    move/from16 v14, v17

    goto :goto_12

    :cond_19
    move-object/from16 v12, p12

    goto :goto_11

    :goto_12
    const v15, 0x12492493

    and-int/2addr v15, v7

    const v0, 0x12492492

    if-ne v15, v0, :cond_1b

    and-int/lit16 v0, v14, 0x93

    const/16 v15, 0x92

    if-ne v0, v15, :cond_1b

    invoke-virtual {v13}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_1a

    goto :goto_13

    .line 2
    :cond_1a
    invoke-virtual {v13}, Lz0/q;->I()V

    goto/16 :goto_22

    .line 3
    :cond_1b
    :goto_13
    invoke-static {v13}, LRb/I;->d(Lz0/n;)Z

    move-result v0

    const/high16 v15, 0x3f800000    # 1.0f

    move/from16 p13, v0

    .line 4
    invoke-static {v2, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v0

    .line 5
    sget-object v15, LO0/c$a;->k:LO0/e$b;

    .line 6
    sget-object v2, LS/e;->a:LS/e$k;

    const/16 v3, 0x30

    .line 7
    invoke-static {v2, v15, v13, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v3

    .line 8
    iget-wide v4, v13, Lz0/q;->T:J

    .line 9
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 10
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v5

    .line 11
    invoke-static {v0, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 12
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 14
    invoke-virtual {v13}, Lz0/q;->G()V

    move/from16 v17, v4

    .line 15
    iget-boolean v4, v13, Lz0/q;->S:Z

    if-eqz v4, :cond_1c

    .line 16
    invoke-virtual {v13, v15}, Lz0/q;->H(Loi/a;)V

    goto :goto_14

    .line 17
    :cond_1c
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 18
    :goto_14
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 19
    invoke-static {v3, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 20
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 21
    invoke-static {v5, v3, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 23
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 24
    invoke-static {v13, v5, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 25
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 26
    invoke-static {v13, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    move/from16 v17, v14

    .line 27
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 28
    invoke-static {v0, v14, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 29
    const-string v24, "invalid weight; must be greater than zero"

    const-wide/16 v25, 0x0

    const v27, 0x7f7fffff    # Float.MAX_VALUE

    sget-object v0, LO0/i$a;->a:LO0/i$a;

    if-eqz p4, :cond_20

    const v1, 0x4098db6

    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    .line 30
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 31
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 32
    check-cast v1, Lbc/l;

    .line 33
    iget v1, v1, Lbc/l;->b:F

    .line 34
    invoke-static {v0, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v1

    .line 35
    sget-object v6, LO0/c$a;->j:LO0/e$b;

    const/4 v8, 0x0

    .line 36
    invoke-static {v2, v6, v13, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v2

    .line 37
    iget-wide v8, v13, Lz0/q;->T:J

    .line 38
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    .line 39
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v8

    .line 40
    invoke-static {v1, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 41
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 42
    iget-boolean v9, v13, Lz0/q;->S:Z

    if-eqz v9, :cond_1d

    .line 43
    invoke-virtual {v13, v15}, Lz0/q;->H(Loi/a;)V

    goto :goto_15

    .line 44
    :cond_1d
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 45
    :goto_15
    invoke-static {v2, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 46
    invoke-static {v8, v3, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 47
    invoke-static {v6, v13, v10, v13, v5}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 48
    invoke-static {v1, v14, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/high16 v1, 0x3f800000    # 1.0f

    float-to-double v8, v1

    cmpl-double v2, v8, v25

    if-lez v2, :cond_1e

    goto :goto_16

    .line 49
    :cond_1e
    invoke-static/range {v24 .. v24}, LT/a;->a(Ljava/lang/String;)V

    .line 50
    :goto_16
    new-instance v2, LS/x0;

    cmpl-float v6, v1, v27

    if-lez v6, :cond_1f

    move/from16 v8, v27

    :goto_17
    const/4 v6, 0x1

    goto :goto_18

    :cond_1f
    move v8, v1

    goto :goto_17

    :goto_18
    invoke-direct {v2, v8, v6}, LS/x0;-><init>(FZ)V

    .line 51
    invoke-static {v2, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    const v2, 0x7f080680

    const/16 v6, 0x36

    .line 52
    invoke-static {v2, v13, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    move-result-object v8

    const v2, 0x7f140558

    .line 53
    invoke-static {v13, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v9

    .line 54
    invoke-static {v13}, LRb/a;->e(Lz0/n;)J

    move-result-wide v11

    move-object v2, v15

    const/4 v15, 0x4

    move-object v6, v10

    const/4 v10, 0x0

    move-object/from16 v16, v14

    const/4 v14, 0x0

    move-object/from16 v31, v6

    move-object/from16 v32, v16

    move-object v6, v2

    move/from16 v2, v17

    .line 55
    invoke-static/range {v8 .. v15}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    const/4 v8, 0x1

    .line 56
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    const/4 v8, 0x0

    .line 57
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    goto :goto_19

    :cond_20
    move-object/from16 v31, v10

    move-object/from16 v32, v14

    move-object v6, v15

    move/from16 v2, v17

    const/high16 v1, 0x3f800000    # 1.0f

    const v8, 0x4102c4c

    .line 58
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 59
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 60
    invoke-virtual {v13, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v8

    .line 61
    check-cast v8, Lbc/l;

    .line 62
    iget v8, v8, Lbc/l;->b:F

    .line 63
    invoke-static {v0, v8}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v8

    invoke-static {v8, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    const/4 v8, 0x0

    .line 64
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 65
    :goto_19
    sget v8, LVb/p;->a:F

    invoke-static {v0, v8}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v9

    const/4 v10, 0x0

    const/4 v11, 0x1

    .line 66
    invoke-static {v9, v10, v8, v11}, LS/f1;->t(LO0/i;FFI)LO0/i;

    move-result-object v8

    .line 67
    sget-object v9, LRb/n;->f:Lz0/E1;

    .line 68
    invoke-virtual {v13, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v9

    .line 69
    check-cast v9, Lbc/f;

    .line 70
    iget-object v12, v9, Lbc/f;->h:La0/g;

    shr-int/lit8 v9, v7, 0x3

    and-int/lit8 v9, v9, 0x70

    const/4 v10, 0x6

    or-int/2addr v9, v10

    and-int/lit16 v11, v7, 0x1c00

    or-int/2addr v9, v11

    const/high16 v11, 0x1c00000

    and-int/2addr v11, v7

    or-int v21, v9, v11

    shr-int/lit8 v9, v7, 0x12

    and-int/lit8 v22, v9, 0xe

    const/16 v17, 0x0

    const/16 v19, 0x0

    move v9, v10

    const/4 v10, 0x0

    move-object/from16 v20, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v23, 0xb64

    move/from16 v11, p3

    move/from16 v18, p6

    move-object/from16 v15, p7

    move/from16 v28, v7

    move v7, v9

    move-object/from16 v9, p2

    .line 71
    invoke-static/range {v8 .. v23}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move-object/from16 v13, v20

    .line 72
    sget v8, LVb/p;->b:F

    invoke-static {v0, v8}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v8

    invoke-static {v8, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    float-to-double v8, v1

    cmpl-double v8, v8, v25

    if-lez v8, :cond_21

    goto :goto_1a

    .line 73
    :cond_21
    invoke-static/range {v24 .. v24}, LT/a;->a(Ljava/lang/String;)V

    .line 74
    :goto_1a
    new-instance v8, LS/x0;

    cmpl-float v9, v1, v27

    if-lez v9, :cond_22

    move/from16 v15, v27

    :goto_1b
    const/4 v11, 0x1

    goto :goto_1c

    :cond_22
    move v15, v1

    goto :goto_1b

    :goto_1c
    invoke-direct {v8, v15, v11}, LS/x0;-><init>(FZ)V

    .line 75
    sget-object v1, LS/e;->e:LS/e$c;

    .line 76
    sget-object v9, LO0/c$a;->m:LO0/e$a;

    .line 77
    invoke-static {v1, v9, v13, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v1

    .line 78
    iget-wide v9, v13, Lz0/q;->T:J

    .line 79
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    .line 80
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v10

    .line 81
    invoke-static {v8, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v8

    .line 82
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 83
    iget-boolean v11, v13, Lz0/q;->S:Z

    if-eqz v11, :cond_23

    .line 84
    invoke-virtual {v13, v6}, Lz0/q;->H(Loi/a;)V

    goto :goto_1d

    .line 85
    :cond_23
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 86
    :goto_1d
    invoke-static {v1, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 87
    invoke-static {v10, v3, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v6, v31

    .line 88
    invoke-static {v9, v13, v6, v13, v5}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    move-object/from16 v1, v32

    .line 89
    invoke-static {v8, v1, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v1, 0x23995c7d

    .line 90
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    const-wide/16 v3, 0x0

    if-eqz p8, :cond_24

    .line 91
    invoke-static/range {p8 .. p8}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_25

    :cond_24
    move v5, v7

    move/from16 v1, v28

    goto :goto_1e

    .line 92
    :cond_25
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 93
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 94
    check-cast v1, Lbc/g;

    .line 95
    iget-object v1, v1, Lbc/g;->B:Lg8/a;

    .line 96
    invoke-virtual {v1, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v26

    const/4 v11, 0x1

    .line 97
    invoke-static {v3, v4, v13, v11}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v8

    shr-int/lit8 v1, v28, 0x18

    and-int/lit8 v1, v1, 0xe

    const/16 v24, 0x0

    const/16 v25, 0x0

    move v5, v7

    const/4 v7, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    move-object/from16 v20, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v27, v20

    const-wide/16 v19, 0x0

    const/16 v21, 0x2

    const/16 v22, 0x0

    const/16 v23, 0x1

    const/16 v29, 0x6180

    const v30, 0x1affa

    move/from16 v6, v28

    move/from16 v28, v1

    move v1, v6

    move-object/from16 v6, p8

    .line 98
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v13, v27

    :goto_1e
    const/4 v8, 0x0

    .line 99
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 100
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 101
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v7

    .line 102
    check-cast v7, Lbc/g;

    .line 103
    iget-object v7, v7, Lbc/g;->u:Lg8/a;

    .line 104
    invoke-virtual {v7, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v10

    move-object/from16 v20, v13

    .line 105
    invoke-static/range {v20 .. v20}, LRb/a;->f(Lz0/n;)J

    move-result-wide v13

    .line 106
    invoke-static/range {v20 .. v20}, LRb/a;->d(Lz0/n;)J

    move-result-wide v17

    .line 107
    invoke-static/range {v20 .. v20}, LRb/a;->e(Lz0/n;)J

    move-result-wide v15

    shl-int/lit8 v7, v1, 0x3

    and-int/lit8 v7, v7, 0x70

    or-int/lit16 v7, v7, 0xc00

    shl-int/lit8 v8, v1, 0xc

    const/high16 v9, 0x70000000

    and-int/2addr v8, v9

    or-int v23, v7, v8

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/4 v12, 0x0

    const/16 v24, 0x511

    move-object/from16 v9, p0

    move-object/from16 v22, v20

    move/from16 v20, p5

    .line 108
    invoke-static/range {v8 .. v24}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    move-object/from16 v13, v22

    const v7, 0x2399bbab

    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    if-eqz p9, :cond_27

    .line 109
    invoke-static/range {p9 .. p9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_26

    goto :goto_1f

    .line 110
    :cond_26
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v6

    .line 111
    check-cast v6, Lbc/g;

    .line 112
    iget-object v6, v6, Lbc/g;->w:Lg8/a;

    .line 113
    invoke-virtual {v6, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v26

    const/4 v11, 0x1

    .line 114
    invoke-static {v3, v4, v13, v11}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v8

    shr-int/lit8 v1, v1, 0x1b

    and-int/lit8 v28, v1, 0xe

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/4 v7, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    move-object/from16 v20, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v27, v20

    const-wide/16 v19, 0x0

    const/16 v21, 0x2

    const/16 v22, 0x0

    const/16 v23, 0x2

    const/16 v29, 0x6180

    const v30, 0x1affa

    move-object/from16 v6, p9

    .line 115
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v13, v27

    :cond_27
    :goto_1f
    const/4 v8, 0x0

    .line 116
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    const v1, 0x2399e90c

    .line 117
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    if-eqz p10, :cond_28

    if-eqz p13, :cond_28

    .line 118
    sget v20, LVb/p;->d:F

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v19, 0x0

    const/16 v23, 0xd

    move-object/from16 v18, v0

    invoke-static/range {v18 .. v23}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v10

    move-object/from16 v1, p10

    .line 119
    iget-object v3, v1, LSb/i5;->a:Lz0/A0;

    .line 120
    invoke-virtual {v3}, Lz0/q1;->p()I

    move-result v8

    .line 121
    iget-object v3, v1, LSb/i5;->b:Lz0/z0;

    .line 122
    invoke-virtual {v3}, Lz0/p1;->a()F

    move-result v11

    and-int/lit8 v3, v2, 0x70

    or-int/lit16 v3, v3, 0x180

    const v4, 0xe000

    shl-int/2addr v2, v5

    and-int/2addr v2, v4

    or-int v14, v3, v2

    const/4 v15, 0x0

    move-object/from16 v9, p11

    move-object/from16 v12, p12

    .line 123
    invoke-static/range {v8 .. v15}, LVb/o;->d(ILoi/a;LO0/i;FLoi/a;Lz0/n;II)V

    :goto_20
    const/4 v8, 0x0

    goto :goto_21

    :cond_28
    move-object/from16 v1, p10

    goto :goto_20

    .line 124
    :goto_21
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    const/4 v11, 0x1

    .line 125
    invoke-virtual {v13, v11}, Lz0/q;->Y(Z)V

    .line 126
    sget v2, LVb/p;->c:F

    invoke-static {v0, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v0

    invoke-static {v0, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 127
    invoke-virtual {v13, v11}, Lz0/q;->Y(Z)V

    .line 128
    :goto_22
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_29

    move-object v2, v0

    new-instance v0, LVb/j;

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move/from16 v14, p14

    move/from16 v15, p15

    move-object v11, v1

    move-object/from16 v33, v2

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v15}, LVb/j;-><init>(Ljava/lang/String;LO0/i;Ljava/lang/String;FZZILV0/y;Ljava/lang/String;Ljava/lang/String;LSb/i5;Loi/a;Loi/a;II)V

    move-object/from16 v2, v33

    .line 129
    iput-object v0, v2, Lz0/S0;->d:Loi/p;

    :cond_29
    return-void
.end method

.method public static final b(LO0/i;ZLoi/a;Lz0/n;II)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v4, p4

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    const/4 v2, 0x2

    .line 7
    const v3, 0x7888f5b6    # 2.2223E34f

    .line 8
    .line 9
    .line 10
    move-object/from16 v5, p3

    .line 11
    .line 12
    invoke-interface {v5, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v13

    .line 16
    and-int/lit8 v3, v4, 0x6

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    move v3, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v3, v2

    .line 29
    :goto_0
    or-int/2addr v3, v4

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v4

    .line 32
    :goto_1
    and-int/lit8 v5, p5, 0x2

    .line 33
    .line 34
    if-eqz v5, :cond_3

    .line 35
    .line 36
    or-int/lit8 v3, v3, 0x30

    .line 37
    .line 38
    :cond_2
    move/from16 v6, p1

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v6, v4, 0x30

    .line 42
    .line 43
    if-nez v6, :cond_2

    .line 44
    .line 45
    move/from16 v6, p1

    .line 46
    .line 47
    invoke-virtual {v13, v6}, Lz0/q;->c(Z)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_4

    .line 52
    .line 53
    const/16 v7, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v7, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v3, v7

    .line 59
    :goto_3
    and-int/lit8 v0, p5, 0x4

    .line 60
    .line 61
    if-eqz v0, :cond_6

    .line 62
    .line 63
    or-int/lit16 v3, v3, 0x180

    .line 64
    .line 65
    :cond_5
    move-object/from16 v7, p2

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v7, v4, 0x180

    .line 69
    .line 70
    if-nez v7, :cond_5

    .line 71
    .line 72
    move-object/from16 v7, p2

    .line 73
    .line 74
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_7

    .line 79
    .line 80
    const/16 v8, 0x100

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v8, 0x80

    .line 84
    .line 85
    :goto_4
    or-int/2addr v3, v8

    .line 86
    :goto_5
    and-int/lit16 v8, v3, 0x93

    .line 87
    .line 88
    const/16 v9, 0x92

    .line 89
    .line 90
    if-ne v8, v9, :cond_9

    .line 91
    .line 92
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-nez v8, :cond_8

    .line 97
    .line 98
    goto :goto_6

    .line 99
    :cond_8
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 100
    .line 101
    .line 102
    move v2, v6

    .line 103
    move-object v3, v7

    .line 104
    goto/16 :goto_a

    .line 105
    .line 106
    :cond_9
    :goto_6
    const/4 v15, 0x1

    .line 107
    if-eqz v5, :cond_a

    .line 108
    .line 109
    move/from16 v16, v15

    .line 110
    .line 111
    goto :goto_7

    .line 112
    :cond_a
    move/from16 v16, v6

    .line 113
    .line 114
    :goto_7
    const/4 v5, 0x0

    .line 115
    if-eqz v0, :cond_c

    .line 116
    .line 117
    const v0, -0x69ccc5fe

    .line 118
    .line 119
    .line 120
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 128
    .line 129
    if-ne v0, v6, :cond_b

    .line 130
    .line 131
    new-instance v0, LRb/j;

    .line 132
    .line 133
    invoke-direct {v0, v2}, LRb/j;-><init>(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_b
    check-cast v0, Loi/a;

    .line 140
    .line 141
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 142
    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_c
    move-object v0, v7

    .line 146
    :goto_8
    invoke-static {v13}, LRb/a;->f(Lz0/n;)J

    .line 147
    .line 148
    .line 149
    move-result-wide v7

    .line 150
    const v2, -0x69ccbdf5

    .line 151
    .line 152
    .line 153
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    .line 154
    .line 155
    .line 156
    if-eqz v16, :cond_d

    .line 157
    .line 158
    move-wide v9, v7

    .line 159
    goto :goto_9

    .line 160
    :cond_d
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 161
    .line 162
    invoke-virtual {v13, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    check-cast v2, Lbc/a;

    .line 167
    .line 168
    iget-wide v9, v2, Lbc/a;->C:J

    .line 169
    .line 170
    :goto_9
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 171
    .line 172
    .line 173
    sget v2, LVb/p;->e:F

    .line 174
    .line 175
    invoke-static {v1, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    sget-object v17, La0/h;->a:La0/g;

    .line 180
    .line 181
    sget-object v5, Lw0/C;->a:LS/T0;

    .line 182
    .line 183
    const v5, 0x3dcccccd    # 0.1f

    .line 184
    .line 185
    .line 186
    invoke-static {v7, v8, v5}, LV0/y;->b(JF)J

    .line 187
    .line 188
    .line 189
    move-result-wide v11

    .line 190
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 191
    .line 192
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v14

    .line 196
    check-cast v14, Lbc/a;

    .line 197
    .line 198
    move-object/from16 p1, v0

    .line 199
    .line 200
    iget-wide v0, v14, Lbc/a;->C:J

    .line 201
    .line 202
    invoke-static {v0, v1, v5}, LV0/y;->b(JF)J

    .line 203
    .line 204
    .line 205
    move-result-wide v0

    .line 206
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    check-cast v5, Lbc/a;

    .line 211
    .line 212
    iget-wide v5, v5, Lbc/a;->C:J

    .line 213
    .line 214
    const/4 v14, 0x0

    .line 215
    move-wide/from16 v18, v9

    .line 216
    .line 217
    move-wide v9, v0

    .line 218
    move-wide/from16 v0, v18

    .line 219
    .line 220
    move-wide/from16 v18, v11

    .line 221
    .line 222
    move-wide v11, v5

    .line 223
    move-wide/from16 v5, v18

    .line 224
    .line 225
    invoke-static/range {v5 .. v14}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    int-to-float v5, v15

    .line 230
    new-instance v12, LS/T0;

    .line 231
    .line 232
    invoke-direct {v12, v5, v5, v5, v5}, LS/T0;-><init>(FFFF)V

    .line 233
    .line 234
    .line 235
    new-instance v5, LVb/o$a;

    .line 236
    .line 237
    invoke-direct {v5, v0, v1}, LVb/o$a;-><init>(J)V

    .line 238
    .line 239
    .line 240
    const v0, -0x4e7ae65a

    .line 241
    .line 242
    .line 243
    invoke-static {v0, v15, v5, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 244
    .line 245
    .line 246
    move-result-object v14

    .line 247
    shr-int/lit8 v0, v3, 0x6

    .line 248
    .line 249
    and-int/lit8 v0, v0, 0xe

    .line 250
    .line 251
    const/high16 v1, 0x30c00000

    .line 252
    .line 253
    or-int/2addr v0, v1

    .line 254
    shl-int/lit8 v1, v3, 0x3

    .line 255
    .line 256
    and-int/lit16 v1, v1, 0x380

    .line 257
    .line 258
    or-int/2addr v0, v1

    .line 259
    const/4 v11, 0x0

    .line 260
    move-object v15, v13

    .line 261
    const/4 v13, 0x0

    .line 262
    const/4 v10, 0x0

    .line 263
    move-object/from16 v8, v17

    .line 264
    .line 265
    const/16 v17, 0x160

    .line 266
    .line 267
    move-object/from16 v5, p1

    .line 268
    .line 269
    move-object v6, v2

    .line 270
    move/from16 v7, v16

    .line 271
    .line 272
    move/from16 v16, v0

    .line 273
    .line 274
    invoke-static/range {v5 .. v17}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 275
    .line 276
    .line 277
    move-object v13, v15

    .line 278
    move-object v3, v5

    .line 279
    move v2, v7

    .line 280
    :goto_a
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    if-eqz v6, :cond_e

    .line 285
    .line 286
    new-instance v0, LVb/n;

    .line 287
    .line 288
    move-object/from16 v1, p0

    .line 289
    .line 290
    move/from16 v5, p5

    .line 291
    .line 292
    invoke-direct/range {v0 .. v5}, LVb/n;-><init>(LO0/i;ZLoi/a;II)V

    .line 293
    .line 294
    .line 295
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 296
    .line 297
    :cond_e
    return-void
.end method

.method public static final c(LO0/i;Ljava/lang/String;Loi/a;LH0/h;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v0, p3

    .line 8
    .line 9
    move/from16 v10, p5

    .line 10
    .line 11
    const v4, -0x57752f8c

    .line 12
    .line 13
    .line 14
    move-object/from16 v5, p4

    .line 15
    .line 16
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v11

    .line 20
    and-int/lit8 v4, v10, 0x6

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v4, 0x2

    .line 33
    :goto_0
    or-int/2addr v4, v10

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v4, v10

    .line 36
    :goto_1
    and-int/lit8 v5, v10, 0x30

    .line 37
    .line 38
    if-nez v5, :cond_3

    .line 39
    .line 40
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v4, v5

    .line 52
    :cond_3
    and-int/lit16 v5, v10, 0x180

    .line 53
    .line 54
    if-nez v5, :cond_5

    .line 55
    .line 56
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_4

    .line 61
    .line 62
    const/16 v5, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v5, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v4, v5

    .line 68
    :cond_5
    and-int/lit16 v5, v10, 0xc00

    .line 69
    .line 70
    if-nez v5, :cond_7

    .line 71
    .line 72
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_6

    .line 77
    .line 78
    const/16 v5, 0x800

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v5, 0x400

    .line 82
    .line 83
    :goto_4
    or-int/2addr v4, v5

    .line 84
    :cond_7
    move v13, v4

    .line 85
    and-int/lit16 v4, v13, 0x493

    .line 86
    .line 87
    const/16 v5, 0x492

    .line 88
    .line 89
    if-ne v4, v5, :cond_9

    .line 90
    .line 91
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_8

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_8
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_9

    .line 102
    .line 103
    :cond_9
    :goto_5
    invoke-static {v11}, LRb/a;->f(Lz0/n;)J

    .line 104
    .line 105
    .line 106
    move-result-wide v14

    .line 107
    const v4, -0x2f07e60a

    .line 108
    .line 109
    .line 110
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 111
    .line 112
    .line 113
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 114
    .line 115
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 116
    .line 117
    const/4 v5, 0x0

    .line 118
    if-eqz p2, :cond_b

    .line 119
    .line 120
    const v6, -0x2f07d88a

    .line 121
    .line 122
    .line 123
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    if-ne v6, v4, :cond_a

    .line 131
    .line 132
    invoke-static {v11}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    :cond_a
    check-cast v6, LQ/k;

    .line 137
    .line 138
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 139
    .line 140
    .line 141
    new-instance v7, Lw1/l;

    .line 142
    .line 143
    invoke-direct {v7, v5}, Lw1/l;-><init>(I)V

    .line 144
    .line 145
    .line 146
    move v8, v5

    .line 147
    const/4 v5, 0x0

    .line 148
    move-object v9, v4

    .line 149
    move-object v4, v6

    .line 150
    const/4 v6, 0x0

    .line 151
    move-object/from16 v16, v9

    .line 152
    .line 153
    const/16 v9, 0xc

    .line 154
    .line 155
    move v12, v8

    .line 156
    move-object/from16 v17, v16

    .line 157
    .line 158
    move-object/from16 v8, p2

    .line 159
    .line 160
    invoke-static/range {v3 .. v9}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    goto :goto_6

    .line 165
    :cond_b
    move-object/from16 v17, v4

    .line 166
    .line 167
    move v12, v5

    .line 168
    move-object v4, v3

    .line 169
    :goto_6
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 170
    .line 171
    .line 172
    sget v5, LVb/p;->e:F

    .line 173
    .line 174
    invoke-static {v1, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    sget-object v6, La0/h;->a:La0/g;

    .line 179
    .line 180
    invoke-static {v5, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    const v6, 0x3dcccccd    # 0.1f

    .line 185
    .line 186
    .line 187
    invoke-static {v14, v15, v6}, LV0/y;->b(JF)J

    .line 188
    .line 189
    .line 190
    move-result-wide v6

    .line 191
    sget-object v8, LV0/a0;->a:LV0/a0$a;

    .line 192
    .line 193
    invoke-static {v5, v6, v7, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    invoke-interface {v5, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 202
    .line 203
    invoke-static {v5, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    iget-wide v6, v11, Lz0/q;->T:J

    .line 208
    .line 209
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    invoke-static {v4, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 222
    .line 223
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 227
    .line 228
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 229
    .line 230
    .line 231
    iget-boolean v9, v11, Lz0/q;->S:Z

    .line 232
    .line 233
    if-eqz v9, :cond_c

    .line 234
    .line 235
    invoke-virtual {v11, v8}, Lz0/q;->H(Loi/a;)V

    .line 236
    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_c
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 240
    .line 241
    .line 242
    :goto_7
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 243
    .line 244
    invoke-static {v5, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 245
    .line 246
    .line 247
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 248
    .line 249
    invoke-static {v7, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 250
    .line 251
    .line 252
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 257
    .line 258
    invoke-static {v11, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 259
    .line 260
    .line 261
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 262
    .line 263
    invoke-static {v11, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 264
    .line 265
    .line 266
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 267
    .line 268
    invoke-static {v4, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 269
    .line 270
    .line 271
    sget v4, LVb/p;->g:F

    .line 272
    .line 273
    invoke-static {v3, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    const v4, -0x45ee5ece

    .line 278
    .line 279
    .line 280
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 281
    .line 282
    .line 283
    and-int/lit8 v4, v13, 0x70

    .line 284
    .line 285
    const/4 v5, 0x1

    .line 286
    const/16 v6, 0x20

    .line 287
    .line 288
    if-ne v4, v6, :cond_d

    .line 289
    .line 290
    move v4, v5

    .line 291
    goto :goto_8

    .line 292
    :cond_d
    move v4, v12

    .line 293
    :goto_8
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v6

    .line 297
    if-nez v4, :cond_e

    .line 298
    .line 299
    move-object/from16 v9, v17

    .line 300
    .line 301
    if-ne v6, v9, :cond_f

    .line 302
    .line 303
    :cond_e
    new-instance v6, LCk/i0;

    .line 304
    .line 305
    const/4 v4, 0x1

    .line 306
    invoke-direct {v6, v2, v4}, LCk/i0;-><init>(Ljava/lang/Object;I)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    :cond_f
    check-cast v6, Loi/l;

    .line 313
    .line 314
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 315
    .line 316
    .line 317
    invoke-static {v3, v12, v6}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    shr-int/lit8 v4, v13, 0x6

    .line 322
    .line 323
    and-int/lit8 v4, v4, 0x70

    .line 324
    .line 325
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    invoke-virtual {v0, v3, v11, v4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 333
    .line 334
    .line 335
    :goto_9
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    if-eqz v6, :cond_10

    .line 340
    .line 341
    new-instance v0, LVb/m;

    .line 342
    .line 343
    move-object/from16 v3, p2

    .line 344
    .line 345
    move-object/from16 v4, p3

    .line 346
    .line 347
    move v5, v10

    .line 348
    invoke-direct/range {v0 .. v5}, LVb/m;-><init>(LO0/i;Ljava/lang/String;Loi/a;LH0/h;I)V

    .line 349
    .line 350
    .line 351
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 352
    .line 353
    :cond_10
    return-void
.end method

.method public static final d(ILoi/a;LO0/i;FLoi/a;Lz0/n;II)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "F",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    move/from16 v6, p6

    .line 8
    .line 9
    const-string v0, "onClick"

    .line 10
    .line 11
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v0, 0x6f48d10b

    .line 15
    .line 16
    .line 17
    move-object/from16 v3, p5

    .line 18
    .line 19
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    and-int/lit8 v0, v6, 0x6

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    const/4 v7, 0x2

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v5, v1}, Lz0/q;->e(I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    move v0, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v0, v7

    .line 38
    :goto_0
    or-int/2addr v0, v6

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v0, v6

    .line 41
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 42
    .line 43
    if-nez v8, :cond_3

    .line 44
    .line 45
    invoke-virtual {v5, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-eqz v8, :cond_2

    .line 50
    .line 51
    const/16 v8, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v8, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v8

    .line 57
    :cond_3
    and-int/lit8 v8, p7, 0x4

    .line 58
    .line 59
    if-eqz v8, :cond_5

    .line 60
    .line 61
    or-int/lit16 v0, v0, 0x180

    .line 62
    .line 63
    :cond_4
    move-object/from16 v9, p2

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_5
    and-int/lit16 v9, v6, 0x180

    .line 67
    .line 68
    if-nez v9, :cond_4

    .line 69
    .line 70
    move-object/from16 v9, p2

    .line 71
    .line 72
    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    if-eqz v10, :cond_6

    .line 77
    .line 78
    const/16 v10, 0x100

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_6
    const/16 v10, 0x80

    .line 82
    .line 83
    :goto_3
    or-int/2addr v0, v10

    .line 84
    :goto_4
    and-int/lit16 v10, v6, 0xc00

    .line 85
    .line 86
    if-nez v10, :cond_8

    .line 87
    .line 88
    invoke-virtual {v5, v4}, Lz0/q;->d(F)Z

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    if-eqz v10, :cond_7

    .line 93
    .line 94
    const/16 v10, 0x800

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_7
    const/16 v10, 0x400

    .line 98
    .line 99
    :goto_5
    or-int/2addr v0, v10

    .line 100
    :cond_8
    and-int/lit16 v10, v6, 0x6000

    .line 101
    .line 102
    if-nez v10, :cond_a

    .line 103
    .line 104
    move-object/from16 v10, p4

    .line 105
    .line 106
    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v11

    .line 110
    if-eqz v11, :cond_9

    .line 111
    .line 112
    const/16 v11, 0x4000

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_9
    const/16 v11, 0x2000

    .line 116
    .line 117
    :goto_6
    or-int/2addr v0, v11

    .line 118
    goto :goto_7

    .line 119
    :cond_a
    move-object/from16 v10, p4

    .line 120
    .line 121
    :goto_7
    and-int/lit16 v11, v0, 0x2493

    .line 122
    .line 123
    const/16 v12, 0x2492

    .line 124
    .line 125
    if-ne v11, v12, :cond_c

    .line 126
    .line 127
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 128
    .line 129
    .line 130
    move-result v11

    .line 131
    if-nez v11, :cond_b

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_b
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 135
    .line 136
    .line 137
    move-object v8, v5

    .line 138
    move-object v3, v9

    .line 139
    goto/16 :goto_10

    .line 140
    .line 141
    :cond_c
    :goto_8
    invoke-virtual {v5}, Lz0/q;->z0()V

    .line 142
    .line 143
    .line 144
    and-int/lit8 v11, v6, 0x1

    .line 145
    .line 146
    move v12, v0

    .line 147
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 148
    .line 149
    if-eqz v11, :cond_e

    .line 150
    .line 151
    invoke-virtual {v5}, Lz0/q;->g0()Z

    .line 152
    .line 153
    .line 154
    move-result v11

    .line 155
    if-eqz v11, :cond_d

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_d
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 159
    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_e
    :goto_9
    if-eqz v8, :cond_f

    .line 163
    .line 164
    move-object v9, v0

    .line 165
    :cond_f
    :goto_a
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 166
    .line 167
    .line 168
    const/4 v8, 0x6

    .line 169
    const/4 v11, 0x1

    .line 170
    const/4 v13, 0x0

    .line 171
    const v14, 0x7f140acc

    .line 172
    .line 173
    .line 174
    const/4 v15, 0x3

    .line 175
    if-eqz v1, :cond_18

    .line 176
    .line 177
    if-eq v1, v11, :cond_17

    .line 178
    .line 179
    if-eq v1, v7, :cond_15

    .line 180
    .line 181
    if-eq v1, v15, :cond_14

    .line 182
    .line 183
    if-eq v1, v3, :cond_13

    .line 184
    .line 185
    if-eq v1, v8, :cond_12

    .line 186
    .line 187
    const/16 v3, 0x8

    .line 188
    .line 189
    if-eq v1, v3, :cond_11

    .line 190
    .line 191
    const/16 v3, 0x9

    .line 192
    .line 193
    if-eq v1, v3, :cond_10

    .line 194
    .line 195
    sget-object v3, LVb/u;->a:LVb/u;

    .line 196
    .line 197
    move/from16 p2, v8

    .line 198
    .line 199
    goto :goto_b

    .line 200
    :cond_10
    new-instance v3, LVb/w;

    .line 201
    .line 202
    const v7, 0x7f0804c3

    .line 203
    .line 204
    .line 205
    move/from16 p2, v8

    .line 206
    .line 207
    const v8, 0x7f140480

    .line 208
    .line 209
    .line 210
    invoke-direct {v3, v7, v8, v13}, LVb/w;-><init>(IIZ)V

    .line 211
    .line 212
    .line 213
    goto :goto_b

    .line 214
    :cond_11
    move/from16 p2, v8

    .line 215
    .line 216
    new-instance v3, LVb/w;

    .line 217
    .line 218
    const v7, 0x7f0804c4

    .line 219
    .line 220
    .line 221
    invoke-direct {v3, v7, v14, v13}, LVb/w;-><init>(IIZ)V

    .line 222
    .line 223
    .line 224
    goto :goto_b

    .line 225
    :cond_12
    move/from16 p2, v8

    .line 226
    .line 227
    sget-object v3, LVb/t;->a:LVb/t;

    .line 228
    .line 229
    goto :goto_b

    .line 230
    :cond_13
    move/from16 p2, v8

    .line 231
    .line 232
    sget-object v3, LVb/v;->a:LVb/v;

    .line 233
    .line 234
    goto :goto_b

    .line 235
    :cond_14
    move/from16 p2, v8

    .line 236
    .line 237
    new-instance v3, LVb/w;

    .line 238
    .line 239
    const v7, 0x7f0805ea

    .line 240
    .line 241
    .line 242
    const v8, 0x7f14059d

    .line 243
    .line 244
    .line 245
    invoke-direct {v3, v7, v8, v11}, LVb/w;-><init>(IIZ)V

    .line 246
    .line 247
    .line 248
    goto :goto_b

    .line 249
    :cond_15
    move/from16 p2, v8

    .line 250
    .line 251
    const/4 v3, 0x0

    .line 252
    cmpl-float v7, v4, v3

    .line 253
    .line 254
    if-ltz v7, :cond_16

    .line 255
    .line 256
    new-instance v7, LVb/s;

    .line 257
    .line 258
    const/high16 v8, 0x3f800000    # 1.0f

    .line 259
    .line 260
    invoke-static {v4, v3, v8}, Lui/j;->g(FFF)F

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    invoke-direct {v7, v3}, LVb/s;-><init>(F)V

    .line 265
    .line 266
    .line 267
    move-object v3, v7

    .line 268
    goto :goto_b

    .line 269
    :cond_16
    sget-object v3, LVb/v;->a:LVb/v;

    .line 270
    .line 271
    goto :goto_b

    .line 272
    :cond_17
    move/from16 p2, v8

    .line 273
    .line 274
    new-instance v3, LVb/w;

    .line 275
    .line 276
    const v7, 0x7f0805e9

    .line 277
    .line 278
    .line 279
    const v8, 0x7f14046d

    .line 280
    .line 281
    .line 282
    invoke-direct {v3, v7, v8, v11}, LVb/w;-><init>(IIZ)V

    .line 283
    .line 284
    .line 285
    goto :goto_b

    .line 286
    :cond_18
    move/from16 p2, v8

    .line 287
    .line 288
    sget-object v3, LVb/r;->a:LVb/r;

    .line 289
    .line 290
    :goto_b
    instance-of v7, v3, LVb/u;

    .line 291
    .line 292
    if-eqz v7, :cond_19

    .line 293
    .line 294
    const v0, 0x1eb3d012

    .line 295
    .line 296
    .line 297
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    if-eqz v8, :cond_21

    .line 308
    .line 309
    new-instance v0, LVb/k;

    .line 310
    .line 311
    move/from16 v7, p7

    .line 312
    .line 313
    move-object v3, v9

    .line 314
    move-object v5, v10

    .line 315
    invoke-direct/range {v0 .. v7}, LVb/k;-><init>(ILoi/a;LO0/i;FLoi/a;II)V

    .line 316
    .line 317
    .line 318
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 319
    .line 320
    return-void

    .line 321
    :cond_19
    move-object v1, v9

    .line 322
    instance-of v2, v3, LVb/r;

    .line 323
    .line 324
    if-eqz v2, :cond_1a

    .line 325
    .line 326
    const v0, 0x1eb4b1e9

    .line 327
    .line 328
    .line 329
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 330
    .line 331
    .line 332
    shr-int/lit8 v0, v12, 0x6

    .line 333
    .line 334
    and-int/lit8 v0, v0, 0xe

    .line 335
    .line 336
    shl-int/lit8 v2, v12, 0x3

    .line 337
    .line 338
    and-int/lit16 v2, v2, 0x380

    .line 339
    .line 340
    or-int v4, v0, v2

    .line 341
    .line 342
    move-object v8, v5

    .line 343
    const/4 v5, 0x2

    .line 344
    move-object v0, v1

    .line 345
    const/4 v1, 0x0

    .line 346
    move-object/from16 v2, p1

    .line 347
    .line 348
    move-object v3, v8

    .line 349
    invoke-static/range {v0 .. v5}, LVb/o;->b(LO0/i;ZLoi/a;Lz0/n;II)V

    .line 350
    .line 351
    .line 352
    move-object v1, v0

    .line 353
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_f

    .line 357
    .line 358
    :cond_1a
    move-object v8, v5

    .line 359
    instance-of v2, v3, LVb/t;

    .line 360
    .line 361
    if-eqz v2, :cond_1b

    .line 362
    .line 363
    const v0, 0x1eb6a58b

    .line 364
    .line 365
    .line 366
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 367
    .line 368
    .line 369
    shr-int/lit8 v0, v12, 0x6

    .line 370
    .line 371
    and-int/lit8 v0, v0, 0xe

    .line 372
    .line 373
    or-int/lit8 v5, v0, 0x30

    .line 374
    .line 375
    const/4 v2, 0x0

    .line 376
    const/4 v3, 0x0

    .line 377
    const/4 v6, 0x4

    .line 378
    move-object v4, v8

    .line 379
    invoke-static/range {v1 .. v6}, LVb/o;->b(LO0/i;ZLoi/a;Lz0/n;II)V

    .line 380
    .line 381
    .line 382
    move-object v15, v1

    .line 383
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 384
    .line 385
    .line 386
    :goto_c
    move-object v1, v15

    .line 387
    goto/16 :goto_f

    .line 388
    .line 389
    :cond_1b
    move-object v15, v1

    .line 390
    instance-of v1, v3, LVb/w;

    .line 391
    .line 392
    if-eqz v1, :cond_1f

    .line 393
    .line 394
    const v1, 0x1eb92013

    .line 395
    .line 396
    .line 397
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 398
    .line 399
    .line 400
    invoke-static {v8}, LRb/a;->f(Lz0/n;)J

    .line 401
    .line 402
    .line 403
    move-result-wide v9

    .line 404
    const v1, 0x328a2082

    .line 405
    .line 406
    .line 407
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 408
    .line 409
    .line 410
    move-object v7, v3

    .line 411
    check-cast v7, LVb/w;

    .line 412
    .line 413
    iget-boolean v1, v7, LVb/w;->c:Z

    .line 414
    .line 415
    if-eqz v1, :cond_1d

    .line 416
    .line 417
    const v1, 0x328a31d1

    .line 418
    .line 419
    .line 420
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 428
    .line 429
    if-ne v1, v2, :cond_1c

    .line 430
    .line 431
    invoke-static {v8}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    :cond_1c
    check-cast v1, LQ/k;

    .line 436
    .line 437
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 438
    .line 439
    .line 440
    new-instance v4, Lw1/l;

    .line 441
    .line 442
    invoke-direct {v4, v13}, Lw1/l;-><init>(I)V

    .line 443
    .line 444
    .line 445
    const/4 v2, 0x0

    .line 446
    const/4 v3, 0x0

    .line 447
    const/16 v6, 0xc

    .line 448
    .line 449
    move-object/from16 v5, p1

    .line 450
    .line 451
    invoke-static/range {v0 .. v6}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    goto :goto_d

    .line 456
    :cond_1d
    move-object v1, v0

    .line 457
    :goto_d
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 458
    .line 459
    .line 460
    sget v2, LVb/p;->e:F

    .line 461
    .line 462
    invoke-static {v15, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    sget-object v3, La0/h;->a:La0/g;

    .line 467
    .line 468
    invoke-static {v2, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    const v3, 0x3dcccccd    # 0.1f

    .line 473
    .line 474
    .line 475
    invoke-static {v9, v10, v3}, LV0/y;->b(JF)J

    .line 476
    .line 477
    .line 478
    move-result-wide v3

    .line 479
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 480
    .line 481
    invoke-static {v2, v3, v4, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    invoke-interface {v2, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 490
    .line 491
    invoke-static {v2, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    iget-wide v3, v8, Lz0/q;->T:J

    .line 496
    .line 497
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 498
    .line 499
    .line 500
    move-result v3

    .line 501
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 510
    .line 511
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 512
    .line 513
    .line 514
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 515
    .line 516
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 517
    .line 518
    .line 519
    iget-boolean v6, v8, Lz0/q;->S:Z

    .line 520
    .line 521
    if-eqz v6, :cond_1e

    .line 522
    .line 523
    invoke-virtual {v8, v5}, Lz0/q;->H(Loi/a;)V

    .line 524
    .line 525
    .line 526
    goto :goto_e

    .line 527
    :cond_1e
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 528
    .line 529
    .line 530
    :goto_e
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 531
    .line 532
    invoke-static {v2, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 533
    .line 534
    .line 535
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 536
    .line 537
    invoke-static {v4, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 538
    .line 539
    .line 540
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 545
    .line 546
    invoke-static {v8, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 547
    .line 548
    .line 549
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 550
    .line 551
    invoke-static {v8, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 552
    .line 553
    .line 554
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 555
    .line 556
    invoke-static {v1, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 557
    .line 558
    .line 559
    sget v1, LVb/p;->f:F

    .line 560
    .line 561
    invoke-static {v0, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    iget v0, v7, LVb/w;->a:I

    .line 566
    .line 567
    invoke-static {v0, v8, v13}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 568
    .line 569
    .line 570
    move-result-object v1

    .line 571
    iget v0, v7, LVb/w;->b:I

    .line 572
    .line 573
    invoke-static {v8, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v2

    .line 577
    sget-object v5, Lm1/k$a;->b:Lm1/k$a$e;

    .line 578
    .line 579
    new-instance v7, LV0/r;

    .line 580
    .line 581
    const/4 v0, 0x5

    .line 582
    invoke-direct {v7, v9, v10, v0}, LV0/r;-><init>(JI)V

    .line 583
    .line 584
    .line 585
    const/4 v4, 0x0

    .line 586
    const/4 v6, 0x0

    .line 587
    const/16 v9, 0x6188

    .line 588
    .line 589
    const/16 v10, 0x28

    .line 590
    .line 591
    invoke-static/range {v1 .. v10}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v8, v11}, Lz0/q;->Y(Z)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 598
    .line 599
    .line 600
    goto/16 :goto_c

    .line 601
    .line 602
    :cond_1f
    instance-of v0, v3, LVb/s;

    .line 603
    .line 604
    if-eqz v0, :cond_20

    .line 605
    .line 606
    const v0, 0x1ecc52c9

    .line 607
    .line 608
    .line 609
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 610
    .line 611
    .line 612
    move-object v0, v3

    .line 613
    check-cast v0, LVb/s;

    .line 614
    .line 615
    iget v0, v0, LVb/s;->a:F

    .line 616
    .line 617
    const/16 v1, 0x64

    .line 618
    .line 619
    int-to-float v1, v1

    .line 620
    mul-float/2addr v0, v1

    .line 621
    float-to-int v0, v0

    .line 622
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    const v1, 0x7f1407ba

    .line 631
    .line 632
    .line 633
    invoke-static {v1, v0, v8}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    move-result-object v2

    .line 637
    new-instance v0, LVb/o$b;

    .line 638
    .line 639
    check-cast v3, LVb/s;

    .line 640
    .line 641
    invoke-direct {v0, v3}, LVb/o$b;-><init>(LVb/s;)V

    .line 642
    .line 643
    .line 644
    const v1, -0x6a22a6f1

    .line 645
    .line 646
    .line 647
    invoke-static {v1, v11, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 648
    .line 649
    .line 650
    move-result-object v4

    .line 651
    shr-int/lit8 v0, v12, 0x6

    .line 652
    .line 653
    and-int/lit8 v1, v0, 0xe

    .line 654
    .line 655
    or-int/lit16 v1, v1, 0xc00

    .line 656
    .line 657
    and-int/lit16 v0, v0, 0x380

    .line 658
    .line 659
    or-int v6, v1, v0

    .line 660
    .line 661
    move-object/from16 v3, p4

    .line 662
    .line 663
    move-object v5, v8

    .line 664
    move-object v1, v15

    .line 665
    invoke-static/range {v1 .. v6}, LVb/o;->c(LO0/i;Ljava/lang/String;Loi/a;LH0/h;Lz0/n;I)V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 669
    .line 670
    .line 671
    goto :goto_f

    .line 672
    :cond_20
    move-object v1, v15

    .line 673
    instance-of v0, v3, LVb/v;

    .line 674
    .line 675
    if-eqz v0, :cond_22

    .line 676
    .line 677
    const v0, 0x1ed90f1d

    .line 678
    .line 679
    .line 680
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 681
    .line 682
    .line 683
    invoke-static {v8, v14}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    sget-object v4, LVb/q;->a:LH0/h;

    .line 688
    .line 689
    shr-int/lit8 v0, v12, 0x6

    .line 690
    .line 691
    and-int/lit8 v3, v0, 0xe

    .line 692
    .line 693
    or-int/lit16 v3, v3, 0xc00

    .line 694
    .line 695
    and-int/lit16 v0, v0, 0x380

    .line 696
    .line 697
    or-int v6, v3, v0

    .line 698
    .line 699
    move-object/from16 v3, p4

    .line 700
    .line 701
    move-object v5, v8

    .line 702
    invoke-static/range {v1 .. v6}, LVb/o;->c(LO0/i;Ljava/lang/String;Loi/a;LH0/h;Lz0/n;I)V

    .line 703
    .line 704
    .line 705
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 706
    .line 707
    .line 708
    :goto_f
    move-object v3, v1

    .line 709
    :goto_10
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 710
    .line 711
    .line 712
    move-result-object v8

    .line 713
    if-eqz v8, :cond_21

    .line 714
    .line 715
    new-instance v0, LVb/l;

    .line 716
    .line 717
    move/from16 v1, p0

    .line 718
    .line 719
    move-object/from16 v2, p1

    .line 720
    .line 721
    move/from16 v4, p3

    .line 722
    .line 723
    move-object/from16 v5, p4

    .line 724
    .line 725
    move/from16 v6, p6

    .line 726
    .line 727
    move/from16 v7, p7

    .line 728
    .line 729
    invoke-direct/range {v0 .. v7}, LVb/l;-><init>(ILoi/a;LO0/i;FLoi/a;II)V

    .line 730
    .line 731
    .line 732
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 733
    .line 734
    :cond_21
    return-void

    .line 735
    :cond_22
    const v0, 0x3289f1b8

    .line 736
    .line 737
    .line 738
    invoke-static {v0, v8, v13}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    throw v0
.end method
