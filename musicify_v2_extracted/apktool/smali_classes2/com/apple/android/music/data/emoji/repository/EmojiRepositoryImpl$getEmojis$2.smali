.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0xc2,
        0xc4,
        0xc6,
        0xc9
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
.field final synthetic $combination:Ljava/lang/String;

.field final synthetic $filteredEmojiNames:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $filteredGroupIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $filteredSubGroupIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredEmojiNames:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredGroupIds:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredSubGroupIds:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$combination:Ljava/lang/String;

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
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredEmojiNames:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredGroupIds:Ljava/util/List;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredSubGroupIds:Ljava/util/List;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$combination:Ljava/lang/String;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->label:I

    .line 6
    .line 7
    const/4 v7, 0x4

    .line 8
    const/4 v8, 0x3

    .line 9
    const/4 v9, 0x2

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    if-eq v0, v1, :cond_3

    .line 14
    .line 15
    if-eq v0, v9, :cond_2

    .line 16
    .line 17
    if-eq v0, v8, :cond_1

    .line 18
    .line 19
    if-ne v0, v7, :cond_0

    .line 20
    .line 21
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$2:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Ljava/util/Iterator;

    .line 24
    .line 25
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$1:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 28
    .line 29
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v2, LQj/h;

    .line 32
    .line 33
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    move-object/from16 v16, v1

    .line 37
    .line 38
    move-object v1, v0

    .line 39
    move-object/from16 v0, v16

    .line 40
    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0

    .line 51
    :cond_1
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$3:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 54
    .line 55
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$2:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, Ljava/util/Iterator;

    .line 58
    .line 59
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$1:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v2, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 62
    .line 63
    iget-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v3, LQj/h;

    .line 66
    .line 67
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v4, v3

    .line 71
    move-object v3, v0

    .line 72
    move-object v0, v2

    .line 73
    move-object v2, v4

    .line 74
    move-object/from16 v4, p1

    .line 75
    .line 76
    goto/16 :goto_3

    .line 77
    .line 78
    :cond_2
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$2:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 81
    .line 82
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$1:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v1, Ljava/util/List;

    .line 85
    .line 86
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, LQj/h;

    .line 89
    .line 90
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, LQj/h;

    .line 97
    .line 98
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    move-object v2, v0

    .line 102
    move-object/from16 v0, p1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 109
    .line 110
    move-object v10, v0

    .line 111
    check-cast v10, LQj/h;

    .line 112
    .line 113
    sget-object v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 114
    .line 115
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 116
    .line 117
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v0, v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredEmojiNames:Ljava/util/List;

    .line 130
    .line 131
    move-object v3, v2

    .line 132
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredGroupIds:Ljava/util/List;

    .line 133
    .line 134
    move-object v4, v3

    .line 135
    iget-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$filteredSubGroupIds:Ljava/util/List;

    .line 136
    .line 137
    move-object v11, v4

    .line 138
    iget-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->$combination:Ljava/lang/String;

    .line 139
    .line 140
    iput-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 141
    .line 142
    iput v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->label:I

    .line 143
    .line 144
    move-object v1, v11

    .line 145
    invoke-interface/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getEmojis(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-ne v0, v6, :cond_5

    .line 150
    .line 151
    goto/16 :goto_4

    .line 152
    .line 153
    :cond_5
    move-object v2, v10

    .line 154
    :goto_0
    move-object v13, v0

    .line 155
    check-cast v13, Ljava/util/List;

    .line 156
    .line 157
    new-instance v10, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 158
    .line 159
    const/4 v14, 0x3

    .line 160
    const/4 v15, 0x0

    .line 161
    const/4 v11, 0x0

    .line 162
    const/4 v12, 0x0

    .line 163
    invoke-direct/range {v10 .. v15}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 164
    .line 165
    .line 166
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 167
    .line 168
    iput-object v13, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$1:Ljava/lang/Object;

    .line 169
    .line 170
    iput-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$2:Ljava/lang/Object;

    .line 171
    .line 172
    iput v9, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->label:I

    .line 173
    .line 174
    invoke-interface {v2, v10, v5}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    if-ne v0, v6, :cond_6

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_6
    move-object v0, v10

    .line 182
    move-object v1, v13

    .line 183
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    :cond_7
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-eqz v3, :cond_9

    .line 192
    .line 193
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    check-cast v3, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 198
    .line 199
    sget-object v4, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 200
    .line 201
    iget-object v9, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 202
    .line 203
    invoke-static {v9}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    invoke-virtual {v4, v9}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    invoke-virtual {v3}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getId()J

    .line 216
    .line 217
    .line 218
    move-result-wide v9

    .line 219
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 220
    .line 221
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$1:Ljava/lang/Object;

    .line 222
    .line 223
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$2:Ljava/lang/Object;

    .line 224
    .line 225
    iput-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$3:Ljava/lang/Object;

    .line 226
    .line 227
    iput v8, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->label:I

    .line 228
    .line 229
    invoke-interface {v4, v9, v10, v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    if-ne v4, v6, :cond_8

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_8
    :goto_3
    check-cast v4, Ljava/util/List;

    .line 237
    .line 238
    move-object v9, v4

    .line 239
    check-cast v9, Ljava/util/Collection;

    .line 240
    .line 241
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 242
    .line 243
    .line 244
    move-result v9

    .line 245
    if-nez v9, :cond_7

    .line 246
    .line 247
    invoke-virtual {v3, v4}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->setVariationList(Ljava/util/List;)V

    .line 248
    .line 249
    .line 250
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$0:Ljava/lang/Object;

    .line 251
    .line 252
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$1:Ljava/lang/Object;

    .line 253
    .line 254
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$2:Ljava/lang/Object;

    .line 255
    .line 256
    const/4 v3, 0x0

    .line 257
    iput-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->L$3:Ljava/lang/Object;

    .line 258
    .line 259
    iput v7, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;->label:I

    .line 260
    .line 261
    invoke-interface {v2, v0, v5}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    if-ne v3, v6, :cond_7

    .line 266
    .line 267
    :goto_4
    return-object v6

    .line 268
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    return-object v0
.end method
