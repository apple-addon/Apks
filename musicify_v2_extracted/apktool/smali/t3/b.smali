.class public final Lt3/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;
    .locals 1

    .line 1
    instance-of p3, p1, Landroidx/lifecycle/q;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    check-cast p1, Landroidx/lifecycle/q;

    .line 10
    .line 11
    invoke-interface {p1}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "store"

    .line 16
    .line 17
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "factory"

    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "extras"

    .line 26
    .line 27
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Landroidx/lifecycle/e0;

    .line 31
    .line 32
    invoke-direct {v0, p3, p1, p2}, Landroidx/lifecycle/e0;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p2, 0x0

    .line 37
    const/4 p3, 0x6

    .line 38
    invoke-static {p1, p2, p3}, Landroidx/lifecycle/e0$b;->a(Landroidx/lifecycle/g0;Landroidx/lifecycle/e0$c;I)Landroidx/lifecycle/e0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_0
    invoke-virtual {v0, p0}, Landroidx/lifecycle/e0;->b(Lvi/d;)Landroidx/lifecycle/b0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method
