.class public final Lcom/apple/android/music/player/g1$b;
.super Landroid/graphics/drawable/ShapeDrawable$ShaderFactory;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/g1;->a(Landroid/view/TextureView;Landroid/view/View;Landroid/view/View;Landroid/graphics/Bitmap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:[I

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Landroid/view/TextureView;

.field public final synthetic d:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/view/TextureView;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/g1$b;->b:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/g1$b;->c:Landroid/view/TextureView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/g1$b;->d:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/graphics/drawable/ShapeDrawable$ShaderFactory;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 p2, -0x1

    .line 12
    filled-new-array {p1, p1, p2}, [I

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/player/g1$b;->a:[I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final resize(II)Landroid/graphics/Shader;
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/g1$b;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lcom/apple/android/music/player/g1$b;->c:Landroid/view/TextureView;

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/view/View;->getY()F

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    add-float/2addr v3, v2

    .line 19
    sub-float/2addr v3, v1

    .line 20
    const/high16 v1, 0x3f000000    # 0.5f

    .line 21
    .line 22
    mul-float/2addr v1, v3

    .line 23
    const/high16 v2, 0x40000000    # 2.0f

    .line 24
    .line 25
    div-float v4, v1, v2

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-float v0, v0

    .line 32
    float-to-double v5, v0

    .line 33
    const/4 v0, 0x2

    .line 34
    int-to-double v7, v0

    .line 35
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    double-to-float v5, v5

    .line 40
    const/16 v6, 0x8

    .line 41
    .line 42
    int-to-float v6, v6

    .line 43
    div-float/2addr v5, v6

    .line 44
    div-float/2addr v5, v1

    .line 45
    add-float/2addr v5, v4

    .line 46
    sub-float v4, v3, v1

    .line 47
    .line 48
    add-float v9, v4, v5

    .line 49
    .line 50
    div-float v4, v5, v9

    .line 51
    .line 52
    const/4 v6, 0x3

    .line 53
    new-array v11, v6, [F

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x0

    .line 57
    aput v6, v11, v7

    .line 58
    .line 59
    const/4 v6, 0x1

    .line 60
    aput v4, v11, v6

    .line 61
    .line 62
    const/high16 v4, 0x3f800000    # 1.0f

    .line 63
    .line 64
    aput v4, v11, v0

    .line 65
    .line 66
    new-instance v4, Landroid/graphics/BitmapShader;

    .line 67
    .line 68
    sget-object v12, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 69
    .line 70
    sget-object v6, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 71
    .line 72
    iget-object v7, p0, Lcom/apple/android/music/player/g1$b;->d:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    invoke-direct {v4, v7, v12, v6}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 75
    .line 76
    .line 77
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 78
    .line 79
    const/16 v8, 0x21

    .line 80
    .line 81
    if-lt v6, v8, :cond_0

    .line 82
    .line 83
    invoke-static {v4}, LKf/m;->b(Landroid/graphics/BitmapShader;)V

    .line 84
    .line 85
    .line 86
    :cond_0
    sget-object v6, Lcom/apple/android/music/player/g1;->f:Landroid/graphics/Matrix;

    .line 87
    .line 88
    invoke-virtual {v6}, Landroid/graphics/Matrix;->reset()V

    .line 89
    .line 90
    .line 91
    int-to-float p1, p1

    .line 92
    const/high16 v8, 0x3fa00000    # 1.25f

    .line 93
    .line 94
    mul-float/2addr v8, p1

    .line 95
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    int-to-float v10, v10

    .line 100
    div-float/2addr v8, v10

    .line 101
    int-to-float p2, p2

    .line 102
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    int-to-float v7, v7

    .line 107
    div-float v7, p2, v7

    .line 108
    .line 109
    invoke-virtual {v6, v8, v7}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 110
    .line 111
    .line 112
    const/high16 v7, -0x41800000    # -0.25f

    .line 113
    .line 114
    mul-float/2addr v7, p1

    .line 115
    int-to-float v0, v0

    .line 116
    div-float/2addr v7, v0

    .line 117
    neg-float v0, v3

    .line 118
    invoke-virtual {v6, v7, v0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 119
    .line 120
    .line 121
    invoke-virtual {v4, v6}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 122
    .line 123
    .line 124
    new-instance v6, Landroid/graphics/RadialGradient;

    .line 125
    .line 126
    div-float v7, p1, v2

    .line 127
    .line 128
    sub-float/2addr p2, v1

    .line 129
    add-float v8, p2, v5

    .line 130
    .line 131
    iget-object v10, p0, Lcom/apple/android/music/player/g1$b;->a:[I

    .line 132
    .line 133
    invoke-direct/range {v6 .. v12}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 134
    .line 135
    .line 136
    new-instance p0, Landroid/graphics/ComposeShader;

    .line 137
    .line 138
    sget-object p1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 139
    .line 140
    invoke-direct {p0, v6, v4, p1}, Landroid/graphics/ComposeShader;-><init>(Landroid/graphics/Shader;Landroid/graphics/Shader;Landroid/graphics/PorterDuff$Mode;)V

    .line 141
    .line 142
    .line 143
    return-object p0
.end method
