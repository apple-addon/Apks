.class public final LWc/y$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/y;->e(LWc/i;Ljava/lang/Object;Lyc/q;Ljc/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LWc/j;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt$fold$2\n*L\n1#1,172:1\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt$fold$2\n*L\n1#1,172:1\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:Lzc/l0$h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzc/l0$h<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Lyc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/q<",
            "TR;TT;",
            "Ljc/d<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzc/l0$h;Lyc/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzc/l0$h<",
            "TR;>;",
            "Lyc/q<",
            "-TR;-TT;-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWc/y$j;->a:Lzc/l0$h;

    .line 2
    .line 3
    iput-object p2, p0, LWc/y$j;->b:Lyc/q;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 3
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, LWc/y$j$a;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2}, LWc/y$j$a;-><init>(LWc/y$j;Ljc/d;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LWc/y$j;->a:Lzc/l0$h;

    .line 15
    .line 16
    iget-object v1, p0, LWc/y$j;->b:Lyc/q;

    .line 17
    .line 18
    iget-object v2, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-interface {v1, v2, p1, p2}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 25
    .line 26
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 27
    .line 28
    return-object p1
.end method

.method public final e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 6
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
    instance-of v0, p2, LWc/y$j$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LWc/y$j$a;

    .line 7
    .line 8
    iget v1, v0, LWc/y$j$a;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LWc/y$j$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/y$j$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LWc/y$j$a;-><init>(LWc/y$j;Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LWc/y$j$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/y$j$a;->d:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, LWc/y$j$a;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lzc/l0$h;

    .line 41
    .line 42
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p2, p0, LWc/y$j;->a:Lzc/l0$h;

    .line 58
    .line 59
    iget-object v2, p0, LWc/y$j;->b:Lyc/q;

    .line 60
    .line 61
    iget-object v4, p2, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 62
    .line 63
    iput-object p2, v0, LWc/y$j$a;->a:Ljava/lang/Object;

    .line 64
    .line 65
    iput v3, v0, LWc/y$j$a;->d:I

    .line 66
    .line 67
    invoke-interface {v2, v4, p1, v0}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    move-object v5, p2

    .line 75
    move-object p2, p1

    .line 76
    move-object p1, v5

    .line 77
    :goto_1
    iput-object p2, p1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 78
    .line 79
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 80
    .line 81
    return-object p1
.end method
