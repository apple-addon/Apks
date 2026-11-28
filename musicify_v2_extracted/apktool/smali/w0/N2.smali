.class public final Lw0/N2;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/N2$b;
    }
.end annotation


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/N2;->a:F

    .line 5
    .line 6
    const/16 v0, 0x18

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lw0/N2;->b:F

    .line 10
    .line 11
    const/high16 v0, 0x3f000000    # 0.5f

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, v1}, LV0/q;->a(FF)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    sput-wide v0, Lw0/N2;->c:J

    .line 19
    .line 20
    return-void
.end method

.method public static final a(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;Lz0/n;III)V
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move/from16 v0, p18

    move/from16 v2, p20

    const/4 v4, 0x2

    const/16 v6, 0x20

    const v7, 0x7188eb30

    move-object/from16 v8, p17

    .line 1
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    move-result-object v7

    and-int/lit8 v8, v0, 0x6

    if-nez v8, :cond_1

    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x4

    goto :goto_0

    :cond_0
    move v8, v4

    :goto_0
    or-int/2addr v8, v0

    goto :goto_1

    :cond_1
    move v8, v0

    :goto_1
    and-int/lit8 v10, v2, 0x2

    if-eqz v10, :cond_3

    or-int/lit8 v8, v8, 0x30

    :cond_2
    move-object/from16 v11, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v11, v0, 0x30

    if-nez v11, :cond_2

    move-object/from16 v11, p1

    invoke-virtual {v7, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    move v12, v6

    goto :goto_2

    :cond_4
    const/16 v12, 0x10

    :goto_2
    or-int/2addr v8, v12

    :goto_3
    and-int/lit16 v12, v0, 0x180

    if-nez v12, :cond_6

    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_5

    const/16 v12, 0x100

    goto :goto_4

    :cond_5
    const/16 v12, 0x80

    :goto_4
    or-int/2addr v8, v12

    :cond_6
    or-int/lit16 v8, v8, 0x6c00

    const/high16 v12, 0x30000

    and-int/2addr v12, v0

    if-nez v12, :cond_9

    and-int/lit8 v12, v2, 0x20

    if-nez v12, :cond_7

    move-object/from16 v12, p5

    invoke-virtual {v7, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_8

    const/high16 v14, 0x20000

    goto :goto_5

    :cond_7
    move-object/from16 v12, p5

    :cond_8
    const/high16 v14, 0x10000

    :goto_5
    or-int/2addr v8, v14

    goto :goto_6

    :cond_9
    move-object/from16 v12, p5

    :goto_6
    const/high16 v14, 0x180000

    and-int/2addr v14, v0

    if-nez v14, :cond_c

    and-int/lit8 v14, v2, 0x40

    if-nez v14, :cond_a

    move-wide/from16 v14, p6

    invoke-virtual {v7, v14, v15}, Lz0/q;->f(J)Z

    move-result v16

    if-eqz v16, :cond_b

    const/high16 v16, 0x100000

    goto :goto_7

    :cond_a
    move-wide/from16 v14, p6

    :cond_b
    const/high16 v16, 0x80000

    :goto_7
    or-int v8, v8, v16

    goto :goto_8

    :cond_c
    move-wide/from16 v14, p6

    :goto_8
    const/high16 v16, 0xc00000

    and-int v16, v0, v16

    if-nez v16, :cond_d

    const/high16 v16, 0x400000

    or-int v8, v8, v16

    :cond_d
    const/high16 v16, 0x6000000

    or-int v8, v8, v16

    const/high16 v16, 0x30000000

    and-int v16, v0, v16

    if-nez v16, :cond_10

    and-int/lit16 v4, v2, 0x200

    move/from16 v17, v6

    if-nez v4, :cond_e

    const/4 v4, 0x1

    move-wide/from16 v5, p11

    invoke-virtual {v7, v5, v6}, Lz0/q;->f(J)Z

    move-result v18

    if-eqz v18, :cond_f

    const/high16 v18, 0x20000000

    goto :goto_9

    :cond_e
    const/4 v4, 0x1

    move-wide/from16 v5, p11

    :cond_f
    const/high16 v18, 0x10000000

    :goto_9
    or-int v8, v8, v18

    goto :goto_a

    :cond_10
    move/from16 v17, v6

    const/4 v4, 0x1

    move-wide/from16 v5, p11

    :goto_a
    move/from16 p17, v4

    and-int/lit16 v4, v2, 0x400

    if-eqz v4, :cond_11

    const/16 v16, 0xc06

    move-object/from16 v9, p13

    :goto_b
    move/from16 v13, v16

    goto :goto_d

    :cond_11
    and-int/lit8 v18, p19, 0x6

    move-object/from16 v9, p13

    if-nez v18, :cond_13

    invoke-virtual {v7, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_12

    const/16 v16, 0x4

    goto :goto_c

    :cond_12
    const/16 v16, 0x2

    :goto_c
    or-int v16, p19, v16

    goto :goto_b

    :cond_13
    move/from16 v13, p19

    :goto_d
    or-int/lit16 v13, v13, 0x190

    const v19, 0x12492493

    and-int v0, v8, v19

    move/from16 v19, v4

    const v4, 0x12492492

    const/4 v5, 0x0

    if-ne v0, v4, :cond_15

    and-int/lit16 v0, v13, 0x493

    const/16 v4, 0x492

    if-eq v0, v4, :cond_14

    goto :goto_e

    :cond_14
    move v0, v5

    goto :goto_f

    :cond_15
    :goto_e
    move/from16 v0, p17

    :goto_f
    and-int/lit8 v4, v8, 0x1

    invoke-virtual {v7, v4, v0}, Lz0/q;->s(IZ)Z

    move-result v0

    if-eqz v0, :cond_3f

    invoke-virtual {v7}, Lz0/q;->z0()V

    and-int/lit8 v0, p18, 0x1

    const v4, -0x71c00001

    const v6, -0x1c00001

    const v13, -0x380001

    const v20, -0x70001

    if-eqz v0, :cond_1a

    invoke-virtual {v7}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_16

    goto :goto_10

    .line 2
    :cond_16
    invoke-virtual {v7}, Lz0/q;->I()V

    and-int/lit8 v0, v2, 0x20

    if-eqz v0, :cond_17

    and-int v8, v8, v20

    :cond_17
    and-int/lit8 v0, v2, 0x40

    if-eqz v0, :cond_18

    and-int/2addr v8, v13

    :cond_18
    and-int v0, v8, v6

    and-int/lit16 v6, v2, 0x200

    if-eqz v6, :cond_19

    and-int v0, v8, v4

    :cond_19
    move/from16 v13, p4

    move-wide/from16 v20, p8

    move/from16 v19, p10

    move-wide/from16 v22, p11

    move-object/from16 v4, p15

    move v10, v0

    move-object v6, v9

    move-wide v8, v14

    move-object/from16 v0, p14

    move-object v14, v12

    move/from16 v12, p3

    goto :goto_13

    :cond_1a
    :goto_10
    if-eqz v10, :cond_1b

    .line 3
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    move-object v11, v0

    .line 4
    :cond_1b
    sget v0, Lw0/A;->c:F

    and-int/lit8 v10, v2, 0x20

    if-eqz v10, :cond_1c

    .line 5
    sget-object v10, Lw0/A;->a:Lw0/A;

    .line 6
    sget-object v10, Ly0/L;->b:Ly0/J;

    .line 7
    invoke-static {v10, v7}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    move-result-object v10

    and-int v8, v8, v20

    move-object v12, v10

    :cond_1c
    and-int/lit8 v10, v2, 0x40

    if-eqz v10, :cond_1d

    .line 8
    sget-object v10, Lw0/A;->a:Lw0/A;

    .line 9
    sget-object v10, Ly0/L;->a:Ly0/m;

    .line 10
    invoke-static {v10, v7}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    move-result-wide v14

    and-int/2addr v8, v13

    .line 11
    :cond_1d
    invoke-static {v14, v15, v7}, Lw0/q0;->b(JLz0/n;)J

    move-result-wide v20

    and-int/2addr v6, v8

    int-to-float v10, v5

    and-int/lit16 v13, v2, 0x200

    if-eqz v13, :cond_1e

    .line 12
    sget-object v6, Lw0/A;->a:Lw0/A;

    invoke-static {v7}, Lw0/A;->b(Lz0/n;)J

    move-result-wide v22

    and-int/2addr v4, v8

    goto :goto_11

    :cond_1e
    move-wide/from16 v22, p11

    move v4, v6

    :goto_11
    if-eqz v19, :cond_1f

    sget-object v6, Lw0/r0;->a:LH0/h;

    goto :goto_12

    :cond_1f
    move-object v6, v9

    .line 13
    :goto_12
    sget-object v8, Lw0/x2;->a:Lw0/x2;

    .line 14
    new-instance v9, Lw0/O2;

    invoke-direct {v9, v5}, Lw0/O2;-><init>(I)V

    move/from16 v13, p17

    move/from16 v19, v10

    move v10, v4

    move-object v4, v9

    move-object/from16 v29, v12

    move v12, v0

    move-object v0, v8

    move-wide v8, v14

    move-object/from16 v14, v29

    .line 15
    :goto_13
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 16
    sget-object v15, Ly0/A;->DefaultSpatial:Ly0/A;

    invoke-static {v15, v7}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    move-result-object v5

    .line 17
    invoke-static {v15, v7}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    move-result-object v15

    move-object/from16 p1, v0

    .line 18
    sget-object v0, Ly0/A;->FastEffects:Ly0/A;

    invoke-static {v0, v7}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    move-result-object v0

    and-int/lit16 v2, v10, 0x380

    xor-int/lit16 v2, v2, 0x180

    move-object/from16 p9, v4

    const/16 v4, 0x100

    if-le v2, v4, :cond_20

    .line 19
    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_21

    :cond_20
    and-int/lit16 v3, v10, 0x180

    if-ne v3, v4, :cond_22

    :cond_21
    move/from16 v3, p17

    goto :goto_14

    :cond_22
    const/4 v3, 0x0

    :goto_14
    invoke-virtual {v7, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v7, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v7, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    .line 20
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 p6, v0

    .line 21
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v3, :cond_24

    if-ne v4, v0, :cond_23

    goto :goto_15

    :cond_23
    move-object/from16 v3, p2

    goto :goto_16

    .line 22
    :cond_24
    :goto_15
    new-instance v3, Lcom/apple/android/music/mli/i;

    const/4 v4, 0x1

    move-object/from16 p4, p2

    move-object/from16 p3, v3

    move/from16 p8, v4

    move-object/from16 p7, v5

    move-object/from16 p5, v15

    invoke-direct/range {p3 .. p8}, Lcom/apple/android/music/mli/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v4, p3

    move-object/from16 v3, p4

    .line 23
    invoke-virtual {v7, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 24
    :goto_16
    check-cast v4, Loi/a;

    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 25
    invoke-virtual {v7, v4}, Lz0/q;->D(Loi/a;)V

    .line 26
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_25

    .line 27
    invoke-virtual {v7}, Lz0/q;->p()Lei/e;

    move-result-object v4

    .line 28
    invoke-static {v4, v7}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    move-result-object v4

    .line 29
    :cond_25
    check-cast v4, LNj/G;

    const/16 v5, 0x100

    if-le v2, v5, :cond_26

    .line 30
    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_27

    :cond_26
    and-int/lit16 v15, v10, 0x180

    if-ne v15, v5, :cond_28

    :cond_27
    move/from16 v5, p17

    goto :goto_17

    :cond_28
    const/4 v5, 0x0

    :goto_17
    invoke-virtual {v7, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v5, v15

    and-int/lit8 v15, v10, 0xe

    move/from16 p3, v5

    const/4 v5, 0x4

    if-ne v15, v5, :cond_29

    move/from16 v5, p17

    goto :goto_18

    :cond_29
    const/4 v5, 0x0

    :goto_18
    or-int v5, p3, v5

    move/from16 p3, v5

    .line 31
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez p3, :cond_2a

    if-ne v5, v0, :cond_2b

    .line 32
    :cond_2a
    new-instance v5, Lw0/u2;

    invoke-direct {v5, v4, v3, v1}, Lw0/u2;-><init>(LNj/G;Lw0/n4;Loi/a;)V

    .line 33
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 34
    :cond_2b
    check-cast v5, Loi/a;

    .line 35
    invoke-virtual {v7, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v24

    move-object/from16 p3, v5

    const/16 v5, 0x100

    if-le v2, v5, :cond_2c

    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_2d

    :cond_2c
    move-object/from16 p4, v6

    goto :goto_19

    :cond_2d
    move-object/from16 p4, v6

    goto :goto_1a

    :goto_19
    and-int/lit16 v6, v10, 0x180

    if-ne v6, v5, :cond_2e

    :goto_1a
    move/from16 v5, p17

    goto :goto_1b

    :cond_2e
    const/4 v5, 0x0

    :goto_1b
    or-int v5, v24, v5

    const/4 v6, 0x4

    if-ne v15, v6, :cond_2f

    move/from16 v6, p17

    goto :goto_1c

    :cond_2f
    const/4 v6, 0x0

    :goto_1c
    or-int/2addr v5, v6

    .line 36
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_31

    if-ne v6, v0, :cond_30

    goto :goto_1d

    :cond_30
    move/from16 v5, p17

    goto :goto_1e

    .line 37
    :cond_31
    :goto_1d
    new-instance v6, Lb0/w1;

    move/from16 v5, p17

    invoke-direct {v6, v4, v3, v1, v5}, Lb0/w1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 38
    invoke-virtual {v7, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 39
    :goto_1e
    check-cast v6, Loi/l;

    .line 40
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v0, :cond_32

    const/4 v5, 0x0

    .line 41
    invoke-static {v5}, LI/e;->a(F)LI/c;

    move-result-object v5

    .line 42
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 43
    :cond_32
    check-cast v5, LI/c;

    move-object/from16 p5, v6

    const/16 v6, 0x100

    if-le v2, v6, :cond_33

    .line 44
    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_34

    :cond_33
    move/from16 v16, v2

    goto :goto_1f

    :cond_34
    move/from16 v16, v2

    goto :goto_20

    :goto_1f
    and-int/lit16 v2, v10, 0x180

    if-ne v2, v6, :cond_35

    :goto_20
    const/4 v2, 0x1

    goto :goto_21

    :cond_35
    const/4 v2, 0x0

    :goto_21
    invoke-virtual {v7, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v24

    or-int v2, v2, v24

    invoke-virtual {v7, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v24

    or-int v2, v2, v24

    const/4 v6, 0x4

    if-ne v15, v6, :cond_36

    const/4 v6, 0x1

    goto :goto_22

    :cond_36
    const/4 v6, 0x0

    :goto_22
    or-int/2addr v2, v6

    .line 45
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_37

    if-ne v6, v0, :cond_38

    .line 46
    :cond_37
    new-instance v6, Lw0/v2;

    invoke-direct {v6, v3, v4, v5, v1}, Lw0/v2;-><init>(Lw0/n4;LNj/G;LI/c;Loi/a;)V

    .line 47
    invoke-virtual {v7, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 48
    :cond_38
    move-object/from16 v25, v6

    check-cast v25, Loi/a;

    .line 49
    new-instance v2, Lw0/B2;

    move-object v6, v3

    move/from16 v26, v10

    move/from16 v27, v16

    move-wide/from16 v17, v20

    const/4 v1, 0x1

    move-object/from16 v21, p1

    move-object/from16 v20, p4

    move-object/from16 v10, p5

    move-object/from16 p1, v0

    move-object v0, v7

    move-wide v15, v8

    move-object/from16 v7, p9

    move-object v9, v4

    move-object v8, v5

    move-wide/from16 v3, v22

    move-object/from16 v5, p3

    move-object/from16 v22, p16

    invoke-direct/range {v2 .. v22}, Lw0/B2;-><init>(JLoi/a;Lw0/n4;Lw0/O2;LI/c;LNj/G;Loi/l;LO0/i;FZLV0/f0;JJFLoi/p;Lw0/x2;LH0/h;)V

    move-wide/from16 v22, v3

    move-object v3, v6

    const v4, 0x3c33c970

    invoke-static {v4, v1, v2, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v2

    const/16 v4, 0x7180

    move-object/from16 p9, v0

    move-object/from16 p8, v2

    move/from16 p10, v4

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move-wide/from16 p4, v17

    move-object/from16 p3, v25

    .line 50
    invoke-static/range {p3 .. p10}, Lw0/S2;->a(Loi/a;JLw0/O2;LI/c;LH0/h;Lz0/n;I)V

    .line 51
    iget-object v2, v3, Lw0/n4;->d:Lx0/v;

    .line 52
    invoke-virtual {v2}, Lx0/v;->e()Lx0/V;

    move-result-object v2

    sget-object v4, Lw0/o4;->Expanded:Lw0/o4;

    invoke-interface {v2, v4}, Lx0/V;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3e

    const v2, 0x2c9c96f2

    .line 53
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    move/from16 v2, v27

    const/16 v5, 0x100

    if-le v2, v5, :cond_39

    .line 54
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3a

    :cond_39
    move/from16 v4, v26

    and-int/lit16 v2, v4, 0x180

    if-ne v2, v5, :cond_3b

    :cond_3a
    move v5, v1

    goto :goto_23

    :cond_3b
    const/4 v5, 0x0

    .line 55
    :goto_23
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v1

    if-nez v5, :cond_3c

    move-object/from16 v2, p1

    if-ne v1, v2, :cond_3d

    .line 56
    :cond_3c
    new-instance v1, Lw0/C2;

    const/4 v2, 0x0

    invoke-direct {v1, v3, v2}, Lw0/C2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 57
    invoke-virtual {v0, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 58
    :cond_3d
    check-cast v1, Loi/p;

    invoke-static {v3, v1, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/4 v1, 0x0

    .line 59
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    goto :goto_24

    :cond_3e
    const/4 v1, 0x0

    const v2, 0x2c9d8732

    .line 60
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 61
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    :goto_24
    move-wide v4, v15

    move-object/from16 v16, v7

    move-wide v7, v4

    move-object v2, v11

    move v4, v12

    move v5, v13

    move-object v6, v14

    move-wide/from16 v9, v17

    move/from16 v11, v19

    move-object/from16 v14, v20

    move-object/from16 v15, v21

    move-wide/from16 v12, v22

    goto :goto_25

    :cond_3f
    move-object v0, v7

    .line 62
    invoke-virtual {v0}, Lz0/q;->I()V

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v16, p15

    move-object v2, v11

    move-object v6, v12

    move-wide v7, v14

    move/from16 v11, p10

    move-wide/from16 v12, p11

    move-object/from16 v15, p14

    move-object v14, v9

    move-wide/from16 v9, p8

    .line 63
    :goto_25
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_40

    move-object v1, v0

    new-instance v0, Lw0/w2;

    move-object/from16 v17, p16

    move/from16 v18, p18

    move/from16 v19, p19

    move/from16 v20, p20

    move-object/from16 v28, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v20}, Lw0/w2;-><init>(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;III)V

    move-object/from16 v1, v28

    .line 64
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_40
    return-void
.end method

.method public static final b(LI/c;LNj/G;Loi/a;Loi/l;LO0/i;Lw0/n4;FZLV0/f0;JJFLoi/p;Loi/p;LH0/h;Lz0/n;I)V
    .locals 36

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v9, p3

    .line 4
    .line 5
    move-object/from16 v10, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move/from16 v11, p6

    .line 10
    .line 11
    move/from16 v8, p7

    .line 12
    .line 13
    sget-object v0, LS/q;->a:LS/q;

    .line 14
    .line 15
    const v2, -0x23aaf70

    .line 16
    .line 17
    .line 18
    move-object/from16 v4, p17

    .line 19
    .line 20
    invoke-interface {v4, v2}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v13

    .line 24
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    const/16 v2, 0x20

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 v2, 0x10

    .line 34
    .line 35
    :goto_0
    or-int v2, p18, v2

    .line 36
    .line 37
    move-object/from16 v7, p1

    .line 38
    .line 39
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    const/16 v6, 0x100

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/16 v6, 0x80

    .line 49
    .line 50
    :goto_1
    or-int/2addr v2, v6

    .line 51
    move-object/from16 v6, p2

    .line 52
    .line 53
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v16

    .line 57
    const/16 v17, 0x800

    .line 58
    .line 59
    const/16 v18, 0x400

    .line 60
    .line 61
    if-eqz v16, :cond_2

    .line 62
    .line 63
    move/from16 v16, v17

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move/from16 v16, v18

    .line 67
    .line 68
    :goto_2
    or-int v2, v2, v16

    .line 69
    .line 70
    invoke-virtual {v13, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v16

    .line 74
    const/16 v19, 0x2000

    .line 75
    .line 76
    if-eqz v16, :cond_3

    .line 77
    .line 78
    const/16 v16, 0x4000

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    move/from16 v16, v19

    .line 82
    .line 83
    :goto_3
    or-int v2, v2, v16

    .line 84
    .line 85
    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v16

    .line 89
    const/high16 v20, 0x10000

    .line 90
    .line 91
    const/high16 v21, 0x20000

    .line 92
    .line 93
    if-eqz v16, :cond_4

    .line 94
    .line 95
    move/from16 v16, v21

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_4
    move/from16 v16, v20

    .line 99
    .line 100
    :goto_4
    or-int v2, v2, v16

    .line 101
    .line 102
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v16

    .line 106
    if-eqz v16, :cond_5

    .line 107
    .line 108
    const/high16 v16, 0x100000

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_5
    const/high16 v16, 0x80000

    .line 112
    .line 113
    :goto_5
    or-int v2, v2, v16

    .line 114
    .line 115
    invoke-virtual {v13, v11}, Lz0/q;->d(F)Z

    .line 116
    .line 117
    .line 118
    move-result v16

    .line 119
    if-eqz v16, :cond_6

    .line 120
    .line 121
    const/high16 v16, 0x800000

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_6
    const/high16 v16, 0x400000

    .line 125
    .line 126
    :goto_6
    or-int v2, v2, v16

    .line 127
    .line 128
    invoke-virtual {v13, v8}, Lz0/q;->c(Z)Z

    .line 129
    .line 130
    .line 131
    move-result v16

    .line 132
    if-eqz v16, :cond_7

    .line 133
    .line 134
    const/high16 v16, 0x4000000

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_7
    const/high16 v16, 0x2000000

    .line 138
    .line 139
    :goto_7
    or-int v2, v2, v16

    .line 140
    .line 141
    move-object/from16 v15, p8

    .line 142
    .line 143
    invoke-virtual {v13, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v23

    .line 147
    if-eqz v23, :cond_8

    .line 148
    .line 149
    const/high16 v23, 0x20000000

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_8
    const/high16 v23, 0x10000000

    .line 153
    .line 154
    :goto_8
    or-int v23, v2, v23

    .line 155
    .line 156
    move-wide/from16 v5, p9

    .line 157
    .line 158
    invoke-virtual {v13, v5, v6}, Lz0/q;->f(J)Z

    .line 159
    .line 160
    .line 161
    move-result v24

    .line 162
    if-eqz v24, :cond_9

    .line 163
    .line 164
    const/16 v24, 0x4

    .line 165
    .line 166
    :goto_9
    move-wide/from16 v4, p11

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_9
    const/16 v24, 0x2

    .line 170
    .line 171
    goto :goto_9

    .line 172
    :goto_a
    invoke-virtual {v13, v4, v5}, Lz0/q;->f(J)Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    if-eqz v6, :cond_a

    .line 177
    .line 178
    const/16 v6, 0x20

    .line 179
    .line 180
    goto :goto_b

    .line 181
    :cond_a
    const/16 v6, 0x10

    .line 182
    .line 183
    :goto_b
    or-int v6, v24, v6

    .line 184
    .line 185
    move/from16 v14, p13

    .line 186
    .line 187
    invoke-virtual {v13, v14}, Lz0/q;->d(F)Z

    .line 188
    .line 189
    .line 190
    move-result v24

    .line 191
    if-eqz v24, :cond_b

    .line 192
    .line 193
    const/16 v16, 0x100

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_b
    const/16 v16, 0x80

    .line 197
    .line 198
    :goto_c
    or-int v6, v6, v16

    .line 199
    .line 200
    move-object/from16 v2, p14

    .line 201
    .line 202
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v22

    .line 206
    if-eqz v22, :cond_c

    .line 207
    .line 208
    goto :goto_d

    .line 209
    :cond_c
    move/from16 v17, v18

    .line 210
    .line 211
    :goto_d
    or-int v6, v6, v17

    .line 212
    .line 213
    move-object/from16 v12, p15

    .line 214
    .line 215
    const/16 v17, 0x1

    .line 216
    .line 217
    invoke-virtual {v13, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v18

    .line 221
    if-eqz v18, :cond_d

    .line 222
    .line 223
    const/16 v19, 0x4000

    .line 224
    .line 225
    :cond_d
    or-int v6, v6, v19

    .line 226
    .line 227
    move-object/from16 v2, p16

    .line 228
    .line 229
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v18

    .line 233
    if-eqz v18, :cond_e

    .line 234
    .line 235
    move/from16 v20, v21

    .line 236
    .line 237
    :cond_e
    or-int v18, v6, v20

    .line 238
    .line 239
    const v6, 0x12492493

    .line 240
    .line 241
    .line 242
    and-int v6, v23, v6

    .line 243
    .line 244
    const v2, 0x12492492

    .line 245
    .line 246
    .line 247
    if-ne v6, v2, :cond_10

    .line 248
    .line 249
    const v2, 0x12493

    .line 250
    .line 251
    .line 252
    and-int v2, v18, v2

    .line 253
    .line 254
    const v5, 0x12492

    .line 255
    .line 256
    .line 257
    if-eq v2, v5, :cond_f

    .line 258
    .line 259
    goto :goto_e

    .line 260
    :cond_f
    const/4 v2, 0x0

    .line 261
    goto :goto_f

    .line 262
    :cond_10
    :goto_e
    move/from16 v2, v17

    .line 263
    .line 264
    :goto_f
    and-int/lit8 v5, v23, 0x1

    .line 265
    .line 266
    invoke-virtual {v13, v5, v2}, Lz0/q;->s(IZ)Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    if-eqz v2, :cond_2d

    .line 271
    .line 272
    invoke-virtual {v13}, Lz0/q;->z0()V

    .line 273
    .line 274
    .line 275
    and-int/lit8 v2, p18, 0x1

    .line 276
    .line 277
    if-eqz v2, :cond_12

    .line 278
    .line 279
    invoke-virtual {v13}, Lz0/q;->g0()Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-eqz v2, :cond_11

    .line 284
    .line 285
    goto :goto_10

    .line 286
    :cond_11
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 287
    .line 288
    .line 289
    :cond_12
    :goto_10
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 290
    .line 291
    .line 292
    const v2, 0x7f14066c

    .line 293
    .line 294
    .line 295
    invoke-static {v13, v2}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    sget-object v5, LO0/c$a;->b:LO0/e;

    .line 300
    .line 301
    invoke-virtual {v0, v10, v5}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    const/4 v5, 0x0

    .line 306
    move/from16 v6, v17

    .line 307
    .line 308
    invoke-static {v0, v5, v11, v6}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    const/high16 v5, 0x3f800000    # 1.0f

    .line 313
    .line 314
    invoke-static {v0, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 319
    .line 320
    const/high16 v19, 0x380000

    .line 321
    .line 322
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 323
    .line 324
    const/high16 v21, 0x180000

    .line 325
    .line 326
    if-eqz v8, :cond_18

    .line 327
    .line 328
    const v4, -0x5e4bf1b7

    .line 329
    .line 330
    .line 331
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 332
    .line 333
    .line 334
    and-int v4, v23, v19

    .line 335
    .line 336
    xor-int v4, v4, v21

    .line 337
    .line 338
    const/high16 v7, 0x100000

    .line 339
    .line 340
    if-le v4, v7, :cond_13

    .line 341
    .line 342
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    if-nez v4, :cond_14

    .line 347
    .line 348
    :cond_13
    and-int v4, v23, v21

    .line 349
    .line 350
    if-ne v4, v7, :cond_15

    .line 351
    .line 352
    :cond_14
    const/4 v4, 0x1

    .line 353
    goto :goto_11

    .line 354
    :cond_15
    const/4 v4, 0x0

    .line 355
    :goto_11
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    if-nez v4, :cond_16

    .line 360
    .line 361
    if-ne v7, v5, :cond_17

    .line 362
    .line 363
    :cond_16
    sget-object v4, LO/D0;->Vertical:LO/D0;

    .line 364
    .line 365
    sget v7, Lw0/k4;->a:F

    .line 366
    .line 367
    new-instance v7, Lw0/h4;

    .line 368
    .line 369
    invoke-direct {v7, v3, v9, v4}, Lw0/h4;-><init>(Lw0/n4;Loi/l;LO/D0;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :cond_17
    check-cast v7, Lh1/a;

    .line 376
    .line 377
    const/4 v4, 0x0

    .line 378
    invoke-static {v6, v7, v4}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    const/4 v4, 0x0

    .line 383
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 384
    .line 385
    .line 386
    goto :goto_12

    .line 387
    :cond_18
    const/4 v4, 0x0

    .line 388
    const v7, -0x5e4bb908

    .line 389
    .line 390
    .line 391
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 395
    .line 396
    .line 397
    :goto_12
    invoke-interface {v0, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    iget-object v4, v3, Lw0/n4;->d:Lx0/v;

    .line 402
    .line 403
    sget-object v6, LO/D0;->Vertical:LO/D0;

    .line 404
    .line 405
    and-int v7, v23, v19

    .line 406
    .line 407
    xor-int v7, v7, v21

    .line 408
    .line 409
    const/high16 v8, 0x100000

    .line 410
    .line 411
    if-le v7, v8, :cond_19

    .line 412
    .line 413
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v19

    .line 417
    if-nez v19, :cond_1a

    .line 418
    .line 419
    :cond_19
    and-int v10, v23, v21

    .line 420
    .line 421
    if-ne v10, v8, :cond_1b

    .line 422
    .line 423
    :cond_1a
    const/4 v8, 0x1

    .line 424
    goto :goto_13

    .line 425
    :cond_1b
    const/4 v8, 0x0

    .line 426
    :goto_13
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v10

    .line 430
    if-nez v8, :cond_1c

    .line 431
    .line 432
    if-ne v10, v5, :cond_1d

    .line 433
    .line 434
    :cond_1c
    new-instance v10, Lcom/apple/android/music/commerce/fragments/J;

    .line 435
    .line 436
    const/4 v8, 0x1

    .line 437
    invoke-direct {v10, v3, v8}, Lcom/apple/android/music/commerce/fragments/J;-><init>(Ljava/lang/Object;I)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v13, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 441
    .line 442
    .line 443
    :cond_1d
    check-cast v10, Loi/p;

    .line 444
    .line 445
    invoke-static {v0, v4, v6, v10}, Lx0/n;->b(LO0/i;Lx0/v;LO/D0;Loi/p;)LO0/i;

    .line 446
    .line 447
    .line 448
    move-result-object v26

    .line 449
    iget-object v0, v3, Lw0/n4;->d:Lx0/v;

    .line 450
    .line 451
    iget-object v0, v0, Lx0/v;->f:Lx0/u;

    .line 452
    .line 453
    if-eqz p7, :cond_1e

    .line 454
    .line 455
    invoke-virtual {v3}, Lw0/n4;->d()Z

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    if-eqz v4, :cond_1e

    .line 460
    .line 461
    const/16 v29, 0x1

    .line 462
    .line 463
    goto :goto_14

    .line 464
    :cond_1e
    const/16 v29, 0x0

    .line 465
    .line 466
    :goto_14
    iget-object v4, v3, Lw0/n4;->d:Lx0/v;

    .line 467
    .line 468
    iget-object v4, v4, Lx0/v;->l:Lz0/C0;

    .line 469
    .line 470
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v4

    .line 474
    if-eqz v4, :cond_1f

    .line 475
    .line 476
    const/16 v31, 0x1

    .line 477
    .line 478
    goto :goto_15

    .line 479
    :cond_1f
    const/16 v31, 0x0

    .line 480
    .line 481
    :goto_15
    const v10, 0xe000

    .line 482
    .line 483
    .line 484
    and-int v4, v23, v10

    .line 485
    .line 486
    const/16 v8, 0x4000

    .line 487
    .line 488
    if-ne v4, v8, :cond_20

    .line 489
    .line 490
    const/4 v4, 0x1

    .line 491
    goto :goto_16

    .line 492
    :cond_20
    const/4 v4, 0x0

    .line 493
    :goto_16
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v8

    .line 497
    if-nez v4, :cond_21

    .line 498
    .line 499
    if-ne v8, v5, :cond_22

    .line 500
    .line 501
    :cond_21
    new-instance v8, Lw0/F2;

    .line 502
    .line 503
    const/4 v4, 0x0

    .line 504
    invoke-direct {v8, v9, v4}, Lw0/F2;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v13, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    :cond_22
    move-object/from16 v32, v8

    .line 511
    .line 512
    check-cast v32, Loi/q;

    .line 513
    .line 514
    const/16 v30, 0x0

    .line 515
    .line 516
    const/16 v33, 0x0

    .line 517
    .line 518
    const/16 v34, 0xa8

    .line 519
    .line 520
    move-object/from16 v27, v0

    .line 521
    .line 522
    move-object/from16 v28, v6

    .line 523
    .line 524
    invoke-static/range {v26 .. v34}, LO/a0;->a(LO0/i;LO/e0;LO/D0;ZLQ/k;ZLoi/q;ZI)LO0/i;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    move-result v4

    .line 532
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    if-nez v4, :cond_23

    .line 537
    .line 538
    if-ne v6, v5, :cond_24

    .line 539
    .line 540
    :cond_23
    new-instance v6, LW/n;

    .line 541
    .line 542
    const/16 v4, 0xd

    .line 543
    .line 544
    invoke-direct {v6, v2, v4}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v13, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 548
    .line 549
    .line 550
    :cond_24
    check-cast v6, Loi/l;

    .line 551
    .line 552
    const/4 v4, 0x0

    .line 553
    invoke-static {v0, v4, v6}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    iget-object v2, v3, Lw0/n4;->d:Lx0/v;

    .line 558
    .line 559
    iget-object v2, v2, Lx0/v;->j:Lz0/z0;

    .line 560
    .line 561
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 562
    .line 563
    .line 564
    move-result v2

    .line 565
    float-to-int v2, v2

    .line 566
    if-gez v2, :cond_25

    .line 567
    .line 568
    move v2, v4

    .line 569
    :cond_25
    new-instance v6, LS/L;

    .line 570
    .line 571
    invoke-direct {v6, v2}, LS/L;-><init>(I)V

    .line 572
    .line 573
    .line 574
    invoke-static {v0, v6}, LS/y1;->a(LO0/i;LS/L;)LO0/i;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    const/high16 v8, 0x100000

    .line 579
    .line 580
    if-le v7, v8, :cond_26

    .line 581
    .line 582
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v2

    .line 586
    if-nez v2, :cond_27

    .line 587
    .line 588
    :cond_26
    and-int v2, v23, v21

    .line 589
    .line 590
    if-ne v2, v8, :cond_28

    .line 591
    .line 592
    :cond_27
    const/4 v6, 0x1

    .line 593
    goto :goto_17

    .line 594
    :cond_28
    move v6, v4

    .line 595
    :goto_17
    and-int/lit8 v2, v23, 0x70

    .line 596
    .line 597
    const/16 v7, 0x20

    .line 598
    .line 599
    if-eq v2, v7, :cond_29

    .line 600
    .line 601
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    move-result v2

    .line 605
    if-eqz v2, :cond_2a

    .line 606
    .line 607
    :cond_29
    const/4 v4, 0x1

    .line 608
    :cond_2a
    or-int v2, v6, v4

    .line 609
    .line 610
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v4

    .line 614
    if-nez v2, :cond_2b

    .line 615
    .line 616
    if-ne v4, v5, :cond_2c

    .line 617
    .line 618
    :cond_2b
    new-instance v4, LW/t;

    .line 619
    .line 620
    const/4 v2, 0x5

    .line 621
    invoke-direct {v4, v3, v2, v1}, LW/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 625
    .line 626
    .line 627
    :cond_2c
    check-cast v4, Loi/l;

    .line 628
    .line 629
    invoke-static {v0, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    new-instance v2, LSb/p5;

    .line 634
    .line 635
    const/4 v4, 0x7

    .line 636
    invoke-direct {v2, v3, v4}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 637
    .line 638
    .line 639
    invoke-static {v0, v2}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 640
    .line 641
    .line 642
    move-result-object v16

    .line 643
    new-instance v0, Lw0/M2;

    .line 644
    .line 645
    move-object/from16 v7, p1

    .line 646
    .line 647
    move-object/from16 v6, p2

    .line 648
    .line 649
    move/from16 v8, p7

    .line 650
    .line 651
    move-object/from16 v4, p14

    .line 652
    .line 653
    move-object/from16 v5, p16

    .line 654
    .line 655
    move-object v2, v1

    .line 656
    move-object v1, v12

    .line 657
    invoke-direct/range {v0 .. v8}, Lw0/M2;-><init>(Loi/p;LI/c;Lw0/n4;Loi/p;LH0/h;Loi/a;LNj/G;Z)V

    .line 658
    .line 659
    .line 660
    const v1, 0x2b6fbd6b

    .line 661
    .line 662
    .line 663
    const/4 v6, 0x1

    .line 664
    invoke-static {v1, v6, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 665
    .line 666
    .line 667
    move-result-object v22

    .line 668
    shr-int/lit8 v0, v23, 0x18

    .line 669
    .line 670
    and-int/lit8 v0, v0, 0x70

    .line 671
    .line 672
    const/high16 v1, 0xc00000

    .line 673
    .line 674
    or-int/2addr v0, v1

    .line 675
    shl-int/lit8 v1, v18, 0x6

    .line 676
    .line 677
    and-int/lit16 v2, v1, 0x380

    .line 678
    .line 679
    or-int/2addr v0, v2

    .line 680
    and-int/lit16 v2, v1, 0x1c00

    .line 681
    .line 682
    or-int/2addr v0, v2

    .line 683
    and-int/2addr v1, v10

    .line 684
    or-int v24, v0, v1

    .line 685
    .line 686
    const/16 v20, 0x0

    .line 687
    .line 688
    const/16 v21, 0x0

    .line 689
    .line 690
    const/16 v25, 0x60

    .line 691
    .line 692
    move-wide/from16 v17, p11

    .line 693
    .line 694
    move-object/from16 v23, v13

    .line 695
    .line 696
    move/from16 v19, v14

    .line 697
    .line 698
    move-object v14, v15

    .line 699
    move-object/from16 v13, v16

    .line 700
    .line 701
    move-wide/from16 v15, p9

    .line 702
    .line 703
    invoke-static/range {v13 .. v25}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 704
    .line 705
    .line 706
    goto :goto_18

    .line 707
    :cond_2d
    move-object/from16 v23, v13

    .line 708
    .line 709
    invoke-virtual/range {v23 .. v23}, Lz0/q;->I()V

    .line 710
    .line 711
    .line 712
    :goto_18
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    if-eqz v0, :cond_2e

    .line 717
    .line 718
    move-object v1, v0

    .line 719
    new-instance v0, Lw0/s2;

    .line 720
    .line 721
    move-object/from16 v2, p1

    .line 722
    .line 723
    move-object/from16 v3, p2

    .line 724
    .line 725
    move-object/from16 v5, p4

    .line 726
    .line 727
    move-object/from16 v6, p5

    .line 728
    .line 729
    move/from16 v8, p7

    .line 730
    .line 731
    move-wide/from16 v12, p11

    .line 732
    .line 733
    move/from16 v14, p13

    .line 734
    .line 735
    move-object/from16 v15, p14

    .line 736
    .line 737
    move-object/from16 v16, p15

    .line 738
    .line 739
    move-object/from16 v17, p16

    .line 740
    .line 741
    move/from16 v18, p18

    .line 742
    .line 743
    move-object/from16 v35, v1

    .line 744
    .line 745
    move-object v4, v9

    .line 746
    move v7, v11

    .line 747
    move-object/from16 v1, p0

    .line 748
    .line 749
    move-object/from16 v9, p8

    .line 750
    .line 751
    move-wide/from16 v10, p9

    .line 752
    .line 753
    invoke-direct/range {v0 .. v18}, Lw0/s2;-><init>(LI/c;LNj/G;Loi/a;Loi/l;LO0/i;Lw0/n4;FZLV0/f0;JJFLoi/p;Loi/p;LH0/h;I)V

    .line 754
    .line 755
    .line 756
    move-object/from16 v1, v35

    .line 757
    .line 758
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    .line 759
    .line 760
    :cond_2e
    return-void
.end method

.method public static final c(JLoi/a;ZZLz0/n;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;ZZ",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-wide/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p4

    .line 8
    .line 9
    const v0, -0x17578dd7

    .line 10
    .line 11
    .line 12
    move-object/from16 v6, p5

    .line 13
    .line 14
    invoke-interface {v6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    invoke-virtual {v9, v1, v2}, Lz0/q;->f(J)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int v0, p6, v0

    .line 28
    .line 29
    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    const/16 v13, 0x20

    .line 34
    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    move v6, v13

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v6, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v0, v6

    .line 42
    invoke-virtual {v9, v4}, Lz0/q;->c(Z)Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_2

    .line 47
    .line 48
    const/16 v6, 0x100

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v6, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v6

    .line 54
    invoke-virtual {v9, v5}, Lz0/q;->c(Z)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-eqz v6, :cond_3

    .line 59
    .line 60
    const/16 v6, 0x800

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v6, 0x400

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v6

    .line 66
    and-int/lit16 v6, v0, 0x493

    .line 67
    .line 68
    const/16 v7, 0x492

    .line 69
    .line 70
    const/4 v14, 0x1

    .line 71
    const/4 v15, 0x0

    .line 72
    if-eq v6, v7, :cond_4

    .line 73
    .line 74
    move v6, v14

    .line 75
    goto :goto_4

    .line 76
    :cond_4
    move v6, v15

    .line 77
    :goto_4
    and-int/lit8 v7, v0, 0x1

    .line 78
    .line 79
    invoke-virtual {v9, v7, v6}, Lz0/q;->s(IZ)Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_11

    .line 84
    .line 85
    const-wide/16 v6, 0x10

    .line 86
    .line 87
    cmp-long v6, v1, v6

    .line 88
    .line 89
    if-eqz v6, :cond_10

    .line 90
    .line 91
    const v6, -0x55bf0636

    .line 92
    .line 93
    .line 94
    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 95
    .line 96
    .line 97
    const/high16 v6, 0x3f800000    # 1.0f

    .line 98
    .line 99
    if-eqz v4, :cond_5

    .line 100
    .line 101
    move v7, v6

    .line 102
    goto :goto_5

    .line 103
    :cond_5
    const/4 v7, 0x0

    .line 104
    :goto_5
    sget-object v8, Ly0/A;->DefaultEffects:Ly0/A;

    .line 105
    .line 106
    invoke-static {v8, v9}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    const/16 v11, 0x1c

    .line 111
    .line 112
    move v10, v6

    .line 113
    move v6, v7

    .line 114
    move-object v7, v8

    .line 115
    const/4 v8, 0x0

    .line 116
    move/from16 v16, v10

    .line 117
    .line 118
    const/4 v10, 0x0

    .line 119
    move/from16 v12, v16

    .line 120
    .line 121
    invoke-static/range {v6 .. v11}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    const v7, 0x7f14030a

    .line 126
    .line 127
    .line 128
    invoke-static {v9, v7}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 133
    .line 134
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 135
    .line 136
    if-eqz v5, :cond_c

    .line 137
    .line 138
    const v11, -0x55ba773b

    .line 139
    .line 140
    .line 141
    invoke-virtual {v9, v11}, Lz0/q;->P(I)V

    .line 142
    .line 143
    .line 144
    and-int/lit8 v11, v0, 0x70

    .line 145
    .line 146
    if-ne v11, v13, :cond_6

    .line 147
    .line 148
    move/from16 v16, v14

    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_6
    move/from16 v16, v15

    .line 152
    .line 153
    :goto_6
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v12

    .line 157
    if-nez v16, :cond_7

    .line 158
    .line 159
    if-ne v12, v8, :cond_8

    .line 160
    .line 161
    :cond_7
    new-instance v12, Lw0/N2$a;

    .line 162
    .line 163
    invoke-direct {v12, v3}, Lw0/N2$a;-><init>(Loi/a;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v9, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    :cond_8
    check-cast v12, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 170
    .line 171
    invoke-static {v10, v3, v12}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    invoke-virtual {v9, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v16

    .line 179
    if-ne v11, v13, :cond_9

    .line 180
    .line 181
    move v11, v14

    .line 182
    goto :goto_7

    .line 183
    :cond_9
    move v11, v15

    .line 184
    :goto_7
    or-int v11, v16, v11

    .line 185
    .line 186
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    if-nez v11, :cond_a

    .line 191
    .line 192
    if-ne v13, v8, :cond_b

    .line 193
    .line 194
    :cond_a
    new-instance v13, Lcom/apple/mediaservices/amsuikit/pageview/d;

    .line 195
    .line 196
    const/4 v11, 0x1

    .line 197
    invoke-direct {v13, v7, v11, v3}, Lcom/apple/mediaservices/amsuikit/pageview/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v9, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_b
    check-cast v13, Loi/l;

    .line 204
    .line 205
    invoke-static {v12, v14, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    invoke-virtual {v9, v15}, Lz0/q;->Y(Z)V

    .line 210
    .line 211
    .line 212
    :goto_8
    const/high16 v12, 0x3f800000    # 1.0f

    .line 213
    .line 214
    goto :goto_9

    .line 215
    :cond_c
    const v7, -0x55b3f66f

    .line 216
    .line 217
    .line 218
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v9, v15}, Lz0/q;->Y(Z)V

    .line 222
    .line 223
    .line 224
    move-object v7, v10

    .line 225
    goto :goto_8

    .line 226
    :goto_9
    invoke-static {v10, v12}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 227
    .line 228
    .line 229
    move-result-object v10

    .line 230
    invoke-interface {v10, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    and-int/lit8 v0, v0, 0xe

    .line 235
    .line 236
    const/4 v10, 0x4

    .line 237
    if-ne v0, v10, :cond_d

    .line 238
    .line 239
    goto :goto_a

    .line 240
    :cond_d
    move v14, v15

    .line 241
    :goto_a
    invoke-virtual {v9, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    or-int/2addr v0, v14

    .line 246
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    if-nez v0, :cond_e

    .line 251
    .line 252
    if-ne v10, v8, :cond_f

    .line 253
    .line 254
    :cond_e
    new-instance v10, Lw0/q2;

    .line 255
    .line 256
    invoke-direct {v10, v1, v2, v6}, Lw0/q2;-><init>(JLz0/D1;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v9, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_f
    check-cast v10, Loi/l;

    .line 263
    .line 264
    invoke-static {v7, v10, v9, v15}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v9, v15}, Lz0/q;->Y(Z)V

    .line 268
    .line 269
    .line 270
    goto :goto_b

    .line 271
    :cond_10
    const v0, -0x55b13247

    .line 272
    .line 273
    .line 274
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v9, v15}, Lz0/q;->Y(Z)V

    .line 278
    .line 279
    .line 280
    goto :goto_b

    .line 281
    :cond_11
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 282
    .line 283
    .line 284
    :goto_b
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 285
    .line 286
    .line 287
    move-result-object v7

    .line 288
    if-eqz v7, :cond_12

    .line 289
    .line 290
    new-instance v0, Lw0/r2;

    .line 291
    .line 292
    move/from16 v6, p6

    .line 293
    .line 294
    invoke-direct/range {v0 .. v6}, Lw0/r2;-><init>(JLoi/a;ZZI)V

    .line 295
    .line 296
    .line 297
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 298
    .line 299
    :cond_12
    return-void
.end method

.method public static final d(LV0/M;F)F
    .locals 4

    .line 1
    invoke-interface {p0}, LV0/M;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/high16 v2, 0x3f800000    # 1.0f

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    cmpg-float v3, v0, v1

    .line 23
    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget v3, Lw0/N2;->a:F

    .line 28
    .line 29
    invoke-interface {p0, v3}, LO1/c;->A1(F)F

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-static {p0, v0}, Ljava/lang/Math;->min(FF)F

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {v1, p0, p1}, LO1/q;->m(FFF)F

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    div-float/2addr p0, v0

    .line 42
    sub-float/2addr v2, p0

    .line 43
    :cond_1
    :goto_0
    return v2
.end method

.method public static final e(LV0/M;F)F
    .locals 4

    .line 1
    invoke-interface {p0}, LV0/M;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/high16 v2, 0x3f800000    # 1.0f

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    cmpg-float v3, v0, v1

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget v3, Lw0/N2;->b:F

    .line 31
    .line 32
    invoke-interface {p0, v3}, LO1/c;->A1(F)F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {p0, v0}, Ljava/lang/Math;->min(FF)F

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-static {v1, p0, p1}, LO1/q;->m(FFF)F

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    div-float/2addr p0, v0

    .line 45
    sub-float/2addr v2, p0

    .line 46
    :cond_1
    :goto_0
    return v2
.end method

.method public static final f(ZLz0/n;II)Lw0/n4;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p3, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    move v3, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v3, p0

    .line 9
    :goto_0
    sget-object p0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 10
    .line 11
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    if-ne p3, p0, :cond_1

    .line 16
    .line 17
    new-instance p3, LBc/a;

    .line 18
    .line 19
    const/16 v2, 0xa

    .line 20
    .line 21
    invoke-direct {p3, v2}, LBc/a;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    move-object v7, p3

    .line 28
    check-cast v7, Loi/l;

    .line 29
    .line 30
    sget-object v6, Lw0/o4;->Hidden:Lw0/o4;

    .line 31
    .line 32
    and-int/lit8 p3, p2, 0xe

    .line 33
    .line 34
    or-int/lit16 p3, p3, 0x180

    .line 35
    .line 36
    and-int/lit8 p2, p2, 0x70

    .line 37
    .line 38
    or-int/2addr p2, p3

    .line 39
    sget p3, Lw0/k4;->a:F

    .line 40
    .line 41
    sget p3, Lw0/A;->d:F

    .line 42
    .line 43
    sget v2, Lw0/A;->e:F

    .line 44
    .line 45
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 46
    .line 47
    invoke-interface {p1, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, LO1/c;

    .line 52
    .line 53
    invoke-interface {p1, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-interface {p1, p3}, Lz0/n;->d(F)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    or-int/2addr v5, v8

    .line 62
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    if-nez v5, :cond_2

    .line 67
    .line 68
    if-ne v8, p0, :cond_3

    .line 69
    .line 70
    :cond_2
    new-instance v8, Lw0/e4;

    .line 71
    .line 72
    invoke-direct {v8, p3, v4}, Lw0/e4;-><init>(FLO1/c;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    check-cast v8, Loi/a;

    .line 79
    .line 80
    invoke-interface {p1, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    invoke-interface {p1, v2}, Lz0/n;->d(F)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    or-int/2addr p3, v5

    .line 89
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    if-nez p3, :cond_4

    .line 94
    .line 95
    if-ne v5, p0, :cond_5

    .line 96
    .line 97
    :cond_4
    new-instance v5, Lw0/f4;

    .line 98
    .line 99
    invoke-direct {v5, v2, v4}, Lw0/f4;-><init>(FLO1/c;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    check-cast v5, Loi/a;

    .line 106
    .line 107
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 112
    .line 113
    filled-new-array {p3, v7, v2}, [Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    new-instance v2, LUa/D;

    .line 118
    .line 119
    invoke-direct {v2, v0, v1}, LUa/D;-><init>(IB)V

    .line 120
    .line 121
    .line 122
    new-instance v4, LN5/h0;

    .line 123
    .line 124
    invoke-direct {v4, v3, v8, v5, v7}, LN5/h0;-><init>(ZLoi/a;Loi/a;Loi/l;)V

    .line 125
    .line 126
    .line 127
    new-instance v9, LL0/u;

    .line 128
    .line 129
    invoke-direct {v9, v2, v4}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    and-int/lit8 v2, p2, 0xe

    .line 133
    .line 134
    xor-int/lit8 v2, v2, 0x6

    .line 135
    .line 136
    const/4 v4, 0x4

    .line 137
    if-le v2, v4, :cond_6

    .line 138
    .line 139
    invoke-interface {p1, v3}, Lz0/n;->c(Z)Z

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    if-nez v2, :cond_7

    .line 144
    .line 145
    :cond_6
    and-int/lit8 v2, p2, 0x6

    .line 146
    .line 147
    if-ne v2, v4, :cond_8

    .line 148
    .line 149
    :cond_7
    move v2, v0

    .line 150
    goto :goto_1

    .line 151
    :cond_8
    move v2, v1

    .line 152
    :goto_1
    invoke-interface {p1, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    or-int/2addr v2, v4

    .line 157
    invoke-interface {p1, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    or-int/2addr v2, v4

    .line 162
    and-int/lit8 v4, p2, 0x70

    .line 163
    .line 164
    xor-int/lit8 v4, v4, 0x30

    .line 165
    .line 166
    const/16 v10, 0x20

    .line 167
    .line 168
    if-le v4, v10, :cond_9

    .line 169
    .line 170
    invoke-interface {p1, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-nez v4, :cond_b

    .line 175
    .line 176
    :cond_9
    and-int/lit8 p2, p2, 0x30

    .line 177
    .line 178
    if-ne p2, v10, :cond_a

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_a
    move v0, v1

    .line 182
    :cond_b
    :goto_2
    or-int p2, v2, v0

    .line 183
    .line 184
    invoke-interface {p1, v1}, Lz0/n;->c(Z)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    or-int/2addr p2, v0

    .line 189
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-nez p2, :cond_c

    .line 194
    .line 195
    if-ne v0, p0, :cond_d

    .line 196
    .line 197
    :cond_c
    new-instance v2, Lw0/g4;

    .line 198
    .line 199
    move-object v4, v8

    .line 200
    invoke-direct/range {v2 .. v7}, Lw0/g4;-><init>(ZLoi/a;Loi/a;Lw0/o4;Loi/l;)V

    .line 201
    .line 202
    .line 203
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    move-object v0, v2

    .line 207
    :cond_d
    check-cast v0, Loi/a;

    .line 208
    .line 209
    invoke-static {p3, v9, v0, p1, v1}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    check-cast p0, Lw0/n4;

    .line 214
    .line 215
    return-object p0
.end method
