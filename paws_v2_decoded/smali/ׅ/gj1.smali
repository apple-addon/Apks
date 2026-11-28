.class public final Lׅ/gj1;
.super Landroid/view/ViewOutlineProvider;
.source "_"


# virtual methods
.method public final getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .locals 4

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.widget.player.RoundKnob"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/maxmpz/widget/player/RoundKnob;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v2, 0x16

    .line 15
    .line 16
    const/high16 v3, 0x3f000000    # 0.5f

    .line 17
    .line 18
    if-lt v1, v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->getOutline(Landroid/graphics/Outline;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    int-to-float v0, v0

    .line 28
    iget v1, p1, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 29
    .line 30
    add-float/2addr v0, v1

    .line 31
    add-float/2addr v0, v3

    .line 32
    float-to-int v0, v0

    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    int-to-float v1, v1

    .line 38
    iget p1, p1, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 39
    .line 40
    add-float/2addr v1, p1

    .line 41
    add-float/2addr v1, v3

    .line 42
    float-to-int p1, v1

    .line 43
    invoke-virtual {p2, v0, p1}, Landroid/graphics/Outline;->offset(II)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    sget-object v1, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    int-to-float v0, v0

    .line 61
    iget v2, p1, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 62
    .line 63
    add-float/2addr v0, v2

    .line 64
    add-float/2addr v0, v3

    .line 65
    float-to-int v0, v0

    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    int-to-float v2, v2

    .line 71
    iget p1, p1, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 72
    .line 73
    add-float/2addr v2, p1

    .line 74
    add-float/2addr v2, v3

    .line 75
    float-to-int p1, v2

    .line 76
    invoke-virtual {v1, v0, p1}, Landroid/graphics/Rect;->offset(II)V

    .line 77
    .line 78
    .line 79
    iget p1, v1, Landroid/graphics/Rect;->left:I

    .line 80
    .line 81
    iget v0, v1, Landroid/graphics/Rect;->top:I

    .line 82
    .line 83
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 84
    .line 85
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 86
    .line 87
    invoke-virtual {p2, p1, v0, v2, v1}, Landroid/graphics/Outline;->setOval(IIII)V

    .line 88
    .line 89
    .line 90
    :cond_1
    return-void
.end method
