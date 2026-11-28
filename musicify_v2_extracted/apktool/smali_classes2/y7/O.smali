.class public final Ly7/O;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/j;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 33

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    move-object/from16 v8, p3

    move/from16 v9, p6

    const-string v3, "mediaEntity"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "playlistAudioPreviewState"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v3, 0x38ea66d1

    move-object/from16 v4, p5

    .line 1
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    move-result-object v15

    and-int/lit8 v3, v9, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v9

    goto :goto_1

    :cond_1
    move v3, v9

    :goto_1
    and-int/lit8 v4, v9, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v15, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v3, v4

    :cond_3
    and-int/lit16 v4, v9, 0x180

    if-nez v4, :cond_5

    invoke-virtual {v15, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v3, v4

    :cond_5
    and-int/lit16 v4, v9, 0xc00

    if-nez v4, :cond_7

    invoke-virtual {v15, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x800

    goto :goto_4

    :cond_6
    const/16 v4, 0x400

    :goto_4
    or-int/2addr v3, v4

    :cond_7
    and-int/lit16 v4, v9, 0x6000

    move-object/from16 v12, p4

    if-nez v4, :cond_9

    invoke-virtual {v15, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    const/16 v4, 0x4000

    goto :goto_5

    :cond_8
    const/16 v4, 0x2000

    :goto_5
    or-int/2addr v3, v4

    :cond_9
    move v13, v3

    and-int/lit16 v3, v13, 0x2493

    const/16 v4, 0x2492

    if-ne v3, v4, :cond_b

    invoke-virtual {v15}, Lz0/q;->j()Z

    move-result v3

    if-nez v3, :cond_a

    goto :goto_6

    .line 2
    :cond_a
    invoke-virtual {v15}, Lz0/q;->I()V

    goto/16 :goto_13

    .line 3
    :cond_b
    :goto_6
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 4
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 5
    move-object v14, v3

    check-cast v14, Landroid/content/Context;

    .line 6
    sget-object v3, Lq3/c;->a:Lz0/O0;

    .line 7
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 8
    move-object v5, v3

    check-cast v5, Landroidx/lifecycle/C;

    const v3, -0xf1bf663

    invoke-virtual {v15, v3}, Lz0/q;->P(I)V

    .line 9
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    .line 10
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v3, v4, :cond_c

    .line 11
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v3

    .line 12
    invoke-virtual {v15, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 13
    :cond_c
    check-cast v3, Lz0/t0;

    const/4 v6, 0x0

    .line 14
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    const v7, -0xf1befd6

    .line 15
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 16
    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v7

    .line 17
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v10

    if-nez v7, :cond_d

    if-ne v10, v4, :cond_e

    .line 18
    :cond_d
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v10

    .line 19
    invoke-virtual {v15, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 20
    :cond_e
    check-cast v10, Lz0/t0;

    .line 21
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 22
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 23
    invoke-virtual {v15, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v16

    .line 24
    move-object/from16 v6, v16

    check-cast v6, Lbc/a;

    .line 25
    iget-wide v11, v6, Lbc/a;->p:J

    .line 26
    invoke-static {v11, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->A(J)Ljava/lang/String;

    move-result-object v6

    const v11, -0xf1bd164

    .line 27
    invoke-virtual {v15, v11}, Lz0/q;->P(I)V

    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v15, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    .line 28
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_10

    if-ne v12, v4, :cond_f

    goto :goto_7

    :cond_f
    move-object v11, v3

    move-object/from16 v22, v7

    move-object v6, v10

    move-object v3, v2

    move-object v10, v4

    move-object v2, v12

    const/4 v12, 0x0

    goto :goto_8

    .line 29
    :cond_10
    :goto_7
    new-instance v2, LR4/f;

    move-object v11, v7

    const/4 v7, 0x2

    move-object v12, v10

    move-object v10, v4

    move-object v4, v6

    move-object v6, v12

    move-object/from16 v22, v11

    const/4 v12, 0x0

    move-object v11, v3

    move-object/from16 v3, p1

    invoke-direct/range {v2 .. v7}, LR4/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 30
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 31
    :goto_8
    check-cast v2, Loi/l;

    .line 32
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 33
    invoke-static {v3, v5, v2, v15}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    const/16 v2, 0x30

    if-eqz v8, :cond_11

    const/16 v4, 0x20

    int-to-float v4, v4

    :goto_9
    move v5, v4

    goto :goto_a

    :cond_11
    int-to-float v4, v2

    goto :goto_9

    :goto_a
    int-to-float v2, v2

    .line 34
    invoke-static {v1, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v2

    .line 35
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 36
    invoke-static {v4, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v7

    move/from16 v16, v13

    .line 37
    iget-wide v12, v15, Lz0/q;->T:J

    .line 38
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    .line 39
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    move-result-object v13

    .line 40
    invoke-static {v2, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 41
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v18, v4

    .line 42
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 43
    invoke-virtual {v15}, Lz0/q;->G()V

    move-object/from16 v19, v6

    .line 44
    iget-boolean v6, v15, Lz0/q;->S:Z

    if-eqz v6, :cond_12

    .line 45
    invoke-virtual {v15, v4}, Lz0/q;->H(Loi/a;)V

    goto :goto_b

    .line 46
    :cond_12
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 47
    :goto_b
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 48
    invoke-static {v7, v4, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 49
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 50
    invoke-static {v13, v4, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 51
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 52
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 53
    invoke-static {v15, v4, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 54
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 55
    invoke-static {v15, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 56
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 57
    invoke-static {v2, v4, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 58
    sget-object v2, LS/q;->a:LS/q;

    const v4, -0x113e3d82

    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 59
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    const/4 v6, 0x0

    if-ne v4, v10, :cond_13

    .line 60
    new-instance v4, Lz0/z0;

    invoke-direct {v4, v6}, Lz0/z0;-><init>(F)V

    .line 61
    invoke-virtual {v15, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 62
    :cond_13
    check-cast v4, Lz0/q0;

    const/4 v12, 0x0

    .line 63
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 64
    invoke-static {v1, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v7

    const/4 v12, 0x5

    int-to-float v12, v12

    .line 65
    invoke-static {v12}, La0/h;->a(F)La0/g;

    move-result-object v12

    invoke-static {v7, v12}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    move-result-object v7

    .line 66
    sget-object v12, LO0/c$a;->e:LO0/e;

    if-eqz v8, :cond_14

    move-object/from16 v13, v18

    :goto_c
    const/4 v6, 0x2

    goto :goto_d

    :cond_14
    move-object v13, v12

    goto :goto_c

    :goto_d
    invoke-static {v7, v13, v6}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    move-result-object v23

    const v6, -0x113e0d01

    .line 67
    invoke-virtual {v15, v6}, Lz0/q;->P(I)V

    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v15, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    .line 68
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_15

    if-ne v7, v10, :cond_16

    .line 69
    :cond_15
    new-instance v7, Ly7/J;

    invoke-direct {v7, v3, v0, v11}, Ly7/J;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/j;Lz0/t0;)V

    .line 70
    invoke-virtual {v15, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 71
    :cond_16
    move-object/from16 v27, v7

    check-cast v27, Loi/a;

    const/4 v6, 0x0

    .line 72
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v24, 0x0

    const/16 v28, 0xf

    .line 73
    invoke-static/range {v23 .. v28}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    move-result-object v6

    .line 74
    new-instance v7, Li6/g$a;

    invoke-direct {v7, v14}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 75
    invoke-interface/range {v19 .. v19}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 76
    invoke-static {v13}, Li7/a;->k(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_17

    .line 77
    invoke-interface/range {v19 .. v19}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    const/4 v14, 0x0

    .line 78
    invoke-static {v14, v14, v13}, Li7/h;->a(IILjava/lang/String;)Ljava/io/File;

    move-result-object v13

    goto :goto_e

    :cond_17
    const/4 v14, 0x0

    .line 79
    invoke-interface/range {v19 .. v19}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 80
    :goto_e
    iput-object v13, v7, Li6/g$a;->c:Ljava/lang/Object;

    const v13, 0x7f0807f0

    .line 81
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iput-object v13, v7, Li6/g$a;->q:Ljava/lang/Integer;

    const/4 v13, 0x0

    .line 82
    iput-object v13, v7, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 83
    invoke-virtual {v7}, Li6/g$a;->a()Li6/g;

    move-result-object v7

    const v13, 0x7f140112

    .line 84
    invoke-static {v15, v13}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v13

    move/from16 v17, v14

    const/4 v14, 0x0

    move/from16 v18, v16

    const/16 v16, 0x0

    move-object/from16 v19, v11

    move-object v11, v13

    const/4 v13, 0x0

    move/from16 v20, v17

    const/16 v17, 0xff8

    move-object/from16 v31, v12

    move-object v12, v6

    move-object v6, v10

    move-object v10, v7

    move-object/from16 v7, v31

    .line 85
    invoke-static/range {v10 .. v17}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    const v10, -0x113da6eb

    invoke-virtual {v15, v10}, Lz0/q;->P(I)V

    .line 86
    sget-object v10, LO0/c$a;->i:LO0/e;

    sget-object v11, LO0/i$a;->a:LO0/i$a;

    const/4 v12, 0x6

    if-eqz v8, :cond_18

    move-object v13, v2

    .line 87
    invoke-virtual {v13, v11, v10}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    move-result-object v2

    shr-int/lit8 v14, v18, 0x6

    and-int/lit16 v14, v14, 0x3f0

    move-object/from16 v29, v13

    move-object v13, v3

    move-object v3, v8

    move-object/from16 v8, v29

    move-object/from16 v29, v4

    move-object/from16 v30, v7

    move v7, v14

    move-object/from16 v4, p4

    move-object v14, v6

    move-object v6, v15

    move/from16 v15, v20

    .line 88
    invoke-static/range {v2 .. v7}, Ls7/y;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;FLz0/n;I)V

    goto :goto_f

    :cond_18
    move-object v8, v2

    move-object v13, v3

    move-object/from16 v29, v4

    move-object v14, v6

    move-object/from16 v30, v7

    move-object v6, v15

    move/from16 v15, v20

    .line 89
    :goto_f
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    .line 90
    iget-object v2, v0, Lq7/j;->b:LQj/j0;

    invoke-static {v2, v6}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    move-result-object v2

    .line 91
    iget-object v3, v0, Lq7/j;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-ne v3, v13, :cond_19

    .line 92
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    goto :goto_10

    :cond_19
    const/4 v2, 0x0

    :goto_10
    const v3, -0x113d5f27

    .line 93
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    invoke-virtual {v6, v2}, Lz0/q;->d(F)Z

    move-result v3

    .line 94
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_1b

    if-ne v4, v14, :cond_1a

    goto :goto_11

    :cond_1a
    move-object/from16 v3, v29

    goto :goto_12

    .line 95
    :cond_1b
    :goto_11
    new-instance v4, Ly7/K;

    move-object/from16 v3, v29

    invoke-direct {v4, v2, v3}, Ly7/K;-><init>(FLz0/q0;)V

    .line 96
    invoke-virtual {v6, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 97
    :goto_12
    check-cast v4, Loi/a;

    .line 98
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    move-object/from16 v7, v30

    .line 99
    invoke-virtual {v8, v11, v7}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    move-result-object v2

    const/16 v5, 0x24

    int-to-float v5, v5

    .line 100
    invoke-static {v2, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v2

    .line 101
    invoke-virtual {v8, v2, v10}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    move-result-object v2

    .line 102
    invoke-interface {v3}, Lz0/q0;->a()F

    move-result v5

    invoke-static {v2, v5}, LR6/b;->d(LO0/i;F)LO0/i;

    move-result-object v2

    move-object/from16 v5, v22

    .line 103
    invoke-virtual {v6, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v10

    .line 104
    check-cast v10, Lbc/a;

    .line 105
    iget-wide v12, v10, Lbc/a;->l:J

    .line 106
    invoke-virtual {v6, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v10

    .line 107
    check-cast v10, Lbc/a;

    .line 108
    iget-wide v0, v10, Lbc/a;->B:J

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object v10, v14

    const/4 v14, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x68

    move-wide/from16 v31, v0

    move v1, v15

    move-wide/from16 v15, v31

    move-object/from16 v31, v11

    move-object v11, v2

    move-object/from16 v2, v31

    move-object/from16 v0, v19

    move-object/from16 v19, v6

    move-object v6, v10

    move-object v10, v4

    const/4 v4, 0x6

    .line 109
    invoke-static/range {v10 .. v21}, Lw0/w3;->b(Loi/a;LO0/i;JFJIFLz0/n;II)V

    move-object/from16 v15, v19

    const v10, 0x7f08035d

    .line 110
    invoke-static {v10, v15, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    move-result-object v10

    .line 111
    invoke-virtual {v8, v2, v7}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    move-result-object v2

    .line 112
    invoke-interface {v3}, Lz0/q0;->a()F

    move-result v3

    invoke-static {v2, v3}, LR6/b;->d(LO0/i;F)LO0/i;

    move-result-object v12

    .line 113
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 114
    check-cast v2, Lbc/a;

    .line 115
    iget-wide v13, v2, Lbc/a;->l:J

    const/16 v17, 0x0

    .line 116
    const-string v11, ""

    const/16 v16, 0x38

    invoke-static/range {v10 .. v17}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    const v2, -0x113cf106

    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 117
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1e

    const v2, 0x7f1407d3

    .line 118
    invoke-static {v15, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v11

    const v2, 0x7f1407a7

    .line 119
    invoke-static {v15, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v12

    const v2, -0x113cc3c7

    .line 120
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 121
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v6, :cond_1c

    .line 122
    new-instance v2, LG5/d;

    const/16 v3, 0xc

    invoke-direct {v2, v0, v3}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 123
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 124
    :cond_1c
    check-cast v2, Loi/a;

    const v3, -0x113ccfc7

    .line 125
    invoke-static {v3, v15, v1}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v6, :cond_1d

    .line 126
    new-instance v3, LG5/e;

    const/16 v4, 0x9

    invoke-direct {v3, v0, v4}, LG5/e;-><init>(Ljava/lang/Object;I)V

    .line 127
    invoke-virtual {v15, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    :cond_1d
    move-object/from16 v16, v3

    check-cast v16, Loi/a;

    .line 129
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    const/4 v14, 0x0

    const/16 v17, 0x0

    const/4 v10, 0x0

    const/4 v13, 0x0

    const v19, 0xd86000

    const/16 v20, 0x129

    move-object/from16 v18, v15

    move-object v15, v2

    .line 130
    invoke-static/range {v10 .. v20}, Lcom/apple/android/music/ui/modal/z;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/a;Lz0/n;II)V

    move-object/from16 v15, v18

    .line 131
    :cond_1e
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    const/4 v0, 0x1

    .line 132
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 133
    :goto_13
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    move-result-object v8

    if-eqz v8, :cond_1f

    new-instance v0, LWb/i;

    const/4 v7, 0x1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move v6, v9

    invoke-direct/range {v0 .. v7}, LWb/i;-><init>(LO0/i;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 134
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    :cond_1f
    return-void
.end method

.method public static final b(Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroidx/lifecycle/C;Loi/p;)LF7/z;
    .locals 7

    .line 1
    const-string v0, "artworkBgColor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lifecycleOwner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 12
    .line 13
    new-instance v3, Landroidx/lifecycle/MutableLiveData;

    .line 14
    .line 15
    invoke-direct {v3}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x4

    .line 21
    move-object v2, p0

    .line 22
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, Ly7/I;

    .line 26
    .line 27
    invoke-direct {p0, v2, p3, p1}, Ly7/I;-><init>(Lcom/apple/android/music/model/CollectionItemView;Loi/p;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 35
    .line 36
    .line 37
    sget-object p1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 43
    .line 44
    .line 45
    new-instance p1, LF7/z;

    .line 46
    .line 47
    const/4 p2, 0x6

    .line 48
    invoke-direct {p1, v1, p2, p0}, LF7/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-object p1
.end method
