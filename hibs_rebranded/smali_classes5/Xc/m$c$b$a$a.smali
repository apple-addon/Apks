.class public final LXc/m$c$b$a$a;
.super Lmc/o;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LXc/m$c$b$a;->e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/o;",
        "Lyc/p<",
        "Lac/T0;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,143:1\n501#2,5:144\n18#3:149\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n*L\n129#1:144,5\n132#1:149\n*E\n"
.end annotation

.annotation runtime Lmc/f;
    c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1"
    f = "Combine.kt"
    i = {}
    l = {
        0x81,
        0x84,
        0x84
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,143:1\n501#2,5:144\n18#3:149\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n*L\n129#1:144,5\n132#1:149\n*E\n"
    }
.end annotation


# instance fields
.field public b:Ljava/lang/Object;

.field public c:I

.field public final synthetic d:LTc/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/F<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LWc/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/j<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic f:Lyc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/q<",
            "TT1;TT2;",
            "Ljc/d<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LTc/F;LWc/j;Lyc/q;Ljava/lang/Object;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/F<",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LWc/j<",
            "-TR;>;",
            "Lyc/q<",
            "-TT1;-TT2;-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;TT1;",
            "Ljc/d<",
            "-",
            "LXc/m$c$b$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LXc/m$c$b$a$a;->d:LTc/F;

    .line 2
    .line 3
    iput-object p2, p0, LXc/m$c$b$a$a;->e:LWc/j;

    .line 4
    .line 5
    iput-object p3, p0, LXc/m$c$b$a$a;->f:Lyc/q;

    .line 6
    .line 7
    iput-object p4, p0, LXc/m$c$b$a$a;->g:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lmc/o;-><init>(ILjc/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Ljc/d;)Ljc/d;
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljc/d<",
            "*>;)",
            "Ljc/d<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance p1, LXc/m$c$b$a$a;

    .line 2
    .line 3
    iget-object v1, p0, LXc/m$c$b$a$a;->d:LTc/F;

    .line 4
    .line 5
    iget-object v2, p0, LXc/m$c$b$a$a;->e:LWc/j;

    .line 6
    .line 7
    iget-object v3, p0, LXc/m$c$b$a$a;->f:Lyc/q;

    .line 8
    .line 9
    iget-object v4, p0, LXc/m$c$b$a$a;->g:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, LXc/m$c$b$a$a;-><init>(LTc/F;LWc/j;Lyc/q;Ljava/lang/Object;Ljc/d;)V

    .line 14
    .line 15
    .line 16
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lac/T0;

    .line 2
    .line 3
    check-cast p2, Ljc/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LXc/m$c$b$a$a;->p(Lac/T0;Ljc/d;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8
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
    iget v1, p0, LXc/m$c$b$a$a;->c:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    iget-object v1, p0, LXc/m$c$b$a$a;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, LWc/j;

    .line 34
    .line 35
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    check-cast p1, LTc/p;

    .line 43
    .line 44
    invoke-virtual {p1}, LTc/p;->o()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LXc/m$c$b$a$a;->d:LTc/F;

    .line 53
    .line 54
    iput v5, p0, LXc/m$c$b$a$a;->c:I

    .line 55
    .line 56
    invoke-interface {p1, p0}, LTc/F;->y(Ljc/d;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v0, :cond_4

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_4
    :goto_0
    iget-object v1, p0, LXc/m$c$b$a$a;->e:LWc/j;

    .line 64
    .line 65
    instance-of v5, p1, LTc/p$c;

    .line 66
    .line 67
    if-eqz v5, :cond_6

    .line 68
    .line 69
    invoke-static {p1}, LTc/p;->f(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-nez p1, :cond_5

    .line 74
    .line 75
    new-instance p1, LXc/a;

    .line 76
    .line 77
    invoke-direct {p1, v1}, LXc/a;-><init>(LWc/j;)V

    .line 78
    .line 79
    .line 80
    :cond_5
    throw p1

    .line 81
    :cond_6
    iget-object v5, p0, LXc/m$c$b$a$a;->f:Lyc/q;

    .line 82
    .line 83
    iget-object v6, p0, LXc/m$c$b$a$a;->g:Ljava/lang/Object;

    .line 84
    .line 85
    sget-object v7, LXc/u;->a:LZc/V;

    .line 86
    .line 87
    if-ne p1, v7, :cond_7

    .line 88
    .line 89
    move-object p1, v2

    .line 90
    :cond_7
    iput-object v1, p0, LXc/m$c$b$a$a;->b:Ljava/lang/Object;

    .line 91
    .line 92
    iput v4, p0, LXc/m$c$b$a$a;->c:I

    .line 93
    .line 94
    invoke-interface {v5, v6, p1, p0}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_8

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_8
    :goto_1
    iput-object v2, p0, LXc/m$c$b$a$a;->b:Ljava/lang/Object;

    .line 102
    .line 103
    iput v3, p0, LXc/m$c$b$a$a;->c:I

    .line 104
    .line 105
    invoke-interface {v1, p1, p0}, LWc/j;->e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-ne p1, v0, :cond_9

    .line 110
    .line 111
    return-object v0

    .line 112
    :cond_9
    :goto_2
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 113
    .line 114
    return-object p1
.end method

.method public final p(Lac/T0;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lac/T0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lac/T0;",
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
    invoke-virtual {p0, p1, p2}, LXc/m$c$b$a$a;->create(Ljava/lang/Object;Ljc/d;)Ljc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LXc/m$c$b$a$a;

    .line 6
    .line 7
    sget-object p2, Lac/T0;->a:Lac/T0;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LXc/m$c$b$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
