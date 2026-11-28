.class public final synthetic Lcom/apple/android/music/settings/fragment/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Lkotlin/Pair;

.field public final synthetic b:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;


# direct methods
.method public synthetic constructor <init>(Lkotlin/Pair;Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/a;->a:Lkotlin/Pair;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/a;->b:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/a;->a:Lkotlin/Pair;

    .line 2
    .line 3
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, LK7/a;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/a;->b:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 16
    .line 17
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->b:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p1, LK7/a;->h:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isReady()Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    const/4 p3, 0x1

    .line 32
    if-ne p2, p3, :cond_0

    .line 33
    .line 34
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 35
    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string p3, "requireActivity(...)"

    .line 43
    .line 44
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p0, p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 52
    .line 53
    if-eqz p2, :cond_1

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getIsReadyLiveData()Landroidx/lifecycle/H;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-eqz p2, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    new-instance p4, Lcom/apple/android/music/common/e0;

    .line 66
    .line 67
    const/4 p5, 0x3

    .line 68
    invoke-direct {p4, p0, p5, p1}, Lcom/apple/android/music/common/e0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    new-instance p1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;

    .line 72
    .line 73
    invoke-direct {p1, p4}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, p3, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 80
    .line 81
    if-eqz p0, :cond_2

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->restartService()V

    .line 84
    .line 85
    .line 86
    :cond_2
    return-void
.end method
