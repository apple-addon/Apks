.class public abstract Lׅ/aj0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Landroid/graphics/Rect;

.field public B:Lׅ/p9;

.field public H:I

.field public final K:Landroid/graphics/Point;

.field public final X:Landroid/graphics/Rect;

.field public final x:Landroid/graphics/Rect;

.field public final y:Lׅ/f51;

.field public Р:Lׅ/s51;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/ri0;->B:Lׅ/ri0;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Rect;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 14
    .line 15
    new-instance v0, Landroid/graphics/Rect;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 21
    .line 22
    new-instance v0, Landroid/graphics/Rect;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lׅ/aj0;->x:Landroid/graphics/Rect;

    .line 28
    .line 29
    new-instance v0, Lׅ/f51;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 35
    .line 36
    new-instance v0, Landroid/graphics/Point;

    .line 37
    .line 38
    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final P()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/aj0;->H:I

    .line 2
    .line 3
    return v0
.end method

.method public a(IIZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(DD)V
    .locals 3

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    move-wide p1, v1

    .line 16
    :cond_1
    invoke-static {p3, p4}, Ljava/lang/Double;->isNaN(D)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    invoke-static {p3, p4}, Ljava/lang/Double;->isInfinite(D)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    :cond_2
    move-wide p3, v1

    .line 29
    :cond_3
    iget-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 30
    .line 31
    iput-wide p1, v0, Lׅ/f51;->В:D

    .line 32
    .line 33
    iput-wide p3, v0, Lׅ/f51;->B:D

    .line 34
    .line 35
    iget-object p3, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 36
    .line 37
    iget p4, p3, Landroid/graphics/Point;->x:I

    .line 38
    .line 39
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->B(D)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-wide v0, v0, Lׅ/f51;->B:D

    .line 44
    .line 45
    invoke-static {v0, v1}, Lkotlin/math/MathKt;->B(D)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    invoke-virtual {p3, p1, p2}, Landroid/graphics/Point;->set(II)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final d()I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 4
    .line 5
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    sub-int/2addr v1, v0

    .line 8
    iget-object v0, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 9
    .line 10
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 11
    .line 12
    sub-int/2addr v1, v2

    .line 13
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 14
    .line 15
    sub-int/2addr v1, v0

    .line 16
    return v1
.end method

.method public abstract e()[Lׅ/s51;
.end method

.method public f(Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 2
    .line 3
    iget v0, v0, Lׅ/p9;->В:I

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public abstract h(IIIILׅ/ej0;)V
.end method

.method public i(Lׅ/s51;Landroid/view/View;Lׅ/bj0;I)V
    .locals 3

    .line 1
    iget-object p1, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/aj0;->x:Landroid/graphics/Rect;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lׅ/aj0;->f(Landroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/high16 v1, 0x40000000    # 2.0f

    .line 16
    .line 17
    invoke-static {p1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 30
    .line 31
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 32
    .line 33
    invoke-virtual {p2, p1, v1}, Landroid/view/View;->measure(II)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/high16 v1, 0x3f800000    # 1.0f

    .line 45
    .line 46
    invoke-virtual {p3, v1, v1, p4}, Lׅ/bj0;->y(FFI)V

    .line 47
    .line 48
    .line 49
    add-int/2addr p1, v2

    .line 50
    add-int/2addr p2, v0

    .line 51
    invoke-virtual {p3, v2, v0, p1, p2}, Lׅ/bj0;->у(IIII)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public j(Lׅ/bj0;Lׅ/s51;FZ)V
    .locals 0

    .line 1
    const/high16 p2, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    invoke-static {p3, p2, p4}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    invoke-virtual {p1, p2}, Lׅ/bj0;->x(F)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public k(DD)Z
    .locals 3

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    move-wide p1, v1

    .line 16
    :cond_1
    invoke-static {p3, p4}, Ljava/lang/Double;->isNaN(D)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    invoke-static {p3, p4}, Ljava/lang/Double;->isInfinite(D)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    :cond_2
    move-wide p3, v1

    .line 29
    :cond_3
    iget-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 30
    .line 31
    iget-wide v1, v0, Lׅ/f51;->В:D

    .line 32
    .line 33
    add-double/2addr v1, p1

    .line 34
    iput-wide v1, v0, Lׅ/f51;->В:D

    .line 35
    .line 36
    iget-wide p1, v0, Lׅ/f51;->B:D

    .line 37
    .line 38
    add-double/2addr p1, p3

    .line 39
    iput-wide p1, v0, Lׅ/f51;->B:D

    .line 40
    .line 41
    iget-object p1, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 42
    .line 43
    iget p2, p1, Landroid/graphics/Point;->x:I

    .line 44
    .line 45
    iget p3, p1, Landroid/graphics/Point;->y:I

    .line 46
    .line 47
    iget-wide v1, v0, Lׅ/f51;->В:D

    .line 48
    .line 49
    invoke-static {v1, v2}, Lkotlin/math/MathKt;->B(D)I

    .line 50
    .line 51
    .line 52
    move-result p4

    .line 53
    iget-wide v0, v0, Lׅ/f51;->B:D

    .line 54
    .line 55
    invoke-static {v0, v1}, Lkotlin/math/MathKt;->B(D)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p1, p4, v0}, Landroid/graphics/Point;->set(II)V

    .line 60
    .line 61
    .line 62
    iget p4, p1, Landroid/graphics/Point;->x:I

    .line 63
    .line 64
    if-ne p2, p4, :cond_5

    .line 65
    .line 66
    iget p1, p1, Landroid/graphics/Point;->y:I

    .line 67
    .line 68
    if-eq p3, p1, :cond_4

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    const/4 p1, 0x0

    .line 72
    return p1

    .line 73
    :cond_5
    :goto_0
    const/4 p1, 0x1

    .line 74
    return p1
.end method

.method public l(IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public m()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lׅ/aj0;->H:I

    .line 3
    .line 4
    sget-object v0, Lׅ/ri0;->B:Lׅ/ri0;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public n(IZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public o()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/aj0;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public q([I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public r(II[I)V
    .locals 0

    .line 1
    return-void
.end method

.method public s(IIIIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0, p3, p4, p5, p6}, Landroid/graphics/Rect;->set(IIII)V

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 7
    .line 8
    const/4 p4, 0x0

    .line 9
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public t(FZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 6
    .line 7
    iget v2, p0, Lׅ/aj0;->H:I

    .line 8
    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, "{attachState="

    .line 18
    .line 19
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", mBounds="

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 31
    .line 32
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", mPaddings="

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 41
    .line 42
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", mScrollOffsetF="

    .line 46
    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 51
    .line 52
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, ", mLastLayoutStatus="

    .line 56
    .line 57
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, "}"

    .line 64
    .line 65
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0
.end method

.method public u(IIIII)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/aj0;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-lt p1, p3, :cond_0

    .line 8
    .line 9
    move p1, p3

    .line 10
    :cond_0
    if-lt p2, p3, :cond_1

    .line 11
    .line 12
    add-int/lit8 p2, p3, -0x1

    .line 13
    .line 14
    :cond_1
    invoke-static {p0, p1, p2}, Lׅ/s21;->q(Lׅ/aj0;II)V

    .line 15
    .line 16
    .line 17
    :cond_2
    int-to-double p1, p4

    .line 18
    int-to-double p3, p5

    .line 19
    invoke-virtual {p0, p1, p2, p3, p4}, Lׅ/aj0;->b(DD)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
