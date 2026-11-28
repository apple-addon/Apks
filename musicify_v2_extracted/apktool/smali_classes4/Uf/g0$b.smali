.class public abstract LUf/g0$b;
.super LUf/v0$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/v0$c<",
        "TE;>;"
    }
.end annotation


# virtual methods
.method public final clear()V
    .locals 0

    .line 1
    check-cast p0, LUf/k$a;

    .line 2
    .line 3
    iget-object p0, p0, LUf/k$a;->a:LUf/k;

    .line 4
    .line 5
    check-cast p0, LUf/h;

    .line 6
    .line 7
    invoke-virtual {p0}, LUf/h;->clear()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p0, LUf/k$a;

    .line 2
    .line 3
    iget-object p0, p0, LUf/k$a;->a:LUf/k;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LUf/k;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final containsAll(Ljava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    check-cast p0, LUf/k$a;

    .line 2
    .line 3
    iget-object p0, p0, LUf/k$a;->a:LUf/k;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Ljava/util/Collection;->containsAll(Ljava/util/Collection;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    check-cast p0, LUf/k$a;

    .line 2
    .line 3
    iget-object p0, p0, LUf/k$a;->a:LUf/k;

    .line 4
    .line 5
    invoke-virtual {p0}, LUf/k;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p0, LUf/k$a;

    .line 2
    .line 3
    const v0, 0x7fffffff

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LUf/k$a;->a:LUf/k;

    .line 7
    .line 8
    check-cast p0, LUf/h;

    .line 9
    .line 10
    invoke-virtual {p0, v0, p1}, LUf/h;->f(ILjava/lang/Object;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-lez p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final size()I
    .locals 0

    .line 1
    check-cast p0, LUf/k$a;

    .line 2
    .line 3
    iget-object p0, p0, LUf/k$a;->a:LUf/k;

    .line 4
    .line 5
    invoke-virtual {p0}, LUf/k;->entrySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUf/k$b;

    .line 10
    .line 11
    invoke-virtual {p0}, LUf/k$b;->size()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method
