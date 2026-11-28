.class public final Lw9/J;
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
        "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAutoPlay$2"
    f = "MediaApiImpl.kt"
    l = {
        0x1ff,
        0x1fc
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljk/B;

.field public b:Lx9/P0;

.field public c:Ljava/lang/Long;

.field public d:Ljava/lang/String;

.field public e:I

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

.field public final synthetic g:Lw9/Q;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Lw9/Q;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;",
            "Lw9/Q;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/J;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/J;->f:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/J;->g:Lw9/Q;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/J;->h:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lw9/J;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/J;->h:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lw9/J;->f:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 6
    .line 7
    iget-object p0, p0, Lw9/J;->g:Lw9/Q;

    .line 8
    .line 9
    invoke-direct {v0, v2, p0, v1, p1}, Lw9/J;-><init>(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Lw9/Q;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1}, Lw9/J;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/J;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/J;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw9/J;->e:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, Lw9/J;->g:Lw9/Q;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v1, p0, Lw9/J;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, p0, Lw9/J;->c:Ljava/lang/Long;

    .line 32
    .line 33
    iget-object v6, p0, Lw9/J;->b:Lx9/P0;

    .line 34
    .line 35
    iget-object v7, p0, Lw9/J;->a:Ljk/B;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    move-object v10, v7

    .line 41
    move-object v7, v3

    .line 42
    :goto_0
    move-object v8, v1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object p1, Lw9/Q;->x:Lgk/r;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sget-object v1, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;->Companion:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody$Companion;

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody$Companion;->serializer()Lbk/c;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iget-object v6, p0, Lw9/J;->f:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 59
    .line 60
    invoke-virtual {p1, v1, v6}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    sget-object v1, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 65
    .line 66
    const-string v1, "application/json"

    .line 67
    .line 68
    invoke-static {v1}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {p1, v1}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    iget-object v6, v4, Lw9/Q;->e:Lx9/P0;

    .line 77
    .line 78
    if-eqz v6, :cond_5

    .line 79
    .line 80
    invoke-static {}, Lw9/Q;->v0()J

    .line 81
    .line 82
    .line 83
    move-result-wide v8

    .line 84
    new-instance p1, Ljava/lang/Long;

    .line 85
    .line 86
    invoke-direct {p1, v8, v9}, Ljava/lang/Long;-><init>(J)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4}, Lw9/Q;->E0()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iput-object v7, p0, Lw9/J;->a:Ljk/B;

    .line 94
    .line 95
    iput-object v6, p0, Lw9/J;->b:Lx9/P0;

    .line 96
    .line 97
    iput-object p1, p0, Lw9/J;->c:Ljava/lang/Long;

    .line 98
    .line 99
    iput-object v1, p0, Lw9/J;->d:Ljava/lang/String;

    .line 100
    .line 101
    iput v3, p0, Lw9/J;->e:I

    .line 102
    .line 103
    invoke-virtual {v4, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    if-ne v3, v0, :cond_3

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_3
    move-object v10, v7

    .line 111
    move-object v7, p1

    .line 112
    move-object p1, v3

    .line 113
    goto :goto_0

    .line 114
    :goto_1
    move-object v9, p1

    .line 115
    check-cast v9, Ljava/lang/String;

    .line 116
    .line 117
    sget-object p1, Lw9/Q;->x:Lgk/r;

    .line 118
    .line 119
    iget-object p1, p0, Lw9/J;->h:Ljava/lang/Object;

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    invoke-static {p1}, Lw9/Q;->q0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    iput-object v5, p0, Lw9/J;->a:Ljk/B;

    .line 129
    .line 130
    iput-object v5, p0, Lw9/J;->b:Lx9/P0;

    .line 131
    .line 132
    iput-object v5, p0, Lw9/J;->c:Ljava/lang/Long;

    .line 133
    .line 134
    iput-object v5, p0, Lw9/J;->d:Ljava/lang/String;

    .line 135
    .line 136
    iput v2, p0, Lw9/J;->e:I

    .line 137
    .line 138
    move-object v12, p0

    .line 139
    invoke-interface/range {v6 .. v12}, Ly9/i;->A(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljk/C;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-ne p1, v0, :cond_4

    .line 144
    .line 145
    :goto_2
    return-object v0

    .line 146
    :cond_4
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

    .line 147
    .line 148
    return-object p1

    .line 149
    :cond_5
    return-object v5
.end method
