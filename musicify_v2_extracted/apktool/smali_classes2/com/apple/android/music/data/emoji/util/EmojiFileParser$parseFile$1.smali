.class final Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->parseFile(Ljava/io/BufferedReader;Ljava/io/InputStreamReader;)LQj/g;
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
        "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;",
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
    c = "com.apple.android.music.data.emoji.util.EmojiFileParser$parseFile$1"
    f = "EmojiFileParser.kt"
    l = {
        0x5c,
        0x6d,
        0x72
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LQj/h;",
        "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;",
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
.field final synthetic $bufferedReader:Ljava/io/BufferedReader;

.field final synthetic $inputStreamReader:Ljava/io/InputStreamReader;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Ljava/io/BufferedReader;Ljava/io/InputStreamReader;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/BufferedReader;",
            "Ljava/io/InputStreamReader;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$inputStreamReader:Ljava/io/InputStreamReader;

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
    new-instance v0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$inputStreamReader:Ljava/io/InputStreamReader;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;-><init>(Ljava/io/BufferedReader;Ljava/io/InputStreamReader;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->L$0:Ljava/lang/Object;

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
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQj/h;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->invoke(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    if-eq v0, v4, :cond_2

    .line 11
    .line 12
    if-eq v0, v3, :cond_1

    .line 13
    .line 14
    if-ne v0, v2, :cond_0

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto/16 :goto_8

    .line 20
    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    goto/16 :goto_a

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->L$0:Ljava/lang/Object;

    .line 34
    .line 35
    move-object v3, v0

    .line 36
    check-cast v3, LQj/h;

    .line 37
    .line 38
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :catch_0
    move-exception v0

    .line 43
    :goto_0
    move-object p1, v0

    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v5, v0

    .line 49
    check-cast v5, LQj/h;

    .line 50
    .line 51
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 52
    .line 53
    .line 54
    move-object p1, v5

    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :catch_1
    move-exception v0

    .line 58
    move-object p1, v0

    .line 59
    move-object v3, v5

    .line 60
    goto/16 :goto_6

    .line 61
    .line 62
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, LQj/h;

    .line 68
    .line 69
    :try_start_3
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :goto_1
    if-nez v0, :cond_7

    .line 76
    .line 77
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$isEOF$p()Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-nez v5, :cond_4

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getCurrentGroupName$p()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$setGroupNameToEmit$p(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getCurrentSubGroupName$p()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$setSubGroupNameToEmit$p(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getEmojiListToEmit$p()Ljava/util/ArrayList;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getCurrentEmojiDataList$p()Ljava/util/ArrayList;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getCurrentEmojiDataList$p()Ljava/util/ArrayList;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 114
    .line 115
    .line 116
    new-instance v0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    .line 117
    .line 118
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getGroupNameToEmit$p()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getSubGroupNameToEmit$p()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getEmojiListToEmit$p()Ljava/util/ArrayList;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-direct {v0, v5, v6, v7, v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V

    .line 131
    .line 132
    .line 133
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->L$0:Ljava/lang/Object;

    .line 134
    .line 135
    iput v3, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->label:I

    .line 136
    .line 137
    invoke-interface {p1, v0, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 141
    if-ne v0, v1, :cond_5

    .line 142
    .line 143
    goto/16 :goto_7

    .line 144
    .line 145
    :cond_5
    move-object v3, p1

    .line 146
    :goto_2
    :try_start_4
    sget-object p1, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->INSTANCE:Lcom/apple/android/music/data/emoji/util/EmojiFileParser;

    .line 147
    .line 148
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$resetAllVariables(Lcom/apple/android/music/data/emoji/util/EmojiFileParser;)V

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getTAG$p()Ljava/lang/String;
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$inputStreamReader:Ljava/io/InputStreamReader;

    .line 155
    .line 156
    if-eqz p1, :cond_6

    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/io/InputStreamReader;->close()V

    .line 159
    .line 160
    .line 161
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 162
    .line 163
    if-eqz p0, :cond_d

    .line 164
    .line 165
    :goto_3
    invoke-virtual {p0}, Ljava/io/BufferedReader;->close()V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_9

    .line 169
    .line 170
    :catch_2
    move-exception v0

    .line 171
    move-object v3, p1

    .line 172
    goto/16 :goto_0

    .line 173
    .line 174
    :cond_7
    :goto_4
    :try_start_5
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getValueToSkipTo$p()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-lez v5, :cond_8

    .line 183
    .line 184
    sget-object v5, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->INSTANCE:Lcom/apple/android/music/data/emoji/util/EmojiFileParser;

    .line 185
    .line 186
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getValueToSkipTo$p()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    invoke-static {v5, v6, v0}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$skipUntilIsFound(Lcom/apple/android/music/data/emoji/util/EmojiFileParser;Ljava/lang/String;Ljava/lang/String;)Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-nez v5, :cond_8

    .line 195
    .line 196
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 197
    .line 198
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    goto :goto_1

    .line 203
    :cond_8
    const-string v5, ""

    .line 204
    .line 205
    invoke-static {v5}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$setValueToSkipTo$p(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    sget-object v5, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->INSTANCE:Lcom/apple/android/music/data/emoji/util/EmojiFileParser;

    .line 209
    .line 210
    invoke-static {v5, v0}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$parseLine(Lcom/apple/android/music/data/emoji/util/EmojiFileParser;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getShouldEmit$p()Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_a

    .line 218
    .line 219
    new-instance v5, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    .line 220
    .line 221
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getGroupNameToEmit$p()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getSubGroupNameToEmit$p()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getEmojiListToEmit$p()Ljava/util/ArrayList;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    const/16 v10, 0x8

    .line 234
    .line 235
    const/4 v11, 0x0

    .line 236
    const/4 v9, 0x0

    .line 237
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZILkotlin/jvm/internal/g;)V

    .line 238
    .line 239
    .line 240
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->L$0:Ljava/lang/Object;

    .line 241
    .line 242
    iput v4, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->label:I

    .line 243
    .line 244
    invoke-interface {p1, v5, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    if-ne v0, v1, :cond_9

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_9
    :goto_5
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getEmojiListToEmit$p()Ljava/util/ArrayList;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 256
    .line 257
    .line 258
    const/4 v0, 0x0

    .line 259
    invoke-static {v0}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$setShouldEmit$p(Z)V

    .line 260
    .line 261
    .line 262
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 263
    .line 264
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 268
    goto/16 :goto_1

    .line 269
    .line 270
    :goto_6
    :try_start_6
    invoke-static {}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->access$getTAG$p()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    new-instance v4, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    .line 277
    .line 278
    const-string v5, ""

    .line 279
    .line 280
    const-string v6, ""

    .line 281
    .line 282
    sget-object v7, Lbi/x;->a:Lbi/x;

    .line 283
    .line 284
    const/16 v9, 0x8

    .line 285
    .line 286
    const/4 v10, 0x0

    .line 287
    const/4 v8, 0x0

    .line 288
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZILkotlin/jvm/internal/g;)V

    .line 289
    .line 290
    .line 291
    const/4 p1, 0x0

    .line 292
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->L$0:Ljava/lang/Object;

    .line 293
    .line 294
    iput v2, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->label:I

    .line 295
    .line 296
    invoke-interface {v3, v4, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 300
    if-ne p1, v1, :cond_b

    .line 301
    .line 302
    :goto_7
    return-object v1

    .line 303
    :cond_b
    :goto_8
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$inputStreamReader:Ljava/io/InputStreamReader;

    .line 304
    .line 305
    if-eqz p1, :cond_c

    .line 306
    .line 307
    invoke-virtual {p1}, Ljava/io/InputStreamReader;->close()V

    .line 308
    .line 309
    .line 310
    :cond_c
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 311
    .line 312
    if-eqz p0, :cond_d

    .line 313
    .line 314
    goto/16 :goto_3

    .line 315
    .line 316
    :cond_d
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 317
    .line 318
    return-object p0

    .line 319
    :goto_a
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$inputStreamReader:Ljava/io/InputStreamReader;

    .line 320
    .line 321
    if-eqz v0, :cond_e

    .line 322
    .line 323
    invoke-virtual {v0}, Ljava/io/InputStreamReader;->close()V

    .line 324
    .line 325
    .line 326
    :cond_e
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser$parseFile$1;->$bufferedReader:Ljava/io/BufferedReader;

    .line 327
    .line 328
    if-eqz p0, :cond_f

    .line 329
    .line 330
    invoke-virtual {p0}, Ljava/io/BufferedReader;->close()V

    .line 331
    .line 332
    .line 333
    :cond_f
    throw p1
.end method
