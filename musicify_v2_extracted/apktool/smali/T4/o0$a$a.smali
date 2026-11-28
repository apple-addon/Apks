.class public final LT4/o0$a$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT4/o0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1"
    f = "SimpleChannelFlow.kt"
    l = {
        0x43,
        0x44
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LPj/j;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LQj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/h<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic e:Lgi/i;


# direct methods
.method public constructor <init>(LQj/h;Loi/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "-TT;>;",
            "Loi/p<",
            "-",
            "LT4/p0<",
            "TT;>;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LT4/o0$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT4/o0$a$a;->d:LQj/h;

    .line 2
    .line 3
    check-cast p2, Lgi/i;

    .line 4
    .line 5
    iput-object p2, p0, LT4/o0$a$a;->e:Lgi/i;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LT4/o0$a$a;

    .line 2
    .line 3
    iget-object v1, p0, LT4/o0$a$a;->e:Lgi/i;

    .line 4
    .line 5
    iget-object p0, p0, LT4/o0$a$a;->d:LQj/h;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p2}, LT4/o0$a$a;-><init>(LQj/h;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LT4/o0$a$a;->c:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LT4/o0$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LT4/o0$a$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LT4/o0$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LT4/o0$a$a;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    if-eq v1, v4, :cond_2

    .line 11
    .line 12
    if-ne v1, v3, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, LT4/o0$a$a;->a:LPj/j;

    .line 15
    .line 16
    iget-object v5, p0, LT4/o0$a$a;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v5, LNj/r0;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    move-object p1, v5

    .line 24
    move-object v5, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_2
    iget-object v1, p0, LT4/o0$a$a;->a:LPj/j;

    .line 35
    .line 36
    iget-object v5, p0, LT4/o0$a$a;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v5, LNj/r0;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, LT4/o0$a$a;->c:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, LNj/G;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    const/4 v5, 0x6

    .line 53
    invoke-static {v1, v5, v2}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v5, LT4/o0$a$a$a;

    .line 58
    .line 59
    iget-object v6, p0, LT4/o0$a$a;->e:Lgi/i;

    .line 60
    .line 61
    invoke-direct {v5, v1, v6, v2}, LT4/o0$a$a$a;-><init>(LPj/c;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    const/4 v6, 0x3

    .line 65
    invoke-static {p1, v2, v2, v5, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    new-instance v5, LPj/c$a;

    .line 70
    .line 71
    invoke-direct {v5, v1}, LPj/c$a;-><init>(LPj/c;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    iput-object p1, p0, LT4/o0$a$a;->c:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object v5, p0, LT4/o0$a$a;->a:LPj/j;

    .line 77
    .line 78
    iput v4, p0, LT4/o0$a$a;->b:I

    .line 79
    .line 80
    invoke-interface {v5, p0}, LPj/j;->a(Lgi/c;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-ne v1, v0, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    move-object v7, v5

    .line 88
    move-object v5, p1

    .line 89
    move-object p1, v1

    .line 90
    move-object v1, v7

    .line 91
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_5

    .line 98
    .line 99
    invoke-interface {v1}, LPj/j;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    iput-object v5, p0, LT4/o0$a$a;->c:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v1, p0, LT4/o0$a$a;->a:LPj/j;

    .line 106
    .line 107
    iput v3, p0, LT4/o0$a$a;->b:I

    .line 108
    .line 109
    iget-object v6, p0, LT4/o0$a$a;->d:LQj/h;

    .line 110
    .line 111
    invoke-interface {v6, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-ne p1, v0, :cond_0

    .line 116
    .line 117
    :goto_2
    return-object v0

    .line 118
    :cond_5
    invoke-interface {v5, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0
.end method
