.class public final LQj/w;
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
.field public final synthetic a:LQj/g;

.field public final synthetic b:Lgi/i;


# direct methods
.method public constructor <init>(LQj/g;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQj/w;->a:LQj/g;

    .line 5
    .line 6
    check-cast p2, Lgi/i;

    .line 7
    .line 8
    iput-object p2, p0, LQj/w;->b:Lgi/i;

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
    instance-of v0, p2, LQj/w$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LQj/w$a;

    .line 7
    .line 8
    iget v1, v0, LQj/w$a;->b:I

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
    iput v1, v0, LQj/w$a;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LQj/w$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LQj/w$a;-><init>(LQj/w;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LQj/w$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LQj/w$a;->b:I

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
    iget-object p0, v0, LQj/w$a;->d:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, LRj/w;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LQj/w$a;->f:Lkotlin/jvm/internal/B;

    .line 58
    .line 59
    iget-object p1, v0, LQj/w$a;->e:LQj/h;

    .line 60
    .line 61
    iget-object v2, v0, LQj/w$a;->d:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, LQj/w;

    .line 64
    .line 65
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance p2, Lkotlin/jvm/internal/B;

    .line 73
    .line 74
    invoke-direct {p2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-boolean v4, p2, Lkotlin/jvm/internal/B;->a:Z

    .line 78
    .line 79
    new-instance v2, LQj/x;

    .line 80
    .line 81
    invoke-direct {v2, p2, p1}, LQj/x;-><init>(Lkotlin/jvm/internal/B;LQj/h;)V

    .line 82
    .line 83
    .line 84
    iput-object p0, v0, LQj/w$a;->d:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object p1, v0, LQj/w$a;->e:LQj/h;

    .line 87
    .line 88
    iput-object p2, v0, LQj/w$a;->f:Lkotlin/jvm/internal/B;

    .line 89
    .line 90
    iput v4, v0, LQj/w$a;->b:I

    .line 91
    .line 92
    iget-object v4, p0, LQj/w;->a:LQj/g;

    .line 93
    .line 94
    invoke-interface {v4, v2, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-ne v2, v1, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    move-object v2, p0

    .line 102
    move-object p0, p2

    .line 103
    :goto_1
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 104
    .line 105
    if-eqz p0, :cond_6

    .line 106
    .line 107
    new-instance p0, LRj/w;

    .line 108
    .line 109
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {p0, p1, p2}, LRj/w;-><init>(LQj/h;Lei/e;)V

    .line 114
    .line 115
    .line 116
    :try_start_1
    iget-object p1, v2, LQj/w;->b:Lgi/i;

    .line 117
    .line 118
    iput-object p0, v0, LQj/w$a;->d:Ljava/lang/Object;

    .line 119
    .line 120
    const/4 p2, 0x0

    .line 121
    iput-object p2, v0, LQj/w$a;->e:LQj/h;

    .line 122
    .line 123
    iput-object p2, v0, LQj/w$a;->f:Lkotlin/jvm/internal/B;

    .line 124
    .line 125
    iput v3, v0, LQj/w$a;->b:I

    .line 126
    .line 127
    invoke-interface {p1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 131
    if-ne p1, v1, :cond_5

    .line 132
    .line 133
    :goto_2
    return-object v1

    .line 134
    :cond_5
    :goto_3
    invoke-virtual {p0}, Lgi/c;->releaseIntercepted()V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :goto_4
    invoke-virtual {p0}, Lgi/c;->releaseIntercepted()V

    .line 139
    .line 140
    .line 141
    throw p1

    .line 142
    :cond_6
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 143
    .line 144
    return-object p0
.end method
