.class public final Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;,
        Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J<\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0008H\u0083@\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014JD\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0008H\u0083@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u000c2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ:\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0087@\u00a2\u0006\u0004\u0008\u001c\u0010\u000fJ&\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
        "options",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "type",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "",
        "onNeedPageView",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "performInternal",
        "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "rootError",
        "",
        "shouldContinueToLoudAuth",
        "(Lcom/apple/mediaservices/amskit/AMSException;)Z",
        "",
        "ckToken",
        "performCredentialsAuthentication",
        "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "account",
        "getCkToken",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "perform",
        "performNonInteractive",
        "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Options",
        "AMSUIKit_release"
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;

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

.method public static synthetic a(Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performCredentialsAuthentication$lambda$8(Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$performCredentialsAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performCredentialsAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$performInternal(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performInternal(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getCkToken(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amskit/AMSException;
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 5
    .line 6
    const-string v0, "Account is null"

    .line 7
    .line 8
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->getCkToken$lambda$9(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;-><init>(Lcom/apple/mediaservices/amskit/AMSException;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsLocal()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 23
    .line 24
    const-string v0, "Account is local"

    .line 25
    .line 26
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->getCkToken$lambda$9(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;-><init>(Lcom/apple/mediaservices/amskit/AMSException;)V

    .line 31
    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_1
    const-string v0, "com.apple.gs.ck"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Ljava/lang/Void;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 52
    .line 53
    const-string v0, "Account is missing continuation key"

    .line 54
    .line 55
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->getCkToken$lambda$9(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;-><init>(Lcom/apple/mediaservices/amskit/AMSException;)V

    .line 60
    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_2
    :try_start_0
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 64
    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-static {p1, p0, v1, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {v0, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lgk/B;->f()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 85
    .line 86
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;-><init>(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_3
    const-string p0, "ckToken is not a string"

    .line 95
    .line 96
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 97
    .line 98
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1
    :try_end_0
    .catch Lbk/i; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    :catch_0
    move-exception p0

    .line 103
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 104
    .line 105
    const-string v0, "ck token json type is invalid"

    .line 106
    .line 107
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->getCkToken$lambda$9(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;-><init>(Lcom/apple/mediaservices/amskit/AMSException;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :catch_1
    move-exception p0

    .line 116
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 117
    .line 118
    const-string v0, "ck token json serialization failed"

    .line 119
    .line 120
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->getCkToken$lambda$9(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;-><init>(Lcom/apple/mediaservices/amskit/AMSException;)V

    .line 125
    .line 126
    .line 127
    :goto_0
    return-object p1
.end method

.method private static final getCkToken$lambda$9(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;
    .locals 10

    .line 1
    const-string v0, "msg"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 7
    .line 8
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 9
    .line 10
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 11
    .line 12
    const/16 v8, 0x28

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v7, 0x0

    .line 17
    move-object v4, p0

    .line 18
    move-object v6, p1

    .line 19
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method private final performCredentialsAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->label:I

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
    goto/16 :goto_1

    .line 40
    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-eqz p0, :cond_6

    .line 57
    .line 58
    sget-object p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;->Companion:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options$Companion;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getBag()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    new-instance v3, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;

    .line 69
    .line 70
    const-string v4, ""

    .line 71
    .line 72
    invoke-direct {v3, p0, v1, v4}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v2}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->setCanMakeAccountActive(Z)V

    .line 76
    .line 77
    .line 78
    new-instance p0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;

    .line 79
    .line 80
    sget-object v1, Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;->CKToken:Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;

    .line 81
    .line 82
    invoke-direct {p0, p2, v1}, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->setCredential(Lcom/apple/mediaservices/amskit/authentication/AccountCredential;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getUsername()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->setUserName(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAdditionalHTTPHeaders()LFj/i;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->withAdditionalHTTPHeaders(LFj/i;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getUserAgent()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->setUserAgent(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getUserAgentSuffix()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->setUserAgentSuffix(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getOverrideA()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-eqz p0, :cond_3

    .line 129
    .line 130
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->withAOverride(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :cond_3
    if-eqz p4, :cond_4

    .line 134
    .line 135
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;

    .line 136
    .line 137
    invoke-direct {p0, p1, p4}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->setHandler(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V

    .line 141
    .line 142
    .line 143
    :cond_4
    invoke-virtual {v3, p3}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->setType(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    sget-object p2, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;->INSTANCE:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;

    .line 151
    .line 152
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iput v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->label:I

    .line 157
    .line 158
    invoke-virtual {p2, p1, p0, v0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-ne p0, p5, :cond_5

    .line 163
    .line 164
    return-object p5

    .line 165
    :cond_5
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 166
    .line 167
    new-instance p1, LBa/q;

    .line 168
    .line 169
    const/4 p2, 0x7

    .line 170
    invoke-direct {p1, p2}, LBa/q;-><init>(I)V

    .line 171
    .line 172
    .line 173
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    return-object p0

    .line 178
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 179
    .line 180
    const-string p1, "account should never be null here"

    .line 181
    .line 182
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p0
.end method

.method private static final performCredentialsAuthentication$lambda$8(Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final performInternal(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

    .line 32
    .line 33
    const/4 v7, 0x5

    .line 34
    const/4 v2, 0x4

    .line 35
    const/4 v3, 0x3

    .line 36
    const/4 v4, 0x2

    .line 37
    const/4 v5, 0x1

    .line 38
    if-eqz v1, :cond_6

    .line 39
    .line 40
    if-eq v1, v5, :cond_5

    .line 41
    .line 42
    if-eq v1, v4, :cond_4

    .line 43
    .line 44
    if-eq v1, v3, :cond_3

    .line 45
    .line 46
    if-eq v1, v2, :cond_2

    .line 47
    .line 48
    if-ne v1, v7, :cond_1

    .line 49
    .line 50
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-object p4

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object p1, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->L$1:Ljava/lang/Object;

    .line 63
    .line 64
    move-object p3, p1

    .line 65
    check-cast p3, Loi/l;

    .line 66
    .line 67
    iget-object p1, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 70
    .line 71
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    move-object v1, p0

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-object p4

    .line 80
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-object p4

    .line 84
    :cond_5
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-object p4

    .line 88
    :cond_6
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object p4, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    aget p4, p4, v1

    .line 98
    .line 99
    if-eq p4, v5, :cond_14

    .line 100
    .line 101
    if-eq p4, v4, :cond_10

    .line 102
    .line 103
    if-ne p4, v3, :cond_f

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    invoke-direct {p0, p4}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->getCkToken(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 110
    .line 111
    .line 112
    move-result-object p4

    .line 113
    instance-of v1, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 114
    .line 115
    if-eqz v1, :cond_c

    .line 116
    .line 117
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 118
    .line 119
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p4

    .line 123
    move-object v3, p4

    .line 124
    check-cast v3, Ljava/lang/String;

    .line 125
    .line 126
    iput-object p1, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->L$0:Ljava/lang/Object;

    .line 127
    .line 128
    iput-object p3, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->L$1:Ljava/lang/Object;

    .line 129
    .line 130
    iput v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

    .line 131
    .line 132
    move-object v1, p0

    .line 133
    move-object v2, p1

    .line 134
    move-object v4, p2

    .line 135
    move-object v5, p3

    .line 136
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performCredentialsAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p4

    .line 140
    if-ne p4, v0, :cond_7

    .line 141
    .line 142
    goto/16 :goto_3

    .line 143
    .line 144
    :cond_7
    move-object p1, v2

    .line 145
    move-object p3, v5

    .line 146
    :goto_2
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 147
    .line 148
    instance-of p0, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 149
    .line 150
    if-eqz p0, :cond_8

    .line 151
    .line 152
    return-object p4

    .line 153
    :cond_8
    instance-of p0, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 154
    .line 155
    if-eqz p0, :cond_b

    .line 156
    .line 157
    move-object p0, p4

    .line 158
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-direct {v1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->shouldContinueToLoudAuth(Lcom/apple/mediaservices/amskit/AMSException;)Z

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    if-nez p2, :cond_9

    .line 169
    .line 170
    return-object p4

    .line 171
    :cond_9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 172
    .line 173
    .line 174
    const/4 p0, 0x0

    .line 175
    iput-object p0, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->L$0:Ljava/lang/Object;

    .line 176
    .line 177
    iput-object p0, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->L$1:Ljava/lang/Object;

    .line 178
    .line 179
    iput v7, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

    .line 180
    .line 181
    invoke-static {p1, p3, v6}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->performAuthWithUI(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    if-ne p0, v0, :cond_a

    .line 186
    .line 187
    goto/16 :goto_3

    .line 188
    .line 189
    :cond_a
    return-object p0

    .line 190
    :cond_b
    new-instance p0, Lai/n;

    .line 191
    .line 192
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 193
    .line 194
    .line 195
    throw p0

    .line 196
    :cond_c
    move-object v2, p1

    .line 197
    move-object v5, p3

    .line 198
    instance-of p0, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 199
    .line 200
    if-eqz p0, :cond_e

    .line 201
    .line 202
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 203
    .line 204
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 205
    .line 206
    .line 207
    iput v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

    .line 208
    .line 209
    invoke-static {v2, v5, v6}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->performAuthWithUI(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    if-ne p0, v0, :cond_d

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_d
    return-object p0

    .line 217
    :cond_e
    new-instance p0, Lai/n;

    .line 218
    .line 219
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 220
    .line 221
    .line 222
    throw p0

    .line 223
    :cond_f
    new-instance p0, Lai/n;

    .line 224
    .line 225
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 226
    .line 227
    .line 228
    throw p0

    .line 229
    :cond_10
    move-object v1, p0

    .line 230
    move-object v2, p1

    .line 231
    move-object v5, p3

    .line 232
    move p0, v4

    .line 233
    move-object v4, p2

    .line 234
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-direct {v1, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->getCkToken(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    instance-of p2, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 243
    .line 244
    if-eqz p2, :cond_12

    .line 245
    .line 246
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 247
    .line 248
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    move-object v3, p1

    .line 253
    check-cast v3, Ljava/lang/String;

    .line 254
    .line 255
    iput p0, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

    .line 256
    .line 257
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performCredentialsAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    if-ne p0, v0, :cond_11

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_11
    return-object p0

    .line 265
    :cond_12
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 266
    .line 267
    if-eqz p0, :cond_13

    .line 268
    .line 269
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 270
    .line 271
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 276
    .line 277
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    return-object p0

    .line 282
    :cond_13
    new-instance p0, Lai/n;

    .line 283
    .line 284
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 285
    .line 286
    .line 287
    throw p0

    .line 288
    :cond_14
    move-object v2, p1

    .line 289
    move-object p0, p3

    .line 290
    iput v5, v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performInternal$1;->label:I

    .line 291
    .line 292
    invoke-static {v2, p0, v6}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->performAuthWithUI(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    if-ne p0, v0, :cond_15

    .line 297
    .line 298
    :goto_3
    return-object v0

    .line 299
    :cond_15
    return-object p0
.end method

.method private final shouldContinueToLoudAuth(Lcom/apple/mediaservices/amskit/AMSException;)Z
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/AMSExceptionKt;->amsErrorsSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-wide v0, v0, Lcom/apple/mediaservices/amskit/AMSException;->errorCode:J

    .line 24
    .line 25
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->idmsAccountLoginFailed:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 26
    .line 27
    iget v2, v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 28
    .line 29
    int-to-long v2, v2

    .line 30
    cmp-long v0, v0, v2

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTaskKt;->access$httpCodeSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    move-object v0, p1

    .line 53
    check-cast v0, Ljava/lang/Number;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/16 v1, 0x1f4

    .line 60
    .line 61
    if-gt v1, v0, :cond_1

    .line 62
    .line 63
    const/16 v1, 0x258

    .line 64
    .line 65
    if-ge v0, v1, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const/4 p1, 0x0

    .line 69
    :goto_0
    check-cast p1, Ljava/lang/Integer;

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const/4 p0, 0x1

    .line 75
    return p0

    .line 76
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 77
    return p0
.end method


# virtual methods
.method public final perform(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performInternal(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final performNonInteractive(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performInternal(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method
