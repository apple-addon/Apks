.class public abstract Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\'\u0018\u0000 T2\u00020\u0001:\u0001UB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J#\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000f0\u0013\u0018\u00010\u0012H&\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0018H&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u0017\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008 \u0010\u0011J\u000f\u0010!\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008!\u0010\u000bJ\u000f\u0010\"\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\"\u0010\u000bJ\u0019\u0010#\u001a\u00020\u000c2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&\u00a2\u0006\u0004\u0008#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0018H&\u00a2\u0006\u0004\u0008%\u0010\u001dJ\u0011\u0010\'\u001a\u0004\u0018\u00010&H&\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H&\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008-\u0010\u000bJ\u0017\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H&\u00a2\u0006\u0004\u00080\u00101J%\u00103\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u0001020\u0012\u0018\u00010)H\u0016\u00a2\u0006\u0004\u00083\u0010,J\u0017\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u00085\u00106J\u0017\u00108\u001a\u00020\u000c2\u0006\u00107\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u00088\u0010$J\u0019\u0010:\u001a\u00020\u000c2\u0008\u00109\u001a\u0004\u0018\u000102H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008<\u0010\u001dJ\u000f\u0010=\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008=\u0010\u000eJ\u000f\u0010>\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008>\u0010\u000eR\u001a\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\"\u0010A\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010\u000b\"\u0004\u0008D\u0010ER$\u0010G\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010LR\u001d\u0010M\u001a\u0008\u0012\u0004\u0012\u00020\u00070.8\u0006\u00a2\u0006\u000c\n\u0004\u0008M\u0010N\u001a\u0004\u0008O\u00101R\u001d\u0010P\u001a\u0008\u0012\u0004\u0012\u00020\u00070.8\u0006\u00a2\u0006\u000c\n\u0004\u0008P\u0010N\u001a\u0004\u0008Q\u00101R)\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020*0\u00120.8\u0006\u00a2\u0006\u000c\n\u0004\u0008R\u0010N\u001a\u0004\u0008S\u00101\u00a8\u0006V"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "app",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroidx/lifecycle/H;",
        "",
        "getIsReadyLiveData",
        "()Landroidx/lifecycle/H;",
        "isReady",
        "()Z",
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
        "Landroid/content/Intent;",
        "getPageResultIntent",
        "()Landroid/content/Intent;",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "getFusePurchaseResultLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "swapOutViewModel",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Lcom/apple/android/music/utils/K0;",
        "getPartnerBuyParamsLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Landroid/os/Bundle;",
        "getPageAction",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
        "subscriptionsList",
        "()Ljava/util/List;",
        "subscriptionId",
        "loadSubscriptionDetails",
        "bundle",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "showDetailsForSubscription",
        "clearDetailsFragmentParams",
        "restartService",
        "isServiceReadyLiveData",
        "Landroidx/lifecycle/H;",
        "purchaseSubscriptionInProgress",
        "Z",
        "getPurchaseSubscriptionInProgress",
        "setPurchaseSubscriptionInProgress",
        "(Z)V",
        "Landroid/net/Uri;",
        "studentVerificationTokens",
        "Landroid/net/Uri;",
        "getStudentVerificationTokens",
        "()Landroid/net/Uri;",
        "setStudentVerificationTokens",
        "(Landroid/net/Uri;)V",
        "subscriptionsLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getSubscriptionsLiveData",
        "subscriptionDetailLiveData",
        "getSubscriptionDetailLiveData",
        "startIntentLiveData",
        "getStartIntentLiveData",
        "Companion",
        "a",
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

.field public static final Companion:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM$a;

.field public static final PURCHASE_CANCELLED:I = 0x6f

.field public static final PURCHASE_ERROR:I = 0x70

.field public static final PURCHASE_REINITIATED:I = 0x71

.field public static final PURCHASE_SUCCESS:I = 0x6e

.field public static final SUBSCRIPTION_CANCELLED:I = 0x72

.field public static final SUBSCRIPTION_CANCEL_ERROR:I = 0x73

.field private static final TAG:Ljava/lang/String; = "ManageSubscriptionsBaseVM"


# instance fields
.field private final isServiceReadyLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private purchaseSubscriptionInProgress:Z

.field private final startIntentLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lkotlin/Pair<",
            "Landroid/content/Intent;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private studentVerificationTokens:Landroid/net/Uri;

.field private final subscriptionDetailLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final subscriptionsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->Companion:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM$a;

    .line 7
    .line 8
    return-void
.end method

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
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isServiceReadyLiveData:Landroidx/lifecycle/H;

    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 17
    .line 18
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->subscriptionsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 22
    .line 23
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 24
    .line 25
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->subscriptionDetailLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->startIntentLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public clearDetailsFragmentParams()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract getCancelSubUIDetails()LK7/a;
.end method

.method public abstract getChosenOfferId()Ljava/lang/String;
.end method

.method public abstract getCurrentSubscriptionUIDetails()LK7/a;
.end method

.method public abstract getFusePurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public getIsReadyLiveData()Landroidx/lifecycle/H;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isServiceReadyLiveData:Landroidx/lifecycle/H;

    .line 4
    .line 5
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isServiceReadyLiveData:Landroidx/lifecycle/H;

    .line 14
    .line 15
    return-object p0
.end method

.method public abstract getOffersUIDetails()Lkotlin/Pair;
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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract getPageResultIntent()Landroid/content/Intent;
.end method

.method public abstract getPartnerBuyParamsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/utils/K0;",
            ">;"
        }
    .end annotation
.end method

.method public final getPurchaseSubscriptionInProgress()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->purchaseSubscriptionInProgress:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getStartIntentLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lkotlin/Pair<",
            "Landroid/content/Intent;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->startIntentLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getStudentOfferId()Ljava/lang/String;
.end method

.method public final getStudentVerificationTokens()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->studentVerificationTokens:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubscriptionDetailLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->subscriptionDetailLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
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
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->subscriptionsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract isCancellationButtonVisible()Z
.end method

.method public isReady()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public abstract loadSubscriptionData()V
.end method

.method public loadSubscriptionDetails(Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "subscriptionId"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract onCancelSubClicked(Landroid/app/Activity;)V
.end method

.method public abstract onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V
.end method

.method public parseArguments(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract purchaseSubscription(Ljava/lang/String;)V
.end method

.method public restartService()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setPurchaseSubscriptionInProgress(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->purchaseSubscriptionInProgress:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setStudentVerificationTokens(Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->studentVerificationTokens:Landroid/net/Uri;

    .line 2
    .line 3
    return-void
.end method

.method public showDetailsForSubscription()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract showRenewalOptions()Z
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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract swapOutViewModel()Z
.end method
