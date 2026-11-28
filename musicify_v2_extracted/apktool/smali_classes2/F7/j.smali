.class public final synthetic LF7/j;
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
    iput p2, p0, LF7/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/j;->b:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LF7/j;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LF7/j;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Ll0/b1;

    .line 10
    .line 11
    iget-object p0, v1, Ll0/b1;->k0:LNj/J0;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Ll0/b1;->x2()Lp1/a1;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Lp1/a1;->a()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v1, v0}, Ll0/b1;->y2(Z)V

    .line 24
    .line 25
    .line 26
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast v1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v0, "loadUserProfile() failed: "

    .line 36
    .line 37
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :pswitch_1
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 43
    .line 44
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 45
    .line 46
    const/4 p0, 0x0

    .line 47
    invoke-static {v1, p0, v0, p0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const/4 v4, 0x0

    .line 55
    const/16 v7, 0xe

    .line 56
    .line 57
    const v3, 0x7f0a0a07

    .line 58
    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;->c:I

    .line 69
    .line 70
    new-instance p0, Landroid/content/Intent;

    .line 71
    .line 72
    const-string v0, "android.settings.APP_NOTIFICATION_SETTINGS"

    .line 73
    .line 74
    invoke-direct {p0, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    check-cast v1, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;

    .line 78
    .line 79
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const-string v2, "android.provider.extra.APP_PACKAGE"

    .line 88
    .line 89
    invoke-virtual {p0, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    const-string v0, "putExtra(...)"

    .line 94
    .line 95
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :try_start_0
    invoke-virtual {v1, p0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    .line 101
    :catch_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_3
    check-cast v1, Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 105
    .line 106
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->g(Lcom/apple/android/music/listennow/ListenNowViewModel;)LAh/b;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :pswitch_4
    check-cast v1, Lcom/apple/android/music/library3/H;

    .line 112
    .line 113
    iget-object p0, v1, Lcom/apple/android/music/library3/H;->e:Loi/a;

    .line 114
    .line 115
    if-eqz p0, :cond_1

    .line 116
    .line 117
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_5
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 124
    .line 125
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 126
    .line 127
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_2

    .line 143
    .line 144
    sget-object p0, LQb/a;->a:LQb/a;

    .line 145
    .line 146
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    invoke-static {}, LQb/a;->j()Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-eqz p0, :cond_2

    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->removeErrorPage()V

    .line 156
    .line 157
    .line 158
    invoke-interface {v1}, Lcom/apple/android/music/library2/J;->B0()V

    .line 159
    .line 160
    .line 161
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 165
    .line 166
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 167
    .line 168
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->resetErrorAfterDisplay()V

    .line 173
    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :pswitch_7
    check-cast v1, LO4/w;

    .line 179
    .line 180
    iget-object p0, v1, LO4/w;->f:LO4/w$c;

    .line 181
    .line 182
    iget-boolean v2, v1, LO4/w;->g:Z

    .line 183
    .line 184
    if-eqz v2, :cond_3

    .line 185
    .line 186
    invoke-virtual {v1}, LO4/w;->b()I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-le v1, v0, :cond_3

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_3
    const/4 v0, 0x0

    .line 194
    :goto_1
    invoke-virtual {p0, v0}, Le/t;->f(Z)V

    .line 195
    .line 196
    .line 197
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 198
    .line 199
    return-object p0

    .line 200
    :pswitch_8
    check-cast v1, LK/M0;

    .line 201
    .line 202
    iget-object p0, v1, LK/M0;->c0:Lz0/C0;

    .line 203
    .line 204
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    check-cast p0, Lm1/A;

    .line 209
    .line 210
    if-eqz p0, :cond_4

    .line 211
    .line 212
    const-wide/16 v0, 0x0

    .line 213
    .line 214
    invoke-interface {p0, v0, v1}, Lm1/A;->I(J)J

    .line 215
    .line 216
    .line 217
    move-result-wide v0

    .line 218
    goto :goto_2

    .line 219
    :cond_4
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    :goto_2
    new-instance p0, LU0/c;

    .line 225
    .line 226
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 227
    .line 228
    .line 229
    return-object p0

    .line 230
    :pswitch_9
    check-cast v1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 231
    .line 232
    invoke-static {v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->g(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    return-object p0

    .line 237
    :pswitch_data_0
    .packed-switch 0x0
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
