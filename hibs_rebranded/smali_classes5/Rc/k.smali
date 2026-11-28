.class public final synthetic LRc/k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBuilders.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,270:1\n95#2,5:271\n*S KotlinDebug\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n*L\n166#1:271,5\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nBuilders.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,270:1\n95#2,5:271\n*S KotlinDebug\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n*L\n166#1:271,5\n*E\n"
    }
.end annotation


# static fields
.field public static final a:I = 0x0

.field public static final b:I = 0x1

.field public static final c:I = 0x2


# direct methods
.method public static final a(LRc/T;Ljc/g;LRc/V;Lyc/p;)LRc/b0;
    .locals 1
    .param p0    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LRc/V;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LRc/T;",
            "Ljc/g;",
            "LRc/V;",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "LRc/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0, p1}, LRc/M;->d(LRc/T;Ljc/g;)Ljc/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p2}, LRc/V;->d()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, LRc/W0;

    .line 12
    .line 13
    invoke-direct {p1, p0, p3}, LRc/W0;-><init>(Ljc/g;Lyc/p;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p1, LRc/c0;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p1, p0, v0}, LRc/c0;-><init>(Ljc/g;Z)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {p1, p2, p1, p3}, LRc/a;->D1(LRc/V;Ljava/lang/Object;Lyc/p;)V

    .line 24
    .line 25
    .line 26
    return-object p1
.end method

.method public static synthetic b(LRc/T;Ljc/g;LRc/V;Lyc/p;ILjava/lang/Object;)LRc/b0;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Ljc/i;->a:Ljc/i;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    sget-object p2, LRc/V;->a:LRc/V;

    .line 12
    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3}, LRc/i;->a(LRc/T;Ljc/g;LRc/V;Lyc/p;)LRc/b0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final c(LRc/N;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p0    # LRc/N;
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
            "LRc/N;",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, LRc/i;->h(Ljc/g;Lyc/p;Ljc/d;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final d(LRc/N;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LRc/N;",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 3
    .line 4
    .line 5
    invoke-static {p0, p1, p2}, LRc/i;->h(Ljc/g;Lyc/p;Ljc/d;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lzc/I;->e(I)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public static final e(LRc/T;Ljc/g;LRc/V;Lyc/p;)LRc/M0;
    .locals 1
    .param p0    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LRc/V;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/T;",
            "Ljc/g;",
            "LRc/V;",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "LRc/M0;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0, p1}, LRc/M;->d(LRc/T;Ljc/g;)Ljc/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p2}, LRc/V;->d()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, LRc/X0;

    .line 12
    .line 13
    invoke-direct {p1, p0, p3}, LRc/X0;-><init>(Ljc/g;Lyc/p;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p1, LRc/k1;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p1, p0, v0}, LRc/k1;-><init>(Ljc/g;Z)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {p1, p2, p1, p3}, LRc/a;->D1(LRc/V;Ljava/lang/Object;Lyc/p;)V

    .line 24
    .line 25
    .line 26
    return-object p1
.end method

.method public static synthetic f(LRc/T;Ljc/g;LRc/V;Lyc/p;ILjava/lang/Object;)LRc/M0;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Ljc/i;->a:Ljc/i;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    sget-object p2, LRc/V;->a:LRc/V;

    .line 12
    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3}, LRc/i;->d(LRc/T;Ljc/g;LRc/V;Lyc/p;)LRc/M0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final g(Ljc/g;Lyc/p;Ljc/d;)Ljava/lang/Object;
    .locals 8
    .param p0    # Ljc/g;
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
            "Ljc/g;",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-interface {p2}, Ljc/d;->getContext()Ljc/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0}, LRc/M;->e(Ljc/g;Ljc/g;)Ljc/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, LRc/Q0;->A(Ljc/g;)V

    .line 10
    .line 11
    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    new-instance v0, LZc/Q;

    .line 15
    .line 16
    invoke-direct {v0, p0, p2}, LZc/Q;-><init>(Ljc/g;Ljc/d;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v0, p1}, Lad/b;->e(LZc/Q;Ljava/lang/Object;Lyc/p;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v1, Ljc/e;->wa:Ljc/e$b;

    .line 25
    .line 26
    invoke-interface {p0, v1}, Ljc/g;->g(Ljc/g$c;)Ljc/g$b;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v0, v1}, Ljc/g;->g(Ljc/g$c;)Ljc/g$b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v2, v0}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    new-instance v0, LRc/y1;

    .line 41
    .line 42
    invoke-direct {v0, p0, p2}, LRc/y1;-><init>(Ljc/g;Ljc/d;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, LRc/a;->getContext()Ljc/g;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-static {p0, v1}, LZc/b0;->c(Ljc/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :try_start_0
    invoke-static {v0, v0, p1}, Lad/b;->e(LZc/Q;Ljava/lang/Object;Lyc/p;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    invoke-static {p0, v1}, LZc/b0;->a(Ljc/g;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object p0, p1

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    invoke-static {p0, v1}, LZc/b0;->a(Ljc/g;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_1
    new-instance v0, LRc/h0;

    .line 69
    .line 70
    invoke-direct {v0, p0, p2}, LRc/h0;-><init>(Ljc/g;Ljc/d;)V

    .line 71
    .line 72
    .line 73
    const/4 v6, 0x4

    .line 74
    const/4 v7, 0x0

    .line 75
    const/4 v5, 0x0

    .line 76
    move-object v2, p1

    .line 77
    move-object v3, v0

    .line 78
    move-object v4, v0

    .line 79
    invoke-static/range {v2 .. v7}, Lad/a;->f(Lyc/p;Ljava/lang/Object;Ljc/d;Lyc/l;ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, LRc/h0;->E1()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    :goto_0
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-ne p0, p1, :cond_2

    .line 91
    .line 92
    invoke-static {p2}, Lmc/h;->c(Ljc/d;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    return-object p0
.end method
