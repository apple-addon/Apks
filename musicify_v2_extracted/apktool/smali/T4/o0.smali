.class public final LT4/o0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/p;)LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/p<",
            "-",
            "LT4/p0<",
            "TT;>;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "LQj/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LT4/o0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LT4/o0$a;-><init>(Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LQj/m0;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LQj/m0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, -0x2

    .line 13
    invoke-static {p0, v0}, Lcom/apple/android/music/library3/Q0;->g(LQj/g;I)LQj/g;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
