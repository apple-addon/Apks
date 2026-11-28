.class public final Lk8/S1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/concerts/y;Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;Loi/p;Loi/q;Loi/q;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Lj8/C;Loi/l;Ljava/util/List;Lz0/n;I)V
    .locals 54

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v11, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v5, p8

    move-object/from16 v13, p10

    move-object/from16 v14, p11

    move-object/from16 v15, p12

    move-object/from16 v0, p13

    move-object/from16 v6, p14

    move-object/from16 v9, p15

    move-object/from16 v10, p17

    const-string v12, "shelvesUiState"

    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onDatesUpdated"

    invoke-static {v2, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onGenresUpdated"

    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "genreFilterState"

    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onHeaderClicked"

    invoke-static {v7, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onLockupClicked"

    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onLockupLongClicked"

    invoke-static {v5, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "showDateBottomSheetState"

    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "showGenresBottomSheet"

    invoke-static {v14, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "dismissGenresBottomSheet"

    invoke-static {v15, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onShowLocationPicker"

    invoke-static {v0, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onRemoveFiltersClicked"

    invoke-static {v6, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onLocationUpdated"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "dismissLocationTooltip"

    invoke-static {v10, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, -0x3a99d9c1

    move-object/from16 v10, p19

    .line 1
    invoke-interface {v10, v12}, Lz0/n;->i(I)Lz0/q;

    move-result-object v10

    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    move/from16 p19, v12

    if-eqz p19, :cond_0

    const/16 v17, 0x4

    goto :goto_0

    :cond_0
    const/16 v17, 0x2

    :goto_0
    or-int v17, p20, v17

    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    const/16 v19, 0x10

    if-eqz v18, :cond_1

    const/16 v18, 0x20

    goto :goto_1

    :cond_1
    move/from16 v18, v19

    :goto_1
    or-int v17, v17, v18

    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    const/16 v20, 0x80

    const/16 v21, 0x20

    if-eqz v18, :cond_2

    const/16 v18, 0x100

    goto :goto_2

    :cond_2
    move/from16 v18, v20

    :goto_2
    or-int v17, v17, v18

    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    const/16 v22, 0x400

    if-eqz v18, :cond_3

    const/16 v18, 0x800

    goto :goto_3

    :cond_3
    move/from16 v18, v22

    :goto_3
    or-int v17, v17, v18

    move-object/from16 v12, p4

    invoke-virtual {v10, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v23

    const/16 v24, 0x2000

    if-eqz v23, :cond_4

    const/16 v23, 0x4000

    goto :goto_4

    :cond_4
    move/from16 v23, v24

    :goto_4
    or-int v17, v17, v23

    invoke-virtual {v10, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v23

    const/high16 v25, 0x10000

    const/high16 v26, 0x20000

    if-eqz v23, :cond_5

    move/from16 v23, v26

    goto :goto_5

    :cond_5
    move/from16 v23, v25

    :goto_5
    or-int v17, v17, v23

    invoke-virtual {v10, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v23

    const/high16 v27, 0x80000

    if-eqz v23, :cond_6

    const/high16 v23, 0x100000

    goto :goto_6

    :cond_6
    move/from16 v23, v27

    :goto_6
    or-int v17, v17, v23

    invoke-virtual {v10, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v23

    const/high16 v28, 0x400000

    if-eqz v23, :cond_7

    const/high16 v23, 0x800000

    goto :goto_7

    :cond_7
    move/from16 v23, v28

    :goto_7
    or-int v17, v17, v23

    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v23

    const/high16 v29, 0x2000000

    if-eqz v23, :cond_8

    const/high16 v23, 0x4000000

    goto :goto_8

    :cond_8
    move/from16 v23, v29

    :goto_8
    or-int v17, v17, v23

    move-object/from16 v2, p9

    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_9

    const/high16 v30, 0x20000000

    goto :goto_9

    :cond_9
    const/high16 v30, 0x10000000

    :goto_9
    or-int v3, v17, v30

    invoke-virtual {v10, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_a

    const/16 v17, 0x4

    goto :goto_a

    :cond_a
    const/16 v17, 0x2

    :goto_a
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_b

    move/from16 v19, v21

    :cond_b
    or-int v17, v17, v19

    invoke-virtual {v10, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_c

    const/16 v20, 0x100

    :cond_c
    or-int v17, v17, v20

    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_d

    const/16 v22, 0x800

    :cond_d
    or-int v17, v17, v22

    invoke-virtual {v10, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_e

    const/16 v24, 0x4000

    :cond_e
    or-int v17, v17, v24

    invoke-virtual {v10, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_f

    move/from16 v25, v26

    :cond_f
    or-int v17, v17, v25

    move-object/from16 v0, p16

    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_10

    const/high16 v27, 0x100000

    :cond_10
    or-int v17, v17, v27

    move-object/from16 v0, p17

    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_11

    const/high16 v28, 0x800000

    :cond_11
    or-int v17, v17, v28

    move-object/from16 v0, p18

    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_12

    const/high16 v29, 0x4000000

    :cond_12
    or-int v0, v17, v29

    const v17, 0x12492493

    and-int v4, v3, v17

    const v5, 0x12492492

    if-ne v4, v5, :cond_14

    const v4, 0x2492493

    and-int/2addr v4, v0

    const v5, 0x2492492

    if-ne v4, v5, :cond_14

    invoke-virtual {v10}, Lz0/q;->j()Z

    move-result v4

    if-nez v4, :cond_13

    goto :goto_b

    .line 2
    :cond_13
    invoke-virtual {v10}, Lz0/q;->I()V

    move-object v11, v10

    move-object v10, v6

    move-object v6, v11

    move-object/from16 v14, p13

    move-object/from16 v11, p18

    move-object v12, v1

    goto/16 :goto_25

    :cond_14
    :goto_b
    const/4 v4, 0x0

    const/4 v5, 0x3

    .line 3
    invoke-static {v4, v10, v5}, LU/O;->a(ILz0/n;I)LU/L;

    move-result-object v6

    .line 4
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 5
    invoke-virtual {v10, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 6
    check-cast v5, Lbc/l;

    .line 7
    iget v5, v5, Lbc/l;->b:F

    const/16 v20, 0x0

    .line 8
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v7, v4

    .line 9
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    move-wide/from16 v24, v7

    int-to-long v7, v4

    shl-long v24, v24, v21

    const-wide v26, 0xffffffffL

    and-long v7, v7, v26

    or-long v7, v24, v7

    .line 10
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v12, v4

    .line 11
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    move-wide/from16 v24, v12

    int-to-long v12, v4

    shl-long v24, v24, v21

    and-long v12, v12, v26

    or-long v12, v24, v12

    .line 12
    invoke-static {v7, v8, v12, v13}, LL0/a;->e(JJ)LU0/d;

    move-result-object v4

    const v7, -0x70011f5d

    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 13
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    .line 14
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v7, v8, :cond_15

    .line 15
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v7

    .line 16
    invoke-virtual {v10, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 17
    :cond_15
    check-cast v7, Lz0/t0;

    const v4, -0x70011673

    const/4 v12, 0x0

    .line 18
    invoke-static {v4, v10, v12}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v8, :cond_16

    .line 19
    new-instance v4, Lcb/Y;

    const/4 v13, 0x1

    invoke-direct {v4, v6, v13}, Lcb/Y;-><init>(LU/L;I)V

    invoke-static {v4}, LC4/f;->f(Loi/a;)Lz0/M;

    move-result-object v4

    .line 20
    invoke-virtual {v10, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 21
    :cond_16
    move-object/from16 v22, v4

    check-cast v22, Lz0/D1;

    .line 22
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 23
    sget-object v4, LRb/n;->i:Lz0/E1;

    .line 24
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LN8/q;

    .line 25
    invoke-interface {v4}, LN8/q;->getMetricImpressionLogger()LN8/d;

    move-result-object v4

    .line 26
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    const-string v12, "concert_hub_screen"

    invoke-static {v13, v12, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    move-result-object v12

    move-object/from16 v24, v6

    .line 27
    sget-object v6, LO0/c$a;->a:LO0/e;

    move-object/from16 v25, v7

    const/4 v7, 0x0

    .line 28
    invoke-static {v6, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v9

    move-object/from16 v26, v6

    .line 29
    iget-wide v6, v10, Lz0/q;->T:J

    .line 30
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    .line 31
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    move-result-object v7

    .line 32
    invoke-static {v12, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v12

    .line 33
    sget-object v27, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v27, v6

    .line 34
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 35
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 36
    iget-boolean v14, v10, Lz0/q;->S:Z

    if-eqz v14, :cond_17

    .line 37
    invoke-virtual {v10, v6}, Lz0/q;->H(Loi/a;)V

    goto :goto_c

    .line 38
    :cond_17
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 39
    :goto_c
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 40
    invoke-static {v9, v14, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 41
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 42
    invoke-static {v7, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 43
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    .line 44
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 45
    invoke-static {v10, v7, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 46
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 47
    invoke-static {v10, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    move-object/from16 v27, v8

    .line 48
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 49
    invoke-static {v12, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 50
    invoke-static {v10}, LGj/f;->m(Lz0/n;)Lmh/w;

    move-result-object v12

    move-object/from16 v28, v4

    const v4, -0x20e9b40b

    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    const/high16 v4, 0x3f800000    # 1.0f

    move/from16 v29, v5

    .line 51
    invoke-static {v13, v4}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v5

    const/4 v4, 0x6

    move-object/from16 v31, v13

    move/from16 v13, v20

    .line 52
    invoke-static {v5, v12, v13, v4}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    move-result-object v32

    const v5, -0x20e9af83

    .line 53
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 54
    instance-of v5, v1, Lcom/apple/android/music/concerts/y$f;

    const/16 v13, 0x180

    if-eqz v5, :cond_18

    move/from16 v39, v5

    move-object/from16 v40, v12

    const/4 v4, 0x0

    :goto_d
    move-object/from16 v1, v32

    goto :goto_e

    .line 55
    :cond_18
    sget-object v33, LSb/v;->a:LSb/v;

    invoke-virtual/range {v33 .. v33}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v39, v5

    move-object/from16 v40, v12

    const/4 v1, 0x3

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static {v4, v5, v10, v13, v1}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    move-result-object v12

    const/16 v35, 0x0

    .line 56
    iget v1, v12, LS/T0;->e:F

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v37, 0x7

    move/from16 v36, v1

    invoke-static/range {v32 .. v37}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v32

    goto :goto_d

    .line 57
    :goto_e
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 58
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 59
    sget-object v5, LS/e;->c:LS/e$l;

    .line 60
    sget-object v12, LO0/c$a;->m:LO0/e$a;

    .line 61
    invoke-static {v5, v12, v10, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v5

    move-object v4, v14

    .line 62
    iget-wide v13, v10, Lz0/q;->T:J

    .line 63
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    .line 64
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    move-result-object v14

    .line 65
    invoke-static {v1, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 66
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 67
    iget-boolean v12, v10, Lz0/q;->S:Z

    if-eqz v12, :cond_19

    .line 68
    invoke-virtual {v10, v6}, Lz0/q;->H(Loi/a;)V

    goto :goto_f

    .line 69
    :cond_19
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 70
    :goto_f
    invoke-static {v5, v4, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 71
    invoke-static {v14, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 72
    invoke-static {v13, v10, v15, v10, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 73
    invoke-static {v1, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 74
    sget-object v1, LS/B;->a:LS/B;

    if-eqz v39, :cond_1a

    const v12, -0x29f7bdd9

    .line 75
    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 76
    sget-object v12, LSb/v;->a:LSb/v;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v5, 0x180

    const/4 v12, 0x0

    const/4 v13, 0x3

    const/4 v14, 0x0

    invoke-static {v12, v14, v10, v5, v13}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    move-result-object v14

    .line 77
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    const/4 v5, 0x1

    :goto_10
    move-object/from16 v19, v14

    goto :goto_11

    :cond_1a
    const/16 v5, 0x180

    const/4 v12, 0x0

    const/4 v13, 0x3

    const v14, -0x29f6a600

    .line 78
    invoke-virtual {v10, v14}, Lz0/q;->P(I)V

    .line 79
    sget-object v14, LSb/v;->a:LSb/v;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v14, 0x30

    const/4 v5, 0x1

    invoke-static {v12, v10, v14, v5}, LSb/v;->g(ZLz0/n;II)LS/T0;

    move-result-object v14

    .line 80
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    goto :goto_10

    :goto_11
    const v14, 0x7a847fdc

    .line 81
    invoke-virtual {v10, v14}, Lz0/q;->P(I)V

    and-int/lit8 v14, v3, 0x70

    move/from16 v5, v21

    if-ne v14, v5, :cond_1b

    const/4 v5, 0x1

    goto :goto_12

    :cond_1b
    move v5, v12

    :goto_12
    and-int/lit16 v14, v3, 0x380

    const/16 v12, 0x100

    if-ne v14, v12, :cond_1c

    const/4 v12, 0x1

    goto :goto_13

    :cond_1c
    const/4 v12, 0x0

    :goto_13
    or-int/2addr v5, v12

    and-int/lit16 v12, v3, 0x1c00

    const/16 v14, 0x800

    if-ne v12, v14, :cond_1d

    const/4 v12, 0x1

    goto :goto_14

    :cond_1d
    const/4 v12, 0x0

    :goto_14
    or-int/2addr v5, v12

    const v12, 0xe000

    and-int/2addr v12, v3

    const/16 v14, 0x4000

    if-ne v12, v14, :cond_1e

    const/4 v12, 0x1

    goto :goto_15

    :cond_1e
    const/4 v12, 0x0

    :goto_15
    or-int/2addr v5, v12

    invoke-virtual {v10, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v5, v12

    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v5, v12

    and-int/lit8 v12, v0, 0xe

    const/4 v14, 0x4

    if-ne v12, v14, :cond_1f

    const/4 v12, 0x1

    goto :goto_16

    :cond_1f
    const/4 v12, 0x0

    :goto_16
    or-int/2addr v5, v12

    and-int/lit8 v12, v0, 0x70

    const/16 v14, 0x20

    if-ne v12, v14, :cond_20

    const/4 v12, 0x1

    goto :goto_17

    :cond_20
    const/4 v12, 0x0

    :goto_17
    or-int/2addr v5, v12

    and-int/lit16 v12, v0, 0x380

    const/16 v14, 0x100

    if-ne v12, v14, :cond_21

    const/4 v12, 0x1

    goto :goto_18

    :cond_21
    const/4 v12, 0x0

    :goto_18
    or-int/2addr v5, v12

    and-int/lit16 v12, v0, 0x1c00

    const/16 v14, 0x800

    if-ne v12, v14, :cond_22

    const/4 v12, 0x1

    goto :goto_19

    :cond_22
    const/4 v12, 0x0

    :goto_19
    or-int/2addr v5, v12

    and-int/lit8 v12, v3, 0xe

    const/4 v14, 0x4

    if-eq v12, v14, :cond_23

    const/4 v12, 0x0

    goto :goto_1a

    :cond_23
    const/4 v12, 0x1

    :goto_1a
    or-int/2addr v5, v12

    move/from16 v12, v29

    invoke-virtual {v10, v12}, Lz0/q;->d(F)Z

    move-result v14

    or-int/2addr v5, v14

    const/high16 v14, 0x380000

    and-int/2addr v14, v3

    const/high16 v13, 0x100000

    if-ne v14, v13, :cond_24

    const/4 v13, 0x1

    goto :goto_1b

    :cond_24
    const/4 v13, 0x0

    :goto_1b
    or-int/2addr v5, v13

    const/high16 v13, 0x1c00000

    and-int/2addr v13, v3

    const/high16 v14, 0x800000

    if-ne v13, v14, :cond_25

    const/4 v13, 0x1

    goto :goto_1c

    :cond_25
    const/4 v13, 0x0

    :goto_1c
    or-int/2addr v5, v13

    const/high16 v13, 0xe000000

    and-int/2addr v3, v13

    const/high16 v13, 0x4000000

    if-ne v3, v13, :cond_26

    const/4 v3, 0x1

    goto :goto_1d

    :cond_26
    const/4 v3, 0x0

    :goto_1d
    or-int/2addr v3, v5

    move-object/from16 v5, v28

    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v3, v13

    .line 82
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v13

    if-nez v3, :cond_28

    move-object/from16 v3, v27

    if-ne v13, v3, :cond_27

    :goto_1e
    move v13, v0

    goto :goto_1f

    :cond_27
    move-object/from16 v12, p0

    move-object/from16 v14, p13

    move/from16 v18, v0

    move-object/from16 v52, v1

    move-object/from16 v42, v3

    move-object/from16 v46, v4

    move-object/from16 v45, v6

    move-object/from16 v49, v7

    move-object/from16 v50, v8

    move-object/from16 v47, v9

    move-object v6, v10

    move-object v0, v13

    move-object/from16 v48, v15

    move-object/from16 v13, v25

    move-object/from16 v44, v26

    move-object/from16 v43, v31

    move-object/from16 v51, v40

    const/16 v38, 0x6

    goto :goto_20

    :cond_28
    move-object/from16 v3, v27

    goto :goto_1e

    .line 83
    :goto_1f
    new-instance v0, Lk8/J1;

    move v14, v12

    move-object v12, v2

    move v2, v14

    move-object/from16 v14, p11

    move-object/from16 v16, p13

    move-object/from16 v52, v1

    move-object/from16 v42, v3

    move-object/from16 v46, v4

    move-object/from16 v45, v6

    move-object/from16 v49, v7

    move-object/from16 v50, v8

    move-object/from16 v47, v9

    move-object/from16 v41, v10

    move/from16 v18, v13

    move-object/from16 v48, v15

    move-object/from16 v17, v25

    move-object/from16 v44, v26

    move-object/from16 v43, v31

    move-object/from16 v51, v40

    const/16 v38, 0x6

    move-object/from16 v1, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v10, p4

    move-object/from16 v3, p6

    move-object/from16 v4, p7

    move-object/from16 v13, p10

    move-object/from16 v15, p12

    move-object v6, v5

    move-object/from16 v5, p8

    invoke-direct/range {v0 .. v17}, Lk8/J1;-><init>(Lcom/apple/android/music/concerts/y;FLoi/p;Loi/q;Loi/q;LN8/d;Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Lz0/t0;)V

    move-object v12, v1

    move-object/from16 v14, v16

    move-object/from16 v13, v17

    move-object/from16 v6, v41

    .line 84
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 85
    :goto_20
    move-object v8, v0

    check-cast v8, Loi/l;

    const/4 v15, 0x0

    .line 86
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    move-object/from16 v41, v6

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v0, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x1f9

    move-object/from16 v2, v19

    move-object/from16 v1, v24

    move-object/from16 v9, v41

    .line 87
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    move-object v6, v9

    .line 88
    instance-of v0, v12, Lcom/apple/android/music/concerts/y$d;

    const/4 v1, 0x0

    if-eqz v0, :cond_29

    const v0, -0x29d94d39

    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    move-object/from16 v2, v52

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v9, 0x1

    .line 89
    invoke-virtual {v2, v0, v9}, LS/B;->a(FZ)LO0/i;

    move-result-object v0

    .line 90
    invoke-static {v0, v6, v15, v15}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 91
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    :goto_21
    move-object/from16 v10, p14

    goto/16 :goto_22

    :cond_29
    move-object/from16 v2, v52

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v9, 0x1

    .line 92
    instance-of v3, v12, Lcom/apple/android/music/concerts/y$e;

    if-eqz v3, :cond_2a

    const v3, -0x29d67ec6

    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 93
    invoke-virtual {v2, v0, v9}, LS/B;->a(FZ)LO0/i;

    move-result-object v0

    shr-int/lit8 v2, v18, 0x6

    and-int/lit8 v2, v2, 0x70

    .line 94
    invoke-static {v2, v0, v14, v6}, Lk8/H1;->a(ILO0/i;Loi/a;Lz0/n;)V

    .line 95
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    goto :goto_21

    .line 96
    :cond_2a
    instance-of v3, v12, Lcom/apple/android/music/concerts/y$b;

    if-eqz v3, :cond_2b

    const v3, -0x29d26ce2

    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 97
    invoke-virtual {v2, v0, v9}, LS/B;->a(FZ)LO0/i;

    move-result-object v0

    const/4 v2, 0x2

    .line 98
    invoke-static {v0, v1, v6, v15, v2}, Lk8/r0;->a(LO0/i;Loi/a;Lz0/n;II)V

    .line 99
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    goto :goto_21

    .line 100
    :cond_2b
    instance-of v3, v12, Lcom/apple/android/music/concerts/y$a;

    if-eqz v3, :cond_2c

    const v3, -0x29cf594a

    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 101
    invoke-virtual {v2, v0, v9}, LS/B;->a(FZ)LO0/i;

    move-result-object v0

    shr-int/lit8 v2, v18, 0x9

    and-int/lit8 v2, v2, 0x70

    move-object/from16 v10, p14

    .line 102
    invoke-static {v0, v10, v6, v2, v15}, Lk8/r0;->a(LO0/i;Loi/a;Lz0/n;II)V

    .line 103
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    goto :goto_22

    :cond_2c
    move-object/from16 v10, p14

    .line 104
    instance-of v3, v12, Lcom/apple/android/music/concerts/y$c;

    if-eqz v3, :cond_2d

    const v3, -0x29cb6a65

    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 105
    invoke-virtual {v2, v0, v9}, LS/B;->a(FZ)LO0/i;

    move-result-object v0

    .line 106
    move-object v2, v12

    check-cast v2, Lcom/apple/android/music/concerts/y$c;

    .line 107
    iget-object v2, v2, Lcom/apple/android/music/concerts/y$c;->a:Ljava/util/List;

    const/16 v5, 0x180

    invoke-static {v0, v2, v1, v6, v5}, LSb/f1;->b(LO0/i;Ljava/util/List;Loi/a;Lz0/n;I)V

    .line 108
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    goto :goto_22

    :cond_2d
    if-eqz v39, :cond_32

    const v0, -0x29c72358

    .line 109
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 110
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    .line 111
    :goto_22
    invoke-virtual {v6, v9}, Lz0/q;->Y(Z)V

    .line 112
    sget-object v0, LRb/n;->b:Lz0/E1;

    move-object/from16 v2, v51

    .line 113
    invoke-virtual {v0, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object v0

    .line 114
    new-instance v2, Lk8/O1;

    move-object/from16 v11, p18

    invoke-direct {v2, v11}, Lk8/O1;-><init>(Ljava/util/List;)V

    const v3, -0x4eacf047

    invoke-static {v3, v9, v2, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v2

    const/16 v3, 0x38

    invoke-static {v0, v2, v6, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 115
    invoke-virtual {v6, v9}, Lz0/q;->Y(Z)V

    if-eqz p16, :cond_30

    if-eqz p3, :cond_30

    const v0, -0x6ffed241

    .line 116
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 117
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v3, v42

    if-ne v0, v3, :cond_2e

    .line 118
    new-instance v0, Lk8/K1;

    const/4 v2, 0x0

    invoke-direct {v0, v13, v2}, Lk8/K1;-><init>(Lz0/t0;I)V

    .line 119
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 120
    :cond_2e
    check-cast v0, Loi/l;

    .line 121
    invoke-virtual {v6, v15}, Lz0/q;->Y(Z)V

    move-object/from16 v2, v43

    .line 122
    invoke-static {v2, v0}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v0

    .line 123
    invoke-static {v0}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    move-result-object v0

    move-object/from16 v2, v44

    .line 124
    invoke-static {v2, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v2

    .line 125
    iget-wide v3, v6, Lz0/q;->T:J

    .line 126
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 127
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    move-result-object v4

    .line 128
    invoke-static {v0, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 129
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 130
    iget-boolean v5, v6, Lz0/q;->S:Z

    if-eqz v5, :cond_2f

    move-object/from16 v5, v45

    .line 131
    invoke-virtual {v6, v5}, Lz0/q;->H(Loi/a;)V

    :goto_23
    move-object/from16 v5, v46

    goto :goto_24

    .line 132
    :cond_2f
    invoke-virtual {v6}, Lz0/q;->r()V

    goto :goto_23

    .line 133
    :goto_24
    invoke-static {v2, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v2, v47

    .line 134
    invoke-static {v4, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v2, v48

    move-object/from16 v4, v49

    .line 135
    invoke-static {v3, v6, v2, v6, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    move-object/from16 v2, v50

    .line 136
    invoke-static {v0, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    invoke-interface/range {v22 .. v22}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    const/4 v0, 0x3

    .line 138
    invoke-static {v1, v0}, LH/p0;->e(LI/E;I)LH/N0;

    move-result-object v8

    .line 139
    invoke-static {v1, v0}, LH/p0;->f(LI/E;I)LH/P0;

    move-result-object v15

    .line 140
    new-instance v0, Lk8/P1;

    move-object/from16 v4, p3

    move-object/from16 v1, p15

    move-object/from16 v3, p16

    move-object/from16 v2, p17

    move-object v5, v13

    invoke-direct/range {v0 .. v5}, Lk8/P1;-><init>(Loi/l;Loi/l;Lj8/C;Lj8/C;Lz0/t0;)V

    const v1, -0x6d8c41a

    invoke-static {v1, v9, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v5

    const/4 v1, 0x0

    const/4 v4, 0x0

    move v0, v7

    const v7, 0x30d80

    move-object v2, v8

    const/16 v8, 0x12

    move-object v3, v15

    .line 141
    invoke-static/range {v0 .. v8}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 142
    invoke-virtual {v6, v9}, Lz0/q;->Y(Z)V

    .line 143
    :cond_30
    :goto_25
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_31

    move-object v1, v0

    new-instance v0, Lk8/L1;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v13, p12

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    move/from16 v20, p20

    move-object/from16 v53, v1

    move-object v15, v10

    move-object/from16 v19, v11

    move-object v1, v12

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    invoke-direct/range {v0 .. v20}, Lk8/L1;-><init>(Lcom/apple/android/music/concerts/y;Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;Loi/p;Loi/q;Loi/q;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Lj8/C;Loi/l;Ljava/util/List;I)V

    move-object/from16 v1, v53

    .line 144
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_31
    return-void

    :cond_32
    const v0, 0x7a855c62

    .line 145
    invoke-static {v0, v6, v15}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    move-result-object v0

    .line 146
    throw v0
.end method
