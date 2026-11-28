.class public final Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u0008J4\u0010\t\u001a\u00020\n2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000c2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000c2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0086@\u00a2\u0006\u0002\u0010\u000fJV\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00110\u0011j\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000c2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000cH\u0082@\u00a2\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000c2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000cH\u0007J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0008\u0010\u001a\u001a\u00020\u0007H\u0007J.\u0010\u001b\u001a\u00020\n2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000c2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000c2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "getMiniSinfsMetadata",
        "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getMiniSinfs",
        "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;",
        "adamIds",
        "",
        "flavors",
        "miniSinfsMetadata",
        "(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "requestMiniSinfs",
        "",
        "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsResponseData;",
        "metadata",
        "guid",
        "(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "createJsonBody",
        "Lorg/json/JSONObject;",
        "createResponseMiniSinfs",
        "miniSinfs",
        "getMiniSinfConfigBlocking",
        "getMiniSinfsBlocking",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

.field public static final TAG:Ljava/lang/String; = "MiniSinfsController"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->INSTANCE:Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$requestMiniSinfs(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->requestMiniSinfs(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final getMiniSinfConfigBlocking()Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfConfigBlocking$1;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfConfigBlocking$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lei/f;->a:Lei/f;

    .line 22
    .line 23
    invoke-static {v1, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v1, "This function cannot be called from the main thread."

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public static final getMiniSinfsBlocking(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;",
            ")",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;"
        }
    .end annotation

    .line 1
    const-string v0, "adamIds"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "flavors"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsBlocking$1;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsBlocking$1;-><init>(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lei/f;->a:Lei/f;

    .line 33
    .line 34
    invoke-static {p0, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;

    .line 39
    .line 40
    return-object p0
.end method

.method private final requestMiniSinfs(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;-><init>(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->getFetchUrl()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p5

    .line 55
    invoke-static {p5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 56
    .line 57
    .line 58
    move-result-object p5

    .line 59
    invoke-virtual {p5}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-eqz v2, :cond_5

    .line 64
    .line 65
    invoke-virtual {p5}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_5

    .line 70
    .line 71
    invoke-virtual {p5}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-nez v2, :cond_3

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    invoke-virtual {p0, p2, p3, p4}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->createJsonBody(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lorg/json/JSONObject;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    :try_start_1
    new-instance p2, Ltb/c$a;

    .line 83
    .line 84
    invoke-direct {p2}, Ltb/c$a;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->getFetchUrl()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p2, p1}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 95
    .line 96
    invoke-virtual {p2, p1}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const-string p1, "toString(...)"

    .line 104
    .line 105
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 109
    .line 110
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const-string p1, "getBytes(...)"

    .line 115
    .line 116
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, p0}, Ltb/c$a;->b([B)V

    .line 120
    .line 121
    .line 122
    const-string p0, "Content-Type"

    .line 123
    .line 124
    const-string p1, "application/json"

    .line 125
    .line 126
    invoke-virtual {p2, p0, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2}, Ltb/c$a;->a()Ltb/b;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    iput v3, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->label:I

    .line 134
    .line 135
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p5

    .line 139
    if-ne p5, v1, :cond_4

    .line 140
    .line 141
    return-object v1

    .line 142
    :cond_4
    :goto_1
    check-cast p5, Ltb/f;

    .line 143
    .line 144
    invoke-static {p5}, LH1/n;->i(Ltb/f;)V

    .line 145
    .line 146
    .line 147
    new-instance p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$responseType$1;

    .line 148
    .line 149
    invoke-direct {p0}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$responseType$1;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    new-instance p1, Lcom/google/gson/Gson;

    .line 157
    .line 158
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 159
    .line 160
    .line 161
    iget-object p2, p5, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 162
    .line 163
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-virtual {p1, p2, p0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    check-cast p0, Ljava/util/Map;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 175
    .line 176
    return-object p0

    .line 177
    :catch_0
    move-exception p0

    .line 178
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    new-instance p0, Ljava/util/HashMap;

    .line 182
    .line 183
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 184
    .line 185
    .line 186
    return-object p0

    .line 187
    :cond_5
    :goto_2
    invoke-virtual {p5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    new-instance p0, Ljava/util/HashMap;

    .line 191
    .line 192
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 193
    .line 194
    .line 195
    return-object p0
.end method


# virtual methods
.method public final createJsonBody(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lorg/json/JSONObject;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lorg/json/JSONObject;"
        }
    .end annotation

    .line 1
    const-string p0, "guid"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "adamIds"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "flavors"

    .line 12
    .line 13
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lorg/json/JSONObject;

    .line 17
    .line 18
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    new-instance p0, Lorg/json/JSONArray;

    .line 25
    .line 26
    invoke-direct {p0}, Lorg/json/JSONArray;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    if-eqz p3, :cond_0

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    check-cast p3, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, p3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {v2, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    new-instance p0, Lorg/json/JSONArray;

    .line 53
    .line 54
    invoke-direct {p0}, Lorg/json/JSONArray;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_1

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p0, p2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    invoke-virtual {v2, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 78
    .line 79
    .line 80
    return-object v2
.end method

.method public final createResponseMiniSinfs(Lorg/json/JSONObject;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;
    .locals 9

    .line 1
    const-string p0, "miniSinfs"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "miniSinfsMetadata"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "keys(...)"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/lang/String;

    .line 36
    .line 37
    new-instance v3, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const-string v5, "null cannot be cast to non-null type org.json.JSONObject"

    .line 47
    .line 48
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast v4, Lorg/json/JSONObject;

    .line 52
    .line 53
    invoke-virtual {v4}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_0

    .line 65
    .line 66
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    check-cast v6, Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    const-string v8, "null cannot be cast to non-null type kotlin.String"

    .line 77
    .line 78
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    check-cast v7, Ljava/lang/String;

    .line 82
    .line 83
    invoke-interface {v3, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_0
    invoke-interface {p0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    new-instance p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;

    .line 99
    .line 100
    invoke-direct {p1, p2}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;-><init>(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;->addMiniSinfsResponseData(Ljava/util/Map;)V

    .line 104
    .line 105
    .line 106
    return-object p1
.end method

.method public final getMiniSinfs(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;-><init>(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget p0, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->I$0:I

    .line 40
    .line 41
    iget-object p1, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$4:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;

    .line 44
    .line 45
    iget-object p2, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$3:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p2, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 48
    .line 49
    iget-object p3, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$2:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p3, Ljava/util/List;

    .line 52
    .line 53
    iget-object v2, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$1:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Ljava/util/List;

    .line 56
    .line 57
    iget-object v4, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v4, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

    .line 60
    .line 61
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    move-object v5, v2

    .line 65
    move v2, p0

    .line 66
    move-object p0, v5

    .line 67
    move-object v5, p2

    .line 68
    move-object v8, p3

    .line 69
    move-object v9, v0

    .line 70
    goto/16 :goto_5

    .line 71
    .line 72
    :catch_0
    move-exception v0

    .line 73
    move-object p0, v0

    .line 74
    goto/16 :goto_6

    .line 75
    .line 76
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 79
    .line 80
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$2:Ljava/lang/Object;

    .line 85
    .line 86
    move-object p2, p0

    .line 87
    check-cast p2, Ljava/util/List;

    .line 88
    .line 89
    iget-object p0, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$1:Ljava/lang/Object;

    .line 90
    .line 91
    move-object p1, p0

    .line 92
    check-cast p1, Ljava/util/List;

    .line 93
    .line 94
    iget-object p0, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$0:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

    .line 97
    .line 98
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    if-eqz p3, :cond_4

    .line 106
    .line 107
    invoke-virtual {p3}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->getFetchUrl()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p4

    .line 111
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 112
    .line 113
    .line 114
    move-result p4

    .line 115
    if-nez p4, :cond_6

    .line 116
    .line 117
    :cond_4
    iput-object p0, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$0:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p1, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    iput-object p2, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$2:Ljava/lang/Object;

    .line 122
    .line 123
    iput v4, v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->label:I

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->getMiniSinfsMetadata(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p4

    .line 129
    if-ne p4, v1, :cond_5

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_5
    :goto_1
    move-object p3, p4

    .line 133
    check-cast p3, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 134
    .line 135
    :cond_6
    new-instance p4, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;

    .line 136
    .line 137
    invoke-direct {p4, p3}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;-><init>(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p3}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->getSize()I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-gtz v2, :cond_7

    .line 145
    .line 146
    return-object p4

    .line 147
    :cond_7
    const/4 v2, 0x0

    .line 148
    move-object v4, p0

    .line 149
    move-object p0, p1

    .line 150
    move-object v8, p2

    .line 151
    move-object v5, p3

    .line 152
    move-object p1, p4

    .line 153
    move-object v9, v0

    .line 154
    :goto_2
    :try_start_1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    if-ge v2, p2, :cond_a

    .line 159
    .line 160
    invoke-virtual {v5}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->getSize()I

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    add-int/2addr p2, v2

    .line 165
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result p3

    .line 169
    if-le p2, p3, :cond_8

    .line 170
    .line 171
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 172
    .line 173
    .line 174
    move-result p3

    .line 175
    goto :goto_3

    .line 176
    :cond_8
    move p3, p2

    .line 177
    :goto_3
    invoke-interface {p0, v2, p3}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    invoke-virtual {p3}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 186
    .line 187
    .line 188
    move-result-object p3

    .line 189
    invoke-virtual {p3}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    iput-object v4, v9, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$0:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object p0, v9, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$1:Ljava/lang/Object;

    .line 196
    .line 197
    iput-object v8, v9, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$2:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object v5, v9, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$3:Ljava/lang/Object;

    .line 200
    .line 201
    iput-object p1, v9, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->L$4:Ljava/lang/Object;

    .line 202
    .line 203
    iput p2, v9, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->I$0:I

    .line 204
    .line 205
    iput v3, v9, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfs$1;->label:I

    .line 206
    .line 207
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->requestMiniSinfs(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p4

    .line 211
    if-ne p4, v1, :cond_9

    .line 212
    .line 213
    :goto_4
    return-object v1

    .line 214
    :cond_9
    move v2, p2

    .line 215
    :goto_5
    check-cast p4, Ljava/util/Map;

    .line 216
    .line 217
    invoke-virtual {p1, p4}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;->addMiniSinfsResponseData(Ljava/util/Map;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 218
    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_a
    return-object p1

    .line 222
    :goto_6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    return-object p1
.end method

.method public final getMiniSinfsMetadata(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string v0, "version or size was not found "

    .line 2
    .line 3
    instance-of v1, p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;->label:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;->label:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;

    .line 23
    .line 24
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;-><init>(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p0, v1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, v1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;->label:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iput v3, v1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$getMiniSinfsMetadata$1;->label:I

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    const/4 v3, 0x3

    .line 61
    invoke-static {p0, v2, v1, v3}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, p1, :cond_3

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 69
    .line 70
    const-string p1, "fetchSinfs"

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/Bag;->urlFromKey(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string v1, "mini-sinf-version"

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    invoke-virtual {p0, v1, v2}, Lcom/apple/android/music/storeapi/model/Bag;->intFromKey(Ljava/lang/String;I)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    const-string v3, "max-mini-sinf-batch-size"

    .line 84
    .line 85
    invoke-virtual {p0, v3, v2}, Lcom/apple/android/music/storeapi/model/Bag;->intFromKey(Ljava/lang/String;I)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz v1, :cond_4

    .line 90
    .line 91
    if-eqz p0, :cond_4

    .line 92
    .line 93
    new-instance v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 94
    .line 95
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {v0, v1, p0, p1}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;-><init>(IILjava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object v0

    .line 102
    :cond_4
    new-instance p1, Ljava/lang/Exception;

    .line 103
    .line 104
    new-instance v2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v0, " "

    .line 113
    .line 114
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 128
    :catch_0
    move-exception v0

    .line 129
    move-object p0, v0

    .line 130
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    new-instance v0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 134
    .line 135
    const/4 v2, 0x0

    .line 136
    const/4 v3, 0x0

    .line 137
    const/4 v1, 0x0

    .line 138
    const/4 v4, 0x7

    .line 139
    const/4 v5, 0x0

    .line 140
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;-><init>(IILjava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 141
    .line 142
    .line 143
    return-object v0
.end method
