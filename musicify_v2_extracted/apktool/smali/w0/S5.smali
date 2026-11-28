.class public final Lw0/S5;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LVb/O;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, LVb/O;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lz0/T;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lw0/S5;->a:Lz0/T;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(Lz1/X;LH0/h;Lz0/n;I)V
    .locals 3

    .line 1
    const v0, 0xe9e0ce

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p3

    .line 18
    and-int/lit8 v1, p3, 0x30

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/16 v1, 0x10

    .line 32
    .line 33
    :goto_1
    or-int/2addr v0, v1

    .line 34
    :cond_2
    and-int/lit8 v1, v0, 0x13

    .line 35
    .line 36
    const/16 v2, 0x12

    .line 37
    .line 38
    if-eq v1, v2, :cond_3

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    goto :goto_2

    .line 42
    :cond_3
    const/4 v1, 0x0

    .line 43
    :goto_2
    and-int/lit8 v2, v0, 0x1

    .line 44
    .line 45
    invoke-virtual {p2, v2, v1}, Lz0/q;->s(IZ)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    sget-object v1, Lw0/S5;->a:Lz0/T;

    .line 52
    .line 53
    invoke-virtual {p2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lz1/X;

    .line 58
    .line 59
    invoke-virtual {v2, p0}, Lz1/X;->d(Lz1/X;)Lz1/X;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v1, v2}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    and-int/lit8 v0, v0, 0x70

    .line 68
    .line 69
    const/16 v2, 0x8

    .line 70
    .line 71
    or-int/2addr v0, v2

    .line 72
    invoke-static {v1, p1, p2, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 77
    .line 78
    .line 79
    :goto_3
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-eqz p2, :cond_5

    .line 84
    .line 85
    new-instance v0, Lw0/R5;

    .line 86
    .line 87
    invoke-direct {v0, p0, p1, p3}, Lw0/R5;-><init>(Lz1/X;LH0/h;I)V

    .line 88
    .line 89
    .line 90
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 91
    .line 92
    :cond_5
    return-void
.end method

.method public static final b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V
    .locals 44

    move/from16 v0, p22

    move/from16 v1, p23

    move/from16 v2, p24

    const v3, 0x6bda414b

    move-object/from16 v4, p21

    .line 1
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    move-result-object v3

    and-int/lit8 v4, v0, 0x6

    if-nez v4, :cond_1

    move-object/from16 v4, p0

    invoke-virtual {v3, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x4

    goto :goto_0

    :cond_0
    const/4 v7, 0x2

    :goto_0
    or-int/2addr v7, v0

    goto :goto_1

    :cond_1
    move-object/from16 v4, p0

    move v7, v0

    :goto_1
    and-int/lit8 v8, v2, 0x2

    if-eqz v8, :cond_3

    or-int/lit8 v7, v7, 0x30

    :cond_2
    move-object/from16 v11, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v11, v0, 0x30

    if-nez v11, :cond_2

    move-object/from16 v11, p1

    invoke-virtual {v3, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    const/16 v12, 0x20

    goto :goto_2

    :cond_4
    const/16 v12, 0x10

    :goto_2
    or-int/2addr v7, v12

    :goto_3
    and-int/lit8 v12, v2, 0x4

    if-eqz v12, :cond_5

    or-int/lit16 v7, v7, 0x180

    move-wide/from16 v5, p2

    goto :goto_5

    :cond_5
    and-int/lit16 v15, v0, 0x180

    move-wide/from16 v5, p2

    if-nez v15, :cond_7

    invoke-virtual {v3, v5, v6}, Lz0/q;->f(J)Z

    move-result v16

    if-eqz v16, :cond_6

    const/16 v16, 0x100

    goto :goto_4

    :cond_6
    const/16 v16, 0x80

    :goto_4
    or-int v7, v7, v16

    :cond_7
    :goto_5
    and-int/lit8 v16, v2, 0x8

    const/16 v17, 0x800

    const/16 v18, 0x400

    const/4 v9, 0x0

    if-eqz v16, :cond_8

    or-int/lit16 v7, v7, 0xc00

    goto :goto_7

    :cond_8
    and-int/lit16 v10, v0, 0xc00

    if-nez v10, :cond_a

    invoke-virtual {v3, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_9

    move/from16 v10, v17

    goto :goto_6

    :cond_9
    move/from16 v10, v18

    :goto_6
    or-int/2addr v7, v10

    :cond_a
    :goto_7
    and-int/lit8 v10, v2, 0x10

    const/16 v20, 0x4000

    const/16 v21, 0x2000

    if-eqz v10, :cond_b

    or-int/lit16 v7, v7, 0x6000

    move-wide/from16 v13, p4

    goto :goto_9

    :cond_b
    and-int/lit16 v9, v0, 0x6000

    move-wide/from16 v13, p4

    if-nez v9, :cond_d

    invoke-virtual {v3, v13, v14}, Lz0/q;->f(J)Z

    move-result v24

    if-eqz v24, :cond_c

    move/from16 v24, v20

    goto :goto_8

    :cond_c
    move/from16 v24, v21

    :goto_8
    or-int v7, v7, v24

    :cond_d
    :goto_9
    and-int/lit8 v24, v2, 0x20

    const/high16 v25, 0x10000

    const/high16 v26, 0x30000

    const/high16 v27, 0x20000

    if-eqz v24, :cond_e

    or-int v7, v7, v26

    move-object/from16 v9, p6

    goto :goto_b

    :cond_e
    and-int v28, v0, v26

    move-object/from16 v9, p6

    if-nez v28, :cond_10

    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v29

    if-eqz v29, :cond_f

    move/from16 v29, v27

    goto :goto_a

    :cond_f
    move/from16 v29, v25

    :goto_a
    or-int v7, v7, v29

    :cond_10
    :goto_b
    and-int/lit8 v29, v2, 0x40

    const/high16 v30, 0x80000

    const/high16 v31, 0x100000

    const/high16 v32, 0x180000

    if-eqz v29, :cond_11

    or-int v7, v7, v32

    move-object/from16 v15, p7

    goto :goto_d

    :cond_11
    and-int v33, v0, v32

    move-object/from16 v15, p7

    if-nez v33, :cond_13

    invoke-virtual {v3, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_12

    move/from16 v34, v31

    goto :goto_c

    :cond_12
    move/from16 v34, v30

    :goto_c
    or-int v7, v7, v34

    :cond_13
    :goto_d
    and-int/lit16 v0, v2, 0x80

    const/high16 v34, 0x400000

    const/high16 v35, 0x800000

    const/high16 v36, 0xc00000

    if-eqz v0, :cond_15

    or-int v7, v7, v36

    :cond_14
    move/from16 v37, v0

    move-object/from16 v0, p8

    goto :goto_f

    :cond_15
    and-int v37, p22, v36

    if-nez v37, :cond_14

    move/from16 v37, v0

    move-object/from16 v0, p8

    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v38

    if-eqz v38, :cond_16

    move/from16 v38, v35

    goto :goto_e

    :cond_16
    move/from16 v38, v34

    :goto_e
    or-int v7, v7, v38

    :goto_f
    and-int/lit16 v0, v2, 0x100

    const/high16 v38, 0x6000000

    if-eqz v0, :cond_17

    or-int v7, v7, v38

    move-wide/from16 v4, p9

    goto :goto_11

    :cond_17
    and-int v38, p22, v38

    move-wide/from16 v4, p9

    if-nez v38, :cond_19

    invoke-virtual {v3, v4, v5}, Lz0/q;->f(J)Z

    move-result v6

    if-eqz v6, :cond_18

    const/high16 v6, 0x4000000

    goto :goto_10

    :cond_18
    const/high16 v6, 0x2000000

    :goto_10
    or-int/2addr v7, v6

    :cond_19
    :goto_11
    and-int/lit16 v6, v2, 0x200

    const/high16 v38, 0x30000000

    if-eqz v6, :cond_1b

    or-int v7, v7, v38

    :cond_1a
    move/from16 v38, v0

    move-object/from16 v0, p11

    goto :goto_13

    :cond_1b
    and-int v38, p22, v38

    if-nez v38, :cond_1a

    move/from16 v38, v0

    move-object/from16 v0, p11

    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v39

    if-eqz v39, :cond_1c

    const/high16 v39, 0x20000000

    goto :goto_12

    :cond_1c
    const/high16 v39, 0x10000000

    :goto_12
    or-int v7, v7, v39

    :goto_13
    and-int/lit16 v0, v2, 0x400

    if-eqz v0, :cond_1d

    or-int/lit8 v33, v1, 0x6

    move/from16 v39, v0

    move-object/from16 v0, p12

    goto :goto_15

    :cond_1d
    and-int/lit8 v39, v1, 0x6

    if-nez v39, :cond_1f

    move/from16 v39, v0

    move-object/from16 v0, p12

    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v40

    if-eqz v40, :cond_1e

    const/16 v33, 0x4

    goto :goto_14

    :cond_1e
    const/16 v33, 0x2

    :goto_14
    or-int v33, v1, v33

    goto :goto_15

    :cond_1f
    move/from16 v39, v0

    move-object/from16 v0, p12

    move/from16 v33, v1

    :goto_15
    and-int/lit16 v0, v2, 0x800

    if-eqz v0, :cond_21

    or-int/lit8 v33, v33, 0x30

    move-wide/from16 v4, p13

    :cond_20
    :goto_16
    move/from16 v16, v0

    move/from16 v0, v33

    goto :goto_18

    :cond_21
    and-int/lit8 v40, v1, 0x30

    move-wide/from16 v4, p13

    if-nez v40, :cond_20

    invoke-virtual {v3, v4, v5}, Lz0/q;->f(J)Z

    move-result v40

    if-eqz v40, :cond_22

    const/16 v16, 0x20

    goto :goto_17

    :cond_22
    const/16 v16, 0x10

    :goto_17
    or-int v33, v33, v16

    goto :goto_16

    :goto_18
    and-int/lit16 v4, v2, 0x1000

    if-eqz v4, :cond_24

    or-int/lit16 v0, v0, 0x180

    :cond_23
    move/from16 v5, p15

    goto :goto_1a

    :cond_24
    and-int/lit16 v5, v1, 0x180

    if-nez v5, :cond_23

    move/from16 v5, p15

    invoke-virtual {v3, v5}, Lz0/q;->e(I)Z

    move-result v19

    if-eqz v19, :cond_25

    const/16 v23, 0x100

    goto :goto_19

    :cond_25
    const/16 v23, 0x80

    :goto_19
    or-int v0, v0, v23

    :goto_1a
    move/from16 v19, v4

    and-int/lit16 v4, v2, 0x2000

    if-eqz v4, :cond_26

    or-int/lit16 v0, v0, 0xc00

    goto :goto_1c

    :cond_26
    move/from16 v23, v0

    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_28

    move/from16 v0, p16

    invoke-virtual {v3, v0}, Lz0/q;->c(Z)Z

    move-result v28

    if-eqz v28, :cond_27

    goto :goto_1b

    :cond_27
    move/from16 v17, v18

    :goto_1b
    or-int v17, v23, v17

    move/from16 v0, v17

    goto :goto_1c

    :cond_28
    move/from16 v0, p16

    move/from16 v0, v23

    :goto_1c
    move/from16 v17, v4

    and-int/lit16 v4, v2, 0x4000

    if-eqz v4, :cond_2a

    or-int/lit16 v0, v0, 0x6000

    move/from16 v18, v0

    :cond_29
    move/from16 v0, p17

    goto :goto_1e

    :cond_2a
    move/from16 v18, v0

    and-int/lit16 v0, v1, 0x6000

    if-nez v0, :cond_29

    move/from16 v0, p17

    invoke-virtual {v3, v0}, Lz0/q;->e(I)Z

    move-result v23

    if-eqz v23, :cond_2b

    goto :goto_1d

    :cond_2b
    move/from16 v20, v21

    :goto_1d
    or-int v18, v18, v20

    :goto_1e
    const v20, 0x8000

    and-int v20, v2, v20

    if-eqz v20, :cond_2c

    or-int v18, v18, v26

    move/from16 v0, p18

    goto :goto_20

    :cond_2c
    and-int v21, v1, v26

    move/from16 v0, p18

    if-nez v21, :cond_2e

    invoke-virtual {v3, v0}, Lz0/q;->e(I)Z

    move-result v21

    if-eqz v21, :cond_2d

    move/from16 v21, v27

    goto :goto_1f

    :cond_2d
    move/from16 v21, v25

    :goto_1f
    or-int v18, v18, v21

    :cond_2e
    :goto_20
    and-int v21, v2, v25

    if-eqz v21, :cond_2f

    or-int v18, v18, v32

    move-object/from16 v0, p19

    goto :goto_21

    :cond_2f
    and-int v23, v1, v32

    move-object/from16 v0, p19

    if-nez v23, :cond_31

    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_30

    move/from16 v30, v31

    :cond_30
    or-int v18, v18, v30

    :cond_31
    :goto_21
    and-int v23, v1, v36

    if-nez v23, :cond_33

    and-int v23, v2, v27

    move-object/from16 v0, p20

    if-nez v23, :cond_32

    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_32

    move/from16 v34, v35

    :cond_32
    or-int v18, v18, v34

    goto :goto_22

    :cond_33
    move-object/from16 v0, p20

    :goto_22
    const v23, 0x12492493

    and-int v0, v7, v23

    const v1, 0x12492492

    const/16 v23, 0x1

    if-ne v0, v1, :cond_35

    const v0, 0x492493

    and-int v0, v18, v0

    const v1, 0x492492

    if-eq v0, v1, :cond_34

    goto :goto_23

    :cond_34
    const/4 v0, 0x0

    goto :goto_24

    :cond_35
    :goto_23
    move/from16 v0, v23

    :goto_24
    and-int/lit8 v1, v7, 0x1

    invoke-virtual {v3, v1, v0}, Lz0/q;->s(IZ)Z

    move-result v0

    if-eqz v0, :cond_4c

    invoke-virtual {v3}, Lz0/q;->z0()V

    and-int/lit8 v0, p22, 0x1

    if-eqz v0, :cond_38

    invoke-virtual {v3}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_36

    goto :goto_25

    .line 2
    :cond_36
    invoke-virtual {v3}, Lz0/q;->I()V

    and-int v0, p24, v27

    if-eqz v0, :cond_37

    const v0, -0x1c00001

    and-int v18, v18, v0

    :cond_37
    move-wide/from16 v0, p2

    move-object/from16 v8, p8

    move-wide/from16 v24, p9

    move-object/from16 v6, p11

    move-object/from16 v10, p12

    move-wide/from16 v28, p13

    move/from16 v4, p17

    move/from16 v23, p18

    move-object/from16 v22, p19

    move-object/from16 v2, p20

    move-wide v12, v13

    move/from16 v14, p16

    goto/16 :goto_31

    :cond_38
    :goto_25
    if-eqz v8, :cond_39

    .line 3
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    move-object v11, v0

    :cond_39
    if-eqz v12, :cond_3a

    .line 4
    sget-wide v0, LV0/y;->i:J

    goto :goto_26

    :cond_3a
    move-wide/from16 v0, p2

    :goto_26
    if-eqz v10, :cond_3b

    .line 5
    sget-wide v12, LO1/p;->c:J

    goto :goto_27

    :cond_3b
    move-wide v12, v13

    :goto_27
    if-eqz v24, :cond_3c

    const/4 v9, 0x0

    :cond_3c
    if-eqz v29, :cond_3d

    const/4 v15, 0x0

    :cond_3d
    if-eqz v37, :cond_3e

    const/4 v8, 0x0

    goto :goto_28

    :cond_3e
    move-object/from16 v8, p8

    :goto_28
    if-eqz v38, :cond_3f

    .line 6
    sget-wide v24, LO1/p;->c:J

    goto :goto_29

    :cond_3f
    move-wide/from16 v24, p9

    :goto_29
    if-eqz v6, :cond_40

    const/4 v6, 0x0

    goto :goto_2a

    :cond_40
    move-object/from16 v6, p11

    :goto_2a
    if-eqz v39, :cond_41

    const/4 v10, 0x0

    goto :goto_2b

    :cond_41
    move-object/from16 v10, p12

    :goto_2b
    if-eqz v16, :cond_42

    .line 7
    sget-wide v28, LO1/p;->c:J

    goto :goto_2c

    :cond_42
    move-wide/from16 v28, p13

    :goto_2c
    if-eqz v19, :cond_43

    move/from16 v5, v23

    :cond_43
    if-eqz v17, :cond_44

    move/from16 v14, v23

    goto :goto_2d

    :cond_44
    move/from16 v14, p16

    :goto_2d
    if-eqz v4, :cond_45

    const v4, 0x7fffffff

    goto :goto_2e

    :cond_45
    move/from16 v4, p17

    :goto_2e
    if-eqz v20, :cond_46

    goto :goto_2f

    :cond_46
    move/from16 v23, p18

    :goto_2f
    if-eqz v21, :cond_47

    const/16 v22, 0x0

    goto :goto_30

    :cond_47
    move-object/from16 v22, p19

    :goto_30
    and-int v16, p24, v27

    if-eqz v16, :cond_48

    .line 8
    sget-object v2, Lw0/S5;->a:Lz0/T;

    .line 9
    invoke-virtual {v3, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz1/X;

    const v16, -0x1c00001

    and-int v18, v18, v16

    goto :goto_31

    :cond_48
    move-object/from16 v2, p20

    .line 10
    :goto_31
    invoke-virtual {v3}, Lz0/q;->Z()V

    move-wide/from16 p16, v0

    const v0, -0x21b08752

    invoke-virtual {v3, v0}, Lz0/q;->P(I)V

    const-wide/16 v0, 0x10

    cmp-long v0, p16, v0

    if-eqz v0, :cond_49

    move-wide/from16 v16, p16

    const/4 v0, 0x0

    goto :goto_34

    :cond_49
    const v0, -0x21b0844d

    .line 11
    invoke-virtual {v3, v0}, Lz0/q;->P(I)V

    .line 12
    invoke-virtual {v2}, Lz1/X;->b()J

    move-result-wide v0

    const-wide/16 v16, 0x10

    cmp-long v16, v0, v16

    if-eqz v16, :cond_4a

    :goto_32
    move-wide/from16 p1, v0

    const/4 v0, 0x0

    goto :goto_33

    .line 13
    :cond_4a
    sget-object v0, Lw0/w0;->a:Lz0/T;

    .line 14
    invoke-virtual {v3, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 15
    check-cast v0, LV0/y;

    .line 16
    iget-wide v0, v0, LV0/y;->a:J

    goto :goto_32

    .line 17
    :goto_33
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    move-wide/from16 v16, p1

    :goto_34
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    if-eqz v10, :cond_4b

    .line 18
    iget v0, v10, LK1/h;->a:I

    :cond_4b
    const v1, 0xfd6f50

    move/from16 p12, v0

    move/from16 p15, v1

    move-object/from16 p1, v2

    move-object/from16 p11, v6

    move-object/from16 p8, v8

    move-object/from16 p7, v9

    move-wide/from16 p4, v12

    move-object/from16 p6, v15

    move-wide/from16 p2, v16

    move-wide/from16 p9, v24

    move-wide/from16 p13, v28

    .line 19
    invoke-static/range {p1 .. p15}, Lz1/X;->e(Lz1/X;JJLD1/p;LD1/n;LD1/f;JLK1/i;IJI)Lz1/X;

    move-result-object v0

    and-int/lit8 v1, v7, 0x7e

    move-object/from16 p3, v0

    shr-int/lit8 v0, v18, 0x9

    and-int/lit16 v0, v0, 0x1c00

    or-int/2addr v0, v1

    shl-int/lit8 v1, v18, 0x6

    const v16, 0xe000

    and-int v16, v1, v16

    or-int v0, v0, v16

    const/high16 v16, 0x70000

    and-int v16, v1, v16

    or-int v0, v0, v16

    const/high16 v16, 0x380000

    and-int v16, v1, v16

    or-int v0, v0, v16

    const/high16 v16, 0x1c00000

    and-int v1, v1, v16

    or-int/2addr v0, v1

    shl-int/lit8 v1, v7, 0x12

    const/high16 v7, 0x70000000

    and-int/2addr v1, v7

    or-int/2addr v0, v1

    const/16 v1, 0x100

    const/4 v7, 0x0

    move-object/from16 p1, p0

    move/from16 p11, v0

    move/from16 p12, v1

    move-object/from16 p10, v3

    move/from16 p7, v4

    move/from16 p5, v5

    move-object/from16 p9, v7

    move-object/from16 p2, v11

    move/from16 p6, v14

    move-object/from16 p4, v22

    move/from16 p8, v23

    .line 20
    invoke-static/range {p1 .. p12}, Lb0/S;->b(Ljava/lang/String;LO0/i;Lz1/X;Loi/l;IZIILV0/C;Lz0/n;II)V

    move-object/from16 v0, p10

    move-object/from16 v21, v2

    move/from16 v18, v4

    move/from16 v16, v5

    move-object v7, v9

    move-object v2, v11

    move/from16 v17, v14

    move-object/from16 v20, v22

    move/from16 v19, v23

    move-wide/from16 v3, p16

    move-object v9, v8

    move-object v8, v15

    move-wide/from16 v14, v28

    move-wide/from16 v42, v12

    move-object v12, v6

    move-object v13, v10

    move-wide/from16 v5, v42

    move-wide/from16 v10, v24

    goto :goto_35

    :cond_4c
    move-object v0, v3

    .line 21
    invoke-virtual {v0}, Lz0/q;->I()V

    move-wide/from16 v3, p2

    move-object/from16 v12, p11

    move/from16 v17, p16

    move/from16 v18, p17

    move/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v21, p20

    move/from16 v16, v5

    move-object v7, v9

    move-object v2, v11

    move-wide v5, v13

    move-object v8, v15

    move-object/from16 v9, p8

    move-wide/from16 v10, p9

    move-object/from16 v13, p12

    move-wide/from16 v14, p13

    .line 22
    :goto_35
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_4d

    move-object v1, v0

    new-instance v0, Lw0/Q5;

    move/from16 v22, p22

    move/from16 v23, p23

    move/from16 v24, p24

    move-object/from16 v41, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v24}, Lw0/Q5;-><init>(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;III)V

    move-object/from16 v1, v41

    .line 23
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_4d
    return-void
.end method

.method public static final c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V
    .locals 48

    move-object/from16 v1, p0

    move/from16 v0, p19

    move/from16 v2, p20

    move/from16 v3, p21

    const v4, 0x116b5779

    move-object/from16 v5, p18

    .line 1
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v5, v0, 0x6

    if-nez v5, :cond_1

    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v0

    goto :goto_1

    :cond_1
    move v5, v0

    :goto_1
    and-int/lit8 v8, v3, 0x2

    if-eqz v8, :cond_3

    or-int/lit8 v5, v5, 0x30

    :cond_2
    move-object/from16 v9, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v9, v0, 0x30

    if-nez v9, :cond_2

    move-object/from16 v9, p1

    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    const/16 v10, 0x20

    goto :goto_2

    :cond_4
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v5, v10

    :goto_3
    and-int/lit8 v10, v3, 0x4

    if-eqz v10, :cond_6

    or-int/lit16 v5, v5, 0x180

    :cond_5
    move-wide/from16 v13, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v13, v0, 0x180

    if-nez v13, :cond_5

    move-wide/from16 v13, p2

    invoke-virtual {v4, v13, v14}, Lz0/q;->f(J)Z

    move-result v15

    if-eqz v15, :cond_7

    const/16 v15, 0x100

    goto :goto_4

    :cond_7
    const/16 v15, 0x80

    :goto_4
    or-int/2addr v5, v15

    :goto_5
    const v15, 0x36db6c00

    or-int/2addr v5, v15

    and-int/lit16 v15, v3, 0x400

    if-eqz v15, :cond_8

    or-int/lit8 v6, v2, 0x6

    move v11, v6

    move-object/from16 v6, p8

    goto :goto_7

    :cond_8
    and-int/lit8 v16, v2, 0x6

    move-object/from16 v6, p8

    if-nez v16, :cond_a

    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_9

    const/16 v16, 0x4

    goto :goto_6

    :cond_9
    const/16 v16, 0x2

    :goto_6
    or-int v16, v2, v16

    move/from16 v11, v16

    goto :goto_7

    :cond_a
    move v11, v2

    :goto_7
    or-int/lit8 v16, v11, 0x30

    and-int/lit16 v12, v3, 0x1000

    if-eqz v12, :cond_b

    or-int/lit16 v11, v11, 0x1b0

    move v7, v11

    move/from16 v11, p11

    goto :goto_a

    :cond_b
    and-int/lit16 v11, v2, 0x180

    if-nez v11, :cond_d

    move/from16 v11, p11

    invoke-virtual {v4, v11}, Lz0/q;->e(I)Z

    move-result v18

    if-eqz v18, :cond_c

    const/16 v17, 0x100

    goto :goto_8

    :cond_c
    const/16 v17, 0x80

    :goto_8
    or-int v16, v16, v17

    :goto_9
    move/from16 v7, v16

    goto :goto_a

    :cond_d
    move/from16 v11, p11

    goto :goto_9

    :goto_a
    or-int/lit16 v0, v7, 0xc00

    move/from16 v16, v0

    and-int/lit16 v0, v3, 0x4000

    if-eqz v0, :cond_f

    or-int/lit16 v7, v7, 0x6c00

    move/from16 v16, v7

    :cond_e
    move/from16 v7, p13

    goto :goto_c

    :cond_f
    and-int/lit16 v7, v2, 0x6000

    if-nez v7, :cond_e

    move/from16 v7, p13

    invoke-virtual {v4, v7}, Lz0/q;->e(I)Z

    move-result v17

    if-eqz v17, :cond_10

    const/16 v17, 0x4000

    goto :goto_b

    :cond_10
    const/16 v17, 0x2000

    :goto_b
    or-int v16, v16, v17

    :goto_c
    const v17, 0x8000

    and-int v17, v3, v17

    const/high16 v18, 0x10000

    const/high16 v19, 0x20000

    const/high16 v20, 0x30000

    if-eqz v17, :cond_12

    or-int v16, v16, v20

    :cond_11
    move/from16 v20, v0

    move/from16 v0, p14

    goto :goto_e

    :cond_12
    and-int v20, v2, v20

    if-nez v20, :cond_11

    move/from16 v20, v0

    move/from16 v0, p14

    invoke-virtual {v4, v0}, Lz0/q;->e(I)Z

    move-result v21

    if-eqz v21, :cond_13

    move/from16 v21, v19

    goto :goto_d

    :cond_13
    move/from16 v21, v18

    :goto_d
    or-int v16, v16, v21

    :goto_e
    and-int v18, v3, v18

    const/high16 v21, 0x180000

    if-eqz v18, :cond_14

    or-int v16, v16, v21

    move-object/from16 v0, p15

    goto :goto_10

    :cond_14
    and-int v21, v2, v21

    move-object/from16 v0, p15

    if-nez v21, :cond_16

    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_15

    const/high16 v21, 0x100000

    goto :goto_f

    :cond_15
    const/high16 v21, 0x80000

    :goto_f
    or-int v16, v16, v21

    :cond_16
    :goto_10
    and-int v19, v3, v19

    const/high16 v21, 0xc00000

    if-eqz v19, :cond_17

    or-int v16, v16, v21

    move-object/from16 v0, p16

    goto :goto_12

    :cond_17
    and-int v21, v2, v21

    move-object/from16 v0, p16

    if-nez v21, :cond_19

    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_18

    const/high16 v21, 0x800000

    goto :goto_11

    :cond_18
    const/high16 v21, 0x400000

    :goto_11
    or-int v16, v16, v21

    :cond_19
    :goto_12
    const/high16 v21, 0x6000000

    and-int v21, v2, v21

    move-object/from16 v0, p17

    if-nez v21, :cond_1b

    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_1a

    const/high16 v21, 0x4000000

    goto :goto_13

    :cond_1a
    const/high16 v21, 0x2000000

    :goto_13
    or-int v16, v16, v21

    :cond_1b
    const v21, 0x12492493

    and-int v0, v5, v21

    const v2, 0x12492492

    const/16 v21, 0x1

    if-ne v0, v2, :cond_1d

    const v0, 0x2492493

    and-int v0, v16, v0

    const v2, 0x2492492

    if-eq v0, v2, :cond_1c

    goto :goto_14

    :cond_1c
    const/4 v0, 0x0

    goto :goto_15

    :cond_1d
    :goto_14
    move/from16 v0, v21

    :goto_15
    and-int/lit8 v2, v5, 0x1

    invoke-virtual {v4, v2, v0}, Lz0/q;->s(IZ)Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-virtual {v4}, Lz0/q;->z0()V

    and-int/lit8 v0, p19, 0x1

    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    if-eqz v0, :cond_1f

    invoke-virtual {v4}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_1e

    goto :goto_16

    .line 2
    :cond_1e
    invoke-virtual {v4}, Lz0/q;->I()V

    move/from16 v15, p12

    move/from16 v19, p14

    move-object/from16 v20, p15

    move-object/from16 v22, p16

    move-object v3, v6

    move/from16 v18, v7

    move-object v0, v9

    move v12, v11

    move-wide/from16 v8, p4

    move-wide/from16 v6, p6

    move-wide/from16 v10, p9

    goto :goto_1b

    :cond_1f
    :goto_16
    if-eqz v8, :cond_20

    .line 3
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    goto :goto_17

    :cond_20
    move-object v0, v9

    :goto_17
    if-eqz v10, :cond_21

    .line 4
    sget-wide v8, LV0/y;->i:J

    move-wide v13, v8

    .line 5
    :cond_21
    sget-wide v8, LO1/p;->c:J

    if-eqz v15, :cond_22

    const/4 v6, 0x0

    :cond_22
    if-eqz v12, :cond_23

    move/from16 v11, v21

    :cond_23
    if-eqz v20, :cond_24

    const v7, 0x7fffffff

    :cond_24
    if-eqz v17, :cond_25

    move/from16 v10, v21

    goto :goto_18

    :cond_25
    move/from16 v10, p14

    :goto_18
    if-eqz v18, :cond_26

    .line 6
    sget-object v12, Lbi/y;->a:Lbi/y;

    goto :goto_19

    :cond_26
    move-object/from16 v12, p15

    :goto_19
    if-eqz v19, :cond_28

    .line 7
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v2, :cond_27

    .line 8
    new-instance v15, LSa/E;

    const/16 v3, 0x8

    invoke-direct {v15, v3}, LSa/E;-><init>(I)V

    .line 9
    invoke-virtual {v4, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 10
    :cond_27
    move-object v3, v15

    check-cast v3, Loi/l;

    goto :goto_1a

    :cond_28
    move-object/from16 v3, p16

    :goto_1a
    move-object/from16 v22, v3

    move-object v3, v6

    move/from16 v18, v7

    move-wide v6, v8

    move/from16 v19, v10

    move-object/from16 v20, v12

    move/from16 v15, v21

    move v12, v11

    move-wide v10, v6

    .line 11
    :goto_1b
    invoke-virtual {v4}, Lz0/q;->Z()V

    move-object/from16 p16, v0

    const v0, 0x63f3c35c

    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    const-wide/16 v23, 0x10

    cmp-long v0, v13, v23

    if-eqz v0, :cond_29

    move/from16 v23, v5

    move-wide/from16 p9, v6

    move-wide/from16 v25, v13

    const/4 v0, 0x0

    goto :goto_1e

    :cond_29
    const v0, 0x63f3c661

    .line 12
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 13
    invoke-virtual/range {p17 .. p17}, Lz1/X;->b()J

    move-result-wide v25

    cmp-long v0, v25, v23

    if-eqz v0, :cond_2a

    move/from16 v23, v5

    move-wide/from16 p9, v6

    :goto_1c
    const/4 v0, 0x0

    goto :goto_1d

    .line 14
    :cond_2a
    sget-object v0, Lw0/w0;->a:Lz0/T;

    .line 15
    invoke-virtual {v4, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 16
    check-cast v0, LV0/y;

    move/from16 v23, v5

    move-wide/from16 p9, v6

    .line 17
    iget-wide v5, v0, LV0/y;->a:J

    move-wide/from16 v25, v5

    goto :goto_1c

    .line 18
    :goto_1d
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    :goto_1e
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    .line 19
    sget-object v5, Lw0/q0;->a:Lz0/E1;

    .line 20
    invoke-virtual {v4, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 21
    check-cast v5, Lw0/o0;

    .line 22
    iget-wide v5, v5, Lw0/o0;->a:J

    .line 23
    invoke-virtual {v4, v5, v6}, Lz0/q;->f(J)Z

    move-result v7

    .line 24
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v0

    move-wide/from16 v28, v5

    const/16 v5, 0xe

    if-nez v7, :cond_2b

    if-ne v0, v2, :cond_2c

    .line 25
    :cond_2b
    new-instance v0, Lz1/S;

    .line 26
    new-instance v27, Lz1/L;

    sget-object v44, LK1/i;->c:LK1/i;

    const/16 v45, 0x0

    const v46, 0xeffe

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const-wide/16 v42, 0x0

    invoke-direct/range {v27 .. v46}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    move-object/from16 v6, v27

    .line 27
    invoke-direct {v0, v6, v5}, Lz1/S;-><init>(Lz1/L;I)V

    .line 28
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 29
    :cond_2c
    check-cast v0, Lz1/S;

    and-int/lit8 v6, v23, 0xe

    const/4 v7, 0x4

    if-ne v6, v7, :cond_2d

    goto :goto_1f

    :cond_2d
    const/16 v21, 0x0

    .line 30
    :goto_1f
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    or-int v6, v21, v6

    .line 31
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_2e

    if-ne v7, v2, :cond_2f

    .line 32
    :cond_2e
    new-instance v2, LI/E0;

    const/16 v6, 0xb

    invoke-direct {v2, v0, v6}, LI/E0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lz1/c;->c(Loi/l;)Lz1/c;

    move-result-object v7

    .line 33
    invoke-virtual {v4, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 34
    :cond_2f
    check-cast v7, Lz1/c;

    if-eqz v3, :cond_30

    .line 35
    iget v0, v3, LK1/h;->a:I

    goto :goto_20

    :cond_30
    const/4 v0, 0x0

    :goto_20
    const v2, 0xfd6f50

    const/4 v6, 0x0

    const/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, p17

    move/from16 p12, v0

    move/from16 p15, v2

    move-object/from16 p6, v6

    move-wide/from16 p4, v8

    move-wide/from16 p13, v10

    move-object/from16 p7, v17

    move-object/from16 p8, v21

    move-object/from16 p11, v24

    move-wide/from16 p2, v25

    .line 36
    invoke-static/range {p1 .. p15}, Lz1/X;->e(Lz1/X;JJLD1/p;LD1/n;LD1/f;JLK1/i;IJI)Lz1/X;

    move-result-object v0

    move-wide/from16 v10, p9

    move-wide/from16 v24, p13

    and-int/lit8 v2, v23, 0x70

    shr-int/lit8 v6, v16, 0xc

    and-int/lit16 v6, v6, 0x1c00

    or-int/2addr v2, v6

    shl-int/lit8 v6, v16, 0x6

    const v16, 0xe000

    and-int v16, v6, v16

    or-int v2, v2, v16

    const/high16 v16, 0x70000

    and-int v16, v6, v16

    or-int v2, v2, v16

    const/high16 v16, 0x380000

    and-int v16, v6, v16

    or-int v2, v2, v16

    const/high16 v16, 0x1c00000

    and-int v16, v6, v16

    or-int v2, v2, v16

    const/high16 v16, 0xe000000

    and-int v6, v6, v16

    or-int/2addr v2, v6

    shr-int/lit8 v6, v23, 0x9

    and-int/2addr v5, v6

    move-object/from16 p2, p16

    move-object/from16 p3, v0

    move/from16 p11, v2

    move-object/from16 p10, v4

    move/from16 p12, v5

    move-object/from16 p1, v7

    move/from16 p5, v12

    move/from16 p6, v15

    move/from16 p7, v18

    move/from16 p8, v19

    move-object/from16 p9, v20

    move-object/from16 p4, v22

    .line 37
    invoke-static/range {p1 .. p12}, Lb0/S;->a(Lz1/c;LO0/i;Lz1/X;Loi/l;IZIILjava/util/Map;Lz0/n;II)V

    move-object/from16 v2, p2

    move-object/from16 v4, p4

    move/from16 v5, p5

    move/from16 v21, p6

    move/from16 v7, p7

    move/from16 v6, p8

    move-object/from16 v12, p9

    move-object/from16 v0, p10

    move-object/from16 v17, v4

    move v15, v6

    move-object/from16 v16, v12

    move v12, v5

    move-wide v5, v8

    move-object v9, v3

    move-wide v3, v13

    move/from16 v13, v21

    move v14, v7

    move-wide v7, v10

    move-wide/from16 v10, v24

    goto :goto_21

    :cond_31
    move-object v0, v4

    .line 38
    invoke-virtual {v0}, Lz0/q;->I()V

    move/from16 v15, p14

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move-object v2, v9

    move v12, v11

    move-wide v3, v13

    move-wide/from16 v10, p9

    move/from16 v13, p12

    move-object v9, v6

    move v14, v7

    move-wide/from16 v5, p4

    move-wide/from16 v7, p6

    .line 39
    :goto_21
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_32

    move-object/from16 v18, v0

    new-instance v0, Lw0/P5;

    move/from16 v19, p19

    move/from16 v20, p20

    move/from16 v21, p21

    move-object/from16 v47, v18

    move-object/from16 v18, p17

    invoke-direct/range {v0 .. v21}, Lw0/P5;-><init>(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;III)V

    move-object/from16 v1, v47

    .line 40
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_32
    return-void
.end method
