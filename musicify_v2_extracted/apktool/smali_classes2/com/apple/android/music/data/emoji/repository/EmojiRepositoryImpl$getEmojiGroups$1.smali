.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->getEmojiGroups([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0x29,
        0x2b,
        0x2e,
        0x30,
        0x33,
        0x36,
        0x3d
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

.field final synthetic $withEmojis:Z

.field final synthetic $withSubGroups:Z

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

.field L$7:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;",
            "ZZ",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$withSubGroups:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$withEmojis:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$combination:Ljava/lang/String;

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
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$withSubGroups:Z

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$withEmojis:Z

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$combination:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 11
    .line 12
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0

    .line 16
    :pswitch_0
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Ljava/util/Iterator;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Ljava/util/Iterator;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v3, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v4, LQj/h;

    .line 31
    .line 32
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object v9, p0

    .line 36
    move-object p1, v2

    .line 37
    move-object v2, v1

    .line 38
    goto/16 :goto_6

    .line 39
    .line 40
    :pswitch_1
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$7:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$6:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Ljava/util/Iterator;

    .line 47
    .line 48
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$5:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v3, Ljava/util/List;

    .line 51
    .line 52
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$4:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v4, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 55
    .line 56
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v5, Ljava/util/Iterator;

    .line 59
    .line 60
    iget-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v6, Ljava/util/Iterator;

    .line 63
    .line 64
    iget-object v7, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v7, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 67
    .line 68
    iget-object v8, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v8, LQj/h;

    .line 71
    .line 72
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    move-object v9, p0

    .line 76
    move-object p0, v4

    .line 77
    move-object v4, v7

    .line 78
    goto/16 :goto_a

    .line 79
    .line 80
    :pswitch_2
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$4:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 83
    .line 84
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v2, Ljava/util/Iterator;

    .line 87
    .line 88
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v3, Ljava/util/Iterator;

    .line 91
    .line 92
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v4, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 95
    .line 96
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v5, LQj/h;

    .line 99
    .line 100
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    move-object v9, p0

    .line 104
    goto/16 :goto_8

    .line 105
    .line 106
    :pswitch_3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Ljava/util/List;

    .line 109
    .line 110
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v2, Ljava/util/Iterator;

    .line 113
    .line 114
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v3, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 117
    .line 118
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v4, LQj/h;

    .line 121
    .line 122
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    move-object v9, p0

    .line 126
    :goto_0
    move-object p1, v2

    .line 127
    goto/16 :goto_5

    .line 128
    .line 129
    :pswitch_4
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 132
    .line 133
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v2, Ljava/util/Iterator;

    .line 136
    .line 137
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v3, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 140
    .line 141
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v4, LQj/h;

    .line 144
    .line 145
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    move-object v9, p0

    .line 149
    goto/16 :goto_4

    .line 150
    .line 151
    :pswitch_5
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v2, Ljava/util/List;

    .line 158
    .line 159
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v3, LQj/h;

    .line 162
    .line 163
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :pswitch_6
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v1, LQj/h;

    .line 170
    .line 171
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    move-object v3, v1

    .line 175
    goto :goto_1

    .line 176
    :pswitch_7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast p1, LQj/h;

    .line 182
    .line 183
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 184
    .line 185
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 186
    .line 187
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v1, v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 200
    .line 201
    const/4 v2, 0x1

    .line 202
    iput v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 203
    .line 204
    invoke-interface {v1, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;->getAllGroups(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    if-ne v1, v0, :cond_0

    .line 209
    .line 210
    goto/16 :goto_b

    .line 211
    .line 212
    :cond_0
    move-object v3, p1

    .line 213
    move-object p1, v1

    .line 214
    :goto_1
    move-object v5, p1

    .line 215
    check-cast v5, Ljava/util/List;

    .line 216
    .line 217
    new-instance v4, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 218
    .line 219
    const/4 v8, 0x6

    .line 220
    const/4 v9, 0x0

    .line 221
    const/4 v6, 0x0

    .line 222
    const/4 v7, 0x0

    .line 223
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 224
    .line 225
    .line 226
    iput-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 227
    .line 228
    iput-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 229
    .line 230
    iput-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 231
    .line 232
    const/4 p1, 0x2

    .line 233
    iput p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 234
    .line 235
    invoke-interface {v3, v4, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    if-ne p1, v0, :cond_1

    .line 240
    .line 241
    goto/16 :goto_b

    .line 242
    .line 243
    :cond_1
    move-object v1, v4

    .line 244
    move-object v2, v5

    .line 245
    :goto_2
    iget-boolean p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$withSubGroups:Z

    .line 246
    .line 247
    if-nez p1, :cond_2

    .line 248
    .line 249
    iget-boolean p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$withEmojis:Z

    .line 250
    .line 251
    if-eqz p1, :cond_c

    .line 252
    .line 253
    :cond_2
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_c

    .line 262
    .line 263
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    check-cast v2, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 268
    .line 269
    sget-object v4, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 270
    .line 271
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 272
    .line 273
    invoke-static {v5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    invoke-virtual {v4, v5}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiSubGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    new-instance v6, Ljava/util/ArrayList;

    .line 286
    .line 287
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;->getId()I

    .line 291
    .line 292
    .line 293
    move-result v4

    .line 294
    new-instance v7, Ljava/lang/Integer;

    .line 295
    .line 296
    invoke-direct {v7, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 297
    .line 298
    .line 299
    filled-new-array {v7}, [Ljava/lang/Integer;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-static {v4}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    new-instance v8, Ljava/util/ArrayList;

    .line 308
    .line 309
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 310
    .line 311
    .line 312
    iget-object v9, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$combination:Ljava/lang/String;

    .line 313
    .line 314
    iput-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 321
    .line 322
    const/4 v4, 0x3

    .line 323
    iput v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 324
    .line 325
    move-object v10, p0

    .line 326
    invoke-interface/range {v5 .. v10}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->getSubGroups(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    move-object v9, v10

    .line 331
    if-ne p0, v0, :cond_3

    .line 332
    .line 333
    goto/16 :goto_b

    .line 334
    .line 335
    :cond_3
    move-object v4, v3

    .line 336
    move-object v3, v1

    .line 337
    move-object v1, v2

    .line 338
    move-object v2, p1

    .line 339
    move-object p1, p0

    .line 340
    :goto_4
    move-object p0, p1

    .line 341
    check-cast p0, Ljava/util/List;

    .line 342
    .line 343
    invoke-virtual {v1, p0}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;->setSubGroups(Ljava/util/List;)V

    .line 344
    .line 345
    .line 346
    iput-object v4, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 347
    .line 348
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 349
    .line 350
    iput-object v2, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 351
    .line 352
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 353
    .line 354
    const/4 p1, 0x4

    .line 355
    iput p1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 356
    .line 357
    invoke-interface {v4, v3, v9}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    if-ne p1, v0, :cond_4

    .line 362
    .line 363
    goto/16 :goto_b

    .line 364
    .line 365
    :cond_4
    move-object v1, p0

    .line 366
    goto/16 :goto_0

    .line 367
    .line 368
    :goto_5
    iget-boolean p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$withEmojis:Z

    .line 369
    .line 370
    if-eqz p0, :cond_b

    .line 371
    .line 372
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    move-object v2, p0

    .line 377
    :goto_6
    move-object v1, v3

    .line 378
    move-object v3, v4

    .line 379
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 380
    .line 381
    .line 382
    move-result p0

    .line 383
    if-eqz p0, :cond_a

    .line 384
    .line 385
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    check-cast p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 390
    .line 391
    sget-object v4, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 392
    .line 393
    iget-object v5, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 394
    .line 395
    invoke-static {v5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    invoke-virtual {v4, v5}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    new-instance v5, Ljava/util/ArrayList;

    .line 408
    .line 409
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 410
    .line 411
    .line 412
    new-instance v6, Ljava/util/ArrayList;

    .line 413
    .line 414
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 415
    .line 416
    .line 417
    invoke-virtual {p0}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getId()I

    .line 418
    .line 419
    .line 420
    move-result v7

    .line 421
    new-instance v8, Ljava/lang/Integer;

    .line 422
    .line 423
    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 424
    .line 425
    .line 426
    filled-new-array {v8}, [Ljava/lang/Integer;

    .line 427
    .line 428
    .line 429
    move-result-object v7

    .line 430
    invoke-static {v7}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 431
    .line 432
    .line 433
    move-result-object v7

    .line 434
    iget-object v8, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->$combination:Ljava/lang/String;

    .line 435
    .line 436
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 437
    .line 438
    iput-object v1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 439
    .line 440
    iput-object p1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 441
    .line 442
    iput-object v2, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 443
    .line 444
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$4:Ljava/lang/Object;

    .line 445
    .line 446
    const/4 v10, 0x5

    .line 447
    iput v10, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 448
    .line 449
    invoke-interface/range {v4 .. v9}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getEmojis(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    if-ne v4, v0, :cond_5

    .line 454
    .line 455
    goto/16 :goto_b

    .line 456
    .line 457
    :cond_5
    move-object v5, v3

    .line 458
    move-object v3, p1

    .line 459
    move-object p1, v4

    .line 460
    move-object v4, v1

    .line 461
    move-object v1, p0

    .line 462
    :goto_8
    check-cast p1, Ljava/util/List;

    .line 463
    .line 464
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 465
    .line 466
    .line 467
    move-result-object p0

    .line 468
    move-object v12, v2

    .line 469
    move-object v2, p0

    .line 470
    move-object p0, v1

    .line 471
    move-object v1, v12

    .line 472
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 473
    .line 474
    .line 475
    move-result v6

    .line 476
    if-eqz v6, :cond_8

    .line 477
    .line 478
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v6

    .line 482
    check-cast v6, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 483
    .line 484
    sget-object v7, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 485
    .line 486
    iget-object v8, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 487
    .line 488
    invoke-static {v8}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 489
    .line 490
    .line 491
    move-result-object v8

    .line 492
    invoke-virtual {v7, v8}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 493
    .line 494
    .line 495
    move-result-object v7

    .line 496
    invoke-virtual {v7}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 497
    .line 498
    .line 499
    move-result-object v7

    .line 500
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getId()J

    .line 501
    .line 502
    .line 503
    move-result-wide v10

    .line 504
    iput-object v5, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 505
    .line 506
    iput-object v4, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 507
    .line 508
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 509
    .line 510
    iput-object v1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 511
    .line 512
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$4:Ljava/lang/Object;

    .line 513
    .line 514
    iput-object p1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$5:Ljava/lang/Object;

    .line 515
    .line 516
    iput-object v2, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$6:Ljava/lang/Object;

    .line 517
    .line 518
    iput-object v6, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$7:Ljava/lang/Object;

    .line 519
    .line 520
    const/4 v8, 0x6

    .line 521
    iput v8, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 522
    .line 523
    invoke-interface {v7, v10, v11, v9}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v7

    .line 527
    if-ne v7, v0, :cond_6

    .line 528
    .line 529
    goto :goto_b

    .line 530
    :cond_6
    move-object v8, v5

    .line 531
    move-object v5, v1

    .line 532
    move-object v1, v6

    .line 533
    move-object v6, v3

    .line 534
    move-object v3, p1

    .line 535
    move-object p1, v7

    .line 536
    :goto_a
    check-cast p1, Ljava/util/List;

    .line 537
    .line 538
    move-object v7, p1

    .line 539
    check-cast v7, Ljava/util/Collection;

    .line 540
    .line 541
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 542
    .line 543
    .line 544
    move-result v7

    .line 545
    if-nez v7, :cond_7

    .line 546
    .line 547
    invoke-virtual {v1, p1}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->setVariationList(Ljava/util/List;)V

    .line 548
    .line 549
    .line 550
    :cond_7
    move-object p1, v3

    .line 551
    move-object v1, v5

    .line 552
    move-object v3, v6

    .line 553
    move-object v5, v8

    .line 554
    goto :goto_9

    .line 555
    :cond_8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->setEmojis(Ljava/util/List;)V

    .line 556
    .line 557
    .line 558
    iput-object v5, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$0:Ljava/lang/Object;

    .line 559
    .line 560
    iput-object v4, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$1:Ljava/lang/Object;

    .line 561
    .line 562
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$2:Ljava/lang/Object;

    .line 563
    .line 564
    iput-object v1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$3:Ljava/lang/Object;

    .line 565
    .line 566
    const/4 p0, 0x0

    .line 567
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$4:Ljava/lang/Object;

    .line 568
    .line 569
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$5:Ljava/lang/Object;

    .line 570
    .line 571
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$6:Ljava/lang/Object;

    .line 572
    .line 573
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->L$7:Ljava/lang/Object;

    .line 574
    .line 575
    const/4 p0, 0x7

    .line 576
    iput p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;->label:I

    .line 577
    .line 578
    invoke-interface {v5, v4, v9}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object p0

    .line 582
    if-ne p0, v0, :cond_9

    .line 583
    .line 584
    :goto_b
    return-object v0

    .line 585
    :cond_9
    move-object v2, v1

    .line 586
    move-object p1, v3

    .line 587
    move-object v1, v4

    .line 588
    move-object v3, v5

    .line 589
    goto/16 :goto_7

    .line 590
    .line 591
    :cond_a
    :goto_c
    move-object p0, v9

    .line 592
    goto/16 :goto_3

    .line 593
    .line 594
    :cond_b
    move-object v1, v3

    .line 595
    move-object v3, v4

    .line 596
    goto :goto_c

    .line 597
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 598
    .line 599
    return-object p0

    .line 600
    nop

    .line 601
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
