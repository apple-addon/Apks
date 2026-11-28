.class public final Lw9/t0;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSummariesShareAsset$2"
    f = "MediaApiImpl.kt"
    l = {
        0x2d5,
        0x2d2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lx9/P0;

.field public b:Ljava/lang/Long;

.field public c:Ljava/lang/String;

.field public d:I

.field public final synthetic e:Lw9/Q;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic x:Ljava/util/Map;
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
.method public constructor <init>(Lw9/Q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/t0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/t0;->e:Lw9/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/t0;->f:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/t0;->g:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lw9/t0;->h:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lw9/t0;->j:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lw9/t0;->k:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lw9/t0;->l:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p8, p0, Lw9/t0;->x:Ljava/util/Map;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-direct {p0, p1, p9}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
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
    new-instance v0, Lw9/t0;

    .line 2
    .line 3
    iget-object v7, p0, Lw9/t0;->l:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v8, p0, Lw9/t0;->x:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v1, p0, Lw9/t0;->e:Lw9/Q;

    .line 8
    .line 9
    iget-object v2, p0, Lw9/t0;->f:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lw9/t0;->g:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, Lw9/t0;->h:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, p0, Lw9/t0;->j:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v6, p0, Lw9/t0;->k:Ljava/lang/String;

    .line 18
    .line 19
    move-object v9, p1

    .line 20
    invoke-direct/range {v0 .. v9}, Lw9/t0;-><init>(Lw9/Q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/t0;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/t0;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/t0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v12, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lw9/t0;->d:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lw9/t0;->e:Lw9/Q;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    if-eq v0, v2, :cond_1

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    move-object v0, p1

    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    iget-object v0, p0, Lw9/t0;->c:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v2, p0, Lw9/t0;->b:Ljava/lang/Long;

    .line 33
    .line 34
    iget-object v5, p0, Lw9/t0;->a:Lx9/P0;

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object v6, v5

    .line 40
    move-object v5, v2

    .line 41
    move-object v2, p1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v5, v4, Lw9/Q;->e:Lx9/P0;

    .line 47
    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    invoke-static {}, Lw9/Q;->v0()J

    .line 51
    .line 52
    .line 53
    move-result-wide v6

    .line 54
    new-instance v0, Ljava/lang/Long;

    .line 55
    .line 56
    invoke-direct {v0, v6, v7}, Ljava/lang/Long;-><init>(J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Lw9/Q;->E0()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    iput-object v5, p0, Lw9/t0;->a:Lx9/P0;

    .line 64
    .line 65
    iput-object v0, p0, Lw9/t0;->b:Ljava/lang/Long;

    .line 66
    .line 67
    iput-object v6, p0, Lw9/t0;->c:Ljava/lang/String;

    .line 68
    .line 69
    iput v2, p0, Lw9/t0;->d:I

    .line 70
    .line 71
    invoke-virtual {v4, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-ne v2, v12, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    move-object v13, v5

    .line 79
    move-object v5, v0

    .line 80
    move-object v0, v6

    .line 81
    move-object v6, v13

    .line 82
    :goto_0
    check-cast v2, Ljava/lang/String;

    .line 83
    .line 84
    sget-object v7, Lw9/Q;->x:Lgk/r;

    .line 85
    .line 86
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    iget-object v4, p0, Lw9/t0;->x:Ljava/util/Map;

    .line 90
    .line 91
    invoke-static {v4}, Lw9/Q;->q0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    iput-object v3, p0, Lw9/t0;->a:Lx9/P0;

    .line 96
    .line 97
    iput-object v3, p0, Lw9/t0;->b:Ljava/lang/Long;

    .line 98
    .line 99
    iput-object v3, p0, Lw9/t0;->c:Ljava/lang/String;

    .line 100
    .line 101
    iput v1, p0, Lw9/t0;->d:I

    .line 102
    .line 103
    iget-object v8, p0, Lw9/t0;->k:Ljava/lang/String;

    .line 104
    .line 105
    iget-object v9, p0, Lw9/t0;->l:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v4, p0, Lw9/t0;->f:Ljava/lang/String;

    .line 108
    .line 109
    move-object v1, v5

    .line 110
    iget-object v5, p0, Lw9/t0;->g:Ljava/lang/String;

    .line 111
    .line 112
    move-object v3, v2

    .line 113
    move-object v2, v0

    .line 114
    move-object v0, v6

    .line 115
    iget-object v6, p0, Lw9/t0;->h:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v7, p0, Lw9/t0;->j:Ljava/lang/String;

    .line 118
    .line 119
    move-object v11, p0

    .line 120
    invoke-interface/range {v0 .. v11}, Ly9/i;->i(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-ne v0, v12, :cond_4

    .line 125
    .line 126
    :goto_1
    return-object v12

    .line 127
    :cond_4
    :goto_2
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 128
    .line 129
    return-object v0

    .line 130
    :cond_5
    return-object v3
.end method
