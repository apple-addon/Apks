.class public final Lׅ/sz;
.super Lׅ/k0;
.source "_"

# interfaces
.implements Lׅ/ov;
.implements Lׅ/pv;


# instance fields
.field public final s:I

.field public t:I

.field public u:Lׅ/dv0;

.field public v:I

.field public final synthetic w:Lcom/maxmpz/widget/player/EqKnobsList;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/EqKnobsList;F)V
    .locals 2

    .line 1
    iput-object p1, p0, Lׅ/sz;->w:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, v1, p1, p2}, Lׅ/k0;-><init>(ILׅ/xk;ZF)V

    .line 7
    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lׅ/sz;->s:I

    .line 11
    .line 12
    iput p1, p0, Lׅ/k0;->О:I

    .line 13
    .line 14
    const p1, 0x7fffffff

    .line 15
    .line 16
    .line 17
    iput p1, p0, Lׅ/sz;->v:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final D(IZ[I)V
    .locals 7

    .line 1
    array-length v0, p3

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v0, :cond_4

    .line 5
    .line 6
    aget v3, p3, v2

    .line 7
    .line 8
    if-gez v3, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    add-int/2addr v3, p2

    .line 12
    iget-object v4, p0, Lׅ/sz;->w:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 13
    .line 14
    if-lez v3, :cond_1

    .line 15
    .line 16
    iget v5, v4, Lcom/maxmpz/widget/player/EqKnobsList;->z:I

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const/4 v5, 0x0

    .line 20
    :goto_1
    iget-boolean v6, v4, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 21
    .line 22
    if-eqz v6, :cond_2

    .line 23
    .line 24
    const/4 v6, 0x2

    .line 25
    if-lt p1, v6, :cond_2

    .line 26
    .line 27
    if-ne v3, p1, :cond_2

    .line 28
    .line 29
    iget v6, v4, Lcom/maxmpz/widget/player/EqKnobsList;->E:I

    .line 30
    .line 31
    add-int/2addr v5, v6

    .line 32
    add-int/lit8 v3, v3, -0x1

    .line 33
    .line 34
    :cond_2
    const/4 v6, 0x1

    .line 35
    if-le v3, v6, :cond_3

    .line 36
    .line 37
    add-int/lit8 v3, v3, -0x1

    .line 38
    .line 39
    iget v4, v4, Lcom/maxmpz/widget/player/EqKnobsList;->D:I

    .line 40
    .line 41
    mul-int v3, v3, v4

    .line 42
    .line 43
    add-int/2addr v5, v3

    .line 44
    :cond_3
    aput v5, p3, v2

    .line 45
    .line 46
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_4
    return-void
.end method

.method public final F()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 4
    .line 5
    return v0
.end method

.method public final G()I
    .locals 2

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
    return v1
.end method

.method public final I()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 4
    .line 5
    return v0
.end method

.method public final Q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Point;->x:I

    .line 4
    .line 5
    return v0
.end method

.method public final U(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 2
    .line 3
    iget-wide v1, v0, Lׅ/f51;->В:D

    .line 4
    .line 5
    int-to-double v3, p1

    .line 6
    add-double/2addr v1, v3

    .line 7
    iput-wide v1, v0, Lׅ/f51;->В:D

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/math/MathKt;->B(D)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p1, Landroid/graphics/Point;->x:I

    .line 16
    .line 17
    return-void
.end method

.method public final V(II)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sz;->w:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget p1, v0, Lcom/maxmpz/widget/player/EqKnobsList;->z:I

    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    if-lt p2, v3, :cond_1

    .line 15
    .line 16
    sub-int/2addr p2, v2

    .line 17
    if-ne p1, p2, :cond_1

    .line 18
    .line 19
    iget p1, v0, Lcom/maxmpz/widget/player/EqKnobsList;->E:I

    .line 20
    .line 21
    return p1

    .line 22
    :cond_1
    iget-object p2, v0, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 23
    .line 24
    sub-int/2addr p1, v2

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    if-eqz p2, :cond_2

    .line 28
    .line 29
    if-ltz p1, :cond_2

    .line 30
    .line 31
    array-length v1, p2

    .line 32
    if-ge p1, v1, :cond_2

    .line 33
    .line 34
    aget-object p1, p2, p1

    .line 35
    .line 36
    iget p1, p1, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 37
    .line 38
    iget p2, p0, Lׅ/sz;->v:I

    .line 39
    .line 40
    if-le p1, p2, :cond_2

    .line 41
    .line 42
    return v2

    .line 43
    :cond_2
    iget p1, v0, Lcom/maxmpz/widget/player/EqKnobsList;->D:I

    .line 44
    .line 45
    return p1
.end method

.method public final X()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sz;->u:Lׅ/dv0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final Y(Lׅ/bj0;III)V
    .locals 0

    .line 1
    iput p2, p1, Lׅ/bj0;->В:I

    .line 2
    .line 3
    add-int/2addr p2, p3

    .line 4
    iput p2, p1, Lׅ/bj0;->А:I

    .line 5
    .line 6
    iget-object p2, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 7
    .line 8
    iget p3, p2, Landroid/graphics/Rect;->top:I

    .line 9
    .line 10
    add-int/2addr p3, p4

    .line 11
    iput p3, p1, Lׅ/bj0;->B:I

    .line 12
    .line 13
    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    .line 14
    .line 15
    add-int/2addr p2, p4

    .line 16
    iput p2, p1, Lׅ/bj0;->A:I

    .line 17
    .line 18
    return-void
.end method

.method public final a0(Lׅ/bj0;IIIIIII)V
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 4
    .line 5
    iget p5, p0, Lׅ/sz;->t:I

    .line 6
    .line 7
    mul-int p3, p3, p5

    .line 8
    .line 9
    add-int/2addr p3, p2

    .line 10
    add-int/2addr p3, p8

    .line 11
    iget-object p2, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 14
    .line 15
    add-int/2addr p3, p2

    .line 16
    iput p6, p1, Lׅ/bj0;->В:I

    .line 17
    .line 18
    add-int/2addr p6, p7

    .line 19
    iput p6, p1, Lׅ/bj0;->А:I

    .line 20
    .line 21
    iput p3, p1, Lׅ/bj0;->B:I

    .line 22
    .line 23
    add-int/2addr p3, p5

    .line 24
    iput p3, p1, Lׅ/bj0;->A:I

    .line 25
    .line 26
    iget-object p2, p0, Lׅ/sz;->u:Lׅ/dv0;

    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    invoke-virtual {p2, p1, p4}, Lׅ/dv0;->К(Lׅ/bj0;I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    const/4 p2, 0x1

    .line 34
    if-ne p7, p2, :cond_1

    .line 35
    .line 36
    const p2, 0x3c23d70a    # 0.01f

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lׅ/bj0;->K(F)V

    .line 40
    .line 41
    .line 42
    const/high16 p2, 0x3f000000    # 0.5f

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Lׅ/bj0;->Н(F)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method public final b0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 2
    .line 3
    int-to-double v1, p1

    .line 4
    iput-wide v1, v0, Lׅ/f51;->В:D

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 7
    .line 8
    iput p1, v0, Landroid/graphics/Point;->x:I

    .line 9
    .line 10
    return-void
.end method

.method public final h(IIIILׅ/ej0;)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lׅ/k0;->h(IIIILׅ/ej0;)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    sget p2, Lcom/maxmpz/widget/player/EqKnobsList;->Q:I

    .line 6
    .line 7
    iget-object p2, p1, Lׅ/sz;->w:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final s(IIIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p6}, Lׅ/aj0;->s(IIIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    sub-int/2addr p3, p4

    .line 12
    sub-int/2addr p3, p6

    .line 13
    iget p4, p1, Lׅ/k0;->p:I

    .line 14
    .line 15
    div-int/2addr p3, p4

    .line 16
    iput p3, p1, Lׅ/sz;->t:I

    .line 17
    .line 18
    const/4 p4, -0x2

    .line 19
    iget p5, p1, Lׅ/sz;->s:I

    .line 20
    .line 21
    if-eq p5, p4, :cond_0

    .line 22
    .line 23
    const/4 p2, -0x1

    .line 24
    if-eq p5, p2, :cond_1

    .line 25
    .line 26
    move p3, p5

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    :cond_1
    :goto_0
    iput p3, p1, Lׅ/k0;->О:I

    .line 33
    .line 34
    return-void
.end method

.method public final v(Lׅ/bj0;FI)V
    .locals 1

    .line 1
    iget v0, p1, Lׅ/bj0;->Х:F

    .line 2
    .line 3
    mul-float v0, v0, p2

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lׅ/bj0;->K(F)V

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p1, p3, p2}, Lׅ/bj0;->Х(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final x(Lׅ/s51;)Z
    .locals 2

    .line 1
    iget v0, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    iget p1, p1, Lׅ/s51;->А:I

    .line 7
    .line 8
    const v0, 0x7f0d0454

    .line 9
    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public final о()Lׅ/dv0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sz;->u:Lׅ/dv0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lׅ/dv0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-direct {v0, p0, v1, v2}, Lׅ/dv0;-><init>(Lׅ/k0;Lׅ/b0;I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/sz;->u:Lׅ/dv0;

    .line 15
    .line 16
    return-object v0
.end method
