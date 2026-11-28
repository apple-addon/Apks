.class public abstract Lkotlin/jvm/internal/q;
.super Lkotlin/jvm/internal/s;
.source "MusicApp"

# interfaces
.implements Lvi/j;


# virtual methods
.method public final computeReflected()Lvi/c;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/H;->e(Lkotlin/jvm/internal/q;)Lvi/j;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final bridge synthetic e()Lvi/h$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/q;->e()Lvi/j$a;

    move-result-object p0

    return-object p0
.end method

.method public final e()Lvi/j$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/A;->getReflected()Lvi/l;

    move-result-object p0

    check-cast p0, Lvi/j;

    invoke-interface {p0}, Lvi/j;->e()Lvi/j$a;

    move-result-object p0

    return-object p0
.end method

.method public final getDelegate(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/A;->getReflected()Lvi/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lvi/j;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lvi/n;->getDelegate(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final bridge synthetic getGetter()Lvi/l$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/q;->getGetter()Lvi/n$a;

    move-result-object p0

    return-object p0
.end method

.method public final getGetter()Lvi/n$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/A;->getReflected()Lvi/l;

    move-result-object p0

    check-cast p0, Lvi/j;

    invoke-interface {p0}, Lvi/n;->getGetter()Lvi/n$a;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p0, Lkotlin/jvm/internal/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lkotlin/jvm/internal/r;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
