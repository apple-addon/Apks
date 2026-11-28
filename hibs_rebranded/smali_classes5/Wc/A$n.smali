.class public final LWc/A$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/A;->l(LWc/i;)LWc/i;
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
    value = "SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,136:1\n32#2,4:137\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n*L\n71#1:137,4\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,136:1\n32#2,4:137\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n*L\n71#1:137,4\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:LWc/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/j<",
            "Lcc/P<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Lzc/l0$f;


# direct methods
.method public constructor <init>(LWc/j;Lzc/l0$f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/j<",
            "-",
            "Lcc/P<",
            "+TT;>;>;",
            "Lzc/l0$f;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWc/A$n;->a:LWc/j;

    .line 2
    .line 3
    iput-object p2, p0, LWc/A$n;->b:Lzc/l0$f;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 7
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
    instance-of v0, p2, LWc/A$n$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LWc/A$n$a;

    .line 7
    .line 8
    iget v1, v0, LWc/A$n$a;->c:I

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
    iput v1, v0, LWc/A$n$a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LWc/A$n$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LWc/A$n$a;-><init>(LWc/A$n;Ljc/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LWc/A$n$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LWc/A$n$a;->c:I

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
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p2}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, LWc/A$n;->a:LWc/j;

    .line 54
    .line 55
    new-instance v2, Lcc/P;

    .line 56
    .line 57
    iget-object v4, p0, LWc/A$n;->b:Lzc/l0$f;

    .line 58
    .line 59
    iget v5, v4, Lzc/l0$f;->a:I

    .line 60
    .line 61
    add-int/lit8 v6, v5, 0x1

    .line 62
    .line 63
    iput v6, v4, Lzc/l0$f;->a:I

    .line 64
    .line 65
    if-ltz v5, :cond_4

    .line 66
    .line 67
    invoke-direct {v2, v5, p1}, Lcc/P;-><init>(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iput v3, v0, LWc/A$n$a;->c:I

    .line 71
    .line 72
    invoke-interface {p2, v2, v0}, LWc/j;->e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_4
    new-instance p1, Ljava/lang/ArithmeticException;

    .line 83
    .line 84
    const-string p2, "Index overflow has happened"

    .line 85
    .line 86
    invoke-direct {p1, p2}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method
