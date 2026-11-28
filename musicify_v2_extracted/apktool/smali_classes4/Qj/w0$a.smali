.class public final LQj/w0$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQj/w0;->b(LQj/x0;)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "LQj/s0;",
        ">;",
        "Ljava/lang/Integer;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1"
    f = "SharingStarted.kt"
    l = {
        0xae,
        0xb0,
        0xb2,
        0xb3,
        0xb5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:I

.field public final synthetic d:LQj/w0;


# direct methods
.method public constructor <init>(LQj/w0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/w0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQj/w0$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LQj/w0$a;->d:LQj/w0;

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
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 10
    .line 11
    new-instance v0, LQj/w0$a;

    .line 12
    .line 13
    iget-object p0, p0, LQj/w0$a;->d:LQj/w0;

    .line 14
    .line 15
    invoke-direct {v0, p0, p3}, LQj/w0$a;-><init>(LQj/w0;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, v0, LQj/w0$a;->b:LQj/h;

    .line 19
    .line 20
    iput p2, v0, LQj/w0$a;->c:I

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, LQj/w0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LQj/w0$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x5

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x1

    .line 10
    iget-object v7, p0, LQj/w0$a;->d:LQj/w0;

    .line 11
    .line 12
    if-eqz v1, :cond_5

    .line 13
    .line 14
    if-eq v1, v6, :cond_4

    .line 15
    .line 16
    if-eq v1, v5, :cond_3

    .line 17
    .line 18
    if-eq v1, v4, :cond_2

    .line 19
    .line 20
    if-eq v1, v3, :cond_1

    .line 21
    .line 22
    if-ne v1, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    iget-object v1, p0, LQj/w0$a;->b:LQj/h;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_2
    iget-object v1, p0, LQj/w0$a;->b:LQj/h;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    iget-object v1, p0, LQj/w0$a;->b:LQj/h;

    .line 46
    .line 47
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_5

    .line 55
    :cond_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, LQj/w0$a;->b:LQj/h;

    .line 59
    .line 60
    iget p1, p0, LQj/w0$a;->c:I

    .line 61
    .line 62
    if-lez p1, :cond_6

    .line 63
    .line 64
    sget-object p1, LQj/s0;->START:LQj/s0;

    .line 65
    .line 66
    iput v6, p0, LQj/w0$a;->a:I

    .line 67
    .line 68
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-ne p0, v0, :cond_a

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_6
    iget-wide v8, v7, LQj/w0;->a:J

    .line 76
    .line 77
    iput-object v1, p0, LQj/w0$a;->b:LQj/h;

    .line 78
    .line 79
    iput v5, p0, LQj/w0$a;->a:I

    .line 80
    .line 81
    invoke-static {v8, v9, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_7

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_7
    :goto_1
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    sget-object p1, LQj/s0;->STOP:LQj/s0;

    .line 92
    .line 93
    iput-object v1, p0, LQj/w0$a;->b:LQj/h;

    .line 94
    .line 95
    iput v4, p0, LQj/w0$a;->a:I

    .line 96
    .line 97
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-ne p1, v0, :cond_8

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_8
    :goto_2
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iput-object v1, p0, LQj/w0$a;->b:LQj/h;

    .line 108
    .line 109
    iput v3, p0, LQj/w0$a;->a:I

    .line 110
    .line 111
    const-wide v3, 0x7fffffffffffffffL

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    invoke-static {v3, v4, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-ne p1, v0, :cond_9

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_9
    :goto_3
    sget-object p1, LQj/s0;->STOP_AND_RESET_REPLAY_CACHE:LQj/s0;

    .line 124
    .line 125
    const/4 v3, 0x0

    .line 126
    iput-object v3, p0, LQj/w0$a;->b:LQj/h;

    .line 127
    .line 128
    iput v2, p0, LQj/w0$a;->a:I

    .line 129
    .line 130
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, v0, :cond_a

    .line 135
    .line 136
    :goto_4
    return-object v0

    .line 137
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0
.end method
