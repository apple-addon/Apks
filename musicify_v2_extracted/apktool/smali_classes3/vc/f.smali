.class public final Lvc/f;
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
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.recommendations.RecommendationsWidget$provideGlance$initialData$1"
    f = "RecommendationsWidget.kt"
    l = {
        0x3a,
        0x44,
        0x47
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
            "Lvc/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lvc/f;->c:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lvc/f;->d:LX2/r;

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
    new-instance p1, Lvc/f;

    .line 2
    .line 3
    iget-object v0, p0, Lvc/f;->c:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p0, p0, Lvc/f;->d:LX2/r;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lvc/f;-><init>(Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lvc/f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lvc/f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lvc/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lvc/f;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lvc/f;->d:LX2/r;

    .line 7
    .line 8
    iget-object v4, p0, Lvc/f;->c:Landroid/content/Context;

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
    iget-object p0, p0, Lvc/f;->a:Ljava/lang/Object;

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
    iput v7, p0, Lvc/f;->b:I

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
    goto :goto_3

    .line 56
    :cond_4
    :goto_0
    check-cast p1, LO2/e;

    .line 57
    .line 58
    sget-object v1, Lvc/q;->c:Lvc/q;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v7, Lvc/q;->d:LO2/e$a;

    .line 64
    .line 65
    invoke-virtual {p1, v7}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    check-cast v7, Ljava/lang/String;

    .line 70
    .line 71
    sget-object v8, Lvc/q;->e:LO2/e$a;

    .line 72
    .line 73
    invoke-virtual {p1, v8}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v7, :cond_6

    .line 80
    .line 81
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-nez v8, :cond_5

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_5
    move-object v7, v2

    .line 89
    :goto_1
    if-eqz v7, :cond_6

    .line 90
    .line 91
    sget-object v8, Lvc/g;->c:Lvc/g;

    .line 92
    .line 93
    invoke-static {v7}, Lx9/a2;->a(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    if-eqz v7, :cond_6

    .line 98
    .line 99
    return-object v7

    .line 100
    :cond_6
    iput v6, p0, Lvc/f;->b:I

    .line 101
    .line 102
    invoke-virtual {v1, p1, p0}, Lvc/q;->k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-ne p1, v0, :cond_7

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_7
    :goto_2
    move-object v1, p1

    .line 110
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 111
    .line 112
    if-eqz v1, :cond_9

    .line 113
    .line 114
    sget-object v6, Lvc/g;->c:Lvc/g;

    .line 115
    .line 116
    new-instance v6, Lvc/f$a;

    .line 117
    .line 118
    invoke-direct {v6, v1, v2}, Lvc/f$a;-><init>(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)V

    .line 119
    .line 120
    .line 121
    iput-object p1, p0, Lvc/f;->a:Ljava/lang/Object;

    .line 122
    .line 123
    iput v5, p0, Lvc/f;->b:I

    .line 124
    .line 125
    invoke-static {v4, v3, v6, p0}, Lni/a;->l(Landroid/content/Context;LX2/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-ne p0, v0, :cond_8

    .line 130
    .line 131
    :goto_3
    return-object v0

    .line 132
    :cond_8
    move-object p0, p1

    .line 133
    :goto_4
    move-object p1, p0

    .line 134
    :cond_9
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 135
    .line 136
    return-object p1
.end method
