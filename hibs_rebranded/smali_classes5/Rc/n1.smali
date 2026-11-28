.class public final LRc/n1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LRc/M0;)LRc/B;
    .locals 1
    .param p0    # LRc/M0;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LRc/m1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LRc/m1;-><init>(LRc/M0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final synthetic b(LRc/M0;)LRc/M0;
    .locals 0
    .annotation runtime Lac/k;
        level = .enum Lac/m;->c:Lac/m;
        message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
    .end annotation

    .annotation build Lxc/h;
        name = "SupervisorJob"
    .end annotation

    .line 1
    invoke-static {p0}, LRc/n1;->a(LRc/M0;)LRc/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(LRc/M0;ILjava/lang/Object;)LRc/B;
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    invoke-static {p0}, LRc/n1;->a(LRc/M0;)LRc/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic d(LRc/M0;ILjava/lang/Object;)LRc/M0;
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    invoke-static {p0}, LRc/n1;->b(LRc/M0;)LRc/M0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final e(Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 2
    .param p0    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    new-instance v0, LRc/l1;

    .line 2
    .line 3
    invoke-interface {p1}, Ljc/d;->getContext()Ljc/g;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, LRc/l1;-><init>(Ljc/g;Ljc/d;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v0, p0}, Lad/b;->e(LZc/Q;Ljava/lang/Object;Lyc/p;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lmc/h;->c(Ljc/d;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-object p0
.end method
