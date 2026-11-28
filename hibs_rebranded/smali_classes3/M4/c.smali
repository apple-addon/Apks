.class public LM4/c;
.super LM4/s;
.source "SourceFile"


# static fields
.field public static final k:Ljava/lang/String; = "Bubble"

.field public static final l:I = 0xa

.field public static final m:I = 0x2

.field public static final n:I = 0x14


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM4/s;-><init>()V

    return-void
.end method

.method public constructor <init>(LN4/g;LO4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, LM4/s;-><init>(LN4/g;LO4/e;)V

    return-void
.end method


# virtual methods
.method public B()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Bubble"

    .line 2
    .line 3
    return-object v0
.end method

.method public final Y(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V
    .locals 0

    .line 1
    invoke-virtual {p1, p3, p4, p5, p2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f(Landroid/graphics/Canvas;LO4/d;FFILandroid/graphics/Paint;)V
    .locals 6

    .line 1
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 2
    .line 3
    invoke-virtual {p6, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 4
    .line 5
    .line 6
    const/high16 p2, 0x41200000    # 10.0f

    .line 7
    .line 8
    add-float v3, p3, p2

    .line 9
    .line 10
    const/high16 v5, 0x40400000    # 3.0f

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p6

    .line 15
    move v4, p4

    .line 16
    invoke-virtual/range {v0 .. v5}, LM4/c;->Y(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public m(I)I
    .locals 0

    .line 1
    const/16 p1, 0xa

    .line 2
    .line 3
    return p1
.end method

.method public r(Ljava/util/List;Ljava/util/List;FII)[LM4/d;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;FII)[",
            "LM4/d;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    move-object/from16 v3, p0

    .line 10
    .line 11
    iget-object v4, v3, LM4/s;->a:LN4/g;

    .line 12
    .line 13
    move/from16 v5, p4

    .line 14
    .line 15
    invoke-virtual {v4, v5}, LN4/g;->f(I)LN4/h;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, LN4/i;

    .line 20
    .line 21
    invoke-virtual {v4}, LN4/i;->D()D

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    const-wide/high16 v7, 0x4034000000000000L    # 20.0

    .line 26
    .line 27
    div-double/2addr v7, v5

    .line 28
    div-int/lit8 v5, v2, 0x2

    .line 29
    .line 30
    new-array v5, v5, [LM4/d;

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    :goto_0
    if-ge v6, v2, :cond_0

    .line 34
    .line 35
    div-int/lit8 v9, v6, 0x2

    .line 36
    .line 37
    add-int v10, p5, v9

    .line 38
    .line 39
    invoke-virtual {v4, v10}, LN4/i;->F(I)D

    .line 40
    .line 41
    .line 42
    move-result-wide v10

    .line 43
    mul-double v10, v10, v7

    .line 44
    .line 45
    const-wide/high16 v12, 0x4000000000000000L    # 2.0

    .line 46
    .line 47
    add-double/2addr v10, v12

    .line 48
    new-instance v18, LM4/d;

    .line 49
    .line 50
    new-instance v13, Landroid/graphics/RectF;

    .line 51
    .line 52
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v12

    .line 56
    check-cast v12, Ljava/lang/Float;

    .line 57
    .line 58
    invoke-virtual {v12}, Ljava/lang/Float;->floatValue()F

    .line 59
    .line 60
    .line 61
    move-result v12

    .line 62
    double-to-float v10, v10

    .line 63
    sub-float/2addr v12, v10

    .line 64
    add-int/lit8 v11, v6, 0x1

    .line 65
    .line 66
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v14

    .line 70
    check-cast v14, Ljava/lang/Float;

    .line 71
    .line 72
    invoke-virtual {v14}, Ljava/lang/Float;->floatValue()F

    .line 73
    .line 74
    .line 75
    move-result v14

    .line 76
    sub-float/2addr v14, v10

    .line 77
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v15

    .line 81
    check-cast v15, Ljava/lang/Float;

    .line 82
    .line 83
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 84
    .line 85
    .line 86
    move-result v15

    .line 87
    add-float/2addr v15, v10

    .line 88
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v16

    .line 92
    check-cast v16, Ljava/lang/Float;

    .line 93
    .line 94
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 95
    .line 96
    .line 97
    move-result v16

    .line 98
    add-float v10, v16, v10

    .line 99
    .line 100
    invoke-direct {v13, v12, v14, v15, v10}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    check-cast v10, Ljava/lang/Double;

    .line 108
    .line 109
    invoke-virtual {v10}, Ljava/lang/Double;->doubleValue()D

    .line 110
    .line 111
    .line 112
    move-result-wide v14

    .line 113
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    check-cast v10, Ljava/lang/Double;

    .line 118
    .line 119
    invoke-virtual {v10}, Ljava/lang/Double;->doubleValue()D

    .line 120
    .line 121
    .line 122
    move-result-wide v16

    .line 123
    move-object/from16 v12, v18

    .line 124
    .line 125
    invoke-direct/range {v12 .. v17}, LM4/d;-><init>(Landroid/graphics/RectF;DD)V

    .line 126
    .line 127
    .line 128
    aput-object v18, v5, v9

    .line 129
    .line 130
    add-int/lit8 v6, v6, 0x2

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_0
    return-object v5
.end method

.method public v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "LO4/f;",
            "FII)V"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p2

    .line 2
    .line 3
    move-object/from16 v7, p3

    .line 4
    .line 5
    invoke-virtual/range {p4 .. p4}, LO4/d;->b()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 13
    .line 14
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 15
    .line 16
    .line 17
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v8

    .line 21
    move-object v9, p0

    .line 22
    iget-object v0, v9, LM4/s;->a:LN4/g;

    .line 23
    .line 24
    move/from16 v1, p6

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LN4/g;->f(I)LN4/h;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v10, v0

    .line 31
    check-cast v10, LN4/i;

    .line 32
    .line 33
    invoke-virtual {v10}, LN4/i;->D()D

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    const-wide/high16 v2, 0x4034000000000000L    # 20.0

    .line 38
    .line 39
    div-double v11, v2, v0

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    const/4 v13, 0x0

    .line 43
    :goto_0
    if-ge v13, v8, :cond_0

    .line 44
    .line 45
    div-int/lit8 v0, v13, 0x2

    .line 46
    .line 47
    add-int v0, p7, v0

    .line 48
    .line 49
    invoke-virtual {v10, v0}, LN4/i;->F(I)D

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    mul-double v0, v0, v11

    .line 54
    .line 55
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 56
    .line 57
    add-double/2addr v0, v2

    .line 58
    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/lang/Float;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    add-int/lit8 v2, v13, 0x1

    .line 69
    .line 70
    invoke-interface {v7, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Ljava/lang/Float;

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    double-to-float v5, v0

    .line 81
    move-object v0, p0

    .line 82
    move-object v1, p1

    .line 83
    move-object/from16 v2, p2

    .line 84
    .line 85
    invoke-virtual/range {v0 .. v5}, LM4/c;->Y(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V

    .line 86
    .line 87
    .line 88
    add-int/lit8 v13, v13, 0x2

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    return-void
.end method
