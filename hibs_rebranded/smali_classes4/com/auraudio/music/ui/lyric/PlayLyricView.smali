.class public Lcom/auraudio/music/ui/lyric/PlayLyricView;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/lyric/PlayLyricView$d;,
        Lcom/auraudio/music/ui/lyric/PlayLyricView$c;
    }
.end annotation


# static fields
.field public static final I4:I = -0x249d6

.field public static b4:I = 0x2d

.field public static h4:Z = false


# instance fields
.field public C:I

.field public C1:F

.field public C2:J

.field public D:Lcom/auraudio/music/ui/lyric/PlayLyricView$d;

.field public E:I

.field public H:I

.field public I:Landroid/graphics/Bitmap;

.field public I1:Landroid/widget/Scroller;

.field public I2:F

.field public K:Landroid/graphics/Bitmap;

.field public L:Landroid/content/Context;

.field public M:Landroid/graphics/Paint;

.field public O:I

.field public Q:Z

.field public T:Landroid/view/View$OnClickListener;

.field public T1:Landroid/view/VelocityTracker;

.field public V1:I

.field public V2:I

.field public V3:Landroid/os/Handler;

.field public a:Ljava/util/TreeMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeMap<",
            "Ljava/lang/Integer;",
            "LN6/L;",
            ">;"
        }
    .end annotation
.end field

.field public b:F

.field public b1:Landroid/view/View$OnClickListener;

.field public b2:I

.field public c:F

.field public d:F

.field public e:Z

.field public f:I

.field public final g:I

.field public g1:I

.field public g2:I

.field public final h:I

.field public h1:I

.field public h2:Lcom/auraudio/music/ui/lyric/PlayLyricView$c;

.field public h3:I

.field public i:I

.field public final j:I

.field public final k:I

.field public k0:Landroid/view/View$OnLongClickListener;

.field public k1:I

.field public l:F

.field public m:F

.field public n:F

.field public o:F

.field public p:Z

.field public p1:I

.field public p2:Z

.field public q:I

.field public q1:I

.field public q2:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LN6/T;",
            ">;"
        }
    .end annotation
.end field

.field public q3:I

.field public r:I

.field public s:I

.field public t:Landroid/graphics/Paint;

.field public u:Landroid/graphics/Paint;

.field public v:Landroid/graphics/Paint;

.field public w:Landroid/graphics/Paint;

.field public x:Landroid/graphics/LinearGradient;

.field public x1:F

.field public x2:LN6/L;

.field public y:Landroid/util/DisplayMetrics;

.field public y1:F

.field public y2:Z

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    const/4 v1, 0x0

    .line 3
    iput-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 4
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    const/4 v2, 0x1

    .line 5
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->g:I

    const/4 v3, 0x2

    .line 6
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h:I

    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->i:I

    const/16 v4, 0xb

    .line 8
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->j:I

    const/16 v4, 0xc

    .line 9
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k:I

    .line 10
    iput-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p:Z

    .line 11
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 12
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    const/16 v4, 0x28

    .line 13
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 14
    new-instance v5, Landroid/graphics/Paint;

    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    iput-object v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 15
    new-instance v5, Landroid/graphics/Paint;

    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    iput-object v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 16
    new-instance v5, Landroid/graphics/Paint;

    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    iput-object v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->v:Landroid/graphics/Paint;

    .line 17
    new-instance v5, Landroid/graphics/Paint;

    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    iput-object v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w:Landroid/graphics/Paint;

    .line 18
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->z:I

    .line 19
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C:I

    const/4 v5, -0x1

    .line 20
    iput v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 21
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 22
    iput-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 23
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->g1:I

    const v4, -0x249d6

    .line 24
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h1:I

    .line 25
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    const/16 v4, 0xc8

    .line 26
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p1:I

    const/16 v5, 0x12c

    .line 27
    iput v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q1:I

    .line 28
    iput-boolean v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p2:Z

    .line 29
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 30
    iput-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y2:Z

    const-wide/16 v5, 0x0

    .line 31
    iput-wide v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C2:J

    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I2:F

    .line 33
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V2:I

    .line 34
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 35
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q3:I

    .line 36
    new-instance v0, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;-><init>(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 37
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 39
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 40
    iput p2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    const/4 v0, 0x0

    .line 41
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 42
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    const/4 v1, 0x1

    .line 43
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->g:I

    const/4 v2, 0x2

    .line 44
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h:I

    .line 45
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->i:I

    const/16 v3, 0xb

    .line 46
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->j:I

    const/16 v3, 0xc

    .line 47
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k:I

    .line 48
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p:Z

    .line 49
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 50
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    const/16 v3, 0x28

    .line 51
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 52
    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    iput-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 53
    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    iput-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 54
    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    iput-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->v:Landroid/graphics/Paint;

    .line 55
    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    iput-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w:Landroid/graphics/Paint;

    .line 56
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->z:I

    .line 57
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C:I

    const/4 v4, -0x1

    .line 58
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 59
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 60
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 61
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->g1:I

    const v3, -0x249d6

    .line 62
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h1:I

    .line 63
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    const/16 v3, 0xc8

    .line 64
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p1:I

    const/16 v4, 0x12c

    .line 65
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q1:I

    .line 66
    iput-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p2:Z

    .line 67
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iput-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 68
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y2:Z

    const-wide/16 v4, 0x0

    .line 69
    iput-wide v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C2:J

    .line 70
    iput p2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I2:F

    .line 71
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V2:I

    .line 72
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 73
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q3:I

    .line 74
    new-instance p2, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;-><init>(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 75
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 76
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/lyric/PlayLyricView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/lyric/PlayLyricView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q3:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getDefColor()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 4
    .line 5
    const v2, 0x7f060414

    .line 6
    .line 7
    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->i(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const v2, 0x7f060030

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return v2

    .line 29
    :cond_2
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_5

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const v3, 0x7f060031

    .line 50
    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    return v3

    .line 55
    :cond_3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    return v3

    .line 62
    :cond_4
    return v2

    .line 63
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_6

    .line 72
    .line 73
    const v0, 0x7f060417

    .line 74
    .line 75
    .line 76
    return v0

    .line 77
    :cond_6
    return v2
.end method

.method private getDrawTime()LN6/L;
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 10
    .line 11
    sget v2, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 12
    .line 13
    add-int/2addr v1, v2

    .line 14
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 15
    .line 16
    add-int/2addr v1, v2

    .line 17
    div-int/2addr v0, v1

    .line 18
    int-to-float v0, v0

    .line 19
    float-to-int v1, v0

    .line 20
    int-to-float v2, v1

    .line 21
    sub-float/2addr v0, v2

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    :goto_0
    iget-object v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 26
    .line 27
    invoke-virtual {v5}, Ljava/util/TreeMap;->size()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-ge v4, v5, :cond_1

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 34
    .line 35
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v2, v5}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, LN6/L;

    .line 44
    .line 45
    iget v5, v2, LN6/L;->e:I

    .line 46
    .line 47
    if-lt v5, v1, :cond_0

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    :goto_1
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/util/TreeMap;->size()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-lt v1, v4, :cond_2

    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    add-int/lit8 v1, v1, -0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    if-gez v1, :cond_3

    .line 71
    .line 72
    const/4 v1, 0x0

    .line 73
    :cond_3
    :goto_2
    if-nez v2, :cond_4

    .line 74
    .line 75
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 76
    .line 77
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v2, v1}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    move-object v2, v1

    .line 86
    check-cast v2, LN6/L;

    .line 87
    .line 88
    :cond_4
    iget v1, v2, LN6/L;->b:I

    .line 89
    .line 90
    iget v3, v2, LN6/L;->a:I

    .line 91
    .line 92
    sub-int/2addr v1, v3

    .line 93
    int-to-float v1, v1

    .line 94
    mul-float v0, v0, v1

    .line 95
    .line 96
    float-to-int v0, v0

    .line 97
    add-int/2addr v3, v0

    .line 98
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 99
    .line 100
    return-object v2
.end method

.method private getTouchTime()LN6/L;
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 8
    .line 9
    sget v2, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 10
    .line 11
    add-int/2addr v1, v2

    .line 12
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 13
    .line 14
    add-int/2addr v1, v2

    .line 15
    int-to-float v1, v1

    .line 16
    div-float/2addr v0, v1

    .line 17
    float-to-int v1, v0

    .line 18
    int-to-float v2, v1

    .line 19
    sub-float/2addr v0, v2

    .line 20
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    cmpl-float v2, v2, v3

    .line 25
    .line 26
    if-ltz v2, :cond_2

    .line 27
    .line 28
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 29
    .line 30
    sub-int/2addr v2, v1

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-lt v2, v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    add-int/lit8 v4, v1, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    if-gez v2, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    move v4, v2

    .line 52
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v2}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, LN6/L;

    .line 63
    .line 64
    iget v2, v1, LN6/L;->b:I

    .line 65
    .line 66
    iget v3, v1, LN6/L;->a:I

    .line 67
    .line 68
    sub-int v3, v2, v3

    .line 69
    .line 70
    int-to-float v3, v3

    .line 71
    mul-float v0, v0, v3

    .line 72
    .line 73
    float-to-int v0, v0

    .line 74
    sub-int/2addr v2, v0

    .line 75
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 79
    .line 80
    add-int/2addr v2, v1

    .line 81
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-lt v2, v1, :cond_3

    .line 88
    .line 89
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    add-int/lit8 v4, v1, -0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    if-gez v2, :cond_4

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    move v4, v2

    .line 102
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 103
    .line 104
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v2}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    check-cast v1, LN6/L;

    .line 113
    .line 114
    iget v2, v1, LN6/L;->b:I

    .line 115
    .line 116
    iget v3, v1, LN6/L;->a:I

    .line 117
    .line 118
    sub-int/2addr v2, v3

    .line 119
    int-to-float v2, v2

    .line 120
    mul-float v0, v0, v2

    .line 121
    .line 122
    float-to-int v0, v0

    .line 123
    add-int/2addr v3, v0

    .line 124
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 125
    .line 126
    :goto_2
    return-object v1
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k0:Landroid/view/View$OnLongClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Landroid/view/View$OnLongClickListener;->onLongClick(Landroid/view/View;)Z

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h2:Lcom/auraudio/music/ui/lyric/PlayLyricView$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView$c;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final C()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b1:Landroid/view/View$OnClickListener;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-interface {v0, v1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    sput-boolean v0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public D(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 12
    .line 13
    div-float/2addr p1, v0

    .line 14
    const/high16 v0, 0x3f000000    # 0.5f

    .line 15
    .line 16
    add-float/2addr p1, v0

    .line 17
    float-to-int p1, p1

    .line 18
    return p1
.end method

.method public E(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/lyric/SongLrc;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-lez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-boolean p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 18
    .line 19
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h2:Lcom/auraudio/music/ui/lyric/PlayLyricView$c;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    const-string v4, ""

    .line 24
    .line 25
    invoke-interface {v3, v4, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView$c;->a(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iput-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 29
    .line 30
    new-instance p1, Ljava/util/TreeMap;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/util/TreeMap;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_3

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 52
    .line 53
    if-eqz v3, :cond_2

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    const/4 v5, -0x1

    .line 60
    if-ne v4, v5, :cond_2

    .line 61
    .line 62
    :try_start_0
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :catch_0
    move-exception v3

    .line 74
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-ge v1, p1, :cond_5

    .line 86
    .line 87
    new-instance p1, LN6/L;

    .line 88
    .line 89
    invoke-direct {p1}, LN6/L;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 97
    .line 98
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    iput v3, p1, LN6/L;->a:I

    .line 103
    .line 104
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    check-cast v3, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 109
    .line 110
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    iput-object v3, p1, LN6/L;->d:Ljava/lang/String;

    .line 115
    .line 116
    add-int/lit8 v3, v1, 0x1

    .line 117
    .line 118
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-ge v3, v4, :cond_4

    .line 123
    .line 124
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    check-cast v4, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 129
    .line 130
    invoke-virtual {v4}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    iput v4, p1, LN6/L;->b:I

    .line 135
    .line 136
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    check-cast v4, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 141
    .line 142
    invoke-virtual {v4}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    check-cast v5, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 151
    .line 152
    invoke-virtual {v5}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    sub-int/2addr v4, v5

    .line 157
    iput v4, p1, LN6/L;->c:I

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_4
    const v4, 0xf4240

    .line 161
    .line 162
    .line 163
    iput v4, p1, LN6/L;->b:I

    .line 164
    .line 165
    const/16 v4, 0x2710

    .line 166
    .line 167
    iput v4, p1, LN6/L;->c:I

    .line 168
    .line 169
    :goto_4
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 170
    .line 171
    new-instance v5, Ljava/lang/Integer;

    .line 172
    .line 173
    invoke-direct {v5, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4, v5, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move v1, v3

    .line 180
    goto :goto_3

    .line 181
    :cond_5
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 182
    .line 183
    return-void
.end method

.method public final F()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T1:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T1:Landroid/view/VelocityTracker;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public G()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h2:Lcom/auraudio/music/ui/lyric/PlayLyricView$c;

    .line 3
    .line 4
    return-void
.end method

.method public H()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final I(IZ)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 8
    .line 9
    add-int/2addr p1, v0

    .line 10
    const/16 v0, 0x64

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a(II)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 17
    .line 18
    invoke-virtual {p0, v3, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a(II)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 23
    .line 24
    const/4 v4, -0x1

    .line 25
    if-ne v0, v3, :cond_1

    .line 26
    .line 27
    if-eq v0, v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    if-ne v0, v4, :cond_2

    .line 34
    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    move v0, v3

    .line 38
    :cond_2
    if-ne v0, v2, :cond_3

    .line 39
    .line 40
    if-eqz p2, :cond_4

    .line 41
    .line 42
    :cond_3
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setLrcIndex(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 46
    .line 47
    .line 48
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C:I

    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-lez p1, :cond_4

    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-ge v2, p1, :cond_4

    .line 65
    .line 66
    if-lez v2, :cond_4

    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, LN6/T;

    .line 75
    .line 76
    iget-object v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    iget p2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 83
    .line 84
    sget v0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 85
    .line 86
    add-int/2addr p2, v0

    .line 87
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 88
    .line 89
    add-int/2addr p2, v0

    .line 90
    iget v0, p1, LN6/T;->a:I

    .line 91
    .line 92
    mul-int p2, p2, v0

    .line 93
    .line 94
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    sub-int/2addr p2, v0

    .line 99
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 100
    .line 101
    sget v2, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 102
    .line 103
    add-int/2addr v0, v2

    .line 104
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 105
    .line 106
    add-int/2addr v0, v2

    .line 107
    iget-object p1, p1, LN6/T;->b:[Ljava/lang/String;

    .line 108
    .line 109
    array-length p1, p1

    .line 110
    add-int/lit8 p1, p1, -0x1

    .line 111
    .line 112
    mul-int v0, v0, p1

    .line 113
    .line 114
    div-int/2addr v0, v1

    .line 115
    add-int v9, p2, v0

    .line 116
    .line 117
    iget p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q1:I

    .line 118
    .line 119
    mul-int/lit8 v10, p1, 0x3

    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    const/4 v8, 0x0

    .line 123
    invoke-virtual/range {v5 .. v10}, Landroid/widget/Scroller;->startScroll(IIIII)V

    .line 124
    .line 125
    .line 126
    :cond_4
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 127
    .line 128
    return-void
.end method

.method public J()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 2
    .line 3
    add-int/lit16 v0, v0, 0x1f4

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 6
    .line 7
    return-void
.end method

.method public K()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 2
    .line 3
    add-int/lit16 v0, v0, -0x1f4

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 6
    .line 7
    return-void
.end method

.method public final L()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 2
    .line 3
    const-string v1, "S"

    .line 4
    .line 5
    const-wide v2, 0x408f400000000000L    # 1000.0

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v4, "+"

    .line 18
    .line 19
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 23
    .line 24
    int-to-long v4, v4

    .line 25
    long-to-double v4, v4

    .line 26
    div-double/2addr v4, v2

    .line 27
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 44
    .line 45
    int-to-long v4, v4

    .line 46
    long-to-double v4, v4

    .line 47
    div-double/2addr v4, v2

    .line 48
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 59
    .line 60
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public M(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p2:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final N(Landroid/graphics/Paint;Ljava/lang/String;)[Ljava/lang/String;
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v0, v1

    .line 10
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    sub-int/2addr v2, v0

    .line 19
    add-int/lit8 v2, v2, -0x28

    .line 20
    .line 21
    int-to-float v0, v2

    .line 22
    cmpg-float v2, v1, v0

    .line 23
    .line 24
    if-gez v2, :cond_0

    .line 25
    .line 26
    filled-new-array {p2}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    int-to-float v2, v2

    .line 36
    div-float/2addr v1, v2

    .line 37
    div-float v1, v0, v1

    .line 38
    .line 39
    float-to-int v1, v1

    .line 40
    const/4 v2, 0x3

    .line 41
    if-le v1, v2, :cond_1

    .line 42
    .line 43
    add-int/lit8 v1, v1, -0x3

    .line 44
    .line 45
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const/4 v4, 0x0

    .line 55
    move v5, v1

    .line 56
    const/4 v6, 0x0

    .line 57
    :goto_0
    if-le v5, v3, :cond_2

    .line 58
    .line 59
    move v5, v3

    .line 60
    :cond_2
    invoke-virtual {p2, v6, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    if-lt v5, v3, :cond_3

    .line 65
    .line 66
    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    new-array p1, v4, [Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {v2, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, [Ljava/lang/String;

    .line 76
    .line 77
    return-object p1

    .line 78
    :catchall_0
    move-exception p1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    invoke-virtual {p1, v7}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    cmpl-float v8, v8, v0

    .line 85
    .line 86
    if-ltz v8, :cond_4

    .line 87
    .line 88
    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    .line 91
    add-int/lit8 v6, v1, -0x1

    .line 92
    .line 93
    add-int/2addr v6, v5

    .line 94
    move v9, v6

    .line 95
    move v6, v5

    .line 96
    move v5, v9

    .line 97
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    filled-new-array {p2}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1
.end method

.method public a(II)I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, -0x1

    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    return v0

    .line 11
    :cond_1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C:I

    .line 12
    .line 13
    add-int/2addr v0, p2

    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C:I

    .line 15
    .line 16
    iget p2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 17
    .line 18
    add-int/2addr p1, p2

    .line 19
    const/4 p2, 0x0

    .line 20
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/util/TreeMap;->size()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-ge p2, v2, :cond_3

    .line 28
    .line 29
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 30
    .line 31
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v2, v3}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LN6/L;

    .line 40
    .line 41
    iget v2, v2, LN6/L;->a:I

    .line 42
    .line 43
    if-gt v2, p1, :cond_2

    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    add-int/lit8 v0, v0, -0x1

    .line 51
    .line 52
    if-gez v0, :cond_4

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    move v1, v0

    .line 56
    :goto_1
    return v1
.end method

.method public b()Ljava/lang/Float;
    .locals 7

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 4
    .line 5
    sget v2, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 6
    .line 7
    add-int v3, v1, v2

    .line 8
    .line 9
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 10
    .line 11
    add-int/2addr v3, v4

    .line 12
    iget v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 13
    .line 14
    mul-int v3, v3, v5

    .line 15
    .line 16
    int-to-float v3, v3

    .line 17
    add-float/2addr v3, v0

    .line 18
    const/high16 v6, 0x435c0000    # 220.0f

    .line 19
    .line 20
    cmpl-float v3, v3, v6

    .line 21
    .line 22
    if-lez v3, :cond_0

    .line 23
    .line 24
    add-int/2addr v1, v2

    .line 25
    add-int/2addr v1, v4

    .line 26
    mul-int v1, v1, v5

    .line 27
    .line 28
    int-to-float v1, v1

    .line 29
    add-float/2addr v0, v1

    .line 30
    sub-float/2addr v0, v6

    .line 31
    const/high16 v1, 0x41a00000    # 20.0f

    .line 32
    .line 33
    div-float/2addr v0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    add-int/2addr v1, v2

    .line 36
    add-int/2addr v1, v4

    .line 37
    mul-int v1, v1, v5

    .line 38
    .line 39
    int-to-float v1, v1

    .line 40
    add-float/2addr v0, v1

    .line 41
    const/high16 v1, 0x42f00000    # 120.0f

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    cmpg-float v0, v0, v1

    .line 45
    .line 46
    if-gez v0, :cond_1

    .line 47
    .line 48
    const-string v0, "speed"

    .line 49
    .line 50
    const-string v1, "speed is too fast!!!"

    .line 51
    .line 52
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method

.method public computeScroll()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/Scroller;->computeScrollOffset()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/widget/Scroller;->getCurrX()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/widget/Scroller;->getCurrY()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->scrollTo(II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final g(I)Z
    .locals 4

    .line 1
    sget-boolean v0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y2:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y2:Z

    .line 11
    .line 12
    new-instance v1, Landroid/view/animation/TranslateAnimation;

    .line 13
    .line 14
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 15
    .line 16
    sget v3, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 17
    .line 18
    add-int/2addr v2, v3

    .line 19
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 20
    .line 21
    add-int/2addr v2, v3

    .line 22
    mul-int v2, v2, p1

    .line 23
    .line 24
    int-to-float p1, v2

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v1, v2, v2, p1, v2}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Landroid/view/animation/LinearInterpolator;

    .line 30
    .line 31
    invoke-direct {p1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p1}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 v2, 0x12c

    .line 38
    .line 39
    invoke-virtual {v1, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 40
    .line 41
    .line 42
    new-instance p1, Lcom/auraudio/music/ui/lyric/PlayLyricView$b;

    .line 43
    .line 44
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView$b;-><init>(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :cond_0
    const/4 p1, 0x0

    .line 58
    return p1
.end method

.method public getBlLrc()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public getOffsetY()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    .line 2
    .line 3
    return v0
.end method

.method public getSIZEWORD()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 2
    .line 3
    return v0
.end method

.method public getTextSize_Sincrease()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->D(F)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public getmLyricTimeSpeed()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 2
    .line 3
    return v0
.end method

.method public final h(Landroid/graphics/Bitmap;I)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v1, :cond_2

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    :goto_1
    if-ge v4, v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v4, v3}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-static {p2}, Landroid/graphics/Color;->red(I)I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    invoke-static {p2}, Landroid/graphics/Color;->green(I)I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    invoke-static {p2}, Landroid/graphics/Color;->blue(I)I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    invoke-static {v5, v6, v7, v8}, Landroid/graphics/Color;->argb(IIII)I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    invoke-virtual {p1, v4, v3, v5}, Landroid/graphics/Bitmap;->setPixel(III)V

    .line 43
    .line 44
    .line 45
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    return-void
.end method

.method public final i(Landroid/view/MotionEvent;)Z
    .locals 8

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y1:F

    .line 2
    .line 3
    const/16 v1, 0x28

    .line 4
    .line 5
    int-to-float v1, v1

    .line 6
    sub-float v3, v0, v1

    .line 7
    .line 8
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C1:F

    .line 9
    .line 10
    sub-float v4, v2, v1

    .line 11
    .line 12
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    int-to-float v2, v2

    .line 19
    add-float/2addr v0, v2

    .line 20
    add-float v5, v0, v1

    .line 21
    .line 22
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C1:F

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    int-to-float v2, v2

    .line 31
    add-float/2addr v0, v2

    .line 32
    add-float v6, v0, v1

    .line 33
    .line 34
    move-object v2, p0

    .line 35
    move-object v7, p1

    .line 36
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->j(FFFFLandroid/view/MotionEvent;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public final j(FFFFLandroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p5}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p5}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result p5

    .line 9
    cmpl-float p1, v0, p1

    .line 10
    .line 11
    if-ltz p1, :cond_0

    .line 12
    .line 13
    cmpg-float p1, v0, p3

    .line 14
    .line 15
    if-gtz p1, :cond_0

    .line 16
    .line 17
    cmpl-float p1, p5, p2

    .line 18
    .line 19
    if-ltz p1, :cond_0

    .line 20
    .line 21
    cmpg-float p1, p5, p4

    .line 22
    .line 23
    if-gtz p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public final k(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C2:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    iget p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V2:I

    .line 9
    .line 10
    int-to-long v2, p1

    .line 11
    sub-long/2addr v0, v2

    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long p1, v0, v2

    .line 15
    .line 16
    if-gez p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    return p1
.end method

.method public final l(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->o:F

    .line 10
    .line 11
    sub-float/2addr v0, v1

    .line 12
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/high16 v1, 0x40200000    # 2.5f

    .line 17
    .line 18
    cmpl-float v0, v0, v1

    .line 19
    .line 20
    if-ltz v0, :cond_0

    .line 21
    .line 22
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->n:F

    .line 23
    .line 24
    sub-float/2addr p1, v0

    .line 25
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    cmpl-float p1, p1, v1

    .line 30
    .line 31
    if-ltz p1, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public final m(FLandroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    sub-float/2addr p2, p1

    .line 6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v0, "checkIsMoveUP: v: "

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v0, "ContentValues"

    .line 24
    .line 25
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    const/high16 p1, -0x3d380000    # -100.0f

    .line 29
    .line 30
    cmpg-float p1, p2, p1

    .line 31
    .line 32
    if-gez p1, :cond_0

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p1, 0x0

    .line 37
    :goto_0
    return p1
.end method

.method public final n(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->o:F

    .line 10
    .line 11
    sub-float/2addr v0, v2

    .line 12
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/high16 v2, 0x41a00000    # 20.0f

    .line 17
    .line 18
    cmpg-float v0, v0, v2

    .line 19
    .line 20
    if-gtz v0, :cond_0

    .line 21
    .line 22
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->n:F

    .line 23
    .line 24
    sub-float/2addr v1, v0

    .line 25
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    cmpg-float v0, v0, v2

    .line 30
    .line 31
    if-gtz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k(Landroid/view/MotionEvent;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_0
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method public o()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 3
    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-virtual {p0, v1, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a(II)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOffsetY(F)V

    .line 15
    .line 16
    .line 17
    iget-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sub-int/2addr v1, v0

    .line 28
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 29
    .line 30
    if-ne v1, v3, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->D:Lcom/auraudio/music/ui/lyric/PlayLyricView$d;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    iget-boolean v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 38
    .line 39
    if-eqz v3, :cond_2

    .line 40
    .line 41
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 42
    .line 43
    const/4 v4, -0x1

    .line 44
    if-eq v3, v4, :cond_2

    .line 45
    .line 46
    if-gez v3, :cond_1

    .line 47
    .line 48
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 49
    .line 50
    :cond_1
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 51
    .line 52
    invoke-interface {v1, v3}, Lcom/auraudio/music/ui/lyric/PlayLyricView$d;->a(I)V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    sub-int/2addr v1, v0

    .line 62
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 63
    .line 64
    if-ne v1, v3, :cond_3

    .line 65
    .line 66
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iput-boolean v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 70
    .line 71
    :goto_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 72
    .line 73
    new-instance v1, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v3, "touch index  :  "

    .line 79
    .line 80
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v3, "   mTouch_time \uff1a "

    .line 89
    .line 90
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 94
    .line 95
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    sput-boolean v2, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 106
    .line 107
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 2
    .line 3
    const v1, 0x7f130386

    .line 4
    .line 5
    .line 6
    const/16 v2, 0xff

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v0, :cond_9

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 12
    .line 13
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 14
    .line 15
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v0, v4}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, LN6/L;

    .line 24
    .line 25
    :goto_0
    if-nez v0, :cond_1

    .line 26
    .line 27
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 28
    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 32
    .line 33
    if-gez v0, :cond_0

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 36
    .line 37
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 38
    .line 39
    iget v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 40
    .line 41
    add-int/2addr v4, v5

    .line 42
    int-to-float v4, v4

    .line 43
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b:F

    .line 60
    .line 61
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->x1:F

    .line 62
    .line 63
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 64
    .line 65
    invoke-virtual {p1, v0, v1, v2, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v3, v3}, Landroid/view/View;->scrollTo(II)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_0
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 73
    .line 74
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v4, v0}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, LN6/L;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->v:Landroid/graphics/Paint;

    .line 86
    .line 87
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 88
    .line 89
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 90
    .line 91
    add-int/2addr v2, v4

    .line 92
    int-to-float v2, v2

    .line 93
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 94
    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 97
    .line 98
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 99
    .line 100
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 101
    .line 102
    add-int/2addr v2, v4

    .line 103
    const/4 v4, 0x2

    .line 104
    add-int/2addr v2, v4

    .line 105
    int-to-float v2, v2

    .line 106
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 110
    .line 111
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 112
    .line 113
    iget v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 114
    .line 115
    add-int/2addr v2, v5

    .line 116
    int-to-float v2, v2

    .line 117
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 118
    .line 119
    .line 120
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 121
    .line 122
    const/high16 v2, 0x41100000    # 9.0f

    .line 123
    .line 124
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p(F)I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    int-to-float v2, v2

    .line 129
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 130
    .line 131
    .line 132
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 133
    .line 134
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h1:I

    .line 135
    .line 136
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 137
    .line 138
    .line 139
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 140
    .line 141
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->c:F

    .line 142
    .line 143
    invoke-virtual {p0, v1, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r(Landroid/graphics/Paint;F)F

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->x1:F

    .line 148
    .line 149
    sget-boolean v1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 150
    .line 151
    if-nez v1, :cond_2

    .line 152
    .line 153
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 154
    .line 155
    if-eq v1, v4, :cond_2

    .line 156
    .line 157
    const/4 v1, 0x0

    .line 158
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :cond_2
    iget-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p2:Z

    .line 163
    .line 164
    if-eqz v1, :cond_3

    .line 165
    .line 166
    invoke-direct {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->getDrawTime()LN6/L;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 171
    .line 172
    int-to-long v5, v2

    .line 173
    invoke-static {v5, v6}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    iget v1, v1, LN6/L;->b:I

    .line 178
    .line 179
    int-to-long v5, v1

    .line 180
    invoke-static {v5, v6}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 184
    .line 185
    invoke-virtual {v1}, Landroid/graphics/Paint;->getTextSize()F

    .line 186
    .line 187
    .line 188
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 189
    .line 190
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    const/high16 v5, 0x42200000    # 40.0f

    .line 195
    .line 196
    add-float/2addr v5, v1

    .line 197
    new-instance v6, Landroid/graphics/RectF;

    .line 198
    .line 199
    iget v7, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->c:F

    .line 200
    .line 201
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 202
    .line 203
    .line 204
    move-result v8

    .line 205
    int-to-float v8, v8

    .line 206
    add-float/2addr v7, v8

    .line 207
    const/high16 v8, 0x40000000    # 2.0f

    .line 208
    .line 209
    sub-float/2addr v7, v8

    .line 210
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 211
    .line 212
    .line 213
    move-result v9

    .line 214
    int-to-float v9, v9

    .line 215
    sub-float/2addr v9, v5

    .line 216
    iget v10, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->c:F

    .line 217
    .line 218
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 219
    .line 220
    .line 221
    move-result v11

    .line 222
    int-to-float v11, v11

    .line 223
    add-float/2addr v10, v11

    .line 224
    add-float/2addr v10, v8

    .line 225
    invoke-direct {v6, v5, v7, v9, v10}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 226
    .line 227
    .line 228
    iget-object v7, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w:Landroid/graphics/Paint;

    .line 229
    .line 230
    invoke-virtual {p1, v6, v7}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 231
    .line 232
    .line 233
    iget-object v6, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 234
    .line 235
    iget v7, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->c:F

    .line 236
    .line 237
    invoke-virtual {p0, v6, v7}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r(Landroid/graphics/Paint;F)F

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    sub-float v1, v5, v1

    .line 242
    .line 243
    div-float/2addr v1, v8

    .line 244
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    int-to-float v7, v7

    .line 249
    add-float/2addr v6, v7

    .line 250
    iget-object v7, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 251
    .line 252
    invoke-virtual {p1, v2, v1, v6, v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    int-to-float v1, v1

    .line 260
    sub-float/2addr v1, v5

    .line 261
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 262
    .line 263
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    int-to-float v2, v2

    .line 268
    sub-float/2addr v5, v2

    .line 269
    div-float/2addr v5, v8

    .line 270
    add-float/2addr v1, v5

    .line 271
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y1:F

    .line 272
    .line 273
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->c:F

    .line 274
    .line 275
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 276
    .line 277
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    div-int/2addr v2, v4

    .line 282
    int-to-float v2, v2

    .line 283
    sub-float/2addr v1, v2

    .line 284
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C1:F

    .line 285
    .line 286
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 287
    .line 288
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y1:F

    .line 289
    .line 290
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    int-to-float v5, v5

    .line 295
    add-float/2addr v1, v5

    .line 296
    new-instance v5, Landroid/graphics/Paint;

    .line 297
    .line 298
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p1, v2, v4, v1, v5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 302
    .line 303
    .line 304
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 305
    .line 306
    const/16 v2, 0xb4

    .line 307
    .line 308
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 309
    .line 310
    .line 311
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 312
    .line 313
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 314
    .line 315
    .line 316
    const/4 v1, 0x0

    .line 317
    const/4 v2, 0x0

    .line 318
    :goto_2
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 319
    .line 320
    invoke-virtual {v4}, Ljava/util/TreeMap;->size()I

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    if-ge v1, v4, :cond_5

    .line 325
    .line 326
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 327
    .line 328
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    invoke-virtual {v4, v5}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    check-cast v4, LN6/L;

    .line 337
    .line 338
    iget-object v5, v4, LN6/L;->d:Ljava/lang/String;

    .line 339
    .line 340
    const-string v6, "@&"

    .line 341
    .line 342
    invoke-virtual {v5, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    new-instance v6, Ljava/util/ArrayList;

    .line 347
    .line 348
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 349
    .line 350
    .line 351
    const/4 v7, 0x0

    .line 352
    :goto_3
    array-length v8, v5

    .line 353
    if-ge v7, v8, :cond_4

    .line 354
    .line 355
    iget-object v8, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 356
    .line 357
    aget-object v9, v5, v7

    .line 358
    .line 359
    invoke-virtual {p0, v8, v9}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->N(Landroid/graphics/Paint;Ljava/lang/String;)[Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v8

    .line 363
    invoke-static {v8}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    invoke-interface {v6, v8}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 368
    .line 369
    .line 370
    add-int/lit8 v7, v7, 0x1

    .line 371
    .line 372
    goto :goto_3

    .line 373
    :cond_4
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 374
    .line 375
    .line 376
    move-result v5

    .line 377
    new-array v5, v5, [Ljava/lang/String;

    .line 378
    .line 379
    invoke-interface {v6, v5}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v5

    .line 383
    check-cast v5, [Ljava/lang/String;

    .line 384
    .line 385
    new-instance v6, LN6/T;

    .line 386
    .line 387
    invoke-direct {v6, v2, v5}, LN6/T;-><init>(I[Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    iget-object v7, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 391
    .line 392
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    array-length v5, v5

    .line 396
    add-int/2addr v2, v5

    .line 397
    iput v2, v4, LN6/L;->e:I

    .line 398
    .line 399
    add-int/lit8 v1, v1, 0x1

    .line 400
    .line 401
    goto :goto_2

    .line 402
    :cond_5
    const/4 v1, 0x0

    .line 403
    :goto_4
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 404
    .line 405
    invoke-virtual {v2}, Ljava/util/TreeMap;->size()I

    .line 406
    .line 407
    .line 408
    move-result v2

    .line 409
    if-ge v1, v2, :cond_8

    .line 410
    .line 411
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 412
    .line 413
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    invoke-virtual {v0, v2}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    check-cast v0, LN6/L;

    .line 422
    .line 423
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 424
    .line 425
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    check-cast v2, LN6/T;

    .line 430
    .line 431
    iget-object v4, v2, LN6/T;->b:[Ljava/lang/String;

    .line 432
    .line 433
    const/4 v5, 0x0

    .line 434
    :goto_5
    array-length v6, v4

    .line 435
    if-ge v5, v6, :cond_7

    .line 436
    .line 437
    aget-object v6, v4, v5

    .line 438
    .line 439
    iget v7, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b:F

    .line 440
    .line 441
    iget v8, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    .line 442
    .line 443
    iget v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->x1:F

    .line 444
    .line 445
    add-float/2addr v8, v9

    .line 446
    iget v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 447
    .line 448
    sget v10, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 449
    .line 450
    add-int/2addr v9, v10

    .line 451
    iget v10, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 452
    .line 453
    add-int/2addr v9, v10

    .line 454
    iget v10, v2, LN6/T;->a:I

    .line 455
    .line 456
    add-int/2addr v10, v5

    .line 457
    mul-int v9, v9, v10

    .line 458
    .line 459
    int-to-float v9, v9

    .line 460
    add-float/2addr v8, v9

    .line 461
    iget v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 462
    .line 463
    if-ne v1, v9, :cond_6

    .line 464
    .line 465
    iget-object v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 466
    .line 467
    goto :goto_6

    .line 468
    :cond_6
    iget-object v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 469
    .line 470
    :goto_6
    invoke-virtual {p1, v6, v7, v8, v9}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 471
    .line 472
    .line 473
    add-int/lit8 v5, v5, 0x1

    .line 474
    .line 475
    goto :goto_5

    .line 476
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 477
    .line 478
    goto :goto_4

    .line 479
    :cond_8
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->x2:LN6/L;

    .line 480
    .line 481
    goto :goto_7

    .line 482
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 483
    .line 484
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 485
    .line 486
    iget v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 487
    .line 488
    add-int/2addr v4, v5

    .line 489
    int-to-float v4, v4

    .line 490
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 491
    .line 492
    .line 493
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 494
    .line 495
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    iget v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b:F

    .line 507
    .line 508
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->x1:F

    .line 509
    .line 510
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 511
    .line 512
    invoke-virtual {p1, v0, v1, v2, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {p0, v3, v3}, Landroid/view/View;->scrollTo(II)V

    .line 516
    .line 517
    .line 518
    :goto_7
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 519
    .line 520
    .line 521
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 2

    .line 1
    int-to-float v0, p1

    .line 2
    const/high16 v1, 0x3f000000    # 0.5f

    .line 3
    .line 4
    mul-float v0, v0, v1

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b:F

    .line 7
    .line 8
    int-to-float v0, p2

    .line 9
    mul-float v0, v0, v1

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->c:F

    .line 12
    .line 13
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->x1:F

    .line 14
    .line 15
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->H:I

    .line 16
    .line 17
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y(Landroid/view/MotionEvent;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/16 v3, 0xb

    .line 16
    .line 17
    if-eqz v2, :cond_16

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    const/4 v5, 0x0

    .line 21
    if-eq v2, v0, :cond_9

    .line 22
    .line 23
    if-eq v2, v4, :cond_2

    .line 24
    .line 25
    const/4 p1, 0x3

    .line 26
    if-eq v2, p1, :cond_0

    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_0
    sput-boolean v5, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 33
    .line 34
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 43
    .line 44
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->F()V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_3

    .line 61
    .line 62
    :cond_2
    iget-boolean v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 63
    .line 64
    if-nez v2, :cond_3

    .line 65
    .line 66
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->n:F

    .line 67
    .line 68
    invoke-virtual {p0, v2, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->m(FLandroid/view/MotionEvent;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iput-boolean p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p:Z

    .line 73
    .line 74
    goto/16 :goto_3

    .line 75
    .line 76
    :cond_3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->l(Landroid/view/MotionEvent;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_15

    .line 81
    .line 82
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 83
    .line 84
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 85
    .line 86
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 87
    .line 88
    invoke-virtual {v2, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 95
    .line 96
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 97
    .line 98
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 99
    .line 100
    .line 101
    :cond_4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->l(Landroid/view/MotionEvent;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_15

    .line 106
    .line 107
    iput v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 108
    .line 109
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 110
    .line 111
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eqz v2, :cond_5

    .line 118
    .line 119
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 120
    .line 121
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 122
    .line 123
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 124
    .line 125
    .line 126
    :cond_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I2:F

    .line 131
    .line 132
    sub-float/2addr v2, v3

    .line 133
    float-to-int v2, v2

    .line 134
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 135
    .line 136
    invoke-virtual {v3}, Ljava/util/TreeMap;->size()I

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    if-eqz v3, :cond_8

    .line 141
    .line 142
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 143
    .line 144
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 149
    .line 150
    invoke-virtual {v4}, Ljava/util/TreeMap;->size()I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    sub-int/2addr v4, v0

    .line 155
    if-lt v3, v4, :cond_8

    .line 156
    .line 157
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 158
    .line 159
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 160
    .line 161
    invoke-virtual {v4}, Ljava/util/TreeMap;->size()I

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    sub-int/2addr v4, v0

    .line 166
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    check-cast v3, LN6/T;

    .line 171
    .line 172
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    sub-int/2addr v4, v2

    .line 177
    const/16 v6, -0x32

    .line 178
    .line 179
    if-gt v4, v6, :cond_6

    .line 180
    .line 181
    invoke-virtual {p0, v5, v6}, Landroid/view/View;->scrollTo(II)V

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    sub-int/2addr v4, v2

    .line 190
    iget v6, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 191
    .line 192
    sget v7, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 193
    .line 194
    add-int v8, v6, v7

    .line 195
    .line 196
    iget v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 197
    .line 198
    add-int/2addr v8, v9

    .line 199
    iget v10, v3, LN6/T;->a:I

    .line 200
    .line 201
    mul-int v8, v8, v10

    .line 202
    .line 203
    iget-object v3, v3, LN6/T;->b:[Ljava/lang/String;

    .line 204
    .line 205
    array-length v11, v3

    .line 206
    add-int v12, v6, v7

    .line 207
    .line 208
    add-int/2addr v12, v9

    .line 209
    mul-int v11, v11, v12

    .line 210
    .line 211
    add-int/2addr v8, v11

    .line 212
    add-int/lit8 v8, v8, 0x32

    .line 213
    .line 214
    if-lt v4, v8, :cond_7

    .line 215
    .line 216
    add-int v2, v6, v7

    .line 217
    .line 218
    add-int/2addr v2, v9

    .line 219
    mul-int v2, v2, v10

    .line 220
    .line 221
    array-length v3, v3

    .line 222
    add-int/2addr v6, v7

    .line 223
    add-int/2addr v6, v9

    .line 224
    mul-int v3, v3, v6

    .line 225
    .line 226
    add-int/2addr v2, v3

    .line 227
    add-int/lit8 v2, v2, 0x32

    .line 228
    .line 229
    invoke-virtual {p0, v5, v2}, Landroid/view/View;->scrollTo(II)V

    .line 230
    .line 231
    .line 232
    goto :goto_0

    .line 233
    :cond_7
    neg-int v2, v2

    .line 234
    invoke-virtual {p0, v5, v2}, Landroid/view/View;->scrollBy(II)V

    .line 235
    .line 236
    .line 237
    :cond_8
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I2:F

    .line 242
    .line 243
    goto/16 :goto_3

    .line 244
    .line 245
    :cond_9
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->i:I

    .line 246
    .line 247
    if-ne v2, v3, :cond_a

    .line 248
    .line 249
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C()V

    .line 250
    .line 251
    .line 252
    goto/16 :goto_3

    .line 253
    .line 254
    :cond_a
    new-instance v2, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    const-string v3, "checkIsMoveUP: isMoveToUp\uff1a "

    .line 260
    .line 261
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    iget-boolean v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p:Z

    .line 265
    .line 266
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    const-string v3, "ContentValues"

    .line 274
    .line 275
    invoke-static {v3, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 276
    .line 277
    .line 278
    iget-boolean v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p:Z

    .line 279
    .line 280
    if-eqz v2, :cond_b

    .line 281
    .line 282
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 283
    .line 284
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q3:I

    .line 285
    .line 286
    invoke-virtual {v2, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 287
    .line 288
    .line 289
    :cond_b
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->n(Landroid/view/MotionEvent;)Z

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    const/4 v2, 0x0

    .line 294
    if-eqz p1, :cond_10

    .line 295
    .line 296
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOffsetY(F)V

    .line 297
    .line 298
    .line 299
    iput v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->l:F

    .line 300
    .line 301
    sput-boolean v5, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 302
    .line 303
    iget p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 304
    .line 305
    if-ne p1, v4, :cond_d

    .line 306
    .line 307
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 308
    .line 309
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 310
    .line 311
    invoke-virtual {p1, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 312
    .line 313
    .line 314
    move-result p1

    .line 315
    if-eqz p1, :cond_c

    .line 316
    .line 317
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 318
    .line 319
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 320
    .line 321
    invoke-virtual {p1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 322
    .line 323
    .line 324
    :cond_c
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 325
    .line 326
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s()V

    .line 327
    .line 328
    .line 329
    goto :goto_1

    .line 330
    :cond_d
    if-ne p1, v0, :cond_f

    .line 331
    .line 332
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 333
    .line 334
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 335
    .line 336
    invoke-virtual {p1, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 337
    .line 338
    .line 339
    move-result p1

    .line 340
    if-eqz p1, :cond_e

    .line 341
    .line 342
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 343
    .line 344
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 345
    .line 346
    invoke-virtual {p1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 347
    .line 348
    .line 349
    :cond_e
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->z()V

    .line 350
    .line 351
    .line 352
    :cond_f
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 353
    .line 354
    .line 355
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->F()V

    .line 356
    .line 357
    .line 358
    goto :goto_3

    .line 359
    :cond_10
    iget p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 360
    .line 361
    if-ne p1, v4, :cond_11

    .line 362
    .line 363
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T1:Landroid/view/VelocityTracker;

    .line 364
    .line 365
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->g2:I

    .line 366
    .line 367
    int-to-float v2, v2

    .line 368
    const/16 v3, 0x3e8

    .line 369
    .line 370
    invoke-virtual {p1, v3, v2}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->getYVelocity()F

    .line 374
    .line 375
    .line 376
    move-result p1

    .line 377
    float-to-int p1, p1

    .line 378
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b2:I

    .line 383
    .line 384
    if-le v2, v3, :cond_15

    .line 385
    .line 386
    neg-int p1, p1

    .line 387
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q(I)V

    .line 388
    .line 389
    .line 390
    goto :goto_3

    .line 391
    :cond_11
    iget p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 392
    .line 393
    invoke-virtual {p0, p1, v5}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a(II)I

    .line 394
    .line 395
    .line 396
    move-result p1

    .line 397
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 398
    .line 399
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOffsetY(F)V

    .line 400
    .line 401
    .line 402
    iget-boolean p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 403
    .line 404
    if-eqz p1, :cond_12

    .line 405
    .line 406
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 407
    .line 408
    invoke-virtual {p1}, Ljava/util/TreeMap;->size()I

    .line 409
    .line 410
    .line 411
    move-result p1

    .line 412
    sub-int/2addr p1, v0

    .line 413
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 414
    .line 415
    if-ne p1, v2, :cond_12

    .line 416
    .line 417
    goto :goto_3

    .line 418
    :cond_12
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->D:Lcom/auraudio/music/ui/lyric/PlayLyricView$d;

    .line 419
    .line 420
    if-eqz p1, :cond_13

    .line 421
    .line 422
    iget-boolean v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 423
    .line 424
    if-eqz v2, :cond_13

    .line 425
    .line 426
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 427
    .line 428
    const/4 v3, -0x1

    .line 429
    if-eq v2, v3, :cond_13

    .line 430
    .line 431
    invoke-interface {p1, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView$d;->a(I)V

    .line 432
    .line 433
    .line 434
    :cond_13
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 435
    .line 436
    invoke-virtual {p1}, Ljava/util/TreeMap;->size()I

    .line 437
    .line 438
    .line 439
    move-result p1

    .line 440
    sub-int/2addr p1, v0

    .line 441
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 442
    .line 443
    if-ne p1, v2, :cond_14

    .line 444
    .line 445
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 446
    .line 447
    goto :goto_2

    .line 448
    :cond_14
    iput-boolean v5, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->Q:Z

    .line 449
    .line 450
    :goto_2
    sput-boolean v5, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h4:Z

    .line 451
    .line 452
    :cond_15
    :goto_3
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->l:F

    .line 453
    .line 454
    return v0

    .line 455
    :cond_16
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 456
    .line 457
    .line 458
    move-result-wide v1

    .line 459
    iput-wide v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C2:J

    .line 460
    .line 461
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 462
    .line 463
    invoke-virtual {v1}, Landroid/widget/Scroller;->isFinished()Z

    .line 464
    .line 465
    .line 466
    move-result v1

    .line 467
    if-nez v1, :cond_17

    .line 468
    .line 469
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 470
    .line 471
    invoke-virtual {v1}, Landroid/widget/Scroller;->abortAnimation()V

    .line 472
    .line 473
    .line 474
    :cond_17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->i(Landroid/view/MotionEvent;)Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-eqz v1, :cond_18

    .line 479
    .line 480
    iput v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->i:I

    .line 481
    .line 482
    goto :goto_4

    .line 483
    :cond_18
    const/16 v1, 0xc

    .line 484
    .line 485
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->i:I

    .line 486
    .line 487
    iget-boolean v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 488
    .line 489
    if-eqz v1, :cond_19

    .line 490
    .line 491
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V3:Landroid/os/Handler;

    .line 492
    .line 493
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h3:I

    .line 494
    .line 495
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    iget v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V2:I

    .line 500
    .line 501
    int-to-long v3, v3

    .line 502
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 503
    .line 504
    .line 505
    :cond_19
    :goto_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 506
    .line 507
    .line 508
    move-result v1

    .line 509
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->m:F

    .line 510
    .line 511
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 512
    .line 513
    .line 514
    move-result v1

    .line 515
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->o:F

    .line 516
    .line 517
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 518
    .line 519
    .line 520
    move-result p1

    .line 521
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->n:F

    .line 522
    .line 523
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I2:F

    .line 524
    .line 525
    return v0
.end method

.method public p(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 12
    .line 13
    mul-float p1, p1, v0

    .line 14
    .line 15
    const/high16 v0, 0x3f000000    # 0.5f

    .line 16
    .line 17
    add-float/2addr p1, v0

    .line 18
    float-to-int p1, p1

    .line 19
    return p1
.end method

.method public final q(I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/TreeMap;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/TreeMap;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    add-int/lit8 v1, v1, -0x1

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, LN6/T;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 37
    .line 38
    sget v5, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 39
    .line 40
    add-int v6, v4, v5

    .line 41
    .line 42
    iget v7, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 43
    .line 44
    add-int/2addr v6, v7

    .line 45
    iget v8, v0, LN6/T;->a:I

    .line 46
    .line 47
    mul-int v6, v6, v8

    .line 48
    .line 49
    iget-object v0, v0, LN6/T;->b:[Ljava/lang/String;

    .line 50
    .line 51
    array-length v0, v0

    .line 52
    add-int/2addr v4, v5

    .line 53
    add-int/2addr v4, v7

    .line 54
    mul-int v0, v0, v4

    .line 55
    .line 56
    add-int/2addr v6, v0

    .line 57
    add-int/lit8 v9, v6, 0x32

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    const/4 v6, 0x0

    .line 61
    const/16 v7, -0x64

    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    move v5, p1

    .line 65
    invoke-virtual/range {v1 .. v9}, Landroid/widget/Scroller;->fling(IIIIIIII)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/widget/Scroller;->getDuration()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    invoke-virtual {p0, p1}, Landroid/view/View;->awakenScrollBars(I)Z

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final r(Landroid/graphics/Paint;F)F
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Paint;->getFontMetricsInt()Landroid/graphics/Paint$FontMetricsInt;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Paint;->getTextSize()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    div-float/2addr p1, v1

    .line 12
    add-float v2, p2, p1

    .line 13
    .line 14
    sub-float/2addr p2, p1

    .line 15
    add-float/2addr v2, p2

    .line 16
    iget p1, v0, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 17
    .line 18
    int-to-float p1, p1

    .line 19
    sub-float/2addr v2, p1

    .line 20
    iget p1, v0, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 21
    .line 22
    int-to-float p1, p1

    .line 23
    sub-float/2addr v2, p1

    .line 24
    div-float/2addr v2, v1

    .line 25
    return v2
.end method

.method public final s()V
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-lez v0, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 11
    .line 12
    if-le v0, v1, :cond_1

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q2:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LN6/T;

    .line 21
    .line 22
    iget-object v2, v0, LN6/T;->b:[Ljava/lang/String;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    aget-object v2, v2, v3

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-gtz v2, :cond_0

    .line 40
    .line 41
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    neg-int v8, v2

    .line 52
    iget v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q1:I

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v7, 0x0

    .line 56
    invoke-virtual/range {v4 .. v9}, Landroid/widget/Scroller;->startScroll(IIIII)V

    .line 57
    .line 58
    .line 59
    :cond_0
    iget-object v2, v0, LN6/T;->b:[Ljava/lang/String;

    .line 60
    .line 61
    aget-object v2, v2, v3

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-lez v2, :cond_2

    .line 76
    .line 77
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 84
    .line 85
    sget v4, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 86
    .line 87
    add-int/2addr v2, v4

    .line 88
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 89
    .line 90
    add-int/2addr v2, v4

    .line 91
    iget v4, v0, LN6/T;->a:I

    .line 92
    .line 93
    mul-int v2, v2, v4

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    sub-int/2addr v2, v4

    .line 100
    iget v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 101
    .line 102
    sget v6, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 103
    .line 104
    add-int/2addr v4, v6

    .line 105
    iget v6, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 106
    .line 107
    add-int/2addr v4, v6

    .line 108
    iget-object v0, v0, LN6/T;->b:[Ljava/lang/String;

    .line 109
    .line 110
    array-length v0, v0

    .line 111
    add-int/lit8 v0, v0, -0x1

    .line 112
    .line 113
    mul-int v4, v4, v0

    .line 114
    .line 115
    div-int/lit8 v4, v4, 0x2

    .line 116
    .line 117
    add-int v7, v2, v4

    .line 118
    .line 119
    iget v8, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q1:I

    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    const/4 v6, 0x0

    .line 123
    invoke-virtual/range {v3 .. v8}, Landroid/widget/Scroller;->startScroll(IIIII)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_1
    iget-object v9, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 128
    .line 129
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 130
    .line 131
    .line 132
    move-result v11

    .line 133
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    neg-int v13, v0

    .line 138
    iget v14, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q1:I

    .line 139
    .line 140
    const/4 v10, 0x0

    .line 141
    const/4 v12, 0x0

    .line 142
    invoke-virtual/range {v9 .. v14}, Landroid/widget/Scroller;->startScroll(IIIII)V

    .line 143
    .line 144
    .line 145
    :cond_2
    :goto_0
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E:I

    .line 146
    .line 147
    return-void
.end method

.method public setBlLrc(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f:I

    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e:Z

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h2:Lcom/auraudio/music/ui/lyric/PlayLyricView$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v1, ""

    .line 11
    .line 12
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView$c;->a(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public setLrcIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public setLyricUpdateListener(Lcom/auraudio/music/ui/lyric/PlayLyricView$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h2:Lcom/auraudio/music/ui/lyric/PlayLyricView$c;

    .line 2
    .line 3
    return-void
.end method

.method public setOffsetY(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d:F

    .line 2
    .line 3
    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k0:Landroid/view/View$OnLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnPlayButtonClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b1:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnTouchUpListener(Lcom/auraudio/music/ui/lyric/PlayLyricView$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->D:Lcom/auraudio/music/ui/lyric/PlayLyricView$d;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I(IZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public setPositionRefreshNow(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I(IZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public setSIZEWORD(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 2
    .line 3
    return-void
.end method

.method public setTextColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->h1:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTextSize_Sincrease(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 2
    .line 3
    int-to-float p1, p1

    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p(F)I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p(F)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public t()V
    .locals 8

    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->a:Ljava/util/TreeMap;

    .line 7
    .line 8
    new-instance v0, Landroid/widget/Scroller;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I1:Landroid/widget/Scroller;

    .line 16
    .line 17
    const/high16 v0, 0x41400000    # 12.0f

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->p(F)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->s:I

    .line 24
    .line 25
    sput v0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b4:I

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 28
    .line 29
    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->V1:I

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iput v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->b2:I

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->g2:I

    .line 50
    .line 51
    new-instance v0, Landroid/graphics/Paint;

    .line 52
    .line 53
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 57
    .line 58
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 64
    .line 65
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-direct {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->getDefColor()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 83
    .line 84
    const/4 v2, 0x1

    .line 85
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setDither(Z)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->t:Landroid/graphics/Paint;

    .line 94
    .line 95
    const/16 v3, 0xff

    .line 96
    .line 97
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 98
    .line 99
    .line 100
    new-instance v0, Landroid/graphics/Paint;

    .line 101
    .line 102
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 106
    .line 107
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 108
    .line 109
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-direct {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->getDefColor()I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 125
    .line 126
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setDither(Z)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M:Landroid/graphics/Paint;

    .line 135
    .line 136
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w:Landroid/graphics/Paint;

    .line 140
    .line 141
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 142
    .line 143
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-direct {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->getDefColor()I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w:Landroid/graphics/Paint;

    .line 159
    .line 160
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w:Landroid/graphics/Paint;

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setDither(Z)V

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w:Landroid/graphics/Paint;

    .line 169
    .line 170
    const/16 v4, 0x33

    .line 171
    .line 172
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 173
    .line 174
    .line 175
    new-instance v0, Landroid/graphics/Paint;

    .line 176
    .line 177
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 178
    .line 179
    .line 180
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 183
    .line 184
    .line 185
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 186
    .line 187
    iget-object v4, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L:Landroid/content/Context;

    .line 188
    .line 189
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-direct {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->getDefColor()I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 205
    .line 206
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->u:Landroid/graphics/Paint;

    .line 210
    .line 211
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 212
    .line 213
    .line 214
    new-instance v0, Landroid/graphics/Paint;

    .line 215
    .line 216
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 217
    .line 218
    .line 219
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->v:Landroid/graphics/Paint;

    .line 220
    .line 221
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 222
    .line 223
    .line 224
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->v:Landroid/graphics/Paint;

    .line 225
    .line 226
    const v1, 0x7f888888

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 230
    .line 231
    .line 232
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->v:Landroid/graphics/Paint;

    .line 233
    .line 234
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 235
    .line 236
    .line 237
    new-instance v0, Landroid/util/DisplayMetrics;

    .line 238
    .line 239
    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    .line 240
    .line 241
    .line 242
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y:Landroid/util/DisplayMetrics;

    .line 243
    .line 244
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y:Landroid/util/DisplayMetrics;

    .line 253
    .line 254
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    const v1, 0x7f0804f5

    .line 259
    .line 260
    .line 261
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->I:Landroid/graphics/Bitmap;

    .line 266
    .line 267
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    const v1, 0x7f080330

    .line 272
    .line 273
    .line 274
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 279
    .line 280
    new-instance v6, Landroid/graphics/Matrix;

    .line 281
    .line 282
    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    .line 283
    .line 284
    .line 285
    const/high16 v0, 0x3f400000    # 0.75f

    .line 286
    .line 287
    invoke-virtual {v6, v0, v0}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 288
    .line 289
    .line 290
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 291
    .line 292
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 297
    .line 298
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    const/4 v7, 0x1

    .line 303
    const/4 v2, 0x0

    .line 304
    const/4 v3, 0x0

    .line 305
    invoke-static/range {v1 .. v7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->K:Landroid/graphics/Bitmap;

    .line 310
    .line 311
    return-void
.end method

.method public u([Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    array-length v1, p2

    .line 3
    add-int/2addr v0, v1

    .line 4
    new-array v0, v0, [Ljava/lang/String;

    .line 5
    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p1, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    .line 10
    .line 11
    array-length p1, p1

    .line 12
    array-length v1, p2

    .line 13
    invoke-static {p2, v2, v0, p1, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public v()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 2
    .line 3
    add-int/lit16 v0, v0, -0x1f4

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 6
    .line 7
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "mLyricTimeSpeed  "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public w()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 3
    .line 4
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "mLyricTimeSpeed  "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public x()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 2
    .line 3
    add-int/lit16 v0, v0, 0x1f4

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 6
    .line 7
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "mLyricTimeSpeed  "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->k1:I

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->L()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final y(Landroid/view/MotionEvent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T1:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T1:Landroid/view/VelocityTracker;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T1:Landroid/view/VelocityTracker;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final z()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView;->T:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method
