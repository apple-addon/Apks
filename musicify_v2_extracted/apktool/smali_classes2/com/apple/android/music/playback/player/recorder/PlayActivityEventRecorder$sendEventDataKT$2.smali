.class final Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;->sendEventDataKT(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2"
    f = "PlayActivityEventRecorder.kt"
    l = {
        0x7f,
        0x92
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)Z"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $eventData:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->$eventData:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->this$0:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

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
    new-instance p1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->$eventData:Ljava/util/Map;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->this$0:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;-><init>(Ljava/util/Map;Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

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
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->L$0:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorderResponse$Companion;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->$eventData:Ljava/util/Map;

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->this$0:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 49
    .line 50
    iput v3, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->label:I

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;->getFeedRequestPostUrlKT(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_4

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 60
    .line 61
    if-eqz p1, :cond_7

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_5

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    new-instance v1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 71
    .line 72
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 73
    .line 74
    .line 75
    iget-object v3, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->$eventData:Ljava/util/Map;

    .line 76
    .line 77
    invoke-virtual {v1, v3}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v1}, Lcom/apple/android/music/storeapi/bplist/c;->h(Lcom/apple/android/music/storeapi/bplist/a;)[B

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    :try_start_1
    sget-object v3, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorderResponse;->Companion:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorderResponse$Companion;

    .line 85
    .line 86
    new-instance v4, Ltb/c$a;

    .line 87
    .line 88
    invoke-direct {v4}, Ltb/c$a;-><init>()V

    .line 89
    .line 90
    .line 91
    sget-object v5, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 92
    .line 93
    invoke-virtual {v4, v5}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4, p1}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string p1, "Content-Type"

    .line 100
    .line 101
    const-string v5, "application/x-apple-plist"

    .line 102
    .line 103
    invoke-virtual {v4, p1, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string p1, "X-Guid"

    .line 107
    .line 108
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {v5}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v5}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v4, p1, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4, v1}, Ltb/c$a;->b([B)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4}, Ltb/c$a;->a()Ltb/b;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object v3, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->L$0:Ljava/lang/Object;

    .line 134
    .line 135
    iput v2, p0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;->label:I

    .line 136
    .line 137
    invoke-static {p1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-ne p1, v0, :cond_6

    .line 142
    .line 143
    :goto_1
    return-object v0

    .line 144
    :cond_6
    move-object p0, v3

    .line 145
    :goto_2
    check-cast p1, Ltb/f;

    .line 146
    .line 147
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorderResponse$Companion;->toEventRecorderResponse(Ltb/f;)Z

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 152
    .line 153
    .line 154
    move-result-object p0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 155
    return-object p0

    .line 156
    :catch_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 157
    .line 158
    return-object p0

    .line 159
    :catch_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_7
    :goto_3
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 163
    .line 164
    return-object p0
.end method
