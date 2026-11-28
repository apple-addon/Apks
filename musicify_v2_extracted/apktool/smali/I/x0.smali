.class public final synthetic LI/x0;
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
    iput p2, p0, LI/x0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/x0;->b:Ljava/lang/Object;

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
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LI/x0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LI/x0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lmc/s;

    .line 11
    .line 12
    invoke-virtual {v2}, Lmc/s;->i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->saveAndFinish()V

    .line 17
    .line 18
    .line 19
    new-instance p0, Landroid/content/Intent;

    .line 20
    .line 21
    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v0, "appWidgetId"

    .line 25
    .line 26
    iget v1, v2, Lmc/s;->a:I

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v0, "putExtra(...)"

    .line 33
    .line 34
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    const/4 v1, -0x1

    .line 44
    invoke-virtual {v0, v1, p0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 54
    .line 55
    .line 56
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_0
    check-cast v2, Lz0/D1;

    .line 60
    .line 61
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Ljava/lang/Number;

    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :pswitch_1
    check-cast v2, Lk5/e;

    .line 77
    .line 78
    invoke-interface {v2}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    new-instance v0, Lk5/a;

    .line 83
    .line 84
    invoke-direct {v0, v2}, Lk5/a;-><init>(Lk5/e;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_2
    check-cast v2, Lkotlin/jvm/internal/B;

    .line 94
    .line 95
    iput-boolean v1, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_3
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->b:I

    .line 101
    .line 102
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 103
    .line 104
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->approveAll()V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 115
    .line 116
    new-instance p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$f;

    .line 117
    .line 118
    const/4 v1, 0x0

    .line 119
    invoke-direct {p0, v0, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 120
    .line 121
    .line 122
    new-instance v0, LFj/o;

    .line 123
    .line 124
    const/4 v1, 0x7

    .line 125
    invoke-direct {v0, v1}, LFj/o;-><init>(I)V

    .line 126
    .line 127
    .line 128
    const v1, 0x7f1403b9

    .line 129
    .line 130
    .line 131
    const v3, 0x7f1403b8

    .line 132
    .line 133
    .line 134
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 135
    .line 136
    invoke-virtual {v2, v1, v3, v0, p0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->w1(IILoi/l;Loi/p;)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_5
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 143
    .line 144
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 145
    .line 146
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageContext()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    new-instance v0, Lkotlin/Pair;

    .line 155
    .line 156
    const-string v1, "pageContext"

    .line 157
    .line 158
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    iget-object v6, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 170
    .line 171
    const/4 v7, 0x0

    .line 172
    const v4, 0x7f0a0a0e

    .line 173
    .line 174
    .line 175
    const/16 v8, 0x8

    .line 176
    .line 177
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 178
    .line 179
    .line 180
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_6
    sget p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 184
    .line 185
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 186
    .line 187
    const v0, 0x7f0a09cb

    .line 188
    .line 189
    .line 190
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 191
    .line 192
    .line 193
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 194
    .line 195
    invoke-virtual {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 196
    .line 197
    .line 198
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object p0

    .line 201
    :pswitch_7
    sget p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 202
    .line 203
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 204
    .line 205
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 206
    .line 207
    iget-object v0, v2, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->e:Lz0/C0;

    .line 208
    .line 209
    invoke-virtual {v0, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0

    .line 215
    :pswitch_8
    sget-object p0, LUa/F$g;->a:[I

    .line 216
    .line 217
    check-cast v2, LTa/e;

    .line 218
    .line 219
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    aget p0, p0, v2

    .line 224
    .line 225
    if-eq p0, v1, :cond_4

    .line 226
    .line 227
    if-eq p0, v0, :cond_4

    .line 228
    .line 229
    const/4 v0, 0x3

    .line 230
    if-eq p0, v0, :cond_3

    .line 231
    .line 232
    const/4 v0, 0x4

    .line 233
    if-ne p0, v0, :cond_2

    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_2
    new-instance p0, Lai/n;

    .line 237
    .line 238
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 239
    .line 240
    .line 241
    throw p0

    .line 242
    :cond_3
    :goto_0
    const p0, 0x3e99999a    # 0.3f

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_4
    const p0, 0x3e4ccccd    # 0.2f

    .line 247
    .line 248
    .line 249
    :goto_1
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    return-object p0

    .line 254
    :pswitch_9
    check-cast v2, LPj/c;

    .line 255
    .line 256
    invoke-virtual {v2}, LPj/c;->B()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    invoke-static {p0}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    check-cast p0, LO/o0$a;

    .line 265
    .line 266
    return-object p0

    .line 267
    :pswitch_a
    check-cast v2, LI/C0;

    .line 268
    .line 269
    iget-object p0, v2, LI/C0;->d:Lz0/C0;

    .line 270
    .line 271
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    iget-object v0, v2, LI/C0;->a:LI/b0;

    .line 276
    .line 277
    iget-object v0, v0, LI/b0;->b:Lz0/C0;

    .line 278
    .line 279
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result p0

    .line 287
    if-eqz p0, :cond_7

    .line 288
    .line 289
    iget-object p0, v2, LI/C0;->g:Lz0/B0;

    .line 290
    .line 291
    invoke-virtual {p0}, Lz0/r1;->m()J

    .line 292
    .line 293
    .line 294
    move-result-wide v3

    .line 295
    const-wide/high16 v5, -0x8000000000000000L

    .line 296
    .line 297
    cmp-long p0, v3, v5

    .line 298
    .line 299
    if-eqz p0, :cond_5

    .line 300
    .line 301
    goto :goto_2

    .line 302
    :cond_5
    iget-object p0, v2, LI/C0;->h:Lz0/C0;

    .line 303
    .line 304
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    check-cast p0, Ljava/lang/Boolean;

    .line 309
    .line 310
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 311
    .line 312
    .line 313
    move-result p0

    .line 314
    if-eqz p0, :cond_6

    .line 315
    .line 316
    goto :goto_2

    .line 317
    :cond_6
    const/4 v1, 0x0

    .line 318
    :cond_7
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 319
    .line 320
    .line 321
    move-result-object p0

    .line 322
    return-object p0

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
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
