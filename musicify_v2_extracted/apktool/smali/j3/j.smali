.class public abstract Lj3/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final d:LPj/c;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj3/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lj3/j;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lj3/j;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    const/4 p1, 0x6

    .line 23
    const v0, 0x7fffffff

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v0, p1, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lj3/j;->d:LPj/c;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public abstract a()LZ2/a1;
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public c(Landroid/content/Context;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract d(Landroid/content/Context;LX2/p;Lj3/x$a;)Ljava/lang/Object;
.end method

.method public abstract e(Landroid/content/Context;Ljava/lang/Object;Lj3/i;)Ljava/lang/Object;
.end method

.method public abstract f(Landroid/content/Context;)LH0/h;
.end method

.method public final g(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/v;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, Lj3/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lj3/i;

    .line 7
    .line 8
    iget v1, v0, Lj3/i;->f:I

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
    iput v1, v0, Lj3/i;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj3/i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lj3/i;-><init>(Lj3/j;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lj3/i;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lj3/i;->f:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    if-eq v2, v4, :cond_3

    .line 36
    .line 37
    if-ne v2, v3, :cond_2

    .line 38
    .line 39
    iget-object p1, v0, Lj3/i;->c:LPj/j;

    .line 40
    .line 41
    iget-object p2, v0, Lj3/i;->b:Loi/l;

    .line 42
    .line 43
    iget-object v2, v0, Lj3/i;->a:Landroid/content/Context;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LPj/o; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    :cond_1
    move-object v5, v2

    .line 49
    move-object v2, p1

    .line 50
    move-object p1, v5

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_3
    iget-object p1, v0, Lj3/i;->c:LPj/j;

    .line 61
    .line 62
    iget-object p2, v0, Lj3/i;->b:Loi/l;

    .line 63
    .line 64
    iget-object v2, v0, Lj3/i;->a:Landroid/content/Context;

    .line 65
    .line 66
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch LPj/o; {:try_start_1 .. :try_end_1} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :try_start_2
    iget-object p3, p0, Lj3/j;->d:LPj/c;

    .line 74
    .line 75
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    new-instance v2, LPj/c$a;

    .line 79
    .line 80
    invoke-direct {v2, p3}, LPj/c$a;-><init>(LPj/c;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    iput-object p1, v0, Lj3/i;->a:Landroid/content/Context;

    .line 84
    .line 85
    iput-object p2, v0, Lj3/i;->b:Loi/l;

    .line 86
    .line 87
    iput-object v2, v0, Lj3/i;->c:LPj/j;

    .line 88
    .line 89
    iput v4, v0, Lj3/i;->f:I

    .line 90
    .line 91
    invoke-interface {v2, v0}, LPj/j;->a(Lgi/c;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    if-ne p3, v1, :cond_5

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_5
    move-object v5, v2

    .line 99
    move-object v2, p1

    .line 100
    move-object p1, v5

    .line 101
    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p3

    .line 107
    if-eqz p3, :cond_6

    .line 108
    .line 109
    invoke-interface {p1}, LPj/j;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    invoke-interface {p2, p3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    iput-object v2, v0, Lj3/i;->a:Landroid/content/Context;

    .line 117
    .line 118
    iput-object p2, v0, Lj3/i;->b:Loi/l;

    .line 119
    .line 120
    iput-object p1, v0, Lj3/i;->c:LPj/j;

    .line 121
    .line 122
    iput v3, v0, Lj3/i;->f:I

    .line 123
    .line 124
    invoke-virtual {p0, v2, p3, v0}, Lj3/j;->e(Landroid/content/Context;Ljava/lang/Object;Lj3/i;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p3
    :try_end_2
    .catch LPj/o; {:try_start_2 .. :try_end_2} :catch_0

    .line 128
    if-ne p3, v1, :cond_1

    .line 129
    .line 130
    :goto_3
    return-object v1

    .line 131
    :catch_0
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method

.method public abstract h(Ljava/util/ArrayList;Lj3/o;)Ljava/lang/Object;
.end method

.method public final i(Ljava/lang/Object;Lgi/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lj3/j;->d:LPj/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 8
    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
