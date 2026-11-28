.class public final Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1",
        "Landroidx/lifecycle/K;",
        "",
        "value",
        "",
        "onChanged",
        "(Z)V",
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


# instance fields
.field final synthetic $isReadyLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $manageSubscriptions:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;->$isReadyLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;->$manageSubscriptions:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;->onChanged(Z)V

    return-void
.end method

.method public onChanged(Z)V
    .locals 0

    if-nez p1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;->$isReadyLiveData:Landroidx/lifecycle/H;

    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;->$manageSubscriptions:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    return-void
.end method
