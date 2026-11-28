.class public final Lw1/r;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lw1/q;Lw1/K;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lw1/q;",
            "Lw1/K<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lw1/q;->a:LF/K;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lw1/r$a;->a:Lw1/r$a;

    .line 10
    .line 11
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :cond_0
    return-object p0
.end method
