.class public final synthetic LBa/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LBa/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LBa/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LBa/g;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LBa/g;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LBa/g;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/io/Serializable;

    .line 13
    .line 14
    const-string p0, "it"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    instance-of p0, p1, Ljava/lang/Integer;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    check-cast p1, Ljava/lang/Integer;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p1, v0

    .line 27
    :goto_0
    check-cast v3, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget p0, v3, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->b:I

    .line 37
    .line 38
    :goto_1
    sget p1, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->g:I

    .line 39
    .line 40
    check-cast v2, Lz0/r0;

    .line 41
    .line 42
    invoke-interface {v2, p0}, Lz0/r0;->f(I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, v3, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->a:Landroidx/lifecycle/d0;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 52
    .line 53
    invoke-static {p1}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 58
    .line 59
    sget-object v1, LXj/b;->b:LXj/b;

    .line 60
    .line 61
    new-instance v2, Lcom/apple/android/music/settings2/fragment/C;

    .line 62
    .line 63
    invoke-direct {v2, v3, p0, v0}, Lcom/apple/android/music/settings2/fragment/C;-><init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;ILkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    const/4 p0, 0x2

    .line 67
    invoke-static {p1, v1, v0, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 74
    .line 75
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 76
    .line 77
    check-cast v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 78
    .line 79
    check-cast v2, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 80
    .line 81
    invoke-virtual {v3, v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->u1(Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_1
    check-cast v2, LKf/i;

    .line 88
    .line 89
    check-cast p1, LKf/b;

    .line 90
    .line 91
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 92
    .line 93
    if-eqz p1, :cond_2

    .line 94
    .line 95
    invoke-virtual {p1}, LKf/b;->a()Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_2

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    move p0, v1

    .line 107
    :goto_2
    check-cast v3, Lcom/apple/android/music/AppleMusicApplication;

    .line 108
    .line 109
    sget-object p1, Lja/b;->a:Lja/b;

    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    sget-object v4, Lja/b;->f:LO2/e$a;

    .line 123
    .line 124
    invoke-virtual {p1, v4, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    const/4 p1, 0x1

    .line 128
    if-ne p0, p1, :cond_3

    .line 129
    .line 130
    :try_start_0
    new-instance p0, LKf/f;

    .line 131
    .line 132
    invoke-direct {p0, v1}, LKf/f;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, p0}, LKf/i;->b(LKf/f;)LVe/F;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    new-instance p1, LI3/v;

    .line 140
    .line 141
    const/4 v0, 0x4

    .line 142
    invoke-direct {p1, v3, v0}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    sget-object v0, LVe/m;->a:LVe/E;

    .line 149
    .line 150
    invoke-virtual {p0, v0, p1}, LVe/F;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 151
    .line 152
    .line 153
    new-instance p1, LSa/E;

    .line 154
    .line 155
    invoke-direct {p1, v3}, LSa/E;-><init>(Lcom/apple/android/music/AppleMusicApplication;)V

    .line 156
    .line 157
    .line 158
    new-instance v2, LI3/x;

    .line 159
    .line 160
    const/4 v4, 0x3

    .line 161
    invoke-direct {v2, p1, v4}, LI3/x;-><init>(Ljava/lang/Object;I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0, v0, v2}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :catch_0
    new-instance p0, Lcom/apple/android/music/u;

    .line 169
    .line 170
    invoke-direct {p0, v1}, Lcom/apple/android/music/u;-><init>(I)V

    .line 171
    .line 172
    .line 173
    invoke-static {v3, p0}, LC3/b;->j(Ljava/lang/Object;Loi/a;)V

    .line 174
    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->b()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;->get()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterNative;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    new-instance v0, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    const-string v1, "Google Play Age Signals not shared, status: "

    .line 188
    .line 189
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-virtual {p1, p0}, Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterNative;->logError(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 203
    .line 204
    return-object p0

    .line 205
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 208
    .line 209
    .line 210
    move-result p0

    .line 211
    check-cast v2, Ljava/util/List;

    .line 212
    .line 213
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 218
    .line 219
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-nez p1, :cond_4

    .line 224
    .line 225
    const-string p1, "idx-"

    .line 226
    .line 227
    invoke-static {p0, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 234
    .line 235
    .line 236
    check-cast v3, Ljava/lang/String;

    .line 237
    .line 238
    const-string v0, "#"

    .line 239
    .line 240
    invoke-static {p0, v3, v0, p1}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    return-object p0

    .line 245
    :pswitch_3
    check-cast p1, Landroid/content/Context;

    .line 246
    .line 247
    const-string p0, "context"

    .line 248
    .line 249
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    sget-object p1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 257
    .line 258
    const v4, 0x7f0d049e

    .line 259
    .line 260
    .line 261
    invoke-static {p0, v4, v0, v1, p1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    check-cast p0, Lq8/Na;

    .line 266
    .line 267
    iget-object p0, p0, Lq8/Na;->X:Leightbitlab/com/blurview/BlurView;

    .line 268
    .line 269
    check-cast v3, Landroid/app/Activity;

    .line 270
    .line 271
    invoke-virtual {v3}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    const-string v0, "getDecorView(...)"

    .line 280
    .line 281
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    check-cast v2, Leightbitlab/com/blurview/BlurTarget;

    .line 285
    .line 286
    invoke-virtual {p0, v2}, Leightbitlab/com/blurview/BlurView;->b(Leightbitlab/com/blurview/BlurTarget;)Lnh/a;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-interface {v0}, Lnh/a;->c()Lnh/a;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    invoke-interface {v0, p1}, Lnh/a;->d(Landroid/graphics/drawable/Drawable;)Lnh/a;

    .line 299
    .line 300
    .line 301
    return-object p0

    .line 302
    nop

    .line 303
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
