.class public final LR1/s;
.super LR1/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroid/view/View;",
        ">",
        "LR1/b;"
    }
.end annotation


# instance fields
.field public final g0:Landroid/view/View;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final h0:Lh1/b;

.field public final i0:LL0/n;

.field public j0:LL0/n$a;

.field public k0:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public l0:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public m0:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Loi/l;Lz0/x;LL0/n;ILo1/q0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "Lz0/x;",
            "LL0/n;",
            "I",
            "Lo1/q0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    move-object v5, p2

    .line 6
    check-cast v5, Landroid/view/View;

    .line 7
    .line 8
    new-instance v4, Lh1/b;

    .line 9
    .line 10
    invoke-direct {v4}, Lh1/b;-><init>()V

    .line 11
    .line 12
    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p3

    .line 16
    move v3, p5

    .line 17
    move-object v6, p6

    .line 18
    invoke-direct/range {v0 .. v6}, LR1/b;-><init>(Landroid/content/Context;Lz0/x;ILh1/b;Landroid/view/View;Lo1/q0;)V

    .line 19
    .line 20
    .line 21
    iput-object v5, v0, LR1/s;->g0:Landroid/view/View;

    .line 22
    .line 23
    iput-object v4, v0, LR1/s;->h0:Lh1/b;

    .line 24
    .line 25
    iput-object p4, v0, LR1/s;->i0:LL0/n;

    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 29
    .line 30
    .line 31
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const/4 p1, 0x0

    .line 36
    if-eqz p4, :cond_0

    .line 37
    .line 38
    invoke-interface {p4, p0}, LL0/n;->d(Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object p2, p1

    .line 44
    :goto_0
    instance-of p3, p2, Landroid/util/SparseArray;

    .line 45
    .line 46
    if-eqz p3, :cond_1

    .line 47
    .line 48
    move-object p1, p2

    .line 49
    check-cast p1, Landroid/util/SparseArray;

    .line 50
    .line 51
    :cond_1
    if-eqz p1, :cond_2

    .line 52
    .line 53
    invoke-virtual {v5, p1}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    if-eqz p4, :cond_3

    .line 57
    .line 58
    new-instance p1, LR1/r;

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-direct {p1, v0, p2}, LR1/r;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p4, p0, p1}, LL0/n;->b(Ljava/lang/String;Loi/a;)LL0/n$a;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-direct {v0, p0}, LR1/s;->setSavableRegistryEntry(LL0/n$a;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    sget-object p0, LR1/e;->a:LR1/e$h;

    .line 72
    .line 73
    iput-object p0, v0, LR1/s;->k0:Loi/l;

    .line 74
    .line 75
    iput-object p0, v0, LR1/s;->l0:Loi/l;

    .line 76
    .line 77
    iput-object p0, v0, LR1/s;->m0:Loi/l;

    .line 78
    .line 79
    return-void
.end method

.method public static final l(LR1/s;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LR1/s;->setSavableRegistryEntry(LL0/n$a;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private final setSavableRegistryEntry(LL0/n$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/s;->j0:LL0/n$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LL0/n$a;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LR1/s;->j0:LL0/n$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getDispatcher()Lh1/b;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/s;->h0:Lh1/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReleaseBlock()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/s;->m0:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResetBlock()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/s;->l0:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getSubCompositionView()Lp1/a;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getUpdateBlock()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/s;->k0:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public getViewRoot()Landroid/view/View;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final setReleaseBlock(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/s;->m0:Loi/l;

    .line 2
    .line 3
    new-instance p1, LR1/s$a;

    .line 4
    .line 5
    invoke-direct {p1, p0}, LR1/s$a;-><init>(LR1/s;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, LR1/b;->setRelease(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setResetBlock(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/s;->l0:Loi/l;

    .line 2
    .line 3
    new-instance p1, LR1/s$b;

    .line 4
    .line 5
    invoke-direct {p1, p0}, LR1/s$b;-><init>(LR1/s;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, LR1/b;->setReset(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setUpdateBlock(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/s;->k0:Loi/l;

    .line 2
    .line 3
    new-instance p1, LR1/s$c;

    .line 4
    .line 5
    invoke-direct {p1, p0}, LR1/s$c;-><init>(LR1/s;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, LR1/b;->setUpdate(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
