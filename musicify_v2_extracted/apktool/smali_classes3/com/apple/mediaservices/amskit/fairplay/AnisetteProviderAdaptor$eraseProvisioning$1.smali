.class final Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;->eraseProvisioning(J)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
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
    c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1"
    f = "IAnisetteProvider.kt"
    l = {
        0x91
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
.field final synthetic $completable:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

.field final synthetic $dsid:J

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;",
            "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->$completable:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->this$0:Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;

    .line 4
    .line 5
    iput-wide p3, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->$dsid:J

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance v0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->$completable:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->this$0:Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;

    .line 6
    .line 7
    iget-wide v3, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->$dsid:J

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;JLkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->label:I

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
    goto :goto_1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->this$0:Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;

    .line 30
    .line 31
    iget-wide v3, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->$dsid:J

    .line 32
    .line 33
    :try_start_1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;->access$getAnisetteProvider$p(Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;)Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput v2, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->label:I

    .line 38
    .line 39
    invoke-interface {p1, v3, v4, p0}, Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;->eraseProvisioning-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 47
    .line 48
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 53
    .line 54
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 65
    .line 66
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lkotlin/Unit;

    .line 81
    .line 82
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 83
    .line 84
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lkotlin/Unit;)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_4
    new-instance p1, Lai/n;

    .line 89
    .line 90
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 91
    .line 92
    .line 93
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    :goto_1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 95
    .line 96
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 101
    .line 102
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 103
    .line 104
    .line 105
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$eraseProvisioning$1;->$completable:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 106
    .line 107
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;)V

    .line 108
    .line 109
    .line 110
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0
.end method
