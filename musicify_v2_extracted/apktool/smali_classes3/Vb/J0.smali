.class public final LVb/J0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLj7/a;ZZZZILoi/a;LSb/W4;Lz0/n;III)V
    .locals 68

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v3, p3

    move-object/from16 v2, p4

    move/from16 v4, p11

    move/from16 v5, p12

    move/from16 v6, p14

    move-object/from16 v7, p16

    move/from16 v8, p19

    move/from16 v9, p20

    const/4 v15, 0x2

    const/16 v12, 0x30

    const/16 v17, 0x20

    const v13, -0x7de4951e

    move-object/from16 v11, p18

    const/16 v18, 0x3

    .line 1
    invoke-interface {v11, v13}, Lz0/n;->i(I)Lz0/q;

    move-result-object v11

    and-int/lit8 v13, v8, 0x6

    if-nez v13, :cond_1

    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    const/4 v13, 0x4

    goto :goto_0

    :cond_0
    move v13, v15

    :goto_0
    or-int/2addr v13, v8

    goto :goto_1

    :cond_1
    move v13, v8

    :goto_1
    and-int/lit8 v19, p21, 0x2

    const/16 v20, 0x10

    if-eqz v19, :cond_2

    or-int/2addr v13, v12

    move-object/from16 v10, p1

    goto :goto_3

    :cond_2
    and-int/lit8 v21, v8, 0x30

    move-object/from16 v10, p1

    if-nez v21, :cond_4

    invoke-virtual {v11, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_3

    move/from16 v21, v17

    goto :goto_2

    :cond_3
    move/from16 v21, v20

    :goto_2
    or-int v13, v13, v21

    :cond_4
    :goto_3
    and-int/lit16 v14, v8, 0x180

    const/16 v21, 0x80

    const/16 v22, 0x100

    if-nez v14, :cond_6

    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_5

    move/from16 v14, v22

    goto :goto_4

    :cond_5
    move/from16 v14, v21

    :goto_4
    or-int/2addr v13, v14

    :cond_6
    and-int/lit16 v14, v8, 0xc00

    const/16 v23, 0x400

    const/16 v24, 0x800

    if-nez v14, :cond_8

    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_7

    move/from16 v14, v24

    goto :goto_5

    :cond_7
    move/from16 v14, v23

    :goto_5
    or-int/2addr v13, v14

    :cond_8
    and-int/lit16 v14, v8, 0x6000

    const/16 v25, 0x2000

    const/16 v26, 0x4000

    if-nez v14, :cond_a

    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    move/from16 v14, v26

    goto :goto_6

    :cond_9
    move/from16 v14, v25

    :goto_6
    or-int/2addr v13, v14

    :cond_a
    and-int/lit8 v14, p21, 0x20

    const/high16 v27, 0x10000

    const/high16 v28, 0x20000

    const/high16 v29, 0x30000

    if-eqz v14, :cond_c

    or-int v13, v13, v29

    :cond_b
    move/from16 v30, v12

    move-object/from16 v12, p5

    goto :goto_8

    :cond_c
    and-int v30, v8, v29

    if-nez v30, :cond_b

    move/from16 v30, v12

    move-object/from16 v12, p5

    invoke-virtual {v11, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_d

    move/from16 v31, v28

    goto :goto_7

    :cond_d
    move/from16 v31, v27

    :goto_7
    or-int v13, v13, v31

    :goto_8
    and-int/lit8 v31, p21, 0x40

    const/high16 v32, 0x80000

    const/high16 v33, 0x180000

    if-eqz v31, :cond_e

    or-int v13, v13, v33

    move-object/from16 v10, p6

    goto :goto_a

    :cond_e
    and-int v34, v8, v33

    move-object/from16 v10, p6

    if-nez v34, :cond_10

    invoke-virtual {v11, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_f

    const/high16 v34, 0x100000

    goto :goto_9

    :cond_f
    move/from16 v34, v32

    :goto_9
    or-int v13, v13, v34

    :cond_10
    :goto_a
    const/high16 v34, 0xc00000

    and-int v36, v8, v34

    const/high16 v37, 0x800000

    move-object/from16 v15, p7

    if-nez v36, :cond_12

    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v36

    if-eqz v36, :cond_11

    move/from16 v36, v37

    goto :goto_b

    :cond_11
    const/high16 v36, 0x400000

    :goto_b
    or-int v13, v13, v36

    :cond_12
    const/high16 v36, 0x6000000

    and-int v38, v8, v36

    move-object/from16 v2, p8

    if-nez v38, :cond_14

    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v38

    if-eqz v38, :cond_13

    const/high16 v38, 0x4000000

    goto :goto_c

    :cond_13
    const/high16 v38, 0x2000000

    :goto_c
    or-int v13, v13, v38

    :cond_14
    const/high16 v38, 0x30000000

    or-int v46, v13, v38

    or-int/lit8 v13, v9, 0x6

    and-int/lit8 v38, v9, 0x30

    if-nez v38, :cond_16

    invoke-virtual {v11, v4}, Lz0/q;->c(Z)Z

    move-result v38

    if-eqz v38, :cond_15

    goto :goto_d

    :cond_15
    move/from16 v17, v20

    :goto_d
    or-int v13, v13, v17

    :cond_16
    and-int/lit16 v2, v9, 0x180

    if-nez v2, :cond_18

    invoke-virtual {v11, v5}, Lz0/q;->c(Z)Z

    move-result v2

    if-eqz v2, :cond_17

    move/from16 v21, v22

    :cond_17
    or-int v13, v13, v21

    :cond_18
    and-int/lit16 v2, v9, 0xc00

    if-nez v2, :cond_1a

    move/from16 v2, p13

    invoke-virtual {v11, v2}, Lz0/q;->c(Z)Z

    move-result v17

    if-eqz v17, :cond_19

    move/from16 v23, v24

    :cond_19
    or-int v13, v13, v23

    goto :goto_e

    :cond_1a
    move/from16 v2, p13

    :goto_e
    and-int/lit16 v2, v9, 0x6000

    if-nez v2, :cond_1c

    invoke-virtual {v11, v6}, Lz0/q;->c(Z)Z

    move-result v2

    if-eqz v2, :cond_1b

    move/from16 v25, v26

    :cond_1b
    or-int v13, v13, v25

    :cond_1c
    and-int v2, v9, v29

    if-nez v2, :cond_1e

    move/from16 v2, p15

    invoke-virtual {v11, v2}, Lz0/q;->e(I)Z

    move-result v17

    if-eqz v17, :cond_1d

    move/from16 v27, v28

    :cond_1d
    or-int v13, v13, v27

    goto :goto_f

    :cond_1e
    move/from16 v2, p15

    :goto_f
    and-int v17, v9, v33

    if-nez v17, :cond_20

    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_1f

    const/high16 v32, 0x100000

    :cond_1f
    or-int v13, v13, v32

    :cond_20
    and-int v17, p21, v28

    if-eqz v17, :cond_21

    or-int v13, v13, v34

    move-object/from16 v2, p17

    goto :goto_11

    :cond_21
    and-int v20, v9, v34

    move-object/from16 v2, p17

    if-nez v20, :cond_23

    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_22

    move/from16 v16, v37

    goto :goto_10

    :cond_22
    const/high16 v16, 0x400000

    :goto_10
    or-int v13, v13, v16

    :cond_23
    :goto_11
    or-int v47, v13, v36

    const v13, 0x12492493

    and-int v13, v46, v13

    const v2, 0x12492492

    if-ne v13, v2, :cond_25

    const v2, 0x2492493

    and-int v2, v47, v2

    const v13, 0x2492492

    if-ne v2, v13, :cond_25

    invoke-virtual {v11}, Lz0/q;->j()Z

    move-result v2

    if-nez v2, :cond_24

    goto :goto_13

    .line 2
    :cond_24
    invoke-virtual {v11}, Lz0/q;->I()V

    move-object/from16 v2, p1

    move-object/from16 v18, p17

    move-object v13, v7

    move-object v7, v10

    move-object/from16 v23, v11

    move/from16 v10, p9

    move-object/from16 v11, p10

    :goto_12
    move-object v6, v12

    goto/16 :goto_32

    :cond_25
    :goto_13
    const/4 v2, 0x0

    if-eqz v19, :cond_26

    move-object v13, v2

    goto :goto_14

    :cond_26
    move-object/from16 v13, p1

    :goto_14
    if-eqz v14, :cond_27

    move-object/from16 v48, v2

    goto :goto_15

    :cond_27
    move-object/from16 v48, v12

    :goto_15
    if-eqz v31, :cond_28

    move-object v10, v2

    .line 3
    :cond_28
    sget v12, LVb/K0;->a:F

    .line 4
    sget-object v49, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    if-eqz v17, :cond_29

    goto :goto_16

    :cond_29
    move-object/from16 v2, p17

    :goto_16
    const/high16 v12, 0x3f800000    # 1.0f

    .line 5
    invoke-static {v1, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v14

    .line 6
    sget-object v12, LS/e;->c:LS/e$l;

    .line 7
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    const/4 v6, 0x0

    move-object/from16 p5, v2

    .line 8
    invoke-static {v12, v1, v11, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v2

    .line 9
    invoke-virtual {v11}, Lz0/q;->m()J

    move-result-wide v16

    .line 10
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->hashCode(J)I

    move-result v16

    .line 11
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    move-result-object v6

    .line 12
    invoke-static {v14, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v14

    .line 13
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 15
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 16
    iget-boolean v3, v11, Lz0/q;->S:Z

    if-eqz v3, :cond_2a

    .line 17
    invoke-virtual {v11, v9}, Lz0/q;->H(Loi/a;)V

    goto :goto_17

    .line 18
    :cond_2a
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 19
    :goto_17
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 20
    invoke-static {v2, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 22
    invoke-static {v6, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 23
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 p9, v10

    .line 24
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 25
    invoke-static {v11, v6, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 26
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 27
    invoke-static {v11, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    move-object/from16 p10, v13

    .line 28
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 29
    invoke-static {v14, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v14, -0x6f3b53cc

    .line 30
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    if-eqz v4, :cond_2b

    .line 31
    sget-object v14, LRb/n;->c:Lz0/E1;

    .line 32
    invoke-virtual {v11, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v14

    .line 33
    check-cast v14, Lbc/l;

    .line 34
    iget v14, v14, Lbc/l;->b:F

    .line 35
    sget v16, LVb/K0;->b:F

    add-float v14, v14, v16

    sget v16, LVb/K0;->d:F

    add-float v20, v14, v16

    .line 36
    invoke-static {v11}, LRb/a;->c(Lz0/n;)J

    move-result-wide v16

    .line 37
    sget-object v19, LO0/i$a;->a:LO0/i$a;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v21, 0x0

    const/16 v24, 0xe

    .line 38
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v19

    const v14, 0x7f0701f0

    .line 39
    invoke-static {v11, v14}, LE1/M;->f(Lz0/n;I)F

    move-result v20

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v23, v11

    move-wide/from16 v21, v16

    .line 40
    invoke-static/range {v19 .. v25}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    :cond_2b
    const/4 v14, 0x0

    .line 41
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 42
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    sget v4, LVb/K0;->a:F

    const/4 v7, 0x0

    const/4 v8, 0x2

    invoke-static {v14, v4, v7, v8}, LS/f1;->h(LO0/i;FFI)LO0/i;

    move-result-object v4

    .line 43
    sget-object v7, LO0/c$a;->k:LO0/e$b;

    .line 44
    sget-object v15, LS/e;->a:LS/e$k;

    move/from16 v8, v30

    .line 45
    invoke-static {v15, v7, v11, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v7

    .line 46
    invoke-virtual {v11}, Lz0/q;->m()J

    move-result-wide v16

    .line 47
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    move-object/from16 p17, v15

    .line 48
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    move-result-object v15

    .line 49
    invoke-static {v4, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v4

    .line 50
    invoke-virtual {v11}, Lz0/q;->G()V

    move-object/from16 v16, v1

    .line 51
    iget-boolean v1, v11, Lz0/q;->S:Z

    if-eqz v1, :cond_2c

    .line 52
    invoke-virtual {v11, v9}, Lz0/q;->H(Loi/a;)V

    goto :goto_18

    .line 53
    :cond_2c
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 54
    :goto_18
    invoke-static {v7, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 55
    invoke-static {v15, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 56
    invoke-static {v8, v11, v10, v11, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 57
    invoke-static {v4, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 58
    sget-object v1, LS/c1;->a:LS/c1;

    .line 59
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 60
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 61
    check-cast v4, Lbc/l;

    .line 62
    iget v4, v4, Lbc/l;->b:F

    .line 63
    invoke-static {v14, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v19

    const/4 v4, 0x0

    .line 64
    invoke-static {v4, v5}, LSb/z3;->d(ZZ)LSb/A3;

    move-result-object v21

    const-wide/16 v22, 0x0

    const-wide/16 v24, 0x0

    const/16 v20, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x1a

    move-object/from16 v26, v11

    .line 65
    invoke-static/range {v19 .. v28}, LSb/z3;->c(LO0/i;LO0/i;LSb/A3;JJLz0/n;II)V

    .line 66
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 67
    invoke-static {v7, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v7

    .line 68
    invoke-virtual {v11}, Lz0/q;->m()J

    move-result-wide v19

    .line 69
    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 70
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    move-result-object v8

    .line 71
    invoke-static {v14, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v15

    .line 72
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 73
    iget-boolean v5, v11, Lz0/q;->S:Z

    if-eqz v5, :cond_2d

    .line 74
    invoke-virtual {v11, v9}, Lz0/q;->H(Loi/a;)V

    goto :goto_19

    .line 75
    :cond_2d
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 76
    :goto_19
    invoke-static {v7, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 77
    invoke-static {v8, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 78
    invoke-static {v4, v11, v10, v11, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 79
    invoke-static {v15, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 80
    sget-object v4, LS/q;->a:LS/q;

    .line 81
    sget v5, LVb/K0;->b:F

    invoke-static {v14, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v19

    .line 82
    invoke-virtual/range {v49 .. v49}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v25

    .line 83
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 84
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 85
    check-cast v5, Lbc/f;

    .line 86
    iget-object v5, v5, Lbc/f;->f:La0/g;

    shr-int/lit8 v7, v46, 0x12

    and-int/lit8 v8, v7, 0x70

    or-int/lit8 v8, v8, 0x6

    and-int/lit16 v7, v7, 0x1c00

    or-int/2addr v7, v8

    shr-int/lit8 v8, v46, 0x3

    const/high16 v15, 0x1c00000

    and-int/2addr v15, v8

    or-int v32, v7, v15

    shr-int/lit8 v7, v47, 0xf

    and-int/lit8 v33, v7, 0xe

    const/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v21, 0x0

    const/high16 v22, 0x3f800000    # 1.0f

    const/16 v24, 0x0

    const/16 v27, 0x0

    const/16 v34, 0xb24

    move-object/from16 v20, p7

    move-object/from16 v26, p8

    move/from16 v29, p15

    move-object/from16 v23, v5

    move-object/from16 v31, v11

    .line 87
    invoke-static/range {v19 .. v34}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move/from16 v50, v22

    .line 88
    sget-object v5, LRb/n;->k:Lz0/T;

    .line 89
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 90
    check-cast v5, Lcom/apple/android/music/player/a;

    const v7, -0x3cb1295d

    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 91
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v7

    .line 92
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v17, v4

    .line 93
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v7, :cond_2e

    if-ne v15, v4, :cond_30

    .line 94
    :cond_2e
    iget-object v7, v5, Lcom/apple/android/music/player/a;->a:Ljava/lang/String;

    .line 95
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2f

    iget-boolean v5, v5, Lcom/apple/android/music/player/a;->b:Z

    if-eqz v5, :cond_2f

    const/4 v5, 0x1

    goto :goto_1a

    :cond_2f
    const/4 v5, 0x0

    :goto_1a
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    .line 96
    invoke-virtual {v11, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 97
    :cond_30
    check-cast v15, Ljava/lang/Boolean;

    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    const/4 v7, 0x0

    .line 98
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    const v7, -0x3cb116c1

    .line 99
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    if-eqz v5, :cond_33

    .line 100
    invoke-virtual/range {v17 .. v17}, LS/q;->b()LO0/i;

    move-result-object v20

    const v5, -0x3cb10594

    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 101
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_31

    .line 102
    new-instance v5, LE1/K;

    const/4 v7, 0x5

    invoke-direct {v5, v7}, LE1/K;-><init>(I)V

    .line 103
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 104
    :cond_31
    move-object/from16 v19, v5

    check-cast v19, Loi/l;

    const v5, -0x3cb0f4c3

    const/4 v7, 0x0

    .line 105
    invoke-static {v5, v11, v7}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_32

    .line 106
    new-instance v5, LI/d1;

    const/4 v15, 0x4

    invoke-direct {v5, v15}, LI/d1;-><init>(I)V

    .line 107
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 108
    :cond_32
    move-object/from16 v21, v5

    check-cast v21, Loi/l;

    .line 109
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    const/16 v23, 0x186

    const/16 v24, 0x0

    move-object/from16 v22, v11

    .line 110
    invoke-static/range {v19 .. v24}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    goto :goto_1b

    :cond_33
    const/4 v7, 0x0

    .line 111
    :goto_1b
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    const/4 v5, 0x1

    .line 112
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    if-eqz p14, :cond_34

    const v15, 0x3e99999a    # 0.3f

    .line 113
    invoke-static {v14, v15}, LR6/b;->d(LO0/i;F)LO0/i;

    move-result-object v15

    :goto_1c
    const/high16 v7, 0x3f800000    # 1.0f

    goto :goto_1d

    :cond_34
    move-object v15, v14

    goto :goto_1c

    .line 114
    :goto_1d
    invoke-virtual {v1, v15, v7, v5}, LS/c1;->a(LO0/i;FZ)LO0/i;

    move-result-object v15

    move-object/from16 v5, v16

    const/4 v7, 0x0

    .line 115
    invoke-static {v12, v5, v11, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v5

    .line 116
    invoke-virtual {v11}, Lz0/q;->m()J

    move-result-wide v16

    .line 117
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 118
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    move-result-object v12

    .line 119
    invoke-static {v15, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v15

    .line 120
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 121
    iget-boolean v0, v11, Lz0/q;->S:Z

    if-eqz v0, :cond_35

    .line 122
    invoke-virtual {v11, v9}, Lz0/q;->H(Loi/a;)V

    goto :goto_1e

    .line 123
    :cond_35
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 124
    :goto_1e
    invoke-static {v5, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    invoke-static {v12, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    invoke-static {v7, v11, v10, v11, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 127
    invoke-static {v15, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v0, -0x3cb0b7e9

    .line 128
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    move-object v0, v6

    const-wide/16 v5, 0x0

    if-eqz p10, :cond_37

    if-eqz p9, :cond_36

    .line 129
    sget v7, LVb/K0;->c:F

    :goto_1f
    move/from16 v20, v7

    goto :goto_20

    .line 130
    :cond_36
    sget v7, LVb/K0;->d:F

    goto :goto_1f

    :goto_20
    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v21, 0x0

    const/16 v24, 0xe

    move-object/from16 v19, v14

    .line 131
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v20

    move-object/from16 v7, v19

    const/4 v12, 0x1

    .line 132
    invoke-static {v5, v6, v11, v12}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v21

    .line 133
    sget-object v14, LRb/n;->e:Lz0/E1;

    .line 134
    invoke-virtual {v11, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v14

    .line 135
    check-cast v14, Lbc/g;

    .line 136
    iget-object v14, v14, Lbc/g;->C:Lg8/a;

    .line 137
    invoke-virtual {v14, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v39

    .line 138
    new-instance v14, LK1/h;

    move/from16 v15, v18

    invoke-direct {v14, v15}, LK1/h;-><init>(I)V

    and-int/lit8 v41, v8, 0xe

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const-wide/16 v32, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x1

    const/16 v42, 0x6000

    const v43, 0x1bbf8

    move-object/from16 v19, p10

    move-object/from16 v40, v11

    move-object/from16 v31, v14

    .line 139
    invoke-static/range {v19 .. v43}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v44, v19

    :goto_21
    const/4 v14, 0x0

    goto :goto_22

    :cond_37
    move-object/from16 v44, p10

    move-object v7, v14

    move/from16 v15, v18

    const/4 v12, 0x1

    goto :goto_21

    .line 140
    :goto_22
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 141
    sget-object v8, LO0/c$a;->j:LO0/e$b;

    move-object/from16 v5, p17

    .line 142
    invoke-static {v5, v8, v11, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v6

    .line 143
    invoke-virtual {v11}, Lz0/q;->m()J

    move-result-wide v18

    .line 144
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    .line 145
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    move-result-object v12

    .line 146
    invoke-static {v7, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v15

    .line 147
    invoke-virtual {v11}, Lz0/q;->G()V

    move-object/from16 p10, v0

    .line 148
    iget-boolean v0, v11, Lz0/q;->S:Z

    if-eqz v0, :cond_38

    .line 149
    invoke-virtual {v11, v9}, Lz0/q;->H(Loi/a;)V

    goto :goto_23

    .line 150
    :cond_38
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 151
    :goto_23
    invoke-static {v6, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    invoke-static {v12, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v0, p10

    .line 153
    invoke-static {v14, v11, v10, v11, v0}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 154
    invoke-static {v15, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    if-eqz p9, :cond_39

    const v6, 0x7a7a6b14

    .line 155
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 156
    sget v6, LVb/K0;->c:F

    invoke-static {v7, v6}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v6

    .line 157
    invoke-virtual {v1, v6}, LS/c1;->b(LO0/i;)LO0/i;

    move-result-object v19

    .line 158
    invoke-static {v11}, LRb/a;->f(Lz0/n;)J

    move-result-wide v21

    shr-int/lit8 v6, v46, 0xf

    and-int/lit8 v25, v6, 0x70

    const/16 v26, 0x8

    const/16 v23, 0x0

    move-object/from16 v20, p9

    move-object/from16 v24, v11

    .line 159
    invoke-static/range {v19 .. v26}, LVb/J0;->b(LO0/i;Ljava/lang/Integer;JLz1/X;Lz0/n;II)V

    move-object/from16 v51, v20

    const/4 v14, 0x0

    .line 160
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    goto :goto_24

    :cond_39
    move-object/from16 v51, p9

    const/4 v14, 0x0

    const v6, 0x7a7f5c06

    .line 161
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 162
    sget v6, LVb/K0;->d:F

    invoke-static {v7, v6}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v6

    invoke-static {v6, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 163
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    :goto_24
    const v6, -0x3e1cd992

    .line 164
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    if-eqz p3, :cond_3a

    move-object v6, v2

    .line 165
    invoke-virtual {v1, v7}, LS/c1;->b(LO0/i;)LO0/i;

    move-result-object v2

    move-object/from16 v19, v7

    move-object v12, v8

    .line 166
    invoke-static {v11}, LRb/a;->f(Lz0/n;)J

    move-result-wide v7

    .line 167
    invoke-static {v11}, LRb/a;->d(Lz0/n;)J

    move-result-wide v20

    .line 168
    sget-object v15, LRb/n;->e:Lz0/E1;

    .line 169
    invoke-virtual {v11, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v15

    .line 170
    check-cast v15, Lbc/g;

    .line 171
    iget-object v15, v15, Lbc/g;->q:Lg8/a;

    .line 172
    invoke-virtual {v15, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v15

    shr-int/lit8 v22, v46, 0x6

    and-int/lit8 v22, v22, 0x70

    shl-int/lit8 v23, v47, 0x12

    const/high16 v24, 0x70000000

    and-int v23, v23, v24

    or-int v22, v22, v23

    move-object/from16 v23, v13

    const/4 v13, 0x0

    move-object/from16 v24, v4

    move-object v4, v15

    const/4 v15, 0x0

    move-object/from16 v25, v5

    const/4 v5, 0x0

    move-object/from16 v26, v6

    const/4 v6, 0x0

    move-object/from16 v28, v9

    move-object/from16 v29, v10

    const-wide/16 v9, 0x0

    const/16 v30, 0x1

    const/16 v18, 0x558

    move-object/from16 v52, p5

    move-object/from16 v57, v0

    move-object/from16 v54, v3

    move-object/from16 v16, v11

    move-object/from16 v64, v12

    move v0, v14

    move-object/from16 v59, v19

    move-wide/from16 v11, v20

    move/from16 v17, v22

    move-object/from16 v58, v23

    move-object/from16 v61, v24

    move-object/from16 v60, v25

    move-object/from16 v55, v26

    move-object/from16 v53, v28

    move-object/from16 v56, v29

    const/16 v65, 0x3

    move-object/from16 v3, p3

    move/from16 v14, p13

    .line 173
    invoke-static/range {v2 .. v18}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    move-object/from16 v11, v16

    goto :goto_25

    :cond_3a
    move-object/from16 v52, p5

    move-object/from16 v57, v0

    move-object/from16 v55, v2

    move-object/from16 v54, v3

    move-object/from16 v61, v4

    move-object/from16 v60, v5

    move-object/from16 v59, v7

    move-object/from16 v64, v8

    move-object/from16 v53, v9

    move-object/from16 v56, v10

    move-object/from16 v58, v13

    move v0, v14

    const/16 v65, 0x3

    .line 174
    :goto_25
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    const/4 v12, 0x1

    .line 175
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    const v2, -0x3cafc5f0

    .line 176
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    if-nez p4, :cond_3b

    if-eqz v48, :cond_3c

    :cond_3b
    move-object/from16 v5, v60

    move-object/from16 v12, v64

    goto :goto_26

    :cond_3c
    move v14, v0

    move-object/from16 v12, v48

    move-object/from16 v66, v59

    const/4 v8, 0x1

    goto/16 :goto_2c

    .line 177
    :goto_26
    invoke-static {v5, v12, v11, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v2

    .line 178
    invoke-virtual {v11}, Lz0/q;->m()J

    move-result-wide v3

    .line 179
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 180
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    move-result-object v4

    move-object/from16 v5, v59

    .line 181
    invoke-static {v5, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 182
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 183
    iget-boolean v7, v11, Lz0/q;->S:Z

    if-eqz v7, :cond_3d

    move-object/from16 v7, v53

    .line 184
    invoke-virtual {v11, v7}, Lz0/q;->H(Loi/a;)V

    :goto_27
    move-object/from16 v7, v54

    goto :goto_28

    .line 185
    :cond_3d
    invoke-virtual {v11}, Lz0/q;->r()V

    goto :goto_27

    .line 186
    :goto_28
    invoke-static {v2, v7, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v2, v55

    .line 187
    invoke-static {v4, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v2, v56

    move-object/from16 v4, v57

    .line 188
    invoke-static {v3, v11, v2, v11, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    move-object/from16 v2, v58

    .line 189
    invoke-static {v6, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    if-eqz v51, :cond_3e

    .line 190
    sget v2, LVb/K0;->c:F

    goto :goto_29

    :cond_3e
    sget v2, LVb/K0;->d:F

    :goto_29
    invoke-static {v5, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v2

    invoke-static {v2, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    const v2, -0x3e1c7459

    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    if-eqz p4, :cond_3f

    const/high16 v7, 0x3f800000    # 1.0f

    .line 191
    invoke-virtual {v1, v5, v7, v0}, LS/c1;->a(LO0/i;FZ)LO0/i;

    move-result-object v3

    move-object/from16 v19, v5

    const-wide/16 v1, 0x0

    const/4 v12, 0x1

    .line 192
    invoke-static {v1, v2, v11, v12}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v4

    .line 193
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 194
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v6

    .line 195
    check-cast v6, Lbc/g;

    .line 196
    iget-object v6, v6, Lbc/g;->w:Lg8/a;

    .line 197
    invoke-virtual {v6, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    shr-int/lit8 v6, v46, 0xc

    and-int/lit8 v24, v6, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v23, v11

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x2

    const/16 v18, 0x0

    move-object/from16 v59, v19

    const/16 v19, 0x1

    const/16 v25, 0x6180

    const v26, 0x1aff8

    move-object/from16 v2, p4

    .line 198
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v11, v23

    goto :goto_2a

    :cond_3f
    move-object/from16 v59, v5

    .line 199
    :goto_2a
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    const v1, -0x3e1c3012

    .line 200
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    if-eqz v48, :cond_40

    const-wide/16 v1, 0x0

    const/4 v12, 0x1

    .line 201
    invoke-static {v1, v2, v11, v12}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v21

    .line 202
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 203
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 204
    check-cast v4, Lbc/g;

    .line 205
    iget-object v4, v4, Lbc/g;->w:Lg8/a;

    .line 206
    invoke-virtual {v4, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v39

    const/16 v38, 0x0

    const/16 v41, 0x0

    .line 207
    const-string v19, " \u2022 "

    const/16 v20, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const-wide/16 v32, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v42, 0x0

    const v43, 0x1fffa

    move-object/from16 v40, v11

    invoke-static/range {v19 .. v43}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    const/4 v12, 0x1

    .line 208
    invoke-static {v1, v2, v11, v12}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v4

    .line 209
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 210
    check-cast v3, Lbc/g;

    .line 211
    iget-object v3, v3, Lbc/g;->w:Lg8/a;

    .line 212
    invoke-virtual {v3, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v20

    shr-int/lit8 v3, v46, 0xf

    and-int/lit8 v3, v3, 0xe

    shl-int/lit8 v6, v46, 0x3

    and-int/lit8 v6, v6, 0x70

    or-int v22, v3, v6

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-wide/from16 v16, v1

    move-wide v2, v4

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    move-object/from16 v23, v11

    const/4 v11, 0x0

    move/from16 v45, v12

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x2

    move-wide/from16 v62, v16

    const/16 v16, 0x0

    const/16 v17, 0x1

    move-object/from16 v40, v23

    const/16 v23, 0x6180

    const v24, 0x1aff8

    move-object/from16 v1, p0

    move-object/from16 v21, v40

    move-object/from16 v0, v48

    move-object/from16 v66, v59

    .line 213
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object v12, v0

    move-object/from16 v11, v21

    const/4 v14, 0x0

    goto :goto_2b

    :cond_40
    move-object/from16 v12, v48

    move-object/from16 v66, v59

    move v14, v0

    .line 214
    :goto_2b
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    const/4 v8, 0x1

    .line 215
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 216
    :goto_2c
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 217
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    const v0, -0x4fdbf9b2

    .line 218
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    move-object/from16 v9, v52

    if-eqz v9, :cond_43

    .line 219
    sget v0, LVb/K0;->e:F

    move-object/from16 v10, v66

    invoke-static {v10, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v0

    .line 220
    iget-object v1, v9, LSb/W4;->a:LSb/i5;

    iget-object v2, v1, LSb/i5;->a:Lz0/A0;

    .line 221
    invoke-virtual {v2}, Lz0/q1;->p()I

    move-result v2

    .line 222
    iget-object v3, v1, LSb/i5;->b:Lz0/z0;

    .line 223
    invoke-virtual {v3}, Lz0/p1;->a()F

    move-result v3

    .line 224
    iget-object v4, v9, LSb/W4;->b:LSb/g5;

    iget-boolean v5, v4, LSb/g5;->a:Z

    if-nez v5, :cond_42

    .line 225
    iget-object v1, v1, LSb/i5;->c:Lz0/C0;

    .line 226
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_41

    goto :goto_2d

    :cond_41
    move v1, v14

    goto :goto_2e

    :cond_42
    :goto_2d
    move v1, v8

    .line 227
    :goto_2e
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    new-instance v5, LSb/g5;

    iget-boolean v4, v4, LSb/g5;->b:Z

    invoke-direct {v5, v1, v4}, LSb/g5;-><init>(ZZ)V

    shr-int/lit8 v1, v47, 0x9

    const/high16 v4, 0x70000

    and-int/2addr v1, v4

    or-int/lit8 v6, v1, 0x6

    const/4 v7, 0x0

    move v1, v2

    move v2, v3

    .line 229
    iget v3, v9, LSb/W4;->c:I

    move-object v4, v5

    move-object v5, v11

    invoke-static/range {v0 .. v7}, LSb/f5;->d(LO0/i;IFILSb/g5;Lz0/n;II)V

    goto :goto_2f

    :cond_43
    move-object/from16 v10, v66

    .line 230
    :goto_2f
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    const v0, 0x7f140251

    .line 231
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    const v1, -0x4fdb9865

    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    move-object/from16 v13, p16

    if-eqz v13, :cond_4a

    const v1, -0x4fdb8bb0

    .line 232
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 233
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v61

    if-ne v1, v2, :cond_44

    .line 234
    invoke-static {v11}, LJ3/j;->c(Lz0/q;)LQ/l;

    move-result-object v1

    .line 235
    :cond_44
    move-object/from16 v20, v1

    check-cast v20, LQ/k;

    .line 236
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    const v1, -0x4fdb7e6d

    .line 237
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    const/high16 v1, 0x380000

    and-int v1, v47, v1

    const/high16 v3, 0x100000

    if-ne v1, v3, :cond_45

    move v1, v8

    goto :goto_30

    :cond_45
    move v1, v14

    .line 238
    :goto_30
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_46

    if-ne v3, v2, :cond_47

    .line 239
    :cond_46
    new-instance v3, LBa/M;

    invoke-direct {v3, v13, v8}, LBa/M;-><init>(Ljava/lang/Object;I)V

    .line 240
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 241
    :cond_47
    move-object/from16 v24, v3

    check-cast v24, Loi/a;

    .line 242
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v21, 0x0

    const/16 v25, 0x1c

    move-object/from16 v19, v10

    .line 243
    invoke-static/range {v19 .. v25}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    move-result-object v1

    const v3, -0x4fdb70f5

    .line 244
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v3

    .line 245
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_48

    if-ne v4, v2, :cond_49

    .line 246
    :cond_48
    new-instance v4, LS/o1;

    const/4 v2, 0x2

    invoke-direct {v4, v0, v2}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 247
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 248
    :cond_49
    check-cast v4, Loi/l;

    .line 249
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 250
    invoke-static {v1, v14, v4}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v0

    move-object v2, v0

    goto :goto_31

    :cond_4a
    move-object/from16 v19, v10

    move-object/from16 v2, v19

    .line 251
    :goto_31
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    const v0, 0x7f0804c2

    const/16 v1, 0x36

    .line 252
    invoke-static {v0, v11, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    move-result-object v0

    const-wide/16 v3, 0x0

    .line 253
    invoke-static {v3, v4, v11, v8}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v3

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/16 v6, 0x30

    move-object v5, v11

    .line 254
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 255
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 256
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    move-object/from16 v18, v9

    move-object/from16 v23, v11

    move-object/from16 v2, v44

    move-object/from16 v11, v49

    move/from16 v10, v50

    move-object/from16 v7, v51

    goto/16 :goto_12

    .line 257
    :goto_32
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_4b

    move-object v1, v0

    new-instance v0, LVb/H0;

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v12, p11

    move/from16 v14, p13

    move/from16 v15, p14

    move/from16 v16, p15

    move/from16 v19, p19

    move/from16 v20, p20

    move/from16 v21, p21

    move-object/from16 v67, v1

    move-object/from16 v17, v13

    move-object/from16 v1, p0

    move/from16 v13, p12

    invoke-direct/range {v0 .. v21}, LVb/H0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLj7/a;ZZZZILoi/a;LSb/W4;III)V

    move-object/from16 v1, v67

    .line 258
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_4b
    return-void
.end method

.method public static final b(LO0/i;Ljava/lang/Integer;JLz1/X;Lz0/n;II)V
    .locals 32

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    const v0, 0x4f0d2d02

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p5

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v1, p7, 0x1

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    or-int/lit8 v3, v6, 0x6

    .line 19
    .line 20
    move v4, v3

    .line 21
    move-object/from16 v3, p0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v6, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    move-object/from16 v3, p0

    .line 29
    .line 30
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x2

    .line 39
    :goto_0
    or-int/2addr v4, v6

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v3, p0

    .line 42
    .line 43
    move v4, v6

    .line 44
    :goto_1
    and-int/lit8 v5, v6, 0x30

    .line 45
    .line 46
    if-nez v5, :cond_4

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_3

    .line 53
    .line 54
    const/16 v5, 0x20

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    const/16 v5, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v4, v5

    .line 60
    :cond_4
    and-int/lit16 v5, v6, 0x180

    .line 61
    .line 62
    move-wide/from16 v9, p2

    .line 63
    .line 64
    if-nez v5, :cond_6

    .line 65
    .line 66
    invoke-virtual {v0, v9, v10}, Lz0/q;->f(J)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_5

    .line 71
    .line 72
    const/16 v5, 0x100

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    const/16 v5, 0x80

    .line 76
    .line 77
    :goto_3
    or-int/2addr v4, v5

    .line 78
    :cond_6
    and-int/lit16 v5, v6, 0xc00

    .line 79
    .line 80
    if-nez v5, :cond_9

    .line 81
    .line 82
    and-int/lit8 v5, p7, 0x8

    .line 83
    .line 84
    if-nez v5, :cond_7

    .line 85
    .line 86
    move-object/from16 v5, p4

    .line 87
    .line 88
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-eqz v7, :cond_8

    .line 93
    .line 94
    const/16 v7, 0x800

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_7
    move-object/from16 v5, p4

    .line 98
    .line 99
    :cond_8
    const/16 v7, 0x400

    .line 100
    .line 101
    :goto_4
    or-int/2addr v4, v7

    .line 102
    goto :goto_5

    .line 103
    :cond_9
    move-object/from16 v5, p4

    .line 104
    .line 105
    :goto_5
    and-int/lit16 v7, v4, 0x493

    .line 106
    .line 107
    const/16 v8, 0x492

    .line 108
    .line 109
    if-ne v7, v8, :cond_b

    .line 110
    .line 111
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    if-nez v7, :cond_a

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_a
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 119
    .line 120
    .line 121
    move-object/from16 v28, v0

    .line 122
    .line 123
    move-object v1, v3

    .line 124
    goto/16 :goto_e

    .line 125
    .line 126
    :cond_b
    :goto_6
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 127
    .line 128
    .line 129
    and-int/lit8 v7, v6, 0x1

    .line 130
    .line 131
    if-eqz v7, :cond_e

    .line 132
    .line 133
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-eqz v7, :cond_c

    .line 138
    .line 139
    goto :goto_8

    .line 140
    :cond_c
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 141
    .line 142
    .line 143
    and-int/lit8 v1, p7, 0x8

    .line 144
    .line 145
    if-eqz v1, :cond_d

    .line 146
    .line 147
    and-int/lit16 v4, v4, -0x1c01

    .line 148
    .line 149
    :cond_d
    move-object v8, v3

    .line 150
    :goto_7
    move-object/from16 v27, v5

    .line 151
    .line 152
    goto :goto_a

    .line 153
    :cond_e
    :goto_8
    if-eqz v1, :cond_f

    .line 154
    .line 155
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_f
    move-object v1, v3

    .line 159
    :goto_9
    and-int/lit8 v3, p7, 0x8

    .line 160
    .line 161
    if-eqz v3, :cond_10

    .line 162
    .line 163
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 164
    .line 165
    invoke-virtual {v0, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Lbc/g;

    .line 170
    .line 171
    iget-object v3, v3, Lbc/g;->n:Lg8/a;

    .line 172
    .line 173
    invoke-virtual {v3, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    and-int/lit16 v4, v4, -0x1c01

    .line 178
    .line 179
    move-object v8, v1

    .line 180
    move-object/from16 v27, v3

    .line 181
    .line 182
    goto :goto_a

    .line 183
    :cond_10
    move-object v8, v1

    .line 184
    goto :goto_7

    .line 185
    :goto_a
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 186
    .line 187
    .line 188
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-static {v1}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    if-eqz v2, :cond_12

    .line 197
    .line 198
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-virtual {v1, v3}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    if-nez v1, :cond_11

    .line 211
    .line 212
    goto :goto_c

    .line 213
    :cond_11
    :goto_b
    move-object v7, v1

    .line 214
    goto :goto_d

    .line 215
    :cond_12
    :goto_c
    const-string v1, ""

    .line 216
    .line 217
    goto :goto_b

    .line 218
    :goto_d
    new-instance v1, LK1/h;

    .line 219
    .line 220
    const/4 v3, 0x3

    .line 221
    invoke-direct {v1, v3}, LK1/h;-><init>(I)V

    .line 222
    .line 223
    .line 224
    shl-int/lit8 v3, v4, 0x3

    .line 225
    .line 226
    and-int/lit8 v3, v3, 0x70

    .line 227
    .line 228
    and-int/lit16 v5, v4, 0x380

    .line 229
    .line 230
    or-int v29, v3, v5

    .line 231
    .line 232
    shl-int/lit8 v3, v4, 0xc

    .line 233
    .line 234
    const/high16 v4, 0x1c00000

    .line 235
    .line 236
    and-int/2addr v3, v4

    .line 237
    or-int/lit16 v3, v3, 0x6180

    .line 238
    .line 239
    const/16 v25, 0x0

    .line 240
    .line 241
    const/16 v26, 0x0

    .line 242
    .line 243
    const-wide/16 v11, 0x0

    .line 244
    .line 245
    const/4 v13, 0x0

    .line 246
    const/4 v14, 0x0

    .line 247
    const/4 v15, 0x0

    .line 248
    const-wide/16 v16, 0x0

    .line 249
    .line 250
    const/16 v18, 0x0

    .line 251
    .line 252
    const-wide/16 v20, 0x0

    .line 253
    .line 254
    const/16 v22, 0x2

    .line 255
    .line 256
    const/16 v23, 0x0

    .line 257
    .line 258
    const/16 v24, 0x1

    .line 259
    .line 260
    const v31, 0x1abf8

    .line 261
    .line 262
    .line 263
    move-object/from16 v28, v0

    .line 264
    .line 265
    move-object/from16 v19, v1

    .line 266
    .line 267
    move/from16 v30, v3

    .line 268
    .line 269
    invoke-static/range {v7 .. v31}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 270
    .line 271
    .line 272
    move-object v1, v8

    .line 273
    move-object/from16 v5, v27

    .line 274
    .line 275
    :goto_e
    invoke-virtual/range {v28 .. v28}, Lz0/q;->a0()Lz0/S0;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    if-eqz v8, :cond_13

    .line 280
    .line 281
    new-instance v0, LVb/I0;

    .line 282
    .line 283
    move-wide/from16 v3, p2

    .line 284
    .line 285
    move/from16 v7, p7

    .line 286
    .line 287
    invoke-direct/range {v0 .. v7}, LVb/I0;-><init>(LO0/i;Ljava/lang/Integer;JLz1/X;II)V

    .line 288
    .line 289
    .line 290
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 291
    .line 292
    :cond_13
    return-void
.end method
