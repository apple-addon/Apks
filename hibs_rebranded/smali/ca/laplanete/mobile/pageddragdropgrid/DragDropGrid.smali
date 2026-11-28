.class public Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;
    }
.end annotation


# static fields
.field public static C:I = 0x23

.field public static z:I = 0xfa


# instance fields
.field public a:Lx1/d;

.field public b:Landroid/view/View$OnClickListener;

.field public c:Lx1/c;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroid/util/SparseIntArray;

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:Z

.field public q:I

.field public r:Z

.field public s:Ljava/util/Timer;

.field public final t:Landroid/os/Handler;

.field public u:I

.field public v:I

.field public w:I

.field public x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

.field public y:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 23
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 25
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 26
    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    const/4 v1, -0x1

    .line 28
    iput v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 29
    iput v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 30
    iput-boolean v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 31
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t:Landroid/os/Handler;

    .line 32
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Y()V

    .line 33
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->y:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 12
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 13
    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 14
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 15
    new-instance p2, Landroid/util/SparseIntArray;

    invoke-direct {p2}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    const/4 p2, 0x0

    .line 16
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    const/4 v0, -0x1

    .line 17
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 18
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 19
    iput-boolean p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 20
    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t:Landroid/os/Handler;

    .line 21
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Y()V

    .line 22
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->y:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    .line 2
    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 3
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 4
    new-instance p2, Landroid/util/SparseIntArray;

    invoke-direct {p2}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    const/4 p2, 0x0

    .line 5
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    const/4 p3, -0x1

    .line 6
    iput p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 7
    iput p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 8
    iput-boolean p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 9
    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t:Landroid/os/Handler;

    .line 10
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Y()V

    .line 11
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->y:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ILx1/d;Lx1/c;)V
    .locals 0

    .line 34
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 35
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 36
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 37
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    const/4 p1, 0x0

    .line 38
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    const/4 p2, -0x1

    .line 39
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 40
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 41
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 42
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t:Landroid/os/Handler;

    .line 43
    iput-object p4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 44
    iput-object p5, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 45
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Y()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Lx1/d;Lx1/c;)V
    .locals 0

    .line 46
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 47
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 48
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 49
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    const/4 p1, 0x0

    .line 50
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    const/4 p2, -0x1

    .line 51
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 52
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 53
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 54
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t:Landroid/os/Handler;

    .line 55
    iput-object p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 56
    iput-object p4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 57
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Y()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lx1/d;Lx1/c;)V
    .locals 1

    .line 58
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 59
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 60
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 61
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    const/4 p1, 0x0

    .line 62
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    const/4 v0, -0x1

    .line 63
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 64
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 65
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 66
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t:Landroid/os/Handler;

    .line 67
    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 68
    iput-object p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 69
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Y()V

    return-void
.end method

.method public static synthetic b(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic d(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->W()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;ZZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->A0(ZZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getDraggedView()Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 2
    .line 3
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    return-object v0
.end method

.method private getItemViewCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public static synthetic h(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t0(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final A0(ZZ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->y()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    iget-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 7
    .line 8
    invoke-interface {p2}, Lx1/c;->a()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->C0()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 21
    .line 22
    invoke-interface {p1}, Lx1/c;->e()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->B0()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 32
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 33
    .line 34
    return-void
.end method

.method public final B(II)V
    .locals 2

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 2
    .line 3
    div-int/2addr p1, v0

    .line 4
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->h:I

    .line 5
    .line 6
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m:I

    .line 7
    .line 8
    div-int/2addr p2, p1

    .line 9
    int-to-double p1, p2

    .line 10
    const-wide v0, 0x3ff4cccccccccccdL    # 1.3

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    mul-double p1, p1, v0

    .line 16
    .line 17
    double-to-int p1, p1

    .line 18
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->i:I

    .line 19
    .line 20
    return-void
.end method

.method public final B0()V
    .locals 2

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->I0(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->i0()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 10
    .line 11
    invoke-interface {v0}, Lx1/c;->d()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lx1/d;->d(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/lit8 v1, v1, -0x1

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q0(II)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 31
    .line 32
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->G0()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final C()I
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/d;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0

    .line 17
    :cond_0
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->w:I

    .line 18
    .line 19
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    sub-int/2addr v0, v1

    .line 26
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->w:I

    .line 27
    .line 28
    add-int/2addr v0, v1

    .line 29
    return v0
.end method

.method public final C0()V
    .locals 2

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->J0(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j0()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 10
    .line 11
    invoke-interface {v0}, Lx1/c;->h()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lx1/d;->d(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/lit8 v1, v1, -0x1

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q0(II)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 31
    .line 32
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->G0()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final D()I
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/d;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_0
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->w:I

    .line 13
    .line 14
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    sub-int/2addr v0, v1

    .line 21
    return v0
.end method

.method public final D0()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j:I

    .line 3
    .line 4
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k:I

    .line 5
    .line 6
    :goto_0
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getItemViewCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-ge v0, v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k:I

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-ge v2, v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iput v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k:I

    .line 29
    .line 30
    :cond_0
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j:I

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-ge v2, v3, :cond_1

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iput v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j:I

    .line 43
    .line 44
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    return-void
.end method

.method public final E(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/d;->j()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 11
    .line 12
    invoke-interface {v0}, Lx1/d;->n()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 19
    .line 20
    invoke-interface {p1}, Lx1/d;->j()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 25
    .line 26
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 27
    .line 28
    invoke-interface {p1}, Lx1/d;->n()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j:I

    .line 36
    .line 37
    if-lez v0, :cond_1

    .line 38
    .line 39
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k:I

    .line 40
    .line 41
    if-lez v1, :cond_1

    .line 42
    .line 43
    div-int/2addr p1, v0

    .line 44
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 45
    .line 46
    div-int/2addr p2, v1

    .line 47
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m:I

    .line 48
    .line 49
    :cond_1
    :goto_0
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 50
    .line 51
    const/4 p2, 0x1

    .line 52
    if-nez p1, :cond_2

    .line 53
    .line 54
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 55
    .line 56
    :cond_2
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m:I

    .line 57
    .line 58
    if-nez p1, :cond_3

    .line 59
    .line 60
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m:I

    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method public final E0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    mul-int v0, v0, v1

    .line 18
    .line 19
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->D()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->C()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 28
    .line 29
    iget v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 30
    .line 31
    add-int/2addr v4, v0

    .line 32
    invoke-virtual {v3, v0, v1, v4, v2}, Landroid/view/View;->layout(IIII)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final F(Landroid/view/View;)I
    .locals 1

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    div-int/lit8 p1, p1, 0x2

    .line 8
    .line 9
    sub-int/2addr v0, p1

    .line 10
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m0(I)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 19
    .line 20
    sub-int/2addr v0, p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l0(I)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 31
    .line 32
    add-int/2addr v0, p1

    .line 33
    :cond_1
    :goto_0
    return v0
.end method

.method public final F0(ZZ)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->w(ZZ)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s:Ljava/util/Timer;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Ljava/util/Timer;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s:Ljava/util/Timer;

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->z0(ZZ)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final G(Landroid/graphics/Point;Landroid/graphics/Point;)Landroid/graphics/Point;
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Point;

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Point;->x:I

    .line 4
    .line 5
    iget v2, p1, Landroid/graphics/Point;->x:I

    .line 6
    .line 7
    sub-int/2addr v1, v2

    .line 8
    iget p2, p2, Landroid/graphics/Point;->y:I

    .line 9
    .line 10
    iget p1, p1, Landroid/graphics/Point;->y:I

    .line 11
    .line 12
    sub-int/2addr p2, p1

    .line 13
    invoke-direct {v0, v1, p2}, Landroid/graphics/Point;-><init>(II)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final G0()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getDraggedView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final H(IILandroid/graphics/Point;)Landroid/graphics/Point;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Q0(II)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->S(I)Landroid/graphics/Point;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p3, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->G(Landroid/graphics/Point;Landroid/graphics/Point;)Landroid/graphics/Point;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Landroid/graphics/Point;

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    invoke-direct {p1, p2, p2}, Landroid/graphics/Point;-><init>(II)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-object p1
.end method

.method public final H0(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a0(I)Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 10
    .line 11
    iget v1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->a:I

    .line 12
    .line 13
    iget p1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->b:I

    .line 14
    .line 15
    invoke-interface {v0, v1, p1}, Lx1/d;->i(II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final I()V
    .locals 2

    .line 1
    new-instance v0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final I0(I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a0(I)Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 6
    .line 7
    iget v1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->a:I

    .line 8
    .line 9
    iget p1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->b:I

    .line 10
    .line 11
    invoke-interface {v0, v1, p1}, Lx1/d;->g(II)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final J()Landroid/view/animation/Animation;
    .locals 8

    .line 1
    new-instance v7, Landroid/view/animation/RotateAnimation;

    .line 2
    .line 3
    const/4 v5, 0x1

    .line 4
    const/high16 v6, 0x3f000000    # 0.5f

    .line 5
    .line 6
    const/high16 v1, -0x40000000    # -2.0f

    .line 7
    .line 8
    const/high16 v2, 0x40000000    # 2.0f

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    const/high16 v4, 0x3f000000    # 0.5f

    .line 12
    .line 13
    move-object v0, v7

    .line 14
    invoke-direct/range {v0 .. v6}, Landroid/view/animation/RotateAnimation;-><init>(FFIFIF)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setRepeatMode(I)V

    .line 19
    .line 20
    .line 21
    const/4 v0, -0x1

    .line 22
    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setRepeatCount(I)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v0, 0x3c

    .line 26
    .line 27
    invoke-virtual {v7, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 31
    .line 32
    invoke-direct {v0}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 36
    .line 37
    .line 38
    return-object v7
.end method

.method public final J0(I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a0(I)Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 6
    .line 7
    iget v1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->a:I

    .line 8
    .line 9
    iget p1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->b:I

    .line 10
    .line 11
    invoke-interface {v0, v1, p1}, Lx1/d;->e(II)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final K(Landroid/graphics/Point;Landroid/graphics/Point;)Landroid/view/animation/TranslateAnimation;
    .locals 10

    .line 1
    new-instance v9, Landroid/view/animation/TranslateAnimation;

    .line 2
    .line 3
    iget v0, p1, Landroid/graphics/Point;->x:I

    .line 4
    .line 5
    int-to-float v2, v0

    .line 6
    iget v0, p2, Landroid/graphics/Point;->x:I

    .line 7
    .line 8
    int-to-float v4, v0

    .line 9
    iget p1, p1, Landroid/graphics/Point;->y:I

    .line 10
    .line 11
    int-to-float v6, p1

    .line 12
    iget p1, p2, Landroid/graphics/Point;->y:I

    .line 13
    .line 14
    int-to-float v8, p1

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v0, v9

    .line 20
    invoke-direct/range {v0 .. v8}, Landroid/view/animation/TranslateAnimation;-><init>(IFIFIFIF)V

    .line 21
    .line 22
    .line 23
    sget p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->z:I

    .line 24
    .line 25
    int-to-long p1, p1

    .line 26
    invoke-virtual {v9, p1, p2}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    invoke-virtual {v9, p1}, Landroid/view/animation/Animation;->setFillEnabled(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v9, p1}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 37
    .line 38
    invoke-direct {p1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v9, p1}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 42
    .line 43
    .line 44
    return-object v9
.end method

.method public final K0(II)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a0(I)Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a0(I)Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 14
    .line 15
    iget v1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->a:I

    .line 16
    .line 17
    iget p1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->b:I

    .line 18
    .line 19
    iget p2, p2, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->b:I

    .line 20
    .line 21
    invoke-interface {v0, v1, p1, p2}, Lx1/d;->a(III)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final L()I
    .locals 1

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/c;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final L0(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    float-to-int v0, v0

    .line 6
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->n:I

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    float-to-int v0, v0

    .line 13
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->o:I

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    float-to-int v0, v0

    .line 20
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 25
    .line 26
    mul-int v1, v1, v2

    .line 27
    .line 28
    add-int/2addr v0, v1

    .line 29
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    float-to-int p1, p1

    .line 36
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v:I

    .line 37
    .line 38
    return-void
.end method

.method public final M(I)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/util/SparseIntArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseIntArray;->valueAt(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ne v1, p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :goto_1
    return p1
.end method

.method public final M0(Landroid/view/MotionEvent;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    float-to-int v0, v0

    .line 16
    iput v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    float-to-int p1, p1

    .line 23
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v:I

    .line 24
    .line 25
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->N()V

    .line 26
    .line 27
    .line 28
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 29
    .line 30
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v:I

    .line 31
    .line 32
    invoke-virtual {p0, p1, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k0(II)V

    .line 33
    .line 34
    .line 35
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 36
    .line 37
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v:I

    .line 38
    .line 39
    invoke-virtual {p0, p1, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->h0(II)V

    .line 40
    .line 41
    .line 42
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g0(I)V

    .line 45
    .line 46
    .line 47
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 48
    .line 49
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v:I

    .line 50
    .line 51
    invoke-virtual {p0, p1, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f0(II)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public final N()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final N0(Landroid/view/MotionEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    float-to-int v0, v0

    .line 16
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    float-to-int p1, p1

    .line 21
    invoke-virtual {p0, v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->V(II)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 32
    .line 33
    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e0()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->W()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->y()V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->p:Z

    .line 51
    .line 52
    const/4 p1, -0x1

    .line 53
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 54
    .line 55
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 56
    .line 57
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 58
    .line 59
    invoke-interface {p1}, Lx1/c;->f()V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    return-void
.end method

.method public final O()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    add-int/lit8 v3, v0, 0x1

    .line 8
    .line 9
    if-gt v1, v3, :cond_0

    .line 10
    .line 11
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 12
    .line 13
    invoke-interface {v3, v1}, Lx1/d;->d(I)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    add-int/2addr v2, v3

    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return v2
.end method

.method public final O0(II)Z
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    add-int/lit8 v1, p1, 0x1

    .line 12
    .line 13
    add-int/lit8 v2, p2, 0x1

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2, v1, v2}, Landroid/graphics/Rect;->intersect(IIII)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 22
    .line 23
    invoke-virtual {p1}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f()V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public final P()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    .line 9
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 10
    .line 11
    invoke-interface {v3, v1}, Lx1/d;->d(I)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    add-int/2addr v2, v3

    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return v2
.end method

.method public final P0()V
    .locals 1

    .line 1
    new-instance v0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$a;-><init>(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 7
    .line 8
    return-void
.end method

.method public final Q(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/View;

    .line 8
    .line 9
    return-object p1
.end method

.method public final Q0(II)Z
    .locals 0

    .line 1
    if-eq p2, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final R(II)I
    .locals 3

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 2
    .line 3
    mul-int p2, p2, v0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    :goto_0
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 8
    .line 9
    if-gt v1, v2, :cond_1

    .line 10
    .line 11
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->h:I

    .line 12
    .line 13
    mul-int v2, v2, v1

    .line 14
    .line 15
    add-int/2addr v2, p2

    .line 16
    if-ge p1, v2, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    :goto_1
    return v0
.end method

.method public final R0()Z
    .locals 2

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public final S(I)Landroid/graphics/Point;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a0(I)Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget p1, p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;->b:I

    .line 6
    .line 7
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 8
    .line 9
    div-int v1, p1, v0

    .line 10
    .line 11
    mul-int v0, v0, v1

    .line 12
    .line 13
    sub-int/2addr p1, v0

    .line 14
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 19
    .line 20
    mul-int v0, v0, v2

    .line 21
    .line 22
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->h:I

    .line 23
    .line 24
    mul-int v2, v2, p1

    .line 25
    .line 26
    add-int/2addr v0, v2

    .line 27
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->i:I

    .line 28
    .line 29
    mul-int p1, p1, v1

    .line 30
    .line 31
    new-instance v1, Landroid/graphics/Point;

    .line 32
    .line 33
    invoke-direct {v1, v0, p1}, Landroid/graphics/Point;-><init>(II)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public final T(I)F
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    int-to-float p1, p1

    .line 6
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v1, p1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final U(I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    :goto_0
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m:I

    .line 4
    .line 5
    if-gt v1, v2, :cond_1

    .line 6
    .line 7
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->i:I

    .line 8
    .line 9
    mul-int v2, v2, v1

    .line 10
    .line 11
    if-ge p1, v2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    :goto_1
    return v0
.end method

.method public final V(II)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->R(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->U(I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 14
    .line 15
    mul-int p2, p2, v1

    .line 16
    .line 17
    add-int/2addr p1, p2

    .line 18
    invoke-virtual {p0, v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q0(II)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public final W()V
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public X(II)I
    .locals 1

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lx1/d;->m(II)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ge p2, v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    return p2

    .line 29
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, -0x1

    .line 33
    return p1
.end method

.method public final Y()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->P0()V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->I()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final Z(FFLandroid/view/View;)Z
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    invoke-virtual {p3, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aget v6, v0, v1

    .line 9
    .line 10
    const/4 v8, 0x1

    .line 11
    aget v7, v0, v8

    .line 12
    .line 13
    move-object v2, p0

    .line 14
    move v3, p1

    .line 15
    move v4, p2

    .line 16
    move-object v5, p3

    .line 17
    invoke-virtual/range {v2 .. v7}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->n0(FFLandroid/view/View;II)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    return v8

    .line 24
    :cond_0
    return v1
.end method

.method public final a()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->R0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final a0(I)Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 5
    .line 6
    invoke-interface {v3}, Lx1/d;->b()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-ge v1, v3, :cond_2

    .line 11
    .line 12
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 13
    .line 14
    invoke-interface {v3, v1}, Lx1/d;->d(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_1
    if-ge v4, v3, :cond_1

    .line 20
    .line 21
    if-ne v2, p1, :cond_0

    .line 22
    .line 23
    new-instance p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;

    .line 24
    .line 25
    invoke-direct {p1, p0, v1, v4}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$c;-><init>(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;II)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public final b0()Z
    .locals 1

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l0(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public final c0(IIIII)V
    .locals 2

    .line 1
    invoke-virtual {p0, p2, p5}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q0(II)I

    .line 2
    .line 3
    .line 4
    move-result p5

    .line 5
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/view/View;

    .line 12
    .line 13
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 14
    .line 15
    if-ne p5, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b0()Z

    .line 18
    .line 19
    .line 20
    move-result p5

    .line 21
    if-eqz p5, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->F(Landroid/view/View;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v:I

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    div-int/lit8 p3, p3, 0x2

    .line 34
    .line 35
    sub-int/2addr p2, p3

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    mul-int p2, p2, p1

    .line 38
    .line 39
    iget p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->h:I

    .line 40
    .line 41
    mul-int p3, p3, p1

    .line 42
    .line 43
    add-int/2addr p2, p3

    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    sub-int/2addr p1, p3

    .line 49
    div-int/lit8 p1, p1, 0x2

    .line 50
    .line 51
    add-int/2addr p1, p2

    .line 52
    iget p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->i:I

    .line 53
    .line 54
    mul-int p4, p4, p2

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    sub-int/2addr p2, p3

    .line 61
    div-int/lit8 p2, p2, 0x2

    .line 62
    .line 63
    add-int/2addr p2, p4

    .line 64
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    add-int/2addr p3, p1

    .line 69
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 70
    .line 71
    .line 72
    move-result p4

    .line 73
    add-int/2addr p4, p2

    .line 74
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/view/View;->layout(IIII)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final d0(II)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v7, 0x0

    .line 3
    const/4 v8, 0x0

    .line 4
    const/4 v9, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 6
    .line 7
    invoke-interface {v1, p2}, Lx1/d;->d(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ge v7, v1, :cond_1

    .line 12
    .line 13
    move-object v1, p0

    .line 14
    move v2, p1

    .line 15
    move v3, p2

    .line 16
    move v4, v8

    .line 17
    move v5, v9

    .line 18
    move v6, v7

    .line 19
    invoke-virtual/range {v1 .. v6}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c0(IIIII)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v8, v8, 0x1

    .line 23
    .line 24
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l:I

    .line 25
    .line 26
    if-ne v8, v1, :cond_0

    .line 27
    .line 28
    add-int/lit8 v9, v9, 0x1

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method public final e0()V
    .locals 3

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u:I

    .line 2
    .line 3
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v:I

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->O0(II)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x2

    .line 14
    if-le v1, v2, :cond_0

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->p()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->w0()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v0()V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public final f0(II)V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    add-int/lit8 v1, p1, 0x1

    .line 12
    .line 13
    add-int/lit8 v2, p2, 0x1

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2, v1, v2}, Landroid/graphics/Rect;->intersect(IIII)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 22
    .line 23
    invoke-virtual {p1}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->d()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 28
    .line 29
    invoke-virtual {p1}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f()V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public final g0(I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m0(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l0(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->w(ZZ)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-boolean v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 16
    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0, v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->F0(ZZ)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->G0()V

    .line 31
    .line 32
    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->y()V

    .line 37
    .line 38
    .line 39
    :cond_2
    :goto_0
    return-void
.end method

.method public final h0(II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->V(II)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->z(I)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    iget p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 12
    .line 13
    if-eq p1, p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->r(I)V

    .line 16
    .line 17
    .line 18
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q:I

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final i0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->A()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 8
    .line 9
    invoke-virtual {v1, v2, v2}, Landroid/util/SparseIntArray;->get(II)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroid/view/View;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->O()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    add-int/lit8 v1, v1, -0x1

    .line 27
    .line 28
    invoke-virtual {p0, v0, v2, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u0(Ljava/util/List;Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final j0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->A()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 8
    .line 9
    invoke-virtual {v1, v2, v2}, Landroid/util/SparseIntArray;->get(II)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroid/view/View;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->P()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    add-int/lit8 v1, v1, -0x1

    .line 27
    .line 28
    invoke-virtual {p0, v0, v2, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->u0(Ljava/util/List;Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final k(IILandroid/view/Display;)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, Landroid/view/Display;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    :cond_0
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->w:I

    .line 8
    .line 9
    return p2
.end method

.method public final k0(II)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getDraggedView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    div-int/lit8 v3, v1, 0x2

    .line 14
    .line 15
    sub-int/2addr p1, v3

    .line 16
    div-int/lit8 v3, v2, 0x2

    .line 17
    .line 18
    sub-int/2addr p2, v3

    .line 19
    add-int/2addr v1, p1

    .line 20
    add-int/2addr v2, p2

    .line 21
    invoke-virtual {v0, p1, p2, v1, v2}, Landroid/view/View;->layout(IIII)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final l(IILandroid/view/Display;)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, Landroid/view/Display;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    :cond_0
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 8
    .line 9
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    invoke-interface {p1, p3}, Lx1/d;->h(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 20
    .line 21
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-interface {p1, p2}, Lx1/d;->h(I)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    :cond_1
    iput p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 30
    .line 31
    return p2
.end method

.method public final l0(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/c;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 8
    .line 9
    mul-int v0, v0, v1

    .line 10
    .line 11
    sub-int v0, p1, v0

    .line 12
    .line 13
    if-lez p1, :cond_0

    .line 14
    .line 15
    sget p1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->C:I

    .line 16
    .line 17
    if-gt v0, p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    return p1
.end method

.method public final m(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/d;->j()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 11
    .line 12
    invoke-interface {v0}, Lx1/d;->n()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 19
    .line 20
    invoke-interface {v0}, Lx1/d;->j()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    div-int/2addr p1, v0

    .line 25
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 26
    .line 27
    invoke-interface {v0}, Lx1/d;->n()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    div-int/2addr p2, v0

    .line 32
    const/high16 v0, -0x80000000

    .line 33
    .line 34
    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->measureChildren(II)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    invoke-virtual {p0, p1, p1}, Landroid/view/ViewGroup;->measureChildren(II)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public final m0(I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/c;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 8
    .line 9
    mul-int v0, v0, v1

    .line 10
    .line 11
    add-int/2addr v0, v1

    .line 12
    sub-int v1, v0, p1

    .line 13
    .line 14
    sget v2, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->C:I

    .line 15
    .line 16
    sub-int/2addr v0, v2

    .line 17
    if-le p1, v0, :cond_0

    .line 18
    .line 19
    if-ge v1, v2, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method

.method public final n()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 4
    .line 5
    invoke-interface {v2}, Lx1/d;->b()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_2

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_1
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 13
    .line 14
    invoke-interface {v3, v1}, Lx1/d;->d(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_1

    .line 19
    .line 20
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 21
    .line 22
    invoke-interface {v3, v1, v2}, Lx1/d;->o(II)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 27
    .line 28
    invoke-interface {v4, v1, v2}, Lx1/d;->m(II)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 42
    .line 43
    if-eq v3, v4, :cond_0

    .line 44
    .line 45
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->bringToFront()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final n0(FFLandroid/view/View;II)Z
    .locals 1

    .line 1
    int-to-float v0, p4

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/2addr p4, v0

    .line 11
    int-to-float p4, p4

    .line 12
    cmpg-float p1, p1, p4

    .line 13
    .line 14
    if-gez p1, :cond_0

    .line 15
    .line 16
    int-to-float p1, p5

    .line 17
    cmpl-float p1, p2, p1

    .line 18
    .line 19
    if-lez p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    add-int/2addr p5, p1

    .line 26
    int-to-float p1, p5

    .line 27
    cmpg-float p1, p2, p1

    .line 28
    .line 29
    if-gez p1, :cond_0

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    return p1
.end method

.method public final o(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseIntArray;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/view/View;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 36
    .line 37
    if-eq v0, v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/d;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->E0()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {p1}, Lx1/d;->b()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    add-int/2addr p2, p4

    .line 11
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 12
    .line 13
    invoke-interface {p1}, Lx1/d;->b()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    div-int/2addr p2, p1

    .line 18
    const/4 p1, 0x0

    .line 19
    :goto_0
    iget-object p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 20
    .line 21
    invoke-interface {p3}, Lx1/d;->b()I

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-ge p1, p3, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p2, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d0(II)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 p1, p1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->R0()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v()V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->p0(Landroid/view/View;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 9
    .line 10
    invoke-interface {v0}, Lx1/c;->b()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->p:Z

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->p0(Landroid/view/View;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->v()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->q()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->o0()V

    .line 32
    .line 33
    .line 34
    return v0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public onMeasure(II)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "window"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/view/WindowManager;

    .line 28
    .line 29
    invoke-interface {v2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {p0, v0, p1, v2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->l(IILandroid/view/Display;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, v1, p2, v2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k(IILandroid/view/Display;)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->m(II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->D0()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->E(II)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->B(II)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 54
    .line 55
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->f:I

    .line 56
    .line 57
    const/high16 v2, 0x40000000    # 2.0f

    .line 58
    .line 59
    invoke-static {v1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    const/16 v3, 0x28

    .line 64
    .line 65
    invoke-virtual {p0, v3}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->T(I)F

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    float-to-int v3, v3

    .line 70
    invoke-static {v3, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-virtual {p0, v0, v1, v2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 78
    .line 79
    invoke-interface {v0}, Lx1/d;->b()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    mul-int p1, p1, v0

    .line 84
    .line 85
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    and-int/lit16 p1, p1, 0xff

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->M0(Landroid/view/MotionEvent;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->N0(Landroid/view/MotionEvent;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-virtual {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->L0(Landroid/view/MotionEvent;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    return v0

    .line 34
    :cond_3
    const/4 p1, 0x0

    .line 35
    return p1
.end method

.method public final p()V
    .locals 8

    .line 1
    new-instance v7, Landroid/view/animation/ScaleAnimation;

    .line 2
    .line 3
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j:I

    .line 4
    .line 5
    div-int/lit8 v0, v0, 0x2

    .line 6
    .line 7
    int-to-float v5, v0

    .line 8
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k:I

    .line 9
    .line 10
    div-int/lit8 v0, v0, 0x2

    .line 11
    .line 12
    int-to-float v6, v0

    .line 13
    const v1, 0x3fb33333    # 1.4f

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const v3, 0x3fb33333    # 1.4f

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    move-object v0, v7

    .line 22
    invoke-direct/range {v0 .. v6}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFFF)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v0, 0xc8

    .line 26
    .line 27
    invoke-virtual {v7, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setFillEnabled(Z)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getDraggedView()Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getDraggedView()Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v7}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final p0(Landroid/view/View;)I
    .locals 3

    .line 1
    const/4 p1, 0x0

    .line 2
    :goto_0
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getItemViewCount()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-ge p1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Q(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->n:I

    .line 13
    .line 14
    int-to-float v1, v1

    .line 15
    iget v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->o:I

    .line 16
    .line 17
    int-to-float v2, v2

    .line 18
    invoke-virtual {p0, v1, v2, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Z(FFLandroid/view/View;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    return p1

    .line 25
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, -0x1

    .line 29
    return p1
.end method

.method public final q()V
    .locals 8

    .line 1
    new-instance v7, Landroid/view/animation/ScaleAnimation;

    .line 2
    .line 3
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j:I

    .line 4
    .line 5
    div-int/lit8 v0, v0, 0x2

    .line 6
    .line 7
    int-to-float v5, v0

    .line 8
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->k:I

    .line 9
    .line 10
    div-int/lit8 v0, v0, 0x2

    .line 11
    .line 12
    int-to-float v6, v0

    .line 13
    const/high16 v1, 0x3f800000    # 1.0f

    .line 14
    .line 15
    const v2, 0x3fb33333    # 1.4f

    .line 16
    .line 17
    .line 18
    const/high16 v3, 0x3f800000    # 1.0f

    .line 19
    .line 20
    const v4, 0x3fb33333    # 1.4f

    .line 21
    .line 22
    .line 23
    move-object v0, v7

    .line 24
    invoke-direct/range {v0 .. v6}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFFF)V

    .line 25
    .line 26
    .line 27
    const-wide/16 v0, 0xc8

    .line 28
    .line 29
    invoke-virtual {v7, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setFillEnabled(Z)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getDraggedView()Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v7}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method

.method public final q0(II)I
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 5
    .line 6
    invoke-interface {v3}, Lx1/d;->b()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-ge v1, v3, :cond_2

    .line 11
    .line 12
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 13
    .line 14
    invoke-interface {v3, v1}, Lx1/d;->d(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_1
    if-ge v4, v3, :cond_1

    .line 20
    .line 21
    if-ne p1, v1, :cond_0

    .line 22
    .line 23
    if-ne p2, v4, :cond_0

    .line 24
    .line 25
    return v2

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    add-int/lit8 v4, v4, 0x1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 p1, -0x1

    .line 35
    return p1
.end method

.method public final r(I)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->M(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Q(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->S(I)Landroid/graphics/Point;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 19
    .line 20
    iget v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 21
    .line 22
    invoke-virtual {v3, v4, v4}, Landroid/util/SparseIntArray;->get(II)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {p0, v3}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->S(I)Landroid/graphics/Point;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {p0, p1, v0, v2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->H(IILandroid/graphics/Point;)Landroid/graphics/Point;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {p0, v2, v3}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->G(Landroid/graphics/Point;Landroid/graphics/Point;)Landroid/graphics/Point;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p0, v1, v4, v2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->t(Landroid/view/View;Landroid/graphics/Point;Landroid/graphics/Point;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->y0(II)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public r0()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 4
    .line 5
    invoke-interface {v2}, Lx1/d;->b()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_2

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_1
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 13
    .line 14
    invoke-interface {v3, v1}, Lx1/d;->d(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, v1, v2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->X(II)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, -0x1

    .line 25
    if-ne v3, v4, :cond_0

    .line 26
    .line 27
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 28
    .line 29
    invoke-interface {v3, v1, v2}, Lx1/d;->o(II)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 34
    .line 35
    invoke-interface {v4, v1, v2}, Lx1/d;->m(II)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/view/View;->bringToFront()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final s()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->J()Landroid/view/animation/Animation;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getItemViewCount()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public s0(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lx1/d;->m(II)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ge p2, v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method public setAdapter(Lx1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->n()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setContainer(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 2
    .line 3
    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public final t(Landroid/view/View;Landroid/graphics/Point;Landroid/graphics/Point;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/animation/AnimationSet;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->J()Landroid/view/animation/Animation;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, p2, p3}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->K(Landroid/graphics/Point;Landroid/graphics/Point;)Landroid/view/animation/TranslateAnimation;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {v0, v1}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p2}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->clearAnimation()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final t0(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public final u()V
    .locals 9

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->a:Lx1/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lx1/d;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getDraggedView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v8, Landroid/view/animation/ScaleAnimation;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    mul-int/lit8 v1, v1, 0x3

    .line 20
    .line 21
    div-int/lit8 v1, v1, 0x4

    .line 22
    .line 23
    int-to-float v6, v1

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    mul-int/lit8 v1, v1, 0x3

    .line 29
    .line 30
    div-int/lit8 v1, v1, 0x4

    .line 31
    .line 32
    int-to-float v7, v1

    .line 33
    const v2, 0x3f2ac083    # 0.667f

    .line 34
    .line 35
    .line 36
    const/high16 v3, 0x3fc00000    # 1.5f

    .line 37
    .line 38
    const v4, 0x3f2ac083    # 0.667f

    .line 39
    .line 40
    .line 41
    const/high16 v5, 0x3fc00000    # 1.5f

    .line 42
    .line 43
    move-object v1, v8

    .line 44
    invoke-direct/range {v1 .. v7}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFFF)V

    .line 45
    .line 46
    .line 47
    const-wide/16 v1, 0xc8

    .line 48
    .line 49
    invoke-virtual {v8, v1, v2}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 50
    .line 51
    .line 52
    const/4 v1, 0x2

    .line 53
    invoke-virtual {v8, v1}, Landroid/view/animation/Animation;->setRepeatMode(I)V

    .line 54
    .line 55
    .line 56
    const/4 v1, -0x1

    .line 57
    invoke-virtual {v8, v1}, Landroid/view/animation/Animation;->setRepeatCount(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v8}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method

.method public final u0(Ljava/util/List;Landroid/view/View;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;",
            "Landroid/view/View;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p3, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/util/SparseIntArray;->clear()V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Landroid/view/View;

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    iget-object p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 34
    .line 35
    if-eq p2, p3, :cond_0

    .line 36
    .line 37
    iget-object p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {p3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final v()V
    .locals 1

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->bringToFront()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->x:Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->bringToFront()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final v0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->A()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->o(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final w(ZZ)Z
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 4
    .line 5
    invoke-interface {p2}, Lx1/c;->a()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    :cond_0
    if-eqz p1, :cond_2

    .line 12
    .line 13
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c:Lx1/c;

    .line 14
    .line 15
    invoke-interface {p1}, Lx1/c;->e()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    :cond_1
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method

.method public final w0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, v1}, Landroid/util/SparseIntArray;->get(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->A()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->o(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p0, v2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->H0(Ljava/lang/Integer;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->d:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getItemViewCount()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    add-int/lit8 v1, v1, -0x2

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/view/View;->clearAnimation()V

    .line 15
    .line 16
    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void
.end method

.method public final x0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-direct {p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->getItemViewCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->indexOfValue(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ltz v2, :cond_0

    .line 20
    .line 21
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 22
    .line 23
    invoke-virtual {v3, v2}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move v2, v1

    .line 29
    :goto_1
    invoke-virtual {p0, v2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->Q(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Landroid/view/View;->clearAnimation()V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-object v0
.end method

.method public final y()V
    .locals 1

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s:Ljava/util/Timer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s:Ljava/util/Timer;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final y0(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, v1}, Landroid/util/SparseIntArray;->get(II)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p2, v1}, Landroid/util/SparseIntArray;->put(II)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 13
    .line 14
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, Landroid/util/SparseIntArray;->put(II)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 20
    .line 21
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->g:I

    .line 22
    .line 23
    invoke-virtual {p1, v0, v0}, Landroid/util/SparseIntArray;->get(II)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->e:Landroid/util/SparseIntArray;

    .line 28
    .line 29
    invoke-virtual {v0, p2, p2}, Landroid/util/SparseIntArray;->get(II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-virtual {p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->K0(II)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final z(I)Z
    .locals 1

    .line 1
    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final z0(ZZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s:Ljava/util/Timer;

    .line 2
    .line 3
    new-instance v1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;-><init>(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;ZZ)V

    .line 6
    .line 7
    .line 8
    const-wide/16 p1, 0x3e8

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1, p2}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
