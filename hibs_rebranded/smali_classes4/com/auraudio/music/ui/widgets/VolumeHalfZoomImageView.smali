.class public Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;,
        Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;,
        Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;
    }
.end annotation


# static fields
.field public static final C1:F = 0.0f

.field public static final I1:F = 180.0f

.field public static final T1:I = 0x22a

.field public static final y1:Lorg/apache/log4j/Logger;


# instance fields
.field public C:D

.field public D:D

.field public E:I

.field public H:I

.field public I:Landroid/graphics/Rect;

.field public K:Landroid/graphics/Rect;

.field public L:Landroid/graphics/Paint;

.field public M:I

.field public final O:I

.field public final Q:I

.field public T:I

.field public a:Landroid/content/Context;

.field public b:Landroid/graphics/Bitmap;

.field public b1:Ljava/lang/String;

.field public c:Landroid/graphics/RectF;

.field public d:Landroid/graphics/Paint;

.field public e:Landroid/graphics/Paint;

.field public f:Landroid/graphics/Path;

.field public g:Landroid/graphics/RectF;

.field public g1:Ljava/lang/String;

.field public h:Landroid/graphics/Bitmap;

.field public h1:Ljava/lang/String;

.field public i:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;

.field public j:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;

.field public k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;

.field public k0:Landroid/view/View$OnClickListener;

.field public k1:Ljava/lang/String;

.field public l:I

.field public m:Landroid/graphics/Matrix;

.field public n:F

.field public o:F

.field public p:I

.field public p1:Ljava/lang/String;

.field public q:F

.field public q1:I

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:F

.field public w:I

.field public x:I

.field public x1:F

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y1:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p3, -0x38fbb70c

    .line 4
    iput p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->l:I

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->C:D

    const/16 p3, 0x64

    .line 6
    iput p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    const/4 v0, 0x3

    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->H:I

    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->O:I

    const/16 p3, 0x32

    .line 9
    iput p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->Q:I

    .line 10
    const-string p3, "#C700b6cb"

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->b1:Ljava/lang/String;

    .line 11
    const-string p3, "#C7b3f404"

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g1:Ljava/lang/String;

    .line 12
    const-string p3, "#C7f4c404"

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->h1:Ljava/lang/String;

    .line 13
    const-string p3, "#C7f45904"

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k1:Ljava/lang/String;

    .line 14
    const-string p3, "#C7f40404"

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->p1:Ljava/lang/String;

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->a:Landroid/content/Context;

    .line 16
    new-instance p3, Landroid/graphics/Matrix;

    invoke-direct {p3}, Landroid/graphics/Matrix;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->m:Landroid/graphics/Matrix;

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->p()V

    .line 18
    sget-object p3, Lcom/auraudio/music/R$styleable;->HalfRotateImageView:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x1

    const/4 p3, 0x0

    .line 19
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    const p2, 0x440a8000    # 554.0f

    .line 20
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p1

    float-to-int p1, p1

    iput p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 21
    new-instance p1, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {p1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 22
    sget-object p2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object p2, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    return-void
.end method

.method private getCurrentCircleWidth()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->z:I

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 6
    .line 7
    mul-int v1, v1, v2

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method private getLineColor()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->b1:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private getLineColor2()I
    .locals 6

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 2
    .line 3
    int-to-float v1, v0

    .line 4
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    .line 5
    .line 6
    div-int/lit8 v3, v2, 0x4

    .line 7
    .line 8
    const/high16 v4, 0x42c80000    # 100.0f

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    if-gt v0, v3, :cond_0

    .line 12
    .line 13
    div-float/2addr v1, v4

    .line 14
    int-to-float v0, v5

    .line 15
    mul-float v1, v1, v0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->b1:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g1:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, v2, v1}, Lcom/auraudio/music/tools/ColorTool;->caculateColor(Ljava/lang/String;Ljava/lang/String;F)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    div-int/lit8 v3, v2, 0x4

    .line 31
    .line 32
    mul-int/lit8 v3, v3, 0x2

    .line 33
    .line 34
    if-gt v0, v3, :cond_1

    .line 35
    .line 36
    div-int/2addr v2, v5

    .line 37
    int-to-float v0, v2

    .line 38
    sub-float/2addr v1, v0

    .line 39
    div-float/2addr v1, v4

    .line 40
    int-to-float v0, v5

    .line 41
    mul-float v1, v1, v0

    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g1:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->h1:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v0, v2, v1}, Lcom/auraudio/music/tools/ColorTool;->caculateColor(Ljava/lang/String;Ljava/lang/String;F)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    div-int/lit8 v3, v2, 0x4

    .line 57
    .line 58
    mul-int/lit8 v3, v3, 0x3

    .line 59
    .line 60
    if-gt v0, v3, :cond_2

    .line 61
    .line 62
    div-int/2addr v2, v5

    .line 63
    mul-int/lit8 v2, v2, 0x2

    .line 64
    .line 65
    int-to-float v0, v2

    .line 66
    sub-float/2addr v1, v0

    .line 67
    div-float/2addr v1, v4

    .line 68
    int-to-float v0, v5

    .line 69
    mul-float v1, v1, v0

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->h1:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k1:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v0, v2, v1}, Lcom/auraudio/music/tools/ColorTool;->caculateColor(Ljava/lang/String;Ljava/lang/String;F)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    div-int/2addr v2, v5

    .line 85
    mul-int/lit8 v2, v2, 0x3

    .line 86
    .line 87
    int-to-float v0, v2

    .line 88
    sub-float/2addr v1, v0

    .line 89
    div-float/2addr v1, v4

    .line 90
    int-to-float v0, v5

    .line 91
    mul-float v1, v1, v0

    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k1:Ljava/lang/String;

    .line 94
    .line 95
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->p1:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v0, v2, v1}, Lcom/auraudio/music/tools/ColorTool;->caculateColor(Ljava/lang/String;Ljava/lang/String;F)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    :goto_0
    return v0
.end method

.method private getLoopWidthPadding()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    div-int/lit8 v0, v0, 0xa

    .line 7
    .line 8
    return v0
.end method

.method private getOptimizeDegree()F
    .locals 6

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->D:D

    .line 5
    .line 6
    mul-double v0, v0, v2

    .line 7
    .line 8
    double-to-float v0, v0

    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 10
    .line 11
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->C:D

    .line 16
    .line 17
    double-to-float v0, v0

    .line 18
    return v0

    .line 19
    :cond_0
    float-to-double v1, v0

    .line 20
    iget-wide v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->C:D

    .line 21
    .line 22
    cmpl-double v5, v1, v3

    .line 23
    .line 24
    if-lez v5, :cond_1

    .line 25
    .line 26
    double-to-float v0, v3

    .line 27
    :cond_1
    return v0
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getCurrentCircleWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    div-int/lit8 v0, v0, 0x2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    add-int/lit8 v1, v0, 0x64

    .line 14
    .line 15
    invoke-virtual {p0, v1, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->b(ILandroid/view/MotionEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    add-int/lit8 v0, v0, -0x64

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->b(ILandroid/view/MotionEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    xor-int/lit8 p1, p1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    return p1
.end method

.method public final b(ILandroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/graphics/Region;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Landroid/graphics/Path;

    .line 12
    .line 13
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    div-int/lit8 v3, v3, 0x2

    .line 23
    .line 24
    int-to-float v3, v3

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    int-to-float v4, v4

    .line 30
    int-to-float p1, p1

    .line 31
    sget-object v5, Landroid/graphics/Path$Direction;->CCW:Landroid/graphics/Path$Direction;

    .line 32
    .line 33
    invoke-virtual {v2, v3, v4, p1, v5}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-virtual {p1, v0, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 43
    .line 44
    new-instance v2, Landroid/graphics/Region;

    .line 45
    .line 46
    iget v3, v0, Landroid/graphics/RectF;->left:F

    .line 47
    .line 48
    float-to-int v3, v3

    .line 49
    iget v4, v0, Landroid/graphics/RectF;->top:F

    .line 50
    .line 51
    float-to-int v4, v4

    .line 52
    iget v5, v0, Landroid/graphics/RectF;->right:F

    .line 53
    .line 54
    float-to-int v5, v5

    .line 55
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 56
    .line 57
    float-to-int v0, v0

    .line 58
    invoke-direct {v2, v3, v4, v5, v0}, Landroid/graphics/Region;-><init>(IIII)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, p1, v2}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    float-to-int p1, p1

    .line 69
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    float-to-int p2, p2

    .line 74
    invoke-virtual {v1, p1, p2}, Landroid/graphics/Region;->contains(II)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    return p1
.end method

.method public final c(F)Z
    .locals 2

    .line 1
    const/high16 v0, 0x43330000    # 179.0f

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/high16 p1, 0x43340000    # 180.0f

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 11
    .line 12
    cmpg-float v0, p1, v0

    .line 13
    .line 14
    if-gez v0, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    :cond_1
    :goto_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->H:I

    .line 18
    .line 19
    int-to-float v0, v0

    .line 20
    mul-float p1, p1, v0

    .line 21
    .line 22
    float-to-int p1, p1

    .line 23
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 24
    .line 25
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    .line 26
    .line 27
    if-lt v0, v1, :cond_2

    .line 28
    .line 29
    if-lt p1, v1, :cond_2

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_2
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public final d(Landroid/graphics/Canvas;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-float v2, p2

    .line 5
    invoke-virtual {v0, v1, v1, v2, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 9
    .line 10
    const/16 v1, 0xff

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 16
    .line 17
    const/high16 v1, 0x40400000    # 3.0f

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 20
    .line 21
    .line 22
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 26
    .line 27
    const/high16 v4, -0x3ccc0000    # -180.0f

    .line 28
    .line 29
    const/high16 v5, 0x43340000    # 180.0f

    .line 30
    .line 31
    move-object v2, p1

    .line 32
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e(Landroid/graphics/Canvas;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g(Landroid/graphics/Canvas;I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final e(Landroid/graphics/Canvas;I)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-float v2, p2

    .line 5
    invoke-virtual {v0, v1, v1, v2, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    int-to-float v2, v1

    .line 12
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    const/16 v3, 0xa

    .line 18
    .line 19
    if-gt v0, v3, :cond_0

    .line 20
    .line 21
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 22
    .line 23
    const/16 v4, 0x19

    .line 24
    .line 25
    mul-int v4, v4, v0

    .line 26
    .line 27
    rsub-int v4, v4, 0xff

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 30
    .line 31
    .line 32
    add-int/2addr v2, v1

    .line 33
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 34
    .line 35
    neg-int v4, v2

    .line 36
    int-to-float v4, v4

    .line 37
    add-int v5, p2, v2

    .line 38
    .line 39
    int-to-float v5, v5

    .line 40
    invoke-virtual {v3, v4, v4, v5, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 41
    .line 42
    .line 43
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 44
    .line 45
    const/4 v10, 0x0

    .line 46
    iget-object v11, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 47
    .line 48
    const/high16 v8, -0x3ccc0000    # -180.0f

    .line 49
    .line 50
    const/high16 v9, 0x43340000    # 180.0f

    .line 51
    .line 52
    move-object v6, p1

    .line 53
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-void
.end method

.method public final f(Landroid/graphics/Canvas;III)V
    .locals 6

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 7
    .line 8
    int-to-float p2, p2

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2, v2, p2, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 14
    .line 15
    const/high16 v1, -0x3ccc0000    # -180.0f

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getOptimizeDegree()F

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v0, p2, v1, v3}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    .line 22
    .line 23
    .line 24
    new-instance p2, Landroid/graphics/PathMeasure;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {p2, v0, v1}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    new-array v3, v0, [F

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/graphics/PathMeasure;->getLength()F

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-virtual {p2, v4, v3, v5}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 39
    .line 40
    .line 41
    new-instance p2, Landroid/graphics/Path;

    .line 42
    .line 43
    invoke-direct {p2}, Landroid/graphics/Path;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 47
    .line 48
    neg-int p3, p3

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    div-int/2addr v4, v0

    .line 54
    add-int/2addr p3, v4

    .line 55
    int-to-float p3, p3

    .line 56
    neg-int v0, p4

    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    add-int/2addr v0, v4

    .line 62
    int-to-float v0, v0

    .line 63
    invoke-virtual {p2, p3, v0}, Landroid/graphics/Path;->moveTo(FF)V

    .line 64
    .line 65
    .line 66
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 67
    .line 68
    invoke-virtual {p2}, Landroid/graphics/Path;->close()V

    .line 69
    .line 70
    .line 71
    iget p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 72
    .line 73
    if-nez p2, :cond_0

    .line 74
    .line 75
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    sub-int/2addr p3, p4

    .line 82
    int-to-float p3, p3

    .line 83
    invoke-virtual {p2, v2, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 88
    .line 89
    aget p3, v3, v1

    .line 90
    .line 91
    const/4 p4, 0x1

    .line 92
    aget p4, v3, p4

    .line 93
    .line 94
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 95
    .line 96
    .line 97
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 98
    .line 99
    iget-object p3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->d:Landroid/graphics/Paint;

    .line 100
    .line 101
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final g(Landroid/graphics/Canvas;I)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->M:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 7
    .line 8
    const/high16 v2, 0x40000000    # 2.0f

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x64

    .line 14
    .line 15
    :goto_0
    if-ge v0, p2, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 18
    .line 19
    sub-int v3, p2, v0

    .line 20
    .line 21
    div-int/lit8 v3, v3, 0x2

    .line 22
    .line 23
    int-to-float v4, v3

    .line 24
    add-int/2addr v3, v0

    .line 25
    int-to-float v3, v3

    .line 26
    invoke-virtual {v2, v4, v4, v3, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 27
    .line 28
    .line 29
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->T:I

    .line 30
    .line 31
    sub-int/2addr v1, v2

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 35
    .line 36
    .line 37
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    iget-object v8, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 41
    .line 42
    const/high16 v5, -0x3ccc0000    # -180.0f

    .line 43
    .line 44
    const/high16 v6, 0x43340000    # 180.0f

    .line 45
    .line 46
    move-object v3, p1

    .line 47
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 48
    .line 49
    .line 50
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->M:I

    .line 51
    .line 52
    add-int/2addr v0, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    return-void
.end method

.method public getCurDegree()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 2
    .line 3
    return v0
.end method

.method public final h(FFFFFF)D
    .locals 13

    .line 1
    sub-float v0, p3, p5

    .line 2
    .line 3
    mul-float v0, v0, v0

    .line 4
    .line 5
    sub-float v1, p4, p6

    .line 6
    .line 7
    mul-float v1, v1, v1

    .line 8
    .line 9
    add-float/2addr v0, v1

    .line 10
    float-to-double v0, v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    sub-float v2, p1, p5

    .line 16
    .line 17
    mul-float v2, v2, v2

    .line 18
    .line 19
    sub-float v3, p2, p6

    .line 20
    .line 21
    mul-float v3, v3, v3

    .line 22
    .line 23
    add-float/2addr v2, v3

    .line 24
    float-to-double v2, v2

    .line 25
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    sub-float v4, p3, p1

    .line 30
    .line 31
    mul-float v5, v4, v4

    .line 32
    .line 33
    sub-float v6, p4, p2

    .line 34
    .line 35
    mul-float v7, v6, v6

    .line 36
    .line 37
    add-float/2addr v5, v7

    .line 38
    float-to-double v7, v5

    .line 39
    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v7

    .line 43
    mul-double v9, v2, v2

    .line 44
    .line 45
    mul-double v11, v7, v7

    .line 46
    .line 47
    add-double/2addr v9, v11

    .line 48
    mul-double v0, v0, v0

    .line 49
    .line 50
    sub-double/2addr v9, v0

    .line 51
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 52
    .line 53
    mul-double v2, v2, v0

    .line 54
    .line 55
    mul-double v2, v2, v7

    .line 56
    .line 57
    div-double/2addr v9, v2

    .line 58
    invoke-static {v9, v10}, Ljava/lang/Math;->acos(D)D

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    const-wide v2, 0x4066800000000000L    # 180.0

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    mul-double v0, v0, v2

    .line 68
    .line 69
    const-wide v2, 0x400921fb54442d18L    # Math.PI

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    div-double/2addr v0, v2

    .line 75
    cmpg-float v2, p4, p2

    .line 76
    .line 77
    if-gez v2, :cond_1

    .line 78
    .line 79
    cmpg-float v3, p6, p2

    .line 80
    .line 81
    if-gez v3, :cond_1

    .line 82
    .line 83
    cmpg-float v3, p3, p1

    .line 84
    .line 85
    if-gez v3, :cond_0

    .line 86
    .line 87
    cmpl-float v3, p5, p1

    .line 88
    .line 89
    if-lez v3, :cond_0

    .line 90
    .line 91
    return-wide v0

    .line 92
    :cond_0
    cmpl-float v3, p3, p1

    .line 93
    .line 94
    if-ltz v3, :cond_1

    .line 95
    .line 96
    cmpg-float v3, p5, p1

    .line 97
    .line 98
    if-gtz v3, :cond_1

    .line 99
    .line 100
    neg-double v0, v0

    .line 101
    return-wide v0

    .line 102
    :cond_1
    cmpl-float v3, p4, p2

    .line 103
    .line 104
    if-lez v3, :cond_3

    .line 105
    .line 106
    cmpl-float v5, p6, p2

    .line 107
    .line 108
    if-lez v5, :cond_3

    .line 109
    .line 110
    cmpg-float v5, p3, p1

    .line 111
    .line 112
    if-gez v5, :cond_2

    .line 113
    .line 114
    cmpl-float v5, p5, p1

    .line 115
    .line 116
    if-lez v5, :cond_2

    .line 117
    .line 118
    neg-double v0, v0

    .line 119
    return-wide v0

    .line 120
    :cond_2
    cmpl-float v5, p3, p1

    .line 121
    .line 122
    if-lez v5, :cond_3

    .line 123
    .line 124
    cmpg-float v5, p5, p1

    .line 125
    .line 126
    if-gez v5, :cond_3

    .line 127
    .line 128
    return-wide v0

    .line 129
    :cond_3
    cmpg-float v5, p3, p1

    .line 130
    .line 131
    if-gez v5, :cond_5

    .line 132
    .line 133
    cmpg-float v7, p5, p1

    .line 134
    .line 135
    if-gez v7, :cond_5

    .line 136
    .line 137
    if-gez v2, :cond_4

    .line 138
    .line 139
    cmpl-float v7, p6, p2

    .line 140
    .line 141
    if-lez v7, :cond_4

    .line 142
    .line 143
    neg-double v0, v0

    .line 144
    return-wide v0

    .line 145
    :cond_4
    if-lez v3, :cond_5

    .line 146
    .line 147
    cmpg-float v7, p6, p2

    .line 148
    .line 149
    if-gez v7, :cond_5

    .line 150
    .line 151
    return-wide v0

    .line 152
    :cond_5
    cmpl-float v7, p3, p1

    .line 153
    .line 154
    if-lez v7, :cond_7

    .line 155
    .line 156
    cmpl-float v8, p5, p1

    .line 157
    .line 158
    if-lez v8, :cond_7

    .line 159
    .line 160
    if-lez v3, :cond_6

    .line 161
    .line 162
    cmpg-float v8, p6, p2

    .line 163
    .line 164
    if-gez v8, :cond_6

    .line 165
    .line 166
    neg-double v0, v0

    .line 167
    return-wide v0

    .line 168
    :cond_6
    if-gez v2, :cond_7

    .line 169
    .line 170
    cmpl-float v8, p6, p2

    .line 171
    .line 172
    if-lez v8, :cond_7

    .line 173
    .line 174
    return-wide v0

    .line 175
    :cond_7
    div-float/2addr v6, v4

    .line 176
    sub-float v4, p6, p2

    .line 177
    .line 178
    sub-float v8, p5, p1

    .line 179
    .line 180
    div-float/2addr v4, v8

    .line 181
    if-lez v7, :cond_8

    .line 182
    .line 183
    if-lez v3, :cond_8

    .line 184
    .line 185
    cmpl-float v8, p5, p1

    .line 186
    .line 187
    if-lez v8, :cond_8

    .line 188
    .line 189
    cmpl-float v8, p6, p2

    .line 190
    .line 191
    if-lez v8, :cond_8

    .line 192
    .line 193
    cmpl-float v8, v6, v4

    .line 194
    .line 195
    if-gtz v8, :cond_b

    .line 196
    .line 197
    :cond_8
    if-lez v7, :cond_9

    .line 198
    .line 199
    if-gez v2, :cond_9

    .line 200
    .line 201
    cmpl-float v7, p5, p1

    .line 202
    .line 203
    if-lez v7, :cond_9

    .line 204
    .line 205
    cmpg-float v7, p6, p2

    .line 206
    .line 207
    if-gez v7, :cond_9

    .line 208
    .line 209
    cmpl-float v7, v6, v4

    .line 210
    .line 211
    if-gtz v7, :cond_b

    .line 212
    .line 213
    :cond_9
    if-gez v5, :cond_a

    .line 214
    .line 215
    if-gez v2, :cond_a

    .line 216
    .line 217
    cmpg-float v2, p5, p1

    .line 218
    .line 219
    if-gez v2, :cond_a

    .line 220
    .line 221
    cmpg-float v2, p6, p2

    .line 222
    .line 223
    if-gez v2, :cond_a

    .line 224
    .line 225
    cmpl-float v2, v6, v4

    .line 226
    .line 227
    if-gtz v2, :cond_b

    .line 228
    .line 229
    :cond_a
    if-gez v5, :cond_c

    .line 230
    .line 231
    if-lez v3, :cond_c

    .line 232
    .line 233
    cmpg-float v2, p5, p1

    .line 234
    .line 235
    if-gez v2, :cond_c

    .line 236
    .line 237
    cmpl-float v2, p6, p2

    .line 238
    .line 239
    if-lez v2, :cond_c

    .line 240
    .line 241
    cmpl-float v2, v6, v4

    .line 242
    .line 243
    if-lez v2, :cond_c

    .line 244
    .line 245
    :cond_b
    neg-double v0, v0

    .line 246
    :cond_c
    return-wide v0
.end method

.method public final i(II)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->M:I

    .line 7
    .line 8
    div-int/2addr v0, v1

    .line 9
    sub-int/2addr p1, p2

    .line 10
    div-int/2addr p1, v0

    .line 11
    return p1
.end method

.method public final j(Landroid/graphics/Canvas;)D
    .locals 12

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x2

    .line 9
    div-int/2addr v0, v1

    .line 10
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 11
    .line 12
    div-int/2addr v2, v1

    .line 13
    sub-int/2addr v0, v2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 19
    .line 20
    div-int/2addr v3, v1

    .line 21
    sub-int/2addr v2, v3

    .line 22
    int-to-float v3, v0

    .line 23
    int-to-float v4, v2

    .line 24
    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 28
    .line 29
    iget v4, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 30
    .line 31
    int-to-float v5, v4

    .line 32
    int-to-float v4, v4

    .line 33
    const/4 v6, 0x0

    .line 34
    invoke-virtual {v3, v6, v6, v5, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 35
    .line 36
    .line 37
    new-instance v3, Landroid/graphics/Path;

    .line 38
    .line 39
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 45
    .line 46
    const/high16 v5, -0x3ccc0000    # -180.0f

    .line 47
    .line 48
    const/high16 v7, 0x43340000    # 180.0f

    .line 49
    .line 50
    invoke-virtual {v3, v4, v5, v7}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    .line 51
    .line 52
    .line 53
    new-array v3, v1, [F

    .line 54
    .line 55
    new-array v4, v1, [F

    .line 56
    .line 57
    new-instance v5, Landroid/graphics/PathMeasure;

    .line 58
    .line 59
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->f:Landroid/graphics/Path;

    .line 60
    .line 61
    const/4 v8, 0x0

    .line 62
    invoke-direct {v5, v7, v8}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 63
    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    invoke-virtual {v5, v6, v3, v7}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5}, Landroid/graphics/PathMeasure;->getLength()F

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    const/high16 v9, 0x40000000    # 2.0f

    .line 74
    .line 75
    div-float/2addr v6, v9

    .line 76
    float-to-int v6, v6

    .line 77
    :goto_0
    int-to-float v9, v6

    .line 78
    invoke-virtual {v5}, Landroid/graphics/PathMeasure;->getLength()F

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    cmpg-float v10, v9, v10

    .line 83
    .line 84
    if-gtz v10, :cond_1

    .line 85
    .line 86
    invoke-virtual {v5, v9, v4, v7}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 87
    .line 88
    .line 89
    aget v9, v4, v8

    .line 90
    .line 91
    iget v10, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    sub-int/2addr v10, v11

    .line 98
    div-int/2addr v10, v1

    .line 99
    int-to-float v10, v10

    .line 100
    sub-float/2addr v9, v10

    .line 101
    float-to-int v9, v9

    .line 102
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    if-ne v9, v10, :cond_0

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    :goto_1
    new-instance v5, Landroid/graphics/Path;

    .line 113
    .line 114
    invoke-direct {v5}, Landroid/graphics/Path;-><init>()V

    .line 115
    .line 116
    .line 117
    neg-int v0, v0

    .line 118
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    div-int/2addr v6, v1

    .line 123
    add-int/2addr v6, v0

    .line 124
    int-to-float v6, v6

    .line 125
    neg-int v2, v2

    .line 126
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    add-int/2addr v7, v2

    .line 131
    int-to-float v7, v7

    .line 132
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 133
    .line 134
    .line 135
    aget v6, v4, v8

    .line 136
    .line 137
    const/4 v7, 0x1

    .line 138
    aget v9, v4, v7

    .line 139
    .line 140
    invoke-virtual {v5, v6, v9}, Landroid/graphics/Path;->lineTo(FF)V

    .line 141
    .line 142
    .line 143
    new-instance v6, Landroid/graphics/Path;

    .line 144
    .line 145
    invoke-direct {v6}, Landroid/graphics/Path;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    div-int/2addr v9, v1

    .line 153
    add-int/2addr v0, v9

    .line 154
    int-to-float v0, v0

    .line 155
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    add-int/2addr v2, v1

    .line 160
    int-to-float v1, v2

    .line 161
    invoke-virtual {v6, v0, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 162
    .line 163
    .line 164
    aget v0, v3, v8

    .line 165
    .line 166
    aget v1, v3, v7

    .line 167
    .line 168
    invoke-virtual {v6, v0, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 169
    .line 170
    .line 171
    new-instance v0, Landroid/graphics/Path;

    .line 172
    .line 173
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 174
    .line 175
    .line 176
    aget v1, v3, v8

    .line 177
    .line 178
    aget v2, v3, v7

    .line 179
    .line 180
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 181
    .line 182
    .line 183
    aget v1, v4, v8

    .line 184
    .line 185
    aget v2, v4, v7

    .line 186
    .line 187
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 188
    .line 189
    .line 190
    new-instance v1, Landroid/graphics/PathMeasure;

    .line 191
    .line 192
    invoke-direct {v1, v5, v8}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Landroid/graphics/PathMeasure;->getLength()F

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    new-instance v2, Landroid/graphics/PathMeasure;

    .line 200
    .line 201
    invoke-direct {v2, v6, v8}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Landroid/graphics/PathMeasure;->getLength()F

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    new-instance v3, Landroid/graphics/PathMeasure;

    .line 209
    .line 210
    invoke-direct {v3, v0, v8}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v3}, Landroid/graphics/PathMeasure;->getLength()F

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    mul-float v3, v1, v1

    .line 218
    .line 219
    mul-float v4, v2, v2

    .line 220
    .line 221
    add-float/2addr v3, v4

    .line 222
    mul-float v0, v0, v0

    .line 223
    .line 224
    sub-float/2addr v3, v0

    .line 225
    float-to-double v3, v3

    .line 226
    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    .line 227
    .line 228
    float-to-double v0, v1

    .line 229
    mul-double v0, v0, v5

    .line 230
    .line 231
    float-to-double v5, v2

    .line 232
    mul-double v0, v0, v5

    .line 233
    .line 234
    div-double/2addr v3, v0

    .line 235
    invoke-static {v3, v4}, Ljava/lang/Math;->acos(D)D

    .line 236
    .line 237
    .line 238
    move-result-wide v0

    .line 239
    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    .line 240
    .line 241
    .line 242
    move-result-wide v0

    .line 243
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 244
    .line 245
    .line 246
    return-wide v0
.end method

.method public final k(Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q:F

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->r:F

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq v0, v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;

    .line 30
    .line 31
    if-eqz v0, :cond_5

    .line 32
    .line 33
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;->c(Landroid/view/MotionEvent;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->m()V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;

    .line 41
    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;->b(Landroid/view/MotionEvent;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;->d(Landroid/view/MotionEvent;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k0:Landroid/view/View$OnClickListener;

    .line 56
    .line 57
    if-eqz p1, :cond_5

    .line 58
    .line 59
    iget p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->r:F

    .line 60
    .line 61
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->o:F

    .line 62
    .line 63
    sub-float/2addr p1, v0

    .line 64
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/high16 v0, 0x41200000    # 10.0f

    .line 69
    .line 70
    cmpg-float p1, p1, v0

    .line 71
    .line 72
    if-gtz p1, :cond_5

    .line 73
    .line 74
    iget p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q:F

    .line 75
    .line 76
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->n:F

    .line 77
    .line 78
    sub-float/2addr p1, v1

    .line 79
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    cmpg-float p1, p1, v0

    .line 84
    .line 85
    if-gtz p1, :cond_5

    .line 86
    .line 87
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k0:Landroid/view/View$OnClickListener;

    .line 88
    .line 89
    invoke-interface {p1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->w()V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;

    .line 97
    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;->a(Landroid/view/MotionEvent;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    :goto_0
    return-void
.end method

.method public final l()V
    .locals 7

    .line 1
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->s:F

    .line 2
    .line 3
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->t:F

    .line 4
    .line 5
    iget v3, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->n:F

    .line 6
    .line 7
    iget v4, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->o:F

    .line 8
    .line 9
    iget v5, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q:F

    .line 10
    .line 11
    iget v6, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->r:F

    .line 12
    .line 13
    move-object v0, p0

    .line 14
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->h(FFFFFF)D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    double-to-float v0, v0

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->v:F

    .line 20
    .line 21
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 22
    .line 23
    add-float/2addr v1, v0

    .line 24
    const/4 v0, 0x0

    .line 25
    cmpl-float v0, v1, v0

    .line 26
    .line 27
    if-ltz v0, :cond_1

    .line 28
    .line 29
    const/high16 v0, 0x43340000    # 180.0f

    .line 30
    .line 31
    cmpg-float v2, v1, v0

    .line 32
    .line 33
    if-gtz v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->c(F)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-virtual {p0, v2, v1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->t(ZF)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 46
    .line 47
    div-float/2addr v1, v0

    .line 48
    const v0, 0x3dcccccd    # 0.1f

    .line 49
    .line 50
    .line 51
    cmpg-float v2, v1, v0

    .line 52
    .line 53
    if-gtz v2, :cond_0

    .line 54
    .line 55
    const v1, 0x3dcccccd    # 0.1f

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->m:Landroid/graphics/Matrix;

    .line 59
    .line 60
    invoke-virtual {v0, v1, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->w()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final m()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->r:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->o:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->p:I

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    const/high16 v2, 0x40000000    # 2.0f

    .line 10
    .line 11
    mul-float v0, v0, v2

    .line 12
    .line 13
    sub-float/2addr v1, v0

    .line 14
    float-to-int v0, v1

    .line 15
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 16
    .line 17
    if-le v0, v1, :cond_0

    .line 18
    .line 19
    :goto_0
    move v0, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 22
    .line 23
    if-ge v0, v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    :goto_1
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 27
    .line 28
    sub-int/2addr v0, v1

    .line 29
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->z:I

    .line 30
    .line 31
    div-int/2addr v0, v1

    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x(ZI)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final n()V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->g:Landroid/graphics/RectF;

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/16 v0, 0x22a

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    mul-int/lit8 v0, v0, 0x2

    .line 21
    .line 22
    int-to-double v0, v0

    .line 23
    const-wide v2, 0x3feccccccccccccdL    # 0.9

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    mul-double v0, v0, v2

    .line 29
    .line 30
    double-to-int v0, v0

    .line 31
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 32
    .line 33
    div-int/lit8 v0, v0, 0x2

    .line 34
    .line 35
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x:I

    .line 36
    .line 37
    div-int/lit8 v2, v1, 0x2

    .line 38
    .line 39
    sub-int/2addr v0, v2

    .line 40
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    .line 41
    .line 42
    div-int/2addr v0, v2

    .line 43
    mul-int/lit8 v0, v0, 0x2

    .line 44
    .line 45
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->z:I

    .line 46
    .line 47
    mul-int v0, v0, v2

    .line 48
    .line 49
    add-int/2addr v1, v0

    .line 50
    iput v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->y:I

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getLoopWidthPadding()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->M:I

    .line 57
    .line 58
    const/16 v0, 0x64

    .line 59
    .line 60
    const/16 v1, 0x32

    .line 61
    .line 62
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->i(II)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->T:I

    .line 67
    .line 68
    return-void
.end method

.method public final o()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->C:D

    .line 2
    .line 3
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->H:I

    .line 4
    .line 5
    int-to-double v2, v2

    .line 6
    mul-double v0, v0, v2

    .line 7
    .line 8
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    .line 9
    .line 10
    int-to-double v2, v2

    .line 11
    div-double/2addr v0, v2

    .line 12
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->D:D

    .line 13
    .line 14
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q(Landroid/graphics/Canvas;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->d:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getLineColor()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getLineColor()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getCurrentCircleWidth()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    div-int/lit8 v1, v1, 0x2

    .line 34
    .line 35
    div-int/lit8 v2, v0, 0x2

    .line 36
    .line 37
    sub-int/2addr v1, v2

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    sub-int/2addr v3, v2

    .line 43
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 44
    .line 45
    .line 46
    int-to-float v1, v1

    .line 47
    int-to-float v2, v3

    .line 48
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->d(Landroid/graphics/Canvas;I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onMeasure(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/16 v1, 0xbb8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 v0, 0xbb8

    .line 13
    .line 14
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->b:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    :cond_1
    div-int/lit8 v2, v0, 0x2

    .line 23
    .line 24
    int-to-float v2, v2

    .line 25
    iput v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->s:F

    .line 26
    .line 27
    div-int/lit8 v1, v1, 0x2

    .line 28
    .line 29
    int-to-float v2, v1

    .line 30
    iput v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->t:F

    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->r(II)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->r(II)I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Landroid/graphics/Rect;

    .line 44
    .line 45
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->I:Landroid/graphics/Rect;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v1, v1, p1, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 52
    .line 53
    .line 54
    new-instance v0, Landroid/graphics/Rect;

    .line 55
    .line 56
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->K:Landroid/graphics/Rect;

    .line 60
    .line 61
    invoke-virtual {v0, v1, v1, p1, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k(Landroid/view/MotionEvent;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public final p()V
    .locals 8

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->d:Landroid/graphics/Paint;

    .line 7
    .line 8
    const/high16 v1, 0x40800000    # 4.0f

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->d:Landroid/graphics/Paint;

    .line 14
    .line 15
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->d:Landroid/graphics/Paint;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Landroid/graphics/Paint;

    .line 27
    .line 28
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 32
    .line 33
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 34
    .line 35
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    const v6, -0xff0100

    .line 42
    .line 43
    .line 44
    const/high16 v7, 0x41f00000    # 30.0f

    .line 45
    .line 46
    invoke-virtual {v0, v7, v5, v5, v6}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 60
    .line 61
    sget-object v1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 67
    .line 68
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setDither(Z)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->e:Landroid/graphics/Paint;

    .line 77
    .line 78
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 79
    .line 80
    .line 81
    new-instance v0, Landroid/graphics/Paint;

    .line 82
    .line 83
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->L:Landroid/graphics/Paint;

    .line 87
    .line 88
    const/high16 v2, 0x40000000    # 2.0f

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->L:Landroid/graphics/Paint;

    .line 94
    .line 95
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->L:Landroid/graphics/Paint;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->L:Landroid/graphics/Paint;

    .line 104
    .line 105
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setDither(Z)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->L:Landroid/graphics/Paint;

    .line 109
    .line 110
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->L:Landroid/graphics/Paint;

    .line 114
    .line 115
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->L:Landroid/graphics/Paint;

    .line 119
    .line 120
    const/4 v1, -0x1

    .line 121
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public final q(Landroid/graphics/Canvas;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->C:D

    .line 8
    .line 9
    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    .line 10
    .line 11
    cmpl-double v4, v0, v2

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->n()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->j(Landroid/graphics/Canvas;)D

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->C:D

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->o()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final r(II)I
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    move p1, p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/high16 v1, -0x80000000

    .line 16
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    :cond_1
    :goto_0
    return p1
.end method

.method public final s(Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u(ZF)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x1:F

    .line 7
    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 9
    .line 10
    cmpl-float v0, v0, v1

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x1:F

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->i:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getOptimizeDegree()F

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;->a(ZF)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public setCurDegree(F)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    const/high16 v0, 0x43340000    # 180.0f

    .line 7
    .line 8
    cmpg-float v0, p1, v0

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    float-to-double v0, p1

    .line 13
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->D:D

    .line 14
    .line 15
    div-double/2addr v0, v2

    .line 16
    double-to-float p1, v0

    .line 17
    iput p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u(ZF)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->m:Landroid/graphics/Matrix;

    .line 24
    .line 25
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->s:F

    .line 28
    .line 29
    iget v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->t:F

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1, v2}, Landroid/graphics/Matrix;->setRotate(FFF)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnDegressChangeListener(Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->i:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnTouchEventListener(Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnVolumeChangedListener(Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->j:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;

    .line 2
    .line 3
    return-void
.end method

.method public final t(ZF)V
    .locals 1

    .line 1
    const/high16 v0, 0x43330000    # 179.0f

    .line 2
    .line 3
    cmpl-float v0, p2, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/high16 p2, 0x43340000    # 180.0f

    .line 8
    .line 9
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    cmpg-float v0, p2, v0

    .line 15
    .line 16
    if-gez v0, :cond_1

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 23
    .line 24
    :goto_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->s(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final u(ZF)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->H:I

    .line 2
    .line 3
    int-to-float v1, v0

    .line 4
    mul-float p2, p2, v1

    .line 5
    .line 6
    float-to-int p2, p2

    .line 7
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    .line 8
    .line 9
    if-le p2, v1, :cond_0

    .line 10
    .line 11
    div-int p2, v1, v0

    .line 12
    .line 13
    int-to-float p2, p2

    .line 14
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 15
    .line 16
    move p2, v1

    .line 17
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 18
    .line 19
    if-eq v0, p2, :cond_1

    .line 20
    .line 21
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->j:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;->a(ZI)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final v(Ljava/lang/String;)I
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final w()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q:F

    .line 2
    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->n:F

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->r:F

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->o:F

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getCurrentCircleWidth()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->p:I

    .line 14
    .line 15
    return-void
.end method

.method public x(ZI)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->E:I

    .line 2
    .line 3
    if-le p2, v0, :cond_0

    .line 4
    .line 5
    int-to-float p2, v0

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->H:I

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    div-float/2addr p2, v1

    .line 10
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 11
    .line 12
    move p2, v0

    .line 13
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 14
    .line 15
    if-eq v0, p2, :cond_2

    .line 16
    .line 17
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->q1:I

    .line 18
    .line 19
    int-to-float v0, p2

    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->H:I

    .line 21
    .line 22
    int-to-float v1, v1

    .line 23
    div-float/2addr v0, v1

    .line 24
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->u:F

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->j:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;->a(ZI)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->i:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;

    .line 34
    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->getOptimizeDegree()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-interface {p2, p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;->a(ZF)V

    .line 42
    .line 43
    .line 44
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public y(I)D
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->H:I

    .line 2
    .line 3
    div-int/2addr p1, v0

    .line 4
    int-to-double v0, p1

    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->D:D

    .line 6
    .line 7
    mul-double v0, v0, v2

    .line 8
    .line 9
    return-wide v0
.end method
