.class public final Lcom/apple/android/music/replayinapp/o;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/replayinapp/s;Lcom/apple/android/music/replayinapp/r;Lcom/apple/android/music/replayinapp/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lwa/B0;Lwa/E0;Loi/l;Loi/l;Loi/l;Loi/q;Loi/q;Loi/p;Loi/p;Loi/a;Loi/l;Lz0/n;I)V
    .locals 29

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v0, p13

    move-object/from16 v15, p14

    const-string v4, "yearSelectorUiState"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "tabBarUiState"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "mainContentUiState"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "shaderBitmapHolder"

    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onYearSelected"

    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onTabSelected"

    invoke-static {v8, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onHeaderClicked"

    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onLockupClicked"

    invoke-static {v10, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onLockupLongClicked"

    invoke-static {v11, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onHighlightReelClicked"

    invoke-static {v12, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onLockupShareClicked"

    invoke-static {v13, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onRetryButtonClicked"

    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onAppBarActionItemClicked"

    invoke-static {v15, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x255a379a

    move-object/from16 v5, p15

    .line 1
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    const/16 v16, 0x4

    if-eqz v5, :cond_0

    move/from16 v5, v16

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int v5, p16, v5

    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    const/16 v18, 0x10

    const/16 v19, 0x20

    if-eqz v17, :cond_1

    move/from16 v17, v19

    goto :goto_1

    :cond_1
    move/from16 v17, v18

    :goto_1
    or-int v5, v5, v17

    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    const/16 v20, 0x80

    const/16 v21, 0x100

    if-eqz v17, :cond_2

    move/from16 v17, v21

    goto :goto_2

    :cond_2
    move/from16 v17, v20

    :goto_2
    or-int v5, v5, v17

    move-object/from16 v14, p3

    invoke-virtual {v4, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    const/16 v22, 0x400

    const/16 v23, 0x800

    if-eqz v17, :cond_3

    move/from16 v17, v23

    goto :goto_3

    :cond_3
    move/from16 v17, v22

    :goto_3
    or-int v5, v5, v17

    move-object/from16 v2, p4

    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    const/16 v24, 0x2000

    const/16 v25, 0x4000

    if-eqz v17, :cond_4

    move/from16 v17, v25

    goto :goto_4

    :cond_4
    move/from16 v17, v24

    :goto_4
    or-int v5, v5, v17

    invoke-virtual {v4, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_5

    const/high16 v17, 0x20000

    goto :goto_5

    :cond_5
    const/high16 v17, 0x10000

    :goto_5
    or-int v5, v5, v17

    invoke-virtual {v4, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_6

    const/high16 v17, 0x100000

    goto :goto_6

    :cond_6
    const/high16 v17, 0x80000

    :goto_6
    or-int v5, v5, v17

    invoke-virtual {v4, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_7

    const/high16 v17, 0x800000

    goto :goto_7

    :cond_7
    const/high16 v17, 0x400000

    :goto_7
    or-int v5, v5, v17

    invoke-virtual {v4, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_8

    const/high16 v17, 0x4000000

    goto :goto_8

    :cond_8
    const/high16 v17, 0x2000000

    :goto_8
    or-int v5, v5, v17

    invoke-virtual {v4, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_9

    const/high16 v17, 0x20000000

    goto :goto_9

    :cond_9
    const/high16 v17, 0x10000000

    :goto_9
    or-int v5, v5, v17

    invoke-virtual {v4, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_a

    goto :goto_a

    :cond_a
    const/16 v16, 0x2

    :goto_a
    invoke-virtual {v4, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_b

    move/from16 v18, v19

    :cond_b
    or-int v16, v16, v18

    invoke-virtual {v4, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_c

    move/from16 v20, v21

    :cond_c
    or-int v16, v16, v20

    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_d

    move/from16 v22, v23

    :cond_d
    or-int v16, v16, v22

    invoke-virtual {v4, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_e

    move/from16 v24, v25

    :cond_e
    or-int v2, v16, v24

    const v16, 0x12492493

    and-int v5, v5, v16

    const v3, 0x12492492

    if-ne v5, v3, :cond_10

    and-int/lit16 v3, v2, 0x2493

    const/16 v5, 0x2492

    if-ne v3, v5, :cond_10

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v3

    if-nez v3, :cond_f

    goto :goto_c

    .line 2
    :cond_f
    invoke-virtual {v4}, Lz0/q;->I()V

    :goto_b
    move-object v3, v4

    goto/16 :goto_e

    .line 3
    :cond_10
    :goto_c
    instance-of v3, v1, Lcom/apple/android/music/replayinapp/s$b;

    const/4 v5, 0x0

    if-eqz v3, :cond_11

    const v2, -0x73d0ecad

    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 4
    invoke-static {v2, v4, v5, v3}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 5
    invoke-virtual {v4, v5}, Lz0/q;->Y(Z)V

    goto :goto_b

    .line 6
    :cond_11
    instance-of v3, v1, Lcom/apple/android/music/replayinapp/s$c;

    if-eqz v3, :cond_12

    const v2, -0x73cf7052

    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x7

    move-object/from16 v19, v4

    .line 7
    invoke-static/range {v16 .. v21}, LSb/f1;->c(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;II)V

    move-object/from16 v3, v19

    .line 8
    invoke-virtual {v3, v5}, Lz0/q;->Y(Z)V

    goto/16 :goto_e

    :cond_12
    move-object v3, v4

    .line 9
    instance-of v4, v1, Lcom/apple/android/music/replayinapp/s$a;

    if-eqz v4, :cond_13

    const v4, -0x73cc112a

    invoke-virtual {v3, v4}, Lz0/q;->P(I)V

    .line 10
    move-object v4, v1

    check-cast v4, Lcom/apple/android/music/replayinapp/s$a;

    shr-int/lit8 v2, v2, 0x6

    and-int/lit8 v2, v2, 0x70

    .line 11
    iget-object v4, v4, Lcom/apple/android/music/replayinapp/s$a;->a:Ljava/util/List;

    invoke-static {v4, v0, v3, v2, v5}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 12
    invoke-virtual {v3, v5}, Lz0/q;->Y(Z)V

    goto/16 :goto_e

    .line 13
    :cond_13
    instance-of v2, v1, Lcom/apple/android/music/replayinapp/s$d;

    if-eqz v2, :cond_16

    const v2, -0x73c64548

    invoke-virtual {v3, v2}, Lz0/q;->P(I)V

    .line 14
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    const/high16 v4, 0x3f800000    # 1.0f

    .line 15
    invoke-static {v2, v4}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v2

    .line 16
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 17
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v4

    .line 18
    iget-wide v5, v3, Lz0/q;->T:J

    .line 19
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 20
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    move-result-object v6

    .line 21
    invoke-static {v2, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 22
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    sget-object v0, Lo1/g$a;->b:Lo1/E$a;

    .line 24
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 25
    iget-boolean v1, v3, Lz0/q;->S:Z

    if-eqz v1, :cond_14

    .line 26
    invoke-virtual {v3, v0}, Lz0/q;->H(Loi/a;)V

    goto :goto_d

    .line 27
    :cond_14
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 28
    :goto_d
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 29
    invoke-static {v4, v0, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 31
    invoke-static {v6, v0, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 32
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 33
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 34
    invoke-static {v3, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 35
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 36
    invoke-static {v3, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 37
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 38
    invoke-static {v2, v0, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 39
    invoke-static {v3}, LGj/f;->m(Lz0/n;)Lmh/w;

    move-result-object v4

    .line 40
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 41
    invoke-virtual {v0, v4}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object v0

    move-object v1, v0

    .line 42
    new-instance v0, Lwa/X;

    move-object/from16 v5, p0

    move-object/from16 v2, p1

    move-object/from16 v27, v1

    move-object/from16 v26, v3

    move-object v6, v7

    move-object v1, v14

    move-object/from16 v3, p2

    move-object/from16 v7, p4

    move-object v14, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v9

    move-object v9, v8

    move-object/from16 v8, p5

    invoke-direct/range {v0 .. v15}, Lwa/X;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/replayinapp/r;Lcom/apple/android/music/replayinapp/b;Lmh/w;Lcom/apple/android/music/replayinapp/s;Loi/l;Lwa/B0;Lwa/E0;Loi/l;Loi/l;Loi/q;Loi/q;Loi/p;Loi/p;Loi/l;)V

    const v1, 0x7f87573f

    move-object/from16 v3, v26

    const/4 v2, 0x1

    invoke-static {v1, v2, v0, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    const/16 v1, 0x38

    move-object/from16 v4, v27

    invoke-static {v4, v0, v3, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 43
    invoke-virtual {v3, v2}, Lz0/q;->Y(Z)V

    const/4 v0, 0x0

    .line 44
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    .line 45
    :goto_e
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_15

    move-object v1, v0

    new-instance v0, Lwa/V;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move/from16 v16, p16

    move-object/from16 v28, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v16}, Lwa/V;-><init>(Lcom/apple/android/music/replayinapp/s;Lcom/apple/android/music/replayinapp/r;Lcom/apple/android/music/replayinapp/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lwa/B0;Lwa/E0;Loi/l;Loi/l;Loi/l;Loi/q;Loi/q;Loi/p;Loi/p;Loi/a;Loi/l;I)V

    move-object/from16 v1, v28

    .line 46
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_15
    return-void

    :cond_16
    move v0, v5

    const v1, -0x6f173275

    .line 47
    invoke-static {v1, v3, v0}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    move-result-object v0

    .line 48
    throw v0
.end method
