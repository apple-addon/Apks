.class final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->getRecentlySearched()V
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
    c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1"
    f = "MediaApiSearchSessionImpl.kt"
    l = {
        0xf4,
        0xf5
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
.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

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
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto/16 :goto_5

    .line 17
    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getMediaApiSharedPreferences$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ls9/c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-interface {v1}, Ls9/c;->e()Ljava/util/ArrayList;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_0

    .line 46
    :cond_3
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-static {p1, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$setRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/util/List;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 72
    .line 73
    invoke-static {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Ljava/lang/Iterable;

    .line 78
    .line 79
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    :cond_4
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_5

    .line 90
    .line 91
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 96
    .line 97
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-static {v4, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$queryEntityForContentType(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;I)Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-eqz v6, :cond_4

    .line 106
    .line 107
    invoke-interface {p1, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->Companion:Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 112
    .line 113
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 118
    .line 119
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->getScope()LNj/G;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    iput v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->label:I

    .line 124
    .line 125
    invoke-virtual {v1, p1, v4, p0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->queryEntitiesInLibrary(Ljava/util/List;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-ne p1, v0, :cond_6

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_6
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 133
    .line 134
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 135
    .line 136
    invoke-static {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    new-instance v4, Ljava/lang/Integer;

    .line 141
    .line 142
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 143
    .line 144
    .line 145
    new-instance v3, Ljava/lang/Integer;

    .line 146
    .line 147
    invoke-direct {v3, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 148
    .line 149
    .line 150
    filled-new-array {v4, v3}, [Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-static {v3}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->label:I

    .line 159
    .line 160
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 161
    .line 162
    invoke-direct {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 163
    .line 164
    .line 165
    if-eqz v1, :cond_7

    .line 166
    .line 167
    check-cast v1, Ljava/util/Collection;

    .line 168
    .line 169
    const/4 v4, 0x0

    .line 170
    new-array v4, v4, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 171
    .line 172
    invoke-interface {v1, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_7
    const/4 v1, 0x0

    .line 180
    :goto_3
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 181
    .line 182
    .line 183
    sget-object v1, Lbi/z;->a:Lbi/z;

    .line 184
    .line 185
    invoke-static {p1, v2, v3, v1, p0}, LC9/E;->r(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-ne p1, v0, :cond_8

    .line 190
    .line 191
    :goto_4
    return-object v0

    .line 192
    :cond_8
    :goto_5
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 193
    .line 194
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 198
    .line 199
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/util/List;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 204
    .line 205
    .line 206
    if-eqz p1, :cond_9

    .line 207
    .line 208
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 213
    .line 214
    if-eqz p1, :cond_a

    .line 215
    .line 216
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    if-eqz p1, :cond_a

    .line 221
    .line 222
    invoke-static {p1}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    goto :goto_6

    .line 227
    :cond_a
    new-instance p1, Ljava/util/ArrayList;

    .line 228
    .line 229
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 230
    .line 231
    .line 232
    :goto_6
    invoke-static {v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$setRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/util/List;)V

    .line 233
    .line 234
    .line 235
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 236
    .line 237
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$postRecentlySearchedValue(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)V

    .line 238
    .line 239
    .line 240
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 241
    .line 242
    return-object p0
.end method
