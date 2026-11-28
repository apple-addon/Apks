.class public abstract LUf/B;
.super LUf/G;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUf/B$b;,
        LUf/B$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LUf/G<",
        "TK;TV;>;"
    }
.end annotation


# virtual methods
.method public final f()LUf/C;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    const-string v0, "should never be called"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final i()LUf/C;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/B;->j()LUf/k0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LUf/G;->h()LUf/L;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public abstract j()LUf/k0;
.end method

.method public final values()Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/B;->j()LUf/k0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LUf/G;->h()LUf/L;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public writeReplace()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LUf/B$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LUf/G$b;-><init>(LUf/G;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
