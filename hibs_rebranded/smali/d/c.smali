.class public final Ld/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,94:1\n314#2,11:95\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n*L\n81#1:95,11\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,94:1\n314#2,11:95\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n*L\n81#1:95,11\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Ld/a;Lyc/l;Ljc/d;)Ljava/lang/Object;
    .locals 3
    .param p0    # Ld/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ld/a;",
            "Lyc/l<",
            "Landroid/content/Context;",
            "TR;>;",
            "Ljc/d<",
            "TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-interface {p0}, Ld/a;->peekAvailableContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, v0}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, LRc/q;

    .line 13
    .line 14
    invoke-static {p2}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-direct {v0, v1, v2}, LRc/q;-><init>(Ljc/d;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LRc/q;->F()V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ld/c$b;

    .line 26
    .line 27
    invoke-direct {v1, v0, p1}, Ld/c$b;-><init>(LRc/p;Lyc/l;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0, v1}, Ld/a;->addOnContextAvailableListener(Ld/d;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Ld/c$a;

    .line 34
    .line 35
    invoke-direct {p1, p0, v1}, Ld/c$a;-><init>(Ld/a;Ld/c$b;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, p1}, LRc/p;->M(Lyc/l;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, LRc/q;->A()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p0, p1, :cond_1

    .line 50
    .line 51
    invoke-static {p2}, Lmc/h;->c(Ljc/d;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-object p0
.end method

.method public static final b(Ld/a;Lyc/l;Ljc/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ld/a;",
            "Lyc/l<",
            "Landroid/content/Context;",
            "TR;>;",
            "Ljc/d<",
            "TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ld/a;->peekAvailableContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, v0}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LRc/q;

    .line 17
    .line 18
    invoke-static {p2}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-direct {v0, v1, v2}, LRc/q;-><init>(Ljc/d;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LRc/q;->F()V

    .line 27
    .line 28
    .line 29
    new-instance v1, Ld/c$b;

    .line 30
    .line 31
    invoke-direct {v1, v0, p1}, Ld/c$b;-><init>(LRc/p;Lyc/l;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, v1}, Ld/a;->addOnContextAvailableListener(Ld/d;)V

    .line 35
    .line 36
    .line 37
    new-instance p1, Ld/c$a;

    .line 38
    .line 39
    invoke-direct {p1, p0, v1}, Ld/c$a;-><init>(Ld/a;Ld/c$b;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v0, p1}, LRc/p;->M(Lyc/l;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lac/T0;->a:Lac/T0;

    .line 46
    .line 47
    invoke-virtual {v0}, LRc/q;->A()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p0, p1, :cond_1

    .line 56
    .line 57
    invoke-static {p2}, Lmc/h;->c(Ljc/d;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-static {v2}, Lzc/I;->e(I)V

    .line 61
    .line 62
    .line 63
    return-object p0
.end method
