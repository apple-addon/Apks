.class public final Lcom/apple/android/music/ui/modal/x0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;Lz0/n;II)V
    .locals 24

    move-object/from16 v2, p8

    move-object/from16 v0, p9

    move-object/from16 v8, p11

    move/from16 v1, p14

    move/from16 v9, p15

    const/16 v3, 0x100

    const-string v4, "sheetState"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onDismissRequest"

    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onDisplayItems"

    invoke-static {v8, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x4be9b7f5    # 3.0633962E7f

    move-object/from16 v5, p13

    .line 1
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v11

    const/4 v12, 0x1

    and-int/lit8 v4, v9, 0x1

    if-eqz v4, :cond_0

    or-int/lit8 v5, v1, 0x6

    move v6, v5

    move-object/from16 v5, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v5, v1, 0x6

    if-nez v5, :cond_2

    move-object/from16 v5, p0

    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v6, 0x4

    goto :goto_0

    :cond_1
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v1

    goto :goto_1

    :cond_2
    move-object/from16 v5, p0

    move v6, v1

    :goto_1
    and-int/lit8 v7, v1, 0x30

    if-nez v7, :cond_4

    move-object/from16 v7, p1

    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_3

    const/16 v13, 0x20

    goto :goto_2

    :cond_3
    const/16 v13, 0x10

    :goto_2
    or-int/2addr v6, v13

    goto :goto_3

    :cond_4
    move-object/from16 v7, p1

    :goto_3
    and-int/lit16 v13, v1, 0x180

    if-nez v13, :cond_6

    move/from16 v13, p2

    invoke-virtual {v11, v13}, Lz0/q;->d(F)Z

    move-result v14

    if-eqz v14, :cond_5

    move v14, v3

    goto :goto_4

    :cond_5
    const/16 v14, 0x80

    :goto_4
    or-int/2addr v6, v14

    goto :goto_5

    :cond_6
    move/from16 v13, p2

    :goto_5
    and-int/lit16 v14, v1, 0xc00

    if-nez v14, :cond_9

    and-int/lit8 v14, v9, 0x8

    if-nez v14, :cond_7

    move-wide/from16 v14, p3

    invoke-virtual {v11, v14, v15}, Lz0/q;->f(J)Z

    move-result v16

    if-eqz v16, :cond_8

    const/16 v16, 0x800

    goto :goto_6

    :cond_7
    move-wide/from16 v14, p3

    :cond_8
    const/16 v16, 0x400

    :goto_6
    or-int v6, v6, v16

    goto :goto_7

    :cond_9
    move-wide/from16 v14, p3

    :goto_7
    move/from16 p13, v12

    and-int/lit16 v12, v1, 0x6000

    if-nez v12, :cond_a

    or-int/lit16 v6, v6, 0x2000

    :cond_a
    const/high16 v12, 0x30000

    or-int/2addr v6, v12

    const/high16 v12, 0x180000

    and-int/2addr v12, v1

    if-nez v12, :cond_c

    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_b

    const/high16 v12, 0x100000

    goto :goto_8

    :cond_b
    const/high16 v12, 0x80000

    :goto_8
    or-int/2addr v6, v12

    :cond_c
    const/high16 v12, 0xc00000

    and-int/2addr v12, v1

    if-nez v12, :cond_e

    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_d

    const/high16 v12, 0x800000

    goto :goto_9

    :cond_d
    const/high16 v12, 0x400000

    :goto_9
    or-int/2addr v6, v12

    :cond_e
    and-int/2addr v3, v9

    const/high16 v12, 0x6000000

    if-eqz v3, :cond_10

    or-int/2addr v6, v12

    :cond_f
    move-object/from16 v12, p10

    goto :goto_b

    :cond_10
    and-int/2addr v12, v1

    if-nez v12, :cond_f

    move-object/from16 v12, p10

    invoke-virtual {v11, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_11

    const/high16 v16, 0x4000000

    goto :goto_a

    :cond_11
    const/high16 v16, 0x2000000

    :goto_a
    or-int v6, v6, v16

    :goto_b
    const/high16 v16, 0x30000000

    and-int v16, v1, v16

    if-nez v16, :cond_13

    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_12

    const/high16 v16, 0x20000000

    goto :goto_c

    :cond_12
    const/high16 v16, 0x10000000

    :goto_c
    or-int v6, v6, v16

    :cond_13
    const v16, 0x12492493

    and-int v10, v6, v16

    const v0, 0x12492492

    if-ne v10, v0, :cond_15

    invoke-virtual {v11}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_14

    goto :goto_d

    .line 2
    :cond_14
    invoke-virtual {v11}, Lz0/q;->I()V

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move-object v1, v5

    move-object/from16 v17, v11

    move-object v11, v12

    move-wide v4, v14

    goto/16 :goto_12

    .line 3
    :cond_15
    :goto_d
    invoke-virtual {v11}, Lz0/q;->z0()V

    and-int/lit8 v0, v1, 0x1

    const v10, -0xe001

    if-eqz v0, :cond_18

    invoke-virtual {v11}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_16

    goto :goto_e

    .line 4
    :cond_16
    invoke-virtual {v11}, Lz0/q;->I()V

    and-int/lit8 v0, v9, 0x8

    if-eqz v0, :cond_17

    and-int/lit16 v6, v6, -0x1c01

    :cond_17
    and-int v0, v6, v10

    move-wide/from16 v18, p5

    move/from16 v10, p7

    move-object v7, v12

    move v12, v0

    move-object v0, v5

    goto :goto_11

    :cond_18
    :goto_e
    if-eqz v4, :cond_19

    .line 5
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    goto :goto_f

    :cond_19
    move-object v0, v5

    :goto_f
    and-int/lit8 v4, v9, 0x8

    if-eqz v4, :cond_1a

    .line 6
    sget-object v4, Lw0/A;->a:Lw0/A;

    invoke-static {v11}, Lw0/A;->b(Lz0/n;)J

    move-result-wide v4

    and-int/lit16 v6, v6, -0x1c01

    goto :goto_10

    :cond_1a
    move-wide v4, v14

    .line 7
    :goto_10
    sget-object v14, LRb/n;->d:Lz0/E1;

    .line 8
    invoke-virtual {v11, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v14

    .line 9
    check-cast v14, Lbc/a;

    .line 10
    iget-wide v14, v14, Lbc/a;->q:J

    and-int/2addr v6, v10

    .line 11
    sget v10, Lcom/apple/android/music/ui/modal/H;->c:F

    if-eqz v3, :cond_1b

    const/4 v3, 0x0

    move-object v7, v3

    move v12, v6

    move-wide/from16 v18, v14

    move-wide v14, v4

    goto :goto_11

    :cond_1b
    move-object v7, v12

    move-wide/from16 v18, v14

    move-wide v14, v4

    move v12, v6

    .line 12
    :goto_11
    invoke-virtual {v11}, Lz0/q;->Z()V

    const/4 v3, 0x0

    const/16 v4, 0xc

    .line 13
    invoke-static {v10, v10, v3, v3, v4}, La0/h;->b(FFFFI)La0/g;

    move-result-object v16

    .line 14
    sget-object v13, Lcom/apple/android/music/ui/modal/Q;->a:LH0/h;

    .line 15
    new-instance v3, Lcom/apple/android/music/ui/modal/w0;

    move-object/from16 v6, p1

    move/from16 v5, p2

    move-object/from16 v4, p12

    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/ui/modal/w0;-><init>(LH0/h;FLS/T0;Loi/l;Loi/l;)V

    move-object/from16 v21, v7

    const v4, 0x669f6dd3

    move/from16 v5, p13

    invoke-static {v4, v5, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v3

    shr-int/lit8 v4, v12, 0x15

    and-int/lit8 v4, v4, 0xe

    shl-int/lit8 v5, v12, 0x3

    and-int/lit8 v5, v5, 0x70

    or-int/2addr v4, v5

    const/16 v17, 0xc

    shr-int/lit8 v5, v12, 0xc

    and-int/lit16 v5, v5, 0x380

    or-int/2addr v4, v5

    shl-int/lit8 v5, v12, 0x12

    const/high16 v6, 0x70000000

    and-int/2addr v5, v6

    or-int/2addr v4, v5

    move-object/from16 v17, v11

    move-wide v11, v14

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v5, v16

    move-object/from16 v16, v3

    const/4 v3, 0x0

    move-wide/from16 v6, v18

    move/from16 v18, v4

    const/4 v4, 0x0

    const-wide/16 v8, 0x0

    move/from16 v19, v10

    const/4 v10, 0x0

    move/from16 v20, v19

    const/16 v19, 0xc06

    move/from16 v22, v20

    const/16 v20, 0x1998

    move-object v1, v0

    move-object/from16 v0, p9

    .line 16
    invoke-static/range {v0 .. v20}, Lw0/N2;->a(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;Lz0/n;III)V

    move-wide v4, v11

    move-object/from16 v11, v21

    move/from16 v8, v22

    .line 17
    :goto_12
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_1c

    move-object v2, v0

    new-instance v0, Lcom/apple/android/music/ui/modal/v0;

    move/from16 v3, p2

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move/from16 v14, p14

    move/from16 v15, p15

    move-object/from16 v23, v2

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/ui/modal/v0;-><init>(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;II)V

    move-object/from16 v2, v23

    .line 18
    iput-object v0, v2, Lz0/S0;->d:Loi/p;

    :cond_1c
    return-void
.end method
