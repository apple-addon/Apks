.class public Lׅ/sp0;
.super Landroid/graphics/drawable/Drawable;
.source "_"

# interfaces
.implements Lׅ/i12;
.implements Lׅ/lt1;


# static fields
.field public static final e:Landroid/graphics/Paint;


# instance fields
.field public final A:[Lׅ/jt1;

.field public B:Lׅ/rp0;

.field public final C:Lׅ/zs1;

.field public final H:Landroid/graphics/Path;

.field public final K:Landroid/graphics/Matrix;

.field public O:Lׅ/at1;

.field public final P:Landroid/graphics/RectF;

.field public final X:[Lׅ/jt1;

.field public a:Landroid/graphics/PorterDuffColorFilter;

.field public final b:Landroid/graphics/RectF;

.field public final c:Lׅ/ct1;

.field public d:Z

.field public final o:Landroid/graphics/Paint;

.field public final p:Landroid/graphics/Region;

.field public final x:Ljava/util/BitSet;

.field public y:Z

.field public final О:Landroid/graphics/Region;

.field public final Р:Landroid/graphics/Path;

.field public final С:Lׅ/ul0;

.field public final о:Landroid/graphics/Paint;

.field public final р:Landroid/graphics/RectF;

.field public с:Landroid/graphics/PorterDuffColorFilter;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/sp0;->e:Landroid/graphics/Paint;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    .line 14
    .line 15
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 16
    .line 17
    invoke-direct {v1, v2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/at1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lׅ/at1;-><init>(I)V

    invoke-direct {p0, v0}, Lׅ/sp0;-><init>(Lׅ/at1;)V

    return-void
.end method

.method public constructor <init>(Lׅ/at1;)V
    .locals 3

    .line 2
    new-instance v0, Lׅ/rp0;

    .line 3
    invoke-direct {v0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 5
    iput-object v1, v0, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 6
    iput-object v1, v0, Lׅ/rp0;->х:Landroid/content/res/ColorStateList;

    .line 7
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v2, v0, Lׅ/rp0;->Х:Landroid/graphics/PorterDuff$Mode;

    .line 8
    iput-object v1, v0, Lׅ/rp0;->X:Landroid/graphics/Rect;

    const/high16 v2, 0x3f800000    # 1.0f

    .line 9
    iput v2, v0, Lׅ/rp0;->x:F

    .line 10
    iput v2, v0, Lׅ/rp0;->y:F

    const/16 v2, 0xff

    .line 11
    iput v2, v0, Lׅ/rp0;->К:I

    const/4 v2, 0x0

    .line 12
    iput v2, v0, Lׅ/rp0;->K:F

    .line 13
    iput v2, v0, Lׅ/rp0;->Н:F

    const/4 v2, 0x0

    .line 14
    iput v2, v0, Lׅ/rp0;->H:I

    .line 15
    iput v2, v0, Lׅ/rp0;->Р:I

    .line 16
    sget-object v2, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v2, v0, Lׅ/rp0;->P:Landroid/graphics/Paint$Style;

    .line 17
    iput-object p1, v0, Lׅ/rp0;->В:Lׅ/at1;

    .line 18
    iput-object v1, v0, Lׅ/rp0;->B:Lׅ/ay;

    .line 19
    invoke-direct {p0, v0}, Lׅ/sp0;-><init>(Lׅ/rp0;)V

    return-void
.end method

.method public constructor <init>(Lׅ/rp0;)V
    .locals 5

    .line 20
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    const/4 v0, 0x4

    .line 21
    new-array v1, v0, [Lׅ/jt1;

    iput-object v1, p0, Lׅ/sp0;->A:[Lׅ/jt1;

    .line 22
    new-array v0, v0, [Lׅ/jt1;

    iput-object v0, p0, Lׅ/sp0;->X:[Lׅ/jt1;

    .line 23
    new-instance v0, Ljava/util/BitSet;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Ljava/util/BitSet;-><init>(I)V

    iput-object v0, p0, Lׅ/sp0;->x:Ljava/util/BitSet;

    .line 24
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lׅ/sp0;->K:Landroid/graphics/Matrix;

    .line 25
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lׅ/sp0;->H:Landroid/graphics/Path;

    .line 26
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lׅ/sp0;->Р:Landroid/graphics/Path;

    .line 27
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lׅ/sp0;->P:Landroid/graphics/RectF;

    .line 28
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lׅ/sp0;->р:Landroid/graphics/RectF;

    .line 29
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    iput-object v0, p0, Lׅ/sp0;->p:Landroid/graphics/Region;

    .line 30
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    iput-object v0, p0, Lׅ/sp0;->О:Landroid/graphics/Region;

    .line 31
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lׅ/sp0;->о:Landroid/graphics/Paint;

    .line 32
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lׅ/sp0;->o:Landroid/graphics/Paint;

    .line 33
    new-instance v3, Lׅ/zs1;

    invoke-direct {v3}, Lׅ/zs1;-><init>()V

    iput-object v3, p0, Lׅ/sp0;->C:Lׅ/zs1;

    .line 34
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v4

    if-ne v3, v4, :cond_0

    .line 35
    sget-object v3, Lׅ/bt1;->В:Lׅ/ct1;

    goto :goto_0

    .line 36
    :cond_0
    new-instance v3, Lׅ/ct1;

    invoke-direct {v3}, Lׅ/ct1;-><init>()V

    :goto_0
    iput-object v3, p0, Lׅ/sp0;->c:Lׅ/ct1;

    .line 37
    new-instance v3, Landroid/graphics/RectF;

    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    iput-object v3, p0, Lׅ/sp0;->b:Landroid/graphics/RectF;

    .line 38
    iput-boolean v1, p0, Lׅ/sp0;->d:Z

    .line 39
    iput-object p1, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 40
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 41
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 42
    invoke-virtual {p0}, Lׅ/sp0;->Н()Z

    .line 43
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-virtual {p0, p1}, Lׅ/sp0;->K([I)Z

    .line 44
    new-instance p1, Lׅ/ul0;

    const/4 v0, 0x3

    invoke-direct {p1, v0, p0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lׅ/sp0;->С:Lׅ/ul0;

    return-void
.end method


# virtual methods
.method public final A(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/sp0;->x:Ljava/util/BitSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/BitSet;->cardinality()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "sp0"

    .line 10
    .line 11
    const-string v1, "Compatibility shadow requested but can\'t be drawn for all operations in this shape."

    .line 12
    .line 13
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 17
    .line 18
    iget v0, v0, Lׅ/rp0;->Р:I

    .line 19
    .line 20
    iget-object v1, p0, Lׅ/sp0;->H:Landroid/graphics/Path;

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/sp0;->C:Lׅ/zs1;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v2, Lׅ/zs1;->В:Landroid/graphics/Paint;

    .line 27
    .line 28
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    :goto_0
    const/4 v4, 0x4

    .line 34
    if-ge v3, v4, :cond_2

    .line 35
    .line 36
    iget-object v4, p0, Lׅ/sp0;->A:[Lׅ/jt1;

    .line 37
    .line 38
    aget-object v4, v4, v3

    .line 39
    .line 40
    iget-object v5, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 41
    .line 42
    iget v5, v5, Lׅ/rp0;->H:I

    .line 43
    .line 44
    sget-object v6, Lׅ/jt1;->В:Landroid/graphics/Matrix;

    .line 45
    .line 46
    invoke-virtual {v4, v6, v2, v5, p1}, Lׅ/jt1;->В(Landroid/graphics/Matrix;Lׅ/zs1;ILandroid/graphics/Canvas;)V

    .line 47
    .line 48
    .line 49
    iget-object v4, p0, Lׅ/sp0;->X:[Lׅ/jt1;

    .line 50
    .line 51
    aget-object v4, v4, v3

    .line 52
    .line 53
    iget-object v5, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 54
    .line 55
    iget v5, v5, Lׅ/rp0;->H:I

    .line 56
    .line 57
    invoke-virtual {v4, v6, v2, v5, p1}, Lׅ/jt1;->В(Landroid/graphics/Matrix;Lׅ/zs1;ILandroid/graphics/Canvas;)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    iget-boolean v2, p0, Lׅ/sp0;->d:Z

    .line 64
    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    iget-object v2, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 68
    .line 69
    iget v2, v2, Lׅ/rp0;->Р:I

    .line 70
    .line 71
    int-to-double v2, v2

    .line 72
    int-to-double v4, v0

    .line 73
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 74
    .line 75
    .line 76
    move-result-wide v6

    .line 77
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 78
    .line 79
    .line 80
    move-result-wide v6

    .line 81
    mul-double v6, v6, v2

    .line 82
    .line 83
    double-to-int v0, v6

    .line 84
    iget-object v2, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 85
    .line 86
    iget v2, v2, Lׅ/rp0;->Р:I

    .line 87
    .line 88
    int-to-double v2, v2

    .line 89
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 94
    .line 95
    .line 96
    move-result-wide v4

    .line 97
    mul-double v4, v4, v2

    .line 98
    .line 99
    double-to-int v2, v4

    .line 100
    neg-int v3, v0

    .line 101
    int-to-float v3, v3

    .line 102
    neg-int v4, v2

    .line 103
    int-to-float v4, v4

    .line 104
    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 105
    .line 106
    .line 107
    sget-object v3, Lׅ/sp0;->e:Landroid/graphics/Paint;

    .line 108
    .line 109
    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 110
    .line 111
    .line 112
    int-to-float v0, v0

    .line 113
    int-to-float v1, v2

    .line 114
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 115
    .line 116
    .line 117
    :cond_3
    return-void
.end method

.method public final B(Landroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget-object v2, v0, Lׅ/rp0;->В:Lׅ/at1;

    .line 4
    .line 5
    iget v3, v0, Lׅ/rp0;->y:F

    .line 6
    .line 7
    iget-object v5, p0, Lׅ/sp0;->С:Lׅ/ul0;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/sp0;->c:Lׅ/ct1;

    .line 10
    .line 11
    move-object v4, p1

    .line 12
    move-object v6, p2

    .line 13
    invoke-virtual/range {v1 .. v6}, Lׅ/ct1;->В(Lׅ/at1;FLandroid/graphics/RectF;Lׅ/ul0;Landroid/graphics/Path;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 17
    .line 18
    iget p1, p1, Lׅ/rp0;->x:F

    .line 19
    .line 20
    const/high16 p2, 0x3f800000    # 1.0f

    .line 21
    .line 22
    cmpl-float p1, p1, p2

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lׅ/sp0;->K:Landroid/graphics/Matrix;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 32
    .line 33
    iget p2, p2, Lׅ/rp0;->x:F

    .line 34
    .line 35
    invoke-virtual {v4}, Landroid/graphics/RectF;->width()F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/high16 v1, 0x40000000    # 2.0f

    .line 40
    .line 41
    div-float/2addr v0, v1

    .line 42
    invoke-virtual {v4}, Landroid/graphics/RectF;->height()F

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    div-float/2addr v2, v1

    .line 47
    invoke-virtual {p1, p2, p2, v0, v2}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object p1, p0, Lׅ/sp0;->b:Landroid/graphics/RectF;

    .line 54
    .line 55
    const/4 p2, 0x1

    .line 56
    invoke-virtual {v6, p1, p2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final H()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/rp0;->Н:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    add-float/2addr v1, v2

    .line 7
    const/high16 v2, 0x3f400000    # 0.75f

    .line 8
    .line 9
    mul-float v2, v2, v1

    .line 10
    .line 11
    float-to-double v2, v2

    .line 12
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    double-to-int v2, v2

    .line 17
    iput v2, v0, Lׅ/rp0;->H:I

    .line 18
    .line 19
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 20
    .line 21
    const/high16 v2, 0x3e800000    # 0.25f

    .line 22
    .line 23
    mul-float v1, v1, v2

    .line 24
    .line 25
    float-to-double v1, v1

    .line 26
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    double-to-int v1, v1

    .line 31
    iput v1, v0, Lׅ/rp0;->Р:I

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/sp0;->Н()Z

    .line 34
    .line 35
    .line 36
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final K([I)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/sp0;->о:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 15
    .line 16
    iget-object v3, v3, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    invoke-virtual {v3, p1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eq v2, v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    iget-object v2, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 31
    .line 32
    iget-object v2, v2, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iget-object v2, p0, Lׅ/sp0;->o:Landroid/graphics/Paint;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget-object v4, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 43
    .line 44
    iget-object v4, v4, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 45
    .line 46
    invoke-virtual {v4, p1, v3}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eq v3, p1, :cond_1

    .line 51
    .line 52
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_1
    return v0
.end method

.method public final X()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rp0;->P:Landroid/graphics/Paint$Style;

    .line 4
    .line 5
    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/sp0;->o:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    cmpl-float v0, v0, v1

    .line 21
    .line 22
    if-lez v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    return v0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/sp0;->с:Landroid/graphics/PorterDuffColorFilter;

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/sp0;->о:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v3}, Landroid/graphics/Paint;->getAlpha()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget-object v4, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 17
    .line 18
    iget v4, v4, Lׅ/rp0;->К:I

    .line 19
    .line 20
    ushr-int/lit8 v5, v4, 0x7

    .line 21
    .line 22
    add-int/2addr v4, v5

    .line 23
    mul-int v4, v4, v2

    .line 24
    .line 25
    ushr-int/lit8 v4, v4, 0x8

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 28
    .line 29
    .line 30
    iget-object v4, v0, Lׅ/sp0;->a:Landroid/graphics/PorterDuffColorFilter;

    .line 31
    .line 32
    iget-object v5, v0, Lׅ/sp0;->o:Landroid/graphics/Paint;

    .line 33
    .line 34
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 35
    .line 36
    .line 37
    iget-object v4, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 38
    .line 39
    iget v4, v4, Lׅ/rp0;->у:F

    .line 40
    .line 41
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5}, Landroid/graphics/Paint;->getAlpha()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    iget-object v6, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 49
    .line 50
    iget v6, v6, Lׅ/rp0;->К:I

    .line 51
    .line 52
    ushr-int/lit8 v7, v6, 0x7

    .line 53
    .line 54
    add-int/2addr v6, v7

    .line 55
    mul-int v6, v6, v4

    .line 56
    .line 57
    ushr-int/lit8 v6, v6, 0x8

    .line 58
    .line 59
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 60
    .line 61
    .line 62
    iget-boolean v6, v0, Lׅ/sp0;->y:Z

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    iget-object v8, v0, Lׅ/sp0;->H:Landroid/graphics/Path;

    .line 66
    .line 67
    if-eqz v6, :cond_6

    .line 68
    .line 69
    invoke-virtual {v0}, Lׅ/sp0;->X()Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    const/4 v9, 0x0

    .line 74
    const/high16 v10, 0x40000000    # 2.0f

    .line 75
    .line 76
    if-eqz v6, :cond_0

    .line 77
    .line 78
    invoke-virtual {v5}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    div-float/2addr v6, v10

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    const/4 v6, 0x0

    .line 85
    :goto_0
    neg-float v6, v6

    .line 86
    iget-object v11, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 87
    .line 88
    iget-object v11, v11, Lׅ/rp0;->В:Lׅ/at1;

    .line 89
    .line 90
    invoke-virtual {v11}, Lׅ/at1;->х()Lׅ/at1;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    iget-object v13, v11, Lׅ/at1;->х:Lׅ/yo;

    .line 95
    .line 96
    instance-of v14, v13, Lׅ/rb1;

    .line 97
    .line 98
    if-eqz v14, :cond_1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    new-instance v14, Lׅ/c3;

    .line 102
    .line 103
    invoke-direct {v14, v6, v13}, Lׅ/c3;-><init>(FLׅ/yo;)V

    .line 104
    .line 105
    .line 106
    move-object v13, v14

    .line 107
    :goto_1
    iput-object v13, v12, Lׅ/at1;->х:Lׅ/yo;

    .line 108
    .line 109
    iget-object v13, v11, Lׅ/at1;->Х:Lׅ/yo;

    .line 110
    .line 111
    instance-of v14, v13, Lׅ/rb1;

    .line 112
    .line 113
    if-eqz v14, :cond_2

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_2
    new-instance v14, Lׅ/c3;

    .line 117
    .line 118
    invoke-direct {v14, v6, v13}, Lׅ/c3;-><init>(FLׅ/yo;)V

    .line 119
    .line 120
    .line 121
    move-object v13, v14

    .line 122
    :goto_2
    iput-object v13, v12, Lׅ/at1;->Х:Lׅ/yo;

    .line 123
    .line 124
    iget-object v13, v11, Lׅ/at1;->x:Lׅ/yo;

    .line 125
    .line 126
    instance-of v14, v13, Lׅ/rb1;

    .line 127
    .line 128
    if-eqz v14, :cond_3

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_3
    new-instance v14, Lׅ/c3;

    .line 132
    .line 133
    invoke-direct {v14, v6, v13}, Lׅ/c3;-><init>(FLׅ/yo;)V

    .line 134
    .line 135
    .line 136
    move-object v13, v14

    .line 137
    :goto_3
    iput-object v13, v12, Lׅ/at1;->x:Lׅ/yo;

    .line 138
    .line 139
    iget-object v11, v11, Lׅ/at1;->X:Lׅ/yo;

    .line 140
    .line 141
    instance-of v13, v11, Lׅ/rb1;

    .line 142
    .line 143
    if-eqz v13, :cond_4

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_4
    new-instance v13, Lׅ/c3;

    .line 147
    .line 148
    invoke-direct {v13, v6, v11}, Lׅ/c3;-><init>(FLׅ/yo;)V

    .line 149
    .line 150
    .line 151
    move-object v11, v13

    .line 152
    :goto_4
    iput-object v11, v12, Lׅ/at1;->X:Lׅ/yo;

    .line 153
    .line 154
    invoke-virtual {v12}, Lׅ/at1;->В()Lׅ/at1;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    iput-object v14, v0, Lׅ/sp0;->O:Lׅ/at1;

    .line 159
    .line 160
    iget-object v6, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 161
    .line 162
    iget v15, v6, Lׅ/rp0;->y:F

    .line 163
    .line 164
    invoke-virtual {v0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    iget-object v11, v0, Lׅ/sp0;->р:Landroid/graphics/RectF;

    .line 169
    .line 170
    invoke-virtual {v11, v6}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0}, Lׅ/sp0;->X()Z

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    if-eqz v6, :cond_5

    .line 178
    .line 179
    invoke-virtual {v5}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    div-float v9, v6, v10

    .line 184
    .line 185
    :cond_5
    invoke-virtual {v11, v9, v9}, Landroid/graphics/RectF;->inset(FF)V

    .line 186
    .line 187
    .line 188
    iget-object v6, v0, Lׅ/sp0;->Р:Landroid/graphics/Path;

    .line 189
    .line 190
    const/16 v17, 0x0

    .line 191
    .line 192
    iget-object v13, v0, Lׅ/sp0;->c:Lׅ/ct1;

    .line 193
    .line 194
    move-object/from16 v18, v6

    .line 195
    .line 196
    move-object/from16 v16, v11

    .line 197
    .line 198
    invoke-virtual/range {v13 .. v18}, Lׅ/ct1;->В(Lׅ/at1;FLandroid/graphics/RectF;Lׅ/ul0;Landroid/graphics/Path;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-virtual {v0, v6, v8}, Lׅ/sp0;->B(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 206
    .line 207
    .line 208
    iput-boolean v7, v0, Lׅ/sp0;->y:Z

    .line 209
    .line 210
    :cond_6
    iget-object v6, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 211
    .line 212
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    iget v6, v6, Lׅ/rp0;->H:I

    .line 216
    .line 217
    if-lez v6, :cond_9

    .line 218
    .line 219
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 220
    .line 221
    iget-object v9, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 222
    .line 223
    iget-object v9, v9, Lׅ/rp0;->В:Lׅ/at1;

    .line 224
    .line 225
    invoke-virtual {v0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 226
    .line 227
    .line 228
    move-result-object v10

    .line 229
    invoke-virtual {v9, v10}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    .line 230
    .line 231
    .line 232
    move-result v9

    .line 233
    if-nez v9, :cond_9

    .line 234
    .line 235
    invoke-virtual {v8}, Landroid/graphics/Path;->isConvex()Z

    .line 236
    .line 237
    .line 238
    move-result v9

    .line 239
    if-nez v9, :cond_9

    .line 240
    .line 241
    const/16 v9, 0x1d

    .line 242
    .line 243
    if-ge v6, v9, :cond_9

    .line 244
    .line 245
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 246
    .line 247
    .line 248
    iget-object v6, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 249
    .line 250
    iget v6, v6, Lׅ/rp0;->Р:I

    .line 251
    .line 252
    int-to-double v9, v6

    .line 253
    int-to-double v6, v7

    .line 254
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 255
    .line 256
    .line 257
    move-result-wide v11

    .line 258
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 259
    .line 260
    .line 261
    move-result-wide v11

    .line 262
    mul-double v11, v11, v9

    .line 263
    .line 264
    double-to-int v9, v11

    .line 265
    iget-object v10, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 266
    .line 267
    iget v10, v10, Lׅ/rp0;->Р:I

    .line 268
    .line 269
    int-to-double v10, v10

    .line 270
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 271
    .line 272
    .line 273
    move-result-wide v6

    .line 274
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 275
    .line 276
    .line 277
    move-result-wide v6

    .line 278
    mul-double v6, v6, v10

    .line 279
    .line 280
    double-to-int v6, v6

    .line 281
    int-to-float v7, v9

    .line 282
    int-to-float v6, v6

    .line 283
    invoke-virtual {v1, v7, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 284
    .line 285
    .line 286
    iget-boolean v6, v0, Lׅ/sp0;->d:Z

    .line 287
    .line 288
    if-nez v6, :cond_7

    .line 289
    .line 290
    invoke-virtual/range {p0 .. p1}, Lׅ/sp0;->A(Landroid/graphics/Canvas;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_5

    .line 297
    .line 298
    :cond_7
    iget-object v6, v0, Lׅ/sp0;->b:Landroid/graphics/RectF;

    .line 299
    .line 300
    invoke-virtual {v6}, Landroid/graphics/RectF;->width()F

    .line 301
    .line 302
    .line 303
    move-result v7

    .line 304
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 305
    .line 306
    .line 307
    move-result-object v9

    .line 308
    invoke-virtual {v9}, Landroid/graphics/Rect;->width()I

    .line 309
    .line 310
    .line 311
    move-result v9

    .line 312
    int-to-float v9, v9

    .line 313
    sub-float/2addr v7, v9

    .line 314
    float-to-int v7, v7

    .line 315
    invoke-virtual {v6}, Landroid/graphics/RectF;->height()F

    .line 316
    .line 317
    .line 318
    move-result v9

    .line 319
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 320
    .line 321
    .line 322
    move-result-object v10

    .line 323
    invoke-virtual {v10}, Landroid/graphics/Rect;->height()I

    .line 324
    .line 325
    .line 326
    move-result v10

    .line 327
    int-to-float v10, v10

    .line 328
    sub-float/2addr v9, v10

    .line 329
    float-to-int v9, v9

    .line 330
    if-ltz v7, :cond_8

    .line 331
    .line 332
    if-ltz v9, :cond_8

    .line 333
    .line 334
    invoke-virtual {v6}, Landroid/graphics/RectF;->width()F

    .line 335
    .line 336
    .line 337
    move-result v10

    .line 338
    float-to-int v10, v10

    .line 339
    iget-object v11, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 340
    .line 341
    iget v11, v11, Lׅ/rp0;->H:I

    .line 342
    .line 343
    mul-int/lit8 v11, v11, 0x2

    .line 344
    .line 345
    add-int/2addr v11, v10

    .line 346
    add-int/2addr v11, v7

    .line 347
    invoke-virtual {v6}, Landroid/graphics/RectF;->height()F

    .line 348
    .line 349
    .line 350
    move-result v6

    .line 351
    float-to-int v6, v6

    .line 352
    iget-object v10, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 353
    .line 354
    iget v10, v10, Lׅ/rp0;->H:I

    .line 355
    .line 356
    mul-int/lit8 v10, v10, 0x2

    .line 357
    .line 358
    add-int/2addr v10, v6

    .line 359
    add-int/2addr v10, v9

    .line 360
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 361
    .line 362
    invoke-static {v11, v10, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 363
    .line 364
    .line 365
    move-result-object v6

    .line 366
    new-instance v10, Landroid/graphics/Canvas;

    .line 367
    .line 368
    invoke-direct {v10, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 372
    .line 373
    .line 374
    move-result-object v11

    .line 375
    iget v11, v11, Landroid/graphics/Rect;->left:I

    .line 376
    .line 377
    iget-object v12, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 378
    .line 379
    iget v12, v12, Lׅ/rp0;->H:I

    .line 380
    .line 381
    sub-int/2addr v11, v12

    .line 382
    sub-int/2addr v11, v7

    .line 383
    int-to-float v7, v11

    .line 384
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 385
    .line 386
    .line 387
    move-result-object v11

    .line 388
    iget v11, v11, Landroid/graphics/Rect;->top:I

    .line 389
    .line 390
    iget-object v12, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 391
    .line 392
    iget v12, v12, Lׅ/rp0;->H:I

    .line 393
    .line 394
    sub-int/2addr v11, v12

    .line 395
    sub-int/2addr v11, v9

    .line 396
    int-to-float v9, v11

    .line 397
    neg-float v11, v7

    .line 398
    neg-float v12, v9

    .line 399
    invoke-virtual {v10, v11, v12}, Landroid/graphics/Canvas;->translate(FF)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0, v10}, Lׅ/sp0;->A(Landroid/graphics/Canvas;)V

    .line 403
    .line 404
    .line 405
    const/4 v10, 0x0

    .line 406
    invoke-virtual {v1, v6, v7, v9, v10}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 413
    .line 414
    .line 415
    goto :goto_5

    .line 416
    :cond_8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 417
    .line 418
    const-string v2, "Invalid shadow bounds. Check that the treatments result in a valid path."

    .line 419
    .line 420
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    throw v1

    .line 424
    :cond_9
    :goto_5
    iget-object v6, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 425
    .line 426
    iget-object v7, v6, Lׅ/rp0;->P:Landroid/graphics/Paint$Style;

    .line 427
    .line 428
    sget-object v9, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 429
    .line 430
    if-eq v7, v9, :cond_a

    .line 431
    .line 432
    sget-object v9, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 433
    .line 434
    if-ne v7, v9, :cond_c

    .line 435
    .line 436
    :cond_a
    iget-object v6, v6, Lׅ/rp0;->В:Lׅ/at1;

    .line 437
    .line 438
    invoke-virtual {v0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 439
    .line 440
    .line 441
    move-result-object v7

    .line 442
    invoke-virtual {v6, v7}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    .line 443
    .line 444
    .line 445
    move-result v9

    .line 446
    if-eqz v9, :cond_b

    .line 447
    .line 448
    iget-object v6, v6, Lׅ/at1;->Х:Lׅ/yo;

    .line 449
    .line 450
    invoke-interface {v6, v7}, Lׅ/yo;->В(Landroid/graphics/RectF;)F

    .line 451
    .line 452
    .line 453
    move-result v6

    .line 454
    iget-object v8, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 455
    .line 456
    iget v8, v8, Lׅ/rp0;->y:F

    .line 457
    .line 458
    mul-float v6, v6, v8

    .line 459
    .line 460
    invoke-virtual {v1, v7, v6, v6, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 461
    .line 462
    .line 463
    goto :goto_6

    .line 464
    :cond_b
    invoke-virtual {v1, v8, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 465
    .line 466
    .line 467
    :cond_c
    :goto_6
    invoke-virtual {v0}, Lׅ/sp0;->X()Z

    .line 468
    .line 469
    .line 470
    move-result v6

    .line 471
    if-eqz v6, :cond_d

    .line 472
    .line 473
    invoke-virtual/range {p0 .. p1}, Lׅ/sp0;->х(Landroid/graphics/Canvas;)V

    .line 474
    .line 475
    .line 476
    :cond_d
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 480
    .line 481
    .line 482
    return-void
.end method

.method public final getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public final getOutline(Landroid/graphics/Outline;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/rp0;->В:Lׅ/at1;

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/rp0;->В:Lׅ/at1;

    .line 23
    .line 24
    iget-object v0, v0, Lׅ/at1;->х:Lׅ/yo;

    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Lׅ/yo;->В(Landroid/graphics/RectF;)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v1, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 35
    .line 36
    iget v1, v1, Lׅ/rp0;->y:F

    .line 37
    .line 38
    mul-float v0, v0, v1

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Outline;->setRoundRect(Landroid/graphics/Rect;F)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    invoke-virtual {p0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lׅ/sp0;->H:Landroid/graphics/Path;

    .line 53
    .line 54
    invoke-virtual {p0, v0, v1}, Lׅ/sp0;->B(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/graphics/Path;->isConvex()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_2

    .line 62
    .line 63
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 64
    .line 65
    const/16 v2, 0x1d

    .line 66
    .line 67
    if-lt v0, v2, :cond_1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    return-void

    .line 71
    :cond_2
    :goto_0
    :try_start_0
    invoke-virtual {p1, v1}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    :catch_0
    return-void
.end method

.method public final getPadding(Landroid/graphics/Rect;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rp0;->X:Landroid/graphics/Rect;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final getTransparentRegion()Landroid/graphics/Region;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/sp0;->p:Landroid/graphics/Region;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/graphics/Region;->set(Landroid/graphics/Rect;)Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v2, p0, Lׅ/sp0;->H:Landroid/graphics/Path;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v2}, Lׅ/sp0;->B(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lׅ/sp0;->О:Landroid/graphics/Region;

    .line 20
    .line 21
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 22
    .line 23
    .line 24
    sget-object v2, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 27
    .line 28
    .line 29
    return-object v1
.end method

.method public final invalidateSelf()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/sp0;->y:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final isStateful()Z
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/rp0;->х:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 25
    .line 26
    iget-object v0, v0, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 37
    .line 38
    iget-object v0, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v0, 0x0

    .line 50
    return v0

    .line 51
    :cond_3
    :goto_0
    const/4 v0, 0x1

    .line 52
    return v0
.end method

.method public final mutate()Landroid/graphics/drawable/Drawable;
    .locals 4

    .line 1
    new-instance v0, Lׅ/rp0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 4
    .line 5
    invoke-direct {v0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    iput-object v2, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    iput-object v2, v0, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 12
    .line 13
    iput-object v2, v0, Lׅ/rp0;->х:Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 16
    .line 17
    iput-object v3, v0, Lׅ/rp0;->Х:Landroid/graphics/PorterDuff$Mode;

    .line 18
    .line 19
    iput-object v2, v0, Lׅ/rp0;->X:Landroid/graphics/Rect;

    .line 20
    .line 21
    const/high16 v2, 0x3f800000    # 1.0f

    .line 22
    .line 23
    iput v2, v0, Lׅ/rp0;->x:F

    .line 24
    .line 25
    iput v2, v0, Lׅ/rp0;->y:F

    .line 26
    .line 27
    const/16 v2, 0xff

    .line 28
    .line 29
    iput v2, v0, Lׅ/rp0;->К:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    iput v2, v0, Lׅ/rp0;->K:F

    .line 33
    .line 34
    iput v2, v0, Lׅ/rp0;->Н:F

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    iput v2, v0, Lׅ/rp0;->H:I

    .line 38
    .line 39
    iput v2, v0, Lׅ/rp0;->Р:I

    .line 40
    .line 41
    sget-object v2, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 42
    .line 43
    iput-object v2, v0, Lׅ/rp0;->P:Landroid/graphics/Paint$Style;

    .line 44
    .line 45
    iget-object v2, v1, Lׅ/rp0;->В:Lׅ/at1;

    .line 46
    .line 47
    iput-object v2, v0, Lׅ/rp0;->В:Lׅ/at1;

    .line 48
    .line 49
    iget-object v2, v1, Lׅ/rp0;->B:Lׅ/ay;

    .line 50
    .line 51
    iput-object v2, v0, Lׅ/rp0;->B:Lׅ/ay;

    .line 52
    .line 53
    iget v2, v1, Lׅ/rp0;->у:F

    .line 54
    .line 55
    iput v2, v0, Lׅ/rp0;->у:F

    .line 56
    .line 57
    iget-object v2, v1, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 58
    .line 59
    iput-object v2, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 60
    .line 61
    iget-object v2, v1, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 62
    .line 63
    iput-object v2, v0, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 64
    .line 65
    iget-object v2, v1, Lׅ/rp0;->Х:Landroid/graphics/PorterDuff$Mode;

    .line 66
    .line 67
    iput-object v2, v0, Lׅ/rp0;->Х:Landroid/graphics/PorterDuff$Mode;

    .line 68
    .line 69
    iget-object v2, v1, Lׅ/rp0;->х:Landroid/content/res/ColorStateList;

    .line 70
    .line 71
    iput-object v2, v0, Lׅ/rp0;->х:Landroid/content/res/ColorStateList;

    .line 72
    .line 73
    iget v2, v1, Lׅ/rp0;->К:I

    .line 74
    .line 75
    iput v2, v0, Lׅ/rp0;->К:I

    .line 76
    .line 77
    iget v2, v1, Lׅ/rp0;->x:F

    .line 78
    .line 79
    iput v2, v0, Lׅ/rp0;->x:F

    .line 80
    .line 81
    iget v2, v1, Lׅ/rp0;->Р:I

    .line 82
    .line 83
    iput v2, v0, Lׅ/rp0;->Р:I

    .line 84
    .line 85
    iget v2, v1, Lׅ/rp0;->y:F

    .line 86
    .line 87
    iput v2, v0, Lׅ/rp0;->y:F

    .line 88
    .line 89
    iget v2, v1, Lׅ/rp0;->K:F

    .line 90
    .line 91
    iput v2, v0, Lׅ/rp0;->K:F

    .line 92
    .line 93
    iget v2, v1, Lׅ/rp0;->Н:F

    .line 94
    .line 95
    iput v2, v0, Lׅ/rp0;->Н:F

    .line 96
    .line 97
    iget v2, v1, Lׅ/rp0;->H:I

    .line 98
    .line 99
    iput v2, v0, Lׅ/rp0;->H:I

    .line 100
    .line 101
    iget-object v2, v1, Lׅ/rp0;->P:Landroid/graphics/Paint$Style;

    .line 102
    .line 103
    iput-object v2, v0, Lׅ/rp0;->P:Landroid/graphics/Paint$Style;

    .line 104
    .line 105
    iget-object v2, v1, Lׅ/rp0;->X:Landroid/graphics/Rect;

    .line 106
    .line 107
    if-eqz v2, :cond_0

    .line 108
    .line 109
    new-instance v2, Landroid/graphics/Rect;

    .line 110
    .line 111
    iget-object v1, v1, Lׅ/rp0;->X:Landroid/graphics/Rect;

    .line 112
    .line 113
    invoke-direct {v2, v1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 114
    .line 115
    .line 116
    iput-object v2, v0, Lׅ/rp0;->X:Landroid/graphics/Rect;

    .line 117
    .line 118
    :cond_0
    iput-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 119
    .line 120
    return-object p0
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/sp0;->y:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onStateChange([I)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lׅ/sp0;->K([I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Lׅ/sp0;->Н()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    :goto_1
    if-eqz p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/sp0;->invalidateSelf()V

    .line 20
    .line 21
    .line 22
    :cond_2
    return p1
.end method

.method public final setAlpha(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/rp0;->К:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput p1, v0, Lׅ/rp0;->К:I

    .line 8
    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setTint(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lׅ/sp0;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/rp0;->х:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/sp0;->Н()Z

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/rp0;->Х:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, Lׅ/rp0;->Х:Landroid/graphics/PorterDuff$Mode;

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/sp0;->Н()Z

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final x(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    new-instance v1, Lׅ/ay;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lׅ/ay;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v1, v0, Lׅ/rp0;->B:Lׅ/ay;

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/sp0;->H()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final y(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/rp0;->Н:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput p1, v0, Lׅ/rp0;->Н:F

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/sp0;->H()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final А(I)I
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/rp0;->Н:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    add-float/2addr v1, v2

    .line 7
    iget v3, v0, Lׅ/rp0;->K:F

    .line 8
    .line 9
    add-float/2addr v1, v3

    .line 10
    iget-object v0, v0, Lׅ/rp0;->B:Lׅ/ay;

    .line 11
    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    iget-boolean v3, v0, Lׅ/ay;->В:Z

    .line 15
    .line 16
    if-eqz v3, :cond_3

    .line 17
    .line 18
    const/16 v3, 0xff

    .line 19
    .line 20
    invoke-static {p1, v3}, Lׅ/pm;->x(II)I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    iget v5, v0, Lׅ/ay;->A:I

    .line 25
    .line 26
    if-ne v4, v5, :cond_3

    .line 27
    .line 28
    iget v4, v0, Lׅ/ay;->х:F

    .line 29
    .line 30
    cmpg-float v5, v4, v2

    .line 31
    .line 32
    if-lez v5, :cond_1

    .line 33
    .line 34
    cmpg-float v5, v1, v2

    .line 35
    .line 36
    if-gtz v5, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    div-float/2addr v1, v4

    .line 40
    float-to-double v4, v1

    .line 41
    invoke-static {v4, v5}, Ljava/lang/Math;->log1p(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    double-to-float v1, v4

    .line 46
    const/high16 v4, 0x40900000    # 4.5f

    .line 47
    .line 48
    mul-float v1, v1, v4

    .line 49
    .line 50
    const/high16 v4, 0x40000000    # 2.0f

    .line 51
    .line 52
    add-float/2addr v1, v4

    .line 53
    const/high16 v4, 0x42c80000    # 100.0f

    .line 54
    .line 55
    div-float/2addr v1, v4

    .line 56
    const/high16 v4, 0x3f800000    # 1.0f

    .line 57
    .line 58
    invoke-static {v1, v4}, Ljava/lang/Math;->min(FF)F

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 64
    :goto_1
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    invoke-static {p1, v3}, Lׅ/pm;->x(II)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iget v3, v0, Lׅ/ay;->B:I

    .line 73
    .line 74
    invoke-static {p1, v3, v1}, Lׅ/tt0;->b(IIF)I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    cmpl-float v1, v1, v2

    .line 79
    .line 80
    if-lez v1, :cond_2

    .line 81
    .line 82
    iget v0, v0, Lׅ/ay;->А:I

    .line 83
    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    sget v1, Lׅ/ay;->Х:I

    .line 87
    .line 88
    invoke-static {v0, v1}, Lׅ/pm;->x(II)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-static {v0, p1}, Lׅ/pm;->Х(II)I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    :cond_2
    invoke-static {p1, v4}, Lׅ/pm;->x(II)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    :cond_3
    return p1
.end method

.method public final В(Lׅ/at1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/rp0;->В:Lׅ/at1;

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/sp0;->invalidateSelf()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final К()V
    .locals 2

    .line 1
    const v0, -0xbbbbbc

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lׅ/sp0;->C:Lׅ/zs1;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Lׅ/zs1;->В(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final Н()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/sp0;->с:Landroid/graphics/PorterDuffColorFilter;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sp0;->a:Landroid/graphics/PorterDuffColorFilter;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 6
    .line 7
    iget-object v3, v2, Lׅ/rp0;->х:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    iget-object v2, v2, Lׅ/rp0;->Х:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-eqz v3, :cond_1

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-virtual {v3, v5, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {p0, v3}, Lׅ/sp0;->А(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    new-instance v5, Landroid/graphics/PorterDuffColorFilter;

    .line 31
    .line 32
    invoke-direct {v5, v3, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    iget-object v2, p0, Lׅ/sp0;->о:Landroid/graphics/Paint;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {p0, v2}, Lׅ/sp0;->А(I)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eq v3, v2, :cond_2

    .line 47
    .line 48
    new-instance v5, Landroid/graphics/PorterDuffColorFilter;

    .line 49
    .line 50
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 51
    .line 52
    invoke-direct {v5, v3, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const/4 v5, 0x0

    .line 57
    :goto_1
    iput-object v5, p0, Lׅ/sp0;->с:Landroid/graphics/PorterDuffColorFilter;

    .line 58
    .line 59
    iget-object v2, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    const/4 v2, 0x0

    .line 65
    iput-object v2, p0, Lׅ/sp0;->a:Landroid/graphics/PorterDuffColorFilter;

    .line 66
    .line 67
    iget-object v2, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lׅ/sp0;->с:Landroid/graphics/PorterDuffColorFilter;

    .line 73
    .line 74
    invoke-static {v0, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    iget-object v0, p0, Lׅ/sp0;->a:Landroid/graphics/PorterDuffColorFilter;

    .line 81
    .line 82
    invoke-static {v1, v0}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_3

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_3
    const/4 v0, 0x0

    .line 90
    return v0

    .line 91
    :cond_4
    :goto_2
    return v4
.end method

.method public final Х()Landroid/graphics/RectF;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/sp0;->P:Landroid/graphics/RectF;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    return-object v1
.end method

.method public final у(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, Lׅ/rp0;->А:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lׅ/sp0;->onStateChange([I)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public х(Landroid/graphics/Canvas;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/sp0;->O:Lׅ/at1;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lׅ/sp0;->р:Landroid/graphics/RectF;

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/sp0;->X()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v3, p0, Lׅ/sp0;->o:Landroid/graphics/Paint;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v3}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/high16 v4, 0x40000000    # 2.0f

    .line 25
    .line 26
    div-float/2addr v1, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    :goto_0
    invoke-virtual {v2, v1, v1}, Landroid/graphics/RectF;->inset(FF)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v2}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    iget-object v0, v0, Lׅ/at1;->Х:Lׅ/yo;

    .line 39
    .line 40
    invoke-interface {v0, v2}, Lׅ/yo;->В(Landroid/graphics/RectF;)F

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v1, p0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 45
    .line 46
    iget v1, v1, Lׅ/rp0;->y:F

    .line 47
    .line 48
    mul-float v0, v0, v1

    .line 49
    .line 50
    invoke-virtual {p1, v2, v0, v0, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iget-object v0, p0, Lׅ/sp0;->Р:Landroid/graphics/Path;

    .line 55
    .line 56
    invoke-virtual {p1, v0, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
