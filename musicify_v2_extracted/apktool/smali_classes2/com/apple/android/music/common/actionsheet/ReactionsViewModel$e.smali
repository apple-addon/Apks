.class public final Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->updateReaction(Ljava/lang/String;)V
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
    c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$updateReaction$2"
    f = "ReactionsViewModel.kt"
    l = {
        0xc9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->b:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->c:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->b:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;-><init>(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->a:I

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->b:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    if-ne v2, v4, :cond_0

    .line 13
    .line 14
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v0, p1

    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_2
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 45
    .line 46
    sget-object v6, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 47
    .line 48
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getPlaylistPersistentId()J

    .line 49
    .line 50
    .line 51
    move-result-wide v7

    .line 52
    new-instance v11, LM6/d;

    .line 53
    .line 54
    invoke-direct {v11, v5, v6, v7, v8}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getTrack()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    const/4 v7, 0x0

    .line 62
    if-eqz v5, :cond_3

    .line 63
    .line 64
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    move-object v5, v7

    .line 70
    :goto_0
    instance-of v8, v5, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 71
    .line 72
    if-eqz v8, :cond_4

    .line 73
    .line 74
    move-object v7, v5

    .line 75
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 76
    .line 77
    :cond_4
    if-eqz v7, :cond_5

    .line 78
    .line 79
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlaylistItemPersistentId()Ljava/lang/Long;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    if-eqz v5, :cond_5

    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 86
    .line 87
    .line 88
    move-result-wide v7

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getTrackPlaylistItemPid()J

    .line 91
    .line 92
    .line 93
    move-result-wide v7

    .line 94
    :goto_1
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainerItem:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 95
    .line 96
    new-instance v12, LM6/d;

    .line 97
    .line 98
    invoke-direct {v12, v5, v6, v7, v8}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 99
    .line 100
    .line 101
    invoke-static {v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->access$getCurrentUserProfileId$p(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    iget-object v5, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->c:Ljava/lang/String;

    .line 106
    .line 107
    if-nez v5, :cond_6

    .line 108
    .line 109
    const-string v5, ""

    .line 110
    .line 111
    :cond_6
    move-object v14, v5

    .line 112
    move-object v15, v2

    .line 113
    check-cast v15, Lcom/apple/android/medialibrary/library/a;

    .line 114
    .line 115
    invoke-virtual {v15}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_7

    .line 120
    .line 121
    sget v2, LI6/z;->k:I

    .line 122
    .line 123
    iget-object v10, v15, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 124
    .line 125
    const-string v2, "library"

    .line 126
    .line 127
    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const-string v2, "profileId"

    .line 131
    .line 132
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    const-string v2, "operationManager"

    .line 136
    .line 137
    iget-object v5, v15, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 138
    .line 139
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v2, "idGenerator"

    .line 143
    .line 144
    iget-object v6, v15, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 145
    .line 146
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    new-instance v9, LI6/z;

    .line 150
    .line 151
    iget-object v2, v6, LE5/b;->a:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 154
    .line 155
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 156
    .line 157
    .line 158
    move-result v16

    .line 159
    invoke-direct/range {v9 .. v16}, LI6/z;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;LM6/d;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/medialibrary/library/a;I)V

    .line 160
    .line 161
    .line 162
    sget-object v2, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 163
    .line 164
    sget-object v6, LWh/a;->a:LOh/o;

    .line 165
    .line 166
    new-instance v6, LOh/d;

    .line 167
    .line 168
    invoke-direct {v6, v2}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v9, v6}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    new-instance v6, LG6/i;

    .line 176
    .line 177
    invoke-direct {v6, v9, v5}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 178
    .line 179
    .line 180
    new-instance v7, LMh/f;

    .line 181
    .line 182
    invoke-direct {v7, v2, v6}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 183
    .line 184
    .line 185
    new-instance v2, LG6/h;

    .line 186
    .line 187
    invoke-direct {v2, v9, v5}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 188
    .line 189
    .line 190
    new-instance v6, LMh/d;

    .line 191
    .line 192
    invoke-direct {v6, v7, v2}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 193
    .line 194
    .line 195
    new-instance v2, LG6/j;

    .line 196
    .line 197
    invoke-direct {v2, v9, v5}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 198
    .line 199
    .line 200
    new-instance v5, LMh/g;

    .line 201
    .line 202
    invoke-direct {v5, v6, v2}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 203
    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_7
    new-instance v2, LA6/b;

    .line 207
    .line 208
    new-instance v5, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const-string v6, "ReactionToPlaylistItem error, state = "

    .line 211
    .line 212
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    iget-object v6, v15, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 216
    .line 217
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-direct {v2, v5}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-static {v2}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    :goto_2
    iput v4, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;->a:I

    .line 232
    .line 233
    invoke-static {v5, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    if-ne v0, v1, :cond_8

    .line 238
    .line 239
    return-object v1

    .line 240
    :cond_8
    :goto_3
    const-string v1, "toSuspendable(...)"

    .line 241
    .line 242
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    check-cast v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 246
    .line 247
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 258
    .line 259
    if-ne v0, v1, :cond_9

    .line 260
    .line 261
    invoke-static {v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->access$queryReactionsForTrack(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V

    .line 262
    .line 263
    .line 264
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 265
    .line 266
    return-object v0
.end method
