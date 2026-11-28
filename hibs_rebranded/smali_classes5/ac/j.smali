.class public final Lac/j;
.super Lac/i;
.source "SourceFile"

# interfaces
.implements Ljc/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lac/i<",
        "TT;TR;>;",
        "Ljc/d<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public a:Lyc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/q<",
            "-",
            "Lac/i<",
            "**>;",
            "Ljava/lang/Object;",
            "-",
            "Ljc/d<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public b:Ljava/lang/Object;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public c:Ljc/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljc/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public d:Ljava/lang/Object;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyc/q;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lyc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/q<",
            "-",
            "Lac/i<",
            "TT;TR;>;-TT;-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Lac/i;-><init>(Lzc/w;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lac/j;->a:Lyc/q;

    .line 11
    .line 12
    iput-object p2, p0, Lac/j;->b:Ljava/lang/Object;

    .line 13
    .line 14
    const-string p1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>"

    .line 15
    .line 16
    invoke-static {p0, p1}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object p0, p0, Lac/j;->c:Ljc/d;

    .line 20
    .line 21
    invoke-static {}, Lac/h;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lac/j;->d:Ljava/lang/Object;

    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic e(Lac/j;Ljc/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lac/j;->c:Ljc/d;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic f(Lac/j;Lyc/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lac/j;->a:Lyc/q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic g(Lac/j;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lac/j;->d:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public a(Lac/g;Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lac/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Lac/g<",
            "TU;TS;>;TU;",
            "Ljc/d<",
            "-TS;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lac/g;->a()Lyc/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<kotlin.DeepRecursiveScope<*, *>, kotlin.Any?, kotlin.Any?>{ kotlin.DeepRecursiveKt.DeepRecursiveFunctionBlock }"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lac/j;->a:Lyc/q;

    .line 11
    .line 12
    const-string v1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>"

    .line 13
    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lac/j;->a:Lyc/q;

    .line 17
    .line 18
    invoke-static {p3, v1}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0, p3}, Lac/j;->h(Lyc/q;Ljc/d;)Ljc/d;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lac/j;->c:Ljc/d;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {p3, v1}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object p3, p0, Lac/j;->c:Ljc/d;

    .line 32
    .line 33
    :goto_0
    iput-object p2, p0, Lac/j;->b:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-ne p1, p2, :cond_1

    .line 44
    .line 45
    invoke-static {p3}, Lmc/h;->c(Ljc/d;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-object p1
.end method

.method public b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljc/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    const-string v0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lac/j;->c:Ljc/d;

    .line 7
    .line 8
    iput-object p1, p0, Lac/j;->b:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-ne p1, v0, :cond_0

    .line 19
    .line 20
    invoke-static {p2}, Lmc/h;->c(Ljc/d;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-object p1
.end method

.method public getContext()Ljc/g;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget-object v0, Ljc/i;->a:Ljc/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Lyc/q;Ljc/d;)Ljc/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/q<",
            "-",
            "Lac/i<",
            "**>;",
            "Ljava/lang/Object;",
            "-",
            "Ljc/d<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljc/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ljc/i;->a:Ljc/i;

    .line 2
    .line 3
    new-instance v1, Lac/j$a;

    .line 4
    .line 5
    invoke-direct {v1, v0, p0, p1, p2}, Lac/j$a;-><init>(Ljc/g;Lac/j;Lyc/q;Ljc/d;)V

    .line 6
    .line 7
    .line 8
    return-object v1
.end method

.method public final i()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TR;"
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lac/j;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lac/j;->c:Ljc/d;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    invoke-static {v0}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_1
    invoke-static {}, Lac/h;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v2, v0}, Lac/e0;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    :try_start_0
    iget-object v0, p0, Lac/j;->a:Lyc/q;

    .line 22
    .line 23
    iget-object v2, p0, Lac/j;->b:Ljava/lang/Object;

    .line 24
    .line 25
    const-string v3, "null cannot be cast to non-null type kotlin.Function3<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn, P of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn>, kotlin.Any?>"

    .line 26
    .line 27
    invoke-static {v0, v3}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x3

    .line 31
    invoke-static {v0, v3}, Lzc/v0;->q(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lyc/q;

    .line 36
    .line 37
    invoke-interface {v0, p0, v2, v1}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eq v0, v2, :cond_0

    .line 46
    .line 47
    sget-object v2, Lac/e0;->b:Lac/e0$a;

    .line 48
    .line 49
    invoke-static {v0}, Lac/e0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v1, v0}, Ljc/d;->resumeWith(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    sget-object v2, Lac/e0;->b:Lac/e0$a;

    .line 59
    .line 60
    invoke-static {v0}, Lac/f0;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, Lac/e0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v1, v0}, Ljc/d;->resumeWith(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    invoke-static {}, Lac/h;->a()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    iput-object v2, p0, Lac/j;->d:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-interface {v1, v0}, Ljc/d;->resumeWith(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lac/j;->c:Ljc/d;

    .line 3
    .line 4
    iput-object p1, p0, Lac/j;->d:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method
