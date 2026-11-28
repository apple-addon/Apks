.class public final LH/p0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LI/T0;

.field public static final b:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "LO1/j;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "LO1/l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LI/T0;

    .line 2
    .line 3
    sget-object v1, LH/p0$a;->a:LH/p0$a;

    .line 4
    .line 5
    sget-object v2, LH/p0$b;->a:LH/p0$b;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LI/T0;-><init>(Loi/l;Loi/l;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LH/p0;->a:LI/T0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/high16 v1, 0x43c80000    # 400.0f

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x5

    .line 17
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sput-object v2, LH/p0;->b:LI/l0;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    int-to-long v3, v2

    .line 25
    const/16 v5, 0x20

    .line 26
    .line 27
    shl-long v5, v3, v5

    .line 28
    .line 29
    const-wide v7, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long/2addr v3, v7

    .line 35
    or-long/2addr v3, v5

    .line 36
    new-instance v5, LO1/j;

    .line 37
    .line 38
    invoke-direct {v5, v3, v4}, LO1/j;-><init>(J)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0, v1, v5, v2}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    sput-object v5, LH/p0;->c:LI/l0;

    .line 46
    .line 47
    new-instance v5, LO1/l;

    .line 48
    .line 49
    invoke-direct {v5, v3, v4}, LO1/l;-><init>(J)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1, v5, v2}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sput-object v0, LH/p0;->d:LI/l0;

    .line 57
    .line 58
    return-void
.end method

.method public static final a(LI/C0;LH/M0;LH/O0;Ljava/lang/String;Lz0/n;I)LO0/i;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v6, p3

    move-object/from16 v3, p4

    move/from16 v7, p5

    .line 1
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 2
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v8, :cond_0

    .line 3
    sget-object v4, LH/x0;->a:LH/x0;

    invoke-interface {v3, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 4
    :cond_0
    move-object v9, v4

    check-cast v9, Loi/a;

    and-int/lit8 v10, v7, 0xe

    xor-int/lit8 v4, v10, 0x6

    const/4 v11, 0x4

    if-le v4, v11, :cond_1

    .line 5
    invoke-interface {v3, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    :cond_1
    and-int/lit8 v4, v7, 0x6

    if-ne v4, v11, :cond_3

    :cond_2
    const/4 v4, 0x1

    goto :goto_0

    :cond_3
    const/4 v4, 0x0

    .line 6
    :goto_0
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_4

    if-ne v5, v8, :cond_5

    .line 7
    :cond_4
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v5

    .line 8
    invoke-interface {v3, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 9
    :cond_5
    check-cast v5, Lz0/t0;

    .line 10
    iget-object v4, v0, LI/C0;->a:LI/b0;

    .line 11
    iget-object v4, v4, LI/b0;->b:Lz0/C0;

    .line 12
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 13
    iget-object v14, v0, LI/C0;->d:Lz0/C0;

    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v15

    .line 14
    iget-object v12, v0, LI/C0;->a:LI/b0;

    if-ne v4, v15, :cond_7

    .line 15
    iget-object v4, v12, LI/b0;->b:Lz0/C0;

    .line 16
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 17
    sget-object v15, LH/m0;->Visible:LH/m0;

    if-ne v4, v15, :cond_7

    .line 18
    invoke-virtual {v0}, LI/C0;->f()Z

    move-result v4

    if-eqz v4, :cond_6

    .line 19
    invoke-interface {v5, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    goto :goto_1

    .line 20
    :cond_6
    sget-object v1, LH/M0;->a:LH/N0;

    .line 21
    invoke-interface {v5, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    goto :goto_1

    .line 22
    :cond_7
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 23
    sget-object v15, LH/m0;->Visible:LH/m0;

    if-ne v4, v15, :cond_8

    .line 24
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LH/M0;

    .line 25
    invoke-virtual {v4, v1}, LH/M0;->b(LH/M0;)LH/N0;

    move-result-object v1

    .line 26
    invoke-interface {v5, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 27
    :cond_8
    :goto_1
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v15, v1

    check-cast v15, LH/M0;

    shr-int/lit8 v1, v7, 0x3

    and-int/lit8 v4, v1, 0x70

    or-int/2addr v4, v10

    and-int/lit8 v5, v4, 0xe

    xor-int/lit8 v5, v5, 0x6

    if-le v5, v11, :cond_9

    .line 28
    invoke-interface {v3, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    :cond_9
    and-int/lit8 v4, v4, 0x6

    if-ne v4, v11, :cond_b

    :cond_a
    const/4 v4, 0x1

    goto :goto_2

    :cond_b
    const/4 v4, 0x0

    .line 29
    :goto_2
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_c

    if-ne v5, v8, :cond_d

    .line 30
    :cond_c
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v5

    .line 31
    invoke-interface {v3, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 32
    :cond_d
    check-cast v5, Lz0/t0;

    .line 33
    iget-object v4, v12, LI/b0;->b:Lz0/C0;

    .line 34
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v4

    const/16 v16, 0x1

    .line 35
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v13

    if-ne v4, v13, :cond_f

    .line 36
    iget-object v4, v12, LI/b0;->b:Lz0/C0;

    .line 37
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 38
    sget-object v12, LH/m0;->Visible:LH/m0;

    if-ne v4, v12, :cond_f

    .line 39
    invoke-virtual {v0}, LI/C0;->f()Z

    move-result v4

    if-eqz v4, :cond_e

    .line 40
    invoke-interface {v5, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    goto :goto_3

    .line 41
    :cond_e
    sget-object v2, LH/O0;->a:LH/P0;

    .line 42
    invoke-interface {v5, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    goto :goto_3

    .line 43
    :cond_f
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 44
    sget-object v12, LH/m0;->Visible:LH/m0;

    if-eq v4, v12, :cond_10

    .line 45
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LH/O0;

    .line 46
    invoke-virtual {v4, v2}, LH/O0;->b(LH/O0;)LH/P0;

    move-result-object v2

    .line 47
    invoke-interface {v5, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 48
    :cond_10
    :goto_3
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, LH/O0;

    .line 49
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v2

    .line 51
    iget-object v2, v2, LH/f1;->b:LH/c1;

    if-nez v2, :cond_12

    .line 52
    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v2

    .line 53
    iget-object v2, v2, LH/f1;->b:LH/c1;

    if-eqz v2, :cond_11

    goto :goto_4

    :cond_11
    const/4 v2, 0x0

    goto :goto_5

    :cond_12
    :goto_4
    move/from16 v2, v16

    .line 54
    :goto_5
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v4

    .line 55
    iget-object v4, v4, LH/f1;->c:LH/X;

    if-nez v4, :cond_14

    .line 56
    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v4

    .line 57
    iget-object v4, v4, LH/f1;->c:LH/X;

    if-eqz v4, :cond_13

    goto :goto_7

    :cond_13
    const/4 v13, 0x0

    :goto_6
    move v4, v1

    goto :goto_8

    :cond_14
    :goto_7
    move/from16 v13, v16

    goto :goto_6

    .line 58
    :goto_8
    sget-object v1, LI/i1;->g:LI/T0;

    if-eqz v2, :cond_16

    const v2, 0x7f98385

    invoke-interface {v3, v2}, Lz0/n;->P(I)V

    .line 59
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v8, :cond_15

    .line 60
    const-string v2, " slide"

    invoke-virtual {v6, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 61
    invoke-interface {v3, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 62
    :cond_15
    check-cast v2, Ljava/lang/String;

    move v5, v4

    or-int/lit16 v4, v10, 0x180

    move/from16 v17, v5

    const/4 v5, 0x0

    move/from16 v14, v17

    invoke-static/range {v0 .. v5}, LI/P0;->b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;

    move-result-object v2

    move-object/from16 v17, v1

    .line 63
    invoke-interface {v3}, Lz0/n;->J()V

    move-object/from16 v18, v2

    goto :goto_9

    :cond_16
    move-object/from16 v17, v1

    move v14, v4

    const v0, 0x7fb20d0

    .line 64
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3}, Lz0/n;->J()V

    const/16 v18, 0x0

    :goto_9
    if-eqz v13, :cond_18

    const v0, 0x7fc875f

    .line 65
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    .line 66
    sget-object v1, LI/i1;->h:LI/T0;

    .line 67
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_17

    .line 68
    const-string v0, " shrink/expand"

    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 69
    invoke-interface {v3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 70
    :cond_17
    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    or-int/lit16 v4, v10, 0x180

    const/4 v5, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v5}, LI/P0;->b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;

    move-result-object v1

    .line 71
    invoke-interface {v3}, Lz0/n;->J()V

    move-object/from16 v19, v1

    goto :goto_a

    :cond_18
    const v0, 0x7fe3847

    .line 72
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3}, Lz0/n;->J()V

    const/16 v19, 0x0

    :goto_a
    if-eqz v13, :cond_1a

    const v0, 0x7ff57e1

    .line 73
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    .line 74
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_19

    .line 75
    const-string v0, " InterruptionHandlingOffset"

    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 76
    invoke-interface {v3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 77
    :cond_19
    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    or-int/lit16 v4, v10, 0x180

    const/4 v5, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, v17

    .line 78
    invoke-static/range {v0 .. v5}, LI/P0;->b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;

    move-result-object v1

    .line 79
    invoke-interface {v3}, Lz0/n;->J()V

    move-object/from16 v17, v1

    goto :goto_b

    :cond_1a
    const v0, 0x801f187

    .line 80
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3}, Lz0/n;->J()V

    const/16 v17, 0x0

    .line 81
    :goto_b
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v0

    .line 82
    iget-object v0, v0, LH/f1;->c:LH/X;

    .line 83
    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v0

    .line 84
    iget-object v0, v0, LH/f1;->c:LH/X;

    xor-int/lit8 v13, v13, 0x1

    .line 85
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    sget-object v0, LW0/e;->a:[F

    const v0, 0x80e3b8c

    .line 90
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3}, Lz0/n;->J()V

    .line 91
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 92
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    and-int/lit16 v1, v14, 0x1c00

    or-int/2addr v10, v1

    .line 93
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v1

    .line 94
    iget-object v1, v1, LH/f1;->a:LH/Q0;

    if-nez v1, :cond_1c

    .line 95
    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v1

    .line 96
    iget-object v1, v1, LH/f1;->a:LH/Q0;

    if-eqz v1, :cond_1b

    goto :goto_c

    :cond_1b
    const/4 v1, 0x0

    goto :goto_d

    :cond_1c
    :goto_c
    move/from16 v1, v16

    .line 97
    :goto_d
    invoke-virtual {v15}, LH/M0;->a()LH/f1;

    move-result-object v2

    .line 98
    iget-object v2, v2, LH/f1;->d:LH/V0;

    if-nez v2, :cond_1e

    .line 99
    invoke-virtual {v12}, LH/O0;->a()LH/f1;

    move-result-object v2

    .line 100
    iget-object v2, v2, LH/f1;->d:LH/V0;

    if-eqz v2, :cond_1d

    goto :goto_f

    :cond_1d
    const/4 v14, 0x0

    :goto_e
    move v2, v1

    goto :goto_10

    :cond_1e
    :goto_f
    move/from16 v14, v16

    goto :goto_e

    .line 101
    :goto_10
    sget-object v1, LI/i1;->a:LI/T0;

    if-eqz v2, :cond_20

    const v2, -0x29f458fd

    invoke-interface {v3, v2}, Lz0/n;->P(I)V

    .line 102
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v8, :cond_1f

    .line 103
    const-string v2, " alpha"

    invoke-virtual {v6, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 104
    invoke-interface {v3, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    :cond_1f
    check-cast v2, Ljava/lang/String;

    and-int/lit8 v4, v10, 0xe

    or-int/lit16 v4, v4, 0x180

    const/4 v5, 0x0

    move-object/from16 v20, v0

    move-object/from16 v0, p0

    .line 106
    invoke-static/range {v0 .. v5}, LI/P0;->b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;

    move-result-object v2

    .line 107
    invoke-interface {v3}, Lz0/n;->J()V

    goto :goto_11

    :cond_20
    move-object/from16 v20, v0

    const v0, -0x29f1c318

    .line 108
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3}, Lz0/n;->J()V

    const/4 v2, 0x0

    :goto_11
    if-eqz v14, :cond_22

    const v0, -0x29f0badd

    .line 109
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    .line 110
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_21

    .line 111
    const-string v0, " scale"

    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 112
    invoke-interface {v3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 113
    :cond_21
    check-cast v0, Ljava/lang/String;

    and-int/lit8 v4, v10, 0xe

    or-int/lit16 v4, v4, 0x180

    const/4 v5, 0x0

    move-object v6, v2

    move-object v2, v0

    move-object/from16 v0, p0

    .line 114
    invoke-static/range {v0 .. v5}, LI/P0;->b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;

    move-result-object v1

    .line 115
    invoke-interface {v3}, Lz0/n;->J()V

    move-object v2, v1

    goto :goto_12

    :cond_22
    move-object v6, v2

    const v0, -0x29ee24f8

    .line 116
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3}, Lz0/n;->J()V

    const/4 v2, 0x0

    :goto_12
    if-eqz v14, :cond_23

    const v0, -0x29ecf5a0

    .line 117
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    .line 118
    sget-object v1, LH/p0;->a:LI/T0;

    and-int/lit8 v0, v10, 0xe

    or-int/lit16 v4, v0, 0x180

    const/4 v5, 0x0

    move-object v0, v2

    .line 119
    const-string v2, "TransformOriginInterruptionHandling"

    move-object v14, v0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v5}, LI/P0;->b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;

    move-result-object v1

    move-object v2, v3

    .line 120
    invoke-interface {v2}, Lz0/n;->J()V

    goto :goto_13

    :cond_23
    move-object/from16 v0, p0

    move-object v14, v2

    move-object v2, v3

    const v1, -0x29ea5478

    .line 121
    invoke-interface {v2, v1}, Lz0/n;->P(I)V

    invoke-interface {v2}, Lz0/n;->J()V

    const/4 v1, 0x0

    .line 122
    :goto_13
    invoke-interface {v2, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v3

    invoke-interface {v2, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-interface {v2, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-interface {v2, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    and-int/lit8 v4, v10, 0xe

    xor-int/lit8 v4, v4, 0x6

    if-le v4, v11, :cond_24

    invoke-interface {v2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_25

    :cond_24
    and-int/lit8 v4, v10, 0x6

    if-ne v4, v11, :cond_26

    :cond_25
    move/from16 v4, v16

    goto :goto_14

    :cond_26
    const/4 v4, 0x0

    :goto_14
    or-int/2addr v3, v4

    invoke-interface {v2, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    .line 123
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_28

    if-ne v4, v8, :cond_27

    goto :goto_15

    :cond_27
    move-object v10, v2

    move-object v0, v4

    move-object v5, v12

    move-object v4, v15

    goto :goto_16

    .line 124
    :cond_28
    :goto_15
    new-instance v0, LH/o0;

    move-object v3, v6

    move-object v6, v1

    move-object v1, v3

    move-object/from16 v3, p0

    move-object v10, v2

    move-object v5, v12

    move-object v2, v14

    move-object v4, v15

    invoke-direct/range {v0 .. v6}, LH/o0;-><init>(LI/C0$a;LI/C0$a;LI/C0;LH/M0;LH/O0;LI/C0$a;)V

    .line 125
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 126
    :goto_16
    check-cast v0, LH/T0;

    .line 127
    invoke-interface {v10, v13}, Lz0/n;->c(Z)Z

    move-result v1

    and-int/lit16 v2, v7, 0x1c00

    xor-int/lit16 v2, v2, 0xc00

    const/16 v3, 0x800

    if-le v2, v3, :cond_29

    invoke-interface {v10, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2a

    :cond_29
    and-int/lit16 v2, v7, 0xc00

    if-ne v2, v3, :cond_2b

    :cond_2a
    move/from16 v12, v16

    goto :goto_17

    :cond_2b
    const/4 v12, 0x0

    :goto_17
    or-int/2addr v1, v12

    .line 128
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2c

    if-ne v2, v8, :cond_2d

    .line 129
    :cond_2c
    new-instance v2, LH/y0;

    invoke-direct {v2, v9, v13}, LH/y0;-><init>(Loi/a;Z)V

    .line 130
    invoke-interface {v10, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 131
    :cond_2d
    check-cast v2, Loi/l;

    move-object/from16 v10, v20

    invoke-static {v10, v2}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v11

    move-object v8, v0

    .line 132
    new-instance v0, LH/n0;

    move-object/from16 v1, p0

    move-object v6, v5

    move-object v7, v9

    move-object/from16 v3, v17

    move-object/from16 v2, v19

    move-object v5, v4

    move-object/from16 v4, v18

    invoke-direct/range {v0 .. v8}, LH/n0;-><init>(LI/C0;LI/C0$a;LI/C0$a;LI/C0$a;LH/M0;LH/O0;Loi/a;LH/T0;)V

    .line 133
    invoke-interface {v11, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v0

    .line 134
    invoke-interface {v0, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v0

    return-object v0
.end method

.method public static b(LI/E;LO0/e$a;I)LH/N0;
    .locals 6

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    int-to-long v0, p0

    .line 7
    const/16 v2, 0x20

    .line 8
    .line 9
    shl-long v2, v0, v2

    .line 10
    .line 11
    const-wide v4, 0xffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    and-long/2addr v0, v4

    .line 17
    or-long/2addr v0, v2

    .line 18
    new-instance v2, LO1/l;

    .line 19
    .line 20
    invoke-direct {v2, v0, v1}, LO1/l;-><init>(J)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    const/high16 v1, 0x43c80000    # 400.0f

    .line 25
    .line 26
    invoke-static {v0, v1, v2, p0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 31
    .line 32
    sget-object v0, LO0/c$a;->o:LO0/e$a;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    move-object p1, v0

    .line 37
    :cond_1
    sget-object p2, LO0/c$a;->m:LO0/e$a;

    .line 38
    .line 39
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    sget-object p1, LO0/c$a;->d:LO0/e;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    sget-object p1, LO0/c$a;->f:LO0/e;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    sget-object p1, LO0/c$a;->e:LO0/e;

    .line 58
    .line 59
    :goto_0
    new-instance p2, LH/A0;

    .line 60
    .line 61
    sget-object v0, LH/z0;->a:LH/z0;

    .line 62
    .line 63
    invoke-direct {p2, v0}, LH/A0;-><init>(Loi/l;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, p1, p2}, LH/p0;->c(LI/E;LO0/c;Loi/l;)LH/N0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0
.end method

.method public static final c(LI/E;LO0/c;Loi/l;)LH/N0;
    .locals 8

    .line 1
    new-instance v0, LH/N0;

    .line 2
    .line 3
    new-instance v1, LH/f1;

    .line 4
    .line 5
    new-instance v4, LH/X;

    .line 6
    .line 7
    invoke-direct {v4, p0, p1, p2}, LH/X;-><init>(LI/E;LO0/c;Loi/l;)V

    .line 8
    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/16 v7, 0x7b

    .line 15
    .line 16
    invoke-direct/range {v1 .. v7}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, LH/N0;-><init>(LH/f1;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public static d(I)LH/N0;
    .locals 8

    .line 1
    sget-object v0, LO0/c$a;->e:LO0/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    int-to-long v2, v1

    .line 5
    const/16 v4, 0x20

    .line 6
    .line 7
    shl-long v4, v2, v4

    .line 8
    .line 9
    const-wide v6, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    and-long/2addr v2, v6

    .line 15
    or-long/2addr v2, v4

    .line 16
    new-instance v4, LO1/l;

    .line 17
    .line 18
    invoke-direct {v4, v2, v3}, LO1/l;-><init>(J)V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    const/high16 v3, 0x43c80000    # 400.0f

    .line 23
    .line 24
    invoke-static {v2, v3, v4, v1}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    and-int/lit8 p0, p0, 0x2

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    sget-object v0, LO0/c$a;->i:LO0/e;

    .line 33
    .line 34
    :cond_0
    sget-object p0, LH/B0;->a:LH/B0;

    .line 35
    .line 36
    invoke-static {v1, v0, p0}, LH/p0;->c(LI/E;LO0/c;Loi/l;)LH/N0;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static e(LI/E;I)LH/N0;
    .locals 7

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x5

    .line 6
    const/4 p1, 0x0

    .line 7
    const/4 v0, 0x0

    .line 8
    const/high16 v1, 0x43c80000    # 400.0f

    .line 9
    .line 10
    invoke-static {v0, v1, p1, p0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    new-instance p1, LH/N0;

    .line 15
    .line 16
    new-instance v0, LH/f1;

    .line 17
    .line 18
    new-instance v1, LH/Q0;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LH/Q0;-><init>(LI/E;)V

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v6, 0x7e

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p1, v0}, LH/N0;-><init>(LH/f1;)V

    .line 33
    .line 34
    .line 35
    return-object p1
.end method

.method public static f(LI/E;I)LH/P0;
    .locals 7

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x5

    .line 6
    const/4 p1, 0x0

    .line 7
    const/4 v0, 0x0

    .line 8
    const/high16 v1, 0x43c80000    # 400.0f

    .line 9
    .line 10
    invoke-static {v0, v1, p1, p0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    new-instance p1, LH/P0;

    .line 15
    .line 16
    new-instance v0, LH/f1;

    .line 17
    .line 18
    new-instance v1, LH/Q0;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LH/Q0;-><init>(LI/E;)V

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v6, 0x7e

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p1, v0}, LH/P0;-><init>(LH/f1;)V

    .line 33
    .line 34
    .line 35
    return-object p1
.end method

.method public static g(LI/E;F)LH/N0;
    .locals 10

    .line 1
    sget-wide v0, LV0/l0;->b:J

    .line 2
    .line 3
    new-instance v2, LH/N0;

    .line 4
    .line 5
    new-instance v3, LH/f1;

    .line 6
    .line 7
    new-instance v7, LH/V0;

    .line 8
    .line 9
    invoke-direct {v7, p1, v0, v1, p0}, LH/V0;-><init>(FJLI/E;)V

    .line 10
    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const/16 v9, 0x77

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v8, 0x0

    .line 18
    invoke-direct/range {v3 .. v9}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v2, v3}, LH/N0;-><init>(LH/f1;)V

    .line 22
    .line 23
    .line 24
    return-object v2
.end method

.method public static h(LI/E;)LH/P0;
    .locals 10

    .line 1
    sget-wide v0, LV0/l0;->b:J

    .line 2
    .line 3
    new-instance v2, LH/P0;

    .line 4
    .line 5
    new-instance v3, LH/f1;

    .line 6
    .line 7
    new-instance v7, LH/V0;

    .line 8
    .line 9
    const v4, 0x3f666666    # 0.9f

    .line 10
    .line 11
    .line 12
    invoke-direct {v7, v4, v0, v1, p0}, LH/V0;-><init>(FJLI/E;)V

    .line 13
    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    const/16 v9, 0x77

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    invoke-direct/range {v3 .. v9}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v2, v3}, LH/P0;-><init>(LH/f1;)V

    .line 25
    .line 26
    .line 27
    return-object v2
.end method

.method public static i(LI/E;LO0/e$a;I)LH/P0;
    .locals 6

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    int-to-long v0, p0

    .line 7
    const/16 v2, 0x20

    .line 8
    .line 9
    shl-long v2, v0, v2

    .line 10
    .line 11
    const-wide v4, 0xffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    and-long/2addr v0, v4

    .line 17
    or-long/2addr v0, v2

    .line 18
    new-instance v2, LO1/l;

    .line 19
    .line 20
    invoke-direct {v2, v0, v1}, LO1/l;-><init>(J)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    const/high16 v1, 0x43c80000    # 400.0f

    .line 25
    .line 26
    invoke-static {v0, v1, v2, p0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 31
    .line 32
    sget-object v0, LO0/c$a;->o:LO0/e$a;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    move-object p1, v0

    .line 37
    :cond_1
    sget-object p2, LO0/c$a;->m:LO0/e$a;

    .line 38
    .line 39
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    sget-object p1, LO0/c$a;->d:LO0/e;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    sget-object p1, LO0/c$a;->f:LO0/e;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    sget-object p1, LO0/c$a;->e:LO0/e;

    .line 58
    .line 59
    :goto_0
    new-instance p2, LH/D0;

    .line 60
    .line 61
    sget-object v0, LH/C0;->a:LH/C0;

    .line 62
    .line 63
    invoke-direct {p2, v0}, LH/D0;-><init>(Loi/l;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, p1, p2}, LH/p0;->j(LI/E;LO0/c;Loi/l;)LH/P0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0
.end method

.method public static final j(LI/E;LO0/c;Loi/l;)LH/P0;
    .locals 8

    .line 1
    new-instance v0, LH/P0;

    .line 2
    .line 3
    new-instance v1, LH/f1;

    .line 4
    .line 5
    new-instance v4, LH/X;

    .line 6
    .line 7
    invoke-direct {v4, p0, p1, p2}, LH/X;-><init>(LI/E;LO0/c;Loi/l;)V

    .line 8
    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/16 v7, 0x7b

    .line 15
    .line 16
    invoke-direct/range {v1 .. v7}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, LH/P0;-><init>(LH/f1;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public static k(Loi/l;I)LH/N0;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-long v1, v0

    .line 3
    const/16 v3, 0x20

    .line 4
    .line 5
    shl-long v3, v1, v3

    .line 6
    .line 7
    const-wide v5, 0xffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    and-long/2addr v1, v5

    .line 13
    or-long/2addr v1, v3

    .line 14
    new-instance v3, LO1/j;

    .line 15
    .line 16
    invoke-direct {v3, v1, v2}, LO1/j;-><init>(J)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/high16 v2, 0x43c80000    # 400.0f

    .line 21
    .line 22
    invoke-static {v1, v2, v3, v0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    and-int/lit8 p1, p1, 0x2

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    sget-object p0, LH/G0;->a:LH/G0;

    .line 31
    .line 32
    :cond_0
    new-instance p1, LH/H0;

    .line 33
    .line 34
    invoke-direct {p1, p0}, LH/H0;-><init>(Loi/l;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LH/N0;

    .line 38
    .line 39
    new-instance v1, LH/f1;

    .line 40
    .line 41
    new-instance v3, LH/c1;

    .line 42
    .line 43
    invoke-direct {v3, p1, v0}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v2, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    const/16 v7, 0x7d

    .line 51
    .line 52
    invoke-direct/range {v1 .. v7}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 53
    .line 54
    .line 55
    invoke-direct {p0, v1}, LH/N0;-><init>(LH/f1;)V

    .line 56
    .line 57
    .line 58
    return-object p0
.end method

.method public static l(Loi/l;I)LH/P0;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-long v1, v0

    .line 3
    const/16 v3, 0x20

    .line 4
    .line 5
    shl-long v3, v1, v3

    .line 6
    .line 7
    const-wide v5, 0xffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    and-long/2addr v1, v5

    .line 13
    or-long/2addr v1, v3

    .line 14
    new-instance v3, LO1/j;

    .line 15
    .line 16
    invoke-direct {v3, v1, v2}, LO1/j;-><init>(J)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/high16 v2, 0x43c80000    # 400.0f

    .line 21
    .line 22
    invoke-static {v1, v2, v3, v0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    and-int/lit8 p1, p1, 0x2

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    sget-object p0, LH/J0;->a:LH/J0;

    .line 31
    .line 32
    :cond_0
    new-instance p1, LH/K0;

    .line 33
    .line 34
    invoke-direct {p1, p0}, LH/K0;-><init>(Loi/l;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LH/P0;

    .line 38
    .line 39
    new-instance v1, LH/f1;

    .line 40
    .line 41
    new-instance v3, LH/c1;

    .line 42
    .line 43
    invoke-direct {v3, p1, v0}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v2, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    const/16 v7, 0x7d

    .line 51
    .line 52
    invoke-direct/range {v1 .. v7}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 53
    .line 54
    .line 55
    invoke-direct {p0, v1}, LH/P0;-><init>(LH/f1;)V

    .line 56
    .line 57
    .line 58
    return-object p0
.end method
