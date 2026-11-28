.class public final LCk/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LCk/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LCk/m<",
        "LU/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU/w;


# direct methods
.method public constructor <init>(LU/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/p0;->a:LU/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LO/D0;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/p0;->a:LU/w;

    .line 2
    .line 3
    invoke-interface {p0}, LU/w;->a()LO/D0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LCk/p0;->a:LU/w;

    .line 2
    .line 3
    invoke-interface {p0}, LU/w;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-object p0, p0, LCk/p0;->a:LU/w;

    .line 2
    .line 3
    invoke-interface {p0}, LU/w;->c()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, LCk/p0;->a:LU/w;

    .line 2
    .line 3
    invoke-interface {p0}, LU/w;->d()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final h()Ljava/util/ArrayList;
    .locals 5

    .line 1
    iget-object p0, p0, LCk/p0;->a:LU/w;

    .line 2
    .line 3
    invoke-interface {p0}, LU/w;->h()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/16 v2, 0xa

    .line 12
    .line 13
    invoke-static {v0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, LU/l;

    .line 35
    .line 36
    invoke-interface {p0}, LU/w;->a()LO/D0;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-instance v4, LCk/o0;

    .line 41
    .line 42
    invoke-direct {v4, v2, v3}, LCk/o0;-><init>(LU/l;LO/D0;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    return-object v1
.end method

.method public final i(LCk/a;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCk/a;",
            ")",
            "Ljava/util/List<",
            "LCk/l<",
            "LU/l;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-string v0, "padding"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LCk/p0;->a()LO/D0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, LCk/p0;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v0, p1, v1}, LCk/b$a;->a(LO/D0;LCk/a;Z)LCk/b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p0, p1}, LCk/m$a;->a(LCk/m;LCk/b;)Ljava/util/ArrayList;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final j(LCk/b;)LCk/s0;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LCk/m$a;->c(LCk/m;LCk/b;)LCk/s0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final k()I
    .locals 0

    .line 1
    invoke-static {p0}, LCk/m$a;->b(LCk/m;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final l(LCk/a;)LCk/s0;
    .locals 2

    .line 1
    const-string v0, "padding"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LCk/p0;->a()LO/D0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, LCk/p0;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v0, p1, v1}, LCk/b$a;->a(LO/D0;LCk/a;Z)LCk/b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, LCk/p0;->j(LCk/b;)LCk/s0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
