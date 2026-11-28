.class public Lcom/auraudio/music/ui/widgets/CircularSeekBar3;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;,
        Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;
    }
.end annotation


# static fields
.field public static final Sa:F = 30.0f

.field public static final Ta:F = 30.0f

.field public static final Ua:F = 7.0f

.field public static final Va:F = 6.0f

.field public static final Wa:F = 2.0f

.field public static final Xa:F = 5.0f

.field public static final Ya:F = 270.0f

.field public static final Za:F = 270.0f

.field public static final ab:I = 0x64

.field public static final bb:I = 0x0

.field public static final cb:I = -0xbbbbbc

.field public static final db:I

.field public static final eb:I

.field public static final fb:I

.field public static final gb:I

.field public static final hb:I = 0x0

.field public static final ib:I = 0x87

.field public static final jb:I = 0x64

.field public static final kb:Z = false

.field public static final lb:Z = true

.field public static final mb:Z = false

.field public static final nb:Z = true

.field public static final ob:Ljava/lang/String; = "CircularSeekBar3"


# instance fields
.field public C:F

.field public C1:Z

.field public C2:F

.field public D:F

.field public E:Landroid/graphics/RectF;

.field public H:I

.field public I:I

.field public I1:Z

.field public I2:Z

.field public I4:I

.field public K:Z

.field public L:I

.field public M:I

.field public O:I

.field public Q:I

.field public R4:I

.field public R8:Ljava/lang/String;

.field public T:I

.field public T1:Z

.field public V1:Z

.field public V2:F

.field public V3:[F

.field public final a:F

.field public final b:F

.field public b1:F

.field public b2:Z

.field public b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

.field public ba:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Landroid/content/Context;

.field public g:I

.field public g1:F

.field public g2:F

.field public h:I

.field public h1:Landroid/graphics/Path;

.field public h2:F

.field public h3:F

.field public h4:I

.field public h5:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;

.field public h6:I

.field public i:Landroid/graphics/Paint;

.field public j:Landroid/graphics/Paint;

.field public k:Landroid/graphics/Paint;

.field public k0:I

.field public k1:Landroid/graphics/Path;

.field public l:Landroid/graphics/Paint;

.field public m:Landroid/graphics/Paint;

.field public n:Landroid/graphics/Paint;

.field public o:Landroid/graphics/Paint;

.field public p:Landroid/graphics/Paint;

.field public p1:I

.field public p2:F

.field public q:Landroid/graphics/Paint;

.field public q1:I

.field public q2:F

.field public q3:F

.field public r:Landroid/graphics/Paint;

.field public s:Landroid/graphics/Paint;

.field public t:Landroid/graphics/Paint;

.field public u:F

.field public v:F

.field public w:F

.field public x:F

.field public x1:Z

.field public x2:F

.field public y:F

.field public y1:Z

.field public y2:F

.field public z:F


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
    sput v4, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->db:I

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sput v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->eb:I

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
    sput v4, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->fb:I

    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sput v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->gb:I

    .line 34
    .line 35
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    const/high16 p1, 0x428c0000    # 70.0f

    .line 3
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b:F

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->d:Z

    .line 6
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->e:Z

    .line 7
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

    .line 8
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->eb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 9
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->fb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 10
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->K:Z

    .line 11
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->gb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I

    const v0, -0xbbbbbc

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 13
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I

    .line 14
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->db:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    const/16 v0, 0x87

    .line 15
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    const/16 v0, 0x64

    .line 16
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 19
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 20
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    const/4 v0, 0x2

    .line 21
    new-array v0, v0, [F

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V3:[F

    .line 22
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h4:I

    const/16 v0, 0x50

    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I4:I

    const/16 v0, 0x9

    .line 24
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->R4:I

    const/16 v0, 0xc

    .line 25
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h6:I

    .line 26
    const-string v0, ""

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->R8:Ljava/lang/String;

    .line 27
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->ba:Ljava/lang/String;

    const/4 v0, 0x0

    .line 28
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 29
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    const/high16 p1, 0x428c0000    # 70.0f

    .line 31
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b:F

    const/4 p1, 0x0

    .line 32
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 33
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->d:Z

    .line 34
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->e:Z

    .line 35
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

    .line 36
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->eb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 37
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->fb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 38
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->K:Z

    .line 39
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->gb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I

    const v0, -0xbbbbbc

    .line 40
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 41
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I

    .line 42
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->db:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    const/16 v0, 0x87

    .line 43
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    const/16 v0, 0x64

    .line 44
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 46
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 47
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 48
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    const/4 v0, 0x2

    .line 49
    new-array v0, v0, [F

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V3:[F

    .line 50
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h4:I

    const/16 v0, 0x50

    .line 51
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I4:I

    const/16 v0, 0x9

    .line 52
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->R4:I

    const/16 v0, 0xc

    .line 53
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h6:I

    .line 54
    const-string v0, ""

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->R8:Ljava/lang/String;

    .line 55
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->ba:Ljava/lang/String;

    .line 56
    invoke-virtual {p0, p2, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 57
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    const/high16 p1, 0x428c0000    # 70.0f

    .line 59
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b:F

    const/4 p1, 0x0

    .line 60
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 61
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->d:Z

    .line 62
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->e:Z

    .line 63
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

    .line 64
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->eb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 65
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->fb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 66
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->K:Z

    .line 67
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->gb:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I

    const v0, -0xbbbbbc

    .line 68
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 69
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I

    .line 70
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->db:I

    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    const/16 v0, 0x87

    .line 71
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    const/16 v0, 0x64

    .line 72
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    const/4 v0, 0x1

    .line 73
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 74
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 75
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 76
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    const/4 v0, 0x2

    .line 77
    new-array v0, v0, [F

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V3:[F

    .line 78
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h4:I

    const/16 p1, 0x50

    .line 79
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I4:I

    const/16 p1, 0x9

    .line 80
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->R4:I

    const/16 p1, 0xc

    .line 81
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h6:I

    .line 82
    const-string p1, ""

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->R8:Ljava/lang/String;

    .line 83
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->ba:Ljava/lang/String;

    .line 84
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private setProgressBasedOnAngle(F)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q3:F

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c()V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

    .line 7
    .line 8
    int-to-float p1, p1

    .line 9
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g1:F

    .line 10
    .line 11
    mul-float p1, p1, v0

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

    .line 9
    .line 10
    mul-float v0, v0, v1

    .line 11
    .line 12
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 13
    .line 14
    add-float/2addr v0, v1

    .line 15
    const/high16 v1, 0x43b40000    # 360.0f

    .line 16
    .line 17
    rem-float/2addr v0, v1

    .line 18
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q3:F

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
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k1:Landroid/graphics/Path;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V3:[F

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
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h1:Landroid/graphics/Path;

    .line 25
    .line 26
    invoke-direct {v0, v1, v2}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V3:[F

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q3:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g1:F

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g1:F

    .line 17
    .line 18
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->D:F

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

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
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final e(Ljava/lang/String;)I
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    const-string v0, "black"

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, "green"

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const p1, 0x7f0600d4

    .line 25
    .line 26
    .line 27
    return p1

    .line 28
    :cond_1
    const-string v0, "miku"

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const p1, 0x7f060354

    .line 37
    .line 38
    .line 39
    return p1

    .line 40
    :cond_2
    const p1, 0x7f060414

    .line 41
    .line 42
    .line 43
    return p1

    .line 44
    :cond_3
    :goto_0
    const p1, 0x7f060393

    .line 45
    .line 46
    .line 47
    return p1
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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g(Landroid/content/res/TypedArray;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h()V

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
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 9
    .line 10
    mul-float v0, v0, v2

    .line 11
    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->v:F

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
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 20
    .line 21
    mul-float v0, v0, v1

    .line 22
    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->w:F

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-float v0, v0

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/high16 v2, 0x42f00000    # 120.0f

    .line 39
    .line 40
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    int-to-float v1, v1

    .line 45
    sub-float/2addr v0, v1

    .line 46
    const/high16 v1, 0x40000000    # 2.0f

    .line 47
    .line 48
    div-float/2addr v0, v1

    .line 49
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->v:F

    .line 50
    .line 51
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->w:F

    .line 52
    .line 53
    const/16 v0, 0x11

    .line 54
    .line 55
    const/high16 v2, 0x40e00000    # 7.0f

    .line 56
    .line 57
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 62
    .line 63
    mul-float v0, v0, v2

    .line 64
    .line 65
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x:F

    .line 66
    .line 67
    const/16 v0, 0x10

    .line 68
    .line 69
    const/high16 v2, 0x40c00000    # 6.0f

    .line 70
    .line 71
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 76
    .line 77
    mul-float v0, v0, v2

    .line 78
    .line 79
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->y:F

    .line 80
    .line 81
    const/16 v0, 0xd

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 88
    .line 89
    mul-float v0, v0, v1

    .line 90
    .line 91
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->z:F

    .line 92
    .line 93
    const/4 v0, 0x3

    .line 94
    const/high16 v1, 0x40a00000    # 5.0f

    .line 95
    .line 96
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 101
    .line 102
    mul-float v0, v0, v1

    .line 103
    .line 104
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

    .line 105
    .line 106
    const/16 v0, 0xc

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_0

    .line 113
    .line 114
    :try_start_0
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :catch_0
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->eb:I

    .line 122
    .line 123
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 124
    .line 125
    :cond_0
    :goto_0
    const/16 v0, 0xe

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_1

    .line 132
    .line 133
    :try_start_1
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :catch_1
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->fb:I

    .line 141
    .line 142
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 143
    .line 144
    :cond_1
    :goto_1
    const/16 v0, 0xf

    .line 145
    .line 146
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_2

    .line 151
    .line 152
    :try_start_2
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :catch_2
    sget v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->gb:I

    .line 160
    .line 161
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I

    .line 162
    .line 163
    :cond_2
    :goto_2
    const/4 v0, 0x0

    .line 164
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    if-eqz v1, :cond_3

    .line 169
    .line 170
    :try_start_3
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_3

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :catch_3
    const v1, -0xbbbbbc

    .line 178
    .line 179
    .line 180
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 181
    .line 182
    :cond_3
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-static {v2}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->e(Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    .line 207
    .line 208
    const/4 v1, 0x1

    .line 209
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    if-eqz v2, :cond_4

    .line 214
    .line 215
    :try_start_4
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_4

    .line 220
    .line 221
    goto :goto_4

    .line 222
    :catch_4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I

    .line 223
    .line 224
    :cond_4
    :goto_4
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 225
    .line 226
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    .line 231
    .line 232
    const/16 v2, 0xb

    .line 233
    .line 234
    const/16 v3, 0x64

    .line 235
    .line 236
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    .line 241
    .line 242
    const/16 v4, 0xff

    .line 243
    .line 244
    if-gt v2, v4, :cond_5

    .line 245
    .line 246
    if-gez v2, :cond_6

    .line 247
    .line 248
    :cond_5
    iput v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    .line 249
    .line 250
    :cond_6
    const/16 v2, 0x9

    .line 251
    .line 252
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

    .line 257
    .line 258
    const/16 v2, 0x12

    .line 259
    .line 260
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 265
    .line 266
    const/16 v2, 0x14

    .line 267
    .line 268
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    iput-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x1:Z

    .line 273
    .line 274
    const/16 v2, 0x8

    .line 275
    .line 276
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    iput-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->y1:Z

    .line 281
    .line 282
    const/16 v2, 0xa

    .line 283
    .line 284
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C1:Z

    .line 289
    .line 290
    const/4 v0, 0x7

    .line 291
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 296
    .line 297
    const/16 v0, 0x13

    .line 298
    .line 299
    const/high16 v1, 0x43870000    # 270.0f

    .line 300
    .line 301
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    const/high16 v2, 0x43b40000    # 360.0f

    .line 306
    .line 307
    rem-float/2addr v0, v2

    .line 308
    add-float/2addr v0, v2

    .line 309
    rem-float/2addr v0, v2

    .line 310
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 311
    .line 312
    const/4 v0, 0x6

    .line 313
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 314
    .line 315
    .line 316
    move-result p1

    .line 317
    rem-float/2addr p1, v2

    .line 318
    add-float/2addr p1, v2

    .line 319
    rem-float/2addr p1, v2

    .line 320
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->D:F

    .line 321
    .line 322
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 323
    .line 324
    cmpl-float v0, v0, p1

    .line 325
    .line 326
    if-nez v0, :cond_7

    .line 327
    .line 328
    const v0, 0x3dcccccd    # 0.1f

    .line 329
    .line 330
    .line 331
    sub-float/2addr p1, v0

    .line 332
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->D:F

    .line 333
    .line 334
    :cond_7
    return-void
.end method

.method public getCircle()F
    .locals 2

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleFillColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleProgressColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    .line 2
    .line 3
    return v0
.end method

.method public getCircleRadiu()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I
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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerAlphaOnTouch()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointerHaloColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 2
    .line 3
    return v0
.end method

.method public getProgress()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g1:F

    .line 5
    .line 6
    mul-float v0, v0, v1

    .line 7
    .line 8
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->l:Landroid/graphics/Paint;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k:Landroid/graphics/Paint;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k:Landroid/graphics/Paint;

    .line 23
    .line 24
    const/4 v2, -0x1

    .line 25
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k:Landroid/graphics/Paint;

    .line 29
    .line 30
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h6:I

    .line 31
    .line 32
    int-to-float v2, v2

    .line 33
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 34
    .line 35
    mul-float v2, v2, v3

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k:Landroid/graphics/Paint;

    .line 41
    .line 42
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k:Landroid/graphics/Paint;

    .line 48
    .line 49
    const/high16 v2, 0x3f000000    # 0.5f

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k:Landroid/graphics/Paint;

    .line 55
    .line 56
    const/16 v2, 0xc8

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Landroid/graphics/Paint;

    .line 62
    .line 63
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 77
    .line 78
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 84
    .line 85
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 91
    .line 92
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 98
    .line 99
    sget-object v3, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 100
    .line 101
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 105
    .line 106
    sget-object v4, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 107
    .line 108
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Landroid/graphics/Paint;

    .line 112
    .line 113
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 114
    .line 115
    .line 116
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->i:Landroid/graphics/Paint;

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->i:Landroid/graphics/Paint;

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 124
    .line 125
    .line 126
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->i:Landroid/graphics/Paint;

    .line 127
    .line 128
    const/high16 v5, -0x1000000

    .line 129
    .line 130
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->i:Landroid/graphics/Paint;

    .line 134
    .line 135
    const/16 v6, 0x4b

    .line 136
    .line 137
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->i:Landroid/graphics/Paint;

    .line 141
    .line 142
    iget v6, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

    .line 143
    .line 144
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->i:Landroid/graphics/Paint;

    .line 148
    .line 149
    sget-object v6, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 150
    .line 151
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 152
    .line 153
    .line 154
    new-instance v0, Landroid/graphics/Paint;

    .line 155
    .line 156
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 157
    .line 158
    .line 159
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->j:Landroid/graphics/Paint;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->j:Landroid/graphics/Paint;

    .line 165
    .line 166
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->j:Landroid/graphics/Paint;

    .line 170
    .line 171
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->j:Landroid/graphics/Paint;

    .line 175
    .line 176
    const/16 v5, 0x78

    .line 177
    .line 178
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->j:Landroid/graphics/Paint;

    .line 182
    .line 183
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

    .line 184
    .line 185
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 186
    .line 187
    .line 188
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->j:Landroid/graphics/Paint;

    .line 189
    .line 190
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 191
    .line 192
    .line 193
    new-instance v0, Landroid/graphics/Paint;

    .line 194
    .line 195
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 196
    .line 197
    .line 198
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n:Landroid/graphics/Paint;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n:Landroid/graphics/Paint;

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n:Landroid/graphics/Paint;

    .line 209
    .line 210
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I

    .line 211
    .line 212
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 213
    .line 214
    .line 215
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n:Landroid/graphics/Paint;

    .line 216
    .line 217
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 218
    .line 219
    .line 220
    new-instance v0, Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 223
    .line 224
    .line 225
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 228
    .line 229
    .line 230
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 231
    .line 232
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 233
    .line 234
    .line 235
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 236
    .line 237
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    .line 238
    .line 239
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 240
    .line 241
    .line 242
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 243
    .line 244
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

    .line 245
    .line 246
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 247
    .line 248
    .line 249
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 250
    .line 251
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 252
    .line 253
    .line 254
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 255
    .line 256
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 257
    .line 258
    .line 259
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 260
    .line 261
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 262
    .line 263
    .line 264
    new-instance v0, Landroid/graphics/Paint;

    .line 265
    .line 266
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 267
    .line 268
    .line 269
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 270
    .line 271
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 272
    .line 273
    .line 274
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 275
    .line 276
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 277
    .line 278
    .line 279
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 280
    .line 281
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    .line 282
    .line 283
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 284
    .line 285
    .line 286
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 287
    .line 288
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

    .line 289
    .line 290
    const/high16 v7, 0x40000000    # 2.0f

    .line 291
    .line 292
    add-float/2addr v5, v7

    .line 293
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 294
    .line 295
    .line 296
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 297
    .line 298
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 299
    .line 300
    .line 301
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 302
    .line 303
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 304
    .line 305
    .line 306
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 307
    .line 308
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 309
    .line 310
    .line 311
    new-instance v0, Landroid/graphics/Paint;

    .line 312
    .line 313
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 314
    .line 315
    .line 316
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q:Landroid/graphics/Paint;

    .line 317
    .line 318
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 319
    .line 320
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 321
    .line 322
    .line 323
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q:Landroid/graphics/Paint;

    .line 324
    .line 325
    new-instance v3, Landroid/graphics/BlurMaskFilter;

    .line 326
    .line 327
    const/high16 v4, 0x40a00000    # 5.0f

    .line 328
    .line 329
    iget v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 330
    .line 331
    mul-float v5, v5, v4

    .line 332
    .line 333
    sget-object v4, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    .line 334
    .line 335
    invoke-direct {v3, v5, v4}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 339
    .line 340
    .line 341
    new-instance v0, Landroid/graphics/Paint;

    .line 342
    .line 343
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 344
    .line 345
    .line 346
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

    .line 347
    .line 348
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 349
    .line 350
    .line 351
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

    .line 352
    .line 353
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 354
    .line 355
    .line 356
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

    .line 357
    .line 358
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 359
    .line 360
    .line 361
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

    .line 362
    .line 363
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 364
    .line 365
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 366
    .line 367
    .line 368
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

    .line 369
    .line 370
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x:F

    .line 371
    .line 372
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 373
    .line 374
    .line 375
    new-instance v0, Landroid/graphics/Paint;

    .line 376
    .line 377
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 378
    .line 379
    .line 380
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 381
    .line 382
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

    .line 383
    .line 384
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 385
    .line 386
    .line 387
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 388
    .line 389
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 390
    .line 391
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 392
    .line 393
    .line 394
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 395
    .line 396
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    .line 397
    .line 398
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 399
    .line 400
    .line 401
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 402
    .line 403
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->z:F

    .line 404
    .line 405
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 406
    .line 407
    .line 408
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 409
    .line 410
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 411
    .line 412
    .line 413
    new-instance v0, Landroid/graphics/Paint;

    .line 414
    .line 415
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 416
    .line 417
    .line 418
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->t:Landroid/graphics/Paint;

    .line 419
    .line 420
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

    .line 421
    .line 422
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 423
    .line 424
    .line 425
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->t:Landroid/graphics/Paint;

    .line 426
    .line 427
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->z:F

    .line 428
    .line 429
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 430
    .line 431
    .line 432
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->t:Landroid/graphics/Paint;

    .line 433
    .line 434
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 435
    .line 436
    .line 437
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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h1:Landroid/graphics/Path;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

    .line 9
    .line 10
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 11
    .line 12
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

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
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k1:Landroid/graphics/Path;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

    .line 25
    .line 26
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 27
    .line 28
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g1:F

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

    .line 6
    .line 7
    neg-float v3, v0

    .line 8
    neg-float v4, v1

    .line 9
    invoke-virtual {v2, v3, v4, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 2
    .line 3
    return v0
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->K:Z

    .line 2
    .line 3
    return v0
.end method

.method public m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->d()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->j()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->i()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public n()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 3
    .line 4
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
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h1:Landroid/graphics/Path;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k1:Landroid/graphics/Path;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p:Landroid/graphics/Paint;

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k1:Landroid/graphics/Path;

    .line 36
    .line 37
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h1:Landroid/graphics/Path;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n:Landroid/graphics/Paint;

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V3:[F

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    aget v2, v0, v1

    .line 53
    .line 54
    const/4 v3, 0x1

    .line 55
    aget v0, v0, v3

    .line 56
    .line 57
    iget v4, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x:F

    .line 58
    .line 59
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 60
    .line 61
    invoke-virtual {p1, v2, v0, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 62
    .line 63
    .line 64
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 65
    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V3:[F

    .line 69
    .line 70
    aget v1, v0, v1

    .line 71
    .line 72
    aget v0, v0, v3

    .line 73
    .line 74
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x:F

    .line 75
    .line 76
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->y:F

    .line 77
    .line 78
    add-float/2addr v2, v3

    .line 79
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->z:F

    .line 80
    .line 81
    const/high16 v4, 0x40000000    # 2.0f

    .line 82
    .line 83
    div-float/2addr v3, v4

    .line 84
    add-float/2addr v2, v3

    .line 85
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->t:Landroid/graphics/Paint;

    .line 86
    .line 87
    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    :cond_0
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
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->y1:Z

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
    int-to-float p1, p2

    .line 33
    const/high16 p2, 0x40000000    # 2.0f

    .line 34
    .line 35
    div-float/2addr p1, p2

    .line 36
    iget p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

    .line 37
    .line 38
    sub-float/2addr p1, p2

    .line 39
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x:F

    .line 40
    .line 41
    sub-float/2addr p1, v0

    .line 42
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->z:F

    .line 43
    .line 44
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 45
    .line 46
    mul-float v3, v1, v2

    .line 47
    .line 48
    sub-float/2addr p1, v3

    .line 49
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 50
    .line 51
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

    .line 52
    .line 53
    iget-boolean v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x1:Z

    .line 54
    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->w:F

    .line 58
    .line 59
    sub-float v4, v3, p2

    .line 60
    .line 61
    sub-float/2addr v4, v0

    .line 62
    sub-float/2addr v4, v1

    .line 63
    cmpg-float v4, v4, p1

    .line 64
    .line 65
    if-gez v4, :cond_1

    .line 66
    .line 67
    sub-float/2addr v3, p2

    .line 68
    sub-float/2addr v3, v0

    .line 69
    mul-float v4, v1, v2

    .line 70
    .line 71
    sub-float/2addr v3, v4

    .line 72
    iput v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 73
    .line 74
    :cond_1
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->v:F

    .line 75
    .line 76
    sub-float v4, v3, p2

    .line 77
    .line 78
    sub-float/2addr v4, v0

    .line 79
    sub-float/2addr v4, v1

    .line 80
    cmpg-float p1, v4, p1

    .line 81
    .line 82
    if-gez p1, :cond_2

    .line 83
    .line 84
    sub-float/2addr v3, p2

    .line 85
    sub-float/2addr v3, v0

    .line 86
    mul-float v1, v1, v2

    .line 87
    .line 88
    sub-float/2addr v3, v1

    .line 89
    iput v3, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

    .line 90
    .line 91
    :cond_2
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->y1:Z

    .line 92
    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 96
    .line 97
    iget p2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

    .line 98
    .line 99
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 104
    .line 105
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

    .line 106
    .line 107
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

    .line 108
    .line 109
    .line 110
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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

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
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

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
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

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
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

    .line 18
    .line 19
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const-string v0, "PROGRESS"

    .line 23
    .line 24
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    const-string v0, "mCircleColor"

    .line 30
    .line 31
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 32
    .line 33
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    const-string v0, "mCircleProgressColor"

    .line 37
    .line 38
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    const-string v0, "mPointerColor"

    .line 44
    .line 45
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 46
    .line 47
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    const-string v0, "mPointerHaloColor"

    .line 51
    .line 52
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 53
    .line 54
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    const-string v0, "mPointerHaloColorOnTouch"

    .line 58
    .line 59
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I

    .line 60
    .line 61
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    const-string v0, "mPointerAlpha"

    .line 65
    .line 66
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    .line 67
    .line 68
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    const-string v0, "mPointerAlphaOnTouch"

    .line 72
    .line 73
    iget v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    const-string v0, "lockEnabled"

    .line 79
    .line 80
    iget-boolean v2, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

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
    iget-object v4, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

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
    iget-object v5, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->E:Landroid/graphics/RectF;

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
    const/high16 v5, 0x428c0000    # 70.0f

    .line 59
    .line 60
    iget v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->a:F

    .line 61
    .line 62
    mul-float v6, v6, v5

    .line 63
    .line 64
    iget v5, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->u:F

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
    iget v5, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 77
    .line 78
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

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
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 86
    .line 87
    iget v8, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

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
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C:F

    .line 129
    .line 130
    sub-float v10, v1, v10

    .line 131
    .line 132
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g2:F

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
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g2:F

    .line 140
    .line 141
    sub-float v10, v6, v10

    .line 142
    .line 143
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h2:F

    .line 144
    .line 145
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->D:F

    .line 146
    .line 147
    sub-float v10, v1, v10

    .line 148
    .line 149
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p2:F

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
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p2:F

    .line 157
    .line 158
    sub-float v10, v6, v10

    .line 159
    .line 160
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q2:F

    .line 161
    .line 162
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I4:I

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
    iget-boolean v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->K:Z

    .line 170
    .line 171
    if-nez v10, :cond_4

    .line 172
    .line 173
    iget-object v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h5:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;

    .line 174
    .line 175
    if-eqz v10, :cond_4

    .line 176
    .line 177
    invoke-interface {v10}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;->onClick()V

    .line 178
    .line 179
    .line 180
    :cond_4
    iget-boolean v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->K:Z

    .line 181
    .line 182
    const/4 v11, 0x0

    .line 183
    if-nez v10, :cond_5

    .line 184
    .line 185
    return v11

    .line 186
    :cond_5
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 187
    .line 188
    .line 189
    move-result v10

    .line 190
    const/4 v12, 0x1

    .line 191
    if-eqz v10, :cond_1d

    .line 192
    .line 193
    if-eq v10, v12, :cond_1a

    .line 194
    .line 195
    if-eq v10, v3, :cond_8

    .line 196
    .line 197
    const/4 v1, 0x3

    .line 198
    if-eq v10, v1, :cond_7

    .line 199
    .line 200
    :cond_6
    :goto_1
    const/4 v4, 0x1

    .line 201
    goto/16 :goto_5

    .line 202
    .line 203
    :cond_7
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 204
    .line 205
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    .line 206
    .line 207
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 208
    .line 209
    .line 210
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 211
    .line 212
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 213
    .line 214
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 215
    .line 216
    .line 217
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 218
    .line 219
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 220
    .line 221
    .line 222
    goto :goto_1

    .line 223
    :cond_8
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 224
    .line 225
    if-eqz v2, :cond_19

    .line 226
    .line 227
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g:I

    .line 228
    .line 229
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 230
    .line 231
    .line 232
    move-result v6

    .line 233
    float-to-int v6, v6

    .line 234
    sub-int/2addr v2, v6

    .line 235
    if-lez v2, :cond_9

    .line 236
    .line 237
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 238
    .line 239
    :cond_9
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 240
    .line 241
    if-nez v2, :cond_6

    .line 242
    .line 243
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x2:F

    .line 244
    .line 245
    iget v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g2:F

    .line 246
    .line 247
    const/high16 v7, 0x43340000    # 180.0f

    .line 248
    .line 249
    cmpg-float v8, v2, v6

    .line 250
    .line 251
    if-gez v8, :cond_b

    .line 252
    .line 253
    sub-float v8, v6, v2

    .line 254
    .line 255
    cmpl-float v7, v8, v7

    .line 256
    .line 257
    if-lez v7, :cond_a

    .line 258
    .line 259
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 260
    .line 261
    if-nez v7, :cond_a

    .line 262
    .line 263
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 264
    .line 265
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_a
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 269
    .line 270
    goto :goto_2

    .line 271
    :cond_b
    sub-float v8, v2, v6

    .line 272
    .line 273
    cmpl-float v7, v8, v7

    .line 274
    .line 275
    if-lez v7, :cond_c

    .line 276
    .line 277
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 278
    .line 279
    if-eqz v7, :cond_c

    .line 280
    .line 281
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 282
    .line 283
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 284
    .line 285
    goto :goto_2

    .line 286
    :cond_c
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 287
    .line 288
    :goto_2
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 289
    .line 290
    if-eqz v7, :cond_d

    .line 291
    .line 292
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 293
    .line 294
    if-eqz v7, :cond_d

    .line 295
    .line 296
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 297
    .line 298
    :cond_d
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 299
    .line 300
    if-eqz v7, :cond_e

    .line 301
    .line 302
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 303
    .line 304
    if-nez v7, :cond_e

    .line 305
    .line 306
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 307
    .line 308
    :cond_e
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 309
    .line 310
    const/high16 v8, 0x42b40000    # 90.0f

    .line 311
    .line 312
    if-eqz v7, :cond_f

    .line 313
    .line 314
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 315
    .line 316
    if-nez v7, :cond_f

    .line 317
    .line 318
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h2:F

    .line 319
    .line 320
    cmpl-float v7, v7, v8

    .line 321
    .line 322
    if-lez v7, :cond_f

    .line 323
    .line 324
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 325
    .line 326
    :cond_f
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 327
    .line 328
    if-eqz v7, :cond_10

    .line 329
    .line 330
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 331
    .line 332
    if-eqz v7, :cond_10

    .line 333
    .line 334
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p2:F

    .line 335
    .line 336
    cmpl-float v7, v7, v8

    .line 337
    .line 338
    if-lez v7, :cond_10

    .line 339
    .line 340
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 341
    .line 342
    :cond_10
    iget-boolean v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 343
    .line 344
    if-nez v7, :cond_11

    .line 345
    .line 346
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

    .line 347
    .line 348
    cmpl-float v8, v6, v7

    .line 349
    .line 350
    if-lez v8, :cond_11

    .line 351
    .line 352
    iget-boolean v8, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 353
    .line 354
    if-eqz v8, :cond_11

    .line 355
    .line 356
    cmpg-float v2, v2, v7

    .line 357
    .line 358
    if-gez v2, :cond_11

    .line 359
    .line 360
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 361
    .line 362
    iput v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 363
    .line 364
    :cond_11
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 365
    .line 366
    if-eqz v2, :cond_12

    .line 367
    .line 368
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 369
    .line 370
    if-eqz v2, :cond_12

    .line 371
    .line 372
    iput v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 373
    .line 374
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

    .line 375
    .line 376
    .line 377
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 378
    .line 379
    .line 380
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 381
    .line 382
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 383
    .line 384
    if-eqz v1, :cond_18

    .line 385
    .line 386
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 387
    .line 388
    invoke-interface {v1, v0, v2, v12}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V

    .line 389
    .line 390
    .line 391
    goto :goto_3

    .line 392
    :cond_12
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 393
    .line 394
    if-eqz v2, :cond_14

    .line 395
    .line 396
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

    .line 397
    .line 398
    if-eqz v2, :cond_14

    .line 399
    .line 400
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

    .line 401
    .line 402
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 403
    .line 404
    const/16 v2, 0x3e8

    .line 405
    .line 406
    if-ne v1, v2, :cond_13

    .line 407
    .line 408
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    float-to-int v1, v1

    .line 413
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g:I

    .line 414
    .line 415
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    float-to-int v1, v1

    .line 420
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h:I

    .line 421
    .line 422
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 423
    .line 424
    :cond_13
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

    .line 425
    .line 426
    .line 427
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 428
    .line 429
    .line 430
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 431
    .line 432
    if-eqz v1, :cond_18

    .line 433
    .line 434
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 435
    .line 436
    invoke-interface {v1, v0, v2, v12}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V

    .line 437
    .line 438
    .line 439
    goto :goto_3

    .line 440
    :cond_14
    iget-boolean v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C1:Z

    .line 441
    .line 442
    if-nez v2, :cond_15

    .line 443
    .line 444
    cmpg-float v2, v4, v5

    .line 445
    .line 446
    if-gtz v2, :cond_6

    .line 447
    .line 448
    :cond_15
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

    .line 449
    .line 450
    cmpl-float v2, v6, v2

    .line 451
    .line 452
    if-gtz v2, :cond_16

    .line 453
    .line 454
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgressBasedOnAngle(F)V

    .line 455
    .line 456
    .line 457
    :cond_16
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

    .line 458
    .line 459
    .line 460
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 461
    .line 462
    .line 463
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 464
    .line 465
    if-nez v1, :cond_17

    .line 466
    .line 467
    iput-boolean v12, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 468
    .line 469
    :cond_17
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 470
    .line 471
    if-eqz v2, :cond_18

    .line 472
    .line 473
    invoke-interface {v2, v0, v1, v12}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V

    .line 474
    .line 475
    .line 476
    :cond_18
    :goto_3
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g2:F

    .line 477
    .line 478
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x2:F

    .line 479
    .line 480
    goto/16 :goto_1

    .line 481
    .line 482
    :cond_19
    return v11

    .line 483
    :cond_1a
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 484
    .line 485
    if-nez v1, :cond_1b

    .line 486
    .line 487
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 488
    .line 489
    :cond_1b
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 490
    .line 491
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    .line 492
    .line 493
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 494
    .line 495
    .line 496
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 497
    .line 498
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 499
    .line 500
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 501
    .line 502
    .line 503
    iget-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 504
    .line 505
    if-eqz v1, :cond_1c

    .line 506
    .line 507
    iput-boolean v11, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 508
    .line 509
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 510
    .line 511
    .line 512
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 513
    .line 514
    if-eqz v1, :cond_6

    .line 515
    .line 516
    invoke-interface {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->a(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V

    .line 517
    .line 518
    .line 519
    goto/16 :goto_1

    .line 520
    .line 521
    :cond_1c
    return v11

    .line 522
    :cond_1d
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x:F

    .line 523
    .line 524
    const v13, 0x44bb8000    # 1500.0f

    .line 525
    .line 526
    .line 527
    mul-float v10, v10, v13

    .line 528
    .line 529
    float-to-double v13, v10

    .line 530
    iget v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h3:F

    .line 531
    .line 532
    iget v15, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V2:F

    .line 533
    .line 534
    invoke-static {v10, v15}, Ljava/lang/Math;->max(FF)F

    .line 535
    .line 536
    .line 537
    move-result v10

    .line 538
    float-to-double v11, v10

    .line 539
    mul-double v11, v11, v8

    .line 540
    .line 541
    div-double/2addr v13, v11

    .line 542
    double-to-float v8, v13

    .line 543
    iget v9, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q3:F

    .line 544
    .line 545
    sub-float v10, v1, v9

    .line 546
    .line 547
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->y2:F

    .line 548
    .line 549
    cmpg-float v2, v10, v2

    .line 550
    .line 551
    if-gez v2, :cond_1e

    .line 552
    .line 553
    add-float/2addr v10, v6

    .line 554
    :cond_1e
    iput v10, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->y2:F

    .line 555
    .line 556
    sub-float/2addr v6, v10

    .line 557
    iput v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->C2:F

    .line 558
    .line 559
    cmpl-float v2, v4, v7

    .line 560
    .line 561
    if-ltz v2, :cond_21

    .line 562
    .line 563
    cmpg-float v7, v4, v5

    .line 564
    .line 565
    if-gtz v7, :cond_21

    .line 566
    .line 567
    cmpg-float v7, v10, v8

    .line 568
    .line 569
    if-lez v7, :cond_1f

    .line 570
    .line 571
    cmpg-float v6, v6, v8

    .line 572
    .line 573
    if-gtz v6, :cond_21

    .line 574
    .line 575
    :cond_1f
    invoke-direct {v0, v9}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgressBasedOnAngle(F)V

    .line 576
    .line 577
    .line 578
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g2:F

    .line 579
    .line 580
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x2:F

    .line 581
    .line 582
    const/4 v1, 0x1

    .line 583
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I2:Z

    .line 584
    .line 585
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 586
    .line 587
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    .line 588
    .line 589
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 590
    .line 591
    .line 592
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

    .line 593
    .line 594
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->L:I

    .line 595
    .line 596
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 597
    .line 598
    .line 599
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

    .line 600
    .line 601
    .line 602
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 603
    .line 604
    .line 605
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 606
    .line 607
    if-eqz v1, :cond_20

    .line 608
    .line 609
    invoke-interface {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->b(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V

    .line 610
    .line 611
    .line 612
    :cond_20
    const/4 v1, 0x1

    .line 613
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 614
    .line 615
    const/4 v1, 0x0

    .line 616
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 617
    .line 618
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 619
    .line 620
    goto/16 :goto_1

    .line 621
    .line 622
    :cond_21
    iget v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I4:I

    .line 623
    .line 624
    int-to-float v6, v6

    .line 625
    cmpg-float v6, v4, v6

    .line 626
    .line 627
    if-gez v6, :cond_22

    .line 628
    .line 629
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h5:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;

    .line 630
    .line 631
    if-eqz v1, :cond_6

    .line 632
    .line 633
    invoke-interface {v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;->onClick()V

    .line 634
    .line 635
    .line 636
    goto/16 :goto_1

    .line 637
    .line 638
    :cond_22
    iget v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g2:F

    .line 639
    .line 640
    iget v7, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b1:F

    .line 641
    .line 642
    cmpl-float v6, v6, v7

    .line 643
    .line 644
    if-lez v6, :cond_23

    .line 645
    .line 646
    const/4 v6, 0x0

    .line 647
    iput-boolean v6, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 648
    .line 649
    return v6

    .line 650
    :cond_23
    if-ltz v2, :cond_6

    .line 651
    .line 652
    cmpg-float v2, v4, v5

    .line 653
    .line 654
    if-gtz v2, :cond_6

    .line 655
    .line 656
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgressBasedOnAngle(F)V

    .line 657
    .line 658
    .line 659
    iget v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->g2:F

    .line 660
    .line 661
    iput v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->x2:F

    .line 662
    .line 663
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

    .line 664
    .line 665
    .line 666
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 667
    .line 668
    .line 669
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 670
    .line 671
    if-eqz v1, :cond_24

    .line 672
    .line 673
    invoke-interface {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->b(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V

    .line 674
    .line 675
    .line 676
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 677
    .line 678
    iget v2, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 679
    .line 680
    const/4 v4, 0x1

    .line 681
    invoke-interface {v1, v0, v2, v4}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V

    .line 682
    .line 683
    .line 684
    goto :goto_4

    .line 685
    :cond_24
    const/4 v4, 0x1

    .line 686
    :goto_4
    iput-boolean v4, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b2:Z

    .line 687
    .line 688
    const/4 v1, 0x0

    .line 689
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T1:Z

    .line 690
    .line 691
    iput-boolean v1, v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->V1:Z

    .line 692
    .line 693
    :goto_5
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 694
    .line 695
    .line 696
    move-result v1

    .line 697
    if-ne v1, v3, :cond_25

    .line 698
    .line 699
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 700
    .line 701
    .line 702
    move-result-object v1

    .line 703
    if-eqz v1, :cond_25

    .line 704
    .line 705
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 706
    .line 707
    .line 708
    move-result-object v1

    .line 709
    invoke-interface {v1, v4}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 710
    .line 711
    .line 712
    :cond_25
    return v4
.end method

.method public setCircleColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->M:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->O:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->Q:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->o:Landroid/graphics/Paint;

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
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I1:Z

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
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v1, p0, v0, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->p1:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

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

.method public setOnPlayClickListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h5:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->T:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->k0:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public setPointerColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->H:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->r:Landroid/graphics/Paint;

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
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->I:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->s:Landroid/graphics/Paint;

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
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->c:Z

    .line 5
    .line 6
    :cond_0
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 7
    .line 8
    if-eq v1, p1, :cond_2

    .line 9
    .line 10
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->q1:I

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->b4:Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {v1, p0, p1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;->c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->m()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    :cond_2
    return-void
.end method

.method public setStart(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->K:Z

    .line 2
    .line 3
    return-void
.end method

.method public setTemp(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->h4:I

    .line 2
    .line 3
    return-void
.end method

.method public setradious(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->v:F

    .line 2
    .line 3
    return-void
.end method
