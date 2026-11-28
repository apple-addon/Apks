.class public abstract LUf/M;
.super LUf/L;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/L<",
        "TE;>;"
    }
.end annotation


# virtual methods
.method public final A()LUf/E;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/E<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LUf/M$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LUf/M$a;-><init>(LUf/M;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final e(I[Ljava/lang/Object;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/L;->d()LUf/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2}, LUf/E;->e(I[Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public abstract get(I)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation
.end method

.method public final bridge synthetic iterator()Ljava/util/Iterator;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/M;->r()LUf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final r()LUf/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/z0<",
            "TE;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LUf/L;->d()LUf/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, LUf/E;->B(I)LUf/E$b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
