.class public Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;,
        Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;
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

.field public static final jb:Ljava/lang/String; = "CircularSeekBarN6"


# instance fields
.field public C:Z

.field public C1:F

.field public C2:[F

.field public D:I

.field public E:I

.field public H:I

.field public I:I

.field public I1:F

.field public I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

.field public I4:Landroid/graphics/Bitmap;

.field public K:I

.field public L:I

.field public M:F

.field public O:F

.field public Q:Landroid/graphics/Path;

.field public T:Landroid/graphics/Path;

.field public T1:F

.field public V1:F

.field public V2:I

.field public V3:Landroid/graphics/Bitmap;

.field public final a:F

.field public final b:F

.field public b1:I

.field public b2:F

.field public b4:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;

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

.field public h4:I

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
    sput v4, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Ya:I

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sput v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Za:I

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
    sput v4, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->ab:I

    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sput v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->bb:I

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

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    const/high16 v0, 0x42400000    # 48.0f

    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b:F

    .line 4
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 5
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Za:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

    .line 6
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->ab:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C:Z

    .line 8
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->bb:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I

    const v1, -0xbbbbbc

    .line 9
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

    .line 10
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I

    .line 11
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Ya:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

    const/16 v1, 0x87

    .line 12
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    const/16 v1, 0x64

    .line 13
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

    const/4 v1, 0x1

    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 15
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    const/4 v1, 0x2

    .line 18
    new-array v1, v1, [F

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C2:[F

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V2:I

    const/16 v1, 0x50

    .line 20
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h3:I

    const/16 v1, 0x9

    .line 21
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q3:I

    const/16 v1, 0xc

    .line 22
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h4:I

    .line 23
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c:Landroid/content/Context;

    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 25
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    const/high16 v0, 0x42400000    # 48.0f

    .line 27
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b:F

    .line 28
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 29
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Za:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

    .line 30
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->ab:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C:Z

    .line 32
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->bb:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I

    const v1, -0xbbbbbc

    .line 33
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

    .line 34
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I

    .line 35
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Ya:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

    const/16 v1, 0x87

    .line 36
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    const/16 v1, 0x64

    .line 37
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

    const/4 v1, 0x1

    .line 38
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 39
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 40
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 41
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    const/4 v1, 0x2

    .line 42
    new-array v1, v1, [F

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C2:[F

    .line 43
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V2:I

    const/16 v1, 0x50

    .line 44
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h3:I

    const/16 v1, 0x9

    .line 45
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q3:I

    const/16 v1, 0xc

    .line 46
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h4:I

    .line 47
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c:Landroid/content/Context;

    .line 48
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 49
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    const/high16 v0, 0x42400000    # 48.0f

    .line 51
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b:F

    .line 52
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 53
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Za:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

    .line 54
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->ab:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    const/4 v0, 0x0

    .line 55
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C:Z

    .line 56
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->bb:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I

    const v1, -0xbbbbbc

    .line 57
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

    .line 58
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I

    .line 59
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Ya:I

    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

    const/16 v1, 0x87

    .line 60
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    const/16 v1, 0x64

    .line 61
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

    const/4 v1, 0x1

    .line 62
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 63
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 64
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 65
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    const/4 v1, 0x2

    .line 66
    new-array v1, v1, [F

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C2:[F

    .line 67
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V2:I

    const/16 v0, 0x50

    .line 68
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h3:I

    const/16 v0, 0x9

    .line 69
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q3:I

    const/16 v0, 0xc

    .line 70
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h4:I

    .line 71
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c:Landroid/content/Context;

    .line 72
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private setProgressBasedOnAngle(F)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y2:F

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c()V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

    .line 7
    .line 8
    int-to-float p1, p1

    .line 9
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->O:F

    .line 10
    .line 11
    mul-float p1, p1, v0

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

    .line 9
    .line 10
    mul-float v0, v0, v1

    .line 11
    .line 12
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

    .line 13
    .line 14
    add-float/2addr v0, v1

    .line 15
    const/high16 v1, 0x43b40000    # 360.0f

    .line 16
    .line 17
    rem-float/2addr v0, v1

    .line 18
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y2:F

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
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->T:Landroid/graphics/Path;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C2:[F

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
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Q:Landroid/graphics/Path;

    .line 25
    .line 26
    invoke-direct {v0, v1, v2}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C2:[F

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y2:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->O:F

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->O:F

    .line 17
    .line 18
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->w:F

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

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
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public e(Landroid/graphics/Canvas;FF)V
    .locals 7

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/graphics/Path;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 14
    .line 15
    .line 16
    add-float v3, p2, p3

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/high16 v5, 0x43a50000    # 330.0f

    .line 20
    .line 21
    cmpg-float v6, v3, v5

    .line 22
    .line 23
    if-gez v6, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v4, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 32
    .line 33
    invoke-virtual {v0, v1, p2, p3}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I4:Landroid/graphics/Bitmap;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    neg-int p3, p3

    .line 49
    div-int/lit8 p3, p3, 0x2

    .line 50
    .line 51
    int-to-float p3, p3

    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    neg-int v0, v0

    .line 57
    div-int/lit8 v0, v0, 0x2

    .line 58
    .line 59
    add-int/lit8 v0, v0, -0xf

    .line 60
    .line 61
    int-to-float v0, v0

    .line 62
    invoke-virtual {p1, p2, p3, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v4, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 76
    .line 77
    .line 78
    iget-object p3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 79
    .line 80
    sub-float v6, v5, p2

    .line 81
    .line 82
    invoke-virtual {v0, p3, p2, v6}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I4:Landroid/graphics/Bitmap;

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 94
    .line 95
    .line 96
    move-result p3

    .line 97
    neg-int p3, p3

    .line 98
    div-int/lit8 p3, p3, 0x2

    .line 99
    .line 100
    int-to-float p3, p3

    .line 101
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    neg-int v0, v0

    .line 106
    div-int/lit8 v0, v0, 0x2

    .line 107
    .line 108
    add-int/lit8 v0, v0, -0xf

    .line 109
    .line 110
    int-to-float v0, v0

    .line 111
    invoke-virtual {p1, p2, p3, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v4, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 121
    .line 122
    .line 123
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 124
    .line 125
    sub-float/2addr v3, v5

    .line 126
    invoke-virtual {v1, p2, v5, v3}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 133
    .line 134
    .line 135
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I4:Landroid/graphics/Bitmap;

    .line 136
    .line 137
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 138
    .line 139
    .line 140
    move-result p3

    .line 141
    neg-int p3, p3

    .line 142
    div-int/lit8 p3, p3, 0x2

    .line 143
    .line 144
    int-to-float p3, p3

    .line 145
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    neg-int v0, v0

    .line 150
    div-int/lit8 v0, v0, 0x2

    .line 151
    .line 152
    add-int/lit8 v0, v0, -0xf

    .line 153
    .line 154
    int-to-float v0, v0

    .line 155
    invoke-virtual {p1, p2, p3, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 159
    .line 160
    .line 161
    :goto_0
    return-void
.end method

.method public final f(Landroid/util/AttributeSet;I)V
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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->g(Landroid/content/res/TypedArray;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final g(Landroid/content/res/TypedArray;)V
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
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 9
    .line 10
    mul-float v0, v0, v2

    .line 11
    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q:F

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
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 20
    .line 21
    mul-float v0, v0, v1

    .line 22
    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->r:F

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c:Landroid/content/Context;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c:Landroid/content/Context;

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q:F

    .line 46
    .line 47
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->r:F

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
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 58
    .line 59
    mul-float v0, v0, v2

    .line 60
    .line 61
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->s:F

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
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 72
    .line 73
    mul-float v0, v0, v2

    .line 74
    .line 75
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->t:F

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
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 84
    .line 85
    mul-float v0, v0, v1

    .line 86
    .line 87
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->u:F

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
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 97
    .line 98
    mul-float v0, v0, v1

    .line 99
    .line 100
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :catch_0
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Za:I

    .line 118
    .line 119
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :catch_1
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->ab:I

    .line 137
    .line 138
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :catch_2
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->bb:I

    .line 156
    .line 157
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I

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
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I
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
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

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
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_4

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :catch_4
    sget v1, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Ya:I

    .line 193
    .line 194
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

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
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I
    :try_end_5
    .catch Ljava/lang/IllegalArgumentException; {:try_start_5 .. :try_end_5} :catch_5

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :catch_5
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I

    .line 211
    .line 212
    :cond_5
    :goto_5
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    .line 213
    .line 214
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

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
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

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
    iput v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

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
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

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
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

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
    iput-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->g1:Z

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
    iput-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h1:Z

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
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k1:Z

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
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->w:F

    .line 309
    .line 310
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->w:F

    .line 321
    .line 322
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    const v0, 0x7f080410

    .line 327
    .line 328
    .line 329
    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I4:Landroid/graphics/Bitmap;

    .line 334
    .line 335
    return-void
.end method

.method public getCircle()F
    .locals 2

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleFillColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleProgressColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I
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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerAlphaOnTouch()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerHaloColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    .line 2
    .line 3
    return v0
.end method

.method public getProgress()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->O:F

    .line 5
    .line 6
    mul-float v0, v0, v1

    .line 7
    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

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
    .locals 8

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->g:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V3:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    new-instance v0, Landroid/graphics/Paint;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f:Landroid/graphics/Paint;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f:Landroid/graphics/Paint;

    .line 36
    .line 37
    const/4 v2, -0x1

    .line 38
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f:Landroid/graphics/Paint;

    .line 42
    .line 43
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h4:I

    .line 44
    .line 45
    int-to-float v2, v2

    .line 46
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 47
    .line 48
    mul-float v2, v2, v3

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f:Landroid/graphics/Paint;

    .line 54
    .line 55
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f:Landroid/graphics/Paint;

    .line 61
    .line 62
    const/high16 v2, 0x3f000000    # 0.5f

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->f:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

    .line 90
    .line 91
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

    .line 97
    .line 98
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

    .line 104
    .line 105
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

    .line 111
    .line 112
    sget-object v3, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 113
    .line 114
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

    .line 118
    .line 119
    sget-object v4, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 120
    .line 121
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->d:Landroid/graphics/Paint;

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->d:Landroid/graphics/Paint;

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->d:Landroid/graphics/Paint;

    .line 151
    .line 152
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->d:Landroid/graphics/Paint;

    .line 156
    .line 157
    const/16 v5, 0x4b

    .line 158
    .line 159
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->d:Landroid/graphics/Paint;

    .line 163
    .line 164
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

    .line 165
    .line 166
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->d:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->e:Landroid/graphics/Paint;

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 184
    .line 185
    .line 186
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->e:Landroid/graphics/Paint;

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 189
    .line 190
    .line 191
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->e:Landroid/graphics/Paint;

    .line 192
    .line 193
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->e:Landroid/graphics/Paint;

    .line 197
    .line 198
    const/16 v6, 0x78

    .line 199
    .line 200
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->e:Landroid/graphics/Paint;

    .line 204
    .line 205
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

    .line 206
    .line 207
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->e:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->i:Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 223
    .line 224
    .line 225
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->i:Landroid/graphics/Paint;

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 228
    .line 229
    .line 230
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->i:Landroid/graphics/Paint;

    .line 231
    .line 232
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I

    .line 233
    .line 234
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 235
    .line 236
    .line 237
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->i:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

    .line 253
    .line 254
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 255
    .line 256
    .line 257
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

    .line 258
    .line 259
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

    .line 260
    .line 261
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 262
    .line 263
    .line 264
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

    .line 265
    .line 266
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

    .line 267
    .line 268
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 269
    .line 270
    .line 271
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

    .line 272
    .line 273
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 274
    .line 275
    .line 276
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

    .line 277
    .line 278
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 279
    .line 280
    .line 281
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

    .line 292
    .line 293
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 294
    .line 295
    .line 296
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

    .line 297
    .line 298
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 299
    .line 300
    .line 301
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

    .line 302
    .line 303
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

    .line 304
    .line 305
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 306
    .line 307
    .line 308
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

    .line 309
    .line 310
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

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
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

    .line 319
    .line 320
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 321
    .line 322
    .line 323
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

    .line 324
    .line 325
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 326
    .line 327
    .line 328
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

    .line 329
    .line 330
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 331
    .line 332
    .line 333
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k:Landroid/graphics/Paint;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->l:Landroid/graphics/Paint;

    .line 344
    .line 345
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

    .line 346
    .line 347
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 348
    .line 349
    .line 350
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->l:Landroid/graphics/Paint;

    .line 351
    .line 352
    new-instance v3, Landroid/graphics/BlurMaskFilter;

    .line 353
    .line 354
    const/high16 v4, 0x40a00000    # 5.0f

    .line 355
    .line 356
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

    .line 374
    .line 375
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 376
    .line 377
    .line 378
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

    .line 379
    .line 380
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 381
    .line 382
    .line 383
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

    .line 384
    .line 385
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 386
    .line 387
    .line 388
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

    .line 389
    .line 390
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

    .line 391
    .line 392
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 393
    .line 394
    .line 395
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

    .line 396
    .line 397
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->s:F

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 408
    .line 409
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

    .line 410
    .line 411
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 412
    .line 413
    .line 414
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 415
    .line 416
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    .line 417
    .line 418
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 419
    .line 420
    .line 421
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 422
    .line 423
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    .line 424
    .line 425
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 426
    .line 427
    .line 428
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 429
    .line 430
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->u:F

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->o:Landroid/graphics/Paint;

    .line 441
    .line 442
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

    .line 443
    .line 444
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 445
    .line 446
    .line 447
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->o:Landroid/graphics/Paint;

    .line 448
    .line 449
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->u:F

    .line 450
    .line 451
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 452
    .line 453
    .line 454
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->o:Landroid/graphics/Paint;

    .line 455
    .line 456
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 457
    .line 458
    .line 459
    return-void
.end method

.method public final i()V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->Q:Landroid/graphics/Path;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 9
    .line 10
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

    .line 11
    .line 12
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->T:Landroid/graphics/Path;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 25
    .line 26
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

    .line 27
    .line 28
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->O:F

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final j()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c:Landroid/content/Context;

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q3:I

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
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c:Landroid/content/Context;

    .line 17
    .line 18
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q3:I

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
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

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

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 2
    .line 3
    return v0
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C:Z

    .line 2
    .line 3
    return v0
.end method

.method public m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->d()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->c()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->i()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 5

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
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C2:[F

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    aget v1, v0, v1

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    aget v0, v0, v2

    .line 32
    .line 33
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->s:F

    .line 34
    .line 35
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->t:F

    .line 36
    .line 37
    add-float/2addr v2, v3

    .line 38
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->u:F

    .line 39
    .line 40
    const/high16 v4, 0x40000000    # 2.0f

    .line 41
    .line 42
    div-float/2addr v3, v4

    .line 43
    add-float/2addr v2, v3

    .line 44
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->o:Landroid/graphics/Paint;

    .line 45
    .line 46
    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

    .line 50
    .line 51
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->O:F

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->e(Landroid/graphics/Canvas;FF)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onMeasure(II)V
    .locals 5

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
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h1:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0, p1, p1}, Landroid/view/View;->setMeasuredDimension(II)V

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
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

    .line 33
    .line 34
    iget p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->s:F

    .line 35
    .line 36
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->u:F

    .line 37
    .line 38
    const/high16 v1, 0x43c80000    # 400.0f

    .line 39
    .line 40
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 41
    .line 42
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 43
    .line 44
    iget-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->g1:Z

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->r:F

    .line 49
    .line 50
    sub-float v3, v2, p1

    .line 51
    .line 52
    sub-float/2addr v3, p2

    .line 53
    sub-float/2addr v3, v0

    .line 54
    const/high16 v4, 0x3fc00000    # 1.5f

    .line 55
    .line 56
    cmpg-float v3, v3, v1

    .line 57
    .line 58
    if-gez v3, :cond_1

    .line 59
    .line 60
    sub-float/2addr v2, p1

    .line 61
    sub-float/2addr v2, p2

    .line 62
    mul-float v3, v0, v4

    .line 63
    .line 64
    sub-float/2addr v2, v3

    .line 65
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 66
    .line 67
    :cond_1
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q:F

    .line 68
    .line 69
    sub-float v3, v2, p1

    .line 70
    .line 71
    sub-float/2addr v3, p2

    .line 72
    sub-float/2addr v3, v0

    .line 73
    cmpg-float v1, v3, v1

    .line 74
    .line 75
    if-gez v1, :cond_2

    .line 76
    .line 77
    sub-float/2addr v2, p1

    .line 78
    sub-float/2addr v2, p2

    .line 79
    mul-float v0, v0, v4

    .line 80
    .line 81
    sub-float/2addr v2, v0

    .line 82
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 83
    .line 84
    :cond_2
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h1:Z

    .line 85
    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 89
    .line 90
    iget p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 91
    .line 92
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 97
    .line 98
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 99
    .line 100
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

    .line 101
    .line 102
    .line 103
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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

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
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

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
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

    .line 18
    .line 19
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const-string v0, "PROGRESS"

    .line 23
    .line 24
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    const-string v0, "mCircleColor"

    .line 30
    .line 31
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

    .line 32
    .line 33
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    const-string v0, "mCircleProgressColor"

    .line 37
    .line 38
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    const-string v0, "mPointerColor"

    .line 44
    .line 45
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

    .line 46
    .line 47
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    const-string v0, "mPointerHaloColor"

    .line 51
    .line 52
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    .line 53
    .line 54
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    const-string v0, "mPointerHaloColorOnTouch"

    .line 58
    .line 59
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I

    .line 60
    .line 61
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    const-string v0, "mPointerAlpha"

    .line 65
    .line 66
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    .line 67
    .line 68
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    const-string v0, "mPointerAlphaOnTouch"

    .line 72
    .line 73
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    const-string v0, "lockEnabled"

    .line 79
    .line 80
    iget-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 81
    .line 82
    invoke-virtual {v1, v0, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 83
    .line 84
    .line 85
    return-object v1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    div-int/2addr v1, v2

    .line 11
    int-to-float v1, v1

    .line 12
    sub-float/2addr v0, v1

    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    div-int/2addr v3, v2

    .line 22
    int-to-float v3, v3

    .line 23
    sub-float/2addr v1, v3

    .line 24
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/graphics/RectF;->centerX()F

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    sub-float/2addr v3, v0

    .line 31
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x:Landroid/graphics/RectF;

    .line 32
    .line 33
    invoke-virtual {v4}, Landroid/graphics/RectF;->centerY()F

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    sub-float/2addr v4, v1

    .line 38
    float-to-double v5, v3

    .line 39
    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    .line 40
    .line 41
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    float-to-double v3, v4

    .line 46
    invoke-static {v3, v4, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 47
    .line 48
    .line 49
    move-result-wide v3

    .line 50
    add-double/2addr v5, v3

    .line 51
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    double-to-float v3, v3

    .line 56
    const/high16 v4, 0x42400000    # 48.0f

    .line 57
    .line 58
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->a:F

    .line 59
    .line 60
    mul-float v5, v5, v4

    .line 61
    .line 62
    iget v4, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p:F

    .line 63
    .line 64
    const/high16 v6, 0x40000000    # 2.0f

    .line 65
    .line 66
    cmpg-float v7, v4, v5

    .line 67
    .line 68
    if-gez v7, :cond_0

    .line 69
    .line 70
    div-float/2addr v5, v6

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    div-float v5, v4, v6

    .line 73
    .line 74
    :goto_0
    iget v4, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 75
    .line 76
    iget v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 77
    .line 78
    invoke-static {v4, v6}, Ljava/lang/Math;->max(FF)F

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    add-float/2addr v4, v5

    .line 83
    iget v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 84
    .line 85
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 86
    .line 87
    invoke-static {v6, v7}, Ljava/lang/Math;->min(FF)F

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    sub-float/2addr v6, v5

    .line 92
    float-to-double v7, v1

    .line 93
    float-to-double v0, v0

    .line 94
    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->atan2(DD)D

    .line 95
    .line 96
    .line 97
    move-result-wide v0

    .line 98
    const-wide v7, 0x400921fb54442d18L    # Math.PI

    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    div-double/2addr v0, v7

    .line 104
    const-wide v7, 0x4066800000000000L    # 180.0

    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    mul-double v0, v0, v7

    .line 110
    .line 111
    const-wide v7, 0x4076800000000000L    # 360.0

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    rem-double/2addr v0, v7

    .line 117
    double-to-float v0, v0

    .line 118
    const/4 v1, 0x0

    .line 119
    const/high16 v5, 0x43b40000    # 360.0f

    .line 120
    .line 121
    cmpg-float v7, v0, v1

    .line 122
    .line 123
    if-gez v7, :cond_1

    .line 124
    .line 125
    add-float/2addr v0, v5

    .line 126
    :cond_1
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->v:F

    .line 127
    .line 128
    sub-float v7, v0, v7

    .line 129
    .line 130
    iput v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C1:F

    .line 131
    .line 132
    cmpg-float v8, v7, v1

    .line 133
    .line 134
    if-gez v8, :cond_2

    .line 135
    .line 136
    add-float/2addr v7, v5

    .line 137
    :cond_2
    iput v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C1:F

    .line 138
    .line 139
    sub-float v7, v5, v7

    .line 140
    .line 141
    iput v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I1:F

    .line 142
    .line 143
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->w:F

    .line 144
    .line 145
    sub-float v7, v0, v7

    .line 146
    .line 147
    iput v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->T1:F

    .line 148
    .line 149
    cmpg-float v8, v7, v1

    .line 150
    .line 151
    if-gez v8, :cond_3

    .line 152
    .line 153
    add-float/2addr v7, v5

    .line 154
    :cond_3
    iput v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->T1:F

    .line 155
    .line 156
    sub-float v7, v5, v7

    .line 157
    .line 158
    iput v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V1:F

    .line 159
    .line 160
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h3:I

    .line 161
    .line 162
    int-to-float v7, v7

    .line 163
    cmpg-float v7, v3, v7

    .line 164
    .line 165
    if-gez v7, :cond_4

    .line 166
    .line 167
    iget-boolean v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C:Z

    .line 168
    .line 169
    if-nez v7, :cond_4

    .line 170
    .line 171
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;

    .line 172
    .line 173
    if-eqz v7, :cond_4

    .line 174
    .line 175
    invoke-interface {v7}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;->onClick()V

    .line 176
    .line 177
    .line 178
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    const/4 v8, 0x1

    .line 183
    const/4 v9, 0x0

    .line 184
    if-eqz v7, :cond_17

    .line 185
    .line 186
    if-eq v7, v8, :cond_15

    .line 187
    .line 188
    if-eq v7, v2, :cond_6

    .line 189
    .line 190
    const/4 v0, 0x3

    .line 191
    if-eq v7, v0, :cond_5

    .line 192
    .line 193
    goto/16 :goto_3

    .line 194
    .line 195
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 196
    .line 197
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 203
    .line 204
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    .line 205
    .line 206
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 207
    .line 208
    .line 209
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 210
    .line 211
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_3

    .line 215
    .line 216
    :cond_6
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 217
    .line 218
    if-eqz v1, :cond_14

    .line 219
    .line 220
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b2:F

    .line 221
    .line 222
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C1:F

    .line 223
    .line 224
    const/high16 v6, 0x43340000    # 180.0f

    .line 225
    .line 226
    cmpg-float v7, v1, v5

    .line 227
    .line 228
    if-gez v7, :cond_8

    .line 229
    .line 230
    sub-float v7, v5, v1

    .line 231
    .line 232
    cmpl-float v6, v7, v6

    .line 233
    .line 234
    if-lez v6, :cond_7

    .line 235
    .line 236
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 237
    .line 238
    if-nez v6, :cond_7

    .line 239
    .line 240
    iput-boolean v8, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 241
    .line 242
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 243
    .line 244
    goto :goto_1

    .line 245
    :cond_7
    iput-boolean v8, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_8
    sub-float v7, v1, v5

    .line 249
    .line 250
    cmpl-float v6, v7, v6

    .line 251
    .line 252
    if-lez v6, :cond_9

    .line 253
    .line 254
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 255
    .line 256
    if-eqz v6, :cond_9

    .line 257
    .line 258
    iput-boolean v8, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 259
    .line 260
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_9
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 264
    .line 265
    :goto_1
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 266
    .line 267
    if-eqz v6, :cond_a

    .line 268
    .line 269
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 270
    .line 271
    if-eqz v6, :cond_a

    .line 272
    .line 273
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 274
    .line 275
    :cond_a
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 276
    .line 277
    if-eqz v6, :cond_b

    .line 278
    .line 279
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 280
    .line 281
    if-nez v6, :cond_b

    .line 282
    .line 283
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 284
    .line 285
    :cond_b
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 286
    .line 287
    const/high16 v7, 0x42b40000    # 90.0f

    .line 288
    .line 289
    if-eqz v6, :cond_c

    .line 290
    .line 291
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 292
    .line 293
    if-nez v6, :cond_c

    .line 294
    .line 295
    iget v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I1:F

    .line 296
    .line 297
    cmpl-float v6, v6, v7

    .line 298
    .line 299
    if-lez v6, :cond_c

    .line 300
    .line 301
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 302
    .line 303
    :cond_c
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 304
    .line 305
    if-eqz v6, :cond_d

    .line 306
    .line 307
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 308
    .line 309
    if-eqz v6, :cond_d

    .line 310
    .line 311
    iget v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->T1:F

    .line 312
    .line 313
    cmpl-float v6, v6, v7

    .line 314
    .line 315
    if-lez v6, :cond_d

    .line 316
    .line 317
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 318
    .line 319
    :cond_d
    iget-boolean v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 320
    .line 321
    if-nez v6, :cond_e

    .line 322
    .line 323
    iget v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

    .line 324
    .line 325
    cmpl-float v7, v5, v6

    .line 326
    .line 327
    if-lez v7, :cond_e

    .line 328
    .line 329
    iget-boolean v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 330
    .line 331
    if-eqz v7, :cond_e

    .line 332
    .line 333
    cmpg-float v1, v1, v6

    .line 334
    .line 335
    if-gez v1, :cond_e

    .line 336
    .line 337
    iput-boolean v8, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 338
    .line 339
    :cond_e
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 340
    .line 341
    if-eqz v1, :cond_f

    .line 342
    .line 343
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 344
    .line 345
    if-eqz v1, :cond_f

    .line 346
    .line 347
    iput v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 348
    .line 349
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 353
    .line 354
    .line 355
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 356
    .line 357
    if-eqz v0, :cond_13

    .line 358
    .line 359
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 360
    .line 361
    invoke-interface {v0, p0, v1, v8}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;IZ)V

    .line 362
    .line 363
    .line 364
    goto :goto_2

    .line 365
    :cond_f
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 366
    .line 367
    if-eqz v1, :cond_10

    .line 368
    .line 369
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

    .line 370
    .line 371
    if-eqz v1, :cond_10

    .line 372
    .line 373
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

    .line 374
    .line 375
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 376
    .line 377
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

    .line 378
    .line 379
    .line 380
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 381
    .line 382
    .line 383
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 384
    .line 385
    if-eqz v0, :cond_13

    .line 386
    .line 387
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 388
    .line 389
    invoke-interface {v0, p0, v1, v8}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;IZ)V

    .line 390
    .line 391
    .line 392
    goto :goto_2

    .line 393
    :cond_10
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k1:Z

    .line 394
    .line 395
    if-nez v1, :cond_11

    .line 396
    .line 397
    cmpg-float v1, v3, v4

    .line 398
    .line 399
    if-gtz v1, :cond_1d

    .line 400
    .line 401
    :cond_11
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

    .line 402
    .line 403
    cmpl-float v1, v5, v1

    .line 404
    .line 405
    if-gtz v1, :cond_12

    .line 406
    .line 407
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->setProgressBasedOnAngle(F)V

    .line 408
    .line 409
    .line 410
    :cond_12
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

    .line 411
    .line 412
    .line 413
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 414
    .line 415
    .line 416
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 417
    .line 418
    if-eqz v0, :cond_13

    .line 419
    .line 420
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 421
    .line 422
    invoke-interface {v0, p0, v1, v8}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;IZ)V

    .line 423
    .line 424
    .line 425
    :cond_13
    :goto_2
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C1:F

    .line 426
    .line 427
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b2:F

    .line 428
    .line 429
    goto/16 :goto_3

    .line 430
    .line 431
    :cond_14
    return v9

    .line 432
    :cond_15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 433
    .line 434
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    .line 435
    .line 436
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 437
    .line 438
    .line 439
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 440
    .line 441
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    .line 442
    .line 443
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 444
    .line 445
    .line 446
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 447
    .line 448
    if-eqz v0, :cond_16

    .line 449
    .line 450
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 451
    .line 452
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 453
    .line 454
    .line 455
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 456
    .line 457
    if-eqz v0, :cond_1d

    .line 458
    .line 459
    invoke-interface {v0, p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;)V

    .line 460
    .line 461
    .line 462
    goto/16 :goto_3

    .line 463
    .line 464
    :cond_16
    return v9

    .line 465
    :cond_17
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x2:F

    .line 466
    .line 467
    iget v10, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q2:F

    .line 468
    .line 469
    invoke-static {v7, v10}, Ljava/lang/Math;->max(FF)F

    .line 470
    .line 471
    .line 472
    iget v7, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y2:F

    .line 473
    .line 474
    sub-float v10, v0, v7

    .line 475
    .line 476
    iput v10, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->g2:F

    .line 477
    .line 478
    cmpg-float v1, v10, v1

    .line 479
    .line 480
    if-gez v1, :cond_18

    .line 481
    .line 482
    add-float/2addr v10, v5

    .line 483
    :cond_18
    iput v10, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->g2:F

    .line 484
    .line 485
    sub-float/2addr v5, v10

    .line 486
    iput v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h2:F

    .line 487
    .line 488
    invoke-direct {p0, v7}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->setProgressBasedOnAngle(F)V

    .line 489
    .line 490
    .line 491
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C1:F

    .line 492
    .line 493
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b2:F

    .line 494
    .line 495
    iput-boolean v8, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p2:Z

    .line 496
    .line 497
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 498
    .line 499
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

    .line 500
    .line 501
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 502
    .line 503
    .line 504
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

    .line 505
    .line 506
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->D:I

    .line 507
    .line 508
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

    .line 512
    .line 513
    .line 514
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 515
    .line 516
    .line 517
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 518
    .line 519
    if-eqz v1, :cond_19

    .line 520
    .line 521
    invoke-interface {v1, p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->b(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;)V

    .line 522
    .line 523
    .line 524
    :cond_19
    iput-boolean v8, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 525
    .line 526
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 527
    .line 528
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 529
    .line 530
    new-instance v1, Ljava/lang/StringBuilder;

    .line 531
    .line 532
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 533
    .line 534
    .line 535
    const-string v5, "onTouchEvent: touch="

    .line 536
    .line 537
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 541
    .line 542
    .line 543
    const-string v5, "inner="

    .line 544
    .line 545
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    .line 548
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    const-string v5, "\nout="

    .line 552
    .line 553
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    const-string v5, "CircularSeekBarN6"

    .line 564
    .line 565
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 566
    .line 567
    .line 568
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h3:I

    .line 569
    .line 570
    int-to-float v1, v1

    .line 571
    cmpg-float v1, v3, v1

    .line 572
    .line 573
    if-gez v1, :cond_1a

    .line 574
    .line 575
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;

    .line 576
    .line 577
    if-eqz v0, :cond_1d

    .line 578
    .line 579
    invoke-interface {v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;->onClick()V

    .line 580
    .line 581
    .line 582
    goto :goto_3

    .line 583
    :cond_1a
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C1:F

    .line 584
    .line 585
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->M:F

    .line 586
    .line 587
    cmpl-float v1, v1, v5

    .line 588
    .line 589
    if-lez v1, :cond_1b

    .line 590
    .line 591
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 592
    .line 593
    return v9

    .line 594
    :cond_1b
    cmpl-float v1, v3, v6

    .line 595
    .line 596
    if-ltz v1, :cond_1d

    .line 597
    .line 598
    cmpg-float v1, v3, v4

    .line 599
    .line 600
    if-gtz v1, :cond_1d

    .line 601
    .line 602
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->setProgressBasedOnAngle(F)V

    .line 603
    .line 604
    .line 605
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C1:F

    .line 606
    .line 607
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b2:F

    .line 608
    .line 609
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

    .line 610
    .line 611
    .line 612
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 613
    .line 614
    .line 615
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 616
    .line 617
    if-eqz v0, :cond_1c

    .line 618
    .line 619
    invoke-interface {v0, p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->b(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;)V

    .line 620
    .line 621
    .line 622
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 623
    .line 624
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 625
    .line 626
    invoke-interface {v0, p0, v1, v8}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;IZ)V

    .line 627
    .line 628
    .line 629
    :cond_1c
    iput-boolean v8, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y1:Z

    .line 630
    .line 631
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q1:Z

    .line 632
    .line 633
    iput-boolean v9, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->x1:Z

    .line 634
    .line 635
    :cond_1d
    :goto_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 636
    .line 637
    .line 638
    move-result p1

    .line 639
    if-ne p1, v2, :cond_1e

    .line 640
    .line 641
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 642
    .line 643
    .line 644
    move-result-object p1

    .line 645
    if-eqz p1, :cond_1e

    .line 646
    .line 647
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 648
    .line 649
    .line 650
    move-result-object p1

    .line 651
    invoke-interface {p1, v8}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 652
    .line 653
    .line 654
    :cond_1e
    return v8
.end method

.method public setCircleColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->E:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->h:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->H:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->i:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->j:Landroid/graphics/Paint;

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
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->p1:Z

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v1, p0, v0, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;IZ)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->k0:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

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

.method public setOnPlayClickListener(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayBitmap(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V3:Landroid/graphics/Bitmap;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V3:Landroid/graphics/Bitmap;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->K:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->L:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public setPointerColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->y:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->z:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->n:Landroid/graphics/Paint;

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->b1:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->I2:Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {v0, p0, p1, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;IZ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->m()V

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
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->C:Z

    .line 2
    .line 3
    return-void
.end method

.method public setTemp(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->V2:I

    .line 2
    .line 3
    return-void
.end method

.method public setradious(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBarN6;->q:F

    .line 2
    .line 3
    return-void
.end method
