.class public abstract Lkotlin/jvm/internal/y;
.super Lkotlin/jvm/internal/A;
.source "MusicApp"

# interfaces
.implements Lvi/o;


# virtual methods
.method public final computeReflected()Lvi/c;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/H;->h(Lkotlin/jvm/internal/y;)Lvi/o;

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
    invoke-virtual {p0}, Lkotlin/jvm/internal/y;->getGetter()Lvi/o$a;

    move-result-object p0

    return-object p0
.end method

.method public final getGetter()Lvi/o$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/A;->getReflected()Lvi/l;

    move-result-object p0

    check-cast p0, Lvi/o;

    invoke-interface {p0}, Lvi/o;->getGetter()Lvi/o$a;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p0, Lkotlin/jvm/internal/z;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkotlin/jvm/internal/y;->getGetter()Lvi/o$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0, p1}, Lvi/c;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
