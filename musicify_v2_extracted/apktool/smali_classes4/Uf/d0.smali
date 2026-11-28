.class public final LUf/d0;
.super LUf/e0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V1:",
        "Ljava/lang/Object;",
        "V2:",
        "Ljava/lang/Object;",
        ">",
        "LUf/e0<",
        "TK;TV1;TV2;>;"
    }
.end annotation


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/util/Collection;
    .locals 2

    .line 1
    iget-object v0, p0, LUf/e0;->e:LUf/Z;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LUf/Z;->get(Ljava/lang/Object;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    iget-object p0, p0, LUf/e0;->f:LUf/X;

    .line 10
    .line 11
    new-instance v1, LUf/T;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, LUf/T;-><init>(LUf/X;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0}, LUf/S;->a(LTf/e;Ljava/util/List;)Ljava/util/AbstractList;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
