.class public Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;,
        Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;,
        Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$a;
    }
.end annotation


# instance fields
.field public C:I

.field public D:Z

.field public E:Z

.field public H:Z

.field public I:J

.field public K:I

.field public final L:Ljava/lang/Runnable;

.field public M:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$a;

.field public O:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;

.field public a:I

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:Z

.field public g:I

.field public h:F

.field public i:F

.field public j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;

.field public k:Landroid/content/Context;

.field public l:F

.field public m:F

.field public n:Z

.field public o:I

.field public p:I

.field public q:Landroid/graphics/Paint;

.field public r:Landroid/graphics/Paint;

.field public s:Landroid/graphics/Paint;

.field public t:Landroid/graphics/Paint;

.field public u:Landroid/graphics/Bitmap;

.field public v:Landroid/graphics/Bitmap;

.field public w:Landroid/graphics/Bitmap;

.field public x:Landroid/graphics/Rect;

.field public y:Landroid/graphics/Paint;

.field public z:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 51
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x6

    .line 52
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->a:I

    const/4 v0, 0x0

    .line 53
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 54
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    const/4 v0, 0x0

    .line 55
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    const v1, 0x7f0801c9

    .line 56
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->g:I

    const/high16 v1, 0x42400000    # 48.0f

    .line 57
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 58
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 59
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    const/16 v1, 0x1e

    .line 60
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 61
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 62
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->r:Landroid/graphics/Paint;

    .line 63
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->s:Landroid/graphics/Paint;

    .line 64
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 65
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->x:Landroid/graphics/Rect;

    .line 66
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->y:Landroid/graphics/Paint;

    .line 67
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->C:I

    .line 68
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->D:Z

    const/4 v0, 0x1

    .line 69
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->E:Z

    .line 70
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->H:Z

    .line 71
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 72
    new-instance v0, LP6/R0;

    invoke-direct {v0, p0}, LP6/R0;-><init>(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->L:Ljava/lang/Runnable;

    .line 73
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 74
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 26
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x6

    .line 27
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->a:I

    const/4 v0, 0x0

    .line 28
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 29
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    const/4 v0, 0x0

    .line 30
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    const v1, 0x7f0801c9

    .line 31
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->g:I

    const/high16 v1, 0x42400000    # 48.0f

    .line 32
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 34
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    const/16 v1, 0x1e

    .line 35
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 36
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 37
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->r:Landroid/graphics/Paint;

    .line 38
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->s:Landroid/graphics/Paint;

    .line 39
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 40
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->x:Landroid/graphics/Rect;

    .line 41
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->y:Landroid/graphics/Paint;

    .line 42
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->C:I

    .line 43
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->D:Z

    const/4 v1, 0x1

    .line 44
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->E:Z

    .line 45
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->H:Z

    .line 46
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    move-result v1

    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 47
    new-instance v1, LP6/R0;

    invoke-direct {v1, p0}, LP6/R0;-><init>(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->L:Ljava/lang/Runnable;

    .line 48
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e(Landroid/util/AttributeSet;I)V

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 50
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x6

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->a:I

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    const v1, 0x7f0801c9

    .line 6
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->g:I

    const/high16 v1, 0x42400000    # 48.0f

    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 9
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    const/16 v1, 0x1e

    .line 10
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 11
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 12
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->r:Landroid/graphics/Paint;

    .line 13
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->s:Landroid/graphics/Paint;

    .line 14
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 15
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->x:Landroid/graphics/Rect;

    .line 16
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->y:Landroid/graphics/Paint;

    .line 17
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->C:I

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->D:Z

    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->E:Z

    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->H:Z

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 22
    new-instance v0, LP6/R0;

    invoke-direct {v0, p0}, LP6/R0;-><init>(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->L:Ljava/lang/Runnable;

    .line 23
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 24
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e(Landroid/util/AttributeSet;I)V

    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->i()V

    return-void
.end method

.method private getIconNor()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0603db

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    const v2, 0x7f060417

    .line 21
    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    return v2

    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x3

    .line 35
    if-ne v0, v1, :cond_2

    .line 36
    .line 37
    return v2

    .line 38
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v1, 0x4

    .line 47
    if-ne v0, v1, :cond_3

    .line 48
    .line 49
    const v0, 0x7f060416

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :cond_3
    const v0, 0x7f060030

    .line 54
    .line 55
    .line 56
    return v0
.end method

.method private getIconSelect()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0603db

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    const v0, 0x7f0600d3

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x3

    .line 35
    if-ne v0, v1, :cond_2

    .line 36
    .line 37
    const v0, 0x7f060417

    .line 38
    .line 39
    .line 40
    return v0

    .line 41
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v1, 0x4

    .line 50
    if-ne v0, v1, :cond_3

    .line 51
    .line 52
    const v0, 0x7f0603af

    .line 53
    .line 54
    .line 55
    return v0

    .line 56
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const/4 v1, 0x5

    .line 65
    if-ne v0, v1, :cond_4

    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    return v0

    .line 76
    :cond_4
    const v0, 0x7f060393

    .line 77
    .line 78
    .line 79
    return v0
.end method

.method private getPrimaryText()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0603db

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    const v0, 0x7f060417

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x3

    .line 35
    if-ne v0, v1, :cond_2

    .line 36
    .line 37
    const v0, 0x7f060418

    .line 38
    .line 39
    .line 40
    return v0

    .line 41
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v1, 0x4

    .line 50
    if-ne v0, v1, :cond_3

    .line 51
    .line 52
    const v0, 0x7f060414

    .line 53
    .line 54
    .line 55
    return v0

    .line 56
    :cond_3
    const v0, 0x7f060030

    .line 57
    .line 58
    .line 59
    return v0
.end method


# virtual methods
.method public final b(Landroid/graphics/Canvas;IIII)V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/DashPathEffect;

    .line 2
    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [F

    .line 7
    .line 8
    fill-array-data v2, :array_0

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v0, v2, v3}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Landroid/graphics/Paint;

    .line 16
    .line 17
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/graphics/Paint;->reset()V

    .line 21
    .line 22
    .line 23
    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getIconNor()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-static {v1, v3}, LJ/d;->getColor(Landroid/content/Context;I)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 42
    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 49
    .line 50
    .line 51
    new-instance v0, Landroid/graphics/Path;

    .line 52
    .line 53
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 54
    .line 55
    .line 56
    int-to-float p2, p2

    .line 57
    int-to-float p3, p3

    .line 58
    invoke-virtual {v0, p2, p3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 59
    .line 60
    .line 61
    int-to-float p2, p4

    .line 62
    int-to-float p3, p5

    .line 63
    invoke-virtual {v0, p2, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :array_0
    .array-data 4
        0x40000000    # 2.0f
        0x41200000    # 10.0f
    .end array-data
.end method

.method public final c(I)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    const v0, 0x7f080220

    .line 2
    .line 3
    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    const v0, 0x7f080549

    .line 7
    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->w:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->w:Landroid/graphics/Bitmap;

    .line 23
    .line 24
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->w:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 28
    .line 29
    if-nez p1, :cond_a

    .line 30
    .line 31
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->D:Z

    .line 32
    .line 33
    const/4 v1, 0x4

    .line 34
    const/4 v2, 0x2

    .line 35
    const/4 v3, 0x0

    .line 36
    if-eqz p1, :cond_6

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-ne p1, v2, :cond_3

    .line 47
    .line 48
    const p1, 0x7f08021e

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 56
    .line 57
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-ne p1, v1, :cond_4

    .line 66
    .line 67
    const p1, 0x7f08021f

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    const/4 v1, 0x5

    .line 86
    if-ne p1, v1, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0, v0, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    const p1, 0x7f08021d

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_6
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-ne p1, v2, :cond_7

    .line 114
    .line 115
    const p1, 0x7f080222

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 123
    .line 124
    :cond_7
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-ne p1, v1, :cond_8

    .line 133
    .line 134
    const p1, 0x7f080223

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_8
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    const/4 v1, 0x3

    .line 153
    if-ne p1, v1, :cond_9

    .line 154
    .line 155
    const p1, 0x7f080221

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_9
    invoke-virtual {p0, v0, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f(IZ)Landroid/graphics/Bitmap;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 170
    .line 171
    :cond_a
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->u:Landroid/graphics/Bitmap;

    .line 172
    .line 173
    return-object p1
.end method

.method public final d()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->l()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->j()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k()V

    .line 8
    .line 9
    .line 10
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
    sget-object v1, Lcom/auraudio/music/R$styleable;->MyEgualizerBar:[I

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
    invoke-virtual {p1, v2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->D:Z

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final f(IZ)Landroid/graphics/Bitmap;
    .locals 6

    .line 1
    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v2, p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    iget v2, v0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 17
    .line 18
    iget v0, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    div-int/lit8 p2, p2, 0x5

    .line 32
    .line 33
    mul-int/lit8 p2, p2, 0x3

    .line 34
    .line 35
    :goto_0
    int-to-float v3, v2

    .line 36
    int-to-float v4, p2

    .line 37
    div-float/2addr v3, v4

    .line 38
    const/high16 v4, 0x3f800000    # 1.0f

    .line 39
    .line 40
    cmpg-float v5, v3, v4

    .line 41
    .line 42
    if-gtz v5, :cond_1

    .line 43
    .line 44
    const/high16 v3, 0x3f800000    # 1.0f

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v2, p2

    .line 48
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p2, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    int-to-float p2, v0

    .line 57
    div-float/2addr p2, v3

    .line 58
    float-to-int p2, p2

    .line 59
    invoke-static {p1, v2, p2, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1
.end method

.method public g(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public getMax()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 2
    .line 3
    float-to-int v0, v0

    .line 4
    return v0
.end method

.method public getValueStr()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x18

    .line 6
    .line 7
    int-to-float v0, v0

    .line 8
    const/high16 v1, 0x40000000    # 2.0f

    .line 9
    .line 10
    div-float/2addr v0, v1

    .line 11
    const/4 v1, 0x0

    .line 12
    cmpl-float v1, v0, v1

    .line 13
    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "+"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v2, ""

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_0
    return-object v0
.end method

.method public getprogress()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 2
    .line 3
    neg-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->i:F

    .line 5
    .line 6
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    .line 8
    div-float/2addr v1, v2

    .line 9
    div-float/2addr v0, v1

    .line 10
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 11
    .line 12
    div-float/2addr v1, v2

    .line 13
    mul-float v0, v0, v1

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 20
    .line 21
    div-float/2addr v1, v2

    .line 22
    float-to-int v1, v1

    .line 23
    add-int/2addr v0, v1

    .line 24
    return v0
.end method

.method public h(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->H:Z

    .line 2
    .line 3
    return-void
.end method

.method public final synthetic i()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final j()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->r:Landroid/graphics/Paint;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getPrimaryText()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-static {v1, v2}, LJ/d;->getColor(Landroid/content/Context;I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->r:Landroid/graphics/Paint;

    .line 17
    .line 18
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->r:Landroid/graphics/Paint;

    .line 24
    .line 25
    const/high16 v1, 0x40000000    # 2.0f

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final k()V
    .locals 0

    .line 1
    return-void
.end method

.method public final l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 2
    .line 3
    const v1, -0x262627

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 10
    .line 11
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 23
    .line 24
    const/high16 v1, 0x41000000    # 8.0f

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final m()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->L:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->L:Ljava/lang/Runnable;

    .line 16
    .line 17
    const-wide/16 v2, 0x7d0

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public n()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 2
    .line 3
    float-to-int v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, 0x1

    .line 7
    .line 8
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setprogress(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->m()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public o()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setprogress(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->m()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->l()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->j()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    div-int/lit8 v0, v0, 0xa

    .line 15
    .line 16
    mul-int/lit8 v4, v0, 0x3

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    div-int/lit8 v1, v1, 0x5

    .line 27
    .line 28
    mul-int/lit8 v1, v1, 0x3

    .line 29
    .line 30
    sub-int/2addr v0, v1

    .line 31
    int-to-float v0, v0

    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->i:F

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    div-int/lit8 v3, v0, 0x2

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    div-int/lit8 v5, v0, 0x2

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    sub-int v6, v0, v4

    .line 51
    .line 52
    move-object v1, p0

    .line 53
    move-object v2, p1

    .line 54
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->b(Landroid/graphics/Canvas;IIII)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    div-int/lit8 v0, v0, 0x2

    .line 62
    .line 63
    int-to-float v3, v0

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    int-to-float v4, v0

    .line 69
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    div-int/lit8 v0, v0, 0x2

    .line 74
    .line 75
    int-to-float v5, v0

    .line 76
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->r:Landroid/graphics/Paint;

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    move-object v1, p1

    .line 80
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 84
    .line 85
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 86
    .line 87
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getIconSelect()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-static {v1, v2}, LJ/d;->getColor(Landroid/content/Context;I)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    div-int/lit8 v0, v0, 0x2

    .line 103
    .line 104
    int-to-float v2, v0

    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    div-int/lit8 v0, v0, 0x2

    .line 110
    .line 111
    int-to-float v3, v0

    .line 112
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    div-int/lit8 v0, v0, 0x2

    .line 117
    .line 118
    int-to-float v0, v0

    .line 119
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 120
    .line 121
    add-float v4, v0, v1

    .line 122
    .line 123
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    div-int/lit8 v0, v0, 0x2

    .line 128
    .line 129
    int-to-float v0, v0

    .line 130
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 131
    .line 132
    add-float v5, v0, v1

    .line 133
    .line 134
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->q:Landroid/graphics/Paint;

    .line 135
    .line 136
    move-object v1, p1

    .line 137
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 138
    .line 139
    .line 140
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->g:I

    .line 141
    .line 142
    if-nez v0, :cond_0

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k()V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 148
    .line 149
    const v1, -0x777778

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    div-int/lit8 v0, v0, 0x2

    .line 160
    .line 161
    int-to-float v0, v0

    .line 162
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 163
    .line 164
    add-float/2addr v0, v1

    .line 165
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    div-int/lit8 v1, v1, 0x2

    .line 170
    .line 171
    int-to-float v1, v1

    .line 172
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 173
    .line 174
    add-float/2addr v1, v2

    .line 175
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    div-int/lit8 v2, v2, 0xa

    .line 180
    .line 181
    mul-int/lit8 v2, v2, 0x3

    .line 182
    .line 183
    int-to-float v2, v2

    .line 184
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 185
    .line 186
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 187
    .line 188
    .line 189
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 190
    .line 191
    const/4 v1, -0x1

    .line 192
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    div-int/lit8 v0, v0, 0x2

    .line 200
    .line 201
    int-to-float v0, v0

    .line 202
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 203
    .line 204
    add-float/2addr v0, v1

    .line 205
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    div-int/lit8 v1, v1, 0x2

    .line 210
    .line 211
    int-to-float v1, v1

    .line 212
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 213
    .line 214
    add-float/2addr v1, v2

    .line 215
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    div-int/lit8 v2, v2, 0xa

    .line 220
    .line 221
    mul-int/lit8 v2, v2, 0x3

    .line 222
    .line 223
    add-int/lit8 v2, v2, -0x1

    .line 224
    .line 225
    int-to-float v2, v2

    .line 226
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 227
    .line 228
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 229
    .line 230
    .line 231
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 232
    .line 233
    const v1, -0xffff01

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    div-int/lit8 v0, v0, 0x2

    .line 244
    .line 245
    int-to-float v0, v0

    .line 246
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 247
    .line 248
    add-float/2addr v0, v1

    .line 249
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    div-int/lit8 v1, v1, 0x2

    .line 254
    .line 255
    int-to-float v1, v1

    .line 256
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 257
    .line 258
    add-float/2addr v1, v2

    .line 259
    const/high16 v2, 0x40a00000    # 5.0f

    .line 260
    .line 261
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->t:Landroid/graphics/Paint;

    .line 262
    .line 263
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 264
    .line 265
    .line 266
    goto :goto_1

    .line 267
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->C:I

    .line 268
    .line 269
    if-nez v0, :cond_2

    .line 270
    .line 271
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    const v1, 0x7f080220

    .line 276
    .line 277
    .line 278
    if-nez v0, :cond_1

    .line 279
    .line 280
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c(I)Landroid/graphics/Bitmap;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    goto :goto_0

    .line 285
    :cond_1
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c(I)Landroid/graphics/Bitmap;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    goto :goto_0

    .line 290
    :cond_2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c(I)Landroid/graphics/Bitmap;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    div-int/lit8 v1, v1, 0x2

    .line 299
    .line 300
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    div-int/lit8 v2, v2, 0x2

    .line 305
    .line 306
    sub-int/2addr v1, v2

    .line 307
    int-to-float v1, v1

    .line 308
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    iput v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 313
    .line 314
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    div-int/lit8 v2, v2, 0x2

    .line 319
    .line 320
    int-to-float v2, v2

    .line 321
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 322
    .line 323
    add-float/2addr v2, v3

    .line 324
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 325
    .line 326
    div-int/lit8 v3, v3, 0x2

    .line 327
    .line 328
    int-to-float v3, v3

    .line 329
    sub-float/2addr v2, v3

    .line 330
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->s:Landroid/graphics/Paint;

    .line 331
    .line 332
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 333
    .line 334
    .line 335
    :goto_1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 336
    .line 337
    if-eqz v0, :cond_6

    .line 338
    .line 339
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->H:Z

    .line 340
    .line 341
    if-eqz v0, :cond_6

    .line 342
    .line 343
    const v0, 0x7f080549

    .line 344
    .line 345
    .line 346
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c(I)Landroid/graphics/Bitmap;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    div-int/lit8 v0, v0, 0x2

    .line 355
    .line 356
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    div-int/lit8 v2, v2, 0x2

    .line 361
    .line 362
    sub-int/2addr v0, v2

    .line 363
    int-to-float v0, v0

    .line 364
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 365
    .line 366
    .line 367
    move-result v8

    .line 368
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    div-int/lit8 v2, v2, 0x2

    .line 373
    .line 374
    int-to-float v2, v2

    .line 375
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 376
    .line 377
    add-float/2addr v2, v3

    .line 378
    int-to-float v9, v8

    .line 379
    sub-float/2addr v2, v9

    .line 380
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 381
    .line 382
    div-int/lit8 v3, v3, 0x2

    .line 383
    .line 384
    int-to-float v3, v3

    .line 385
    sub-float/2addr v2, v3

    .line 386
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 387
    .line 388
    int-to-float v3, v3

    .line 389
    sub-float/2addr v2, v3

    .line 390
    const/4 v10, 0x0

    .line 391
    cmpg-float v2, v2, v10

    .line 392
    .line 393
    if-gtz v2, :cond_4

    .line 394
    .line 395
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->z:Landroid/graphics/Matrix;

    .line 396
    .line 397
    if-nez v2, :cond_3

    .line 398
    .line 399
    new-instance v2, Landroid/graphics/Matrix;

    .line 400
    .line 401
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 402
    .line 403
    .line 404
    iput-object v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->z:Landroid/graphics/Matrix;

    .line 405
    .line 406
    const/high16 v3, 0x3f800000    # 1.0f

    .line 407
    .line 408
    const/high16 v4, -0x40800000    # -1.0f

    .line 409
    .line 410
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 411
    .line 412
    .line 413
    :cond_3
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->z:Landroid/graphics/Matrix;

    .line 414
    .line 415
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 416
    .line 417
    .line 418
    move-result v4

    .line 419
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    const/4 v7, 0x1

    .line 424
    const/4 v2, 0x0

    .line 425
    const/4 v3, 0x0

    .line 426
    invoke-static/range {v1 .. v7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    div-int/lit8 v2, v2, 0x2

    .line 435
    .line 436
    int-to-float v2, v2

    .line 437
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 438
    .line 439
    add-float/2addr v2, v3

    .line 440
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 441
    .line 442
    div-int/lit8 v3, v3, 0x2

    .line 443
    .line 444
    int-to-float v3, v3

    .line 445
    add-float/2addr v2, v3

    .line 446
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 447
    .line 448
    int-to-float v3, v3

    .line 449
    add-float/2addr v2, v3

    .line 450
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->s:Landroid/graphics/Paint;

    .line 451
    .line 452
    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 453
    .line 454
    .line 455
    goto :goto_2

    .line 456
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 457
    .line 458
    .line 459
    move-result v2

    .line 460
    div-int/lit8 v2, v2, 0x2

    .line 461
    .line 462
    int-to-float v2, v2

    .line 463
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 464
    .line 465
    add-float/2addr v2, v3

    .line 466
    sub-float/2addr v2, v9

    .line 467
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 468
    .line 469
    div-int/lit8 v3, v3, 0x2

    .line 470
    .line 471
    int-to-float v3, v3

    .line 472
    sub-float/2addr v2, v3

    .line 473
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 474
    .line 475
    int-to-float v3, v3

    .line 476
    sub-float/2addr v2, v3

    .line 477
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->s:Landroid/graphics/Paint;

    .line 478
    .line 479
    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 480
    .line 481
    .line 482
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->y:Landroid/graphics/Paint;

    .line 483
    .line 484
    const/high16 v1, -0x1000000

    .line 485
    .line 486
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 487
    .line 488
    .line 489
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 490
    .line 491
    const/high16 v2, 0x41500000    # 13.0f

    .line 492
    .line 493
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 494
    .line 495
    .line 496
    move-result v1

    .line 497
    int-to-float v1, v1

    .line 498
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getValueStr()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v1

    .line 505
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->x:Landroid/graphics/Rect;

    .line 506
    .line 507
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 508
    .line 509
    .line 510
    move-result v3

    .line 511
    const/4 v4, 0x0

    .line 512
    invoke-virtual {v0, v1, v4, v3, v2}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 520
    .line 521
    .line 522
    move-result v2

    .line 523
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 524
    .line 525
    .line 526
    move-result v4

    .line 527
    div-int/lit8 v4, v4, 0x2

    .line 528
    .line 529
    int-to-float v4, v4

    .line 530
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 531
    .line 532
    add-float/2addr v4, v5

    .line 533
    sub-float/2addr v4, v9

    .line 534
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 535
    .line 536
    div-int/lit8 v5, v5, 0x2

    .line 537
    .line 538
    int-to-float v5, v5

    .line 539
    sub-float/2addr v4, v5

    .line 540
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 541
    .line 542
    int-to-float v5, v5

    .line 543
    sub-float/2addr v4, v5

    .line 544
    cmpg-float v4, v4, v10

    .line 545
    .line 546
    if-gtz v4, :cond_5

    .line 547
    .line 548
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 549
    .line 550
    .line 551
    move-result v4

    .line 552
    div-int/lit8 v4, v4, 0x2

    .line 553
    .line 554
    div-int/lit8 v3, v3, 0x2

    .line 555
    .line 556
    sub-int/2addr v4, v3

    .line 557
    int-to-float v3, v4

    .line 558
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 559
    .line 560
    .line 561
    move-result v4

    .line 562
    div-int/lit8 v4, v4, 0x2

    .line 563
    .line 564
    int-to-float v4, v4

    .line 565
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 566
    .line 567
    add-float/2addr v4, v5

    .line 568
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 569
    .line 570
    div-int/lit8 v5, v5, 0x2

    .line 571
    .line 572
    int-to-float v5, v5

    .line 573
    add-float/2addr v4, v5

    .line 574
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 575
    .line 576
    int-to-float v5, v5

    .line 577
    add-float/2addr v4, v5

    .line 578
    div-int/lit8 v8, v8, 0x2

    .line 579
    .line 580
    int-to-float v5, v8

    .line 581
    add-float/2addr v4, v5

    .line 582
    int-to-float v2, v2

    .line 583
    add-float/2addr v4, v2

    .line 584
    invoke-virtual {p1, v1, v3, v4, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 585
    .line 586
    .line 587
    goto :goto_3

    .line 588
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 589
    .line 590
    .line 591
    move-result v2

    .line 592
    div-int/lit8 v2, v2, 0x2

    .line 593
    .line 594
    div-int/lit8 v3, v3, 0x2

    .line 595
    .line 596
    sub-int/2addr v2, v3

    .line 597
    int-to-float v2, v2

    .line 598
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 599
    .line 600
    .line 601
    move-result v3

    .line 602
    div-int/lit8 v3, v3, 0x2

    .line 603
    .line 604
    int-to-float v3, v3

    .line 605
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 606
    .line 607
    add-float/2addr v3, v4

    .line 608
    div-int/lit8 v8, v8, 0x2

    .line 609
    .line 610
    int-to-float v4, v8

    .line 611
    sub-float/2addr v3, v4

    .line 612
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o:I

    .line 613
    .line 614
    div-int/lit8 v4, v4, 0x2

    .line 615
    .line 616
    int-to-float v4, v4

    .line 617
    sub-float/2addr v3, v4

    .line 618
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->p:I

    .line 619
    .line 620
    int-to-float v4, v4

    .line 621
    sub-float/2addr v3, v4

    .line 622
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 623
    .line 624
    .line 625
    :cond_6
    :goto_3
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->L:Ljava/lang/Runnable;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/high16 v1, 0x40000000    # 2.0f

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v0, :cond_c

    .line 22
    .line 23
    if-eq v0, v3, :cond_8

    .line 24
    .line 25
    if-eq v0, v2, :cond_1

    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 33
    .line 34
    .line 35
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    .line 36
    .line 37
    if-eqz v0, :cond_6

    .line 38
    .line 39
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 40
    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 44
    .line 45
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c:F

    .line 50
    .line 51
    sub-float/2addr v0, v2

    .line 52
    float-to-int v0, v0

    .line 53
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 54
    .line 55
    int-to-float v0, v0

    .line 56
    add-float/2addr v2, v0

    .line 57
    iput v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->i:F

    .line 64
    .line 65
    div-float v4, v2, v1

    .line 66
    .line 67
    cmpl-float v0, v0, v4

    .line 68
    .line 69
    if-lez v0, :cond_4

    .line 70
    .line 71
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    cmpl-float v0, v0, v4

    .line 75
    .line 76
    if-lez v0, :cond_3

    .line 77
    .line 78
    div-float/2addr v2, v1

    .line 79
    iput v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    div-float/2addr v2, v1

    .line 83
    neg-float v0, v2

    .line 84
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 85
    .line 86
    :cond_4
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c:F

    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;

    .line 96
    .line 97
    if-eqz p1, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    invoke-interface {p1, p0, v0, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;->T1(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;IZ)V

    .line 104
    .line 105
    .line 106
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->O:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;

    .line 107
    .line 108
    if-eqz p1, :cond_e

    .line 109
    .line 110
    invoke-interface {p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;->onChanged()V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_1

    .line 114
    .line 115
    :cond_6
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 116
    .line 117
    if-eqz p1, :cond_7

    .line 118
    .line 119
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 120
    .line 121
    .line 122
    :cond_7
    return v4

    .line 123
    :cond_8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->b:F

    .line 128
    .line 129
    sub-float/2addr v0, v1

    .line 130
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const/high16 v1, 0x41200000    # 10.0f

    .line 135
    .line 136
    cmpg-float v0, v0, v1

    .line 137
    .line 138
    if-gez v0, :cond_9

    .line 139
    .line 140
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c:F

    .line 145
    .line 146
    sub-float/2addr v0, v2

    .line 147
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    cmpg-float v0, v0, v1

    .line 152
    .line 153
    if-gez v0, :cond_9

    .line 154
    .line 155
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 156
    .line 157
    .line 158
    move-result-wide v0

    .line 159
    iget-wide v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->I:J

    .line 160
    .line 161
    sub-long/2addr v0, v5

    .line 162
    const-wide/16 v5, 0x12c

    .line 163
    .line 164
    cmp-long v2, v0, v5

    .line 165
    .line 166
    if-lez v2, :cond_9

    .line 167
    .line 168
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->M:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$a;

    .line 169
    .line 170
    if-eqz v0, :cond_9

    .line 171
    .line 172
    invoke-interface {v0, p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$a;->onLongClick(Landroid/view/View;)V

    .line 173
    .line 174
    .line 175
    :cond_9
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    .line 176
    .line 177
    if-eqz v0, :cond_a

    .line 178
    .line 179
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 180
    .line 181
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setprogress(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c:F

    .line 195
    .line 196
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;

    .line 197
    .line 198
    if-eqz p1, :cond_e

    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-interface {p1, p0, v0, v3}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;->T1(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;IZ)V

    .line 205
    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_a
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 209
    .line 210
    if-eqz p1, :cond_b

    .line 211
    .line 212
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 213
    .line 214
    .line 215
    :cond_b
    return v4

    .line 216
    :cond_c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 217
    .line 218
    .line 219
    move-result-wide v5

    .line 220
    iput-wide v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->I:J

    .line 221
    .line 222
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->b:F

    .line 227
    .line 228
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c:F

    .line 233
    .line 234
    iget p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->b:F

    .line 235
    .line 236
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->d:F

    .line 237
    .line 238
    sub-float/2addr p1, v0

    .line 239
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    div-int/2addr v0, v2

    .line 244
    int-to-float v0, v0

    .line 245
    sub-float/2addr p1, v0

    .line 246
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->c:F

    .line 251
    .line 252
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 253
    .line 254
    sub-float/2addr v0, v5

    .line 255
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 256
    .line 257
    .line 258
    move-result v5

    .line 259
    div-int/2addr v5, v2

    .line 260
    int-to-float v5, v5

    .line 261
    sub-float/2addr v0, v5

    .line 262
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    div-int/2addr v5, v2

    .line 271
    int-to-float v2, v5

    .line 272
    cmpg-float p1, p1, v2

    .line 273
    .line 274
    if-gez p1, :cond_f

    .line 275
    .line 276
    mul-float v2, v2, v1

    .line 277
    .line 278
    cmpg-float p1, v0, v2

    .line 279
    .line 280
    if-gez p1, :cond_f

    .line 281
    .line 282
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 283
    .line 284
    .line 285
    move-result p1

    .line 286
    if-nez p1, :cond_d

    .line 287
    .line 288
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->k:Landroid/content/Context;

    .line 289
    .line 290
    const v0, 0x7f13026d

    .line 291
    .line 292
    .line 293
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 294
    .line 295
    .line 296
    return v4

    .line 297
    :cond_d
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    .line 298
    .line 299
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 300
    .line 301
    :cond_e
    :goto_1
    return v3

    .line 302
    :cond_f
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 303
    .line 304
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->f:Z

    .line 305
    .line 306
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 307
    .line 308
    .line 309
    return v4
.end method

.method public setBitmapResour(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->C:I

    .line 2
    .line 3
    return-void
.end method

.method public setCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public setMax(I)V
    .locals 0

    .line 1
    int-to-float p1, p1

    .line 2
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 3
    .line 4
    return-void
.end method

.method public setOnChangetListener(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;

    .line 2
    .line 3
    return-void
.end method

.method public setOnEqLongClickListener(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->M:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnTouchToChangedListener(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->O:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;

    .line 2
    .line 3
    return-void
.end method

.method public setProgressColor(I)V
    .locals 0

    return-void
.end method

.method public setprogress(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->K:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    div-int/lit8 v1, v1, 0x5

    .line 12
    .line 13
    mul-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    sub-int/2addr v0, v1

    .line 16
    int-to-float v0, v0

    .line 17
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->i:F

    .line 18
    .line 19
    int-to-float p1, p1

    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->h:F

    .line 21
    .line 22
    div-float/2addr p1, v1

    .line 23
    const/high16 v1, 0x3f000000    # 0.5f

    .line 24
    .line 25
    sub-float/2addr p1, v1

    .line 26
    neg-float p1, p1

    .line 27
    mul-float p1, p1, v0

    .line 28
    .line 29
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->e:F

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-interface {p1, p0, v0, v1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;->T1(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;IZ)V

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getValueStr()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
