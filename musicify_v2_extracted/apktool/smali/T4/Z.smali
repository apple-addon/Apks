.class public final synthetic LT4/Z;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/paging/b0<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LT4/x0;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v0, LT4/w0;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1}, LT4/w0;-><init>(LT4/x0;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LT4/x0;->a:LNj/C;

    .line 17
    .line 18
    invoke-static {p0, v0, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
