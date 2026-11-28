.class public final LWc/r$f;
.super Lmc/o;
.source "SourceFile"

# interfaces
.implements Lyc/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/r;->k(LWc/i;J)LWc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/o;",
        "Lyc/q<",
        "LRc/T;",
        "LWc/j<",
        "-TT;>;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n+ 2 WhileSelect.kt\nkotlinx/coroutines/selects/WhileSelectKt\n+ 3 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,405:1\n31#2:406\n32#2:415\n55#3,8:407\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n*L\n391#1:406\n391#1:415\n391#1:407,8\n*E\n"
.end annotation

.annotation runtime Lmc/f;
    c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1"
    f = "Delay.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x19e
    }
    m = "invokeSuspend"
    n = {
        "downStream",
        "values"
    }
    s = {
        "L$0",
        "L$1"
    }
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n+ 2 WhileSelect.kt\nkotlinx/coroutines/selects/WhileSelectKt\n+ 3 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,405:1\n31#2:406\n32#2:415\n55#3,8:407\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n*L\n391#1:406\n391#1:415\n391#1:407,8\n*E\n"
    }
.end annotation


# instance fields
.field public b:J

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:J

.field public final synthetic g:LWc/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/i<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLWc/i;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LWc/i<",
            "+TT;>;",
            "Ljc/d<",
            "-",
            "LWc/r$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, LWc/r$f;->f:J

    .line 2
    .line 3
    iput-object p3, p0, LWc/r$f;->g:LWc/i;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p4}, Lmc/o;-><init>(ILjc/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LRc/T;

    .line 2
    .line 3
    check-cast p2, LWc/j;

    .line 4
    .line 5
    check-cast p3, Ljc/d;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LWc/r$f;->p(LRc/T;LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9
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
    iget v1, p0, LWc/r$f;->c:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-wide v4, p0, LWc/r$f;->b:J

    .line 14
    .line 15
    iget-object v1, p0, LWc/r$f;->e:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, LTc/F;

    .line 18
    .line 19
    iget-object v6, p0, LWc/r$f;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v6, LWc/j;

    .line 22
    .line 23
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LWc/r$f;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LRc/T;

    .line 41
    .line 42
    iget-object v1, p0, LWc/r$f;->e:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, LWc/j;

    .line 45
    .line 46
    iget-wide v4, p0, LWc/r$f;->f:J

    .line 47
    .line 48
    sget-object v6, LPc/e;->b:LPc/e$a;

    .line 49
    .line 50
    invoke-virtual {v6}, LPc/e$a;->W()J

    .line 51
    .line 52
    .line 53
    move-result-wide v6

    .line 54
    invoke-static {v4, v5, v6, v7}, LPc/e;->h(JJ)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-lez v4, :cond_4

    .line 59
    .line 60
    iget-object v4, p0, LWc/r$f;->g:LWc/i;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    const/4 v6, 0x2

    .line 64
    invoke-static {v4, v5, v3, v6, v3}, LWc/k;->q(LWc/i;ILTc/i;ILjava/lang/Object;)LWc/i;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v4, p1}, LWc/k;->o1(LWc/i;LRc/T;)LTc/F;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-wide v4, p0, LWc/r$f;->f:J

    .line 73
    .line 74
    move-object v6, v1

    .line 75
    move-object v1, p1

    .line 76
    :cond_2
    new-instance p1, Lcd/l;

    .line 77
    .line 78
    invoke-interface {p0}, Ljc/d;->getContext()Ljc/g;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    invoke-direct {p1, v7}, Lcd/l;-><init>(Ljc/g;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v1}, LTc/F;->v()Lcd/g;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    new-instance v8, LWc/r$f$a;

    .line 90
    .line 91
    invoke-direct {v8, v6, v3}, LWc/r$f$a;-><init>(LWc/j;Ljc/d;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p1, v7, v8}, Lcd/c;->k(Lcd/g;Lyc/p;)V

    .line 95
    .line 96
    .line 97
    new-instance v7, LWc/r$f$b;

    .line 98
    .line 99
    invoke-direct {v7, v4, v5, v3}, LWc/r$f$b;-><init>(JLjc/d;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p1, v4, v5, v7}, Lcd/b;->b(Lcd/c;JLyc/l;)V

    .line 103
    .line 104
    .line 105
    iput-object v6, p0, LWc/r$f;->d:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object v1, p0, LWc/r$f;->e:Ljava/lang/Object;

    .line 108
    .line 109
    iput-wide v4, p0, LWc/r$f;->b:J

    .line 110
    .line 111
    iput v2, p0, LWc/r$f;->c:I

    .line 112
    .line 113
    invoke-virtual {p1, p0}, Lcd/l;->V(Ljc/d;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-ne p1, v0, :cond_3

    .line 118
    .line 119
    return-object v0

    .line 120
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_2

    .line 127
    .line 128
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 129
    .line 130
    return-object p1

    .line 131
    :cond_4
    new-instance p1, LRc/u1;

    .line 132
    .line 133
    const-string v0, "Timed out immediately"

    .line 134
    .line 135
    invoke-direct {p1, v0}, LRc/u1;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw p1
.end method

.method public final p(LRc/T;LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p1    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LWc/j;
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
            "LRc/T;",
            "LWc/j<",
            "-TT;>;",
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
    new-instance v0, LWc/r$f;

    .line 2
    .line 3
    iget-wide v1, p0, LWc/r$f;->f:J

    .line 4
    .line 5
    iget-object v3, p0, LWc/r$f;->g:LWc/i;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3, p3}, LWc/r$f;-><init>(JLWc/i;Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LWc/r$f;->d:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p2, v0, LWc/r$f;->e:Ljava/lang/Object;

    .line 13
    .line 14
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LWc/r$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
