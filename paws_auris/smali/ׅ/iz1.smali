.class public final Lׅ/iz1;
.super Landroid/text/style/ReplacementSpan;
.source "_"

# interfaces
.implements Landroid/text/style/LineHeightSpan;


# static fields
.field public static final synthetic P:I


# instance fields
.field public final A:I

.field public final B:I

.field public final H:Z

.field public final K:F

.field public final X:I

.field public final x:I

.field public final y:I

.field public final Р:Landroid/graphics/Paint$FontMetrics;


# direct methods
.method public constructor <init>(IIIIIFZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/text/style/ReplacementSpan;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/iz1;->B:I

    .line 5
    .line 6
    iput p2, p0, Lׅ/iz1;->A:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/iz1;->X:I

    .line 9
    .line 10
    iput p4, p0, Lׅ/iz1;->x:I

    .line 11
    .line 12
    iput p5, p0, Lׅ/iz1;->y:I

    .line 13
    .line 14
    iput p6, p0, Lׅ/iz1;->K:F

    .line 15
    .line 16
    iput-boolean p7, p0, Lׅ/iz1;->H:Z

    .line 17
    .line 18
    new-instance p1, Landroid/graphics/Paint$FontMetrics;

    .line 19
    .line 20
    invoke-direct {p1}, Landroid/graphics/Paint$FontMetrics;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lׅ/iz1;->Р:Landroid/graphics/Paint$FontMetrics;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final chooseHeight(Ljava/lang/CharSequence;IIIILandroid/graphics/Paint$FontMetricsInt;)V
    .locals 0

    .line 1
    iget p1, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 2
    .line 3
    iget p2, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 4
    .line 5
    sub-int/2addr p1, p2

    .line 6
    if-gtz p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget p1, p0, Lׅ/iz1;->A:I

    .line 10
    .line 11
    iget p3, p0, Lׅ/iz1;->X:I

    .line 12
    .line 13
    add-int p4, p1, p3

    .line 14
    .line 15
    sub-int/2addr p2, p4

    .line 16
    iput p2, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 17
    .line 18
    iget p2, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 19
    .line 20
    add-int/2addr p1, p3

    .line 21
    add-int/2addr p1, p2

    .line 22
    iput p1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 23
    .line 24
    return-void
.end method

.method public final draw(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V
    .locals 14

    .line 1
    move/from16 v0, p6

    .line 2
    .line 3
    move/from16 v1, p8

    .line 4
    .line 5
    move-object/from16 v7, p9

    .line 6
    .line 7
    invoke-virtual {v7}, Landroid/graphics/Paint;->getTextSize()F

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget v3, p0, Lׅ/iz1;->K:F

    .line 12
    .line 13
    mul-float v2, v2, v3

    .line 14
    .line 15
    invoke-virtual {v7, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 16
    .line 17
    .line 18
    move-object/from16 v8, p2

    .line 19
    .line 20
    move/from16 v9, p3

    .line 21
    .line 22
    move/from16 v10, p4

    .line 23
    .line 24
    invoke-virtual {v7, v8, v9, v10}, Landroid/graphics/Paint;->measureText(Ljava/lang/CharSequence;II)F

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    move/from16 v3, p7

    .line 29
    .line 30
    int-to-float v11, v3

    .line 31
    sub-int v3, v1, v0

    .line 32
    .line 33
    iget v4, p0, Lׅ/iz1;->X:I

    .line 34
    .line 35
    sub-int v5, v3, v4

    .line 36
    .line 37
    int-to-float v5, v5

    .line 38
    iget v6, p0, Lׅ/iz1;->y:I

    .line 39
    .line 40
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 41
    .line 42
    .line 43
    iget-object v6, p0, Lׅ/iz1;->Р:Landroid/graphics/Paint$FontMetrics;

    .line 44
    .line 45
    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 46
    .line 47
    .line 48
    iget-boolean v12, p0, Lׅ/iz1;->H:Z

    .line 49
    .line 50
    iget v13, p0, Lׅ/iz1;->B:I

    .line 51
    .line 52
    if-nez v12, :cond_0

    .line 53
    .line 54
    iget v11, v6, Landroid/graphics/Paint$FontMetrics;->bottom:F

    .line 55
    .line 56
    iget v12, v6, Landroid/graphics/Paint$FontMetrics;->top:F

    .line 57
    .line 58
    sub-float/2addr v11, v12

    .line 59
    int-to-float v3, v3

    .line 60
    sub-float/2addr v3, v11

    .line 61
    const/high16 v11, 0x40000000    # 2.0f

    .line 62
    .line 63
    div-float/2addr v3, v11

    .line 64
    int-to-float v1, v1

    .line 65
    sub-float v3, v1, v3

    .line 66
    .line 67
    iget v6, v6, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 68
    .line 69
    sub-float v11, v3, v6

    .line 70
    .line 71
    int-to-float v0, v0

    .line 72
    int-to-float v3, v4

    .line 73
    add-float/2addr v0, v3

    .line 74
    add-float v2, p5, v2

    .line 75
    .line 76
    int-to-float v4, v13

    .line 77
    add-float/2addr v2, v4

    .line 78
    add-float/2addr v2, v4

    .line 79
    sub-float v4, v1, v3

    .line 80
    .line 81
    move v6, v5

    .line 82
    move/from16 v1, p5

    .line 83
    .line 84
    move v3, v2

    .line 85
    move v2, v0

    .line 86
    move-object v0, p1

    .line 87
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    move-object/from16 v7, p9

    .line 91
    .line 92
    :goto_0
    move v5, v11

    .line 93
    goto :goto_1

    .line 94
    :cond_0
    iget v0, v6, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 95
    .line 96
    add-float/2addr v0, v11

    .line 97
    iget v1, p0, Lׅ/iz1;->A:I

    .line 98
    .line 99
    int-to-float v1, v1

    .line 100
    sub-float/2addr v0, v1

    .line 101
    iget v3, v6, Landroid/graphics/Paint$FontMetrics;->bottom:F

    .line 102
    .line 103
    add-float/2addr v3, v11

    .line 104
    add-float v4, v3, v1

    .line 105
    .line 106
    add-float v1, p5, v2

    .line 107
    .line 108
    int-to-float v2, v13

    .line 109
    add-float/2addr v1, v2

    .line 110
    add-float v3, v1, v2

    .line 111
    .line 112
    move v6, v5

    .line 113
    move/from16 v1, p5

    .line 114
    .line 115
    move-object/from16 v7, p9

    .line 116
    .line 117
    move v2, v0

    .line 118
    move-object v0, p1

    .line 119
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :goto_1
    iget v0, p0, Lׅ/iz1;->x:I

    .line 124
    .line 125
    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 126
    .line 127
    .line 128
    int-to-float v0, v13

    .line 129
    add-float v4, p5, v0

    .line 130
    .line 131
    move-object v0, p1

    .line 132
    move-object v6, v7

    .line 133
    move-object v1, v8

    .line 134
    move v2, v9

    .line 135
    move v3, v10

    .line 136
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/CharSequence;IIFFLandroid/graphics/Paint;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public final getSize(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Paint;->getTextSize()F

    .line 2
    .line 3
    .line 4
    move-result p5

    .line 5
    iget v0, p0, Lׅ/iz1;->K:F

    .line 6
    .line 7
    mul-float p5, p5, v0

    .line 8
    .line 9
    invoke-virtual {p1, p5}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2, p3, p4}, Landroid/graphics/Paint;->measureText(Ljava/lang/CharSequence;II)F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget p2, p0, Lׅ/iz1;->B:I

    .line 21
    .line 22
    add-int/2addr p1, p2

    .line 23
    add-int/2addr p1, p2

    .line 24
    return p1
.end method
