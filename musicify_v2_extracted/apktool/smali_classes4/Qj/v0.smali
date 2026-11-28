.class public final LQj/v0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/u0;


# virtual methods
.method public final b(LQj/x0;)LQj/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/x0<",
            "Ljava/lang/Integer;",
            ">;)",
            "LQj/g<",
            "LQj/s0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, LQj/v0$a;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, LQj/v0$a;-><init>(LQj/x0;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p1, LQj/m0;

    .line 8
    .line 9
    invoke-direct {p1, p0}, LQj/m0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SharingStarted.Lazily"

    .line 2
    .line 3
    return-object p0
.end method
