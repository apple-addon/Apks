.class public final Lׅ/c40;
.super Landroid/text/style/ImageSpan;
.source "_"


# instance fields
.field public final A:Landroid/graphics/Rect;

.field public final B:Z

.field public X:F

.field public x:Landroid/graphics/Typeface;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lׅ/c40;->B:Z

    .line 5
    .line 6
    new-instance p1, Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/c40;->A:Landroid/graphics/Rect;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V
    .locals 1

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
    iget-boolean p3, p0, Lׅ/c40;->B:Z

    .line 9
    .line 10
    const/high16 p4, 0x40000000    # 2.0f

    .line 11
    .line 12
    if-eqz p3, :cond_2

    .line 13
    .line 14
    int-to-float p3, p7

    .line 15
    invoke-virtual {p9}, Landroid/graphics/Paint;->getTextSize()F

    .line 16
    .line 17
    .line 18
    move-result p6

    .line 19
    iget p7, p0, Lׅ/c40;->X:F

    .line 20
    .line 21
    iget-object p8, p0, Lׅ/c40;->A:Landroid/graphics/Rect;

    .line 22
    .line 23
    cmpg-float p6, p6, p7

    .line 24
    .line 25
    if-nez p6, :cond_0

    .line 26
    .line 27
    invoke-virtual {p9}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 28
    .line 29
    .line 30
    move-result-object p6

    .line 31
    iget-object p7, p0, Lׅ/c40;->x:Landroid/graphics/Typeface;

    .line 32
    .line 33
    if-eq p6, p7, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 p6, 0x0

    .line 36
    const/4 p7, 0x1

    .line 37
    const-string v0, "H"

    .line 38
    .line 39
    invoke-virtual {p9, v0, p6, p7, p8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p9}, Landroid/graphics/Paint;->getTextSize()F

    .line 43
    .line 44
    .line 45
    move-result p6

    .line 46
    iput p6, p0, Lׅ/c40;->X:F

    .line 47
    .line 48
    invoke-virtual {p9}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 49
    .line 50
    .line 51
    move-result-object p6

    .line 52
    iput-object p6, p0, Lׅ/c40;->x:Landroid/graphics/Typeface;

    .line 53
    .line 54
    :cond_1
    iget p6, p8, Landroid/graphics/Rect;->top:I

    .line 55
    .line 56
    iget p7, p8, Landroid/graphics/Rect;->bottom:I

    .line 57
    .line 58
    add-int/2addr p6, p7

    .line 59
    int-to-float p6, p6

    .line 60
    div-float/2addr p6, p4

    .line 61
    add-float/2addr p6, p3

    .line 62
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-virtual {p3}, Landroid/graphics/Rect;->height()I

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    int-to-float p3, p3

    .line 71
    div-float/2addr p3, p4

    .line 72
    sub-float/2addr p6, p3

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual {p9}, Landroid/graphics/Paint;->getFontMetricsInt()Landroid/graphics/Paint$FontMetricsInt;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    int-to-float p6, p7

    .line 79
    iget p7, p3, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 80
    .line 81
    iget p3, p3, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 82
    .line 83
    add-int/2addr p7, p3

    .line 84
    int-to-float p3, p7

    .line 85
    div-float/2addr p3, p4

    .line 86
    add-float/2addr p3, p6

    .line 87
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 88
    .line 89
    .line 90
    move-result-object p6

    .line 91
    invoke-virtual {p6}, Landroid/graphics/Rect;->height()I

    .line 92
    .line 93
    .line 94
    move-result p6

    .line 95
    int-to-float p6, p6

    .line 96
    div-float/2addr p6, p4

    .line 97
    sub-float p6, p3, p6

    .line 98
    .line 99
    :goto_0
    invoke-virtual {p1, p5, p6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 106
    .line 107
    .line 108
    return-void
.end method
