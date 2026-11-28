.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0x47,
        0x49,
        0x4c,
        0x4e,
        0x51,
        0x54,
        0x5a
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

.field final synthetic $filteredGroupNames:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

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
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V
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
            "Ljava/lang/String;",
            "ZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$filteredGroupNames:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$filteredGroupIds:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$combination:Ljava/lang/String;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$withSubGroups:Z

    .line 10
    .line 11
    iput-boolean p6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$withEmojis:Z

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
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$filteredGroupNames:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$filteredGroupIds:Ljava/util/List;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$combination:Ljava/lang/String;

    .line 10
    .line 11
    iget-boolean v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$withSubGroups:Z

    .line 12
    .line 13
    iget-boolean v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$withEmojis:Z

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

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
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Ljava/util/Iterator;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Ljava/util/Iterator;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v3, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$7:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$6:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Ljava/util/Iterator;

    .line 47
    .line 48
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$5:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v3, Ljava/util/List;

    .line 51
    .line 52
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$4:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v4, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 55
    .line 56
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v5, Ljava/util/Iterator;

    .line 59
    .line 60
    iget-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v6, Ljava/util/Iterator;

    .line 63
    .line 64
    iget-object v7, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v7, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 67
    .line 68
    iget-object v8, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$4:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 83
    .line 84
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v2, Ljava/util/Iterator;

    .line 87
    .line 88
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v3, Ljava/util/Iterator;

    .line 91
    .line 92
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v4, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 95
    .line 96
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Ljava/util/List;

    .line 109
    .line 110
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v2, Ljava/util/Iterator;

    .line 113
    .line 114
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v3, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 117
    .line 118
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 132
    .line 133
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v2, Ljava/util/Iterator;

    .line 136
    .line 137
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v3, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 140
    .line 141
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v2, Ljava/util/List;

    .line 158
    .line 159
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast p1, LQj/h;

    .line 182
    .line 183
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 184
    .line 185
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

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
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$filteredGroupNames:Ljava/util/List;

    .line 200
    .line 201
    iget-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$filteredGroupIds:Ljava/util/List;

    .line 202
    .line 203
    iget-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$combination:Ljava/lang/String;

    .line 204
    .line 205
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 206
    .line 207
    const/4 v5, 0x1

    .line 208
    iput v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

    .line 209
    .line 210
    invoke-interface {v1, v2, v3, v4, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;->getGroups(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    if-ne v1, v0, :cond_0

    .line 215
    .line 216
    goto/16 :goto_b

    .line 217
    .line 218
    :cond_0
    move-object v3, p1

    .line 219
    move-object p1, v1

    .line 220
    :goto_1
    move-object v5, p1

    .line 221
    check-cast v5, Ljava/util/List;

    .line 222
    .line 223
    new-instance v4, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 224
    .line 225
    const/4 v8, 0x6

    .line 226
    const/4 v9, 0x0

    .line 227
    const/4 v6, 0x0

    .line 228
    const/4 v7, 0x0

    .line 229
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 230
    .line 231
    .line 232
    iput-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 233
    .line 234
    iput-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 235
    .line 236
    iput-object v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 237
    .line 238
    const/4 p1, 0x2

    .line 239
    iput p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

    .line 240
    .line 241
    invoke-interface {v3, v4, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    if-ne p1, v0, :cond_1

    .line 246
    .line 247
    goto/16 :goto_b

    .line 248
    .line 249
    :cond_1
    move-object v1, v4

    .line 250
    move-object v2, v5

    .line 251
    :goto_2
    iget-boolean p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$withSubGroups:Z

    .line 252
    .line 253
    if-nez p1, :cond_2

    .line 254
    .line 255
    iget-boolean p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$withEmojis:Z

    .line 256
    .line 257
    if-eqz p1, :cond_c

    .line 258
    .line 259
    :cond_2
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    if-eqz v2, :cond_c

    .line 268
    .line 269
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    check-cast v2, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 274
    .line 275
    sget-object v4, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 276
    .line 277
    iget-object v5, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 278
    .line 279
    invoke-static {v5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    invoke-virtual {v4, v5}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiSubGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    new-instance v6, Ljava/util/ArrayList;

    .line 292
    .line 293
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;->getId()I

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    new-instance v7, Ljava/lang/Integer;

    .line 301
    .line 302
    invoke-direct {v7, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 303
    .line 304
    .line 305
    filled-new-array {v7}, [Ljava/lang/Integer;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    invoke-static {v4}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    new-instance v8, Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 316
    .line 317
    .line 318
    iget-object v9, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$combination:Ljava/lang/String;

    .line 319
    .line 320
    iput-object v3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 327
    .line 328
    const/4 v4, 0x3

    .line 329
    iput v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

    .line 330
    .line 331
    move-object v10, p0

    .line 332
    invoke-interface/range {v5 .. v10}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->getSubGroups(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    move-object v9, v10

    .line 337
    if-ne p0, v0, :cond_3

    .line 338
    .line 339
    goto/16 :goto_b

    .line 340
    .line 341
    :cond_3
    move-object v4, v3

    .line 342
    move-object v3, v1

    .line 343
    move-object v1, v2

    .line 344
    move-object v2, p1

    .line 345
    move-object p1, p0

    .line 346
    :goto_4
    move-object p0, p1

    .line 347
    check-cast p0, Ljava/util/List;

    .line 348
    .line 349
    invoke-virtual {v1, p0}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;->setSubGroups(Ljava/util/List;)V

    .line 350
    .line 351
    .line 352
    iput-object v4, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 353
    .line 354
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 355
    .line 356
    iput-object v2, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 357
    .line 358
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 359
    .line 360
    const/4 p1, 0x4

    .line 361
    iput p1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

    .line 362
    .line 363
    invoke-interface {v4, v3, v9}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    if-ne p1, v0, :cond_4

    .line 368
    .line 369
    goto/16 :goto_b

    .line 370
    .line 371
    :cond_4
    move-object v1, p0

    .line 372
    goto/16 :goto_0

    .line 373
    .line 374
    :goto_5
    iget-boolean p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$withEmojis:Z

    .line 375
    .line 376
    if-eqz p0, :cond_b

    .line 377
    .line 378
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    move-object v2, p0

    .line 383
    :goto_6
    move-object v1, v3

    .line 384
    move-object v3, v4

    .line 385
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 386
    .line 387
    .line 388
    move-result p0

    .line 389
    if-eqz p0, :cond_a

    .line 390
    .line 391
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object p0

    .line 395
    check-cast p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 396
    .line 397
    sget-object v4, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 398
    .line 399
    iget-object v5, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 400
    .line 401
    invoke-static {v5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 402
    .line 403
    .line 404
    move-result-object v5

    .line 405
    invoke-virtual {v4, v5}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 406
    .line 407
    .line 408
    move-result-object v4

    .line 409
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 410
    .line 411
    .line 412
    move-result-object v4

    .line 413
    new-instance v5, Ljava/util/ArrayList;

    .line 414
    .line 415
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 416
    .line 417
    .line 418
    new-instance v6, Ljava/util/ArrayList;

    .line 419
    .line 420
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 421
    .line 422
    .line 423
    invoke-virtual {p0}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getId()I

    .line 424
    .line 425
    .line 426
    move-result v7

    .line 427
    new-instance v8, Ljava/lang/Integer;

    .line 428
    .line 429
    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 430
    .line 431
    .line 432
    filled-new-array {v8}, [Ljava/lang/Integer;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    invoke-static {v7}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 437
    .line 438
    .line 439
    move-result-object v7

    .line 440
    iget-object v8, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->$combination:Ljava/lang/String;

    .line 441
    .line 442
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 443
    .line 444
    iput-object v1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 445
    .line 446
    iput-object p1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 447
    .line 448
    iput-object v2, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 449
    .line 450
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$4:Ljava/lang/Object;

    .line 451
    .line 452
    const/4 v10, 0x5

    .line 453
    iput v10, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

    .line 454
    .line 455
    invoke-interface/range {v4 .. v9}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getEmojis(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    if-ne v4, v0, :cond_5

    .line 460
    .line 461
    goto/16 :goto_b

    .line 462
    .line 463
    :cond_5
    move-object v5, v3

    .line 464
    move-object v3, p1

    .line 465
    move-object p1, v4

    .line 466
    move-object v4, v1

    .line 467
    move-object v1, p0

    .line 468
    :goto_8
    check-cast p1, Ljava/util/List;

    .line 469
    .line 470
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 471
    .line 472
    .line 473
    move-result-object p0

    .line 474
    move-object v12, v2

    .line 475
    move-object v2, p0

    .line 476
    move-object p0, v1

    .line 477
    move-object v1, v12

    .line 478
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 479
    .line 480
    .line 481
    move-result v6

    .line 482
    if-eqz v6, :cond_8

    .line 483
    .line 484
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    check-cast v6, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 489
    .line 490
    sget-object v7, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 491
    .line 492
    iget-object v8, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 493
    .line 494
    invoke-static {v8}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 495
    .line 496
    .line 497
    move-result-object v8

    .line 498
    invoke-virtual {v7, v8}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 499
    .line 500
    .line 501
    move-result-object v7

    .line 502
    invoke-virtual {v7}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 503
    .line 504
    .line 505
    move-result-object v7

    .line 506
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getId()J

    .line 507
    .line 508
    .line 509
    move-result-wide v10

    .line 510
    iput-object v5, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 511
    .line 512
    iput-object v4, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 513
    .line 514
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 515
    .line 516
    iput-object v1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 517
    .line 518
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$4:Ljava/lang/Object;

    .line 519
    .line 520
    iput-object p1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$5:Ljava/lang/Object;

    .line 521
    .line 522
    iput-object v2, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$6:Ljava/lang/Object;

    .line 523
    .line 524
    iput-object v6, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$7:Ljava/lang/Object;

    .line 525
    .line 526
    const/4 v8, 0x6

    .line 527
    iput v8, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

    .line 528
    .line 529
    invoke-interface {v7, v10, v11, v9}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v7

    .line 533
    if-ne v7, v0, :cond_6

    .line 534
    .line 535
    goto :goto_b

    .line 536
    :cond_6
    move-object v8, v5

    .line 537
    move-object v5, v1

    .line 538
    move-object v1, v6

    .line 539
    move-object v6, v3

    .line 540
    move-object v3, p1

    .line 541
    move-object p1, v7

    .line 542
    :goto_a
    check-cast p1, Ljava/util/List;

    .line 543
    .line 544
    move-object v7, p1

    .line 545
    check-cast v7, Ljava/util/Collection;

    .line 546
    .line 547
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 548
    .line 549
    .line 550
    move-result v7

    .line 551
    if-nez v7, :cond_7

    .line 552
    .line 553
    invoke-virtual {v1, p1}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->setVariationList(Ljava/util/List;)V

    .line 554
    .line 555
    .line 556
    :cond_7
    move-object p1, v3

    .line 557
    move-object v1, v5

    .line 558
    move-object v3, v6

    .line 559
    move-object v5, v8

    .line 560
    goto :goto_9

    .line 561
    :cond_8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->setEmojis(Ljava/util/List;)V

    .line 562
    .line 563
    .line 564
    iput-object v5, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$0:Ljava/lang/Object;

    .line 565
    .line 566
    iput-object v4, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$1:Ljava/lang/Object;

    .line 567
    .line 568
    iput-object v3, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$2:Ljava/lang/Object;

    .line 569
    .line 570
    iput-object v1, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$3:Ljava/lang/Object;

    .line 571
    .line 572
    const/4 p0, 0x0

    .line 573
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$4:Ljava/lang/Object;

    .line 574
    .line 575
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$5:Ljava/lang/Object;

    .line 576
    .line 577
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$6:Ljava/lang/Object;

    .line 578
    .line 579
    iput-object p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->L$7:Ljava/lang/Object;

    .line 580
    .line 581
    const/4 p0, 0x7

    .line 582
    iput p0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;->label:I

    .line 583
    .line 584
    invoke-interface {v5, v4, v9}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object p0

    .line 588
    if-ne p0, v0, :cond_9

    .line 589
    .line 590
    :goto_b
    return-object v0

    .line 591
    :cond_9
    move-object v2, v1

    .line 592
    move-object p1, v3

    .line 593
    move-object v1, v4

    .line 594
    move-object v3, v5

    .line 595
    goto/16 :goto_7

    .line 596
    .line 597
    :cond_a
    :goto_c
    move-object p0, v9

    .line 598
    goto/16 :goto_3

    .line 599
    .line 600
    :cond_b
    move-object v1, v3

    .line 601
    move-object v3, v4

    .line 602
    goto :goto_c

    .line 603
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 604
    .line 605
    return-object p0

    .line 606
    nop

    .line 607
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
