.class public final Lcom/apple/android/music/common/views/e0;
.super Lcom/apple/android/music/common/views/H;
.source "MusicApp"


# instance fields
.field public b:Landroid/graphics/Bitmap;

.field public c:Landroid/graphics/Bitmap;

.field public d:Landroid/graphics/Paint;

.field public e:Landroid/graphics/Paint;

.field public f:I


# virtual methods
.method public final a(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/e0;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/views/e0;->b:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/common/views/e0;->d:Landroid/graphics/Paint;

    .line 15
    .line 16
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/e0;->c:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/common/views/e0;->c:Landroid/graphics/Bitmap;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/common/views/e0;->e:Landroid/graphics/Paint;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1, v1, p0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final d(II)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/common/views/e0;->b:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    if-eqz v3, :cond_1

    .line 10
    .line 11
    iget-object v3, v0, Lcom/apple/android/music/common/views/e0;->c:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    :goto_0
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 18
    .line 19
    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iput-object v4, v0, Lcom/apple/android/music/common/views/e0;->b:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iput-object v3, v0, Lcom/apple/android/music/common/views/e0;->c:Landroid/graphics/Bitmap;

    .line 30
    .line 31
    const/high16 v3, -0x1000000

    .line 32
    .line 33
    const v4, 0x3ea3d70a    # 0.32f

    .line 34
    .line 35
    .line 36
    invoke-static {v4, v3}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    new-instance v5, Landroid/graphics/LinearGradient;

    .line 41
    .line 42
    div-int/lit8 v3, v1, 0x2

    .line 43
    .line 44
    int-to-float v6, v3

    .line 45
    iget v3, v0, Lcom/apple/android/music/common/views/e0;->f:I

    .line 46
    .line 47
    int-to-float v9, v3

    .line 48
    sget-object v12, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    const/4 v11, 0x0

    .line 52
    move v8, v6

    .line 53
    invoke-direct/range {v5 .. v12}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 54
    .line 55
    .line 56
    move-object v3, v5

    .line 57
    new-instance v5, Landroid/graphics/LinearGradient;

    .line 58
    .line 59
    int-to-float v7, v2

    .line 60
    iget v4, v0, Lcom/apple/android/music/common/views/e0;->f:I

    .line 61
    .line 62
    sub-int/2addr v2, v4

    .line 63
    int-to-float v9, v2

    .line 64
    invoke-direct/range {v5 .. v12}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 65
    .line 66
    .line 67
    move/from16 v17, v7

    .line 68
    .line 69
    new-instance v2, Landroid/graphics/Paint;

    .line 70
    .line 71
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v2, v0, Lcom/apple/android/music/common/views/e0;->d:Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 77
    .line 78
    .line 79
    new-instance v2, Landroid/graphics/Paint;

    .line 80
    .line 81
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object v2, v0, Lcom/apple/android/music/common/views/e0;->e:Landroid/graphics/Paint;

    .line 85
    .line 86
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 87
    .line 88
    .line 89
    new-instance v13, Landroid/graphics/Canvas;

    .line 90
    .line 91
    iget-object v2, v0, Lcom/apple/android/music/common/views/e0;->b:Landroid/graphics/Bitmap;

    .line 92
    .line 93
    invoke-direct {v13, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 94
    .line 95
    .line 96
    int-to-float v1, v1

    .line 97
    iget-object v2, v0, Lcom/apple/android/music/common/views/e0;->d:Landroid/graphics/Paint;

    .line 98
    .line 99
    const/4 v14, 0x0

    .line 100
    const/4 v15, 0x0

    .line 101
    move/from16 v16, v1

    .line 102
    .line 103
    move-object/from16 v18, v2

    .line 104
    .line 105
    invoke-virtual/range {v13 .. v18}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, v0, Lcom/apple/android/music/common/views/e0;->c:Landroid/graphics/Bitmap;

    .line 109
    .line 110
    invoke-virtual {v13, v1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 111
    .line 112
    .line 113
    iget-object v0, v0, Lcom/apple/android/music/common/views/e0;->e:Landroid/graphics/Paint;

    .line 114
    .line 115
    move-object/from16 v18, v0

    .line 116
    .line 117
    invoke-virtual/range {v13 .. v18}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method
