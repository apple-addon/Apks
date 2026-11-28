.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->insertRecentlyUsed(Ljava/lang/String;)V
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
    c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1"
    f = "EmojiRepositoryImpl.kt"
    l = {
        0xe1,
        0xe4,
        0xe8,
        0xee,
        0xf0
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
.field final synthetic $codePoint:Ljava/lang/String;

.field J$0:J

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->$codePoint:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->$codePoint:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->label:I

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    const/4 v5, 0x5

    .line 10
    const/4 v6, 0x4

    .line 11
    const/4 v7, 0x3

    .line 12
    const/4 v8, 0x2

    .line 13
    const/4 v9, 0x1

    .line 14
    if-eqz v2, :cond_5

    .line 15
    .line 16
    if-eq v2, v9, :cond_4

    .line 17
    .line 18
    if-eq v2, v8, :cond_3

    .line 19
    .line 20
    if-eq v2, v7, :cond_2

    .line 21
    .line 22
    if-eq v2, v6, :cond_1

    .line 23
    .line 24
    if-ne v2, v5, :cond_0

    .line 25
    .line 26
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object/from16 v2, p1

    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_7

    .line 45
    .line 46
    :cond_2
    iget-wide v8, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->J$0:J

    .line 47
    .line 48
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    move-object/from16 v2, p1

    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :cond_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    move-object/from16 v2, p1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 70
    .line 71
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    sget-object v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 75
    .line 76
    iget-object v10, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 77
    .line 78
    invoke-static {v10}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    invoke-virtual {v2, v10}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiRecentlyUsedDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iget-object v10, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->$codePoint:Ljava/lang/String;

    .line 91
    .line 92
    iput v9, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->label:I

    .line 93
    .line 94
    invoke-interface {v2, v10, v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;->get(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-ne v2, v1, :cond_6

    .line 99
    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :cond_6
    :goto_0
    check-cast v2, Ljava/lang/String;

    .line 103
    .line 104
    iget-object v9, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 105
    .line 106
    invoke-static {v9}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    if-eqz v2, :cond_9

    .line 110
    .line 111
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_7

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_7
    sget-object v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 119
    .line 120
    iget-object v3, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 121
    .line 122
    invoke-static {v3}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v2, v3}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiRecentlyUsedDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    iget-object v3, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->$codePoint:Ljava/lang/String;

    .line 135
    .line 136
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 137
    .line 138
    .line 139
    move-result-wide v6

    .line 140
    iput v5, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->label:I

    .line 141
    .line 142
    invoke-interface {v2, v3, v6, v7, v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;->update(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    if-ne v2, v1, :cond_8

    .line 147
    .line 148
    goto/16 :goto_6

    .line 149
    .line 150
    :cond_8
    :goto_1
    check-cast v2, Ljava/lang/Number;

    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    iget-object v0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 157
    .line 158
    invoke-static {v0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    new-instance v2, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    const-string v3, "insertRecentlyUsed() update value is "

    .line 165
    .line 166
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    invoke-static {v0}, LNj/K;->c(I)V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_7

    .line 184
    .line 185
    :cond_9
    :goto_2
    sget-object v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 186
    .line 187
    iget-object v5, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 188
    .line 189
    invoke-static {v5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-virtual {v2, v5}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiRecentlyUsedDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    iput v8, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->label:I

    .line 202
    .line 203
    invoke-interface {v2, v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;->size(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    if-ne v2, v1, :cond_a

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_a
    :goto_3
    check-cast v2, Ljava/lang/Number;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 213
    .line 214
    .line 215
    move-result-wide v8

    .line 216
    const/16 v2, 0x1e

    .line 217
    .line 218
    int-to-long v10, v2

    .line 219
    sub-long/2addr v8, v10

    .line 220
    cmp-long v2, v8, v3

    .line 221
    .line 222
    if-ltz v2, :cond_c

    .line 223
    .line 224
    iget-object v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 225
    .line 226
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    :goto_4
    cmp-long v2, v8, v3

    .line 230
    .line 231
    if-ltz v2, :cond_c

    .line 232
    .line 233
    sget-object v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 234
    .line 235
    iget-object v5, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 236
    .line 237
    invoke-static {v5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    invoke-virtual {v2, v5}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiRecentlyUsedDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    iput-wide v8, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->J$0:J

    .line 250
    .line 251
    iput v7, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->label:I

    .line 252
    .line 253
    invoke-interface {v2, v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;->deleteEarliestUsed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    if-ne v2, v1, :cond_b

    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_b
    :goto_5
    const-wide/16 v10, -0x1

    .line 261
    .line 262
    add-long/2addr v8, v10

    .line 263
    goto :goto_4

    .line 264
    :cond_c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 265
    .line 266
    .line 267
    move-result-wide v12

    .line 268
    iget-object v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 269
    .line 270
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    sget-object v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 274
    .line 275
    iget-object v3, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 276
    .line 277
    invoke-static {v3}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    invoke-virtual {v2, v3}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiRecentlyUsedDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    new-instance v10, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;

    .line 290
    .line 291
    iget-object v11, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->$codePoint:Ljava/lang/String;

    .line 292
    .line 293
    move-wide v14, v12

    .line 294
    invoke-direct/range {v10 .. v15}, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;-><init>(Ljava/lang/String;JJ)V

    .line 295
    .line 296
    .line 297
    iput v6, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;->label:I

    .line 298
    .line 299
    invoke-interface {v2, v10, v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;->insert(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    if-ne v0, v1, :cond_d

    .line 304
    .line 305
    :goto_6
    return-object v1

    .line 306
    :cond_d
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 307
    .line 308
    return-object v0
.end method
