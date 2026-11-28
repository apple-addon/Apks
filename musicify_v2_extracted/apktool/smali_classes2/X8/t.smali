.class public final synthetic LX8/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LX8/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX8/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LX8/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LX8/t;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lz9/h$a;

    .line 11
    .line 12
    invoke-virtual {v2}, LSh/a;->dispose()V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_0
    check-cast v2, Lvc/h;

    .line 19
    .line 20
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/G;->Q()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    new-instance p0, Lmc/J;

    .line 32
    .line 33
    invoke-direct {p0}, Lmc/J;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-instance v4, Landroid/os/Bundle;

    .line 41
    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    invoke-direct {v4, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    new-instance v4, Landroidx/fragment/app/a;

    .line 62
    .line 63
    invoke-direct {v4, v3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v2}, Landroidx/fragment/app/a;->l(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 67
    .line 68
    .line 69
    const v3, 0x7f0a00e1

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v3, p0, v0, v1}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {v4, p0}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/4 p0, 0x0

    .line 83
    invoke-virtual {v4, p0}, Landroidx/fragment/app/a;->h(Z)I

    .line 84
    .line 85
    .line 86
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_1
    sget p0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 90
    .line 91
    sget-object p0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 92
    .line 93
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 94
    .line 95
    invoke-static {v2, v0, p0, v1}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->h1(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 96
    .line 97
    .line 98
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 102
    .line 103
    invoke-static {}, Lja/a1;->e()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-eqz p0, :cond_2

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->getHasFamily()Z

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-ne p0, v1, :cond_2

    .line 114
    .line 115
    const p0, 0x7f0a03cc

    .line 116
    .line 117
    .line 118
    :goto_2
    move v4, p0

    .line 119
    goto :goto_3

    .line 120
    :cond_2
    const p0, 0x7f0a03d1

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :goto_3
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 125
    .line 126
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    iget-object v6, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 131
    .line 132
    const/4 v7, 0x0

    .line 133
    const/4 v5, 0x0

    .line 134
    const/16 v8, 0xa

    .line 135
    .line 136
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;

    .line 143
    .line 144
    invoke-static {v2}, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;->s1(Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;)Landroidx/lifecycle/e0$c;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :pswitch_4
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 150
    .line 151
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 152
    .line 153
    const v0, 0x7f0a083b

    .line 154
    .line 155
    .line 156
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 157
    .line 158
    .line 159
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 160
    .line 161
    invoke-virtual {v2, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 162
    .line 163
    .line 164
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0

    .line 167
    :pswitch_5
    check-cast v2, Lp0/Z;

    .line 168
    .line 169
    invoke-interface {v2}, Lp0/Z;->a()J

    .line 170
    .line 171
    .line 172
    move-result-wide v0

    .line 173
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    return-object p0

    .line 178
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 179
    .line 180
    invoke-static {v2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->a(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
