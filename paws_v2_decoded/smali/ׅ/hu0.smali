.class public abstract Lׅ/hu0;
.super Landroid/view/TextureView;
.source "_"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;
.implements Lׅ/st0;


# instance fields
.field public A:Landroid/view/Surface;

.field public B:Lcom/maxmpz/milk/MilkRenderer;

.field public x:Landroid/graphics/SurfaceTexture;


# virtual methods
.method public final A(Ljava/lang/String;Lׅ/ah;ZLׅ/rt0;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, p4, p5}, Lcom/maxmpz/milk/MilkRenderer;->c(Lׅ/bm;ZLׅ/rt0;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 4
    .line 5
    iget-boolean v0, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0xd

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0, p2, p1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 14

    .line 1
    invoke-super {p0}, Landroid/view/TextureView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget v7, v0, Lcom/maxmpz/milk/MilkRenderer;->e:I

    .line 11
    .line 12
    iget v8, v0, Lcom/maxmpz/milk/MilkRenderer;->f:I

    .line 13
    .line 14
    iget v13, v0, Lcom/maxmpz/milk/MilkRenderer;->o:F

    .line 15
    .line 16
    move-object v4, p0

    .line 17
    check-cast v4, Lcom/maxmpz/widget/player/MilkFRS;

    .line 18
    .line 19
    new-instance v2, Lcom/maxmpz/milk/MilkRenderer;

    .line 20
    .line 21
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const/4 v11, 0x0

    .line 26
    const/high16 v12, 0x3f800000    # 1.0f

    .line 27
    .line 28
    const/4 v5, 0x1

    .line 29
    const/4 v6, 0x2

    .line 30
    const/4 v9, -0x1

    .line 31
    const/high16 v10, -0x40800000    # -1.0f

    .line 32
    .line 33
    invoke-direct/range {v2 .. v13}, Lcom/maxmpz/milk/MilkRenderer;-><init>(Landroid/content/Context;Landroid/view/View;IIIIIFFFF)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/hu0;->Х()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/TextureView;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/hu0;->A:Landroid/view/Surface;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    new-instance p2, Landroid/view/Surface;

    .line 6
    .line 7
    invoke-direct {p2, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 8
    .line 9
    .line 10
    iget-object p3, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 11
    .line 12
    invoke-virtual {p3, p2}, Lcom/maxmpz/milk/MilkRenderer;->o(Landroid/view/Surface;)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lׅ/hu0;->A:Landroid/view/Surface;

    .line 16
    .line 17
    iput-object p1, p0, Lׅ/hu0;->x:Landroid/graphics/SurfaceTexture;

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p0, Lׅ/hu0;->x:Landroid/graphics/SurfaceTexture;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroid/view/TextureView;->setSurfaceTexture(Landroid/graphics/SurfaceTexture;)V

    .line 23
    .line 24
    .line 25
    const/high16 p1, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/maxmpz/milk/MilkRenderer;->e()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/hu0;->x:Landroid/graphics/SurfaceTexture;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    .line 1
    if-lez p2, :cond_1

    .line 2
    .line 3
    if-lez p3, :cond_1

    .line 4
    .line 5
    const/16 p1, 0xfa0

    .line 6
    .line 7
    if-gt p2, p1, :cond_1

    .line 8
    .line 9
    if-le p3, p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 13
    .line 14
    iget-object v0, p1, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 15
    .line 16
    iget-boolean p1, p1, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x5

    .line 21
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1, p2, p3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    const/4 p2, 0x4

    .line 17
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/TextureView;->onVisibilityChanged(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    iget-object v1, p1, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 25
    .line 26
    const/4 v2, 0x6

    .line 27
    const/4 v3, 0x0

    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    iget-boolean p1, p1, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 31
    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v0, v3, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    iget-boolean p1, p1, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 49
    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2, v3, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/16 p2, 0x10

    .line 63
    .line 64
    int-to-long v2, p2

    .line 65
    invoke-virtual {v1, p1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 66
    .line 67
    .line 68
    :cond_2
    return-void
.end method

.method public final А(ZZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/maxmpz/milk/MilkRenderer;->B(ZZZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final В(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/maxmpz/milk/MilkRenderer;->с(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract Х()V
.end method

.method public final х(IIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/maxmpz/milk/MilkRenderer;->b(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
