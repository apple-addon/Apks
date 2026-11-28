.class final Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;->handleOpenURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;B)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;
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
    c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1"
    f = "IWebHandler.kt"
    l = {
        0xad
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
.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

.field final synthetic $type:B

.field final synthetic $url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;Lcom/apple/mediaservices/amskit/bindings/AMSURL;BLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;",
            "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
            "B",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 6
    .line 7
    iput-byte p4, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$type:B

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

.method public static synthetic c(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->invokeSuspend$lambda$3$lambda$2(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$3$lambda$2(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 8
    .line 9
    iget-byte v4, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$type:B

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;Lcom/apple/mediaservices/amskit/bindings/AMSURL;BLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 33
    .line 34
    iget-byte v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$type:B

    .line 35
    .line 36
    :try_start_1
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;->getEntries()Lhi/a;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_6

    .line 49
    .line 50
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    move-object v6, v5

    .line 55
    check-cast v6, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;

    .line 56
    .line 57
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;->getValue$AMSKit_fullRelease()B

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-ne v6, v3, :cond_2

    .line 62
    .line 63
    check-cast v5, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;->getWebHandler()Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->toURL$AMSKit_fullRelease()Ljava/net/URL;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iput v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->label:I

    .line 74
    .line 75
    invoke-interface {p1, v1, v5, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;->handleOpenUrl(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v0, :cond_3

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 83
    .line 84
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/h;

    .line 85
    .line 86
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 94
    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 98
    .line 99
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;

    .line 110
    .line 111
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 116
    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 126
    .line 127
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;

    .line 128
    .line 129
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_5
    new-instance p1, Lai/n;

    .line 134
    .line 135
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 136
    .line 137
    .line 138
    throw p1

    .line 139
    :cond_6
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 140
    .line 141
    const-string v0, "Collection contains no element matching the predicate."

    .line 142
    .line 143
    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 147
    :goto_1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 148
    .line 149
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;

    .line 154
    .line 155
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 156
    .line 157
    .line 158
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleOpenURL$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

    .line 159
    .line 160
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;)V

    .line 161
    .line 162
    .line 163
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0
.end method
