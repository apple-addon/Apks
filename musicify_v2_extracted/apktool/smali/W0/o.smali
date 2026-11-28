.class public final LW0/o;
.super LW0/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW0/o$a;
    }
.end annotation


# static fields
.field public static final r:LJ3/l;


# instance fields
.field public final d:LW0/q;

.field public final e:F

.field public final f:F

.field public final g:LW0/p;

.field public final h:[F

.field public final i:[F

.field public final j:[F

.field public final k:LW0/i;

.field public final l:LW0/o$c;

.field public final m:LJ4/K0;

.field public final n:LW0/i;

.field public final o:LW0/o$b;

.field public final p:LJ4/L0;

.field public final q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ3/l;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LW0/o;->r:LJ3/l;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[FLW0/q;DFFI)V
    .locals 16

    move-wide/from16 v1, p4

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    cmpg-double v0, v1, v3

    .line 87
    sget-object v3, LW0/o;->r:LJ3/l;

    if-nez v0, :cond_0

    move-object v11, v3

    goto :goto_0

    .line 88
    :cond_0
    new-instance v4, LW0/m;

    invoke-direct {v4, v1, v2}, LW0/m;-><init>(D)V

    move-object v11, v4

    :goto_0
    if-nez v0, :cond_1

    :goto_1
    move-object v12, v3

    goto :goto_2

    .line 89
    :cond_1
    new-instance v3, LW0/n;

    invoke-direct {v3, v1, v2}, LW0/n;-><init>(D)V

    goto :goto_1

    .line 90
    :goto_2
    new-instance v14, LW0/p;

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    const-wide/16 v5, 0x0

    move-object v0, v14

    invoke-direct/range {v0 .. v10}, LW0/p;-><init>(DDDDD)V

    const/4 v9, 0x0

    move-object/from16 v5, p0

    move-object/from16 v6, p1

    move-object/from16 v7, p2

    move-object/from16 v8, p3

    move/from16 v13, p7

    move/from16 v15, p8

    move-object v10, v11

    move-object v11, v12

    move/from16 v12, p6

    .line 91
    invoke-direct/range {v5 .. v15}, LW0/o;-><init>(Ljava/lang/String;[FLW0/q;[FLW0/i;LW0/i;FFLW0/p;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[FLW0/q;LW0/p;I)V
    .locals 15

    move-object/from16 v9, p4

    .line 1
    iget-wide v0, v9, LW0/p;->a:D

    const-wide/high16 v2, -0x3ff8000000000000L    # -3.0

    cmpg-double v4, v0, v2

    if-nez v4, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    const-wide/high16 v5, -0x4000000000000000L    # -2.0

    const-wide/16 v7, 0x0

    .line 2
    iget-wide v10, v9, LW0/p;->g:D

    iget-wide v12, v9, LW0/p;->f:D

    if-eqz v4, :cond_1

    .line 3
    new-instance v4, LG8/k;

    invoke-direct {v4, v9}, LG8/k;-><init>(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    cmpg-double v4, v0, v5

    if-nez v4, :cond_2

    .line 4
    new-instance v4, LG8/l;

    const/4 v14, 0x2

    invoke-direct {v4, v9, v14}, LG8/l;-><init>(Ljava/lang/Object;I)V

    goto :goto_1

    :cond_2
    cmpg-double v4, v12, v7

    if-nez v4, :cond_3

    cmpg-double v4, v10, v7

    if-nez v4, :cond_3

    .line 5
    new-instance v4, LJ4/N0;

    const/4 v14, 0x4

    invoke-direct {v4, v9, v14}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    goto :goto_1

    .line 6
    :cond_3
    new-instance v4, LJ4/Y;

    const/4 v14, 0x3

    invoke-direct {v4, v9, v14}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    :goto_1
    cmpg-double v2, v0, v2

    if-nez v2, :cond_4

    .line 7
    new-instance v0, LG8/g;

    const/4 v1, 0x4

    invoke-direct {v0, v9, v1}, LG8/g;-><init>(Ljava/lang/Object;I)V

    :goto_2
    move-object v6, v0

    goto :goto_3

    :cond_4
    cmpg-double v0, v0, v5

    if-nez v0, :cond_5

    .line 8
    new-instance v0, LJ4/S;

    const/4 v1, 0x4

    invoke-direct {v0, v9, v1}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    goto :goto_2

    :cond_5
    cmpg-double v0, v12, v7

    if-nez v0, :cond_6

    cmpg-double v0, v10, v7

    if-nez v0, :cond_6

    .line 9
    new-instance v0, LG8/i;

    const/4 v1, 0x2

    invoke-direct {v0, v9, v1}, LG8/i;-><init>(Ljava/lang/Object;I)V

    goto :goto_2

    .line 10
    :cond_6
    new-instance v0, LJ4/U;

    invoke-direct {v0, v9}, LJ4/U;-><init>(Ljava/lang/Object;)V

    goto :goto_2

    :goto_3
    const/high16 v8, 0x3f800000    # 1.0f

    move-object v5, v4

    const/4 v4, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v10, p5

    .line 11
    invoke-direct/range {v0 .. v10}, LW0/o;-><init>(Ljava/lang/String;[FLW0/q;[FLW0/i;LW0/i;FFLW0/p;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[FLW0/q;[FLW0/i;LW0/i;FFLW0/p;I)V
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move/from16 v6, p7

    move/from16 v7, p8

    move/from16 v8, p10

    const/16 v11, 0x9

    const/16 v16, 0x8

    const/4 v9, 0x0

    const/16 v17, 0x7

    const/4 v10, 0x6

    const/16 v18, 0x2

    const/4 v12, 0x1

    const/16 v19, 0x3

    const/16 v20, 0x4

    .line 12
    sget-wide v13, LW0/b;->a:J

    move-object/from16 v15, p1

    const/16 v21, 0x5

    .line 13
    invoke-direct {v0, v8, v13, v14, v15}, LW0/c;-><init>(IJLjava/lang/String;)V

    .line 14
    iput-object v2, v0, LW0/o;->d:LW0/q;

    .line 15
    iput v6, v0, LW0/o;->e:F

    .line 16
    iput v7, v0, LW0/o;->f:F

    move-object/from16 v13, p9

    .line 17
    iput-object v13, v0, LW0/o;->g:LW0/p;

    .line 18
    iput-object v4, v0, LW0/o;->k:LW0/i;

    .line 19
    new-instance v13, LW0/o$c;

    invoke-direct {v13, v0}, LW0/o$c;-><init>(LW0/o;)V

    iput-object v13, v0, LW0/o;->l:LW0/o$c;

    .line 20
    new-instance v13, LJ4/K0;

    invoke-direct {v13, v0}, LJ4/K0;-><init>(Ljava/lang/Object;)V

    iput-object v13, v0, LW0/o;->m:LJ4/K0;

    .line 21
    iput-object v5, v0, LW0/o;->n:LW0/i;

    .line 22
    new-instance v13, LW0/o$b;

    invoke-direct {v13, v0}, LW0/o$b;-><init>(LW0/o;)V

    iput-object v13, v0, LW0/o;->o:LW0/o$b;

    .line 23
    new-instance v13, LJ4/L0;

    invoke-direct {v13, v0}, LJ4/L0;-><init>(Ljava/lang/Object;)V

    iput-object v13, v0, LW0/o;->p:LJ4/L0;

    .line 24
    array-length v13, v1

    if-eq v13, v10, :cond_1

    array-length v13, v1

    if-ne v13, v11, :cond_0

    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 26
    const-string v1, "The color space\'s primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ"

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    cmpl-float v13, v6, v7

    if-gez v13, :cond_10

    .line 28
    new-array v13, v10, [F

    .line 29
    array-length v14, v1

    if-ne v14, v11, :cond_2

    .line 30
    aget v14, v1, v9

    aget v15, v1, v12

    add-float v22, v14, v15

    aget v23, v1, v18

    add-float v22, v22, v23

    div-float v14, v14, v22

    .line 31
    aput v14, v13, v9

    div-float v15, v15, v22

    .line 32
    aput v15, v13, v12

    .line 33
    aget v14, v1, v19

    aget v15, v1, v20

    add-float v22, v14, v15

    aget v23, v1, v21

    add-float v22, v22, v23

    div-float v14, v14, v22

    .line 34
    aput v14, v13, v18

    div-float v15, v15, v22

    .line 35
    aput v15, v13, v19

    .line 36
    aget v14, v1, v10

    aget v15, v1, v17

    add-float v22, v14, v15

    aget v1, v1, v16

    add-float v22, v22, v1

    div-float v14, v14, v22

    .line 37
    aput v14, v13, v20

    div-float v15, v15, v22

    .line 38
    aput v15, v13, v21

    goto :goto_1

    .line 39
    :cond_2
    invoke-static {v1, v9, v13, v9, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 40
    :goto_1
    iput-object v13, v0, LW0/o;->h:[F

    if-nez v3, :cond_3

    .line 41
    aget v3, v13, v9

    .line 42
    aget v14, v13, v12

    .line 43
    aget v15, v13, v18

    .line 44
    aget v22, v13, v19

    .line 45
    aget v23, v13, v20

    .line 46
    aget v24, v13, v21

    const/high16 p1, 0x3f800000    # 1.0f

    int-to-float v1, v12

    sub-float v25, v1, v3

    div-float v25, v25, v14

    sub-float v26, v1, v15

    div-float v26, v26, v22

    sub-float v27, v1, v23

    div-float v27, v27, v24

    move/from16 v28, v9

    .line 47
    iget v9, v2, LW0/q;->a:F

    sub-float/2addr v1, v9

    move/from16 v29, v12

    iget v12, v2, LW0/q;->b:F

    div-float/2addr v1, v12

    div-float v30, v3, v14

    div-float v31, v15, v22

    div-float v32, v23, v24

    div-float/2addr v9, v12

    sub-float v1, v1, v25

    sub-float v31, v31, v30

    mul-float v1, v1, v31

    sub-float v9, v9, v30

    sub-float v26, v26, v25

    mul-float v12, v9, v26

    sub-float/2addr v1, v12

    sub-float v27, v27, v25

    mul-float v27, v27, v31

    sub-float v32, v32, v30

    mul-float v26, v26, v32

    sub-float v27, v27, v26

    div-float v1, v1, v27

    mul-float v32, v32, v1

    sub-float v9, v9, v32

    div-float v9, v9, v31

    sub-float v12, p1, v9

    sub-float/2addr v12, v1

    div-float v25, v12, v14

    div-float v26, v9, v22

    div-float v27, v1, v24

    mul-float v30, v25, v3

    sub-float v3, p1, v3

    sub-float/2addr v3, v14

    mul-float v3, v3, v25

    mul-float v14, v26, v15

    sub-float v15, p1, v15

    sub-float v15, v15, v22

    mul-float v15, v15, v26

    mul-float v22, v27, v23

    sub-float v23, p1, v23

    sub-float v23, v23, v24

    mul-float v23, v23, v27

    .line 48
    new-array v11, v11, [F

    aput v30, v11, v28

    aput v12, v11, v29

    aput v3, v11, v18

    aput v14, v11, v19

    aput v9, v11, v20

    aput v15, v11, v21

    aput v22, v11, v10

    aput v1, v11, v17

    aput v23, v11, v16

    .line 49
    iput-object v11, v0, LW0/o;->i:[F

    goto :goto_2

    :cond_3
    move/from16 v28, v9

    move/from16 v29, v12

    const/high16 p1, 0x3f800000    # 1.0f

    .line 50
    array-length v1, v3

    if-ne v1, v11, :cond_f

    .line 51
    iput-object v3, v0, LW0/o;->i:[F

    .line 52
    :goto_2
    iget-object v1, v0, LW0/o;->i:[F

    invoke-static {v1}, LW0/d;->e([F)[F

    move-result-object v1

    iput-object v1, v0, LW0/o;->j:[F

    .line 53
    invoke-static {v13}, LW0/o$a;->a([F)F

    move-result v1

    .line 54
    sget-object v3, LW0/e;->a:[F

    .line 55
    sget-object v3, LW0/e;->b:[F

    .line 56
    invoke-static {v3}, LW0/o$a;->a([F)F

    move-result v3

    div-float/2addr v1, v3

    const v3, 0x3f666666    # 0.9f

    cmpl-float v1, v1, v3

    if-lez v1, :cond_6

    .line 57
    sget-object v1, LW0/e;->a:[F

    .line 58
    aget v9, v13, v28

    aget v11, v1, v28

    sub-float/2addr v9, v11

    .line 59
    aget v12, v13, v29

    aget v14, v1, v29

    sub-float/2addr v12, v14

    .line 60
    aget v15, v13, v18

    aget v16, v1, v18

    sub-float v15, v15, v16

    .line 61
    aget v17, v13, v19

    aget v22, v1, v19

    sub-float v17, v17, v22

    .line 62
    aget v23, v13, v20

    aget v24, v1, v20

    sub-float v23, v23, v24

    .line 63
    aget v25, v13, v21

    aget v1, v1, v21

    sub-float v25, v25, v1

    const/16 p2, 0x0

    new-array v3, v10, [F

    aput v9, v3, v28

    aput v12, v3, v29

    aput v15, v3, v18

    aput v17, v3, v19

    aput v23, v3, v20

    aput v25, v3, v21

    .line 64
    aget v9, v3, v28

    aget v12, v3, v29

    sub-float v15, v11, v24

    sub-float v17, v14, v1

    mul-float v17, v17, v9

    mul-float/2addr v15, v12

    sub-float v17, v17, v15

    cmpg-float v15, v17, p2

    if-ltz v15, :cond_7

    sub-float v15, v11, v16

    sub-float v17, v14, v22

    mul-float/2addr v15, v12

    mul-float v17, v17, v9

    sub-float v15, v15, v17

    cmpg-float v9, v15, p2

    if-gez v9, :cond_4

    goto :goto_3

    .line 65
    :cond_4
    aget v9, v3, v18

    aget v12, v3, v19

    sub-float v15, v16, v11

    sub-float v17, v22, v14

    mul-float v17, v17, v9

    mul-float/2addr v15, v12

    sub-float v17, v17, v15

    cmpg-float v15, v17, p2

    if-ltz v15, :cond_7

    sub-float v15, v16, v24

    sub-float v17, v22, v1

    mul-float/2addr v15, v12

    mul-float v17, v17, v9

    sub-float v15, v15, v17

    cmpg-float v9, v15, p2

    if-gez v9, :cond_5

    goto :goto_3

    .line 66
    :cond_5
    aget v9, v3, v20

    aget v3, v3, v21

    sub-float v12, v24, v16

    sub-float v15, v1, v22

    mul-float/2addr v15, v9

    mul-float/2addr v12, v3

    sub-float/2addr v15, v12

    cmpg-float v12, v15, p2

    if-ltz v12, :cond_7

    sub-float v24, v24, v11

    sub-float/2addr v1, v14

    mul-float v24, v24, v3

    mul-float/2addr v1, v9

    sub-float v24, v24, v1

    cmpg-float v1, v24, p2

    if-ltz v1, :cond_7

    goto :goto_4

    :cond_6
    const/16 p2, 0x0

    :cond_7
    :goto_3
    cmpg-float v1, v6, p2

    :goto_4
    if-nez v8, :cond_8

    goto/16 :goto_8

    .line 67
    :cond_8
    sget-object v1, LW0/e;->a:[F

    if-ne v13, v1, :cond_9

    goto :goto_6

    :cond_9
    move/from16 v3, v28

    :goto_5
    if-ge v3, v10, :cond_b

    .line 68
    aget v8, v13, v3

    aget v9, v1, v3

    invoke-static {v8, v9}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-eqz v8, :cond_a

    aget v8, v13, v3

    aget v9, v1, v3

    sub-float/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v8

    const v9, 0x3a83126f    # 0.001f

    cmpl-float v8, v8, v9

    if-lez v8, :cond_a

    goto :goto_9

    :cond_a
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    .line 69
    :cond_b
    :goto_6
    sget-object v1, LW0/j;->d:LW0/q;

    invoke-static {v2, v1}, LW0/d;->c(LW0/q;LW0/q;)Z

    move-result v1

    if-nez v1, :cond_c

    goto :goto_9

    :cond_c
    cmpg-float v1, v6, p2

    if-nez v1, :cond_e

    cmpg-float v1, v7, p1

    if-nez v1, :cond_e

    .line 70
    sget-object v1, LW0/e;->a:[F

    .line 71
    sget-object v1, LW0/e;->e:LW0/o;

    const-wide/16 v2, 0x0

    :goto_7
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    cmpg-double v6, v2, v6

    if-gtz v6, :cond_d

    .line 72
    iget-object v6, v1, LW0/o;->k:LW0/i;

    .line 73
    invoke-interface {v4, v2, v3}, LW0/i;->h(D)D

    move-result-wide v7

    .line 74
    invoke-interface {v6, v2, v3}, LW0/i;->h(D)D

    move-result-wide v9

    sub-double/2addr v7, v9

    .line 75
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    move-result-wide v6

    const-wide v8, 0x3f50624dd2f1a9fcL    # 0.001

    cmpg-double v6, v6, v8

    if-gtz v6, :cond_e

    .line 76
    iget-object v6, v1, LW0/o;->n:LW0/i;

    .line 77
    invoke-interface {v5, v2, v3}, LW0/i;->h(D)D

    move-result-wide v10

    .line 78
    invoke-interface {v6, v2, v3}, LW0/i;->h(D)D

    move-result-wide v6

    sub-double/2addr v10, v6

    .line 79
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(D)D

    move-result-wide v6

    cmpg-double v6, v6, v8

    if-gtz v6, :cond_e

    const-wide v6, 0x3f70101010101010L    # 0.00392156862745098

    add-double/2addr v2, v6

    goto :goto_7

    :cond_d
    :goto_8
    move/from16 v9, v29

    goto :goto_a

    :cond_e
    :goto_9
    move/from16 v9, v28

    .line 80
    :goto_a
    iput-boolean v9, v0, LW0/o;->q:Z

    return-void

    .line 81
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Transform must have 9 entries! Has "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length v2, v3

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 84
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 85
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid range: min="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, ", max="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, "; min must be strictly < max"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 86
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a([F)[F
    .locals 3

    .line 1
    iget-object v0, p0, LW0/o;->j:[F

    .line 2
    .line 3
    invoke-static {v0, p1}, LW0/d;->g([F[F)[F

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x3

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    aget v1, p1, v0

    .line 13
    .line 14
    float-to-double v1, v1

    .line 15
    iget-object p0, p0, LW0/o;->m:LJ4/K0;

    .line 16
    .line 17
    invoke-virtual {p0, v1, v2}, LJ4/K0;->h(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    double-to-float v1, v1

    .line 22
    aput v1, p1, v0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    aget v1, p1, v0

    .line 26
    .line 27
    float-to-double v1, v1

    .line 28
    invoke-virtual {p0, v1, v2}, LJ4/K0;->h(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    double-to-float v1, v1

    .line 33
    aput v1, p1, v0

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    aget v1, p1, v0

    .line 37
    .line 38
    float-to-double v1, v1

    .line 39
    invoke-virtual {p0, v1, v2}, LJ4/K0;->h(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    double-to-float p0, v1

    .line 44
    aput p0, p1, v0

    .line 45
    .line 46
    return-object p1
.end method

.method public final b(I)F
    .locals 0

    .line 1
    iget p0, p0, LW0/o;->f:F

    .line 2
    .line 3
    return p0
.end method

.method public final c(I)F
    .locals 0

    .line 1
    iget p0, p0, LW0/o;->e:F

    .line 2
    .line 3
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LW0/o;->q:Z

    .line 2
    .line 3
    return p0
.end method

.method public final e(FFF)J
    .locals 3

    .line 1
    float-to-double v0, p1

    .line 2
    iget-object p1, p0, LW0/o;->p:LJ4/L0;

    .line 3
    .line 4
    invoke-virtual {p1, v0, v1}, LJ4/L0;->h(D)D

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    double-to-float v0, v0

    .line 9
    float-to-double v1, p2

    .line 10
    invoke-virtual {p1, v1, v2}, LJ4/L0;->h(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    double-to-float p2, v1

    .line 15
    float-to-double v1, p3

    .line 16
    invoke-virtual {p1, v1, v2}, LJ4/L0;->h(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    double-to-float p1, v1

    .line 21
    iget-object p0, p0, LW0/o;->i:[F

    .line 22
    .line 23
    array-length p3, p0

    .line 24
    const/16 v1, 0x9

    .line 25
    .line 26
    if-ge p3, v1, :cond_0

    .line 27
    .line 28
    const-wide/16 p0, 0x0

    .line 29
    .line 30
    return-wide p0

    .line 31
    :cond_0
    const/4 p3, 0x0

    .line 32
    aget p3, p0, p3

    .line 33
    .line 34
    mul-float/2addr p3, v0

    .line 35
    const/4 v1, 0x3

    .line 36
    aget v1, p0, v1

    .line 37
    .line 38
    mul-float/2addr v1, p2

    .line 39
    add-float/2addr v1, p3

    .line 40
    const/4 p3, 0x6

    .line 41
    aget p3, p0, p3

    .line 42
    .line 43
    mul-float/2addr p3, p1

    .line 44
    add-float/2addr p3, v1

    .line 45
    const/4 v1, 0x1

    .line 46
    aget v1, p0, v1

    .line 47
    .line 48
    mul-float/2addr v1, v0

    .line 49
    const/4 v0, 0x4

    .line 50
    aget v0, p0, v0

    .line 51
    .line 52
    mul-float/2addr v0, p2

    .line 53
    add-float/2addr v0, v1

    .line 54
    const/4 p2, 0x7

    .line 55
    aget p0, p0, p2

    .line 56
    .line 57
    mul-float/2addr p0, p1

    .line 58
    add-float/2addr p0, v0

    .line 59
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    int-to-long p1, p1

    .line 64
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    int-to-long v0, p0

    .line 69
    const/16 p0, 0x20

    .line 70
    .line 71
    shl-long p0, p1, p0

    .line 72
    .line 73
    const-wide p2, 0xffffffffL

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    and-long/2addr p2, v0

    .line 79
    or-long/2addr p0, p2

    .line 80
    return-wide p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_a

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-class v3, LW0/o;

    .line 13
    .line 14
    if-eq v3, v2, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-super {p0, p1}, LW0/c;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_2

    .line 22
    .line 23
    return v1

    .line 24
    :cond_2
    check-cast p1, LW0/o;

    .line 25
    .line 26
    iget v2, p1, LW0/o;->e:F

    .line 27
    .line 28
    iget v3, p0, LW0/o;->e:F

    .line 29
    .line 30
    invoke-static {v2, v3}, Ljava/lang/Float;->compare(FF)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    return v1

    .line 37
    :cond_3
    iget v2, p1, LW0/o;->f:F

    .line 38
    .line 39
    iget v3, p0, LW0/o;->f:F

    .line 40
    .line 41
    invoke-static {v2, v3}, Ljava/lang/Float;->compare(FF)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_4

    .line 46
    .line 47
    return v1

    .line 48
    :cond_4
    iget-object v2, p0, LW0/o;->d:LW0/q;

    .line 49
    .line 50
    iget-object v3, p1, LW0/o;->d:LW0/q;

    .line 51
    .line 52
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-nez v2, :cond_5

    .line 57
    .line 58
    return v1

    .line 59
    :cond_5
    iget-object v2, p0, LW0/o;->h:[F

    .line 60
    .line 61
    iget-object v3, p1, LW0/o;->h:[F

    .line 62
    .line 63
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([F[F)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_6

    .line 68
    .line 69
    return v1

    .line 70
    :cond_6
    iget-object v2, p1, LW0/o;->g:LW0/p;

    .line 71
    .line 72
    iget-object v3, p0, LW0/o;->g:LW0/p;

    .line 73
    .line 74
    if-eqz v3, :cond_7

    .line 75
    .line 76
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    return p0

    .line 81
    :cond_7
    if-nez v2, :cond_8

    .line 82
    .line 83
    return v0

    .line 84
    :cond_8
    iget-object v0, p0, LW0/o;->k:LW0/i;

    .line 85
    .line 86
    iget-object v2, p1, LW0/o;->k:LW0/i;

    .line 87
    .line 88
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_9

    .line 93
    .line 94
    return v1

    .line 95
    :cond_9
    iget-object p0, p0, LW0/o;->n:LW0/i;

    .line 96
    .line 97
    iget-object p1, p1, LW0/o;->n:LW0/i;

    .line 98
    .line 99
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    return p0

    .line 104
    :cond_a
    :goto_0
    return v1
.end method

.method public final f([F)[F
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x3

    .line 3
    if-ge v0, v1, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    aget v1, p1, v0

    .line 8
    .line 9
    float-to-double v1, v1

    .line 10
    iget-object v3, p0, LW0/o;->p:LJ4/L0;

    .line 11
    .line 12
    invoke-virtual {v3, v1, v2}, LJ4/L0;->h(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    double-to-float v1, v1

    .line 17
    aput v1, p1, v0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    aget v1, p1, v0

    .line 21
    .line 22
    float-to-double v1, v1

    .line 23
    invoke-virtual {v3, v1, v2}, LJ4/L0;->h(D)D

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    double-to-float v1, v1

    .line 28
    aput v1, p1, v0

    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    aget v1, p1, v0

    .line 32
    .line 33
    float-to-double v1, v1

    .line 34
    invoke-virtual {v3, v1, v2}, LJ4/L0;->h(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    double-to-float v1, v1

    .line 39
    aput v1, p1, v0

    .line 40
    .line 41
    iget-object p0, p0, LW0/o;->i:[F

    .line 42
    .line 43
    invoke-static {p0, p1}, LW0/d;->g([F[F)[F

    .line 44
    .line 45
    .line 46
    return-object p1
.end method

.method public final g(FFF)F
    .locals 3

    .line 1
    float-to-double v0, p1

    .line 2
    iget-object p1, p0, LW0/o;->p:LJ4/L0;

    .line 3
    .line 4
    invoke-virtual {p1, v0, v1}, LJ4/L0;->h(D)D

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    double-to-float v0, v0

    .line 9
    float-to-double v1, p2

    .line 10
    invoke-virtual {p1, v1, v2}, LJ4/L0;->h(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    double-to-float p2, v1

    .line 15
    float-to-double v1, p3

    .line 16
    invoke-virtual {p1, v1, v2}, LJ4/L0;->h(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    double-to-float p1, v1

    .line 21
    iget-object p0, p0, LW0/o;->i:[F

    .line 22
    .line 23
    const/4 p3, 0x2

    .line 24
    aget p3, p0, p3

    .line 25
    .line 26
    mul-float/2addr p3, v0

    .line 27
    const/4 v0, 0x5

    .line 28
    aget v0, p0, v0

    .line 29
    .line 30
    mul-float/2addr v0, p2

    .line 31
    add-float/2addr v0, p3

    .line 32
    const/16 p2, 0x8

    .line 33
    .line 34
    aget p0, p0, p2

    .line 35
    .line 36
    mul-float/2addr p0, p1

    .line 37
    add-float/2addr p0, v0

    .line 38
    return p0
.end method

.method public final h(FFFFLW0/c;)J
    .locals 4

    .line 1
    iget-object v0, p0, LW0/o;->j:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v1, v0, v1

    .line 5
    .line 6
    mul-float/2addr v1, p1

    .line 7
    const/4 v2, 0x3

    .line 8
    aget v2, v0, v2

    .line 9
    .line 10
    mul-float/2addr v2, p2

    .line 11
    add-float/2addr v2, v1

    .line 12
    const/4 v1, 0x6

    .line 13
    aget v1, v0, v1

    .line 14
    .line 15
    mul-float/2addr v1, p3

    .line 16
    add-float/2addr v1, v2

    .line 17
    const/4 v2, 0x1

    .line 18
    aget v2, v0, v2

    .line 19
    .line 20
    mul-float/2addr v2, p1

    .line 21
    const/4 v3, 0x4

    .line 22
    aget v3, v0, v3

    .line 23
    .line 24
    mul-float/2addr v3, p2

    .line 25
    add-float/2addr v3, v2

    .line 26
    const/4 v2, 0x7

    .line 27
    aget v2, v0, v2

    .line 28
    .line 29
    mul-float/2addr v2, p3

    .line 30
    add-float/2addr v2, v3

    .line 31
    const/4 v3, 0x2

    .line 32
    aget v3, v0, v3

    .line 33
    .line 34
    mul-float/2addr v3, p1

    .line 35
    const/4 p1, 0x5

    .line 36
    aget p1, v0, p1

    .line 37
    .line 38
    mul-float/2addr p1, p2

    .line 39
    add-float/2addr p1, v3

    .line 40
    const/16 p2, 0x8

    .line 41
    .line 42
    aget p2, v0, p2

    .line 43
    .line 44
    mul-float/2addr p2, p3

    .line 45
    add-float/2addr p2, p1

    .line 46
    float-to-double v0, v1

    .line 47
    iget-object p0, p0, LW0/o;->m:LJ4/K0;

    .line 48
    .line 49
    invoke-virtual {p0, v0, v1}, LJ4/K0;->h(D)D

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    double-to-float p1, v0

    .line 54
    float-to-double v0, v2

    .line 55
    invoke-virtual {p0, v0, v1}, LJ4/K0;->h(D)D

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    double-to-float p3, v0

    .line 60
    float-to-double v0, p2

    .line 61
    invoke-virtual {p0, v0, v1}, LJ4/K0;->h(D)D

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    double-to-float p0, v0

    .line 66
    invoke-static {p1, p3, p0, p4, p5}, LF3/m;->b(FFFFLW0/c;)J

    .line 67
    .line 68
    .line 69
    move-result-wide p0

    .line 70
    return-wide p0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    invoke-super {p0}, LW0/c;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-object v1, p0, LW0/o;->d:LW0/q;

    .line 8
    .line 9
    invoke-virtual {v1}, LW0/q;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v0

    .line 14
    mul-int/lit8 v1, v1, 0x1f

    .line 15
    .line 16
    iget-object v0, p0, LW0/o;->h:[F

    .line 17
    .line 18
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([F)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    add-int/2addr v0, v1

    .line 23
    mul-int/lit8 v0, v0, 0x1f

    .line 24
    .line 25
    iget v1, p0, LW0/o;->e:F

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    cmpg-float v3, v1, v2

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    move v1, v4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    :goto_0
    add-int/2addr v0, v1

    .line 40
    mul-int/lit8 v0, v0, 0x1f

    .line 41
    .line 42
    iget v1, p0, LW0/o;->f:F

    .line 43
    .line 44
    cmpg-float v2, v1, v2

    .line 45
    .line 46
    if-nez v2, :cond_1

    .line 47
    .line 48
    move v1, v4

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    :goto_1
    add-int/2addr v0, v1

    .line 55
    mul-int/lit8 v0, v0, 0x1f

    .line 56
    .line 57
    iget-object v1, p0, LW0/o;->g:LW0/p;

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v1}, LW0/p;->hashCode()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    :cond_2
    add-int/2addr v0, v4

    .line 66
    if-nez v1, :cond_3

    .line 67
    .line 68
    mul-int/lit8 v0, v0, 0x1f

    .line 69
    .line 70
    iget-object v1, p0, LW0/o;->k:LW0/i;

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v1, v0

    .line 77
    mul-int/lit8 v1, v1, 0x1f

    .line 78
    .line 79
    iget-object p0, p0, LW0/o;->n:LW0/i;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    add-int/2addr p0, v1

    .line 86
    return p0

    .line 87
    :cond_3
    return v0
.end method
