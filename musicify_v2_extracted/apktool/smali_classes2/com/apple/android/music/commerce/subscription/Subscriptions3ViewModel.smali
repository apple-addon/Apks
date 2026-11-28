.class public final Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;
.super Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J#\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008$\u0010\u0017J\u000f\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u0011\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u0008)\u0010!J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016\u00a2\u0006\u0004\u0008+\u0010,J#\u00100\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180-H\u0016\u00a2\u0006\u0004\u00080\u00101J\u0015\u00102\u001a\u0008\u0012\u0004\u0012\u00020.0-H\u0016\u00a2\u0006\u0004\u00082\u00101J\u000f\u00103\u001a\u00020%H\u0016\u00a2\u0006\u0004\u00083\u0010\'J\u0019\u00104\u001a\u00020\u000e2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u00084\u0010\u0014J\u0019\u00106\u001a\u00020\u000e2\u0008\u00105\u001a\u0004\u0018\u00010/H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u00088\u0010!J\u000f\u00109\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u00089\u0010\u0010J\u0017\u0010;\u001a\u00020%2\u0006\u0010:\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u001b\u0010>\u001a\u0004\u0018\u00010\u00152\u0008\u0010=\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u0019\u0010A\u001a\u00020\u00152\u0008\u0010@\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008A\u0010?J-\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u00182\u0008\u0010B\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010G\u001a\u00020%2\u0006\u0010F\u001a\u00020EH\u0002\u00a2\u0006\u0004\u0008G\u0010HJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008J\u0010\u0014R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0014\u0010Q\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0016\u0010S\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0016\u0010U\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010TR(\u0010V\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u001d\u0010X\u001a\u0008\u0012\u0004\u0012\u00020.0-8\u0006\u00a2\u0006\u000c\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u00101R\u001a\u0010[\u001a\u00020\u00118\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008[\u0010R\u001a\u0004\u0008\\\u0010!R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010]R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010RR\u0016\u0010^\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010TR\u001a\u0010_\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010W\u00a8\u0006`"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;",
        "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;",
        "Landroid/app/Application;",
        "app",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Lcom/apple/android/music/utils/K0;",
        "getPartnerBuyParamsLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
        "subscriptionsList",
        "()Ljava/util/List;",
        "",
        "loadSubscriptionData",
        "()V",
        "",
        "subscriptionId",
        "loadSubscriptionDetails",
        "(Ljava/lang/String;)V",
        "LK7/a;",
        "getCurrentSubscriptionUIDetails",
        "()LK7/a;",
        "Lkotlin/Pair;",
        "getOffersUIDetails",
        "()Lkotlin/Pair;",
        "Landroid/app/Activity;",
        "activity",
        "offerId",
        "onOfferClicked",
        "(Landroid/app/Activity;Ljava/lang/String;)V",
        "getStudentOfferId",
        "()Ljava/lang/String;",
        "onCancelSubClicked",
        "(Landroid/app/Activity;)V",
        "getCancelSubUIDetails",
        "",
        "isCancellationButtonVisible",
        "()Z",
        "showRenewalOptions",
        "getChosenOfferId",
        "Landroid/content/Intent;",
        "getPageResultIntent",
        "()Landroid/content/Intent;",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "Landroid/os/Bundle;",
        "getPageAction",
        "()Landroidx/lifecycle/MutableLiveData;",
        "getFusePurchaseResultLiveData",
        "swapOutViewModel",
        "purchaseSubscription",
        "bundle",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "showDetailsForSubscription",
        "clearDetailsFragmentParams",
        "currentlySelectedSubscription",
        "isExpiredOrCancelledSubscription",
        "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Z",
        "activeMusicSubscription",
        "displayMainSubscriptionDetails",
        "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;",
        "musicSubscription",
        "displayCancellationButtonDetails",
        "subscriptionToShowRenewOptionsFor",
        "displaySubscriptionRenewalOptions",
        "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Lkotlin/Pair;",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
        "option",
        "isYearlySub",
        "(Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;)Z",
        "chosenOfferId",
        "updateSubscription",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;",
        "subscriptionDetailResponse",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;",
        "subscriptionResponse",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;",
        "TAG",
        "Ljava/lang/String;",
        "isSubscriptionCancelled",
        "Z",
        "isSubscriptionChanged",
        "subscriptionPageAction",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "purchaseResultLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getPurchaseResultLiveData",
        "SUBSCRIPTIONTYPE_MUSIC",
        "getSUBSCRIPTIONTYPE_MUSIC",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
        "viewmodelUpdateNeeded",
        "partnerBuyParamsLiveData",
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
.field private final SUBSCRIPTIONTYPE_MUSIC:Ljava/lang/String;

.field private final TAG:Ljava/lang/String;

.field private currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

.field private isSubscriptionCancelled:Z

.field private isSubscriptionChanged:Z

.field private final partnerBuyParamsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/utils/K0;",
            ">;"
        }
    .end annotation
.end field

.field private final purchaseResultLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private showDetailsForSubscription:Ljava/lang/String;

.field private subscriptionDetailResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;

.field private final subscriptionPageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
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

.field private subscriptionResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;

.field private viewmodelUpdateNeeded:Z


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "app"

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
    const-string p1, "Subscriptions3ViewModel"

    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 14
    .line 15
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionPageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 19
    .line 20
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->purchaseResultLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    const-string p1, "Music"

    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->SUBSCRIPTIONTYPE_MUSIC:Ljava/lang/String;

    .line 30
    .line 31
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 32
    .line 33
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->partnerBuyParamsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 37
    .line 38
    return-void
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setCurrentlySelectedSubscription$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setShowDetailsForSubscription$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->showDetailsForSubscription:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setSubscriptionCancelled$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isSubscriptionCancelled:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setSubscriptionChanged$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isSubscriptionChanged:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setSubscriptionDetailResponse$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionDetailResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setSubscriptionResponse$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;

    .line 2
    .line 3
    return-void
.end method

.method private final displayCancellationButtonDetails(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;
    .locals 8

    .line 1
    new-instance v3, LK7/a;

    .line 2
    .line 3
    invoke-direct {v3}, LK7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_b

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isExpiredOrCancelledSubscription(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_b

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto/16 :goto_6

    .line 27
    .line 28
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getChannelInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v6, 0x0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->isChannelFundedSubscription()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v0, v6

    .line 43
    :goto_0
    if-eqz v0, :cond_4

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->getPartnerSpecificLink()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->getPartnerSpecificLink()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-nez p0, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->getProviderName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->getPartnerSpecificLink()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const v0, 0x7f1402fd

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    iput-object p0, v3, LK7/a;->b:Ljava/lang/String;

    .line 87
    .line 88
    return-object v3

    .line 89
    :cond_3
    :goto_1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 90
    .line 91
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->getProviderName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const v0, 0x7f1402fc

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    iput-object p0, v3, LK7/a;->b:Ljava/lang/String;

    .line 111
    .line 112
    return-object v3

    .line 113
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isServiceTypeMusic()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_b

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation()Z

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_6

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_5

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_5
    const-string v0, "Finance.Subscriptions.CancelSubscription"

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_6
    :goto_2
    const-string v0, "Finance.Subscriptions.CancelFreeTrial"

    .line 142
    .line 143
    :goto_3
    sget-object v1, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 144
    .line 145
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    invoke-static {}, Lcom/apple/android/music/utils/I0;->e()Lcom/apple/android/music/utils/StoreLoc;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    invoke-virtual {v1, v0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    goto :goto_4

    .line 159
    :cond_7
    move-object v0, v6

    .line 160
    :goto_4
    iput-object v0, v3, LK7/a;->a:Ljava/lang/String;

    .line 161
    .line 162
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 163
    .line 164
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_8

    .line 172
    .line 173
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_8

    .line 178
    .line 179
    const-string v0, "Finance.Subscriptions.HardCancelSubscriptionDetail"

    .line 180
    .line 181
    iput-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_8
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isSubscriptionCancelled:Z

    .line 185
    .line 186
    if-eqz v0, :cond_9

    .line 187
    .line 188
    const-string v0, "Finance.Subscriptions.States.HardCancels.Now"

    .line 189
    .line 190
    iput-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 191
    .line 192
    :cond_9
    :goto_5
    iget-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 193
    .line 194
    if-eqz v0, :cond_a

    .line 195
    .line 196
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 197
    .line 198
    .line 199
    move-result-object v7

    .line 200
    new-instance v0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;

    .line 201
    .line 202
    const/4 v5, 0x0

    .line 203
    move-object v1, p0

    .line 204
    move-object v4, p1

    .line 205
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;-><init>(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/jvm/internal/F;LK7/a;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;Lkotlin/coroutines/Continuation;)V

    .line 206
    .line 207
    .line 208
    const/4 p0, 0x3

    .line 209
    invoke-static {v7, v6, v6, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 210
    .line 211
    .line 212
    return-object v3

    .line 213
    :cond_a
    move-object v4, p1

    .line 214
    invoke-static {v4}, Lcom/apple/android/music/utils/O0;->c(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    if-eqz p0, :cond_b

    .line 219
    .line 220
    iput-object p0, v3, LK7/a;->b:Ljava/lang/String;

    .line 221
    .line 222
    :cond_b
    :goto_6
    return-object v3
.end method

.method private final displayMainSubscriptionDetails(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_17

    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, LK7/a;

    .line 13
    .line 14
    invoke-direct {v2}, LK7/a;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getChannelInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v4, 0x1

    .line 22
    const/4 v5, 0x0

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getChannelInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->isChannelFundedSubscription()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-ne v3, v4, :cond_0

    .line 34
    .line 35
    move v3, v4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v3, v5

    .line 38
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const-string v7, ")"

    .line 43
    .line 44
    const-string v8, " ("

    .line 45
    .line 46
    const-string v9, ""

    .line 47
    .line 48
    if-nez v6, :cond_1

    .line 49
    .line 50
    move-object v3, v0

    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isServiceTypeBundle()Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    const v3, 0x7f1401e2

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getDisplayName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-static {v3, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getShowFamilyName()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_3

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getFamilyName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    if-eqz v6, :cond_3

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getFamilyName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getPublicationName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    if-nez v6, :cond_3

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getFamilyName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    invoke-virtual {v10}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getDisplayName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getPeriod()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-static {v6, v4}, Lcom/apple/android/music/utils/I0;->c(Ljava/lang/String;Z)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    if-eqz v6, :cond_4

    .line 138
    .line 139
    invoke-static {v8, v6, v7}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    goto :goto_1

    .line 144
    :cond_4
    move-object v6, v9

    .line 145
    :goto_1
    if-eqz v3, :cond_5

    .line 146
    .line 147
    new-instance v3, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getDisplayName()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    goto :goto_2

    .line 168
    :cond_5
    new-instance v3, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    invoke-virtual {v10}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getDisplayName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v10

    .line 181
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    :goto_2
    iput-object v3, v2, LK7/a;->b:Ljava/lang/String;

    .line 192
    .line 193
    iget-object v3, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 194
    .line 195
    if-eqz v3, :cond_6

    .line 196
    .line 197
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isServiceTypeBundle()Z

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    goto :goto_3

    .line 202
    :cond_6
    move v3, v5

    .line 203
    :goto_3
    if-eqz v3, :cond_7

    .line 204
    .line 205
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-eqz v6, :cond_7

    .line 210
    .line 211
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 212
    .line 213
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getExpirationTimestamp()J

    .line 217
    .line 218
    .line 219
    move-result-wide v3

    .line 220
    const-wide/32 v5, 0x5265c00

    .line 221
    .line 222
    .line 223
    add-long/2addr v3, v5

    .line 224
    const/4 p0, 0x2

    .line 225
    invoke-static {p0}, Ljava/text/DateFormat;->getDateInstance(I)Ljava/text/DateFormat;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-virtual {p0, v3}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    const v3, 0x7f140209

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, v3, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    iput-object p0, v2, LK7/a;->e:Ljava/lang/String;

    .line 249
    .line 250
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getExpirationDateValue()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    const v3, 0x7f1401e1

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1, v3, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    goto/16 :goto_b

    .line 266
    .line 267
    :cond_7
    if-eqz v3, :cond_f

    .line 268
    .line 269
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    if-eqz p0, :cond_8

    .line 274
    .line 275
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getPeriod()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    goto :goto_4

    .line 280
    :cond_8
    move-object p0, v0

    .line 281
    :goto_4
    invoke-static {p0, v5}, Lcom/apple/android/music/utils/I0;->c(Ljava/lang/String;Z)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    if-nez p0, :cond_9

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_9
    invoke-static {v8, p0, v7}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    :goto_5
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    const v3, 0x7f14020a

    .line 297
    .line 298
    .line 299
    invoke-virtual {v1, v3, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    iput-object p0, v2, LK7/a;->d:Ljava/lang/String;

    .line 304
    .line 305
    new-instance p0, Ljava/util/HashMap;

    .line 306
    .line 307
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getExpirationDate()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    const-string v6, "date"

    .line 315
    .line 316
    if-eqz v3, :cond_a

    .line 317
    .line 318
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getExpirationDate()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    invoke-virtual {p0, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    goto :goto_6

    .line 326
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    if-eqz v3, :cond_b

    .line 331
    .line 332
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getExpirationDateFormattedInShortMonthDayYear()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    invoke-virtual {p0, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    :cond_b
    :goto_6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    if-nez v3, :cond_c

    .line 348
    .line 349
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    if-eqz v3, :cond_c

    .line 354
    .line 355
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    if-eqz v3, :cond_c

    .line 360
    .line 361
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getSalableAdamId()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 370
    .line 371
    .line 372
    move-result-object v6

    .line 373
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getSalableAdamId()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    if-eq v3, v6, :cond_c

    .line 378
    .line 379
    goto :goto_7

    .line 380
    :cond_c
    move v4, v5

    .line 381
    :goto_7
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled()Z

    .line 382
    .line 383
    .line 384
    move-result v3

    .line 385
    if-eqz v3, :cond_d

    .line 386
    .line 387
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    if-eqz v3, :cond_d

    .line 392
    .line 393
    const-string v3, "Finance.Subscriptions.RenewDate"

    .line 394
    .line 395
    invoke-static {v3, p0}, Lcom/apple/android/music/utils/I0;->f(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object p0

    .line 399
    goto :goto_b

    .line 400
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled()Z

    .line 401
    .line 402
    .line 403
    move-result v3

    .line 404
    if-eqz v3, :cond_e

    .line 405
    .line 406
    if-nez v4, :cond_e

    .line 407
    .line 408
    const-string v3, "Finance.Subscriptions.NextBillingDate"

    .line 409
    .line 410
    invoke-static {v3, p0}, Lcom/apple/android/music/utils/I0;->f(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    goto :goto_b

    .line 415
    :cond_e
    const-string v3, "Finance.Subscriptions.ExpiresDate"

    .line 416
    .line 417
    invoke-static {v3, p0}, Lcom/apple/android/music/utils/I0;->f(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object p0

    .line 421
    goto :goto_b

    .line 422
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 423
    .line 424
    .line 425
    move-result-object p0

    .line 426
    if-eqz p0, :cond_10

    .line 427
    .line 428
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getExpirationDateFormattedInShortMonthDayYear()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v3

    .line 432
    goto :goto_8

    .line 433
    :cond_10
    move-object v3, v0

    .line 434
    :goto_8
    if-eqz p0, :cond_14

    .line 435
    .line 436
    if-nez v3, :cond_11

    .line 437
    .line 438
    goto :goto_a

    .line 439
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getSalableAdamId()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object p0

    .line 443
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    if-eqz v4, :cond_12

    .line 448
    .line 449
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getSalableAdamId()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    goto :goto_9

    .line 454
    :cond_12
    move-object v4, v0

    .line 455
    :goto_9
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result p0

    .line 459
    if-eqz p0, :cond_13

    .line 460
    .line 461
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled()Z

    .line 462
    .line 463
    .line 464
    move-result p0

    .line 465
    if-eqz p0, :cond_13

    .line 466
    .line 467
    const p0, 0x7f140af6

    .line 468
    .line 469
    .line 470
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    invoke-virtual {v1, p0, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object p0

    .line 478
    goto :goto_b

    .line 479
    :cond_13
    const p0, 0x7f140af5

    .line 480
    .line 481
    .line 482
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    invoke-virtual {v1, p0, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object p0

    .line 490
    goto :goto_b

    .line 491
    :cond_14
    :goto_a
    move-object p0, v0

    .line 492
    :goto_b
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getChannelInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 493
    .line 494
    .line 495
    move-result-object p1

    .line 496
    if-eqz p1, :cond_15

    .line 497
    .line 498
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->isChannelFundedSubscription()Z

    .line 499
    .line 500
    .line 501
    move-result v3

    .line 502
    if-eqz v3, :cond_15

    .line 503
    .line 504
    move-object v0, p1

    .line 505
    :cond_15
    if-eqz v0, :cond_16

    .line 506
    .line 507
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->getProviderName()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object p0

    .line 511
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object p0

    .line 515
    const p1, 0x7f1402fb

    .line 516
    .line 517
    .line 518
    invoke-virtual {v1, p1, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object p0

    .line 522
    iput-object p0, v2, LK7/a;->f:Ljava/lang/String;

    .line 523
    .line 524
    return-object v2

    .line 525
    :cond_16
    iput-object p0, v2, LK7/a;->c:Ljava/lang/String;

    .line 526
    .line 527
    return-object v2

    .line 528
    :cond_17
    return-object v0
.end method

.method private final displaySubscriptionRenewalOptions(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Lkotlin/Pair;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ")",
            "Lkotlin/Pair<",
            "LK7/a;",
            "Ljava/util/List<",
            "LK7/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_13

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getRenewalOptions()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_13

    .line 9
    .line 10
    check-cast v1, Ljava/util/Collection;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    xor-int/2addr v1, v2

    .line 18
    if-ne v1, v2, :cond_13

    .line 19
    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Llb/b;->k()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    sget-object v4, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_TURKEY:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 34
    .line 35
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-static {v3, v4, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_1

    .line 45
    .line 46
    sget-object v4, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_SOUTHAFRICA:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 47
    .line 48
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-static {v3, v4, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_1

    .line 57
    .line 58
    sget-object v4, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_ISRAEL:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 59
    .line 60
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-static {v3, v4, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    move v3, v5

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    :goto_0
    move v3, v2

    .line 74
    :goto_1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    new-instance v6, LK7/a;

    .line 83
    .line 84
    invoke-direct {v6}, LK7/a;-><init>()V

    .line 85
    .line 86
    .line 87
    if-ne v3, v2, :cond_2

    .line 88
    .line 89
    const v3, 0x7f140158

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_2
    const v3, 0x7f140157

    .line 94
    .line 95
    .line 96
    :goto_2
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    const-string v7, "getString(...)"

    .line 101
    .line 102
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iput-object v3, v6, LK7/a;->a:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v6}, LK7/a;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getRenewalOptions()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    if-eqz v3, :cond_12

    .line 115
    .line 116
    check-cast v3, Ljava/lang/Iterable;

    .line 117
    .line 118
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    :cond_3
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_12

    .line 127
    .line 128
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    check-cast v7, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 133
    .line 134
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    new-instance v8, LK7/a;

    .line 138
    .line 139
    invoke-direct {v8}, LK7/a;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getAdamIdValue()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    iput-object v9, v8, LK7/a;->h:Ljava/lang/String;

    .line 147
    .line 148
    new-instance v9, Ljava/util/HashMap;

    .line 149
    .line 150
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPrice()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    const-string v11, "price"

    .line 158
    .line 159
    invoke-virtual {v9, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPeriod()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    invoke-static {v10, v2}, Lcom/apple/android/music/utils/I0;->c(Ljava/lang/String;Z)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    const-string v11, "period"

    .line 171
    .line 172
    invoke-virtual {v9, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    const-string v10, "trialPrice"

    .line 176
    .line 177
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getTrialPrice()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    invoke-virtual {v9, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPeriod()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    invoke-static {v10, v2}, Lcom/apple/android/music/utils/I0;->c(Ljava/lang/String;Z)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    const-string v11, "trialPeriod"

    .line 193
    .line 194
    invoke-virtual {v9, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getTrialPeriod()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v10

    .line 201
    if-eqz v10, :cond_8

    .line 202
    .line 203
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isFreeTrial()Z

    .line 204
    .line 205
    .line 206
    move-result v10

    .line 207
    if-eqz v10, :cond_4

    .line 208
    .line 209
    const-string v10, "Finance.Subscriptions.RenewalOption.period.FreeTrialOffer"

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_4
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getTrialOfferPeriod()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    if-eqz v10, :cond_6

    .line 217
    .line 218
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getTrialOfferPeriod()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v10

    .line 222
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getTrialPeriod()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    if-eq v10, v11, :cond_6

    .line 227
    .line 228
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isDiscounted()Z

    .line 229
    .line 230
    .line 231
    move-result v10

    .line 232
    if-eqz v10, :cond_5

    .line 233
    .line 234
    const-string v10, "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidDiscountedOffer"

    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_5
    const-string v10, "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidTrialOffer"

    .line 238
    .line 239
    :goto_4
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPeriod()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v11

    .line 243
    invoke-static {v11, v2}, Lcom/apple/android/music/utils/I0;->c(Ljava/lang/String;Z)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v11

    .line 247
    const-string v12, "trialPaymentPeriod"

    .line 248
    .line 249
    invoke-virtual {v9, v12, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_6
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isDiscounted()Z

    .line 254
    .line 255
    .line 256
    move-result v10

    .line 257
    if-eqz v10, :cond_7

    .line 258
    .line 259
    const-string v10, "Finance.Subscriptions.RenewalOption.period.DiscountedOffer"

    .line 260
    .line 261
    goto :goto_5

    .line 262
    :cond_7
    const-string v10, "Finance.Subscriptions.RenewalOption.period.PaidTrialOffer"

    .line 263
    .line 264
    :goto_5
    invoke-static {v10, v9}, Lcom/apple/android/music/utils/I0;->f(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v9

    .line 268
    goto :goto_6

    .line 269
    :cond_8
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPeriod()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v9

    .line 273
    invoke-static {v9, v2}, Lcom/apple/android/music/utils/I0;->c(Ljava/lang/String;Z)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v9

    .line 277
    :goto_6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isServiceTypeAppleCare()Z

    .line 278
    .line 279
    .line 280
    move-result v10

    .line 281
    const-string v11, ""

    .line 282
    .line 283
    if-eqz v10, :cond_9

    .line 284
    .line 285
    goto :goto_8

    .line 286
    :cond_9
    new-instance v10, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getDisplayName()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v12

    .line 295
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    if-nez v9, :cond_a

    .line 299
    .line 300
    move-object v9, v11

    .line 301
    goto :goto_7

    .line 302
    :cond_a
    const-string v12, " ("

    .line 303
    .line 304
    const-string v13, ")"

    .line 305
    .line 306
    invoke-static {v12, v9, v13}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v9

    .line 310
    :goto_7
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v9

    .line 317
    :goto_8
    iput-object v9, v8, LK7/a;->a:Ljava/lang/String;

    .line 318
    .line 319
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled()Z

    .line 320
    .line 321
    .line 322
    move-result v9

    .line 323
    if-eqz v9, :cond_10

    .line 324
    .line 325
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isServiceTypeBundle()Z

    .line 326
    .line 327
    .line 328
    move-result v9

    .line 329
    if-eqz v9, :cond_b

    .line 330
    .line 331
    const v9, 0x7f14020b

    .line 332
    .line 333
    .line 334
    invoke-virtual {v4, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v9

    .line 338
    iput-object v9, v8, LK7/a;->b:Ljava/lang/String;

    .line 339
    .line 340
    goto :goto_c

    .line 341
    :cond_b
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isSalableSelected()Z

    .line 342
    .line 343
    .line 344
    move-result v9

    .line 345
    if-eqz v9, :cond_e

    .line 346
    .line 347
    new-instance v9, Ljava/util/HashMap;

    .line 348
    .line 349
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getExpirationDateValue()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v10

    .line 356
    const-string v11, "date"

    .line 357
    .line 358
    invoke-virtual {v9, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 362
    .line 363
    .line 364
    move-result-object v10

    .line 365
    if-eqz v10, :cond_d

    .line 366
    .line 367
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 368
    .line 369
    .line 370
    move-result-object v10

    .line 371
    if-nez v10, :cond_c

    .line 372
    .line 373
    goto :goto_9

    .line 374
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 375
    .line 376
    .line 377
    move-result-object v10

    .line 378
    invoke-virtual {v10}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getSalableAdamId()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v10

    .line 382
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getAdamIdValue()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v11

    .line 386
    invoke-virtual {v10, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 387
    .line 388
    .line 389
    move-result v10

    .line 390
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 391
    .line 392
    .line 393
    move-result-object v11

    .line 394
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getSalableAdamId()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v11

    .line 398
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 399
    .line 400
    .line 401
    move-result-object v12

    .line 402
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getSalableAdamId()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v12

    .line 406
    invoke-virtual {v11, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 407
    .line 408
    .line 409
    move-result v11

    .line 410
    if-eqz v10, :cond_d

    .line 411
    .line 412
    if-nez v11, :cond_d

    .line 413
    .line 414
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 415
    .line 416
    .line 417
    move-result v10

    .line 418
    if-eqz v10, :cond_d

    .line 419
    .line 420
    const-string v10, "Finance.Subscriptions.Begins"

    .line 421
    .line 422
    goto :goto_a

    .line 423
    :cond_d
    :goto_9
    const-string v10, "Finance.Subscriptions.RenewDate"

    .line 424
    .line 425
    :goto_a
    invoke-static {v10, v9}, Lcom/apple/android/music/utils/I0;->f(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v9

    .line 429
    goto :goto_b

    .line 430
    :cond_e
    move-object v9, v0

    .line 431
    :goto_b
    iput-object v9, v8, LK7/a;->b:Ljava/lang/String;

    .line 432
    .line 433
    :goto_c
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isStudent()Z

    .line 434
    .line 435
    .line 436
    move-result v9

    .line 437
    if-eqz v9, :cond_f

    .line 438
    .line 439
    const v9, 0x7f140163

    .line 440
    .line 441
    .line 442
    invoke-virtual {v4, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v9

    .line 446
    iput-object v9, v8, LK7/a;->b:Ljava/lang/String;

    .line 447
    .line 448
    :cond_f
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPrice()Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v9

    .line 452
    iput-object v9, v8, LK7/a;->e:Ljava/lang/String;

    .line 453
    .line 454
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isSalableSelected()Z

    .line 455
    .line 456
    .line 457
    move-result v9

    .line 458
    if-eqz v9, :cond_11

    .line 459
    .line 460
    iput-boolean v2, v8, LK7/a;->g:Z

    .line 461
    .line 462
    goto :goto_d

    .line 463
    :cond_10
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPrice()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v9

    .line 467
    iput-object v9, v8, LK7/a;->e:Ljava/lang/String;

    .line 468
    .line 469
    iput-object v11, v8, LK7/a;->b:Ljava/lang/String;

    .line 470
    .line 471
    iput-boolean v5, v8, LK7/a;->g:Z

    .line 472
    .line 473
    :cond_11
    :goto_d
    invoke-direct {p0, v7}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isYearlySub(Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;)Z

    .line 474
    .line 475
    .line 476
    move-result v7

    .line 477
    if-nez v7, :cond_3

    .line 478
    .line 479
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    goto/16 :goto_3

    .line 483
    .line 484
    :cond_12
    new-instance p0, Lkotlin/Pair;

    .line 485
    .line 486
    invoke-direct {p0, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    return-object p0

    .line 490
    :cond_13
    return-object v0
.end method

.method private final isExpiredOrCancelledSubscription(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getInGracePeriod()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-ne p0, v1, :cond_0

    .line 14
    .line 15
    move p0, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p0, v0

    .line 18
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getStatus()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    sget-object v3, Lcom/apple/android/music/utils/O0$b;->EXPIRED:Lcom/apple/android/music/utils/O0$b;

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/apple/android/music/utils/O0$b;->a()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {v2, v3, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    return v1

    .line 37
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getStatus()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object v2, Lcom/apple/android/music/utils/O0$b;->CANCELLED:Lcom/apple/android/music/utils/O0$b;

    .line 42
    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/utils/O0$b;->a()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {p0, v2, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-nez p0, :cond_2

    .line 58
    .line 59
    return v1

    .line 60
    :cond_2
    return v0
.end method

.method private final isYearlySub(Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPeriod()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/utils/O0;->b(Ljava/lang/String;)Lcom/apple/android/music/utils/O0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getPeriod()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-wide p0, p0, Lcom/apple/android/music/utils/O0$a;->a:J

    .line 13
    .line 14
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    cmp-long p0, p0, v0

    .line 17
    .line 18
    if-lez p0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private final updateSubscription(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getRenewalOptions()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    check-cast v0, Ljava/lang/Iterable;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v3, v2

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_2

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getAdamIdValue()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-static {v5, p1, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    move-object v3, v4

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object v3, v2

    .line 45
    :cond_2
    if-eqz v3, :cond_b

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isSalableSelected()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isSalableSelected()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_b

    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 63
    .line 64
    if-eqz p1, :cond_b

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_b

    .line 71
    .line 72
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;

    .line 73
    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;->getUserInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    move-object p1, v2

    .line 82
    :goto_1
    if-eqz p1, :cond_6

    .line 83
    .line 84
    iget-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;

    .line 85
    .line 86
    if-eqz p1, :cond_5

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;->getUserInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_2

    .line 93
    :cond_5
    move-object p1, v2

    .line 94
    :goto_2
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_8

    .line 102
    .line 103
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;

    .line 104
    .line 105
    if-eqz p1, :cond_7

    .line 106
    .line 107
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;->getUserInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    goto :goto_3

    .line 112
    :cond_7
    move-object p1, v2

    .line 113
    :goto_3
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_9

    .line 121
    .line 122
    :cond_8
    const/4 v1, 0x1

    .line 123
    :cond_9
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getIsStudent()Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_a

    .line 128
    .line 129
    if-nez v1, :cond_a

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStudentVerificationTokens()Landroid/net/Uri;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-nez p1, :cond_a

    .line 136
    .line 137
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionPageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 138
    .line 139
    new-instance p1, Lkotlin/Pair;

    .line 140
    .line 141
    const/4 v0, 0x3

    .line 142
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-direct {p1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_a
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getAdamIdValue()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->purchaseSubscription(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    :cond_b
    return-void
.end method


# virtual methods
.method public clearDetailsFragmentParams()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->showDetailsForSubscription:Ljava/lang/String;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionDetailResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;

    .line 7
    .line 8
    return-void
.end method

.method public getCancelSubUIDetails()LK7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->displayCancellationButtonDetails(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getChosenOfferId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getRenewalOptions()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isSalableSelected()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getAdamIdValue()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method public getCurrentSubscriptionUIDetails()LK7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->displayMainSubscriptionDetails(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->purchaseResultLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOffersUIDetails()Lkotlin/Pair;
    .locals 1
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
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->displaySubscriptionRenewalOptions(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Lkotlin/Pair;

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
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionPageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPageResultIntent()Landroid/content/Intent;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isSubscriptionChanged:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isSubscriptionCancelled:Z

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_1
    :goto_0
    new-instance p0, Landroid/content/Intent;

    .line 13
    .line 14
    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    .line 15
    .line 16
    .line 17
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->partnerBuyParamsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->purchaseResultLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSUBSCRIPTIONTYPE_MUSIC()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->SUBSCRIPTIONTYPE_MUSIC:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStudentOfferId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getRenewalOptions()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isStudent()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getAdamIdValue()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method public isCancellationButtonVisible()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isServiceTypeMusic()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->isExpiredOrCancelledSubscription(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_1
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method public loadSubscriptionData()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->viewmodelUpdateNeeded:Z

    .line 3
    .line 4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;-><init>(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public loadSubscriptionDetails(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "subscriptionId"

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
    new-instance v1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onCancelSubClicked(Landroid/app/Activity;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getSubscriptionId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$d;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$d;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x3

    .line 27
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "offerId"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->updateSubscription(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public parseArguments(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "show_subscription_detail"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->showDetailsForSubscription:Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public purchaseSubscription(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionPageAction:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 16
    .line 17
    new-instance v2, Lkotlin/Pair;

    .line 18
    .line 19
    const/16 v3, 0x67

    .line 20
    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-string v0, "adamId_to_buy"

    .line 39
    .line 40
    invoke-static {v0, p1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->viewmodelUpdateNeeded:Z

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->partnerBuyParamsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/utils/K0;

    .line 50
    .line 51
    const-string v1, "goslo"

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, v0, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->currentlySelectedSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getRenewalOptions()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    check-cast v0, Ljava/lang/Iterable;

    .line 73
    .line 74
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    move-object v1, v4

    .line 79
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 90
    .line 91
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getAdamIdValue()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    const/4 v5, 0x0

    .line 96
    invoke-static {v3, p1, v5}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_1

    .line 101
    .line 102
    move-object v1, v2

    .line 103
    goto :goto_0

    .line 104
    :cond_2
    move-object v1, v4

    .line 105
    :cond_3
    if-eqz v1, :cond_4

    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getBuyParams()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    goto :goto_1

    .line 112
    :cond_4
    move-object p1, v4

    .line 113
    :goto_1
    if-nez p1, :cond_5

    .line 114
    .line 115
    iget-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->purchaseResultLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 116
    .line 117
    const/16 v0, 0x70

    .line 118
    .line 119
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v1, :cond_6

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->getBuyParams()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-eqz p1, :cond_6

    .line 133
    .line 134
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    new-instance v1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;

    .line 139
    .line 140
    invoke-direct {v1, p1, p0, v4}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V

    .line 141
    .line 142
    .line 143
    const/4 p0, 0x3

    .line 144
    invoke-static {v0, v4, v4, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 145
    .line 146
    .line 147
    :cond_6
    return-void
.end method

.method public showDetailsForSubscription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->showDetailsForSubscription:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public showRenewalOptions()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public subscriptionsList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->subscriptionResponse:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;->getActive()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public swapOutViewModel()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->viewmodelUpdateNeeded:Z

    .line 2
    .line 3
    return p0
.end method
