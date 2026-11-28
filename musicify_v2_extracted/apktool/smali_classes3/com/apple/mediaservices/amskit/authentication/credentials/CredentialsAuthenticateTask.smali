.class public final Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;,
        Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u000c\rB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J$\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0087@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;",
        "",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "options",
        "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Options",
        "OptionsBuilder",
        "AMSKit_fullRelease"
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;->INSTANCE:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;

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

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;->perform$lambda$3(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final perform$lambda$3(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;-><init>(Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-direct {p0, v1, p1, p2, p2}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;)V

    .line 55
    .line 56
    .line 57
    iput v2, v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$1;->label:I

    .line 58
    .line 59
    invoke-static {p0, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, p3, :cond_3

    .line 64
    .line 65
    return-object p3

    .line 66
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 67
    .line 68
    new-instance p1, LVb/N;

    .line 69
    .line 70
    const/4 p2, 0x2

    .line 71
    invoke-direct {p1, p2}, LVb/N;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0
.end method
