.class public final LZ2/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LH0/h;Lgi/c;)Lfi/a;
    .locals 4

    .line 1
    instance-of v0, p1, LZ2/g0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LZ2/g0;

    .line 7
    .line 8
    iget v1, v0, LZ2/g0;->b:I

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
    iput v1, v0, LZ2/g0;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/g0;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LZ2/g0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ2/g0;->b:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget-object v2, LZ2/G$a;->a:LZ2/G$a;

    .line 56
    .line 57
    invoke-interface {p1, v2}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, LZ2/G;

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    iput v3, v0, LZ2/g0;->b:I

    .line 66
    .line 67
    invoke-interface {p1, p0, v0}, LZ2/G;->k(LH0/h;Lgi/c;)Lfi/a;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-ne p0, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    new-instance p0, Lai/h;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    const-string p1, "provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance"

    .line 83
    .line 84
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p0
.end method

.method public static final b(LZ2/f0;Landroid/content/Context;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, LZ2/h0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LZ2/h0;

    .line 7
    .line 8
    iget v1, v0, LZ2/h0;->e:I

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
    iput v1, v0, LZ2/h0;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/h0;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LZ2/h0;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ2/h0;->e:I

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
    iget-object p0, v0, LZ2/h0;->c:Ljava/util/Iterator;

    .line 40
    .line 41
    iget-object p1, v0, LZ2/h0;->b:Landroid/content/Context;

    .line 42
    .line 43
    iget-object v2, v0, LZ2/h0;->a:LZ2/f0;

    .line 44
    .line 45
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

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
    iget-object p1, v0, LZ2/h0;->b:Landroid/content/Context;

    .line 58
    .line 59
    iget-object p0, v0, LZ2/h0;->a:LZ2/f0;

    .line 60
    .line 61
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance p2, LZ2/j0;

    .line 69
    .line 70
    invoke-direct {p2, p1}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iput-object p0, v0, LZ2/h0;->a:LZ2/f0;

    .line 78
    .line 79
    iput-object p1, v0, LZ2/h0;->b:Landroid/content/Context;

    .line 80
    .line 81
    iput v4, v0, LZ2/h0;->e:I

    .line 82
    .line 83
    invoke-virtual {p2, v2, v0}, LZ2/j0;->d(Ljava/lang/Class;Lgi/c;)Ljava/io/Serializable;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-ne p2, v1, :cond_4

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    :goto_1
    check-cast p2, Ljava/lang/Iterable;

    .line 91
    .line 92
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    move-object v2, p0

    .line 97
    move-object p0, p2

    .line 98
    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_6

    .line 103
    .line 104
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, LX2/r;

    .line 109
    .line 110
    iput-object v2, v0, LZ2/h0;->a:LZ2/f0;

    .line 111
    .line 112
    iput-object p1, v0, LZ2/h0;->b:Landroid/content/Context;

    .line 113
    .line 114
    iput-object p0, v0, LZ2/h0;->c:Ljava/util/Iterator;

    .line 115
    .line 116
    iput v3, v0, LZ2/h0;->e:I

    .line 117
    .line 118
    invoke-virtual {v2, p1, p2, v0}, LZ2/f0;->f(Landroid/content/Context;LX2/r;Lgi/c;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    if-ne p2, v1, :cond_5

    .line 123
    .line 124
    :goto_3
    return-object v1

    .line 125
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0
.end method
