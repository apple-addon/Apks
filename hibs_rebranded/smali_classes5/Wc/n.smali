.class public final synthetic LWc/n;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/i<",
            "*>;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    sget-object v0, LXc/t;->a:LXc/t;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 15
    .line 16
    return-object p0
.end method

.method public static final synthetic b(LWc/i;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Lac/k;
        level = .enum Lac/m;->c:Lac/m;
        message = "Backwards compatibility with JS and K/N"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/p<",
            "-TT;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LWc/n$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LWc/n$a;-><init>(Lyc/p;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-ne p0, p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 18
    .line 19
    return-object p0
.end method

.method public static final synthetic c(LWc/i;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Lac/k;
        level = .enum Lac/m;->c:Lac/m;
        message = "Backwards compatibility with JS and K/N"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/p<",
            "-TT;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LWc/n$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LWc/n$a;-><init>(Lyc/p;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-static {p1}, Lzc/I;->e(I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, v0, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    invoke-static {p0}, Lzc/I;->e(I)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 18
    .line 19
    return-object p0
.end method

.method public static final d(LWc/i;Lyc/q;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/q<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    new-instance v0, LWc/n$b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LWc/n$b;-><init>(Lyc/q;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-ne p0, p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 18
    .line 19
    return-object p0
.end method

.method public static final e(LWc/i;Lyc/q;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/q<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LWc/n$b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LWc/n$b;-><init>(Lyc/q;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-static {p1}, Lzc/I;->e(I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, v0, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    invoke-static {p0}, Lzc/I;->e(I)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 18
    .line 19
    return-object p0
.end method

.method public static final f(LWc/i;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 2
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/p<",
            "-TT;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {p0, p1}, LWc/k;->X0(LWc/i;Lyc/p;)LWc/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    const/4 v0, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p0, v1, p1, v0, p1}, LWc/k;->q(LWc/i;ILTc/i;ILjava/lang/Object;)LWc/i;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0, p2}, LWc/k;->x(LWc/i;Ljc/d;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-ne p0, p1, :cond_0

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 24
    .line 25
    return-object p0
.end method

.method public static final g(LWc/j;LWc/i;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p0    # LWc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/j<",
            "-TT;>;",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {p0}, LWc/k;->o0(LWc/j;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-ne p0, p1, :cond_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 16
    .line 17
    return-object p0
.end method

.method public static final h(LWc/i;LRc/T;)LRc/M0;
    .locals 6
    .param p0    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LWc/i<",
            "+TT;>;",
            "LRc/T;",
            ")",
            "LRc/M0;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v3, LWc/n$c;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p0, v0}, LWc/n$c;-><init>(LWc/i;Ljc/d;)V

    .line 5
    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p1

    .line 12
    invoke-static/range {v0 .. v5}, LRc/i;->e(LRc/T;Ljc/g;LRc/V;Lyc/p;ILjava/lang/Object;)LRc/M0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
