.class public final LRj/n;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, LRj/n$a;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, LRj/n$a;-><init>(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LRj/p;

    .line 12
    .line 13
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-direct {p0, p1, p2}, LUj/u;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    invoke-static {p0, p1, p0, v0}, LH1/a;->l(LUj/u;ZLUj/u;Loi/p;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 26
    .line 27
    if-ne p0, p1, :cond_0

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
