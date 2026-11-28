.class public final synthetic Lb7/a;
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
    iput p2, p0, Lb7/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb7/a;->b:Ljava/lang/Object;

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
    iget-object v2, p0, Lb7/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb7/a;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/radio3/RadioFragment;->c:I

    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/radio3/RadioFragment;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/apple/android/music/radio3/RadioFragment;->t1()Lcom/apple/android/music/radio3/RadioViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/radio3/RadioViewModel;->reload()V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast v2, Ll0/b1;

    .line 25
    .line 26
    invoke-static {v2}, Lo1/k;->d(Lo1/j;)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_1
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 33
    .line 34
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 35
    .line 36
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const v0, 0x7f030002

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v0, "getStringArray(...)"

    .line 48
    .line 49
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->b:Lz0/C0;

    .line 53
    .line 54
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    sub-int/2addr v0, v1

    .line 65
    invoke-static {v0, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Ljava/lang/String;

    .line 70
    .line 71
    if-nez p0, :cond_0

    .line 72
    .line 73
    const-string p0, ""

    .line 74
    .line 75
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sget-object v1, LSa/w;->ASSET_FLAVOR:LSa/w;

    .line 80
    .line 81
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->showSelectionDialog(LSa/w;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 88
    .line 89
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 90
    .line 91
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    instance-of v3, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 96
    .line 97
    if-eqz v3, :cond_1

    .line 98
    .line 99
    move-object v0, p0

    .line 100
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 101
    .line 102
    :cond_1
    move-object v3, v0

    .line 103
    const-string p0, "subscribe"

    .line 104
    .line 105
    if-eqz v3, :cond_2

    .line 106
    .line 107
    invoke-static {v3, p0}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_2

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    const/4 v1, 0x0

    .line 115
    :goto_0
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 116
    .line 117
    .line 118
    if-nez v3, :cond_3

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    if-eqz v1, :cond_4

    .line 122
    .line 123
    new-instance v0, Lcom/apple/android/music/utils/K0;

    .line 124
    .line 125
    invoke-direct {v0, p0}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v0}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    const-string v4, "subscriptionoffers"

    .line 133
    .line 134
    const-string v5, "offers"

    .line 135
    .line 136
    const/4 v6, 0x0

    .line 137
    const-string v7, "settings"

    .line 138
    .line 139
    const/4 v8, 0x0

    .line 140
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    const/16 v0, 0x3e9

    .line 145
    .line 146
    invoke-virtual {v3, p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 147
    .line 148
    .line 149
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_3
    sget p0, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 153
    .line 154
    new-instance p0, Lic/c;

    .line 155
    .line 156
    check-cast v2, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 157
    .line 158
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-direct {p0, v0, v1}, Lic/c;-><init>(Landroidx/fragment/app/t;Landroid/os/Bundle;)V

    .line 167
    .line 168
    .line 169
    return-object p0

    .line 170
    :pswitch_4
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 171
    .line 172
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 173
    .line 174
    sget-object p0, LQb/a;->a:LQb/a;

    .line 175
    .line 176
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-static {}, LQb/a;->k()Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    if-eqz p0, :cond_5

    .line 184
    .line 185
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 186
    .line 187
    invoke-direct {p0, v0}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 188
    .line 189
    .line 190
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_9

    .line 199
    .line 200
    new-instance p0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 201
    .line 202
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    instance-of v3, v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 207
    .line 208
    if-eqz v3, :cond_6

    .line 209
    .line 210
    move-object v0, v1

    .line 211
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 212
    .line 213
    :cond_6
    if-eqz v0, :cond_7

    .line 214
    .line 215
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/BaseActivity;->x0()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    if-nez v0, :cond_8

    .line 220
    .line 221
    :cond_7
    const-string v0, "library"

    .line 222
    .line 223
    :cond_8
    const-string v1, "LibraryCTA"

    .line 224
    .line 225
    const-string v3, "subscriptionoffers"

    .line 226
    .line 227
    invoke-direct {p0, v3, v0, v1}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    iget-object v0, v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->f:Landroidx/lifecycle/d0;

    .line 231
    .line 232
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 237
    .line 238
    const/16 v1, 0xf

    .line 239
    .line 240
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_9
    invoke-virtual {v2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->showNetworkErrorPage()V

    .line 245
    .line 246
    .line 247
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 248
    .line 249
    return-object p0

    .line 250
    :pswitch_5
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 251
    .line 252
    new-instance p0, Lic/a;

    .line 253
    .line 254
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 255
    .line 256
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    new-instance v1, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 261
    .line 262
    invoke-direct {v1, v2}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 263
    .line 264
    .line 265
    invoke-direct {p0, v0, v1}, Lic/a;-><init>(Landroidx/fragment/app/t;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 266
    .line 267
    .line 268
    return-object p0

    .line 269
    :pswitch_6
    new-instance p0, Lb7/Y;

    .line 270
    .line 271
    check-cast v2, Lb7/b;

    .line 272
    .line 273
    iget-object v0, v2, Lb7/b;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 274
    .line 275
    iget-object v1, v2, Lb7/b;->f:Lb7/H;

    .line 276
    .line 277
    iget-object v2, v2, Lb7/b;->e:Lai/t;

    .line 278
    .line 279
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    check-cast v2, Lw9/a;

    .line 284
    .line 285
    invoke-direct {p0, v0, v1, v2}, Lb7/Y;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Lb7/H;Lw9/a;)V

    .line 286
    .line 287
    .line 288
    return-object p0

    .line 289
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
