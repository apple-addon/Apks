.class public Lcom/apple/android/music/player/LyricsBackgroundLayerView;
.super Landroid/view/View;
.source "MusicApp"


# static fields
.field public static final b0:F

.field public static final c0:F

.field public static final d0:Landroid/graphics/Bitmap;


# instance fields
.field public final H:Landroid/animation/ValueAnimator;

.field public final L:Landroid/animation/ValueAnimator;

.field public final M:Landroid/animation/ValueAnimator;

.field public Q:Z

.field public T:I

.field public U:Z

.field public V:Z

.field public W:F

.field public final a:F

.field public a0:F

.field public b:Landroid/graphics/Bitmap;

.field public c:Landroid/graphics/Bitmap;

.field public final d:Ljava/util/HashMap;

.field public e:Landroid/graphics/Bitmap;

.field public f:Landroid/graphics/BitmapShader;

.field public final g:Landroid/graphics/Paint;

.field public h:Landroid/graphics/BitmapShader;

.field public final j:Landroid/graphics/Paint;

.field public final k:Landroid/graphics/Matrix;

.field public l:Landroid/graphics/Path;

.field public x:[F

.field public final y:Landroid/animation/ValueAnimator;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroid/content/res/Configuration;->densityDpi:I

    .line 16
    .line 17
    const/16 v1, 0x1a4

    .line 18
    .line 19
    if-lt v0, v1, :cond_0

    .line 20
    .line 21
    const/high16 v2, 0x41c00000    # 24.0f

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/high16 v2, 0x41800000    # 16.0f

    .line 25
    .line 26
    :goto_0
    sput v2, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b0:F

    .line 27
    .line 28
    if-lt v0, v1, :cond_1

    .line 29
    .line 30
    const/high16 v0, 0x42900000    # 72.0f

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/high16 v0, 0x42400000    # 48.0f

    .line 34
    .line 35
    :goto_1
    sput v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c0:F

    .line 36
    .line 37
    const/high16 v0, -0x1000000

    .line 38
    .line 39
    filled-new-array {v0}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    invoke-static {v0, v2, v2, v1}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d0:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    const/4 v0, 0x2

    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3, v1}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p2, 0x7f07051b

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p1

    iput p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a:F

    .line 5
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d:Ljava/util/HashMap;

    .line 6
    iput-boolean v1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->Q:Z

    .line 7
    iput v1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->T:I

    .line 8
    sget p1, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b0:F

    iput p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->W:F

    const/high16 p2, 0x40200000    # 2.5f

    .line 9
    iput p2, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a0:F

    .line 10
    new-instance p2, Landroid/graphics/Matrix;

    invoke-direct {p2}, Landroid/graphics/Matrix;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->k:Landroid/graphics/Matrix;

    .line 11
    invoke-virtual {p2, p1, p1}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 12
    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x7

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->g:Landroid/graphics/Paint;

    .line 13
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->j:Landroid/graphics/Paint;

    .line 14
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->g:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 15
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->j:Landroid/graphics/Paint;

    const/16 p2, 0xff

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setAlpha(I)V

    const/high16 p1, 0x3f800000    # 1.0f

    const/4 p2, 0x0

    .line 16
    new-array p3, v0, [F

    fill-array-data p3, :array_0

    invoke-static {p3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p3

    iput-object p3, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    const-wide/16 v1, 0x3e8

    .line 17
    invoke-virtual {p3, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 18
    iget-object p3, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    new-instance v1, Landroid/view/animation/PathInterpolator;

    const v2, 0x3e99999a    # 0.3f

    invoke-direct {v1, p2, p2, v2, p1}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    invoke-virtual {p3, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 19
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    new-instance p2, Lcom/apple/android/music/player/M;

    invoke-direct {p2, p0}, Lcom/apple/android/music/player/M;-><init>(Lcom/apple/android/music/player/LyricsBackgroundLayerView;)V

    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 20
    new-array p1, v0, [F

    fill-array-data p1, :array_1

    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    const-wide/32 p2, 0x1d4c0

    .line 21
    invoke-virtual {p1, p2, p3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 22
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    new-instance p2, Landroid/view/animation/LinearInterpolator;

    invoke-direct {p2}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 23
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    const/4 p2, -0x1

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 24
    new-array p1, v0, [F

    fill-array-data p1, :array_2

    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    const-wide/32 v1, 0x15f90

    .line 25
    invoke-virtual {p1, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 26
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    new-instance p3, Landroid/view/animation/LinearInterpolator;

    invoke-direct {p3}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {p1, p3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 27
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 28
    new-array p1, v0, [F

    fill-array-data p1, :array_3

    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    const-wide/32 v0, 0x11170

    .line 29
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 30
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    new-instance p3, Landroid/view/animation/LinearInterpolator;

    invoke-direct {p3}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {p1, p3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 31
    iget-object p0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    invoke-virtual {p0, p2}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    return-void

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data

    :array_1
    .array-data 4
        0x0
        -0x3c4c0000    # -360.0f
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x43b40000    # 360.0f
    .end array-data

    :array_3
    .array-data 4
        0x0
        0x43b40000    # 360.0f
    .end array-data
.end method

.method public static varargs a(Landroid/graphics/Bitmap;Landroid/graphics/Canvas;[I)Landroid/util/Pair;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Landroid/graphics/Canvas;",
            "[I)",
            "Landroid/util/Pair<",
            "Landroid/graphics/Bitmap;",
            "Landroid/graphics/Canvas;",
            ">;"
        }
    .end annotation

    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget v2, p2, v1

    .line 6
    .line 7
    new-instance v3, Landroid/graphics/Paint;

    .line 8
    .line 9
    const/4 v4, 0x7

    .line 10
    invoke-direct {v3, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 11
    .line 12
    .line 13
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 14
    .line 15
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p2, Landroid/util/Pair;

    .line 28
    .line 29
    invoke-direct {p2, p0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object p2
.end method

.method public static b(Landroid/graphics/Bitmap;IIJLandroid/content/Context;)Landroid/graphics/Bitmap;
    .locals 22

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
    move-wide/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v5, p5

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 12
    .line 13
    .line 14
    move-result-object v7

    .line 15
    invoke-virtual {v7}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    int-to-float v7, v1

    .line 19
    const v8, 0x3fa66666    # 1.3f

    .line 20
    .line 21
    .line 22
    mul-float/2addr v7, v8

    .line 23
    sget v9, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b0:F

    .line 24
    .line 25
    div-float/2addr v7, v9

    .line 26
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    int-to-float v10, v2

    .line 31
    mul-float/2addr v10, v8

    .line 32
    div-float/2addr v10, v9

    .line 33
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 34
    .line 35
    .line 36
    move-result v10

    .line 37
    sget-object v11, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 38
    .line 39
    invoke-static {v7, v10, v11}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 40
    .line 41
    .line 42
    move-result-object v12

    .line 43
    new-instance v13, Landroid/graphics/Canvas;

    .line 44
    .line 45
    invoke-direct {v13, v12}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    .line 49
    .line 50
    .line 51
    move-result v14

    .line 52
    int-to-float v14, v14

    .line 53
    mul-float/2addr v14, v8

    .line 54
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 55
    .line 56
    .line 57
    move-result v14

    .line 58
    int-to-float v14, v14

    .line 59
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 60
    .line 61
    .line 62
    move-result v15

    .line 63
    int-to-float v15, v15

    .line 64
    div-float v15, v14, v15

    .line 65
    .line 66
    int-to-float v7, v7

    .line 67
    move/from16 v16, v8

    .line 68
    .line 69
    sub-float v8, v14, v7

    .line 70
    .line 71
    neg-float v8, v8

    .line 72
    const/high16 v17, 0x40000000    # 2.0f

    .line 73
    .line 74
    div-float v8, v8, v17

    .line 75
    .line 76
    int-to-float v10, v10

    .line 77
    sub-float v6, v14, v10

    .line 78
    .line 79
    neg-float v6, v6

    .line 80
    div-float v6, v6, v17

    .line 81
    .line 82
    move/from16 v19, v7

    .line 83
    .line 84
    move/from16 v18, v10

    .line 85
    .line 86
    const/4 v7, 0x2

    .line 87
    new-array v10, v7, [F

    .line 88
    .line 89
    fill-array-data v10, :array_0

    .line 90
    .line 91
    .line 92
    invoke-static {v10}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    move/from16 v20, v8

    .line 97
    .line 98
    const-wide/32 v7, 0x1d4c0

    .line 99
    .line 100
    .line 101
    invoke-virtual {v10, v7, v8}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 102
    .line 103
    .line 104
    new-instance v7, Landroid/view/animation/LinearInterpolator;

    .line 105
    .line 106
    invoke-direct {v7}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v10, v7}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 110
    .line 111
    .line 112
    const/4 v7, -0x1

    .line 113
    invoke-virtual {v10, v7}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 114
    .line 115
    .line 116
    const/4 v8, 0x2

    .line 117
    new-array v7, v8, [F

    .line 118
    .line 119
    fill-array-data v7, :array_1

    .line 120
    .line 121
    .line 122
    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    move/from16 v21, v9

    .line 127
    .line 128
    const-wide/32 v8, 0x15f90

    .line 129
    .line 130
    .line 131
    invoke-virtual {v7, v8, v9}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 132
    .line 133
    .line 134
    new-instance v8, Landroid/view/animation/LinearInterpolator;

    .line 135
    .line 136
    invoke-direct {v8}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v7, v8}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 140
    .line 141
    .line 142
    const/4 v8, -0x1

    .line 143
    invoke-virtual {v7, v8}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 144
    .line 145
    .line 146
    const/4 v9, 0x2

    .line 147
    new-array v9, v9, [F

    .line 148
    .line 149
    fill-array-data v9, :array_2

    .line 150
    .line 151
    .line 152
    invoke-static {v9}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    const-wide/32 v1, 0x11170

    .line 157
    .line 158
    .line 159
    invoke-virtual {v9, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 160
    .line 161
    .line 162
    new-instance v1, Landroid/view/animation/LinearInterpolator;

    .line 163
    .line 164
    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v9, v8}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v10, v3, v4}, Landroid/animation/ValueAnimator;->setCurrentPlayTime(J)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v10}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    check-cast v1, Ljava/lang/Float;

    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    new-instance v2, Landroid/graphics/Matrix;

    .line 187
    .line 188
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2, v15, v15}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 192
    .line 193
    .line 194
    div-float v14, v14, v17

    .line 195
    .line 196
    invoke-virtual {v2, v1, v14, v14}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 197
    .line 198
    .line 199
    move/from16 v8, v20

    .line 200
    .line 201
    invoke-virtual {v2, v8, v6}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 202
    .line 203
    .line 204
    new-instance v1, Landroid/graphics/ColorMatrix;

    .line 205
    .line 206
    invoke-direct {v1}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 207
    .line 208
    .line 209
    const/high16 v10, 0x40200000    # 2.5f

    .line 210
    .line 211
    invoke-virtual {v1, v10}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 212
    .line 213
    .line 214
    new-instance v10, Landroid/graphics/ColorMatrixColorFilter;

    .line 215
    .line 216
    invoke-direct {v10, v1}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 217
    .line 218
    .line 219
    new-instance v1, Landroid/graphics/Paint;

    .line 220
    .line 221
    move-object/from16 v20, v11

    .line 222
    .line 223
    const/4 v11, 0x7

    .line 224
    invoke-direct {v1, v11}, Landroid/graphics/Paint;-><init>(I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v13, v0, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7, v3, v4}, Landroid/animation/ValueAnimator;->setCurrentPlayTime(J)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v7}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    check-cast v2, Ljava/lang/Float;

    .line 241
    .line 242
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    new-instance v7, Landroid/graphics/Matrix;

    .line 247
    .line 248
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v7, v15, v15}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v7, v2, v14, v14}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 255
    .line 256
    .line 257
    invoke-virtual {v7, v8, v6}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 258
    .line 259
    .line 260
    const v2, -0x408ccccd    # -0.95f

    .line 261
    .line 262
    .line 263
    mul-float v2, v2, v19

    .line 264
    .line 265
    const v10, -0x40cccccd    # -0.7f

    .line 266
    .line 267
    .line 268
    mul-float v10, v10, v18

    .line 269
    .line 270
    invoke-virtual {v7, v2, v10}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 271
    .line 272
    .line 273
    invoke-virtual {v13, v0, v7, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v9, v3, v4}, Landroid/animation/ValueAnimator;->setCurrentPlayTime(J)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v9}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    check-cast v2, Ljava/lang/Float;

    .line 284
    .line 285
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    new-instance v3, Landroid/graphics/Matrix;

    .line 290
    .line 291
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v3, v15, v15}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v3, v2, v14, v14}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 298
    .line 299
    .line 300
    invoke-virtual {v3, v8, v6}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 301
    .line 302
    .line 303
    const/high16 v4, -0x41000000    # -0.5f

    .line 304
    .line 305
    mul-float v7, v19, v4

    .line 306
    .line 307
    const v4, 0x3f333333    # 0.7f

    .line 308
    .line 309
    .line 310
    mul-float v10, v18, v4

    .line 311
    .line 312
    invoke-virtual {v3, v7, v10}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 313
    .line 314
    .line 315
    div-float v7, v19, v17

    .line 316
    .line 317
    div-float v10, v18, v17

    .line 318
    .line 319
    invoke-virtual {v3, v2, v7, v10}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 320
    .line 321
    .line 322
    invoke-virtual {v13, v0, v3, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 323
    .line 324
    .line 325
    new-instance v0, Landroid/util/Pair;

    .line 326
    .line 327
    invoke-direct {v0, v12, v13}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 331
    .line 332
    check-cast v1, Landroid/graphics/Bitmap;

    .line 333
    .line 334
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v0, Landroid/graphics/Canvas;

    .line 337
    .line 338
    const v2, 0x7f060116

    .line 339
    .line 340
    .line 341
    invoke-virtual {v5, v2}, Landroid/content/Context;->getColor(I)I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    const v3, 0x7f060117

    .line 346
    .line 347
    .line 348
    invoke-virtual {v5, v3}, Landroid/content/Context;->getColor(I)I

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    filled-new-array {v2, v3}, [I

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-static {v1, v0, v2}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a(Landroid/graphics/Bitmap;Landroid/graphics/Canvas;[I)Landroid/util/Pair;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    sget-object v1, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 361
    .line 362
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v0, Landroid/graphics/Bitmap;

    .line 365
    .line 366
    const-string v2, "inputBitmap"

    .line 367
    .line 368
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    const/16 v2, 0x19

    .line 372
    .line 373
    invoke-static {v1, v0, v2}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 382
    .line 383
    .line 384
    move-result v2

    .line 385
    int-to-float v1, v1

    .line 386
    div-float v3, v1, v16

    .line 387
    .line 388
    sub-float/2addr v1, v3

    .line 389
    neg-float v1, v1

    .line 390
    div-float v1, v1, v17

    .line 391
    .line 392
    int-to-float v2, v2

    .line 393
    div-float v3, v2, v16

    .line 394
    .line 395
    sub-float/2addr v2, v3

    .line 396
    neg-float v2, v2

    .line 397
    div-float v2, v2, v17

    .line 398
    .line 399
    new-instance v3, Landroid/graphics/Matrix;

    .line 400
    .line 401
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 402
    .line 403
    .line 404
    move/from16 v4, v21

    .line 405
    .line 406
    invoke-virtual {v3, v4, v4}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 407
    .line 408
    .line 409
    new-instance v4, Landroid/graphics/Matrix;

    .line 410
    .line 411
    invoke-direct {v4, v3}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v4, v1, v2}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 415
    .line 416
    .line 417
    move/from16 v1, p1

    .line 418
    .line 419
    move/from16 v2, p2

    .line 420
    .line 421
    move-object/from16 v3, v20

    .line 422
    .line 423
    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    new-instance v2, Landroid/graphics/Paint;

    .line 428
    .line 429
    invoke-direct {v2, v11}, Landroid/graphics/Paint;-><init>(I)V

    .line 430
    .line 431
    .line 432
    new-instance v3, Landroid/graphics/Canvas;

    .line 433
    .line 434
    invoke-direct {v3, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v3, v0, v4, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 438
    .line 439
    .line 440
    return-object v1

    .line 441
    :array_0
    .array-data 4
        0x0
        -0x3c4c0000    # -360.0f
    .end array-data

    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    :array_1
    .array-data 4
        0x0
        0x43b40000    # 360.0f
    .end array-data

    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    :array_2
    .array-data 4
        0x0
        0x43b40000    # 360.0f
    .end array-data
.end method


# virtual methods
.method public final c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->U:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->e()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->invalidate()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->pause()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->pause()V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->pause()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/animation/Animator;->isPaused()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->resume()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->resume()V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->resume()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final invalidate()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->V:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    invoke-super {p0}, Landroid/view/View;->invalidate()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/util/Pair;

    .line 25
    .line 26
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Landroid/graphics/Bitmap;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 31
    .line 32
    .line 33
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Landroid/graphics/Bitmap;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, Ljava/util/HashMap;->clear()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    if-eqz v2, :cond_13

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_13

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_13

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    goto/16 :goto_8

    .line 28
    .line 29
    :cond_0
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->f:Landroid/graphics/BitmapShader;

    .line 30
    .line 31
    sget-object v3, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d0:Landroid/graphics/Bitmap;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_d

    .line 42
    .line 43
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 44
    .line 45
    invoke-virtual {v2}, Landroid/animation/Animator;->isPaused()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_d

    .line 50
    .line 51
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 56
    .line 57
    iget v6, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a0:F

    .line 58
    .line 59
    iget v7, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->W:F

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    int-to-float v8, v8

    .line 66
    const v9, 0x3fa66666    # 1.3f

    .line 67
    .line 68
    .line 69
    mul-float/2addr v8, v9

    .line 70
    div-float/2addr v8, v7

    .line 71
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 76
    .line 77
    .line 78
    move-result v10

    .line 79
    int-to-float v10, v10

    .line 80
    mul-float/2addr v10, v9

    .line 81
    div-float/2addr v10, v7

    .line 82
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    new-instance v10, Landroid/util/Pair;

    .line 87
    .line 88
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v12

    .line 96
    invoke-direct {v10, v11, v12}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v11, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d:Ljava/util/HashMap;

    .line 100
    .line 101
    invoke-virtual {v11, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v12

    .line 105
    if-eqz v12, :cond_2

    .line 106
    .line 107
    invoke-virtual {v11, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    check-cast v10, Landroid/util/Pair;

    .line 112
    .line 113
    iget-object v11, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v11, Landroid/graphics/Bitmap;

    .line 116
    .line 117
    iget-object v10, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v10, Landroid/graphics/Bitmap;

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_2
    sget-object v12, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 123
    .line 124
    invoke-static {v8, v7, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 125
    .line 126
    .line 127
    move-result-object v13

    .line 128
    invoke-static {v8, v7, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    new-instance v14, Landroid/util/Pair;

    .line 133
    .line 134
    invoke-direct {v14, v13, v12}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v11, v10, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-object v10, v12

    .line 141
    move-object v11, v13

    .line 142
    :goto_0
    iget-object v12, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->e:Landroid/graphics/Bitmap;

    .line 143
    .line 144
    if-eq v12, v11, :cond_3

    .line 145
    .line 146
    move-object v10, v11

    .line 147
    :cond_3
    iput-object v10, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->e:Landroid/graphics/Bitmap;

    .line 148
    .line 149
    new-instance v10, Landroid/graphics/Canvas;

    .line 150
    .line 151
    iget-object v11, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->e:Landroid/graphics/Bitmap;

    .line 152
    .line 153
    invoke-direct {v10, v11}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 154
    .line 155
    .line 156
    invoke-static {v8, v7}, Ljava/lang/Math;->max(II)I

    .line 157
    .line 158
    .line 159
    move-result v11

    .line 160
    int-to-float v11, v11

    .line 161
    mul-float/2addr v11, v9

    .line 162
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 163
    .line 164
    .line 165
    move-result v11

    .line 166
    int-to-float v11, v11

    .line 167
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 168
    .line 169
    .line 170
    move-result v12

    .line 171
    int-to-float v12, v12

    .line 172
    div-float v12, v11, v12

    .line 173
    .line 174
    int-to-float v8, v8

    .line 175
    sub-float v13, v11, v8

    .line 176
    .line 177
    neg-float v13, v13

    .line 178
    const/high16 v14, 0x40000000    # 2.0f

    .line 179
    .line 180
    div-float/2addr v13, v14

    .line 181
    int-to-float v7, v7

    .line 182
    sub-float v15, v11, v7

    .line 183
    .line 184
    neg-float v15, v15

    .line 185
    div-float/2addr v15, v14

    .line 186
    move/from16 v16, v9

    .line 187
    .line 188
    iget-object v9, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 189
    .line 190
    invoke-virtual {v9}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 191
    .line 192
    .line 193
    move-result v9

    .line 194
    const/16 v17, 0x0

    .line 195
    .line 196
    if-eqz v9, :cond_4

    .line 197
    .line 198
    iget-object v9, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 199
    .line 200
    invoke-virtual {v9}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    check-cast v9, Ljava/lang/Float;

    .line 205
    .line 206
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 207
    .line 208
    .line 209
    move-result v9

    .line 210
    :goto_1
    move/from16 v18, v14

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_4
    move/from16 v9, v17

    .line 214
    .line 215
    goto :goto_1

    .line 216
    :goto_2
    new-instance v14, Landroid/graphics/Matrix;

    .line 217
    .line 218
    invoke-direct {v14}, Landroid/graphics/Matrix;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v14, v12, v12}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 222
    .line 223
    .line 224
    div-float v11, v11, v18

    .line 225
    .line 226
    invoke-virtual {v14, v9, v11, v11}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 227
    .line 228
    .line 229
    invoke-virtual {v14, v13, v15}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 230
    .line 231
    .line 232
    new-instance v9, Landroid/graphics/ColorMatrix;

    .line 233
    .line 234
    invoke-direct {v9}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v9, v6}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 238
    .line 239
    .line 240
    new-instance v6, Landroid/graphics/ColorMatrixColorFilter;

    .line 241
    .line 242
    invoke-direct {v6, v9}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 243
    .line 244
    .line 245
    new-instance v9, Landroid/graphics/Paint;

    .line 246
    .line 247
    move-wide/from16 v19, v4

    .line 248
    .line 249
    const/4 v4, 0x7

    .line 250
    invoke-direct {v9, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v10, v2, v14, v9}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 257
    .line 258
    .line 259
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 260
    .line 261
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-eqz v4, :cond_5

    .line 266
    .line 267
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 268
    .line 269
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    check-cast v4, Ljava/lang/Float;

    .line 274
    .line 275
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    goto :goto_3

    .line 280
    :cond_5
    move/from16 v4, v17

    .line 281
    .line 282
    :goto_3
    new-instance v5, Landroid/graphics/Matrix;

    .line 283
    .line 284
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v5, v12, v12}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5, v4, v11, v11}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 291
    .line 292
    .line 293
    invoke-virtual {v5, v13, v15}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 294
    .line 295
    .line 296
    const v4, -0x408ccccd    # -0.95f

    .line 297
    .line 298
    .line 299
    mul-float/2addr v4, v8

    .line 300
    const v6, -0x40cccccd    # -0.7f

    .line 301
    .line 302
    .line 303
    mul-float/2addr v6, v7

    .line 304
    invoke-virtual {v5, v4, v6}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 305
    .line 306
    .line 307
    invoke-virtual {v10, v2, v5, v9}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 308
    .line 309
    .line 310
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 311
    .line 312
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    if-eqz v4, :cond_6

    .line 317
    .line 318
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 319
    .line 320
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    check-cast v4, Ljava/lang/Float;

    .line 325
    .line 326
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 327
    .line 328
    .line 329
    move-result v17

    .line 330
    :cond_6
    move/from16 v4, v17

    .line 331
    .line 332
    new-instance v5, Landroid/graphics/Matrix;

    .line 333
    .line 334
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v5, v12, v12}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v5, v4, v11, v11}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 341
    .line 342
    .line 343
    invoke-virtual {v5, v13, v15}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 344
    .line 345
    .line 346
    const/high16 v6, -0x41000000    # -0.5f

    .line 347
    .line 348
    mul-float/2addr v6, v8

    .line 349
    const v11, 0x3f333333    # 0.7f

    .line 350
    .line 351
    .line 352
    mul-float/2addr v11, v7

    .line 353
    invoke-virtual {v5, v6, v11}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 354
    .line 355
    .line 356
    div-float v8, v8, v18

    .line 357
    .line 358
    div-float v7, v7, v18

    .line 359
    .line 360
    invoke-virtual {v5, v4, v8, v7}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 361
    .line 362
    .line 363
    invoke-virtual {v10, v2, v5, v9}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 364
    .line 365
    .line 366
    new-instance v2, Landroid/util/Pair;

    .line 367
    .line 368
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->e:Landroid/graphics/Bitmap;

    .line 369
    .line 370
    invoke-direct {v2, v4, v10}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    iget-boolean v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->Q:Z

    .line 374
    .line 375
    const/4 v5, 0x0

    .line 376
    if-eqz v4, :cond_9

    .line 377
    .line 378
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 379
    .line 380
    move-object v7, v4

    .line 381
    check-cast v7, Landroid/graphics/Bitmap;

    .line 382
    .line 383
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 384
    .line 385
    move-object v6, v2

    .line 386
    check-cast v6, Landroid/graphics/Canvas;

    .line 387
    .line 388
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->x:[F

    .line 389
    .line 390
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 395
    .line 396
    .line 397
    move-result v8

    .line 398
    const/16 v9, 0x48

    .line 399
    .line 400
    new-array v10, v9, [F

    .line 401
    .line 402
    move v9, v5

    .line 403
    :goto_4
    const/4 v11, 0x5

    .line 404
    if-gt v9, v11, :cond_8

    .line 405
    .line 406
    move v12, v5

    .line 407
    :goto_5
    if-gt v12, v11, :cond_7

    .line 408
    .line 409
    mul-int/lit8 v13, v9, 0xc

    .line 410
    .line 411
    mul-int/lit8 v14, v12, 0x2

    .line 412
    .line 413
    add-int/2addr v14, v13

    .line 414
    add-int/lit8 v13, v14, 0x1

    .line 415
    .line 416
    aget v15, v2, v14

    .line 417
    .line 418
    int-to-float v11, v4

    .line 419
    mul-float/2addr v15, v11

    .line 420
    aput v15, v10, v14

    .line 421
    .line 422
    aget v11, v2, v13

    .line 423
    .line 424
    int-to-float v15, v8

    .line 425
    mul-float/2addr v11, v15

    .line 426
    aput v11, v10, v13

    .line 427
    .line 428
    aget v11, v2, v14

    .line 429
    .line 430
    aget v11, v10, v14

    .line 431
    .line 432
    aget v11, v2, v13

    .line 433
    .line 434
    add-int/lit8 v12, v12, 0x1

    .line 435
    .line 436
    const/4 v11, 0x5

    .line 437
    goto :goto_5

    .line 438
    :cond_7
    add-int/lit8 v9, v9, 0x1

    .line 439
    .line 440
    goto :goto_4

    .line 441
    :cond_8
    const/4 v11, 0x0

    .line 442
    const/4 v12, 0x0

    .line 443
    const/4 v8, 0x5

    .line 444
    const/4 v9, 0x5

    .line 445
    const/4 v13, 0x0

    .line 446
    const/4 v14, 0x0

    .line 447
    invoke-virtual/range {v6 .. v14}, Landroid/graphics/Canvas;->drawBitmapMesh(Landroid/graphics/Bitmap;II[FI[IILandroid/graphics/Paint;)V

    .line 448
    .line 449
    .line 450
    new-instance v2, Landroid/util/Pair;

    .line 451
    .line 452
    invoke-direct {v2, v7, v6}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    :cond_9
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 456
    .line 457
    if-eq v4, v3, :cond_a

    .line 458
    .line 459
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 460
    .line 461
    check-cast v4, Landroid/graphics/Bitmap;

    .line 462
    .line 463
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 464
    .line 465
    check-cast v2, Landroid/graphics/Canvas;

    .line 466
    .line 467
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    const v7, 0x7f060116

    .line 472
    .line 473
    .line 474
    invoke-virtual {v6, v7}, Landroid/content/Context;->getColor(I)I

    .line 475
    .line 476
    .line 477
    move-result v6

    .line 478
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 479
    .line 480
    .line 481
    move-result-object v7

    .line 482
    const v8, 0x7f060117

    .line 483
    .line 484
    .line 485
    invoke-virtual {v7, v8}, Landroid/content/Context;->getColor(I)I

    .line 486
    .line 487
    .line 488
    move-result v7

    .line 489
    filled-new-array {v6, v7}, [I

    .line 490
    .line 491
    .line 492
    move-result-object v6

    .line 493
    invoke-static {v4, v2, v6}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a(Landroid/graphics/Bitmap;Landroid/graphics/Canvas;[I)Landroid/util/Pair;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    sget-object v4, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 498
    .line 499
    iget-object v2, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 500
    .line 501
    check-cast v2, Landroid/graphics/Bitmap;

    .line 502
    .line 503
    const-string v6, "inputBitmap"

    .line 504
    .line 505
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    const/16 v6, 0x19

    .line 509
    .line 510
    invoke-static {v4, v2, v6}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    goto :goto_6

    .line 515
    :cond_a
    iget-object v2, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 516
    .line 517
    check-cast v2, Landroid/graphics/Bitmap;

    .line 518
    .line 519
    :goto_6
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 520
    .line 521
    .line 522
    move-result v4

    .line 523
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 524
    .line 525
    .line 526
    move-result v6

    .line 527
    int-to-float v4, v4

    .line 528
    div-float v7, v4, v16

    .line 529
    .line 530
    sub-float/2addr v4, v7

    .line 531
    neg-float v4, v4

    .line 532
    div-float v4, v4, v18

    .line 533
    .line 534
    int-to-float v6, v6

    .line 535
    div-float v7, v6, v16

    .line 536
    .line 537
    sub-float/2addr v6, v7

    .line 538
    neg-float v6, v6

    .line 539
    div-float v6, v6, v18

    .line 540
    .line 541
    new-instance v7, Landroid/graphics/Matrix;

    .line 542
    .line 543
    iget-object v8, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->k:Landroid/graphics/Matrix;

    .line 544
    .line 545
    invoke-direct {v7, v8}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v7, v4, v6}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 549
    .line 550
    .line 551
    new-instance v4, Landroid/graphics/BitmapShader;

    .line 552
    .line 553
    sget-object v6, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 554
    .line 555
    invoke-direct {v4, v2, v6, v6}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v4, v7}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 559
    .line 560
    .line 561
    iput-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->f:Landroid/graphics/BitmapShader;

    .line 562
    .line 563
    iget-boolean v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->Q:Z

    .line 564
    .line 565
    if-nez v2, :cond_c

    .line 566
    .line 567
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 568
    .line 569
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 570
    .line 571
    .line 572
    move-result v2

    .line 573
    if-eqz v2, :cond_c

    .line 574
    .line 575
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 576
    .line 577
    invoke-virtual {v2}, Landroid/animation/Animator;->isPaused()Z

    .line 578
    .line 579
    .line 580
    move-result v2

    .line 581
    if-nez v2, :cond_c

    .line 582
    .line 583
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 584
    .line 585
    .line 586
    move-result-wide v6

    .line 587
    sub-long v6, v6, v19

    .line 588
    .line 589
    const-wide/16 v8, 0xf

    .line 590
    .line 591
    cmp-long v2, v6, v8

    .line 592
    .line 593
    if-lez v2, :cond_b

    .line 594
    .line 595
    iget v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->T:I

    .line 596
    .line 597
    add-int/lit8 v2, v2, 0x1

    .line 598
    .line 599
    iput v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->T:I

    .line 600
    .line 601
    goto :goto_7

    .line 602
    :cond_b
    iput v5, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->T:I

    .line 603
    .line 604
    :goto_7
    iget v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->T:I

    .line 605
    .line 606
    const/4 v4, 0x3

    .line 607
    if-le v2, v4, :cond_c

    .line 608
    .line 609
    new-instance v2, Lcom/apple/android/music/player/N;

    .line 610
    .line 611
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/N;-><init>(Lcom/apple/android/music/player/LyricsBackgroundLayerView;)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 615
    .line 616
    .line 617
    :cond_c
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->g:Landroid/graphics/Paint;

    .line 618
    .line 619
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->f:Landroid/graphics/BitmapShader;

    .line 620
    .line 621
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 622
    .line 623
    .line 624
    :cond_d
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->h:Landroid/graphics/BitmapShader;

    .line 625
    .line 626
    if-eqz v2, :cond_e

    .line 627
    .line 628
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->l:Landroid/graphics/Path;

    .line 629
    .line 630
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->j:Landroid/graphics/Paint;

    .line 631
    .line 632
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 633
    .line 634
    .line 635
    :cond_e
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->l:Landroid/graphics/Path;

    .line 636
    .line 637
    iget-object v4, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->g:Landroid/graphics/Paint;

    .line 638
    .line 639
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 640
    .line 641
    .line 642
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    .line 643
    .line 644
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 645
    .line 646
    .line 647
    move-result v1

    .line 648
    const-wide/16 v4, 0x2a

    .line 649
    .line 650
    if-eqz v1, :cond_f

    .line 651
    .line 652
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->g:Landroid/graphics/Paint;

    .line 653
    .line 654
    iget-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    .line 655
    .line 656
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v2

    .line 660
    check-cast v2, Ljava/lang/Float;

    .line 661
    .line 662
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 663
    .line 664
    .line 665
    move-result v2

    .line 666
    const/high16 v3, 0x3f800000    # 1.0f

    .line 667
    .line 668
    sub-float/2addr v3, v2

    .line 669
    const/high16 v2, 0x437f0000    # 255.0f

    .line 670
    .line 671
    mul-float/2addr v3, v2

    .line 672
    float-to-int v2, v3

    .line 673
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 674
    .line 675
    .line 676
    invoke-virtual {v0, v4, v5}, Landroid/view/View;->postInvalidateDelayed(J)V

    .line 677
    .line 678
    .line 679
    return-void

    .line 680
    :cond_f
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 681
    .line 682
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 683
    .line 684
    .line 685
    move-result v1

    .line 686
    if-eqz v1, :cond_10

    .line 687
    .line 688
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 689
    .line 690
    invoke-virtual {v1}, Landroid/animation/Animator;->isPaused()Z

    .line 691
    .line 692
    .line 693
    move-result v1

    .line 694
    if-nez v1, :cond_12

    .line 695
    .line 696
    invoke-virtual {v0, v4, v5}, Landroid/view/View;->postInvalidateDelayed(J)V

    .line 697
    .line 698
    .line 699
    return-void

    .line 700
    :cond_10
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->j:Landroid/graphics/Paint;

    .line 701
    .line 702
    const/16 v2, 0xff

    .line 703
    .line 704
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 705
    .line 706
    .line 707
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->g:Landroid/graphics/Paint;

    .line 708
    .line 709
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 710
    .line 711
    .line 712
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 713
    .line 714
    if-eqz v1, :cond_11

    .line 715
    .line 716
    const/4 v2, 0x0

    .line 717
    iput-object v2, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 718
    .line 719
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 720
    .line 721
    .line 722
    return-void

    .line 723
    :cond_11
    iget-boolean v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->Q:Z

    .line 724
    .line 725
    if-nez v1, :cond_12

    .line 726
    .line 727
    iget-boolean v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->U:Z

    .line 728
    .line 729
    if-nez v1, :cond_12

    .line 730
    .line 731
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 732
    .line 733
    if-eq v1, v3, :cond_12

    .line 734
    .line 735
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 736
    .line 737
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    .line 738
    .line 739
    .line 740
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 741
    .line 742
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    .line 743
    .line 744
    .line 745
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 746
    .line 747
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    .line 748
    .line 749
    .line 750
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 751
    .line 752
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 753
    .line 754
    .line 755
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 756
    .line 757
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 758
    .line 759
    .line 760
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 761
    .line 762
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 763
    .line 764
    .line 765
    invoke-virtual {v0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->invalidate()V

    .line 766
    .line 767
    .line 768
    :cond_12
    return-void

    .line 769
    :cond_13
    :goto_8
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    .line 770
    .line 771
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 772
    .line 773
    .line 774
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 775
    .line 776
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 777
    .line 778
    .line 779
    iget-object v1, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 780
    .line 781
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 782
    .line 783
    .line 784
    iget-object v0, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 785
    .line 786
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 787
    .line 788
    .line 789
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    new-instance p3, Landroid/graphics/Path;

    .line 5
    .line 6
    invoke-direct {p3}, Landroid/graphics/Path;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->l:Landroid/graphics/Path;

    .line 10
    .line 11
    iget p4, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a:F

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    new-array v0, v0, [F

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    aput p4, v0, v1

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    aput p4, v0, v1

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    aput p4, v0, v1

    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    aput p4, v0, v1

    .line 28
    .line 29
    const/4 p4, 0x0

    .line 30
    const/4 v1, 0x4

    .line 31
    aput p4, v0, v1

    .line 32
    .line 33
    const/4 v1, 0x5

    .line 34
    aput p4, v0, v1

    .line 35
    .line 36
    const/4 v1, 0x6

    .line 37
    aput p4, v0, v1

    .line 38
    .line 39
    const/4 v1, 0x7

    .line 40
    aput p4, v0, v1

    .line 41
    .line 42
    new-instance v1, Landroid/graphics/RectF;

    .line 43
    .line 44
    int-to-float p1, p1

    .line 45
    int-to-float p2, p2

    .line 46
    invoke-direct {v1, p4, p4, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 47
    .line 48
    .line 49
    sget-object p1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 50
    .line 51
    invoke-virtual {p3, v1, v0, p1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    const/4 p2, 0x0

    .line 59
    iput-object p2, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 66
    .line 67
    if-eqz p1, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->e()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->invalidate()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setArtwork(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/graphics/Bitmap;->sameAs(Landroid/graphics/Bitmap;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 26
    .line 27
    if-eq p1, v0, :cond_3

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/graphics/Bitmap;->sameAs(Landroid/graphics/Bitmap;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->isStarted()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->invalidate()V

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    return-void

    .line 49
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->f:Landroid/graphics/BitmapShader;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->h:Landroid/graphics/BitmapShader;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->j:Landroid/graphics/Paint;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 81
    .line 82
    .line 83
    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->f:Landroid/graphics/BitmapShader;

    .line 84
    .line 85
    invoke-static {}, Lcom/apple/android/music/player/v0;->a()[F

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->x:[F

    .line 90
    .line 91
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->y:Landroid/animation/ValueAnimator;

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->g:Landroid/graphics/Paint;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 100
    .line 101
    .line 102
    iput v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->T:I

    .line 103
    .line 104
    iput-boolean v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->Q:Z

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->invalidate()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public setReducedEffects(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget p1, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c0:F

    .line 4
    .line 5
    const/high16 v0, 0x40600000    # 3.5f

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget p1, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b0:F

    .line 9
    .line 10
    const/high16 v0, 0x40200000    # 2.5f

    .line 11
    .line 12
    :goto_0
    iget v1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->W:F

    .line 13
    .line 14
    cmpl-float v1, p1, v1

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    iget v1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a0:F

    .line 19
    .line 20
    cmpl-float v1, v0, v1

    .line 21
    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d()V

    .line 25
    .line 26
    .line 27
    iput p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->W:F

    .line 28
    .line 29
    iput v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a0:F

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->k:Landroid/graphics/Matrix;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->k:Landroid/graphics/Matrix;

    .line 37
    .line 38
    iget v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->W:F

    .line 39
    .line 40
    invoke-virtual {p1, v0, v0}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    return-void
.end method

.method public setSkipInvalidate(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->V:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->invalidate()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setViewLifecycleOwner(Landroidx/lifecycle/C;)V
    .locals 3

    .line 1
    invoke-static {}, Lja/u0;->k()LQj/b0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v2, v1}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;-><init>(Lcom/apple/android/music/player/LyricsBackgroundLayerView;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
