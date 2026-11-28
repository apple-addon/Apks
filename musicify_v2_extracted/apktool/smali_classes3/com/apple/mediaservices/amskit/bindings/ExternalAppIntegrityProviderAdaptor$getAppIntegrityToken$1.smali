.class final Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;->getAppIntegrityToken()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;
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
    c = "com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1"
    f = "ExternalAppIntegrityProviderAdaptor.kt"
    l = {
        0xf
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
.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;Lkotlin/coroutines/Continuation;)V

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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->label:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;->getProvider()Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->label:I

    .line 32
    .line 33
    invoke-interface {p1, p0}, Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;->getAppIntegrityToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider$AppIntegrityData;

    .line 45
    .line 46
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider$AppIntegrityData;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v1, Lorg/bytedeco/javacpp/BytePointer;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;->getAppIntegrityToken()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :try_start_0
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider$AppIntegrityData;->appIntegrityToken(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider$AppIntegrityData;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 59
    .line 60
    .line 61
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 62
    .line 63
    .line 64
    new-instance v1, Lorg/bytedeco/javacpp/BytePointer;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider$AppIntegrityData;->getIntegrityApiContextString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {v1, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :try_start_1
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider$AppIntegrityData;->integrityApiContextString(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider$AppIntegrityData;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    .line 76
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 77
    .line 78
    .line 79
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptional;

    .line 80
    .line 81
    invoke-direct {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptional;-><init>(Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider$AppIntegrityData;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :catchall_0
    move-exception p0

    .line 86
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 87
    :catchall_1
    move-exception p1

    .line 88
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :catchall_2
    move-exception p0

    .line 93
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 94
    :catchall_3
    move-exception p1

    .line 95
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    throw p1

    .line 99
    :cond_3
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptional;

    .line 100
    .line 101
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptional;-><init>()V

    .line 102
    .line 103
    .line 104
    :goto_1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;

    .line 105
    .line 106
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAppIntegrityDataOptional;

    .line 107
    .line 108
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAppIntegrityDataOptional;-><init>(Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptional;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedAppIntegrityDataOptional;)V

    .line 112
    .line 113
    .line 114
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0
.end method
