.class public final LQj/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LQj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/h<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:LT4/e;


# direct methods
.method public constructor <init>(LQj/h;LT4/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQj/C0;->a:LQj/h;

    .line 5
    .line 6
    iput-object p2, p0, LQj/C0;->b:LT4/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, LQj/B0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LQj/B0;

    .line 7
    .line 8
    iget v1, v0, LQj/B0;->e:I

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
    iput v1, v0, LQj/B0;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LQj/B0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LQj/B0;-><init>(LQj/C0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LQj/B0;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LQj/B0;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, LQj/B0;->b:LRj/w;

    .line 52
    .line 53
    iget-object v2, v0, LQj/B0;->a:LQj/C0;

    .line 54
    .line 55
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    goto :goto_4

    .line 61
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance p1, LRj/w;

    .line 65
    .line 66
    iget-object v2, p0, LQj/C0;->a:LQj/h;

    .line 67
    .line 68
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-direct {p1, v2, v5}, LRj/w;-><init>(LQj/h;Lei/e;)V

    .line 73
    .line 74
    .line 75
    :try_start_1
    iget-object v2, p0, LQj/C0;->b:LT4/e;

    .line 76
    .line 77
    iput-object p0, v0, LQj/B0;->a:LQj/C0;

    .line 78
    .line 79
    iput-object p1, v0, LQj/B0;->b:LRj/w;

    .line 80
    .line 81
    iput v4, v0, LQj/B0;->e:I

    .line 82
    .line 83
    invoke-virtual {v2, p1, v0}, LT4/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 87
    if-ne v2, v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object v2, p0

    .line 91
    move-object p0, p1

    .line 92
    :goto_1
    invoke-virtual {p0}, Lgi/c;->releaseIntercepted()V

    .line 93
    .line 94
    .line 95
    iget-object p0, v2, LQj/C0;->a:LQj/h;

    .line 96
    .line 97
    instance-of p1, p0, LQj/C0;

    .line 98
    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    check-cast p0, LQj/C0;

    .line 102
    .line 103
    const/4 p1, 0x0

    .line 104
    iput-object p1, v0, LQj/B0;->a:LQj/C0;

    .line 105
    .line 106
    iput-object p1, v0, LQj/B0;->b:LRj/w;

    .line 107
    .line 108
    iput v3, v0, LQj/B0;->e:I

    .line 109
    .line 110
    invoke-virtual {p0, v0}, LQj/C0;->c(Lgi/c;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-ne p0, v1, :cond_5

    .line 115
    .line 116
    :goto_2
    return-object v1

    .line 117
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :catchall_1
    move-exception p0

    .line 124
    move-object v6, p1

    .line 125
    move-object p1, p0

    .line 126
    move-object p0, v6

    .line 127
    :goto_4
    invoke-virtual {p0}, Lgi/c;->releaseIntercepted()V

    .line 128
    .line 129
    .line 130
    throw p1
.end method

.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LQj/C0;->a:LQj/h;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
