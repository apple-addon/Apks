.class public final synthetic LO/Z0;
.super Lkotlin/jvm/internal/a;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/a;",
        "Loi/p<",
        "LO1/s;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LO1/s;

    .line 2
    .line 3
    iget-wide v0, p1, LO1/s;->a:J

    .line 4
    .line 5
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    iget-object p0, p0, Lkotlin/jvm/internal/a;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, LO/a1;

    .line 10
    .line 11
    iget-object p1, p0, LO/a1;->m0:Lh1/b;

    .line 12
    .line 13
    invoke-virtual {p1}, Lh1/b;->c()LNj/G;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, LO/b1;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {p2, p0, v0, v1, v2}, LO/b1;-><init>(LO/a1;JLkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x3

    .line 24
    invoke-static {p1, v2, v2, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
