.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;
.super Landroid/widget/GridView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$o;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;,
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$p;
    }
.end annotation


# static fields
.field public static final T:I = -0x1

.field public static final b1:I = 0x8

.field public static final k0:I = 0x12c


# instance fields
.field public C:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;

.field public D:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;

.field public E:Landroid/widget/AdapterView$OnItemClickListener;

.field public H:Landroid/widget/AdapterView$OnItemClickListener;

.field public I:Z

.field public K:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;",
            ">;"
        }
    .end annotation
.end field

.field public L:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

.field public M:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;

.field public O:Landroid/view/View;

.field public Q:Landroid/widget/AbsListView$OnScrollListener;

.field public a:Landroid/graphics/drawable/BitmapDrawable;

.field public b:Landroid/graphics/Rect;

.field public c:Landroid/graphics/Rect;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public l:J

.field public m:Z

.field public n:I

.field public o:Z

.field public p:I

.field public q:Z

.field public r:I

.field public s:Z

.field public t:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/animation/ObjectAnimator;",
            ">;"
        }
    .end annotation
.end field

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Landroid/widget/AbsListView$OnScrollListener;

.field public z:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/GridView;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    const/4 v1, -0x1

    .line 4
    iput v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 5
    iput v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 6
    iput v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h:I

    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->i:I

    .line 8
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k:Ljava/util/List;

    const-wide/16 v2, -0x1

    .line 9
    iput-wide v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 11
    iput v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->p:I

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q:Z

    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r:I

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 16
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t:Ljava/util/List;

    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x:Z

    .line 19
    new-instance v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->H:Landroid/widget/AdapterView$OnItemClickListener;

    .line 20
    new-instance v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q:Landroid/widget/AbsListView$OnScrollListener;

    .line 21
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->V(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 22
    invoke-direct {p0, p1, p2}, Landroid/widget/GridView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 23
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 24
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    const/4 v0, -0x1

    .line 25
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 26
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 27
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h:I

    .line 28
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->i:I

    .line 29
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k:Ljava/util/List;

    const-wide/16 v1, -0x1

    .line 30
    iput-wide v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 31
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 33
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->p:I

    .line 34
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q:Z

    .line 35
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r:I

    .line 36
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 37
    new-instance p2, Ljava/util/LinkedList;

    invoke-direct {p2}, Ljava/util/LinkedList;-><init>()V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t:Ljava/util/List;

    const/4 p2, 0x1

    .line 38
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 39
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x:Z

    .line 40
    new-instance p2, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->H:Landroid/widget/AdapterView$OnItemClickListener;

    .line 41
    new-instance p2, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q:Landroid/widget/AbsListView$OnScrollListener;

    .line 42
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->V(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 43
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/GridView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    .line 44
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 45
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    const/4 p3, -0x1

    .line 46
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 47
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 48
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h:I

    .line 49
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->i:I

    .line 50
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k:Ljava/util/List;

    const-wide/16 v0, -0x1

    .line 51
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 52
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 53
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 54
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->p:I

    .line 55
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q:Z

    .line 56
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r:I

    .line 57
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 58
    new-instance p2, Ljava/util/LinkedList;

    invoke-direct {p2}, Ljava/util/LinkedList;-><init>()V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t:Ljava/util/List;

    const/4 p2, 0x1

    .line 59
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 60
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x:Z

    .line 61
    new-instance p2, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->H:Landroid/widget/AdapterView$OnItemClickListener;

    .line 62
    new-instance p2, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q:Landroid/widget/AbsListView$OnScrollListener;

    .line 63
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->V(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static Z()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AdapterView$OnItemClickListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->E:Landroid/widget/AdapterView$OnItemClickListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->C(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->u:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->v:Z

    .line 2
    .line 3
    return p1
.end method

.method private getAdapterInterface()LQ6/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LQ6/c;

    .line 6
    .line 7
    return-object v0
.end method

.method private getColumnCount()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getAdapterInterface()LQ6/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LQ6/c;->getColumnCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Y()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic j(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AbsListView$OnScrollListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->y:Landroid/widget/AbsListView$OnScrollListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->D(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->E(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic n(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic p(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic q(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->S()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic s(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t0(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->R()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic x(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic y(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O:Landroid/view/View;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final B(Landroid/view/View;)V
    .locals 5
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->b:Landroid/graphics/Rect;

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    new-array v3, v3, [Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    aput-object v2, v3, v4

    .line 15
    .line 16
    const-string v2, "bounds"

    .line 17
    .line 18
    invoke-static {v1, v2, v0, v3}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Ljava/lang/String;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ObjectAnimator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$d;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$d;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final C(II)V
    .locals 11
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-le p2, p1, :cond_0

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :goto_0
    new-instance v2, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    :goto_1
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-ge v1, v3, :cond_4

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O(I)J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    invoke-virtual {p0, v3, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getColumnCount()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    rem-int v3, v1, v3

    .line 39
    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    neg-int v3, v3

    .line 47
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getColumnCount()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    sub-int/2addr v4, v0

    .line 52
    mul-int v3, v3, v4

    .line 53
    .line 54
    int-to-float v7, v3

    .line 55
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    int-to-float v9, v3

    .line 60
    const/4 v10, 0x0

    .line 61
    const/4 v8, 0x0

    .line 62
    move-object v5, p0

    .line 63
    invoke-virtual/range {v5 .. v10}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K(Landroid/view/View;FFFF)Landroid/animation/AnimatorSet;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    int-to-float v7, v3

    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v10, 0x0

    .line 78
    const/4 v8, 0x0

    .line 79
    move-object v5, p0

    .line 80
    invoke-virtual/range {v5 .. v10}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K(Landroid/view/View;FFFF)Landroid/animation/AnimatorSet;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    :goto_2
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-le v1, v3, :cond_4

    .line 97
    .line 98
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O(I)J

    .line 99
    .line 100
    .line 101
    move-result-wide v3

    .line 102
    invoke-virtual {p0, v3, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getColumnCount()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    add-int/2addr v3, v1

    .line 111
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getColumnCount()I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    rem-int/2addr v3, v4

    .line 116
    if-nez v3, :cond_3

    .line 117
    .line 118
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getColumnCount()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    sub-int/2addr v4, v0

    .line 127
    mul-int v3, v3, v4

    .line 128
    .line 129
    int-to-float v7, v3

    .line 130
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    neg-int v3, v3

    .line 135
    int-to-float v9, v3

    .line 136
    const/4 v10, 0x0

    .line 137
    const/4 v8, 0x0

    .line 138
    move-object v5, p0

    .line 139
    invoke-virtual/range {v5 .. v10}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K(Landroid/view/View;FFFF)Landroid/animation/AnimatorSet;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_3
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    neg-int v3, v3

    .line 152
    int-to-float v7, v3

    .line 153
    const/4 v9, 0x0

    .line 154
    const/4 v10, 0x0

    .line 155
    const/4 v8, 0x0

    .line 156
    move-object v5, p0

    .line 157
    invoke-virtual/range {v5 .. v10}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K(Landroid/view/View;FFFF)Landroid/animation/AnimatorSet;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    :goto_3
    add-int/lit8 v1, v1, -0x1

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_4
    new-instance p1, Landroid/animation/AnimatorSet;

    .line 168
    .line 169
    invoke-direct {p1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v2}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 173
    .line 174
    .line 175
    const-wide/16 v0, 0x12c

    .line 176
    .line 177
    invoke-virtual {p1, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 178
    .line 179
    .line 180
    new-instance p2, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 181
    .line 182
    invoke-direct {p2}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 186
    .line 187
    .line 188
    new-instance p2, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$f;

    .line 189
    .line 190
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$f;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 197
    .line 198
    .line 199
    return-void
.end method

.method public final D(Landroid/view/View;)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->J(Landroid/view/View;)Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [F

    .line 7
    .line 8
    fill-array-data v0, :array_0

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/animation/ObjectAnimator;->setFloatValues([F)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :array_0
    .array-data 4
        -0x40000000    # -2.0f
        0x40000000    # 2.0f
    .end array-data
.end method

.method public final E(Landroid/view/View;)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->J(Landroid/view/View;)Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [F

    .line 7
    .line 8
    fill-array-data v0, :array_0

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/animation/ObjectAnimator;->setFloatValues([F)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :array_0
    .array-data 4
        0x40000000    # 2.0f
        -0x40000000    # -2.0f
    .end array-data
.end method

.method public final F(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public final G(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-ge p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public final H(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-le p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public I()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(Landroid/view/View;)Landroid/animation/ObjectAnimator;
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance v0, Landroid/animation/ObjectAnimator;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/animation/ObjectAnimator;-><init>()V

    .line 15
    .line 16
    .line 17
    const-wide/16 v1, 0xb4

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 24
    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 28
    .line 29
    .line 30
    const-string v1, "rotation"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setPropertyName(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Landroid/animation/ObjectAnimator;->setTarget(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$b;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$b;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public final K(Landroid/view/View;FFFF)Landroid/animation/AnimatorSet;
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    const-string v0, "translationX"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v2, v1, [F

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput p2, v2, v3

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    aput p3, v2, p2

    .line 11
    .line 12
    invoke-static {p1, v0, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    const-string v0, "translationY"

    .line 17
    .line 18
    new-array v2, v1, [F

    .line 19
    .line 20
    aput p4, v2, v3

    .line 21
    .line 22
    aput p5, v2, p2

    .line 23
    .line 24
    invoke-static {p1, v0, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance p4, Landroid/animation/AnimatorSet;

    .line 29
    .line 30
    invoke-direct {p4}, Landroid/animation/AnimatorSet;-><init>()V

    .line 31
    .line 32
    .line 33
    new-array p5, v1, [Landroid/animation/Animator;

    .line 34
    .line 35
    aput-object p3, p5, v3

    .line 36
    .line 37
    aput-object p1, p5, p2

    .line 38
    .line 39
    invoke-virtual {p4, p5}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 40
    .line 41
    .line 42
    return-object p4
.end method

.method public final L(Landroid/view/View;)Landroid/graphics/drawable/BitmapDrawable;
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->M(Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v4, Landroid/graphics/drawable/BitmapDrawable;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-direct {v4, v5, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 28
    .line 29
    .line 30
    new-instance p1, Landroid/graphics/Rect;

    .line 31
    .line 32
    add-int/2addr v0, v3

    .line 33
    add-int/2addr v1, v2

    .line 34
    invoke-direct {p1, v3, v2, v0, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->c:Landroid/graphics/Rect;

    .line 38
    .line 39
    new-instance p1, Landroid/graphics/Rect;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->c:Landroid/graphics/Rect;

    .line 42
    .line 43
    invoke-direct {p1, v0}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->b:Landroid/graphics/Rect;

    .line 47
    .line 48
    invoke-virtual {v4, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 49
    .line 50
    .line 51
    return-object v4
.end method

.method public final M(Landroid/view/View;)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroid/graphics/Canvas;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final N(Landroid/view/View;)Landroid/graphics/Point;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroid/widget/AdapterView;->getPositionForView(Landroid/view/View;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getColumnCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    rem-int v1, p1, v0

    .line 10
    .line 11
    div-int/2addr p1, v0

    .line 12
    new-instance v0, Landroid/graphics/Point;

    .line 13
    .line 14
    invoke-direct {v0, v1, p1}, Landroid/graphics/Point;-><init>(II)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final O(I)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Landroid/widget/Adapter;->getItemId(I)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public P(J)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Landroid/widget/AdapterView;->getPositionForView(Landroid/view/View;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public Q(J)Landroid/view/View;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-ge v2, v3, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    add-int v4, v0, v2

    .line 21
    .line 22
    invoke-interface {v1, v4}, Landroid/widget/Adapter;->getItemId(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    cmp-long v6, v4, p1

    .line 27
    .line 28
    if-nez v6, :cond_0

    .line 29
    .line 30
    return-object v3

    .line 31
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    return-object p1
.end method

.method public final R()V
    .locals 13

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->i:I

    .line 7
    .line 8
    iget v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 9
    .line 10
    sub-int/2addr v1, v2

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->c:Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/graphics/Rect;->centerY()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 18
    .line 19
    add-int/2addr v2, v3

    .line 20
    add-int/2addr v2, v0

    .line 21
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->c:Landroid/graphics/Rect;

    .line 22
    .line 23
    invoke-virtual {v3}, Landroid/graphics/Rect;->centerX()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    .line 28
    .line 29
    add-int/2addr v3, v4

    .line 30
    add-int/2addr v3, v1

    .line 31
    iget-wide v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 32
    .line 33
    invoke-virtual {p0, v4, v5}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iput-object v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {p0, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->N(Landroid/view/View;)Landroid/graphics/Point;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    :cond_0
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    if-eqz v9, :cond_9

    .line 57
    .line 58
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    check-cast v9, Ljava/lang/Long;

    .line 63
    .line 64
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 65
    .line 66
    .line 67
    move-result-wide v9

    .line 68
    invoke-virtual {p0, v9, v10}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    if-eqz v9, :cond_0

    .line 73
    .line 74
    invoke-virtual {p0, v9}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->N(Landroid/view/View;)Landroid/graphics/Point;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->c(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    if-eqz v11, :cond_1

    .line 83
    .line 84
    invoke-virtual {v9}, Landroid/view/View;->getBottom()I

    .line 85
    .line 86
    .line 87
    move-result v11

    .line 88
    if-ge v2, v11, :cond_1

    .line 89
    .line 90
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 91
    .line 92
    .line 93
    move-result v11

    .line 94
    if-gt v3, v11, :cond_8

    .line 95
    .line 96
    :cond_1
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->b(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    if-eqz v11, :cond_2

    .line 101
    .line 102
    invoke-virtual {v9}, Landroid/view/View;->getBottom()I

    .line 103
    .line 104
    .line 105
    move-result v11

    .line 106
    if-ge v2, v11, :cond_2

    .line 107
    .line 108
    invoke-virtual {v9}, Landroid/view/View;->getRight()I

    .line 109
    .line 110
    .line 111
    move-result v11

    .line 112
    if-lt v3, v11, :cond_8

    .line 113
    .line 114
    :cond_2
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->H(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    if-eqz v11, :cond_3

    .line 119
    .line 120
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 121
    .line 122
    .line 123
    move-result v11

    .line 124
    if-le v2, v11, :cond_3

    .line 125
    .line 126
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    if-gt v3, v11, :cond_8

    .line 131
    .line 132
    :cond_3
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->G(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    if-eqz v11, :cond_4

    .line 137
    .line 138
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 139
    .line 140
    .line 141
    move-result v11

    .line 142
    if-le v2, v11, :cond_4

    .line 143
    .line 144
    invoke-virtual {v9}, Landroid/view/View;->getRight()I

    .line 145
    .line 146
    .line 147
    move-result v11

    .line 148
    if-lt v3, v11, :cond_8

    .line 149
    .line 150
    :cond_4
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 151
    .line 152
    .line 153
    move-result v11

    .line 154
    if-eqz v11, :cond_5

    .line 155
    .line 156
    invoke-virtual {v9}, Landroid/view/View;->getBottom()I

    .line 157
    .line 158
    .line 159
    move-result v11

    .line 160
    iget v12, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j:I

    .line 161
    .line 162
    sub-int/2addr v11, v12

    .line 163
    if-lt v2, v11, :cond_8

    .line 164
    .line 165
    :cond_5
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->F(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 166
    .line 167
    .line 168
    move-result v11

    .line 169
    if-eqz v11, :cond_6

    .line 170
    .line 171
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 172
    .line 173
    .line 174
    move-result v11

    .line 175
    iget v12, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j:I

    .line 176
    .line 177
    add-int/2addr v11, v12

    .line 178
    if-gt v2, v11, :cond_8

    .line 179
    .line 180
    :cond_6
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g0(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 181
    .line 182
    .line 183
    move-result v11

    .line 184
    if-eqz v11, :cond_7

    .line 185
    .line 186
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    iget v12, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j:I

    .line 191
    .line 192
    add-int/2addr v11, v12

    .line 193
    if-gt v3, v11, :cond_8

    .line 194
    .line 195
    :cond_7
    invoke-virtual {p0, v10, v4}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->c0(Landroid/graphics/Point;Landroid/graphics/Point;)Z

    .line 196
    .line 197
    .line 198
    move-result v10

    .line 199
    if-eqz v10, :cond_0

    .line 200
    .line 201
    invoke-virtual {v9}, Landroid/view/View;->getRight()I

    .line 202
    .line 203
    .line 204
    move-result v10

    .line 205
    iget v11, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j:I

    .line 206
    .line 207
    sub-int/2addr v10, v11

    .line 208
    if-ge v3, v10, :cond_0

    .line 209
    .line 210
    :cond_8
    invoke-static {v9}, LQ6/d;->a(Landroid/view/View;)F

    .line 211
    .line 212
    .line 213
    move-result v10

    .line 214
    iget-object v11, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O:Landroid/view/View;

    .line 215
    .line 216
    invoke-static {v11}, LQ6/d;->a(Landroid/view/View;)F

    .line 217
    .line 218
    .line 219
    move-result v11

    .line 220
    sub-float/2addr v10, v11

    .line 221
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 222
    .line 223
    .line 224
    move-result v10

    .line 225
    invoke-static {v9}, LQ6/d;->b(Landroid/view/View;)F

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    iget-object v12, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O:Landroid/view/View;

    .line 230
    .line 231
    invoke-static {v12}, LQ6/d;->b(Landroid/view/View;)F

    .line 232
    .line 233
    .line 234
    move-result v12

    .line 235
    sub-float/2addr v11, v12

    .line 236
    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    .line 237
    .line 238
    .line 239
    move-result v11

    .line 240
    cmpl-float v12, v10, v7

    .line 241
    .line 242
    if-ltz v12, :cond_0

    .line 243
    .line 244
    cmpl-float v12, v11, v8

    .line 245
    .line 246
    if-ltz v12, :cond_0

    .line 247
    .line 248
    move-object v6, v9

    .line 249
    move v7, v10

    .line 250
    move v8, v11

    .line 251
    goto/16 :goto_0

    .line 252
    .line 253
    :cond_9
    if-eqz v6, :cond_f

    .line 254
    .line 255
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O:Landroid/view/View;

    .line 256
    .line 257
    invoke-virtual {p0, v2}, Landroid/widget/AdapterView;->getPositionForView(Landroid/view/View;)I

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    invoke-virtual {p0, v6}, Landroid/widget/AdapterView;->getPositionForView(Landroid/view/View;)I

    .line 262
    .line 263
    .line 264
    move-result v3

    .line 265
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getAdapterInterface()LQ6/c;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    const/4 v5, -0x1

    .line 270
    if-eq v3, v5, :cond_e

    .line 271
    .line 272
    invoke-interface {v4, v2}, LQ6/c;->b(I)Z

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    if-eqz v5, :cond_e

    .line 277
    .line 278
    invoke-interface {v4, v3}, LQ6/c;->b(I)Z

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    if-nez v4, :cond_a

    .line 283
    .line 284
    goto :goto_2

    .line 285
    :cond_a
    invoke-virtual {p0, v2, v3}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d0(II)V

    .line 286
    .line 287
    .line 288
    iget-boolean v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 289
    .line 290
    if-eqz v4, :cond_b

    .line 291
    .line 292
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->L:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

    .line 293
    .line 294
    invoke-virtual {v4, v2, v3}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;->a(II)V

    .line 295
    .line 296
    .line 297
    :cond_b
    iget v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h:I

    .line 298
    .line 299
    iput v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 300
    .line 301
    iget v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->i:I

    .line 302
    .line 303
    iput v4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 304
    .line 305
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Y()Z

    .line 306
    .line 307
    .line 308
    move-result v4

    .line 309
    if-eqz v4, :cond_c

    .line 310
    .line 311
    invoke-static {}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Z()Z

    .line 312
    .line 313
    .line 314
    move-result v4

    .line 315
    if-eqz v4, :cond_c

    .line 316
    .line 317
    new-instance v4, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 318
    .line 319
    invoke-direct {v4, p0, v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V

    .line 320
    .line 321
    .line 322
    goto :goto_1

    .line 323
    :cond_c
    invoke-static {}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Z()Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    if-eqz v4, :cond_d

    .line 328
    .line 329
    new-instance v4, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$o;

    .line 330
    .line 331
    invoke-direct {v4, p0, v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$o;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V

    .line 332
    .line 333
    .line 334
    goto :goto_1

    .line 335
    :cond_d
    new-instance v4, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 336
    .line 337
    invoke-direct {v4, p0, v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V

    .line 338
    .line 339
    .line 340
    :goto_1
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 341
    .line 342
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t0(J)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v4, v2, v3}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$p;->a(II)V

    .line 346
    .line 347
    .line 348
    goto :goto_3

    .line 349
    :cond_e
    :goto_2
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 350
    .line 351
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t0(J)V

    .line 352
    .line 353
    .line 354
    :cond_f
    :goto_3
    return-void
.end method

.method public final S()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->b:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->T(Landroid/graphics/Rect;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o:Z

    .line 8
    .line 9
    return-void
.end method

.method public T(Landroid/graphics/Rect;)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollOffset()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollExtent()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollRange()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget v4, p1, Landroid/graphics/Rect;->top:I

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v5, 0x1

    .line 24
    const/4 v6, 0x0

    .line 25
    if-gtz v4, :cond_0

    .line 26
    .line 27
    if-lez v0, :cond_0

    .line 28
    .line 29
    iget p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->p:I

    .line 30
    .line 31
    neg-int p1, p1

    .line 32
    invoke-virtual {p0, p1, v6}, Landroid/widget/AbsListView;->smoothScrollBy(II)V

    .line 33
    .line 34
    .line 35
    return v5

    .line 36
    :cond_0
    add-int/2addr v4, p1

    .line 37
    if-lt v4, v1, :cond_1

    .line 38
    .line 39
    add-int/2addr v0, v2

    .line 40
    if-ge v0, v3, :cond_1

    .line 41
    .line 42
    iget p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->p:I

    .line 43
    .line 44
    invoke-virtual {p0, p1, v6}, Landroid/widget/AbsListView;->smoothScrollBy(II)V

    .line 45
    .line 46
    .line 47
    return v5

    .line 48
    :cond_1
    return v6
.end method

.method public U()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public V(Landroid/content/Context;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q:Landroid/widget/AbsListView$OnScrollListener;

    .line 2
    .line 3
    invoke-super {p0, v0}, Landroid/widget/GridView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/high16 v0, 0x41000000    # 8.0f

    .line 15
    .line 16
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 17
    .line 18
    mul-float p1, p1, v0

    .line 19
    .line 20
    const/high16 v0, 0x3f000000    # 0.5f

    .line 21
    .line 22
    add-float/2addr p1, v0

    .line 23
    float-to-int p1, p1

    .line 24
    iput p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->p:I

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const v0, 0x7f0700d3

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j:I

    .line 38
    .line 39
    return-void
.end method

.method public W()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public X()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final Y()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final a(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public a0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 2
    .line 3
    return v0
.end method

.method public final b(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-ge p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public b0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-le p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public final c0(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-ge p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public final d0(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->C:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;->a(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getAdapterInterface()LQ6/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, LQ6/c;->a(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/GridView;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/BitmapDrawable;->draw(Landroid/graphics/Canvas;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final e0(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Y()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f0()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x1

    .line 36
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m0(Z)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 40
    :goto_1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    sub-int/2addr v1, v2

    .line 49
    if-ge p1, v1, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final f0()V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m0(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k0()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final g0(Landroid/graphics/Point;Landroid/graphics/Point;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/graphics/Point;->y:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/Point;->x:I

    .line 8
    .line 9
    iget p2, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    if-le p1, p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public final h0(I)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sub-int v0, p1, v0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1, p1}, Landroid/widget/Adapter;->getItemId(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    iput-wide v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 27
    .line 28
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->M:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-interface {v3, v0, p1, v1, v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;->b(Landroid/view/View;IJ)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->L(Landroid/view/View;)Landroid/graphics/drawable/BitmapDrawable;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->M:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 46
    .line 47
    invoke-interface {v1, v0, p1, v2, v3}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;->a(Landroid/view/View;IJ)V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Y()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const/4 v1, 0x4

    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    const/4 v0, 0x1

    .line 61
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 62
    .line 63
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 64
    .line 65
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t0(J)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->C:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;->b(I)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return-void
.end method

.method public i0()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j0(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public j0(I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Y()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k0()V

    .line 21
    .line 22
    .line 23
    :cond_1
    const/4 v1, -0x1

    .line 24
    if-eq p1, v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h0(I)V

    .line 27
    .line 28
    .line 29
    :cond_2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->D:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;->a(Z)V

    .line 36
    .line 37
    .line 38
    :cond_3
    return-void
.end method

.method public final k0()V
    .locals 5
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    .line 16
    const v3, 0x7f0a0253

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    if-eq v2, v4, :cond_1

    .line 24
    .line 25
    rem-int/lit8 v4, v0, 0x2

    .line 26
    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->D(Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->E(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    :goto_1
    invoke-virtual {v1, v3, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-void
.end method

.method public l0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Y()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m0(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->D:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;->a(Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final m0(Z)V
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/animation/Animator;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/animation/Animator;->cancel()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    :goto_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ge v0, v1, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Landroid/view/View;->setRotation(F)V

    .line 45
    .line 46
    .line 47
    :cond_1
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 48
    .line 49
    const v3, 0x7f0a0253

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v3, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    return-void
.end method

.method public final n0()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e0(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o:Z

    .line 18
    .line 19
    const/4 v0, -0x1

    .line 20
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 21
    .line 22
    return-void
.end method

.method public final o0()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q:Z

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 19
    .line 20
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q:Z

    .line 21
    .line 22
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o:Z

    .line 23
    .line 24
    const/4 v1, -0x1

    .line 25
    iput v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r:I

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q:Z

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->b:Landroid/graphics/Rect;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Rect;->offsetTo(II)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->B(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n0()V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit16 v0, v0, 0xff

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v0, v2, :cond_4

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-eq v0, v2, :cond_2

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x6

    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const v1, 0xff00

    .line 29
    .line 30
    .line 31
    and-int/2addr v0, v1

    .line 32
    shr-int/lit8 v0, v0, 0x8

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 39
    .line 40
    if-ne v0, v1, :cond_8

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o0()V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n0()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 51
    .line 52
    if-eqz v0, :cond_8

    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->z:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;

    .line 55
    .line 56
    if-eqz v0, :cond_8

    .line 57
    .line 58
    invoke-interface {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;->a()V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_2
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 64
    .line 65
    const/4 v2, -0x1

    .line 66
    if-ne v0, v2, :cond_3

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :cond_3
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    float-to-int v2, v2

    .line 79
    iput v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h:I

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    float-to-int v0, v0

    .line 86
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->i:I

    .line 87
    .line 88
    iget v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h:I

    .line 89
    .line 90
    iget v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 91
    .line 92
    sub-int/2addr v2, v3

    .line 93
    iget v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 94
    .line 95
    sub-int/2addr v0, v3

    .line 96
    iget-boolean v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m:Z

    .line 97
    .line 98
    if-eqz v3, :cond_8

    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->b:Landroid/graphics/Rect;

    .line 101
    .line 102
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->c:Landroid/graphics/Rect;

    .line 103
    .line 104
    iget v4, v3, Landroid/graphics/Rect;->left:I

    .line 105
    .line 106
    add-int/2addr v4, v0

    .line 107
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e:I

    .line 108
    .line 109
    add-int/2addr v4, v0

    .line 110
    iget v0, v3, Landroid/graphics/Rect;->top:I

    .line 111
    .line 112
    add-int/2addr v0, v2

    .line 113
    iget v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d:I

    .line 114
    .line 115
    add-int/2addr v0, v2

    .line 116
    invoke-virtual {p1, v4, v0}, Landroid/graphics/Rect;->offsetTo(II)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->b:Landroid/graphics/Rect;

    .line 122
    .line 123
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->R()V

    .line 130
    .line 131
    .line 132
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o:Z

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->S()V

    .line 135
    .line 136
    .line 137
    return v1

    .line 138
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o0()V

    .line 139
    .line 140
    .line 141
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 142
    .line 143
    if-eqz v0, :cond_5

    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->L:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

    .line 146
    .line 147
    if-eqz v0, :cond_5

    .line 148
    .line 149
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;->b()Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_5

    .line 158
    .line 159
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 160
    .line 161
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->L:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    new-instance v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

    .line 167
    .line 168
    invoke-direct {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;-><init>()V

    .line 169
    .line 170
    .line 171
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->L:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

    .line 172
    .line 173
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 174
    .line 175
    if-eqz v0, :cond_8

    .line 176
    .line 177
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->z:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;

    .line 178
    .line 179
    if-eqz v0, :cond_8

    .line 180
    .line 181
    invoke-interface {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;->a()V

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    float-to-int v0, v0

    .line 190
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 191
    .line 192
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    float-to-int v0, v0

    .line 197
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 198
    .line 199
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n:I

    .line 204
    .line 205
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s:Z

    .line 206
    .line 207
    if-eqz v0, :cond_7

    .line 208
    .line 209
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_7

    .line 214
    .line 215
    invoke-virtual {p0}, Landroid/widget/AbsListView;->layoutChildren()V

    .line 216
    .line 217
    .line 218
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f:I

    .line 219
    .line 220
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->g:I

    .line 221
    .line 222
    invoke-virtual {p0, v0, v1}, Landroid/widget/AbsListView;->pointToPosition(II)I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h0(I)V

    .line 227
    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-nez v0, :cond_8

    .line 235
    .line 236
    return v1

    .line 237
    :cond_8
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/GridView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    return p1
.end method

.method public p0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r0(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public q0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r0(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final r0(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$h;->b()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/util/Pair;

    .line 20
    .line 21
    iget-object v1, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Ljava/lang/Integer;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d0(II)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public final s0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->u:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->v:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic setAdapter(Landroid/widget/Adapter;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/widget/ListAdapter;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public setAdapter(Landroid/widget/ListAdapter;)V
    .locals 0

    .line 2
    invoke-super {p0, p1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public setEditModeEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnDragListener(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->C:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;

    .line 2
    .line 3
    return-void
.end method

.method public setOnDropListener(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->z:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;

    .line 2
    .line 3
    return-void
.end method

.method public setOnEditModeChangeListener(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->D:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->E:Landroid/widget/AdapterView$OnItemClickListener;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->H:Landroid/widget/AdapterView$OnItemClickListener;

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/GridView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->y:Landroid/widget/AbsListView$OnScrollListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnSelectedItemBitmapCreationListener(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->M:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$n;

    .line 2
    .line 3
    return-void
.end method

.method public setUndoSupportEnabled(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/Stack;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->K:Ljava/util/Stack;

    .line 17
    .line 18
    :cond_1
    :goto_0
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->I:Z

    .line 19
    .line 20
    return-void
.end method

.method public setWobbleInEditMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w:Z

    .line 2
    .line 3
    return-void
.end method

.method public final t0(J)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->P(J)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-gt p2, v0, :cond_1

    .line 19
    .line 20
    if-eq p1, p2, :cond_0

    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->getAdapterInterface()LQ6/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0, p2}, LQ6/c;->b(I)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k:Ljava/util/List;

    .line 33
    .line 34
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->O(I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-void
.end method
