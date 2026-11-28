.class public final LQj/r;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LNj/G;",
        "LQj/h<",
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2"
    f = "Delay.kt"
    l = {
        0x19c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/F;

.field public b:LPj/v;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LQj/b;


# direct methods
.method public constructor <init>(LQj/b;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQj/r;->f:LQj/b;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, LQj/h;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, LQj/r;

    .line 8
    .line 9
    iget-object p0, p0, LQj/r;->f:LQj/b;

    .line 10
    .line 11
    invoke-direct {v0, p0, p3}, LQj/r;-><init>(LQj/b;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, LQj/r;->d:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p2, v0, LQj/r;->e:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, LQj/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LQj/r;->c:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, LQj/r;->b:LPj/v;

    .line 12
    .line 13
    iget-object v4, p0, LQj/r;->a:Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    iget-object v5, p0, LQj/r;->e:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v5, LPj/v;

    .line 18
    .line 19
    iget-object v6, p0, LQj/r;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v6, LQj/h;

    .line 22
    .line 23
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LQj/r;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LNj/G;

    .line 41
    .line 42
    iget-object v1, p0, LQj/r;->e:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, LQj/h;

    .line 45
    .line 46
    new-instance v4, LQj/r$c;

    .line 47
    .line 48
    iget-object v5, p0, LQj/r;->f:LQj/b;

    .line 49
    .line 50
    invoke-direct {v4, v5, v3}, LQj/r$c;-><init>(LQj/b;Lkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    const/4 v5, -0x1

    .line 54
    invoke-static {p1, v5, v4, v2}, LPj/r;->b(LNj/G;ILoi/p;I)LPj/s;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    new-instance v5, Lkotlin/jvm/internal/F;

    .line 59
    .line 60
    invoke-direct {v5}, Lkotlin/jvm/internal/F;-><init>()V

    .line 61
    .line 62
    .line 63
    new-instance v6, LQj/q;

    .line 64
    .line 65
    const/4 v7, 0x2

    .line 66
    invoke-direct {v6, v7, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    invoke-static {p1, v7, v6, v2}, LPj/r;->b(LNj/G;ILoi/p;I)LPj/s;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    move-object v6, v5

    .line 75
    move-object v5, v4

    .line 76
    move-object v4, v6

    .line 77
    move-object v6, v1

    .line 78
    move-object v1, p1

    .line 79
    :cond_2
    :goto_0
    iget-object p1, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 80
    .line 81
    sget-object v7, LRj/u;->c:LUj/y;

    .line 82
    .line 83
    if-eq p1, v7, :cond_4

    .line 84
    .line 85
    new-instance p1, LYj/d;

    .line 86
    .line 87
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-direct {p1, v7}, LYj/d;-><init>(Lei/e;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v5}, LPj/v;->A()LYj/c;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    new-instance v8, LQj/r$a;

    .line 99
    .line 100
    invoke-direct {v8, v4, v1, v3}, LQj/r$a;-><init>(Lkotlin/jvm/internal/F;LPj/v;Lkotlin/coroutines/Continuation;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v7, v8}, LYj/d;->h(LYj/c;Loi/p;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v1}, LPj/v;->y()LYj/c;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    new-instance v8, LQj/r$b;

    .line 111
    .line 112
    invoke-direct {v8, v6, v3, v4}, LQj/r$b;-><init>(LQj/h;Lkotlin/coroutines/Continuation;Lkotlin/jvm/internal/F;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, v7, v8}, LYj/d;->h(LYj/c;Loi/p;)V

    .line 116
    .line 117
    .line 118
    iput-object v6, p0, LQj/r;->d:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v5, p0, LQj/r;->e:Ljava/lang/Object;

    .line 121
    .line 122
    iput-object v4, p0, LQj/r;->a:Lkotlin/jvm/internal/F;

    .line 123
    .line 124
    iput-object v1, p0, LQj/r;->b:LPj/v;

    .line 125
    .line 126
    iput v2, p0, LQj/r;->c:I

    .line 127
    .line 128
    sget-object v7, LYj/d;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 129
    .line 130
    invoke-virtual {v7, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    instance-of v7, v7, LYj/d$a;

    .line 135
    .line 136
    if-eqz v7, :cond_3

    .line 137
    .line 138
    invoke-virtual {p1, p0}, LYj/d;->e(Lgi/c;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    goto :goto_1

    .line 143
    :cond_3
    invoke-virtual {p1, p0}, LYj/d;->f(Lgi/c;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    :goto_1
    if-ne p1, v0, :cond_2

    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 151
    .line 152
    return-object p0
.end method
