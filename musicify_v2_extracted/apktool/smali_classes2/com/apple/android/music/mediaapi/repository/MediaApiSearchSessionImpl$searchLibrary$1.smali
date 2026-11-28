.class final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchLibrary(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V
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
    c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1"
    f = "MediaApiSearchSessionImpl.kt"
    l = {
        0x56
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
.field final synthetic $entityType:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field final synthetic $mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

.field final synthetic $mediaLibraryQueryParams:LN6/g;

.field final synthetic $searchTerm:Ljava/lang/String;

.field J$0:J

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;


# direct methods
.method public constructor <init>(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LN6/g;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaLibraryQueryParams:LN6/g;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$entityType:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic c(Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->invokeSuspend$lambda$0(Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$0(Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$searchTerm:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaLibraryQueryParams:LN6/g;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$entityType:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;-><init>(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaLibraryQueryParams:LN6/g;

    .line 35
    .line 36
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    iget-object v8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$searchTerm:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaLibraryQueryParams:LN6/g;

    .line 48
    .line 49
    iget-object v12, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$entityType:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 50
    .line 51
    move-object v10, p1

    .line 52
    check-cast v10, Lcom/apple/android/medialibrary/library/a;

    .line 53
    .line 54
    invoke-virtual {v10}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    iget-object v7, v10, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 61
    .line 62
    sget p1, LF6/o;->j:I

    .line 63
    .line 64
    const-string p1, "library"

    .line 65
    .line 66
    invoke-static {v7, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string p1, "searchPattern"

    .line 70
    .line 71
    invoke-static {v8, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string p1, "params"

    .line 75
    .line 76
    invoke-static {v9, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string p1, "idGenerator"

    .line 80
    .line 81
    iget-object v1, v10, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 82
    .line 83
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p1, "entityType"

    .line 87
    .line 88
    invoke-static {v12, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v6, LF6/o;

    .line 92
    .line 93
    iget-object p1, v1, LE5/b;->a:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    invoke-direct/range {v6 .. v12}, LF6/o;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/a;ILcom/apple/android/medialibrary/library/MediaLibrary$e;)V

    .line 102
    .line 103
    .line 104
    sget-object p1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 105
    .line 106
    sget-object v1, LWh/a;->a:LOh/o;

    .line 107
    .line 108
    new-instance v1, LOh/d;

    .line 109
    .line 110
    invoke-direct {v1, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v6, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    new-instance v1, LG6/i;

    .line 118
    .line 119
    iget-object v7, v10, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 120
    .line 121
    invoke-direct {v1, v6, v7}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 122
    .line 123
    .line 124
    new-instance v8, LMh/f;

    .line 125
    .line 126
    invoke-direct {v8, p1, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 127
    .line 128
    .line 129
    new-instance p1, LG6/h;

    .line 130
    .line 131
    invoke-direct {p1, v6, v7}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 132
    .line 133
    .line 134
    new-instance v1, LMh/d;

    .line 135
    .line 136
    invoke-direct {v1, v8, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 137
    .line 138
    .line 139
    new-instance p1, LG6/j;

    .line 140
    .line 141
    invoke-direct {p1, v6, v7}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 142
    .line 143
    .line 144
    new-instance v6, LMh/g;

    .line 145
    .line 146
    invoke-direct {v6, v1, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_2
    new-instance p1, LA6/b;

    .line 151
    .line 152
    new-instance v1, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v6, "searchForPattern error, state = "

    .line 155
    .line 156
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    iget-object v6, v10, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 160
    .line 161
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-direct {p1, v1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    goto :goto_0

    .line 176
    :cond_3
    move-object v6, v3

    .line 177
    :goto_0
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/a;

    .line 178
    .line 179
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 180
    .line 181
    .line 182
    iput-wide v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->J$0:J

    .line 183
    .line 184
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->label:I

    .line 185
    .line 186
    invoke-static {v6, p1, p0}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    if-ne p1, v0, :cond_4

    .line 191
    .line 192
    return-object v0

    .line 193
    :cond_4
    :goto_1
    check-cast p1, Lcom/apple/android/medialibrary/results/n;

    .line 194
    .line 195
    if-nez p1, :cond_5

    .line 196
    .line 197
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 201
    .line 202
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 203
    .line 204
    const/4 v5, 0x0

    .line 205
    const/4 v6, 0x0

    .line 206
    const/4 v1, 0x0

    .line 207
    const/4 v2, 0x0

    .line 208
    const/4 v3, 0x0

    .line 209
    const/4 v4, 0x0

    .line 210
    const/16 v7, 0x3f

    .line 211
    .line 212
    const/4 v8, 0x0

    .line 213
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 214
    .line 215
    .line 216
    const-string v1, "Search For Pattern has failed"

    .line 217
    .line 218
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/Error;->setTitle(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setError(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 222
    .line 223
    .line 224
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 225
    .line 226
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 227
    .line 228
    invoke-static {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 229
    .line 230
    .line 231
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 232
    .line 233
    return-object p0

    .line 234
    :cond_5
    iget-object v0, p1, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 235
    .line 236
    if-eqz v0, :cond_6

    .line 237
    .line 238
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->size()J

    .line 239
    .line 240
    .line 241
    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 242
    .line 243
    .line 244
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 248
    .line 249
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getLastSearchedTerm$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 253
    .line 254
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getLastSearchedTerm$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    iget-object v1, p1, Lcom/apple/android/medialibrary/results/n;->a:Ljava/lang/String;

    .line 259
    .line 260
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_b

    .line 265
    .line 266
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;

    .line 270
    .line 271
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;->transformSearchResultsToMediaApi(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 276
    .line 277
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$searchTerm:Ljava/lang/String;

    .line 278
    .line 279
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchTerm(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 283
    .line 284
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 285
    .line 286
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchSessionType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V

    .line 287
    .line 288
    .line 289
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 290
    .line 291
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setResults(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V

    .line 292
    .line 293
    .line 294
    iget-object v0, p1, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 295
    .line 296
    if-eqz v0, :cond_7

    .line 297
    .line 298
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->clear()V

    .line 299
    .line 300
    .line 301
    iget-object v0, p1, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 302
    .line 303
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 304
    .line 305
    .line 306
    iput-object v3, p1, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 307
    .line 308
    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 309
    .line 310
    .line 311
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 318
    .line 319
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getLibraryResultsJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LNj/r0;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    if-eqz p1, :cond_8

    .line 324
    .line 325
    invoke-interface {p1}, LNj/r0;->isActive()Z

    .line 326
    .line 327
    .line 328
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 329
    .line 330
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getLibraryResultsJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LNj/r0;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    if-eqz p1, :cond_a

    .line 335
    .line 336
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 337
    .line 338
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getLibraryResultsJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LNj/r0;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    if-eqz p1, :cond_9

    .line 343
    .line 344
    invoke-interface {p1}, LNj/r0;->isActive()Z

    .line 345
    .line 346
    .line 347
    move-result p1

    .line 348
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    :cond_9
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 356
    .line 357
    .line 358
    move-result p1

    .line 359
    if-eqz p1, :cond_a

    .line 360
    .line 361
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 365
    .line 366
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->$mediaApiSearchResultsResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 367
    .line 368
    invoke-static {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 369
    .line 370
    .line 371
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 372
    .line 373
    goto :goto_2

    .line 374
    :cond_a
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object p0

    .line 378
    const-string p1, "search job has ben cancelled"

    .line 379
    .line 380
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 381
    .line 382
    .line 383
    move-result p0

    .line 384
    invoke-static {p0}, LNj/K;->c(I)V

    .line 385
    .line 386
    .line 387
    goto :goto_2

    .line 388
    :cond_b
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object p0

    .line 392
    new-instance p1, Ljava/lang/StringBuilder;

    .line 393
    .line 394
    const-string v0, "Not processing old search results "

    .line 395
    .line 396
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 407
    .line 408
    .line 409
    move-result p0

    .line 410
    invoke-static {p0}, LNj/K;->c(I)V

    .line 411
    .line 412
    .line 413
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 414
    .line 415
    return-object p0
.end method
