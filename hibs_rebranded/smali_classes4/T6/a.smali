.class public LT6/a;
.super Landroidx/lifecycle/Z;
.source "SourceFile"


# instance fields
.field public d:Landroidx/lifecycle/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/G<",
            "Ljava/util/List<",
            "LH4/m;",
            ">;>;"
        }
    .end annotation
.end field

.field public e:LK4/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/G;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/lifecycle/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LT6/a;->d:Landroidx/lifecycle/G;

    .line 10
    .line 11
    new-instance v0, LK4/a;

    .line 12
    .line 13
    invoke-direct {v0}, LK4/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LT6/a;->e:LK4/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public g()Landroidx/lifecycle/G;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/G<",
            "Ljava/util/List<",
            "LH4/m;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LT6/a;->d:Landroidx/lifecycle/G;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()V
    .locals 1

    .line 1
    iget-object v0, p0, LT6/a;->e:LK4/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK4/a;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, LT6/a;->j(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public i(LH4/m;)V
    .locals 1

    .line 1
    iget-object v0, p0, LT6/a;->e:LK4/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LK4/a;->a(LH4/m;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LT6/a;->h()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public j(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LT6/a;->d:Landroidx/lifecycle/G;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/lifecycle/G;->r(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
