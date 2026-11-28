.class public final LQ/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ/k;


# instance fields
.field public final a:LQj/o0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LPj/a;->DROP_OLDEST:LPj/a;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/16 v2, 0x10

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-static {v1, v2, v0, v3}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, LQ/l;->a:LQj/o0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(LQ/j;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LQ/l;->a:LQj/o0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LQ/l;->a:LQj/o0;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 8
    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method

.method public final c()LQj/o0;
    .locals 0

    .line 1
    iget-object p0, p0, LQ/l;->a:LQj/o0;

    .line 2
    .line 3
    return-object p0
.end method
