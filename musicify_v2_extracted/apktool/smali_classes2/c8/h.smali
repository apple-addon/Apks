.class public abstract Lc8/h;
.super Lcom/airbnb/epoxy/D;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/C;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/airbnb/epoxy/u;",
        ">",
        "Lcom/airbnb/epoxy/D<",
        "TT;>;",
        "Landroidx/lifecycle/C;"
    }
.end annotation


# instance fields
.field public final k:Landroidx/lifecycle/D;

.field public l:Landroidx/lifecycle/C;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/D;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/D;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lc8/h;->k:Landroidx/lifecycle/D;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/u;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc8/h;->I(Lcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public C(Lcom/airbnb/epoxy/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lc8/h;->k:Landroidx/lifecycle/D;

    .line 7
    .line 8
    sget-object p1, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final E(Lcom/airbnb/epoxy/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lc8/h;->k:Landroidx/lifecycle/D;

    .line 7
    .line 8
    sget-object p1, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final F(Lcom/airbnb/epoxy/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lc8/h;->k:Landroidx/lifecycle/D;

    .line 7
    .line 8
    sget-object p1, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public H(ILcom/airbnb/epoxy/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lc8/h;->k:Landroidx/lifecycle/D;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    if-eq p1, p2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    sget-object p1, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    sget-object p1, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public I(Lcom/airbnb/epoxy/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lc8/h;->k:Landroidx/lifecycle/D;

    .line 7
    .line 8
    sget-object p1, Landroidx/lifecycle/u$b;->INITIALIZED:Landroidx/lifecycle/u$b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final getLifecycle()Landroidx/lifecycle/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object v0

    .line 13
    :cond_1
    :goto_0
    iget-object p0, p0, Lc8/h;->k:Landroidx/lifecycle/D;

    .line 14
    .line 15
    return-object p0
.end method

.method public final bridge synthetic u(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/u;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc8/h;->E(Lcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic v(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/u;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc8/h;->F(Lcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic x(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/u;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lc8/h;->H(ILcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
