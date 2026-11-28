.class public final Landroidx/lifecycle/k0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLOj/e;Loi/a;Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p5}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p5

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p5}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p5, Landroidx/lifecycle/j0;

    .line 15
    .line 16
    invoke-direct {p5, p1, p0, v0, p4}, Landroidx/lifecycle/j0;-><init>(Landroidx/lifecycle/u$b;Landroidx/lifecycle/u;LNj/l;Loi/a;)V

    .line 17
    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    sget-object p1, Lei/f;->a:Lei/f;

    .line 22
    .line 23
    new-instance p2, Landroidx/lifecycle/h0;

    .line 24
    .line 25
    invoke-direct {p2, p0, p5}, Landroidx/lifecycle/h0;-><init>(Landroidx/lifecycle/u;Landroidx/lifecycle/j0;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3, p1, p2}, LNj/C;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0, p5}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    new-instance p1, Landroidx/lifecycle/i0;

    .line 36
    .line 37
    invoke-direct {p1, p3, p0, p5}, Landroidx/lifecycle/i0;-><init>(LOj/e;Landroidx/lifecycle/u;Landroidx/lifecycle/j0;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p1}, LNj/l;->u(Loi/l;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 48
    .line 49
    return-object p0
.end method
