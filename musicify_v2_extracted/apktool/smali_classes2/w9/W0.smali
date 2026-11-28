.class public final Lw9/W0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRoomById$3"
    f = "MediaApiImpl.kt"
    l = {
        0x550,
        0x551,
        0x54e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LE8/g;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:I

.field public final synthetic e:Lw9/Q;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;Lw9/Q;)V
    .locals 0

    .line 1
    iput-object p4, p0, Lw9/W0;->e:Lw9/Q;

    .line 2
    .line 3
    iput-object p1, p0, Lw9/W0;->f:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p2, p0, Lw9/W0;->g:Ljava/util/Map;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw9/W0;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/W0;->f:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lw9/W0;->g:Ljava/util/Map;

    .line 6
    .line 7
    iget-object p0, p0, Lw9/W0;->e:Lw9/Q;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p1, p0}, Lw9/W0;-><init>(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;Lw9/Q;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/W0;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/W0;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/W0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lw9/W0;->d:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, Lw9/W0;->e:Lw9/Q;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    if-eq v0, v3, :cond_2

    .line 14
    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    move-object v0, p1

    .line 23
    goto/16 :goto_3

    .line 24
    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    iget-object v0, p0, Lw9/W0;->c:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p0, Lw9/W0;->b:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p0, Lw9/W0;->a:LE8/g;

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    move-object v8, v3

    .line 43
    move-object v3, v2

    .line 44
    move-object v2, p1

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget-object v0, p0, Lw9/W0;->b:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p0, Lw9/W0;->a:LE8/g;

    .line 49
    .line 50
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    move-object v8, v3

    .line 54
    move-object v3, p1

    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v4, Lw9/Q;->n:LE8/g;

    .line 60
    .line 61
    if-eqz v0, :cond_7

    .line 62
    .line 63
    invoke-virtual {v4}, Lw9/Q;->E0()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    iput-object v0, p0, Lw9/W0;->a:LE8/g;

    .line 68
    .line 69
    iput-object v8, p0, Lw9/W0;->b:Ljava/lang/String;

    .line 70
    .line 71
    iput v3, p0, Lw9/W0;->d:I

    .line 72
    .line 73
    invoke-virtual {v4, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-ne v3, v7, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move-object v9, v8

    .line 81
    move-object v8, v0

    .line 82
    move-object v0, v9

    .line 83
    :goto_0
    check-cast v3, Ljava/lang/String;

    .line 84
    .line 85
    iput-object v8, p0, Lw9/W0;->a:LE8/g;

    .line 86
    .line 87
    iput-object v0, p0, Lw9/W0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iput-object v3, p0, Lw9/W0;->c:Ljava/lang/String;

    .line 90
    .line 91
    iput v2, p0, Lw9/W0;->d:I

    .line 92
    .line 93
    invoke-virtual {v4, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    if-ne v2, v7, :cond_5

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_5
    move-object v9, v3

    .line 101
    move-object v3, v0

    .line 102
    move-object v0, v9

    .line 103
    :goto_1
    check-cast v2, Ljava/lang/String;

    .line 104
    .line 105
    iput-object v5, p0, Lw9/W0;->a:LE8/g;

    .line 106
    .line 107
    iput-object v5, p0, Lw9/W0;->b:Ljava/lang/String;

    .line 108
    .line 109
    iput-object v5, p0, Lw9/W0;->c:Ljava/lang/String;

    .line 110
    .line 111
    iput v1, p0, Lw9/W0;->d:I

    .line 112
    .line 113
    iget-object v4, p0, Lw9/W0;->f:Ljava/lang/String;

    .line 114
    .line 115
    iget-object v5, p0, Lw9/W0;->g:Ljava/util/Map;

    .line 116
    .line 117
    move-object v6, p0

    .line 118
    move-object v1, v3

    .line 119
    move-object v3, v2

    .line 120
    move-object v2, v0

    .line 121
    move-object v0, v8

    .line 122
    invoke-virtual/range {v0 .. v6}, LE8/g;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    if-ne v0, v7, :cond_6

    .line 127
    .line 128
    :goto_2
    return-object v7

    .line 129
    :cond_6
    :goto_3
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 130
    .line 131
    return-object v0

    .line 132
    :cond_7
    return-object v5
.end method
