.class public final LUf/B$a;
.super LUf/G$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LUf/G$a<",
        "TK;TV;>;"
    }
.end annotation


# virtual methods
.method public final b()LUf/G;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Not supported for bimaps"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final bridge synthetic c()LUf/G;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/B$a;->g()LUf/k0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final e(Ljava/lang/Iterable;)LUf/G$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, LUf/G$a;->e(Ljava/lang/Iterable;)LUf/G$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final f(Ljava/util/Map;)LUf/G$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, LUf/G$a;->f(Ljava/util/Map;)LUf/G$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final g()LUf/k0;
    .locals 2

    .line 1
    iget v0, p0, LUf/G$a;->b:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LUf/k0;->j:LUf/k0;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, LUf/k0;

    .line 9
    .line 10
    iget-object v1, p0, LUf/G$a;->a:[Ljava/lang/Object;

    .line 11
    .line 12
    iget p0, p0, LUf/G$a;->b:I

    .line 13
    .line 14
    invoke-direct {v0, p0, v1}, LUf/k0;-><init>(I[Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final h(Lz3/N;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 2
    .line 3
    .line 4
    return-void
.end method
