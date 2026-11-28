.class public final Lck/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lbk/c;)Lfk/L;
    .locals 2

    .line 1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 2
    .line 3
    const-string v1, "valueSerializer"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lfk/L;

    .line 9
    .line 10
    invoke-direct {v1, v0, p0}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 11
    .line 12
    .line 13
    return-object v1
.end method

.method public static final b(Lbk/c;)Lbk/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lbk/c<",
            "TT;>;)",
            "Lbk/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ldk/e;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Lfk/Y;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lfk/Y;-><init>(Lbk/c;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
