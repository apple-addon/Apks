.class public final Luc/d;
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
    c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget$provideGlance$initialData$1"
    f = "RecentlyPlayedWidget.kt"
    l = {
        0x32,
        0x3b,
        0x3f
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
            "Luc/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Luc/d;->c:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Luc/d;->d:LX2/r;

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
    new-instance p1, Luc/d;

    .line 2
    .line 3
    iget-object v0, p0, Luc/d;->c:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p0, p0, Luc/d;->d:LX2/r;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Luc/d;-><init>(Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Luc/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Luc/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Luc/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Luc/d;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Luc/d;->d:LX2/r;

    .line 6
    .line 7
    iget-object v3, p0, Luc/d;->c:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x2

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x1

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    if-eq v1, v7, :cond_2

    .line 16
    .line 17
    if-eq v1, v5, :cond_1

    .line 18
    .line 19
    if-ne v1, v4, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Luc/d;->a:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_4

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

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
    iput v7, p0, Luc/d;->b:I

    .line 48
    .line 49
    invoke-static {v3, v2, p0}, Lni/a;->g(Landroid/content/Context;LX2/r;Lgi/c;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_4

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_4
    :goto_0
    check-cast p1, LO2/e;

    .line 57
    .line 58
    sget-object v1, Luc/J;->c:Luc/J;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v7, Luc/J;->e:LO2/e$a;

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
    if-eqz p1, :cond_6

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
    move-object p1, v6

    .line 81
    :goto_1
    if-eqz p1, :cond_6

    .line 82
    .line 83
    sget-object v7, Luc/e;->c:Luc/e;

    .line 84
    .line 85
    invoke-static {p1}, Lx9/a2;->c(Ljava/lang/String;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_6

    .line 90
    .line 91
    return-object p1

    .line 92
    :cond_6
    iput v5, p0, Luc/d;->b:I

    .line 93
    .line 94
    const/4 p1, 0x0

    .line 95
    invoke-virtual {v1, p1, p0}, Luc/J;->k(ZLgi/c;)Ljava/io/Serializable;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-ne p1, v0, :cond_7

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_7
    :goto_2
    move-object v1, p1

    .line 103
    check-cast v1, Ljava/util/List;

    .line 104
    .line 105
    move-object v5, v1

    .line 106
    check-cast v5, Ljava/util/Collection;

    .line 107
    .line 108
    if-eqz v5, :cond_a

    .line 109
    .line 110
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_8

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_8
    sget-object v5, Luc/e;->c:Luc/e;

    .line 118
    .line 119
    new-instance v5, Luc/d$a;

    .line 120
    .line 121
    invoke-direct {v5, v1, v6}, Luc/d$a;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Luc/d;->a:Ljava/lang/Object;

    .line 125
    .line 126
    iput v4, p0, Luc/d;->b:I

    .line 127
    .line 128
    invoke-static {v3, v2, v5, p0}, Lni/a;->l(Landroid/content/Context;LX2/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-ne p0, v0, :cond_9

    .line 133
    .line 134
    :goto_3
    return-object v0

    .line 135
    :cond_9
    move-object p0, p1

    .line 136
    :goto_4
    move-object p1, p0

    .line 137
    goto :goto_6

    .line 138
    :cond_a
    :goto_5
    sget-object p0, Luc/e;->d:Ljava/lang/String;

    .line 139
    .line 140
    const-string v0, "initialData network request failed, no data"

    .line 141
    .line 142
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    invoke-static {p0}, LNj/K;->c(I)V

    .line 147
    .line 148
    .line 149
    :goto_6
    check-cast p1, Ljava/util/List;

    .line 150
    .line 151
    return-object p1
.end method
