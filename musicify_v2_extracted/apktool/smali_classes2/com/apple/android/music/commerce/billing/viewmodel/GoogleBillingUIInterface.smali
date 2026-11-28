.class public final Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls6/d;
.implements Ls6/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00082\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\r\u0010!\u001a\u00020\u0005\u00a2\u0006\u0004\u0008!\u0010\u0004J\r\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010&\u001a\u00020%\u00a2\u0006\u0004\u0008&\u0010\'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008.\u0010\u0004J\u0017\u00101\u001a\u00020\u000c2\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u00081\u00102J5\u00108\u001a\u0002072\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020/2\u0008\u00105\u001a\u0004\u0018\u00010(2\n\u0008\u0002\u00106\u001a\u0004\u0018\u00010(H\u0002\u00a2\u0006\u0004\u00088\u00109J\u001a\u0010;\u001a\u0004\u0018\u00010(2\u0006\u0010:\u001a\u00020(H\u0082@\u00a2\u0006\u0004\u0008;\u0010<J\u001e\u0010@\u001a\u0008\u0012\u0004\u0012\u00020?0>2\u0006\u0010=\u001a\u00020(H\u0082@\u00a2\u0006\u0004\u0008@\u0010<J\u000f\u0010A\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008A\u0010\u0004J\u000f\u0010B\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008B\u0010\u0004J#\u0010D\u001a\u00020\u00052\u0008\u0010C\u001a\u0004\u0018\u00010(2\u0008\u0010\u0012\u001a\u0004\u0018\u00010(H\u0002\u00a2\u0006\u0004\u0008D\u0010EJ\u001d\u0010F\u001a\u00020\u00052\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002\u00a2\u0006\u0004\u0008F\u0010GJ\u0018\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020HH\u0082@\u00a2\u0006\u0004\u0008J\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR&\u0010P\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010O8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0016\u0010R\u001a\u00020%8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0014\u0010T\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0016\u0010Y\u001a\u00020\"8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R+\u0010^\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010\u00190O0]8\u0006\u00a2\u0006\u000c\n\u0004\u0008^\u0010_\u001a\u0004\u0008`\u0010aR\u001d\u0010b\u001a\u0008\u0012\u0004\u0012\u00020\u000c0]8\u0006\u00a2\u0006\u000c\n\u0004\u0008b\u0010_\u001a\u0004\u0008b\u0010aR\u001d\u0010c\u001a\u0008\u0012\u0004\u0012\u00020/0]8\u0006\u00a2\u0006\u000c\n\u0004\u0008c\u0010_\u001a\u0004\u0008d\u0010aR\u001d\u0010e\u001a\u0008\u0012\u0004\u0012\u00020/0]8\u0006\u00a2\u0006\u000c\n\u0004\u0008e\u0010_\u001a\u0004\u0008f\u0010a\u00a8\u0006h"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
        "Ls6/d;",
        "Ls6/n;",
        "<init>",
        "()V",
        "",
        "startConnection",
        "onBillingServiceDisconnected",
        "Lcom/android/billingclient/api/d;",
        "billingResult",
        "onBillingSetupFinished",
        "(Lcom/android/billingclient/api/d;)V",
        "",
        "isServiceStarted",
        "()Z",
        "Landroid/app/Activity;",
        "activity",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "newSku",
        "LNj/G;",
        "viewModelScope",
        "launchBillingFlow",
        "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V",
        "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;",
        "eligibilityResponse",
        "Landroid/os/Bundle;",
        "getErrorAsBundle",
        "(Lcom/apple/android/music/commerce/model/CommerceBaseResponse;)Landroid/os/Bundle;",
        "",
        "Ls6/k;",
        "purchases",
        "onPurchasesUpdated",
        "(Lcom/android/billingclient/api/d;Ljava/util/List;)V",
        "endConnection",
        "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;",
        "getRepository",
        "()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;",
        "Lcom/apple/android/music/commerce/billing/network/CommerceApi;",
        "getCommerceApi",
        "()Lcom/apple/android/music/commerce/billing/network/CommerceApi;",
        "",
        "skuId",
        "Landroid/content/Intent;",
        "getPlayStoreDeeplinkIntent",
        "(Ljava/lang/String;)Landroid/content/Intent;",
        "initBillingService",
        "retryConnection",
        "",
        "code",
        "isServiceRecoverable",
        "(I)Z",
        "fuseSkuDetails",
        "prorationMode",
        "currentPurchaseToken",
        "externalOfferId",
        "Lcom/android/billingclient/api/c;",
        "getBillingParams",
        "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;",
        "currentSkuId",
        "getCurrentPurchaseToken",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "sku",
        "",
        "Lcom/apple/android/music/commerce/model/AMPurchase;",
        "getPurchasesForSku",
        "printPurchases",
        "processPurchaseHistory",
        "currentSku",
        "processDowngrade",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "processPurchases",
        "(Ljava/util/List;)V",
        "",
        "delay",
        "checkSubscription",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;",
        "billingclient",
        "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;",
        "Lkotlin/Pair;",
        "downgradeDetailsOldVsNew",
        "Lkotlin/Pair;",
        "commerceApi",
        "Lcom/apple/android/music/commerce/billing/network/CommerceApi;",
        "TAG",
        "Ljava/lang/String;",
        "Lcom/android/billingclient/api/a;",
        "googleBillingClient",
        "Lcom/android/billingclient/api/a;",
        "repository",
        "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;",
        "launchScope",
        "LNj/G;",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "pageAction",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getPageAction",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "isReadyLiveData",
        "purchaseResultLiveData",
        "getPurchaseResultLiveData",
        "priceChangeResultLiveData",
        "getPriceChangeResultLiveData",
        "Companion",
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
.field public static final $stable:I

.field private static final BILLING_SERVICE_RESTART_ATTEMPTS_MAX_NUMBER:I = 0x2

.field public static final Companion:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;

.field private static billingServiceRestartAttempts:I

.field private static volatile sInstance:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;


# instance fields
.field private final TAG:Ljava/lang/String;

.field private billingclient:Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;

.field private commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

.field private downgradeDetailsOldVsNew:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private googleBillingClient:Lcom/android/billingclient/api/a;

.field private final isReadyLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private launchScope:LNj/G;

.field private final pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation
.end field

.field private final priceChangeResultLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final purchaseResultLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private repository:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->Companion:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-class v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 4
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 5
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 6
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->purchaseResultLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 7
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->priceChangeResultLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->initBillingService()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;-><init>()V

    return-void
.end method

.method public static final synthetic access$checkSubscription(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->checkSubscription(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getBillingParams(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getBillingParams(Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getCommerceApi$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Lcom/apple/android/music/commerce/billing/network/CommerceApi;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCurrentPurchaseToken(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getCurrentPurchaseToken(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getGoogleBillingClient$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPurchasesForSku(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPurchasesForSku(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getRepository$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->repository:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSInstance$cp()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->sInstance:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setDowngradeDetailsOldVsNew$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/Pair;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->downgradeDetailsOldVsNew:Lkotlin/Pair;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setSInstance$cp(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->sInstance:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    return-void
.end method

.method private final checkSubscription(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x2

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    if-eq v1, v2, :cond_2

    .line 36
    .line 37
    if-ne v1, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iput v2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;->label:I

    .line 59
    .line 60
    invoke-static {p1, p2, v0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-ne p0, p3, :cond_4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    :goto_1
    sget-object p0, LQb/a;->a:LQb/a;

    .line 68
    .line 69
    iput v3, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$checkSubscription$1;->label:I

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-static {p0, v2, v0, v3}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-ne p0, p3, :cond_5

    .line 79
    .line 80
    :goto_2
    return-object p3

    .line 81
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method

.method private final getBillingParams(Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;
    .locals 8

    .line 1
    new-instance v0, Lcom/android/billingclient/api/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/android/billingclient/api/c$c$a;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iput v2, v1, Lcom/android/billingclient/api/c$c$a;->c:I

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    iput-boolean v3, v1, Lcom/android/billingclient/api/c$c$a;->b:Z

    .line 16
    .line 17
    iput-object v1, v0, Lcom/android/billingclient/api/c$a;->b:Lcom/android/billingclient/api/c$c$a;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->billingclient:Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;

    .line 20
    .line 21
    if-eqz v1, :cond_10

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->isProductTypeFeatureSupported()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v1, v3, :cond_10

    .line 28
    .line 29
    new-instance v1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    instance-of v4, p1, Lcom/apple/android/music/commerce/model/GoogleProductDetails;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/commerce/model/GoogleProductDetails;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object p1, v5

    .line 46
    :goto_0
    if-eqz p1, :cond_7

    .line 47
    .line 48
    invoke-virtual {p1, p4}, Lcom/apple/android/music/commerce/model/GoogleProductDetails;->offerToPresentToUser(Ljava/lang/String;)Lcom/android/billingclient/api/e$d;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    iget-object v4, v4, Lcom/android/billingclient/api/e$d;->c:Ljava/lang/String;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-object v4, v5

    .line 58
    :goto_1
    if-eqz v4, :cond_6

    .line 59
    .line 60
    new-instance v4, Lcom/android/billingclient/api/c$b$a;

    .line 61
    .line 62
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/GoogleProductDetails;->getProductDetails()Lcom/android/billingclient/api/e;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    iput-object v6, v4, Lcom/android/billingclient/api/c$b$a;->a:Lcom/android/billingclient/api/e;

    .line 70
    .line 71
    invoke-virtual {v6}, Lcom/android/billingclient/api/e;->a()Lcom/android/billingclient/api/e$a;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    if-eqz v7, :cond_2

    .line 76
    .line 77
    invoke-virtual {v6}, Lcom/android/billingclient/api/e;->a()Lcom/android/billingclient/api/e$a;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6}, Lcom/android/billingclient/api/e;->a()Lcom/android/billingclient/api/e$a;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    iget-object v6, v6, Lcom/android/billingclient/api/e$a;->d:Ljava/lang/String;

    .line 89
    .line 90
    if-eqz v6, :cond_2

    .line 91
    .line 92
    iput-object v6, v4, Lcom/android/billingclient/api/c$b$a;->b:Ljava/lang/String;

    .line 93
    .line 94
    :cond_2
    invoke-virtual {p1, p4}, Lcom/apple/android/music/commerce/model/GoogleProductDetails;->offerToPresentToUser(Ljava/lang/String;)Lcom/android/billingclient/api/e$d;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    if-eqz v6, :cond_3

    .line 99
    .line 100
    iget-object v6, v6, Lcom/android/billingclient/api/e$d;->c:Ljava/lang/String;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    move-object v6, v5

    .line 104
    :goto_2
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    if-nez v7, :cond_5

    .line 112
    .line 113
    iput-object v6, v4, Lcom/android/billingclient/api/c$b$a;->b:Ljava/lang/String;

    .line 114
    .line 115
    iget-object v6, v4, Lcom/android/billingclient/api/c$b$a;->a:Lcom/android/billingclient/api/e;

    .line 116
    .line 117
    if-eqz v6, :cond_4

    .line 118
    .line 119
    new-instance v6, Lcom/android/billingclient/api/c$b;

    .line 120
    .line 121
    invoke-direct {v6, v4}, Lcom/android/billingclient/api/c$b;-><init>(Lcom/android/billingclient/api/c$b$a;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 129
    .line 130
    const-string p1, "ProductDetails is required for constructing ProductDetailsParams."

    .line 131
    .line 132
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw p0

    .line 136
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 137
    .line 138
    const-string p1, "offerToken can not be empty"

    .line 139
    .line 140
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p0

    .line 144
    :cond_6
    invoke-virtual {p1, p4}, Lcom/apple/android/music/commerce/model/GoogleProductDetails;->offerToPresentToUser(Ljava/lang/String;)Lcom/android/billingclient/api/e$d;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/GoogleProductDetails;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    :cond_7
    new-instance p1, Ljava/util/ArrayList;

    .line 155
    .line 156
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 157
    .line 158
    .line 159
    iput-object p1, v0, Lcom/android/billingclient/api/c$a;->a:Ljava/util/ArrayList;

    .line 160
    .line 161
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 162
    .line 163
    new-instance v1, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    const-string v4, "getBillingParams: using prorationmode = "

    .line 166
    .line 167
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v4, ", currentPurchaseToken "

    .line 174
    .line 175
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v4, ", , devChosenOffer: "

    .line 182
    .line 183
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p4

    .line 193
    invoke-static {p1, p4, v2}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 194
    .line 195
    .line 196
    if-lez p2, :cond_f

    .line 197
    .line 198
    if-eqz p3, :cond_8

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_8
    move-object p3, v5

    .line 202
    :goto_4
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    if-eqz p0, :cond_9

    .line 207
    .line 208
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    if-nez p0, :cond_a

    .line 213
    .line 214
    :cond_9
    move v2, v3

    .line 215
    :cond_a
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    if-eqz v2, :cond_c

    .line 220
    .line 221
    if-eqz p0, :cond_b

    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 225
    .line 226
    const-string p1, "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."

    .line 227
    .line 228
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw p0

    .line 232
    :cond_c
    :goto_5
    if-nez v2, :cond_e

    .line 233
    .line 234
    if-nez p0, :cond_d

    .line 235
    .line 236
    goto :goto_6

    .line 237
    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 238
    .line 239
    const-string p1, "Old SKU purchase information(token/id) or original external transaction id must be provided."

    .line 240
    .line 241
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw p0

    .line 245
    :cond_e
    :goto_6
    new-instance p0, Lcom/android/billingclient/api/c$c;

    .line 246
    .line 247
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 248
    .line 249
    .line 250
    iput-object p3, p0, Lcom/android/billingclient/api/c$c;->a:Ljava/lang/String;

    .line 251
    .line 252
    iput p2, p0, Lcom/android/billingclient/api/c$c;->b:I

    .line 253
    .line 254
    new-instance p1, Lcom/android/billingclient/api/c$c$a;

    .line 255
    .line 256
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 257
    .line 258
    .line 259
    iget-object p2, p0, Lcom/android/billingclient/api/c$c;->a:Ljava/lang/String;

    .line 260
    .line 261
    iput-object p2, p1, Lcom/android/billingclient/api/c$c$a;->a:Ljava/lang/String;

    .line 262
    .line 263
    iget p0, p0, Lcom/android/billingclient/api/c$c;->b:I

    .line 264
    .line 265
    iput p0, p1, Lcom/android/billingclient/api/c$c$a;->c:I

    .line 266
    .line 267
    iput-object p1, v0, Lcom/android/billingclient/api/c$a;->b:Lcom/android/billingclient/api/c$c$a;

    .line 268
    .line 269
    goto :goto_7

    .line 270
    :cond_f
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 271
    .line 272
    const-string p1, "getBillingParams: 0 proration mode. not setting prorationmode/oldSku.. act as fresh purchase"

    .line 273
    .line 274
    invoke-static {p0, p1, v2}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 275
    .line 276
    .line 277
    :cond_10
    :goto_7
    invoke-virtual {v0}, Lcom/android/billingclient/api/c$a;->a()Lcom/android/billingclient/api/c;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    return-object p0
.end method

.method public static synthetic getBillingParams$default(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/android/billingclient/api/c;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getBillingParams(Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final getCurrentPurchaseToken(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Ljava/lang/String;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 44
    .line 45
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->L$0:Ljava/lang/Object;

    .line 61
    .line 62
    iput-object p1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->L$1:Ljava/lang/Object;

    .line 63
    .line 64
    iput v3, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getCurrentPurchaseToken$1;->label:I

    .line 65
    .line 66
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPurchasesForSku(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-ne p2, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    check-cast p2, Ljava/util/List;

    .line 74
    .line 75
    move-object v0, p2

    .line 76
    check-cast v0, Ljava/util/Collection;

    .line 77
    .line 78
    if-eqz v0, :cond_5

    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->getPurchaseToken()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 100
    .line 101
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->getPurchaseToken()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const-string v2, "getCurrentPurchaseToken: for skuId "

    .line 112
    .line 113
    const-string v3, " returning "

    .line 114
    .line 115
    invoke-static {v2, p1, v3, v1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-static {p0, p1, v0}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 120
    .line 121
    .line 122
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getPurchaseToken()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :cond_5
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 134
    .line 135
    const-string p0, "getCurrentPurchaseToken:for skuID "

    .line 136
    .line 137
    const-string p2, ": currentlyHeldSubscriptions is null or empty.. nothing to return "

    .line 138
    .line 139
    invoke-static {p0, p1, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    sget-object v0, LR6/b;->b:LW6/a;

    .line 144
    .line 145
    if-nez v0, :cond_6

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_6
    const/4 v5, 0x0

    .line 149
    const/4 v1, 0x5

    .line 150
    const/4 v4, 0x0

    .line 151
    invoke-virtual/range {v0 .. v5}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 152
    .line 153
    .line 154
    :goto_3
    const/4 p0, 0x0

    .line 155
    return-object p0
.end method

.method public static final getInstance()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->Companion:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;->getInstance()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final getPurchasesForSku(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/AMPurchase;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v5, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->L$1:Ljava/lang/Object;

    .line 39
    .line 40
    move-object p1, p0

    .line 41
    check-cast p1, Ljava/lang/String;

    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->L$0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 46
    .line 47
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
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
    iget-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->repository:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 63
    .line 64
    if-eqz p2, :cond_11

    .line 65
    .line 66
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->L$0:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object p1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->L$1:Ljava/lang/Object;

    .line 69
    .line 70
    iput v5, v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$getPurchasesForSku$1;->label:I

    .line 71
    .line 72
    invoke-static {p2, v4, v0, v5, v3}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->queryPurchases$default(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    if-ne p2, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;

    .line 80
    .line 81
    if-eqz p2, :cond_4

    .line 82
    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->getBillingResult()Lcom/apple/android/music/commerce/model/AMBillingResult;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    move-object v0, v3

    .line 89
    :goto_2
    new-instance v1, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    if-eqz v0, :cond_e

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMBillingResult;->getResponseCode()Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    if-nez v2, :cond_5

    .line 101
    .line 102
    goto/16 :goto_7

    .line 103
    .line 104
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-nez v2, :cond_e

    .line 109
    .line 110
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->getPurchaseList()Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    new-instance v2, Ljava/lang/Integer;

    .line 123
    .line 124
    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 125
    .line 126
    .line 127
    :cond_6
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->getPurchaseList()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    if-eqz p2, :cond_10

    .line 132
    .line 133
    check-cast p2, Ljava/lang/Iterable;

    .line 134
    .line 135
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    :cond_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_10

    .line 144
    .line 145
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 150
    .line 151
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getSkuList()Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    check-cast v2, Ljava/util/Collection;

    .line 156
    .line 157
    if-eqz v2, :cond_8

    .line 158
    .line 159
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getSkuList()Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    if-eqz v2, :cond_9

    .line 168
    .line 169
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    new-instance v6, Ljava/lang/Integer;

    .line 174
    .line 175
    invoke-direct {v6, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 176
    .line 177
    .line 178
    :cond_9
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getSkuList()Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    check-cast v6, Ljava/util/Collection;

    .line 185
    .line 186
    if-eqz v6, :cond_b

    .line 187
    .line 188
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-eqz v6, :cond_a

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_a
    move v6, v4

    .line 196
    goto :goto_4

    .line 197
    :cond_b
    :goto_3
    move v6, v5

    .line 198
    :goto_4
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getSkuList()Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    if-eqz v7, :cond_c

    .line 203
    .line 204
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 205
    .line 206
    .line 207
    move-result v7

    .line 208
    new-instance v8, Ljava/lang/Integer;

    .line 209
    .line 210
    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 211
    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_c
    move-object v8, v3

    .line 215
    :goto_5
    new-instance v7, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    const-string v9, "getPurchasesForSku: foreach "

    .line 218
    .line 219
    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v9, " isnullorempty? "

    .line 226
    .line 227
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string v6, " size = "

    .line 234
    .line 235
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    invoke-static {v2, v6, v4}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getSkuList()Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    if-eqz v2, :cond_7

    .line 253
    .line 254
    check-cast v2, Ljava/lang/Iterable;

    .line 255
    .line 256
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    :cond_d
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    if-eqz v6, :cond_7

    .line 265
    .line 266
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    check-cast v6, Ljava/lang/String;

    .line 271
    .line 272
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    if-eqz v6, :cond_d

    .line 277
    .line 278
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_e
    :goto_7
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 283
    .line 284
    if-eqz v0, :cond_f

    .line 285
    .line 286
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMBillingResult;->getDebugMessage()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    :cond_f
    new-instance p2, Ljava/lang/StringBuilder;

    .line 291
    .line 292
    const-string v0, "getPurchasesForSku: Problem getting purchases: "

    .line 293
    .line 294
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p2

    .line 304
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 305
    .line 306
    .line 307
    move-result p1

    .line 308
    invoke-static {p1}, LNj/K;->c(I)V

    .line 309
    .line 310
    .line 311
    :cond_10
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->TAG:Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    return-object v1

    .line 317
    :cond_11
    const-string p0, "repository"

    .line 318
    .line 319
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw v3
.end method

.method private final initBillingService()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/android/billingclient/api/a$a;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/android/billingclient/api/a$a;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LBh/b;

    .line 13
    .line 14
    const/16 v2, 0xb

    .line 15
    .line 16
    invoke-direct {v0, v2}, LBh/b;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, v1, Lcom/android/billingclient/api/a$a;->a:LBh/b;

    .line 20
    .line 21
    iput-object p0, v1, Lcom/android/billingclient/api/a$a;->c:Ls6/n;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/android/billingclient/api/a$a;->a()Lcom/android/billingclient/api/b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 28
    .line 29
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    sput-boolean v1, LJ7/b;->c:Z

    .line 42
    .line 43
    const-class v1, LJ7/b;

    .line 44
    .line 45
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 46
    .line 47
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    monitor-enter v1

    .line 52
    :try_start_0
    sget-object v2, LJ7/b;->d:LJ7/b;

    .line 53
    .line 54
    if-nez v2, :cond_0

    .line 55
    .line 56
    new-instance v2, LJ7/b;

    .line 57
    .line 58
    invoke-direct {v2, v0}, LJ7/b;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    sput-object v2, LJ7/b;->d:LJ7/b;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    monitor-exit v1

    .line 69
    sget-object v0, LJ7/b;->d:LJ7/b;

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 75
    .line 76
    new-instance v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;

    .line 77
    .line 78
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 79
    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    invoke-direct {v0, v2}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;-><init>(Lcom/android/billingclient/api/a;)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->billingclient:Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;

    .line 86
    .line 87
    new-instance v2, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 88
    .line 89
    iget-object v3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 90
    .line 91
    if-eqz v3, :cond_1

    .line 92
    .line 93
    invoke-direct {v2, v0, v3}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;-><init>(Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;Lcom/apple/android/music/commerce/billing/network/CommerceApi;)V

    .line 94
    .line 95
    .line 96
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->repository:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->startConnection()V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_1
    const-string p0, "commerceApi"

    .line 103
    .line 104
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v1

    .line 108
    :cond_2
    const-string p0, "googleBillingClient"

    .line 109
    .line 110
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v1

    .line 114
    :cond_3
    const-string p0, "INSTANCE"

    .line 115
    .line 116
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v1

    .line 120
    :goto_1
    monitor-exit v1

    .line 121
    throw p0
.end method

.method private final isServiceRecoverable(I)Z
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    if-eq p1, p0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x6

    .line 5
    if-eq p1, p0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0xc

    .line 8
    .line 9
    if-eq p1, p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x1

    .line 14
    return p0
.end method

.method private final printPurchases()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$printPurchases$1;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$printPurchases$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x3

    .line 23
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method private final processDowngrade(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processDowngrade$1;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processDowngrade$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x3

    .line 23
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method private final processPurchaseHistory()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchaseHistory$1;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchaseHistory$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x3

    .line 23
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method private final processPurchases(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ls6/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object v0, LNj/k0;->a:LNj/k0;

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x3

    .line 24
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private final retryConnection()V
    .locals 2

    .line 1
    sget v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->billingServiceRestartAttempts:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 7
    .line 8
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->endConnection()V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    sput-object p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->sInstance:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    sput v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->billingServiceRestartAttempts:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->startConnection()V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final endConnection()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/android/billingclient/api/a;->b()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const-string p0, "googleBillingClient"

    .line 10
    .line 11
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    throw p0
.end method

.method public final getCommerceApi()Lcom/apple/android/music/commerce/billing/network/CommerceApi;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "commerceApi"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getErrorAsBundle(Lcom/apple/android/music/commerce/model/CommerceBaseResponse;)Landroid/os/Bundle;
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getUserPresentableError()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, p0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    new-instance p0, Landroid/os/Bundle;

    .line 13
    .line 14
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v0, "dialog_message"

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getUserPresentableError()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-object p0
.end method

.method public final getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayStoreDeeplinkIntent(Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    const-string p0, "skuId"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "getPackageName(...)"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v1, "https://play.google.com/store/account/subscriptions?package="

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p0, "&sku="

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string p1, "parse(...)"

    .line 48
    .line 49
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    new-instance p1, Landroid/content/Intent;

    .line 56
    .line 57
    const-string v0, "android.intent.action.VIEW"

    .line 58
    .line 59
    invoke-direct {p1, v0, p0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 60
    .line 61
    .line 62
    return-object p1
.end method

.method public final getPriceChangeResultLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->priceChangeResultLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPurchaseResultLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->purchaseResultLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRepository()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->repository:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "repository"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final isReadyLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isServiceStarted()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/android/billingclient/api/b;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const-string p0, "googleBillingClient"

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public final launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V
    .locals 3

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
    const-string v0, "viewModelScope"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    invoke-interface {p2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 20
    .line 21
    .line 22
    invoke-static {p3}, LNj/H;->g(LNj/G;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchScope:LNj/G;

    .line 30
    .line 31
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 32
    .line 33
    sget-object v0, LXj/b;->b:LXj/b;

    .line 34
    .line 35
    new-instance v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-direct {v1, p0, p2, p1, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x2

    .line 42
    invoke-static {p3, v0, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public onBillingServiceDisconnected()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->retryConnection()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onBillingSetupFinished(Lcom/android/billingclient/api/d;)V
    .locals 4

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const-string v2, "googleBillingClient"

    .line 10
    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Lcom/android/billingclient/api/b;

    .line 15
    .line 16
    invoke-virtual {v3}, Lcom/android/billingclient/api/b;->J()Z

    .line 17
    .line 18
    .line 19
    iget-object v3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 20
    .line 21
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->billingclient:Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->isProductTypeFeatureSupported()Z

    .line 32
    .line 33
    .line 34
    :cond_0
    iget p1, p1, Lcom/android/billingclient/api/d;->a:I

    .line 35
    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 41
    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    check-cast p0, Lcom/android/billingclient/api/b;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v1

    .line 62
    :cond_2
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isServiceRecoverable(I)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->retryConnection()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->endConnection()V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isReadyLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 76
    .line 77
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 78
    .line 79
    if-eqz p0, :cond_4

    .line 80
    .line 81
    check-cast p0, Lcom/android/billingclient/api/b;

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw v1

    .line 99
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw v1
.end method

.method public onPurchasesUpdated(Lcom/android/billingclient/api/d;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/d;",
            "Ljava/util/List<",
            "Ls6/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget v0, p1, Lcom/android/billingclient/api/d;->a:I

    .line 14
    .line 15
    iget-object v1, p1, Lcom/android/billingclient/api/d;->c:Ljava/lang/String;

    .line 16
    .line 17
    const-string v2, "getDebugMessage(...)"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->purchaseResultLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 23
    .line 24
    iget p1, p1, Lcom/android/billingclient/api/d;->a:I

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v1, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, -0x2

    .line 34
    const/16 v1, 0x68

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    if-eq v0, p1, :cond_9

    .line 38
    .line 39
    const/4 p1, 0x5

    .line 40
    if-eq v0, p1, :cond_9

    .line 41
    .line 42
    const/4 p1, 0x7

    .line 43
    if-eq v0, p1, :cond_8

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    if-eq v0, p1, :cond_0

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 51
    .line 52
    new-instance p1, Lkotlin/Pair;

    .line 53
    .line 54
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-direct {p1, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->printPurchases()V

    .line 66
    .line 67
    .line 68
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->processPurchaseHistory()V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 72
    .line 73
    new-instance p1, Lkotlin/Pair;

    .line 74
    .line 75
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-direct {p1, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    if-nez p2, :cond_2

    .line 90
    .line 91
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->downgradeDetailsOldVsNew:Lkotlin/Pair;

    .line 92
    .line 93
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->processPurchaseHistory()V

    .line 97
    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_2
    const/4 p1, 0x0

    .line 101
    invoke-static {p1, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ls6/k;

    .line 106
    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    invoke-virtual {v0}, Ls6/k;->b()Ljava/util/ArrayList;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {p1, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Ljava/lang/String;

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    move-object p1, v2

    .line 121
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->downgradeDetailsOldVsNew:Lkotlin/Pair;

    .line 122
    .line 123
    if-eqz v0, :cond_4

    .line 124
    .line 125
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Ljava/lang/String;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    move-object v0, v2

    .line 133
    :goto_1
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->downgradeDetailsOldVsNew:Lkotlin/Pair;

    .line 138
    .line 139
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    if-eqz p1, :cond_7

    .line 143
    .line 144
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->downgradeDetailsOldVsNew:Lkotlin/Pair;

    .line 145
    .line 146
    if-eqz p1, :cond_5

    .line 147
    .line 148
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, Ljava/lang/String;

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_5
    move-object p1, v2

    .line 156
    :goto_2
    iget-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->downgradeDetailsOldVsNew:Lkotlin/Pair;

    .line 157
    .line 158
    if-eqz p2, :cond_6

    .line 159
    .line 160
    invoke-virtual {p2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    check-cast p2, Ljava/lang/String;

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_6
    move-object p2, v2

    .line 168
    :goto_3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->processDowngrade(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->downgradeDetailsOldVsNew:Lkotlin/Pair;

    .line 172
    .line 173
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 174
    .line 175
    new-instance p2, Lkotlin/Pair;

    .line 176
    .line 177
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-direct {p2, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_7
    invoke-direct {p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->processPurchases(Ljava/util/List;)V

    .line 189
    .line 190
    .line 191
    :goto_4
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    sget-object p2, Lja/a1;->m:LO2/e$a;

    .line 201
    .line 202
    invoke-virtual {p1, p2, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->printPurchases()V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_8
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->printPurchases()V

    .line 210
    .line 211
    .line 212
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->processPurchaseHistory()V

    .line 213
    .line 214
    .line 215
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 216
    .line 217
    new-instance p1, Lkotlin/Pair;

    .line 218
    .line 219
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-direct {p1, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :cond_9
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->printPurchases()V

    .line 231
    .line 232
    .line 233
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->processPurchaseHistory()V

    .line 234
    .line 235
    .line 236
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->pageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 237
    .line 238
    new-instance p1, Lkotlin/Pair;

    .line 239
    .line 240
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-direct {p1, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    return-void
.end method

.method public final startConnection()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "googleBillingClient"

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    move-object v3, v0

    .line 9
    check-cast v3, Lcom/android/billingclient/api/b;

    .line 10
    .line 11
    invoke-virtual {v3}, Lcom/android/billingclient/api/b;->J()Z

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    check-cast v0, Lcom/android/billingclient/api/b;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/android/billingclient/api/b;->J()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->isServiceStarted()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Lcom/android/billingclient/api/a;->f(Ls6/d;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v1

    .line 47
    :cond_1
    return-void

    .line 48
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v1

    .line 52
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v1
.end method
