.class public final synthetic LX8/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LX8/X;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LX8/X;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, LX8/X;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, LX8/X;->b:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget v0, p0, LX8/X;->b:I

    .line 2
    .line 3
    iget-object v1, p0, LX8/X;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LX8/X;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LX8/X;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 13
    .line 14
    iget-object p0, v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->b:Ljava/lang/String;

    .line 15
    .line 16
    check-cast v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;

    .line 17
    .line 18
    iget-object p0, v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;->d:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getSubscriptionId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    new-instance p0, Landroid/content/Intent;

    .line 30
    .line 31
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-class v3, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 36
    .line 37
    invoke-direct {p0, p1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v1, v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;->d:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getSubscriptionId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "show_subscription_detail"

    .line 58
    .line 59
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    iget-object p1, v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 66
    .line 67
    if-eqz p1, :cond_0

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStartIntentLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_0

    .line 74
    .line 75
    new-instance v0, Lkotlin/Pair;

    .line 76
    .line 77
    const/16 v1, 0x20

    .line 78
    .line 79
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-direct {v0, p0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_0
    return-void

    .line 90
    :pswitch_0
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    check-cast v1, Lcom/apple/android/music/common/t0;

    .line 102
    .line 103
    const/4 p0, 0x0

    .line 104
    invoke-virtual {v1, v2, p1, v0, p0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
