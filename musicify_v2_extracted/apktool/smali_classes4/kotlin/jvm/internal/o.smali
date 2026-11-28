.class public abstract Lkotlin/jvm/internal/o;
.super Lkotlin/jvm/internal/s;
.source "MusicApp"

# interfaces
.implements Lvi/i;


# virtual methods
.method public final computeReflected()Lvi/c;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/H;->d(Lkotlin/jvm/internal/o;)Lvi/i;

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
    invoke-virtual {p0}, Lkotlin/jvm/internal/o;->e()Lvi/i$a;

    move-result-object p0

    return-object p0
.end method

.method public final e()Lvi/i$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/A;->getReflected()Lvi/l;

    move-result-object p0

    check-cast p0, Lvi/i;

    invoke-interface {p0}, Lvi/i;->e()Lvi/i$a;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic getGetter()Lvi/l$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/o;->getGetter()Lvi/m$a;

    move-result-object p0

    return-object p0
.end method

.method public final getGetter()Lvi/m$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/A;->getReflected()Lvi/l;

    move-result-object p0

    check-cast p0, Lvi/i;

    invoke-interface {p0}, Lvi/m;->getGetter()Lvi/m$a;

    move-result-object p0

    return-object p0
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p0, Lx0/v0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx0/v0;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
