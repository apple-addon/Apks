.class public Lcom/auraudio/music/peq/view/ChartView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Landroid/graphics/Path;

.field public c:Landroid/graphics/Shader;

.field public d:Landroid/graphics/Shader;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public f:[D

.field public g:[D

.field public h:D


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/ChartView;->d()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/ChartView;->d()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/ChartView;->d()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 7
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/ChartView;->d()V

    return-void
.end method


# virtual methods
.method public final a([D[D)[Landroid/graphics/PointF;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v2

    .line 9
    :cond_0
    array-length v3, v0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-ge v3, v4, :cond_1

    .line 12
    .line 13
    return-object v2

    .line 14
    :cond_1
    new-array v2, v3, [Landroid/graphics/PointF;

    .line 15
    .line 16
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    int-to-float v4, v4

    .line 21
    const/high16 v5, 0x40000000    # 2.0f

    .line 22
    .line 23
    div-float/2addr v4, v5

    .line 24
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 25
    .line 26
    .line 27
    array-length v5, v0

    .line 28
    const-wide/16 v6, 0x0

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    move-wide v10, v6

    .line 32
    const/4 v9, 0x0

    .line 33
    :goto_0
    if-ge v9, v5, :cond_3

    .line 34
    .line 35
    aget-wide v12, v0, v9

    .line 36
    .line 37
    cmpl-double v14, v12, v10

    .line 38
    .line 39
    if-lez v14, :cond_2

    .line 40
    .line 41
    move-wide v10, v12

    .line 42
    :cond_2
    add-int/lit8 v9, v9, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    array-length v5, v1

    .line 46
    const/4 v9, 0x0

    .line 47
    :goto_1
    if-ge v9, v5, :cond_4

    .line 48
    .line 49
    aget-wide v10, v1, v9

    .line 50
    .line 51
    add-int/lit8 v9, v9, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    const/4 v5, 0x0

    .line 55
    :goto_2
    if-ge v5, v3, :cond_5

    .line 56
    .line 57
    new-instance v9, Landroid/graphics/PointF;

    .line 58
    .line 59
    int-to-double v10, v8

    .line 60
    aget-wide v12, v0, v5

    .line 61
    .line 62
    sub-double/2addr v12, v6

    .line 63
    const-wide v14, 0x4074423d70a3d70aL    # 324.14

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    mul-double v12, v12, v14

    .line 69
    .line 70
    add-double/2addr v12, v10

    .line 71
    add-double/2addr v12, v6

    .line 72
    double-to-float v12, v12

    .line 73
    aget-wide v13, v1, v5

    .line 74
    .line 75
    sub-double/2addr v13, v6

    .line 76
    const-wide v15, 0x4047c51eb851eb85L    # 47.54

    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    mul-double v13, v13, v15

    .line 82
    .line 83
    sub-double/2addr v10, v13

    .line 84
    float-to-double v13, v4

    .line 85
    add-double/2addr v10, v13

    .line 86
    move-object/from16 v13, p0

    .line 87
    .line 88
    iget-wide v6, v13, Lcom/auraudio/music/peq/view/ChartView;->h:D

    .line 89
    .line 90
    mul-double v6, v6, v15

    .line 91
    .line 92
    sub-double/2addr v10, v6

    .line 93
    double-to-float v6, v10

    .line 94
    invoke-direct {v9, v12, v6}, Landroid/graphics/PointF;-><init>(FF)V

    .line 95
    .line 96
    .line 97
    aput-object v9, v2, v5

    .line 98
    .line 99
    add-int/lit8 v5, v5, 0x1

    .line 100
    .line 101
    const-wide/16 v6, 0x0

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_5
    move-object/from16 v13, p0

    .line 105
    .line 106
    return-object v2
.end method

.method public final b(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    const/16 v2, 0xc8

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2, v2, v2}, Landroid/graphics/Paint;->setARGB(IIII)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 11
    .line 12
    const/high16 v1, 0x40400000    # 3.0f

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 18
    .line 19
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/16 v1, 0xc

    .line 37
    .line 38
    div-int/2addr v0, v1

    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    :goto_0
    const/16 v4, 0xd

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    if-ge v3, v4, :cond_0

    .line 45
    .line 46
    mul-int v4, v3, v0

    .line 47
    .line 48
    add-int/2addr v5, v4

    .line 49
    int-to-float v10, v5

    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    int-to-float v9, v4

    .line 55
    iget-object v11, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    move-object v6, p1

    .line 59
    move v8, v10

    .line 60
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    :goto_1
    if-ge v2, v1, :cond_1

    .line 67
    .line 68
    mul-int v3, v2, v0

    .line 69
    .line 70
    add-int/2addr v3, v5

    .line 71
    int-to-float v9, v3

    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    int-to-float v10, v3

    .line 77
    iget-object v11, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 78
    .line 79
    const/4 v8, 0x0

    .line 80
    move-object v6, p1

    .line 81
    move v7, v9

    .line 82
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 83
    .line 84
    .line 85
    add-int/lit8 v2, v2, 0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_1
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/ChartView;->e:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/peq/view/ChartView;->b:Landroid/graphics/Path;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroid/graphics/PointF;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/peq/view/ChartView;->b:Landroid/graphics/Path;

    .line 16
    .line 17
    iget v3, v1, Landroid/graphics/PointF;->x:F

    .line 18
    .line 19
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 20
    .line 21
    invoke-virtual {v2, v3, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 25
    .line 26
    const v2, -0xffff01

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 33
    .line 34
    const/high16 v2, 0x40800000    # 4.0f

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 40
    .line 41
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Landroid/graphics/PointF;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/auraudio/music/peq/view/ChartView;->b:Landroid/graphics/Path;

    .line 63
    .line 64
    iget v3, v1, Landroid/graphics/PointF;->x:F

    .line 65
    .line 66
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 67
    .line 68
    invoke-virtual {v2, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/peq/view/ChartView;->b:Landroid/graphics/Path;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 74
    .line 75
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/peq/view/ChartView;->b:Landroid/graphics/Path;

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Paint;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/peq/view/ChartView;->a:Landroid/graphics/Paint;

    .line 15
    .line 16
    return-void
.end method

.method public e([D[DD)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/peq/view/ChartView;->f:[D

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/peq/view/ChartView;->g:[D

    .line 4
    .line 5
    iput-wide p3, p0, Lcom/auraudio/music/peq/view/ChartView;->h:D

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-lez p3, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-lez p3, :cond_0

    .line 18
    .line 19
    new-instance p3, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p3, p0, Lcom/auraudio/music/peq/view/ChartView;->e:Ljava/util/List;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/peq/view/ChartView;->a([D[D)[Landroid/graphics/PointF;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object p2, p0, Lcom/auraudio/music/peq/view/ChartView;->e:Ljava/util/List;

    .line 31
    .line 32
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p2, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/peq/view/ChartView;->b(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/peq/view/ChartView;->c(Landroid/graphics/Canvas;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/peq/view/ChartView;->e:Ljava/util/List;

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/peq/view/ChartView;->f:[D

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/peq/view/ChartView;->g:[D

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/peq/view/ChartView;->a([D[D)[Landroid/graphics/PointF;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p2, p0, Lcom/auraudio/music/peq/view/ChartView;->e:Ljava/util/List;

    .line 20
    .line 21
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p2, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
