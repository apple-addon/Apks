.class public Lcom/auraudio/music/ui/view/VUMeter;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final e:F = 3.5f

.field public static final f:F = 10.0f

.field public static final g:F = 2.0f

.field public static final h:F = 0.18f

.field public static final i:F = 0.35f

.field public static final j:J = 0x46L


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Landroid/graphics/Paint;

.field public c:F

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/VUMeter;->a(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/VUMeter;->a(Landroid/content/Context;)V

    return-void
.end method

.method private getMaxAmplitude()I
    .locals 3

    .line 1
    new-instance v0, Ljava/util/Random;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-direct {v0, v1, v2}, Ljava/util/Random;-><init>(J)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/Random;->nextInt()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f080554

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Landroid/graphics/Paint;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/view/VUMeter;->a:Landroid/graphics/Paint;

    .line 22
    .line 23
    const/4 v1, -0x1

    .line 24
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 25
    .line 26
    .line 27
    new-instance p1, Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/auraudio/music/ui/view/VUMeter;->b:Landroid/graphics/Paint;

    .line 33
    .line 34
    const/16 v0, 0x3c

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {v0, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    iput p1, p0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 46
    .line 47
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v7, p1

    .line 3
    .line 4
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, v0, Lcom/auraudio/music/ui/view/VUMeter;->d:Ljava/lang/Object;

    .line 8
    .line 9
    const v2, 0x3ec90fdb

    .line 10
    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/VUMeter;->getMaxAmplitude()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    int-to-float v1, v1

    .line 19
    const v3, 0x4016cbe5

    .line 20
    .line 21
    .line 22
    mul-float v1, v1, v3

    .line 23
    .line 24
    const/high16 v3, 0x47000000    # 32768.0f

    .line 25
    .line 26
    div-float/2addr v1, v3

    .line 27
    add-float/2addr v2, v1

    .line 28
    :cond_0
    iget v1, v0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 29
    .line 30
    cmpl-float v3, v2, v1

    .line 31
    .line 32
    if-lez v3, :cond_1

    .line 33
    .line 34
    iput v2, v0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const v3, 0x3e3851ec    # 0.18f

    .line 38
    .line 39
    .line 40
    sub-float/2addr v1, v3

    .line 41
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    iput v1, v0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 46
    .line 47
    :goto_0
    const v1, 0x402fede0

    .line 48
    .line 49
    .line 50
    iget v2, v0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 51
    .line 52
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iput v1, v0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    int-to-float v1, v1

    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    int-to-float v2, v2

    .line 68
    const/high16 v3, 0x40000000    # 2.0f

    .line 69
    .line 70
    div-float v8, v1, v3

    .line 71
    .line 72
    const/high16 v9, 0x40600000    # 3.5f

    .line 73
    .line 74
    sub-float v1, v2, v9

    .line 75
    .line 76
    const/high16 v4, 0x41200000    # 10.0f

    .line 77
    .line 78
    sub-float v10, v1, v4

    .line 79
    .line 80
    const/high16 v1, 0x40800000    # 4.0f

    .line 81
    .line 82
    mul-float v2, v2, v1

    .line 83
    .line 84
    const/high16 v1, 0x40a00000    # 5.0f

    .line 85
    .line 86
    div-float/2addr v2, v1

    .line 87
    iget v1, v0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 88
    .line 89
    float-to-double v4, v1

    .line 90
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 91
    .line 92
    .line 93
    move-result-wide v4

    .line 94
    double-to-float v1, v4

    .line 95
    iget v4, v0, Lcom/auraudio/music/ui/view/VUMeter;->c:F

    .line 96
    .line 97
    float-to-double v4, v4

    .line 98
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 99
    .line 100
    .line 101
    move-result-wide v4

    .line 102
    double-to-float v4, v4

    .line 103
    mul-float v4, v4, v2

    .line 104
    .line 105
    sub-float v11, v8, v4

    .line 106
    .line 107
    mul-float v2, v2, v1

    .line 108
    .line 109
    sub-float v12, v10, v2

    .line 110
    .line 111
    add-float v2, v11, v3

    .line 112
    .line 113
    add-float v4, v12, v3

    .line 114
    .line 115
    add-float v13, v8, v3

    .line 116
    .line 117
    add-float v14, v10, v3

    .line 118
    .line 119
    iget-object v6, v0, Lcom/auraudio/music/ui/view/VUMeter;->b:Landroid/graphics/Paint;

    .line 120
    .line 121
    move-object/from16 v1, p1

    .line 122
    .line 123
    move v3, v4

    .line 124
    move v4, v13

    .line 125
    move v5, v14

    .line 126
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, v0, Lcom/auraudio/music/ui/view/VUMeter;->b:Landroid/graphics/Paint;

    .line 130
    .line 131
    invoke-virtual {v7, v13, v14, v9, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 132
    .line 133
    .line 134
    iget-object v6, v0, Lcom/auraudio/music/ui/view/VUMeter;->a:Landroid/graphics/Paint;

    .line 135
    .line 136
    move-object/from16 v1, p1

    .line 137
    .line 138
    move v2, v11

    .line 139
    move v3, v12

    .line 140
    move v4, v8

    .line 141
    move v5, v10

    .line 142
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 143
    .line 144
    .line 145
    iget-object v1, v0, Lcom/auraudio/music/ui/view/VUMeter;->a:Landroid/graphics/Paint;

    .line 146
    .line 147
    invoke-virtual {v7, v8, v10, v9, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 148
    .line 149
    .line 150
    const-wide/16 v1, 0x46

    .line 151
    .line 152
    invoke-virtual {p0, v1, v2}, Landroid/view/View;->postInvalidateDelayed(J)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public setRecorder(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/VUMeter;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
