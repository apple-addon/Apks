.class public final synthetic LSa/J;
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
    iput p2, p0, LSa/J;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/J;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LSa/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LSa/J;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LV0/M;

    .line 11
    .line 12
    check-cast v2, LI/C0$d;

    .line 13
    .line 14
    iget-object p0, v2, LI/C0$d;->h:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    check-cast p1, LO1/l;

    .line 33
    .line 34
    iget-wide v0, p1, LO1/l;->a:J

    .line 35
    .line 36
    const/16 p0, 0x20

    .line 37
    .line 38
    shr-long/2addr v0, p0

    .line 39
    long-to-int p0, v0

    .line 40
    check-cast v2, Lw0/M4;

    .line 41
    .line 42
    iget-object v0, v2, Lw0/M4;->k:Lz0/A0;

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Lz0/q1;->f(I)V

    .line 45
    .line 46
    .line 47
    const-wide v0, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    iget-wide p0, p1, LO1/l;->a:J

    .line 53
    .line 54
    and-long/2addr p0, v0

    .line 55
    long-to-int p0, p0

    .line 56
    iget-object p1, v2, Lw0/M4;->l:Lz0/A0;

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Lz0/q1;->f(I)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_1
    check-cast p1, Lm1/y0$a;

    .line 65
    .line 66
    check-cast v2, Lm1/y0;

    .line 67
    .line 68
    invoke-static {p1, v2, v1, v1}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 75
    .line 76
    const-string p0, "moduleType"

    .line 77
    .line 78
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 82
    .line 83
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 84
    .line 85
    const-string p0, "KEY_SOCIAL_PROFILE_MODULE_TYPE"

    .line 86
    .line 87
    invoke-static {p0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getProfileId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    const-string p1, "key_profile_id"

    .line 100
    .line 101
    invoke-virtual {v5, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    const/4 v6, 0x0

    .line 109
    const/4 v7, 0x0

    .line 110
    const v4, 0x7f0a0097

    .line 111
    .line 112
    .line 113
    const/16 v8, 0xc

    .line 114
    .line 115
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 116
    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_3
    check-cast p1, Ljava/lang/String;

    .line 122
    .line 123
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 124
    .line 125
    const-string p0, "pin"

    .line 126
    .line 127
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    check-cast v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 131
    .line 132
    iget-object p0, v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->c:Landroidx/lifecycle/d0;

    .line 133
    .line 134
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    check-cast p0, Lcom/apple/android/music/settings2/model/PinViewModel;

    .line 139
    .line 140
    new-instance v0, LBa/A;

    .line 141
    .line 142
    const/4 v1, 0x6

    .line 143
    invoke-direct {v0, v2, v1}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/settings2/model/PinViewModel;->onPinEntered(Ljava/lang/String;Loi/a;)V

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    .line 153
    .line 154
    check-cast v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 155
    .line 156
    iget-object p0, v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 157
    .line 158
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 159
    .line 160
    .line 161
    invoke-static {v2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 162
    .line 163
    .line 164
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    new-instance p1, Lcom/apple/android/music/settings/fragment/b;

    .line 169
    .line 170
    invoke-direct {p1, v2, v0}, Lcom/apple/android/music/settings/fragment/b;-><init>(Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;Lkotlin/coroutines/Continuation;)V

    .line 171
    .line 172
    .line 173
    const/4 v1, 0x3

    .line 174
    invoke-static {p0, v0, v0, p1, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 175
    .line 176
    .line 177
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :pswitch_5
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 181
    .line 182
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 183
    .line 184
    const-string p0, "album"

    .line 185
    .line 186
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 190
    .line 191
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-static {v2}, Lo7/E;->G0(Landroid/os/Bundle;)LF9/a;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    const-string v3, "getContext(...)"

    .line 215
    .line 216
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-static {p1, v2, p0, v1, v0}, Lcom/apple/android/music/player/L0;->N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 220
    .line 221
    .line 222
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_6
    check-cast p1, Ljava/lang/Boolean;

    .line 226
    .line 227
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 228
    .line 229
    .line 230
    move-result p0

    .line 231
    check-cast v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 232
    .line 233
    invoke-static {v2, p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->b(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    return-object p0

    .line 238
    nop

    .line 239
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
