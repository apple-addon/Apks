.class public final LX/j;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LX/d;LS/T0;LO/D0;LO/v1;ZLK/X0;IFLX/n;LX/a;Loi/l;LO0/e$b;LP/o$a;LH0/h;Lz0/n;II)V
    .locals 48

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object/from16 v5, p2

    move-object/from16 v0, p4

    move/from16 v14, p5

    move/from16 v8, p7

    move/from16 v6, p8

    move-object/from16 v7, p9

    move-object/from16 v15, p10

    move-object/from16 v2, p11

    move-object/from16 v10, p12

    move/from16 v9, p16

    move/from16 v11, p17

    const/high16 v16, 0xe000000

    const/high16 v17, 0x1c00000

    const/high16 v18, 0x380000

    const/high16 v19, 0x70000000

    const/16 v20, 0x1

    sget-object v13, LO0/c$a;->n:LO0/e$a;

    const v4, -0x22247a99

    move-object/from16 v12, p15

    .line 1
    invoke-interface {v12, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v12, v9, 0x6

    move/from16 p15, v12

    if-nez p15, :cond_1

    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_0

    const/16 v24, 0x4

    goto :goto_0

    :cond_0
    const/16 v24, 0x2

    :goto_0
    or-int v24, v9, v24

    goto :goto_1

    :cond_1
    move/from16 v24, v9

    :goto_1
    and-int/lit8 v25, v9, 0x30

    const/16 v26, 0x10

    if-nez v25, :cond_3

    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_2

    const/16 v25, 0x20

    goto :goto_2

    :cond_2
    move/from16 v25, v26

    :goto_2
    or-int v24, v24, v25

    :cond_3
    and-int/lit16 v12, v9, 0x180

    const/16 v27, 0x80

    move/from16 v28, v12

    if-nez v28, :cond_5

    invoke-virtual {v4, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_4

    const/16 v28, 0x100

    goto :goto_3

    :cond_4
    move/from16 v28, v27

    :goto_3
    or-int v24, v24, v28

    :cond_5
    and-int/lit16 v12, v9, 0xc00

    const/16 v29, 0x400

    move/from16 v30, v12

    if-nez v30, :cond_7

    const/4 v12, 0x0

    invoke-virtual {v4, v12}, Lz0/q;->c(Z)Z

    move-result v31

    if-eqz v31, :cond_6

    const/16 v12, 0x800

    goto :goto_4

    :cond_6
    move/from16 v12, v29

    :goto_4
    or-int v24, v24, v12

    :cond_7
    and-int/lit16 v12, v9, 0x6000

    const/16 v31, 0x2000

    if-nez v12, :cond_9

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    move-result v12

    invoke-virtual {v4, v12}, Lz0/q;->e(I)Z

    move-result v12

    if-eqz v12, :cond_8

    const/16 v12, 0x4000

    goto :goto_5

    :cond_8
    move/from16 v12, v31

    :goto_5
    or-int v24, v24, v12

    :cond_9
    const/high16 v12, 0x30000

    and-int v32, p16, v12

    const/high16 v33, 0x10000

    if-nez v32, :cond_b

    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v32

    if-eqz v32, :cond_a

    const/high16 v32, 0x20000

    goto :goto_6

    :cond_a
    move/from16 v32, v33

    :goto_6
    or-int v24, v24, v32

    :cond_b
    const/high16 v32, 0x180000

    and-int v34, p16, v32

    const/high16 v35, 0x80000

    move/from16 v36, v12

    if-nez v34, :cond_d

    invoke-virtual {v4, v14}, Lz0/q;->c(Z)Z

    move-result v34

    if-eqz v34, :cond_c

    const/high16 v34, 0x100000

    goto :goto_7

    :cond_c
    move/from16 v34, v35

    :goto_7
    or-int v24, v24, v34

    :cond_d
    const/high16 v34, 0xc00000

    and-int v37, p16, v34

    move-object/from16 v9, p6

    if-nez v37, :cond_f

    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v38

    if-eqz v38, :cond_e

    const/high16 v38, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v38, 0x400000

    :goto_8
    or-int v24, v24, v38

    :cond_f
    const/high16 v38, 0x6000000

    and-int v39, p16, v38

    if-nez v39, :cond_11

    invoke-virtual {v4, v8}, Lz0/q;->e(I)Z

    move-result v39

    if-eqz v39, :cond_10

    const/high16 v39, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v39, 0x2000000

    :goto_9
    or-int v24, v24, v39

    :cond_11
    const/high16 v39, 0x30000000

    and-int v40, p16, v39

    if-nez v40, :cond_13

    invoke-virtual {v4, v6}, Lz0/q;->d(F)Z

    move-result v40

    if-eqz v40, :cond_12

    const/high16 v40, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v40, 0x10000000

    :goto_a
    or-int v24, v24, v40

    :cond_13
    and-int/lit8 v40, v11, 0x6

    if-nez v40, :cond_15

    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v40

    if-eqz v40, :cond_14

    const/16 v40, 0x4

    goto :goto_b

    :cond_14
    const/16 v40, 0x2

    :goto_b
    or-int v40, v11, v40

    goto :goto_c

    :cond_15
    move/from16 v40, v11

    :goto_c
    and-int/lit8 v41, v11, 0x30

    if-nez v41, :cond_17

    invoke-virtual {v4, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v41

    if-eqz v41, :cond_16

    const/16 v26, 0x20

    :cond_16
    or-int v40, v40, v26

    :cond_17
    and-int/lit16 v12, v11, 0x180

    if-nez v12, :cond_19

    invoke-virtual {v4, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_18

    const/16 v27, 0x100

    :cond_18
    or-int v40, v40, v27

    :cond_19
    and-int/lit16 v12, v11, 0xc00

    if-nez v12, :cond_1b

    invoke-virtual {v4, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1a

    const/16 v29, 0x800

    :cond_1a
    or-int v40, v40, v29

    :cond_1b
    and-int/lit16 v12, v11, 0x6000

    if-nez v12, :cond_1d

    invoke-virtual {v4, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1c

    const/16 v31, 0x4000

    :cond_1c
    or-int v40, v40, v31

    :cond_1d
    and-int v12, v11, v36

    if-nez v12, :cond_1f

    move-object/from16 v12, p13

    invoke-virtual {v4, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_1e

    const/high16 v33, 0x20000

    :cond_1e
    or-int v40, v40, v33

    goto :goto_d

    :cond_1f
    move-object/from16 v12, p13

    :goto_d
    and-int v27, v11, v32

    move-object/from16 v9, p14

    if-nez v27, :cond_21

    invoke-virtual {v4, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_20

    const/high16 v35, 0x100000

    :cond_20
    or-int v40, v40, v35

    :cond_21
    move/from16 v11, v40

    const v27, 0x12492493

    and-int v15, v24, v27

    const v14, 0x12492492

    if-ne v15, v14, :cond_23

    const v14, 0x92493

    and-int/2addr v14, v11

    const v15, 0x92492

    if-eq v14, v15, :cond_22

    goto :goto_e

    :cond_22
    const/4 v14, 0x0

    goto :goto_f

    :cond_23
    :goto_e
    move/from16 v14, v20

    :goto_f
    and-int/lit8 v15, v24, 0x1

    invoke-virtual {v4, v15, v14}, Lz0/q;->s(IZ)Z

    move-result v14

    if-eqz v14, :cond_69

    if-ltz v8, :cond_24

    goto :goto_10

    .line 2
    :cond_24
    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "beyondViewportPageCount should be greater than or equal to 0, you selected "

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    .line 3
    invoke-static {v14}, LR/d;->a(Ljava/lang/String;)V

    :goto_10
    and-int/lit8 v14, v24, 0x70

    const/16 v15, 0x20

    if-ne v14, v15, :cond_25

    move/from16 v27, v20

    goto :goto_11

    :cond_25
    const/16 v27, 0x0

    .line 4
    :goto_11
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v15

    .line 5
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v27, :cond_27

    if-ne v15, v1, :cond_26

    goto :goto_12

    :cond_26
    const/4 v0, 0x3

    goto :goto_13

    .line 6
    :cond_27
    :goto_12
    new-instance v15, LF7/c;

    const/4 v0, 0x3

    invoke-direct {v15, v3, v0}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 7
    invoke-virtual {v4, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 8
    :goto_13
    check-cast v15, Loi/a;

    shr-int/lit8 v0, v24, 0x3

    and-int/lit8 v21, v0, 0xe

    shr-int/lit8 v27, v11, 0xf

    and-int/lit8 v29, v27, 0x70

    or-int v29, v21, v29

    move/from16 v31, v0

    and-int/lit16 v0, v11, 0x380

    or-int v0, v29, v0

    move/from16 v29, v0

    .line 9
    invoke-static {v9, v4}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    move-result-object v0

    .line 10
    invoke-static {v2, v4}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    move-result-object v9

    and-int/lit8 v33, v29, 0xe

    xor-int/lit8 v2, v33, 0x6

    move/from16 v33, v11

    const/4 v11, 0x4

    if-le v2, v11, :cond_28

    .line 11
    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_29

    :cond_28
    and-int/lit8 v2, v29, 0x6

    if-ne v2, v11, :cond_2a

    :cond_29
    move/from16 v2, v20

    goto :goto_14

    :cond_2a
    const/4 v2, 0x0

    :goto_14
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v2, v11

    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v2, v11

    invoke-virtual {v4, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v2, v11

    .line 12
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v11

    if-nez v2, :cond_2b

    if-ne v11, v1, :cond_2c

    .line 13
    :cond_2b
    sget-object v2, Lz0/a1;->a:Lz0/a1;

    new-instance v11, LX/f;

    const/4 v8, 0x0

    invoke-direct {v11, v0, v9, v15, v8}, LX/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v11, v2}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    move-result-object v0

    .line 14
    new-instance v9, LX/g;

    invoke-direct {v9, v0, v8, v3}, LX/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {v9, v2}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    move-result-object v42

    .line 15
    new-instance v41, LX/i;

    .line 16
    const-class v43, Lz0/D1;

    const-string v44, "value"

    const-string v45, "getValue()Ljava/lang/Object;"

    const/16 v46, 0x0

    invoke-direct/range {v41 .. v46}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    move-object/from16 v11, v41

    .line 17
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 18
    :cond_2c
    move-object v8, v11

    check-cast v8, Lvi/m;

    .line 19
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_2d

    .line 20
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 21
    invoke-virtual {v4}, Lz0/q;->p()Lei/e;

    move-result-object v0

    .line 22
    invoke-static {v0, v4}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    move-result-object v0

    .line 23
    :cond_2d
    check-cast v0, LNj/G;

    const/16 v15, 0x20

    if-ne v14, v15, :cond_2e

    move/from16 v2, v20

    goto :goto_15

    :cond_2e
    const/4 v2, 0x0

    .line 24
    :goto_15
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v2, :cond_2f

    if-ne v9, v1, :cond_30

    .line 25
    :cond_2f
    new-instance v9, LI/A0;

    const/4 v2, 0x2

    invoke-direct {v9, v3, v2}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 26
    invoke-virtual {v4, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 27
    :cond_30
    check-cast v9, Loi/a;

    const v2, 0xfff0

    and-int v2, v24, v2

    shr-int/lit8 v11, v24, 0x9

    const/high16 v15, 0x70000

    and-int v23, v11, v15

    or-int v2, v2, v23

    and-int v11, v11, v18

    or-int/2addr v2, v11

    shl-int/lit8 v11, v33, 0x15

    and-int v11, v11, v17

    or-int/2addr v2, v11

    shl-int/lit8 v11, v33, 0xf

    and-int v23, v11, v16

    or-int v2, v2, v23

    and-int v11, v11, v19

    or-int/2addr v2, v11

    and-int/lit8 v11, v2, 0x70

    xor-int/lit8 v11, v11, 0x30

    move/from16 v23, v15

    const/16 v15, 0x20

    if-le v11, v15, :cond_31

    .line 28
    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_32

    :cond_31
    and-int/lit8 v11, v2, 0x30

    if-ne v11, v15, :cond_33

    :cond_32
    move/from16 v11, v20

    goto :goto_16

    :cond_33
    const/4 v11, 0x0

    :goto_16
    and-int/lit16 v15, v2, 0x380

    xor-int/lit16 v15, v15, 0x180

    const/16 v3, 0x100

    if-le v15, v3, :cond_34

    .line 29
    invoke-virtual {v4, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_35

    :cond_34
    and-int/lit16 v15, v2, 0x180

    if-ne v15, v3, :cond_36

    :cond_35
    move/from16 v3, v20

    goto :goto_17

    :cond_36
    const/4 v3, 0x0

    :goto_17
    or-int/2addr v3, v11

    and-int/lit16 v11, v2, 0x1c00

    xor-int/lit16 v11, v11, 0xc00

    const/16 v15, 0x800

    if-le v11, v15, :cond_37

    const/4 v11, 0x0

    .line 30
    invoke-virtual {v4, v11}, Lz0/q;->c(Z)Z

    move-result v22

    if-nez v22, :cond_38

    :cond_37
    and-int/lit16 v11, v2, 0xc00

    if-ne v11, v15, :cond_39

    :cond_38
    move/from16 v11, v20

    goto :goto_18

    :cond_39
    const/4 v11, 0x0

    :goto_18
    or-int/2addr v3, v11

    const v11, 0xe000

    and-int/2addr v11, v2

    xor-int/lit16 v11, v11, 0x6000

    const/16 v15, 0x4000

    if-le v11, v15, :cond_3a

    .line 31
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    invoke-virtual {v4, v11}, Lz0/q;->e(I)Z

    move-result v11

    if-nez v11, :cond_3b

    :cond_3a
    and-int/lit16 v11, v2, 0x6000

    if-ne v11, v15, :cond_3c

    :cond_3b
    move/from16 v11, v20

    goto :goto_19

    :cond_3c
    const/4 v11, 0x0

    :goto_19
    or-int/2addr v3, v11

    and-int v11, v2, v16

    xor-int v11, v11, v38

    const/high16 v15, 0x4000000

    if-le v11, v15, :cond_3d

    .line 32
    invoke-virtual {v4, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_3e

    :cond_3d
    and-int v11, v2, v38

    if-ne v11, v15, :cond_3f

    :cond_3e
    move/from16 v11, v20

    goto :goto_1a

    :cond_3f
    const/4 v11, 0x0

    :goto_1a
    or-int/2addr v3, v11

    and-int v11, v2, v19

    xor-int v11, v11, v39

    const/high16 v13, 0x20000000

    if-le v11, v13, :cond_40

    .line 33
    invoke-virtual {v4, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_41

    :cond_40
    and-int v11, v2, v39

    if-ne v11, v13, :cond_42

    :cond_41
    move/from16 v11, v20

    goto :goto_1b

    :cond_42
    const/4 v11, 0x0

    :goto_1b
    or-int/2addr v3, v11

    and-int v11, v2, v18

    xor-int v11, v11, v32

    const/high16 v13, 0x100000

    if-le v11, v13, :cond_43

    .line 34
    invoke-virtual {v4, v6}, Lz0/q;->d(F)Z

    move-result v11

    if-nez v11, :cond_44

    :cond_43
    and-int v11, v2, v32

    if-ne v11, v13, :cond_45

    :cond_44
    move/from16 v11, v20

    goto :goto_1c

    :cond_45
    const/4 v11, 0x0

    :goto_1c
    or-int/2addr v3, v11

    and-int v11, v2, v17

    xor-int v11, v11, v34

    const/high16 v13, 0x800000

    if-le v11, v13, :cond_46

    .line 35
    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_47

    :cond_46
    and-int v11, v2, v34

    if-ne v11, v13, :cond_48

    :cond_47
    move/from16 v11, v20

    goto :goto_1d

    :cond_48
    const/4 v11, 0x0

    :goto_1d
    or-int/2addr v3, v11

    and-int/lit8 v11, v27, 0xe

    xor-int/lit8 v11, v11, 0x6

    const/4 v13, 0x4

    if-le v11, v13, :cond_49

    .line 36
    invoke-virtual {v4, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4a

    :cond_49
    and-int/lit8 v11, v27, 0x6

    if-ne v11, v13, :cond_4b

    :cond_4a
    move/from16 v11, v20

    goto :goto_1e

    :cond_4b
    const/4 v11, 0x0

    :goto_1e
    or-int/2addr v3, v11

    .line 37
    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v3, v11

    and-int v11, v2, v23

    xor-int v11, v11, v36

    const/high16 v15, 0x20000

    if-le v11, v15, :cond_4c

    move/from16 v11, p7

    .line 38
    invoke-virtual {v4, v11}, Lz0/q;->e(I)Z

    move-result v16

    if-nez v16, :cond_4d

    goto :goto_1f

    :cond_4c
    move/from16 v11, p7

    :goto_1f
    and-int v2, v2, v36

    if-ne v2, v15, :cond_4e

    :cond_4d
    move/from16 v2, v20

    goto :goto_20

    :cond_4e
    const/4 v2, 0x0

    :goto_20
    or-int/2addr v2, v3

    .line 39
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    .line 40
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_50

    if-ne v3, v1, :cond_4f

    goto :goto_21

    :cond_4f
    move v2, v13

    move-object v13, v0

    move v0, v2

    move-object v2, v3

    move-object v15, v4

    move-object v10, v8

    move-object/from16 v3, p1

    move-object/from16 v4, p3

    goto :goto_22

    .line 41
    :cond_50
    :goto_21
    new-instance v2, LX/I;

    move v3, v13

    move-object v13, v0

    move v0, v3

    move-object/from16 v3, p1

    move-object v15, v4

    move-object/from16 v4, p3

    invoke-direct/range {v2 .. v13}, LX/I;-><init>(LX/d;LO/D0;LS/T0;FLX/n;Lvi/m;Loi/a;LO0/e$b;ILP/o$a;LNj/G;)V

    move-object v10, v8

    .line 42
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 43
    :goto_22
    move-object v12, v2

    check-cast v12, LW/V;

    .line 44
    sget-object v2, LO/D0;->Vertical:LO/D0;

    if-ne v4, v2, :cond_51

    move/from16 v5, v20

    goto :goto_23

    :cond_51
    const/4 v5, 0x0

    :goto_23
    xor-int/lit8 v6, v21, 0x6

    if-le v6, v0, :cond_52

    .line 45
    invoke-virtual {v15, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_53

    :cond_52
    and-int/lit8 v6, v31, 0x6

    if-ne v6, v0, :cond_54

    :cond_53
    move/from16 v6, v20

    goto :goto_24

    :cond_54
    const/4 v6, 0x0

    :goto_24
    invoke-virtual {v15, v5}, Lz0/q;->c(Z)Z

    move-result v7

    or-int/2addr v6, v7

    .line 46
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_55

    if-ne v7, v1, :cond_56

    .line 47
    :cond_55
    new-instance v7, LX/k;

    invoke-direct {v7, v3, v5}, LX/k;-><init>(LX/d;Z)V

    .line 48
    invoke-virtual {v15, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 49
    :cond_56
    check-cast v7, LW/o0;

    const/16 v5, 0x20

    if-ne v14, v5, :cond_57

    move/from16 v6, v20

    goto :goto_25

    :cond_57
    const/4 v6, 0x0

    :goto_25
    and-int v8, v24, v23

    const/high16 v9, 0x20000

    if-ne v8, v9, :cond_58

    move/from16 v8, v20

    goto :goto_26

    :cond_58
    const/4 v8, 0x0

    :goto_26
    or-int/2addr v6, v8

    .line 50
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v8

    if-nez v6, :cond_5a

    if-ne v8, v1, :cond_59

    goto :goto_27

    :cond_59
    move-object/from16 v6, p4

    goto :goto_28

    .line 51
    :cond_5a
    :goto_27
    new-instance v8, LX/Z;

    move-object/from16 v6, p4

    invoke-direct {v8, v6, v3}, LX/Z;-><init>(LO/v1;LX/d;)V

    .line 52
    invoke-virtual {v15, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 53
    :goto_28
    check-cast v8, LX/Z;

    .line 54
    sget-object v9, LO/v;->a:Lz0/J;

    .line 55
    invoke-virtual {v15, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v9

    .line 56
    check-cast v9, LO/t;

    if-ne v14, v5, :cond_5b

    move/from16 v14, v20

    goto :goto_29

    :cond_5b
    const/4 v14, 0x0

    .line 57
    :goto_29
    invoke-virtual {v15, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    or-int v14, v14, v16

    .line 58
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v14, :cond_5c

    if-ne v5, v1, :cond_5d

    .line 59
    :cond_5c
    new-instance v5, LX/p;

    invoke-direct {v5, v3, v9}, LX/p;-><init>(LX/d;LO/t;)V

    .line 60
    invoke-virtual {v15, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 61
    :cond_5d
    move-object v9, v5

    check-cast v9, LX/p;

    .line 62
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    if-eqz p5, :cond_66

    const v5, -0x32e44cfd

    invoke-virtual {v15, v5}, Lz0/q;->P(I)V

    shr-int/lit8 v5, v24, 0x15

    and-int/lit8 v5, v5, 0x70

    or-int v5, v21, v5

    and-int/lit8 v16, v5, 0xe

    move/from16 p15, v5

    xor-int/lit8 v5, v16, 0x6

    if-le v5, v0, :cond_5e

    .line 63
    invoke-virtual {v15, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5f

    :cond_5e
    and-int/lit8 v5, p15, 0x6

    if-ne v5, v0, :cond_60

    :cond_5f
    move/from16 v0, v20

    goto :goto_2a

    :cond_60
    const/4 v0, 0x0

    :goto_2a
    and-int/lit8 v5, p15, 0x70

    xor-int/lit8 v5, v5, 0x30

    move/from16 v16, v0

    const/16 v0, 0x20

    if-le v5, v0, :cond_61

    invoke-virtual {v15, v11}, Lz0/q;->e(I)Z

    move-result v5

    if-nez v5, :cond_62

    :cond_61
    and-int/lit8 v5, p15, 0x30

    if-ne v5, v0, :cond_63

    :cond_62
    move/from16 v0, v20

    goto :goto_2b

    :cond_63
    const/4 v0, 0x0

    :goto_2b
    or-int v0, v16, v0

    .line 64
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_64

    if-ne v5, v1, :cond_65

    .line 65
    :cond_64
    new-instance v5, LX/o;

    invoke-direct {v5, v3, v11}, LX/o;-><init>(LX/d;I)V

    .line 66
    invoke-virtual {v15, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 67
    :cond_65
    check-cast v5, LX/o;

    .line 68
    iget-object v0, v3, LX/U;->x:LW/k;

    .line 69
    invoke-static {v5, v0, v4}, LW/m;->a(LW/p;LW/k;LO/D0;)LO0/i;

    move-result-object v0

    const/4 v1, 0x0

    .line 70
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    goto :goto_2c

    :cond_66
    const/4 v1, 0x0

    const v0, -0x32ddbe25

    .line 71
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 72
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    move-object v0, v14

    .line 73
    :goto_2c
    iget-object v1, v3, LX/U;->A:LX/S;

    move-object/from16 v5, p0

    .line 74
    invoke-interface {v5, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v1

    .line 75
    iget-object v5, v3, LX/U;->y:LW/c;

    invoke-interface {v1, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v1

    move/from16 v5, p5

    .line 76
    invoke-static {v1, v10, v7, v4, v5}, LW/p0;->a(LO0/i;Lvi/m;LW/o0;LO/D0;Z)LO0/i;

    move-result-object v1

    if-ne v4, v2, :cond_67

    move/from16 v2, v20

    goto :goto_2d

    :cond_67
    const/4 v2, 0x0

    :goto_2d
    if-eqz v5, :cond_68

    .line 77
    new-instance v7, LX/u;

    invoke-direct {v7, v2, v3, v13}, LX/u;-><init>(ZLX/d;LNj/G;)V

    const/4 v2, 0x0

    .line 78
    invoke-static {v14, v2, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v2

    .line 79
    invoke-interface {v1, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v1

    goto :goto_2e

    .line 80
    :cond_68
    invoke-interface {v1, v14}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v1

    .line 81
    :goto_2e
    invoke-interface {v1, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v2

    move-object v7, v8

    .line 82
    iget-object v8, v3, LX/U;->r:LQ/l;

    move v6, v5

    move-object/from16 v5, p6

    invoke-static/range {v2 .. v9}, LK/r1;->a(LO0/i;LO/e1;LO/D0;LK/X0;ZLO/f0;LQ/l;LX/p;)LO0/i;

    move-result-object v0

    .line 83
    new-instance v1, LX/h;

    invoke-direct {v1, v3}, LX/h;-><init>(LX/d;)V

    invoke-static {v14, v3, v1}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    move-result-object v1

    .line 84
    invoke-interface {v0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v0

    const/4 v1, 0x0

    move-object/from16 v2, p10

    .line 85
    invoke-static {v0, v2, v1}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    move-result-object v6

    move-object v5, v10

    const/4 v10, 0x0

    .line 86
    iget-object v7, v3, LX/U;->v:LW/f0;

    move-object v8, v12

    move-object v9, v15

    invoke-static/range {v5 .. v10}, LW/U;->a(Lvi/m;LO0/i;LW/f0;LW/V;Lz0/n;I)V

    goto :goto_2f

    :cond_69
    move-object/from16 v2, p10

    move-object v15, v4

    move v11, v8

    .line 87
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 88
    :goto_2f
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_6a

    move-object v1, v0

    new-instance v0, LX/e;

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move/from16 v16, p16

    move/from16 v17, p17

    move-object/from16 v47, v1

    move v8, v11

    move-object/from16 v1, p0

    move-object v11, v2

    move-object v2, v3

    move-object/from16 v3, p2

    invoke-direct/range {v0 .. v17}, LX/e;-><init>(LO0/i;LX/d;LS/T0;LO/D0;LO/v1;ZLK/X0;IFLX/n;LX/a;Loi/l;LO0/e$b;LP/o$a;LH0/h;II)V

    move-object/from16 v1, v47

    .line 89
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_6a
    return-void
.end method
