.class public final Lk8/O0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;FLa0/g;ZLj7/a;ILoi/a;Lz0/n;I)V
    .locals 51

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    move-object/from16 v3, p3

    move-object/from16 v8, p8

    move/from16 v4, p9

    move-object/from16 v5, p12

    move/from16 v6, p14

    const-string v7, "artworkShape"

    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "onMoreIconClicked"

    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v7, -0x27987e58

    move-object/from16 v9, p13

    .line 1
    invoke-interface {v9, v7}, Lz0/n;->i(I)Lz0/q;

    move-result-object v13

    and-int/lit8 v7, v6, 0x6

    if-nez v7, :cond_1

    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    and-int/lit8 v10, v6, 0x30

    const/16 v11, 0x10

    const/16 v12, 0x20

    if-nez v10, :cond_3

    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2

    move v10, v12

    goto :goto_2

    :cond_2
    move v10, v11

    :goto_2
    or-int/2addr v7, v10

    :cond_3
    and-int/lit16 v10, v6, 0x180

    if-nez v10, :cond_5

    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    const/16 v10, 0x100

    goto :goto_3

    :cond_4
    const/16 v10, 0x80

    :goto_3
    or-int/2addr v7, v10

    :cond_5
    and-int/lit16 v10, v6, 0xc00

    if-nez v10, :cond_7

    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_6

    const/16 v10, 0x800

    goto :goto_4

    :cond_6
    const/16 v10, 0x400

    :goto_4
    or-int/2addr v7, v10

    :cond_7
    and-int/lit16 v10, v6, 0x6000

    if-nez v10, :cond_9

    move-object/from16 v10, p4

    invoke-virtual {v13, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_8

    const/16 v16, 0x4000

    goto :goto_5

    :cond_8
    const/16 v16, 0x2000

    :goto_5
    or-int v7, v7, v16

    goto :goto_6

    :cond_9
    move-object/from16 v10, p4

    :goto_6
    const/high16 v16, 0x30000

    and-int v16, v6, v16

    move-object/from16 v14, p5

    if-nez v16, :cond_b

    invoke-virtual {v13, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_a

    const/high16 v16, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v16, 0x10000

    :goto_7
    or-int v7, v7, v16

    :cond_b
    const/high16 v16, 0x180000

    and-int v16, v6, v16

    move-object/from16 v14, p6

    if-nez v16, :cond_d

    invoke-virtual {v13, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_c

    const/high16 v16, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v16, 0x80000

    :goto_8
    or-int v7, v7, v16

    :cond_d
    const/high16 v16, 0xc00000

    and-int v16, v6, v16

    move/from16 v14, p7

    if-nez v16, :cond_f

    invoke-virtual {v13, v14}, Lz0/q;->d(F)Z

    move-result v16

    if-eqz v16, :cond_e

    const/high16 v16, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v16, 0x400000

    :goto_9
    or-int v7, v7, v16

    :cond_f
    const/high16 v16, 0x6000000

    and-int v16, v6, v16

    if-nez v16, :cond_11

    invoke-virtual {v13, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_10

    const/high16 v16, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v16, 0x2000000

    :goto_a
    or-int v7, v7, v16

    :cond_11
    const/high16 v16, 0x30000000

    and-int v16, v6, v16

    if-nez v16, :cond_13

    invoke-virtual {v13, v4}, Lz0/q;->c(Z)Z

    move-result v16

    if-eqz v16, :cond_12

    const/high16 v16, 0x20000000

    goto :goto_b

    :cond_12
    const/high16 v16, 0x10000000

    :goto_b
    or-int v7, v7, v16

    :cond_13
    move/from16 v27, v7

    move/from16 v7, p11

    invoke-virtual {v13, v7}, Lz0/q;->e(I)Z

    move-result v16

    if-eqz v16, :cond_14

    move v11, v12

    :cond_14
    const/4 v12, 0x6

    or-int/2addr v11, v12

    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_15

    const/16 v16, 0x100

    goto :goto_c

    :cond_15
    const/16 v16, 0x80

    :goto_c
    or-int v11, v11, v16

    const v16, 0x12492493

    and-int v9, v27, v16

    const v12, 0x12492492

    if-ne v9, v12, :cond_17

    and-int/lit16 v9, v11, 0x93

    const/16 v12, 0x92

    if-ne v9, v12, :cond_17

    invoke-virtual {v13}, Lz0/q;->j()Z

    move-result v9

    if-nez v9, :cond_16

    goto :goto_d

    .line 2
    :cond_16
    invoke-virtual {v13}, Lz0/q;->I()V

    move-object/from16 v11, p10

    move-object v6, v5

    goto/16 :goto_1a

    .line 3
    :cond_17
    :goto_d
    sget-object v28, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    const/high16 v9, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v1, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v12

    .line 5
    const-string v9, "concert_hub_list_lockup"

    invoke-static {v12, v9, v13}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    move-result-object v9

    .line 6
    sget-object v12, LS/e;->c:LS/e$l;

    .line 7
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    const/4 v3, 0x0

    .line 8
    invoke-static {v12, v6, v13, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v15

    .line 9
    iget-wide v3, v13, Lz0/q;->T:J

    .line 10
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 11
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v4

    .line 12
    invoke-static {v9, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v9

    .line 13
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v18, v6

    .line 14
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 15
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 16
    iget-boolean v0, v13, Lz0/q;->S:Z

    if-eqz v0, :cond_18

    .line 17
    invoke-virtual {v13, v6}, Lz0/q;->H(Loi/a;)V

    goto :goto_e

    .line 18
    :cond_18
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 19
    :goto_e
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 20
    invoke-static {v15, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    sget-object v15, Lo1/g$a;->e:Lo1/g$a$e;

    .line 22
    invoke-static {v4, v15, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 24
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 25
    invoke-static {v13, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 26
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 27
    invoke-static {v13, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 28
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 29
    invoke-static {v9, v14, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v9, 0x4f1c7ecf

    .line 30
    invoke-virtual {v13, v9}, Lz0/q;->P(I)V

    .line 31
    sget-object v21, LO0/i$a;->a:LO0/i$a;

    if-eqz p9, :cond_19

    .line 32
    sget v9, Lk8/P0;->b:F

    .line 33
    sget v19, Lk8/P0;->c:F

    add-float v9, v9, v19

    .line 34
    sget v19, Lk8/P0;->d:F

    add-float v22, v9, v19

    .line 35
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 36
    invoke-virtual {v13, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v9

    .line 37
    check-cast v9, Lbc/a;

    .line 38
    iget-wide v1, v9, Lbc/a;->I:J

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v23, 0x0

    const/16 v26, 0xe

    .line 39
    invoke-static/range {v21 .. v26}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v9

    move-object/from16 v36, v21

    move-wide/from16 v21, v1

    const v1, 0x7f0701f0

    .line 40
    invoke-static {v13, v1}, LE1/M;->f(Lz0/n;I)F

    move-result v1

    move-object v2, v14

    const/4 v14, 0x6

    move-object/from16 v19, v15

    const/4 v15, 0x0

    move v10, v1

    move-object/from16 v41, v2

    move/from16 v38, v11

    move-object/from16 v39, v12

    move-object/from16 v40, v19

    move-wide/from16 v11, v21

    const/4 v1, 0x2

    const/high16 v2, 0x3f800000    # 1.0f

    .line 41
    invoke-static/range {v9 .. v15}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    :goto_f
    const/4 v9, 0x0

    goto :goto_10

    :cond_19
    move/from16 v38, v11

    move-object/from16 v39, v12

    move-object/from16 v41, v14

    move-object/from16 v40, v15

    move-object/from16 v36, v21

    const/4 v1, 0x2

    const/high16 v2, 0x3f800000    # 1.0f

    goto :goto_f

    .line 42
    :goto_10
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    move-object/from16 v9, v36

    .line 43
    invoke-static {v9, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v10

    .line 44
    sget v11, Lk8/P0;->a:F

    const/4 v12, 0x0

    invoke-static {v10, v11, v12, v1}, LS/f1;->h(LO0/i;FFI)LO0/i;

    move-result-object v10

    .line 45
    sget-object v11, LO0/c$a;->k:LO0/e$b;

    .line 46
    sget-object v12, LS/e;->a:LS/e$k;

    const/16 v14, 0x30

    .line 47
    invoke-static {v12, v11, v13, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v11

    .line 48
    iget-wide v14, v13, Lz0/q;->T:J

    .line 49
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    .line 50
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v14

    .line 51
    invoke-static {v10, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v10

    .line 52
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 53
    iget-boolean v15, v13, Lz0/q;->S:Z

    if-eqz v15, :cond_1a

    .line 54
    invoke-virtual {v13, v6}, Lz0/q;->H(Loi/a;)V

    goto :goto_11

    .line 55
    :cond_1a
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 56
    :goto_11
    invoke-static {v11, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v11, v40

    .line 57
    invoke-static {v14, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 58
    invoke-static {v12, v13, v4, v13, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    move-object/from16 v12, v41

    .line 59
    invoke-static {v10, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 60
    sget-object v10, LO0/c$a;->a:LO0/e;

    const/4 v14, 0x0

    .line 61
    invoke-static {v10, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v10

    .line 62
    iget-wide v14, v13, Lz0/q;->T:J

    .line 63
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    .line 64
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v15

    .line 65
    invoke-static {v9, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 66
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 67
    iget-boolean v1, v13, Lz0/q;->S:Z

    if-eqz v1, :cond_1b

    .line 68
    invoke-virtual {v13, v6}, Lz0/q;->H(Loi/a;)V

    goto :goto_12

    .line 69
    :cond_1b
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 70
    :goto_12
    invoke-static {v10, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 71
    invoke-static {v15, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 72
    invoke-static {v14, v13, v4, v13, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 73
    invoke-static {v2, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 74
    sget-object v1, LS/q;->a:LS/q;

    .line 75
    sget v2, Lk8/P0;->b:F

    invoke-static {v9, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v2

    .line 76
    invoke-virtual/range {v28 .. v28}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v10

    shr-int/lit8 v14, v27, 0xc

    and-int/lit8 v15, v14, 0x70

    move-object/from16 v16, v6

    const/4 v6, 0x6

    or-int/2addr v15, v6

    and-int/lit16 v6, v14, 0x1c00

    or-int/2addr v6, v15

    const v15, 0xe000

    and-int/2addr v14, v15

    or-int/2addr v6, v14

    shl-int/lit8 v14, v27, 0x3

    const/high16 v15, 0x1c00000

    and-int/2addr v14, v15

    or-int v17, v6, v14

    shr-int/lit8 v6, v38, 0x3

    and-int/lit8 v6, v6, 0xe

    move-object/from16 v23, v13

    const/4 v13, 0x0

    const/4 v15, 0x0

    move-object/from16 v14, v18

    move/from16 v18, v6

    const/4 v6, 0x0

    move-object/from16 v21, v9

    const/4 v9, 0x0

    move-object/from16 v41, v12

    const/4 v12, 0x0

    const/16 v19, 0xb24

    move-object/from16 v5, p5

    move-object/from16 v46, v4

    move-object/from16 v45, v11

    move-object/from16 v43, v14

    move-object/from16 v44, v16

    move-object/from16 v16, v23

    move/from16 v42, v38

    move-object/from16 v47, v41

    move-object/from16 v11, p6

    move-object v4, v2

    move v14, v7

    move-object/from16 v2, v21

    move/from16 v7, p7

    .line 77
    invoke-static/range {v4 .. v19}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 78
    sget-object v4, LO0/c$a;->i:LO0/e;

    invoke-virtual {v1, v2, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    move-result-object v1

    .line 79
    sget v4, Lk8/P0;->c:F

    .line 80
    invoke-static {v1, v4, v4}, LS/D0;->b(LO0/i;FF)LO0/i;

    move-result-object v8

    .line 81
    new-instance v9, LSb/V$a;

    const/16 v1, 0x28

    int-to-float v10, v1

    .line 82
    new-instance v11, Lg8/a;

    const/16 v1, 0x9

    .line 83
    invoke-static {v1}, LO1/q;->k(I)J

    move-result-wide v12

    const/16 v1, 0xa

    .line 84
    invoke-static {v1}, LO1/q;->k(I)J

    move-result-wide v16

    const v14, 0x7f090041

    const/16 v15, 0x14

    .line 85
    invoke-direct/range {v11 .. v17}, Lg8/a;-><init>(JIIJ)V

    .line 86
    new-instance v12, Lg8/a;

    const/16 v1, 0x19

    .line 87
    invoke-static {v1}, LO1/q;->k(I)J

    move-result-wide v13

    .line 88
    invoke-static {v1}, LO1/q;->k(I)J

    move-result-wide v17

    const v15, 0x7f09001f

    const/16 v16, 0x14

    .line 89
    invoke-direct/range {v12 .. v18}, Lg8/a;-><init>(JIIJ)V

    const/4 v6, 0x6

    int-to-float v13, v6

    const/4 v1, 0x3

    int-to-float v14, v1

    const/4 v1, 0x2

    int-to-float v15, v1

    .line 90
    invoke-direct/range {v9 .. v15}, LSb/V$a;-><init>(FLg8/a;Lg8/a;FFF)V

    shr-int/lit8 v1, v27, 0x9

    and-int/lit8 v13, v1, 0x70

    const/16 v14, 0x8

    const/4 v11, 0x0

    move-object v10, v9

    move-object/from16 v12, v23

    move-object/from16 v9, p4

    .line 91
    invoke-static/range {v8 .. v14}, LSb/U;->a(LO0/i;Ljava/time/LocalDateTime;LSb/V$a;ZLz0/n;II)V

    move-object v13, v12

    const/4 v5, 0x1

    .line 92
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 93
    sget v7, Lk8/P0;->d:F

    add-float v22, v7, v4

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v23, 0x0

    const/16 v26, 0xe

    move-object/from16 v21, v2

    .line 94
    invoke-static/range {v21 .. v26}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v2

    move-object/from16 v36, v21

    const/high16 v4, 0x3f800000    # 1.0f

    float-to-double v7, v4

    const-wide/16 v9, 0x0

    cmpl-double v7, v7, v9

    if-lez v7, :cond_1c

    goto :goto_13

    .line 95
    :cond_1c
    const-string v7, "invalid weight; must be greater than zero"

    .line 96
    invoke-static {v7}, LT/a;->a(Ljava/lang/String;)V

    .line 97
    :goto_13
    new-instance v7, LS/x0;

    invoke-direct {v7, v4, v5}, LS/x0;-><init>(FZ)V

    .line 98
    invoke-interface {v2, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v2

    move-object/from16 v4, v39

    move-object/from16 v14, v43

    const/4 v9, 0x0

    .line 99
    invoke-static {v4, v14, v13, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v4

    .line 100
    iget-wide v7, v13, Lz0/q;->T:J

    .line 101
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 102
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    move-result-object v8

    .line 103
    invoke-static {v2, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 104
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 105
    iget-boolean v10, v13, Lz0/q;->S:Z

    if-eqz v10, :cond_1d

    move-object/from16 v10, v44

    .line 106
    invoke-virtual {v13, v10}, Lz0/q;->H(Loi/a;)V

    goto :goto_14

    .line 107
    :cond_1d
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 108
    :goto_14
    invoke-static {v4, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v11, v45

    .line 109
    invoke-static {v8, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v0, v46

    .line 110
    invoke-static {v7, v13, v0, v13, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    move-object/from16 v12, v47

    .line 111
    invoke-static {v2, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v0, 0x3a751ff7

    .line 112
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    if-eqz p1, :cond_1e

    move v0, v5

    .line 113
    invoke-static {v13}, LRb/a;->f(Lz0/n;)J

    move-result-wide v4

    .line 114
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 115
    invoke-virtual {v13, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 116
    check-cast v2, Lbc/g;

    .line 117
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 118
    invoke-virtual {v2, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    shr-int/lit8 v2, v27, 0x3

    and-int/lit8 v24, v2, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/4 v3, 0x0

    move/from16 v37, v6

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    move v14, v9

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    move-object/from16 v23, v13

    const/4 v13, 0x0

    move v2, v14

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v25, 0x6000

    const v26, 0x1bffa

    move v0, v2

    move-object/from16 v2, p1

    .line 119
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v13, v23

    goto :goto_15

    :cond_1e
    move/from16 v37, v6

    move v0, v9

    .line 120
    :goto_15
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    const v2, 0x3a754729

    .line 121
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    const-wide/16 v2, 0x0

    if-eqz p2, :cond_1f

    const/4 v4, 0x1

    .line 122
    invoke-static {v2, v3, v13, v4}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v5

    .line 123
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 124
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v7

    .line 125
    check-cast v7, Lbc/g;

    .line 126
    iget-object v7, v7, Lbc/g;->w:Lg8/a;

    .line 127
    invoke-virtual {v7, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    shr-int/lit8 v7, v27, 0x6

    and-int/lit8 v24, v7, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-wide v7, v2

    const/4 v3, 0x0

    move/from16 v48, v4

    move-wide v4, v5

    move-wide v8, v7

    const-wide/16 v6, 0x0

    move-wide v9, v8

    const/4 v8, 0x0

    move-wide v10, v9

    const/4 v9, 0x0

    move-wide v11, v10

    const/4 v10, 0x0

    move-wide v14, v11

    const-wide/16 v11, 0x0

    move-object/from16 v23, v13

    const/4 v13, 0x0

    move-wide v15, v14

    const/4 v14, 0x0

    move-wide/from16 v17, v15

    const-wide/16 v15, 0x0

    move-wide/from16 v18, v17

    const/16 v17, 0x0

    move-wide/from16 v25, v18

    const/16 v18, 0x0

    const/16 v19, 0x1

    move-wide/from16 v26, v25

    const/16 v25, 0x6000

    move-wide/from16 v29, v26

    const v26, 0x1bffa

    move-object/from16 v2, p2

    .line 128
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v13, v23

    .line 129
    :cond_1f
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    const v2, 0x3a757089

    .line 130
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    if-eqz p3, :cond_20

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    .line 131
    invoke-static {v3, v4, v13, v2}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v5

    .line 132
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 133
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v7

    .line 134
    check-cast v7, Lbc/g;

    .line 135
    iget-object v7, v7, Lbc/g;->w:Lg8/a;

    .line 136
    invoke-virtual {v7, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    and-int/lit8 v24, v1, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-wide/from16 v17, v3

    const/4 v3, 0x0

    move-wide v4, v5

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    move-object/from16 v23, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    move-wide/from16 v18, v17

    const/16 v17, 0x0

    move-wide/from16 v49, v18

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v25, 0x6000

    const v26, 0x1bffa

    move v1, v2

    move-object/from16 v2, p3

    .line 137
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v13, v23

    goto :goto_16

    :cond_20
    const/4 v1, 0x1

    .line 138
    :goto_16
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 139
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    const v2, 0x7f1406fa

    .line 140
    invoke-static {v13, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v2

    const v3, 0x1120a1b8

    .line 141
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 142
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    .line 143
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v3, v4, :cond_21

    .line 144
    invoke-static {v13}, LJ3/j;->c(Lz0/q;)LQ/l;

    move-result-object v3

    .line 145
    :cond_21
    move-object/from16 v30, v3

    check-cast v30, LQ/k;

    .line 146
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    const v3, 0x1120aefb

    .line 147
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    move/from16 v3, v42

    and-int/lit16 v3, v3, 0x380

    const/16 v5, 0x100

    if-ne v3, v5, :cond_22

    move v3, v1

    goto :goto_17

    :cond_22
    move v3, v0

    .line 148
    :goto_17
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_24

    if-ne v5, v4, :cond_23

    goto :goto_18

    :cond_23
    move-object/from16 v6, p12

    goto :goto_19

    .line 149
    :cond_24
    :goto_18
    new-instance v5, LSb/c6;

    const/4 v3, 0x1

    move-object/from16 v6, p12

    invoke-direct {v5, v3, v6}, LSb/c6;-><init>(ILoi/a;)V

    .line 150
    invoke-virtual {v13, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 151
    :goto_19
    move-object/from16 v34, v5

    check-cast v34, Loi/a;

    .line 152
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x1c

    move-object/from16 v29, v36

    .line 153
    invoke-static/range {v29 .. v35}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    move-result-object v3

    const v5, 0x1120bc73

    .line 154
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    .line 155
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_25

    if-ne v7, v4, :cond_26

    .line 156
    :cond_25
    new-instance v7, LSb/d6;

    const/4 v4, 0x2

    invoke-direct {v7, v2, v4}, LSb/d6;-><init>(Ljava/lang/String;I)V

    .line 157
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 158
    :cond_26
    check-cast v7, Loi/l;

    .line 159
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 160
    invoke-static {v3, v0, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v10

    const v0, 0x7f0804c2

    const/16 v2, 0x36

    .line 161
    invoke-static {v0, v13, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    move-result-object v8

    const-wide/16 v3, 0x0

    .line 162
    invoke-static {v3, v4, v13, v1}, LRb/a;->g(JLz0/n;I)J

    move-result-wide v11

    const/4 v15, 0x0

    const/4 v9, 0x0

    const/16 v14, 0x30

    .line 163
    invoke-static/range {v8 .. v15}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 164
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    .line 165
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    move-object/from16 v11, v28

    .line 166
    :goto_1a
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    move-result-object v15

    if-eqz v15, :cond_27

    new-instance v0, Lk8/N0;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p9

    move/from16 v12, p11

    move/from16 v14, p14

    move-object v13, v6

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v14}, Lk8/N0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;FLa0/g;ZLj7/a;ILoi/a;I)V

    .line 167
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    :cond_27
    return-void
.end method
