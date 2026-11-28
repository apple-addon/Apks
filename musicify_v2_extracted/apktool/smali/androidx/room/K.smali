.class public final Landroidx/room/K;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Ljava/util/Set<",
        "+",
        "Ljava/lang/String;",
        ">;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1"
    f = "InvalidationTracker.kt"
    l = {
        0xe9,
        0xe9,
        0xed
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/room/I;

.field public final synthetic d:[I

.field public final synthetic e:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/room/I;[I[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/room/K;->c:Landroidx/room/I;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/room/K;->d:[I

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/room/K;->e:[Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Landroidx/room/K;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/room/K;->e:[Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/room/K;->d:[I

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/room/K;->c:Landroidx/room/I;

    .line 8
    .line 9
    invoke-direct {v0, p0, v2, v1, p2}, Landroidx/room/K;-><init>(Landroidx/room/I;[I[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Landroidx/room/K;->b:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/room/K;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/room/K;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/room/K;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/room/K;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/room/K;->d:[I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    iget-object v7, p0, Landroidx/room/K;->c:Landroidx/room/I;

    .line 12
    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    if-eq v1, v6, :cond_2

    .line 16
    .line 17
    if-eq v1, v5, :cond_1

    .line 18
    .line 19
    if-eq v1, v4, :cond_0

    .line 20
    .line 21
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_0
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_3

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_4

    .line 35
    :cond_1
    iget-object v1, p0, Landroidx/room/K;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, LQj/h;

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    iget-object v1, p0, Landroidx/room/K;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, LQj/h;

    .line 46
    .line 47
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Landroidx/room/K;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, LQj/h;

    .line 57
    .line 58
    iget-object v1, v7, Landroidx/room/I;->h:Landroidx/room/p;

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Landroidx/room/p;->a([I)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    iget-object v1, v7, Landroidx/room/I;->a:Landroidx/room/w;

    .line 67
    .line 68
    iput-object p1, p0, Landroidx/room/K;->b:Ljava/lang/Object;

    .line 69
    .line 70
    iput v6, p0, Landroidx/room/K;->a:I

    .line 71
    .line 72
    const/4 v6, 0x0

    .line 73
    invoke-static {v1, v6, p0}, Lue/a;->h(Landroidx/room/w;ZLgi/c;)Lei/e;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-ne v1, v0, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move-object v9, v1

    .line 81
    move-object v1, p1

    .line 82
    move-object p1, v9

    .line 83
    :goto_0
    check-cast p1, Lei/e;

    .line 84
    .line 85
    new-instance v6, Landroidx/room/K$a;

    .line 86
    .line 87
    invoke-direct {v6, v7, v3}, Landroidx/room/K$a;-><init>(Landroidx/room/I;Lkotlin/coroutines/Continuation;)V

    .line 88
    .line 89
    .line 90
    iput-object v1, p0, Landroidx/room/K;->b:Ljava/lang/Object;

    .line 91
    .line 92
    iput v5, p0, Landroidx/room/K;->a:I

    .line 93
    .line 94
    invoke-static {p1, v6, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_5

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    :goto_1
    move-object p1, v1

    .line 102
    :cond_6
    :try_start_1
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 103
    .line 104
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 105
    .line 106
    .line 107
    iget-object v5, v7, Landroidx/room/I;->i:LDg/i;

    .line 108
    .line 109
    new-instance v6, Landroidx/room/K$b;

    .line 110
    .line 111
    iget-object v8, p0, Landroidx/room/K;->e:[Ljava/lang/String;

    .line 112
    .line 113
    invoke-direct {v6, v1, p1, v8, v2}, Landroidx/room/K$b;-><init>(Lkotlin/jvm/internal/F;LQj/h;[Ljava/lang/String;[I)V

    .line 114
    .line 115
    .line 116
    iput-object v3, p0, Landroidx/room/K;->b:Ljava/lang/Object;

    .line 117
    .line 118
    iput v4, p0, Landroidx/room/K;->a:I

    .line 119
    .line 120
    invoke-virtual {v5, v6, p0}, LDg/i;->f(Landroidx/room/K$b;Lgi/c;)Lfi/a;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-ne p0, v0, :cond_7

    .line 125
    .line 126
    :goto_2
    return-object v0

    .line 127
    :cond_7
    :goto_3
    new-instance p0, Lai/h;

    .line 128
    .line 129
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 130
    .line 131
    .line 132
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 133
    :goto_4
    iget-object p1, v7, Landroidx/room/I;->h:Landroidx/room/p;

    .line 134
    .line 135
    invoke-virtual {p1, v2}, Landroidx/room/p;->b([I)Z

    .line 136
    .line 137
    .line 138
    throw p0
.end method
