.class public final Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;
.super Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u000e\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\tJ\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u000cJ\u000f\u0010 \u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008 \u0010\u0013J\u000f\u0010!\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008!\u0010\u0013J\u0019\u0010\"\u001a\u00020\u00072\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0017H\u0016\u00a2\u0006\u0004\u0008$\u0010\u001cJ\u0017\u0010\'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00080\u0010\u0013J\u0017\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010,H\u0016\u00a2\u0006\u0004\u00082\u0010/J\u0017\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,H\u0016\u00a2\u0006\u0004\u00084\u0010/J#\u00106\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u0001050\r0,H\u0016\u00a2\u0006\u0004\u00086\u0010/J\u0015\u00108\u001a\u0008\u0012\u0004\u0012\u0002070,H\u0016\u00a2\u0006\u0004\u00088\u0010/J\u0015\u00109\u001a\u0008\u0012\u0004\u0012\u00020\u00110,H\u0016\u00a2\u0006\u0004\u00089\u0010/J\u0015\u0010:\u001a\u0008\u0012\u0004\u0012\u00020-0,H\u0016\u00a2\u0006\u0004\u0008:\u0010/J\u0015\u0010;\u001a\u0008\u0012\u0004\u0012\u00020-0,H\u0016\u00a2\u0006\u0004\u0008;\u0010/J)\u0010?\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010=\u001a\u00020<2\u0008\u0010>\u001a\u0004\u0018\u000105H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u0019\u0010A\u001a\u00020\u00072\u0008\u0010>\u001a\u0004\u0018\u000105H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u0015\u0010E\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C\u00a2\u0006\u0004\u0008E\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002\u00a2\u0006\u0004\u0008H\u0010IJ\u0019\u0010J\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002\u00a2\u0006\u0004\u0008J\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0014\u0010Q\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0018\u0010S\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0018\u0010U\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0016\u0010W\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u001d\u0010Y\u001a\u0008\u0012\u0004\u0012\u0002010%8\u0006\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u001a\u0004\u00082\u0010(R\u001f\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,8\u0006\u00a2\u0006\u000c\n\u0004\u0008[\u0010\\\u001a\u0004\u0008]\u0010/R\u001d\u0010^\u001a\u0008\u0012\u0004\u0012\u0002070,8\u0006\u00a2\u0006\u000c\n\u0004\u0008^\u0010\\\u001a\u0004\u0008_\u0010/\u00a8\u0006`"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;",
        "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;",
        "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "loadSubscriptionData",
        "()V",
        "LK7/a;",
        "getCurrentSubscriptionUIDetails",
        "()LK7/a;",
        "Lkotlin/Pair;",
        "",
        "getOffersUIDetails",
        "()Lkotlin/Pair;",
        "",
        "isReady",
        "()Z",
        "restartService",
        "Landroid/app/Activity;",
        "activity",
        "",
        "offerId",
        "onOfferClicked",
        "(Landroid/app/Activity;Ljava/lang/String;)V",
        "getStudentOfferId",
        "()Ljava/lang/String;",
        "onCancelSubClicked",
        "(Landroid/app/Activity;)V",
        "getCancelSubUIDetails",
        "isCancellationButtonVisible",
        "showRenewalOptions",
        "purchaseSubscription",
        "(Ljava/lang/String;)V",
        "getChosenOfferId",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Lcom/apple/android/music/utils/K0;",
        "getPartnerBuyParamsLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Landroid/content/Intent;",
        "getPageResultIntent",
        "()Landroid/content/Intent;",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "getFusePurchaseResultLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "swapOutViewModel",
        "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
        "getOffersLiveData",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "getDefaultOfferLiveData",
        "Landroid/os/Bundle;",
        "getPageAction",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "getSkuDetailsLiveData",
        "getIsReadyLiveData",
        "getPurchaseResultLiveData",
        "getPCResultLiveData",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "newSku",
        "params",
        "launchBillingFlow",
        "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V",
        "launchPCFlow",
        "(Landroid/os/Bundle;)V",
        "",
        "dateUTC",
        "formattedDate",
        "(J)Ljava/lang/String;",
        "offer",
        "getTitleFromGoogleSku",
        "(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;",
        "getPriceFromGoogleSku",
        "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
        "unidaysResponse",
        "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
        "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
        "googleBilling",
        "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
        "TAG",
        "Ljava/lang/String;",
        "commerceResponse",
        "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
        "fuseSkuDetails",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "isSubscriptionChanged",
        "Z",
        "offersLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "defaultOffersLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getDefaultOffersLiveData",
        "googleSkuDetailsLiveData",
        "getGoogleSkuDetailsLiveData",
        "app_fuseRelease"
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
.field private final TAG:Ljava/lang/String;

.field private commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

.field private final defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation
.end field

.field private fuseSkuDetails:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

.field private googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

.field private final googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private isSubscriptionChanged:Z

.field private final offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
            ">;"
        }
    .end annotation
.end field

.field private unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->Companion:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;->getInstance()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 16
    .line 17
    const-class p1, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->TAG:Ljava/lang/String;

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 26
    .line 27
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 31
    .line 32
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 45
    .line 46
    return-void
.end method

.method public static final synthetic access$getCommerceResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/model/CommerceOffersResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getGoogleBilling$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setCommerceResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lcom/apple/android/music/commerce/model/CommerceOffersResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setFuseSkuDetails$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->fuseSkuDetails:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setUnidaysResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 2
    .line 3
    return-void
.end method

.method private final getPriceFromGoogleSku(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->fuseSkuDetails:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    check-cast p0, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-static {v1, v2, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPrice()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getPriceForDisplay()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method private final getTitleFromGoogleSku(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->fuseSkuDetails:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    check-cast p0, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-static {v1, v2, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getTitle()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method


# virtual methods
.method public final formattedDate(J)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance p0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "MMMM dd yyyy"

    .line 8
    .line 9
    invoke-direct {p0, v1, v0}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string p1, "format(...)"

    .line 21
    .line 22
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public getCancelSubUIDetails()LK7/a;
    .locals 3

    .line 1
    new-instance v0, LK7/a;

    .line 2
    .line 3
    invoke-direct {v0}, LK7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 7
    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isActive()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isOnFreeTrial()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const v1, 0x7f140155

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    iput-object p0, v0, LK7/a;->a:Ljava/lang/String;

    .line 56
    .line 57
    :cond_2
    return-object v0
.end method

.method public getChosenOfferId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCurrentSubscriptionUIDetails()LK7/a;
    .locals 8

    .line 1
    new-instance v0, LK7/a;

    .line 2
    .line 3
    invoke-direct {v0}, LK7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 7
    .line 8
    if-eqz v1, :cond_4

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_4

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v2, v3

    .line 45
    :goto_0
    iget-object v4, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 46
    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    if-eqz v4, :cond_1

    .line 54
    .line 55
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getRenewingSkuId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    :cond_1
    iget-object v4, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 66
    .line 67
    if-eqz v4, :cond_4

    .line 68
    .line 69
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getOffers()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    if-eqz v4, :cond_4

    .line 74
    .line 75
    check-cast v4, Ljava/lang/Iterable;

    .line 76
    .line 77
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_4

    .line 86
    .line 87
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    check-cast v5, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 92
    .line 93
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-static {v6, v2, v7}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-eqz v6, :cond_2

    .line 103
    .line 104
    invoke-direct {p0, v5}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->getTitleFromGoogleSku(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    iput-object v5, v0, LK7/a;->b:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing()Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-eqz v6, :cond_3

    .line 123
    .line 124
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-eqz v6, :cond_3

    .line 129
    .line 130
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getExpireDateMillis()J

    .line 131
    .line 132
    .line 133
    move-result-wide v6

    .line 134
    invoke-virtual {p0, v6, v7}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->formattedDate(J)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    const v7, 0x7f140af6

    .line 143
    .line 144
    .line 145
    invoke-virtual {v5, v7, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    iput-object v5, v0, LK7/a;->c:Ljava/lang/String;

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getExpireDateMillis()J

    .line 153
    .line 154
    .line 155
    move-result-wide v6

    .line 156
    invoke-virtual {p0, v6, v7}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->formattedDate(J)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    const v7, 0x7f140af5

    .line 165
    .line 166
    .line 167
    invoke-virtual {v5, v7, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    iput-object v5, v0, LK7/a;->c:Ljava/lang/String;

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_4
    return-object v0
.end method

.method public getDefaultOfferLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDefaultOffersLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFusePurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPurchaseResultLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getGoogleSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getIsReadyLiveData()Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->getIsReadyLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object p0

    return-object p0
.end method

.method public getIsReadyLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    move-result-object p0

    return-object p0
.end method

.method public getOffersLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    return-object p0
.end method

.method public final getOffersLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    return-object p0
.end method

.method public getOffersUIDetails()Lkotlin/Pair;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "LK7/a;",
            "Ljava/util/List<",
            "LK7/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, LK7/a;

    .line 4
    .line 5
    invoke-direct {v1}, LK7/a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Llb/b;->k()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v3, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_TURKEY:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 17
    .line 18
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static {v2, v3, v4}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v5, 0x1

    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    sget-object v3, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_SOUTHAFRICA:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 31
    .line 32
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v2, v3, v4}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    sget-object v3, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_ISRAEL:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v2, v3, v4}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move v2, v4

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    :goto_0
    move v2, v5

    .line 58
    :goto_1
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    if-ne v2, v5, :cond_2

    .line 67
    .line 68
    const v2, 0x7f140158

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    const v2, 0x7f140157

    .line 73
    .line 74
    .line 75
    :goto_2
    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const-string v6, "getString(...)"

    .line 80
    .line 81
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iput-object v2, v1, LK7/a;->a:Ljava/lang/String;

    .line 85
    .line 86
    new-instance v2, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 89
    .line 90
    .line 91
    iget-object v6, v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 92
    .line 93
    if-eqz v6, :cond_e

    .line 94
    .line 95
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    if-eqz v6, :cond_e

    .line 100
    .line 101
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    if-eqz v6, :cond_e

    .line 106
    .line 107
    iget-object v7, v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 108
    .line 109
    if-eqz v7, :cond_e

    .line 110
    .line 111
    invoke-virtual {v7}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    const/4 v8, 0x0

    .line 116
    if-eqz v7, :cond_3

    .line 117
    .line 118
    invoke-virtual {v7}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    if-eqz v7, :cond_3

    .line 123
    .line 124
    invoke-virtual {v7}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    goto :goto_3

    .line 129
    :cond_3
    move-object v7, v8

    .line 130
    :goto_3
    iget-object v9, v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 131
    .line 132
    if-eqz v9, :cond_4

    .line 133
    .line 134
    invoke-virtual {v9}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    if-eqz v9, :cond_4

    .line 139
    .line 140
    invoke-virtual {v9}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    if-eqz v9, :cond_4

    .line 145
    .line 146
    invoke-virtual {v9}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getRenewingSkuId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    goto :goto_4

    .line 151
    :cond_4
    move-object v9, v8

    .line 152
    :goto_4
    iget-object v10, v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 153
    .line 154
    if-eqz v10, :cond_e

    .line 155
    .line 156
    invoke-virtual {v10}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getOffers()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    if-eqz v10, :cond_e

    .line 161
    .line 162
    check-cast v10, Ljava/lang/Iterable;

    .line 163
    .line 164
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    :goto_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 169
    .line 170
    .line 171
    move-result v11

    .line 172
    if-eqz v11, :cond_e

    .line 173
    .line 174
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v11

    .line 178
    check-cast v11, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 179
    .line 180
    new-instance v12, LK7/a;

    .line 181
    .line 182
    invoke-direct {v12}, LK7/a;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v11}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    iput-object v13, v12, LK7/a;->h:Ljava/lang/String;

    .line 190
    .line 191
    invoke-direct {v0, v11}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->getTitleFromGoogleSku(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v13

    .line 195
    iput-object v13, v12, LK7/a;->a:Ljava/lang/String;

    .line 196
    .line 197
    iput-boolean v4, v12, LK7/a;->g:Z

    .line 198
    .line 199
    invoke-virtual {v11}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v14

    .line 207
    const v15, 0x7f140af6

    .line 208
    .line 209
    .line 210
    if-eqz v14, :cond_8

    .line 211
    .line 212
    iput-boolean v5, v12, LK7/a;->g:Z

    .line 213
    .line 214
    iget-object v13, v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 215
    .line 216
    if-eqz v13, :cond_5

    .line 217
    .line 218
    invoke-virtual {v13}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 219
    .line 220
    .line 221
    move-result-object v13

    .line 222
    if-eqz v13, :cond_5

    .line 223
    .line 224
    invoke-virtual {v13}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 225
    .line 226
    .line 227
    move-result-object v13

    .line 228
    if-eqz v13, :cond_5

    .line 229
    .line 230
    invoke-virtual {v13}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing()Z

    .line 231
    .line 232
    .line 233
    move-result v13

    .line 234
    goto :goto_6

    .line 235
    :cond_5
    move v13, v4

    .line 236
    :goto_6
    const v14, 0x7f140af5

    .line 237
    .line 238
    .line 239
    if-eqz v13, :cond_7

    .line 240
    .line 241
    invoke-virtual {v11}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v13

    .line 245
    invoke-static {v13, v9, v4}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 246
    .line 247
    .line 248
    move-result v13

    .line 249
    if-eqz v13, :cond_6

    .line 250
    .line 251
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getExpireDateMillis()J

    .line 252
    .line 253
    .line 254
    move-result-wide v13

    .line 255
    invoke-virtual {v0, v13, v14}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->formattedDate(J)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v13

    .line 259
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v13

    .line 263
    invoke-virtual {v3, v15, v13}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v13

    .line 267
    iput-object v13, v12, LK7/a;->b:Ljava/lang/String;

    .line 268
    .line 269
    goto/16 :goto_9

    .line 270
    .line 271
    :cond_6
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getExpireDateMillis()J

    .line 272
    .line 273
    .line 274
    move-result-wide v4

    .line 275
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->formattedDate(J)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    invoke-virtual {v3, v14, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    iput-object v4, v12, LK7/a;->b:Ljava/lang/String;

    .line 288
    .line 289
    goto/16 :goto_9

    .line 290
    .line 291
    :cond_7
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getExpireDateMillis()J

    .line 292
    .line 293
    .line 294
    move-result-wide v4

    .line 295
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->formattedDate(J)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-virtual {v3, v14, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    iput-object v4, v12, LK7/a;->b:Ljava/lang/String;

    .line 308
    .line 309
    goto :goto_9

    .line 310
    :cond_8
    invoke-static {v13, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    if-eqz v4, :cond_b

    .line 315
    .line 316
    iget-object v4, v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 317
    .line 318
    if-eqz v4, :cond_9

    .line 319
    .line 320
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    if-eqz v4, :cond_9

    .line 325
    .line 326
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    goto :goto_7

    .line 331
    :cond_9
    move-object v4, v8

    .line 332
    :goto_7
    if-eqz v4, :cond_d

    .line 333
    .line 334
    iget-object v4, v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 335
    .line 336
    if-eqz v4, :cond_a

    .line 337
    .line 338
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    if-eqz v4, :cond_a

    .line 343
    .line 344
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    goto :goto_8

    .line 349
    :cond_a
    move-object v4, v8

    .line 350
    :goto_8
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing()Z

    .line 354
    .line 355
    .line 356
    move-result v4

    .line 357
    if-eqz v4, :cond_d

    .line 358
    .line 359
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getExpireDateMillis()J

    .line 360
    .line 361
    .line 362
    move-result-wide v4

    .line 363
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->formattedDate(J)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    invoke-virtual {v3, v15, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v4

    .line 375
    iput-object v4, v12, LK7/a;->b:Ljava/lang/String;

    .line 376
    .line 377
    goto :goto_9

    .line 378
    :cond_b
    invoke-virtual {v11}, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent()Z

    .line 379
    .line 380
    .line 381
    move-result v4

    .line 382
    if-eqz v4, :cond_c

    .line 383
    .line 384
    const v4, 0x7f140163

    .line 385
    .line 386
    .line 387
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    iput-object v4, v12, LK7/a;->b:Ljava/lang/String;

    .line 392
    .line 393
    const v4, 0x7f060081

    .line 394
    .line 395
    .line 396
    iput v4, v12, LK7/a;->i:I

    .line 397
    .line 398
    goto :goto_9

    .line 399
    :cond_c
    const-string v4, ""

    .line 400
    .line 401
    iput-object v4, v12, LK7/a;->b:Ljava/lang/String;

    .line 402
    .line 403
    :cond_d
    :goto_9
    invoke-direct {v0, v11}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->getPriceFromGoogleSku(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    iput-object v4, v12, LK7/a;->e:Ljava/lang/String;

    .line 408
    .line 409
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    const/4 v4, 0x0

    .line 413
    const/4 v5, 0x1

    .line 414
    goto/16 :goto_5

    .line 415
    .line 416
    :cond_e
    new-instance v0, Lkotlin/Pair;

    .line 417
    .line 418
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    return-object v0
.end method

.method public getPCResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPurchaseResultLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPageAction()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPageResultIntent()Landroid/content/Intent;
    .locals 1

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->isSubscriptionChanged:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance p0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public getPartnerBuyParamsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/utils/K0;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPurchaseResultLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStudentOfferId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getOffers()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    check-cast p0, Ljava/lang/Iterable;

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_1
    const/4 p0, 0x0

    .line 43
    return-object p0
.end method

.method public isCancellationButtonVisible()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    if-eqz p0, :cond_1

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public isReady()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isServiceStarted()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newSku"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;->STUDENT_VERIFIED:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->isVerifiedStudent()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    :goto_0
    if-eqz v0, :cond_2

    .line 41
    .line 42
    sget-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;->STUDENT_PRE_VERIFIED:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-interface {p0, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->getStudentVerificationStatus(Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    sget-object v1, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$a;->a:[I

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    aget v0, v1, v0

    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    if-eq v0, v1, :cond_5

    .line 62
    .line 63
    const/4 v1, 0x2

    .line 64
    if-eq v0, v1, :cond_5

    .line 65
    .line 66
    const/4 v1, 0x3

    .line 67
    if-eq v0, v1, :cond_4

    .line 68
    .line 69
    const/4 p0, 0x4

    .line 70
    if-ne v0, p0, :cond_3

    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    new-instance p0, Lai/n;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v2, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;

    .line 84
    .line 85
    const/4 v7, 0x0

    .line 86
    move-object v3, p0

    .line 87
    move-object v5, p1

    .line 88
    move-object v6, p2

    .line 89
    move-object v4, p3

    .line 90
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;-><init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Landroid/os/Bundle;Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lkotlin/coroutines/Continuation;)V

    .line 91
    .line 92
    .line 93
    const/4 p0, 0x0

    .line 94
    invoke-static {v0, p0, p0, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_5
    move-object v3, p0

    .line 99
    move-object v5, p1

    .line 100
    move-object v6, p2

    .line 101
    iget-object p0, v3, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 102
    .line 103
    invoke-static {v3}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p0, v5, v6, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public launchPCFlow(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public loadSubscriptionData()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isServiceStarted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 14
    .line 15
    sget-object v1, LXj/b;->b:LXj/b;

    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;-><init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x2

    .line 24
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public onCancelSubClicked(Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->isSubscriptionChanged:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPlayStoreDeeplinkIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p1, p0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 6

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "offerId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v1, v2

    .line 39
    :goto_0
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move v1, v3

    .line 68
    :goto_1
    if-eqz v1, :cond_2

    .line 69
    .line 70
    goto/16 :goto_3

    .line 71
    .line 72
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 73
    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getOffers()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    check-cast v1, Ljava/lang/Iterable;

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :cond_3
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_4

    .line 93
    .line 94
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    check-cast v4, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 99
    .line 100
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-static {v5, p2, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-eqz v5, :cond_3

    .line 109
    .line 110
    iput-object v4, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    iget-object p2, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 114
    .line 115
    if-eqz p2, :cond_7

    .line 116
    .line 117
    iget-object p2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->commerceResponse:Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 118
    .line 119
    if-eqz p2, :cond_5

    .line 120
    .line 121
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    if-eqz p2, :cond_5

    .line 126
    .line 127
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/UserInfo;->isStudent()Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    :cond_5
    iget-object p2, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    check-cast p2, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 137
    .line 138
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent()Z

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    const/4 v1, 0x3

    .line 143
    if-eqz p2, :cond_6

    .line 144
    .line 145
    if-nez v3, :cond_6

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStudentVerificationTokens()Landroid/net/Uri;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    if-nez p2, :cond_6

    .line 152
    .line 153
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    new-instance p1, Lkotlin/Pair;

    .line 160
    .line 161
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    invoke-direct {p1, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 173
    .line 174
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    new-instance v3, Lkotlin/Pair;

    .line 179
    .line 180
    const/16 v4, 0x67

    .line 181
    .line 182
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p2, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    new-instance v3, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;

    .line 197
    .line 198
    invoke-direct {v3, p0, v0, p1, v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;-><init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lkotlin/jvm/internal/F;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 199
    .line 200
    .line 201
    invoke-static {p2, v2, v2, v3, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 202
    .line 203
    .line 204
    :cond_7
    :goto_3
    return-void
.end method

.method public purchaseSubscription(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public restartService()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isServiceStarted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->startConnection()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public showRenewalOptions()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public swapOutViewModel()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
