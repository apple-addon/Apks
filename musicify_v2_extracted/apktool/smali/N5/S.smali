.class public final synthetic LN5/S;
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
    iput p2, p0, LN5/S;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/S;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LN5/S;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LN5/S;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    check-cast v2, Lz0/t0;

    .line 13
    .line 14
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    check-cast v2, Landroid/net/Uri;

    .line 21
    .line 22
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->c(Landroid/net/Uri;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :pswitch_1
    check-cast v2, Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;

    .line 28
    .line 29
    invoke-static {v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorViewKt;->a(Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;)Lkotlin/Unit;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_2
    check-cast v2, Loi/a;

    .line 35
    .line 36
    invoke-static {v2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->c(Loi/a;)Lkotlin/Unit;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;

    .line 42
    .line 43
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v3, "android.permission.READ_CONTACTS"

    .line 48
    .line 49
    invoke-static {p0, v3}, Ll2/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_0

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0, v0, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updateUserPrivacyPreference(ZZ)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object p0, v2, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->f:Lh/c;

    .line 64
    .line 65
    invoke-virtual {p0, v3, v1}, Lh/c;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 72
    .line 73
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 74
    .line 75
    iget-object p0, v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->c:Lz0/C0;

    .line 76
    .line 77
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast p0, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_1

    .line 88
    .line 89
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 90
    .line 91
    const/4 v0, 0x4

    .line 92
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/g;-><init>(Ljava/lang/Object;I)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$g;

    .line 96
    .line 97
    const/4 v3, 0x2

    .line 98
    invoke-direct {v0, v3, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 99
    .line 100
    .line 101
    const v1, 0x7f14039e

    .line 102
    .line 103
    .line 104
    const v3, 0x7f14039d

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v1, v3, p0, v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->w1(IILoi/l;Loi/p;)V

    .line 108
    .line 109
    .line 110
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_5
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 114
    .line 115
    new-instance v3, Lcom/apple/android/music/navigation/deeplink/b;

    .line 116
    .line 117
    sget-object v6, Lcom/apple/android/music/common/z;->HOME:Lcom/apple/android/music/common/z;

    .line 118
    .line 119
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 120
    .line 121
    const/4 v5, 0x0

    .line 122
    const/4 v8, 0x0

    .line 123
    const v4, 0x7f0a0096

    .line 124
    .line 125
    .line 126
    iget-object v7, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 127
    .line 128
    const/16 v9, 0x12

    .line 129
    .line 130
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 131
    .line 132
    .line 133
    sget-object p0, LM9/p;->f:LPj/c;

    .line 134
    .line 135
    invoke-interface {p0, v3}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    const v0, 0x7f0a0087

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v0, v1, v1, v1}, LO4/w;->e(ILandroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 146
    .line 147
    .line 148
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
    .line 150
    return-object p0

    .line 151
    :pswitch_6
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 152
    .line 153
    const v0, 0x7f0a0081

    .line 154
    .line 155
    .line 156
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 157
    .line 158
    .line 159
    check-cast v2, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 160
    .line 161
    invoke-virtual {v2, p0}, Lcom/apple/android/music/profiles/CuratorLabelFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 162
    .line 163
    .line 164
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0

    .line 167
    :pswitch_7
    check-cast v2, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 168
    .line 169
    invoke-static {v2}, Lcom/apple/android/music/listennow/ListenNowFragment;->w1(Lcom/apple/android/music/listennow/ListenNowFragment;)Lkotlin/Unit;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :pswitch_8
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 175
    .line 176
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 177
    .line 178
    invoke-virtual {v2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->A1()V

    .line 179
    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :pswitch_9
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 185
    .line 186
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 187
    .line 188
    iget-object p0, v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->h:Lz0/C0;

    .line 189
    .line 190
    invoke-virtual {p0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData()V

    .line 198
    .line 199
    .line 200
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    return-object p0

    .line 203
    :pswitch_a
    check-cast v2, LYb/f;

    .line 204
    .line 205
    invoke-static {v2, v1, v0, v1}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0

    .line 211
    :pswitch_b
    new-instance p0, LU5/W;

    .line 212
    .line 213
    check-cast v2, Landroidx/work/impl/WorkDatabase_Impl;

    .line 214
    .line 215
    invoke-direct {p0, v2}, LU5/W;-><init>(Landroidx/room/w;)V

    .line 216
    .line 217
    .line 218
    return-object p0

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
