.class public final Lw9/h;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$canUserJoinPlaylist$2"
    f = "MediaApiImpl.kt"
    l = {
        0x211,
        0x212,
        0x20e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/Map;

.field public b:Ly9/i;

.field public c:Ljava/lang/Long;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:I

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lw9/Q;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/h;->g:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/h;->h:Lw9/Q;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/h;->j:Ljava/lang/String;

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
    new-instance v0, Lw9/h;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/h;->h:Lw9/Q;

    .line 4
    .line 5
    iget-object v2, p0, Lw9/h;->j:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lw9/h;->g:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p1}, Lw9/h;-><init>(Ljava/lang/String;Lw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1}, Lw9/h;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/h;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lw9/h;->f:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, Lw9/h;->h:Lw9/Q;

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
    iget-object v0, p0, Lw9/h;->e:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p0, Lw9/h;->d:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p0, Lw9/h;->c:Ljava/lang/Long;

    .line 38
    .line 39
    iget-object v4, p0, Lw9/h;->b:Ly9/i;

    .line 40
    .line 41
    iget-object v6, p0, Lw9/h;->a:Ljava/util/Map;

    .line 42
    .line 43
    check-cast v6, Ljava/util/Map;

    .line 44
    .line 45
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object v11, v3

    .line 49
    move-object v3, v0

    .line 50
    move-object v0, v2

    .line 51
    move-object v2, p1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iget-object v0, p0, Lw9/h;->d:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, p0, Lw9/h;->c:Ljava/lang/Long;

    .line 56
    .line 57
    iget-object v6, p0, Lw9/h;->b:Ly9/i;

    .line 58
    .line 59
    iget-object v9, p0, Lw9/h;->a:Ljava/util/Map;

    .line 60
    .line 61
    check-cast v9, Ljava/util/Map;

    .line 62
    .line 63
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object v11, v3

    .line 67
    move-object v3, p1

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v6, "extend"

    .line 78
    .line 79
    const-string v9, "joinedStatus"

    .line 80
    .line 81
    invoke-interface {v0, v6, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    const-string v6, "url"

    .line 85
    .line 86
    iget-object v9, p0, Lw9/h;->g:Ljava/lang/String;

    .line 87
    .line 88
    invoke-interface {v0, v6, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    iget-object v6, v4, Lw9/Q;->e:Lx9/P0;

    .line 92
    .line 93
    if-eqz v6, :cond_7

    .line 94
    .line 95
    invoke-static {}, Lw9/Q;->v0()J

    .line 96
    .line 97
    .line 98
    move-result-wide v9

    .line 99
    new-instance v11, Ljava/lang/Long;

    .line 100
    .line 101
    invoke-direct {v11, v9, v10}, Ljava/lang/Long;-><init>(J)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Lw9/Q;->E0()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    iput-object v0, p0, Lw9/h;->a:Ljava/util/Map;

    .line 109
    .line 110
    iput-object v6, p0, Lw9/h;->b:Ly9/i;

    .line 111
    .line 112
    iput-object v11, p0, Lw9/h;->c:Ljava/lang/Long;

    .line 113
    .line 114
    iput-object v9, p0, Lw9/h;->d:Ljava/lang/String;

    .line 115
    .line 116
    iput v3, p0, Lw9/h;->f:I

    .line 117
    .line 118
    invoke-virtual {v4, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    if-ne v3, v8, :cond_4

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_4
    move-object v12, v9

    .line 126
    move-object v9, v0

    .line 127
    move-object v0, v12

    .line 128
    :goto_0
    check-cast v3, Ljava/lang/String;

    .line 129
    .line 130
    move-object v10, v9

    .line 131
    check-cast v10, Ljava/util/Map;

    .line 132
    .line 133
    iput-object v10, p0, Lw9/h;->a:Ljava/util/Map;

    .line 134
    .line 135
    iput-object v6, p0, Lw9/h;->b:Ly9/i;

    .line 136
    .line 137
    iput-object v11, p0, Lw9/h;->c:Ljava/lang/Long;

    .line 138
    .line 139
    iput-object v0, p0, Lw9/h;->d:Ljava/lang/String;

    .line 140
    .line 141
    iput-object v3, p0, Lw9/h;->e:Ljava/lang/String;

    .line 142
    .line 143
    iput v2, p0, Lw9/h;->f:I

    .line 144
    .line 145
    invoke-virtual {v4, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    if-ne v2, v8, :cond_5

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_5
    move-object v4, v6

    .line 153
    move-object v6, v9

    .line 154
    :goto_1
    check-cast v2, Ljava/lang/String;

    .line 155
    .line 156
    iput-object v5, p0, Lw9/h;->a:Ljava/util/Map;

    .line 157
    .line 158
    iput-object v5, p0, Lw9/h;->b:Ly9/i;

    .line 159
    .line 160
    iput-object v5, p0, Lw9/h;->c:Ljava/lang/Long;

    .line 161
    .line 162
    iput-object v5, p0, Lw9/h;->d:Ljava/lang/String;

    .line 163
    .line 164
    iput-object v5, p0, Lw9/h;->e:Ljava/lang/String;

    .line 165
    .line 166
    iput v1, p0, Lw9/h;->f:I

    .line 167
    .line 168
    iget-object v5, p0, Lw9/h;->j:Ljava/lang/String;

    .line 169
    .line 170
    move-object v1, v2

    .line 171
    move-object v2, v0

    .line 172
    move-object v0, v4

    .line 173
    move-object v4, v1

    .line 174
    move-object v7, p0

    .line 175
    move-object v1, v11

    .line 176
    invoke-interface/range {v0 .. v7}, Ly9/i;->p(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-ne v0, v8, :cond_6

    .line 181
    .line 182
    :goto_2
    return-object v8

    .line 183
    :cond_6
    :goto_3
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 184
    .line 185
    return-object v0

    .line 186
    :cond_7
    return-object v5
.end method
