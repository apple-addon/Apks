.class public final LSb/F0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V
    .locals 29

    move-object/from16 v0, p10

    move/from16 v14, p14

    move/from16 v15, p15

    move/from16 v1, p16

    const v2, -0x6b47708b

    move-object/from16 v3, p13

    .line 1
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v2

    and-int/lit8 v3, v14, 0x6

    if-nez v3, :cond_1

    move-object/from16 v3, p0

    invoke-virtual {v2, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    move-object/from16 v3, p0

    move v6, v14

    :goto_1
    and-int/lit8 v7, v1, 0x2

    if-eqz v7, :cond_3

    or-int/lit8 v6, v6, 0x30

    :cond_2
    move/from16 v10, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v10, v14, 0x30

    if-nez v10, :cond_2

    move/from16 v10, p1

    invoke-virtual {v2, v10}, Lz0/q;->d(F)Z

    move-result v11

    if-eqz v11, :cond_4

    const/16 v11, 0x20

    goto :goto_2

    :cond_4
    const/16 v11, 0x10

    :goto_2
    or-int/2addr v6, v11

    :goto_3
    and-int/lit16 v11, v14, 0x180

    if-nez v11, :cond_6

    move-object/from16 v11, p2

    invoke-virtual {v2, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_5

    const/16 v16, 0x100

    goto :goto_4

    :cond_5
    const/16 v16, 0x80

    :goto_4
    or-int v6, v6, v16

    goto :goto_5

    :cond_6
    move-object/from16 v11, p2

    :goto_5
    and-int/lit8 v16, v1, 0x8

    if-eqz v16, :cond_8

    or-int/lit16 v6, v6, 0xc00

    :cond_7
    move-object/from16 v4, p3

    goto :goto_7

    :cond_8
    and-int/lit16 v4, v14, 0xc00

    if-nez v4, :cond_7

    move-object/from16 v4, p3

    invoke-virtual {v2, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_9

    const/16 v17, 0x800

    goto :goto_6

    :cond_9
    const/16 v17, 0x400

    :goto_6
    or-int v6, v6, v17

    :goto_7
    and-int/lit8 v17, v1, 0x10

    if-eqz v17, :cond_b

    or-int/lit16 v6, v6, 0x6000

    :cond_a
    move-object/from16 v5, p4

    goto :goto_9

    :cond_b
    and-int/lit16 v5, v14, 0x6000

    if-nez v5, :cond_a

    move-object/from16 v5, p4

    invoke-virtual {v2, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_c

    const/16 v19, 0x4000

    goto :goto_8

    :cond_c
    const/16 v19, 0x2000

    :goto_8
    or-int v6, v6, v19

    :goto_9
    and-int/lit8 v19, v1, 0x20

    const/high16 v20, 0x30000

    if-eqz v19, :cond_d

    or-int v6, v6, v20

    move-object/from16 v8, p5

    goto :goto_b

    :cond_d
    and-int v20, v14, v20

    move-object/from16 v8, p5

    if-nez v20, :cond_f

    invoke-virtual {v2, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_e

    const/high16 v21, 0x20000

    goto :goto_a

    :cond_e
    const/high16 v21, 0x10000

    :goto_a
    or-int v6, v6, v21

    :cond_f
    :goto_b
    and-int/lit8 v21, v1, 0x40

    const/high16 v22, 0x180000

    if-eqz v21, :cond_10

    or-int v6, v6, v22

    move-object/from16 v9, p6

    goto :goto_d

    :cond_10
    and-int v22, v14, v22

    move-object/from16 v9, p6

    if-nez v22, :cond_12

    invoke-virtual {v2, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_11

    const/high16 v23, 0x100000

    goto :goto_c

    :cond_11
    const/high16 v23, 0x80000

    :goto_c
    or-int v6, v6, v23

    :cond_12
    :goto_d
    and-int/lit16 v12, v1, 0x80

    const/high16 v24, 0xc00000

    if-eqz v12, :cond_13

    or-int v6, v6, v24

    move-object/from16 v13, p7

    goto :goto_f

    :cond_13
    and-int v24, v14, v24

    move-object/from16 v13, p7

    if-nez v24, :cond_15

    invoke-virtual {v2, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_14

    const/high16 v25, 0x800000

    goto :goto_e

    :cond_14
    const/high16 v25, 0x400000

    :goto_e
    or-int v6, v6, v25

    :cond_15
    :goto_f
    const/high16 v25, 0x6000000

    and-int v25, v14, v25

    if-nez v25, :cond_18

    and-int/lit16 v3, v1, 0x100

    if-nez v3, :cond_16

    move/from16 v3, p8

    invoke-virtual {v2, v3}, Lz0/q;->e(I)Z

    move-result v25

    if-eqz v25, :cond_17

    const/high16 v25, 0x4000000

    goto :goto_10

    :cond_16
    move/from16 v3, p8

    :cond_17
    const/high16 v25, 0x2000000

    :goto_10
    or-int v6, v6, v25

    goto :goto_11

    :cond_18
    move/from16 v3, p8

    :goto_11
    and-int/lit16 v3, v1, 0x200

    const/high16 v25, 0x30000000

    if-eqz v3, :cond_1a

    or-int v6, v6, v25

    :cond_19
    move/from16 v25, v3

    move-object/from16 v3, p9

    goto :goto_13

    :cond_1a
    and-int v25, v14, v25

    if-nez v25, :cond_19

    move/from16 v25, v3

    move-object/from16 v3, p9

    invoke-virtual {v2, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_1b

    const/high16 v26, 0x20000000

    goto :goto_12

    :cond_1b
    const/high16 v26, 0x10000000

    :goto_12
    or-int v6, v6, v26

    :goto_13
    and-int/lit16 v3, v1, 0x400

    if-eqz v3, :cond_1c

    or-int/lit8 v18, v15, 0x6

    goto :goto_16

    :cond_1c
    and-int/lit8 v26, v15, 0x6

    if-nez v26, :cond_1f

    and-int/lit8 v26, v15, 0x8

    if-nez v26, :cond_1d

    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v26

    goto :goto_14

    :cond_1d
    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v26

    :goto_14
    if-eqz v26, :cond_1e

    const/16 v18, 0x4

    goto :goto_15

    :cond_1e
    const/16 v18, 0x2

    :goto_15
    or-int v18, v15, v18

    goto :goto_16

    :cond_1f
    move/from16 v18, v15

    :goto_16
    and-int/lit16 v0, v1, 0x800

    if-eqz v0, :cond_20

    or-int/lit8 v18, v18, 0x30

    move/from16 v26, v0

    :goto_17
    move/from16 v0, v18

    goto :goto_19

    :cond_20
    and-int/lit8 v26, v15, 0x30

    if-nez v26, :cond_22

    move/from16 v26, v0

    move-object/from16 v0, p11

    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_21

    const/16 v20, 0x20

    goto :goto_18

    :cond_21
    const/16 v20, 0x10

    :goto_18
    or-int v18, v18, v20

    goto :goto_17

    :cond_22
    move/from16 v26, v0

    move-object/from16 v0, p11

    goto :goto_17

    :goto_19
    move/from16 v18, v3

    and-int/lit16 v3, v1, 0x1000

    if-eqz v3, :cond_23

    or-int/lit16 v0, v0, 0x180

    goto :goto_1c

    :cond_23
    move/from16 v20, v0

    and-int/lit16 v0, v15, 0x180

    if-nez v0, :cond_25

    move-object/from16 v0, p12

    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_24

    const/16 v23, 0x100

    goto :goto_1a

    :cond_24
    const/16 v23, 0x80

    :goto_1a
    or-int v20, v20, v23

    :goto_1b
    move/from16 v0, v20

    goto :goto_1c

    :cond_25
    move-object/from16 v0, p12

    goto :goto_1b

    :goto_1c
    const v20, 0x12492493

    move/from16 v22, v3

    and-int v3, v6, v20

    const v4, 0x12492492

    if-ne v3, v4, :cond_27

    and-int/lit16 v3, v0, 0x93

    const/16 v4, 0x92

    if-ne v3, v4, :cond_27

    invoke-virtual {v2}, Lz0/q;->j()Z

    move-result v3

    if-nez v3, :cond_26

    goto :goto_1d

    .line 2
    :cond_26
    invoke-virtual {v2}, Lz0/q;->I()V

    move-object/from16 v4, p3

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v24, v2

    move-object v6, v8

    move-object v7, v9

    move v2, v10

    move-object v8, v13

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v13, p12

    goto/16 :goto_27

    .line 3
    :cond_27
    :goto_1d
    invoke-virtual {v2}, Lz0/q;->z0()V

    and-int/lit8 v3, v14, 0x1

    const/4 v4, 0x1

    const v20, -0xe000001

    if-eqz v3, :cond_2a

    invoke-virtual {v2}, Lz0/q;->g0()Z

    move-result v3

    if-eqz v3, :cond_28

    goto :goto_1e

    .line 4
    :cond_28
    invoke-virtual {v2}, Lz0/q;->I()V

    and-int/lit16 v3, v1, 0x100

    if-eqz v3, :cond_29

    and-int v6, v6, v20

    :cond_29
    move/from16 v23, p8

    move-object/from16 v19, p10

    move-object/from16 v18, p11

    move-object/from16 v20, p12

    move v12, v6

    move-object/from16 v21, v8

    move v3, v10

    move-object/from16 v22, v13

    move-object/from16 v10, p3

    move-object/from16 v6, p9

    goto/16 :goto_26

    :cond_2a
    :goto_1e
    if-eqz v7, :cond_2b

    const/high16 v3, 0x3f800000    # 1.0f

    goto :goto_1f

    :cond_2b
    move v3, v10

    :goto_1f
    const/4 v7, 0x0

    if-eqz v16, :cond_2c

    move-object v10, v7

    goto :goto_20

    :cond_2c
    move-object/from16 v10, p3

    :goto_20
    if-eqz v17, :cond_2d

    .line 5
    sget-object v5, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    invoke-virtual {v5}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    move-result-object v5

    :cond_2d
    if-eqz v19, :cond_2e

    .line 6
    sget-object v8, Lm1/k$a;->b:Lm1/k$a$e;

    :cond_2e
    if-eqz v21, :cond_2f

    move-object v9, v7

    :cond_2f
    if-eqz v12, :cond_30

    move-object v13, v7

    :cond_30
    and-int/lit16 v12, v1, 0x100

    if-eqz v12, :cond_31

    and-int v6, v6, v20

    move v12, v6

    move v6, v4

    goto :goto_21

    :cond_31
    move v12, v6

    move/from16 v6, p8

    :goto_21
    if-eqz v25, :cond_32

    .line 7
    sget-object v16, Lbi/x;->a:Lbi/x;

    goto :goto_22

    :cond_32
    move-object/from16 v16, p9

    :goto_22
    if-eqz v18, :cond_33

    move-object/from16 v17, v7

    goto :goto_23

    :cond_33
    move-object/from16 v17, p10

    :goto_23
    if-eqz v26, :cond_34

    move-object/from16 v18, v7

    goto :goto_24

    :cond_34
    move-object/from16 v18, p11

    :goto_24
    if-eqz v22, :cond_35

    move/from16 v23, v6

    move-object/from16 v20, v7

    :goto_25
    move-object/from16 v21, v8

    move-object/from16 v22, v13

    move-object/from16 v6, v16

    move-object/from16 v19, v17

    goto :goto_26

    :cond_35
    move-object/from16 v20, p12

    move/from16 v23, v6

    goto :goto_25

    .line 8
    :goto_26
    invoke-virtual {v2}, Lz0/q;->Z()V

    .line 9
    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 10
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/content/Context;

    move/from16 p5, v3

    move-object/from16 p7, v5

    move-object/from16 p3, v7

    move-object/from16 p6, v10

    move-object/from16 p4, v11

    move-object/from16 p8, v18

    .line 11
    invoke-static/range {p3 .. p8}, LSb/F0;->b(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;LU0/f;)Li6/g$a;

    move-result-object v3

    move/from16 v10, p5

    move-object/from16 v5, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    .line 12
    invoke-static {v6}, Ln6/b;->a(Ljava/util/List;)Ljava/util/List;

    move-result-object v11

    iput-object v11, v3, Li6/g$a;->g:Ljava/util/List;

    .line 13
    invoke-virtual {v3, v4}, Li6/g$a;->b(Z)V

    .line 14
    iput-object v9, v3, Li6/g$a;->p:Landroid/graphics/drawable/ColorDrawable;

    const/4 v4, 0x0

    .line 15
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    iput-object v11, v3, Li6/g$a;->o:Ljava/lang/Integer;

    .line 16
    iput-object v9, v3, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 17
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v3, Li6/g$a;->q:Ljava/lang/Integer;

    .line 18
    invoke-virtual {v3}, Li6/g$a;->a()Li6/g;

    move-result-object v16

    shl-int/lit8 v3, v12, 0x6

    and-int/lit16 v3, v3, 0x380

    const v4, 0x8030

    or-int/2addr v3, v4

    shl-int/lit8 v4, v0, 0xc

    const v11, 0xe000

    and-int/2addr v4, v11

    or-int/2addr v3, v4

    shl-int/lit8 v0, v0, 0x12

    const/high16 v4, 0xe000000

    and-int/2addr v0, v4

    or-int v25, v3, v0

    shr-int/lit8 v0, v12, 0xf

    and-int/lit16 v0, v0, 0x1f8e

    const v27, 0xcae8

    const/16 v18, 0x0

    move-object/from16 v17, p0

    move/from16 v26, v0

    move-object/from16 v24, v2

    .line 19
    invoke-static/range {v16 .. v27}, LY5/r;->a(Ljava/lang/Object;LO0/i;LZ0/c;LZ0/c;Loi/l;Lm1/k;LV0/B;ILz0/n;III)V

    move-object v4, v5

    move-object v5, v7

    move-object v12, v8

    move-object v7, v9

    move v2, v10

    move-object/from16 v11, v19

    move-object/from16 v13, v20

    move-object/from16 v8, v22

    move/from16 v9, v23

    move-object v10, v6

    move-object/from16 v6, v21

    .line 20
    :goto_27
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_36

    move-object v3, v0

    new-instance v0, LSb/E0;

    move/from16 v16, v1

    move-object/from16 v28, v3

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    invoke-direct/range {v0 .. v16}, LSb/E0;-><init>(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;III)V

    move-object/from16 v3, v28

    .line 21
    iput-object v0, v3, Lz0/S0;->d:Loi/p;

    :cond_36
    return-void
.end method

.method public static final b(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;LU0/f;)Li6/g$a;
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "format"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Li6/g$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Li7/a;->k(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    if-eqz p5, :cond_0

    .line 24
    .line 25
    const/16 v1, 0x20

    .line 26
    .line 27
    iget-wide v2, p5, LU0/f;->a:J

    .line 28
    .line 29
    shr-long v1, v2, v1

    .line 30
    .line 31
    long-to-int v1, v1

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    float-to-int v1, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v1, p0

    .line 39
    :goto_0
    if-eqz p5, :cond_1

    .line 40
    .line 41
    const-wide v2, 0xffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    iget-wide v4, p5, LU0/f;->a:J

    .line 47
    .line 48
    and-long/2addr v2, v4

    .line 49
    long-to-int p0, v2

    .line 50
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    float-to-int p0, p0

    .line 55
    :cond_1
    invoke-static {v1, p0, p1}, Li7/h;->a(IILjava/lang/String;)Ljava/io/File;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    :cond_2
    iput-object p1, v0, Li6/g$a;->c:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-string p1, "coil_aspect_ratio"

    .line 66
    .line 67
    invoke-static {v0, p1, p0}, Li6/g$a;->d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const-string p0, "coil_crop_code"

    .line 71
    .line 72
    invoke-static {v0, p0, p3}, Li6/g$a;->d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const-string p0, "coil_file_format"

    .line 76
    .line 77
    invoke-static {v0, p0, p4}, Li6/g$a;->d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-object v0
.end method
