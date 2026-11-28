.class final Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;->invoke(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LH/m;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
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
.field final synthetic $bottomSheetState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

.field final synthetic $onLegacyWebView:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/net/URL;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field final synthetic $this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Loi/p<",
            "-",
            "Ljava/net/URL;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$onLegacyWebView:Loi/p;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$bottomSheetState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$24$lambda$23(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$12$lambda$11(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$20$lambda$19(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$14$lambda$13(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$22$lambda$21(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$6$lambda$5(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->getCause()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final invoke$lambda$10$lambda$9(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private static final invoke$lambda$12$lambda$11(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final invoke$lambda$14$lambda$13(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private static final invoke$lambda$16$lambda$15(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "page"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->addPage(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method private static final invoke$lambda$18$lambda$17(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final invoke$lambda$20$lambda$19(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final invoke$lambda$22$lambda$21(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final invoke$lambda$24$lambda$23(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final invoke$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;
    .locals 2

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object p2, v1

    .line 19
    :goto_0
    if-eqz p2, :cond_1

    .line 20
    .line 21
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;->getLinkParams()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {v0, p2}, Lcom/apple/mediaservices/amskit/authentication/AuthContextChannelLinkKt;->fromChannelLink(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :cond_1
    invoke-virtual {p0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->makeFinanceHandlerFactory$AMSUIKit_release(Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method private static final invoke$lambda$6$lambda$5(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->getCurrentPage$AMSUIKit_release()Lz0/D1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->getState()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eq v0, p1, :cond_0

    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    sget-object p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;->loading()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->addPage(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;

    .line 43
    .line 44
    invoke-direct {v0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {v0, p2, p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt;->handleURLPageStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method

.method private static final invoke$lambda$8$lambda$7(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic l(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$10$lambda$9(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$8$lambda$7(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$16$lambda$15(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke$lambda$18$lambda$17(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH/m;

    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;

    check-cast p3, Lz0/n;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->invoke(LH/m;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LH/m;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;Lz0/n;I)V
    .locals 12

    const-string v2, "$this$AnimatedContent"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "pageContentsState"

    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;

    .line 3
    invoke-virtual {p2, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x6

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    const v0, 0x78dcada3

    .line 4
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    sget-object v0, LO0/i$a;->a:LO0/i$a;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v0

    .line 6
    invoke-static {v0, p3, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/LoadingViewKt;->LoadingView(LO0/i;Lz0/n;II)V

    invoke-interface {p3}, Lz0/n;->J()V

    return-void

    .line 7
    :cond_0
    instance-of v2, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    const/4 v7, 0x1

    const v8, -0x615d173a

    if-eqz v2, :cond_6

    const v2, 0x78dcbca8

    .line 8
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 9
    move-object v2, p2

    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->getMessageID()I

    move-result v3

    invoke-static {p3, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v3

    invoke-interface {p3, v8}, Lz0/n;->P(I)V

    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v8

    and-int/lit8 v9, p4, 0x70

    xor-int/lit8 v9, v9, 0x30

    const/16 v10, 0x20

    if-le v9, v10, :cond_1

    invoke-interface {p3, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_3

    :cond_1
    and-int/lit8 v9, p4, 0x30

    if-ne v9, v10, :cond_2

    goto :goto_0

    :cond_2
    move v7, v4

    :cond_3
    :goto_0
    or-int/2addr v7, v8

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 11
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_4

    if-ne v8, v6, :cond_5

    .line 12
    :cond_4
    new-instance v8, Lcom/apple/mediaservices/amsuikit/pageview/f;

    invoke-direct {v8, v0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/f;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 13
    invoke-interface {p3, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 14
    :cond_5
    check-cast v8, Loi/a;

    invoke-interface {p3}, Lz0/n;->J()V

    .line 15
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->getOnRetry()Loi/a;

    move-result-object v0

    .line 16
    invoke-static {v3, v8, v0, p3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorView(Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V

    invoke-interface {p3}, Lz0/n;->J()V

    return-void

    .line 17
    :cond_6
    instance-of v2, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    const v4, 0x4c5de2

    if-eqz v2, :cond_f

    const v2, 0x78dced5a

    .line 18
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 19
    move-object v1, p2

    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    move-object v2, v1

    .line 20
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    invoke-interface {p3, v8}, Lz0/n;->P(I)V

    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    invoke-interface {p3, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v3

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$onLegacyWebView:Loi/p;

    invoke-interface {p3, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v3, v7

    .line 21
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$onLegacyWebView:Loi/p;

    .line 22
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v3, :cond_7

    if-ne v9, v6, :cond_8

    .line 23
    :cond_7
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/k;

    invoke-direct {v9, v7, v8}, Lcom/apple/mediaservices/amsuikit/pageview/k;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;)V

    .line 24
    invoke-interface {p3, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 25
    :cond_8
    check-cast v9, Loi/l;

    invoke-interface {p3}, Lz0/n;->J()V

    const v3, -0x6815fd56

    invoke-interface {p3, v3}, Lz0/n;->P(I)V

    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v3

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$bottomSheetState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    invoke-interface {p3, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v3, v7

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    invoke-interface {p3, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v3, v7

    .line 26
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$bottomSheetState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    iget-object v10, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 27
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v11

    if-nez v3, :cond_9

    if-ne v11, v6, :cond_a

    .line 28
    :cond_9
    new-instance v11, Lcom/apple/mediaservices/amsuikit/pageview/l;

    invoke-direct {v11, v7, v8, v10}, Lcom/apple/mediaservices/amsuikit/pageview/l;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V

    .line 29
    invoke-interface {p3, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 30
    :cond_a
    move-object v3, v11

    check-cast v3, Loi/l;

    invoke-interface {p3}, Lz0/n;->J()V

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v7

    .line 31
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 32
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v10

    if-nez v7, :cond_b

    if-ne v10, v6, :cond_c

    .line 33
    :cond_b
    new-instance v10, Lcom/apple/mediaservices/amsuikit/pageview/m;

    invoke-direct {v10, v8}, Lcom/apple/mediaservices/amsuikit/pageview/m;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 34
    invoke-interface {p3, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 35
    :cond_c
    check-cast v10, Loi/a;

    invoke-interface {p3}, Lz0/n;->J()V

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v4

    .line 36
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 37
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_d

    if-ne v7, v6, :cond_e

    .line 38
    :cond_d
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/n;

    invoke-direct {v7, v0}, Lcom/apple/mediaservices/amsuikit/pageview/n;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 39
    invoke-interface {p3, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 40
    :cond_e
    check-cast v7, Loi/l;

    invoke-interface {p3}, Lz0/n;->J()V

    move-object v5, v7

    const/4 v7, 0x0

    move-object v6, p3

    move-object v0, v2

    move-object v2, v9

    move-object v4, v10

    .line 41
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->ServiceProductView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/l;Loi/l;Loi/a;Loi/l;Lz0/n;I)V

    invoke-interface {p3}, Lz0/n;->J()V

    return-void

    .line 42
    :cond_f
    instance-of v2, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    const/4 v8, 0x0

    const/4 v9, 0x2

    if-eqz v2, :cond_14

    const v2, 0x78ddac21

    .line 43
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 44
    move-object v1, p2

    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    move-object v2, v1

    .line 45
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 46
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    move-result-object v3

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$onLegacyWebView:Loi/p;

    invoke-static {v3, v7, v8, v9, v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->makeFinanceHandlerFactory$AMSUIKit_release$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    move-result-object v3

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v7

    .line 47
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 48
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v7, :cond_10

    if-ne v9, v6, :cond_11

    .line 49
    :cond_10
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/o;

    invoke-direct {v9, v8}, Lcom/apple/mediaservices/amsuikit/pageview/o;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 50
    invoke-interface {p3, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 51
    :cond_11
    check-cast v9, Loi/a;

    invoke-interface {p3}, Lz0/n;->J()V

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v4

    .line 52
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 53
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_12

    if-ne v7, v6, :cond_13

    .line 54
    :cond_12
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/p;

    invoke-direct {v7, v0}, Lcom/apple/mediaservices/amsuikit/pageview/p;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 55
    invoke-interface {p3, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 56
    :cond_13
    move-object v4, v7

    check-cast v4, Loi/l;

    invoke-interface {p3}, Lz0/n;->J()V

    const/4 v6, 0x0

    move-object v5, p3

    move-object v0, v2

    move-object v2, v3

    move-object v3, v9

    .line 57
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->ServiceMultiPlatterView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Loi/l;Lz0/n;I)V

    invoke-interface {p3}, Lz0/n;->J()V

    return-void

    .line 58
    :cond_14
    instance-of v2, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    if-eqz v2, :cond_19

    const v2, -0x5d209cea

    .line 59
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 60
    move-object v1, p2

    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 61
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    move-result-object v2

    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$onLegacyWebView:Loi/p;

    invoke-static {v2, v3, v8, v9, v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->makeFinanceHandlerFactory$AMSUIKit_release$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    move-result-object v2

    .line 62
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 63
    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v7

    .line 64
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 65
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v7, :cond_15

    if-ne v9, v6, :cond_16

    .line 66
    :cond_15
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/q;

    invoke-direct {v9, v8}, Lcom/apple/mediaservices/amsuikit/pageview/q;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 67
    invoke-interface {p3, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 68
    :cond_16
    check-cast v9, Loi/l;

    invoke-interface {p3}, Lz0/n;->J()V

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v4

    .line 69
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 70
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_17

    if-ne v7, v6, :cond_18

    .line 71
    :cond_17
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/g;

    invoke-direct {v7, v0}, Lcom/apple/mediaservices/amsuikit/pageview/g;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 72
    invoke-interface {p3, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 73
    :cond_18
    check-cast v7, Loi/a;

    invoke-interface {p3}, Lz0/n;->J()V

    const/4 v6, 0x0

    move-object v5, p3

    move-object v4, v2

    move-object v0, v3

    move-object v3, v7

    move-object v2, v9

    .line 74
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V

    invoke-interface {p3}, Lz0/n;->J()V

    return-void

    .line 75
    :cond_19
    instance-of v2, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    if-eqz v2, :cond_20

    const v2, -0x5d18d69e

    .line 76
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 77
    move-object v1, p2

    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 78
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    move-result-object v2

    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$onLegacyWebView:Loi/p;

    invoke-static {v2, v3, v8, v9, v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->makeFinanceHandlerFactory$AMSUIKit_release$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    move-result-object v2

    move-object v3, v1

    .line 79
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v7

    .line 80
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 81
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v7, :cond_1a

    if-ne v9, v6, :cond_1b

    .line 82
    :cond_1a
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/h;

    invoke-direct {v9, v8}, Lcom/apple/mediaservices/amsuikit/pageview/h;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 83
    invoke-interface {p3, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 84
    :cond_1b
    check-cast v9, Loi/a;

    invoke-interface {p3}, Lz0/n;->J()V

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$bottomSheetState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    invoke-interface {p3, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v7

    .line 85
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$bottomSheetState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 86
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v10

    if-nez v7, :cond_1c

    if-ne v10, v6, :cond_1d

    .line 87
    :cond_1c
    new-instance v10, Lcom/apple/mediaservices/amsuikit/pageview/i;

    invoke-direct {v10, v8}, Lcom/apple/mediaservices/amsuikit/pageview/i;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;)V

    .line 88
    invoke-interface {p3, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 89
    :cond_1d
    check-cast v10, Loi/l;

    invoke-interface {p3}, Lz0/n;->J()V

    invoke-interface {p3, v4}, Lz0/n;->P(I)V

    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    invoke-interface {p3, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v4

    .line 90
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->$this_NavigableModalBottomSheet:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 91
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_1e

    if-ne v7, v6, :cond_1f

    .line 92
    :cond_1e
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/j;

    invoke-direct {v7, v0}, Lcom/apple/mediaservices/amsuikit/pageview/j;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V

    .line 93
    invoke-interface {p3, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 94
    :cond_1f
    move-object v4, v7

    check-cast v4, Loi/a;

    invoke-interface {p3}, Lz0/n;->J()V

    const/4 v7, 0x0

    move-object v6, p3

    move-object v5, v2

    move-object v0, v3

    move-object v2, v9

    move-object v3, v10

    .line 95
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V

    invoke-interface {p3}, Lz0/n;->J()V

    return-void

    .line 96
    :cond_20
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;

    if-eqz v0, :cond_21

    const v0, 0x78de7415

    .line 97
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2$13;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2$13;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    const v1, -0x71fa6a73

    invoke-static {v1, v7, v0, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    invoke-static {v0, p3, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerTheme(Loi/p;Lz0/n;I)V

    invoke-interface {p3}, Lz0/n;->J()V

    return-void

    :cond_21
    const v0, 0x78dcb1e9

    .line 98
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    invoke-interface {p3}, Lz0/n;->J()V

    new-instance v0, Lai/n;

    .line 99
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 100
    throw v0
.end method
