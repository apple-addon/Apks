.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0x8f,
        0x91,
        0x94,
        0x98,
        0x9f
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

.field final synthetic $filteredSubGroupNames:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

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
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)V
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
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredSubGroupNames:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredGroupIds:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredSubGroupIds:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$combination:Ljava/lang/String;

    .line 10
    .line 11
    iput-boolean p6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$withEmojis:Z

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredSubGroupNames:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredGroupIds:Ljava/util/List;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredSubGroupIds:Ljava/util/List;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$combination:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$withEmojis:Z

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 20
    .line 21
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->label:I

    .line 6
    .line 7
    const/4 v7, 0x5

    .line 8
    const/4 v8, 0x4

    .line 9
    const/4 v9, 0x3

    .line 10
    const/4 v10, 0x2

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    if-eq v0, v1, :cond_4

    .line 15
    .line 16
    if-eq v0, v10, :cond_3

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
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Ljava/util/Iterator;

    .line 27
    .line 28
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 31
    .line 32
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$6:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 55
    .line 56
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$5:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Ljava/util/Iterator;

    .line 59
    .line 60
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$4:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v2, Ljava/util/List;

    .line 63
    .line 64
    iget-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$3:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v3, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 67
    .line 68
    iget-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v4, Ljava/util/Iterator;

    .line 71
    .line 72
    iget-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v10, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 75
    .line 76
    iget-object v11, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$3:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 94
    .line 95
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v1, Ljava/util/Iterator;

    .line 98
    .line 99
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 102
    .line 103
    iget-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 118
    .line 119
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v1, Ljava/util/List;

    .line 122
    .line 123
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v0, LQj/h;

    .line 134
    .line 135
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    move-object v2, v0

    .line 139
    move-object/from16 v0, p1

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 146
    .line 147
    move-object v11, v0

    .line 148
    check-cast v11, LQj/h;

    .line 149
    .line 150
    sget-object v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 151
    .line 152
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 153
    .line 154
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v0, v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiSubGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredSubGroupNames:Ljava/util/List;

    .line 167
    .line 168
    move-object v3, v2

    .line 169
    iget-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredGroupIds:Ljava/util/List;

    .line 170
    .line 171
    move-object v4, v3

    .line 172
    iget-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$filteredSubGroupIds:Ljava/util/List;

    .line 173
    .line 174
    move-object v12, v4

    .line 175
    iget-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$combination:Ljava/lang/String;

    .line 176
    .line 177
    iput-object v11, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 178
    .line 179
    iput v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->label:I

    .line 180
    .line 181
    move-object v1, v12

    .line 182
    invoke-interface/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->getSubGroups(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    if-ne v0, v6, :cond_6

    .line 187
    .line 188
    goto/16 :goto_7

    .line 189
    .line 190
    :cond_6
    move-object v2, v11

    .line 191
    :goto_1
    move-object v13, v0

    .line 192
    check-cast v13, Ljava/util/List;

    .line 193
    .line 194
    new-instance v11, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 195
    .line 196
    const/4 v15, 0x5

    .line 197
    const/16 v16, 0x0

    .line 198
    .line 199
    const/4 v12, 0x0

    .line 200
    const/4 v14, 0x0

    .line 201
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 202
    .line 203
    .line 204
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 205
    .line 206
    iput-object v13, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 207
    .line 208
    iput-object v11, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 209
    .line 210
    iput v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->label:I

    .line 211
    .line 212
    invoke-interface {v2, v11, v5}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    if-ne v0, v6, :cond_7

    .line 217
    .line 218
    goto/16 :goto_7

    .line 219
    .line 220
    :cond_7
    move-object v0, v11

    .line 221
    move-object v1, v13

    .line 222
    :goto_2
    iget-boolean v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->$withEmojis:Z

    .line 223
    .line 224
    if-eqz v3, :cond_d

    .line 225
    .line 226
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    move-object v11, v0

    .line 231
    move-object v10, v1

    .line 232
    move-object v12, v2

    .line 233
    :goto_3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_d

    .line 238
    .line 239
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    move-object v13, v0

    .line 244
    check-cast v13, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 245
    .line 246
    sget-object v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 247
    .line 248
    iget-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 249
    .line 250
    invoke-static {v1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v0, v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    new-instance v1, Ljava/util/ArrayList;

    .line 263
    .line 264
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 265
    .line 266
    .line 267
    new-instance v2, Ljava/util/ArrayList;

    .line 268
    .line 269
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v13}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getId()I

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    new-instance v4, Ljava/lang/Integer;

    .line 277
    .line 278
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 279
    .line 280
    .line 281
    filled-new-array {v4}, [Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-static {v3}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    iput-object v12, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 290
    .line 291
    iput-object v11, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 294
    .line 295
    iput-object v13, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$3:Ljava/lang/Object;

    .line 296
    .line 297
    iput v9, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->label:I

    .line 298
    .line 299
    const-string v4, "OR"

    .line 300
    .line 301
    invoke-interface/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getEmojis(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    if-ne v0, v6, :cond_8

    .line 306
    .line 307
    goto/16 :goto_7

    .line 308
    .line 309
    :cond_8
    move-object v1, v10

    .line 310
    move-object v2, v11

    .line 311
    move-object v3, v12

    .line 312
    :goto_4
    check-cast v0, Ljava/util/List;

    .line 313
    .line 314
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    move-object/from16 v17, v3

    .line 319
    .line 320
    move-object v3, v0

    .line 321
    move-object v0, v1

    .line 322
    move-object v1, v4

    .line 323
    move-object/from16 v4, v17

    .line 324
    .line 325
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 326
    .line 327
    .line 328
    move-result v10

    .line 329
    if-eqz v10, :cond_b

    .line 330
    .line 331
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v10

    .line 335
    check-cast v10, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 336
    .line 337
    sget-object v11, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 338
    .line 339
    iget-object v12, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 340
    .line 341
    invoke-static {v12}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 342
    .line 343
    .line 344
    move-result-object v12

    .line 345
    invoke-virtual {v11, v12}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 346
    .line 347
    .line 348
    move-result-object v11

    .line 349
    invoke-virtual {v11}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 350
    .line 351
    .line 352
    move-result-object v11

    .line 353
    invoke-virtual {v10}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getId()J

    .line 354
    .line 355
    .line 356
    move-result-wide v14

    .line 357
    iput-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 358
    .line 359
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 362
    .line 363
    iput-object v13, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$3:Ljava/lang/Object;

    .line 364
    .line 365
    iput-object v3, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$4:Ljava/lang/Object;

    .line 366
    .line 367
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$5:Ljava/lang/Object;

    .line 368
    .line 369
    iput-object v10, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$6:Ljava/lang/Object;

    .line 370
    .line 371
    iput v8, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->label:I

    .line 372
    .line 373
    invoke-interface {v11, v14, v15, v5}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v11

    .line 377
    if-ne v11, v6, :cond_9

    .line 378
    .line 379
    goto :goto_7

    .line 380
    :cond_9
    move-object/from16 v17, v4

    .line 381
    .line 382
    move-object v4, v0

    .line 383
    move-object v0, v10

    .line 384
    move-object/from16 v10, v17

    .line 385
    .line 386
    :goto_6
    check-cast v11, Ljava/util/List;

    .line 387
    .line 388
    move-object v12, v11

    .line 389
    check-cast v12, Ljava/util/Collection;

    .line 390
    .line 391
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 392
    .line 393
    .line 394
    move-result v12

    .line 395
    if-nez v12, :cond_a

    .line 396
    .line 397
    invoke-virtual {v0, v11}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->setVariationList(Ljava/util/List;)V

    .line 398
    .line 399
    .line 400
    :cond_a
    move-object v0, v4

    .line 401
    move-object v4, v10

    .line 402
    goto :goto_5

    .line 403
    :cond_b
    invoke-virtual {v13, v3}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->setEmojis(Ljava/util/List;)V

    .line 404
    .line 405
    .line 406
    iput-object v4, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$0:Ljava/lang/Object;

    .line 407
    .line 408
    iput-object v2, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$1:Ljava/lang/Object;

    .line 409
    .line 410
    iput-object v0, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$2:Ljava/lang/Object;

    .line 411
    .line 412
    const/4 v1, 0x0

    .line 413
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$3:Ljava/lang/Object;

    .line 414
    .line 415
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$4:Ljava/lang/Object;

    .line 416
    .line 417
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$5:Ljava/lang/Object;

    .line 418
    .line 419
    iput-object v1, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->L$6:Ljava/lang/Object;

    .line 420
    .line 421
    iput v7, v5, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;->label:I

    .line 422
    .line 423
    invoke-interface {v4, v2, v5}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    if-ne v1, v6, :cond_c

    .line 428
    .line 429
    :goto_7
    return-object v6

    .line 430
    :cond_c
    move-object v11, v2

    .line 431
    move-object v12, v4

    .line 432
    goto/16 :goto_0

    .line 433
    .line 434
    :cond_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 435
    .line 436
    return-object v0
.end method
