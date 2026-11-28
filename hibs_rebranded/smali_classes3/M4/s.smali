.class public abstract LM4/s;
.super LM4/a;
.source "SourceFile"


# instance fields
.field public a:LN4/g;

.field public b:LO4/e;

.field public c:F

.field public d:F

.field public e:LN4/c;

.field public f:Landroid/graphics/Rect;

.field public final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[D>;"
        }
    .end annotation
.end field

.field public transient h:Landroid/graphics/Paint;

.field public i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "LM4/d;",
            ">;>;"
        }
    .end annotation
.end field

.field public j:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM4/a;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LM4/s;->g:Ljava/util/Map;

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LM4/s;->i:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(LN4/g;LO4/e;)V
    .locals 1

    .line 4
    invoke-direct {p0}, LM4/a;-><init>()V

    .line 5
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LM4/s;->g:Ljava/util/Map;

    .line 6
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LM4/s;->i:Ljava/util/Map;

    .line 7
    iput-object p1, p0, LM4/s;->a:LN4/g;

    .line 8
    iput-object p2, p0, LM4/s;->b:LO4/e;

    return-void
.end method


# virtual methods
.method public A(I)[D
    .locals 1

    .line 1
    iget-object v0, p0, LM4/s;->g:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, [D

    .line 12
    .line 13
    return-object p1
.end method

.method public abstract B()Ljava/lang/String;
.end method

.method public C()LN4/g;
    .locals 1

    .line 1
    iget-object v0, p0, LM4/s;->a:LN4/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()D
    .locals 2

    .line 1
    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final E(Landroid/graphics/Paint$Align;)I
    .locals 1

    .line 1
    sget-object v0, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x4

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x4

    .line 8
    :goto_0
    return p1
.end method

.method public F()LM4/q;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public G()LO4/e;
    .locals 1

    .line 1
    iget-object v0, p0, LM4/s;->b:LO4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public H()Landroid/graphics/Rect;
    .locals 1

    .line 1
    iget-object v0, p0, LM4/s;->f:Landroid/graphics/Rect;

    .line 2
    .line 3
    return-object v0
.end method

.method public final I(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/Double;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Double;->isNaN()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v0
.end method

.method public K(DDI)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DDI)",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4, p5}, LQ4/b;->b(DDI)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public L([D[DI)Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([D[DI)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-ge v1, p3, :cond_0

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    aget-wide v3, p1, v1

    .line 14
    .line 15
    aget-wide v5, p2, v1

    .line 16
    .line 17
    iget-object v7, p0, LM4/s;->b:LO4/e;

    .line 18
    .line 19
    invoke-virtual {v7}, LO4/e;->F1()I

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    invoke-static {v3, v4, v5, v6, v7}, LQ4/b;->b(DDI)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p0, v3}, LM4/s;->I(Ljava/util/List;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-object v0
.end method

.method public M()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public N(LO4/d;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public O([DI)V
    .locals 1

    .line 1
    iget-object v0, p0, LM4/s;->g:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public P(LN4/g;LO4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM4/s;->a:LN4/g;

    .line 2
    .line 3
    iput-object p2, p0, LM4/s;->b:LO4/e;

    .line 4
    .line 5
    return-void
.end method

.method public Q(F)V
    .locals 0

    .line 1
    iput p1, p0, LM4/s;->j:F

    .line 2
    .line 3
    return-void
.end method

.method public R(Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM4/s;->f:Landroid/graphics/Rect;

    .line 2
    .line 3
    return-void
.end method

.method public final S(Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLandroid/graphics/Paint$Style;Landroid/graphics/PathEffect;Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    invoke-virtual {p6, p1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p6, p2}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p6, p3}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p6, p5}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p6, p4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public T(FF)[D
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LM4/s;->U(FFI)[D

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public U(FFI)[D
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x0

    .line 12
    iget-object v7, v0, LM4/s;->b:LO4/e;

    .line 13
    .line 14
    invoke-virtual {v7, v3}, LO4/e;->o1(I)D

    .line 15
    .line 16
    .line 17
    move-result-wide v7

    .line 18
    iget-object v9, v0, LM4/s;->b:LO4/e;

    .line 19
    .line 20
    invoke-virtual {v9, v3}, LO4/e;->m1(I)D

    .line 21
    .line 22
    .line 23
    move-result-wide v9

    .line 24
    iget-object v11, v0, LM4/s;->b:LO4/e;

    .line 25
    .line 26
    invoke-virtual {v11, v3}, LO4/e;->D1(I)D

    .line 27
    .line 28
    .line 29
    move-result-wide v11

    .line 30
    iget-object v13, v0, LM4/s;->b:LO4/e;

    .line 31
    .line 32
    invoke-virtual {v13, v3}, LO4/e;->B1(I)D

    .line 33
    .line 34
    .line 35
    move-result-wide v13

    .line 36
    iget-object v15, v0, LM4/s;->b:LO4/e;

    .line 37
    .line 38
    invoke-virtual {v15, v3}, LO4/e;->g2(I)Z

    .line 39
    .line 40
    .line 41
    move-result v15

    .line 42
    if-eqz v15, :cond_0

    .line 43
    .line 44
    iget-object v15, v0, LM4/s;->b:LO4/e;

    .line 45
    .line 46
    invoke-virtual {v15, v3}, LO4/e;->c2(I)Z

    .line 47
    .line 48
    .line 49
    move-result v15

    .line 50
    if-eqz v15, :cond_0

    .line 51
    .line 52
    iget-object v15, v0, LM4/s;->b:LO4/e;

    .line 53
    .line 54
    invoke-virtual {v15, v3}, LO4/e;->i2(I)Z

    .line 55
    .line 56
    .line 57
    move-result v15

    .line 58
    if-eqz v15, :cond_0

    .line 59
    .line 60
    iget-object v15, v0, LM4/s;->b:LO4/e;

    .line 61
    .line 62
    invoke-virtual {v15, v3}, LO4/e;->e2(I)Z

    .line 63
    .line 64
    .line 65
    move-result v15

    .line 66
    if-nez v15, :cond_1

    .line 67
    .line 68
    :cond_0
    invoke-virtual {v0, v3}, LM4/s;->A(I)[D

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    if-eqz v3, :cond_1

    .line 73
    .line 74
    aget-wide v7, v3, v6

    .line 75
    .line 76
    aget-wide v9, v3, v5

    .line 77
    .line 78
    aget-wide v11, v3, v4

    .line 79
    .line 80
    const/4 v13, 0x3

    .line 81
    aget-wide v13, v3, v13

    .line 82
    .line 83
    :cond_1
    iget-object v3, v0, LM4/s;->f:Landroid/graphics/Rect;

    .line 84
    .line 85
    if-eqz v3, :cond_2

    .line 86
    .line 87
    iget v15, v3, Landroid/graphics/Rect;->left:I

    .line 88
    .line 89
    int-to-float v15, v15

    .line 90
    sub-float/2addr v1, v15

    .line 91
    float-to-double v5, v1

    .line 92
    sub-double/2addr v9, v7

    .line 93
    mul-double v5, v5, v9

    .line 94
    .line 95
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    int-to-double v9, v1

    .line 100
    div-double/2addr v5, v9

    .line 101
    add-double/2addr v5, v7

    .line 102
    iget-object v1, v0, LM4/s;->f:Landroid/graphics/Rect;

    .line 103
    .line 104
    iget v3, v1, Landroid/graphics/Rect;->top:I

    .line 105
    .line 106
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    add-int/2addr v3, v1

    .line 111
    int-to-float v1, v3

    .line 112
    sub-float/2addr v1, v2

    .line 113
    float-to-double v1, v1

    .line 114
    sub-double/2addr v13, v11

    .line 115
    mul-double v1, v1, v13

    .line 116
    .line 117
    iget-object v3, v0, LM4/s;->f:Landroid/graphics/Rect;

    .line 118
    .line 119
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    int-to-double v7, v3

    .line 124
    div-double/2addr v1, v7

    .line 125
    add-double/2addr v1, v11

    .line 126
    new-array v3, v4, [D

    .line 127
    .line 128
    const/4 v7, 0x0

    .line 129
    aput-wide v5, v3, v7

    .line 130
    .line 131
    const/4 v5, 0x1

    .line 132
    aput-wide v1, v3, v5

    .line 133
    .line 134
    return-object v3

    .line 135
    :cond_2
    const/4 v7, 0x0

    .line 136
    float-to-double v8, v1

    .line 137
    float-to-double v1, v2

    .line 138
    new-array v3, v4, [D

    .line 139
    .line 140
    aput-wide v8, v3, v7

    .line 141
    .line 142
    aput-wide v1, v3, v5

    .line 143
    .line 144
    return-object v3
.end method

.method public V([D)[D
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LM4/s;->W([DI)[D

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public W([DI)[D
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    iget-object v3, v0, LM4/s;->b:LO4/e;

    .line 7
    .line 8
    invoke-virtual {v3, v1}, LO4/e;->o1(I)D

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    iget-object v5, v0, LM4/s;->b:LO4/e;

    .line 13
    .line 14
    invoke-virtual {v5, v1}, LO4/e;->m1(I)D

    .line 15
    .line 16
    .line 17
    move-result-wide v5

    .line 18
    iget-object v7, v0, LM4/s;->b:LO4/e;

    .line 19
    .line 20
    invoke-virtual {v7, v1}, LO4/e;->D1(I)D

    .line 21
    .line 22
    .line 23
    move-result-wide v7

    .line 24
    iget-object v9, v0, LM4/s;->b:LO4/e;

    .line 25
    .line 26
    invoke-virtual {v9, v1}, LO4/e;->B1(I)D

    .line 27
    .line 28
    .line 29
    move-result-wide v9

    .line 30
    iget-object v11, v0, LM4/s;->b:LO4/e;

    .line 31
    .line 32
    invoke-virtual {v11, v1}, LO4/e;->g2(I)Z

    .line 33
    .line 34
    .line 35
    move-result v11

    .line 36
    const/4 v12, 0x1

    .line 37
    const/4 v13, 0x0

    .line 38
    if-eqz v11, :cond_0

    .line 39
    .line 40
    iget-object v11, v0, LM4/s;->b:LO4/e;

    .line 41
    .line 42
    invoke-virtual {v11, v1}, LO4/e;->c2(I)Z

    .line 43
    .line 44
    .line 45
    move-result v11

    .line 46
    if-eqz v11, :cond_0

    .line 47
    .line 48
    iget-object v11, v0, LM4/s;->b:LO4/e;

    .line 49
    .line 50
    invoke-virtual {v11, v1}, LO4/e;->i2(I)Z

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    if-eqz v11, :cond_0

    .line 55
    .line 56
    iget-object v11, v0, LM4/s;->b:LO4/e;

    .line 57
    .line 58
    invoke-virtual {v11, v1}, LO4/e;->e2(I)Z

    .line 59
    .line 60
    .line 61
    move-result v11

    .line 62
    if-nez v11, :cond_1

    .line 63
    .line 64
    :cond_0
    invoke-virtual {v0, v1}, LM4/s;->A(I)[D

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    aget-wide v3, v1, v13

    .line 69
    .line 70
    aget-wide v5, v1, v12

    .line 71
    .line 72
    aget-wide v7, v1, v2

    .line 73
    .line 74
    const/4 v9, 0x3

    .line 75
    aget-wide v9, v1, v9

    .line 76
    .line 77
    :cond_1
    iget-object v1, v0, LM4/s;->f:Landroid/graphics/Rect;

    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    aget-wide v14, p1, v13

    .line 82
    .line 83
    sub-double/2addr v14, v3

    .line 84
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    int-to-double v12, v1

    .line 89
    mul-double v14, v14, v12

    .line 90
    .line 91
    sub-double/2addr v5, v3

    .line 92
    div-double/2addr v14, v5

    .line 93
    iget-object v1, v0, LM4/s;->f:Landroid/graphics/Rect;

    .line 94
    .line 95
    iget v3, v1, Landroid/graphics/Rect;->left:I

    .line 96
    .line 97
    int-to-double v3, v3

    .line 98
    add-double/2addr v14, v3

    .line 99
    const/4 v3, 0x1

    .line 100
    aget-wide v4, p1, v3

    .line 101
    .line 102
    sub-double v3, v9, v4

    .line 103
    .line 104
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    int-to-double v5, v1

    .line 109
    mul-double v3, v3, v5

    .line 110
    .line 111
    sub-double/2addr v9, v7

    .line 112
    div-double/2addr v3, v9

    .line 113
    iget-object v1, v0, LM4/s;->f:Landroid/graphics/Rect;

    .line 114
    .line 115
    iget v1, v1, Landroid/graphics/Rect;->top:I

    .line 116
    .line 117
    int-to-double v5, v1

    .line 118
    add-double/2addr v3, v5

    .line 119
    new-array v1, v2, [D

    .line 120
    .line 121
    const/4 v2, 0x0

    .line 122
    aput-wide v14, v1, v2

    .line 123
    .line 124
    const/4 v2, 0x1

    .line 125
    aput-wide v3, v1, v2

    .line 126
    .line 127
    return-object v1

    .line 128
    :cond_2
    return-object p1
.end method

.method public final X(Landroid/graphics/Canvas;FZ)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    iget p3, p0, LM4/s;->c:F

    .line 6
    .line 7
    div-float/2addr v0, p3

    .line 8
    invoke-virtual {p1, v0, p3}, Landroid/graphics/Canvas;->scale(FF)V

    .line 9
    .line 10
    .line 11
    iget p3, p0, LM4/s;->d:F

    .line 12
    .line 13
    neg-float v0, p3

    .line 14
    invoke-virtual {p1, p3, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 15
    .line 16
    .line 17
    neg-float p2, p2

    .line 18
    iget-object p3, p0, LM4/s;->e:LN4/c;

    .line 19
    .line 20
    invoke-virtual {p3}, LN4/c;->a()F

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    iget-object v0, p0, LM4/s;->e:LN4/c;

    .line 25
    .line 26
    invoke-virtual {v0}, LN4/c;->b()F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p1, p2, p3, v0}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p3, p0, LM4/s;->e:LN4/c;

    .line 35
    .line 36
    invoke-virtual {p3}, LN4/c;->a()F

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    iget-object v1, p0, LM4/s;->e:LN4/c;

    .line 41
    .line 42
    invoke-virtual {v1}, LN4/c;->b()F

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {p1, p2, p3, v1}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 47
    .line 48
    .line 49
    iget p2, p0, LM4/s;->d:F

    .line 50
    .line 51
    neg-float p3, p2

    .line 52
    invoke-virtual {p1, p3, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 53
    .line 54
    .line 55
    iget p2, p0, LM4/s;->c:F

    .line 56
    .line 57
    div-float/2addr v0, p2

    .line 58
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->scale(FF)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public b(Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;)V
    .locals 57

    .line 1
    move-object/from16 v15, p0

    move-object/from16 v0, p1

    move/from16 v13, p2

    move/from16 v14, p3

    move/from16 v12, p4

    move/from16 v11, p5

    move-object/from16 v10, p6

    .line 2
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->z()Z

    move-result v1

    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 3
    iget-object v1, v15, LM4/s;->b:LO4/e;

    div-int/lit8 v2, v11, 0x5

    invoke-virtual {v1}, LO4/e;->X0()F

    move-result v3

    invoke-virtual {v15, v1, v2, v3}, LM4/a;->n(LO4/b;IF)I

    move-result v16

    .line 4
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->l()[I

    move-result-object v17

    const/4 v9, 0x1

    .line 5
    aget v1, v17, v9

    add-int v8, v13, v1

    const/4 v7, 0x0

    .line 6
    aget v1, v17, v7

    add-int v6, v14, v1

    add-int v5, v13, v12

    const/16 v18, 0x3

    .line 7
    aget v1, v17, v18

    sub-int v4, v5, v1

    .line 8
    iget-object v1, v15, LM4/s;->a:LN4/g;

    invoke-virtual {v1}, LN4/g;->g()I

    move-result v3

    .line 9
    new-array v2, v3, [Ljava/lang/String;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v3, :cond_0

    .line 10
    iget-object v7, v15, LM4/s;->a:LN4/g;

    invoke-virtual {v7, v1}, LN4/g;->f(I)LN4/h;

    move-result-object v7

    invoke-virtual {v7}, LN4/h;->t()Ljava/lang/String;

    move-result-object v7

    aput-object v7, v2, v1

    add-int/lit8 v1, v1, 0x1

    const/4 v7, 0x0

    goto :goto_0

    .line 11
    :cond_0
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->E()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->O()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 12
    iget-object v7, v15, LM4/s;->b:LO4/e;

    const/16 v20, 0x1

    move-object/from16 v1, p0

    move-object/from16 v21, v2

    move-object/from16 v2, p1

    move/from16 v22, v3

    move-object v3, v7

    move v7, v4

    move-object/from16 v4, v21

    move/from16 v23, v5

    move v5, v8

    move/from16 v24, v6

    move v6, v7

    move/from16 v26, v7

    move/from16 v7, p3

    move/from16 v27, v8

    move/from16 v8, p4

    move/from16 v9, p5

    move/from16 v10, v16

    move v0, v11

    move-object/from16 v11, p6

    move/from16 v12, v20

    invoke-virtual/range {v1 .. v12}, LM4/a;->e(Landroid/graphics/Canvas;LO4/b;[Ljava/lang/String;IIIIIILandroid/graphics/Paint;Z)I

    move-result v1

    move/from16 v16, v1

    goto :goto_1

    :cond_1
    move-object/from16 v21, v2

    move/from16 v22, v3

    move/from16 v26, v4

    move/from16 v23, v5

    move/from16 v24, v6

    move/from16 v27, v8

    move v0, v11

    :goto_1
    add-int v11, v14, v0

    const/4 v12, 0x2

    .line 13
    aget v1, v17, v12

    sub-int v1, v11, v1

    sub-int v10, v1, v16

    .line 14
    iget-object v1, v15, LM4/s;->f:Landroid/graphics/Rect;

    if-nez v1, :cond_2

    .line 15
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, v15, LM4/s;->f:Landroid/graphics/Rect;

    .line 16
    :cond_2
    iget-object v1, v15, LM4/s;->f:Landroid/graphics/Rect;

    move/from16 v8, v24

    move/from16 v7, v26

    move/from16 v9, v27

    invoke-virtual {v1, v9, v8, v7, v10}, Landroid/graphics/Rect;->set(IIII)V

    .line 17
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->A()Z

    move-result v1

    const/4 v6, -0x1

    if-nez v1, :cond_3

    move-object/from16 v5, p6

    .line 18
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 19
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    int-to-float v2, v13

    int-to-float v3, v14

    move/from16 v4, v23

    int-to-float v1, v4

    int-to-float v6, v11

    move/from16 v20, v1

    move-object/from16 v1, p1

    move/from16 v29, v4

    move/from16 v4, v20

    move-object v12, v5

    move v5, v6

    const/16 v19, -0x1

    move-object/from16 v6, p6

    .line 20
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    goto :goto_2

    :cond_3
    move-object/from16 v12, p6

    move/from16 v29, v23

    const/16 v19, -0x1

    .line 21
    :goto_2
    iget-object v2, v15, LM4/s;->b:LO4/e;

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    move/from16 v26, v7

    move/from16 v7, p5

    move/from16 v30, v8

    move-object/from16 v8, p6

    move v13, v9

    move/from16 v9, v23

    move/from16 v23, v10

    move/from16 v10, v24

    invoke-virtual/range {v1 .. v10}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    .line 22
    invoke-virtual/range {p6 .. p6}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v1, v15, LM4/s;->b:LO4/e;

    .line 23
    invoke-virtual {v1}, LO4/b;->t()Landroid/graphics/Typeface;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual/range {p6 .. p6}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v1

    iget-object v2, v15, LM4/s;->b:LO4/e;

    .line 24
    invoke-virtual {v2}, LO4/b;->t()Landroid/graphics/Typeface;

    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    .line 26
    :cond_4
    invoke-virtual/range {p6 .. p6}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2}, LO4/b;->u()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 27
    invoke-virtual/range {p6 .. p6}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/Typeface;->getStyle()I

    move-result v1

    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2}, LO4/b;->v()I

    move-result v2

    if-eq v1, v2, :cond_7

    .line 28
    :cond_5
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->t()Landroid/graphics/Typeface;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 29
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->t()Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v12, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    goto :goto_3

    .line 30
    :cond_6
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->u()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v15, LM4/s;->b:LO4/e;

    .line 31
    invoke-virtual {v2}, LO4/b;->v()I

    move-result v2

    .line 32
    invoke-static {v1, v2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v12, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 33
    :cond_7
    :goto_3
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->h1()LO4/e$a;

    move-result-object v9

    .line 34
    sget-object v1, LO4/e$a;->c:LO4/e$a;

    if-ne v9, v1, :cond_8

    sub-int v4, v26, v16

    add-int/lit8 v1, v16, -0x14

    add-int v10, v23, v1

    move v8, v10

    move v10, v4

    goto :goto_4

    :cond_8
    move/from16 v8, v23

    move/from16 v10, v26

    .line 35
    :goto_4
    invoke-virtual {v9}, LO4/e$a;->b()I

    move-result v7

    const/16 v1, 0x5a

    if-ne v7, v1, :cond_9

    const/16 v23, 0x1

    goto :goto_5

    :cond_9
    const/16 v23, 0x0

    :goto_5
    int-to-float v1, v0

    move/from16 v6, p4

    int-to-float v2, v6

    div-float/2addr v1, v2

    .line 36
    iput v1, v15, LM4/s;->c:F

    sub-int v1, v6, v0

    .line 37
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    const/4 v2, 0x2

    div-int/2addr v1, v2

    int-to-float v1, v1

    iput v1, v15, LM4/s;->d:F

    .line 38
    iget v2, v15, LM4/s;->c:F

    const/high16 v3, 0x3f800000    # 1.0f

    cmpg-float v2, v2, v3

    if-gez v2, :cond_a

    const/high16 v2, -0x40800000    # -1.0f

    mul-float v1, v1, v2

    .line 39
    iput v1, v15, LM4/s;->d:F

    .line 40
    :cond_a
    new-instance v1, LN4/c;

    move/from16 v4, v29

    div-int/lit8 v5, v4, 0x2

    int-to-float v2, v5

    div-int/lit8 v3, v11, 0x2

    int-to-float v3, v3

    invoke-direct {v1, v2, v3}, LN4/c;-><init>(FF)V

    iput-object v1, v15, LM4/s;->e:LN4/c;

    if-eqz v23, :cond_b

    int-to-float v1, v7

    move-object/from16 v0, p1

    const/4 v5, 0x0

    .line 41
    invoke-virtual {v15, v0, v1, v5}, LM4/s;->X(Landroid/graphics/Canvas;FZ)V

    goto :goto_6

    :cond_b
    move-object/from16 v0, p1

    const/4 v5, 0x0

    :goto_6
    const v1, -0x7fffffff

    move/from16 v3, v22

    const/4 v2, 0x0

    :goto_7
    if-ge v2, v3, :cond_c

    .line 42
    iget-object v5, v15, LM4/s;->a:LN4/g;

    invoke-virtual {v5, v2}, LN4/g;->f(I)LN4/h;

    move-result-object v5

    invoke-virtual {v5}, LN4/h;->s()I

    move-result v5

    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/lit8 v2, v2, 0x1

    const/4 v5, 0x0

    goto :goto_7

    :cond_c
    const/4 v5, 0x1

    add-int/lit8 v2, v1, 0x1

    if-gez v2, :cond_d

    return-void

    .line 43
    :cond_d
    new-array v1, v2, [D

    .line 44
    new-array v5, v2, [D

    .line 45
    new-array v0, v2, [D

    .line 46
    new-array v14, v2, [D

    move/from16 v29, v4

    .line 47
    new-array v4, v2, [Z

    .line 48
    new-array v6, v2, [Z

    move/from16 v22, v7

    .line 49
    new-array v7, v2, [Z

    move-object/from16 v24, v9

    .line 50
    new-array v9, v2, [Z

    move/from16 v26, v11

    const/4 v11, 0x0

    :goto_8
    if-ge v11, v2, :cond_f

    .line 51
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->o1(I)D

    move-result-wide v31

    aput-wide v31, v1, v11

    .line 52
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->m1(I)D

    move-result-wide v31

    aput-wide v31, v5, v11

    .line 53
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->D1(I)D

    move-result-wide v31

    aput-wide v31, v0, v11

    .line 54
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->B1(I)D

    move-result-wide v31

    aput-wide v31, v14, v11

    .line 55
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->g2(I)Z

    move-result v12

    aput-boolean v12, v4, v11

    .line 56
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->c2(I)Z

    move-result v12

    aput-boolean v12, v6, v11

    .line 57
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->i2(I)Z

    move-result v12

    aput-boolean v12, v7, v11

    .line 58
    iget-object v12, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v12, v11}, LO4/e;->e2(I)Z

    move-result v12

    aput-boolean v12, v9, v11

    .line 59
    iget-object v12, v15, LM4/s;->g:Ljava/util/Map;

    move/from16 v27, v8

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v12, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_e

    .line 60
    iget-object v8, v15, LM4/s;->g:Ljava/util/Map;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    move/from16 v31, v10

    const/4 v10, 0x4

    new-array v10, v10, [D

    invoke-interface {v8, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_e
    move/from16 v31, v10

    :goto_9
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v12, p6

    move/from16 v8, v27

    move/from16 v10, v31

    goto :goto_8

    :cond_f
    move/from16 v27, v8

    move/from16 v31, v10

    .line 61
    new-array v11, v2, [D

    .line 62
    new-array v12, v2, [D

    const/4 v8, 0x0

    :goto_a
    if-ge v8, v3, :cond_15

    .line 63
    iget-object v10, v15, LM4/s;->a:LN4/g;

    invoke-virtual {v10, v8}, LN4/g;->f(I)LN4/h;

    move-result-object v10

    .line 64
    invoke-virtual {v10}, LN4/h;->s()I

    move-result v32

    .line 65
    invoke-virtual {v10}, LN4/h;->l()I

    move-result v33

    if-nez v33, :cond_10

    move/from16 v33, v3

    move-object/from16 v34, v4

    move-object/from16 v28, v5

    move-object/from16 v35, v11

    move-object/from16 v36, v12

    goto/16 :goto_e

    .line 66
    :cond_10
    aget-boolean v33, v4, v32

    if-nez v33, :cond_11

    move/from16 v33, v3

    move-object/from16 v34, v4

    .line 67
    invoke-virtual {v10}, LN4/h;->o()D

    move-result-wide v3

    move-object/from16 v35, v11

    move-object/from16 v36, v12

    .line 68
    aget-wide v11, v1, v32

    invoke-static {v11, v12, v3, v4}, Ljava/lang/Math;->min(DD)D

    move-result-wide v3

    aput-wide v3, v1, v32

    .line 69
    iget-object v3, v15, LM4/s;->g:Ljava/util/Map;

    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [D

    aget-wide v11, v1, v32

    const/4 v4, 0x0

    aput-wide v11, v3, v4

    goto :goto_b

    :cond_11
    move/from16 v33, v3

    move-object/from16 v34, v4

    move-object/from16 v35, v11

    move-object/from16 v36, v12

    .line 70
    :goto_b
    aget-boolean v3, v6, v32

    if-nez v3, :cond_12

    .line 71
    invoke-virtual {v10}, LN4/h;->m()D

    move-result-wide v3

    .line 72
    aget-wide v11, v5, v32

    invoke-static {v11, v12, v3, v4}, Ljava/lang/Math;->max(DD)D

    move-result-wide v3

    aput-wide v3, v5, v32

    .line 73
    iget-object v3, v15, LM4/s;->g:Ljava/util/Map;

    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [D

    aget-wide v11, v5, v32

    const/4 v4, 0x1

    aput-wide v11, v3, v4

    goto :goto_c

    :cond_12
    const/4 v4, 0x1

    .line 74
    :goto_c
    aget-boolean v3, v7, v32

    if-nez v3, :cond_13

    .line 75
    invoke-virtual {v10}, LN4/h;->p()D

    move-result-wide v11

    move-object/from16 v28, v5

    .line 76
    aget-wide v4, v0, v32

    double-to-float v3, v11

    float-to-double v11, v3

    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->min(DD)D

    move-result-wide v3

    aput-wide v3, v0, v32

    .line 77
    iget-object v3, v15, LM4/s;->g:Ljava/util/Map;

    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [D

    aget-wide v4, v0, v32

    const/4 v11, 0x2

    aput-wide v4, v3, v11

    goto :goto_d

    :cond_13
    move-object/from16 v28, v5

    const/4 v11, 0x2

    .line 78
    :goto_d
    aget-boolean v3, v9, v32

    if-nez v3, :cond_14

    .line 79
    invoke-virtual {v10}, LN4/h;->n()D

    move-result-wide v3

    .line 80
    aget-wide v11, v14, v32

    double-to-float v3, v3

    float-to-double v3, v3

    invoke-static {v11, v12, v3, v4}, Ljava/lang/Math;->max(DD)D

    move-result-wide v3

    aput-wide v3, v14, v32

    .line 81
    iget-object v3, v15, LM4/s;->g:Ljava/util/Map;

    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [D

    aget-wide v4, v14, v32

    aput-wide v4, v3, v18

    :cond_14
    :goto_e
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v5, v28

    move/from16 v3, v33

    move-object/from16 v4, v34

    move-object/from16 v11, v35

    move-object/from16 v12, v36

    goto/16 :goto_a

    :cond_15
    move/from16 v33, v3

    move-object/from16 v28, v5

    move-object/from16 v35, v11

    move-object/from16 v36, v12

    const/4 v7, 0x0

    :goto_f
    if-ge v7, v2, :cond_19

    .line 82
    aget-wide v3, v28, v7

    aget-wide v5, v1, v7

    sub-double v8, v3, v5

    const-wide/16 v10, 0x0

    cmpl-double v12, v8, v10

    if-eqz v12, :cond_16

    sub-int v8, v31, v13

    int-to-double v8, v8

    sub-double/2addr v3, v5

    div-double/2addr v8, v3

    .line 83
    aput-wide v8, v35, v7

    .line 84
    :cond_16
    aget-wide v3, v14, v7

    aget-wide v5, v0, v7

    sub-double v8, v3, v5

    cmpl-double v12, v8, v10

    move/from16 v11, v30

    if-eqz v12, :cond_17

    sub-int v8, v27, v11

    int-to-double v8, v8

    sub-double/2addr v3, v5

    div-double/2addr v8, v3

    double-to-float v3, v8

    float-to-double v3, v3

    .line 85
    aput-wide v3, v36, v7

    :cond_17
    if-lez v7, :cond_18

    const/4 v3, 0x0

    .line 86
    aget-wide v4, v35, v3

    aput-wide v4, v35, v7

    .line 87
    aget-wide v4, v1, v3

    aput-wide v4, v1, v7

    .line 88
    aget-wide v4, v28, v3

    aput-wide v4, v28, v7

    :cond_18
    add-int/lit8 v7, v7, 0x1

    move/from16 v30, v11

    goto :goto_f

    :cond_19
    move/from16 v11, v30

    move/from16 v3, v33

    const/4 v7, 0x0

    const/4 v9, 0x0

    :goto_10
    if-ge v7, v3, :cond_1b

    .line 89
    iget-object v4, v15, LM4/s;->a:LN4/g;

    invoke-virtual {v4, v7}, LN4/g;->f(I)LN4/h;

    move-result-object v4

    .line 90
    invoke-virtual {v4}, LN4/h;->l()I

    move-result v4

    if-nez v4, :cond_1a

    goto :goto_11

    :cond_1a
    const/4 v9, 0x1

    :goto_11
    add-int/lit8 v7, v7, 0x1

    goto :goto_10

    .line 91
    :cond_1b
    iget-object v4, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v4}, LO4/b;->N()Z

    move-result v4

    if-eqz v4, :cond_1c

    if-eqz v9, :cond_1c

    const/16 v20, 0x1

    goto :goto_12

    :cond_1c
    const/16 v20, 0x0

    .line 92
    :goto_12
    iget-object v4, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v4}, LO4/b;->L()Z

    move-result v12

    .line 93
    iget-object v4, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v4}, LO4/b;->M()Z

    move-result v9

    if-nez v12, :cond_1d

    if-eqz v9, :cond_1e

    :cond_1d
    const/4 v4, 0x0

    goto :goto_13

    :cond_1e
    move-object/from16 v25, v1

    move v10, v2

    move/from16 v38, v3

    move/from16 v46, v9

    move/from16 v30, v11

    move/from16 v50, v12

    move-object v12, v14

    move/from16 v44, v22

    move/from16 v49, v26

    move/from16 v11, v27

    move/from16 v39, v29

    move-object/from16 v26, v35

    move v14, v13

    move-object/from16 v29, v28

    move-object/from16 v28, v36

    goto/16 :goto_1d

    .line 94
    :goto_13
    aget-wide v5, v1, v4

    aget-wide v7, v28, v4

    iget-object v10, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v10}, LO4/e;->r1()I

    move-result v10

    move-object/from16 v25, v1

    move-object/from16 v1, p0

    move/from16 v38, v3

    move/from16 v30, v12

    move v12, v2

    move-wide v2, v5

    move/from16 v39, v29

    const/4 v6, 0x1

    move-object/from16 v29, v28

    move/from16 v28, v9

    const/4 v9, 0x0

    move-wide v4, v7

    const/4 v8, 0x1

    move v6, v10

    invoke-virtual/range {v1 .. v6}, LM4/s;->K(DDI)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v15, v1}, LM4/s;->I(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    .line 95
    invoke-virtual {v15, v0, v14, v12}, LM4/s;->L([D[DI)Ljava/util/Map;

    move-result-object v32

    .line 96
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->Q()Z

    move-result v10

    .line 97
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->R()Z

    move-result v7

    .line 98
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v9}, LO4/b;->A0(Z)V

    .line 99
    iget-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    if-nez v1, :cond_1f

    .line 100
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v8}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    .line 101
    :cond_1f
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->x1()[Ljava/lang/Double;

    move-result-object v3

    aget-wide v33, v35, v9

    aget-wide v40, v25, v9

    aget-wide v42, v29, v9

    move-object/from16 v1, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p6

    move v6, v13

    move/from16 v45, v7

    move/from16 v44, v22

    move v7, v11

    move/from16 v8, v27

    move/from16 v47, v10

    move/from16 v46, v28

    move-wide/from16 v9, v33

    move/from16 v48, v11

    move/from16 v22, v12

    move/from16 v49, v26

    move/from16 v50, v30

    move-object/from16 v26, v35

    move-object/from16 v28, v36

    move-wide/from16 v11, v40

    move/from16 v30, v13

    move-object/from16 v51, v14

    move-wide/from16 v13, v42

    invoke-virtual/range {v1 .. v14}, LM4/s;->x(Ljava/util/List;[Ljava/lang/Double;Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIDDD)V

    move-object/from16 v2, v32

    move-object/from16 v3, p1

    move-object/from16 v4, p6

    move/from16 v5, v22

    move/from16 v6, v30

    move/from16 v7, v31

    move-object/from16 v9, v28

    move-object v10, v0

    .line 102
    invoke-virtual/range {v1 .. v10}, LM4/s;->z(Ljava/util/Map;Landroid/graphics/Canvas;Landroid/graphics/Paint;IIII[D[D)V

    .line 103
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->I()Z

    move-result v1

    if-eqz v1, :cond_23

    .line 104
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->x1()[Ljava/lang/Double;

    move-result-object v7

    if-eqz v7, :cond_23

    .line 105
    iget-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 106
    array-length v8, v7

    const/4 v9, 0x0

    :goto_14
    if-ge v9, v8, :cond_23

    aget-object v1, v7, v9

    if-eqz v1, :cond_22

    const/4 v13, 0x0

    .line 107
    aget-wide v2, v25, v13

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    cmpg-double v6, v2, v4

    if-gtz v6, :cond_21

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    aget-wide v4, v29, v13

    cmpg-double v6, v2, v4

    if-gtz v6, :cond_21

    move/from16 v14, v30

    int-to-double v2, v14

    .line 108
    aget-wide v4, v26, v13

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v10

    aget-wide v32, v25, v13

    sub-double v10, v10, v32

    mul-double v4, v4, v10

    add-double/2addr v2, v4

    double-to-float v4, v2

    .line 109
    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2, v13}, LO4/e;->c1(I)I

    move-result v2

    .line 110
    iget-object v3, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v3, v1}, LO4/e;->q1(Ljava/lang/Double;)LO4/e$b;

    move-result-object v1

    if-eqz v1, :cond_20

    .line 111
    iget-object v2, v15, LM4/s;->h:Landroid/graphics/Paint;

    iget v3, v1, LO4/e$b;->a:I

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 112
    iget-object v2, v15, LM4/s;->h:Landroid/graphics/Paint;

    iget v1, v1, LO4/e$b;->b:I

    int-to-float v1, v1

    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    :goto_15
    move/from16 v11, v27

    goto :goto_16

    .line 113
    :cond_20
    iget-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 114
    iget-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2}, LO4/b;->g()F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    goto :goto_15

    :goto_16
    int-to-float v3, v11

    move/from16 v12, v48

    int-to-float v5, v12

    .line 115
    iget-object v6, v15, LM4/s;->h:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    move v2, v4

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    goto :goto_17

    :cond_21
    move/from16 v11, v27

    move/from16 v14, v30

    move/from16 v12, v48

    goto :goto_17

    :cond_22
    move/from16 v11, v27

    move/from16 v14, v30

    move/from16 v12, v48

    const/4 v13, 0x0

    :goto_17
    add-int/lit8 v9, v9, 0x1

    move/from16 v27, v11

    move/from16 v48, v12

    move/from16 v30, v14

    goto/16 :goto_14

    :cond_23
    move/from16 v11, v27

    move/from16 v14, v30

    move/from16 v12, v48

    const/4 v13, 0x0

    .line 116
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->K()Z

    move-result v1

    if-eqz v1, :cond_28

    move/from16 v10, v22

    const/4 v7, 0x0

    :goto_18
    if-ge v7, v10, :cond_27

    .line 117
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v7}, LO4/e;->Q1(I)[Ljava/lang/Double;

    move-result-object v8

    if-eqz v8, :cond_26

    .line 118
    iget-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 119
    iget-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2}, LO4/b;->g()F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 120
    iget-object v1, v15, LM4/s;->h:Landroid/graphics/Paint;

    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2, v7}, LO4/e;->c1(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 121
    array-length v9, v8

    const/4 v6, 0x0

    :goto_19
    if-ge v6, v9, :cond_26

    aget-object v1, v8, v6

    if-eqz v1, :cond_25

    .line 122
    aget-wide v2, v0, v7

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    cmpg-double v22, v2, v4

    if-gtz v22, :cond_25

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    move-object/from16 v5, v51

    aget-wide v32, v5, v7

    cmpg-double v4, v2, v32

    if-gtz v4, :cond_24

    int-to-double v2, v11

    .line 123
    aget-wide v32, v28, v7

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v34

    aget-wide v36, v0, v7

    sub-double v34, v34, v36

    mul-double v32, v32, v34

    sub-double v2, v2, v32

    double-to-float v4, v2

    int-to-float v2, v14

    move/from16 v3, v31

    int-to-float v1, v3

    .line 124
    iget-object v13, v15, LM4/s;->h:Landroid/graphics/Paint;

    move/from16 v22, v1

    move-object/from16 v1, p1

    move v3, v4

    move/from16 v27, v4

    move/from16 v4, v22

    move/from16 v30, v12

    move-object v12, v5

    move/from16 v5, v27

    move/from16 v22, v6

    move-object v6, v13

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    goto :goto_1a

    :cond_24
    move/from16 v22, v6

    move/from16 v30, v12

    move-object v12, v5

    goto :goto_1a

    :cond_25
    move/from16 v22, v6

    move/from16 v30, v12

    move-object/from16 v12, v51

    :goto_1a
    add-int/lit8 v6, v22, 0x1

    move-object/from16 v51, v12

    move/from16 v12, v30

    const/4 v13, 0x0

    goto :goto_19

    :cond_26
    move/from16 v30, v12

    move-object/from16 v12, v51

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v51, v12

    move/from16 v12, v30

    const/4 v13, 0x0

    goto/16 :goto_18

    :cond_27
    move/from16 v30, v12

    :goto_1b
    move-object/from16 v12, v51

    goto :goto_1c

    :cond_28
    move/from16 v30, v12

    move/from16 v10, v22

    goto :goto_1b

    .line 125
    :goto_1c
    iget-object v1, v15, LM4/s;->b:LO4/e;

    move/from16 v3, v45

    move/from16 v2, v47

    invoke-virtual {v1, v2, v3}, LO4/b;->C0(ZZ)V

    .line 126
    :goto_1d
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, v15, LM4/s;->i:Ljava/util/Map;

    move/from16 v9, v38

    const/4 v13, 0x0

    :goto_1e
    if-ge v13, v9, :cond_36

    .line 127
    iget-object v1, v15, LM4/s;->a:LN4/g;

    invoke-virtual {v1, v13}, LN4/g;->f(I)LN4/h;

    move-result-object v8

    .line 128
    invoke-virtual {v8}, LN4/h;->s()I

    move-result v22

    .line 129
    invoke-virtual {v8}, LN4/h;->l()I

    move-result v1

    if-nez v1, :cond_29

    move/from16 v38, v9

    move/from16 v52, v10

    move/from16 v35, v11

    move-object/from16 v51, v12

    goto/16 :goto_2b

    .line 130
    :cond_29
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v13}, LO4/b;->p(I)LO4/d;

    move-result-object v1

    move-object/from16 v27, v1

    check-cast v27, LO4/f;

    .line 131
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 132
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    int-to-float v2, v11

    int-to-double v5, v11

    .line 133
    aget-wide v3, v28, v22

    aget-wide v32, v0, v22

    mul-double v3, v3, v32

    add-double/2addr v3, v5

    double-to-float v3, v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v32

    .line 134
    new-instance v3, Ljava/util/LinkedList;

    invoke-direct {v3}, Ljava/util/LinkedList;-><init>()V

    .line 135
    iget-object v2, v15, LM4/s;->i:Ljava/util/Map;

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    monitor-enter v8

    .line 137
    :try_start_0
    aget-wide v33, v25, v22

    aget-wide v35, v29, v22

    invoke-virtual/range {v27 .. v27}, LO4/d;->h()Z

    move-result v37

    move-object v2, v8

    move-object/from16 v51, v12

    move-object v12, v3

    move-wide/from16 v3, v33

    move-wide/from16 v33, v5

    move-wide/from16 v5, v35

    move/from16 v35, v11

    move-object v11, v7

    move/from16 v7, v37

    invoke-virtual/range {v2 .. v7}, LN4/h;->r(DDZ)Ljava/util/SortedMap;

    move-result-object v2

    .line 138
    invoke-interface {v2}, Ljava/util/SortedMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v36

    const/16 v37, -0x1

    :goto_1f
    invoke-interface/range {v36 .. v36}, Ljava/util/Iterator;->hasNext()Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_31

    :try_start_1
    invoke-interface/range {v36 .. v36}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 139
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    .line 140
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    if-gez v37, :cond_2b

    .line 141
    :try_start_2
    invoke-virtual {v15, v5, v6}, LM4/a;->p(D)Z

    move-result v7

    if-eqz v7, :cond_2a

    invoke-virtual/range {p0 .. p0}, LM4/s;->M()Z

    move-result v7

    if-eqz v7, :cond_2b

    goto :goto_20

    :catchall_0
    move-exception v0

    move-object/from16 v36, v8

    goto/16 :goto_2c

    .line 142
    :cond_2a
    :goto_20
    invoke-virtual {v8, v3, v4}, LN4/h;->k(D)I

    move-result v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move/from16 v37, v7

    .line 143
    :cond_2b
    :try_start_3
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Double;

    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 144
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    invoke-interface {v11, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 145
    invoke-virtual {v15, v5, v6}, LM4/a;->p(D)Z

    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    if-nez v2, :cond_2d

    move-object/from16 v38, v8

    int-to-double v7, v14

    .line 146
    :try_start_4
    aget-wide v40, v26, v22

    aget-wide v42, v25, v22

    sub-double v3, v3, v42

    mul-double v40, v40, v3

    add-double v7, v7, v40

    double-to-float v3, v7

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    aget-wide v3, v28, v22

    aget-wide v7, v0, v22

    sub-double/2addr v5, v7

    mul-double v5, v5, v3

    sub-double v5, v33, v5

    if-nez v13, :cond_2c

    iget v7, v15, LM4/s;->j:F

    goto :goto_21

    :catchall_1
    move-exception v0

    move-object/from16 v36, v38

    goto/16 :goto_2c

    :cond_2c
    const/4 v7, 0x0

    :goto_21
    float-to-double v7, v7

    mul-double v3, v3, v7

    sub-double/2addr v5, v3

    double-to-float v2, v5

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_23

    :cond_2d
    move-object/from16 v38, v8

    .line 148
    :try_start_5
    invoke-virtual/range {p0 .. p0}, LM4/s;->M()Z

    move-result v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    if-eqz v5, :cond_2f

    int-to-double v5, v14

    .line 149
    :try_start_6
    aget-wide v7, v26, v22

    aget-wide v40, v25, v22

    sub-double v3, v3, v40

    mul-double v7, v7, v3

    add-double/2addr v5, v7

    double-to-float v3, v5

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    aget-wide v3, v28, v22

    aget-wide v5, v0, v22

    neg-double v5, v5

    mul-double v5, v5, v3

    sub-double v5, v33, v5

    if-nez v13, :cond_2e

    iget v7, v15, LM4/s;->j:F

    goto :goto_22

    :cond_2e
    const/4 v7, 0x0

    :goto_22
    float-to-double v7, v7

    mul-double v3, v3, v7

    sub-double/2addr v5, v3

    double-to-float v2, v5

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_23
    move-object/from16 v40, v1

    move/from16 v52, v10

    move-object/from16 v41, v38

    move/from16 v38, v9

    goto :goto_26

    .line 151
    :cond_2f
    :try_start_7
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    if-lez v2, :cond_30

    move-object/from16 v40, v1

    move-object/from16 v1, p0

    move-object/from16 v2, v38

    move-object/from16 v3, p1

    move-object/from16 v4, p6

    move-object/from16 v5, v40

    move-object/from16 v6, v27

    move/from16 v7, v32

    move-object/from16 v41, v38

    move v8, v13

    move/from16 v38, v9

    move-object/from16 v9, v24

    move/from16 v52, v10

    move/from16 v10, v37

    .line 152
    :try_start_8
    invoke-virtual/range {v1 .. v10}, LM4/s;->u(LN4/h;Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FILO4/e$a;I)V

    move-object/from16 v1, p0

    move-object/from16 v2, v40

    move-object v3, v11

    move/from16 v4, v32

    move v5, v13

    move/from16 v6, v37

    .line 153
    invoke-virtual/range {v1 .. v6}, LM4/s;->r(Ljava/util/List;Ljava/util/List;FII)[LM4/d;

    move-result-object v1

    .line 154
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 155
    invoke-interface/range {v40 .. v40}, Ljava/util/List;->clear()V

    .line 156
    invoke-interface {v11}, Ljava/util/List;->clear()V

    const/4 v6, -0x1

    goto :goto_25

    :catchall_2
    move-exception v0

    :goto_24
    move-object/from16 v36, v41

    goto/16 :goto_2c

    :cond_30
    move-object/from16 v40, v1

    move/from16 v52, v10

    move-object/from16 v41, v38

    move/from16 v38, v9

    move/from16 v6, v37

    :goto_25
    const/4 v1, 0x0

    .line 157
    invoke-virtual {v12, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    move/from16 v37, v6

    :goto_26
    move/from16 v9, v38

    move-object/from16 v1, v40

    move-object/from16 v8, v41

    move/from16 v10, v52

    goto/16 :goto_1f

    :catchall_3
    move-exception v0

    move-object/from16 v41, v38

    goto :goto_24

    :catchall_4
    move-exception v0

    move-object/from16 v41, v8

    goto :goto_24

    :cond_31
    move-object/from16 v40, v1

    move-object/from16 v41, v8

    move/from16 v38, v9

    move/from16 v52, v10

    .line 158
    invoke-virtual/range {v41 .. v41}, LN4/h;->h()I

    move-result v7

    if-lez v7, :cond_34

    .line 159
    invoke-virtual/range {v27 .. v27}, LO4/f;->v()I

    move-result v1

    move-object/from16 v10, p6

    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 160
    invoke-virtual/range {v27 .. v27}, LO4/f;->x()F

    move-result v1

    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 161
    invoke-virtual/range {v27 .. v27}, LO4/f;->w()Landroid/graphics/Paint$Align;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 162
    new-instance v8, Landroid/graphics/Rect;

    invoke-direct {v8}, Landroid/graphics/Rect;-><init>()V

    const/4 v9, 0x0

    :goto_27
    if-ge v9, v7, :cond_33

    int-to-double v1, v14

    .line 163
    aget-wide v3, v26, v22
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    move-object/from16 v6, v41

    .line 164
    :try_start_9
    invoke-virtual {v6, v9}, LN4/h;->i(I)D

    move-result-wide v41

    aget-wide v47, v25, v22

    sub-double v41, v41, v47

    mul-double v3, v3, v41

    add-double/2addr v1, v3

    double-to-float v4, v1

    .line 165
    aget-wide v1, v28, v22

    .line 166
    invoke-virtual {v6, v9}, LN4/h;->j(I)D

    move-result-wide v41

    aget-wide v47, v0, v22

    sub-double v41, v41, v47

    mul-double v1, v1, v41

    sub-double v1, v33, v1

    double-to-float v5, v1

    .line 167
    invoke-virtual {v6, v9}, LN4/h;->g(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v9}, LN4/h;->g(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v10, v1, v3, v2, v8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 168
    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    move-result v1

    int-to-float v1, v1

    add-float/2addr v1, v4

    cmpg-float v1, v4, v1

    if-gez v1, :cond_32

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->getHeight()I

    move-result v1

    int-to-float v1, v1

    cmpg-float v1, v5, v1

    if-gez v1, :cond_32

    .line 169
    invoke-virtual {v6, v9}, LN4/h;->g(I)Ljava/lang/String;

    move-result-object v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v36, v6

    move-object/from16 v6, p6

    :try_start_a
    invoke-virtual/range {v1 .. v6}, LM4/a;->i(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;)V

    goto :goto_28

    :catchall_5
    move-exception v0

    goto :goto_2c

    :catchall_6
    move-exception v0

    move-object/from16 v36, v6

    goto :goto_2c

    :cond_32
    move-object/from16 v36, v6

    :goto_28
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v41, v36

    goto :goto_27

    :cond_33
    :goto_29
    move-object/from16 v36, v41

    goto :goto_2a

    :cond_34
    move-object/from16 v10, p6

    goto :goto_29

    .line 170
    :goto_2a
    invoke-interface/range {v40 .. v40}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_35

    move-object/from16 v1, p0

    move-object/from16 v2, v36

    move-object/from16 v3, p1

    move-object/from16 v4, p6

    move-object/from16 v5, v40

    move-object/from16 v6, v27

    move/from16 v7, v32

    move v8, v13

    move-object/from16 v9, v24

    move/from16 v10, v37

    .line 171
    invoke-virtual/range {v1 .. v10}, LM4/s;->u(LN4/h;Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FILO4/e$a;I)V

    move-object/from16 v1, p0

    move-object/from16 v2, v40

    move-object v3, v11

    move/from16 v4, v32

    move v5, v13

    move/from16 v6, v37

    .line 172
    invoke-virtual/range {v1 .. v6}, LM4/s;->r(Ljava/util/List;Ljava/util/List;FII)[LM4/d;

    move-result-object v1

    .line 173
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 174
    :cond_35
    monitor-exit v36

    :goto_2b
    add-int/lit8 v13, v13, 0x1

    move/from16 v11, v35

    move/from16 v9, v38

    move-object/from16 v12, v51

    move/from16 v10, v52

    goto/16 :goto_1e

    :goto_2c
    monitor-exit v36
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    throw v0

    :cond_36
    move/from16 v52, v10

    move/from16 v35, v11

    move-object/from16 v51, v12

    .line 175
    iget-object v2, v15, LM4/s;->b:LO4/e;

    sub-int v7, p5, v35

    const/4 v9, 0x1

    invoke-virtual {v2}, LO4/e;->g1()I

    move-result v10

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move/from16 v4, p2

    move/from16 v5, v35

    move/from16 v6, p4

    move-object/from16 v8, p6

    invoke-virtual/range {v1 .. v10}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    .line 176
    iget-object v2, v15, LM4/s;->b:LO4/e;

    const/4 v1, 0x0

    aget v7, v17, v1

    invoke-virtual {v2}, LO4/e;->g1()I

    move-result v10

    move-object/from16 v1, p0

    move/from16 v5, p3

    invoke-virtual/range {v1 .. v10}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    .line 177
    sget-object v1, LO4/e$a;->b:LO4/e$a;

    move-object/from16 v13, v24

    if-ne v13, v1, :cond_37

    .line 178
    iget-object v2, v15, LM4/s;->b:LO4/e;

    move/from16 v11, p2

    sub-int v6, v14, v11

    move/from16 v12, p3

    sub-int v19, p5, v12

    const/4 v9, 0x1

    invoke-virtual {v2}, LO4/e;->g1()I

    move-result v10

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move/from16 v4, p2

    move/from16 v5, p3

    move/from16 v7, v19

    move-object/from16 v8, p6

    invoke-virtual/range {v1 .. v10}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    .line 179
    iget-object v2, v15, LM4/s;->b:LO4/e;

    aget v6, v17, v18

    invoke-virtual {v2}, LO4/e;->g1()I

    move-result v10

    move/from16 v4, v31

    invoke-virtual/range {v1 .. v10}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    goto :goto_2d

    :cond_37
    move/from16 v11, p2

    move/from16 v12, p3

    .line 180
    sget-object v1, LO4/e$a;->c:LO4/e$a;

    if-ne v13, v1, :cond_38

    .line 181
    iget-object v2, v15, LM4/s;->b:LO4/e;

    move/from16 v10, v31

    sub-int v6, p4, v10

    sub-int v17, p5, v12

    const/4 v9, 0x1

    invoke-virtual {v2}, LO4/e;->g1()I

    move-result v18

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move v4, v10

    move/from16 v5, p3

    move/from16 v7, v17

    move-object/from16 v8, p6

    move/from16 v10, v18

    invoke-virtual/range {v1 .. v10}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    .line 182
    iget-object v2, v15, LM4/s;->b:LO4/e;

    sub-int v6, v14, v11

    invoke-virtual {v2}, LO4/e;->g1()I

    move-result v10

    move/from16 v4, p2

    invoke-virtual/range {v1 .. v10}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    .line 183
    :cond_38
    :goto_2d
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->P()Z

    move-result v17

    .line 184
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->K()Z

    if-eqz v20, :cond_48

    const/4 v1, 0x0

    .line 185
    aget-wide v2, v25, v1

    aget-wide v4, v29, v1

    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->r1()I

    move-result v6

    move-object/from16 v1, p0

    invoke-virtual/range {v1 .. v6}, LM4/s;->K(DDI)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v15, v1}, LM4/s;->I(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    move-object/from16 v10, v51

    move/from16 v9, v52

    .line 186
    invoke-virtual {v15, v0, v10, v9}, LM4/s;->L([D[DI)Ljava/util/Map;

    move-result-object v18

    if-eqz v20, :cond_39

    .line 187
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->u1()I

    move-result v1

    move-object/from16 v8, p6

    invoke-virtual {v8, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 188
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->i()F

    move-result v1

    invoke-virtual {v8, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 189
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->s1()Landroid/graphics/Paint$Align;

    move-result-object v1

    invoke-virtual {v8, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    goto :goto_2e

    :cond_39
    move-object/from16 v8, p6

    .line 190
    :goto_2e
    iget-object v1, v15, LM4/s;->b:LO4/e;

    const/4 v7, 0x0

    invoke-virtual {v1, v7}, LO4/b;->x0(Z)V

    .line 191
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->x1()[Ljava/lang/Double;

    move-result-object v3

    aget-wide v32, v26, v7

    aget-wide v24, v25, v7

    aget-wide v26, v29, v7

    move-object/from16 v1, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p6

    move v6, v14

    const/16 v19, 0x0

    move/from16 v7, v30

    move/from16 v8, v35

    move/from16 v22, v9

    move-object/from16 v29, v10

    move-wide/from16 v9, v32

    move/from16 v53, v30

    move-wide/from16 v11, v24

    move-object/from16 v54, v13

    move/from16 v30, v14

    move-wide/from16 v13, v26

    invoke-virtual/range {v1 .. v14}, LM4/s;->x(Ljava/util/List;[Ljava/lang/Double;Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIDDD)V

    move-object/from16 v2, v18

    move-object/from16 v3, p1

    move-object/from16 v4, p6

    move/from16 v5, v22

    move/from16 v6, v30

    move/from16 v7, v31

    move-object/from16 v9, v28

    move-object v10, v0

    .line 192
    invoke-virtual/range {v1 .. v10}, LM4/s;->z(Ljava/util/Map;Landroid/graphics/Canvas;Landroid/graphics/Paint;IIII[D[D)V

    .line 193
    iget-object v1, v15, LM4/s;->b:LO4/e;

    move/from16 v2, v50

    invoke-virtual {v1, v2}, LO4/b;->y0(Z)V

    .line 194
    iget-object v1, v15, LM4/s;->b:LO4/e;

    move/from16 v2, v46

    invoke-virtual {v1, v2}, LO4/b;->z0(Z)V

    if-eqz v20, :cond_42

    .line 195
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->h()I

    move-result v1

    move-object/from16 v13, p6

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setColor(I)V

    move/from16 v14, v22

    const/4 v8, 0x0

    :goto_2f
    if-ge v8, v14, :cond_41

    .line 196
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v8}, LO4/e;->z1(I)Landroid/graphics/Paint$Align;

    move-result-object v9

    .line 197
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v8}, LO4/e;->Q1(I)[Ljava/lang/Double;

    move-result-object v10

    .line 198
    array-length v11, v10

    const/4 v12, 0x0

    :goto_30
    if-ge v12, v11, :cond_40

    aget-object v1, v10, v12

    .line 199
    aget-wide v2, v0, v8

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    cmpg-double v6, v2, v4

    if-gtz v6, :cond_3f

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    aget-wide v4, v29, v8

    cmpg-double v6, v2, v4

    if-gtz v6, :cond_3f

    move/from16 v7, v35

    int-to-double v2, v7

    .line 200
    aget-wide v4, v28, v8

    .line 201
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v18

    aget-wide v24, v0, v8

    sub-double v18, v18, v24

    mul-double v4, v4, v18

    sub-double/2addr v2, v4

    double-to-float v6, v2

    .line 202
    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2, v1, v8}, LO4/e;->O1(Ljava/lang/Double;I)Ljava/lang/String;

    move-result-object v18

    .line 203
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v8}, LO4/e;->K1(I)I

    move-result v1

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 204
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v8}, LO4/e;->G1(I)Landroid/graphics/Paint$Align;

    move-result-object v1

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 205
    sget-object v1, LO4/e$a;->b:LO4/e$a;

    move-object/from16 v5, v54

    if-ne v5, v1, :cond_3d

    .line 206
    sget-object v1, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    if-ne v9, v1, :cond_3b

    if-eqz v17, :cond_3a

    .line 207
    invoke-virtual {v15, v9}, LM4/s;->E(Landroid/graphics/Paint$Align;)I

    move-result v1

    move/from16 v4, v30

    add-int/2addr v1, v4

    int-to-float v2, v1

    int-to-float v3, v4

    move-object/from16 v1, p1

    move/from16 v19, v3

    move v3, v6

    move-object/from16 v22, v0

    move v0, v4

    move/from16 v4, v19

    move/from16 v19, v11

    move-object v11, v5

    move v5, v6

    move/from16 v24, v6

    move-object/from16 v6, p6

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    goto :goto_31

    :cond_3a
    move-object/from16 v22, v0

    move/from16 v24, v6

    move/from16 v19, v11

    move/from16 v0, v30

    move-object v11, v5

    :goto_31
    int-to-float v1, v0

    .line 208
    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2}, LO4/e;->L1()F

    move-result v2

    sub-float v4, v1, v2

    iget-object v1, v15, LM4/s;->b:LO4/e;

    .line 209
    invoke-virtual {v1}, LO4/e;->M1()F

    move-result v1

    sub-float v5, v24, v1

    iget-object v1, v15, LM4/s;->b:LO4/e;

    .line 210
    invoke-virtual {v1}, LO4/e;->I1()F

    move-result v24

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, v18

    move-object/from16 v6, p6

    move-object/from16 v25, v10

    move v10, v7

    move/from16 v7, v24

    .line 211
    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    move/from16 v27, v0

    move/from16 v0, v31

    goto/16 :goto_32

    :cond_3b
    move-object/from16 v22, v0

    move/from16 v24, v6

    move-object/from16 v25, v10

    move/from16 v19, v11

    move/from16 v0, v30

    move-object v11, v5

    move v10, v7

    move/from16 v7, v31

    if-eqz v17, :cond_3c

    int-to-float v2, v7

    .line 212
    invoke-virtual {v15, v9}, LM4/s;->E(Landroid/graphics/Paint$Align;)I

    move-result v1

    add-int/2addr v1, v7

    int-to-float v4, v1

    move-object/from16 v1, p1

    move/from16 v3, v24

    move/from16 v5, v24

    move-object/from16 v6, p6

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :cond_3c
    int-to-float v1, v7

    .line 213
    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2}, LO4/e;->L1()F

    move-result v2

    sub-float v4, v1, v2

    iget-object v1, v15, LM4/s;->b:LO4/e;

    .line 214
    invoke-virtual {v1}, LO4/e;->M1()F

    move-result v1

    sub-float v5, v24, v1

    iget-object v1, v15, LM4/s;->b:LO4/e;

    .line 215
    invoke-virtual {v1}, LO4/e;->I1()F

    move-result v24

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, v18

    move-object/from16 v6, p6

    move/from16 v27, v0

    move v0, v7

    move/from16 v7, v24

    .line 216
    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    goto :goto_32

    :cond_3d
    move-object/from16 v22, v0

    move/from16 v24, v6

    move-object/from16 v25, v10

    move/from16 v19, v11

    move/from16 v27, v30

    move/from16 v0, v31

    move-object v11, v5

    move v10, v7

    if-eqz v17, :cond_3e

    .line 217
    invoke-virtual {v15, v9}, LM4/s;->E(Landroid/graphics/Paint$Align;)I

    move-result v1

    sub-int v1, v0, v1

    int-to-float v2, v1

    int-to-float v4, v0

    move-object/from16 v1, p1

    move/from16 v3, v24

    move/from16 v5, v24

    move-object/from16 v6, p6

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :cond_3e
    add-int/lit8 v1, v0, 0xa

    int-to-float v4, v1

    .line 218
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->M1()F

    move-result v1

    sub-float v5, v24, v1

    iget-object v1, v15, LM4/s;->b:LO4/e;

    .line 219
    invoke-virtual {v1}, LO4/e;->I1()F

    move-result v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, v18

    move-object/from16 v6, p6

    .line 220
    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    goto :goto_32

    :cond_3f
    move-object/from16 v22, v0

    move-object/from16 v25, v10

    move/from16 v19, v11

    move/from16 v27, v30

    move/from16 v0, v31

    move/from16 v10, v35

    move-object/from16 v11, v54

    :goto_32
    add-int/lit8 v12, v12, 0x1

    move/from16 v31, v0

    move/from16 v35, v10

    move-object/from16 v54, v11

    move/from16 v11, v19

    move-object/from16 v0, v22

    move-object/from16 v10, v25

    move/from16 v30, v27

    goto/16 :goto_30

    :cond_40
    move-object/from16 v22, v0

    move/from16 v27, v30

    move/from16 v0, v31

    move/from16 v10, v35

    move-object/from16 v11, v54

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v0, v22

    goto/16 :goto_2f

    :cond_41
    :goto_33
    move/from16 v27, v30

    move/from16 v0, v31

    move/from16 v10, v35

    move-object/from16 v11, v54

    goto :goto_34

    :cond_42
    move-object/from16 v13, p6

    move/from16 v14, v22

    goto :goto_33

    :goto_34
    if-eqz v20, :cond_47

    .line 221
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->h()I

    move-result v1

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 222
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->X0()F

    move-result v8

    .line 223
    invoke-virtual {v13, v8}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 224
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 225
    sget-object v1, LO4/e$a;->b:LO4/e$a;

    if-ne v11, v1, :cond_46

    .line 226
    iget-object v1, v15, LM4/s;->b:LO4/e;

    .line 227
    invoke-virtual {v1}, LO4/e;->y1()Ljava/lang/String;

    move-result-object v3

    div-int/lit8 v1, p4, 0x2

    move/from16 v9, p2

    add-int/2addr v1, v9

    int-to-float v12, v1

    int-to-float v1, v10

    iget-object v2, v15, LM4/s;->b:LO4/e;

    .line 228
    invoke-virtual {v2}, LO4/b;->i()F

    move-result v2

    const/high16 v4, 0x40800000    # 4.0f

    mul-float v2, v2, v4

    const/high16 v4, 0x40400000    # 3.0f

    div-float/2addr v2, v4

    add-float/2addr v1, v2

    iget-object v2, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v2}, LO4/e;->v1()F

    move-result v2

    add-float/2addr v1, v2

    add-float v5, v1, v8

    const/4 v7, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move v4, v12

    move-object/from16 v6, p6

    .line 229
    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    const/4 v7, 0x0

    :goto_35
    if-ge v7, v14, :cond_44

    .line 230
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v7}, LO4/e;->z1(I)Landroid/graphics/Paint$Align;

    move-result-object v1

    .line 231
    sget-object v2, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    if-ne v1, v2, :cond_43

    .line 232
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v7}, LO4/e;->T1(I)Ljava/lang/String;

    move-result-object v3

    int-to-float v1, v9

    add-float v4, v1, v8

    div-int/lit8 v1, p5, 0x2

    move/from16 v6, p3

    add-int/2addr v1, v6

    int-to-float v5, v1

    const/high16 v17, -0x3d4c0000    # -90.0f

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v35, v10

    move v10, v6

    move-object/from16 v6, p6

    move/from16 v22, v14

    move v14, v7

    move/from16 v7, v17

    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    move/from16 v18, v39

    goto :goto_36

    :cond_43
    move/from16 v35, v10

    move/from16 v22, v14

    move/from16 v10, p3

    move v14, v7

    .line 233
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1, v14}, LO4/e;->T1(I)Ljava/lang/String;

    move-result-object v3

    move/from16 v7, v39

    int-to-float v4, v7

    div-int/lit8 v1, p5, 0x2

    add-int/2addr v1, v10

    int-to-float v5, v1

    const/high16 v17, -0x3d4c0000    # -90.0f

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v6, p6

    move/from16 v18, v7

    move/from16 v7, v17

    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    :goto_36
    add-int/lit8 v7, v14, 0x1

    move/from16 v39, v18

    move/from16 v14, v22

    move/from16 v10, v35

    goto :goto_35

    :cond_44
    move/from16 v35, v10

    move/from16 v22, v14

    move/from16 v10, p3

    .line 234
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->f()F

    move-result v1

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 235
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->e()Ljava/lang/String;

    move-result-object v3

    int-to-float v1, v10

    iget-object v2, v15, LM4/s;->b:LO4/e;

    .line 236
    invoke-virtual {v2}, LO4/b;->f()F

    move-result v2

    add-float v5, v1, v2

    const/4 v7, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move v4, v12

    move-object/from16 v6, p6

    .line 237
    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    :cond_45
    move/from16 v14, v53

    goto/16 :goto_37

    :cond_46
    move/from16 v9, p2

    move/from16 v35, v10

    move/from16 v22, v14

    move/from16 v10, p3

    .line 238
    sget-object v1, LO4/e$a;->c:LO4/e$a;

    if-ne v11, v1, :cond_45

    .line 239
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->y1()Ljava/lang/String;

    move-result-object v3

    div-int/lit8 v1, p4, 0x2

    add-int/2addr v1, v9

    int-to-float v4, v1

    move/from16 v1, v49

    int-to-float v1, v1

    sub-float/2addr v1, v8

    iget-object v2, v15, LM4/s;->b:LO4/e;

    .line 240
    invoke-virtual {v2}, LO4/e;->v1()F

    move-result v2

    add-float v5, v1, v2

    const/high16 v7, -0x3d4c0000    # -90.0f

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v6, p6

    .line 241
    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 242
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/e;->S1()Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v1, v0, 0x14

    int-to-float v4, v1

    div-int/lit8 v12, p5, 0x2

    add-int v1, v10, v12

    int-to-float v5, v1

    const/4 v7, 0x0

    move-object/from16 v1, p0

    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 243
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->f()F

    move-result v1

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 244
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->e()Ljava/lang/String;

    move-result-object v3

    int-to-float v1, v9

    add-float v4, v1, v8

    move/from16 v14, v53

    add-int v6, v14, v12

    int-to-float v5, v6

    move-object/from16 v1, p0

    move-object/from16 v6, p6

    invoke-virtual/range {v1 .. v7}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    goto :goto_37

    :cond_47
    move/from16 v35, v10

    move/from16 v22, v14

    move/from16 v14, v53

    move/from16 v10, p3

    goto :goto_37

    :cond_48
    move v10, v12

    move-object v11, v13

    move/from16 v27, v14

    move/from16 v14, v30

    move/from16 v0, v31

    move/from16 v22, v52

    move-object/from16 v13, p6

    .line 245
    :goto_37
    sget-object v1, LO4/e$a;->b:LO4/e$a;

    if-ne v11, v1, :cond_4a

    .line 246
    iget-object v3, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v3}, LO4/e;->v1()F

    move-result v1

    float-to-int v1, v1

    add-int v7, v10, v1

    const/4 v12, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, v21

    move/from16 v5, v27

    move v6, v0

    move/from16 v8, p4

    move/from16 v9, p5

    move/from16 v55, v35

    move/from16 v10, v16

    move/from16 v24, v14

    move-object v14, v11

    move-object/from16 v11, p6

    invoke-virtual/range {v1 .. v12}, LM4/a;->e(Landroid/graphics/Canvas;LO4/b;[Ljava/lang/String;IIIIIILandroid/graphics/Paint;Z)I

    :cond_49
    move-object/from16 v7, p1

    move-object/from16 v54, v14

    move/from16 v56, v44

    const/4 v8, 0x0

    goto :goto_38

    :cond_4a
    move/from16 v24, v14

    move/from16 v55, v35

    move-object v14, v11

    .line 247
    sget-object v1, LO4/e$a;->c:LO4/e$a;

    if-ne v14, v1, :cond_49

    move/from16 v12, v44

    int-to-float v11, v12

    move-object/from16 v9, p1

    const/4 v8, 0x1

    .line 248
    invoke-virtual {v15, v9, v11, v8}, LM4/s;->X(Landroid/graphics/Canvas;FZ)V

    .line 249
    iget-object v3, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v3}, LO4/e;->v1()F

    move-result v1

    float-to-int v1, v1

    add-int v7, v10, v1

    const/16 v17, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, v21

    move/from16 v5, v27

    move v6, v0

    const/4 v10, 0x1

    move/from16 v8, p4

    move/from16 v9, p5

    move/from16 v10, v16

    move-object/from16 v54, v14

    move v14, v11

    move-object/from16 v11, p6

    move/from16 v56, v12

    move/from16 v12, v17

    invoke-virtual/range {v1 .. v12}, LM4/a;->e(Landroid/graphics/Canvas;LO4/b;[Ljava/lang/String;IIIIIILandroid/graphics/Paint;Z)I

    move-object/from16 v7, p1

    const/4 v8, 0x0

    .line 250
    invoke-virtual {v15, v7, v14, v8}, LM4/s;->X(Landroid/graphics/Canvas;FZ)V

    .line 251
    :goto_38
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->H()Z

    move-result v1

    if-eqz v1, :cond_4e

    .line 252
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->w()I

    move-result v1

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setColor(I)V

    move/from16 v1, v27

    int-to-float v9, v1

    move/from16 v10, v55

    int-to-float v10, v10

    int-to-float v0, v0

    move-object/from16 v1, p1

    move v2, v9

    move v3, v10

    move v4, v0

    move v5, v10

    move-object/from16 v6, p6

    .line 253
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 254
    iget-object v1, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v1}, LO4/b;->x()I

    move-result v1

    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setColor(I)V

    move/from16 v2, v22

    const/4 v1, 0x0

    const/4 v11, 0x0

    :goto_39
    if-ge v1, v2, :cond_4c

    if-nez v11, :cond_4c

    .line 255
    iget-object v3, v15, LM4/s;->b:LO4/e;

    invoke-virtual {v3, v1}, LO4/e;->z1(I)Landroid/graphics/Paint$Align;

    move-result-object v3

    sget-object v4, Landroid/graphics/Paint$Align;->RIGHT:Landroid/graphics/Paint$Align;

    if-ne v3, v4, :cond_4b

    const/4 v11, 0x1

    goto :goto_3a

    :cond_4b
    const/4 v11, 0x0

    :goto_3a
    add-int/lit8 v1, v1, 0x1

    goto :goto_39

    .line 256
    :cond_4c
    sget-object v1, LO4/e$a;->b:LO4/e$a;

    move-object/from16 v2, v54

    if-ne v2, v1, :cond_4d

    move/from16 v1, v24

    int-to-float v8, v1

    move-object/from16 v1, p1

    move v2, v9

    move v3, v8

    move v4, v9

    move v5, v10

    move-object/from16 v6, p6

    .line 257
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    if-eqz v11, :cond_4e

    move-object/from16 v1, p1

    move v2, v0

    move v3, v8

    move v4, v0

    move v5, v10

    move-object/from16 v6, p6

    .line 258
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    goto :goto_3b

    :cond_4d
    move/from16 v1, v24

    .line 259
    sget-object v3, LO4/e$a;->c:LO4/e$a;

    if-ne v2, v3, :cond_4e

    int-to-float v3, v1

    move-object/from16 v1, p1

    move v2, v0

    move v4, v0

    move v5, v10

    move-object/from16 v6, p6

    .line 260
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :cond_4e
    :goto_3b
    if-eqz v23, :cond_4f

    move/from16 v0, v56

    int-to-float v0, v0

    const/4 v1, 0x1

    .line 261
    invoke-virtual {v15, v7, v0, v1}, LM4/s;->X(Landroid/graphics/Canvas;FZ)V

    :cond_4f
    return-void
.end method

.method public o(LN4/c;)LN4/e;
    .locals 8

    .line 1
    iget-object v0, p0, LM4/s;->i:Ljava/util/Map;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, -0x1

    .line 10
    .line 11
    move v2, v0

    .line 12
    :goto_0
    if-ltz v2, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, LM4/s;->i:Ljava/util/Map;

    .line 15
    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, LM4/s;->i:Ljava/util/Map;

    .line 27
    .line 28
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, LM4/d;

    .line 55
    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    invoke-virtual {v1}, LM4/d;->a()Landroid/graphics/RectF;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-eqz v4, :cond_0

    .line 63
    .line 64
    invoke-virtual {p1}, LN4/c;->a()F

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    invoke-virtual {p1}, LN4/c;->b()F

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    invoke-virtual {v4, v5, v6}, Landroid/graphics/RectF;->contains(FF)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_0

    .line 77
    .line 78
    new-instance p1, LN4/e;

    .line 79
    .line 80
    invoke-virtual {v1}, LM4/d;->b()D

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    invoke-virtual {v1}, LM4/d;->c()D

    .line 85
    .line 86
    .line 87
    move-result-wide v6

    .line 88
    move-object v1, p1

    .line 89
    invoke-direct/range {v1 .. v7}, LN4/e;-><init>(IIDD)V

    .line 90
    .line 91
    .line 92
    return-object p1

    .line 93
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_2
    invoke-super {p0, p1}, LM4/a;->o(LN4/c;)LN4/e;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1
.end method

.method public abstract r(Ljava/util/List;Ljava/util/List;FII)[LM4/d;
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
.end method

.method public s(Landroid/graphics/Canvas;LN4/h;LO4/f;Landroid/graphics/Paint;Ljava/util/List;II)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "LN4/h;",
            "LO4/f;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    move-object/from16 v9, p5

    .line 6
    .line 7
    move/from16 v10, p7

    .line 8
    .line 9
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v11, 0x0

    .line 14
    const/4 v12, 0x2

    .line 15
    if-le v0, v12, :cond_4

    .line 16
    .line 17
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Float;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v13, 0x1

    .line 28
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/Float;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v14, 0x0

    .line 39
    :goto_0
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-ge v14, v2, :cond_5

    .line 44
    .line 45
    if-ne v14, v12, :cond_1

    .line 46
    .line 47
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Ljava/lang/Float;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Ljava/lang/Float;

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    sub-float/2addr v2, v3

    .line 68
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-virtual/range {p3 .. p3}, LO4/f;->B()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    int-to-float v3, v3

    .line 77
    const/4 v15, 0x3

    .line 78
    cmpl-float v2, v2, v3

    .line 79
    .line 80
    if-gtz v2, :cond_0

    .line 81
    .line 82
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Ljava/lang/Float;

    .line 87
    .line 88
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Ljava/lang/Float;

    .line 97
    .line 98
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    sub-float/2addr v2, v3

    .line 103
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-virtual/range {p3 .. p3}, LO4/f;->B()I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    int-to-float v3, v3

    .line 112
    cmpl-float v2, v2, v3

    .line 113
    .line 114
    if-lez v2, :cond_3

    .line 115
    .line 116
    :cond_0
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v8, v10}, LN4/h;->w(I)D

    .line 121
    .line 122
    .line 123
    move-result-wide v1

    .line 124
    invoke-virtual {v7, v0, v1, v2}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Ljava/lang/Float;

    .line 133
    .line 134
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Ljava/lang/Float;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    sub-float v4, v0, v1

    .line 153
    .line 154
    const/4 v6, 0x0

    .line 155
    move-object/from16 v0, p0

    .line 156
    .line 157
    move-object/from16 v1, p1

    .line 158
    .line 159
    move-object/from16 v5, p4

    .line 160
    .line 161
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 162
    .line 163
    .line 164
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    add-int/lit8 v1, v10, 0x1

    .line 169
    .line 170
    invoke-virtual {v8, v1}, LN4/h;->w(I)D

    .line 171
    .line 172
    .line 173
    move-result-wide v1

    .line 174
    invoke-virtual {v7, v0, v1, v2}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Ljava/lang/Float;

    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    check-cast v0, Ljava/lang/Float;

    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    sub-float v4, v0, v1

    .line 203
    .line 204
    move-object/from16 v0, p0

    .line 205
    .line 206
    move-object/from16 v1, p1

    .line 207
    .line 208
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 209
    .line 210
    .line 211
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    check-cast v0, Ljava/lang/Float;

    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    check-cast v1, Ljava/lang/Float;

    .line 226
    .line 227
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    goto/16 :goto_1

    .line 232
    .line 233
    :cond_1
    if-le v14, v12, :cond_3

    .line 234
    .line 235
    invoke-interface {v9, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    check-cast v2, Ljava/lang/Float;

    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    sub-float/2addr v2, v0

    .line 246
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    invoke-virtual/range {p3 .. p3}, LO4/f;->B()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    int-to-float v3, v3

    .line 255
    cmpl-float v2, v2, v3

    .line 256
    .line 257
    if-gtz v2, :cond_2

    .line 258
    .line 259
    add-int/lit8 v2, v14, 0x1

    .line 260
    .line 261
    invoke-interface {v9, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    check-cast v2, Ljava/lang/Float;

    .line 266
    .line 267
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    sub-float/2addr v2, v1

    .line 272
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    invoke-virtual/range {p3 .. p3}, LO4/f;->B()I

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    int-to-float v3, v3

    .line 281
    cmpl-float v2, v2, v3

    .line 282
    .line 283
    if-lez v2, :cond_3

    .line 284
    .line 285
    :cond_2
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    div-int/lit8 v1, v14, 0x2

    .line 290
    .line 291
    add-int/2addr v1, v10

    .line 292
    invoke-virtual {v8, v1}, LN4/h;->w(I)D

    .line 293
    .line 294
    .line 295
    move-result-wide v1

    .line 296
    invoke-virtual {v7, v0, v1, v2}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-interface {v9, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    check-cast v0, Ljava/lang/Float;

    .line 305
    .line 306
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    add-int/lit8 v15, v14, 0x1

    .line 311
    .line 312
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    check-cast v0, Ljava/lang/Float;

    .line 317
    .line 318
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    sub-float v4, v0, v1

    .line 327
    .line 328
    const/4 v6, 0x0

    .line 329
    move-object/from16 v0, p0

    .line 330
    .line 331
    move-object/from16 v1, p1

    .line 332
    .line 333
    move-object/from16 v5, p4

    .line 334
    .line 335
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 336
    .line 337
    .line 338
    invoke-interface {v9, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    check-cast v0, Ljava/lang/Float;

    .line 343
    .line 344
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    check-cast v1, Ljava/lang/Float;

    .line 353
    .line 354
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    :cond_3
    :goto_1
    add-int/lit8 v14, v14, 0x2

    .line 359
    .line 360
    goto/16 :goto_0

    .line 361
    .line 362
    :cond_4
    :goto_2
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    if-ge v11, v0, :cond_5

    .line 367
    .line 368
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    div-int/lit8 v1, v11, 0x2

    .line 373
    .line 374
    add-int/2addr v1, v10

    .line 375
    invoke-virtual {v8, v1}, LN4/h;->w(I)D

    .line 376
    .line 377
    .line 378
    move-result-wide v1

    .line 379
    invoke-virtual {v7, v0, v1, v2}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    check-cast v0, Ljava/lang/Float;

    .line 388
    .line 389
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 390
    .line 391
    .line 392
    move-result v3

    .line 393
    add-int/lit8 v0, v11, 0x1

    .line 394
    .line 395
    invoke-interface {v9, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    check-cast v0, Ljava/lang/Float;

    .line 400
    .line 401
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 406
    .line 407
    .line 408
    move-result v1

    .line 409
    sub-float v4, v0, v1

    .line 410
    .line 411
    const/4 v6, 0x0

    .line 412
    move-object/from16 v0, p0

    .line 413
    .line 414
    move-object/from16 v1, p1

    .line 415
    .line 416
    move-object/from16 v5, p4

    .line 417
    .line 418
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 419
    .line 420
    .line 421
    add-int/lit8 v11, v11, 0x2

    .line 422
    .line 423
    goto :goto_2

    .line 424
    :cond_5
    return-void
.end method

.method public t(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V
    .locals 9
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
    move-object v0, p0

    .line 2
    move-object v5, p4

    .line 3
    invoke-virtual {p0, p4}, LM4/s;->N(LO4/d;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LM4/s;->F()LM4/q;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    move-object v2, p1

    .line 16
    move-object v3, p2

    .line 17
    move-object v4, p3

    .line 18
    move-object v5, p4

    .line 19
    move v6, p5

    .line 20
    move v7, p6

    .line 21
    move/from16 v8, p7

    .line 22
    .line 23
    invoke-virtual/range {v1 .. v8}, LM4/q;->v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public u(LN4/h;Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FILO4/e$a;I)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/h;",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "LO4/f;",
            "FI",
            "LO4/e$a;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v8, p3

    .line 2
    .line 3
    invoke-virtual/range {p5 .. p5}, LO4/d;->g()LO4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v9

    .line 7
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Paint;->getStrokeCap()Landroid/graphics/Paint$Cap;

    .line 8
    .line 9
    .line 10
    move-result-object v10

    .line 11
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Paint;->getStrokeJoin()Landroid/graphics/Paint$Join;

    .line 12
    .line 13
    .line 14
    move-result-object v11

    .line 15
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 16
    .line 17
    .line 18
    move-result v12

    .line 19
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Paint;->getPathEffect()Landroid/graphics/PathEffect;

    .line 20
    .line 21
    .line 22
    move-result-object v13

    .line 23
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    .line 24
    .line 25
    .line 26
    move-result-object v14

    .line 27
    if-eqz v9, :cond_1

    .line 28
    .line 29
    invoke-virtual {v9}, LO4/a;->b()[F

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Landroid/graphics/DashPathEffect;

    .line 36
    .line 37
    invoke-virtual {v9}, LO4/a;->b()[F

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v9}, LO4/a;->e()F

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-direct {v0, v1, v2}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 46
    .line 47
    .line 48
    :goto_0
    move-object v5, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    goto :goto_0

    .line 52
    :goto_1
    invoke-virtual {v9}, LO4/a;->a()Landroid/graphics/Paint$Cap;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v9}, LO4/a;->c()Landroid/graphics/Paint$Join;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v9}, LO4/a;->d()F

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    sget-object v4, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 65
    .line 66
    move-object v0, p0

    .line 67
    move-object/from16 v6, p3

    .line 68
    .line 69
    invoke-virtual/range {v0 .. v6}, LM4/s;->S(Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLandroid/graphics/Paint$Style;Landroid/graphics/PathEffect;Landroid/graphics/Paint;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    move-object v0, p0

    .line 73
    move-object/from16 v1, p2

    .line 74
    .line 75
    move-object/from16 v2, p3

    .line 76
    .line 77
    move-object/from16 v3, p4

    .line 78
    .line 79
    move-object/from16 v4, p5

    .line 80
    .line 81
    move/from16 v5, p6

    .line 82
    .line 83
    move/from16 v6, p7

    .line 84
    .line 85
    move/from16 v7, p9

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v7}, LM4/s;->v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V

    .line 88
    .line 89
    .line 90
    invoke-virtual/range {v0 .. v7}, LM4/s;->t(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V

    .line 91
    .line 92
    .line 93
    invoke-virtual/range {p5 .. p5}, LO4/f;->A()F

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 98
    .line 99
    .line 100
    sget-object v0, LO4/e$a;->b:LO4/e$a;

    .line 101
    .line 102
    move-object/from16 v1, p8

    .line 103
    .line 104
    if-ne v1, v0, :cond_2

    .line 105
    .line 106
    sget-object v0, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 107
    .line 108
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_2
    sget-object v0, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 113
    .line 114
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 115
    .line 116
    .line 117
    :goto_2
    invoke-virtual/range {p5 .. p5}, LO4/f;->G()Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_3

    .line 122
    .line 123
    invoke-virtual/range {p5 .. p5}, LO4/f;->z()Landroid/graphics/Paint$Align;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 128
    .line 129
    .line 130
    move-object v0, p0

    .line 131
    move-object/from16 v1, p2

    .line 132
    .line 133
    move-object/from16 v2, p1

    .line 134
    .line 135
    move-object/from16 v3, p5

    .line 136
    .line 137
    move-object/from16 v4, p3

    .line 138
    .line 139
    move-object/from16 v5, p4

    .line 140
    .line 141
    move/from16 v6, p7

    .line 142
    .line 143
    move/from16 v7, p9

    .line 144
    .line 145
    invoke-virtual/range {v0 .. v7}, LM4/s;->s(Landroid/graphics/Canvas;LN4/h;LO4/f;Landroid/graphics/Paint;Ljava/util/List;II)V

    .line 146
    .line 147
    .line 148
    :cond_3
    if-eqz v9, :cond_4

    .line 149
    .line 150
    move-object v0, p0

    .line 151
    move-object v1, v10

    .line 152
    move-object v2, v11

    .line 153
    move v3, v12

    .line 154
    move-object v4, v14

    .line 155
    move-object v5, v13

    .line 156
    move-object/from16 v6, p3

    .line 157
    .line 158
    invoke-virtual/range {v0 .. v6}, LM4/s;->S(Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLandroid/graphics/Paint$Style;Landroid/graphics/PathEffect;Landroid/graphics/Paint;)V

    .line 159
    .line 160
    .line 161
    :cond_4
    return-void
.end method

.method public abstract v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V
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
.end method

.method public w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V
    .locals 1

    .line 1
    iget-object v0, p0, LM4/s;->b:LO4/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LO4/e;->h1()LO4/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LO4/e$a;->b()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    neg-int v0, v0

    .line 12
    int-to-float v0, v0

    .line 13
    add-float/2addr v0, p6

    .line 14
    const/4 p6, 0x0

    .line 15
    cmpl-float p6, v0, p6

    .line 16
    .line 17
    if-eqz p6, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v0, p3, p4}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual/range {p0 .. p5}, LM4/a;->i(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 23
    .line 24
    .line 25
    if-eqz p6, :cond_1

    .line 26
    .line 27
    neg-float p2, v0

    .line 28
    invoke-virtual {p1, p2, p3, p4}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public x(Ljava/util/List;[Ljava/lang/Double;Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIDDD)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;[",
            "Ljava/lang/Double;",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "IIIDDD)V"
        }
    .end annotation

    .line 1
    move-object/from16 v14, p0

    .line 2
    .line 3
    move/from16 v7, p7

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v8

    .line 9
    iget-object v0, v14, LM4/s;->b:LO4/e;

    .line 10
    .line 11
    invoke-virtual {v0}, LO4/b;->Q()Z

    .line 12
    .line 13
    .line 14
    move-result v9

    .line 15
    iget-object v0, v14, LM4/s;->b:LO4/e;

    .line 16
    .line 17
    invoke-virtual {v0}, LO4/b;->M()Z

    .line 18
    .line 19
    .line 20
    move-result v10

    .line 21
    if-eqz v10, :cond_0

    .line 22
    .line 23
    iget-object v0, v14, LM4/s;->h:Landroid/graphics/Paint;

    .line 24
    .line 25
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v14, LM4/s;->h:Landroid/graphics/Paint;

    .line 31
    .line 32
    const/high16 v1, 0x40000000    # 2.0f

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v0, v14, LM4/s;->b:LO4/e;

    .line 38
    .line 39
    invoke-virtual {v0}, LO4/b;->P()Z

    .line 40
    .line 41
    .line 42
    move-result v11

    .line 43
    const/4 v13, 0x0

    .line 44
    :goto_0
    if-ge v13, v8, :cond_4

    .line 45
    .line 46
    move-object/from16 v15, p1

    .line 47
    .line 48
    invoke-interface {v15, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Ljava/lang/Double;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    move/from16 v6, p5

    .line 59
    .line 60
    int-to-double v2, v6

    .line 61
    sub-double v4, v0, p10

    .line 62
    .line 63
    mul-double v4, v4, p8

    .line 64
    .line 65
    add-double/2addr v2, v4

    .line 66
    double-to-float v5, v2

    .line 67
    if-eqz v9, :cond_2

    .line 68
    .line 69
    iget-object v2, v14, LM4/s;->b:LO4/e;

    .line 70
    .line 71
    invoke-virtual {v2}, LO4/e;->u1()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    move-object/from16 v4, p4

    .line 76
    .line 77
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 78
    .line 79
    .line 80
    const/high16 v2, 0x40400000    # 3.0f

    .line 81
    .line 82
    if-eqz v11, :cond_1

    .line 83
    .line 84
    int-to-float v3, v7

    .line 85
    iget-object v12, v14, LM4/s;->b:LO4/e;

    .line 86
    .line 87
    invoke-virtual {v12}, LO4/b;->i()F

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    div-float/2addr v12, v2

    .line 92
    add-float v20, v3, v12

    .line 93
    .line 94
    move-object/from16 v16, p3

    .line 95
    .line 96
    move/from16 v17, v5

    .line 97
    .line 98
    move/from16 v18, v3

    .line 99
    .line 100
    move/from16 v19, v5

    .line 101
    .line 102
    move-object/from16 v21, p4

    .line 103
    .line 104
    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 105
    .line 106
    .line 107
    :cond_1
    iget-object v3, v14, LM4/s;->b:LO4/e;

    .line 108
    .line 109
    invoke-virtual {v3}, LO4/e;->p1()Ljava/text/NumberFormat;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v14, v3, v0, v1}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    int-to-float v0, v7

    .line 118
    iget-object v1, v14, LM4/s;->b:LO4/e;

    .line 119
    .line 120
    invoke-virtual {v1}, LO4/b;->i()F

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    const/high16 v12, 0x40800000    # 4.0f

    .line 125
    .line 126
    mul-float v1, v1, v12

    .line 127
    .line 128
    div-float/2addr v1, v2

    .line 129
    add-float/2addr v0, v1

    .line 130
    iget-object v1, v14, LM4/s;->b:LO4/e;

    .line 131
    .line 132
    invoke-virtual {v1}, LO4/e;->v1()F

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    add-float v12, v0, v1

    .line 137
    .line 138
    iget-object v0, v14, LM4/s;->b:LO4/e;

    .line 139
    .line 140
    invoke-virtual {v0}, LO4/e;->t1()F

    .line 141
    .line 142
    .line 143
    move-result v16

    .line 144
    move-object/from16 v0, p0

    .line 145
    .line 146
    move-object/from16 v1, p3

    .line 147
    .line 148
    move-object v2, v3

    .line 149
    move v3, v5

    .line 150
    move v4, v12

    .line 151
    move v12, v5

    .line 152
    move-object/from16 v5, p4

    .line 153
    .line 154
    move/from16 v6, v16

    .line 155
    .line 156
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 157
    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_2
    move v12, v5

    .line 161
    :goto_1
    if-eqz v10, :cond_3

    .line 162
    .line 163
    iget-object v0, v14, LM4/s;->h:Landroid/graphics/Paint;

    .line 164
    .line 165
    iget-object v1, v14, LM4/s;->b:LO4/e;

    .line 166
    .line 167
    const/4 v2, 0x0

    .line 168
    invoke-virtual {v1, v2}, LO4/e;->c1(I)I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 173
    .line 174
    .line 175
    int-to-float v0, v7

    .line 176
    move/from16 v6, p6

    .line 177
    .line 178
    int-to-float v1, v6

    .line 179
    iget-object v3, v14, LM4/s;->h:Landroid/graphics/Paint;

    .line 180
    .line 181
    move-object/from16 v16, p3

    .line 182
    .line 183
    move/from16 v17, v12

    .line 184
    .line 185
    move/from16 v18, v0

    .line 186
    .line 187
    move/from16 v19, v12

    .line 188
    .line 189
    move/from16 v20, v1

    .line 190
    .line 191
    move-object/from16 v21, v3

    .line 192
    .line 193
    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_3
    move/from16 v6, p6

    .line 198
    .line 199
    const/4 v2, 0x0

    .line 200
    :goto_2
    add-int/lit8 v13, v13, 0x1

    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_4
    move/from16 v6, p6

    .line 205
    .line 206
    move-object/from16 v0, p0

    .line 207
    .line 208
    move-object/from16 v1, p2

    .line 209
    .line 210
    move-object/from16 v2, p3

    .line 211
    .line 212
    move-object/from16 v3, p4

    .line 213
    .line 214
    move v4, v9

    .line 215
    move/from16 v5, p5

    .line 216
    .line 217
    move/from16 v7, p7

    .line 218
    .line 219
    move-wide/from16 v8, p8

    .line 220
    .line 221
    move-wide/from16 v10, p10

    .line 222
    .line 223
    move-wide/from16 v12, p12

    .line 224
    .line 225
    invoke-virtual/range {v0 .. v13}, LM4/s;->y([Ljava/lang/Double;Landroid/graphics/Canvas;Landroid/graphics/Paint;ZIIIDDD)V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method public y([Ljava/lang/Double;Landroid/graphics/Canvas;Landroid/graphics/Paint;ZIIIDDD)V
    .locals 17

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p3

    .line 6
    .line 7
    move/from16 v10, p7

    .line 8
    .line 9
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 10
    .line 11
    invoke-virtual {v0}, LO4/b;->I()Z

    .line 12
    .line 13
    .line 14
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 15
    .line 16
    invoke-virtual {v0}, LO4/b;->P()Z

    .line 17
    .line 18
    .line 19
    move-result v11

    .line 20
    if-eqz p4, :cond_2

    .line 21
    .line 22
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 23
    .line 24
    invoke-virtual {v0}, LO4/e;->u1()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 29
    .line 30
    .line 31
    array-length v12, v8

    .line 32
    const/4 v0, 0x0

    .line 33
    const/4 v13, 0x0

    .line 34
    :goto_0
    if-ge v13, v12, :cond_2

    .line 35
    .line 36
    aget-object v6, v8, v13

    .line 37
    .line 38
    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    cmpg-double v2, p10, v0

    .line 43
    .line 44
    if-gtz v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    cmpg-double v2, v0, p12

    .line 51
    .line 52
    if-gtz v2, :cond_1

    .line 53
    .line 54
    move/from16 v14, p5

    .line 55
    .line 56
    int-to-double v0, v14

    .line 57
    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    sub-double v2, v2, p10

    .line 62
    .line 63
    mul-double v2, v2, p8

    .line 64
    .line 65
    add-double/2addr v0, v2

    .line 66
    double-to-float v15, v0

    .line 67
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 68
    .line 69
    invoke-virtual {v0}, LO4/e;->u1()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 74
    .line 75
    .line 76
    const/high16 v16, 0x40400000    # 3.0f

    .line 77
    .line 78
    if-eqz v11, :cond_0

    .line 79
    .line 80
    int-to-float v2, v10

    .line 81
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 82
    .line 83
    invoke-virtual {v0}, LO4/b;->i()F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    div-float v0, v0, v16

    .line 88
    .line 89
    add-float v4, v2, v0

    .line 90
    .line 91
    move-object/from16 v0, p2

    .line 92
    .line 93
    move v1, v15

    .line 94
    move v3, v15

    .line 95
    move-object/from16 v5, p3

    .line 96
    .line 97
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 98
    .line 99
    .line 100
    :cond_0
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 101
    .line 102
    invoke-virtual {v0, v6}, LO4/e;->w1(Ljava/lang/Double;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    int-to-float v0, v10

    .line 107
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 108
    .line 109
    invoke-virtual {v1}, LO4/b;->i()F

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    const/high16 v3, 0x40800000    # 4.0f

    .line 114
    .line 115
    mul-float v1, v1, v3

    .line 116
    .line 117
    div-float v1, v1, v16

    .line 118
    .line 119
    add-float/2addr v0, v1

    .line 120
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 121
    .line 122
    invoke-virtual {v1}, LO4/e;->v1()F

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    add-float v4, v0, v1

    .line 127
    .line 128
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 129
    .line 130
    invoke-virtual {v0}, LO4/e;->t1()F

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    move-object/from16 v0, p0

    .line 135
    .line 136
    move-object/from16 v1, p2

    .line 137
    .line 138
    move v3, v15

    .line 139
    move-object/from16 v5, p3

    .line 140
    .line 141
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_1
    move/from16 v14, p5

    .line 146
    .line 147
    :goto_1
    add-int/lit8 v13, v13, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_2
    return-void
.end method

.method public z(Ljava/util/Map;Landroid/graphics/Canvas;Landroid/graphics/Paint;IIII[D[D)V
    .locals 28
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;>;",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "IIII[D[D)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p3

    .line 4
    .line 5
    move/from16 v9, p5

    .line 6
    .line 7
    move/from16 v10, p6

    .line 8
    .line 9
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 10
    .line 11
    invoke-virtual {v0}, LO4/e;->h1()LO4/e$a;

    .line 12
    .line 13
    .line 14
    move-result-object v11

    .line 15
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 16
    .line 17
    invoke-virtual {v0}, LO4/b;->L()Z

    .line 18
    .line 19
    .line 20
    move-result v12

    .line 21
    if-eqz v12, :cond_0

    .line 22
    .line 23
    iget-object v0, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 24
    .line 25
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 31
    .line 32
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 33
    .line 34
    invoke-virtual {v1}, LO4/b;->g()F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 42
    .line 43
    invoke-virtual {v0}, LO4/b;->R()Z

    .line 44
    .line 45
    .line 46
    move-result v13

    .line 47
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 48
    .line 49
    invoke-virtual {v0}, LO4/b;->P()Z

    .line 50
    .line 51
    .line 52
    move-result v14

    .line 53
    move/from16 v6, p4

    .line 54
    .line 55
    const/4 v5, 0x0

    .line 56
    :goto_0
    if-ge v5, v6, :cond_f

    .line 57
    .line 58
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 59
    .line 60
    invoke-virtual {v0, v5}, LO4/e;->G1(I)Landroid/graphics/Paint$Align;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    move-object/from16 v4, p1

    .line 72
    .line 73
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    move-object v3, v0

    .line 78
    check-cast v3, Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    const/4 v1, 0x0

    .line 85
    :goto_1
    if-ge v1, v2, :cond_e

    .line 86
    .line 87
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Ljava/lang/Double;

    .line 92
    .line 93
    move-object/from16 v16, v3

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 96
    .line 97
    .line 98
    move-result-wide v3

    .line 99
    iget-object v15, v7, LM4/s;->b:LO4/e;

    .line 100
    .line 101
    invoke-virtual {v15, v5}, LO4/e;->z1(I)Landroid/graphics/Paint$Align;

    .line 102
    .line 103
    .line 104
    move-result-object v15

    .line 105
    move/from16 v17, v1

    .line 106
    .line 107
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 108
    .line 109
    invoke-virtual {v1, v0, v5}, LO4/e;->O1(Ljava/lang/Double;I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_1

    .line 114
    .line 115
    const/4 v0, 0x1

    .line 116
    move/from16 v1, p7

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_1
    move/from16 v1, p7

    .line 120
    .line 121
    const/4 v0, 0x0

    .line 122
    :goto_2
    int-to-double v9, v1

    .line 123
    aget-wide v18, p8, v5

    .line 124
    .line 125
    aget-wide v20, p9, v5

    .line 126
    .line 127
    sub-double v20, v3, v20

    .line 128
    .line 129
    mul-double v18, v18, v20

    .line 130
    .line 131
    sub-double v9, v9, v18

    .line 132
    .line 133
    double-to-float v9, v9

    .line 134
    sget-object v10, LO4/e$a;->b:LO4/e$a;

    .line 135
    .line 136
    if-ne v11, v10, :cond_9

    .line 137
    .line 138
    if-eqz v13, :cond_5

    .line 139
    .line 140
    if-nez v0, :cond_5

    .line 141
    .line 142
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 143
    .line 144
    invoke-virtual {v0, v5}, LO4/e;->K1(I)I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 149
    .line 150
    .line 151
    sget-object v0, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 152
    .line 153
    if-ne v15, v0, :cond_3

    .line 154
    .line 155
    if-eqz v14, :cond_2

    .line 156
    .line 157
    invoke-virtual {v7, v15}, LM4/s;->E(Landroid/graphics/Paint$Align;)I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    move/from16 v10, p5

    .line 162
    .line 163
    add-int/2addr v0, v10

    .line 164
    int-to-float v15, v0

    .line 165
    int-to-float v0, v10

    .line 166
    move/from16 v18, v0

    .line 167
    .line 168
    move-object/from16 v0, p2

    .line 169
    .line 170
    move v1, v15

    .line 171
    move/from16 v24, v2

    .line 172
    .line 173
    move v2, v9

    .line 174
    move-object/from16 v25, v11

    .line 175
    .line 176
    move/from16 v26, v12

    .line 177
    .line 178
    move-wide v11, v3

    .line 179
    move/from16 v3, v18

    .line 180
    .line 181
    move v4, v9

    .line 182
    move v15, v5

    .line 183
    move-object/from16 v5, p3

    .line 184
    .line 185
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 186
    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_2
    move/from16 v10, p5

    .line 190
    .line 191
    move/from16 v24, v2

    .line 192
    .line 193
    move v15, v5

    .line 194
    move-object/from16 v25, v11

    .line 195
    .line 196
    move/from16 v26, v12

    .line 197
    .line 198
    move-wide v11, v3

    .line 199
    :goto_3
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 200
    .line 201
    invoke-virtual {v0, v15}, LO4/e;->E1(I)Ljava/text/NumberFormat;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v7, v0, v11, v12}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    int-to-float v0, v10

    .line 210
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 211
    .line 212
    invoke-virtual {v1}, LO4/e;->L1()F

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    sub-float v3, v0, v1

    .line 217
    .line 218
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 219
    .line 220
    invoke-virtual {v0}, LO4/e;->M1()F

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    sub-float v4, v9, v0

    .line 225
    .line 226
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 227
    .line 228
    invoke-virtual {v0}, LO4/e;->I1()F

    .line 229
    .line 230
    .line 231
    move-result v18

    .line 232
    move-object/from16 v0, p0

    .line 233
    .line 234
    move-object/from16 v1, p2

    .line 235
    .line 236
    move-object/from16 v5, p3

    .line 237
    .line 238
    move/from16 v6, v18

    .line 239
    .line 240
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 241
    .line 242
    .line 243
    move/from16 v27, v14

    .line 244
    .line 245
    move v14, v15

    .line 246
    move/from16 v15, p6

    .line 247
    .line 248
    goto/16 :goto_5

    .line 249
    .line 250
    :cond_3
    move/from16 v10, p5

    .line 251
    .line 252
    move/from16 v24, v2

    .line 253
    .line 254
    move v6, v5

    .line 255
    move-object/from16 v25, v11

    .line 256
    .line 257
    move/from16 v26, v12

    .line 258
    .line 259
    move-wide v11, v3

    .line 260
    if-eqz v14, :cond_4

    .line 261
    .line 262
    move/from16 v5, p6

    .line 263
    .line 264
    int-to-float v1, v5

    .line 265
    invoke-virtual {v7, v15}, LM4/s;->E(Landroid/graphics/Paint$Align;)I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    add-int/2addr v0, v5

    .line 270
    int-to-float v3, v0

    .line 271
    move-object/from16 v0, p2

    .line 272
    .line 273
    move v2, v9

    .line 274
    move v4, v9

    .line 275
    move v15, v5

    .line 276
    move-object/from16 v5, p3

    .line 277
    .line 278
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 279
    .line 280
    .line 281
    goto :goto_4

    .line 282
    :cond_4
    move/from16 v15, p6

    .line 283
    .line 284
    :goto_4
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 285
    .line 286
    invoke-virtual {v0, v6}, LO4/e;->E1(I)Ljava/text/NumberFormat;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v7, v0, v11, v12}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    int-to-float v0, v15

    .line 295
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 296
    .line 297
    invoke-virtual {v1}, LO4/e;->L1()F

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    add-float v3, v0, v1

    .line 302
    .line 303
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 304
    .line 305
    invoke-virtual {v0}, LO4/e;->M1()F

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    sub-float v4, v9, v0

    .line 310
    .line 311
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 312
    .line 313
    invoke-virtual {v0}, LO4/e;->I1()F

    .line 314
    .line 315
    .line 316
    move-result v18

    .line 317
    move-object/from16 v0, p0

    .line 318
    .line 319
    move-object/from16 v1, p2

    .line 320
    .line 321
    move-object/from16 v5, p3

    .line 322
    .line 323
    move/from16 v27, v14

    .line 324
    .line 325
    move v14, v6

    .line 326
    move/from16 v6, v18

    .line 327
    .line 328
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 329
    .line 330
    .line 331
    goto :goto_5

    .line 332
    :cond_5
    move/from16 v10, p5

    .line 333
    .line 334
    move/from16 v15, p6

    .line 335
    .line 336
    move/from16 v24, v2

    .line 337
    .line 338
    move-object/from16 v25, v11

    .line 339
    .line 340
    move/from16 v26, v12

    .line 341
    .line 342
    move/from16 v27, v14

    .line 343
    .line 344
    move-wide v11, v3

    .line 345
    move v14, v5

    .line 346
    :goto_5
    if-eqz v26, :cond_6

    .line 347
    .line 348
    iget-object v0, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 349
    .line 350
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 351
    .line 352
    invoke-virtual {v1, v14}, LO4/e;->c1(I)I

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 357
    .line 358
    .line 359
    int-to-float v0, v10

    .line 360
    int-to-float v1, v15

    .line 361
    iget-object v2, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 362
    .line 363
    move-object/from16 v18, p2

    .line 364
    .line 365
    move/from16 v19, v0

    .line 366
    .line 367
    move/from16 v20, v9

    .line 368
    .line 369
    move/from16 v21, v1

    .line 370
    .line 371
    move/from16 v22, v9

    .line 372
    .line 373
    move-object/from16 v23, v2

    .line 374
    .line 375
    invoke-virtual/range {v18 .. v23}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 376
    .line 377
    .line 378
    :cond_6
    iget-object v0, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 379
    .line 380
    if-eqz v0, :cond_8

    .line 381
    .line 382
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 383
    .line 384
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 385
    .line 386
    .line 387
    iget-object v0, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 388
    .line 389
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 390
    .line 391
    invoke-virtual {v1}, LO4/b;->g()F

    .line 392
    .line 393
    .line 394
    move-result v1

    .line 395
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 396
    .line 397
    .line 398
    double-to-int v0, v11

    .line 399
    const/16 v1, 0xa

    .line 400
    .line 401
    if-eq v0, v1, :cond_7

    .line 402
    .line 403
    const/16 v1, -0xa

    .line 404
    .line 405
    if-eq v0, v1, :cond_7

    .line 406
    .line 407
    if-nez v0, :cond_8

    .line 408
    .line 409
    :cond_7
    iget-object v0, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 410
    .line 411
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 412
    .line 413
    invoke-virtual {v1, v14}, LO4/e;->c1(I)I

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 418
    .line 419
    .line 420
    int-to-float v0, v10

    .line 421
    int-to-float v1, v15

    .line 422
    iget-object v2, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 423
    .line 424
    move-object/from16 v18, p2

    .line 425
    .line 426
    move/from16 v19, v0

    .line 427
    .line 428
    move/from16 v20, v9

    .line 429
    .line 430
    move/from16 v21, v1

    .line 431
    .line 432
    move/from16 v22, v9

    .line 433
    .line 434
    move-object/from16 v23, v2

    .line 435
    .line 436
    invoke-virtual/range {v18 .. v23}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 437
    .line 438
    .line 439
    :cond_8
    move v12, v15

    .line 440
    move-object/from16 v15, v25

    .line 441
    .line 442
    goto/16 :goto_8

    .line 443
    .line 444
    :cond_9
    move/from16 v10, p5

    .line 445
    .line 446
    move/from16 v6, p6

    .line 447
    .line 448
    move/from16 v24, v2

    .line 449
    .line 450
    move-object/from16 v25, v11

    .line 451
    .line 452
    move/from16 v26, v12

    .line 453
    .line 454
    move/from16 v27, v14

    .line 455
    .line 456
    move-wide v11, v3

    .line 457
    move v14, v5

    .line 458
    sget-object v1, LO4/e$a;->c:LO4/e$a;

    .line 459
    .line 460
    move-object/from16 v5, v25

    .line 461
    .line 462
    if-ne v5, v1, :cond_c

    .line 463
    .line 464
    if-eqz v13, :cond_b

    .line 465
    .line 466
    if-nez v0, :cond_b

    .line 467
    .line 468
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 469
    .line 470
    invoke-virtual {v0, v14}, LO4/e;->K1(I)I

    .line 471
    .line 472
    .line 473
    move-result v0

    .line 474
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 475
    .line 476
    .line 477
    if-eqz v27, :cond_a

    .line 478
    .line 479
    invoke-virtual {v7, v15}, LM4/s;->E(Landroid/graphics/Paint$Align;)I

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    sub-int v0, v6, v0

    .line 484
    .line 485
    int-to-float v1, v0

    .line 486
    int-to-float v3, v6

    .line 487
    move-object/from16 v0, p2

    .line 488
    .line 489
    move v2, v9

    .line 490
    move v4, v9

    .line 491
    move-object v15, v5

    .line 492
    move-object/from16 v5, p3

    .line 493
    .line 494
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 495
    .line 496
    .line 497
    goto :goto_6

    .line 498
    :cond_a
    move-object v15, v5

    .line 499
    :goto_6
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 500
    .line 501
    invoke-virtual {v0}, LO4/e;->f1()Ljava/text/NumberFormat;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    invoke-virtual {v7, v0, v11, v12}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    add-int/lit8 v0, v6, 0xa

    .line 510
    .line 511
    int-to-float v0, v0

    .line 512
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 513
    .line 514
    invoke-virtual {v1}, LO4/e;->L1()F

    .line 515
    .line 516
    .line 517
    move-result v1

    .line 518
    add-float v3, v0, v1

    .line 519
    .line 520
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 521
    .line 522
    invoke-virtual {v0}, LO4/e;->M1()F

    .line 523
    .line 524
    .line 525
    move-result v0

    .line 526
    sub-float v4, v9, v0

    .line 527
    .line 528
    iget-object v0, v7, LM4/s;->b:LO4/e;

    .line 529
    .line 530
    invoke-virtual {v0}, LO4/e;->I1()F

    .line 531
    .line 532
    .line 533
    move-result v11

    .line 534
    move-object/from16 v0, p0

    .line 535
    .line 536
    move-object/from16 v1, p2

    .line 537
    .line 538
    move-object/from16 v5, p3

    .line 539
    .line 540
    move v12, v6

    .line 541
    move v6, v11

    .line 542
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 543
    .line 544
    .line 545
    goto :goto_7

    .line 546
    :cond_b
    move-object v15, v5

    .line 547
    move v12, v6

    .line 548
    :goto_7
    if-eqz v26, :cond_d

    .line 549
    .line 550
    iget-object v0, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 551
    .line 552
    iget-object v1, v7, LM4/s;->b:LO4/e;

    .line 553
    .line 554
    invoke-virtual {v1, v14}, LO4/e;->c1(I)I

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 559
    .line 560
    .line 561
    if-eqz v27, :cond_d

    .line 562
    .line 563
    int-to-float v0, v12

    .line 564
    int-to-float v1, v10

    .line 565
    iget-object v2, v7, LM4/s;->h:Landroid/graphics/Paint;

    .line 566
    .line 567
    move-object/from16 v18, p2

    .line 568
    .line 569
    move/from16 v19, v0

    .line 570
    .line 571
    move/from16 v20, v9

    .line 572
    .line 573
    move/from16 v21, v1

    .line 574
    .line 575
    move/from16 v22, v9

    .line 576
    .line 577
    move-object/from16 v23, v2

    .line 578
    .line 579
    invoke-virtual/range {v18 .. v23}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 580
    .line 581
    .line 582
    goto :goto_8

    .line 583
    :cond_c
    move-object v15, v5

    .line 584
    move v12, v6

    .line 585
    :cond_d
    :goto_8
    add-int/lit8 v1, v17, 0x1

    .line 586
    .line 587
    move-object/from16 v4, p1

    .line 588
    .line 589
    move/from16 v6, p4

    .line 590
    .line 591
    move v9, v10

    .line 592
    move v10, v12

    .line 593
    move v5, v14

    .line 594
    move-object v11, v15

    .line 595
    move-object/from16 v3, v16

    .line 596
    .line 597
    move/from16 v2, v24

    .line 598
    .line 599
    move/from16 v12, v26

    .line 600
    .line 601
    move/from16 v14, v27

    .line 602
    .line 603
    goto/16 :goto_1

    .line 604
    .line 605
    :cond_e
    move-object v15, v11

    .line 606
    move/from16 v26, v12

    .line 607
    .line 608
    move/from16 v27, v14

    .line 609
    .line 610
    move v14, v5

    .line 611
    move v12, v10

    .line 612
    move v10, v9

    .line 613
    add-int/lit8 v5, v14, 0x1

    .line 614
    .line 615
    move/from16 v6, p4

    .line 616
    .line 617
    move v10, v12

    .line 618
    move/from16 v12, v26

    .line 619
    .line 620
    move/from16 v14, v27

    .line 621
    .line 622
    goto/16 :goto_0

    .line 623
    .line 624
    :cond_f
    return-void
.end method
