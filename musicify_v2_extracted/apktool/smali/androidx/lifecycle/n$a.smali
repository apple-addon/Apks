.class public final Landroidx/lifecycle/n$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LPj/t<",
        "-TT;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1"
    f = "FlowLiveData.kt"
    l = {
        0x69,
        0x6a,
        0x6c
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/lifecycle/n$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/n$a;->c:Landroidx/lifecycle/H;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Landroidx/lifecycle/n$a;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/lifecycle/n$a;->c:Landroidx/lifecycle/H;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Landroidx/lifecycle/n$a;-><init>(Landroidx/lifecycle/H;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPj/t;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/n$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/lifecycle/n$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/lifecycle/n$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/lifecycle/n$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Landroidx/lifecycle/n$a;->c:Landroidx/lifecycle/H;

    .line 7
    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v6, :cond_2

    .line 14
    .line 15
    if-eq v1, v5, :cond_1

    .line 16
    .line 17
    if-eq v1, v4, :cond_0

    .line 18
    .line 19
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_0
    iget-object p0, p0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Ljava/lang/Throwable;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_4

    .line 35
    :cond_1
    iget-object v1, p0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Landroidx/lifecycle/K;

    .line 38
    .line 39
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iget-object v1, p0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Landroidx/lifecycle/K;

    .line 48
    .line 49
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, LPj/t;

    .line 59
    .line 60
    new-instance v1, Landroidx/lifecycle/m;

    .line 61
    .line 62
    const/4 v7, 0x0

    .line 63
    invoke-direct {v1, p1, v7}, Landroidx/lifecycle/m;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    :try_start_2
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 67
    .line 68
    sget-object p1, LUj/q;->a:LOj/e;

    .line 69
    .line 70
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance v7, Landroidx/lifecycle/n$a$a;

    .line 75
    .line 76
    invoke-direct {v7, v3, v1, v2}, Landroidx/lifecycle/n$a$a;-><init>(Landroidx/lifecycle/H;Landroidx/lifecycle/m;Lkotlin/coroutines/Continuation;)V

    .line 77
    .line 78
    .line 79
    iput-object v1, p0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 80
    .line 81
    iput v6, p0, Landroidx/lifecycle/n$a;->a:I

    .line 82
    .line 83
    invoke-static {p1, v7, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_4

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    :goto_0
    iput-object v1, p0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 91
    .line 92
    iput v5, p0, Landroidx/lifecycle/n$a;->a:I

    .line 93
    .line 94
    invoke-static {p0}, LNj/S;->a(Lgi/c;)Lfi/a;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_5

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_5
    :goto_1
    new-instance p1, Lai/h;

    .line 102
    .line 103
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    :goto_2
    sget-object v5, LNj/Y;->a:LXj/c;

    .line 108
    .line 109
    sget-object v5, LUj/q;->a:LOj/e;

    .line 110
    .line 111
    invoke-virtual {v5}, LOj/e;->z0()LOj/e;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    sget-object v6, LNj/C0;->a:LNj/C0;

    .line 116
    .line 117
    invoke-virtual {v5, v6}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    new-instance v6, Landroidx/lifecycle/n$a$b;

    .line 122
    .line 123
    invoke-direct {v6, v3, v1, v2}, Landroidx/lifecycle/n$a$b;-><init>(Landroidx/lifecycle/H;Landroidx/lifecycle/K;Lkotlin/coroutines/Continuation;)V

    .line 124
    .line 125
    .line 126
    iput-object p1, p0, Landroidx/lifecycle/n$a;->b:Ljava/lang/Object;

    .line 127
    .line 128
    iput v4, p0, Landroidx/lifecycle/n$a;->a:I

    .line 129
    .line 130
    invoke-static {v5, v6, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, v0, :cond_6

    .line 135
    .line 136
    :goto_3
    return-object v0

    .line 137
    :cond_6
    move-object p0, p1

    .line 138
    :goto_4
    throw p0
.end method
