.class public final synthetic LS/g0;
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
    iput p2, p0, LS/g0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/g0;->b:Ljava/lang/Object;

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
    .locals 11

    .line 1
    iget-object v0, p0, LS/g0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LS/g0;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object v1, p1

    .line 9
    check-cast v1, LX0/e;

    .line 10
    .line 11
    check-cast v0, Lz0/D1;

    .line 12
    .line 13
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LV0/y;

    .line 18
    .line 19
    iget-wide v2, p0, LV0/y;->a:J

    .line 20
    .line 21
    sget-wide p0, LV0/y;->i:J

    .line 22
    .line 23
    invoke-static {v2, v3, p0, p1}, LV0/y;->c(JJ)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const-wide/16 v4, 0x0

    .line 32
    .line 33
    const-wide/16 v6, 0x0

    .line 34
    .line 35
    const/16 v10, 0x7e

    .line 36
    .line 37
    invoke-static/range {v1 .. v10}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 38
    .line 39
    .line 40
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_0
    check-cast p1, Lz1/c;

    .line 44
    .line 45
    iget-object v2, p1, Lz1/c;->b:Ljava/lang/String;

    .line 46
    .line 47
    check-cast v0, Lo0/q;

    .line 48
    .line 49
    iget-object p0, v0, Lo0/q;->b0:Lo0/q$a;

    .line 50
    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    iget-object p1, p0, Lo0/q$a;->b:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iput-object v2, p0, Lo0/q$a;->b:Ljava/lang/String;

    .line 63
    .line 64
    iget-object p0, p0, Lo0/q$a;->d:Lo0/f;

    .line 65
    .line 66
    if-eqz p0, :cond_3

    .line 67
    .line 68
    iget-object p1, v0, Lo0/q;->M:Lz1/X;

    .line 69
    .line 70
    iget-object v1, v0, Lo0/q;->Q:LD1/f$a;

    .line 71
    .line 72
    iget v3, v0, Lo0/q;->T:I

    .line 73
    .line 74
    iget-boolean v4, v0, Lo0/q;->U:Z

    .line 75
    .line 76
    iget v5, v0, Lo0/q;->V:I

    .line 77
    .line 78
    iget v6, v0, Lo0/q;->W:I

    .line 79
    .line 80
    iput-object v2, p0, Lo0/f;->a:Ljava/lang/String;

    .line 81
    .line 82
    iput-object p1, p0, Lo0/f;->b:Lz1/X;

    .line 83
    .line 84
    iput-object v1, p0, Lo0/f;->c:LD1/f$a;

    .line 85
    .line 86
    iput v3, p0, Lo0/f;->d:I

    .line 87
    .line 88
    iput-boolean v4, p0, Lo0/f;->e:Z

    .line 89
    .line 90
    iput v5, p0, Lo0/f;->f:I

    .line 91
    .line 92
    iput v6, p0, Lo0/f;->g:I

    .line 93
    .line 94
    iget-wide v1, p0, Lo0/f;->s:J

    .line 95
    .line 96
    const/4 p1, 0x2

    .line 97
    shl-long/2addr v1, p1

    .line 98
    const-wide/16 v3, 0x2

    .line 99
    .line 100
    or-long/2addr v1, v3

    .line 101
    iput-wide v1, p0, Lo0/f;->s:J

    .line 102
    .line 103
    invoke-virtual {p0}, Lo0/f;->c()V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    new-instance p0, Lo0/q$a;

    .line 108
    .line 109
    iget-object p1, v0, Lo0/q;->L:Ljava/lang/String;

    .line 110
    .line 111
    invoke-direct {p0, p1, v2}, Lo0/q$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    new-instance v1, Lo0/f;

    .line 115
    .line 116
    iget-object v3, v0, Lo0/q;->M:Lz1/X;

    .line 117
    .line 118
    iget-object v4, v0, Lo0/q;->Q:LD1/f$a;

    .line 119
    .line 120
    iget v5, v0, Lo0/q;->T:I

    .line 121
    .line 122
    iget-boolean v6, v0, Lo0/q;->U:Z

    .line 123
    .line 124
    iget v7, v0, Lo0/q;->V:I

    .line 125
    .line 126
    iget v8, v0, Lo0/q;->W:I

    .line 127
    .line 128
    invoke-direct/range {v1 .. v8}, Lo0/f;-><init>(Ljava/lang/String;Lz1/X;LD1/f$a;IZII)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Lo0/q;->r2()Lo0/f;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iget-object p1, p1, Lo0/f;->i:Lm1/v;

    .line 136
    .line 137
    invoke-virtual {v1, p1}, Lo0/f;->d(Lm1/v;)V

    .line 138
    .line 139
    .line 140
    iput-object v1, p0, Lo0/q$a;->d:Lo0/f;

    .line 141
    .line 142
    iput-object p0, v0, Lo0/q;->b0:Lo0/q$a;

    .line 143
    .line 144
    :cond_3
    :goto_0
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 149
    .line 150
    .line 151
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 156
    .line 157
    .line 158
    invoke-static {v0}, Lo1/s;->a(Lo1/r;)V

    .line 159
    .line 160
    .line 161
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 167
    .line 168
    .line 169
    check-cast v0, Ll0/b1;

    .line 170
    .line 171
    iget-object p0, v0, Ll0/b1;->U:Lm0/q;

    .line 172
    .line 173
    iget-object p0, p0, Lm0/q;->l:Lz0/C0;

    .line 174
    .line 175
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object p0

    .line 181
    :pswitch_2
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;

    .line 182
    .line 183
    check-cast p1, Lgk/z;

    .line 184
    .line 185
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lgk/z;)Lkotlin/Unit;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    return-object p0

    .line 190
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    check-cast v0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;

    .line 196
    .line 197
    iget-object p0, v0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->b:Landroidx/lifecycle/d0;

    .line 198
    .line 199
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 204
    .line 205
    const/16 v0, 0x2d

    .line 206
    .line 207
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAndPostAttributeChange(ILjava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 211
    .line 212
    return-object p0

    .line 213
    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    .line 214
    .line 215
    check-cast v0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    .line 216
    .line 217
    iget-object p0, v0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 218
    .line 219
    const/4 p1, 0x0

    .line 220
    if-eqz p0, :cond_4

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPageResultIntent()Landroid/content/Intent;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    goto :goto_1

    .line 227
    :cond_4
    move-object p0, p1

    .line 228
    :goto_1
    if-eqz p0, :cond_6

    .line 229
    .line 230
    iget-object p0, v0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 231
    .line 232
    if-eqz p0, :cond_5

    .line 233
    .line 234
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPageResultIntent()Landroid/content/Intent;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    :cond_5
    const/4 p0, -0x1

    .line 239
    invoke-virtual {v0, p0, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 240
    .line 241
    .line 242
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 243
    .line 244
    return-object p0

    .line 245
    :pswitch_5
    check-cast p1, LQ7/e;

    .line 246
    .line 247
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 248
    .line 249
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 250
    .line 251
    iget-object p0, v0, Lcom/apple/android/music/common/MainActivity;->g1:Landroidx/lifecycle/d0;

    .line 252
    .line 253
    if-eqz p1, :cond_7

    .line 254
    .line 255
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    check-cast p0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 260
    .line 261
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->postActionBanner(LQ7/e;)V

    .line 262
    .line 263
    .line 264
    goto :goto_2

    .line 265
    :cond_7
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    check-cast p0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 270
    .line 271
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->dismissBanner()V

    .line 272
    .line 273
    .line 274
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 275
    .line 276
    return-object p0

    .line 277
    :pswitch_6
    check-cast p1, Lz0/S;

    .line 278
    .line 279
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 280
    .line 281
    const-string p0, "$this$DisposableEffect"

    .line 282
    .line 283
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 287
    .line 288
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->y1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;

    .line 289
    .line 290
    .line 291
    move-result-object p0

    .line 292
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->resetPreviewState()V

    .line 293
    .line 294
    .line 295
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$g;

    .line 296
    .line 297
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 298
    .line 299
    .line 300
    return-object p0

    .line 301
    :pswitch_7
    check-cast p1, Lo1/L0;

    .line 302
    .line 303
    const-string p0, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"

    .line 304
    .line 305
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    check-cast p1, LS/h0;

    .line 309
    .line 310
    iget-object p0, p1, LS/h0;->M:LS/t1;

    .line 311
    .line 312
    check-cast v0, LS/h0;

    .line 313
    .line 314
    iput-object p0, v0, LS/h0;->L:LS/t1;

    .line 315
    .line 316
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 317
    .line 318
    return-object p0

    .line 319
    :pswitch_data_0
    .packed-switch 0x0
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
