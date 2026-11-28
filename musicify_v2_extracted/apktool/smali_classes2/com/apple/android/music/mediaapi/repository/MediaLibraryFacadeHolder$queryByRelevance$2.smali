.class final Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryByRelevance(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$WhenMappings;
    }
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
    c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2"
    f = "MediaLibraryFacadeHolder.kt"
    l = {
        0xc2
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
.field final synthetic $asyncOperationsMap:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "LNj/N<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;>;"
        }
    .end annotation
.end field

.field final synthetic $distinctEntityTypes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $results:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;


# direct methods
.method public constructor <init>(Ljava/util/List;Lkotlin/jvm/internal/F;Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            ">;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "LNj/N<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;>;",
            "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$distinctEntityTypes:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$asyncOperationsMap:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$results:Lkotlin/jvm/internal/F;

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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$distinctEntityTypes:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$asyncOperationsMap:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$results:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;-><init>(Ljava/util/List;Lkotlin/jvm/internal/F;Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$2:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/Map$Entry;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$1:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Ljava/util/Iterator;

    .line 17
    .line 18
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$0:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, Lkotlin/jvm/internal/F;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LNj/G;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$distinctEntityTypes:Ljava/util/List;

    .line 43
    .line 44
    check-cast v1, Ljava/lang/Iterable;

    .line 45
    .line 46
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$asyncOperationsMap:Lkotlin/jvm/internal/F;

    .line 47
    .line 48
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_6

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 65
    .line 66
    sget-object v6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 67
    .line 68
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    aget v6, v6, v7

    .line 73
    .line 74
    const/4 v7, 0x2

    .line 75
    const/4 v8, 0x0

    .line 76
    if-eq v6, v2, :cond_5

    .line 77
    .line 78
    if-eq v6, v7, :cond_4

    .line 79
    .line 80
    const/4 v9, 0x3

    .line 81
    if-eq v6, v9, :cond_3

    .line 82
    .line 83
    const/4 v9, 0x4

    .line 84
    if-eq v6, v9, :cond_2

    .line 85
    .line 86
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->access$getTAG$cp()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    new-instance v7, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v8, "Unknown EntityType: "

    .line 93
    .line 94
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-static {v6, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    invoke-static {v5}, LNj/K;->c(I)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_2
    iget-object v6, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v6, Ljava/util/Map;

    .line 115
    .line 116
    sget-object v9, LNj/Y;->a:LXj/c;

    .line 117
    .line 118
    sget-object v9, LXj/b;->b:LXj/b;

    .line 119
    .line 120
    new-instance v10, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$4;

    .line 121
    .line 122
    invoke-direct {v10, v4, v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$4;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 123
    .line 124
    .line 125
    invoke-static {p1, v9, v8, v10, v7}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    invoke-interface {v6, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_3
    iget-object v6, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v6, Ljava/util/Map;

    .line 136
    .line 137
    sget-object v9, LNj/Y;->a:LXj/c;

    .line 138
    .line 139
    sget-object v9, LXj/b;->b:LXj/b;

    .line 140
    .line 141
    new-instance v10, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$3;

    .line 142
    .line 143
    invoke-direct {v10, v4, v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$3;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 144
    .line 145
    .line 146
    invoke-static {p1, v9, v8, v10, v7}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    invoke-interface {v6, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_4
    iget-object v6, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v6, Ljava/util/Map;

    .line 157
    .line 158
    sget-object v9, LNj/Y;->a:LXj/c;

    .line 159
    .line 160
    sget-object v9, LXj/b;->b:LXj/b;

    .line 161
    .line 162
    new-instance v10, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$2;

    .line 163
    .line 164
    invoke-direct {v10, v4, v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 165
    .line 166
    .line 167
    invoke-static {p1, v9, v8, v10, v7}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    invoke-interface {v6, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_5
    iget-object v6, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v6, Ljava/util/Map;

    .line 178
    .line 179
    sget-object v9, LNj/Y;->a:LXj/c;

    .line 180
    .line 181
    sget-object v9, LXj/b;->b:LXj/b;

    .line 182
    .line 183
    new-instance v10, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$1;

    .line 184
    .line 185
    invoke-direct {v10, v4, v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2$1$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 186
    .line 187
    .line 188
    invoke-static {p1, v9, v8, v10, v7}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    invoke-interface {v6, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    goto/16 :goto_0

    .line 196
    .line 197
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$asyncOperationsMap:Lkotlin/jvm/internal/F;

    .line 198
    .line 199
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast p1, Ljava/util/Map;

    .line 202
    .line 203
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->$results:Lkotlin/jvm/internal/F;

    .line 204
    .line 205
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    move-object v3, p1

    .line 214
    move-object v4, v1

    .line 215
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    if-eqz p1, :cond_8

    .line 220
    .line 221
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    move-object v1, p1

    .line 226
    check-cast v1, Ljava/util/Map$Entry;

    .line 227
    .line 228
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    check-cast p1, LNj/N;

    .line 233
    .line 234
    iput-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$0:Ljava/lang/Object;

    .line 235
    .line 236
    iput-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$1:Ljava/lang/Object;

    .line 237
    .line 238
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->L$2:Ljava/lang/Object;

    .line 239
    .line 240
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;->label:I

    .line 241
    .line 242
    invoke-interface {p1, p0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    if-ne p1, v0, :cond_7

    .line 247
    .line 248
    return-object v0

    .line 249
    :cond_7
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 250
    .line 251
    iget-object v5, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v5, Ljava/util/Map;

    .line 254
    .line 255
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-interface {v5, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object p0
.end method
