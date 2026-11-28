.class public final Lcom/auris/widget/list/В;
.super Lׅ/km0;
.source "_"

# interfaces
.implements Lׅ/y71;


# virtual methods
.method public final A()F
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v1, Lׅ/h0;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    check-cast v1, Lׅ/h0;

    .line 14
    .line 15
    invoke-virtual {v1}, Lׅ/h0;->R()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :goto_0
    neg-float v0, v0

    .line 20
    return v0

    .line 21
    :cond_0
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 22
    .line 23
    iget-object v0, v0, Lׅ/vj0;->А:Lׅ/ev;

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lׅ/rj0;

    .line 28
    .line 29
    instance-of v1, v0, Lׅ/h0;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    check-cast v0, Lׅ/h0;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/h0;->R()F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    return v0
.end method

.method public final H(FZ)Z
    .locals 3

    .line 1
    iget-object p2, p0, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 4
    .line 5
    invoke-virtual {p2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    instance-of v0, p2, Lׅ/h0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p2, Lׅ/h0;

    .line 14
    .line 15
    neg-float p1, p1

    .line 16
    iget-object v0, p2, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 17
    .line 18
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 19
    .line 20
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 21
    .line 22
    sub-int/2addr v1, v0

    .line 23
    iget-object v0, p2, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 24
    .line 25
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 26
    .line 27
    sub-int/2addr v1, v2

    .line 28
    sub-int/2addr v1, v2

    .line 29
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 30
    .line 31
    sub-int/2addr v1, v0

    .line 32
    const/high16 v0, 0x3e800000    # 0.25f

    .line 33
    .line 34
    mul-float p1, p1, v0

    .line 35
    .line 36
    int-to-float v0, v1

    .line 37
    mul-float p1, p1, v0

    .line 38
    .line 39
    float-to-int p1, p1

    .line 40
    iput p1, p2, Lׅ/h0;->C:I

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :cond_0
    const/4 p1, 0x0

    .line 45
    return p1
.end method

.method public final p(FF)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p2, v0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    const/4 v1, 0x1

    .line 8
    if-gez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, v0, v1}, Lׅ/km0;->P(ZZ)Z

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lׅ/km0;->B:Z

    .line 17
    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    return-void

    .line 21
    :cond_2
    :goto_1
    invoke-super {p0, p1, p2}, Lׅ/km0;->p(FF)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final К(FFZ)V
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    neg-float p2, p2

    .line 4
    :cond_0
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p2, p1}, Lcom/auris/widget/list/В;->H(FZ)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final Н(F)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final О(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 4
    .line 5
    neg-float p1, p1

    .line 6
    iget v1, v0, Lׅ/vj0;->Х:F

    .line 7
    .line 8
    iget-boolean v2, v0, Lׅ/vj0;->y:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    neg-float p1, p1

    .line 14
    :goto_0
    add-float/2addr v1, p1

    .line 15
    invoke-virtual {v0, v1}, Lׅ/vj0;->О(F)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final р(Z)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-class p1, Lcom/auris/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListForwardSwipeHeaderToItemTransition;

    .line 8
    .line 9
    :goto_0
    move-object v2, p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const-class p1, Lcom/auris/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListBackSwipeHeaderToItemTransition;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :goto_1
    const/4 v9, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, -0x1

    .line 18
    const/4 v6, -0x1

    .line 19
    const/4 v7, 0x1

    .line 20
    const/4 v8, 0x1

    .line 21
    invoke-virtual/range {v1 .. v9}, Lׅ/x32;->X(Ljava/lang/Class;Lׅ/k32;Lׅ/l22;IIZZLcom/auris/audioplayer/widget/Navbar;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public final у(FF)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/x32;->у:Lׅ/k32;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget-boolean v2, v0, Lׅ/x32;->х:Z

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, v0, Lׅ/x32;->В:Lcom/auris/widget/list/PowerList;

    .line 15
    .line 16
    invoke-interface {v1, v0, p1, p2}, Lׅ/k32;->A(Lcom/auris/widget/list/PowerList;FF)V

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lׅ/km0;->X()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final х(Z)Z
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget-boolean v0, p1, Lcom/auris/widget/list/PowerList;->x:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auris/widget/list/PowerList;->о:Lׅ/km0;

    .line 8
    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method
