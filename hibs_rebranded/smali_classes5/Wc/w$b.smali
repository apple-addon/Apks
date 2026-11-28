.class public final LWc/w$b;
.super Lmc/o;
.source "SourceFile"

# interfaces
.implements Lyc/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/w;->b(LWc/i;Lyc/p;)LWc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/o;",
        "Lyc/q<",
        "LWc/j<",
        "-TR;>;TT;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n*L\n1#1,218:1\n*E\n"
.end annotation

.annotation runtime Lmc/f;
    c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1"
    f = "Merge.kt"
    i = {}
    l = {
        0xc1,
        0xc1
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n*L\n1#1,218:1\n*E\n"
    }
.end annotation


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lyc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/p<",
            "TT;",
            "Ljc/d<",
            "-",
            "LWc/i<",
            "+TR;>;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyc/p;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/p<",
            "-TT;-",
            "Ljc/d<",
            "-",
            "LWc/i<",
            "+TR;>;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "LWc/w$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWc/w$b;->e:Lyc/p;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lmc/o;-><init>(ILjc/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LWc/j;

    .line 2
    .line 3
    check-cast p3, Ljc/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, LWc/w$b;->p(LWc/j;Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LWc/w$b;->b:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    iget-object v1, p0, LWc/w$b;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, LWc/j;

    .line 30
    .line 31
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LWc/w$b;->c:Ljava/lang/Object;

    .line 39
    .line 40
    move-object v1, p1

    .line 41
    check-cast v1, LWc/j;

    .line 42
    .line 43
    iget-object p1, p0, LWc/w$b;->d:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v4, p0, LWc/w$b;->e:Lyc/p;

    .line 46
    .line 47
    iput-object v1, p0, LWc/w$b;->c:Ljava/lang/Object;

    .line 48
    .line 49
    iput v3, p0, LWc/w$b;->b:I

    .line 50
    .line 51
    invoke-interface {v4, p1, p0}, Lyc/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_3

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_3
    :goto_0
    check-cast p1, LWc/i;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    iput-object v3, p0, LWc/w$b;->c:Ljava/lang/Object;

    .line 62
    .line 63
    iput v2, p0, LWc/w$b;->b:I

    .line 64
    .line 65
    invoke-static {v1, p1, p0}, LWc/k;->m0(LWc/j;LWc/i;Ljc/d;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_4

    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_4
    :goto_1
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 73
    .line 74
    return-object p1
.end method

.method public final p(LWc/j;Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 2
    .param p1    # LWc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/j<",
            "-TR;>;TT;",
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
    new-instance v0, LWc/w$b;

    .line 2
    .line 3
    iget-object v1, p0, LWc/w$b;->e:Lyc/p;

    .line 4
    .line 5
    invoke-direct {v0, v1, p3}, LWc/w$b;-><init>(Lyc/p;Ljc/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LWc/w$b;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p2, v0, LWc/w$b;->d:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LWc/w$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final s(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object p1, p0, LWc/w$b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LWc/j;

    .line 4
    .line 5
    iget-object v0, p0, LWc/w$b;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v1, p0, LWc/w$b;->e:Lyc/p;

    .line 8
    .line 9
    invoke-interface {v1, v0, p0}, Lyc/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LWc/i;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v1}, Lzc/I;->e(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1, v0, p0}, LWc/k;->m0(LWc/j;LWc/i;Ljc/d;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    invoke-static {p1}, Lzc/I;->e(I)V

    .line 24
    .line 25
    .line 26
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 27
    .line 28
    return-object p1
.end method
