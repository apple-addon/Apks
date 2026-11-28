.class public final Lׅ/h10;
.super Landroid/graphics/drawable/Drawable;
.source "_"


# static fields
.field public static final Р:[F


# instance fields
.field public A:I

.field public final B:Landroid/graphics/Paint;

.field public final H:[F

.field public K:Lׅ/К;

.field public X:I

.field public x:I

.field public y:I

.field public А:F

.field public final В:Landroid/graphics/Paint;

.field public К:Z

.field public final Н:[F

.field public Х:I

.field public у:I

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    sput-object v0, Lׅ/h10;->Р:[F

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Paint;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/h10;->В:Landroid/graphics/Paint;

    .line 10
    .line 11
    new-instance v1, Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lׅ/h10;->B:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iput-boolean v2, p0, Lׅ/h10;->К:Z

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    new-array v4, v3, [F

    .line 23
    .line 24
    iput-object v4, p0, Lׅ/h10;->Н:[F

    .line 25
    .line 26
    new-array v3, v3, [F

    .line 27
    .line 28
    iput-object v3, p0, Lׅ/h10;->H:[F

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 31
    .line 32
    .line 33
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 34
    .line 35
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 36
    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 40
    .line 41
    .line 42
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 56
    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v9, v0, Lׅ/h10;->В:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v9}, Landroid/graphics/Paint;->getColor()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    iget v2, v1, Landroid/graphics/Rect;->left:I

    .line 16
    .line 17
    iget v3, v0, Lׅ/h10;->A:I

    .line 18
    .line 19
    add-int/2addr v2, v3

    .line 20
    int-to-float v3, v2

    .line 21
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 22
    .line 23
    iget v4, v0, Lׅ/h10;->Х:I

    .line 24
    .line 25
    add-int/2addr v2, v4

    .line 26
    int-to-float v4, v2

    .line 27
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 28
    .line 29
    iget v5, v0, Lׅ/h10;->х:I

    .line 30
    .line 31
    sub-int/2addr v2, v5

    .line 32
    int-to-float v5, v2

    .line 33
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 34
    .line 35
    iget v2, v0, Lׅ/h10;->X:I

    .line 36
    .line 37
    sub-int/2addr v1, v2

    .line 38
    int-to-float v6, v1

    .line 39
    iget v7, v0, Lׅ/h10;->А:F

    .line 40
    .line 41
    move v8, v7

    .line 42
    move-object/from16 v2, p1

    .line 43
    .line 44
    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    iget-boolean v2, v0, Lׅ/h10;->К:Z

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    iget-object v15, v0, Lׅ/h10;->B:Landroid/graphics/Paint;

    .line 53
    .line 54
    invoke-virtual {v15}, Landroid/graphics/Paint;->getColor()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 61
    .line 62
    iget v3, v0, Lׅ/h10;->x:I

    .line 63
    .line 64
    sub-int/2addr v2, v3

    .line 65
    int-to-float v2, v2

    .line 66
    invoke-virtual {v15}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    const/high16 v4, 0x40000000    # 2.0f

    .line 71
    .line 72
    div-float/2addr v3, v4

    .line 73
    sub-float v11, v2, v3

    .line 74
    .line 75
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 76
    .line 77
    iget v3, v0, Lׅ/h10;->y:I

    .line 78
    .line 79
    add-int/2addr v2, v3

    .line 80
    int-to-float v12, v2

    .line 81
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 82
    .line 83
    iget v2, v0, Lׅ/h10;->у:I

    .line 84
    .line 85
    sub-int/2addr v1, v2

    .line 86
    int-to-float v14, v1

    .line 87
    move v13, v11

    .line 88
    move-object/from16 v10, p1

    .line 89
    .line 90
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 91
    .line 92
    .line 93
    :cond_1
    return-void
.end method

.method public final getOpacity()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final setAlpha(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method
