.class public LBf/g;
.super Landroid/graphics/drawable/Drawable;
.source "MusicApp"

# interfaces
.implements LBf/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBf/g$b;
    }
.end annotation


# static fields
.field public static final Z:Landroid/graphics/Paint;


# instance fields
.field public final H:Landroid/graphics/Paint;

.field public final L:Landroid/graphics/Paint;

.field public final M:LAf/a;

.field public final Q:LBf/g$a;

.field public final T:LBf/k;

.field public U:Landroid/graphics/PorterDuffColorFilter;

.field public V:Landroid/graphics/PorterDuffColorFilter;

.field public W:I

.field public final X:Landroid/graphics/RectF;

.field public Y:Z

.field public a:LBf/g$b;

.field public final b:[LBf/m$g;

.field public final c:[LBf/m$g;

.field public final d:Ljava/util/BitSet;

.field public e:Z

.field public final f:Landroid/graphics/Matrix;

.field public final g:Landroid/graphics/Path;

.field public final h:Landroid/graphics/Path;

.field public final j:Landroid/graphics/RectF;

.field public final k:Landroid/graphics/RectF;

.field public final l:Landroid/graphics/Region;

.field public final x:Landroid/graphics/Region;

.field public y:LBf/j;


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
    sput-object v0, LBf/g;->Z:Landroid/graphics/Paint;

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
    .locals 1

    .line 1
    new-instance v0, LBf/j;

    invoke-direct {v0}, LBf/j;-><init>()V

    invoke-direct {p0, v0}, LBf/g;-><init>(LBf/j;)V

    return-void
.end method

.method public constructor <init>(LBf/g$b;)V
    .locals 5

    .line 4
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    const/4 v0, 0x4

    .line 5
    new-array v1, v0, [LBf/m$g;

    iput-object v1, p0, LBf/g;->b:[LBf/m$g;

    .line 6
    new-array v0, v0, [LBf/m$g;

    iput-object v0, p0, LBf/g;->c:[LBf/m$g;

    .line 7
    new-instance v0, Ljava/util/BitSet;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Ljava/util/BitSet;-><init>(I)V

    iput-object v0, p0, LBf/g;->d:Ljava/util/BitSet;

    .line 8
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, LBf/g;->f:Landroid/graphics/Matrix;

    .line 9
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LBf/g;->g:Landroid/graphics/Path;

    .line 10
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LBf/g;->h:Landroid/graphics/Path;

    .line 11
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LBf/g;->j:Landroid/graphics/RectF;

    .line 12
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LBf/g;->k:Landroid/graphics/RectF;

    .line 13
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    iput-object v0, p0, LBf/g;->l:Landroid/graphics/Region;

    .line 14
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    iput-object v0, p0, LBf/g;->x:Landroid/graphics/Region;

    .line 15
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, LBf/g;->H:Landroid/graphics/Paint;

    .line 16
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, LBf/g;->L:Landroid/graphics/Paint;

    .line 17
    new-instance v3, LAf/a;

    invoke-direct {v3}, LAf/a;-><init>()V

    iput-object v3, p0, LBf/g;->M:LAf/a;

    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v4

    if-ne v3, v4, :cond_0

    .line 19
    sget-object v3, LBf/k$a;->a:LBf/k;

    goto :goto_0

    .line 20
    :cond_0
    new-instance v3, LBf/k;

    invoke-direct {v3}, LBf/k;-><init>()V

    :goto_0
    iput-object v3, p0, LBf/g;->T:LBf/k;

    .line 21
    new-instance v3, Landroid/graphics/RectF;

    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    iput-object v3, p0, LBf/g;->X:Landroid/graphics/RectF;

    .line 22
    iput-boolean v1, p0, LBf/g;->Y:Z

    .line 23
    iput-object p1, p0, LBf/g;->a:LBf/g$b;

    .line 24
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 25
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 26
    invoke-virtual {p0}, LBf/g;->t()Z

    .line 27
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-virtual {p0, p1}, LBf/g;->s([I)Z

    .line 28
    new-instance p1, LBf/g$a;

    invoke-direct {p1, p0}, LBf/g$a;-><init>(LBf/g;)V

    iput-object p1, p0, LBf/g;->Q:LBf/g$a;

    return-void
.end method

.method public constructor <init>(LBf/j;)V
    .locals 1

    .line 3
    new-instance v0, LBf/g$b;

    invoke-direct {v0, p1}, LBf/g$b;-><init>(LBf/j;)V

    invoke-direct {p0, v0}, LBf/g;-><init>(LBf/g$b;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 2
    invoke-static {p1, p2, p3, p4}, LBf/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;II)LBf/j$a;

    move-result-object p1

    invoke-virtual {p1}, LBf/j$a;->a()LBf/j;

    move-result-object p1

    invoke-direct {p0, p1}, LBf/g;-><init>(LBf/j;)V

    return-void
.end method


# virtual methods
.method public final b(Landroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 7

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v2, v0, LBf/g$b;->a:LBf/j;

    .line 4
    .line 5
    iget v3, v0, LBf/g$b;->i:F

    .line 6
    .line 7
    iget-object v5, p0, LBf/g;->Q:LBf/g$a;

    .line 8
    .line 9
    iget-object v1, p0, LBf/g;->T:LBf/k;

    .line 10
    .line 11
    move-object v4, p1

    .line 12
    move-object v6, p2

    .line 13
    invoke-virtual/range {v1 .. v6}, LBf/k;->a(LBf/j;FLandroid/graphics/RectF;LBf/g$a;Landroid/graphics/Path;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LBf/g;->a:LBf/g$b;

    .line 17
    .line 18
    iget p1, p1, LBf/g$b;->h:F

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
    iget-object p1, p0, LBf/g;->f:Landroid/graphics/Matrix;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, LBf/g;->a:LBf/g$b;

    .line 32
    .line 33
    iget p2, p2, LBf/g$b;->h:F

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
    iget-object p0, p0, LBf/g;->X:Landroid/graphics/RectF;

    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    invoke-virtual {v6, p0, p1}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final c(I)I
    .locals 2

    .line 1
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v0, p0, LBf/g$b;->m:F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    add-float/2addr v0, v1

    .line 7
    iget v1, p0, LBf/g$b;->l:F

    .line 8
    .line 9
    add-float/2addr v0, v1

    .line 10
    iget-object p0, p0, LBf/g$b;->b:Lof/a;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v0, p1}, Lof/a;->a(FI)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_0
    return p1
.end method

.method public final d(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v0, p0, LBf/g;->d:Ljava/util/BitSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/BitSet;->cardinality()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 7
    .line 8
    iget v0, v0, LBf/g$b;->p:I

    .line 9
    .line 10
    iget-object v1, p0, LBf/g;->g:Landroid/graphics/Path;

    .line 11
    .line 12
    iget-object v2, p0, LBf/g;->M:LAf/a;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, v2, LAf/a;->a:Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    const/4 v3, 0x4

    .line 23
    if-ge v0, v3, :cond_1

    .line 24
    .line 25
    iget-object v3, p0, LBf/g;->b:[LBf/m$g;

    .line 26
    .line 27
    aget-object v3, v3, v0

    .line 28
    .line 29
    iget-object v4, p0, LBf/g;->a:LBf/g$b;

    .line 30
    .line 31
    iget v4, v4, LBf/g$b;->o:I

    .line 32
    .line 33
    sget-object v5, LBf/m$g;->b:Landroid/graphics/Matrix;

    .line 34
    .line 35
    invoke-virtual {v3, v5, v2, v4, p1}, LBf/m$g;->a(Landroid/graphics/Matrix;LAf/a;ILandroid/graphics/Canvas;)V

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, LBf/g;->c:[LBf/m$g;

    .line 39
    .line 40
    aget-object v3, v3, v0

    .line 41
    .line 42
    iget-object v4, p0, LBf/g;->a:LBf/g$b;

    .line 43
    .line 44
    iget v4, v4, LBf/g$b;->o:I

    .line 45
    .line 46
    invoke-virtual {v3, v5, v2, v4, p1}, LBf/m$g;->a(Landroid/graphics/Matrix;LAf/a;ILandroid/graphics/Canvas;)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-boolean v0, p0, LBf/g;->Y:Z

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 57
    .line 58
    iget v2, v0, LBf/g$b;->p:I

    .line 59
    .line 60
    int-to-double v2, v2

    .line 61
    iget v0, v0, LBf/g$b;->q:I

    .line 62
    .line 63
    int-to-double v4, v0

    .line 64
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 69
    .line 70
    .line 71
    move-result-wide v4

    .line 72
    mul-double/2addr v4, v2

    .line 73
    double-to-int v0, v4

    .line 74
    invoke-virtual {p0}, LBf/g;->h()I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    neg-int v2, v0

    .line 79
    int-to-float v2, v2

    .line 80
    neg-int v3, p0

    .line 81
    int-to-float v3, v3

    .line 82
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 83
    .line 84
    .line 85
    sget-object v2, LBf/g;->Z:Landroid/graphics/Paint;

    .line 86
    .line 87
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    int-to-float v0, v0

    .line 91
    int-to-float p0, p0

    .line 92
    invoke-virtual {p1, v0, p0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 93
    .line 94
    .line 95
    :cond_2
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LBf/g;->H:Landroid/graphics/Paint;

    .line 6
    .line 7
    iget-object v3, v0, LBf/g;->U:Landroid/graphics/PorterDuffColorFilter;

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/graphics/Paint;->getAlpha()I

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    iget-object v3, v0, LBf/g;->a:LBf/g$b;

    .line 17
    .line 18
    iget v3, v3, LBf/g$b;->k:I

    .line 19
    .line 20
    ushr-int/lit8 v4, v3, 0x7

    .line 21
    .line 22
    add-int/2addr v3, v4

    .line 23
    mul-int/2addr v3, v6

    .line 24
    ushr-int/lit8 v3, v3, 0x8

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 27
    .line 28
    .line 29
    iget-object v7, v0, LBf/g;->L:Landroid/graphics/Paint;

    .line 30
    .line 31
    iget-object v3, v0, LBf/g;->V:Landroid/graphics/PorterDuffColorFilter;

    .line 32
    .line 33
    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 34
    .line 35
    .line 36
    iget-object v3, v0, LBf/g;->a:LBf/g$b;

    .line 37
    .line 38
    iget v3, v3, LBf/g$b;->j:F

    .line 39
    .line 40
    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v7}, Landroid/graphics/Paint;->getAlpha()I

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    iget-object v3, v0, LBf/g;->a:LBf/g$b;

    .line 48
    .line 49
    iget v3, v3, LBf/g$b;->k:I

    .line 50
    .line 51
    ushr-int/lit8 v4, v3, 0x7

    .line 52
    .line 53
    add-int/2addr v3, v4

    .line 54
    mul-int/2addr v3, v8

    .line 55
    ushr-int/lit8 v3, v3, 0x8

    .line 56
    .line 57
    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 58
    .line 59
    .line 60
    iget-boolean v3, v0, LBf/g;->e:Z

    .line 61
    .line 62
    move v4, v3

    .line 63
    iget-object v3, v0, LBf/g;->g:Landroid/graphics/Path;

    .line 64
    .line 65
    if-eqz v4, :cond_6

    .line 66
    .line 67
    invoke-virtual {v0}, LBf/g;->j()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    const/4 v5, 0x0

    .line 72
    const/high16 v9, 0x40000000    # 2.0f

    .line 73
    .line 74
    if-eqz v4, :cond_0

    .line 75
    .line 76
    invoke-virtual {v7}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    div-float/2addr v4, v9

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    move v4, v5

    .line 83
    :goto_0
    neg-float v4, v4

    .line 84
    iget-object v10, v0, LBf/g;->a:LBf/g$b;

    .line 85
    .line 86
    iget-object v10, v10, LBf/g$b;->a:LBf/j;

    .line 87
    .line 88
    invoke-virtual {v10}, LBf/j;->g()LBf/j$a;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    iget-object v12, v10, LBf/j;->e:LBf/c;

    .line 93
    .line 94
    instance-of v13, v12, LBf/h;

    .line 95
    .line 96
    if-eqz v13, :cond_1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    new-instance v13, LBf/b;

    .line 100
    .line 101
    invoke-direct {v13, v4, v12}, LBf/b;-><init>(FLBf/c;)V

    .line 102
    .line 103
    .line 104
    move-object v12, v13

    .line 105
    :goto_1
    iput-object v12, v11, LBf/j$a;->e:LBf/c;

    .line 106
    .line 107
    iget-object v12, v10, LBf/j;->f:LBf/c;

    .line 108
    .line 109
    instance-of v13, v12, LBf/h;

    .line 110
    .line 111
    if-eqz v13, :cond_2

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_2
    new-instance v13, LBf/b;

    .line 115
    .line 116
    invoke-direct {v13, v4, v12}, LBf/b;-><init>(FLBf/c;)V

    .line 117
    .line 118
    .line 119
    move-object v12, v13

    .line 120
    :goto_2
    iput-object v12, v11, LBf/j$a;->f:LBf/c;

    .line 121
    .line 122
    iget-object v12, v10, LBf/j;->h:LBf/c;

    .line 123
    .line 124
    instance-of v13, v12, LBf/h;

    .line 125
    .line 126
    if-eqz v13, :cond_3

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_3
    new-instance v13, LBf/b;

    .line 130
    .line 131
    invoke-direct {v13, v4, v12}, LBf/b;-><init>(FLBf/c;)V

    .line 132
    .line 133
    .line 134
    move-object v12, v13

    .line 135
    :goto_3
    iput-object v12, v11, LBf/j$a;->h:LBf/c;

    .line 136
    .line 137
    iget-object v10, v10, LBf/j;->g:LBf/c;

    .line 138
    .line 139
    instance-of v12, v10, LBf/h;

    .line 140
    .line 141
    if-eqz v12, :cond_4

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_4
    new-instance v12, LBf/b;

    .line 145
    .line 146
    invoke-direct {v12, v4, v10}, LBf/b;-><init>(FLBf/c;)V

    .line 147
    .line 148
    .line 149
    move-object v10, v12

    .line 150
    :goto_4
    iput-object v10, v11, LBf/j$a;->g:LBf/c;

    .line 151
    .line 152
    invoke-virtual {v11}, LBf/j$a;->a()LBf/j;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    iput-object v13, v0, LBf/g;->y:LBf/j;

    .line 157
    .line 158
    iget-object v4, v0, LBf/g;->a:LBf/g$b;

    .line 159
    .line 160
    iget v14, v4, LBf/g$b;->i:F

    .line 161
    .line 162
    iget-object v15, v0, LBf/g;->k:Landroid/graphics/RectF;

    .line 163
    .line 164
    invoke-virtual {v0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v15, v4}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0}, LBf/g;->j()Z

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    if-eqz v4, :cond_5

    .line 176
    .line 177
    invoke-virtual {v7}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    div-float v5, v4, v9

    .line 182
    .line 183
    :cond_5
    invoke-virtual {v15, v5, v5}, Landroid/graphics/RectF;->inset(FF)V

    .line 184
    .line 185
    .line 186
    iget-object v4, v0, LBf/g;->h:Landroid/graphics/Path;

    .line 187
    .line 188
    const/16 v16, 0x0

    .line 189
    .line 190
    iget-object v12, v0, LBf/g;->T:LBf/k;

    .line 191
    .line 192
    move-object/from16 v17, v4

    .line 193
    .line 194
    invoke-virtual/range {v12 .. v17}, LBf/k;->a(LBf/j;FLandroid/graphics/RectF;LBf/g$a;Landroid/graphics/Path;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    invoke-virtual {v0, v4, v3}, LBf/g;->b(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 202
    .line 203
    .line 204
    const/4 v4, 0x0

    .line 205
    iput-boolean v4, v0, LBf/g;->e:Z

    .line 206
    .line 207
    :cond_6
    iget-object v4, v0, LBf/g;->a:LBf/g$b;

    .line 208
    .line 209
    iget v5, v4, LBf/g$b;->n:I

    .line 210
    .line 211
    const/4 v9, 0x1

    .line 212
    if-eq v5, v9, :cond_a

    .line 213
    .line 214
    iget v9, v4, LBf/g$b;->o:I

    .line 215
    .line 216
    if-lez v9, :cond_a

    .line 217
    .line 218
    const/4 v9, 0x2

    .line 219
    if-eq v5, v9, :cond_7

    .line 220
    .line 221
    iget-object v4, v4, LBf/g$b;->a:LBf/j;

    .line 222
    .line 223
    invoke-virtual {v0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual {v4, v5}, LBf/j;->f(Landroid/graphics/RectF;)Z

    .line 228
    .line 229
    .line 230
    move-result v4

    .line 231
    if-nez v4, :cond_a

    .line 232
    .line 233
    invoke-virtual {v3}, Landroid/graphics/Path;->isConvex()Z

    .line 234
    .line 235
    .line 236
    goto/16 :goto_5

    .line 237
    .line 238
    :cond_7
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 239
    .line 240
    .line 241
    iget-object v4, v0, LBf/g;->a:LBf/g$b;

    .line 242
    .line 243
    iget v5, v4, LBf/g$b;->p:I

    .line 244
    .line 245
    int-to-double v10, v5

    .line 246
    iget v4, v4, LBf/g$b;->q:I

    .line 247
    .line 248
    int-to-double v4, v4

    .line 249
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 250
    .line 251
    .line 252
    move-result-wide v4

    .line 253
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 254
    .line 255
    .line 256
    move-result-wide v4

    .line 257
    mul-double/2addr v4, v10

    .line 258
    double-to-int v4, v4

    .line 259
    invoke-virtual {v0}, LBf/g;->h()I

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    int-to-float v4, v4

    .line 264
    int-to-float v5, v5

    .line 265
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 266
    .line 267
    .line 268
    iget-boolean v4, v0, LBf/g;->Y:Z

    .line 269
    .line 270
    if-nez v4, :cond_8

    .line 271
    .line 272
    invoke-virtual/range {p0 .. p1}, LBf/g;->d(Landroid/graphics/Canvas;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 276
    .line 277
    .line 278
    goto/16 :goto_5

    .line 279
    .line 280
    :cond_8
    iget-object v4, v0, LBf/g;->X:Landroid/graphics/RectF;

    .line 281
    .line 282
    invoke-virtual {v4}, Landroid/graphics/RectF;->width()F

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 287
    .line 288
    .line 289
    move-result-object v10

    .line 290
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 291
    .line 292
    .line 293
    move-result v10

    .line 294
    int-to-float v10, v10

    .line 295
    sub-float/2addr v5, v10

    .line 296
    float-to-int v5, v5

    .line 297
    invoke-virtual {v4}, Landroid/graphics/RectF;->height()F

    .line 298
    .line 299
    .line 300
    move-result v10

    .line 301
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    .line 306
    .line 307
    .line 308
    move-result v11

    .line 309
    int-to-float v11, v11

    .line 310
    sub-float/2addr v10, v11

    .line 311
    float-to-int v10, v10

    .line 312
    if-ltz v5, :cond_9

    .line 313
    .line 314
    if-ltz v10, :cond_9

    .line 315
    .line 316
    invoke-virtual {v4}, Landroid/graphics/RectF;->width()F

    .line 317
    .line 318
    .line 319
    move-result v11

    .line 320
    float-to-int v11, v11

    .line 321
    iget-object v12, v0, LBf/g;->a:LBf/g$b;

    .line 322
    .line 323
    iget v12, v12, LBf/g$b;->o:I

    .line 324
    .line 325
    mul-int/2addr v12, v9

    .line 326
    add-int/2addr v12, v11

    .line 327
    add-int/2addr v12, v5

    .line 328
    invoke-virtual {v4}, Landroid/graphics/RectF;->height()F

    .line 329
    .line 330
    .line 331
    move-result v4

    .line 332
    float-to-int v4, v4

    .line 333
    iget-object v11, v0, LBf/g;->a:LBf/g$b;

    .line 334
    .line 335
    iget v11, v11, LBf/g$b;->o:I

    .line 336
    .line 337
    mul-int/2addr v11, v9

    .line 338
    add-int/2addr v11, v4

    .line 339
    add-int/2addr v11, v10

    .line 340
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 341
    .line 342
    invoke-static {v12, v11, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    new-instance v9, Landroid/graphics/Canvas;

    .line 347
    .line 348
    invoke-direct {v9, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 352
    .line 353
    .line 354
    move-result-object v11

    .line 355
    iget v11, v11, Landroid/graphics/Rect;->left:I

    .line 356
    .line 357
    iget-object v12, v0, LBf/g;->a:LBf/g$b;

    .line 358
    .line 359
    iget v12, v12, LBf/g$b;->o:I

    .line 360
    .line 361
    sub-int/2addr v11, v12

    .line 362
    sub-int/2addr v11, v5

    .line 363
    int-to-float v5, v11

    .line 364
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 365
    .line 366
    .line 367
    move-result-object v11

    .line 368
    iget v11, v11, Landroid/graphics/Rect;->top:I

    .line 369
    .line 370
    iget-object v12, v0, LBf/g;->a:LBf/g$b;

    .line 371
    .line 372
    iget v12, v12, LBf/g$b;->o:I

    .line 373
    .line 374
    sub-int/2addr v11, v12

    .line 375
    sub-int/2addr v11, v10

    .line 376
    int-to-float v10, v11

    .line 377
    neg-float v11, v5

    .line 378
    neg-float v12, v10

    .line 379
    invoke-virtual {v9, v11, v12}, Landroid/graphics/Canvas;->translate(FF)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v0, v9}, LBf/g;->d(Landroid/graphics/Canvas;)V

    .line 383
    .line 384
    .line 385
    const/4 v9, 0x0

    .line 386
    invoke-virtual {v1, v4, v5, v10, v9}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 393
    .line 394
    .line 395
    goto :goto_5

    .line 396
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 397
    .line 398
    const-string v1, "Invalid shadow bounds. Check that the treatments result in a valid path."

    .line 399
    .line 400
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    throw v0

    .line 404
    :cond_a
    :goto_5
    iget-object v4, v0, LBf/g;->a:LBf/g$b;

    .line 405
    .line 406
    iget-object v5, v4, LBf/g$b;->r:Landroid/graphics/Paint$Style;

    .line 407
    .line 408
    sget-object v9, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 409
    .line 410
    if-eq v5, v9, :cond_b

    .line 411
    .line 412
    sget-object v9, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 413
    .line 414
    if-ne v5, v9, :cond_c

    .line 415
    .line 416
    :cond_b
    iget-object v4, v4, LBf/g$b;->a:LBf/j;

    .line 417
    .line 418
    invoke-virtual {v0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    invoke-virtual/range {v0 .. v5}, LBf/g;->e(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;LBf/j;Landroid/graphics/RectF;)V

    .line 423
    .line 424
    .line 425
    :cond_c
    invoke-virtual/range {p0 .. p0}, LBf/g;->j()Z

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    if-eqz v0, :cond_d

    .line 430
    .line 431
    invoke-virtual/range {p0 .. p1}, LBf/g;->f(Landroid/graphics/Canvas;)V

    .line 432
    .line 433
    .line 434
    :cond_d
    invoke-virtual {v2, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 438
    .line 439
    .line 440
    return-void
.end method

.method public final e(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;LBf/j;Landroid/graphics/RectF;)V
    .locals 1

    .line 1
    invoke-virtual {p4, p5}, LBf/j;->f(Landroid/graphics/RectF;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p3, p4, LBf/j;->f:LBf/c;

    .line 8
    .line 9
    invoke-interface {p3, p5}, LBf/c;->a(Landroid/graphics/RectF;)F

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 14
    .line 15
    iget p0, p0, LBf/g$b;->i:F

    .line 16
    .line 17
    mul-float/2addr p3, p0

    .line 18
    invoke-virtual {p1, p5, p3, p3, p2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p1, p3, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public f(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v2, p0, LBf/g;->L:Landroid/graphics/Paint;

    .line 2
    .line 3
    iget-object v3, p0, LBf/g;->h:Landroid/graphics/Path;

    .line 4
    .line 5
    iget-object v4, p0, LBf/g;->y:LBf/j;

    .line 6
    .line 7
    iget-object v5, p0, LBf/g;->k:Landroid/graphics/RectF;

    .line 8
    .line 9
    invoke-virtual {p0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v5, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LBf/g;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/high16 v1, 0x40000000    # 2.0f

    .line 27
    .line 28
    div-float/2addr v0, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    invoke-virtual {v5, v0, v0}, Landroid/graphics/RectF;->inset(FF)V

    .line 32
    .line 33
    .line 34
    move-object v0, p0

    .line 35
    move-object v1, p1

    .line 36
    invoke-virtual/range {v0 .. v5}, LBf/g;->e(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;LBf/j;Landroid/graphics/RectF;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final g()Landroid/graphics/RectF;
    .locals 1

    .line 1
    iget-object v0, p0, LBf/g;->j:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getAlpha()I
    .locals 0

    .line 1
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget p0, p0, LBf/g$b;->k:I

    .line 4
    .line 5
    return p0
.end method

.method public final getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 0

    .line 1
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOpacity()I
    .locals 0

    .line 1
    const/4 p0, -0x3

    .line 2
    return p0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v1, v0, LBf/g$b;->n:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, v0, LBf/g$b;->a:LBf/j;

    .line 10
    .line 11
    invoke-virtual {p0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, LBf/j;->f(Landroid/graphics/RectF;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, LBf/g;->i()F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v1, p0, LBf/g;->a:LBf/g$b;

    .line 26
    .line 27
    iget v1, v1, LBf/g$b;->i:F

    .line 28
    .line 29
    mul-float/2addr v0, v1

    .line 30
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p1, p0, v0}, Landroid/graphics/Outline;->setRoundRect(Landroid/graphics/Rect;F)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    invoke-virtual {p0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, LBf/g;->g:Landroid/graphics/Path;

    .line 43
    .line 44
    invoke-virtual {p0, v0, v1}, LBf/g;->b(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1, v1}, Lnf/a$a;->a(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final getPadding(Landroid/graphics/Rect;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v0, v0, LBf/g$b;->g:Landroid/graphics/Rect;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final getShapeAppearanceModel()LBf/j;
    .locals 0

    .line 1
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object p0, p0, LBf/g$b;->a:LBf/j;

    .line 4
    .line 5
    return-object p0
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
    iget-object v1, p0, LBf/g;->l:Landroid/graphics/Region;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/graphics/Region;->set(Landroid/graphics/Rect;)Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v2, p0, LBf/g;->g:Landroid/graphics/Path;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v2}, LBf/g;->b(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LBf/g;->x:Landroid/graphics/Region;

    .line 20
    .line 21
    invoke-virtual {p0, v2, v1}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 22
    .line 23
    .line 24
    sget-object v0, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 25
    .line 26
    invoke-virtual {v1, p0, v0}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 27
    .line 28
    .line 29
    return-object v1
.end method

.method public final h()I
    .locals 4

    .line 1
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v0, p0, LBf/g$b;->p:I

    .line 4
    .line 5
    int-to-double v0, v0

    .line 6
    iget p0, p0, LBf/g$b;->q:I

    .line 7
    .line 8
    int-to-double v2, p0

    .line 9
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    mul-double/2addr v2, v0

    .line 18
    double-to-int p0, v2

    .line 19
    return p0
.end method

.method public final i()F
    .locals 1

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v0, v0, LBf/g$b;->a:LBf/j;

    .line 4
    .line 5
    iget-object v0, v0, LBf/j;->e:LBf/c;

    .line 6
    .line 7
    invoke-virtual {p0}, LBf/g;->g()Landroid/graphics/RectF;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {v0, p0}, LBf/c;->a(Landroid/graphics/RectF;)F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final invalidateSelf()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LBf/g;->e:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public isStateful()Z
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
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 8
    .line 9
    iget-object v0, v0, LBf/g$b;->e:Landroid/content/res/ColorStateList;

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
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 25
    .line 26
    iget-object v0, v0, LBf/g$b;->d:Landroid/content/res/ColorStateList;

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
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 37
    .line 38
    iget-object p0, p0, LBf/g$b;->c:Landroid/content/res/ColorStateList;

    .line 39
    .line 40
    if-eqz p0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p0, 0x0

    .line 50
    return p0

    .line 51
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 52
    return p0
.end method

.method public final j()Z
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v0, v0, LBf/g$b;->r:Landroid/graphics/Paint$Style;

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
    iget-object p0, p0, LBf/g;->L:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/4 v0, 0x0

    .line 20
    cmpl-float p0, p0, v0

    .line 21
    .line 22
    if-lez p0, :cond_1

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public final k(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    new-instance v1, Lof/a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lof/a;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v1, v0, LBf/g$b;->b:Lof/a;

    .line 9
    .line 10
    invoke-virtual {p0}, LBf/g;->u()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final l(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v1, v0, LBf/g$b;->m:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput p1, v0, LBf/g$b;->m:F

    .line 10
    .line 11
    invoke-virtual {p0}, LBf/g;->u()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final m(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v1, v0, LBf/g$b;->c:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, LBf/g$b;->c:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, LBf/g;->onStateChange([I)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    new-instance v0, LBf/g$b;

    .line 2
    .line 3
    iget-object v1, p0, LBf/g;->a:LBf/g$b;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LBf/g$b;-><init>(LBf/g$b;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 9
    .line 10
    return-object p0
.end method

.method public final n(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v1, v0, LBf/g$b;->i:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput p1, v0, LBf/g$b;->i:F

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, LBf/g;->e:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LBf/g;->invalidateSelf()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final o()V
    .locals 2

    .line 1
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 2
    .line 3
    iget-object v1, p0, LBf/g;->a:LBf/g$b;

    .line 4
    .line 5
    iput-object v0, v1, LBf/g$b;->r:Landroid/graphics/Paint$Style;

    .line 6
    .line 7
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LBf/g;->e:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStateChange([I)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LBf/g;->s([I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, LBf/g;->t()Z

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
    invoke-virtual {p0}, LBf/g;->invalidateSelf()V

    .line 20
    .line 21
    .line 22
    :cond_2
    return p1
.end method

.method public final p()V
    .locals 2

    .line 1
    const v0, -0xbbbbbc

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, LBf/g;->M:LAf/a;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, LAf/a;->a(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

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

.method public final q(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v1, v0, LBf/g$b;->n:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput p1, v0, LBf/g$b;->n:I

    .line 8
    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final r(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v1, v0, LBf/g$b;->d:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, LBf/g$b;->d:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, LBf/g;->onStateChange([I)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final s([I)Z
    .locals 4

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v0, v0, LBf/g$b;->c:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LBf/g;->H:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, p0, LBf/g;->a:LBf/g$b;

    .line 15
    .line 16
    iget-object v3, v3, LBf/g$b;->c:Landroid/content/res/ColorStateList;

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
    move v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    iget-object v2, p0, LBf/g;->a:LBf/g$b;

    .line 31
    .line 32
    iget-object v2, v2, LBf/g$b;->d:Landroid/content/res/ColorStateList;

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iget-object v2, p0, LBf/g;->L:Landroid/graphics/Paint;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget-object p0, p0, LBf/g;->a:LBf/g$b;

    .line 43
    .line 44
    iget-object p0, p0, LBf/g$b;->d:Landroid/content/res/ColorStateList;

    .line 45
    .line 46
    invoke-virtual {p0, p1, v3}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eq v3, p0, :cond_1

    .line 51
    .line 52
    invoke-virtual {v2, p0}, Landroid/graphics/Paint;->setColor(I)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_1
    return v0
.end method

.method public setAlpha(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v1, v0, LBf/g$b;->k:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput p1, v0, LBf/g$b;->k:I

    .line 8
    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    iget-object p1, p0, LBf/g;->a:LBf/g$b;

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

.method public final setShapeAppearanceModel(LBf/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iput-object p1, v0, LBf/g$b;->a:LBf/j;

    .line 4
    .line 5
    invoke-virtual {p0}, LBf/g;->invalidateSelf()V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1}, LBf/g;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iput-object p1, v0, LBf/g$b;->e:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    invoke-virtual {p0}, LBf/g;->t()Z

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget-object v1, v0, LBf/g$b;->f:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, LBf/g$b;->f:Landroid/graphics/PorterDuff$Mode;

    .line 8
    .line 9
    invoke-virtual {p0}, LBf/g;->t()Z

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

.method public final t()Z
    .locals 7

    .line 1
    iget-object v0, p0, LBf/g;->U:Landroid/graphics/PorterDuffColorFilter;

    .line 2
    .line 3
    iget-object v1, p0, LBf/g;->V:Landroid/graphics/PorterDuffColorFilter;

    .line 4
    .line 5
    iget-object v2, p0, LBf/g;->a:LBf/g$b;

    .line 6
    .line 7
    iget-object v3, v2, LBf/g$b;->e:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    iget-object v2, v2, LBf/g$b;->f:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    iget-object v4, p0, LBf/g;->H:Landroid/graphics/Paint;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const/4 v6, 0x0

    .line 24
    invoke-virtual {v3, v4, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p0, v3}, LBf/g;->c(I)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    iput v3, p0, LBf/g;->W:I

    .line 33
    .line 34
    new-instance v4, Landroid/graphics/PorterDuffColorFilter;

    .line 35
    .line 36
    invoke-direct {v4, v3, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    invoke-virtual {v4}, Landroid/graphics/Paint;->getColor()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p0, v2}, LBf/g;->c(I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iput v3, p0, LBf/g;->W:I

    .line 49
    .line 50
    if-eq v3, v2, :cond_2

    .line 51
    .line 52
    new-instance v4, Landroid/graphics/PorterDuffColorFilter;

    .line 53
    .line 54
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 55
    .line 56
    invoke-direct {v4, v3, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/4 v4, 0x0

    .line 61
    :goto_1
    iput-object v4, p0, LBf/g;->U:Landroid/graphics/PorterDuffColorFilter;

    .line 62
    .line 63
    iget-object v2, p0, LBf/g;->a:LBf/g$b;

    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    iput-object v2, p0, LBf/g;->V:Landroid/graphics/PorterDuffColorFilter;

    .line 70
    .line 71
    iget-object v2, p0, LBf/g;->a:LBf/g$b;

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, LBf/g;->U:Landroid/graphics/PorterDuffColorFilter;

    .line 77
    .line 78
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    iget-object p0, p0, LBf/g;->V:Landroid/graphics/PorterDuffColorFilter;

    .line 85
    .line 86
    invoke-static {v1, p0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-nez p0, :cond_3

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    const/4 p0, 0x0

    .line 94
    return p0

    .line 95
    :cond_4
    :goto_2
    return v5
.end method

.method public final u()V
    .locals 4

    .line 1
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 2
    .line 3
    iget v1, v0, LBf/g$b;->m:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    add-float/2addr v1, v2

    .line 7
    const/high16 v2, 0x3f400000    # 0.75f

    .line 8
    .line 9
    mul-float/2addr v2, v1

    .line 10
    float-to-double v2, v2

    .line 11
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    double-to-int v2, v2

    .line 16
    iput v2, v0, LBf/g$b;->o:I

    .line 17
    .line 18
    iget-object v0, p0, LBf/g;->a:LBf/g$b;

    .line 19
    .line 20
    const/high16 v2, 0x3e800000    # 0.25f

    .line 21
    .line 22
    mul-float/2addr v1, v2

    .line 23
    float-to-double v1, v1

    .line 24
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    double-to-int v1, v1

    .line 29
    iput v1, v0, LBf/g$b;->p:I

    .line 30
    .line 31
    invoke-virtual {p0}, LBf/g;->t()Z

    .line 32
    .line 33
    .line 34
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
