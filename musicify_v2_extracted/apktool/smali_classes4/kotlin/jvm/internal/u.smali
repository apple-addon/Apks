.class public abstract Lkotlin/jvm/internal/u;
.super Lkotlin/jvm/internal/A;
.source "MusicApp"

# interfaces
.implements Lvi/m;


# virtual methods
.method public final computeReflected()Lvi/c;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/H;->f(Lkotlin/jvm/internal/u;)Lvi/m;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final bridge synthetic getGetter()Lvi/l$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/u;->getGetter()Lvi/m$a;

    move-result-object p0

    return-object p0
.end method

.method public final getGetter()Lvi/m$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/A;->getReflected()Lvi/l;

    move-result-object p0

    check-cast p0, Lvi/m;

    invoke-interface {p0}, Lvi/m;->getGetter()Lvi/m$a;

    move-result-object p0

    return-object p0
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0}, Lvi/m;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
