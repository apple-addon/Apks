.class public final synthetic LN5/T;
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
    iput p2, p0, LN5/T;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/T;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LN5/T;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LN5/T;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v0, "buildEndSwipeActions(): no swipe action for membership="

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v3, LD7/o;

    .line 19
    .line 20
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast v3, Ll0/b1;

    .line 29
    .line 30
    invoke-virtual {v3}, LO0/i$c;->f2()LNj/G;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance v0, Ll0/b1$c;

    .line 35
    .line 36
    invoke-direct {v0, v3, v2}, Ll0/b1$c;-><init>(Ll0/b1;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    invoke-static {p0, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 41
    .line 42
    .line 43
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    check-cast v3, Landroid/net/Uri;

    .line 47
    .line 48
    invoke-static {v3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->f(Landroid/net/Uri;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_2
    check-cast v3, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0, v1, v1}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updateUserPrivacyPreference(ZZ)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 66
    .line 67
    check-cast v3, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 68
    .line 69
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-nez p0, :cond_0

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 77
    .line 78
    const-class v1, Lcom/apple/android/music/player/MediaPlaybackService;

    .line 79
    .line 80
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 81
    .line 82
    .line 83
    const-string v1, "KILL_SERVICE"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    sget-object v1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 89
    .line 90
    const/16 v1, 0x64

    .line 91
    .line 92
    const/high16 v3, 0xc000000

    .line 93
    .line 94
    invoke-static {p0, v1, v0, v3}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p0, v2}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 99
    .line 100
    .line 101
    :try_start_0
    invoke-virtual {v0}, Landroid/app/PendingIntent;->send()V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :catchall_0
    move-exception p0

    .line 108
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 109
    .line 110
    .line 111
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 115
    .line 116
    const p0, 0x7f140130

    .line 117
    .line 118
    .line 119
    check-cast v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 120
    .line 121
    invoke-virtual {v3, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    const-string v0, "getString(...)"

    .line 126
    .line 127
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const-string v0, "commerce-ui-urls"

    .line 131
    .line 132
    const-string v1, "purchase-history"

    .line 133
    .line 134
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {v3, p0, v0}, Lcom/google/android/gms/internal/measurement/h0;->h(Landroidx/fragment/app/o;Ljava/lang/String;[Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0

    .line 144
    :pswitch_5
    sget p0, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 145
    .line 146
    check-cast v3, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 147
    .line 148
    invoke-virtual {v3}, Lcom/apple/android/music/profiles/CuratorLabelFragment;->t1()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getInvalidateMenuOptions()Landroidx/lifecycle/MutableLiveData;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 157
    .line 158
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_6
    check-cast v3, Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 165
    .line 166
    iget-object p0, v3, Lcom/apple/android/music/common/activity/PlayerActivity$k;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 167
    .line 168
    new-array v2, v0, [Z

    .line 169
    .line 170
    aput-boolean v0, v2, v1

    .line 171
    .line 172
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/activity/PlayerActivity;->c1([Z)V

    .line 173
    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :pswitch_7
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

    .line 179
    .line 180
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->s1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)Landroidx/lifecycle/e0$c;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :pswitch_8
    check-cast v3, LU/L;

    .line 186
    .line 187
    invoke-virtual {v3}, LU/L;->j()LU/w;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-interface {p0}, LU/w;->h()Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-static {p0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    check-cast p0, LU/l;

    .line 200
    .line 201
    if-eqz p0, :cond_1

    .line 202
    .line 203
    invoke-interface {p0}, LU/l;->getIndex()I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    :cond_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    return-object p0

    .line 212
    :pswitch_9
    check-cast v3, Ldb/b;

    .line 213
    .line 214
    iget-object p0, v3, Ldb/b;->e:Ljava/util/List;

    .line 215
    .line 216
    check-cast p0, Ljava/util/Collection;

    .line 217
    .line 218
    new-instance v0, LM0/q;

    .line 219
    .line 220
    invoke-direct {v0}, LM0/q;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, p0}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    return-object v0

    .line 227
    :pswitch_a
    check-cast v3, LYb/f;

    .line 228
    .line 229
    invoke-static {v3, v2, v0, v2}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 233
    .line 234
    return-object p0

    .line 235
    :pswitch_b
    new-instance p0, LU5/q;

    .line 236
    .line 237
    check-cast v3, Landroidx/work/impl/WorkDatabase_Impl;

    .line 238
    .line 239
    invoke-direct {p0, v3}, LU5/q;-><init>(Landroidx/room/w;)V

    .line 240
    .line 241
    .line 242
    return-object p0

    .line 243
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
