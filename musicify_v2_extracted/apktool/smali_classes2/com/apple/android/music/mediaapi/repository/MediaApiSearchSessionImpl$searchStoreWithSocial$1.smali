.class final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchStoreWithSocial(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1"
    f = "MediaApiSearchSessionImpl.kt"
    l = {
        0xa3,
        0xa4,
        0xb1
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $searchTerm:Ljava/lang/String;

.field final synthetic $socialQueryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $storeQueryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field J$0:J

.field J$1:J

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$searchTerm:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$storeQueryParams:Ljava/util/Map;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$socialQueryParams:Ljava/util/Map;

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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$searchTerm:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$storeQueryParams:Ljava/util/Map;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$socialQueryParams:Ljava/util/Map;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v5, :cond_2

    .line 12
    .line 13
    if-eq v1, v4, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    move-object v1, v0

    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    iget-wide v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->J$0:J

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_2
    iget-wide v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->J$0:J

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, LNj/N;

    .line 51
    .line 52
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, LNj/G;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 78
    .line 79
    invoke-static {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getMediaApiSharedPreferences$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ls9/c;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    invoke-interface {v1}, Ls9/c;->d()Z

    .line 86
    .line 87
    .line 88
    :cond_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 96
    .line 97
    .line 98
    move-result-wide v6

    .line 99
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1$storeSearchResponse$1;

    .line 100
    .line 101
    iget-object v8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 102
    .line 103
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$searchTerm:Ljava/lang/String;

    .line 104
    .line 105
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$storeQueryParams:Ljava/util/Map;

    .line 106
    .line 107
    invoke-direct {v1, v8, v9, v10, v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1$storeSearchResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1, v3, v3, v1, v2}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    new-instance v8, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1;

    .line 115
    .line 116
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 117
    .line 118
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$searchTerm:Ljava/lang/String;

    .line 119
    .line 120
    iget-object v11, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->$socialQueryParams:Ljava/util/Map;

    .line 121
    .line 122
    invoke-direct {v8, v9, v10, v11, v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 123
    .line 124
    .line 125
    invoke-static {p1, v3, v3, v8, v2}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 130
    .line 131
    iput-wide v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->J$0:J

    .line 132
    .line 133
    iput v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->label:I

    .line 134
    .line 135
    invoke-virtual {v1, p0}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-ne v1, v0, :cond_5

    .line 140
    .line 141
    goto/16 :goto_4

    .line 142
    .line 143
    :cond_5
    move-object v12, v1

    .line 144
    move-object v1, p1

    .line 145
    move-object p1, v12

    .line 146
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 147
    .line 148
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 149
    .line 150
    iput-wide v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->J$0:J

    .line 151
    .line 152
    iput v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->label:I

    .line 153
    .line 154
    invoke-interface {v1, p0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    if-ne v1, v0, :cond_6

    .line 159
    .line 160
    goto/16 :goto_4

    .line 161
    .line 162
    :cond_6
    move-object v12, v1

    .line 163
    move-object v1, p1

    .line 164
    move-object p1, v12

    .line 165
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 166
    .line 167
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    if-eqz p1, :cond_7

    .line 171
    .line 172
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    if-eqz v4, :cond_7

    .line 177
    .line 178
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getProfile()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    if-eqz v4, :cond_7

    .line 183
    .line 184
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    if-eqz v4, :cond_7

    .line 189
    .line 190
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    new-instance v8, Ljava/lang/Integer;

    .line 195
    .line 196
    invoke-direct {v8, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 197
    .line 198
    .line 199
    :cond_7
    if-eqz p1, :cond_8

    .line 200
    .line 201
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    if-eqz v4, :cond_8

    .line 206
    .line 207
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    if-eqz v4, :cond_8

    .line 212
    .line 213
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    if-eqz v4, :cond_8

    .line 218
    .line 219
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    new-instance v8, Ljava/lang/Integer;

    .line 224
    .line 225
    invoke-direct {v8, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 226
    .line 227
    .line 228
    :cond_8
    invoke-static {}, LA/b;->g()Z

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    if-eqz v4, :cond_a

    .line 233
    .line 234
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 235
    .line 236
    invoke-static {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getMediaApiSharedPreferences$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ls9/c;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    if-eqz v4, :cond_a

    .line 241
    .line 242
    invoke-interface {v4}, Ls9/c;->d()Z

    .line 243
    .line 244
    .line 245
    move-result v4

    .line 246
    if-ne v4, v5, :cond_a

    .line 247
    .line 248
    if-eqz v1, :cond_a

    .line 249
    .line 250
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    if-eqz v4, :cond_a

    .line 255
    .line 256
    if-eqz p1, :cond_9

    .line 257
    .line 258
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    if-eqz v5, :cond_9

    .line 263
    .line 264
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 265
    .line 266
    .line 267
    move-result-object v5

    .line 268
    goto :goto_2

    .line 269
    :cond_9
    move-object v5, v3

    .line 270
    :goto_2
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setShared_top(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 271
    .line 272
    .line 273
    :cond_a
    if-eqz v1, :cond_c

    .line 274
    .line 275
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    if-eqz v4, :cond_c

    .line 280
    .line 281
    if-eqz p1, :cond_b

    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    if-eqz v5, :cond_b

    .line 288
    .line 289
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getProfile()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    goto :goto_3

    .line 294
    :cond_b
    move-object v5, v3

    .line 295
    :goto_3
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setProfile(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 296
    .line 297
    .line 298
    :cond_c
    if-eqz v1, :cond_e

    .line 299
    .line 300
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    if-eqz v4, :cond_e

    .line 305
    .line 306
    if-eqz p1, :cond_d

    .line 307
    .line 308
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    if-eqz p1, :cond_d

    .line 313
    .line 314
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    :cond_d
    invoke-virtual {v4, v3}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setShared_playlist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 319
    .line 320
    .line 321
    :cond_e
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 322
    .line 323
    .line 324
    move-result-wide v3

    .line 325
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->Companion:Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 326
    .line 327
    iget-object v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 328
    .line 329
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->getScope()LNj/G;

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->L$0:Ljava/lang/Object;

    .line 334
    .line 335
    iput-wide v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->J$0:J

    .line 336
    .line 337
    iput-wide v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->J$1:J

    .line 338
    .line 339
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->label:I

    .line 340
    .line 341
    invoke-virtual {p1, v1, v5, p0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->mergeStoreResultsWithLibrary(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    if-ne p1, v0, :cond_f

    .line 346
    .line 347
    :goto_4
    return-object v0

    .line 348
    :cond_f
    :goto_5
    move-object v3, p1

    .line 349
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 350
    .line 351
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 355
    .line 356
    .line 357
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 361
    .line 362
    .line 363
    if-eqz v3, :cond_10

    .line 364
    .line 365
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 366
    .line 367
    sget-object v4, Lz9/f;->NONE:Lz9/f;

    .line 368
    .line 369
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;->STORE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 370
    .line 371
    const/4 v8, 0x0

    .line 372
    const/4 v6, 0x0

    .line 373
    const/16 v7, 0x8

    .line 374
    .line 375
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postSearchCatalogueResults$default(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;ILjava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    goto :goto_6

    .line 379
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 380
    .line 381
    sget-object v2, Lz9/f;->NONE:Lz9/f;

    .line 382
    .line 383
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;->STORE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 384
    .line 385
    const/4 v6, 0x0

    .line 386
    const/4 v4, 0x0

    .line 387
    const/16 v5, 0x8

    .line 388
    .line 389
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postSearchCatalogueResults$default(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;ILjava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 393
    .line 394
    return-object p0
.end method
