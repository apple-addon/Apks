.class public final LZg/o$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZg/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(LQg/g;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, LZg/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LZg/n;

    .line 7
    .line 8
    iget v1, v0, LZg/n;->d:I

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
    iput v1, v0, LZg/n;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZg/n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LZg/n;-><init>(LZg/o$a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LZg/n;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LZg/n;->d:I

    .line 30
    .line 31
    const-string v2, ""

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    if-eq v1, v4, :cond_2

    .line 38
    .line 39
    if-ne v1, v3, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, LZg/n;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Ljava/lang/String;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 46
    .line 47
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
    iget-object p1, v0, LZg/n;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, LQg/g;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :try_start_2
    invoke-interface {p1}, LQg/g;->getToken()LVe/F;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    const-string v1, "firebaseInstallations.getToken(false)"

    .line 73
    .line 74
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iput-object p1, v0, LZg/n;->a:Ljava/lang/Object;

    .line 78
    .line 79
    iput v4, v0, LZg/n;->d:I

    .line 80
    .line 81
    invoke-static {p0, v0}, LJi/e;->e(LVe/k;Lgi/c;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-ne p0, p2, :cond_4

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_4
    :goto_1
    check-cast p0, LQg/k;

    .line 89
    .line 90
    invoke-virtual {p0}, LQg/k;->a()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    const-string v1, "{\n          firebaseInst\u2026).await().token\n        }"

    .line 95
    .line 96
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 97
    .line 98
    .line 99
    move-object v5, p1

    .line 100
    move-object p1, p0

    .line 101
    move-object p0, v5

    .line 102
    goto :goto_2

    .line 103
    :catch_0
    move-object p0, p1

    .line 104
    move-object p1, v2

    .line 105
    :goto_2
    :try_start_3
    invoke-interface {p0}, LQg/g;->getId()LVe/F;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    const-string v1, "firebaseInstallations.id"

    .line 110
    .line 111
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iput-object p1, v0, LZg/n;->a:Ljava/lang/Object;

    .line 115
    .line 116
    iput v3, v0, LZg/n;->d:I

    .line 117
    .line 118
    invoke-static {p0, v0}, LJi/e;->e(LVe/k;Lgi/c;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-ne p0, p2, :cond_5

    .line 123
    .line 124
    :goto_3
    return-object p2

    .line 125
    :cond_5
    :goto_4
    const-string p2, "{\n          firebaseInst\u2026ions.id.await()\n        }"

    .line 126
    .line 127
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    check-cast p0, Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 131
    .line 132
    move-object v2, p0

    .line 133
    :catch_1
    new-instance p0, LZg/o;

    .line 134
    .line 135
    invoke-direct {p0, v2, p1}, LZg/o;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-object p0
.end method
