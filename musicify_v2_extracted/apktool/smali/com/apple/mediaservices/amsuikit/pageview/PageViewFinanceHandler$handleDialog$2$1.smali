.class final Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->handleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;->$dialog:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;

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

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;->invoke(Ljava/lang/Throwable;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;->$dialog:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getDialogRequest()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->getDefaultAction()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;->$dialog:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->Companion:Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getDialogRequest()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    move-result-object v2

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;->make$default(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Ljava/lang/String;Ljava/util/List;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object v0

    if-nez v0, :cond_1

    .line 4
    :cond_0
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 5
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 6
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->cancelled:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v8, 0x28

    const/4 v9, 0x0

    .line 8
    const-string v4, "dialog coroutine cancelled"

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object v6, p1

    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object v0

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;

    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->access$getDialogHandler$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;

    move-result-object p1

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;->$dialog:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    invoke-interface {p1, p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;->completeDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    return-void
.end method
