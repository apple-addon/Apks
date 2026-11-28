.class public LUf/e0;
.super LUf/j;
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
        "LUf/j<",
        "TK;TV2;>;"
    }
.end annotation


# instance fields
.field public final e:LUf/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/Z<",
            "TK;TV1;>;"
        }
    .end annotation
.end field

.field public final f:LUf/X;


# direct methods
.method public constructor <init>(LUf/Z;LUf/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LUf/e0;->e:LUf/Z;

    .line 8
    .line 9
    iput-object p2, p0, LUf/e0;->f:LUf/X;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final clear()V
    .locals 0

    .line 1
    iget-object p0, p0, LUf/e0;->e:LUf/Z;

    .line 2
    .line 3
    invoke-interface {p0}, LUf/Z;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV2;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUf/e0;->e:LUf/Z;

    .line 2
    .line 3
    invoke-interface {v0}, LUf/Z;->b()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LUf/e0$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LUf/e0$a;-><init>(LUf/e0;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, LUf/Y$e;

    .line 13
    .line 14
    invoke-direct {p0, v0, v1}, LUf/Y$e;-><init>(Ljava/util/Map;LUf/Y$b;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public final f()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/util/Map$Entry<",
            "TK;TV2;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LUf/j$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LUf/j$a;-><init>(LUf/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final g()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TK;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/e0;->e:LUf/Z;

    .line 2
    .line 3
    invoke-interface {p0}, LUf/Z;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public get(Ljava/lang/Object;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)",
            "Ljava/util/Collection<",
            "TV2;>;"
        }
    .end annotation

    const/4 p0, 0x0

    throw p0
.end method

.method public final h()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV2;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUf/e0;->e:LUf/Z;

    .line 2
    .line 3
    invoke-interface {v0}, LUf/Z;->a()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, LUf/e0;->f:LUf/X;

    .line 12
    .line 13
    new-instance v1, LUf/V;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LUf/V;-><init>(LUf/Y$b;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, LUf/O;

    .line 19
    .line 20
    invoke-direct {p0, v0, v1}, LUf/O;-><init>(Ljava/util/Iterator;LTf/e;)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LUf/e0;->get(Ljava/lang/Object;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/e0;->e:LUf/Z;

    .line 2
    .line 3
    invoke-interface {p0}, LUf/Z;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
