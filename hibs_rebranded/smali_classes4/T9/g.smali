.class public LT9/g;
.super Landroidx/lifecycle/LiveData;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/lifecycle/LiveData<",
        "Ljava/util/List<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final m:Lio/objectbox/query/Query;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation
.end field

.field public n:Lca/d;

.field public final o:Lca/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/a<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/objectbox/query/Query;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/Query<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/LiveData;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LT9/f;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LT9/f;-><init>(LT9/g;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LT9/g;->o:Lca/a;

    .line 10
    .line 11
    iput-object p1, p0, LT9/g;->m:Lio/objectbox/query/Query;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic s(LT9/g;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LT9/g;->t(LT9/g;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(LT9/g;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/lifecycle/LiveData;->o(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public m()V
    .locals 2

    .line 1
    iget-object v0, p0, LT9/g;->n:Lca/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LT9/g;->m:Lio/objectbox/query/Query;

    .line 6
    .line 7
    invoke-virtual {v0}, Lio/objectbox/query/Query;->P3()Lca/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LT9/g;->o:Lca/a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lca/m;->f(Lca/a;)Lca/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LT9/g;->n:Lca/d;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public n()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LT9/g;->n:Lca/d;

    .line 8
    .line 9
    invoke-interface {v0}, Lca/d;->cancel()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, LT9/g;->n:Lca/d;

    .line 14
    .line 15
    :cond_0
    return-void
.end method
