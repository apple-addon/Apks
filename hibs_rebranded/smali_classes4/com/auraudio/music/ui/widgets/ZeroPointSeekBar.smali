.class public Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;
    }
.end annotation


# static fields
.field public static final C:I = 0x0

.field public static final D:[I

.field public static final E:[I

.field public static final H:I = 0x2

.field public static final I:I = 0x3

.field public static final K:I = 0x4

.field public static final z:I = 0x1


# instance fields
.field public a:Landroid/graphics/drawable/Drawable;

.field public b:I

.field public c:Landroid/graphics/Paint;

.field public d:Z

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:D

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:Z

.field public o:F

.field public p:F

.field public q:F

.field public r:I

.field public s:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;

.field public t:Landroid/graphics/Paint;

.field public u:Landroid/graphics/Paint;

.field public v:F

.field public w:I

.field public x:I

.field public y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->D:[I

    .line 5
    .line 6
    const v0, 0x10100a7

    .line 7
    .line 8
    .line 9
    const v1, 0x101009d

    .line 10
    .line 11
    .line 12
    filled-new-array {v0, v1}, [I

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->E:[I

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p1, 0x7f0801c9

    .line 4
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b:I

    .line 5
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->d:Z

    const-wide/16 p2, 0x0

    .line 7
    iput-wide p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    const/4 p2, 0x0

    .line 8
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 9
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->k:I

    .line 10
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 11
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 12
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->n:Z

    const/4 p3, 0x0

    .line 13
    iput p3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->o:F

    .line 14
    iput p3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->p:F

    .line 15
    iput p3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->q:F

    .line 16
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 17
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 18
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    const/high16 p3, 0x3f000000    # 0.5f

    .line 19
    iput p3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 20
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->w:I

    .line 21
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 22
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->y:Z

    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->d()V

    return-void
.end method

.method public static b(DI)D
    .locals 1

    .line 1
    new-instance v0, Ljava/math/BigDecimal;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ljava/math/BigDecimal;-><init>(D)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x4

    .line 7
    invoke-virtual {v0, p2, p0}, Ljava/math/BigDecimal;->setScale(II)Ljava/math/BigDecimal;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/math/BigDecimal;->doubleValue()D

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static g(I)I
    .locals 2

    .line 1
    if-gtz p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    const/16 v0, 0xa

    .line 6
    .line 7
    if-lez p0, :cond_1

    .line 8
    .line 9
    if-gt p0, v0, :cond_1

    .line 10
    .line 11
    return p0

    .line 12
    :cond_1
    if-le p0, v0, :cond_2

    .line 13
    .line 14
    const/16 v1, 0x64

    .line 15
    .line 16
    if-gt p0, v1, :cond_2

    .line 17
    .line 18
    div-int/lit8 v1, p0, 0xa

    .line 19
    .line 20
    rem-int/2addr p0, v0

    .line 21
    add-int/2addr v1, p0

    .line 22
    return v1

    .line 23
    :cond_2
    return v0
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;IIII)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    add-int/lit8 v1, p2, -0x1

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    add-int/lit8 v1, p3, -0x14

    .line 7
    .line 8
    int-to-float v3, v1

    .line 9
    int-to-float v6, p4

    .line 10
    add-int/lit8 v1, p3, 0x14

    .line 11
    .line 12
    int-to-float v5, v1

    .line 13
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 14
    .line 15
    move-object v2, p1

    .line 16
    move v4, v6

    .line 17
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 18
    .line 19
    .line 20
    add-int/2addr p4, p5

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public c(Landroid/view/MotionEvent;)I
    .locals 6

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->e:I

    .line 2
    .line 3
    div-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    int-to-float v1, v1

    .line 6
    mul-int/lit8 v0, v0, 0x3

    .line 7
    .line 8
    div-int/lit8 v0, v0, 0x2

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    cmpl-float v1, v2, v1

    .line 16
    .line 17
    if-ltz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    cmpg-float v0, v1, v0

    .line 24
    .line 25
    if-gtz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    float-to-double v0, v0

    .line 32
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 33
    .line 34
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 35
    .line 36
    div-int/lit8 v4, v4, 0x2

    .line 37
    .line 38
    int-to-double v4, v4

    .line 39
    sub-double/2addr v2, v4

    .line 40
    cmpl-double v4, v0, v2

    .line 41
    .line 42
    if-ltz v4, :cond_0

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    float-to-double v0, p1

    .line 49
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 50
    .line 51
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 52
    .line 53
    div-int/lit8 p1, p1, 0x2

    .line 54
    .line 55
    int-to-double v4, p1

    .line 56
    add-double/2addr v2, v4

    .line 57
    cmpg-double p1, v0, v2

    .line 58
    .line 59
    if-gtz p1, :cond_0

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    return p1

    .line 63
    :cond_0
    const/4 p1, 0x0

    .line 64
    return p1
.end method

.method public final d()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->e:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->g:I

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    .line 31
    .line 32
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    .line 38
    .line 39
    const-string v1, "#4e8795"

    .line 40
    .line 41
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    .line 55
    .line 56
    const/16 v2, 0xff

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    .line 62
    .line 63
    const/high16 v2, 0x42200000    # 40.0f

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 69
    .line 70
    const v2, -0x262627

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 77
    .line 78
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 89
    .line 90
    const/high16 v4, 0x40000000    # 2.0f

    .line 91
    .line 92
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 101
    .line 102
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 111
    .line 112
    const/high16 v1, 0x40800000    # 4.0f

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public e(FFF)V
    .locals 5

    .line 1
    cmpg-float v0, p2, p1

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    move v4, p2

    .line 6
    move p2, p1

    .line 7
    move p1, v4

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    cmpl-float v2, p1, v0

    .line 11
    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    const/high16 v0, 0x40000000    # 2.0f

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 17
    .line 18
    sub-float v0, p2, p1

    .line 19
    .line 20
    float-to-int v0, v0

    .line 21
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->g(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->w:I

    .line 26
    .line 27
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    cmpg-float v2, p2, v0

    .line 31
    .line 32
    if-gez v2, :cond_2

    .line 33
    .line 34
    const/high16 v0, 0x40400000    # 3.0f

    .line 35
    .line 36
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 37
    .line 38
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->w:I

    .line 39
    .line 40
    sub-float v0, p2, p1

    .line 41
    .line 42
    float-to-int v0, v0

    .line 43
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->g(I)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    cmpl-float v2, p1, p2

    .line 51
    .line 52
    if-nez v2, :cond_3

    .line 53
    .line 54
    const/high16 v0, 0x40800000    # 4.0f

    .line 55
    .line 56
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 57
    .line 58
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->w:I

    .line 59
    .line 60
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    sub-float v2, p2, p1

    .line 64
    .line 65
    div-float v2, p2, v2

    .line 66
    .line 67
    const/high16 v3, 0x3f800000    # 1.0f

    .line 68
    .line 69
    sub-float/2addr v3, v2

    .line 70
    iput v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 71
    .line 72
    float-to-int v2, p2

    .line 73
    invoke-static {v2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->g(I)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    iput v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->w:I

    .line 78
    .line 79
    sub-float/2addr v0, p1

    .line 80
    float-to-int v0, v0

    .line 81
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->g(I)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 86
    .line 87
    :goto_0
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->o:F

    .line 88
    .line 89
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->p:F

    .line 90
    .line 91
    iput p3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->q:F

    .line 92
    .line 93
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 94
    .line 95
    sub-float/2addr p2, p1

    .line 96
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    div-float/2addr p1, p3

    .line 101
    float-to-int p1, p1

    .line 102
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 103
    .line 104
    return-void
.end method

.method public final f(I)I
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public getMax()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public getProgress()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public getValue()D
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->q:F

    .line 5
    .line 6
    mul-float v0, v0, v1

    .line 7
    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->o:F

    .line 9
    .line 10
    add-float/2addr v0, v1

    .line 11
    float-to-double v0, v0

    .line 12
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 13
    .line 14
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0
.end method

.method public final h()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->e:I

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 10
    .line 11
    const v3, -0x262627

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 15
    .line 16
    .line 17
    int-to-float v10, v0

    .line 18
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 19
    .line 20
    div-int/lit8 v3, v2, 0x2

    .line 21
    .line 22
    int-to-float v6, v3

    .line 23
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->h:I

    .line 24
    .line 25
    div-int/2addr v2, v1

    .line 26
    sub-int/2addr v3, v2

    .line 27
    int-to-float v8, v3

    .line 28
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 29
    .line 30
    move-object v4, p1

    .line 31
    move v5, v10

    .line 32
    move v7, v10

    .line 33
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 37
    .line 38
    const v3, -0xe85635

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 42
    .line 43
    .line 44
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 45
    .line 46
    const/high16 v11, 0x3f800000    # 1.0f

    .line 47
    .line 48
    cmpl-float v3, v2, v11

    .line 49
    .line 50
    if-lez v3, :cond_3

    .line 51
    .line 52
    float-to-int v2, v2

    .line 53
    if-eq v2, v1, :cond_2

    .line 54
    .line 55
    const/4 v3, 0x3

    .line 56
    if-eq v2, v3, :cond_1

    .line 57
    .line 58
    const/4 v3, 0x4

    .line 59
    if-eq v2, v3, :cond_0

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_0
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 64
    .line 65
    div-int/lit8 v3, v2, 0x2

    .line 66
    .line 67
    int-to-float v6, v3

    .line 68
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->h:I

    .line 69
    .line 70
    div-int/2addr v2, v1

    .line 71
    sub-int/2addr v3, v2

    .line 72
    int-to-float v8, v3

    .line 73
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 74
    .line 75
    move-object v4, p1

    .line 76
    move v5, v10

    .line 77
    move v7, v10

    .line 78
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 83
    .line 84
    div-int/2addr v2, v1

    .line 85
    int-to-float v6, v2

    .line 86
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 87
    .line 88
    double-to-int v2, v2

    .line 89
    int-to-float v8, v2

    .line 90
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 91
    .line 92
    move-object v4, p1

    .line 93
    move v5, v10

    .line 94
    move v7, v10

    .line 95
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_2
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 100
    .line 101
    double-to-int v2, v2

    .line 102
    int-to-float v6, v2

    .line 103
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->h:I

    .line 104
    .line 105
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 106
    .line 107
    div-int/2addr v3, v1

    .line 108
    sub-int/2addr v2, v3

    .line 109
    int-to-float v8, v2

    .line 110
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 111
    .line 112
    move-object v4, p1

    .line 113
    move v5, v10

    .line 114
    move v7, v10

    .line 115
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_3
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 120
    .line 121
    int-to-float v3, v3

    .line 122
    sub-float v2, v11, v2

    .line 123
    .line 124
    mul-float v3, v3, v2

    .line 125
    .line 126
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 127
    .line 128
    div-int/2addr v2, v1

    .line 129
    int-to-float v2, v2

    .line 130
    add-float/2addr v3, v2

    .line 131
    float-to-double v2, v3

    .line 132
    iget-wide v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 133
    .line 134
    cmpl-double v6, v4, v2

    .line 135
    .line 136
    if-lez v6, :cond_4

    .line 137
    .line 138
    double-to-int v2, v2

    .line 139
    int-to-float v6, v2

    .line 140
    double-to-int v2, v4

    .line 141
    int-to-float v8, v2

    .line 142
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 143
    .line 144
    move-object v4, p1

    .line 145
    move v5, v10

    .line 146
    move v7, v10

    .line 147
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_4
    double-to-int v4, v4

    .line 152
    int-to-float v6, v4

    .line 153
    double-to-int v2, v2

    .line 154
    int-to-float v8, v2

    .line 155
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->u:Landroid/graphics/Paint;

    .line 156
    .line 157
    move-object v4, p1

    .line 158
    move v5, v10

    .line 159
    move v7, v10

    .line 160
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 161
    .line 162
    .line 163
    :goto_0
    iget-boolean v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->y:Z

    .line 164
    .line 165
    if-eqz v2, :cond_8

    .line 166
    .line 167
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 168
    .line 169
    const/high16 v3, 0x40800000    # 4.0f

    .line 170
    .line 171
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 172
    .line 173
    .line 174
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 175
    .line 176
    const/4 v3, 0x0

    .line 177
    cmpl-float v3, v2, v3

    .line 178
    .line 179
    if-ltz v3, :cond_5

    .line 180
    .line 181
    cmpg-float v3, v2, v11

    .line 182
    .line 183
    if-gtz v3, :cond_5

    .line 184
    .line 185
    add-int/lit8 v3, v0, -0x1e

    .line 186
    .line 187
    int-to-float v5, v3

    .line 188
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 189
    .line 190
    int-to-float v4, v3

    .line 191
    sub-float v6, v11, v2

    .line 192
    .line 193
    mul-float v4, v4, v6

    .line 194
    .line 195
    iget v6, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 196
    .line 197
    div-int/lit8 v7, v6, 0x2

    .line 198
    .line 199
    int-to-float v7, v7

    .line 200
    add-float/2addr v7, v4

    .line 201
    add-int/lit8 v4, v0, 0x1e

    .line 202
    .line 203
    int-to-float v8, v4

    .line 204
    int-to-float v3, v3

    .line 205
    sub-float v2, v11, v2

    .line 206
    .line 207
    mul-float v3, v3, v2

    .line 208
    .line 209
    div-int/2addr v6, v1

    .line 210
    int-to-float v2, v6

    .line 211
    add-float/2addr v2, v3

    .line 212
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 213
    .line 214
    move-object v4, p1

    .line 215
    move v6, v7

    .line 216
    move v7, v8

    .line 217
    move v8, v2

    .line 218
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 219
    .line 220
    .line 221
    :cond_5
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 222
    .line 223
    const/high16 v3, 0x40000000    # 2.0f

    .line 224
    .line 225
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 226
    .line 227
    .line 228
    add-int/lit8 v2, v0, -0x14

    .line 229
    .line 230
    int-to-float v2, v2

    .line 231
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 232
    .line 233
    div-int/lit8 v4, v3, 0x2

    .line 234
    .line 235
    int-to-float v5, v4

    .line 236
    add-int/lit8 v4, v0, 0x14

    .line 237
    .line 238
    int-to-float v9, v4

    .line 239
    div-int/2addr v3, v1

    .line 240
    int-to-float v7, v3

    .line 241
    iget-object v8, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 242
    .line 243
    move-object v3, p1

    .line 244
    move v4, v2

    .line 245
    move v6, v9

    .line 246
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 247
    .line 248
    .line 249
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 250
    .line 251
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 252
    .line 253
    div-int/lit8 v5, v4, 0x2

    .line 254
    .line 255
    add-int/2addr v5, v3

    .line 256
    int-to-float v5, v5

    .line 257
    div-int/2addr v4, v1

    .line 258
    add-int/2addr v3, v4

    .line 259
    int-to-float v7, v3

    .line 260
    iget-object v8, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->t:Landroid/graphics/Paint;

    .line 261
    .line 262
    move-object v3, p1

    .line 263
    move v4, v2

    .line 264
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 265
    .line 266
    .line 267
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->w:I

    .line 268
    .line 269
    if-lez v4, :cond_6

    .line 270
    .line 271
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 272
    .line 273
    if-nez v2, :cond_6

    .line 274
    .line 275
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 276
    .line 277
    div-int v7, v2, v4

    .line 278
    .line 279
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 280
    .line 281
    div-int/2addr v2, v1

    .line 282
    add-int v6, v2, v7

    .line 283
    .line 284
    move-object v2, p0

    .line 285
    move-object v3, p1

    .line 286
    move v5, v0

    .line 287
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a(Landroid/graphics/Canvas;IIII)V

    .line 288
    .line 289
    .line 290
    goto :goto_1

    .line 291
    :cond_6
    iget v5, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 292
    .line 293
    if-lez v5, :cond_7

    .line 294
    .line 295
    if-nez v4, :cond_7

    .line 296
    .line 297
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 298
    .line 299
    div-int v7, v2, v5

    .line 300
    .line 301
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 302
    .line 303
    div-int/2addr v2, v1

    .line 304
    add-int v6, v2, v7

    .line 305
    .line 306
    move-object v2, p0

    .line 307
    move-object v3, p1

    .line 308
    move v4, v5

    .line 309
    move v5, v0

    .line 310
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a(Landroid/graphics/Canvas;IIII)V

    .line 311
    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_7
    if-lez v4, :cond_8

    .line 315
    .line 316
    if-lez v5, :cond_8

    .line 317
    .line 318
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 319
    .line 320
    int-to-float v2, v2

    .line 321
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 322
    .line 323
    sub-float v3, v11, v3

    .line 324
    .line 325
    mul-float v2, v2, v3

    .line 326
    .line 327
    int-to-float v3, v4

    .line 328
    div-float/2addr v2, v3

    .line 329
    float-to-int v7, v2

    .line 330
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 331
    .line 332
    div-int/2addr v2, v1

    .line 333
    add-int v6, v2, v7

    .line 334
    .line 335
    move-object v2, p0

    .line 336
    move-object v3, p1

    .line 337
    move v5, v0

    .line 338
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a(Landroid/graphics/Canvas;IIII)V

    .line 339
    .line 340
    .line 341
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 342
    .line 343
    int-to-float v3, v2

    .line 344
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 345
    .line 346
    mul-float v3, v3, v4

    .line 347
    .line 348
    iget v5, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->x:I

    .line 349
    .line 350
    int-to-float v6, v5

    .line 351
    div-float/2addr v3, v6

    .line 352
    float-to-int v7, v3

    .line 353
    int-to-float v2, v2

    .line 354
    sub-float/2addr v11, v4

    .line 355
    mul-float v2, v2, v11

    .line 356
    .line 357
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 358
    .line 359
    div-int/2addr v3, v1

    .line 360
    int-to-float v3, v3

    .line 361
    add-float/2addr v2, v3

    .line 362
    int-to-float v3, v7

    .line 363
    add-float/2addr v2, v3

    .line 364
    float-to-int v6, v2

    .line 365
    move-object v2, p0

    .line 366
    move-object v3, p1

    .line 367
    move v4, v5

    .line 368
    move v5, v0

    .line 369
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a(Landroid/graphics/Canvas;IIII)V

    .line 370
    .line 371
    .line 372
    :cond_8
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 373
    .line 374
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->e:I

    .line 375
    .line 376
    div-int/lit8 v4, v3, 0x2

    .line 377
    .line 378
    sub-int v4, v0, v4

    .line 379
    .line 380
    iget-wide v5, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 381
    .line 382
    double-to-int v7, v5

    .line 383
    iget v8, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 384
    .line 385
    div-int/lit8 v9, v8, 0x2

    .line 386
    .line 387
    sub-int/2addr v7, v9

    .line 388
    div-int/2addr v3, v1

    .line 389
    add-int/2addr v0, v3

    .line 390
    double-to-int v3, v5

    .line 391
    div-int/2addr v8, v1

    .line 392
    add-int/2addr v3, v8

    .line 393
    invoke-virtual {v2, v4, v7, v0, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 394
    .line 395
    .line 396
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 397
    .line 398
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 399
    .line 400
    .line 401
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->k:I

    .line 402
    .line 403
    const/4 v2, 0x1

    .line 404
    if-ne v0, v2, :cond_a

    .line 405
    .line 406
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->d:Z

    .line 407
    .line 408
    if-eqz v0, :cond_a

    .line 409
    .line 410
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 411
    .line 412
    int-to-float v0, v0

    .line 413
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->q:F

    .line 414
    .line 415
    mul-float v0, v0, v2

    .line 416
    .line 417
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->o:F

    .line 418
    .line 419
    add-float/2addr v0, v2

    .line 420
    float-to-double v2, v0

    .line 421
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 422
    .line 423
    invoke-static {v2, v3, v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 424
    .line 425
    .line 426
    move-result-wide v2

    .line 427
    iget-wide v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 428
    .line 429
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 430
    .line 431
    int-to-double v6, v0

    .line 432
    const-wide/high16 v8, 0x4008000000000000L    # 3.0

    .line 433
    .line 434
    const-string v0, ""

    .line 435
    .line 436
    cmpl-double v11, v4, v6

    .line 437
    .line 438
    if-lez v11, :cond_9

    .line 439
    .line 440
    new-instance v4, Ljava/lang/StringBuilder;

    .line 441
    .line 442
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 456
    .line 457
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 458
    .line 459
    div-int/2addr v4, v1

    .line 460
    int-to-double v4, v4

    .line 461
    sub-double/2addr v2, v4

    .line 462
    sub-double/2addr v2, v8

    .line 463
    double-to-float v1, v2

    .line 464
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    .line 465
    .line 466
    invoke-virtual {p1, v0, v10, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 467
    .line 468
    .line 469
    goto :goto_2

    .line 470
    :cond_9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 471
    .line 472
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    iget-wide v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 486
    .line 487
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 488
    .line 489
    int-to-double v3, v3

    .line 490
    add-double/2addr v1, v3

    .line 491
    add-double/2addr v1, v8

    .line 492
    double-to-float v1, v1

    .line 493
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->c:Landroid/graphics/Paint;

    .line 494
    .line 495
    invoke-virtual {p1, v0, v10, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 496
    .line 497
    .line 498
    :cond_a
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->s:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;

    .line 499
    .line 500
    if-eqz p1, :cond_b

    .line 501
    .line 502
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 503
    .line 504
    int-to-double v0, v0

    .line 505
    invoke-interface {p1, p0, v0, v1}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;->a(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;D)V

    .line 506
    .line 507
    .line 508
    :cond_b
    return-void
.end method

.method public onMeasure(II)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f(I)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->h:I

    .line 9
    .line 10
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 11
    .line 12
    sub-int v0, p1, p2

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->n:Z

    .line 17
    .line 18
    if-nez v1, :cond_3

    .line 19
    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->o:F

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    cmpl-float v3, v1, v2

    .line 24
    .line 25
    if-lez v3, :cond_0

    .line 26
    .line 27
    div-int/lit8 p2, p2, 0x2

    .line 28
    .line 29
    add-int/2addr v0, p2

    .line 30
    int-to-double v0, v0

    .line 31
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 32
    .line 33
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->p:F

    .line 41
    .line 42
    cmpg-float v2, v3, v2

    .line 43
    .line 44
    if-gez v2, :cond_1

    .line 45
    .line 46
    div-int/lit8 p2, p2, 0x2

    .line 47
    .line 48
    int-to-double v0, p2

    .line 49
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 50
    .line 51
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    cmpl-float v1, v1, v3

    .line 59
    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    div-int/lit8 p2, p1, 0x2

    .line 63
    .line 64
    int-to-double v0, p2

    .line 65
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 66
    .line 67
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 75
    .line 76
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 77
    .line 78
    sub-float/2addr v1, v2

    .line 79
    int-to-float v0, v0

    .line 80
    mul-float v1, v1, v0

    .line 81
    .line 82
    div-int/lit8 p2, p2, 0x2

    .line 83
    .line 84
    int-to-float p2, p2

    .line 85
    add-float/2addr v1, p2

    .line 86
    float-to-double v0, v1

    .line 87
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 88
    .line 89
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 94
    .line 95
    :goto_0
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 96
    .line 97
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 98
    .line 99
    div-int/lit8 v0, v0, 0x2

    .line 100
    .line 101
    add-int/2addr v0, p2

    .line 102
    int-to-double v0, v0

    .line 103
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 104
    .line 105
    sub-double/2addr v0, v2

    .line 106
    int-to-double v2, p2

    .line 107
    div-double/2addr v0, v2

    .line 108
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 109
    .line 110
    int-to-double v2, p2

    .line 111
    mul-double v0, v0, v2

    .line 112
    .line 113
    double-to-int p2, v0

    .line 114
    iput p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 118
    .line 119
    iget v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 120
    .line 121
    sub-int v2, v1, v2

    .line 122
    .line 123
    int-to-double v2, v2

    .line 124
    int-to-double v4, v1

    .line 125
    div-double/2addr v2, v4

    .line 126
    int-to-double v0, v0

    .line 127
    mul-double v2, v2, v0

    .line 128
    .line 129
    div-int/lit8 p2, p2, 0x2

    .line 130
    .line 131
    int-to-double v0, p2

    .line 132
    add-double/2addr v2, v0

    .line 133
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 134
    .line 135
    invoke-static {v2, v3, p2}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 136
    .line 137
    .line 138
    move-result-wide v0

    .line 139
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 140
    .line 141
    :goto_1
    iget p2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->e:I

    .line 142
    .line 143
    mul-int/lit8 p2, p2, 0x4

    .line 144
    .line 145
    invoke-virtual {p0, p2, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_6

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eq v0, v1, :cond_5

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    if-eq v0, v3, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x4

    .line 15
    if-eq v0, p1, :cond_5

    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->k:I

    .line 20
    .line 21
    if-ne v0, v1, :cond_4

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v4, 0x0

    .line 28
    cmpg-float v0, v0, v4

    .line 29
    .line 30
    if-ltz v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 37
    .line 38
    div-int/2addr v4, v3

    .line 39
    int-to-float v4, v4

    .line 40
    cmpg-float v0, v0, v4

    .line 41
    .line 42
    if-gtz v0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->h:I

    .line 50
    .line 51
    iget v5, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 52
    .line 53
    div-int/lit8 v6, v5, 0x2

    .line 54
    .line 55
    sub-int/2addr v4, v6

    .line 56
    int-to-float v4, v4

    .line 57
    cmpl-float v0, v0, v4

    .line 58
    .line 59
    if-ltz v0, :cond_2

    .line 60
    .line 61
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 62
    .line 63
    div-int/2addr v5, v3

    .line 64
    add-int/2addr p1, v5

    .line 65
    int-to-double v3, p1

    .line 66
    iput-wide v3, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 67
    .line 68
    iput v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    float-to-double v4, p1

    .line 76
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 77
    .line 78
    invoke-static {v4, v5, p1}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 79
    .line 80
    .line 81
    move-result-wide v4

    .line 82
    iput-wide v4, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 83
    .line 84
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 85
    .line 86
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 87
    .line 88
    div-int/2addr v0, v3

    .line 89
    add-int/2addr v0, p1

    .line 90
    int-to-double v2, v0

    .line 91
    sub-double/2addr v2, v4

    .line 92
    int-to-double v4, p1

    .line 93
    div-double/2addr v2, v4

    .line 94
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 95
    .line 96
    int-to-double v4, p1

    .line 97
    mul-double v2, v2, v4

    .line 98
    .line 99
    double-to-int p1, v2

    .line 100
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    :goto_0
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 104
    .line 105
    div-int/2addr p1, v3

    .line 106
    int-to-double v2, p1

    .line 107
    iput-wide v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 108
    .line 109
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 110
    .line 111
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 112
    .line 113
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->h()V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_5
    iput v2, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->k:I

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 120
    .line 121
    sget-object v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->D:[I

    .line 122
    .line 123
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->s:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;

    .line 127
    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    invoke-interface {p1}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;->b()V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_6
    iput v1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->k:I

    .line 135
    .line 136
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 137
    .line 138
    sget-object v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->E:[I

    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->s:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;

    .line 144
    .line 145
    if-eqz p1, :cond_7

    .line 146
    .line 147
    invoke-interface {p1}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;->c()V

    .line 148
    .line 149
    .line 150
    :cond_7
    :goto_2
    return v1
.end method

.method public setDecimalPlace(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public setIsShowLine(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsShowText(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMax(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->s:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;

    .line 2
    .line 3
    return-void
.end method

.method public setProgress(I)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->m:I

    .line 2
    .line 3
    if-le p1, v0, :cond_0

    .line 4
    .line 5
    move p1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-gez p1, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    :cond_1
    :goto_0
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->l:I

    .line 11
    .line 12
    sub-int p1, v0, p1

    .line 13
    .line 14
    int-to-double v1, p1

    .line 15
    int-to-double v3, v0

    .line 16
    div-double/2addr v1, v3

    .line 17
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->j:I

    .line 18
    .line 19
    int-to-double v3, p1

    .line 20
    mul-double v1, v1, v3

    .line 21
    .line 22
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 23
    .line 24
    div-int/lit8 p1, p1, 0x2

    .line 25
    .line 26
    int-to-double v3, p1

    .line 27
    add-double/2addr v1, v3

    .line 28
    iget p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->r:I

    .line 29
    .line 30
    invoke-static {v1, v2, p1}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b(DI)D

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->i:D

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->n:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->h()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public setThumb(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->b:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->e:I

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->a:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->f:I

    .line 26
    .line 27
    return-void
.end method

.method public setValue(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->o:F

    .line 2
    .line 3
    sub-float/2addr p1, v0

    .line 4
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget v0, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->q:F

    .line 9
    .line 10
    div-float/2addr p1, v0

    .line 11
    float-to-int p1, p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->setProgress(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public setZeroPoint(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->v:F

    .line 2
    .line 3
    return-void
.end method
