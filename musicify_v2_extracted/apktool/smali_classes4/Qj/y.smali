.class public final LQj/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lgi/i;

.field public final synthetic b:LQj/g;


# direct methods
.method public constructor <init>(LQj/g;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    check-cast p2, Lgi/i;

    .line 5
    .line 6
    iput-object p2, p0, LQj/y;->a:Lgi/i;

    .line 7
    .line 8
    iput-object p1, p0, LQj/y;->b:LQj/g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, LQj/y$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LQj/y$a;

    .line 7
    .line 8
    iget v1, v0, LQj/y$a;->b:I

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
    iput v1, v0, LQj/y$a;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LQj/y$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LQj/y$a;-><init>(LQj/y;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LQj/y$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LQj/y$a;->b:I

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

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
    iget-object p0, v0, LQj/y$a;->f:LRj/w;

    .line 52
    .line 53
    iget-object p1, v0, LQj/y$a;->e:LQj/h;

    .line 54
    .line 55
    iget-object v2, v0, LQj/y$a;->d:LQj/y;

    .line 56
    .line 57
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto :goto_4

    .line 63
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    new-instance p2, LRj/w;

    .line 67
    .line 68
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-direct {p2, p1, v2}, LRj/w;-><init>(LQj/h;Lei/e;)V

    .line 73
    .line 74
    .line 75
    :try_start_1
    iget-object v2, p0, LQj/y;->a:Lgi/i;

    .line 76
    .line 77
    iput-object p0, v0, LQj/y$a;->d:LQj/y;

    .line 78
    .line 79
    iput-object p1, v0, LQj/y$a;->e:LQj/h;

    .line 80
    .line 81
    iput-object p2, v0, LQj/y$a;->f:LRj/w;

    .line 82
    .line 83
    iput v4, v0, LQj/y$a;->b:I

    .line 84
    .line 85
    invoke-interface {v2, p2, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 89
    if-ne v2, v1, :cond_4

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_4
    move-object v2, p0

    .line 93
    move-object p0, p2

    .line 94
    :goto_1
    invoke-virtual {p0}, Lgi/c;->releaseIntercepted()V

    .line 95
    .line 96
    .line 97
    iget-object p0, v2, LQj/y;->b:LQj/g;

    .line 98
    .line 99
    const/4 p2, 0x0

    .line 100
    iput-object p2, v0, LQj/y$a;->d:LQj/y;

    .line 101
    .line 102
    iput-object p2, v0, LQj/y$a;->e:LQj/h;

    .line 103
    .line 104
    iput-object p2, v0, LQj/y$a;->f:LRj/w;

    .line 105
    .line 106
    iput v3, v0, LQj/y$a;->b:I

    .line 107
    .line 108
    invoke-interface {p0, p1, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-ne p0, v1, :cond_5

    .line 113
    .line 114
    :goto_2
    return-object v1

    .line 115
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0

    .line 118
    :catchall_1
    move-exception p1

    .line 119
    move-object p0, p2

    .line 120
    :goto_4
    invoke-virtual {p0}, Lgi/c;->releaseIntercepted()V

    .line 121
    .line 122
    .line 123
    throw p1
.end method
