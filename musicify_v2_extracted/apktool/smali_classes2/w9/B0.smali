.class public final Lw9/B0;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getPlaylistCollaboratorsView$2"
    f = "MediaApiImpl.kt"
    l = {
        0x22a,
        0x22b,
        0x227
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

.field public final synthetic g:Z

.field public final synthetic h:Lw9/Q;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/B0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lw9/B0;->g:Z

    .line 2
    .line 3
    iput-object p2, p0, Lw9/B0;->h:Lw9/Q;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/B0;->j:Ljava/lang/String;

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
    new-instance v0, Lw9/B0;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/B0;->j:Ljava/lang/String;

    .line 4
    .line 5
    iget-boolean v2, p0, Lw9/B0;->g:Z

    .line 6
    .line 7
    iget-object p0, p0, Lw9/B0;->h:Lw9/Q;

    .line 8
    .line 9
    invoke-direct {v0, v2, p0, v1, p1}, Lw9/B0;-><init>(ZLw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1}, Lw9/B0;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/B0;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/B0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v0, p0, Lw9/B0;->f:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, Lw9/B0;->h:Lw9/Q;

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
    goto/16 :goto_4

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
    iget-object v0, p0, Lw9/B0;->e:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p0, Lw9/B0;->d:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p0, Lw9/B0;->c:Ljava/lang/Long;

    .line 38
    .line 39
    iget-object v4, p0, Lw9/B0;->b:Ly9/i;

    .line 40
    .line 41
    iget-object v6, p0, Lw9/B0;->a:Ljava/util/Map;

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
    goto/16 :goto_2

    .line 53
    .line 54
    :cond_2
    iget-object v0, p0, Lw9/B0;->d:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v3, p0, Lw9/B0;->c:Ljava/lang/Long;

    .line 57
    .line 58
    iget-object v6, p0, Lw9/B0;->b:Ly9/i;

    .line 59
    .line 60
    iget-object v9, p0, Lw9/B0;->a:Ljava/util/Map;

    .line 61
    .line 62
    check-cast v9, Ljava/util/Map;

    .line 63
    .line 64
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object v11, v3

    .line 68
    move-object v3, p1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v6, "views"

    .line 79
    .line 80
    const-string v9, "collaborators"

    .line 81
    .line 82
    invoke-interface {v0, v6, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    const-string v6, "with"

    .line 86
    .line 87
    const-string v9, "lightProfiles"

    .line 88
    .line 89
    invoke-interface {v0, v6, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    const-string v6, "limit[collaborators]"

    .line 93
    .line 94
    const-string v9, "100"

    .line 95
    .line 96
    invoke-interface {v0, v6, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    iget-boolean v6, p0, Lw9/B0;->g:Z

    .line 100
    .line 101
    const-string v9, "extend"

    .line 102
    .line 103
    if-eqz v6, :cond_4

    .line 104
    .line 105
    const-string v6, "followState,isOnboarded"

    .line 106
    .line 107
    invoke-interface {v0, v9, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    const-string v6, "isOnboarded"

    .line 112
    .line 113
    invoke-interface {v0, v9, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    :goto_0
    iget-object v6, v4, Lw9/Q;->e:Lx9/P0;

    .line 117
    .line 118
    if-eqz v6, :cond_8

    .line 119
    .line 120
    invoke-static {}, Lw9/Q;->v0()J

    .line 121
    .line 122
    .line 123
    move-result-wide v9

    .line 124
    new-instance v11, Ljava/lang/Long;

    .line 125
    .line 126
    invoke-direct {v11, v9, v10}, Ljava/lang/Long;-><init>(J)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4}, Lw9/Q;->E0()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    iput-object v0, p0, Lw9/B0;->a:Ljava/util/Map;

    .line 134
    .line 135
    iput-object v6, p0, Lw9/B0;->b:Ly9/i;

    .line 136
    .line 137
    iput-object v11, p0, Lw9/B0;->c:Ljava/lang/Long;

    .line 138
    .line 139
    iput-object v9, p0, Lw9/B0;->d:Ljava/lang/String;

    .line 140
    .line 141
    iput v3, p0, Lw9/B0;->f:I

    .line 142
    .line 143
    invoke-virtual {v4, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    if-ne v3, v8, :cond_5

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_5
    move-object v12, v9

    .line 151
    move-object v9, v0

    .line 152
    move-object v0, v12

    .line 153
    :goto_1
    check-cast v3, Ljava/lang/String;

    .line 154
    .line 155
    move-object v10, v9

    .line 156
    check-cast v10, Ljava/util/Map;

    .line 157
    .line 158
    iput-object v10, p0, Lw9/B0;->a:Ljava/util/Map;

    .line 159
    .line 160
    iput-object v6, p0, Lw9/B0;->b:Ly9/i;

    .line 161
    .line 162
    iput-object v11, p0, Lw9/B0;->c:Ljava/lang/Long;

    .line 163
    .line 164
    iput-object v0, p0, Lw9/B0;->d:Ljava/lang/String;

    .line 165
    .line 166
    iput-object v3, p0, Lw9/B0;->e:Ljava/lang/String;

    .line 167
    .line 168
    iput v2, p0, Lw9/B0;->f:I

    .line 169
    .line 170
    invoke-virtual {v4, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    if-ne v2, v8, :cond_6

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_6
    move-object v4, v6

    .line 178
    move-object v6, v9

    .line 179
    :goto_2
    check-cast v2, Ljava/lang/String;

    .line 180
    .line 181
    iput-object v5, p0, Lw9/B0;->a:Ljava/util/Map;

    .line 182
    .line 183
    iput-object v5, p0, Lw9/B0;->b:Ly9/i;

    .line 184
    .line 185
    iput-object v5, p0, Lw9/B0;->c:Ljava/lang/Long;

    .line 186
    .line 187
    iput-object v5, p0, Lw9/B0;->d:Ljava/lang/String;

    .line 188
    .line 189
    iput-object v5, p0, Lw9/B0;->e:Ljava/lang/String;

    .line 190
    .line 191
    iput v1, p0, Lw9/B0;->f:I

    .line 192
    .line 193
    iget-object v5, p0, Lw9/B0;->j:Ljava/lang/String;

    .line 194
    .line 195
    move-object v1, v2

    .line 196
    move-object v2, v0

    .line 197
    move-object v0, v4

    .line 198
    move-object v4, v1

    .line 199
    move-object v7, p0

    .line 200
    move-object v1, v11

    .line 201
    invoke-interface/range {v0 .. v7}, Ly9/i;->y(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    if-ne v0, v8, :cond_7

    .line 206
    .line 207
    :goto_3
    return-object v8

    .line 208
    :cond_7
    :goto_4
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 209
    .line 210
    return-object v0

    .line 211
    :cond_8
    return-object v5
.end method
