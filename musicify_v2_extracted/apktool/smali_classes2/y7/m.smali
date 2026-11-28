.class public final Ly7/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LD7/h;LD7/u;LSb/A5;LWb/s;LSb/z5;LSb/B5;IZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Lz0/n;I)V
    .locals 31

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v11, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v12, p8

    move-object/from16 v13, p9

    move-object/from16 v14, p10

    move-object/from16 v10, p11

    move-object/from16 v0, p12

    move-object/from16 v1, p13

    move/from16 v5, p15

    const/4 v9, 0x6

    const/16 v22, 0x1

    const-string v8, "item"

    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "state"

    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "divider"

    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "swipeCoordinator"

    invoke-static {v11, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "colors"

    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "layoutSpec"

    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "onEvent"

    invoke-static {v10, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "onLibraryAction"

    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "onQueueAction"

    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v8, -0x314150b7

    move-object/from16 v15, p14

    .line 1
    invoke-interface {v15, v8}, Lz0/n;->i(I)Lz0/q;

    move-result-object v8

    and-int/lit8 v15, v5, 0x6

    const/16 v17, 0x4

    if-nez v15, :cond_1

    move-object/from16 v15, p0

    invoke-virtual {v8, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_0

    move/from16 v18, v17

    goto :goto_0

    :cond_0
    const/16 v18, 0x2

    :goto_0
    or-int v18, v5, v18

    goto :goto_1

    :cond_1
    move-object/from16 v15, p0

    move/from16 v18, v5

    :goto_1
    and-int/lit8 v19, v5, 0x30

    const/16 v20, 0x10

    const/16 v23, 0x20

    if-nez v19, :cond_3

    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_2

    move/from16 v19, v23

    goto :goto_2

    :cond_2
    move/from16 v19, v20

    :goto_2
    or-int v18, v18, v19

    :cond_3
    and-int/lit16 v9, v5, 0x180

    const/16 v19, 0x80

    const/16 v25, 0x100

    if-nez v9, :cond_5

    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    move/from16 v9, v25

    goto :goto_3

    :cond_4
    move/from16 v9, v19

    :goto_3
    or-int v18, v18, v9

    :cond_5
    and-int/lit16 v9, v5, 0xc00

    const/16 v26, 0x400

    const/16 v27, 0x800

    if-nez v9, :cond_7

    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_6

    move/from16 v9, v27

    goto :goto_4

    :cond_6
    move/from16 v9, v26

    :goto_4
    or-int v18, v18, v9

    :cond_7
    and-int/lit16 v9, v5, 0x6000

    if-nez v9, :cond_9

    invoke-virtual {v8, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_8

    const/16 v9, 0x4000

    goto :goto_5

    :cond_8
    const/16 v9, 0x2000

    :goto_5
    or-int v18, v18, v9

    :cond_9
    const/high16 v9, 0x30000

    and-int/2addr v9, v5

    if-nez v9, :cond_b

    invoke-virtual {v8, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_a

    const/high16 v9, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v9, 0x10000

    :goto_6
    or-int v18, v18, v9

    :cond_b
    const/high16 v9, 0x180000

    and-int/2addr v9, v5

    if-nez v9, :cond_d

    invoke-virtual {v8, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_c

    const/high16 v9, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v9, 0x80000

    :goto_7
    or-int v18, v18, v9

    :cond_d
    const/high16 v28, 0xc00000

    and-int v9, v5, v28

    if-nez v9, :cond_f

    move/from16 v9, p7

    invoke-virtual {v8, v9}, Lz0/q;->e(I)Z

    move-result v29

    if-eqz v29, :cond_e

    const/high16 v29, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v29, 0x400000

    :goto_8
    or-int v18, v18, v29

    goto :goto_9

    :cond_f
    move/from16 v9, p7

    :goto_9
    const/high16 v29, 0x6000000

    and-int v29, v5, v29

    if-nez v29, :cond_11

    invoke-virtual {v8, v12}, Lz0/q;->c(Z)Z

    move-result v29

    if-eqz v29, :cond_10

    const/high16 v29, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v29, 0x2000000

    :goto_a
    or-int v18, v18, v29

    :cond_11
    const/high16 v29, 0x30000000

    and-int v29, v5, v29

    if-nez v29, :cond_13

    invoke-virtual {v8, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v29

    if-eqz v29, :cond_12

    const/high16 v29, 0x20000000

    goto :goto_b

    :cond_12
    const/high16 v29, 0x10000000

    :goto_b
    or-int v18, v18, v29

    :cond_13
    move/from16 v29, v18

    invoke-virtual {v8, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_14

    goto :goto_c

    :cond_14
    const/16 v17, 0x2

    :goto_c
    invoke-virtual {v8, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_15

    move/from16 v20, v23

    :cond_15
    or-int v17, v17, v20

    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_16

    move/from16 v19, v25

    :cond_16
    or-int v17, v17, v19

    invoke-virtual {v8, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_17

    move/from16 v26, v27

    :cond_17
    or-int v0, v17, v26

    const v17, 0x12492493

    and-int v1, v29, v17

    const v4, 0x12492492

    if-ne v1, v4, :cond_19

    and-int/lit16 v1, v0, 0x493

    const/16 v4, 0x492

    if-ne v1, v4, :cond_19

    invoke-virtual {v8}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_e

    .line 2
    :cond_18
    invoke-virtual {v8}, Lz0/q;->I()V

    :goto_d
    move-object/from16 v19, v8

    goto/16 :goto_22

    .line 3
    :cond_19
    :goto_e
    iget-object v1, v2, LD7/h;->c:LD7/n;

    iget-object v4, v1, LD7/n;->a:Ljava/lang/String;

    const v5, -0x522940ab

    .line 4
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v4

    .line 5
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    move/from16 p14, v4

    .line 6
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez p14, :cond_1b

    if-ne v5, v4, :cond_1a

    goto :goto_f

    :cond_1a
    const/4 v6, 0x6

    goto :goto_10

    .line 7
    :cond_1b
    :goto_f
    new-instance v5, LCk/z0;

    const/4 v6, 0x6

    invoke-direct {v5, v14, v6, v1}, LCk/z0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {v5}, LC4/f;->f(Loi/a;)Lz0/M;

    move-result-object v5

    .line 8
    invoke-virtual {v8, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 9
    :goto_10
    check-cast v5, Lz0/D1;

    const v6, -0x52292e70

    move-object/from16 p14, v5

    const/4 v5, 0x0

    .line 10
    invoke-static {v6, v8, v5}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v4, :cond_1c

    .line 11
    new-instance v6, LI/q0;

    const/16 v5, 0xf

    invoke-direct {v6, v14, v5}, LI/q0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v6}, LC4/f;->f(Loi/a;)Lz0/M;

    move-result-object v6

    .line 12
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 13
    :cond_1c
    check-cast v6, Lz0/D1;

    const/4 v5, 0x0

    .line 14
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 15
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_1d

    .line 16
    new-instance v5, Ly7/F$a;

    .line 17
    invoke-interface/range {p14 .. p14}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    .line 18
    invoke-direct {v5, v6}, Ly7/F$a;-><init>(Z)V

    goto :goto_11

    .line 19
    :cond_1d
    sget-object v5, Ly7/F$c;->a:Ly7/F$c;

    :goto_11
    const v6, -0x52290d90

    .line 20
    invoke-virtual {v8, v6}, Lz0/q;->P(I)V

    iget-object v6, v2, LD7/h;->a:LD7/s;

    invoke-virtual {v8, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    move/from16 p14, v6

    .line 21
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez p14, :cond_1e

    if-ne v6, v4, :cond_1f

    .line 22
    :cond_1e
    new-instance v6, Landroidx/work/impl/utils/b;

    const/4 v7, 0x5

    invoke-direct {v6, v13, v7, v2}, Landroidx/work/impl/utils/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {v6}, LC4/f;->f(Loi/a;)Lz0/M;

    move-result-object v6

    .line 23
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 24
    :cond_1f
    check-cast v6, Lz0/D1;

    const/4 v7, 0x0

    .line 25
    invoke-virtual {v8, v7}, Lz0/q;->Y(Z)V

    .line 26
    iget-boolean v7, v1, LD7/n;->h:Z

    if-eqz v7, :cond_20

    if-nez v12, :cond_20

    move/from16 v7, v22

    :goto_12
    move-object/from16 v17, v1

    goto :goto_13

    :cond_20
    const/4 v7, 0x0

    goto :goto_12

    .line 27
    :goto_13
    iget-boolean v1, v2, LD7/h;->b:Z

    if-eqz v1, :cond_21

    sget-object v1, LSb/J5;->Highlighted:LSb/J5;

    goto :goto_14

    .line 28
    :cond_21
    instance-of v1, v5, Ly7/F$a;

    if-eqz v1, :cond_22

    move-object v1, v5

    check-cast v1, Ly7/F$a;

    .line 29
    iget-boolean v1, v1, Ly7/F$a;->a:Z

    if-eqz v1, :cond_22

    .line 30
    sget-object v1, LSb/J5;->Selected:LSb/J5;

    goto :goto_14

    .line 31
    :cond_22
    instance-of v1, v5, Ly7/F$b;

    if-eqz v1, :cond_23

    move-object v1, v5

    check-cast v1, Ly7/F$b;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    :cond_23
    sget-object v1, LSb/J5;->Regular:LSb/J5;

    .line 33
    :goto_14
    new-instance v2, Ly7/Q;

    .line 34
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    .line 35
    invoke-direct {v2, v5, v6, v1}, Ly7/Q;-><init>(Ly7/F;ZLSb/J5;)V

    .line 36
    instance-of v1, v3, LD7/u$a;

    if-nez v1, :cond_24

    .line 37
    new-instance v5, Ly7/P;

    const/4 v6, 0x0

    invoke-direct {v5, v7, v6, v6}, Ly7/P;-><init>(ZZZ)V

    move/from16 v23, v1

    goto :goto_19

    .line 38
    :cond_24
    move-object v6, v3

    check-cast v6, LD7/u$a;

    move/from16 v23, v1

    .line 39
    iget-boolean v1, v6, LD7/u$a;->e:Z

    if-eqz v1, :cond_26

    iget-boolean v6, v6, LD7/u$a;->f:Z

    if-nez v6, :cond_26

    if-eqz v7, :cond_25

    goto :goto_15

    :cond_25
    const/4 v6, 0x0

    goto :goto_16

    :cond_26
    :goto_15
    move/from16 v6, v22

    .line 40
    :goto_16
    new-instance v7, Ly7/P;

    .line 41
    instance-of v5, v5, Ly7/F$c;

    if-eqz v5, :cond_27

    if-nez v6, :cond_27

    move/from16 v18, v1

    move/from16 v1, v22

    goto :goto_17

    :cond_27
    move/from16 v18, v1

    const/4 v1, 0x0

    :goto_17
    if-eqz v5, :cond_28

    move/from16 v5, v22

    goto :goto_18

    :cond_28
    move/from16 v5, v18

    .line 42
    :goto_18
    invoke-direct {v7, v6, v1, v5}, Ly7/P;-><init>(ZZZ)V

    move-object v5, v7

    :goto_19
    const v1, -0x5228a460

    .line 43
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 44
    sget-object v1, Lbi/x;->a:Lbi/x;

    iget-boolean v6, v5, Ly7/P;->b:Z

    if-eqz v6, :cond_2b

    shr-int/lit8 v7, v0, 0x3

    and-int/lit16 v7, v7, 0x380

    move-object/from16 p14, v1

    const v1, -0x71c6eda

    .line 45
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 46
    iget-object v1, v13, LD7/q;->b:Lz0/t0;

    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD7/f;

    move-object/from16 v25, v2

    .line 47
    const-string v2, "queue"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    invoke-static {}, LBd/c;->i()Lci/b;

    move-result-object v2

    move-object/from16 v26, v5

    .line 49
    iget-boolean v5, v1, LD7/f;->b:Z

    if-eqz v5, :cond_29

    sget-object v5, LD7/g$a;->a:LD7/g$a;

    invoke-virtual {v2, v5}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 50
    :cond_29
    iget-boolean v1, v1, LD7/f;->a:Z

    if-eqz v1, :cond_2a

    sget-object v1, LD7/g$b;->a:LD7/g$b;

    invoke-virtual {v2, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 51
    :cond_2a
    invoke-static {v2}, LBd/c;->d(Lci/b;)Lci/b;

    move-result-object v1

    move-object/from16 v15, v17

    .line 52
    sget-object v17, Ly7/l;->a:Ly7/l;

    shl-int/lit8 v2, v7, 0x3

    and-int/lit16 v2, v2, 0x1c00

    move-object/from16 v18, p13

    move-object/from16 v16, v1

    move/from16 v20, v2

    move-object/from16 v19, v8

    const/4 v1, 0x2

    invoke-static/range {v15 .. v20}, Ly7/m;->b(LD7/n;Ljava/util/List;Loi/q;Loi/p;Lz0/n;I)Ljava/util/List;

    move-result-object v2

    const/4 v5, 0x0

    .line 53
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    move-object/from16 v27, v2

    goto :goto_1a

    :cond_2b
    move-object/from16 p14, v1

    move-object/from16 v25, v2

    move-object/from16 v26, v5

    move-object/from16 v15, v17

    const/4 v1, 0x2

    const/4 v5, 0x0

    move-object/from16 v27, p14

    .line 54
    :goto_1a
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    const v2, -0x52288d9a

    .line 55
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    if-eqz v6, :cond_38

    shr-int/lit8 v2, v29, 0x3

    and-int/lit8 v2, v2, 0x70

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v2

    const v2, 0x41de7f3e

    .line 56
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    if-eqz v23, :cond_2d

    .line 57
    move-object v2, v3

    check-cast v2, LD7/u$a;

    .line 58
    iget-object v5, v2, LD7/u$a;->b:Ljava/lang/Float;

    if-eqz v5, :cond_2c

    sget-object v2, LD7/o;->a:LD7/o$b;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    sget-object v2, LD7/o$b;->d:LD7/o$a;

    goto :goto_1b

    .line 60
    :cond_2c
    iget-object v2, v2, LD7/u$a;->a:LD7/o;

    goto :goto_1b

    .line 61
    :cond_2d
    sget-object v2, LD7/u$b;->a:LD7/u$b;

    .line 62
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_37

    .line 63
    sget-object v2, LD7/o$c;->b:LD7/o$c;

    .line 64
    :goto_1b
    const-string v5, "membership"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    sget-object v5, LD7/o$c;->b:LD7/o$c;

    .line 66
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2e

    .line 67
    sget-object v1, LD7/d$a;->a:LD7/d$a;

    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    :goto_1c
    move-object/from16 v16, v1

    goto :goto_1e

    .line 68
    :cond_2e
    instance-of v5, v2, LD7/o$a;

    if-eqz v5, :cond_36

    move-object v5, v2

    check-cast v5, LD7/o$a;

    .line 69
    sget-object v6, LD7/i$c;->a:LD7/i$c;

    iget-object v5, v5, LD7/o$a;->b:LD7/i;

    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2f

    new-array v1, v1, [LD7/d;

    sget-object v5, LD7/d$d;->a:LD7/d$d;

    const/16 v21, 0x0

    aput-object v5, v1, v21

    sget-object v5, LD7/d$b;->a:LD7/d$b;

    aput-object v5, v1, v22

    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_1c

    .line 70
    :cond_2f
    sget-object v1, LD7/i$a;->a:LD7/i$a;

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_30

    sget-object v1, LD7/d$d;->a:LD7/d$d;

    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_1c

    .line 71
    :cond_30
    sget-object v1, LD7/i$f;->a:LD7/i$f;

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_32

    .line 72
    sget-object v1, LD7/i$b;->a:LD7/i$b;

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_32

    .line 73
    sget-object v1, LD7/i$e;->a:LD7/i$e;

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_32

    .line 74
    sget-object v1, LD7/i$d;->a:LD7/i$d;

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31

    goto :goto_1d

    .line 75
    :cond_31
    new-instance v0, Lai/n;

    .line 76
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    throw v0

    :cond_32
    :goto_1d
    move-object/from16 v16, p14

    :goto_1e
    const v1, -0x2936fabc

    .line 78
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 79
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_35

    const v1, -0x2936f5ea

    .line 80
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v1

    .line 81
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_33

    if-ne v5, v4, :cond_34

    .line 82
    :cond_33
    new-instance v5, LN5/T;

    const/16 v1, 0xc

    invoke-direct {v5, v2, v1}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 83
    invoke-virtual {v8, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 84
    :cond_34
    check-cast v5, Loi/a;

    const/4 v6, 0x0

    .line 85
    invoke-virtual {v8, v6}, Lz0/q;->Y(Z)V

    .line 86
    const-string v1, "message"

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1f

    :cond_35
    const/4 v6, 0x0

    .line 87
    :goto_1f
    invoke-virtual {v8, v6}, Lz0/q;->Y(Z)V

    .line 88
    sget-object v17, Ly7/k;->a:Ly7/k;

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x1c00

    move-object/from16 v18, p12

    move/from16 v20, v0

    move-object/from16 v19, v8

    invoke-static/range {v15 .. v20}, Ly7/m;->b(LD7/n;Ljava/util/List;Loi/q;Loi/p;Lz0/n;I)Ljava/util/List;

    move-result-object v1

    move-object/from16 v17, v15

    move-object/from16 v15, v19

    .line 89
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    move-object/from16 v16, v1

    :goto_20
    const/4 v5, 0x0

    goto :goto_21

    .line 90
    :cond_36
    new-instance v0, Lai/n;

    .line 91
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 92
    throw v0

    .line 93
    :cond_37
    new-instance v0, Lai/n;

    .line 94
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 95
    throw v0

    :cond_38
    move-object/from16 v17, v15

    move-object v15, v8

    move-object/from16 v16, p14

    goto :goto_20

    .line 96
    :goto_21
    invoke-virtual {v15, v5}, Lz0/q;->Y(Z)V

    .line 97
    new-instance v0, Ly7/j;

    move-object/from16 v2, p0

    move-object/from16 v6, p1

    move-object/from16 v9, p3

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v1, v17

    move/from16 v11, v22

    move-object/from16 v4, v25

    move-object/from16 v5, v26

    const/16 v24, 0x6

    invoke-direct/range {v0 .. v10}, Ly7/j;-><init>(LD7/n;LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;)V

    const v1, -0x66084beb

    invoke-static {v1, v11, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v7

    shr-int/lit8 v0, v29, 0x12

    and-int/lit8 v0, v0, 0x70

    or-int v0, v0, v28

    shr-int/lit8 v1, v29, 0x6

    and-int/lit16 v1, v1, 0x380

    or-int v9, v0, v1

    .line 98
    iget-boolean v5, v5, Ly7/P;->b:Z

    const/4 v6, 0x0

    const/4 v0, 0x0

    move-object/from16 v2, p4

    move/from16 v1, p7

    move-object v8, v15

    move-object/from16 v4, v16

    move-object/from16 v3, v27

    invoke-static/range {v0 .. v9}, LWb/r;->b(LO0/i$a;ILWb/s;Ljava/util/List;Ljava/util/List;ZLWb/b;LH0/h;Lz0/n;I)V

    goto/16 :goto_d

    .line 99
    :goto_22
    invoke-virtual/range {v19 .. v19}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_39

    move-object v1, v0

    new-instance v0, Ly7/i;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v15, p15

    move-object/from16 v30, v1

    move v9, v12

    move-object v10, v13

    move-object v11, v14

    move-object/from16 v1, p0

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    invoke-direct/range {v0 .. v15}, Ly7/i;-><init>(LO0/i;LD7/h;LD7/u;LSb/A5;LWb/s;LSb/z5;LSb/B5;IZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;I)V

    move-object/from16 v1, v30

    .line 100
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_39
    return-void
.end method

.method public static final b(LD7/n;Ljava/util/List;Loi/q;Loi/p;Lz0/n;I)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "LD7/n;",
            "Ljava/util/List<",
            "+TK;>;",
            "Loi/q<",
            "-TK;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Ly7/v;",
            ">;",
            "Loi/p<",
            "-",
            "LD7/n;",
            "-TK;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)",
            "Ljava/util/List<",
            "LWb/a;",
            ">;"
        }
    .end annotation

    .line 1
    const v0, 0x6ffdbf6b

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 14
    .line 15
    invoke-interface {p4}, Lz0/n;->J()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    const v0, -0x472fc9df

    .line 20
    .line 21
    .line 22
    invoke-interface {p4, v0}, Lz0/n;->P(I)V

    .line 23
    .line 24
    .line 25
    move-object v0, p1

    .line 26
    check-cast v0, Ljava/lang/Iterable;

    .line 27
    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/16 v2, 0xa

    .line 31
    .line 32
    invoke-static {v0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    shr-int/lit8 v5, p5, 0x3

    .line 54
    .line 55
    and-int/lit8 v5, v5, 0x70

    .line 56
    .line 57
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-interface {p2, v4, p4, v5}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Ly7/v;

    .line 66
    .line 67
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-interface {p4}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    invoke-static {p3, p4}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    const p3, -0x472fbb5f

    .line 79
    .line 80
    .line 81
    invoke-interface {p4, p3}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    and-int/lit8 p3, p5, 0xe

    .line 85
    .line 86
    xor-int/lit8 p3, p3, 0x6

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    const/4 v4, 0x0

    .line 90
    const/4 v5, 0x4

    .line 91
    if-le p3, v5, :cond_2

    .line 92
    .line 93
    invoke-interface {p4, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p3

    .line 97
    if-nez p3, :cond_3

    .line 98
    .line 99
    :cond_2
    and-int/lit8 p3, p5, 0x6

    .line 100
    .line 101
    if-ne p3, v5, :cond_4

    .line 102
    .line 103
    :cond_3
    move p3, v3

    .line 104
    goto :goto_1

    .line 105
    :cond_4
    move p3, v4

    .line 106
    :goto_1
    invoke-interface {p4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    or-int/2addr p1, p3

    .line 111
    invoke-interface {p4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p3

    .line 115
    or-int/2addr p1, p3

    .line 116
    invoke-interface {p4}, Lz0/n;->A()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    if-nez p1, :cond_5

    .line 121
    .line 122
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 123
    .line 124
    if-ne p3, p1, :cond_8

    .line 125
    .line 126
    :cond_5
    new-instance p3, Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-static {v0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-direct {p3, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result p5

    .line 143
    if-eqz p5, :cond_7

    .line 144
    .line 145
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p5

    .line 149
    add-int/lit8 v0, v4, 0x1

    .line 150
    .line 151
    if-ltz v4, :cond_6

    .line 152
    .line 153
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    check-cast v2, Ly7/v;

    .line 158
    .line 159
    new-instance v4, LWb/a;

    .line 160
    .line 161
    iget-wide v5, v2, Ly7/v;->a:J

    .line 162
    .line 163
    new-instance v7, Ly7/m$a;

    .line 164
    .line 165
    invoke-direct {v7, v2}, Ly7/m$a;-><init>(Ly7/v;)V

    .line 166
    .line 167
    .line 168
    new-instance v2, LH0/h;

    .line 169
    .line 170
    const v8, -0x1ccad836

    .line 171
    .line 172
    .line 173
    invoke-direct {v2, v8, v7, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 174
    .line 175
    .line 176
    new-instance v7, Lcom/apple/android/music/player/j;

    .line 177
    .line 178
    const/4 v8, 0x1

    .line 179
    invoke-direct {v7, p0, p5, p2, v8}, Lcom/apple/android/music/player/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 180
    .line 181
    .line 182
    invoke-direct {v4, v5, v6, v2, v7}, LWb/a;-><init>(JLH0/h;Lcom/apple/android/music/player/j;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move v4, v0

    .line 189
    goto :goto_2

    .line 190
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 191
    .line 192
    .line 193
    const/4 p0, 0x0

    .line 194
    throw p0

    .line 195
    :cond_7
    invoke-interface {p4, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_8
    check-cast p3, Ljava/util/List;

    .line 199
    .line 200
    invoke-interface {p4}, Lz0/n;->J()V

    .line 201
    .line 202
    .line 203
    invoke-interface {p4}, Lz0/n;->J()V

    .line 204
    .line 205
    .line 206
    return-object p3
.end method
