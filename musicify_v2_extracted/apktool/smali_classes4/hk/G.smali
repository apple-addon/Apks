.class public final Lhk/G;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgk/r;Lbk/c;LHi/K;)Ljava/lang/Object;
    .locals 7

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializer"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lhk/l;->c:Lhk/l;

    .line 12
    .line 13
    const/16 v1, 0x4000

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lhk/k;->b(I)[C

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p0, p2, v0}, LR6/b;->c(Lgk/r;LHi/K;[C)Lhk/T;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    :try_start_0
    new-instance v1, Lhk/U;

    .line 24
    .line 25
    sget-object v3, Lhk/a0;->OBJ:Lhk/a0;

    .line 26
    .line 27
    invoke-interface {p1}, Lbk/b;->getDescriptor()Ldk/e;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const/4 v6, 0x0

    .line 32
    move-object v2, p0

    .line 33
    invoke-direct/range {v1 .. v6}, Lhk/U;-><init>(Lgk/c;Lhk/a0;Lhk/a;Ldk/e;Lhk/U$a;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1}, Lhk/U;->a0(Lbk/b;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v4}, Lhk/a;->p()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4}, Lhk/T;->F()V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    move-object p0, v0

    .line 49
    invoke-virtual {v4}, Lhk/T;->F()V

    .line 50
    .line 51
    .line 52
    throw p0
.end method

.method public static final b(Lgk/c;Lhk/H;Lbk/c;Ljava/lang/Object;)V
    .locals 4

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lhk/V;

    .line 12
    .line 13
    sget-object v1, Lhk/a0;->OBJ:Lhk/a0;

    .line 14
    .line 15
    invoke-static {}, Lhk/a0;->a()Lhi/a;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    new-array v2, v2, [Lgk/p;

    .line 24
    .line 25
    const-string v3, "mode"

    .line 26
    .line 27
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v3, p0, Lgk/c;->a:Lgk/i;

    .line 31
    .line 32
    iget-boolean v3, v3, Lgk/i;->d:Z

    .line 33
    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    new-instance v3, Lhk/r;

    .line 37
    .line 38
    invoke-direct {v3, p1, p0}, Lhk/r;-><init>(Lhk/H;Lgk/c;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v3, Lhk/o;

    .line 43
    .line 44
    invoke-direct {v3, p1}, Lhk/o;-><init>(Lhk/H;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-direct {v0, v3, p0, v1, v2}, Lhk/V;-><init>(Lhk/o;Lgk/c;Lhk/a0;[Lgk/p;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, p2, p3}, Lhk/V;->P(Lbk/j;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
