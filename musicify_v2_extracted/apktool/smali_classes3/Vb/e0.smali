.class public final LVb/e0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;ZIZZLj7/a;LH0/h;Lz0/n;III)V
    .locals 31

    move-object/from16 v1, p0

    move-object/from16 v13, p12

    move/from16 v0, p16

    const/4 v3, 0x6

    const/16 v4, 0x400

    const/16 v5, 0x10

    const v6, 0x20a742d8

    move-object/from16 v7, p13

    .line 1
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    move-result-object v6

    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x4

    goto :goto_0

    :cond_0
    const/4 v7, 0x2

    :goto_0
    or-int v7, p14, v7

    move-object/from16 v10, p1

    invoke-virtual {v6, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1

    const/16 v11, 0x20

    goto :goto_1

    :cond_1
    move v11, v5

    :goto_1
    or-int/2addr v7, v11

    move-object/from16 v11, p2

    invoke-virtual {v6, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_2

    const/16 v14, 0x100

    goto :goto_2

    :cond_2
    const/16 v14, 0x80

    :goto_2
    or-int/2addr v7, v14

    and-int/lit8 v14, v0, 0x8

    if-eqz v14, :cond_3

    or-int/lit16 v7, v7, 0xc00

    move-object/from16 v15, p3

    goto :goto_4

    :cond_3
    move-object/from16 v15, p3

    invoke-virtual {v6, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_4

    const/16 v16, 0x800

    goto :goto_3

    :cond_4
    move/from16 v16, v4

    :goto_3
    or-int v7, v7, v16

    :goto_4
    and-int/lit8 v16, v0, 0x10

    if-eqz v16, :cond_5

    or-int/lit16 v7, v7, 0x6000

    move-object/from16 v5, p4

    :goto_5
    move-object/from16 v15, p5

    goto :goto_7

    :cond_5
    move-object/from16 v5, p4

    invoke-virtual {v6, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_6

    const/16 v18, 0x4000

    goto :goto_6

    :cond_6
    const/16 v18, 0x2000

    :goto_6
    or-int v7, v7, v18

    goto :goto_5

    :goto_7
    invoke-virtual {v6, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_7

    const/high16 v18, 0x20000

    goto :goto_8

    :cond_7
    const/high16 v18, 0x10000

    :goto_8
    or-int v7, v7, v18

    move-object/from16 v8, p6

    invoke-virtual {v6, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_8

    const/high16 v18, 0x100000

    goto :goto_9

    :cond_8
    const/high16 v18, 0x80000

    :goto_9
    or-int v7, v7, v18

    and-int/lit16 v9, v0, 0x200

    const/high16 v19, 0x30000000

    if-eqz v9, :cond_9

    or-int v7, v7, v19

    move/from16 v12, p9

    goto :goto_b

    :cond_9
    and-int v19, p14, v19

    move/from16 v12, p9

    if-nez v19, :cond_b

    invoke-virtual {v6, v12}, Lz0/q;->c(Z)Z

    move-result v20

    if-eqz v20, :cond_a

    const/high16 v20, 0x20000000

    goto :goto_a

    :cond_a
    const/high16 v20, 0x10000000

    :goto_a
    or-int v7, v7, v20

    :cond_b
    :goto_b
    and-int/2addr v4, v0

    if-eqz v4, :cond_c

    const/16 v18, 0x186

    move/from16 v3, p10

    :goto_c
    move-object/from16 v12, p11

    goto :goto_e

    :cond_c
    and-int/lit8 v20, p15, 0x6

    move/from16 v3, p10

    if-nez v20, :cond_e

    invoke-virtual {v6, v3}, Lz0/q;->c(Z)Z

    move-result v20

    if-eqz v20, :cond_d

    const/16 v18, 0x4

    goto :goto_d

    :cond_d
    const/16 v18, 0x2

    :goto_d
    or-int v18, p15, v18

    goto :goto_c

    :cond_e
    move-object/from16 v12, p11

    move/from16 v18, p15

    :goto_e
    invoke-virtual {v6, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_f

    const/16 v17, 0x20

    goto :goto_f

    :cond_f
    const/16 v17, 0x10

    :goto_f
    or-int v2, v18, v17

    const v17, 0x12492493

    and-int v0, v7, v17

    const v3, 0x12492492

    if-ne v0, v3, :cond_11

    and-int/lit16 v0, v2, 0x93

    const/16 v2, 0x92

    if-ne v0, v2, :cond_11

    invoke-virtual {v6}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_10

    goto :goto_10

    .line 2
    :cond_10
    invoke-virtual {v6}, Lz0/q;->I()V

    move-object/from16 v4, p3

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move/from16 v11, p10

    move-object v2, v6

    goto/16 :goto_1b

    :cond_11
    :goto_10
    const/4 v0, 0x0

    if-eqz v14, :cond_12

    move-object v2, v0

    goto :goto_11

    :cond_12
    move-object/from16 v2, p3

    :goto_11
    if-eqz v16, :cond_13

    goto :goto_12

    :cond_13
    move-object v0, v5

    :goto_12
    if-eqz v9, :cond_14

    const/4 v3, 0x0

    goto :goto_13

    :cond_14
    move/from16 v3, p9

    :goto_13
    if-eqz v4, :cond_15

    const/4 v4, 0x0

    goto :goto_14

    :cond_15
    move/from16 v4, p10

    .line 3
    :goto_14
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 4
    invoke-virtual {v6, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v9

    .line 5
    check-cast v9, Lbc/f;

    .line 6
    iget-object v9, v9, Lbc/f;->h:La0/g;

    .line 7
    invoke-static {v1, v9}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    move-result-object v9

    .line 8
    sget-object v14, LO0/c$a;->a:LO0/e;

    move-object/from16 p3, v0

    const/4 v0, 0x0

    .line 9
    invoke-static {v14, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v14

    .line 10
    iget-wide v0, v6, Lz0/q;->T:J

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    .line 12
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    move-result-object v1

    .line 13
    invoke-static {v9, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v9

    .line 14
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 p4, v0

    .line 15
    sget-object v0, Lo1/g$a;->b:Lo1/E$a;

    .line 16
    invoke-virtual {v6}, Lz0/q;->G()V

    move-object/from16 p13, v2

    .line 17
    iget-boolean v2, v6, Lz0/q;->S:Z

    if-eqz v2, :cond_16

    .line 18
    invoke-virtual {v6, v0}, Lz0/q;->H(Loi/a;)V

    goto :goto_15

    .line 19
    :cond_16
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 20
    :goto_15
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 21
    invoke-static {v14, v0, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 23
    invoke-static {v1, v0, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 24
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 25
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 26
    invoke-static {v6, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 27
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 28
    invoke-static {v6, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 29
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 30
    invoke-static {v9, v0, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 31
    sget-object v0, LS/q;->a:LS/q;

    const v1, -0x7b3cdf0d

    invoke-virtual {v6, v1}, Lz0/q;->P(I)V

    .line 32
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v1

    .line 33
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v1, v2, :cond_17

    .line 34
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v1

    .line 35
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 36
    :cond_17
    check-cast v1, Lz0/t0;

    const/4 v9, 0x0

    .line 37
    invoke-virtual {v6, v9}, Lz0/q;->Y(Z)V

    .line 38
    invoke-virtual {v12}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v20

    .line 39
    sget-object v9, LRb/n;->c:Lz0/E1;

    .line 40
    invoke-virtual {v6, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v9

    .line 41
    check-cast v9, Lbc/l;

    .line 42
    iget v9, v9, Lbc/l;->k:F

    .line 43
    invoke-virtual {v6, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 44
    check-cast v5, Lbc/f;

    .line 45
    iget-object v5, v5, Lbc/f;->h:La0/g;

    const v14, -0x7b3cb1ce

    .line 46
    invoke-virtual {v6, v14}, Lz0/q;->P(I)V

    .line 47
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v2, :cond_18

    .line 48
    new-instance v14, LVb/b0;

    const/4 v2, 0x0

    invoke-direct {v14, v1, v2}, LVb/b0;-><init>(Lz0/t0;I)V

    .line 49
    invoke-virtual {v6, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    goto :goto_16

    :cond_18
    const/4 v2, 0x0

    .line 50
    :goto_16
    move-object/from16 v25, v14

    check-cast v25, Loi/l;

    .line 51
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    shr-int/lit8 v2, v7, 0xc

    and-int/lit8 v2, v2, 0x70

    shl-int/lit8 v7, v7, 0x3

    const/high16 v14, 0x1c00000

    and-int/2addr v7, v14

    or-int v27, v2, v7

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v28, 0x30

    const/16 v29, 0x725

    move-object/from16 v18, v5

    move-object/from16 v26, v6

    move-object/from16 v21, v8

    move/from16 v17, v9

    .line 52
    invoke-static/range {v14 .. v29}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move-object/from16 v2, v26

    const v5, -0x7b3ca7a5

    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 53
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_19

    .line 54
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 55
    sget v5, LVb/f0;->c:F

    invoke-static {v1, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v1

    .line 56
    sget-object v5, LO0/c$a;->e:LO0/e;

    invoke-virtual {v0, v1, v5}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    move-result-object v16

    move/from16 v9, p8

    const/4 v1, 0x6

    .line 57
    invoke-static {v9, v2, v1}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    move-result-object v14

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v22, 0x38

    const/16 v23, 0x78

    move-object/from16 v21, v2

    .line 58
    invoke-static/range {v14 .. v23}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    :goto_17
    const/4 v1, 0x0

    goto :goto_18

    :cond_19
    move/from16 v9, p8

    goto :goto_17

    .line 59
    :goto_18
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    const v1, -0x7b3c7e8b

    .line 60
    invoke-virtual {v2, v1}, Lz0/q;->P(I)V

    if-nez v13, :cond_1a

    :goto_19
    const/4 v0, 0x0

    goto :goto_1a

    .line 61
    :cond_1a
    invoke-virtual {v0}, LS/q;->b()LO0/i;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 62
    invoke-virtual {v13, v0, v2, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_19

    .line 63
    :goto_1a
    invoke-virtual {v2, v0}, Lz0/q;->Y(Z)V

    .line 64
    new-instance v14, LVb/d0;

    move-object/from16 v15, p3

    move-object/from16 v20, p13

    move/from16 v16, v3

    move/from16 v19, v4

    move-object/from16 v17, v10

    move-object/from16 v18, v11

    invoke-direct/range {v14 .. v20}, LVb/d0;-><init>(Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const v1, 0xe04bfc0

    const/4 v3, 0x1

    invoke-static {v1, v3, v14, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v1

    const/16 v4, 0x36

    move/from16 v8, p7

    invoke-static {v8, v1, v2, v4, v0}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 65
    invoke-virtual {v2, v3}, Lz0/q;->Y(Z)V

    move-object v5, v15

    move/from16 v10, v16

    move/from16 v11, v19

    move-object/from16 v4, v20

    .line 66
    :goto_1b
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_1b

    move-object v1, v0

    new-instance v0, LVb/c0;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v14, p14

    move/from16 v15, p15

    move/from16 v16, p16

    move-object/from16 v30, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v16}, LVb/c0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;ZIZZLj7/a;LH0/h;III)V

    move-object/from16 v1, v30

    .line 67
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_1b
    return-void
.end method
