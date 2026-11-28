.class public final Lmc/d;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$refreshDataSource$job$1"
    f = "BaseConfigurableWidgetRepository.kt"
    l = {
        0x8a,
        0x8e,
        0x90
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public final synthetic c:I

.field public final synthetic d:Lmc/h;

.field public final synthetic e:LSb/w1;


# direct methods
.method public constructor <init>(ILmc/h;LSb/w1;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput p1, p0, Lmc/d;->c:I

    .line 2
    .line 3
    iput-object p2, p0, Lmc/d;->d:Lmc/h;

    .line 4
    .line 5
    iput-object p3, p0, Lmc/d;->e:LSb/w1;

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
    .locals 2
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
    new-instance p1, Lmc/d;

    .line 2
    .line 3
    iget-object v0, p0, Lmc/d;->e:LSb/w1;

    .line 4
    .line 5
    iget v1, p0, Lmc/d;->c:I

    .line 6
    .line 7
    iget-object p0, p0, Lmc/d;->d:Lmc/h;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lmc/d;-><init>(ILmc/h;LSb/w1;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lmc/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmc/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmc/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lmc/d;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lmc/d;->e:LSb/w1;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    iget v6, p0, Lmc/d;->c:I

    .line 11
    .line 12
    iget-object v7, p0, Lmc/d;->d:Lmc/h;

    .line 13
    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    if-eq v1, v5, :cond_2

    .line 17
    .line 18
    if-eq v1, v4, :cond_1

    .line 19
    .line 20
    if-ne v1, v3, :cond_0

    .line 21
    .line 22
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    goto/16 :goto_6

    .line 26
    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto/16 :goto_9

    .line 29
    .line 30
    :catch_0
    move-exception p0

    .line 31
    goto/16 :goto_7

    .line 32
    .line 33
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    iget-object v1, p0, Lmc/d;->a:Ljava/lang/String;

    .line 42
    .line 43
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_4

    .line 47
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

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
    :try_start_2
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance v1, LZ2/j0;

    .line 61
    .line 62
    invoke-direct {v1, p1}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v6}, LZ2/j0;->c(I)LZ2/i;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iput v5, p0, Lmc/d;->b:I

    .line 70
    .line 71
    invoke-static {p1, v1, p0}, Lni/a;->g(Landroid/content/Context;LX2/r;Lgi/c;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v0, :cond_4

    .line 76
    .line 77
    goto :goto_5

    .line 78
    :cond_4
    :goto_0
    check-cast p1, LO2/e;

    .line 79
    .line 80
    invoke-virtual {v7}, Lmc/h;->d()LO2/e$a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1, v1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Ljava/lang/String;

    .line 89
    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_5

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_5
    :goto_1
    move-object v1, p1

    .line 100
    goto :goto_3

    .line 101
    :cond_6
    :goto_2
    invoke-virtual {v7, v6}, Lmc/h;->h(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    goto :goto_1

    .line 106
    :goto_3
    iput-object v1, p0, Lmc/d;->a:Ljava/lang/String;

    .line 107
    .line 108
    iput v4, p0, Lmc/d;->b:I

    .line 109
    .line 110
    invoke-virtual {v7, v1, p0}, Lmc/h;->f(Ljava/lang/String;Lmc/d;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-ne p1, v0, :cond_7

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_7
    :goto_4
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 118
    .line 119
    const/4 v4, 0x0

    .line 120
    iput-object v4, p0, Lmc/d;->a:Ljava/lang/String;

    .line 121
    .line 122
    iput v3, p0, Lmc/d;->b:I

    .line 123
    .line 124
    invoke-virtual {v7, v6, v1, p1, p0}, Lmc/h;->i(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 128
    if-ne p0, v0, :cond_8

    .line 129
    .line 130
    :goto_5
    return-object v0

    .line 131
    :cond_8
    :goto_6
    invoke-virtual {v2}, LSb/w1;->invoke()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    goto :goto_8

    .line 135
    :goto_7
    :try_start_3
    instance-of p1, p0, Ljava/util/concurrent/CancellationException;

    .line 136
    .line 137
    if-nez p1, :cond_9

    .line 138
    .line 139
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 140
    .line 141
    .line 142
    goto :goto_6

    .line 143
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :cond_9
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 147
    :goto_9
    invoke-virtual {v2}, LSb/w1;->invoke()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    throw p0
.end method
