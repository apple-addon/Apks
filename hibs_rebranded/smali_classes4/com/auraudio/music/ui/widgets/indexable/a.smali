.class public Lcom/auraudio/music/ui/widgets/indexable/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/indexable/a$b;,
        Lcom/auraudio/music/ui/widgets/indexable/a$c;,
        Lcom/auraudio/music/ui/widgets/indexable/a$d;
    }
.end annotation


# static fields
.field public static final D:I = 0x0

.field public static final E:I = 0x1

.field public static final F:I = 0x2

.field public static final G:I = 0x3


# instance fields
.field public A:Lcom/auraudio/music/ui/widgets/indexable/a$d;

.field public B:Z

.field public C:Landroid/os/Handler;

.field public a:F

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:F

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Z

.field public l:Landroid/widget/ListView;

.field public m:Landroid/widget/GridView;

.field public n:Landroidx/recyclerview/widget/RecyclerView;

.field public o:Landroid/widget/SectionIndexer;

.field public p:[Ljava/lang/String;

.field public q:Landroid/graphics/RectF;

.field public r:Landroid/graphics/Paint;

.field public s:Landroid/graphics/Paint;

.field public t:Landroid/graphics/Paint;

.field public u:F

.field public v:F

.field public w:Lcom/auraudio/music/ui/widgets/indexable/a$c;

.field public x:Lcom/auraudio/music/ui/widgets/indexable/a$b;

.field public y:Z

.field public z:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/GridView;)V
    .locals 2

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    const/4 v1, -0x1

    .line 24
    iput v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->k:Z

    const/4 v1, 0x0

    .line 26
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 27
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 28
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 30
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->y:Z

    .line 32
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 33
    new-instance v0, Lcom/auraudio/music/ui/widgets/indexable/a$a;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/indexable/a$a;-><init>(Lcom/auraudio/music/ui/widgets/indexable/a;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 34
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->scaledDensity:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 36
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getScreeSizeHeight(Landroid/content/Context;)F

    move-result p1

    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->z:F

    .line 37
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 38
    invoke-virtual {p2}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->w(Landroid/widget/Adapter;)V

    .line 39
    iget p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    const/high16 p2, 0x41a00000    # 20.0f

    mul-float v0, p1, p2

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->a:F

    const/high16 v0, 0x40000000    # 2.0f

    mul-float v0, v0, p1

    .line 40
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    const/high16 v0, 0x40a00000    # 5.0f

    mul-float v0, v0, p1

    .line 41
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->c:F

    mul-float p1, p1, p2

    .line 42
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->u:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/widget/ListView;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    const/4 v1, -0x1

    .line 3
    iput v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->k:Z

    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 6
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 7
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 9
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->y:Z

    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 12
    new-instance v0, Lcom/auraudio/music/ui/widgets/indexable/a$a;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/indexable/a$a;-><init>(Lcom/auraudio/music/ui/widgets/indexable/a;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->scaledDensity:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 15
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 16
    invoke-virtual {p2}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/widgets/indexable/a;->w(Landroid/widget/Adapter;)V

    .line 17
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getScreeSizeHeight(Landroid/content/Context;)F

    move-result p1

    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->z:F

    .line 18
    iget p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    const/high16 p2, 0x41a00000    # 20.0f

    mul-float v0, p1, p2

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->a:F

    const/high16 v0, 0x40000000    # 2.0f

    mul-float v0, v0, p1

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    const/high16 v0, 0x40a00000    # 5.0f

    mul-float v0, v0, p1

    .line 20
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->c:F

    mul-float p1, p1, p2

    .line 21
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->u:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 44
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    const/4 v1, -0x1

    .line 45
    iput v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 46
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->k:Z

    const/4 v1, 0x0

    .line 47
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 48
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 49
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 50
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 51
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 52
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->y:Z

    .line 53
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 54
    new-instance v0, Lcom/auraudio/music/ui/widgets/indexable/a$a;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/indexable/a$a;-><init>(Lcom/auraudio/music/ui/widgets/indexable/a;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 55
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    .line 56
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->scaledDensity:F

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 57
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getScreeSizeHeight(Landroid/content/Context;)F

    move-result p1

    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->z:F

    .line 58
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 59
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->x(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 60
    iget p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    const/high16 p2, 0x41a00000    # 20.0f

    mul-float v0, p1, p2

    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->a:F

    const/high16 v0, 0x40000000    # 2.0f

    mul-float v0, v0, p1

    .line 61
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    const/high16 v0, 0x40a00000    # 5.0f

    mul-float v0, v0, p1

    .line 62
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->c:F

    mul-float p1, p1, p2

    .line 63
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->u:F

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/indexable/a;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/indexable/a;->q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/indexable/a;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/indexable/a;->n(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/widgets/indexable/a;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/widgets/indexable/a;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/widgets/indexable/a;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/widgets/indexable/a;D)F
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    add-double/2addr v0, p1

    .line 5
    double-to-float p1, v0

    .line 6
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 7
    .line 8
    return p1
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/widgets/indexable/a;D)F
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    sub-double/2addr v0, p1

    .line 5
    double-to-float p1, v0

    .line 6
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 7
    .line 8
    return p1
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/widgets/indexable/a;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->z(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/GridView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->z(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x3

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/indexable/a;->z(I)V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public l(FF)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->q:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 4
    .line 5
    cmpl-float p1, p1, v1

    .line 6
    .line 7
    if-ltz p1, :cond_0

    .line 8
    .line 9
    iget p1, v0, Landroid/graphics/RectF;->top:F

    .line 10
    .line 11
    cmpl-float v1, p2, p1

    .line 12
    .line 13
    if-ltz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    add-float/2addr p1, v0

    .line 20
    cmpg-float p1, p2, p1

    .line 21
    .line 22
    if-gtz p1, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    return p1
.end method

.method public m(Landroid/graphics/Canvas;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v2, Landroid/graphics/Paint;

    .line 11
    .line 12
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 13
    .line 14
    .line 15
    const/high16 v3, -0x1000000

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 18
    .line 19
    .line 20
    const/high16 v4, 0x42800000    # 64.0f

    .line 21
    .line 22
    iget v5, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 23
    .line 24
    mul-float v5, v5, v4

    .line 25
    .line 26
    float-to-int v4, v5

    .line 27
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x1

    .line 31
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 32
    .line 33
    .line 34
    iget-object v5, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->q:Landroid/graphics/RectF;

    .line 35
    .line 36
    iget v6, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    .line 37
    .line 38
    const/high16 v7, 0x40a00000    # 5.0f

    .line 39
    .line 40
    mul-float v8, v6, v7

    .line 41
    .line 42
    mul-float v6, v6, v7

    .line 43
    .line 44
    invoke-virtual {v1, v5, v8, v6, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v2, :cond_6

    .line 50
    .line 51
    array-length v2, v2

    .line 52
    if-lez v2, :cond_6

    .line 53
    .line 54
    iget v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 55
    .line 56
    const/4 v5, -0x1

    .line 57
    const/4 v6, 0x0

    .line 58
    const/high16 v8, 0x40000000    # 2.0f

    .line 59
    .line 60
    if-ltz v2, :cond_3

    .line 61
    .line 62
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->r:Landroid/graphics/Paint;

    .line 63
    .line 64
    if-nez v2, :cond_1

    .line 65
    .line 66
    new-instance v2, Landroid/graphics/Paint;

    .line 67
    .line 68
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->r:Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 74
    .line 75
    .line 76
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->r:Landroid/graphics/Paint;

    .line 77
    .line 78
    const/16 v3, 0x60

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 81
    .line 82
    .line 83
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->r:Landroid/graphics/Paint;

    .line 84
    .line 85
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 86
    .line 87
    .line 88
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->r:Landroid/graphics/Paint;

    .line 89
    .line 90
    const/16 v3, 0x40

    .line 91
    .line 92
    invoke-static {v3, v6, v6, v6}, Landroid/graphics/Color;->argb(IIII)I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    const/high16 v9, 0x40400000    # 3.0f

    .line 97
    .line 98
    const/4 v10, 0x0

    .line 99
    invoke-virtual {v2, v9, v10, v10, v3}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 100
    .line 101
    .line 102
    :cond_1
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 103
    .line 104
    if-nez v2, :cond_2

    .line 105
    .line 106
    new-instance v2, Landroid/graphics/Paint;

    .line 107
    .line 108
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 112
    .line 113
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 114
    .line 115
    .line 116
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 117
    .line 118
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 119
    .line 120
    .line 121
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 122
    .line 123
    const/high16 v3, 0x41c80000    # 25.0f

    .line 124
    .line 125
    iget v9, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 126
    .line 127
    mul-float v9, v9, v3

    .line 128
    .line 129
    invoke-virtual {v2, v9}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 130
    .line 131
    .line 132
    :cond_2
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 133
    .line 134
    iget-object v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 135
    .line 136
    iget v9, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 137
    .line 138
    aget-object v3, v3, v9

    .line 139
    .line 140
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    iget v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->c:F

    .line 145
    .line 146
    iget-object v9, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 147
    .line 148
    invoke-virtual {v9}, Landroid/graphics/Paint;->descent()F

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    add-float/2addr v3, v9

    .line 153
    iget-object v9, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 154
    .line 155
    invoke-virtual {v9}, Landroid/graphics/Paint;->ascent()F

    .line 156
    .line 157
    .line 158
    move-result v9

    .line 159
    sub-float/2addr v3, v9

    .line 160
    new-instance v9, Landroid/graphics/RectF;

    .line 161
    .line 162
    iget v10, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->h:I

    .line 163
    .line 164
    int-to-float v11, v10

    .line 165
    iget v12, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    .line 166
    .line 167
    sub-float/2addr v11, v12

    .line 168
    iget v13, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->a:F

    .line 169
    .line 170
    sub-float/2addr v11, v13

    .line 171
    iget v14, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->u:F

    .line 172
    .line 173
    sub-float/2addr v11, v14

    .line 174
    sub-float/2addr v11, v3

    .line 175
    iget v15, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->v:F

    .line 176
    .line 177
    div-float v16, v3, v8

    .line 178
    .line 179
    sub-float v6, v15, v16

    .line 180
    .line 181
    int-to-float v10, v10

    .line 182
    sub-float/2addr v10, v12

    .line 183
    sub-float/2addr v10, v13

    .line 184
    sub-float/2addr v10, v14

    .line 185
    add-float v15, v15, v16

    .line 186
    .line 187
    invoke-direct {v9, v11, v6, v10, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 188
    .line 189
    .line 190
    iget v6, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->d:F

    .line 191
    .line 192
    mul-float v10, v6, v7

    .line 193
    .line 194
    mul-float v6, v6, v7

    .line 195
    .line 196
    iget-object v7, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->r:Landroid/graphics/Paint;

    .line 197
    .line 198
    invoke-virtual {v1, v9, v10, v6, v7}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 199
    .line 200
    .line 201
    iget-object v6, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 202
    .line 203
    iget v7, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 204
    .line 205
    aget-object v6, v6, v7

    .line 206
    .line 207
    iget v7, v9, Landroid/graphics/RectF;->left:F

    .line 208
    .line 209
    sub-float/2addr v3, v2

    .line 210
    div-float/2addr v3, v8

    .line 211
    add-float/2addr v7, v3

    .line 212
    const/high16 v2, 0x3f800000    # 1.0f

    .line 213
    .line 214
    sub-float/2addr v7, v2

    .line 215
    iget v2, v9, Landroid/graphics/RectF;->top:F

    .line 216
    .line 217
    iget v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->c:F

    .line 218
    .line 219
    add-float/2addr v2, v3

    .line 220
    iget-object v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-virtual {v3}, Landroid/graphics/Paint;->ascent()F

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    sub-float/2addr v2, v3

    .line 227
    const/high16 v3, 0x40800000    # 4.0f

    .line 228
    .line 229
    sub-float/2addr v2, v3

    .line 230
    iget-object v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->s:Landroid/graphics/Paint;

    .line 231
    .line 232
    invoke-virtual {v1, v6, v7, v2, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 233
    .line 234
    .line 235
    :cond_3
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 236
    .line 237
    if-nez v2, :cond_5

    .line 238
    .line 239
    new-instance v2, Landroid/graphics/Paint;

    .line 240
    .line 241
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 242
    .line 243
    .line 244
    iput-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 245
    .line 246
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 247
    .line 248
    .line 249
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 250
    .line 251
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 252
    .line 253
    .line 254
    iget v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->z:F

    .line 255
    .line 256
    float-to-double v2, v2

    .line 257
    const-wide/high16 v4, 0x400c000000000000L    # 3.5

    .line 258
    .line 259
    cmpl-double v6, v2, v4

    .line 260
    .line 261
    if-ltz v6, :cond_4

    .line 262
    .line 263
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 264
    .line 265
    const/high16 v3, 0x41400000    # 12.0f

    .line 266
    .line 267
    iget v4, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 268
    .line 269
    mul-float v4, v4, v3

    .line 270
    .line 271
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 272
    .line 273
    .line 274
    goto :goto_0

    .line 275
    :cond_4
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 276
    .line 277
    const/high16 v3, 0x41200000    # 10.0f

    .line 278
    .line 279
    iget v4, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 280
    .line 281
    mul-float v4, v4, v3

    .line 282
    .line 283
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 284
    .line 285
    .line 286
    :cond_5
    :goto_0
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 287
    .line 288
    const/high16 v3, 0x437f0000    # 255.0f

    .line 289
    .line 290
    iget v4, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 291
    .line 292
    mul-float v4, v4, v3

    .line 293
    .line 294
    float-to-int v3, v4

    .line 295
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 296
    .line 297
    .line 298
    iget-object v2, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->q:Landroid/graphics/RectF;

    .line 299
    .line 300
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    iget v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    .line 305
    .line 306
    mul-float v3, v3, v8

    .line 307
    .line 308
    sub-float/2addr v2, v3

    .line 309
    iget-object v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 310
    .line 311
    array-length v3, v3

    .line 312
    int-to-float v3, v3

    .line 313
    div-float/2addr v2, v3

    .line 314
    iget-object v3, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 315
    .line 316
    invoke-virtual {v3}, Landroid/graphics/Paint;->descent()F

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    iget-object v4, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 321
    .line 322
    invoke-virtual {v4}, Landroid/graphics/Paint;->ascent()F

    .line 323
    .line 324
    .line 325
    move-result v4

    .line 326
    sub-float/2addr v3, v4

    .line 327
    sub-float v3, v2, v3

    .line 328
    .line 329
    div-float/2addr v3, v8

    .line 330
    const/4 v6, 0x0

    .line 331
    :goto_1
    iget-object v4, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 332
    .line 333
    array-length v5, v4

    .line 334
    if-ge v6, v5, :cond_6

    .line 335
    .line 336
    iget v5, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->a:F

    .line 337
    .line 338
    iget-object v7, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 339
    .line 340
    aget-object v4, v4, v6

    .line 341
    .line 342
    invoke-virtual {v7, v4}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    sub-float/2addr v5, v4

    .line 347
    div-float/2addr v5, v8

    .line 348
    iget-object v4, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 349
    .line 350
    aget-object v4, v4, v6

    .line 351
    .line 352
    iget-object v7, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->q:Landroid/graphics/RectF;

    .line 353
    .line 354
    iget v9, v7, Landroid/graphics/RectF;->left:F

    .line 355
    .line 356
    add-float/2addr v9, v5

    .line 357
    iget v5, v7, Landroid/graphics/RectF;->top:F

    .line 358
    .line 359
    iget v7, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    .line 360
    .line 361
    add-float/2addr v5, v7

    .line 362
    int-to-float v7, v6

    .line 363
    mul-float v7, v7, v2

    .line 364
    .line 365
    add-float/2addr v5, v7

    .line 366
    add-float/2addr v5, v3

    .line 367
    iget-object v7, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 368
    .line 369
    invoke-virtual {v7}, Landroid/graphics/Paint;->ascent()F

    .line 370
    .line 371
    .line 372
    move-result v7

    .line 373
    sub-float/2addr v5, v7

    .line 374
    iget-object v7, v0, Lcom/auraudio/music/ui/widgets/indexable/a;->t:Landroid/graphics/Paint;

    .line 375
    .line 376
    invoke-virtual {v1, v4, v9, v5, v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 377
    .line 378
    .line 379
    add-int/lit8 v6, v6, 0x1

    .line 380
    .line 381
    goto :goto_1

    .line 382
    :cond_6
    return-void
.end method

.method public final n(J)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    add-long/2addr v2, p1

    .line 14
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageAtTime(IJ)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    instance-of v0, v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v0, 0x0

    .line 48
    :goto_0
    return v0
.end method

.method public final p(F)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->q:Landroid/graphics/RectF;

    .line 11
    .line 12
    iget v2, v0, Landroid/graphics/RectF;->top:F

    .line 13
    .line 14
    iget v3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    .line 15
    .line 16
    add-float/2addr v3, v2

    .line 17
    cmpg-float v3, p1, v3

    .line 18
    .line 19
    if-gez v3, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    add-float/2addr v2, v0

    .line 27
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    .line 28
    .line 29
    sub-float/2addr v2, v0

    .line 30
    cmpl-float v1, p1, v2

    .line 31
    .line 32
    if-ltz v1, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 35
    .line 36
    array-length p1, p1

    .line 37
    add-int/lit8 p1, p1, -0x1

    .line 38
    .line 39
    return p1

    .line 40
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->q:Landroid/graphics/RectF;

    .line 41
    .line 42
    iget v2, v1, Landroid/graphics/RectF;->top:F

    .line 43
    .line 44
    sub-float/2addr p1, v2

    .line 45
    sub-float/2addr p1, v0

    .line 46
    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/high16 v1, 0x40000000    # 2.0f

    .line 51
    .line 52
    iget v2, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    .line 53
    .line 54
    mul-float v2, v2, v1

    .line 55
    .line 56
    sub-float/2addr v0, v2

    .line 57
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 58
    .line 59
    array-length v1, v1

    .line 60
    int-to-float v1, v1

    .line 61
    div-float/2addr v0, v1

    .line 62
    div-float/2addr p1, v0

    .line 63
    float-to-int p1, p1

    .line 64
    return p1

    .line 65
    :cond_3
    :goto_0
    return v1
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public r()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->z(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public s()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public setOnCallBackRefreshListener(Lcom/auraudio/music/ui/widgets/indexable/a$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->x:Lcom/auraudio/music/ui/widgets/indexable/a$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnIndexScrollerTouchUpListener(Lcom/auraudio/music/ui/widgets/indexable/a$c;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->w:Lcom/auraudio/music/ui/widgets/indexable/a$c;

    .line 4
    .line 5
    :cond_0
    return-void
.end method

.method public t(IIII)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->h:I

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->i:I

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    iget p3, p3, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    if-ne p3, v0, :cond_2

    .line 21
    .line 22
    iget-object p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    if-eqz p3, :cond_2

    .line 25
    .line 26
    const/4 p3, 0x1

    .line 27
    const v0, 0x3f333333    # 0.7f

    .line 28
    .line 29
    .line 30
    if-lez p4, :cond_1

    .line 31
    .line 32
    if-le p1, p2, :cond_0

    .line 33
    .line 34
    iget-boolean p4, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 35
    .line 36
    if-nez p4, :cond_2

    .line 37
    .line 38
    iget p4, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 39
    .line 40
    mul-float p4, p4, v0

    .line 41
    .line 42
    iput p4, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 43
    .line 44
    iput-boolean p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-boolean p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 48
    .line 49
    if-eqz p3, :cond_2

    .line 50
    .line 51
    iget p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 52
    .line 53
    const/high16 p4, 0x41200000    # 10.0f

    .line 54
    .line 55
    mul-float p3, p3, p4

    .line 56
    .line 57
    const/high16 p4, 0x40e00000    # 7.0f

    .line 58
    .line 59
    div-float/2addr p3, p4

    .line 60
    iput p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 61
    .line 62
    const/4 p3, 0x0

    .line 63
    iput-boolean p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    if-le p1, p2, :cond_2

    .line 67
    .line 68
    iget-boolean p4, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 69
    .line 70
    if-nez p4, :cond_2

    .line 71
    .line 72
    iget p4, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 73
    .line 74
    mul-float p4, p4, v0

    .line 75
    .line 76
    iput p4, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->e:F

    .line 77
    .line 78
    iput-boolean p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->B:Z

    .line 79
    .line 80
    :cond_2
    :goto_0
    new-instance p3, Landroid/graphics/RectF;

    .line 81
    .line 82
    int-to-float p1, p1

    .line 83
    iget p4, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->b:F

    .line 84
    .line 85
    sub-float v0, p1, p4

    .line 86
    .line 87
    iget v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->a:F

    .line 88
    .line 89
    sub-float/2addr v0, v1

    .line 90
    sub-float/2addr p1, p4

    .line 91
    int-to-float p2, p2

    .line 92
    sub-float/2addr p2, p4

    .line 93
    invoke-direct {p3, v0, p4, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 94
    .line 95
    .line 96
    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->q:Landroid/graphics/RectF;

    .line 97
    .line 98
    return-void
.end method

.method public u(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v0, :cond_e

    .line 9
    .line 10
    const/4 v4, 0x3

    .line 11
    const/4 v5, -0x1

    .line 12
    if-eq v0, v3, :cond_b

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    if-eq v0, v4, :cond_b

    .line 17
    .line 18
    goto/16 :goto_6

    .line 19
    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->k:Z

    .line 21
    .line 22
    if-eqz v0, :cond_12

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->y:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/a;->l(FF)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_a

    .line 41
    .line 42
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->p(F)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->v:F

    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 59
    .line 60
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 61
    .line 62
    invoke-interface {p1, v0}, Landroid/widget/SectionIndexer;->getPositionForSection(I)I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 67
    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    if-ne p1, v5, :cond_2

    .line 71
    .line 72
    :goto_0
    const/4 v0, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-ne v0, p1, :cond_3

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    const/4 v0, 0x0

    .line 82
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 83
    .line 84
    invoke-virtual {v1, p1}, Landroid/widget/ListView;->setSelection(I)V

    .line 85
    .line 86
    .line 87
    if-eqz v0, :cond_4

    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->x:Lcom/auraudio/music/ui/widgets/indexable/a$b;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-interface {v0}, Lcom/auraudio/music/ui/widgets/indexable/a$b;->a()V

    .line 94
    .line 95
    .line 96
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 97
    .line 98
    if-eqz v0, :cond_7

    .line 99
    .line 100
    if-ne p1, v5, :cond_5

    .line 101
    .line 102
    :goto_2
    const/4 v0, 0x1

    .line 103
    goto :goto_3

    .line 104
    :cond_5
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-ne v0, p1, :cond_6

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_6
    const/4 v0, 0x0

    .line 112
    :goto_3
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 113
    .line 114
    invoke-virtual {v1, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 115
    .line 116
    .line 117
    if-eqz v0, :cond_7

    .line 118
    .line 119
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->x:Lcom/auraudio/music/ui/widgets/indexable/a$b;

    .line 120
    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    invoke-interface {v0}, Lcom/auraudio/music/ui/widgets/indexable/a$b;->a()V

    .line 124
    .line 125
    .line 126
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 127
    .line 128
    if-eqz v0, :cond_a

    .line 129
    .line 130
    if-ne p1, v5, :cond_8

    .line 131
    .line 132
    :goto_4
    const/4 v2, 0x1

    .line 133
    goto :goto_5

    .line 134
    :cond_8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/indexable/a;->o()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-ne v0, p1, :cond_9

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_9
    :goto_5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->v(I)V

    .line 142
    .line 143
    .line 144
    if-eqz v2, :cond_a

    .line 145
    .line 146
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->x:Lcom/auraudio/music/ui/widgets/indexable/a$b;

    .line 147
    .line 148
    if-eqz p1, :cond_a

    .line 149
    .line 150
    invoke-interface {p1}, Lcom/auraudio/music/ui/widgets/indexable/a$b;->a()V

    .line 151
    .line 152
    .line 153
    :cond_a
    return v3

    .line 154
    :cond_b
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->k:Z

    .line 155
    .line 156
    if-eqz p1, :cond_c

    .line 157
    .line 158
    iput-boolean v2, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->k:Z

    .line 159
    .line 160
    iput v5, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 161
    .line 162
    :cond_c
    iget p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 163
    .line 164
    if-ne p1, v1, :cond_12

    .line 165
    .line 166
    invoke-virtual {p0, v4}, Lcom/auraudio/music/ui/widgets/indexable/a;->z(I)V

    .line 167
    .line 168
    .line 169
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->w:Lcom/auraudio/music/ui/widgets/indexable/a$c;

    .line 170
    .line 171
    if-eqz p1, :cond_d

    .line 172
    .line 173
    invoke-interface {p1}, Lcom/auraudio/music/ui/widgets/indexable/a$c;->a()V

    .line 174
    .line 175
    .line 176
    :cond_d
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->x:Lcom/auraudio/music/ui/widgets/indexable/a$b;

    .line 177
    .line 178
    if-eqz p1, :cond_12

    .line 179
    .line 180
    invoke-interface {p1}, Lcom/auraudio/music/ui/widgets/indexable/a$b;->a()V

    .line 181
    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_e
    iget v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 185
    .line 186
    if-eqz v0, :cond_12

    .line 187
    .line 188
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    invoke-virtual {p0, v0, v4}, Lcom/auraudio/music/ui/widgets/indexable/a;->l(FF)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_12

    .line 201
    .line 202
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/indexable/a;->z(I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    iput v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->v:F

    .line 210
    .line 211
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->k:Z

    .line 212
    .line 213
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->p(F)I

    .line 218
    .line 219
    .line 220
    move-result p1

    .line 221
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->j:I

    .line 222
    .line 223
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 224
    .line 225
    invoke-interface {v0, p1}, Landroid/widget/SectionIndexer;->getPositionForSection(I)I

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->l:Landroid/widget/ListView;

    .line 230
    .line 231
    if-eqz v0, :cond_f

    .line 232
    .line 233
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setSelection(I)V

    .line 234
    .line 235
    .line 236
    :cond_f
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->m:Landroid/widget/GridView;

    .line 237
    .line 238
    if-eqz v0, :cond_10

    .line 239
    .line 240
    invoke-virtual {v0, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 241
    .line 242
    .line 243
    :cond_10
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 244
    .line 245
    if-eqz v0, :cond_11

    .line 246
    .line 247
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->v(I)V

    .line 248
    .line 249
    .line 250
    :cond_11
    return v3

    .line 251
    :cond_12
    :goto_6
    return v2
.end method

.method public final v(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->A:Lcom/auraudio/music/ui/widgets/indexable/a$d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/widgets/indexable/a$d;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/widgets/indexable/a$d;-><init>(Lcom/auraudio/music/ui/widgets/indexable/a;Lcom/auraudio/music/ui/widgets/indexable/a$a;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->A:Lcom/auraudio/music/ui/widgets/indexable/a$d;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->A:Lcom/auraudio/music/ui/widgets/indexable/a$d;

    .line 14
    .line 15
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a$d;->a(Lcom/auraudio/music/ui/widgets/indexable/a$d;I)I

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->A:Lcom/auraudio/music/ui/widgets/indexable/a$d;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/a$d;->b(Lcom/auraudio/music/ui/widgets/indexable/a$d;Landroidx/recyclerview/widget/RecyclerView;)Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->A:Lcom/auraudio/music/ui/widgets/indexable/a$d;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->A:Lcom/auraudio/music/ui/widgets/indexable/a$d;

    .line 35
    .line 36
    const-wide/16 v1, 0x2

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public w(Landroid/widget/Adapter;)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/widget/SectionIndexer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Landroid/widget/SectionIndexer;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 8
    .line 9
    invoke-interface {p1}, Landroid/widget/SectionIndexer;->getSections()[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, [Ljava/lang/String;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public x(Landroidx/recyclerview/widget/RecyclerView$g;)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/widget/SectionIndexer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Landroid/widget/SectionIndexer;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 8
    .line 9
    invoke-interface {p1}, Landroid/widget/SectionIndexer;->getSections()[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, [Ljava/lang/String;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public y(Landroid/widget/SectionIndexer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->o:Landroid/widget/SectionIndexer;

    .line 2
    .line 3
    invoke-interface {p1}, Landroid/widget/SectionIndexer;->getSections()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, [Ljava/lang/String;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->p:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public final z(I)V
    .locals 3

    .line 1
    if-ltz p1, :cond_5

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-le p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->g:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p1, :cond_4

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq p1, v2, :cond_3

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-eq p1, v2, :cond_2

    .line 17
    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 22
    .line 23
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 24
    .line 25
    const-wide/16 v0, 0xbb8

    .line 26
    .line 27
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/a;->n(J)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    const/4 p1, 0x0

    .line 38
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->f:F

    .line 39
    .line 40
    const-wide/16 v0, 0x0

    .line 41
    .line 42
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/a;->n(J)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a;->C:Landroid/os/Handler;

    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 49
    .line 50
    .line 51
    :cond_5
    :goto_0
    return-void
.end method
