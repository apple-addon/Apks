.class public final Landroidx/lifecycle/Y;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lxc/h;
    name = "Transformations"
.end annotation


# direct methods
.method public static final a(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;
    .locals 3
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;)",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;"
        }
    .end annotation

    .annotation build Lf/L;
    .end annotation

    .annotation build Lf/j;
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/h;
        name = "distinctUntilChanged"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroidx/lifecycle/E;

    .line 7
    .line 8
    invoke-direct {v0}, Landroidx/lifecycle/E;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lzc/l0$a;

    .line 12
    .line 13
    invoke-direct {v1}, Lzc/l0$a;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    iput-boolean v2, v1, Lzc/l0$a;->a:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->j()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->f()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v2}, Landroidx/lifecycle/G;->r(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    iput-boolean v2, v1, Lzc/l0$a;->a:Z

    .line 34
    .line 35
    :cond_0
    new-instance v2, Landroidx/lifecycle/Y$a;

    .line 36
    .line 37
    invoke-direct {v2, v0, v1}, Landroidx/lifecycle/Y$a;-><init>(Landroidx/lifecycle/E;Lzc/l0$a;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Landroidx/lifecycle/Y$d;

    .line 41
    .line 42
    invoke-direct {v1, v2}, Landroidx/lifecycle/Y$d;-><init>(Lyc/l;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p0, v1}, Landroidx/lifecycle/E;->s(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/H;)V

    .line 46
    .line 47
    .line 48
    return-object v0
.end method

.method public static final synthetic b(Landroidx/lifecycle/LiveData;Lp/a;)Landroidx/lifecycle/LiveData;
    .locals 2
    .annotation runtime Lac/k;
        level = .enum Lac/m;->c:Lac/m;
        message = "Use kotlin functions, instead of outdated arch core Functions"
    .end annotation

    .annotation build Lf/L;
    .end annotation

    .annotation build Lf/j;
    .end annotation

    .annotation build Lxc/h;
        name = "map"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mapFunction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroidx/lifecycle/E;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/lifecycle/E;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Landroidx/lifecycle/Y$c;

    .line 17
    .line 18
    invoke-direct {v1, v0, p1}, Landroidx/lifecycle/Y$c;-><init>(Landroidx/lifecycle/E;Lp/a;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Landroidx/lifecycle/Y$d;

    .line 22
    .line 23
    invoke-direct {p1, v1}, Landroidx/lifecycle/Y$d;-><init>(Lyc/l;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/E;->s(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/H;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public static final c(Landroidx/lifecycle/LiveData;Lyc/l;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;",
            "Lyc/l<",
            "TX;TY;>;)",
            "Landroidx/lifecycle/LiveData<",
            "TY;>;"
        }
    .end annotation

    .annotation build Lf/L;
    .end annotation

    .annotation build Lf/j;
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/h;
        name = "map"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "transform"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroidx/lifecycle/E;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/lifecycle/E;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Landroidx/lifecycle/Y$b;

    .line 17
    .line 18
    invoke-direct {v1, v0, p1}, Landroidx/lifecycle/Y$b;-><init>(Landroidx/lifecycle/E;Lyc/l;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Landroidx/lifecycle/Y$d;

    .line 22
    .line 23
    invoke-direct {p1, v1}, Landroidx/lifecycle/Y$d;-><init>(Lyc/l;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/E;->s(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/H;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public static final synthetic d(Landroidx/lifecycle/LiveData;Lp/a;)Landroidx/lifecycle/LiveData;
    .locals 2
    .annotation runtime Lac/k;
        level = .enum Lac/m;->c:Lac/m;
        message = "Use kotlin functions, instead of outdated arch core Functions"
    .end annotation

    .annotation build Lf/L;
    .end annotation

    .annotation build Lf/j;
    .end annotation

    .annotation build Lxc/h;
        name = "switchMap"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "switchMapFunction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroidx/lifecycle/E;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/lifecycle/E;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Landroidx/lifecycle/Y$f;

    .line 17
    .line 18
    invoke-direct {v1, p1, v0}, Landroidx/lifecycle/Y$f;-><init>(Lp/a;Landroidx/lifecycle/E;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0, v1}, Landroidx/lifecycle/E;->s(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/H;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public static final e(Landroidx/lifecycle/LiveData;Lyc/l;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;",
            "Lyc/l<",
            "TX;",
            "Landroidx/lifecycle/LiveData<",
            "TY;>;>;)",
            "Landroidx/lifecycle/LiveData<",
            "TY;>;"
        }
    .end annotation

    .annotation build Lf/L;
    .end annotation

    .annotation build Lf/j;
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/h;
        name = "switchMap"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "transform"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroidx/lifecycle/E;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/lifecycle/E;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Landroidx/lifecycle/Y$e;

    .line 17
    .line 18
    invoke-direct {v1, p1, v0}, Landroidx/lifecycle/Y$e;-><init>(Lyc/l;Landroidx/lifecycle/E;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0, v1}, Landroidx/lifecycle/E;->s(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/H;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
