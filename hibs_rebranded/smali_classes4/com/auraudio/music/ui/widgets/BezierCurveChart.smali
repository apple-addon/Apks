.class public Lcom/auraudio/music/ui/widgets/BezierCurveChart;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;
    }
.end annotation


# static fields
.field public static final t:F = 1.0f

.field public static final u:F = 16.0f

.field public static final v:Ljava/lang/String; = "BezierCurveChart"


# instance fields
.field public a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

.field public b:Landroid/graphics/Paint;

.field public c:Landroid/graphics/Paint;

.field public d:Landroid/graphics/Rect;

.field public e:Landroid/graphics/Paint;

.field public f:Landroid/graphics/Path;

.field public g:Landroid/graphics/Path;

.field public h:Landroid/graphics/Paint;

.field public i:Landroid/graphics/Paint;

.field public j:[Ljava/lang/String;

.field public k:[Ljava/lang/String;

.field public l:F

.field public m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;",
            ">;"
        }
    .end annotation
.end field

.field public n:F

.field public o:Landroid/graphics/Rect;

.field public p:Landroid/graphics/Rect;

.field public q:Landroid/graphics/RectF;

.field public r:Ljava/lang/String;

.field public s:Landroid/graphics/Paint;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    .line 3
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    .line 4
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 5
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    .line 6
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->f:Landroid/graphics/Path;

    .line 7
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->g:Landroid/graphics/Path;

    .line 8
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    .line 9
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 10
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->o:Landroid/graphics/Rect;

    .line 11
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->p:Landroid/graphics/Rect;

    .line 12
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->q:Landroid/graphics/RectF;

    .line 13
    const-string p1, "1111"

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->r:Ljava/lang/String;

    .line 14
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Cap;->SQUARE:Landroid/graphics/Paint$Cap;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    const/high16 v1, 0x40800000    # 4.0f

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->getEqColor()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 25
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 26
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f060034

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    const/16 v2, 0x32

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 30
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->getGridColor()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 31
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    const v0, 0x3e99999a    # 0.3f

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 33
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v2, 0x7f060413

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 34
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 35
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->getPrimaryText()I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 37
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/high16 v2, 0x41080000    # 8.5f

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 38
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 39
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 40
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    .line 41
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    .line 42
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 43
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    .line 44
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->f:Landroid/graphics/Path;

    .line 45
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->g:Landroid/graphics/Path;

    .line 46
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    .line 47
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 48
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->o:Landroid/graphics/Rect;

    .line 49
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->p:Landroid/graphics/Rect;

    .line 50
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->q:Landroid/graphics/RectF;

    .line 51
    const-string p1, "1111"

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->r:Ljava/lang/String;

    .line 52
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    .line 53
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    const/4 p2, -0x1

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 54
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    sget-object p2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 55
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Cap;->SQUARE:Landroid/graphics/Paint$Cap;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 56
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    const/high16 v0, 0x40800000    # 4.0f

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 57
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 58
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 59
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 60
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 61
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->getEqColor()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 62
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 63
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 64
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f060034

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 65
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    const/16 v1, 0x32

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 66
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 67
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 68
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->getGridColor()I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 69
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 70
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    const p2, 0x3e99999a    # 0.3f

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 71
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v1, 0x7f060413

    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 72
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const/high16 v1, 0x41200000    # 10.0f

    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result p2

    int-to-float p2, p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 73
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 74
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->getPrimaryText()I

    move-result v1

    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 75
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const/high16 v1, 0x41080000    # 8.5f

    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result p2

    int-to-float p2, p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 76
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    return-void
.end method

.method private getEqColor()I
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
    const v0, 0x7f0603af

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

.method private getGridColor()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x4

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f060414

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    const/16 v0, 0x92

    .line 25
    .line 26
    const/16 v1, 0xd0

    .line 27
    .line 28
    invoke-static {v0, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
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
    const v0, 0x7f0600e5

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
.method public final a(II)V
    .locals 7

    .line 1
    const/high16 v0, 0x42880000    # 68.0f

    .line 2
    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->l:F

    .line 4
    .line 5
    int-to-float p2, p2

    .line 6
    div-float v0, p2, v0

    .line 7
    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->n:F

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    add-int/lit8 v1, v1, -0x1

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 23
    .line 24
    iget v0, v0, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 34
    .line 35
    iget v1, v1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 36
    .line 37
    sub-float/2addr v0, v1

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 45
    .line 46
    iget v1, v1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 47
    .line 48
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-ge v2, v3, :cond_1

    .line 55
    .line 56
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 63
    .line 64
    new-instance v4, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 65
    .line 66
    invoke-direct {v4}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>()V

    .line 67
    .line 68
    .line 69
    iget v5, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 70
    .line 71
    sub-float/2addr v5, v1

    .line 72
    int-to-float v6, p1

    .line 73
    mul-float v5, v5, v6

    .line 74
    .line 75
    div-float/2addr v5, v0

    .line 76
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 77
    .line 78
    iget v6, v6, Landroid/graphics/Rect;->left:I

    .line 79
    .line 80
    int-to-float v6, v6

    .line 81
    add-float/2addr v5, v6

    .line 82
    iput v5, v4, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 83
    .line 84
    iget v3, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 85
    .line 86
    iget v5, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->n:F

    .line 87
    .line 88
    mul-float v3, v3, v5

    .line 89
    .line 90
    sub-float v3, p2, v3

    .line 91
    .line 92
    iput v3, v4, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 93
    .line 94
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 95
    .line 96
    array-length v5, v3

    .line 97
    if-lt v2, v5, :cond_0

    .line 98
    .line 99
    return-void

    .line 100
    :cond_0
    aput-object v4, v3, v2

    .line 101
    .line 102
    add-int/lit8 v2, v2, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_1
    return-void
.end method

.method public final b(Landroid/graphics/Path;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Path;->reset()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget-object v0, v0, v1

    .line 8
    .line 9
    iget v2, v0, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 10
    .line 11
    iget v0, v0, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 12
    .line 13
    invoke-virtual {p1, v2, v0}, Landroid/graphics/Path;->moveTo(FF)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 17
    .line 18
    array-length v0, v0

    .line 19
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 20
    .line 21
    array-length v3, v2

    .line 22
    add-int/lit8 v3, v3, -0x1

    .line 23
    .line 24
    if-ge v1, v3, :cond_0

    .line 25
    .line 26
    aget-object v3, v2, v1

    .line 27
    .line 28
    iget v4, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    aget-object v2, v2, v1

    .line 33
    .line 34
    iget v5, v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 35
    .line 36
    add-float/2addr v5, v4

    .line 37
    const/high16 v6, 0x40000000    # 2.0f

    .line 38
    .line 39
    div-float/2addr v5, v6

    .line 40
    iget v3, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 41
    .line 42
    iget v2, v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 43
    .line 44
    add-float/2addr v2, v3

    .line 45
    div-float/2addr v2, v6

    .line 46
    invoke-virtual {p1, v4, v3, v5, v2}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 51
    .line 52
    aget-object v0, v2, v0

    .line 53
    .line 54
    iget v1, v0, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 55
    .line 56
    iget v0, v0, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 57
    .line 58
    invoke-virtual {p1, v1, v0, v1, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;FF)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->f:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b(Landroid/graphics/Path;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->f:Landroid/graphics/Path;

    .line 7
    .line 8
    iget-object p3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final d(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->r:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 4
    .line 5
    iget v1, v1, Landroid/graphics/Rect;->top:I

    .line 6
    .line 7
    int-to-double v1, v1

    .line 8
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {p0, v3}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h(Landroid/graphics/Paint;)F

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    float-to-double v3, v3

    .line 15
    const-wide v5, 0x3ff3333333333333L    # 1.2

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    mul-double v3, v3, v5

    .line 21
    .line 22
    add-double/2addr v1, v3

    .line 23
    double-to-float v1, v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    .line 25
    .line 26
    const/high16 v3, 0x41a00000    # 20.0f

    .line 27
    .line 28
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final e(Landroid/graphics/Canvas;I)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x1

    .line 5
    sub-int/2addr v0, v1

    .line 6
    int-to-float p2, p2

    .line 7
    int-to-float v2, v0

    .line 8
    div-float/2addr p2, v2

    .line 9
    :goto_0
    if-ge v1, v0, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    int-to-float v3, v3

    .line 16
    int-to-float v4, v1

    .line 17
    mul-float v4, v4, p2

    .line 18
    .line 19
    add-float v8, v3, v4

    .line 20
    .line 21
    iget v3, v2, Landroid/graphics/Rect;->top:I

    .line 22
    .line 23
    int-to-float v7, v3

    .line 24
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 25
    .line 26
    int-to-float v9, v2

    .line 27
    iget-object v10, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    .line 28
    .line 29
    move-object v5, p1

    .line 30
    move v6, v8

    .line 31
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 38
    .line 39
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 40
    .line 41
    int-to-float v0, v0

    .line 42
    :goto_1
    add-float/2addr v0, p2

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 44
    .line 45
    iget v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 46
    .line 47
    int-to-float v2, v2

    .line 48
    cmpg-float v2, v0, v2

    .line 49
    .line 50
    if-gez v2, :cond_1

    .line 51
    .line 52
    iget v2, v1, Landroid/graphics/Rect;->left:I

    .line 53
    .line 54
    int-to-float v2, v2

    .line 55
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 56
    .line 57
    int-to-float v4, v1

    .line 58
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    .line 59
    .line 60
    move-object v1, p1

    .line 61
    move v3, v0

    .line 62
    move v5, v0

    .line 63
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    return-void
.end method

.method public final f(Landroid/graphics/Canvas;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 4
    .line 5
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    sub-int/2addr v1, v2

    .line 8
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/high16 v3, 0x40400000    # 3.0f

    .line 15
    .line 16
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    sub-int/2addr v0, v2

    .line 21
    int-to-float v0, v0

    .line 22
    int-to-float v1, v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 24
    .line 25
    array-length v2, v2

    .line 26
    add-int/lit8 v2, v2, -0x1

    .line 27
    .line 28
    int-to-float v2, v2

    .line 29
    div-float/2addr v1, v2

    .line 30
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 31
    .line 32
    iget v4, v2, Landroid/graphics/Rect;->bottom:I

    .line 33
    .line 34
    int-to-double v4, v4

    .line 35
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {p0, v6}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h(Landroid/graphics/Paint;)F

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    float-to-double v6, v6

    .line 42
    const-wide v8, 0x3ff3333333333333L    # 1.2

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    mul-double v6, v6, v8

    .line 48
    .line 49
    sub-double/2addr v4, v6

    .line 50
    double-to-int v4, v4

    .line 51
    iput v4, v2, Landroid/graphics/Rect;->bottom:I

    .line 52
    .line 53
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 54
    .line 55
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 62
    .line 63
    .line 64
    const/4 v2, 0x0

    .line 65
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 66
    .line 67
    array-length v4, v3

    .line 68
    const/high16 v5, 0x40000000    # 2.0f

    .line 69
    .line 70
    if-ge v2, v4, :cond_2

    .line 71
    .line 72
    aget-object v3, v3, v2

    .line 73
    .line 74
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 75
    .line 76
    iget v4, v4, Landroid/graphics/Rect;->left:I

    .line 77
    .line 78
    int-to-float v4, v4

    .line 79
    int-to-float v6, v2

    .line 80
    mul-float v6, v6, v1

    .line 81
    .line 82
    add-float/2addr v4, v6

    .line 83
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 84
    .line 85
    invoke-virtual {p0, v6, v3}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i(Landroid/graphics/Paint;Ljava/lang/String;)F

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-nez v2, :cond_0

    .line 90
    .line 91
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 92
    .line 93
    iget v4, v4, Landroid/graphics/Rect;->left:I

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    add-int/2addr v4, v5

    .line 104
    int-to-float v4, v4

    .line 105
    goto :goto_1

    .line 106
    :cond_0
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 107
    .line 108
    array-length v7, v7

    .line 109
    add-int/lit8 v7, v7, -0x1

    .line 110
    .line 111
    if-ne v2, v7, :cond_1

    .line 112
    .line 113
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 114
    .line 115
    iget v4, v4, Landroid/graphics/Rect;->right:I

    .line 116
    .line 117
    int-to-float v4, v4

    .line 118
    sub-float/2addr v4, v6

    .line 119
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    int-to-float v5, v5

    .line 128
    sub-float/2addr v4, v5

    .line 129
    goto :goto_1

    .line 130
    :cond_1
    div-float/2addr v6, v5

    .line 131
    sub-float/2addr v4, v6

    .line 132
    :goto_1
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 133
    .line 134
    invoke-virtual {p1, v3, v4, v0, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 135
    .line 136
    .line 137
    add-int/lit8 v2, v2, 0x1

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 141
    .line 142
    iget v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 143
    .line 144
    int-to-float v0, v0

    .line 145
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 146
    .line 147
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h(Landroid/graphics/Paint;)F

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    mul-float v1, v1, v5

    .line 152
    .line 153
    sub-float/2addr v0, v1

    .line 154
    float-to-int v0, v0

    .line 155
    iput v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 156
    .line 157
    return-void
.end method

.method public final g([Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    array-length v2, v0

    .line 15
    add-int/lit8 v2, v2, -0x1

    .line 16
    .line 17
    if-ge v1, v2, :cond_0

    .line 18
    .line 19
    aget-object v2, v0, v1

    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    aget-object v3, v0, v1

    .line 24
    .line 25
    iget v4, v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 26
    .line 27
    iget v5, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 28
    .line 29
    add-float/2addr v4, v5

    .line 30
    const/high16 v5, 0x40000000    # 2.0f

    .line 31
    .line 32
    div-float/2addr v4, v5

    .line 33
    float-to-int v4, v4

    .line 34
    new-instance v5, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 35
    .line 36
    invoke-direct {v5}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v6, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 40
    .line 41
    invoke-direct {v6}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>()V

    .line 42
    .line 43
    .line 44
    iget v7, v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 45
    .line 46
    iput v7, v5, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 47
    .line 48
    int-to-float v4, v4

    .line 49
    iput v4, v5, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 50
    .line 51
    iget v7, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 52
    .line 53
    iput v7, v6, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 54
    .line 55
    iput v4, v6, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 56
    .line 57
    new-instance v4, Landroid/graphics/Path;

    .line 58
    .line 59
    invoke-direct {v4}, Landroid/graphics/Path;-><init>()V

    .line 60
    .line 61
    .line 62
    iget v7, v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 63
    .line 64
    iget v2, v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 65
    .line 66
    invoke-virtual {v4, v7, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 67
    .line 68
    .line 69
    iget v9, v5, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 70
    .line 71
    iget v10, v5, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 72
    .line 73
    iget v11, v6, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 74
    .line 75
    iget v12, v6, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 76
    .line 77
    iget v13, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 78
    .line 79
    iget v14, v3, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->b:F

    .line 80
    .line 81
    move-object v8, v4

    .line 82
    invoke-virtual/range {v8 .. v14}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 83
    .line 84
    .line 85
    move-object/from16 v2, p2

    .line 86
    .line 87
    move-object/from16 v3, p3

    .line 88
    .line 89
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    return-void
.end method

.method public getBorderPaint()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object v0
.end method

.method public getChartBgPaint()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurvePaint()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGridPaint()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabelPaint()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTipTextPaint()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Landroid/graphics/Paint;)F
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget v0, p1, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 8
    .line 9
    sub-float/2addr v0, p1

    .line 10
    float-to-double v0, v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    double-to-float p1, v0

    .line 16
    const/high16 v0, 0x40000000    # 2.0f

    .line 17
    .line 18
    sub-float/2addr p1, v0

    .line 19
    return p1
.end method

.method public i(Landroid/graphics/Paint;Ljava/lang/String;)F
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public j(Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;",
            ">;[",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    new-array p2, p2, [Ljava/lang/String;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 14
    .line 15
    array-length p2, p2

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-ge v0, p2, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, ""

    .line 22
    .line 23
    aput-object v2, v1, v0

    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->r:Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    new-array p1, p1, [Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 37
    .line 38
    invoke-super {p0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public k(Ljava/util/List;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;",
            ">;[",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j:[Ljava/lang/String;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->r:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->k:[Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    new-array p1, p1, [Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 16
    .line 17
    invoke-super {p0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->f(Landroid/graphics/Canvas;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->d:Landroid/graphics/Rect;

    .line 14
    .line 15
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 16
    .line 17
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iget v2, v0, Landroid/graphics/Rect;->right:I

    .line 21
    .line 22
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 23
    .line 24
    sub-int/2addr v2, v0

    .line 25
    :try_start_0
    invoke-virtual {p0, v2, v1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a(II)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e(Landroid/graphics/Canvas;I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    .line 34
    .line 35
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->g([Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception p1

    .line 40
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    :goto_0
    return-void
.end method

.method public setBorderPaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->b:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-void
.end method

.method public setChartBgPaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->c:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-void
.end method

.method public setCurvePaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->e:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-void
.end method

.method public setData(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->m:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    new-array p1, p1, [Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->a:[Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 10
    .line 11
    invoke-super {p0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setGridPaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->h:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-void
.end method

.method public setLabelPaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->i:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-void
.end method

.method public setLayoutParm(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    int-to-float p1, p1

    .line 6
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 11
    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-direct {v0, p1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setTipTextPaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->s:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-void
.end method
