.class public final Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"

# interfaces
.implements LM9/m;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;",
        "Lcom/apple/android/music/common/activity/BaseActivity;",
        "LM9/m;",
        "<init>",
        "()V",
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
.field public static final synthetic U0:I


# instance fields
.field public S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

.field public T0:Lcom/apple/android/music/common/views/Loader;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final Y0(Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance v2, LS/g0;

    .line 16
    .line 17
    const/4 v3, 0x3

    .line 18
    invoke-direct {v2, p0, v3}, LS/g0;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;

    .line 22
    .line 23
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p0, v3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPageAction()Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    new-instance v2, LU5/G;

    .line 40
    .line 41
    const/4 v3, 0x7

    .line 42
    invoke-direct {v2, p0, v3}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;

    .line 46
    .line 47
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p0, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 54
    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getFusePurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    new-instance v2, LU5/H;

    .line 64
    .line 65
    const/4 v3, 0x3

    .line 66
    invoke-direct {v2, p0, v3}, LU5/H;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    new-instance v3, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;

    .line 70
    .line 71
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, p0, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPartnerBuyParamsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    goto :goto_0

    .line 87
    :cond_3
    move-object v1, v2

    .line 88
    :goto_0
    if-eqz v1, :cond_4

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 91
    .line 92
    if-eqz v1, :cond_4

    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPartnerBuyParamsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_4

    .line 99
    .line 100
    new-instance v3, Lb9/m;

    .line 101
    .line 102
    const/4 v4, 0x5

    .line 103
    invoke-direct {v3, p0, v4}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 104
    .line 105
    .line 106
    new-instance v4, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;

    .line 107
    .line 108
    invoke-direct {v4, v3}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, p0, v4}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    const v1, 0x7f0a0747

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    new-instance v3, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 122
    .line 123
    invoke-direct {v3}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {v4}, Landroidx/fragment/app/G;->Q()Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-nez v4, :cond_5

    .line 135
    .line 136
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    new-instance v4, Landroidx/fragment/app/a;

    .line 147
    .line 148
    invoke-direct {v4, p0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    const/4 v1, 0x1

    .line 156
    invoke-virtual {v4, p0, v3, v2, v1}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4, v0}, Landroidx/fragment/app/a;->h(Z)I

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_5
    invoke-virtual {v3}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    return-void
.end method


# virtual methods
.method public final Z0()V
    .locals 2

    .line 1
    invoke-static {p0}, LMa/a$a;->a(Landroidx/fragment/app/t;)Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 18
    .line 19
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final c0()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->T0:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e0()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/fragment/app/G;->H()I

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/G;->H()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v2, 0x1

    .line 29
    if-le v0, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/G;->T()V

    .line 36
    .line 37
    .line 38
    return v2

    .line 39
    :cond_1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->e0()Z

    .line 40
    .line 41
    .line 42
    return v1
.end method

.method public final h0(LI7/b;)V
    .locals 2
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPageResultIntent()Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    :goto_0
    const/4 v0, -0x1

    .line 26
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->swapOutViewModel()Z

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->swapOutViewModel()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v1, 0x1

    .line 58
    if-ne v0, v1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->Z0()V

    .line 61
    .line 62
    .line 63
    :cond_3
    invoke-virtual {p1}, LI7/b;->b()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 70
    .line 71
    if-eqz p0, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 74
    .line 75
    .line 76
    :cond_4
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "intent_key_is_top_level_activity"

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 12
    .line 13
    .line 14
    const p1, 0x7f0d0023

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lk/d;->setContentView(I)V

    .line 18
    .line 19
    .line 20
    const p1, 0x7f0a0937

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->v0()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lk/d;->P()Lk/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lk/a;->o(Z)V

    .line 43
    .line 44
    .line 45
    :cond_0
    const v0, 0x7f0a00a3

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.common.views.Loader"

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast v0, Lcom/apple/android/music/common/views/Loader;

    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->T0:Lcom/apple/android/music/common/views/Loader;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 62
    .line 63
    .line 64
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-instance v0, Lcom/apple/android/music/settings/activity/a;

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings/activity/a;-><init>(Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;Lkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    const/4 v2, 0x3

    .line 75
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->S()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->X()V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final onDestroy()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->Y()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 2

    .line 1
    const-string v0, "intent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    const-string v0, "url"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_4

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_4

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->setStudentVerificationTokens(Landroid/net/Uri;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStudentVerificationTokens()Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/net/Uri;->getQuery()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move-object p1, v0

    .line 64
    :goto_0
    if-eqz p1, :cond_4

    .line 65
    .line 66
    iget-object p1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 67
    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStudentOfferId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :cond_3
    if-eqz v0, :cond_4

    .line 75
    .line 76
    iget-object p1, p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 77
    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStudentOfferId()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_1
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x102002c

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Activity;->isTaskRoot()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->e0()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getCallingActivity()Landroid/content/ComponentName;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    const/4 p1, -0x1

    .line 34
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setResult(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 38
    .line 39
    .line 40
    :cond_1
    const/4 p0, 0x1

    .line 41
    return p0

    .line 42
    :cond_2
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0
.end method

.method public final w0()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
