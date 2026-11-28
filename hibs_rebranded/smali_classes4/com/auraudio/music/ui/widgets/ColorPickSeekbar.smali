.class public Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;
    }
.end annotation


# static fields
.field public static final m:[I

.field public static n:I = 0x0

.field public static final o:I = 0x0

.field public static final p:I = 0x1


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Landroid/content/Context;

.field public h:I

.field public i:I

.field public j:Landroid/graphics/Bitmap;

.field public k:Landroid/graphics/Bitmap;

.field public l:Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->m:[I

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        -0x10000
        -0xff01
        -0xffff01
        -0xff0001
        -0xff0100
        -0x9f00
        -0x100
        -0x1
        -0x1000000
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p2, 0xa

    .line 4
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a:I

    const/16 p2, 0x9

    .line 5
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c:I

    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    const/4 p2, 0x3

    .line 7
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->h:I

    const/4 p2, 0x0

    .line 8
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->i:I

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->g:Landroid/content/Context;

    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->f()V

    return-void
.end method


# virtual methods
.method public final a(IIII)I
    .locals 0

    .line 1
    sub-int/2addr p2, p1

    .line 2
    mul-int p2, p2, p4

    .line 3
    .line 4
    div-int/2addr p2, p3

    .line 5
    add-int/2addr p1, p2

    .line 6
    return p1
.end method

.method public final b(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/graphics/LinearGradient;

    .line 11
    .line 12
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->e:I

    .line 13
    .line 14
    int-to-float v3, v2

    .line 15
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->f:I

    .line 16
    .line 17
    iget v5, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a:I

    .line 18
    .line 19
    div-int/lit8 v6, v5, 0x2

    .line 20
    .line 21
    add-int/2addr v6, v4

    .line 22
    int-to-float v6, v6

    .line 23
    iget v7, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->b:I

    .line 24
    .line 25
    add-int/2addr v2, v7

    .line 26
    int-to-float v7, v2

    .line 27
    div-int/lit8 v5, v5, 0x2

    .line 28
    .line 29
    add-int/2addr v4, v5

    .line 30
    int-to-float v8, v4

    .line 31
    sget-object v9, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->m:[I

    .line 32
    .line 33
    const/4 v10, 0x0

    .line 34
    sget-object v11, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 35
    .line 36
    move-object v2, v1

    .line 37
    move v4, v6

    .line 38
    move v5, v7

    .line 39
    move v6, v8

    .line 40
    move-object v7, v9

    .line 41
    move-object v8, v10

    .line 42
    move-object v9, v11

    .line 43
    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 47
    .line 48
    .line 49
    new-instance v1, Landroid/graphics/Rect;

    .line 50
    .line 51
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->e:I

    .line 52
    .line 53
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->f:I

    .line 54
    .line 55
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->b:I

    .line 56
    .line 57
    add-int/2addr v4, v2

    .line 58
    iget v5, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a:I

    .line 59
    .line 60
    add-int/2addr v5, v3

    .line 61
    invoke-direct {v1, v2, v3, v4, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;I)V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 8
    .line 9
    .line 10
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    .line 11
    .line 12
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 17
    .line 18
    .line 19
    sget v2, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->n:I

    .line 20
    .line 21
    if-ne v2, v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->k:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c:I

    .line 26
    .line 27
    sub-int/2addr p2, v2

    .line 28
    int-to-float p2, p2

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    div-int/lit8 v2, v2, 0x2

    .line 34
    .line 35
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->k:Landroid/graphics/Bitmap;

    .line 36
    .line 37
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    div-int/lit8 v3, v3, 0x2

    .line 42
    .line 43
    sub-int/2addr v2, v3

    .line 44
    int-to-float v2, v2

    .line 45
    invoke-virtual {p1, v1, p2, v2, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->j:Landroid/graphics/Bitmap;

    .line 50
    .line 51
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c:I

    .line 52
    .line 53
    sub-int/2addr p2, v2

    .line 54
    int-to-float p2, p2

    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    div-int/lit8 v2, v2, 0x2

    .line 60
    .line 61
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->j:Landroid/graphics/Bitmap;

    .line 62
    .line 63
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    div-int/lit8 v3, v3, 0x2

    .line 68
    .line 69
    sub-int/2addr v2, v3

    .line 70
    int-to-float v2, v2

    .line 71
    invoke-virtual {p1, v1, p2, v2, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    return-void
.end method

.method public d(I)I
    .locals 7

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->b:I

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->m:[I

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    add-int/lit8 v2, v2, -0x1

    .line 7
    .line 8
    div-int/2addr v0, v2

    .line 9
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c:I

    .line 10
    .line 11
    sub-int/2addr p1, v2

    .line 12
    div-int v2, p1, v0

    .line 13
    .line 14
    rem-int/2addr p1, v0

    .line 15
    array-length v3, v1

    .line 16
    add-int/lit8 v3, v3, -0x1

    .line 17
    .line 18
    if-lt v2, v3, :cond_0

    .line 19
    .line 20
    array-length p1, v1

    .line 21
    add-int/lit8 p1, p1, -0x1

    .line 22
    .line 23
    aget p1, v1, p1

    .line 24
    .line 25
    return p1

    .line 26
    :cond_0
    aget v3, v1, v2

    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    aget v1, v1, v2

    .line 31
    .line 32
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-virtual {p0, v2, v4, v0, p1}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a(IIII)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-static {v3}, Landroid/graphics/Color;->red(I)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-virtual {p0, v4, v5, v0, p1}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a(IIII)I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    invoke-static {v3}, Landroid/graphics/Color;->green(I)I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    invoke-virtual {p0, v5, v6, v0, p1}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a(IIII)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    invoke-static {v3}, Landroid/graphics/Color;->blue(I)I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    invoke-virtual {p0, v3, v1, v0, p1}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a(IIII)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-static {v2, v4, v5, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    return p1
.end method

.method public final e(F)I
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->e:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c:I

    .line 4
    .line 5
    sub-int v2, v0, v1

    .line 6
    .line 7
    int-to-float v2, v2

    .line 8
    cmpg-float v2, p1, v2

    .line 9
    .line 10
    if-gez v2, :cond_0

    .line 11
    .line 12
    sub-int/2addr v0, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->b:I

    .line 15
    .line 16
    add-int v3, v0, v2

    .line 17
    .line 18
    add-int/2addr v3, v1

    .line 19
    add-int/lit8 v3, v3, -0x5

    .line 20
    .line 21
    int-to-float v3, v3

    .line 22
    cmpl-float v3, p1, v3

    .line 23
    .line 24
    if-lez v3, :cond_1

    .line 25
    .line 26
    add-int/2addr v0, v2

    .line 27
    add-int/2addr v0, v1

    .line 28
    add-int/lit8 v0, v0, -0x5

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    float-to-int v0, p1

    .line 32
    :goto_0
    return v0
.end method

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->g:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f0801c7

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->j:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->g:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f0801c9

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->k:Landroid/graphics/Bitmap;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->j:Landroid/graphics/Bitmap;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    div-int/lit8 v0, v0, 0x2

    .line 38
    .line 39
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->h:I

    .line 40
    .line 41
    sub-int/2addr v0, v1

    .line 42
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c:I

    .line 43
    .line 44
    mul-int/lit8 v1, v0, 0x2

    .line 45
    .line 46
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->e:I

    .line 47
    .line 48
    div-int/lit8 v2, v0, 0x2

    .line 49
    .line 50
    iput v2, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->f:I

    .line 51
    .line 52
    sub-int/2addr v1, v0

    .line 53
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    sput v0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->n:I

    .line 57
    .line 58
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->b(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c(Landroid/graphics/Canvas;I)V

    .line 7
    .line 8
    .line 9
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->c:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    sub-int v0, p1, v0

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->b:I

    .line 8
    .line 9
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->a:I

    .line 10
    .line 11
    sub-int v0, p2, v0

    .line 12
    .line 13
    div-int/lit8 v0, v0, 0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->f:I

    .line 16
    .line 17
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->e(F)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->l:Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d(I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;->b(II)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/4 v0, 0x0

    .line 40
    sput v0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->n:I

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->l:Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d(I)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;->a(II)V

    .line 53
    .line 54
    .line 55
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    sput v1, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->n:I

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->e(F)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->l:Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;

    .line 72
    .line 73
    if-eqz v1, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d(I)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;->c(II)V

    .line 80
    .line 81
    .line 82
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    return p1
.end method

.method public setOnColorPickSeekBarListener(Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->l:Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
