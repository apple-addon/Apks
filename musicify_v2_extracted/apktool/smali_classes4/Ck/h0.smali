.class public final synthetic LCk/h0;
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
    iput p2, p0, LCk/h0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/h0;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LCk/h0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LCk/h0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lq0/M;

    .line 11
    .line 12
    invoke-virtual {v2}, Lq0/M;->a()LO1/c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget v0, Lq0/L;->b:F

    .line 17
    .line 18
    invoke-interface {p0, v0}, LO1/c;->A1(F)F

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :pswitch_0
    check-cast v2, Ll0/b1;

    .line 28
    .line 29
    invoke-static {v2}, Lo1/k;->d(Lo1/j;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_1
    check-cast v2, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getPickedImageUri()Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_2
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 54
    .line 55
    iget-object p0, v2, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->f:LSb/s1;

    .line 56
    .line 57
    if-eqz p0, :cond_0

    .line 58
    .line 59
    iget-object p0, p0, LSb/s1;->b:Lkotlin/jvm/internal/F;

    .line 60
    .line 61
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lh/c;

    .line 64
    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    invoke-static {}, Lh/l;->a()Lh/k;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p0, v0, v1}, Lh/c;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 78
    .line 79
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 80
    .line 81
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-eqz p0, :cond_3

    .line 86
    .line 87
    const-string v2, "clipboard"

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    instance-of v3, v2, Landroid/content/ClipboardManager;

    .line 94
    .line 95
    if-eqz v3, :cond_1

    .line 96
    .line 97
    move-object v1, v2

    .line 98
    check-cast v1, Landroid/content/ClipboardManager;

    .line 99
    .line 100
    :cond_1
    if-eqz v1, :cond_2

    .line 101
    .line 102
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    const-string v3, "GUID"

    .line 115
    .line 116
    invoke-static {v3, v2}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v1, v2}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 121
    .line 122
    .line 123
    :cond_2
    const-string v1, "Copied GUID to ClipBoard"

    .line 124
    .line 125
    invoke-static {p0, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 130
    .line 131
    .line 132
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 136
    .line 137
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 138
    .line 139
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    instance-of v3, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 144
    .line 145
    if-eqz v3, :cond_4

    .line 146
    .line 147
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_4
    move-object p0, v1

    .line 151
    :goto_0
    const-string v3, "goslo"

    .line 152
    .line 153
    if-eqz p0, :cond_5

    .line 154
    .line 155
    invoke-static {p0, v3}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-eqz v4, :cond_5

    .line 160
    .line 161
    const/4 v0, 0x1

    .line 162
    :cond_5
    if-eqz p0, :cond_6

    .line 163
    .line 164
    if-eqz v0, :cond_6

    .line 165
    .line 166
    const-string v0, "sku_to_buy"

    .line 167
    .line 168
    const-string v1, "family"

    .line 169
    .line 170
    invoke-static {v0, v1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    new-instance v1, Lcom/apple/android/music/utils/K0;

    .line 175
    .line 176
    invoke-direct {v1, v3}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    iput-object v0, v1, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 180
    .line 181
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 182
    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_6
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    const-string v0, "getViewLifecycleOwner(...)"

    .line 190
    .line 191
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    new-instance v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$c;

    .line 199
    .line 200
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;Lkotlin/coroutines/Continuation;)V

    .line 201
    .line 202
    .line 203
    const/4 v2, 0x3

    .line 204
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 205
    .line 206
    .line 207
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    return-object p0

    .line 210
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 211
    .line 212
    new-instance p0, Lic/a;

    .line 213
    .line 214
    check-cast v2, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 215
    .line 216
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-direct {p0, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 221
    .line 222
    .line 223
    return-object p0

    .line 224
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/mli/MLIViewModel;

    .line 225
    .line 226
    invoke-static {v2}, Lcom/apple/android/music/mli/MLIViewModel;->j(Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    return-object p0

    .line 231
    :pswitch_7
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 232
    .line 233
    new-instance p0, Lo7/E;

    .line 234
    .line 235
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 236
    .line 237
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    const-string v1, "requireActivity(...)"

    .line 242
    .line 243
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-direct {p0, v0}, Lo7/E;-><init>(Landroid/content/Context;)V

    .line 247
    .line 248
    .line 249
    return-object p0

    .line 250
    :pswitch_8
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 251
    .line 252
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 253
    .line 254
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getShaderState()LQj/x0;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    check-cast p0, LTa/n0;

    .line 267
    .line 268
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    instance-of p0, p0, LTa/n0$b;

    .line 272
    .line 273
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    return-object p0

    .line 278
    :pswitch_9
    check-cast v2, [Ljava/lang/Object;

    .line 279
    .line 280
    invoke-static {v2}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    return-object p0

    .line 285
    :pswitch_a
    new-instance p0, Lb7/B;

    .line 286
    .line 287
    check-cast v2, Lb7/b;

    .line 288
    .line 289
    iget-object v0, v2, Lb7/b;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 290
    .line 291
    iget-object v1, v2, Lb7/b;->f:Lb7/H;

    .line 292
    .line 293
    invoke-direct {p0, v0, v1}, Lb7/B;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Lb7/H;)V

    .line 294
    .line 295
    .line 296
    return-object p0

    .line 297
    :pswitch_b
    check-cast v2, Lz0/t0;

    .line 298
    .line 299
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 300
    .line 301
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 305
    .line 306
    return-object p0

    .line 307
    :pswitch_c
    check-cast v2, LCk/r0;

    .line 308
    .line 309
    invoke-virtual {v2}, LCk/K;->f()LO/D0;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    return-object p0

    .line 314
    nop

    .line 315
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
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
