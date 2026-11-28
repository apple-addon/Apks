.class final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getEntity(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Landroidx/lifecycle/I<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1"
    f = "MediaApiRepositoryImpl.kt"
    l = {
        0x541,
        0x549,
        0x54c,
        0x54f
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/lifecycle/I;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "",
        "<anonymous>",
        "(Landroidx/lifecycle/I;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $id:Ljava/lang/String;

.field final synthetic $queryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $type:Ljava/lang/String;

.field I$0:I

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$id:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$type:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$queryParams:Ljava/util/Map;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$id:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$type:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$queryParams:Ljava/util/Map;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Landroidx/lifecycle/I;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/I<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Landroidx/lifecycle/I;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->invoke(Landroidx/lifecycle/I;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .line 1
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->label:I

    .line 4
    .line 5
    const/4 v7, 0x4

    .line 6
    const/4 v8, 0x3

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    if-eq v0, v3, :cond_3

    .line 13
    .line 14
    if-eq v0, v2, :cond_2

    .line 15
    .line 16
    if-eq v0, v8, :cond_1

    .line 17
    .line 18
    if-ne v0, v7, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Lp9/c;

    .line 27
    .line 28
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Lp9/c;

    .line 48
    .line 49
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_3

    .line 53
    .line 54
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lp9/c;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Landroidx/lifecycle/I;

    .line 61
    .line 62
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v9, v0

    .line 66
    move-object/from16 v0, p1

    .line 67
    .line 68
    goto/16 :goto_2

    .line 69
    .line 70
    :cond_3
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->I$0:I

    .line 71
    .line 72
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$2:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 75
    .line 76
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v9, Lp9/c;

    .line 79
    .line 80
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v10, Landroidx/lifecycle/I;

    .line 83
    .line 84
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    move-object v10, v0

    .line 94
    check-cast v10, Landroidx/lifecycle/I;

    .line 95
    .line 96
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getCache$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$id:Ljava/lang/String;

    .line 107
    .line 108
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$type:Ljava/lang/String;

    .line 109
    .line 110
    iget-object v11, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$queryParams:Ljava/util/Map;

    .line 111
    .line 112
    invoke-virtual {v11}, Ljava/lang/Object;->hashCode()I

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    invoke-interface {v9, v11, v0, v4}, Lp9/c;->e(ILjava/lang/String;Ljava/lang/String;)Lp9/a;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0}, LC9/G;->b(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    if-eqz v4, :cond_8

    .line 129
    .line 130
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 131
    .line 132
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    iput-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 136
    .line 137
    iput-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 138
    .line 139
    iput-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$2:Ljava/lang/Object;

    .line 140
    .line 141
    iput v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->I$0:I

    .line 142
    .line 143
    iput v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->label:I

    .line 144
    .line 145
    invoke-interface {v10, v4, p0}, Landroidx/lifecycle/I;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-ne v0, v6, :cond_5

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_5
    move v0, v1

    .line 153
    :goto_0
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getExpiration()Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    if-eqz v4, :cond_6

    .line 158
    .line 159
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 160
    .line 161
    .line 162
    move-result-wide v11

    .line 163
    goto :goto_1

    .line 164
    :cond_6
    const-wide/16 v11, 0x0

    .line 165
    .line 166
    :goto_1
    invoke-static {}, LC9/G;->e()J

    .line 167
    .line 168
    .line 169
    move-result-wide v13

    .line 170
    cmp-long v4, v11, v13

    .line 171
    .line 172
    if-gez v4, :cond_7

    .line 173
    .line 174
    move v1, v3

    .line 175
    :cond_7
    move v3, v0

    .line 176
    :cond_8
    if-nez v1, :cond_9

    .line 177
    .line 178
    if-eqz v3, :cond_d

    .line 179
    .line 180
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 181
    .line 182
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getMediaApi(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lw9/a;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$type:Ljava/lang/String;

    .line 187
    .line 188
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$id:Ljava/lang/String;

    .line 189
    .line 190
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->$queryParams:Ljava/util/Map;

    .line 191
    .line 192
    iput-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 193
    .line 194
    iput-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 195
    .line 196
    const/4 v11, 0x0

    .line 197
    iput-object v11, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$2:Ljava/lang/Object;

    .line 198
    .line 199
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->label:I

    .line 200
    .line 201
    move-object v2, v3

    .line 202
    const-string v3, ""

    .line 203
    .line 204
    move-object v5, p0

    .line 205
    invoke-interface/range {v0 .. v5}, Lw9/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    if-ne v0, v6, :cond_a

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_a
    move-object v1, v10

    .line 213
    :goto_2
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 214
    .line 215
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 216
    .line 217
    invoke-static {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    iput-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 221
    .line 222
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 223
    .line 224
    iput v8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->label:I

    .line 225
    .line 226
    invoke-interface {v1, v0, p0}, Landroidx/lifecycle/I;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    if-ne v1, v6, :cond_b

    .line 231
    .line 232
    goto :goto_4

    .line 233
    :cond_b
    move-object v1, v9

    .line 234
    :goto_3
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 235
    .line 236
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$0:Ljava/lang/Object;

    .line 237
    .line 238
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->L$1:Ljava/lang/Object;

    .line 239
    .line 240
    iput v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;->label:I

    .line 241
    .line 242
    invoke-static {v2, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$trimCacheIfNeeded(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    if-ne v2, v6, :cond_c

    .line 247
    .line 248
    :goto_4
    return-object v6

    .line 249
    :cond_c
    :goto_5
    invoke-static {v0}, LC9/G;->s(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/ArrayList;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_d

    .line 262
    .line 263
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    check-cast v2, Lp9/a;

    .line 268
    .line 269
    invoke-interface {v1, v2}, Lp9/c;->a(Lp9/a;)V

    .line 270
    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 274
    .line 275
    return-object v0
.end method
