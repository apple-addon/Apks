.class final Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->handleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/j<",
            "-",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;->$continuation:LNj/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;->invoke(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)V
    .locals 6

    const-string v0, "pageViewResult"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;

    if-eqz v0, :cond_0

    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;->$continuation:LNj/j;

    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;->getDialogResult()Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/ContinuationExtensionsKt;->resumeIfActive(LNj/j;Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_0
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;->$continuation:LNj/j;

    .line 7
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->UserCancelled:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 8
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    const-string v2, "Authentication dialog cancelled"

    const-string v3, ""

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 9
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/ContinuationExtensionsKt;->resumeWithExceptionIfActive(LNj/j;Ljava/lang/Throwable;)V

    return-void

    .line 10
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;->$continuation:LNj/j;

    .line 12
    new-instance v0, Lcom/apple/mediaservices/amsuikit/AMSUIException;

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Authentication dialog returned unexpected result "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x2

    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, p1, v2, v1, v2}, Lcom/apple/mediaservices/amsuikit/AMSUIException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 15
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/ContinuationExtensionsKt;->resumeWithExceptionIfActive(LNj/j;Ljava/lang/Throwable;)V

    return-void
.end method
