.class public final Lbc/l;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final H:LW8/c;


# instance fields
.field public final A:F

.field public final B:F

.field public final C:F

.field public final D:Lbc/z;

.field public final E:F

.field public final F:F

.field public final G:F

.field public final a:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "LW8/c;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "LW8/b;",
            ">;"
        }
    .end annotation
.end field

.field public final b:F

.field public final c:F

.field public final d:Z

.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:F

.field public final j:F

.field public final k:F

.field public final l:F

.field public final m:Z

.field public final n:F

.field public final o:F

.field public final p:F

.field public final q:F

.field public final r:F

.field public final s:F

.field public final t:F

.field public final u:F

.field public final v:F

.field public final w:F

.field public final x:Z

.field public final y:F

.field public final z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LW8/c;->a:LW8/c;

    .line 2
    .line 3
    sput-object v0, Lbc/l;->H:LW8/c;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lbc/l;Loi/q;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;Lbc/z;II)V
    .locals 51

    move-object/from16 v0, p1

    move/from16 v1, p13

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const v3, 0x40124925

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    const v4, 0x40155555

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    const v5, 0x3fe38e39

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    const v6, 0x3e4ccccd    # 0.2f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    const v7, 0x3f4ccccd    # 0.8f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    const v8, 0x3f333333    # 0.7f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    and-int/lit8 v9, v1, 0x4

    if-eqz v9, :cond_0

    const/4 v9, 0x0

    goto :goto_0

    :cond_0
    move-object/from16 v9, p3

    :goto_0
    and-int/lit8 v11, v1, 0x8

    if-eqz v11, :cond_1

    const/4 v11, 0x0

    goto :goto_1

    :cond_1
    move-object/from16 v11, p4

    :goto_1
    and-int/lit8 v12, v1, 0x10

    if-eqz v12, :cond_2

    const/4 v12, 0x0

    goto :goto_2

    :cond_2
    move-object v12, v2

    :goto_2
    and-int/lit16 v13, v1, 0x200

    if-eqz v13, :cond_3

    const/4 v3, 0x0

    :cond_3
    and-int/lit16 v13, v1, 0x400

    if-eqz v13, :cond_4

    const/4 v13, 0x0

    goto :goto_3

    :cond_4
    move-object/from16 v13, p5

    :goto_3
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_5

    const/4 v4, 0x0

    :cond_5
    and-int/lit16 v14, v1, 0x2000

    if-eqz v14, :cond_6

    const/4 v2, 0x0

    :cond_6
    const v14, 0x8000

    and-int/2addr v14, v1

    if-eqz v14, :cond_7

    const/4 v5, 0x0

    :cond_7
    const/high16 v14, 0x40000

    and-int/2addr v14, v1

    if-eqz v14, :cond_8

    const/4 v14, 0x0

    goto :goto_4

    :cond_8
    move-object/from16 v14, p6

    :goto_4
    const/high16 v15, 0x80000

    and-int/2addr v15, v1

    if-eqz v15, :cond_9

    const/4 v15, 0x0

    goto :goto_5

    :cond_9
    move-object/from16 v15, p7

    :goto_5
    const/high16 v16, 0x400000

    and-int v16, v1, v16

    if-eqz v16, :cond_a

    const/4 v10, 0x0

    goto :goto_6

    :cond_a
    move-object/from16 v10, p8

    :goto_6
    const/high16 v17, 0x800000

    and-int v17, v1, v17

    if-eqz v17, :cond_b

    const/4 v1, 0x0

    goto :goto_7

    :cond_b
    move-object/from16 v1, p9

    :goto_7
    const/high16 v17, 0x1000000

    and-int v17, p13, v17

    if-eqz v17, :cond_c

    const/4 v6, 0x0

    :cond_c
    const/high16 v17, 0x2000000

    and-int v17, p13, v17

    if-eqz v17, :cond_d

    const/4 v7, 0x0

    :cond_d
    const/high16 v17, 0x4000000

    and-int v17, p13, v17

    move-object/from16 p3, v2

    if-eqz v17, :cond_e

    const/4 v2, 0x0

    goto :goto_8

    :cond_e
    move-object/from16 v2, p10

    :goto_8
    const/high16 v17, 0x8000000

    and-int v17, p13, v17

    move-object/from16 p4, v3

    if-eqz v17, :cond_f

    const/4 v3, 0x0

    goto :goto_9

    :cond_f
    move-object/from16 v3, p11

    :goto_9
    const/high16 v17, 0x20000000

    and-int v17, p13, v17

    if-eqz v17, :cond_10

    const/16 v17, 0x0

    goto :goto_a

    :cond_10
    move-object/from16 v17, p12

    :goto_a
    and-int/lit8 v18, p14, 0x1

    if-eqz v18, :cond_11

    const/4 v8, 0x0

    :cond_11
    move-object/from16 p5, v4

    .line 1
    const-string v4, "defaults"

    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v9, :cond_12

    .line 2
    iget v4, v9, LO1/f;->a:F

    :goto_b
    move/from16 v20, v4

    goto :goto_c

    :cond_12
    iget v4, v0, Lbc/l;->b:F

    goto :goto_b

    :goto_c
    if-eqz v11, :cond_13

    .line 3
    iget v4, v11, LO1/f;->a:F

    :goto_d
    move/from16 v21, v4

    goto :goto_e

    :cond_13
    iget v4, v0, Lbc/l;->c:F

    goto :goto_d

    :goto_e
    if-eqz v12, :cond_14

    .line 4
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    :goto_f
    move/from16 v22, v4

    goto :goto_10

    :cond_14
    iget-boolean v4, v0, Lbc/l;->d:Z

    goto :goto_f

    .line 5
    :goto_10
    iget v4, v0, Lbc/l;->e:F

    .line 6
    iget v9, v0, Lbc/l;->f:F

    .line 7
    iget v11, v0, Lbc/l;->g:F

    .line 8
    iget v12, v0, Lbc/l;->h:F

    if-eqz p4, :cond_15

    .line 9
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Float;->floatValue()F

    move-result v16

    move/from16 v23, v4

    move/from16 v27, v16

    goto :goto_11

    :cond_15
    move/from16 v23, v4

    iget v4, v0, Lbc/l;->i:F

    move/from16 v27, v4

    :goto_11
    if-eqz v13, :cond_16

    .line 10
    iget v4, v13, LO1/f;->a:F

    :goto_12
    move/from16 v28, v4

    goto :goto_13

    :cond_16
    iget v4, v0, Lbc/l;->j:F

    goto :goto_12

    .line 11
    :goto_13
    iget v4, v0, Lbc/l;->k:F

    if-eqz p5, :cond_17

    .line 12
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Float;->floatValue()F

    move-result v13

    :goto_14
    move/from16 v30, v13

    goto :goto_15

    :cond_17
    iget v13, v0, Lbc/l;->l:F

    goto :goto_14

    :goto_15
    if-eqz p3, :cond_18

    .line 13
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    :goto_16
    move/from16 v31, v13

    goto :goto_17

    :cond_18
    iget-boolean v13, v0, Lbc/l;->m:Z

    goto :goto_16

    :goto_17
    if-eqz v5, :cond_19

    .line 14
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    :goto_18
    move/from16 v33, v5

    goto :goto_19

    :cond_19
    iget v5, v0, Lbc/l;->o:F

    goto :goto_18

    .line 15
    :goto_19
    iget v5, v0, Lbc/l;->p:F

    .line 16
    iget v13, v0, Lbc/l;->q:F

    move/from16 v29, v4

    .line 17
    iget v4, v0, Lbc/l;->n:F

    if-eqz v14, :cond_1a

    .line 18
    iget v14, v14, LO1/f;->a:F

    :goto_1a
    move/from16 v36, v14

    goto :goto_1b

    :cond_1a
    iget v14, v0, Lbc/l;->r:F

    goto :goto_1a

    :goto_1b
    if-eqz v15, :cond_1b

    .line 19
    iget v14, v15, LO1/f;->a:F

    :goto_1c
    move/from16 v37, v14

    goto :goto_1d

    :cond_1b
    iget v14, v0, Lbc/l;->s:F

    goto :goto_1c

    .line 20
    :goto_1d
    iget v14, v0, Lbc/l;->t:F

    .line 21
    iget v15, v0, Lbc/l;->u:F

    if-eqz v10, :cond_1c

    .line 22
    iget v10, v10, LO1/f;->a:F

    :goto_1e
    move/from16 v40, v10

    goto :goto_1f

    :cond_1c
    iget v10, v0, Lbc/l;->v:F

    goto :goto_1e

    :goto_1f
    if-eqz v1, :cond_1d

    .line 23
    iget v1, v1, LO1/f;->a:F

    :goto_20
    move/from16 v41, v1

    goto :goto_21

    :cond_1d
    iget v1, v0, Lbc/l;->w:F

    goto :goto_20

    :goto_21
    if-eqz v6, :cond_1e

    .line 24
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v1

    :goto_22
    move/from16 v42, v1

    goto :goto_23

    :cond_1e
    iget v1, v0, Lbc/l;->y:F

    goto :goto_22

    :goto_23
    if-eqz v7, :cond_1f

    .line 25
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v1

    :goto_24
    move/from16 v43, v1

    goto :goto_25

    :cond_1f
    iget v1, v0, Lbc/l;->z:F

    goto :goto_24

    :goto_25
    if-eqz v2, :cond_20

    .line 26
    iget v1, v2, LO1/f;->a:F

    :goto_26
    move/from16 v44, v1

    goto :goto_27

    :cond_20
    iget v1, v0, Lbc/l;->A:F

    goto :goto_26

    :goto_27
    if-eqz v3, :cond_21

    .line 27
    iget v1, v3, LO1/f;->a:F

    :goto_28
    move/from16 v45, v1

    goto :goto_29

    :cond_21
    iget v1, v0, Lbc/l;->B:F

    goto :goto_28

    .line 28
    :goto_29
    iget v1, v0, Lbc/l;->C:F

    if-nez v17, :cond_22

    .line 29
    iget-object v2, v0, Lbc/l;->D:Lbc/z;

    move-object/from16 v47, v2

    goto :goto_2a

    :cond_22
    move-object/from16 v47, v17

    .line 30
    :goto_2a
    iget v2, v0, Lbc/l;->E:F

    .line 31
    iget v3, v0, Lbc/l;->F:F

    if-eqz v8, :cond_23

    .line 32
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    move-result v0

    :goto_2b
    move-object/from16 v18, p0

    move-object/from16 v19, p2

    move/from16 v50, v0

    move/from16 v46, v1

    move/from16 v48, v2

    move/from16 v49, v3

    move/from16 v32, v4

    move/from16 v34, v5

    move/from16 v24, v9

    move/from16 v25, v11

    move/from16 v26, v12

    move/from16 v35, v13

    move/from16 v38, v14

    move/from16 v39, v15

    goto :goto_2c

    :cond_23
    iget v0, v0, Lbc/l;->G:F

    goto :goto_2b

    .line 33
    :goto_2c
    invoke-direct/range {v18 .. v50}, Lbc/l;-><init>(Loi/q;FFZFFFFFFFFZFFFFFFFFFFFFFFFLbc/z;FFF)V

    return-void
.end method

.method public constructor <init>(Loi/q;FFZFFFFFFFFZFFFFFFFFFFFFFFFLbc/z;FFF)V
    .locals 3

    move-object/from16 v0, p29

    .line 34
    invoke-static/range {p18 .. p18}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    .line 35
    const-string v2, "gridSpec"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "shelfRowConfig"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    iput-object p1, p0, Lbc/l;->a:Loi/q;

    .line 38
    iput p2, p0, Lbc/l;->b:F

    .line 39
    iput p3, p0, Lbc/l;->c:F

    .line 40
    iput-boolean p4, p0, Lbc/l;->d:Z

    .line 41
    iput p5, p0, Lbc/l;->e:F

    .line 42
    iput p6, p0, Lbc/l;->f:F

    .line 43
    iput p7, p0, Lbc/l;->g:F

    .line 44
    iput p8, p0, Lbc/l;->h:F

    .line 45
    iput p9, p0, Lbc/l;->i:F

    .line 46
    iput p10, p0, Lbc/l;->j:F

    .line 47
    iput p11, p0, Lbc/l;->k:F

    .line 48
    iput p12, p0, Lbc/l;->l:F

    move/from16 p1, p13

    .line 49
    iput-boolean p1, p0, Lbc/l;->m:Z

    move/from16 p1, p14

    .line 50
    iput p1, p0, Lbc/l;->n:F

    move/from16 p1, p15

    .line 51
    iput p1, p0, Lbc/l;->o:F

    move/from16 p1, p16

    .line 52
    iput p1, p0, Lbc/l;->p:F

    move/from16 p1, p17

    .line 53
    iput p1, p0, Lbc/l;->q:F

    move/from16 p1, p18

    .line 54
    iput p1, p0, Lbc/l;->r:F

    move/from16 p1, p19

    .line 55
    iput p1, p0, Lbc/l;->s:F

    move/from16 p1, p20

    .line 56
    iput p1, p0, Lbc/l;->t:F

    move/from16 p1, p21

    .line 57
    iput p1, p0, Lbc/l;->u:F

    move/from16 p1, p22

    .line 58
    iput p1, p0, Lbc/l;->v:F

    move/from16 p1, p23

    .line 59
    iput p1, p0, Lbc/l;->w:F

    .line 60
    iput-boolean v1, p0, Lbc/l;->x:Z

    move/from16 p1, p24

    .line 61
    iput p1, p0, Lbc/l;->y:F

    move/from16 p1, p25

    .line 62
    iput p1, p0, Lbc/l;->z:F

    move/from16 p1, p26

    .line 63
    iput p1, p0, Lbc/l;->A:F

    move/from16 p1, p27

    .line 64
    iput p1, p0, Lbc/l;->B:F

    move/from16 p1, p28

    .line 65
    iput p1, p0, Lbc/l;->C:F

    .line 66
    iput-object v0, p0, Lbc/l;->D:Lbc/z;

    move/from16 p1, p30

    .line 67
    iput p1, p0, Lbc/l;->E:F

    move/from16 p1, p31

    .line 68
    iput p1, p0, Lbc/l;->F:F

    move/from16 p1, p32

    .line 69
    iput p1, p0, Lbc/l;->G:F

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lbc/l;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lbc/l;

    .line 12
    .line 13
    iget-object v0, p1, Lbc/l;->a:Loi/q;

    .line 14
    .line 15
    iget-object v1, p0, Lbc/l;->a:Loi/q;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_2
    iget v0, p0, Lbc/l;->b:F

    .line 26
    .line 27
    iget v1, p1, Lbc/l;->b:F

    .line 28
    .line 29
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_3
    iget v0, p0, Lbc/l;->c:F

    .line 38
    .line 39
    iget v1, p1, Lbc/l;->c:F

    .line 40
    .line 41
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_4

    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_4
    iget-boolean v0, p0, Lbc/l;->d:Z

    .line 50
    .line 51
    iget-boolean v1, p1, Lbc/l;->d:Z

    .line 52
    .line 53
    if-eq v0, v1, :cond_5

    .line 54
    .line 55
    goto/16 :goto_0

    .line 56
    .line 57
    :cond_5
    iget v0, p0, Lbc/l;->e:F

    .line 58
    .line 59
    iget v1, p1, Lbc/l;->e:F

    .line 60
    .line 61
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_6

    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :cond_6
    iget v0, p0, Lbc/l;->f:F

    .line 70
    .line 71
    iget v1, p1, Lbc/l;->f:F

    .line 72
    .line 73
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_7

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_7
    iget v0, p0, Lbc/l;->g:F

    .line 82
    .line 83
    iget v1, p1, Lbc/l;->g:F

    .line 84
    .line 85
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_8

    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_8
    iget v0, p0, Lbc/l;->h:F

    .line 94
    .line 95
    iget v1, p1, Lbc/l;->h:F

    .line 96
    .line 97
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_9

    .line 102
    .line 103
    goto/16 :goto_0

    .line 104
    .line 105
    :cond_9
    iget v0, p0, Lbc/l;->i:F

    .line 106
    .line 107
    iget v1, p1, Lbc/l;->i:F

    .line 108
    .line 109
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_a

    .line 114
    .line 115
    goto/16 :goto_0

    .line 116
    .line 117
    :cond_a
    iget v0, p0, Lbc/l;->j:F

    .line 118
    .line 119
    iget v1, p1, Lbc/l;->j:F

    .line 120
    .line 121
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_b

    .line 126
    .line 127
    goto/16 :goto_0

    .line 128
    .line 129
    :cond_b
    iget v0, p0, Lbc/l;->k:F

    .line 130
    .line 131
    iget v1, p1, Lbc/l;->k:F

    .line 132
    .line 133
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_c

    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :cond_c
    iget v0, p0, Lbc/l;->l:F

    .line 142
    .line 143
    iget v1, p1, Lbc/l;->l:F

    .line 144
    .line 145
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_d

    .line 150
    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :cond_d
    iget-boolean v0, p0, Lbc/l;->m:Z

    .line 154
    .line 155
    iget-boolean v1, p1, Lbc/l;->m:Z

    .line 156
    .line 157
    if-eq v0, v1, :cond_e

    .line 158
    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_e
    iget v0, p0, Lbc/l;->n:F

    .line 162
    .line 163
    iget v1, p1, Lbc/l;->n:F

    .line 164
    .line 165
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-nez v0, :cond_f

    .line 170
    .line 171
    goto/16 :goto_0

    .line 172
    .line 173
    :cond_f
    iget v0, p0, Lbc/l;->o:F

    .line 174
    .line 175
    iget v1, p1, Lbc/l;->o:F

    .line 176
    .line 177
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-eqz v0, :cond_10

    .line 182
    .line 183
    goto/16 :goto_0

    .line 184
    .line 185
    :cond_10
    iget v0, p0, Lbc/l;->p:F

    .line 186
    .line 187
    iget v1, p1, Lbc/l;->p:F

    .line 188
    .line 189
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-eqz v0, :cond_11

    .line 194
    .line 195
    goto/16 :goto_0

    .line 196
    .line 197
    :cond_11
    iget v0, p0, Lbc/l;->q:F

    .line 198
    .line 199
    iget v1, p1, Lbc/l;->q:F

    .line 200
    .line 201
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_12

    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_12
    iget v0, p0, Lbc/l;->r:F

    .line 210
    .line 211
    iget v1, p1, Lbc/l;->r:F

    .line 212
    .line 213
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-nez v0, :cond_13

    .line 218
    .line 219
    goto/16 :goto_0

    .line 220
    .line 221
    :cond_13
    iget v0, p0, Lbc/l;->s:F

    .line 222
    .line 223
    iget v1, p1, Lbc/l;->s:F

    .line 224
    .line 225
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-nez v0, :cond_14

    .line 230
    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :cond_14
    iget v0, p0, Lbc/l;->t:F

    .line 234
    .line 235
    iget v1, p1, Lbc/l;->t:F

    .line 236
    .line 237
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-nez v0, :cond_15

    .line 242
    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :cond_15
    iget v0, p0, Lbc/l;->u:F

    .line 246
    .line 247
    iget v1, p1, Lbc/l;->u:F

    .line 248
    .line 249
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-nez v0, :cond_16

    .line 254
    .line 255
    goto/16 :goto_0

    .line 256
    .line 257
    :cond_16
    iget v0, p0, Lbc/l;->v:F

    .line 258
    .line 259
    iget v1, p1, Lbc/l;->v:F

    .line 260
    .line 261
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-nez v0, :cond_17

    .line 266
    .line 267
    goto/16 :goto_0

    .line 268
    .line 269
    :cond_17
    iget v0, p0, Lbc/l;->w:F

    .line 270
    .line 271
    iget v1, p1, Lbc/l;->w:F

    .line 272
    .line 273
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-nez v0, :cond_18

    .line 278
    .line 279
    goto/16 :goto_0

    .line 280
    .line 281
    :cond_18
    iget-boolean v0, p0, Lbc/l;->x:Z

    .line 282
    .line 283
    iget-boolean v1, p1, Lbc/l;->x:Z

    .line 284
    .line 285
    if-eq v0, v1, :cond_19

    .line 286
    .line 287
    goto :goto_0

    .line 288
    :cond_19
    iget v0, p0, Lbc/l;->y:F

    .line 289
    .line 290
    iget v1, p1, Lbc/l;->y:F

    .line 291
    .line 292
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_1a

    .line 297
    .line 298
    goto :goto_0

    .line 299
    :cond_1a
    iget v0, p0, Lbc/l;->z:F

    .line 300
    .line 301
    iget v1, p1, Lbc/l;->z:F

    .line 302
    .line 303
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_1b

    .line 308
    .line 309
    goto :goto_0

    .line 310
    :cond_1b
    iget v0, p0, Lbc/l;->A:F

    .line 311
    .line 312
    iget v1, p1, Lbc/l;->A:F

    .line 313
    .line 314
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    if-nez v0, :cond_1c

    .line 319
    .line 320
    goto :goto_0

    .line 321
    :cond_1c
    iget v0, p0, Lbc/l;->B:F

    .line 322
    .line 323
    iget v1, p1, Lbc/l;->B:F

    .line 324
    .line 325
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-nez v0, :cond_1d

    .line 330
    .line 331
    goto :goto_0

    .line 332
    :cond_1d
    iget v0, p0, Lbc/l;->C:F

    .line 333
    .line 334
    iget v1, p1, Lbc/l;->C:F

    .line 335
    .line 336
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    if-nez v0, :cond_1e

    .line 341
    .line 342
    goto :goto_0

    .line 343
    :cond_1e
    iget-object v0, p0, Lbc/l;->D:Lbc/z;

    .line 344
    .line 345
    iget-object v1, p1, Lbc/l;->D:Lbc/z;

    .line 346
    .line 347
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-nez v0, :cond_1f

    .line 352
    .line 353
    goto :goto_0

    .line 354
    :cond_1f
    iget v0, p0, Lbc/l;->E:F

    .line 355
    .line 356
    iget v1, p1, Lbc/l;->E:F

    .line 357
    .line 358
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    if-nez v0, :cond_20

    .line 363
    .line 364
    goto :goto_0

    .line 365
    :cond_20
    iget v0, p0, Lbc/l;->F:F

    .line 366
    .line 367
    iget v1, p1, Lbc/l;->F:F

    .line 368
    .line 369
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-nez v0, :cond_21

    .line 374
    .line 375
    goto :goto_0

    .line 376
    :cond_21
    iget p0, p0, Lbc/l;->G:F

    .line 377
    .line 378
    iget p1, p1, Lbc/l;->G:F

    .line 379
    .line 380
    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 381
    .line 382
    .line 383
    move-result p0

    .line 384
    if-eqz p0, :cond_22

    .line 385
    .line 386
    :goto_0
    const/4 p0, 0x0

    .line 387
    return p0

    .line 388
    :cond_22
    :goto_1
    const/4 p0, 0x1

    .line 389
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lbc/l;->a:Loi/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lbc/l;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lbc/l;->c:F

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-boolean v2, p0, Lbc/l;->d:Z

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget v2, p0, Lbc/l;->e:F

    .line 29
    .line 30
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v2, p0, Lbc/l;->f:F

    .line 35
    .line 36
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget v2, p0, Lbc/l;->g:F

    .line 41
    .line 42
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget v2, p0, Lbc/l;->h:F

    .line 47
    .line 48
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget v2, p0, Lbc/l;->i:F

    .line 53
    .line 54
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget v2, p0, Lbc/l;->j:F

    .line 59
    .line 60
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget v2, p0, Lbc/l;->k:F

    .line 65
    .line 66
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iget v2, p0, Lbc/l;->l:F

    .line 71
    .line 72
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iget-boolean v2, p0, Lbc/l;->m:Z

    .line 77
    .line 78
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iget v2, p0, Lbc/l;->n:F

    .line 83
    .line 84
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iget v2, p0, Lbc/l;->o:F

    .line 89
    .line 90
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    iget v2, p0, Lbc/l;->p:F

    .line 95
    .line 96
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    iget v2, p0, Lbc/l;->q:F

    .line 101
    .line 102
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iget v2, p0, Lbc/l;->r:F

    .line 107
    .line 108
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    iget v2, p0, Lbc/l;->s:F

    .line 113
    .line 114
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iget v2, p0, Lbc/l;->t:F

    .line 119
    .line 120
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    iget v2, p0, Lbc/l;->u:F

    .line 125
    .line 126
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    iget v2, p0, Lbc/l;->v:F

    .line 131
    .line 132
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    iget v2, p0, Lbc/l;->w:F

    .line 137
    .line 138
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    iget-boolean v2, p0, Lbc/l;->x:Z

    .line 143
    .line 144
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iget v2, p0, Lbc/l;->y:F

    .line 149
    .line 150
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    iget v2, p0, Lbc/l;->z:F

    .line 155
    .line 156
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    iget v2, p0, Lbc/l;->A:F

    .line 161
    .line 162
    invoke-static {v2}, Ljava/lang/Float;->hashCode(F)I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    add-int/2addr v2, v0

    .line 167
    mul-int/2addr v2, v1

    .line 168
    iget v0, p0, Lbc/l;->B:F

    .line 169
    .line 170
    invoke-static {v0, v2, v1}, LF9/g;->b(FII)I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    iget v2, p0, Lbc/l;->C:F

    .line 175
    .line 176
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    iget-object v2, p0, Lbc/l;->D:Lbc/z;

    .line 181
    .line 182
    invoke-virtual {v2}, Lbc/z;->hashCode()I

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    add-int/2addr v2, v0

    .line 187
    mul-int/2addr v2, v1

    .line 188
    iget v0, p0, Lbc/l;->E:F

    .line 189
    .line 190
    invoke-static {v0, v2, v1}, LF9/g;->b(FII)I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    iget v2, p0, Lbc/l;->F:F

    .line 195
    .line 196
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    iget p0, p0, Lbc/l;->G:F

    .line 201
    .line 202
    invoke-static {p0}, Ljava/lang/Float;->hashCode(F)I

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    add-int/2addr p0, v0

    .line 207
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lbc/l;->b:F

    .line 4
    .line 5
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, v0, Lbc/l;->c:F

    .line 10
    .line 11
    invoke-static {v2}, LO1/f;->g(F)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v3, v0, Lbc/l;->e:F

    .line 16
    .line 17
    invoke-static {v3}, LO1/f;->g(F)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget v4, v0, Lbc/l;->f:F

    .line 22
    .line 23
    invoke-static {v4}, LO1/f;->g(F)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget v5, v0, Lbc/l;->g:F

    .line 28
    .line 29
    invoke-static {v5}, LO1/f;->g(F)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget v6, v0, Lbc/l;->h:F

    .line 34
    .line 35
    invoke-static {v6}, LO1/f;->g(F)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    iget v7, v0, Lbc/l;->j:F

    .line 40
    .line 41
    invoke-static {v7}, LO1/f;->g(F)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    iget v8, v0, Lbc/l;->n:F

    .line 46
    .line 47
    invoke-static {v8}, LO1/f;->g(F)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    iget v9, v0, Lbc/l;->q:F

    .line 52
    .line 53
    invoke-static {v9}, LO1/f;->g(F)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    iget v10, v0, Lbc/l;->r:F

    .line 58
    .line 59
    invoke-static {v10}, LO1/f;->g(F)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    iget v11, v0, Lbc/l;->s:F

    .line 64
    .line 65
    invoke-static {v11}, LO1/f;->g(F)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    iget v12, v0, Lbc/l;->t:F

    .line 70
    .line 71
    invoke-static {v12}, LO1/f;->g(F)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    iget v13, v0, Lbc/l;->u:F

    .line 76
    .line 77
    invoke-static {v13}, LO1/f;->g(F)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v13

    .line 81
    iget v14, v0, Lbc/l;->v:F

    .line 82
    .line 83
    invoke-static {v14}, LO1/f;->g(F)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v14

    .line 87
    iget v15, v0, Lbc/l;->w:F

    .line 88
    .line 89
    invoke-static {v15}, LO1/f;->g(F)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v15

    .line 93
    move-object/from16 v16, v14

    .line 94
    .line 95
    iget v14, v0, Lbc/l;->A:F

    .line 96
    .line 97
    invoke-static {v14}, LO1/f;->g(F)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v14

    .line 101
    move-object/from16 v17, v14

    .line 102
    .line 103
    iget v14, v0, Lbc/l;->B:F

    .line 104
    .line 105
    invoke-static {v14}, LO1/f;->g(F)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v14

    .line 109
    move-object/from16 v18, v14

    .line 110
    .line 111
    iget v14, v0, Lbc/l;->C:F

    .line 112
    .line 113
    invoke-static {v14}, LO1/f;->g(F)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v14

    .line 117
    move-object/from16 v19, v14

    .line 118
    .line 119
    iget v14, v0, Lbc/l;->E:F

    .line 120
    .line 121
    invoke-static {v14}, LO1/f;->g(F)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    move-object/from16 v20, v14

    .line 126
    .line 127
    iget v14, v0, Lbc/l;->F:F

    .line 128
    .line 129
    invoke-static {v14}, LO1/f;->g(F)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v14

    .line 133
    move-object/from16 v21, v14

    .line 134
    .line 135
    new-instance v14, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    move-object/from16 v22, v15

    .line 138
    .line 139
    const-string v15, "GridSize(gridSpec="

    .line 140
    .line 141
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget-object v15, v0, Lbc/l;->a:Loi/q;

    .line 145
    .line 146
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v15, ", horizontalMargin="

    .line 150
    .line 151
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v1, ", guttersMargin="

    .line 158
    .line 159
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v1, ", isWideViewport="

    .line 166
    .line 167
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    iget-boolean v1, v0, Lbc/l;->d:Z

    .line 171
    .line 172
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    const-string v1, ", listHorizontalPadding="

    .line 176
    .line 177
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v1, ", itemPeekWidth="

    .line 184
    .line 185
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v1, ", defaultPadding="

    .line 189
    .line 190
    const-string v2, ", shelfVerticalPadding="

    .line 191
    .line 192
    invoke-static {v14, v4, v1, v5, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v1, ", highLightReelAspectRatio="

    .line 199
    .line 200
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget v1, v0, Lbc/l;->i:F

    .line 204
    .line 205
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string v1, ", highLightReelTitleWidth="

    .line 209
    .line 210
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    const-string v1, ", powerSwooshAspectRatio="

    .line 217
    .line 218
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget v1, v0, Lbc/l;->k:F

    .line 222
    .line 223
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    const-string v1, ", superHeroAspectRatio="

    .line 227
    .line 228
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    iget v1, v0, Lbc/l;->l:F

    .line 232
    .line 233
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v1, ", isSuperHeroWide="

    .line 237
    .line 238
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    iget-boolean v1, v0, Lbc/l;->m:Z

    .line 242
    .line 243
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    const-string v1, ", playlistDescriptionHeight="

    .line 247
    .line 248
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v1, ", showcaseHeroAspectRatio="

    .line 255
    .line 256
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    iget v1, v0, Lbc/l;->o:F

    .line 260
    .line 261
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const-string v1, ", brickRowLockupRectAspectRatio="

    .line 265
    .line 266
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    iget v1, v0, Lbc/l;->p:F

    .line 270
    .line 271
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    const-string v1, ", floatingDialogHeight="

    .line 275
    .line 276
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string v1, ", anthemSheetWidth="

    .line 283
    .line 284
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    const-string v1, ", anthemScreenEdgePadding="

    .line 288
    .line 289
    const-string v2, ", optionsMenuButtonSize="

    .line 290
    .line 291
    invoke-static {v14, v10, v1, v11, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    const-string v1, ", toolbarButtonsPadding="

    .line 295
    .line 296
    const-string v2, ", anthemPageEdgePadding="

    .line 297
    .line 298
    invoke-static {v14, v12, v1, v13, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    const-string v1, ", paddingBetweenMainAndAnthemSheet="

    .line 302
    .line 303
    const-string v2, ", isAnthemTabletMode="

    .line 304
    .line 305
    move-object/from16 v3, v16

    .line 306
    .line 307
    move-object/from16 v4, v22

    .line 308
    .line 309
    invoke-static {v14, v3, v1, v4, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    iget-boolean v1, v0, Lbc/l;->x:Z

    .line 313
    .line 314
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    const-string v1, ", videoPlayerControlsGuideStartPercent="

    .line 318
    .line 319
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    iget v1, v0, Lbc/l;->y:F

    .line 323
    .line 324
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    const-string v1, ", videoPlayerControlsGuideEndPercent="

    .line 328
    .line 329
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    iget v1, v0, Lbc/l;->z:F

    .line 333
    .line 334
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    const-string v1, ", videoPlayerTimeControlsPaddingBottom="

    .line 338
    .line 339
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    move-object/from16 v1, v17

    .line 343
    .line 344
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    const-string v1, ", videoPlayerOptionItemPaddingStart="

    .line 348
    .line 349
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    const-string v1, ", videoPlayerOptionItemPaddingVertical="

    .line 353
    .line 354
    const-string v2, ", shelfRowConfig="

    .line 355
    .line 356
    move-object/from16 v3, v18

    .line 357
    .line 358
    move-object/from16 v4, v19

    .line 359
    .line 360
    invoke-static {v14, v3, v1, v4, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    iget-object v1, v0, Lbc/l;->D:Lbc/z;

    .line 364
    .line 365
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    const-string v1, ", settingsMonogramSize="

    .line 369
    .line 370
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    move-object/from16 v1, v20

    .line 374
    .line 375
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    const-string v1, ", songCreditsArtworkHorizontalPadding="

    .line 379
    .line 380
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    move-object/from16 v1, v21

    .line 384
    .line 385
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    const-string v1, ", maxDateContentHeight="

    .line 389
    .line 390
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    iget v0, v0, Lbc/l;->G:F

    .line 394
    .line 395
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    const-string v0, ")"

    .line 399
    .line 400
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    return-object v0
.end method
