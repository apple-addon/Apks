.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->getRecentlyUsed()LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0xf8,
        0xfa,
        0xfe,
        0x100,
        0x103
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LQj/h;",
        "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
        "",
        "<anonymous>",
        "(LQj/h;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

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
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "-",
            "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x5

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x1

    .line 10
    if-eqz v1, :cond_6

    .line 11
    .line 12
    if-eq v1, v6, :cond_5

    .line 13
    .line 14
    if-eq v1, v5, :cond_3

    .line 15
    .line 16
    if-eq v1, v4, :cond_2

    .line 17
    .line 18
    if-eq v1, v3, :cond_1

    .line 19
    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$2:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Ljava/util/Iterator;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$1:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v4, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 29
    .line 30
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v5, LQj/h;

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    move-object p1, v1

    .line 38
    move-object v1, v4

    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$3:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 52
    .line 53
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$2:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v4, Ljava/util/Iterator;

    .line 56
    .line 57
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$1:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v5, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 60
    .line 61
    iget-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v6, LQj/h;

    .line 64
    .line 65
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object v12, v5

    .line 69
    move-object v5, v1

    .line 70
    move-object v1, v12

    .line 71
    goto/16 :goto_4

    .line 72
    .line 73
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$2:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 76
    .line 77
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$1:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v4, Ljava/util/List;

    .line 80
    .line 81
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v5, LQj/h;

    .line 84
    .line 85
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_2

    .line 89
    .line 90
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v1, LQj/h;

    .line 93
    .line 94
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    move-object v5, v1

    .line 98
    goto :goto_1

    .line 99
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v1, LQj/h;

    .line 102
    .line 103
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 111
    .line 112
    move-object v1, p1

    .line 113
    check-cast v1, LQj/h;

    .line 114
    .line 115
    sget-object p1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 116
    .line 117
    iget-object v7, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 118
    .line 119
    invoke-static {v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    invoke-virtual {p1, v7}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiRecentlyUsedDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 132
    .line 133
    iput v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->label:I

    .line 134
    .line 135
    invoke-interface {p1, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;->getAll(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-ne p1, v0, :cond_7

    .line 140
    .line 141
    goto/16 :goto_5

    .line 142
    .line 143
    :cond_7
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 144
    .line 145
    move-object v6, p1

    .line 146
    check-cast v6, Ljava/util/Collection;

    .line 147
    .line 148
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    if-nez v6, :cond_b

    .line 153
    .line 154
    sget-object v6, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 155
    .line 156
    iget-object v7, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 157
    .line 158
    invoke-static {v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    invoke-virtual {v6, v7}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 171
    .line 172
    iput v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->label:I

    .line 173
    .line 174
    invoke-interface {v6, p1, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getEmojiByCodePoints(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    if-ne p1, v0, :cond_4

    .line 179
    .line 180
    goto/16 :goto_5

    .line 181
    .line 182
    :goto_1
    move-object v9, p1

    .line 183
    check-cast v9, Ljava/util/List;

    .line 184
    .line 185
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 186
    .line 187
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 191
    .line 192
    .line 193
    new-instance v6, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 194
    .line 195
    const/4 v10, 0x3

    .line 196
    const/4 v11, 0x0

    .line 197
    const/4 v7, 0x0

    .line 198
    const/4 v8, 0x0

    .line 199
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 200
    .line 201
    .line 202
    iput-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 203
    .line 204
    iput-object v9, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$1:Ljava/lang/Object;

    .line 205
    .line 206
    iput-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$2:Ljava/lang/Object;

    .line 207
    .line 208
    iput v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->label:I

    .line 209
    .line 210
    invoke-interface {v5, v6, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    if-ne p1, v0, :cond_8

    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_8
    move-object v1, v6

    .line 218
    move-object v4, v9

    .line 219
    :goto_2
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_b

    .line 228
    .line 229
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    check-cast v4, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 234
    .line 235
    sget-object v6, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 236
    .line 237
    iget-object v7, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 238
    .line 239
    invoke-static {v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v7

    .line 243
    invoke-virtual {v6, v7}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getId()J

    .line 252
    .line 253
    .line 254
    move-result-wide v7

    .line 255
    iput-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 256
    .line 257
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$1:Ljava/lang/Object;

    .line 258
    .line 259
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$2:Ljava/lang/Object;

    .line 260
    .line 261
    iput-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$3:Ljava/lang/Object;

    .line 262
    .line 263
    iput v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->label:I

    .line 264
    .line 265
    invoke-interface {v6, v7, v8, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v6

    .line 269
    if-ne v6, v0, :cond_9

    .line 270
    .line 271
    goto :goto_5

    .line 272
    :cond_9
    move-object v12, v4

    .line 273
    move-object v4, p1

    .line 274
    move-object p1, v6

    .line 275
    move-object v6, v5

    .line 276
    move-object v5, v12

    .line 277
    :goto_4
    check-cast p1, Ljava/util/List;

    .line 278
    .line 279
    move-object v7, p1

    .line 280
    check-cast v7, Ljava/util/Collection;

    .line 281
    .line 282
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 283
    .line 284
    .line 285
    move-result v7

    .line 286
    if-nez v7, :cond_a

    .line 287
    .line 288
    invoke-virtual {v5, p1}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->setVariationList(Ljava/util/List;)V

    .line 289
    .line 290
    .line 291
    iput-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$0:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$1:Ljava/lang/Object;

    .line 294
    .line 295
    iput-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$2:Ljava/lang/Object;

    .line 296
    .line 297
    const/4 p1, 0x0

    .line 298
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->L$3:Ljava/lang/Object;

    .line 299
    .line 300
    iput v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;->label:I

    .line 301
    .line 302
    invoke-interface {v6, v1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    if-ne p1, v0, :cond_a

    .line 307
    .line 308
    :goto_5
    return-object v0

    .line 309
    :cond_a
    move-object p1, v4

    .line 310
    move-object v5, v6

    .line 311
    goto :goto_3

    .line 312
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 313
    .line 314
    return-object p0
.end method
