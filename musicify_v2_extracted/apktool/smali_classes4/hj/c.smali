.class public final Lhj/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lhj/b;


# instance fields
.field public final a:Luj/d0;

.field public b:Lvj/m;


# direct methods
.method public constructor <init>(Luj/d0;)V
    .locals 1

    .line 1
    const-string v0, "projection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lhj/c;->a:Luj/d0;

    .line 10
    .line 11
    invoke-interface {p1}, Luj/d0;->c()Luj/p0;

    .line 12
    .line 13
    .line 14
    sget-object p0, Luj/p0;->INVARIANT:Luj/p0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final b()Ljava/util/Collection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lhj/c;->a:Luj/d0;

    .line 2
    .line 3
    invoke-interface {v0}, Luj/d0;->c()Luj/p0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Luj/d0;->getType()Luj/z;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lhj/c;->j()LBi/m;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, LBi/m;->p()Luj/H;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/util/Collection;

    .line 32
    .line 33
    return-object p0
.end method

.method public final c()Luj/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lhj/c;->a:Luj/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge synthetic d()LEi/h;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getParameters()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()LBi/m;
    .locals 1

    .line 1
    iget-object p0, p0, Lhj/c;->a:Luj/d0;

    .line 2
    .line 3
    invoke-interface {p0}, Luj/d0;->getType()Luj/z;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Luj/Y;->j()LBi/m;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "getBuiltIns(...)"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "CapturedTypeConstructor("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lhj/c;->a:Luj/d0;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
