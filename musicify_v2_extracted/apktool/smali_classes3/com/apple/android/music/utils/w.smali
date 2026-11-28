.class public final Lcom/apple/android/music/utils/w;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:F

.field public b:F

.field public final c:Landroid/text/TextPaint;


# direct methods
.method public constructor <init>(FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/utils/w;->b:F

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/utils/w;->a:F

    .line 7
    .line 8
    new-instance p1, Landroid/text/TextPaint;

    .line 9
    .line 10
    invoke-direct {p1}, Landroid/text/TextPaint;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/utils/w;->c:Landroid/text/TextPaint;

    .line 14
    .line 15
    return-void
.end method

.method public static a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIFF)F
    .locals 11

    .line 1
    sub-float v0, p5, p4

    .line 2
    .line 3
    const/high16 v2, 0x40000000    # 2.0f

    .line 4
    .line 5
    cmpg-float v0, v0, v2

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    return p4

    .line 10
    :cond_0
    add-float v0, p4, p5

    .line 11
    .line 12
    div-float v9, v0, v2

    .line 13
    .line 14
    invoke-virtual {p1, v9}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 15
    .line 16
    .line 17
    const/4 v10, 0x1

    .line 18
    if-le p3, v10, :cond_1

    .line 19
    .line 20
    new-instance v0, Landroid/text/StaticLayout;

    .line 21
    .line 22
    sget-object v4, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 23
    .line 24
    const/4 v7, 0x1

    .line 25
    const/high16 v5, 0x3f800000    # 1.0f

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v1, p0

    .line 29
    move-object v2, p1

    .line 30
    move v3, p2

    .line 31
    invoke-direct/range {v0 .. v7}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 32
    .line 33
    .line 34
    :goto_0
    move-object v6, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    if-eqz v6, :cond_2

    .line 39
    .line 40
    invoke-virtual {v6}, Landroid/text/StaticLayout;->getLineCount()I

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    :cond_2
    if-le v10, p3, :cond_3

    .line 45
    .line 46
    move-object v0, p0

    .line 47
    move-object v1, p1

    .line 48
    move v2, p2

    .line 49
    move v3, p3

    .line 50
    move v4, p4

    .line 51
    move v5, v9

    .line 52
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/utils/w;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIFF)F

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    return v0

    .line 57
    :cond_3
    move v4, v9

    .line 58
    if-ge v10, p3, :cond_4

    .line 59
    .line 60
    move-object v0, p0

    .line 61
    move-object v1, p1

    .line 62
    move v2, p2

    .line 63
    move v3, p3

    .line 64
    move/from16 v5, p5

    .line 65
    .line 66
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/utils/w;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIFF)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    return v0

    .line 71
    :cond_4
    const/4 v0, 0x0

    .line 72
    if-nez v6, :cond_5

    .line 73
    .line 74
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {p1, p0, v0, v2}, Landroid/graphics/Paint;->measureText(Ljava/lang/CharSequence;II)F

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    move v6, v0

    .line 83
    goto :goto_3

    .line 84
    :cond_5
    invoke-virtual {v6}, Landroid/text/StaticLayout;->getLineCount()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    const/4 v5, 0x0

    .line 89
    :goto_2
    if-ge v0, v2, :cond_7

    .line 90
    .line 91
    invoke-virtual {v6, v0}, Landroid/text/Layout;->getLineWidth(I)F

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    cmpl-float v8, v7, v5

    .line 96
    .line 97
    if-lez v8, :cond_6

    .line 98
    .line 99
    move v5, v7

    .line 100
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_7
    move v6, v5

    .line 104
    :goto_3
    int-to-float v7, p2

    .line 105
    cmpl-float v0, v6, v7

    .line 106
    .line 107
    if-lez v0, :cond_8

    .line 108
    .line 109
    move-object v0, p0

    .line 110
    move-object v1, p1

    .line 111
    move v2, p2

    .line 112
    move v3, p3

    .line 113
    move v5, v4

    .line 114
    move v4, p4

    .line 115
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/utils/w;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIFF)F

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    return v0

    .line 120
    :cond_8
    cmpg-float v0, v6, v7

    .line 121
    .line 122
    if-gez v0, :cond_9

    .line 123
    .line 124
    move-object v0, p0

    .line 125
    move-object v1, p1

    .line 126
    move v2, p2

    .line 127
    move v3, p3

    .line 128
    move/from16 v5, p5

    .line 129
    .line 130
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/utils/w;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIFF)F

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    return v0

    .line 135
    :cond_9
    return v4
.end method


# virtual methods
.method public final b(Landroid/widget/TextView;)Z
    .locals 13

    .line 1
    invoke-virtual {p1}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/text/method/SingleLineTransformationMethod;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move v0, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getMaxLines()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :goto_0
    const/4 v2, 0x0

    .line 17
    if-gtz v0, :cond_1

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    sub-int/2addr v3, v4

    .line 29
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    sub-int v8, v3, v4

    .line 34
    .line 35
    if-gtz v8, :cond_2

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {p1}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    if-eqz v4, :cond_3

    .line 47
    .line 48
    invoke-interface {v4, v3, p1}, Landroid/text/method/TransformationMethod;->getTransformation(Ljava/lang/CharSequence;Landroid/view/View;)Ljava/lang/CharSequence;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    :cond_3
    move-object v6, v3

    .line 53
    iget-object v7, p0, Lcom/apple/android/music/utils/w;->c:Landroid/text/TextPaint;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {v7, p0}, Landroid/text/TextPaint;->set(Landroid/text/TextPaint;)V

    .line 60
    .line 61
    .line 62
    if-ne v0, v1, :cond_4

    .line 63
    .line 64
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-virtual {v7, v6, v2, p0}, Landroid/graphics/Paint;->measureText(Ljava/lang/CharSequence;II)F

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    int-to-float p1, v8

    .line 73
    cmpl-float p0, p0, p1

    .line 74
    .line 75
    if-lez p0, :cond_5

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    new-instance v5, Landroid/text/StaticLayout;

    .line 79
    .line 80
    sget-object v9, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    const/4 v12, 0x1

    .line 84
    const/high16 v10, 0x3f800000    # 1.0f

    .line 85
    .line 86
    invoke-direct/range {v5 .. v12}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5}, Landroid/text/StaticLayout;->getLineCount()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-le p0, v0, :cond_5

    .line 94
    .line 95
    :goto_1
    return v1

    .line 96
    :cond_5
    :goto_2
    return v2
.end method

.method public final c(Landroid/widget/TextView;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/text/method/SingleLineTransformationMethod;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    :goto_0
    move v4, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getMaxLines()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    goto :goto_0

    .line 17
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    sub-int/2addr v0, v1

    .line 26
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    sub-int v3, v0, v1

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-interface {v1, v0, p1}, Landroid/text/method/TransformationMethod;->getTransformation(Ljava/lang/CharSequence;Landroid/view/View;)Ljava/lang/CharSequence;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_1
    move-object v1, v0

    .line 47
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/w;->b(Landroid/widget/TextView;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/utils/w;->c:Landroid/text/TextPaint;

    .line 54
    .line 55
    iget v5, p0, Lcom/apple/android/music/utils/w;->b:F

    .line 56
    .line 57
    iget v6, p0, Lcom/apple/android/music/utils/w;->a:F

    .line 58
    .line 59
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/utils/w;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIFF)F

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    invoke-virtual {p1}, Landroid/widget/TextView;->getTextSize()F

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    cmpl-float v0, p0, v0

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-virtual {p1, v0, p0}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 73
    .line 74
    .line 75
    new-instance p0, Lcom/apple/android/music/utils/w$a;

    .line 76
    .line 77
    invoke-direct {p0, p1}, Lcom/apple/android/music/utils/w$a;-><init>(Landroid/widget/TextView;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 81
    .line 82
    .line 83
    :cond_2
    return-void
.end method
