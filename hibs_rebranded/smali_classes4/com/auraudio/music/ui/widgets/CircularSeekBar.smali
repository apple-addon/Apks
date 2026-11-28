.class public Lcom/auraudio/music/ui/widgets/CircularSeekBar;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;,
        Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;
    }
.end annotation


# static fields
.field public static final R4:F = 30.0f

.field public static final R8:F = 6.0f

.field public static final Sa:F = 5.0f

.field public static final Ta:F = 270.0f

.field public static final Ua:F = 270.0f

.field public static final Va:I = 0x64

.field public static final Wa:I = 0x0

.field public static final Xa:I = -0xbbbbbc

.field public static final Ya:I

.field public static final Za:I

.field public static final ab:I

.field public static final ba:F = 2.0f

.field public static final bb:I

.field public static final cb:I = 0x0

.field public static final db:I = 0x87

.field public static final eb:I = 0x64

.field public static final fb:Z = false

.field public static final gb:Z = true

.field public static final h5:F = 30.0f

.field public static final h6:F = 7.0f

.field public static final hb:Z = false

.field public static final ib:Z = true


# instance fields
.field public C:Z

.field public C1:F

.field public C2:[F

.field public D:I

.field public E:I

.field public H:I

.field public I:I

.field public I1:F

.field public I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

.field public I4:I

.field public K:I

.field public L:I

.field public M:F

.field public O:F

.field public Q:Landroid/graphics/Path;

.field public T:Landroid/graphics/Path;

.field public T1:F

.field public V1:F

.field public V2:I

.field public V3:Ljava/lang/String;

.field public final a:F

.field public final b:F

.field public b1:I

.field public b2:F

.field public b4:Landroid/graphics/Bitmap;

.field public c:Landroid/content/Context;

.field public d:Landroid/graphics/Paint;

.field public e:Landroid/graphics/Paint;

.field public f:Landroid/graphics/Paint;

.field public g:Landroid/graphics/Paint;

.field public g1:Z

.field public g2:F

.field public h:Landroid/graphics/Paint;

.field public h1:Z

.field public h2:F

.field public h3:I

.field public h4:Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;

.field public i:Landroid/graphics/Paint;

.field public j:Landroid/graphics/Paint;

.field public k:Landroid/graphics/Paint;

.field public k0:I

.field public k1:Z

.field public l:Landroid/graphics/Paint;

.field public m:Landroid/graphics/Paint;

.field public n:Landroid/graphics/Paint;

.field public o:Landroid/graphics/Paint;

.field public p:F

.field public p1:Z

.field public p2:Z

.field public q:F

.field public q1:Z

.field public q2:F

.field public q3:I

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:F

.field public w:F

.field public x:Landroid/graphics/RectF;

.field public x1:Z

.field public x2:F

.field public y:I

.field public y1:Z

.field public y2:F

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/16 v0, 0xeb

    .line 2
    .line 3
    const/16 v1, 0x4a

    .line 4
    .line 5
    const/16 v2, 0x8a

    .line 6
    .line 7
    const/16 v3, 0xff

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    sput v4, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Ya:I

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sput v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Za:I

    .line 20
    .line 21
    const/16 v0, 0x87

    .line 22
    .line 23
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    sput v4, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->ab:I

    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sput v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->bb:I

    .line 34
    .line 35
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    const/high16 v0, 0x42400000    # 48.0f

    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b:F

    .line 4
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 5
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Za:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 6
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->ab:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C:Z

    .line 8
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->bb:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I

    const v1, -0xbbbbbc

    .line 9
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 10
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I

    .line 11
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Ya:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    const/16 v1, 0x87

    .line 12
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    const/16 v1, 0x64

    .line 13
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    const/4 v1, 0x1

    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 15
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    const/4 v1, 0x2

    .line 18
    new-array v1, v1, [F

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C2:[F

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V2:I

    const/16 v1, 0x50

    .line 20
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h3:I

    const/16 v1, 0x9

    .line 21
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q3:I

    .line 22
    const-string v1, "00:00 | 00:00"

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V3:Ljava/lang/String;

    const/16 v1, 0xc

    .line 23
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I4:I

    .line 24
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    const/4 p1, 0x0

    .line 25
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 26
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    const/high16 v0, 0x42400000    # 48.0f

    .line 28
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b:F

    .line 29
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 30
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Za:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 31
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->ab:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C:Z

    .line 33
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->bb:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I

    const v1, -0xbbbbbc

    .line 34
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 35
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I

    .line 36
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Ya:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    const/16 v1, 0x87

    .line 37
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    const/16 v1, 0x64

    .line 38
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    const/4 v1, 0x1

    .line 39
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 40
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 41
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 42
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    const/4 v1, 0x2

    .line 43
    new-array v1, v1, [F

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C2:[F

    .line 44
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V2:I

    const/16 v1, 0x50

    .line 45
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h3:I

    const/16 v1, 0x9

    .line 46
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q3:I

    .line 47
    const-string v1, "00:00 | 00:00"

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V3:Ljava/lang/String;

    const/16 v1, 0xc

    .line 48
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I4:I

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 50
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 51
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    const/high16 v0, 0x42400000    # 48.0f

    .line 53
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b:F

    .line 54
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 55
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Za:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 56
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->ab:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    const/4 v0, 0x0

    .line 57
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C:Z

    .line 58
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->bb:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I

    const v1, -0xbbbbbc

    .line 59
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 60
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I

    .line 61
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Ya:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    const/16 v1, 0x87

    .line 62
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    const/16 v1, 0x64

    .line 63
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    const/4 v1, 0x1

    .line 64
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 65
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 66
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 67
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    const/4 v1, 0x2

    .line 68
    new-array v1, v1, [F

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C2:[F

    .line 69
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V2:I

    const/16 v0, 0x50

    .line 70
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h3:I

    const/16 v0, 0x9

    .line 71
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q3:I

    .line 72
    const-string v0, "00:00 | 00:00"

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V3:Ljava/lang/String;

    const/16 v0, 0xc

    .line 73
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I4:I

    .line 74
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 75
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private setProgressBasedOnAngle(F)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y2:F

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c()V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 7
    .line 8
    int-to-float p1, p1

    .line 9
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->O:F

    .line 10
    .line 11
    mul-float p1, p1, v0

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 14
    .line 15
    div-float/2addr p1, v0

    .line 16
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 9
    .line 10
    mul-float v0, v0, v1

    .line 11
    .line 12
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 13
    .line 14
    add-float/2addr v0, v1

    .line 15
    const/high16 v1, 0x43b40000    # 360.0f

    .line 16
    .line 17
    rem-float/2addr v0, v1

    .line 18
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y2:F

    .line 19
    .line 20
    return-void
.end method

.method public final b()V
    .locals 5

    .line 1
    new-instance v0, Landroid/graphics/PathMeasure;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T:Landroid/graphics/Path;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/PathMeasure;->getLength()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C2:[F

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-virtual {v0, v1, v3, v4}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    new-instance v0, Landroid/graphics/PathMeasure;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Q:Landroid/graphics/Path;

    .line 25
    .line 26
    invoke-direct {v0, v1, v2}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C2:[F

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2, v4}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y2:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->O:F

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    cmpg-float v1, v0, v1

    .line 10
    .line 11
    if-gez v1, :cond_0

    .line 12
    .line 13
    const/high16 v1, 0x43b40000    # 360.0f

    .line 14
    .line 15
    add-float/2addr v0, v1

    .line 16
    :cond_0
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->O:F

    .line 17
    .line 18
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->w:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    const/high16 v1, 0x43b40000    # 360.0f

    .line 7
    .line 8
    sub-float v0, v1, v0

    .line 9
    .line 10
    rem-float/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    cmpg-float v0, v0, v2

    .line 15
    .line 16
    if-gtz v0, :cond_0

    .line 17
    .line 18
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final e(Landroid/util/AttributeSet;I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/R$styleable;->CircularSeekBar:[I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, p1, v1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f(Landroid/content/res/TypedArray;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final f(Landroid/content/res/TypedArray;)V
    .locals 5

    .line 1
    const/4 v0, 0x4

    .line 2
    const/high16 v1, 0x41f00000    # 30.0f

    .line 3
    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 9
    .line 10
    mul-float v0, v0, v2

    .line 11
    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q:F

    .line 13
    .line 14
    const/4 v0, 0x5

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 20
    .line 21
    mul-float v0, v0, v1

    .line 22
    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->r:F

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-float v0, v0

    .line 32
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 33
    .line 34
    const/high16 v2, 0x42f00000    # 120.0f

    .line 35
    .line 36
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    int-to-float v1, v1

    .line 41
    sub-float/2addr v0, v1

    .line 42
    const/high16 v1, 0x40000000    # 2.0f

    .line 43
    .line 44
    div-float/2addr v0, v1

    .line 45
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q:F

    .line 46
    .line 47
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->r:F

    .line 48
    .line 49
    const/16 v0, 0x11

    .line 50
    .line 51
    const/high16 v2, 0x40e00000    # 7.0f

    .line 52
    .line 53
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 58
    .line 59
    mul-float v0, v0, v2

    .line 60
    .line 61
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->s:F

    .line 62
    .line 63
    const/16 v0, 0x10

    .line 64
    .line 65
    const/high16 v2, 0x40c00000    # 6.0f

    .line 66
    .line 67
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 72
    .line 73
    mul-float v0, v0, v2

    .line 74
    .line 75
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->t:F

    .line 76
    .line 77
    const/16 v0, 0xd

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 84
    .line 85
    mul-float v0, v0, v1

    .line 86
    .line 87
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->u:F

    .line 88
    .line 89
    const/4 v0, 0x3

    .line 90
    const/high16 v1, 0x40a00000    # 5.0f

    .line 91
    .line 92
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 97
    .line 98
    mul-float v0, v0, v1

    .line 99
    .line 100
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 101
    .line 102
    const/16 v0, 0xc

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_0

    .line 109
    .line 110
    :try_start_0
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :catch_0
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Za:I

    .line 118
    .line 119
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 120
    .line 121
    :cond_0
    :goto_0
    const/16 v0, 0xe

    .line 122
    .line 123
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    if-eqz v0, :cond_1

    .line 128
    .line 129
    :try_start_1
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :catch_1
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->ab:I

    .line 137
    .line 138
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 139
    .line 140
    :cond_1
    :goto_1
    const/16 v0, 0xf

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-eqz v0, :cond_2

    .line 147
    .line 148
    :try_start_2
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :catch_2
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->bb:I

    .line 156
    .line 157
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I

    .line 158
    .line 159
    :cond_2
    :goto_2
    const/4 v0, 0x0

    .line 160
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    if-eqz v1, :cond_3

    .line 165
    .line 166
    :try_start_3
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_3

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :catch_3
    const v1, -0xbbbbbc

    .line 174
    .line 175
    .line 176
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 177
    .line 178
    :cond_3
    :goto_3
    const/4 v1, 0x2

    .line 179
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    if-eqz v1, :cond_4

    .line 184
    .line 185
    :try_start_4
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_4

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :catch_4
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Ya:I

    .line 193
    .line 194
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    .line 195
    .line 196
    :cond_4
    :goto_4
    const/4 v1, 0x1

    .line 197
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    if-eqz v2, :cond_5

    .line 202
    .line 203
    :try_start_5
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I
    :try_end_5
    .catch Ljava/lang/IllegalArgumentException; {:try_start_5 .. :try_end_5} :catch_5

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :catch_5
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I

    .line 211
    .line 212
    :cond_5
    :goto_5
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 213
    .line 214
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 219
    .line 220
    const/16 v2, 0xb

    .line 221
    .line 222
    const/16 v3, 0x64

    .line 223
    .line 224
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    .line 229
    .line 230
    const/16 v4, 0xff

    .line 231
    .line 232
    if-gt v2, v4, :cond_6

    .line 233
    .line 234
    if-gez v2, :cond_7

    .line 235
    .line 236
    :cond_6
    iput v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    .line 237
    .line 238
    :cond_7
    const/16 v2, 0x9

    .line 239
    .line 240
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 245
    .line 246
    const/16 v2, 0x12

    .line 247
    .line 248
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 253
    .line 254
    const/16 v2, 0x14

    .line 255
    .line 256
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    iput-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g1:Z

    .line 261
    .line 262
    const/16 v2, 0x8

    .line 263
    .line 264
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    iput-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h1:Z

    .line 269
    .line 270
    const/16 v2, 0xa

    .line 271
    .line 272
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k1:Z

    .line 277
    .line 278
    const/4 v0, 0x7

    .line 279
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 284
    .line 285
    const/16 v0, 0x13

    .line 286
    .line 287
    const/high16 v1, 0x43870000    # 270.0f

    .line 288
    .line 289
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    const/high16 v2, 0x43b40000    # 360.0f

    .line 294
    .line 295
    rem-float/2addr v0, v2

    .line 296
    add-float/2addr v0, v2

    .line 297
    rem-float/2addr v0, v2

    .line 298
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 299
    .line 300
    const/4 v0, 0x6

    .line 301
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 302
    .line 303
    .line 304
    move-result p1

    .line 305
    rem-float/2addr p1, v2

    .line 306
    add-float/2addr p1, v2

    .line 307
    rem-float/2addr p1, v2

    .line 308
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->w:F

    .line 309
    .line 310
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 311
    .line 312
    cmpl-float v0, v0, p1

    .line 313
    .line 314
    if-nez v0, :cond_8

    .line 315
    .line 316
    const v0, 0x3dcccccd    # 0.1f

    .line 317
    .line 318
    .line 319
    sub-float/2addr p1, v0

    .line 320
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->w:F

    .line 321
    .line 322
    :cond_8
    return-void
.end method

.method public final g()V
    .locals 8

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g:Landroid/graphics/Paint;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v2, 0x7f0803ca

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b4:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    new-instance v0, Landroid/graphics/Paint;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f:Landroid/graphics/Paint;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f:Landroid/graphics/Paint;

    .line 36
    .line 37
    const/4 v2, -0x1

    .line 38
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f:Landroid/graphics/Paint;

    .line 42
    .line 43
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I4:I

    .line 44
    .line 45
    int-to-float v2, v2

    .line 46
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 47
    .line 48
    mul-float v2, v2, v3

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f:Landroid/graphics/Paint;

    .line 54
    .line 55
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f:Landroid/graphics/Paint;

    .line 61
    .line 62
    const/high16 v2, 0x3f000000    # 0.5f

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f:Landroid/graphics/Paint;

    .line 68
    .line 69
    const/16 v2, 0xc8

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 72
    .line 73
    .line 74
    new-instance v0, Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 90
    .line 91
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 97
    .line 98
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 104
    .line 105
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 111
    .line 112
    sget-object v3, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 113
    .line 114
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 118
    .line 119
    sget-object v4, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 120
    .line 121
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 125
    .line 126
    const/high16 v5, 0x40400000    # 3.0f

    .line 127
    .line 128
    const/high16 v6, 0x3f800000    # 1.0f

    .line 129
    .line 130
    const/high16 v7, -0x1000000

    .line 131
    .line 132
    invoke-virtual {v0, v5, v6, v6, v7}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 133
    .line 134
    .line 135
    new-instance v0, Landroid/graphics/Paint;

    .line 136
    .line 137
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 138
    .line 139
    .line 140
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d:Landroid/graphics/Paint;

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d:Landroid/graphics/Paint;

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d:Landroid/graphics/Paint;

    .line 151
    .line 152
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d:Landroid/graphics/Paint;

    .line 156
    .line 157
    const/16 v5, 0x4b

    .line 158
    .line 159
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d:Landroid/graphics/Paint;

    .line 163
    .line 164
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 165
    .line 166
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d:Landroid/graphics/Paint;

    .line 170
    .line 171
    sget-object v5, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 172
    .line 173
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 174
    .line 175
    .line 176
    new-instance v0, Landroid/graphics/Paint;

    .line 177
    .line 178
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 179
    .line 180
    .line 181
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e:Landroid/graphics/Paint;

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 184
    .line 185
    .line 186
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e:Landroid/graphics/Paint;

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 189
    .line 190
    .line 191
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e:Landroid/graphics/Paint;

    .line 192
    .line 193
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e:Landroid/graphics/Paint;

    .line 197
    .line 198
    const/16 v6, 0x78

    .line 199
    .line 200
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e:Landroid/graphics/Paint;

    .line 204
    .line 205
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 206
    .line 207
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e:Landroid/graphics/Paint;

    .line 211
    .line 212
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 213
    .line 214
    .line 215
    new-instance v0, Landroid/graphics/Paint;

    .line 216
    .line 217
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 218
    .line 219
    .line 220
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->i:Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 223
    .line 224
    .line 225
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->i:Landroid/graphics/Paint;

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 228
    .line 229
    .line 230
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->i:Landroid/graphics/Paint;

    .line 231
    .line 232
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I

    .line 233
    .line 234
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 235
    .line 236
    .line 237
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->i:Landroid/graphics/Paint;

    .line 238
    .line 239
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 240
    .line 241
    .line 242
    new-instance v0, Landroid/graphics/Paint;

    .line 243
    .line 244
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 245
    .line 246
    .line 247
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 253
    .line 254
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 255
    .line 256
    .line 257
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 258
    .line 259
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    .line 260
    .line 261
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 262
    .line 263
    .line 264
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 265
    .line 266
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 267
    .line 268
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 269
    .line 270
    .line 271
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 272
    .line 273
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 274
    .line 275
    .line 276
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 277
    .line 278
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 279
    .line 280
    .line 281
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 282
    .line 283
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 284
    .line 285
    .line 286
    new-instance v0, Landroid/graphics/Paint;

    .line 287
    .line 288
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 289
    .line 290
    .line 291
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 292
    .line 293
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 294
    .line 295
    .line 296
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 297
    .line 298
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 299
    .line 300
    .line 301
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 302
    .line 303
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    .line 304
    .line 305
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 306
    .line 307
    .line 308
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 309
    .line 310
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 311
    .line 312
    const/high16 v7, 0x40e00000    # 7.0f

    .line 313
    .line 314
    add-float/2addr v5, v7

    .line 315
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 316
    .line 317
    .line 318
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 319
    .line 320
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 321
    .line 322
    .line 323
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 324
    .line 325
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 326
    .line 327
    .line 328
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 329
    .line 330
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 331
    .line 332
    .line 333
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 334
    .line 335
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 336
    .line 337
    .line 338
    new-instance v0, Landroid/graphics/Paint;

    .line 339
    .line 340
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 341
    .line 342
    .line 343
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l:Landroid/graphics/Paint;

    .line 344
    .line 345
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 346
    .line 347
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 348
    .line 349
    .line 350
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l:Landroid/graphics/Paint;

    .line 351
    .line 352
    new-instance v3, Landroid/graphics/BlurMaskFilter;

    .line 353
    .line 354
    const/high16 v4, 0x40a00000    # 5.0f

    .line 355
    .line 356
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 357
    .line 358
    mul-float v5, v5, v4

    .line 359
    .line 360
    sget-object v4, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    .line 361
    .line 362
    invoke-direct {v3, v5, v4}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 366
    .line 367
    .line 368
    new-instance v0, Landroid/graphics/Paint;

    .line 369
    .line 370
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 371
    .line 372
    .line 373
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 374
    .line 375
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 376
    .line 377
    .line 378
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 379
    .line 380
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 381
    .line 382
    .line 383
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 384
    .line 385
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 386
    .line 387
    .line 388
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 389
    .line 390
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 391
    .line 392
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 393
    .line 394
    .line 395
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 396
    .line 397
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->s:F

    .line 398
    .line 399
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 400
    .line 401
    .line 402
    new-instance v0, Landroid/graphics/Paint;

    .line 403
    .line 404
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 405
    .line 406
    .line 407
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 408
    .line 409
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 410
    .line 411
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 412
    .line 413
    .line 414
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 415
    .line 416
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 417
    .line 418
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 419
    .line 420
    .line 421
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 422
    .line 423
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 424
    .line 425
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 426
    .line 427
    .line 428
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 429
    .line 430
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->u:F

    .line 431
    .line 432
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 433
    .line 434
    .line 435
    new-instance v0, Landroid/graphics/Paint;

    .line 436
    .line 437
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 438
    .line 439
    .line 440
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->o:Landroid/graphics/Paint;

    .line 441
    .line 442
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 443
    .line 444
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 445
    .line 446
    .line 447
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->o:Landroid/graphics/Paint;

    .line 448
    .line 449
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->u:F

    .line 450
    .line 451
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 452
    .line 453
    .line 454
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->o:Landroid/graphics/Paint;

    .line 455
    .line 456
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 457
    .line 458
    .line 459
    return-void
.end method

.method public getCircle()F
    .locals 2

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 4
    .line 5
    mul-float v1, v1, v0

    .line 6
    .line 7
    return v1
.end method

.method public getCircleColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleFillColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleProgressColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleRadiu()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 2
    .line 3
    return v0
.end method

.method public declared-synchronized getMax()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public getPointerAlpha()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerAlphaOnTouch()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerHaloColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 2
    .line 3
    return v0
.end method

.method public getProgress()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->O:F

    .line 5
    .line 6
    mul-float v0, v0, v1

    .line 7
    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 9
    .line 10
    div-float/2addr v0, v1

    .line 11
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public final h()V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Q:Landroid/graphics/Path;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 9
    .line 10
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 11
    .line 12
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Landroid/graphics/Path;

    .line 18
    .line 19
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T:Landroid/graphics/Path;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 25
    .line 26
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 27
    .line 28
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->O:F

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final i()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q3:I

    .line 6
    .line 7
    int-to-float v2, v2

    .line 8
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    int-to-float v1, v1

    .line 13
    sub-float/2addr v0, v1

    .line 14
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 17
    .line 18
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q3:I

    .line 19
    .line 20
    int-to-float v3, v3

    .line 21
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    int-to-float v2, v2

    .line 26
    sub-float/2addr v1, v2

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 28
    .line 29
    neg-float v3, v0

    .line 30
    neg-float v4, v1

    .line 31
    invoke-virtual {v2, v3, v4, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 2
    .line 3
    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C:Z

    .line 2
    .line 3
    return v0
.end method

.method public l()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->i()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, " | "

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V3:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    div-int/lit8 v0, v0, 0x2

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    div-int/lit8 v1, v1, 0x2

    .line 16
    .line 17
    int-to-float v1, v1

    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/graphics/RectF;->centerX()F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/graphics/RectF;->centerY()F

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 34
    .line 35
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->d:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/graphics/RectF;->centerX()F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/graphics/RectF;->centerY()F

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 53
    .line 54
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 55
    .line 56
    iget v4, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q3:I

    .line 57
    .line 58
    int-to-float v4, v4

    .line 59
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    mul-int/lit8 v3, v3, 0x2

    .line 64
    .line 65
    int-to-float v3, v3

    .line 66
    sub-float/2addr v2, v3

    .line 67
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->e:Landroid/graphics/Paint;

    .line 68
    .line 69
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Q:Landroid/graphics/Path;

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T:Landroid/graphics/Path;

    .line 80
    .line 81
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l:Landroid/graphics/Paint;

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T:Landroid/graphics/Path;

    .line 87
    .line 88
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k:Landroid/graphics/Paint;

    .line 89
    .line 90
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T:Landroid/graphics/Path;

    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 96
    .line 97
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->Q:Landroid/graphics/Path;

    .line 101
    .line 102
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->i:Landroid/graphics/Paint;

    .line 103
    .line 104
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C2:[F

    .line 108
    .line 109
    const/4 v1, 0x0

    .line 110
    aget v2, v0, v1

    .line 111
    .line 112
    const/4 v3, 0x1

    .line 113
    aget v0, v0, v3

    .line 114
    .line 115
    iget v4, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->s:F

    .line 116
    .line 117
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 118
    .line 119
    invoke-virtual {p1, v2, v0, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 120
    .line 121
    .line 122
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 123
    .line 124
    if-eqz v0, :cond_0

    .line 125
    .line 126
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C2:[F

    .line 127
    .line 128
    aget v1, v0, v1

    .line 129
    .line 130
    aget v0, v0, v3

    .line 131
    .line 132
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->s:F

    .line 133
    .line 134
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->t:F

    .line 135
    .line 136
    add-float/2addr v2, v3

    .line 137
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->u:F

    .line 138
    .line 139
    const/high16 v4, 0x40000000    # 2.0f

    .line 140
    .line 141
    div-float/2addr v3, v4

    .line 142
    add-float/2addr v2, v3

    .line 143
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->o:Landroid/graphics/Paint;

    .line 144
    .line 145
    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 146
    .line 147
    .line 148
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V3:Ljava/lang/String;

    .line 149
    .line 150
    const/high16 v1, 0x42200000    # 40.0f

    .line 151
    .line 152
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 153
    .line 154
    mul-float v2, v2, v1

    .line 155
    .line 156
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->f:Landroid/graphics/Paint;

    .line 157
    .line 158
    const/4 v3, 0x0

    .line 159
    invoke-virtual {p1, v0, v3, v2, v1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b4:Landroid/graphics/Bitmap;

    .line 163
    .line 164
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 165
    .line 166
    invoke-virtual {v1}, Landroid/graphics/RectF;->centerX()F

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b4:Landroid/graphics/Bitmap;

    .line 171
    .line 172
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    div-int/lit8 v2, v2, 0x2

    .line 177
    .line 178
    int-to-float v2, v2

    .line 179
    sub-float/2addr v1, v2

    .line 180
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 181
    .line 182
    invoke-virtual {v2}, Landroid/graphics/RectF;->centerY()F

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b4:Landroid/graphics/Bitmap;

    .line 187
    .line 188
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    div-int/lit8 v3, v3, 0x2

    .line 193
    .line 194
    int-to-float v3, v3

    .line 195
    sub-float/2addr v2, v3

    .line 196
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g:Landroid/graphics/Paint;

    .line 197
    .line 198
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public onMeasure(II)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p2}, Landroid/view/View;->getDefaultSize(II)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0, p1}, Landroid/view/View;->getDefaultSize(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h1:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p0, v0, v0}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 30
    .line 31
    .line 32
    :goto_0
    int-to-float p2, p2

    .line 33
    const/high16 v0, 0x40000000    # 2.0f

    .line 34
    .line 35
    div-float/2addr p2, v0

    .line 36
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 37
    .line 38
    sub-float/2addr p2, v1

    .line 39
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->s:F

    .line 40
    .line 41
    sub-float/2addr p2, v2

    .line 42
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->u:F

    .line 43
    .line 44
    const/high16 v4, 0x3fc00000    # 1.5f

    .line 45
    .line 46
    mul-float v5, v3, v4

    .line 47
    .line 48
    sub-float/2addr p2, v5

    .line 49
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 50
    .line 51
    int-to-float p1, p1

    .line 52
    div-float/2addr p1, v0

    .line 53
    sub-float/2addr p1, v1

    .line 54
    sub-float/2addr p1, v2

    .line 55
    mul-float v3, v3, v4

    .line 56
    .line 57
    sub-float/2addr p1, v3

    .line 58
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->isTablet(Landroid/content/Context;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 71
    .line 72
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->c:Landroid/content/Context;

    .line 73
    .line 74
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V2:I

    .line 75
    .line 76
    int-to-float v0, v0

    .line 77
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    int-to-float p2, p2

    .line 82
    sub-float/2addr p1, p2

    .line 83
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    int-to-double p1, p1

    .line 95
    const-wide v0, 0x4010cccccccccccdL    # 4.2

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    div-double/2addr p1, v0

    .line 101
    double-to-float p1, p1

    .line 102
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 103
    .line 104
    :goto_1
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 105
    .line 106
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 107
    .line 108
    iget-boolean p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g1:Z

    .line 109
    .line 110
    if-eqz p2, :cond_3

    .line 111
    .line 112
    iget p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->r:F

    .line 113
    .line 114
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 115
    .line 116
    sub-float v1, p2, v0

    .line 117
    .line 118
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->s:F

    .line 119
    .line 120
    sub-float/2addr v1, v2

    .line 121
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->u:F

    .line 122
    .line 123
    sub-float/2addr v1, v3

    .line 124
    cmpg-float v1, v1, p1

    .line 125
    .line 126
    if-gez v1, :cond_2

    .line 127
    .line 128
    sub-float/2addr p2, v0

    .line 129
    sub-float/2addr p2, v2

    .line 130
    mul-float v1, v3, v4

    .line 131
    .line 132
    sub-float/2addr p2, v1

    .line 133
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 134
    .line 135
    :cond_2
    iget p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q:F

    .line 136
    .line 137
    sub-float v1, p2, v0

    .line 138
    .line 139
    sub-float/2addr v1, v2

    .line 140
    sub-float/2addr v1, v3

    .line 141
    cmpg-float p1, v1, p1

    .line 142
    .line 143
    if-gez p1, :cond_3

    .line 144
    .line 145
    sub-float/2addr p2, v0

    .line 146
    sub-float/2addr p2, v2

    .line 147
    mul-float v3, v3, v4

    .line 148
    .line 149
    sub-float/2addr p2, v3

    .line 150
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 151
    .line 152
    :cond_3
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h1:Z

    .line 153
    .line 154
    if-eqz p1, :cond_4

    .line 155
    .line 156
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 157
    .line 158
    iget p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 159
    .line 160
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 165
    .line 166
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 167
    .line 168
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 169
    .line 170
    .line 171
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    check-cast p1, Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v0, "PARENT"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "MAX"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 19
    .line 20
    const-string v0, "PROGRESS"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 27
    .line 28
    const-string v0, "mCircleColor"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 35
    .line 36
    const-string v0, "mCircleProgressColor"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    .line 43
    .line 44
    const-string v0, "mPointerColor"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 51
    .line 52
    const-string v0, "mPointerHaloColor"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 59
    .line 60
    const-string v0, "mPointerHaloColorOnTouch"

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I

    .line 67
    .line 68
    const-string v0, "mPointerAlpha"

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 75
    .line 76
    const-string v0, "mPointerAlphaOnTouch"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    .line 83
    .line 84
    const-string v0, "lockEnabled"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "PARENT"

    .line 11
    .line 12
    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "MAX"

    .line 16
    .line 17
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 18
    .line 19
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const-string v0, "PROGRESS"

    .line 23
    .line 24
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    const-string v0, "mCircleColor"

    .line 30
    .line 31
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 32
    .line 33
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    const-string v0, "mCircleProgressColor"

    .line 37
    .line 38
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    const-string v0, "mPointerColor"

    .line 44
    .line 45
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 46
    .line 47
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    const-string v0, "mPointerHaloColor"

    .line 51
    .line 52
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 53
    .line 54
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    const-string v0, "mPointerHaloColorOnTouch"

    .line 58
    .line 59
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I

    .line 60
    .line 61
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    const-string v0, "mPointerAlpha"

    .line 65
    .line 66
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 67
    .line 68
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    const-string v0, "mPointerAlphaOnTouch"

    .line 72
    .line 73
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    const-string v0, "lockEnabled"

    .line 79
    .line 80
    iget-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 81
    .line 82
    invoke-virtual {v1, v0, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 83
    .line 84
    .line 85
    return-object v1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x2

    .line 12
    div-int/2addr v2, v3

    .line 13
    int-to-float v2, v2

    .line 14
    sub-float/2addr v1, v2

    .line 15
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    div-int/2addr v4, v3

    .line 24
    int-to-float v4, v4

    .line 25
    sub-float/2addr v2, v4

    .line 26
    iget-object v4, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/graphics/RectF;->centerX()F

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    sub-float/2addr v4, v1

    .line 33
    iget-object v5, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x:Landroid/graphics/RectF;

    .line 34
    .line 35
    invoke-virtual {v5}, Landroid/graphics/RectF;->centerY()F

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    sub-float/2addr v5, v2

    .line 40
    float-to-double v6, v4

    .line 41
    const-wide/high16 v8, 0x4000000000000000L    # 2.0

    .line 42
    .line 43
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 44
    .line 45
    .line 46
    move-result-wide v6

    .line 47
    float-to-double v4, v5

    .line 48
    invoke-static {v4, v5, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 49
    .line 50
    .line 51
    move-result-wide v4

    .line 52
    add-double/2addr v6, v4

    .line 53
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 54
    .line 55
    .line 56
    move-result-wide v4

    .line 57
    double-to-float v4, v4

    .line 58
    const/high16 v5, 0x42400000    # 48.0f

    .line 59
    .line 60
    iget v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->a:F

    .line 61
    .line 62
    mul-float v6, v6, v5

    .line 63
    .line 64
    iget v5, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p:F

    .line 65
    .line 66
    const/high16 v7, 0x40000000    # 2.0f

    .line 67
    .line 68
    cmpg-float v8, v5, v6

    .line 69
    .line 70
    if-gez v8, :cond_0

    .line 71
    .line 72
    div-float/2addr v6, v7

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    div-float v6, v5, v7

    .line 75
    .line 76
    :goto_0
    iget v5, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 77
    .line 78
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 79
    .line 80
    invoke-static {v5, v7}, Ljava/lang/Math;->max(FF)F

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    add-float/2addr v5, v6

    .line 85
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 86
    .line 87
    iget v8, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 88
    .line 89
    invoke-static {v7, v8}, Ljava/lang/Math;->min(FF)F

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    sub-float/2addr v7, v6

    .line 94
    float-to-double v8, v2

    .line 95
    float-to-double v1, v1

    .line 96
    invoke-static {v8, v9, v1, v2}, Ljava/lang/Math;->atan2(DD)D

    .line 97
    .line 98
    .line 99
    move-result-wide v1

    .line 100
    const-wide v8, 0x400921fb54442d18L    # Math.PI

    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    div-double/2addr v1, v8

    .line 106
    const-wide v10, 0x4066800000000000L    # 180.0

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    mul-double v1, v1, v10

    .line 112
    .line 113
    const-wide v10, 0x4076800000000000L    # 360.0

    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    rem-double/2addr v1, v10

    .line 119
    double-to-float v1, v1

    .line 120
    const/4 v2, 0x0

    .line 121
    const/high16 v6, 0x43b40000    # 360.0f

    .line 122
    .line 123
    cmpg-float v10, v1, v2

    .line 124
    .line 125
    if-gez v10, :cond_1

    .line 126
    .line 127
    add-float/2addr v1, v6

    .line 128
    :cond_1
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->v:F

    .line 129
    .line 130
    sub-float v10, v1, v10

    .line 131
    .line 132
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C1:F

    .line 133
    .line 134
    cmpg-float v11, v10, v2

    .line 135
    .line 136
    if-gez v11, :cond_2

    .line 137
    .line 138
    add-float/2addr v10, v6

    .line 139
    :cond_2
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C1:F

    .line 140
    .line 141
    sub-float v10, v6, v10

    .line 142
    .line 143
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I1:F

    .line 144
    .line 145
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->w:F

    .line 146
    .line 147
    sub-float v10, v1, v10

    .line 148
    .line 149
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T1:F

    .line 150
    .line 151
    cmpg-float v11, v10, v2

    .line 152
    .line 153
    if-gez v11, :cond_3

    .line 154
    .line 155
    add-float/2addr v10, v6

    .line 156
    :cond_3
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T1:F

    .line 157
    .line 158
    sub-float v10, v6, v10

    .line 159
    .line 160
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V1:F

    .line 161
    .line 162
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h3:I

    .line 163
    .line 164
    int-to-float v10, v10

    .line 165
    cmpg-float v10, v4, v10

    .line 166
    .line 167
    if-gez v10, :cond_4

    .line 168
    .line 169
    iget-boolean v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C:Z

    .line 170
    .line 171
    if-nez v10, :cond_4

    .line 172
    .line 173
    iget-object v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h4:Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;

    .line 174
    .line 175
    invoke-interface {v10}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;->onClick()V

    .line 176
    .line 177
    .line 178
    :cond_4
    iget-boolean v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C:Z

    .line 179
    .line 180
    const/4 v11, 0x0

    .line 181
    if-nez v10, :cond_5

    .line 182
    .line 183
    return v11

    .line 184
    :cond_5
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 185
    .line 186
    .line 187
    move-result v10

    .line 188
    const/4 v12, 0x1

    .line 189
    if-eqz v10, :cond_18

    .line 190
    .line 191
    if-eq v10, v12, :cond_16

    .line 192
    .line 193
    if-eq v10, v3, :cond_7

    .line 194
    .line 195
    const/4 v1, 0x3

    .line 196
    if-eq v10, v1, :cond_6

    .line 197
    .line 198
    goto/16 :goto_3

    .line 199
    .line 200
    :cond_6
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 201
    .line 202
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 203
    .line 204
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 205
    .line 206
    .line 207
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 208
    .line 209
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 210
    .line 211
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 212
    .line 213
    .line 214
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 215
    .line 216
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 217
    .line 218
    .line 219
    goto/16 :goto_3

    .line 220
    .line 221
    :cond_7
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 222
    .line 223
    if-eqz v2, :cond_15

    .line 224
    .line 225
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b2:F

    .line 226
    .line 227
    iget v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C1:F

    .line 228
    .line 229
    const/high16 v7, 0x43340000    # 180.0f

    .line 230
    .line 231
    cmpg-float v8, v2, v6

    .line 232
    .line 233
    if-gez v8, :cond_9

    .line 234
    .line 235
    sub-float v8, v6, v2

    .line 236
    .line 237
    cmpl-float v7, v8, v7

    .line 238
    .line 239
    if-lez v7, :cond_8

    .line 240
    .line 241
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 242
    .line 243
    if-nez v7, :cond_8

    .line 244
    .line 245
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 246
    .line 247
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 248
    .line 249
    goto :goto_1

    .line 250
    :cond_8
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 251
    .line 252
    goto :goto_1

    .line 253
    :cond_9
    sub-float v8, v2, v6

    .line 254
    .line 255
    cmpl-float v7, v8, v7

    .line 256
    .line 257
    if-lez v7, :cond_a

    .line 258
    .line 259
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 260
    .line 261
    if-eqz v7, :cond_a

    .line 262
    .line 263
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 264
    .line 265
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 266
    .line 267
    goto :goto_1

    .line 268
    :cond_a
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 269
    .line 270
    :goto_1
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 271
    .line 272
    if-eqz v7, :cond_b

    .line 273
    .line 274
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 275
    .line 276
    if-eqz v7, :cond_b

    .line 277
    .line 278
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 279
    .line 280
    :cond_b
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 281
    .line 282
    if-eqz v7, :cond_c

    .line 283
    .line 284
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 285
    .line 286
    if-nez v7, :cond_c

    .line 287
    .line 288
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 289
    .line 290
    :cond_c
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 291
    .line 292
    const/high16 v8, 0x42b40000    # 90.0f

    .line 293
    .line 294
    if-eqz v7, :cond_d

    .line 295
    .line 296
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 297
    .line 298
    if-nez v7, :cond_d

    .line 299
    .line 300
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I1:F

    .line 301
    .line 302
    cmpl-float v7, v7, v8

    .line 303
    .line 304
    if-lez v7, :cond_d

    .line 305
    .line 306
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 307
    .line 308
    :cond_d
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 309
    .line 310
    if-eqz v7, :cond_e

    .line 311
    .line 312
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 313
    .line 314
    if-eqz v7, :cond_e

    .line 315
    .line 316
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->T1:F

    .line 317
    .line 318
    cmpl-float v7, v7, v8

    .line 319
    .line 320
    if-lez v7, :cond_e

    .line 321
    .line 322
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 323
    .line 324
    :cond_e
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 325
    .line 326
    if-nez v7, :cond_f

    .line 327
    .line 328
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 329
    .line 330
    cmpl-float v8, v6, v7

    .line 331
    .line 332
    if-lez v8, :cond_f

    .line 333
    .line 334
    iget-boolean v8, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 335
    .line 336
    if-eqz v8, :cond_f

    .line 337
    .line 338
    cmpg-float v2, v2, v7

    .line 339
    .line 340
    if-gez v2, :cond_f

    .line 341
    .line 342
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 343
    .line 344
    :cond_f
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 345
    .line 346
    if-eqz v2, :cond_10

    .line 347
    .line 348
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 349
    .line 350
    if-eqz v2, :cond_10

    .line 351
    .line 352
    iput v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 353
    .line 354
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 355
    .line 356
    .line 357
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 358
    .line 359
    .line 360
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 361
    .line 362
    if-eqz v1, :cond_14

    .line 363
    .line 364
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 365
    .line 366
    invoke-interface {v1, v0, v2, v12}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBar;IZ)V

    .line 367
    .line 368
    .line 369
    goto :goto_2

    .line 370
    :cond_10
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 371
    .line 372
    if-eqz v2, :cond_11

    .line 373
    .line 374
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 375
    .line 376
    if-eqz v2, :cond_11

    .line 377
    .line 378
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 379
    .line 380
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 381
    .line 382
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 383
    .line 384
    .line 385
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 386
    .line 387
    .line 388
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 389
    .line 390
    if-eqz v1, :cond_14

    .line 391
    .line 392
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 393
    .line 394
    invoke-interface {v1, v0, v2, v12}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBar;IZ)V

    .line 395
    .line 396
    .line 397
    goto :goto_2

    .line 398
    :cond_11
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k1:Z

    .line 399
    .line 400
    if-nez v2, :cond_12

    .line 401
    .line 402
    cmpg-float v2, v4, v5

    .line 403
    .line 404
    if-gtz v2, :cond_1f

    .line 405
    .line 406
    :cond_12
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 407
    .line 408
    cmpl-float v2, v6, v2

    .line 409
    .line 410
    if-gtz v2, :cond_13

    .line 411
    .line 412
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setProgressBasedOnAngle(F)V

    .line 413
    .line 414
    .line 415
    :cond_13
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 416
    .line 417
    .line 418
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 419
    .line 420
    .line 421
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 422
    .line 423
    if-eqz v1, :cond_14

    .line 424
    .line 425
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 426
    .line 427
    invoke-interface {v1, v0, v2, v12}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBar;IZ)V

    .line 428
    .line 429
    .line 430
    :cond_14
    :goto_2
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C1:F

    .line 431
    .line 432
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b2:F

    .line 433
    .line 434
    goto/16 :goto_3

    .line 435
    .line 436
    :cond_15
    return v11

    .line 437
    :cond_16
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 438
    .line 439
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 440
    .line 441
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 442
    .line 443
    .line 444
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 445
    .line 446
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 447
    .line 448
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 449
    .line 450
    .line 451
    iget-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 452
    .line 453
    if-eqz v1, :cond_17

    .line 454
    .line 455
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 456
    .line 457
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 458
    .line 459
    .line 460
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 461
    .line 462
    if-eqz v1, :cond_1f

    .line 463
    .line 464
    invoke-interface {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;->b(Lcom/auraudio/music/ui/widgets/CircularSeekBar;)V

    .line 465
    .line 466
    .line 467
    goto/16 :goto_3

    .line 468
    .line 469
    :cond_17
    return v11

    .line 470
    :cond_18
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->s:F

    .line 471
    .line 472
    const v13, 0x44bb8000    # 1500.0f

    .line 473
    .line 474
    .line 475
    mul-float v10, v10, v13

    .line 476
    .line 477
    float-to-double v13, v10

    .line 478
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x2:F

    .line 479
    .line 480
    iget v15, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q2:F

    .line 481
    .line 482
    invoke-static {v10, v15}, Ljava/lang/Math;->max(FF)F

    .line 483
    .line 484
    .line 485
    move-result v10

    .line 486
    float-to-double v11, v10

    .line 487
    mul-double v11, v11, v8

    .line 488
    .line 489
    div-double/2addr v13, v11

    .line 490
    double-to-float v8, v13

    .line 491
    iget v9, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y2:F

    .line 492
    .line 493
    sub-float/2addr v1, v9

    .line 494
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g2:F

    .line 495
    .line 496
    cmpg-float v2, v1, v2

    .line 497
    .line 498
    if-gez v2, :cond_19

    .line 499
    .line 500
    add-float/2addr v1, v6

    .line 501
    :cond_19
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->g2:F

    .line 502
    .line 503
    sub-float/2addr v6, v1

    .line 504
    iput v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h2:F

    .line 505
    .line 506
    cmpl-float v2, v4, v7

    .line 507
    .line 508
    if-ltz v2, :cond_1c

    .line 509
    .line 510
    cmpg-float v7, v4, v5

    .line 511
    .line 512
    if-gtz v7, :cond_1c

    .line 513
    .line 514
    cmpg-float v1, v1, v8

    .line 515
    .line 516
    if-lez v1, :cond_1a

    .line 517
    .line 518
    cmpg-float v1, v6, v8

    .line 519
    .line 520
    if-gtz v1, :cond_1c

    .line 521
    .line 522
    :cond_1a
    invoke-direct {v0, v9}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setProgressBasedOnAngle(F)V

    .line 523
    .line 524
    .line 525
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C1:F

    .line 526
    .line 527
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b2:F

    .line 528
    .line 529
    const/4 v1, 0x1

    .line 530
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p2:Z

    .line 531
    .line 532
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 533
    .line 534
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    .line 535
    .line 536
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 537
    .line 538
    .line 539
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 540
    .line 541
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->D:I

    .line 542
    .line 543
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 544
    .line 545
    .line 546
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 547
    .line 548
    .line 549
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 550
    .line 551
    .line 552
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 553
    .line 554
    if-eqz v1, :cond_1b

    .line 555
    .line 556
    invoke-interface {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBar;)V

    .line 557
    .line 558
    .line 559
    :cond_1b
    const/4 v1, 0x1

    .line 560
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 561
    .line 562
    const/4 v1, 0x0

    .line 563
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->x1:Z

    .line 564
    .line 565
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q1:Z

    .line 566
    .line 567
    goto :goto_3

    .line 568
    :cond_1c
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h3:I

    .line 569
    .line 570
    int-to-float v1, v1

    .line 571
    cmpg-float v1, v4, v1

    .line 572
    .line 573
    if-gez v1, :cond_1d

    .line 574
    .line 575
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h4:Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;

    .line 576
    .line 577
    invoke-interface {v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;->onClick()V

    .line 578
    .line 579
    .line 580
    goto :goto_3

    .line 581
    :cond_1d
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C1:F

    .line 582
    .line 583
    iget v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->M:F

    .line 584
    .line 585
    cmpl-float v1, v1, v6

    .line 586
    .line 587
    if-lez v1, :cond_1e

    .line 588
    .line 589
    const/4 v1, 0x0

    .line 590
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 591
    .line 592
    return v1

    .line 593
    :cond_1e
    if-ltz v2, :cond_21

    .line 594
    .line 595
    cmpg-float v1, v4, v5

    .line 596
    .line 597
    if-gtz v1, :cond_21

    .line 598
    .line 599
    :cond_1f
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    if-ne v1, v3, :cond_20

    .line 604
    .line 605
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 606
    .line 607
    .line 608
    move-result-object v1

    .line 609
    if-eqz v1, :cond_20

    .line 610
    .line 611
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 612
    .line 613
    .line 614
    move-result-object v1

    .line 615
    const/4 v2, 0x1

    .line 616
    invoke-interface {v1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 617
    .line 618
    .line 619
    goto :goto_4

    .line 620
    :cond_20
    const/4 v2, 0x1

    .line 621
    :goto_4
    return v2

    .line 622
    :cond_21
    const/4 v1, 0x0

    .line 623
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y1:Z

    .line 624
    .line 625
    return v1
.end method

.method public setCircleColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->E:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setCircleFillColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->H:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->i:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setCircleProgressColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->j:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setLockEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->p1:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMax(I)V
    .locals 2

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v1, p0, v0, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBar;IZ)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->k0:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public setOnPlayClickListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->h4:Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayBitmap(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b4:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPlayStatus(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b4:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-void
.end method

.method public setPointerAlpha(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xff

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->K:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setPointerAlphaOnTouch(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xff

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->L:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public setPointerColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->y:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setPointerHaloColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->z:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->n:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setProgress(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->b1:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {v0, p0, p1, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBar;IZ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->l()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public setStart(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->C:Z

    .line 2
    .line 3
    return-void
.end method

.method public setTemp(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V2:I

    .line 2
    .line 3
    return-void
.end method

.method public setTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->V3:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setradious(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->q:F

    .line 2
    .line 3
    return-void
.end method
