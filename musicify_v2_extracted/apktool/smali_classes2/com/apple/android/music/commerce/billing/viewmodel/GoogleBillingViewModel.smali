.class public final Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\nJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\u0007H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\nJ\u0015\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0007H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\nJ\u0015\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0007H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\nJ\u0015\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\nJ\r\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00162\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008\"\u0010#J)\u0010(\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010\'\u001a\u00020&2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008(\u0010)J\r\u0010*\u001a\u00020\u0016\u00a2\u0006\u0004\u0008*\u0010\u0018J\r\u0010+\u001a\u00020\u0016\u00a2\u0006\u0004\u0008+\u0010\u0018J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u001f\u00a2\u0006\u0004\u0008-\u0010.J\r\u0010/\u001a\u00020\u0016\u00a2\u0006\u0004\u0008/\u0010\u0018J\r\u00100\u001a\u00020\u0016\u00a2\u0006\u0004\u00080\u0010\u0018J\u0015\u00102\u001a\u00020\u00162\u0006\u00101\u001a\u00020&\u00a2\u0006\u0004\u00082\u00103J\u000f\u00104\u001a\u00020\u0016H\u0014\u00a2\u0006\u0004\u00084\u0010\u0018J\u0019\u00106\u001a\u0004\u0018\u00010!2\u0008\u00105\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\u00086\u00107J\u0015\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u000208\u00a2\u0006\u0004\u0008:\u0010;J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u0018\u0010@\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0082@\u00a2\u0006\u0004\u0008@\u0010AR\u0016\u0010B\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR$\u0010G\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u00103R\"\u0010L\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008L\u0010C\u001a\u0004\u0008M\u0010\u001b\"\u0004\u0008N\u0010OR\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010PR\u0014\u0010Q\u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u001d\u0010T\u001a\u0008\u0012\u0004\u0012\u00020\u00080S8\u0006\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008\t\u0010VR\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008W\u0010X\u001a\u0004\u0008Y\u0010\nR\u001d\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008Z\u0010X\u001a\u0004\u0008[\u0010\nR\u001d\u0010\\\u001a\u0008\u0012\u0004\u0012\u00020&0\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\\\u0010X\u001a\u0004\u0008]\u0010\nR\"\u0010^\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010C\u001a\u0004\u0008_\u0010\u001b\"\u0004\u0008`\u0010O\u00a8\u0006a"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
        "getOffersLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "getDefaultOfferLiveData",
        "Lkotlin/Pair;",
        "",
        "Landroid/os/Bundle;",
        "getPageAction",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "getSkuDetailsLiveData",
        "",
        "getIsReadyLiveData",
        "getPurchaseResultLiveData",
        "",
        "restartService",
        "()V",
        "getPCResultLiveData",
        "isServiceStarted",
        "()Z",
        "params",
        "launchPCFlow",
        "(Landroid/os/Bundle;)V",
        "",
        "sku",
        "Landroid/content/Intent;",
        "getPlayStoreIntent",
        "(Ljava/lang/String;)Landroid/content/Intent;",
        "Landroid/app/Activity;",
        "activity",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "newSku",
        "launchBillingFlow",
        "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V",
        "getCommerceOffers",
        "getOffersToDisplay",
        "skuId",
        "getOffersToDetailsWithSkuId",
        "(Ljava/lang/String;)V",
        "refreshOffers",
        "closePage",
        "offer",
        "updateUserSelectedOffer",
        "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V",
        "onCleared",
        "purchasedSku",
        "getResultIntent",
        "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Landroid/content/Intent;",
        "Landroidx/lifecycle/C;",
        "lifecycleOwner",
        "checkForPendingPanamaTasks",
        "(Landroidx/lifecycle/C;)V",
        "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
        "googleBilling",
        "doPanamaHouseKeeping",
        "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V",
        "ackPendingPurchasesIfAny",
        "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isFreshBuy",
        "Z",
        "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
        "unidaysResponse",
        "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
        "selectedOffer",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "getSelectedOffer",
        "()Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "setSelectedOffer",
        "purchaseSuccessful",
        "getPurchaseSuccessful",
        "setPurchaseSuccessful",
        "(Z)V",
        "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
        "TAG",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "offersLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "defaultOffersLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getDefaultOffersLiveData",
        "googleSkuDetailsLiveData",
        "getGoogleSkuDetailsLiveData",
        "userSelectedOfferLiveData",
        "getUserSelectedOfferLiveData",
        "continuePurchaseAfterAuth",
        "getContinuePurchaseAfterAuth",
        "setContinuePurchaseAfterAuth",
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

.field private continuePurchaseAfterAuth:Z

.field private final defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation
.end field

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

.field private isFreshBuy:Z

.field private final offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
            ">;"
        }
    .end annotation
.end field

.field private purchaseSuccessful:Z

.field private selectedOffer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

.field private unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

.field private final userSelectedOfferLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;"
        }
    .end annotation
.end field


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
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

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
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 16
    .line 17
    const-class p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->TAG:Ljava/lang/String;

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 26
    .line 27
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 31
    .line 32
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 45
    .line 46
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 47
    .line 48
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->userSelectedOfferLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->checkForPendingPanamaTasks$lambda$0(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$ackPendingPurchasesIfAny(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->ackPendingPurchasesIfAny(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getGoogleBilling$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setFreshBuy$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isFreshBuy:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setUnidaysResponse$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 2
    .line 3
    return-void
.end method

.method private final ackPendingPurchasesIfAny(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->L$1:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lkotlin/jvm/internal/B;

    .line 40
    .line 41
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 44
    .line 45
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object p2, p0

    .line 49
    move-object p0, p1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    new-instance p2, Lkotlin/jvm/internal/B;

    .line 63
    .line 64
    invoke-direct {p2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-static {}, LA/b;->g()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_3

    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 84
    .line 85
    sget-object v2, LXj/b;->b:LXj/b;

    .line 86
    .line 87
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    new-instance v5, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$2;

    .line 92
    .line 93
    invoke-direct {v5, p0, p2, p1, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$2;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lkotlin/jvm/internal/B;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 94
    .line 95
    .line 96
    const/4 p1, 0x3

    .line 97
    invoke-static {v2, v3, v3, v5, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->L$0:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object p2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->L$1:Ljava/lang/Object;

    .line 104
    .line 105
    iput v4, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$ackPendingPurchasesIfAny$1;->label:I

    .line 106
    .line 107
    invoke-virtual {p1, v0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-ne p1, v1, :cond_4

    .line 112
    .line 113
    return-object v1

    .line 114
    :cond_4
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->TAG:Ljava/lang/String;

    .line 115
    .line 116
    iget-boolean p0, p2, Lkotlin/jvm/internal/B;->a:Z

    .line 117
    .line 118
    if-eqz p0, :cond_5

    .line 119
    .line 120
    new-instance p0, LP9/a;

    .line 121
    .line 122
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->COMMERCE_ACTION_ENDED:Lcom/apple/android/music/viewmodel/e;

    .line 123
    .line 124
    invoke-direct {p0, p1, v3}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 128
    .line 129
    .line 130
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0
.end method

.method private static final checkForPendingPanamaTasks$lambda$0(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->doPanamaHouseKeeping(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final doPanamaHouseKeeping(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final checkForPendingPanamaTasks(Landroidx/lifecycle/C;)V
    .locals 3

    .line 1
    const-string v0, "lifecycleOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->Companion:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;->getInstance()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isServiceStarted()Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isServiceStarted()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->doPanamaHouseKeeping(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Lcom/apple/android/music/commerce/billing/viewmodel/a;

    .line 33
    .line 34
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/a;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p1, v2}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final closePage()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Lkotlin/Pair;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final getCommerceOffers()V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getCommerceOffers$1;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getCommerceOffers$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final getContinuePurchaseAfterAuth()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->continuePurchaseAfterAuth:Z

    .line 2
    .line 3
    return p0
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;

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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->defaultOffersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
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

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->offersLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    return-object p0
.end method

.method public final getOffersToDetailsWithSkuId(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "skuId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    sget-object v1, LXj/b;->b:LXj/b;

    .line 13
    .line 14
    new-instance v2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x2

    .line 21
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final getOffersToDisplay()V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDisplay$1;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDisplay$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPriceChangeResultLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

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

.method public final getPlayStoreIntent(Ljava/lang/String;)Landroid/content/Intent;
    .locals 1

    .line 1
    const-string v0, "sku"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPlayStoreDeeplinkIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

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

.method public final getPurchaseSuccessful()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->purchaseSuccessful:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getResultIntent(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Landroid/content/Intent;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 9
    .line 10
    .line 11
    :cond_1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {}, LQb/a;->h()Z

    .line 17
    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->purchaseSuccessful:Z

    .line 20
    .line 21
    if-eqz v0, :cond_4

    .line 22
    .line 23
    if-eqz p1, :cond_4

    .line 24
    .line 25
    invoke-static {}, LQb/a;->h()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    new-instance v0, Landroid/content/Intent;

    .line 32
    .line 33
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-boolean v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isFreshBuy:Z

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    const-string v1, "intent_key_is_sub_update"

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    const-string p1, "key_needs_family_setup"

    .line 53
    .line 54
    invoke-virtual {v0, p1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    :cond_3
    const/4 p1, 0x0

    .line 58
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->purchaseSuccessful:Z

    .line 59
    .line 60
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isFreshBuy:Z

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_4
    const/4 p0, 0x0

    .line 64
    return-object p0
.end method

.method public final getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->selectedOffer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 2
    .line 3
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserSelectedOfferLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->userSelectedOfferLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isServiceStarted()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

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
    .locals 9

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
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->unidaysResponse:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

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
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleSkuDetailsLiveData:Landroidx/lifecycle/MutableLiveData;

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
    sget-object v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$WhenMappings;->$EnumSwitchMapping$0:[I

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
    const/4 v2, 0x2

    .line 64
    if-eq v0, v2, :cond_5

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
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 84
    .line 85
    sget-object v1, LXj/b;->b:LXj/b;

    .line 86
    .line 87
    new-instance v3, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;

    .line 88
    .line 89
    const/4 v8, 0x0

    .line 90
    move-object v4, p0

    .line 91
    move-object v6, p1

    .line 92
    move-object v7, p2

    .line 93
    move-object v5, p3

    .line 94
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Landroid/os/Bundle;Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lkotlin/coroutines/Continuation;)V

    .line 95
    .line 96
    .line 97
    const/4 p0, 0x0

    .line 98
    invoke-static {v0, v1, p0, v3, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_5
    move-object v4, p0

    .line 103
    move-object v6, p1

    .line 104
    move-object v7, p2

    .line 105
    sget-object p0, LQb/a;->a:LQb/a;

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    invoke-static {}, LQb/a;->h()Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    xor-int/2addr p0, v1

    .line 115
    iput-boolean p0, v4, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isFreshBuy:Z

    .line 116
    .line 117
    iget-object p0, v4, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 118
    .line 119
    invoke-static {v4}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p0, v6, v7, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public launchPCFlow(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isServiceStarted()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isServiceStarted()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 15
    .line 16
    sget-object v1, LXj/b;->b:LXj/b;

    .line 17
    .line 18
    new-instance v2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchPCFlow$1;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchPCFlow$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x2

    .line 25
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onCleared()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final refreshOffers()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getCommerceOffers()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final restartService()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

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
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->startConnection()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setContinuePurchaseAfterAuth(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->continuePurchaseAfterAuth:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPurchaseSuccessful(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->purchaseSuccessful:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setSelectedOffer(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->selectedOffer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 2
    .line 3
    return-void
.end method

.method public final updateUserSelectedOffer(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V
    .locals 1

    .line 1
    const-string v0, "offer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->selectedOffer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->userSelectedOfferLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
