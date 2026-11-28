.class public final LTc/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,202:1\n48#2,4:203\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n51#1:203,4\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,202:1\n48#2,4:203\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n51#1:203,4\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(LRc/T;Ljc/g;ILRc/V;Lyc/l;Lyc/p;)LTc/d;
    .locals 1
    .param p0    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # LRc/V;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lyc/p;
        .annotation build Lac/b;
        .end annotation

        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/d1;
    .end annotation

    .annotation runtime Lac/k;
        level = .enum Lac/m;->a:Lac/m;
        message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "LRc/T;",
            "Ljc/g;",
            "I",
            "LRc/V;",
            "Lyc/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;",
            "Lyc/p<",
            "-",
            "LTc/D<",
            "-TE;>;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "LTc/d<",
            "TE;>;"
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
    invoke-static {p2}, LTc/f;->a(I)LTc/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p3}, LRc/V;->d()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    new-instance p2, LTc/A;

    .line 16
    .line 17
    invoke-direct {p2, p0, p1, p5}, LTc/A;-><init>(Ljc/g;LTc/d;Lyc/p;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p2, LTc/g;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-direct {p2, p0, p1, v0}, LTc/g;-><init>(Ljc/g;LTc/d;Z)V

    .line 25
    .line 26
    .line 27
    :goto_0
    if-eqz p4, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2, p4}, LRc/U0;->l1(Lyc/l;)LRc/o0;

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p2, p3, p2, p5}, LRc/a;->D1(LRc/V;Ljava/lang/Object;Lyc/p;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method

.method public static final b(LTc/F;ILRc/V;)LTc/d;
    .locals 11
    .param p0    # LTc/F;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LRc/V;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/d1;
    .end annotation

    .annotation runtime Lac/k;
        level = .enum Lac/m;->a:Lac/m;
        message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "LTc/F<",
            "+TE;>;I",
            "LRc/V;",
            ")",
            "LTc/d<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget-object v0, LRc/D0;->a:LRc/D0;

    .line 2
    .line 3
    invoke-static {}, LRc/l0;->g()LRc/N;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, LRc/U;->m(LRc/T;Ljc/g;)LRc/T;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LRc/O;->A2:LRc/O$b;

    .line 12
    .line 13
    new-instance v2, LTc/h$a;

    .line 14
    .line 15
    invoke-direct {v2, v1}, LTc/h$a;-><init>(LRc/O$b;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v2}, LRc/U;->m(LRc/T;Ljc/g;)LRc/T;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v7, LTc/h$b;

    .line 23
    .line 24
    invoke-direct {v7, p0}, LTc/h$b;-><init>(LTc/F;)V

    .line 25
    .line 26
    .line 27
    new-instance v8, LTc/h$c;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-direct {v8, p0, v0}, LTc/h$c;-><init>(LTc/F;Ljc/d;)V

    .line 31
    .line 32
    .line 33
    const/4 v9, 0x1

    .line 34
    const/4 v10, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    move v5, p1

    .line 37
    move-object v6, p2

    .line 38
    invoke-static/range {v3 .. v10}, LTc/h;->c(LRc/T;Ljc/g;ILRc/V;Lyc/l;Lyc/p;ILjava/lang/Object;)LTc/d;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public static synthetic c(LRc/T;Ljc/g;ILRc/V;Lyc/l;Lyc/p;ILjava/lang/Object;)LTc/d;
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p1, Ljc/i;->a:Ljc/i;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    const/4 v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v2, p2

    .line 16
    :goto_0
    and-int/lit8 p1, p6, 0x4

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    sget-object p3, LRc/V;->b:LRc/V;

    .line 21
    .line 22
    :cond_2
    move-object v3, p3

    .line 23
    and-int/lit8 p1, p6, 0x8

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    const/4 p4, 0x0

    .line 28
    :cond_3
    move-object v4, p4

    .line 29
    move-object v0, p0

    .line 30
    move-object v5, p5

    .line 31
    invoke-static/range {v0 .. v5}, LTc/h;->a(LRc/T;Ljc/g;ILRc/V;Lyc/l;Lyc/p;)LTc/d;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static synthetic d(LTc/F;ILRc/V;ILjava/lang/Object;)LTc/d;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    sget-object p2, LRc/V;->b:LRc/V;

    .line 11
    .line 12
    :cond_1
    invoke-static {p0, p1, p2}, LTc/h;->b(LTc/F;ILRc/V;)LTc/d;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
