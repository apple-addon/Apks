.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->getEmojiSubGroups([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0x78,
        0x7a,
        0x7d,
        0x80,
        0x87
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
.field final synthetic $withEmojis:Z

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->$withEmojis:Z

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
    .locals 2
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
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->$withEmojis:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->label:I

    .line 6
    .line 7
    const/4 v7, 0x5

    .line 8
    const/4 v8, 0x4

    .line 9
    const/4 v9, 0x3

    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    if-eq v0, v2, :cond_4

    .line 15
    .line 16
    if-eq v0, v1, :cond_3

    .line 17
    .line 18
    if-eq v0, v9, :cond_2

    .line 19
    .line 20
    if-eq v0, v8, :cond_1

    .line 21
    .line 22
    if-ne v0, v7, :cond_0

    .line 23
    .line 24
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Ljava/util/Iterator;

    .line 27
    .line 28
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 31
    .line 32
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, LQj/h;

    .line 35
    .line 36
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object v11, v1

    .line 40
    move-object v12, v2

    .line 41
    :goto_0
    move-object v10, v0

    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0

    .line 52
    :cond_1
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$6:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 55
    .line 56
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$5:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Ljava/util/Iterator;

    .line 59
    .line 60
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$4:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v2, Ljava/util/List;

    .line 63
    .line 64
    iget-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$3:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v3, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 67
    .line 68
    iget-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v4, Ljava/util/Iterator;

    .line 71
    .line 72
    iget-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v10, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 75
    .line 76
    iget-object v11, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v11, LQj/h;

    .line 79
    .line 80
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object v13, v3

    .line 84
    move-object v3, v2

    .line 85
    move-object v2, v10

    .line 86
    move-object v10, v11

    .line 87
    move-object/from16 v11, p1

    .line 88
    .line 89
    goto/16 :goto_6

    .line 90
    .line 91
    :cond_2
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$3:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 94
    .line 95
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v1, Ljava/util/Iterator;

    .line 98
    .line 99
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 102
    .line 103
    iget-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v3, LQj/h;

    .line 106
    .line 107
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    move-object v13, v0

    .line 111
    move-object/from16 v0, p1

    .line 112
    .line 113
    goto/16 :goto_4

    .line 114
    .line 115
    :cond_3
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 118
    .line 119
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v1, Ljava/util/List;

    .line 122
    .line 123
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v2, LQj/h;

    .line 126
    .line 127
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_4
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v0, LQj/h;

    .line 134
    .line 135
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    move-object/from16 v2, p1

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v0, LQj/h;

    .line 147
    .line 148
    sget-object v3, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 149
    .line 150
    iget-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 151
    .line 152
    invoke-static {v4}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-virtual {v3, v4}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-virtual {v3}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiSubGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 165
    .line 166
    iput v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->label:I

    .line 167
    .line 168
    invoke-interface {v3, v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->getAllSubGroups(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    if-ne v2, v6, :cond_6

    .line 173
    .line 174
    goto/16 :goto_7

    .line 175
    .line 176
    :cond_6
    :goto_1
    move-object v12, v2

    .line 177
    check-cast v12, Ljava/util/List;

    .line 178
    .line 179
    new-instance v10, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 180
    .line 181
    const/4 v14, 0x5

    .line 182
    const/4 v15, 0x0

    .line 183
    const/4 v11, 0x0

    .line 184
    const/4 v13, 0x0

    .line 185
    invoke-direct/range {v10 .. v15}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 186
    .line 187
    .line 188
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 189
    .line 190
    iput-object v12, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 191
    .line 192
    iput-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 193
    .line 194
    iput v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->label:I

    .line 195
    .line 196
    invoke-interface {v0, v10, v5}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    if-ne v1, v6, :cond_7

    .line 201
    .line 202
    goto/16 :goto_7

    .line 203
    .line 204
    :cond_7
    move-object v2, v0

    .line 205
    move-object v0, v10

    .line 206
    move-object v1, v12

    .line 207
    :goto_2
    iget-boolean v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->$withEmojis:Z

    .line 208
    .line 209
    if-eqz v3, :cond_d

    .line 210
    .line 211
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    move-object v11, v0

    .line 216
    move-object v10, v1

    .line 217
    move-object v12, v2

    .line 218
    :goto_3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_d

    .line 223
    .line 224
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    move-object v13, v0

    .line 229
    check-cast v13, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 230
    .line 231
    sget-object v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 232
    .line 233
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 234
    .line 235
    invoke-static {v1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {v0, v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    new-instance v1, Ljava/util/ArrayList;

    .line 248
    .line 249
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 250
    .line 251
    .line 252
    new-instance v2, Ljava/util/ArrayList;

    .line 253
    .line 254
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v13}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getId()I

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    new-instance v4, Ljava/lang/Integer;

    .line 262
    .line 263
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 264
    .line 265
    .line 266
    filled-new-array {v4}, [Ljava/lang/Integer;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-static {v3}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    iput-object v12, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v11, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 277
    .line 278
    iput-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 279
    .line 280
    iput-object v13, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$3:Ljava/lang/Object;

    .line 281
    .line 282
    iput v9, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->label:I

    .line 283
    .line 284
    const-string v4, "OR"

    .line 285
    .line 286
    invoke-interface/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getEmojis(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    if-ne v0, v6, :cond_8

    .line 291
    .line 292
    goto/16 :goto_7

    .line 293
    .line 294
    :cond_8
    move-object v1, v10

    .line 295
    move-object v2, v11

    .line 296
    move-object v3, v12

    .line 297
    :goto_4
    check-cast v0, Ljava/util/List;

    .line 298
    .line 299
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    move-object/from16 v16, v3

    .line 304
    .line 305
    move-object v3, v0

    .line 306
    move-object v0, v1

    .line 307
    move-object v1, v4

    .line 308
    move-object/from16 v4, v16

    .line 309
    .line 310
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 311
    .line 312
    .line 313
    move-result v10

    .line 314
    if-eqz v10, :cond_b

    .line 315
    .line 316
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v10

    .line 320
    check-cast v10, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 321
    .line 322
    sget-object v11, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 323
    .line 324
    iget-object v12, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 325
    .line 326
    invoke-static {v12}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 327
    .line 328
    .line 329
    move-result-object v12

    .line 330
    invoke-virtual {v11, v12}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 331
    .line 332
    .line 333
    move-result-object v11

    .line 334
    invoke-virtual {v11}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 335
    .line 336
    .line 337
    move-result-object v11

    .line 338
    invoke-virtual {v10}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getId()J

    .line 339
    .line 340
    .line 341
    move-result-wide v14

    .line 342
    iput-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 343
    .line 344
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 345
    .line 346
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 347
    .line 348
    iput-object v13, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$3:Ljava/lang/Object;

    .line 349
    .line 350
    iput-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$4:Ljava/lang/Object;

    .line 351
    .line 352
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$5:Ljava/lang/Object;

    .line 353
    .line 354
    iput-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$6:Ljava/lang/Object;

    .line 355
    .line 356
    iput v8, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->label:I

    .line 357
    .line 358
    invoke-interface {v11, v14, v15, v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v11

    .line 362
    if-ne v11, v6, :cond_9

    .line 363
    .line 364
    goto :goto_7

    .line 365
    :cond_9
    move-object/from16 v16, v4

    .line 366
    .line 367
    move-object v4, v0

    .line 368
    move-object v0, v10

    .line 369
    move-object/from16 v10, v16

    .line 370
    .line 371
    :goto_6
    check-cast v11, Ljava/util/List;

    .line 372
    .line 373
    move-object v12, v11

    .line 374
    check-cast v12, Ljava/util/Collection;

    .line 375
    .line 376
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 377
    .line 378
    .line 379
    move-result v12

    .line 380
    if-nez v12, :cond_a

    .line 381
    .line 382
    invoke-virtual {v0, v11}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->setVariationList(Ljava/util/List;)V

    .line 383
    .line 384
    .line 385
    :cond_a
    move-object v0, v4

    .line 386
    move-object v4, v10

    .line 387
    goto :goto_5

    .line 388
    :cond_b
    invoke-virtual {v13, v3}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->setEmojis(Ljava/util/List;)V

    .line 389
    .line 390
    .line 391
    iput-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$0:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$1:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$2:Ljava/lang/Object;

    .line 396
    .line 397
    const/4 v1, 0x0

    .line 398
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$3:Ljava/lang/Object;

    .line 399
    .line 400
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$4:Ljava/lang/Object;

    .line 401
    .line 402
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$5:Ljava/lang/Object;

    .line 403
    .line 404
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->L$6:Ljava/lang/Object;

    .line 405
    .line 406
    iput v7, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;->label:I

    .line 407
    .line 408
    invoke-interface {v4, v2, v5}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    if-ne v1, v6, :cond_c

    .line 413
    .line 414
    :goto_7
    return-object v6

    .line 415
    :cond_c
    move-object v11, v2

    .line 416
    move-object v12, v4

    .line 417
    goto/16 :goto_0

    .line 418
    .line 419
    :cond_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 420
    .line 421
    return-object v0
.end method
