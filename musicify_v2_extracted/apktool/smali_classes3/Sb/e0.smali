.class public final LSb/e0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LO0/i;FZLoi/a;JJFILa1/j;LH0/h;Lz0/n;II)V
    .locals 24

    move-object/from16 v1, p0

    move/from16 v3, p2

    move-object/from16 v5, p4

    move-wide/from16 v10, p5

    move-wide/from16 v12, p7

    move/from16 v0, p9

    move/from16 v2, p10

    move/from16 v14, p14

    move/from16 v15, p15

    const-string v4, "onClick"

    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x7e9b0aad

    move-object/from16 v6, p13

    .line 1
    invoke-interface {v6, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v6, v14, 0x6

    if-nez v6, :cond_1

    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x4

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v14

    goto :goto_1

    :cond_1
    move v6, v14

    :goto_1
    and-int/lit8 v7, v15, 0x2

    if-eqz v7, :cond_3

    or-int/lit8 v6, v6, 0x30

    :cond_2
    move-object/from16 v8, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v8, v14, 0x30

    if-nez v8, :cond_2

    move-object/from16 v8, p1

    invoke-virtual {v4, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    const/16 v9, 0x20

    goto :goto_2

    :cond_4
    const/16 v9, 0x10

    :goto_2
    or-int/2addr v6, v9

    :goto_3
    and-int/lit16 v9, v14, 0x180

    if-nez v9, :cond_6

    invoke-virtual {v4, v3}, Lz0/q;->d(F)Z

    move-result v9

    if-eqz v9, :cond_5

    const/16 v9, 0x100

    goto :goto_4

    :cond_5
    const/16 v9, 0x80

    :goto_4
    or-int/2addr v6, v9

    :cond_6
    and-int/lit8 v9, v15, 0x8

    if-eqz v9, :cond_7

    or-int/lit16 v6, v6, 0xc00

    move/from16 v16, v6

    move/from16 v6, p3

    goto :goto_6

    :cond_7
    move/from16 p13, v6

    and-int/lit16 v6, v14, 0xc00

    if-nez v6, :cond_9

    move/from16 v6, p3

    invoke-virtual {v4, v6}, Lz0/q;->c(Z)Z

    move-result v16

    if-eqz v16, :cond_8

    const/16 v16, 0x800

    goto :goto_5

    :cond_8
    const/16 v16, 0x400

    :goto_5
    or-int v16, p13, v16

    goto :goto_6

    :cond_9
    move/from16 v6, p3

    move/from16 v16, p13

    :goto_6
    and-int/lit16 v6, v14, 0x6000

    if-nez v6, :cond_b

    invoke-virtual {v4, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a

    const/16 v6, 0x4000

    goto :goto_7

    :cond_a
    const/16 v6, 0x2000

    :goto_7
    or-int v16, v16, v6

    :cond_b
    const/high16 v6, 0x30000

    and-int/2addr v6, v14

    if-nez v6, :cond_d

    invoke-virtual {v4, v10, v11}, Lz0/q;->f(J)Z

    move-result v6

    if-eqz v6, :cond_c

    const/high16 v6, 0x20000

    goto :goto_8

    :cond_c
    const/high16 v6, 0x10000

    :goto_8
    or-int v16, v16, v6

    :cond_d
    const/high16 v6, 0x180000

    and-int/2addr v6, v14

    if-nez v6, :cond_f

    invoke-virtual {v4, v12, v13}, Lz0/q;->f(J)Z

    move-result v6

    if-eqz v6, :cond_e

    const/high16 v6, 0x100000

    goto :goto_9

    :cond_e
    const/high16 v6, 0x80000

    :goto_9
    or-int v16, v16, v6

    :cond_f
    const/high16 v6, 0xc00000

    and-int/2addr v6, v14

    if-nez v6, :cond_11

    invoke-virtual {v4, v0}, Lz0/q;->d(F)Z

    move-result v6

    if-eqz v6, :cond_10

    const/high16 v6, 0x800000

    goto :goto_a

    :cond_10
    const/high16 v6, 0x400000

    :goto_a
    or-int v16, v16, v6

    :cond_11
    const/high16 v6, 0x6000000

    and-int/2addr v6, v14

    if-nez v6, :cond_13

    invoke-virtual {v4, v2}, Lz0/q;->e(I)Z

    move-result v6

    if-eqz v6, :cond_12

    const/high16 v6, 0x4000000

    goto :goto_b

    :cond_12
    const/high16 v6, 0x2000000

    :goto_b
    or-int v16, v16, v6

    :cond_13
    and-int/lit16 v6, v15, 0x200

    const/high16 v17, 0x30000000

    if-eqz v6, :cond_14

    or-int v16, v16, v17

    move-object/from16 v5, p11

    goto :goto_d

    :cond_14
    and-int v17, v14, v17

    move-object/from16 v5, p11

    if-nez v17, :cond_16

    invoke-virtual {v4, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_15

    const/high16 v18, 0x20000000

    goto :goto_c

    :cond_15
    const/high16 v18, 0x10000000

    :goto_c
    or-int v16, v16, v18

    :cond_16
    :goto_d
    const v18, 0x12492493

    and-int v5, v16, v18

    move/from16 v18, v6

    const v6, 0x12492492

    if-ne v5, v6, :cond_18

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v5

    if-nez v5, :cond_17

    goto :goto_e

    .line 2
    :cond_17
    invoke-virtual {v4}, Lz0/q;->I()V

    move-object/from16 v12, p11

    move-object/from16 v2, p12

    move-object v1, v4

    move/from16 v4, p3

    goto/16 :goto_17

    :cond_18
    :goto_e
    const/4 v5, 0x0

    if-eqz v7, :cond_19

    move-object v6, v5

    goto :goto_f

    :cond_19
    move-object v6, v8

    :goto_f
    if-eqz v9, :cond_1a

    const/4 v8, 0x1

    goto :goto_10

    :cond_1a
    move/from16 v8, p3

    :goto_10
    if-eqz v18, :cond_1b

    goto :goto_11

    :cond_1b
    move-object/from16 v5, p11

    .line 3
    :goto_11
    sget-object v9, LO0/c$a;->e:LO0/e;

    .line 4
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    const/4 v14, 0x0

    move/from16 p3, v8

    .line 5
    invoke-static {v9, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v8

    .line 6
    iget-wide v14, v4, Lz0/q;->T:J

    .line 7
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    .line 8
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    move-result-object v15

    move-object/from16 v18, v9

    .line 9
    invoke-static {v7, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v9

    .line 10
    sget-object v19, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v19, v7

    .line 11
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 12
    invoke-virtual {v4}, Lz0/q;->G()V

    move/from16 v20, v14

    .line 13
    iget-boolean v14, v4, Lz0/q;->S:Z

    if-eqz v14, :cond_1c

    .line 14
    invoke-virtual {v4, v7}, Lz0/q;->H(Loi/a;)V

    goto :goto_12

    .line 15
    :cond_1c
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 16
    :goto_12
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 17
    invoke-static {v8, v14, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 18
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 19
    invoke-static {v15, v8, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 20
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    move-object/from16 v20, v7

    .line 21
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 22
    invoke-static {v4, v15, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 23
    sget-object v15, Lo1/g$a;->h:Lo1/g$a$a;

    .line 24
    invoke-static {v4, v15}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    move-object/from16 v21, v7

    .line 25
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 26
    invoke-static {v9, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 27
    sget-object v9, LS/q;->a:LS/q;

    move-object/from16 v22, v7

    const v7, -0x7211f856

    invoke-virtual {v4, v7}, Lz0/q;->P(I)V

    if-eqz v6, :cond_1d

    .line 28
    invoke-virtual {v9}, LS/q;->b()LO0/i;

    move-result-object v7

    .line 29
    invoke-interface {v7, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v7

    .line 30
    invoke-static {v7, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    :cond_1d
    const/4 v7, 0x0

    .line 31
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 32
    invoke-static {v1, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v7

    const v9, -0x7211d371

    invoke-virtual {v4, v9}, Lz0/q;->P(I)V

    .line 33
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v9

    .line 34
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v9, v1, :cond_1e

    .line 35
    new-instance v9, LI/X0;

    const/4 v3, 0x2

    invoke-direct {v9, v3}, LI/X0;-><init>(I)V

    .line 36
    invoke-virtual {v4, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 37
    :cond_1e
    check-cast v9, Loi/l;

    const/4 v3, 0x0

    .line 38
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 39
    invoke-static {v7, v9}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v3

    const v7, -0x7211bb55

    invoke-virtual {v4, v7}, Lz0/q;->P(I)V

    const/high16 v7, 0x70000

    and-int v7, v16, v7

    const/high16 v9, 0x20000

    if-ne v7, v9, :cond_1f

    const/4 v7, 0x1

    goto :goto_13

    :cond_1f
    const/4 v7, 0x0

    :goto_13
    const/high16 v9, 0xe000000

    and-int v9, v16, v9

    move-object/from16 p13, v6

    const/high16 v6, 0x4000000

    if-ne v9, v6, :cond_20

    const/4 v6, 0x1

    goto :goto_14

    :cond_20
    const/4 v6, 0x0

    :goto_14
    or-int/2addr v6, v7

    .line 40
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_21

    if-ne v7, v1, :cond_22

    .line 41
    :cond_21
    new-instance v7, LSb/c0;

    invoke-direct {v7, v10, v11, v2}, LSb/c0;-><init>(JI)V

    .line 42
    invoke-virtual {v4, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 43
    :cond_22
    check-cast v7, Loi/l;

    const/4 v1, 0x0

    .line 44
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 45
    invoke-static {v3, v7}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v1

    .line 46
    sget-object v3, La0/h;->a:La0/g;

    .line 47
    invoke-static {v0, v12, v13, v1, v3}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    move-result-object v1

    if-eqz v5, :cond_23

    .line 48
    new-instance v7, LS0/z;

    invoke-direct {v7, v3, v5}, LS0/z;-><init>(LV0/f0;La1/j;)V

    goto :goto_15

    :cond_23
    move-object/from16 v7, v19

    .line 49
    :goto_15
    invoke-interface {v1, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v9, 0xe

    move-object v0, v4

    move-object v4, v1

    move-object v1, v0

    move-object/from16 v16, v5

    move-object v3, v8

    move-object/from16 v0, v18

    move-object/from16 v2, v20

    move-object/from16 v10, v21

    move-object/from16 v11, v22

    move/from16 v5, p3

    move-object/from16 v8, p4

    .line 50
    invoke-static/range {v4 .. v9}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    move-result-object v4

    const/4 v7, 0x0

    .line 51
    invoke-static {v0, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v0

    .line 52
    iget-wide v6, v1, Lz0/q;->T:J

    .line 53
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    .line 54
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    move-result-object v7

    .line 55
    invoke-static {v4, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v4

    .line 56
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 57
    iget-boolean v8, v1, Lz0/q;->S:Z

    if-eqz v8, :cond_24

    .line 58
    invoke-virtual {v1, v2}, Lz0/q;->H(Loi/a;)V

    goto :goto_16

    .line 59
    :cond_24
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 60
    :goto_16
    invoke-static {v0, v14, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 61
    invoke-static {v7, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 62
    invoke-static {v6, v1, v10, v1, v15}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 63
    invoke-static {v4, v11, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/4 v0, 0x6

    move-object/from16 v2, p12

    const/4 v3, 0x1

    .line 64
    invoke-static {v0, v2, v1, v3, v3}, LG4/c;->e(ILH0/h;Lz0/q;ZZ)V

    move-object/from16 v8, p13

    move v4, v5

    move-object/from16 v12, v16

    .line 65
    :goto_17
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_25

    move-object v1, v0

    new-instance v0, LSb/d0;

    move/from16 v3, p2

    move-object/from16 v5, p4

    move-wide/from16 v6, p5

    move/from16 v10, p9

    move/from16 v11, p10

    move/from16 v14, p14

    move/from16 v15, p15

    move-object/from16 v23, v1

    move-object v13, v2

    move-object v2, v8

    move-object/from16 v1, p0

    move-wide/from16 v8, p7

    invoke-direct/range {v0 .. v15}, LSb/d0;-><init>(LO0/i;LO0/i;FZLoi/a;JJFILa1/j;LH0/h;II)V

    move-object/from16 v1, v23

    .line 66
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_25
    return-void
.end method
