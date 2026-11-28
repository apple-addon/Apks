.class public final Lja/b1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LO2/a;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$applyMusicStatus$2"
    f = "SubscriptionPreferencesManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lja/a1$a;


# direct methods
.method public constructor <init>(Lja/a1$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/a1$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lja/b1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lja/b1;->b:Lja/a1$a;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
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
    new-instance v0, Lja/b1;

    .line 2
    .line 3
    iget-object p0, p0, Lja/b1;->b:Lja/a1$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lja/b1;-><init>(Lja/a1$a;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lja/b1;->a:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/a;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lja/b1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lja/b1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lja/b1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lja/b1;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LO2/a;

    .line 9
    .line 10
    sget-object v0, Lja/a1;->D:LO2/e$a;

    .line 11
    .line 12
    iget-object p0, p0, Lja/b1;->b:Lja/a1$a;

    .line 13
    .line 14
    iget-object v1, p0, Lja/a1$a;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lja/a1$a;->b:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v1, Lja/a1;->A:LO2/e$a;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v1, v0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object v0, Lja/a1;->A:LO2/e$a;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, LO2/a;->g(LO2/e$a;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-object v0, p0, Lja/a1$a;->c:Lcom/apple/android/music/model/subscription/MusicSource;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    sget-object v1, Lja/a1;->C:LO2/e$a;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p1, v1, v0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    sget-object v0, Lja/a1;->C:LO2/e$a;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, LO2/a;->g(LO2/e$a;)V

    .line 59
    .line 60
    .line 61
    :goto_1
    sget-object v0, Lja/a1;->h:LO2/e$a;

    .line 62
    .line 63
    iget-boolean v1, p0, Lja/a1$a;->d:Z

    .line 64
    .line 65
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lja/a1$a;->e:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    sget-object v1, Lja/a1;->z:LO2/e$a;

    .line 77
    .line 78
    invoke-virtual {p1, v1, v0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    sget-object v0, Lja/a1;->z:LO2/e$a;

    .line 83
    .line 84
    invoke-virtual {p1, v0}, LO2/a;->g(LO2/e$a;)V

    .line 85
    .line 86
    .line 87
    :goto_2
    sget-object v0, Lja/a1;->k:LO2/e$a;

    .line 88
    .line 89
    iget-boolean v1, p0, Lja/a1$a;->f:Z

    .line 90
    .line 91
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    sget-object v0, Lja/a1;->x:LO2/e$a;

    .line 99
    .line 100
    iget-boolean v1, p0, Lja/a1$a;->g:Z

    .line 101
    .line 102
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lja/a1$a;->h:Ljava/lang/Boolean;

    .line 110
    .line 111
    if-eqz v0, :cond_3

    .line 112
    .line 113
    sget-object v1, Lja/a1;->v:LO2/e$a;

    .line 114
    .line 115
    invoke-virtual {p1, v1, v0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    iget-object v0, p0, Lja/a1$a;->i:Ljava/lang/Boolean;

    .line 119
    .line 120
    if-eqz v0, :cond_4

    .line 121
    .line 122
    sget-object v1, Lja/a1;->u:LO2/e$a;

    .line 123
    .line 124
    invoke-virtual {p1, v1, v0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    iget-object v0, p0, Lja/a1$a;->j:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 128
    .line 129
    if-eqz v0, :cond_5

    .line 130
    .line 131
    sget-object v1, Lja/a1;->t:LO2/e$a;

    .line 132
    .line 133
    new-instance v2, Lcom/google/gson/Gson;

    .line 134
    .line 135
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2, v0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {p1, v1, v0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_5
    iget-object p0, p0, Lja/a1$a;->k:Ljava/lang/Boolean;

    .line 146
    .line 147
    if-eqz p0, :cond_6

    .line 148
    .line 149
    sget-object v0, Lja/a1;->w:LO2/e$a;

    .line 150
    .line 151
    invoke-virtual {p1, v0, p0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0
.end method
