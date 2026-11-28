.class public final Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u000cH\u0096@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
        "options",
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
        "loudAuthPageViewState",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V",
        "handleOpenUrl",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "url",
        "Ljava/net/URL;",
        "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleDialog",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "request",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final loudAuthPageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field private final options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V
    .locals 1

    .line 1
    const-string v0, "options"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "loudAuthPageViewState"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->loudAuthPageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getLoudAuthPageViewState$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->loudAuthPageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public handleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->access$getLoudAuthPageViewState$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 23
    .line 24
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAllowDismissAgeMismatchDialog()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAllowDismissAgeMismatchDialog()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$dialog$1;

    .line 41
    .line 42
    invoke-direct {v3, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$dialog$1;-><init>(LNj/j;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {v1, p1, v2, p0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)V

    .line 46
    .line 47
    .line 48
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;

    .line 49
    .line 50
    invoke-direct {p0, p2, v1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p0}, LNj/l;->u(Loi/l;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->handleDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 64
    .line 65
    return-object p0
.end method

.method public handleOpenUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string p2, "No activity found to open URL "

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 4
    .line 5
    :try_start_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    :try_start_1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    new-instance v0, Landroid/content/Intent;

    .line 15
    .line 16
    const-string v2, "android.intent.action.VIEW"

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-string v4, "toString(...)"

    .line 23
    .line 24
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 32
    .line 33
    .line 34
    const/high16 v2, 0x10000000

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v2, "android.intent.category.BROWSABLE"

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Landroid/content/ActivityNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    .line 49
    :try_start_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object p0, v0

    .line 58
    move-object v7, p0

    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception v0

    .line 61
    move-object p0, v0

    .line 62
    goto :goto_1

    .line 63
    :catch_1
    move-exception v0

    .line 64
    move-object p0, v0

    .line 65
    move-object v6, p0

    .line 66
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 67
    .line 68
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->NotSupported:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 69
    .line 70
    new-instance v0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const-string v5, ""

    .line 83
    .line 84
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 85
    .line 86
    const/4 v7, 0x0

    .line 87
    invoke-direct/range {v2 .. v7}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 91
    .line 92
    .line 93
    move-result-object p0
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 94
    return-object p0

    .line 95
    :goto_0
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 96
    .line 97
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 98
    .line 99
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 100
    .line 101
    const/16 v9, 0x28

    .line 102
    .line 103
    const/4 v10, 0x0

    .line 104
    const-string v5, "unknown jni error"

    .line 105
    .line 106
    const/4 v6, 0x0

    .line 107
    const/4 v8, 0x0

    .line 108
    invoke-direct/range {v2 .. v10}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    goto :goto_2

    .line 116
    :goto_1
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    :goto_2
    return-object p0
.end method
