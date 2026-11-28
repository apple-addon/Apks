.class public final Lrc/c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.pins.PinsWidget$provideGlance$initialData$1"
    f = "PinsWidget.kt"
    l = {
        0x35,
        0x3b,
        0x3e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:I

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:LX2/r;


# direct methods
.method public constructor <init>(Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LX2/r;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lrc/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lrc/c;->c:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lrc/c;->d:LX2/r;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance p1, Lrc/c;

    .line 2
    .line 3
    iget-object v0, p0, Lrc/c;->c:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p0, p0, Lrc/c;->d:LX2/r;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lrc/c;-><init>(Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lrc/c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lrc/c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lrc/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lrc/c;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lrc/c;->d:LX2/r;

    .line 7
    .line 8
    iget-object v4, p0, Lrc/c;->c:Landroid/content/Context;

    .line 9
    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x1

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    if-eq v1, v7, :cond_2

    .line 16
    .line 17
    if-eq v1, v6, :cond_1

    .line 18
    .line 19
    if-ne v1, v5, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lrc/c;->a:Ljava/lang/Object;

    .line 22
    .line 23
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput v7, p0, Lrc/c;->b:I

    .line 48
    .line 49
    invoke-static {v4, v3, p0}, Lni/a;->g(Landroid/content/Context;LX2/r;Lgi/c;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_4

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_4
    :goto_0
    check-cast p1, LO2/e;

    .line 57
    .line 58
    sget-object v1, Lrc/k;->c:Lrc/k;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v7, Lrc/k;->e:LO2/e$a;

    .line 64
    .line 65
    invoke-virtual {p1, v7}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Ljava/lang/String;

    .line 70
    .line 71
    if-eqz p1, :cond_7

    .line 72
    .line 73
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-nez v7, :cond_5

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    move-object p1, v2

    .line 81
    :goto_1
    if-eqz p1, :cond_7

    .line 82
    .line 83
    sget-object v7, Lrc/d;->c:Lrc/d;

    .line 84
    .line 85
    invoke-static {p1}, Lx9/a2;->c(Ljava/lang/String;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-nez p1, :cond_6

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_6
    return-object p1

    .line 93
    :cond_7
    :goto_2
    :try_start_2
    iput v6, p0, Lrc/c;->b:I

    .line 94
    .line 95
    invoke-virtual {v1, p0}, Lrc/k;->l(Lgi/c;)Ljava/io/Serializable;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-ne p1, v0, :cond_8

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_8
    :goto_3
    move-object v1, p1

    .line 103
    check-cast v1, Ljava/util/List;

    .line 104
    .line 105
    move-object v6, v1

    .line 106
    check-cast v6, Ljava/util/Collection;

    .line 107
    .line 108
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-nez v6, :cond_a

    .line 113
    .line 114
    sget-object v6, Lrc/d;->c:Lrc/d;

    .line 115
    .line 116
    new-instance v6, Lrc/c$a;

    .line 117
    .line 118
    invoke-direct {v6, v1, v2}, Lrc/c$a;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 119
    .line 120
    .line 121
    iput-object p1, p0, Lrc/c;->a:Ljava/lang/Object;

    .line 122
    .line 123
    iput v5, p0, Lrc/c;->b:I

    .line 124
    .line 125
    invoke-static {v4, v3, v6, p0}, Lni/a;->l(Landroid/content/Context;LX2/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-ne p0, v0, :cond_9

    .line 130
    .line 131
    :goto_4
    return-object v0

    .line 132
    :cond_9
    move-object p0, p1

    .line 133
    :goto_5
    move-object p1, p0

    .line 134
    goto :goto_6

    .line 135
    :cond_a
    sget-object p0, Lrc/d;->d:Ljava/lang/String;

    .line 136
    .line 137
    const-string v0, "initialData query failed, no data"

    .line 138
    .line 139
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    invoke-static {p0}, LNj/K;->c(I)V

    .line 144
    .line 145
    .line 146
    :goto_6
    check-cast p1, Ljava/util/List;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 147
    .line 148
    return-object p1

    .line 149
    :catch_0
    move-exception p0

    .line 150
    instance-of p1, p0, Ljava/util/concurrent/CancellationException;

    .line 151
    .line 152
    if-nez p1, :cond_b

    .line 153
    .line 154
    sget-object p0, Lrc/d;->c:Lrc/d;

    .line 155
    .line 156
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 157
    .line 158
    return-object p0

    .line 159
    :cond_b
    throw p0
.end method
