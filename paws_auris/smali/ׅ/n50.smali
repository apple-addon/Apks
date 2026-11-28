.class public final Lׅ/n50;
.super Landroid/text/style/ImageSpan;
.source "_"


# virtual methods
.method public final draw(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/text/style/DynamicDrawableSpan;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p9}, Landroid/graphics/Paint;->getFontMetricsInt()Landroid/graphics/Paint$FontMetricsInt;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    int-to-float p4, p7

    .line 13
    iget p6, p3, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 14
    .line 15
    iget p3, p3, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 16
    .line 17
    add-int/2addr p6, p3

    .line 18
    int-to-float p3, p6

    .line 19
    const/high16 p6, 0x40000000    # 2.0f

    .line 20
    .line 21
    div-float/2addr p3, p6

    .line 22
    add-float/2addr p3, p4

    .line 23
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 24
    .line 25
    .line 26
    move-result-object p4

    .line 27
    invoke-virtual {p4}, Landroid/graphics/Rect;->height()I

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    int-to-float p4, p4

    .line 32
    div-float/2addr p4, p6

    .line 33
    sub-float/2addr p3, p4

    .line 34
    invoke-virtual {p1, p5, p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 41
    .line 42
    .line 43
    return-void
.end method
