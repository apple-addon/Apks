.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->getEmojis([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0xb4,
        0xb6,
        0xb8,
        0xbb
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
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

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
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    if-eq v1, v5, :cond_3

    .line 12
    .line 13
    if-eq v1, v4, :cond_2

    .line 14
    .line 15
    if-eq v1, v3, :cond_1

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$2:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Ljava/util/Iterator;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$1:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v4, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 26
    .line 27
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v5, LQj/h;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    move-object p1, v1

    .line 35
    move-object v1, v4

    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$3:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 49
    .line 50
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$2:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v4, Ljava/util/Iterator;

    .line 53
    .line 54
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$1:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v5, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 57
    .line 58
    iget-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v6, LQj/h;

    .line 61
    .line 62
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v12, v5

    .line 66
    move-object v5, v1

    .line 67
    move-object v1, v12

    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$2:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 73
    .line 74
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$1:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v4, Ljava/util/List;

    .line 77
    .line 78
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v5, LQj/h;

    .line 81
    .line 82
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v1, LQj/h;

    .line 89
    .line 90
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    move-object v5, v1

    .line 94
    goto :goto_0

    .line 95
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast p1, LQj/h;

    .line 101
    .line 102
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 103
    .line 104
    iget-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 105
    .line 106
    invoke-static {v6}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-virtual {v1, v6}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 119
    .line 120
    iput v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->label:I

    .line 121
    .line 122
    invoke-interface {v1, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getAllEmojis(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-ne v1, v0, :cond_5

    .line 127
    .line 128
    goto/16 :goto_4

    .line 129
    .line 130
    :cond_5
    move-object v5, p1

    .line 131
    move-object p1, v1

    .line 132
    :goto_0
    move-object v9, p1

    .line 133
    check-cast v9, Ljava/util/List;

    .line 134
    .line 135
    new-instance v6, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 136
    .line 137
    const/4 v10, 0x3

    .line 138
    const/4 v11, 0x0

    .line 139
    const/4 v7, 0x0

    .line 140
    const/4 v8, 0x0

    .line 141
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 142
    .line 143
    .line 144
    iput-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 145
    .line 146
    iput-object v9, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$1:Ljava/lang/Object;

    .line 147
    .line 148
    iput-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$2:Ljava/lang/Object;

    .line 149
    .line 150
    iput v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->label:I

    .line 151
    .line 152
    invoke-interface {v5, v6, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    if-ne p1, v0, :cond_6

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_6
    move-object v1, v6

    .line 160
    move-object v4, v9

    .line 161
    :goto_1
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_9

    .line 170
    .line 171
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    check-cast v4, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 176
    .line 177
    sget-object v6, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 178
    .line 179
    iget-object v7, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 180
    .line 181
    invoke-static {v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    invoke-virtual {v6, v7}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getId()J

    .line 194
    .line 195
    .line 196
    move-result-wide v7

    .line 197
    iput-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$1:Ljava/lang/Object;

    .line 200
    .line 201
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$2:Ljava/lang/Object;

    .line 202
    .line 203
    iput-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$3:Ljava/lang/Object;

    .line 204
    .line 205
    iput v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->label:I

    .line 206
    .line 207
    invoke-interface {v6, v7, v8, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    if-ne v6, v0, :cond_7

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_7
    move-object v12, v4

    .line 215
    move-object v4, p1

    .line 216
    move-object p1, v6

    .line 217
    move-object v6, v5

    .line 218
    move-object v5, v12

    .line 219
    :goto_3
    check-cast p1, Ljava/util/List;

    .line 220
    .line 221
    move-object v7, p1

    .line 222
    check-cast v7, Ljava/util/Collection;

    .line 223
    .line 224
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 225
    .line 226
    .line 227
    move-result v7

    .line 228
    if-nez v7, :cond_8

    .line 229
    .line 230
    invoke-virtual {v5, p1}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->setVariationList(Ljava/util/List;)V

    .line 231
    .line 232
    .line 233
    iput-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$0:Ljava/lang/Object;

    .line 234
    .line 235
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$1:Ljava/lang/Object;

    .line 236
    .line 237
    iput-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$2:Ljava/lang/Object;

    .line 238
    .line 239
    const/4 p1, 0x0

    .line 240
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->L$3:Ljava/lang/Object;

    .line 241
    .line 242
    iput v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;->label:I

    .line 243
    .line 244
    invoke-interface {v6, v1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    if-ne p1, v0, :cond_8

    .line 249
    .line 250
    :goto_4
    return-object v0

    .line 251
    :cond_8
    move-object p1, v4

    .line 252
    move-object v5, v6

    .line 253
    goto :goto_2

    .line 254
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 255
    .line 256
    return-object p0
.end method
