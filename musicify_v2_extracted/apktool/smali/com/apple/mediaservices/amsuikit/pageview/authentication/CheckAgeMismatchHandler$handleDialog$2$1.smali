.class final Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->handleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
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
.field final synthetic $dialog:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

.field final synthetic $pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;->$dialog:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;->invoke(Ljava/lang/Throwable;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 7

    .line 2
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$1;->$dialog:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 4
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->UserCancelled:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 6
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    const-string v3, "CheckAgeMismatchTask dialog cancelled"

    const-string v4, ""

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 7
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object v0

    .line 8
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->completeDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    return-void
.end method
