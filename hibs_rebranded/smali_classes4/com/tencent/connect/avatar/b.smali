.class public Lcom/tencent/connect/avatar/b;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field private a:Landroid/graphics/Rect;

.field private b:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/tencent/connect/avatar/b;->b()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private b()V
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Landroid/graphics/Rect;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/tencent/connect/avatar/b;->a:Landroid/graphics/Rect;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/tencent/connect/avatar/b;->a:Landroid/graphics/Rect;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/lit16 v2, v1, -0x8c

    .line 21
    .line 22
    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v3, 0x280

    .line 27
    .line 28
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    sub-int/2addr v0, v2

    .line 33
    div-int/lit8 v0, v0, 0x2

    .line 34
    .line 35
    sub-int/2addr v1, v2

    .line 36
    div-int/lit8 v1, v1, 0x2

    .line 37
    .line 38
    add-int v3, v0, v2

    .line 39
    .line 40
    add-int/2addr v2, v1

    .line 41
    iget-object v4, p0, Lcom/tencent/connect/avatar/b;->a:Landroid/graphics/Rect;

    .line 42
    .line 43
    invoke-virtual {v4, v0, v1, v3, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, Lcom/tencent/connect/avatar/b;->a:Landroid/graphics/Rect;

    .line 47
    .line 48
    return-object v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/tencent/connect/avatar/b;->a()Landroid/graphics/Rect;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget-object v3, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 17
    .line 18
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 19
    .line 20
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 24
    .line 25
    const/16 v4, 0x64

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v4, v5, v5, v5}, Landroid/graphics/Color;->argb(IIII)I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 33
    .line 34
    .line 35
    int-to-float v1, v1

    .line 36
    iget v3, v0, Landroid/graphics/Rect;->top:I

    .line 37
    .line 38
    int-to-float v11, v3

    .line 39
    iget-object v12, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    move-object v7, p1

    .line 44
    move v10, v1

    .line 45
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 46
    .line 47
    .line 48
    iget v3, v0, Landroid/graphics/Rect;->bottom:I

    .line 49
    .line 50
    int-to-float v9, v3

    .line 51
    int-to-float v11, v2

    .line 52
    iget-object v12, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 53
    .line 54
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 55
    .line 56
    .line 57
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 58
    .line 59
    int-to-float v8, v2

    .line 60
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 61
    .line 62
    int-to-float v9, v2

    .line 63
    iget v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 64
    .line 65
    int-to-float v10, v2

    .line 66
    iget-object v11, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 67
    .line 68
    const/4 v7, 0x0

    .line 69
    move-object v6, p1

    .line 70
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 71
    .line 72
    .line 73
    iget v2, v0, Landroid/graphics/Rect;->right:I

    .line 74
    .line 75
    int-to-float v8, v2

    .line 76
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 77
    .line 78
    int-to-float v9, v2

    .line 79
    iget v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 80
    .line 81
    int-to-float v11, v2

    .line 82
    iget-object v12, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 83
    .line 84
    move-object v7, p1

    .line 85
    move v10, v1

    .line 86
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v4, v5, v5, v5}, Landroid/graphics/Color;->argb(IIII)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 94
    .line 95
    .line 96
    iget-object v1, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 97
    .line 98
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 101
    .line 102
    .line 103
    iget-object v1, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 104
    .line 105
    const/4 v2, -0x1

    .line 106
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 107
    .line 108
    .line 109
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 110
    .line 111
    int-to-float v3, v1

    .line 112
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 113
    .line 114
    int-to-float v4, v1

    .line 115
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 116
    .line 117
    add-int/lit8 v1, v1, -0x1

    .line 118
    .line 119
    int-to-float v5, v1

    .line 120
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 121
    .line 122
    int-to-float v6, v0

    .line 123
    iget-object v7, p0, Lcom/tencent/connect/avatar/b;->b:Landroid/graphics/Paint;

    .line 124
    .line 125
    move-object v2, p1

    .line 126
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method
