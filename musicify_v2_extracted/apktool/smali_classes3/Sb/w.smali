.class public final synthetic LSb/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LSb/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LSb/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LSb/w;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    instance-of p0, p1, LM0/x;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    move-object p0, p1

    .line 13
    check-cast p0, LM0/x;

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    invoke-virtual {p0, v1}, LM0/x;->j(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    check-cast v0, LF/L;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    check-cast p1, Lm1/y0$a;

    .line 28
    .line 29
    check-cast v0, Lm1/y0;

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    invoke-static {p1, v0, p0, p0}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    check-cast v0, Lmc/s;

    .line 45
    .line 46
    invoke-virtual {v0}, Lmc/s;->i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1, p0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setUseDeviceTheme(Z)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 57
    .line 58
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 59
    .line 60
    const-string p0, "offerId"

    .line 61
    .line 62
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 66
    .line 67
    iget-object p0, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 68
    .line 69
    if-nez p0, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isReady()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const-string v1, "requireActivity(...)"

    .line 83
    .line 84
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getIsReadyLiveData()Landroidx/lifecycle/H;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$onOfferClicked$1$1;

    .line 100
    .line 101
    invoke-direct {v3, v1, p0, v0, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$onOfferClicked$1$1;-><init>(Landroidx/lifecycle/H;Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->restartService()V

    .line 108
    .line 109
    .line 110
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_3
    check-cast v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 114
    .line 115
    check-cast p1, Landroid/view/MenuItem;

    .line 116
    .line 117
    invoke-static {v0, p1}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->v1(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Landroid/view/MenuItem;)Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :pswitch_4
    check-cast p1, Landroid/view/View;

    .line 127
    .line 128
    sget-object p0, Lcom/apple/android/music/common/views/CustomTextView;->T:Lcom/apple/android/music/common/views/CustomTextView$c;

    .line 129
    .line 130
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/CustomTextView;->i()V

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_5
    check-cast p1, LO1/l;

    .line 139
    .line 140
    iget-wide p0, p1, LO1/l;->a:J

    .line 141
    .line 142
    const-wide v1, 0xffffffffL

    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    and-long/2addr p0, v1

    .line 148
    long-to-int p0, p0

    .line 149
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    check-cast v0, Loi/l;

    .line 154
    .line 155
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    return-object p0

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
