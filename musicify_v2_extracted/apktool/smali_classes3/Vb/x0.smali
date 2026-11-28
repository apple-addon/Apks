.class public final LVb/x0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V
    .locals 48

    move-object/from16 v1, p0

    move/from16 v0, p20

    move/from16 v2, p21

    move/from16 v3, p22

    const/16 v14, 0x80

    const/16 v15, 0x10

    const/16 v16, 0x20

    const/16 v17, 0x2

    const/16 v18, 0x4

    const v19, -0x1c00001

    const v4, -0x7ba4f1b4

    move-object/from16 v5, p19

    const v20, -0x70001

    .line 1
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v5, v0, 0x6

    if-nez v5, :cond_1

    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    move/from16 v5, v18

    goto :goto_0

    :cond_0
    move/from16 v5, v17

    :goto_0
    or-int/2addr v5, v0

    goto :goto_1

    :cond_1
    move v5, v0

    :goto_1
    and-int/lit8 v17, v3, 0x2

    if-eqz v17, :cond_3

    or-int/lit8 v5, v5, 0x30

    move-object/from16 v7, p1

    :cond_2
    const/high16 v21, 0x30000000

    goto :goto_3

    :cond_3
    and-int/lit8 v21, v0, 0x30

    move-object/from16 v7, p1

    if-nez v21, :cond_2

    const/high16 v21, 0x30000000

    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_4

    move/from16 v22, v16

    goto :goto_2

    :cond_4
    move/from16 v22, v15

    :goto_2
    or-int v5, v5, v22

    :goto_3
    and-int/lit8 v18, v3, 0x4

    const/16 v22, 0x100

    if-eqz v18, :cond_6

    or-int/lit16 v5, v5, 0x180

    :cond_5
    move-object/from16 v8, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v8, v0, 0x180

    if-nez v8, :cond_5

    move-object/from16 v8, p2

    invoke-virtual {v4, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_7

    move/from16 v24, v22

    goto :goto_4

    :cond_7
    move/from16 v24, v14

    :goto_4
    or-int v5, v5, v24

    :goto_5
    and-int/lit8 v24, v3, 0x8

    const/16 v25, 0x400

    if-eqz v24, :cond_9

    or-int/lit16 v5, v5, 0xc00

    :cond_8
    move-object/from16 v9, p3

    goto :goto_7

    :cond_9
    and-int/lit16 v9, v0, 0xc00

    if-nez v9, :cond_8

    move-object/from16 v9, p3

    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_a

    const/16 v27, 0x800

    goto :goto_6

    :cond_a
    move/from16 v27, v25

    :goto_6
    or-int v5, v5, v27

    :goto_7
    and-int/lit8 v27, v3, 0x10

    if-eqz v27, :cond_c

    or-int/lit16 v5, v5, 0x6000

    :cond_b
    move-object/from16 v10, p4

    goto :goto_9

    :cond_c
    and-int/lit16 v10, v0, 0x6000

    if-nez v10, :cond_b

    move-object/from16 v10, p4

    invoke-virtual {v4, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v29

    if-eqz v29, :cond_d

    const/16 v29, 0x4000

    goto :goto_8

    :cond_d
    const/16 v29, 0x2000

    :goto_8
    or-int v5, v5, v29

    :goto_9
    and-int/lit8 v29, v3, 0x20

    const/high16 v30, 0x30000

    const/high16 v31, 0x10000

    const/high16 v32, 0x20000

    if-eqz v29, :cond_e

    or-int v5, v5, v30

    move-object/from16 v15, p5

    goto :goto_b

    :cond_e
    and-int v30, v0, v30

    move-object/from16 v15, p5

    if-nez v30, :cond_10

    invoke-virtual {v4, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_f

    move/from16 v33, v32

    goto :goto_a

    :cond_f
    move/from16 v33, v31

    :goto_a
    or-int v5, v5, v33

    :cond_10
    :goto_b
    and-int/lit8 v33, v3, 0x40

    const/high16 v34, 0x80000

    const/high16 v35, 0x100000

    const/high16 v36, 0x180000

    if-eqz v33, :cond_11

    or-int v5, v5, v36

    move-object/from16 v6, p6

    const/16 v46, 0x1

    goto :goto_d

    :cond_11
    and-int v37, v0, v36

    move-object/from16 v6, p6

    const/16 v46, 0x1

    if-nez v37, :cond_13

    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v37

    if-eqz v37, :cond_12

    move/from16 v37, v35

    goto :goto_c

    :cond_12
    move/from16 v37, v34

    :goto_c
    or-int v5, v5, v37

    :cond_13
    :goto_d
    and-int/lit16 v12, v3, 0x80

    const/high16 v38, 0x800000

    const/high16 v39, 0xc00000

    if-eqz v12, :cond_14

    or-int v5, v5, v39

    move-object/from16 v14, p7

    goto :goto_f

    :cond_14
    and-int v39, v0, v39

    move-object/from16 v14, p7

    if-nez v39, :cond_16

    invoke-virtual {v4, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v40

    if-eqz v40, :cond_15

    move/from16 v40, v38

    goto :goto_e

    :cond_15
    const/high16 v40, 0x400000

    :goto_e
    or-int v5, v5, v40

    :cond_16
    :goto_f
    const/high16 v40, 0x6000000

    and-int v41, v0, v40

    move-object/from16 v11, p8

    if-nez v41, :cond_18

    invoke-virtual {v4, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v42

    if-eqz v42, :cond_17

    const/high16 v42, 0x4000000

    goto :goto_10

    :cond_17
    const/high16 v42, 0x2000000

    :goto_10
    or-int v5, v5, v42

    :cond_18
    and-int/lit16 v13, v3, 0x200

    if-eqz v13, :cond_19

    or-int v5, v5, v21

    move/from16 v0, p9

    goto :goto_12

    :cond_19
    and-int v21, v0, v21

    move/from16 v0, p9

    if-nez v21, :cond_1b

    invoke-virtual {v4, v0}, Lz0/q;->d(F)Z

    move-result v21

    if-eqz v21, :cond_1a

    const/high16 v21, 0x20000000

    goto :goto_11

    :cond_1a
    const/high16 v21, 0x10000000

    :goto_11
    or-int v5, v5, v21

    :cond_1b
    :goto_12
    or-int/lit8 v21, v2, 0x6

    move/from16 p19, v5

    const/16 v0, 0x800

    and-int/lit16 v5, v3, 0x800

    if-eqz v5, :cond_1c

    or-int/lit8 v16, v2, 0x36

    :goto_13
    move/from16 v0, v16

    goto :goto_15

    :cond_1c
    move/from16 v0, p11

    invoke-virtual {v4, v0}, Lz0/q;->c(Z)Z

    move-result v43

    if-eqz v43, :cond_1d

    move/from16 v30, v16

    goto :goto_14

    :cond_1d
    const/16 v30, 0x10

    :goto_14
    or-int v16, v21, v30

    goto :goto_13

    :goto_15
    move/from16 v16, v5

    and-int/lit16 v5, v3, 0x1000

    if-eqz v5, :cond_1e

    or-int/lit16 v0, v0, 0x180

    :goto_16
    move/from16 v21, v5

    const/16 v5, 0x2000

    goto :goto_18

    :cond_1e
    move/from16 v21, v0

    move/from16 v0, p12

    invoke-virtual {v4, v0}, Lz0/q;->c(Z)Z

    move-result v30

    if-eqz v30, :cond_1f

    goto :goto_17

    :cond_1f
    const/16 v22, 0x80

    :goto_17
    or-int v21, v21, v22

    move/from16 v0, v21

    goto :goto_16

    :goto_18
    and-int/lit16 v6, v3, 0x2000

    if-eqz v6, :cond_20

    or-int/lit16 v0, v0, 0xc00

    :goto_19
    move/from16 v22, v6

    const/16 v5, 0x4000

    goto :goto_1a

    :cond_20
    move/from16 v5, p13

    invoke-virtual {v4, v5}, Lz0/q;->e(I)Z

    move-result v22

    if-eqz v22, :cond_21

    const/16 v25, 0x800

    :cond_21
    or-int v0, v0, v25

    goto :goto_19

    :goto_1a
    and-int/lit16 v6, v3, 0x4000

    if-eqz v6, :cond_23

    or-int/lit16 v0, v0, 0x6000

    :cond_22
    move-object/from16 v5, p14

    goto :goto_1c

    :cond_23
    and-int/lit16 v5, v2, 0x6000

    if-nez v5, :cond_22

    move-object/from16 v5, p14

    invoke-virtual {v4, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_24

    const/16 v41, 0x4000

    goto :goto_1b

    :cond_24
    const/16 v41, 0x2000

    :goto_1b
    or-int v0, v0, v41

    :goto_1c
    const v25, 0x8000

    and-int v30, v3, v25

    if-nez v30, :cond_25

    move/from16 v30, v0

    move-object/from16 v0, p15

    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v37

    if-eqz v37, :cond_26

    move/from16 v37, v32

    goto :goto_1d

    :cond_25
    move/from16 v30, v0

    move-object/from16 v0, p15

    :cond_26
    move/from16 v37, v31

    :goto_1d
    or-int v30, v30, v37

    and-int v31, v3, v31

    if-eqz v31, :cond_27

    or-int v30, v30, v36

    move/from16 v0, p16

    goto :goto_1e

    :cond_27
    and-int v36, v2, v36

    move/from16 v0, p16

    if-nez v36, :cond_29

    invoke-virtual {v4, v0}, Lz0/q;->e(I)Z

    move-result v36

    if-eqz v36, :cond_28

    move/from16 v34, v35

    :cond_28
    or-int v30, v30, v34

    :cond_29
    :goto_1e
    and-int v34, v3, v32

    move-object/from16 v0, p17

    if-nez v34, :cond_2a

    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_2a

    move/from16 v28, v38

    goto :goto_1f

    :cond_2a
    const/high16 v28, 0x400000

    :goto_1f
    or-int v28, v30, v28

    const/high16 v30, 0x40000

    and-int v30, v3, v30

    if-eqz v30, :cond_2b

    or-int v23, v28, v40

    move/from16 v0, p18

    goto :goto_21

    :cond_2b
    move/from16 v0, p18

    invoke-virtual {v4, v0}, Lz0/q;->e(I)Z

    move-result v34

    if-eqz v34, :cond_2c

    const/high16 v26, 0x4000000

    goto :goto_20

    :cond_2c
    const/high16 v26, 0x2000000

    :goto_20
    or-int v23, v28, v26

    :goto_21
    const v26, 0x12492493

    and-int v0, p19, v26

    const v2, 0x12492492

    if-ne v0, v2, :cond_2e

    const v0, 0x2492493

    and-int v0, v23, v0

    const v2, 0x2492492

    if-ne v0, v2, :cond_2e

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_2d

    goto :goto_23

    .line 2
    :cond_2d
    invoke-virtual {v4}, Lz0/q;->I()V

    move-object/from16 v17, p6

    move-object/from16 v11, p10

    move/from16 v12, p11

    move/from16 v13, p12

    move-object/from16 v16, p15

    move/from16 v0, p16

    move-object/from16 v18, p17

    move/from16 v19, p18

    move-object v2, v4

    move-object v3, v8

    move-object v8, v14

    move-object v6, v15

    move/from16 v14, p13

    move-object v15, v5

    move-object v5, v10

    move/from16 v10, p9

    :goto_22
    move-object v4, v9

    goto/16 :goto_3a

    .line 3
    :cond_2e
    :goto_23
    invoke-virtual {v4}, Lz0/q;->z0()V

    and-int/lit8 v0, p20, 0x1

    if-eqz v0, :cond_32

    invoke-virtual {v4}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_2f

    goto :goto_24

    .line 4
    :cond_2f
    invoke-virtual {v4}, Lz0/q;->I()V

    and-int v0, v3, v25

    if-eqz v0, :cond_30

    and-int v23, v23, v20

    :cond_30
    and-int v0, v3, v32

    if-eqz v0, :cond_31

    and-int v23, v23, v19

    :cond_31
    move/from16 v0, v23

    move-object/from16 v23, v14

    move v14, v0

    move-object/from16 v22, p6

    move/from16 v24, p9

    move-object/from16 v13, p10

    move/from16 v16, p11

    move/from16 v18, p12

    move/from16 v31, p13

    move/from16 v6, p16

    move-object/from16 v2, p17

    move/from16 v12, p18

    move-object v0, v5

    move-object/from16 v5, p15

    goto/16 :goto_2e

    :cond_32
    :goto_24
    const/4 v0, 0x0

    if-eqz v17, :cond_33

    move-object v7, v0

    :cond_33
    if-eqz v18, :cond_34

    move-object v8, v0

    :cond_34
    if-eqz v24, :cond_35

    move-object v9, v0

    :cond_35
    if-eqz v27, :cond_36

    move-object v10, v0

    :cond_36
    if-eqz v29, :cond_37

    move-object v15, v0

    :cond_37
    if-eqz v33, :cond_38

    move-object/from16 v17, v0

    goto :goto_25

    :cond_38
    move-object/from16 v17, p6

    :goto_25
    if-eqz v12, :cond_39

    move-object v14, v0

    :cond_39
    if-eqz v13, :cond_3a

    .line 5
    sget v12, LVb/y0;->a:F

    const/high16 v12, 0x3f800000    # 1.0f

    goto :goto_26

    :cond_3a
    move/from16 v12, p9

    .line 6
    :goto_26
    sget-object v13, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    if-eqz v16, :cond_3b

    const/16 v16, 0x0

    goto :goto_27

    :cond_3b
    move/from16 v16, p11

    :goto_27
    if-eqz v21, :cond_3c

    const/16 v18, 0x0

    goto :goto_28

    :cond_3c
    move/from16 v18, p12

    :goto_28
    if-eqz v22, :cond_3d

    const/16 v21, -0x1

    goto :goto_29

    :cond_3d
    move/from16 v21, p13

    :goto_29
    if-eqz v6, :cond_3e

    goto :goto_2a

    :cond_3e
    move-object v0, v5

    :goto_2a
    and-int v5, v3, v25

    if-eqz v5, :cond_3f

    .line 7
    invoke-static {v4}, LVb/J;->a(Lz0/n;)LVb/I;

    move-result-object v5

    and-int v23, v23, v20

    goto :goto_2b

    :cond_3f
    move-object/from16 v5, p15

    :goto_2b
    if-eqz v31, :cond_40

    move/from16 v6, v46

    goto :goto_2c

    :cond_40
    move/from16 v6, p16

    :goto_2c
    and-int v20, v3, v32

    if-eqz v20, :cond_41

    .line 8
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 9
    invoke-virtual {v4, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 10
    check-cast v2, Lbc/g;

    .line 11
    iget-object v2, v2, Lbc/g;->w:Lg8/a;

    .line 12
    invoke-virtual {v2, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v2

    and-int v19, v23, v19

    move/from16 v23, v19

    goto :goto_2d

    :cond_41
    move-object/from16 v2, p17

    :goto_2d
    move/from16 v22, v23

    move-object/from16 v23, v14

    move/from16 v14, v22

    move/from16 v24, v12

    move-object/from16 v22, v17

    move/from16 v31, v21

    if-eqz v30, :cond_42

    move/from16 v12, v46

    goto :goto_2e

    :cond_42
    move/from16 v12, p18

    .line 13
    :goto_2e
    invoke-virtual {v4}, Lz0/q;->Z()V

    move-object/from16 p1, v2

    .line 14
    sget-object v2, LS/e;->c:LS/e$l;

    .line 15
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    move/from16 p2, v6

    const/4 v6, 0x0

    .line 16
    invoke-static {v2, v3, v4, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v2

    move-object/from16 p3, v7

    .line 17
    iget-wide v6, v4, Lz0/q;->T:J

    .line 18
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 19
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    move-result-object v6

    .line 20
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v7

    .line 21
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 23
    invoke-virtual {v4}, Lz0/q;->G()V

    move/from16 p4, v3

    .line 24
    iget-boolean v3, v4, Lz0/q;->S:Z

    if-eqz v3, :cond_43

    .line 25
    invoke-virtual {v4, v1}, Lz0/q;->H(Loi/a;)V

    goto :goto_2f

    .line 26
    :cond_43
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 27
    :goto_2f
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 28
    invoke-static {v2, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 29
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 30
    invoke-static {v6, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 31
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 p4, v9

    .line 32
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 33
    invoke-static {v4, v6, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 34
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 35
    invoke-static {v4, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    move-object/from16 p5, v10

    .line 36
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 37
    invoke-static {v7, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 38
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 39
    sget-object v11, LO0/c$a;->a:LO0/e;

    move/from16 p6, v12

    const/4 v12, 0x0

    .line 40
    invoke-static {v11, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v11

    move-object/from16 p7, v13

    .line 41
    iget-wide v12, v4, Lz0/q;->T:J

    .line 42
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    .line 43
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    move-result-object v13

    move/from16 p15, v14

    .line 44
    invoke-static {v7, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v14

    .line 45
    invoke-virtual {v4}, Lz0/q;->G()V

    move-object/from16 p9, v7

    .line 46
    iget-boolean v7, v4, Lz0/q;->S:Z

    if-eqz v7, :cond_44

    .line 47
    invoke-virtual {v4, v1}, Lz0/q;->H(Loi/a;)V

    goto :goto_30

    .line 48
    :cond_44
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 49
    :goto_30
    invoke-static {v11, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 50
    invoke-static {v13, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 51
    invoke-static {v12, v4, v9, v4, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 52
    invoke-static {v14, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 53
    sget-object v1, LS/q;->a:LS/q;

    .line 54
    invoke-virtual/range {p7 .. p7}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v27

    .line 55
    sget-object v2, LRb/n;->f:Lz0/E1;

    .line 56
    invoke-virtual {v4, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 57
    check-cast v2, Lbc/f;

    .line 58
    iget-object v2, v2, Lbc/f;->h:La0/g;

    shr-int/lit8 v3, p19, 0xf

    and-int/lit16 v6, v3, 0x3f0

    shr-int/lit8 v7, p19, 0x12

    and-int/lit16 v7, v7, 0x1c00

    or-int/2addr v6, v7

    shr-int/lit8 v7, p19, 0x3

    const/high16 v9, 0x1c00000

    and-int/2addr v9, v7

    or-int v34, v6, v9

    shr-int/lit8 v6, p15, 0x9

    and-int/lit8 v35, v6, 0xe

    const/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v21, 0x0

    const/16 v26, 0x0

    const/16 v29, 0x0

    const/16 v36, 0xb21

    move-object/from16 v28, p8

    move-object/from16 v25, v2

    move-object/from16 v33, v4

    .line 59
    invoke-static/range {v21 .. v36}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    move-object/from16 v17, v22

    move-object/from16 v14, v23

    move/from16 v12, v24

    move/from16 v4, v31

    move-object/from16 v2, v33

    const v9, 0x6347f887

    invoke-virtual {v2, v9}, Lz0/q;->P(I)V

    if-nez v0, :cond_45

    :goto_31
    const/4 v1, 0x0

    goto :goto_32

    .line 60
    :cond_45
    invoke-virtual {v1}, LS/q;->b()LO0/i;

    move-result-object v1

    and-int/lit8 v9, v6, 0x70

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    .line 61
    invoke-virtual {v0, v1, v2, v9}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_31

    .line 62
    :goto_32
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    move/from16 v1, v46

    .line 63
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    if-eqz p3, :cond_46

    const v1, -0x1367f671

    .line 64
    invoke-virtual {v2, v1}, Lz0/q;->P(I)V

    .line 65
    sget v1, LVb/y0;->a:F

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v13, 0xd

    move/from16 p11, v1

    move/from16 p12, v9

    move/from16 p13, v10

    move/from16 p10, v11

    move/from16 p14, v13

    .line 66
    invoke-static/range {p9 .. p14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v22

    move-object/from16 v1, p9

    .line 67
    iget-wide v9, v5, LVb/I;->b:J

    .line 68
    sget-object v11, LRb/n;->e:Lz0/E1;

    .line 69
    invoke-virtual {v2, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v11

    .line 70
    check-cast v11, Lbc/g;

    .line 71
    iget-object v11, v11, Lbc/g;->C:Lg8/a;

    .line 72
    invoke-virtual {v11, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v41

    and-int/lit8 v7, v7, 0xe

    or-int/lit8 v43, v7, 0x30

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v44, 0x0

    const v45, 0x1fff8

    move-object/from16 v21, p3

    move-object/from16 v42, v2

    move-wide/from16 v23, v9

    .line 73
    invoke-static/range {v21 .. v45}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v7, v21

    const/4 v9, 0x0

    .line 74
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    goto/16 :goto_33

    :cond_46
    move-object/from16 v7, p3

    move-object/from16 v1, p9

    if-eqz v8, :cond_47

    const v9, -0x1361e31d

    .line 75
    invoke-virtual {v2, v9}, Lz0/q;->P(I)V

    .line 76
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v9

    invoke-static {v9}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v9

    .line 77
    invoke-virtual {v9, v8}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v21

    .line 78
    sget v9, LVb/y0;->b:F

    .line 79
    sget v10, LVb/y0;->c:F

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/16 v19, 0x5

    move-object/from16 p9, v1

    move/from16 p11, v9

    move/from16 p13, v10

    move/from16 p10, v11

    move/from16 p12, v13

    move/from16 p14, v19

    .line 80
    invoke-static/range {p9 .. p14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v22

    .line 81
    invoke-static/range {v21 .. v21}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 82
    iget-wide v9, v5, LVb/I;->a:J

    .line 83
    sget-object v11, LRb/n;->e:Lz0/E1;

    .line 84
    invoke-virtual {v2, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v11

    .line 85
    check-cast v11, Lbc/g;

    .line 86
    iget-object v11, v11, Lbc/g;->u:Lg8/a;

    .line 87
    invoke-virtual {v11, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v41

    const/16 v40, 0x0

    const/16 v43, 0x30

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v44, 0x0

    const v45, 0x1fff8

    move-object/from16 v42, v2

    move-wide/from16 v23, v9

    .line 88
    invoke-static/range {v21 .. v45}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    const/4 v9, 0x0

    .line 89
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    goto :goto_33

    :cond_47
    const/4 v9, 0x0

    const v10, -0x13591a86

    .line 90
    invoke-virtual {v2, v10}, Lz0/q;->P(I)V

    .line 91
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    :goto_33
    const v9, 0x28aa8f0e

    .line 92
    invoke-virtual {v2, v9}, Lz0/q;->P(I)V

    if-eqz p4, :cond_49

    const v9, 0x28aa917b

    .line 93
    invoke-virtual {v2, v9}, Lz0/q;->P(I)V

    if-nez v7, :cond_48

    if-nez v8, :cond_48

    .line 94
    sget v9, LVb/y0;->d:F

    invoke-static {v1, v9}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v1

    invoke-static {v1, v2}, LE1/M;->c(LO0/i;Lz0/n;)V

    :cond_48
    const/4 v9, 0x0

    .line 95
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    .line 96
    iget-wide v9, v5, LVb/I;->a:J

    shr-int/lit8 v1, p19, 0x6

    and-int/lit8 v1, v1, 0x70

    shr-int/lit8 v11, p15, 0xf

    and-int/lit16 v11, v11, 0x380

    or-int/2addr v1, v11

    and-int/lit16 v6, v6, 0x1c00

    or-int/2addr v1, v6

    shl-int/lit8 v6, p15, 0x12

    const/high16 v11, 0xe000000

    and-int/2addr v6, v11

    or-int/2addr v1, v6

    shl-int/lit8 v6, p15, 0x18

    const/high16 v11, 0x70000000

    and-int/2addr v6, v11

    or-int v36, v1, v6

    move-object/from16 p3, v0

    .line 97
    iget-wide v0, v5, LVb/I;->c:J

    const/16 v34, 0x0

    const/16 v21, 0x0

    const/16 v25, 0x0

    move-wide/from16 v30, v0

    iget-wide v0, v5, LVb/I;->d:J

    const/16 v37, 0x411

    move-object/from16 v23, p1

    move/from16 v24, p2

    move-object/from16 v22, p4

    move-wide/from16 v28, v0

    move-object/from16 v35, v2

    move-wide/from16 v26, v9

    move/from16 v33, v16

    move/from16 v32, v18

    invoke-static/range {v21 .. v37}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    move-object/from16 v9, v22

    move-object/from16 v0, v23

    move/from16 v6, v24

    :goto_34
    const/4 v1, 0x0

    goto :goto_35

    :cond_49
    move/from16 v6, p2

    move-object/from16 v9, p4

    move-object/from16 p3, v0

    move-object/from16 v0, p1

    goto :goto_34

    .line 98
    :goto_35
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    const v1, 0x28aad817

    .line 99
    invoke-virtual {v2, v1}, Lz0/q;->P(I)V

    if-eqz p5, :cond_4a

    .line 100
    iget-wide v10, v5, LVb/I;->b:J

    .line 101
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 102
    invoke-virtual {v2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 103
    check-cast v1, Lbc/g;

    .line 104
    iget-object v1, v1, Lbc/g;->w:Lg8/a;

    .line 105
    invoke-virtual {v1, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v41

    shr-int/lit8 v1, p19, 0xc

    and-int/lit8 v43, v1, 0xe

    shr-int/lit8 v1, p15, 0xc

    const v13, 0xe000

    and-int/2addr v1, v13

    or-int/lit16 v1, v1, 0x180

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v22, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x2

    const/16 v37, 0x0

    const v45, 0x1affa

    move-object/from16 v21, p5

    move/from16 v38, p6

    move/from16 v44, v1

    move-object/from16 v42, v2

    move-wide/from16 v23, v10

    .line 106
    invoke-static/range {v21 .. v45}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v21

    move/from16 v1, v38

    :goto_36
    const/4 v11, 0x0

    goto :goto_37

    :cond_4a
    move-object/from16 v10, p5

    move/from16 v1, p6

    goto :goto_36

    .line 107
    :goto_37
    invoke-virtual {v2, v11}, Lz0/q;->Y(Z)V

    const v11, 0x28ab0323

    .line 108
    invoke-virtual {v2, v11}, Lz0/q;->P(I)V

    move-object/from16 p1, v0

    move/from16 p6, v1

    if-eqz v15, :cond_4b

    .line 109
    iget-wide v0, v5, LVb/I;->b:J

    .line 110
    sget-object v11, LRb/n;->e:Lz0/E1;

    .line 111
    invoke-virtual {v2, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v11

    .line 112
    check-cast v11, Lbc/g;

    .line 113
    iget-object v11, v11, Lbc/g;->w:Lg8/a;

    .line 114
    invoke-virtual {v11, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v41

    and-int/lit8 v43, v3, 0xe

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v22, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x2

    const/16 v37, 0x0

    const/16 v38, 0x1

    const/16 v44, 0x6180

    const v45, 0x1affa

    move-wide/from16 v23, v0

    move-object/from16 v42, v2

    move-object/from16 v21, v15

    .line 115
    invoke-static/range {v21 .. v45}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    :goto_38
    const/4 v1, 0x0

    goto :goto_39

    :cond_4b
    move-object/from16 v21, v15

    goto :goto_38

    .line 116
    :goto_39
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    const/4 v1, 0x1

    .line 117
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    move/from16 v0, v16

    move-object/from16 v16, v5

    move-object v5, v10

    move v10, v12

    move v12, v0

    move-object/from16 v15, p3

    move/from16 v19, p6

    move-object/from16 v11, p7

    move v0, v6

    move-object v3, v8

    move-object v8, v14

    move/from16 v13, v18

    move-object/from16 v6, v21

    move-object/from16 v18, p1

    move v14, v4

    goto/16 :goto_22

    .line 118
    :goto_3a
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    move-result-object v1

    if-eqz v1, :cond_4c

    move-object v2, v7

    move-object/from16 v7, v17

    move/from16 v17, v0

    new-instance v0, LVb/w0;

    move-object/from16 v9, p8

    move/from16 v20, p20

    move/from16 v21, p21

    move/from16 v22, p22

    move-object/from16 v47, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v22}, LVb/w0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;IIII)V

    move-object/from16 v1, v47

    .line 119
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_4c
    return-void
.end method
