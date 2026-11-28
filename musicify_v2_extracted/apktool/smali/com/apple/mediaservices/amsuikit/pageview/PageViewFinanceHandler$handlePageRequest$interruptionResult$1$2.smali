.class final Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->handlePageRequest(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
.field final synthetic $modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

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

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;->invoke(Ljava/lang/Throwable;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;

    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->access$getModalState$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    move-result-object p1

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->remove$AMSUIKit_release(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Z

    return-void
.end method
