.class public final Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001a4\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0081@\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001aB\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000c2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0083@\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a.\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0000H\u0083@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a.\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0083@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
        "options",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "",
        "onNeedPageView",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "performAuthWithUI",
        "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
        "style",
        "LNj/N;",
        "resultHandled",
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;",
        "showLoudAuthPageView",
        "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "pageViewState",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "pageViewResult",
        "handleLoudAuthResult",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;",
        "loudAuthPageViewState",
        "handleWebContainerResult",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "AUTHENTICATE_WITH_UI_KEY",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final AUTHENTICATE_WITH_UI_KEY:Ljava/lang/String; = "launchSignIn"

.field private static final TAG:Ljava/lang/String; = "IdMSAuthenticationTask"


# direct methods
.method public static synthetic a(LNj/s;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->showLoudAuthPageView$lambda$1(LNj/r;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$handleLoudAuthResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->handleLoudAuthResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$handleWebContainerResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->handleWebContainerResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$showLoudAuthPageView(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->showLoudAuthPageView(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final handleLoudAuthResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;

    .line 6
    .line 7
    invoke-static {p1, p2, p0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->handleWebContainerResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 17
    .line 18
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 19
    .line 20
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 21
    .line 22
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 23
    .line 24
    new-instance p2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string p3, "error result returned from authentication pageview, "

    .line 27
    .line 28
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;->getException()Ljava/lang/Throwable;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    const/16 v7, 0x28

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_1
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 58
    .line 59
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 66
    .line 67
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 68
    .line 69
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->userCancelled:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 70
    .line 71
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 72
    .line 73
    const/16 v7, 0x38

    .line 74
    .line 75
    const/4 v8, 0x0

    .line 76
    const-string v3, "user cancelled"

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    const/4 v5, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :cond_2
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 90
    .line 91
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 92
    .line 93
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 94
    .line 95
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 96
    .line 97
    new-instance p2, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    const-string p3, "unexpected result returned from authentication pageview, "

    .line 100
    .line 101
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    const/16 v7, 0x38

    .line 112
    .line 113
    const/4 v8, 0x0

    .line 114
    const/4 v4, 0x0

    .line 115
    const/4 v5, 0x0

    .line 116
    const/4 v6, 0x0

    .line 117
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0
.end method

.method private static final handleWebContainerResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->label:I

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
    iput v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->label:I

    .line 20
    .line 21
    :goto_0
    move-object v8, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v2, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->label:I

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    const/4 v4, 0x3

    .line 37
    const/4 v5, 0x2

    .line 38
    const/4 v6, 0x1

    .line 39
    if-eqz v2, :cond_4

    .line 40
    .line 41
    if-eq v2, v6, :cond_3

    .line 42
    .line 43
    if-eq v2, v5, :cond_2

    .line 44
    .line 45
    if-ne v2, v4, :cond_1

    .line 46
    .line 47
    iget-object v1, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 50
    .line 51
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_12

    .line 55
    .line 56
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0

    .line 64
    :cond_2
    iget-object v2, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$2:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 67
    .line 68
    iget-object v5, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$1:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v5, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 71
    .line 72
    iget-object v6, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$0:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 75
    .line 76
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object v7, v6

    .line 80
    move-object v6, v2

    .line 81
    goto/16 :goto_10

    .line 82
    .line 83
    :cond_3
    iget-object v2, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$2:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v2, Ljava/lang/String;

    .line 86
    .line 87
    iget-object v6, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$1:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v6, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 90
    .line 91
    iget-object v7, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v7, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 94
    .line 95
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    goto/16 :goto_f

    .line 99
    .line 100
    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->getResult()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    instance-of v2, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 108
    .line 109
    if-eqz v2, :cond_1a

    .line 110
    .line 111
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 112
    .line 113
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 118
    .line 119
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 120
    .line 121
    :try_start_0
    sget-object v7, Lgk/c;->d:Lgk/c$a;

    .line 122
    .line 123
    invoke-static {v0, v3, v6, v3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v7, v0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 132
    .line 133
    .line 134
    move-result-object v0
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    goto :goto_4

    .line 136
    :catchall_0
    move-exception v0

    .line 137
    move-object v14, v0

    .line 138
    goto :goto_2

    .line 139
    :catch_0
    move-exception v0

    .line 140
    goto :goto_3

    .line 141
    :goto_2
    new-instance v9, Lcom/apple/mediaservices/amskit/AMSException;

    .line 142
    .line 143
    sget-object v10, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 144
    .line 145
    sget-object v11, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 146
    .line 147
    const/4 v13, 0x0

    .line 148
    const/4 v15, 0x0

    .line 149
    const-string v12, "unknown jni error"

    .line 150
    .line 151
    const/16 v16, 0x28

    .line 152
    .line 153
    const/16 v17, 0x0

    .line 154
    .line 155
    invoke-direct/range {v9 .. v17}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2, v9}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    goto :goto_4

    .line 163
    :goto_3
    invoke-virtual {v2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    :goto_4
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Lgk/l;

    .line 172
    .line 173
    if-eqz v0, :cond_6

    .line 174
    .line 175
    instance-of v2, v0, Lgk/y;

    .line 176
    .line 177
    if-eqz v2, :cond_5

    .line 178
    .line 179
    check-cast v0, Lgk/y;

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_5
    move-object v0, v3

    .line 183
    :goto_5
    if-eqz v0, :cond_6

    .line 184
    .line 185
    const-string v2, "account"

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Lgk/l;

    .line 192
    .line 193
    goto :goto_6

    .line 194
    :cond_6
    move-object v0, v3

    .line 195
    :goto_6
    instance-of v2, v0, Lgk/y;

    .line 196
    .line 197
    if-eqz v2, :cond_7

    .line 198
    .line 199
    check-cast v0, Lgk/y;

    .line 200
    .line 201
    goto :goto_7

    .line 202
    :cond_7
    move-object v0, v3

    .line 203
    :goto_7
    if-nez v0, :cond_8

    .line 204
    .line 205
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 206
    .line 207
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 208
    .line 209
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 210
    .line 211
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->WebContainer:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 212
    .line 213
    const/4 v6, 0x0

    .line 214
    const/4 v7, 0x0

    .line 215
    const-string v4, "WebContainerResult missing account"

    .line 216
    .line 217
    const/4 v5, 0x0

    .line 218
    const/16 v8, 0x38

    .line 219
    .line 220
    const/4 v9, 0x0

    .line 221
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    return-object v0

    .line 229
    :cond_8
    const-string v2, "DSID"

    .line 230
    .line 231
    invoke-virtual {v0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    instance-of v7, v2, Lgk/B;

    .line 236
    .line 237
    if-eqz v7, :cond_9

    .line 238
    .line 239
    check-cast v2, Lgk/B;

    .line 240
    .line 241
    goto :goto_8

    .line 242
    :cond_9
    move-object v2, v3

    .line 243
    :goto_8
    if-eqz v2, :cond_b

    .line 244
    .line 245
    sget-object v7, Lgk/m;->a:Lfk/F;

    .line 246
    .line 247
    instance-of v7, v2, Lgk/w;

    .line 248
    .line 249
    if-eqz v7, :cond_a

    .line 250
    .line 251
    goto :goto_9

    .line 252
    :cond_a
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    goto :goto_a

    .line 257
    :cond_b
    :goto_9
    move-object v2, v3

    .line 258
    :goto_a
    if-eqz v2, :cond_c

    .line 259
    .line 260
    invoke-static {v2}, LFi/i;->n(Ljava/lang/String;)Lai/z;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    goto :goto_b

    .line 265
    :cond_c
    move-object v7, v3

    .line 266
    :goto_b
    const-string v9, "username"

    .line 267
    .line 268
    invoke-virtual {v0, v9}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    instance-of v9, v0, Lgk/B;

    .line 273
    .line 274
    if-eqz v9, :cond_d

    .line 275
    .line 276
    check-cast v0, Lgk/B;

    .line 277
    .line 278
    goto :goto_c

    .line 279
    :cond_d
    move-object v0, v3

    .line 280
    :goto_c
    if-eqz v0, :cond_f

    .line 281
    .line 282
    sget-object v9, Lgk/m;->a:Lfk/F;

    .line 283
    .line 284
    instance-of v9, v0, Lgk/w;

    .line 285
    .line 286
    if-eqz v9, :cond_e

    .line 287
    .line 288
    goto :goto_d

    .line 289
    :cond_e
    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    goto :goto_e

    .line 294
    :cond_f
    :goto_d
    move-object v0, v3

    .line 295
    :goto_e
    if-eqz v7, :cond_19

    .line 296
    .line 297
    if-nez v0, :cond_10

    .line 298
    .line 299
    goto/16 :goto_14

    .line 300
    .line 301
    :cond_10
    new-instance v9, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;

    .line 302
    .line 303
    invoke-virtual/range {p1 .. p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    invoke-direct {v9, v10}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 308
    .line 309
    .line 310
    new-instance v10, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 311
    .line 312
    iget-wide v11, v7, Lai/z;->a:J

    .line 313
    .line 314
    invoke-direct {v10, v11, v12, v0, v3}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(JLjava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 315
    .line 316
    .line 317
    move-object/from16 v7, p1

    .line 318
    .line 319
    iput-object v7, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$0:Ljava/lang/Object;

    .line 320
    .line 321
    move-object/from16 v11, p2

    .line 322
    .line 323
    iput-object v11, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$1:Ljava/lang/Object;

    .line 324
    .line 325
    iput-object v2, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$2:Ljava/lang/Object;

    .line 326
    .line 327
    iput v6, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->label:I

    .line 328
    .line 329
    invoke-virtual {v9, v10, v8}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getMediaAccount(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    if-ne v0, v1, :cond_11

    .line 334
    .line 335
    goto/16 :goto_11

    .line 336
    .line 337
    :cond_11
    move-object v6, v11

    .line 338
    :goto_f
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 339
    .line 340
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 345
    .line 346
    if-nez v0, :cond_12

    .line 347
    .line 348
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 349
    .line 350
    new-instance v3, Lcom/apple/mediaservices/amskit/AMSException;

    .line 351
    .line 352
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 353
    .line 354
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$Category;->WebContainer:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 355
    .line 356
    const-string v1, "Could not find account with DSID "

    .line 357
    .line 358
    invoke-static {v1, v2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    const/4 v8, 0x0

    .line 363
    const/4 v9, 0x0

    .line 364
    const/4 v7, 0x0

    .line 365
    const/16 v10, 0x38

    .line 366
    .line 367
    const/4 v11, 0x0

    .line 368
    invoke-direct/range {v3 .. v11}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    return-object v0

    .line 376
    :cond_12
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getContext()Landroid/content/Context;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    const-class v9, Landroid/view/autofill/AutofillManager;

    .line 381
    .line 382
    invoke-virtual {v2, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    check-cast v2, Landroid/view/autofill/AutofillManager;

    .line 387
    .line 388
    if-eqz v2, :cond_13

    .line 389
    .line 390
    invoke-virtual {v2}, Landroid/view/autofill/AutofillManager;->commit()V

    .line 391
    .line 392
    .line 393
    :cond_13
    iput-object v7, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$0:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v6, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$1:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v0, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$2:Ljava/lang/Object;

    .line 398
    .line 399
    iput v5, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->label:I

    .line 400
    .line 401
    invoke-static {v6, v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->awaitActivity(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    if-ne v2, v1, :cond_14

    .line 406
    .line 407
    goto :goto_11

    .line 408
    :cond_14
    move-object v5, v6

    .line 409
    move-object v6, v0

    .line 410
    move-object v0, v2

    .line 411
    :goto_10
    check-cast v0, Landroid/app/Activity;

    .line 412
    .line 413
    if-nez v0, :cond_15

    .line 414
    .line 415
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 416
    .line 417
    invoke-virtual {v0, v6}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    return-object v0

    .line 422
    :cond_15
    sget-object v2, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask;

    .line 423
    .line 424
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 425
    .line 426
    .line 427
    move-result-object v9

    .line 428
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getBag()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 429
    .line 430
    .line 431
    move-result-object v10

    .line 432
    new-instance v11, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;

    .line 433
    .line 434
    invoke-direct {v11, v7, v5}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V

    .line 435
    .line 436
    .line 437
    iput-object v6, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$0:Ljava/lang/Object;

    .line 438
    .line 439
    iput-object v3, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$1:Ljava/lang/Object;

    .line 440
    .line 441
    iput-object v3, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->L$2:Ljava/lang/Object;

    .line 442
    .line 443
    iput v4, v8, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$handleWebContainerResult$1;->label:I

    .line 444
    .line 445
    move-object v3, v0

    .line 446
    move-object v4, v9

    .line 447
    move-object v5, v10

    .line 448
    move-object v7, v11

    .line 449
    invoke-virtual/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask;->perform(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    if-ne v0, v1, :cond_16

    .line 454
    .line 455
    :goto_11
    return-object v1

    .line 456
    :cond_16
    move-object v1, v6

    .line 457
    :goto_12
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 458
    .line 459
    instance-of v2, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 460
    .line 461
    if-eqz v2, :cond_17

    .line 462
    .line 463
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 464
    .line 465
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    goto :goto_13

    .line 469
    :cond_17
    instance-of v2, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 470
    .line 471
    if-eqz v2, :cond_18

    .line 472
    .line 473
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 474
    .line 475
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    const-string v2, "IdMSAuthenticationTask"

    .line 480
    .line 481
    const-string v3, "Age mismatch check failed"

    .line 482
    .line 483
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    invoke-static {v0}, LNj/K;->c(I)V

    .line 488
    .line 489
    .line 490
    :goto_13
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 491
    .line 492
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    return-object v0

    .line 497
    :cond_18
    new-instance v0, Lai/n;

    .line 498
    .line 499
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 500
    .line 501
    .line 502
    throw v0

    .line 503
    :cond_19
    :goto_14
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 504
    .line 505
    new-instance v8, Lcom/apple/mediaservices/amskit/AMSException;

    .line 506
    .line 507
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 508
    .line 509
    sget-object v10, Lcom/apple/mediaservices/amskit/AMSException$Category;->WebContainer:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 510
    .line 511
    new-instance v2, Ljava/lang/StringBuilder;

    .line 512
    .line 513
    const-string v3, "The dsid="

    .line 514
    .line 515
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    const-string v3, " or username="

    .line 522
    .line 523
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    const-string v0, " was null"

    .line 530
    .line 531
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v11

    .line 538
    const/4 v13, 0x0

    .line 539
    const/4 v14, 0x0

    .line 540
    const/4 v12, 0x0

    .line 541
    const/16 v15, 0x38

    .line 542
    .line 543
    const/16 v16, 0x0

    .line 544
    .line 545
    invoke-direct/range {v8 .. v16}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v1, v8}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 549
    .line 550
    .line 551
    move-result-object v0

    .line 552
    return-object v0

    .line 553
    :cond_1a
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 554
    .line 555
    if-eqz v1, :cond_1b

    .line 556
    .line 557
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 558
    .line 559
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 564
    .line 565
    invoke-virtual {v1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    return-object v0

    .line 570
    :cond_1b
    new-instance v0, Lai/n;

    .line 571
    .line 572
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 573
    .line 574
    .line 575
    throw v0
.end method

.method public static final performAuthWithUI(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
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
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->label:I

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
    iget-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->L$0:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, LNj/r;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :catchall_0
    move-exception v0

    .line 49
    move-object p1, v0

    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->L$1:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, LNj/r;

    .line 63
    .line 64
    iget-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 67
    .line 68
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    .line 71
    move-object v9, p2

    .line 72
    move-object p2, p0

    .line 73
    move-object p0, p1

    .line 74
    move-object p1, v9

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    if-nez p1, :cond_4

    .line 80
    .line 81
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 82
    .line 83
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 84
    .line 85
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 86
    .line 87
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 88
    .line 89
    const/4 v5, 0x0

    .line 90
    const/4 v6, 0x0

    .line 91
    const-string v3, "Cannot perform interactive auth in non interactive mode"

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    const/16 v7, 0x38

    .line 95
    .line 96
    const/4 v8, 0x0

    .line 97
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_4
    new-instance p2, LNj/s;

    .line 106
    .line 107
    invoke-direct {p2}, LNj/s;-><init>()V

    .line 108
    .line 109
    .line 110
    :try_start_2
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;

    .line 111
    .line 112
    const-string v5, "launchSignIn"

    .line 113
    .line 114
    invoke-direct {v2, v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->L$0:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    iput v4, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->label:I

    .line 122
    .line 123
    invoke-static {p0, v2, p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->showLoudAuthPageView(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    if-ne p1, v1, :cond_5

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;

    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;->component1()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;->component2()Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iput-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->L$0:Ljava/lang/Object;

    .line 141
    .line 142
    const/4 v4, 0x0

    .line 143
    iput-object v4, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->L$1:Ljava/lang/Object;

    .line 144
    .line 145
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$performAuthWithUI$1;->label:I

    .line 146
    .line 147
    invoke-static {v2, p1, p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->handleLoudAuthResult(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 151
    if-ne p0, v1, :cond_6

    .line 152
    .line 153
    :goto_2
    return-object v1

    .line 154
    :cond_6
    move-object v9, p2

    .line 155
    move-object p2, p0

    .line 156
    move-object p0, v9

    .line 157
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    return-object p2

    .line 163
    :catchall_1
    move-exception v0

    .line 164
    move-object p1, v0

    .line 165
    move-object p0, p2

    .line 166
    :goto_4
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    invoke-interface {p0, p2}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    throw p1
.end method

.method private static final showLoudAuthPageView(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
            "LNj/N<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;->label:I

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
    iput v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;->label:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;->label:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object v1, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;->L$0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 41
    .line 42
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, LNj/s;

    .line 59
    .line 60
    invoke-direct {v0}, LNj/s;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getScope()LNj/G;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getBag()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 76
    .line 77
    .line 78
    move-result-object v10

    .line 79
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 84
    .line 85
    .line 86
    move-result-object v12

    .line 87
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getPlatform()Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 88
    .line 89
    .line 90
    move-result-object v14

    .line 91
    new-instance v3, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 92
    .line 93
    invoke-direct {v3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAuthContext()Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    if-eqz v5, :cond_3

    .line 101
    .line 102
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAuthContext()Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->toAnyMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    const-string v6, "authContext"

    .line 111
    .line 112
    invoke-virtual {v3, v6, v5}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 113
    .line 114
    .line 115
    :cond_3
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    invoke-direct {v5, v6, v3, v4, v6}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getPageViewStateHandler()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;

    .line 126
    .line 127
    .line 128
    move-result-object v17

    .line 129
    move-object/from16 v21, v5

    .line 130
    .line 131
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 132
    .line 133
    new-instance v15, LF7/r;

    .line 134
    .line 135
    const/16 v3, 0xc

    .line 136
    .line 137
    invoke-direct {v15, v0, v3}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3;

    .line 141
    .line 142
    move-object/from16 v13, p2

    .line 143
    .line 144
    invoke-direct {v3, v13, v6}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3;-><init>(LNj/N;Lkotlin/coroutines/Continuation;)V

    .line 145
    .line 146
    .line 147
    const/16 v19, 0x0

    .line 148
    .line 149
    const/16 v20, 0x1

    .line 150
    .line 151
    const/4 v13, 0x0

    .line 152
    const/16 v16, 0x0

    .line 153
    .line 154
    const/16 v18, 0x0

    .line 155
    .line 156
    const/16 v23, 0x3080

    .line 157
    .line 158
    const/16 v24, 0x0

    .line 159
    .line 160
    move-object/from16 v6, p1

    .line 161
    .line 162
    move-object/from16 v22, v3

    .line 163
    .line 164
    invoke-direct/range {v5 .. v24}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;ILkotlin/jvm/internal/g;)V

    .line 165
    .line 166
    .line 167
    move-object/from16 v3, p3

    .line 168
    .line 169
    invoke-interface {v3, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    iput-object v5, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;->L$0:Ljava/lang/Object;

    .line 173
    .line 174
    iput v4, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt$showLoudAuthPageView$1;->label:I

    .line 175
    .line 176
    invoke-virtual {v0, v1}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-ne v0, v2, :cond_4

    .line 181
    .line 182
    return-object v2

    .line 183
    :cond_4
    move-object v1, v5

    .line 184
    :goto_1
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 185
    .line 186
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;

    .line 187
    .line 188
    invoke-direct {v2, v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)V

    .line 189
    .line 190
    .line 191
    return-object v2
.end method

.method private static final showLoudAuthPageView$lambda$1(LNj/r;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "pageViewResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method
