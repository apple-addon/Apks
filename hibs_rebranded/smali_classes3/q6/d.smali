.class public Lq6/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/graphics/PointF;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    const/high16 v3, 0x3f800000    # 1.0f

    .line 14
    .line 15
    cmpg-float v3, v2, v3

    .line 16
    .line 17
    if-gtz v3, :cond_0

    .line 18
    .line 19
    new-instance v3, Landroid/graphics/PointF;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-static {p0, v1, v4, v2}, Lq6/d;->b(Ljava/util/List;IIF)F

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    invoke-static {p0, v1, v4, v2}, Lq6/d;->c(Ljava/util/List;IIF)F

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    invoke-direct {v3, v5, v4}, Landroid/graphics/PointF;-><init>(FF)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    const v3, 0x3a83126f    # 0.001f

    .line 37
    .line 38
    .line 39
    add-float/2addr v2, v3

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object v0
.end method

.method public static b(Ljava/util/List;IIF)F
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/graphics/PointF;",
            ">;IIF)F"
        }
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v1, :cond_0

    .line 5
    .line 6
    sub-float/2addr v0, p3

    .line 7
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/graphics/PointF;

    .line 12
    .line 13
    iget p1, p1, Landroid/graphics/PointF;->x:F

    .line 14
    .line 15
    mul-float v0, v0, p1

    .line 16
    .line 17
    add-int/2addr p2, v1

    .line 18
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroid/graphics/PointF;

    .line 23
    .line 24
    iget p0, p0, Landroid/graphics/PointF;->x:F

    .line 25
    .line 26
    :goto_0
    mul-float p3, p3, p0

    .line 27
    .line 28
    add-float/2addr v0, p3

    .line 29
    return v0

    .line 30
    :cond_0
    sub-float/2addr v0, p3

    .line 31
    sub-int/2addr p1, v1

    .line 32
    invoke-static {p0, p1, p2, p3}, Lq6/d;->b(Ljava/util/List;IIF)F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    mul-float v0, v0, v2

    .line 37
    .line 38
    add-int/2addr p2, v1

    .line 39
    invoke-static {p0, p1, p2, p3}, Lq6/d;->b(Ljava/util/List;IIF)F

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    goto :goto_0
.end method

.method public static c(Ljava/util/List;IIF)F
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/graphics/PointF;",
            ">;IIF)F"
        }
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v1, :cond_0

    .line 5
    .line 6
    sub-float/2addr v0, p3

    .line 7
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/graphics/PointF;

    .line 12
    .line 13
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 14
    .line 15
    mul-float v0, v0, p1

    .line 16
    .line 17
    add-int/2addr p2, v1

    .line 18
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroid/graphics/PointF;

    .line 23
    .line 24
    iget p0, p0, Landroid/graphics/PointF;->y:F

    .line 25
    .line 26
    :goto_0
    mul-float p3, p3, p0

    .line 27
    .line 28
    add-float/2addr v0, p3

    .line 29
    return v0

    .line 30
    :cond_0
    sub-float/2addr v0, p3

    .line 31
    sub-int/2addr p1, v1

    .line 32
    invoke-static {p0, p1, p2, p3}, Lq6/d;->c(Ljava/util/List;IIF)F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    mul-float v0, v0, v2

    .line 37
    .line 38
    add-int/2addr p2, v1

    .line 39
    invoke-static {p0, p1, p2, p3}, Lq6/d;->c(Ljava/util/List;IIF)F

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    goto :goto_0
.end method
