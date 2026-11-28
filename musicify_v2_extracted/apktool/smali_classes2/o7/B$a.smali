.class public final Lo7/B$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo7/B;->l(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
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
    c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$addCoverRecipeToSession$1"
    f = "CollectionAdapterCallbacksImpl.kt"
    l = {
        0xf1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lo7/B;

.field public final synthetic c:Lcom/apple/android/music/model/CoverArtworkRecipe;


# direct methods
.method public constructor <init>(Lo7/B;Lcom/apple/android/music/model/CoverArtworkRecipe;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo7/B;",
            "Lcom/apple/android/music/model/CoverArtworkRecipe;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lo7/B$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo7/B$a;->b:Lo7/B;

    .line 2
    .line 3
    iput-object p2, p0, Lo7/B$a;->c:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance p1, Lo7/B$a;

    .line 2
    .line 3
    iget-object v0, p0, Lo7/B$a;->b:Lo7/B;

    .line 4
    .line 5
    iget-object p0, p0, Lo7/B$a;->c:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lo7/B$a;-><init>(Lo7/B;Lcom/apple/android/music/model/CoverArtworkRecipe;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo7/B$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lo7/B$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lo7/B$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lo7/B$a;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_4

    .line 31
    .line 32
    move-object v7, p1

    .line 33
    check-cast v7, Lcom/apple/android/medialibrary/library/a;

    .line 34
    .line 35
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-ne p1, v2, :cond_4

    .line 40
    .line 41
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 42
    .line 43
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 44
    .line 45
    iget-object v3, p0, Lo7/B$a;->b:Lo7/B;

    .line 46
    .line 47
    iget-object v3, v3, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 48
    .line 49
    invoke-interface {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-eqz v3, :cond_2

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide v3

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const-wide/16 v3, 0x0

    .line 67
    .line 68
    :goto_0
    new-instance v5, LM6/d;

    .line 69
    .line 70
    invoke-direct {v5, p1, v1, v3, v4}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lo7/B$a;->c:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/model/CoverArtworkRecipe;->pack()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    sget p1, LI6/g;->i:I

    .line 86
    .line 87
    iget-object v6, v7, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 88
    .line 89
    const-string p1, "library"

    .line 90
    .line 91
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string p1, "artworkRecipe"

    .line 95
    .line 96
    invoke-static {v8, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string p1, "operationManager"

    .line 100
    .line 101
    iget-object v1, v7, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 102
    .line 103
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string p1, "idGenerator"

    .line 107
    .line 108
    iget-object v3, v7, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 109
    .line 110
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    move-object p1, v3

    .line 114
    new-instance v3, LI6/g;

    .line 115
    .line 116
    iget-object p1, p1, LE5/b;->a:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    invoke-direct/range {v3 .. v8}, LI6/g;-><init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 128
    .line 129
    sget-object v4, LWh/a;->a:LOh/o;

    .line 130
    .line 131
    new-instance v4, LOh/d;

    .line 132
    .line 133
    invoke-direct {v4, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v4}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    new-instance v4, LG6/i;

    .line 141
    .line 142
    invoke-direct {v4, v3, v1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 143
    .line 144
    .line 145
    new-instance v5, LMh/f;

    .line 146
    .line 147
    invoke-direct {v5, p1, v4}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 148
    .line 149
    .line 150
    new-instance p1, LG6/h;

    .line 151
    .line 152
    invoke-direct {p1, v3, v1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 153
    .line 154
    .line 155
    new-instance v4, LMh/d;

    .line 156
    .line 157
    invoke-direct {v4, v5, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 158
    .line 159
    .line 160
    new-instance p1, LG6/j;

    .line 161
    .line 162
    invoke-direct {p1, v3, v1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 163
    .line 164
    .line 165
    new-instance v1, LMh/g;

    .line 166
    .line 167
    invoke-direct {v1, v4, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_3
    new-instance p1, LA6/b;

    .line 172
    .line 173
    new-instance v1, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    const-string v3, "addItemToPlaylist error, state = "

    .line 176
    .line 177
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    iget-object v3, v7, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 181
    .line 182
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-direct {p1, v1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    :goto_1
    iput v2, p0, Lo7/B$a;->a:I

    .line 197
    .line 198
    invoke-static {v1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    if-ne p0, v0, :cond_4

    .line 203
    .line 204
    return-object v0

    .line 205
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 206
    .line 207
    return-object p0
.end method
