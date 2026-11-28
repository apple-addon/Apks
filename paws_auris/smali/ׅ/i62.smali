.class public final Lׅ/i62;
.super Lׅ/j62;
.source "_"


# instance fields
.field public A:F

.field public final B:Ljava/util/ArrayList;

.field public X:F

.field public x:F

.field public y:F

.field public А:F

.field public final В:Landroid/graphics/Matrix;

.field public К:Ljava/lang/String;

.field public Х:F

.field public final у:Landroid/graphics/Matrix;

.field public х:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lׅ/i62;->В:Landroid/graphics/Matrix;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lׅ/i62;->B:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lׅ/i62;->А:F

    .line 5
    iput v0, p0, Lׅ/i62;->A:F

    .line 6
    iput v0, p0, Lׅ/i62;->х:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    iput v1, p0, Lׅ/i62;->Х:F

    .line 8
    iput v1, p0, Lׅ/i62;->X:F

    .line 9
    iput v0, p0, Lׅ/i62;->x:F

    .line 10
    iput v0, p0, Lׅ/i62;->y:F

    .line 11
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lׅ/i62;->у:Landroid/graphics/Matrix;

    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lׅ/i62;->К:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lׅ/i62;Lׅ/k9;)V
    .locals 6

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lׅ/i62;->В:Landroid/graphics/Matrix;

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lׅ/i62;->B:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 16
    iput v0, p0, Lׅ/i62;->А:F

    .line 17
    iput v0, p0, Lׅ/i62;->A:F

    .line 18
    iput v0, p0, Lׅ/i62;->х:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 19
    iput v1, p0, Lׅ/i62;->Х:F

    .line 20
    iput v1, p0, Lׅ/i62;->X:F

    .line 21
    iput v0, p0, Lׅ/i62;->x:F

    .line 22
    iput v0, p0, Lׅ/i62;->y:F

    .line 23
    new-instance v2, Landroid/graphics/Matrix;

    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    iput-object v2, p0, Lׅ/i62;->у:Landroid/graphics/Matrix;

    const/4 v3, 0x0

    .line 24
    iput-object v3, p0, Lׅ/i62;->К:Ljava/lang/String;

    .line 25
    iget v3, p1, Lׅ/i62;->А:F

    iput v3, p0, Lׅ/i62;->А:F

    .line 26
    iget v3, p1, Lׅ/i62;->A:F

    iput v3, p0, Lׅ/i62;->A:F

    .line 27
    iget v3, p1, Lׅ/i62;->х:F

    iput v3, p0, Lׅ/i62;->х:F

    .line 28
    iget v3, p1, Lׅ/i62;->Х:F

    iput v3, p0, Lׅ/i62;->Х:F

    .line 29
    iget v3, p1, Lׅ/i62;->X:F

    iput v3, p0, Lׅ/i62;->X:F

    .line 30
    iget v3, p1, Lׅ/i62;->x:F

    iput v3, p0, Lׅ/i62;->x:F

    .line 31
    iget v3, p1, Lׅ/i62;->y:F

    iput v3, p0, Lׅ/i62;->y:F

    .line 32
    iget-object v3, p1, Lׅ/i62;->К:Ljava/lang/String;

    iput-object v3, p0, Lׅ/i62;->К:Ljava/lang/String;

    if-eqz v3, :cond_0

    .line 33
    invoke-virtual {p2, v3, p0}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    :cond_0
    iget-object v3, p1, Lׅ/i62;->у:Landroid/graphics/Matrix;

    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 35
    iget-object p1, p1, Lׅ/i62;->B:Ljava/util/ArrayList;

    const/4 v2, 0x0

    .line 36
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_5

    .line 37
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    .line 38
    instance-of v4, v3, Lׅ/i62;

    if-eqz v4, :cond_1

    .line 39
    check-cast v3, Lׅ/i62;

    .line 40
    iget-object v4, p0, Lׅ/i62;->B:Ljava/util/ArrayList;

    new-instance v5, Lׅ/i62;

    invoke-direct {v5, v3, p2}, Lׅ/i62;-><init>(Lׅ/i62;Lׅ/k9;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 41
    :cond_1
    instance-of v4, v3, Lׅ/h62;

    if-eqz v4, :cond_2

    .line 42
    new-instance v4, Lׅ/h62;

    check-cast v3, Lׅ/h62;

    .line 43
    invoke-direct {v4, v3}, Lׅ/k62;-><init>(Lׅ/k62;)V

    .line 44
    iput v0, v4, Lׅ/h62;->х:F

    .line 45
    iput v1, v4, Lׅ/h62;->X:F

    .line 46
    iput v1, v4, Lׅ/h62;->x:F

    .line 47
    iput v0, v4, Lׅ/h62;->y:F

    .line 48
    iput v1, v4, Lׅ/h62;->у:F

    .line 49
    iput v0, v4, Lׅ/h62;->К:F

    .line 50
    sget-object v5, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    iput-object v5, v4, Lׅ/h62;->K:Landroid/graphics/Paint$Cap;

    .line 51
    sget-object v5, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    iput-object v5, v4, Lׅ/h62;->Н:Landroid/graphics/Paint$Join;

    const/high16 v5, 0x40800000    # 4.0f

    .line 52
    iput v5, v4, Lׅ/h62;->H:F

    .line 53
    iget-object v5, v3, Lׅ/h62;->A:Lׅ/e7;

    iput-object v5, v4, Lׅ/h62;->A:Lׅ/e7;

    .line 54
    iget v5, v3, Lׅ/h62;->х:F

    iput v5, v4, Lׅ/h62;->х:F

    .line 55
    iget v5, v3, Lׅ/h62;->X:F

    iput v5, v4, Lׅ/h62;->X:F

    .line 56
    iget-object v5, v3, Lׅ/h62;->Х:Lׅ/e7;

    iput-object v5, v4, Lׅ/h62;->Х:Lׅ/e7;

    .line 57
    iget v5, v3, Lׅ/k62;->А:I

    iput v5, v4, Lׅ/k62;->А:I

    .line 58
    iget v5, v3, Lׅ/h62;->x:F

    iput v5, v4, Lׅ/h62;->x:F

    .line 59
    iget v5, v3, Lׅ/h62;->y:F

    iput v5, v4, Lׅ/h62;->y:F

    .line 60
    iget v5, v3, Lׅ/h62;->у:F

    iput v5, v4, Lׅ/h62;->у:F

    .line 61
    iget v5, v3, Lׅ/h62;->К:F

    iput v5, v4, Lׅ/h62;->К:F

    .line 62
    iget-object v5, v3, Lׅ/h62;->K:Landroid/graphics/Paint$Cap;

    iput-object v5, v4, Lׅ/h62;->K:Landroid/graphics/Paint$Cap;

    .line 63
    iget-object v5, v3, Lׅ/h62;->Н:Landroid/graphics/Paint$Join;

    iput-object v5, v4, Lׅ/h62;->Н:Landroid/graphics/Paint$Join;

    .line 64
    iget v3, v3, Lׅ/h62;->H:F

    iput v3, v4, Lׅ/h62;->H:F

    goto :goto_1

    .line 65
    :cond_2
    instance-of v4, v3, Lׅ/g62;

    if-eqz v4, :cond_4

    .line 66
    new-instance v4, Lׅ/g62;

    check-cast v3, Lׅ/g62;

    .line 67
    invoke-direct {v4, v3}, Lׅ/k62;-><init>(Lׅ/k62;)V

    .line 68
    :goto_1
    iget-object v3, p0, Lׅ/i62;->B:Ljava/util/ArrayList;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    iget-object v3, v4, Lׅ/k62;->B:Ljava/lang/String;

    if-eqz v3, :cond_3

    .line 70
    invoke-virtual {p2, v3, v4}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    .line 71
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Unknown object in the tree!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    return-void
.end method


# virtual methods
.method public final B([I)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lׅ/i62;->B:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    if-ge v0, v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lׅ/j62;

    .line 16
    .line 17
    invoke-virtual {v2, p1}, Lׅ/j62;->B([I)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    or-int/2addr v1, v2

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return v1
.end method

.method public getGroupName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/i62;->К:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocalMatrix()Landroid/graphics/Matrix;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/i62;->у:Landroid/graphics/Matrix;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPivotX()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->A:F

    .line 2
    .line 3
    return v0
.end method

.method public getPivotY()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->х:F

    .line 2
    .line 3
    return v0
.end method

.method public getRotation()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->А:F

    .line 2
    .line 3
    return v0
.end method

.method public getScaleX()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->Х:F

    .line 2
    .line 3
    return v0
.end method

.method public getScaleY()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->X:F

    .line 2
    .line 3
    return v0
.end method

.method public getTranslateX()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->x:F

    .line 2
    .line 3
    return v0
.end method

.method public getTranslateY()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->y:F

    .line 2
    .line 3
    return v0
.end method

.method public setPivotX(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->A:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lׅ/i62;->A:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/i62;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setPivotY(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->х:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lׅ/i62;->х:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/i62;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setRotation(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->А:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lׅ/i62;->А:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/i62;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setScaleX(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->Х:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lׅ/i62;->Х:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/i62;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setScaleY(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->X:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lׅ/i62;->X:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/i62;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setTranslateX(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->x:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lׅ/i62;->x:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/i62;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setTranslateY(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i62;->y:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lׅ/i62;->y:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/i62;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/i62;->у:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lׅ/i62;->A:F

    .line 7
    .line 8
    neg-float v1, v1

    .line 9
    iget v2, p0, Lׅ/i62;->х:F

    .line 10
    .line 11
    neg-float v2, v2

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 13
    .line 14
    .line 15
    iget v1, p0, Lׅ/i62;->Х:F

    .line 16
    .line 17
    iget v2, p0, Lׅ/i62;->X:F

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 20
    .line 21
    .line 22
    iget v1, p0, Lׅ/i62;->А:F

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v1, v2, v2}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lׅ/i62;->x:F

    .line 29
    .line 30
    iget v2, p0, Lׅ/i62;->A:F

    .line 31
    .line 32
    add-float/2addr v1, v2

    .line 33
    iget v2, p0, Lׅ/i62;->y:F

    .line 34
    .line 35
    iget v3, p0, Lׅ/i62;->х:F

    .line 36
    .line 37
    add-float/2addr v2, v3

    .line 38
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final В()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lׅ/i62;->B:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    if-ge v1, v3, :cond_1

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lׅ/j62;

    .line 16
    .line 17
    invoke-virtual {v2}, Lׅ/j62;->В()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return v0
.end method
