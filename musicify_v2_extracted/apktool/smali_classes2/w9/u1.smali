.class public final Lw9/u1;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSyllableLyrics$apiCall$1"
    f = "MediaApiImpl.kt"
    l = {
        0x1a8,
        0x1a9,
        0x1a5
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

.field public final synthetic g:[Ljava/lang/String;

.field public final synthetic h:[Ljava/lang/String;

.field public final synthetic j:Lw9/Q;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>([Ljava/lang/String;[Ljava/lang/String;Lw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/u1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/u1;->g:[Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/u1;->h:[Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/u1;->j:Lw9/Q;

    .line 6
    .line 7
    iput-object p4, p0, Lw9/u1;->k:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lw9/u1;

    .line 2
    .line 3
    iget-object v3, p0, Lw9/u1;->j:Lw9/Q;

    .line 4
    .line 5
    iget-object v4, p0, Lw9/u1;->k:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lw9/u1;->g:[Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lw9/u1;->h:[Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lw9/u1;-><init>([Ljava/lang/String;[Ljava/lang/String;Lw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/u1;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/u1;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/u1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v7, Lw9/u1;->f:I

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x1

    .line 10
    iget-object v4, v7, Lw9/u1;->j:Lw9/Q;

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    if-eq v0, v3, :cond_2

    .line 16
    .line 17
    if-eq v0, v2, :cond_1

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    move-object/from16 v0, p1

    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :cond_1
    iget-object v0, v7, Lw9/u1;->e:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v2, v7, Lw9/u1;->d:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, v7, Lw9/u1;->c:Ljava/lang/Long;

    .line 41
    .line 42
    iget-object v4, v7, Lw9/u1;->b:Ly9/i;

    .line 43
    .line 44
    iget-object v6, v7, Lw9/u1;->a:Ljava/util/Map;

    .line 45
    .line 46
    check-cast v6, Ljava/util/Map;

    .line 47
    .line 48
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v11, v3

    .line 52
    move-object v3, v0

    .line 53
    move-object v0, v2

    .line 54
    move-object/from16 v2, p1

    .line 55
    .line 56
    goto/16 :goto_3

    .line 57
    .line 58
    :cond_2
    iget-object v0, v7, Lw9/u1;->d:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v3, v7, Lw9/u1;->c:Ljava/lang/Long;

    .line 61
    .line 62
    iget-object v6, v7, Lw9/u1;->b:Ly9/i;

    .line 63
    .line 64
    iget-object v9, v7, Lw9/u1;->a:Ljava/util/Map;

    .line 65
    .line 66
    check-cast v9, Ljava/util/Map;

    .line 67
    .line 68
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    move-object v11, v3

    .line 72
    move-object/from16 v3, p1

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 81
    .line 82
    .line 83
    iget-object v9, v7, Lw9/u1;->g:[Ljava/lang/String;

    .line 84
    .line 85
    array-length v6, v9

    .line 86
    if-nez v6, :cond_4

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_4
    const/4 v12, 0x0

    .line 90
    const/4 v13, 0x0

    .line 91
    const-string v10, ","

    .line 92
    .line 93
    const/4 v11, 0x0

    .line 94
    const/16 v14, 0x3e

    .line 95
    .line 96
    invoke-static/range {v9 .. v14}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    const-string v9, "l[lyrics]"

    .line 101
    .line 102
    invoke-interface {v0, v9, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    :goto_0
    iget-object v6, v7, Lw9/u1;->h:[Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v6, :cond_6

    .line 108
    .line 109
    array-length v6, v6

    .line 110
    if-nez v6, :cond_5

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    const-string v6, "extend"

    .line 114
    .line 115
    const-string v9, "ttmlLocalizations"

    .line 116
    .line 117
    invoke-interface {v0, v6, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    const/4 v13, 0x0

    .line 121
    const/4 v14, 0x0

    .line 122
    iget-object v10, v7, Lw9/u1;->h:[Ljava/lang/String;

    .line 123
    .line 124
    const-string v11, ","

    .line 125
    .line 126
    const/4 v12, 0x0

    .line 127
    const/16 v15, 0x3e

    .line 128
    .line 129
    invoke-static/range {v10 .. v15}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    const-string v9, "l[script]"

    .line 134
    .line 135
    invoke-interface {v0, v9, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    :cond_6
    :goto_1
    iget-object v6, v4, Lw9/Q;->e:Lx9/P0;

    .line 139
    .line 140
    if-eqz v6, :cond_a

    .line 141
    .line 142
    invoke-static {}, Lw9/Q;->v0()J

    .line 143
    .line 144
    .line 145
    move-result-wide v9

    .line 146
    new-instance v11, Ljava/lang/Long;

    .line 147
    .line 148
    invoke-direct {v11, v9, v10}, Ljava/lang/Long;-><init>(J)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4}, Lw9/Q;->E0()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    iput-object v0, v7, Lw9/u1;->a:Ljava/util/Map;

    .line 156
    .line 157
    iput-object v6, v7, Lw9/u1;->b:Ly9/i;

    .line 158
    .line 159
    iput-object v11, v7, Lw9/u1;->c:Ljava/lang/Long;

    .line 160
    .line 161
    iput-object v9, v7, Lw9/u1;->d:Ljava/lang/String;

    .line 162
    .line 163
    iput v3, v7, Lw9/u1;->f:I

    .line 164
    .line 165
    invoke-virtual {v4, v7}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    if-ne v3, v8, :cond_7

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_7
    move-object/from16 v16, v9

    .line 173
    .line 174
    move-object v9, v0

    .line 175
    move-object/from16 v0, v16

    .line 176
    .line 177
    :goto_2
    check-cast v3, Ljava/lang/String;

    .line 178
    .line 179
    move-object v10, v9

    .line 180
    check-cast v10, Ljava/util/Map;

    .line 181
    .line 182
    iput-object v10, v7, Lw9/u1;->a:Ljava/util/Map;

    .line 183
    .line 184
    iput-object v6, v7, Lw9/u1;->b:Ly9/i;

    .line 185
    .line 186
    iput-object v11, v7, Lw9/u1;->c:Ljava/lang/Long;

    .line 187
    .line 188
    iput-object v0, v7, Lw9/u1;->d:Ljava/lang/String;

    .line 189
    .line 190
    iput-object v3, v7, Lw9/u1;->e:Ljava/lang/String;

    .line 191
    .line 192
    iput v2, v7, Lw9/u1;->f:I

    .line 193
    .line 194
    invoke-virtual {v4, v7}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    if-ne v2, v8, :cond_8

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_8
    move-object v4, v6

    .line 202
    move-object v6, v9

    .line 203
    :goto_3
    check-cast v2, Ljava/lang/String;

    .line 204
    .line 205
    iput-object v5, v7, Lw9/u1;->a:Ljava/util/Map;

    .line 206
    .line 207
    iput-object v5, v7, Lw9/u1;->b:Ly9/i;

    .line 208
    .line 209
    iput-object v5, v7, Lw9/u1;->c:Ljava/lang/Long;

    .line 210
    .line 211
    iput-object v5, v7, Lw9/u1;->d:Ljava/lang/String;

    .line 212
    .line 213
    iput-object v5, v7, Lw9/u1;->e:Ljava/lang/String;

    .line 214
    .line 215
    iput v1, v7, Lw9/u1;->f:I

    .line 216
    .line 217
    iget-object v5, v7, Lw9/u1;->k:Ljava/lang/String;

    .line 218
    .line 219
    move-object v1, v2

    .line 220
    move-object v2, v0

    .line 221
    move-object v0, v4

    .line 222
    move-object v4, v1

    .line 223
    move-object v1, v11

    .line 224
    invoke-interface/range {v0 .. v7}, Ly9/i;->x(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    if-ne v0, v8, :cond_9

    .line 229
    .line 230
    :goto_4
    return-object v8

    .line 231
    :cond_9
    :goto_5
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 232
    .line 233
    return-object v0

    .line 234
    :cond_a
    return-object v5
.end method
