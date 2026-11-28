.class final Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->initialize(Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V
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
    c = "com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1"
    f = "EmojiProvider.kt"
    l = {
        0xa6,
        0xa8,
        0xa9,
        0xac,
        0xae,
        0xb1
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
.field final synthetic $emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

.field Z$0:Z

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->$emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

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
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->$emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_7

    .line 22
    .line 23
    :pswitch_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :pswitch_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_4

    .line 32
    :pswitch_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_3

    .line 36
    :pswitch_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :pswitch_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :pswitch_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object p1, Lja/c;->a:Lja/c;

    .line 48
    .line 49
    iput v3, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->label:I

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    sget-object v1, Lja/c;->F:LO2/e$a;

    .line 59
    .line 60
    invoke-virtual {p1, v1, p0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_0

    .line 65
    .line 66
    goto/16 :goto_6

    .line 67
    .line 68
    :cond_0
    :goto_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_3

    .line 75
    .line 76
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getTAG$cp()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->$emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

    .line 80
    .line 81
    iput v2, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->label:I

    .line 82
    .line 83
    invoke-interface {p1, v3, p0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepository;->importEmojis(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_1

    .line 88
    .line 89
    goto :goto_6

    .line 90
    :cond_1
    :goto_1
    sget-object p1, Lja/c;->a:Lja/c;

    .line 91
    .line 92
    const/4 v1, 0x3

    .line 93
    iput v1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->label:I

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 103
    .line 104
    sget-object v3, Lja/c;->F:LO2/e$a;

    .line 105
    .line 106
    invoke-virtual {p1, v3, v1, p0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-ne p1, v0, :cond_2

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    :goto_2
    if-ne p1, v0, :cond_3

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_3
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->$emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

    .line 119
    .line 120
    const/4 v1, 0x4

    .line 121
    iput v1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->label:I

    .line 122
    .line 123
    invoke-interface {p1, p0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepository;->isLastEmojiFetchComplete(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    if-ne p1, v0, :cond_4

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_4
    :goto_4
    check-cast p1, Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_6

    .line 137
    .line 138
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->$emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

    .line 139
    .line 140
    iput-boolean p1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->Z$0:Z

    .line 141
    .line 142
    const/4 p1, 0x5

    .line 143
    iput p1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->label:I

    .line 144
    .line 145
    invoke-interface {v1, p0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepository;->isEmojiAvailableLocally(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    if-ne p1, v0, :cond_5

    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_5
    :goto_5
    check-cast p1, Ljava/lang/Boolean;

    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-nez p1, :cond_7

    .line 159
    .line 160
    :cond_6
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getTAG$cp()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->$emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

    .line 164
    .line 165
    const/4 v1, 0x6

    .line 166
    iput v1, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->label:I

    .line 167
    .line 168
    const/4 v1, 0x0

    .line 169
    invoke-interface {p1, v1, p0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepository;->importEmojis(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    if-ne p1, v0, :cond_7

    .line 174
    .line 175
    :goto_6
    return-object v0

    .line 176
    :cond_7
    :goto_7
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;->$emojiRepository:Lcom/apple/android/music/data/emoji/repository/EmojiRepository;

    .line 177
    .line 178
    invoke-interface {p0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepository;->ensureEmojiWorkerIsRunning()V

    .line 179
    .line 180
    .line 181
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderStatus$cp()Landroidx/lifecycle/MutableLiveData;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    new-instance p1, Ljava/lang/Integer;

    .line 186
    .line 187
    invoke-direct {p1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
