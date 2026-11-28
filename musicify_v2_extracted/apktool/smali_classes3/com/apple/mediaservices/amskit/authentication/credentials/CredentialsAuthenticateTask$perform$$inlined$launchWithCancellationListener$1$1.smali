.class public final Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1"
    f = "CredentialsAuthenticateTask.kt"
    l = {
        0x1b
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V",
        "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

.field label:I


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->$options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 2
    .line 3
    const/4 p2, 0x2

    .line 4
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance p1, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->$options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 4
    .line 5
    invoke-direct {p1, p2, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;)V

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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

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
    :cond_0
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :try_start_1
    iput v2, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->label:I

    .line 28
    .line 29
    invoke-static {p0}, LNj/S;->a(Lgi/c;)Lfi/a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-ne p1, v0, :cond_2

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    :goto_0
    new-instance p1, Lai/h;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 39
    .line 40
    .line 41
    throw p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 42
    :goto_1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;->$options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;->getHandlerCoroutineScope$AMSKit_fullRelease()LNj/G;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const-string v0, "cleaning up CredentialsAuthenticateTask"

    .line 49
    .line 50
    invoke-static {p0, v0, p1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0
.end method
