.class public final LSb/I4;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/I4$a;
    }
.end annotation


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V
    .locals 31

    move-object/from16 v1, p1

    move-object/from16 v8, p3

    move-object/from16 v5, p4

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move/from16 v15, p18

    const-string v0, "entities"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gridStyle"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onLockupClicked"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onLockupLongClicked"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x2d7d454a

    move-object/from16 v2, p15

    .line 1
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v0

    and-int/lit8 v2, v15, 0x1

    if-eqz v2, :cond_0

    or-int/lit8 v6, p16, 0x6

    move v7, v6

    move-object/from16 v6, p0

    goto :goto_1

    :cond_0
    move-object/from16 v6, p0

    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    const/4 v7, 0x4

    goto :goto_0

    :cond_1
    const/4 v7, 0x2

    :goto_0
    or-int v7, p16, v7

    :goto_1
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2

    const/16 v9, 0x20

    goto :goto_2

    :cond_2
    const/16 v9, 0x10

    :goto_2
    or-int/2addr v7, v9

    or-int/lit16 v7, v7, 0x580

    invoke-virtual {v0, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v9

    const/16 v16, 0x4000

    if-eqz v9, :cond_3

    move/from16 v9, v16

    goto :goto_3

    :cond_3
    const/16 v9, 0x2000

    :goto_3
    or-int/2addr v7, v9

    const/high16 v9, 0x30000

    and-int v17, p16, v9

    const/high16 v18, 0x10000

    const/high16 v19, 0x20000

    if-nez v17, :cond_5

    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_4

    move/from16 v17, v19

    goto :goto_4

    :cond_4
    move/from16 v17, v18

    :goto_4
    or-int v7, v7, v17

    :cond_5
    and-int/lit8 v17, v15, 0x40

    if-eqz v17, :cond_6

    const/high16 v20, 0x180000

    or-int v7, v7, v20

    move/from16 v3, p5

    goto :goto_6

    :cond_6
    move/from16 v3, p5

    invoke-virtual {v0, v3}, Lz0/q;->e(I)Z

    move-result v20

    if-eqz v20, :cond_7

    const/high16 v20, 0x100000

    goto :goto_5

    :cond_7
    const/high16 v20, 0x80000

    :goto_5
    or-int v7, v7, v20

    :goto_6
    move/from16 v20, v9

    and-int/lit16 v9, v15, 0x80

    if-eqz v9, :cond_8

    const/high16 v21, 0xc00000

    or-int v7, v7, v21

    move/from16 v10, p6

    goto :goto_8

    :cond_8
    move/from16 v10, p6

    invoke-virtual {v0, v10}, Lz0/q;->c(Z)Z

    move-result v22

    if-eqz v22, :cond_9

    const/high16 v22, 0x800000

    goto :goto_7

    :cond_9
    const/high16 v22, 0x400000

    :goto_7
    or-int v7, v7, v22

    :goto_8
    const/high16 v22, 0x6000000

    and-int v22, p16, v22

    if-nez v22, :cond_c

    and-int/lit16 v11, v15, 0x100

    if-nez v11, :cond_a

    move/from16 v11, p7

    invoke-virtual {v0, v11}, Lz0/q;->c(Z)Z

    move-result v23

    if-eqz v23, :cond_b

    const/high16 v23, 0x4000000

    goto :goto_9

    :cond_a
    move/from16 v11, p7

    :cond_b
    const/high16 v23, 0x2000000

    :goto_9
    or-int v7, v7, v23

    goto :goto_a

    :cond_c
    move/from16 v11, p7

    :goto_a
    and-int/lit16 v12, v15, 0x200

    if-eqz v12, :cond_d

    const/high16 v24, 0x30000000

    or-int v7, v7, v24

    move/from16 v4, p8

    goto :goto_c

    :cond_d
    move/from16 v4, p8

    invoke-virtual {v0, v4}, Lz0/q;->c(Z)Z

    move-result v25

    if-eqz v25, :cond_e

    const/high16 v25, 0x20000000

    goto :goto_b

    :cond_e
    const/high16 v25, 0x10000000

    :goto_b
    or-int v7, v7, v25

    :goto_c
    and-int/lit16 v1, v15, 0x400

    move/from16 v25, v1

    if-eqz v25, :cond_f

    move-object/from16 v1, p9

    const/16 v27, 0x6

    goto :goto_e

    :cond_f
    and-int/lit8 v26, p17, 0x6

    move-object/from16 v1, p9

    if-nez v26, :cond_11

    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_10

    const/16 v27, 0x4

    goto :goto_d

    :cond_10
    const/16 v27, 0x2

    :goto_d
    or-int v27, p17, v27

    goto :goto_e

    :cond_11
    move/from16 v27, p17

    :goto_e
    and-int/lit16 v1, v15, 0x800

    if-eqz v1, :cond_12

    or-int/lit8 v21, v27, 0x30

    move/from16 p15, v1

    :goto_f
    move/from16 v1, v21

    goto :goto_11

    :cond_12
    move/from16 p15, v1

    move-object/from16 v1, p10

    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_13

    const/16 v21, 0x20

    goto :goto_10

    :cond_13
    const/16 v21, 0x10

    :goto_10
    or-int v21, v27, v21

    goto :goto_f

    :goto_11
    move/from16 v21, v2

    and-int/lit16 v2, v15, 0x1000

    if-eqz v2, :cond_14

    or-int/lit16 v1, v1, 0x180

    move/from16 v22, v1

    move-object/from16 v1, p11

    goto :goto_13

    :cond_14
    move/from16 v22, v1

    move-object/from16 v1, p11

    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_15

    const/16 v27, 0x100

    goto :goto_12

    :cond_15
    const/16 v27, 0x80

    :goto_12
    or-int v22, v22, v27

    :goto_13
    invoke-virtual {v0, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_16

    const/16 v27, 0x800

    goto :goto_14

    :cond_16
    const/16 v27, 0x400

    :goto_14
    or-int v22, v22, v27

    invoke-virtual {v0, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_17

    goto :goto_15

    :cond_17
    const/16 v16, 0x2000

    :goto_15
    or-int v16, v22, v16

    const v22, 0x8000

    and-int v22, v15, v22

    if-eqz v22, :cond_18

    or-int v16, v16, v20

    move/from16 v1, p14

    goto :goto_16

    :cond_18
    move/from16 v1, p14

    invoke-virtual {v0, v1}, Lz0/q;->c(Z)Z

    move-result v20

    if-eqz v20, :cond_19

    move/from16 v18, v19

    :cond_19
    or-int v16, v16, v18

    :goto_16
    const v18, 0x12492493

    and-int v1, v7, v18

    move/from16 v18, v2

    const v2, 0x12492492

    if-ne v1, v2, :cond_1b

    const v1, 0x12493

    and-int v1, v16, v1

    const v2, 0x12492

    if-ne v1, v2, :cond_1b

    invoke-virtual {v0}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_17

    .line 2
    :cond_1a
    invoke-virtual {v0}, Lz0/q;->I()V

    move-object/from16 v12, p11

    move/from16 v15, p14

    move-object v13, v0

    move v9, v4

    move-object v1, v6

    move v7, v10

    move v8, v11

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move v6, v3

    move-object/from16 v3, p2

    goto/16 :goto_2c

    .line 3
    :cond_1b
    :goto_17
    invoke-virtual {v0}, Lz0/q;->z0()V

    and-int/lit8 v1, p16, 0x1

    sget-object v2, LO0/i$a;->a:LO0/i$a;

    const v16, -0xe001c01

    if-eqz v1, :cond_1e

    invoke-virtual {v0}, Lz0/q;->g0()Z

    move-result v1

    if-eqz v1, :cond_1c

    goto :goto_18

    .line 4
    :cond_1c
    invoke-virtual {v0}, Lz0/q;->I()V

    and-int/lit16 v1, v7, -0x1c01

    and-int/lit16 v9, v15, 0x100

    if-eqz v9, :cond_1d

    and-int v1, v7, v16

    :cond_1d
    move-object/from16 v12, p10

    move-object/from16 v18, p11

    move/from16 v21, p14

    move v7, v1

    move v9, v3

    move/from16 v17, v4

    move-object v8, v6

    move/from16 v16, v10

    const/4 v1, 0x0

    move-object/from16 v3, p2

    move-object/from16 v10, p9

    goto/16 :goto_1e

    :cond_1e
    :goto_18
    if-eqz v21, :cond_1f

    move-object v6, v2

    .line 5
    :cond_1f
    invoke-static {v0}, LSb/V3;->a(Lz0/n;)LSb/U3;

    move-result-object v1

    and-int/lit16 v8, v7, -0x1c01

    if-eqz v17, :cond_20

    const/4 v3, 0x1

    :cond_20
    if-eqz v9, :cond_21

    const/4 v10, 0x0

    :cond_21
    and-int/lit16 v9, v15, 0x100

    if-eqz v9, :cond_22

    and-int v7, v7, v16

    move v11, v10

    goto :goto_19

    :cond_22
    move v7, v8

    :goto_19
    if-eqz v12, :cond_23

    const/4 v4, 0x0

    :cond_23
    if-eqz v25, :cond_24

    const/4 v8, 0x0

    goto :goto_1a

    :cond_24
    move-object/from16 v8, p9

    :goto_1a
    if-eqz p15, :cond_25

    .line 6
    new-instance v9, LRb/A;

    const/4 v12, 0x3

    move-object/from16 p0, v1

    const/4 v1, 0x0

    invoke-direct {v9, v1, v12}, LRb/A;-><init>(Ljava/lang/String;I)V

    goto :goto_1b

    :cond_25
    move-object/from16 p0, v1

    const/4 v1, 0x0

    move-object/from16 v9, p10

    :goto_1b
    if-eqz v18, :cond_26

    move-object v12, v1

    goto :goto_1c

    :cond_26
    move-object/from16 v12, p11

    :goto_1c
    if-eqz v22, :cond_27

    move/from16 v17, v4

    move/from16 v16, v10

    move-object/from16 v18, v12

    const/16 v21, 0x0

    :goto_1d
    move-object v10, v8

    move-object v12, v9

    move v9, v3

    move-object v8, v6

    move-object/from16 v3, p0

    goto :goto_1e

    :cond_27
    move/from16 v21, p14

    move/from16 v17, v4

    move/from16 v16, v10

    move-object/from16 v18, v12

    goto :goto_1d

    .line 7
    :goto_1e
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 8
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v4

    int-to-float v4, v4

    int-to-float v6, v9

    div-float/2addr v4, v6

    move-object/from16 p15, v2

    float-to-double v1, v4

    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v1

    double-to-float v1, v1

    float-to-int v1, v1

    const v2, -0x756b8dbe

    .line 9
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    invoke-virtual {v0, v1}, Lz0/q;->e(I)Z

    move-result v2

    .line 10
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_28

    .line 11
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v4, v2, :cond_29

    .line 12
    :cond_28
    new-instance v4, LSb/D4;

    invoke-direct {v4, v1}, LSb/D4;-><init>(I)V

    .line 13
    invoke-virtual {v0, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 14
    :cond_29
    check-cast v4, Loi/a;

    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    const/4 v2, 0x6

    .line 16
    invoke-static {v4, v1, v0, v2}, LX/X;->b(Loi/a;ILz0/n;I)LX/d;

    move-result-object v4

    .line 17
    sget-object v1, LW8/e;->a:LW8/e;

    .line 18
    sget-object v2, LW8/d;->Swiping:LW8/d;

    shr-int/lit8 v22, v7, 0xf

    and-int/lit8 v6, v22, 0xe

    move-object/from16 v22, v0

    or-int/lit16 v0, v6, 0xc30

    move/from16 v23, v0

    shr-int/lit8 v0, v7, 0x12

    and-int/lit16 v0, v0, 0x380

    or-int v0, v23, v0

    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    move/from16 p9, v0

    move/from16 p10, v1

    move-object/from16 p6, v2

    move-object/from16 p5, v5

    move/from16 p7, v11

    move-object/from16 p8, v22

    invoke-static/range {p5 .. p10}, LW8/e;->b(LW8/c;LW8/d;ZLz0/n;II)F

    move-result v0

    move-object/from16 v11, p5

    move/from16 v22, p7

    move-object/from16 v5, p8

    .line 20
    new-instance v1, LSb/H4;

    invoke-direct {v1, v0}, LSb/H4;-><init>(F)V

    const v0, -0x756b453f

    .line 21
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 22
    sget-object v0, LSb/I4$a;->a:[I

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v0, v0, v2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_2a

    const/4 v2, 0x2

    if-eq v0, v2, :cond_2a

    .line 23
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v0

    :goto_1f
    const/4 v2, 0x0

    goto :goto_20

    :cond_2a
    or-int/lit8 v0, v6, 0x30

    .line 24
    invoke-static {v11, v5, v0}, LW8/e;->c(LW8/c;Lz0/n;I)I

    move-result v0

    goto :goto_1f

    .line 25
    :goto_20
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    if-ltz v0, :cond_2b

    goto :goto_21

    .line 26
    :cond_2b
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "pages should be greater than or equal to 0. You have used "

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v6, 0x2e

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 27
    invoke-static {v2}, LR/d;->a(Ljava/lang/String;)V

    .line 28
    :goto_21
    new-instance v2, LX/O;

    invoke-direct {v2, v0}, LX/O;-><init>(I)V

    const/16 v0, 0x1c

    const/4 v6, 0x0

    .line 29
    invoke-static {v4, v2, v5, v6, v0}, LEg/b;->c(LX/d;LX/O;Lz0/n;II)LO/v1;

    move-result-object v23

    .line 30
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x6

    if-lt v0, v2, :cond_2c

    const/4 v0, 0x1

    goto :goto_22

    :cond_2c
    move v0, v6

    .line 31
    :goto_22
    sget-object v2, LS/e;->c:LS/e$l;

    move/from16 p2, v0

    .line 32
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 33
    invoke-static {v2, v0, v5, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v0

    move-object/from16 p5, v1

    .line 34
    iget-wide v1, v5, Lz0/q;->T:J

    .line 35
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    .line 36
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    move-result-object v2

    .line 37
    invoke-static {v8, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 38
    sget-object v25, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v25 .. v25}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 p6, v1

    .line 39
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 40
    invoke-virtual {v5}, Lz0/q;->G()V

    move-object/from16 p7, v3

    .line 41
    iget-boolean v3, v5, Lz0/q;->S:Z

    if-eqz v3, :cond_2d

    .line 42
    invoke-virtual {v5, v1}, Lz0/q;->H(Loi/a;)V

    goto :goto_23

    .line 43
    :cond_2d
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 44
    :goto_23
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 45
    invoke-static {v0, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 46
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 47
    invoke-static {v2, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 48
    invoke-static/range {p6 .. p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 49
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 50
    invoke-static {v5, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 51
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 52
    invoke-static {v5, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 53
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 54
    invoke-static {v6, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v0, -0x6c6b5f6e

    .line 55
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    if-eqz p1, :cond_30

    .line 56
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 57
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 58
    check-cast v0, Lbc/l;

    .line 59
    iget v0, v0, Lbc/l;->b:F

    const/4 v1, 0x0

    move-object/from16 v3, p15

    const/4 v2, 0x2

    .line 60
    invoke-static {v3, v0, v1, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    move-result-object v0

    if-eqz v18, :cond_2e

    if-eqz p2, :cond_2e

    const/4 v3, 0x1

    goto :goto_24

    :cond_2e
    const/4 v3, 0x0

    :goto_24
    if-eqz p2, :cond_2f

    move-object/from16 v1, v18

    goto :goto_25

    :cond_2f
    const/4 v1, 0x0

    :goto_25
    and-int/lit16 v6, v7, 0x1ff0

    const/4 v7, 0x0

    move-object/from16 v25, p5

    move-object/from16 v2, p7

    move-object/from16 v24, v4

    const/16 v20, 0x1

    move-object v4, v1

    move-object/from16 v1, p1

    .line 61
    invoke-static/range {v0 .. v7}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    move-object/from16 v26, v2

    :goto_26
    move-object v0, v5

    const/4 v1, 0x0

    goto :goto_27

    :cond_30
    move-object/from16 v25, p5

    move-object/from16 v26, p7

    move-object/from16 v24, v4

    const/16 v20, 0x1

    goto :goto_26

    .line 62
    :goto_27
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    const v2, -0x6c6b1b78

    .line 63
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    if-eqz v16, :cond_31

    int-to-float v2, v1

    goto :goto_28

    .line 64
    :cond_31
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 65
    invoke-virtual {v0, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 66
    check-cast v2, Lbc/l;

    .line 67
    iget v2, v2, Lbc/l;->e:F

    .line 68
    :goto_28
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    const v3, -0x6c6b035d

    .line 69
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    if-eqz v22, :cond_32

    int-to-float v3, v1

    :goto_29
    move v4, v3

    goto :goto_2a

    .line 70
    :cond_32
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 71
    invoke-virtual {v0, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 72
    check-cast v3, Lbc/l;

    .line 73
    iget v3, v3, Lbc/l;->e:F

    goto :goto_29

    .line 74
    :goto_2a
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    const v3, -0x6c6aec61

    .line 75
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    if-eqz v17, :cond_33

    int-to-float v3, v1

    goto :goto_2b

    .line 76
    :cond_33
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 77
    invoke-virtual {v0, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 78
    check-cast v3, Lbc/l;

    .line 79
    iget v3, v3, Lbc/l;->b:F

    .line 80
    :goto_2b
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 81
    sget-object v1, LRb/n;->o:Lz0/E1;

    .line 82
    invoke-virtual {v1, v12}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object v1

    move-object v5, v0

    .line 83
    new-instance v0, LSb/G4;

    move-object/from16 v6, p3

    move-object/from16 v29, v1

    move v1, v3

    move-object/from16 v19, v8

    move v7, v9

    move-object v8, v10

    move-object v9, v13

    move-object v10, v14

    move/from16 v14, v20

    move/from16 v11, v21

    move-object/from16 v3, v25

    move-object v13, v5

    move-object/from16 v20, v12

    move-object/from16 v5, v23

    move v12, v2

    move-object/from16 v2, v24

    invoke-direct/range {v0 .. v12}, LSb/G4;-><init>(FLX/d;LSb/H4;FLO/v1;Ljava/util/List;ILjava/lang/String;Loi/q;Loi/p;ZF)V

    const v1, -0x2479d294

    invoke-static {v1, v14, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    const/16 v1, 0x38

    move-object/from16 v2, v29

    invoke-static {v2, v0, v13, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 84
    invoke-virtual {v13, v14}, Lz0/q;->Y(Z)V

    move v6, v7

    move-object v10, v8

    move v15, v11

    move/from16 v7, v16

    move/from16 v9, v17

    move-object/from16 v12, v18

    move-object/from16 v1, v19

    move-object/from16 v11, v20

    move/from16 v8, v22

    move-object/from16 v3, v26

    .line 85
    :goto_2c
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_34

    move-object v2, v0

    new-instance v0, LSb/E4;

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move/from16 v16, p16

    move/from16 v17, p17

    move/from16 v18, p18

    move-object/from16 v30, v2

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v18}, LSb/E4;-><init>(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZIII)V

    move-object/from16 v2, v30

    .line 86
    iput-object v0, v2, Lz0/S0;->d:Loi/p;

    :cond_34
    return-void
.end method
