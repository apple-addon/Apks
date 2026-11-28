.class public final synthetic LFj/n;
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
    iput p2, p0, LFj/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LFj/n;->b:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LFj/n;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LFj/n;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LX0/e;

    .line 10
    .line 11
    const-string p0, "$this$drawScaledContent"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Lmh/M;

    .line 17
    .line 18
    iget-object p0, v1, Lmh/M;->g:LY0/e;

    .line 19
    .line 20
    invoke-static {p1, p0}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_0
    check-cast p1, LR0/d;

    .line 27
    .line 28
    check-cast v1, Ll0/b1;

    .line 29
    .line 30
    invoke-virtual {v1}, Ll0/b1;->v2()V

    .line 31
    .line 32
    .line 33
    iget-object p0, v1, Ll0/b1;->U:Lm0/q;

    .line 34
    .line 35
    invoke-virtual {p0}, Lm0/q;->d()V

    .line 36
    .line 37
    .line 38
    invoke-static {v1}, LM/c;->a(Ln1/f;)LM/a;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0}, LM/a;->a()LL/b;

    .line 45
    .line 46
    .line 47
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_1
    check-cast v1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 51
    .line 52
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptional;

    .line 53
    .line 54
    invoke-static {v1, p1}, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;->a(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptional;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    sget p1, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 66
    .line 67
    check-cast v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1, p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->setContactCheckAllowed(Z)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_3
    check-cast p1, [I

    .line 80
    .line 81
    const-string p0, "gradientToUse"

    .line 82
    .line 83
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance p0, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 89
    .line 90
    .line 91
    array-length v2, p1

    .line 92
    const/4 v3, 0x0

    .line 93
    move v4, v3

    .line 94
    :goto_0
    if-ge v4, v2, :cond_2

    .line 95
    .line 96
    aget v5, p1, v4

    .line 97
    .line 98
    move-object v6, v1

    .line 99
    check-cast v6, Lcom/apple/android/music/player/A;

    .line 100
    .line 101
    iget-object v6, v6, Lcom/apple/android/music/player/A;->P:[I

    .line 102
    .line 103
    aget v6, v6, v3

    .line 104
    .line 105
    if-eq v5, v6, :cond_1

    .line 106
    .line 107
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    :cond_1
    add-int/2addr v4, v0

    .line 115
    goto :goto_0

    .line 116
    :cond_2
    return-object p0

    .line 117
    :pswitch_4
    check-cast v1, Lcom/apple/android/music/connect/activity/a;

    .line 118
    .line 119
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 120
    .line 121
    invoke-static {v1, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->c(Lcom/apple/android/music/connect/activity/a;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :pswitch_5
    check-cast p1, Ljava/lang/Boolean;

    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    check-cast v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 133
    .line 134
    if-eqz p0, :cond_3

    .line 135
    .line 136
    iget-object p0, v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 137
    .line 138
    if-eqz p0, :cond_4

    .line 139
    .line 140
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_3
    iget-object p0, v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 145
    .line 146
    if-eqz p0, :cond_4

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 149
    .line 150
    .line 151
    :cond_4
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0

    .line 154
    :pswitch_6
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 155
    .line 156
    check-cast p1, Landroid/net/Uri;

    .line 157
    .line 158
    invoke-static {v1, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->w1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Landroid/net/Uri;)Lkotlin/Unit;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :pswitch_7
    check-cast p1, Le/t;

    .line 164
    .line 165
    sget p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 166
    .line 167
    const-string p0, "$this$addCallback"

    .line 168
    .line 169
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    new-instance v2, Lcom/apple/android/music/ui/modal/V;

    .line 173
    .line 174
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 175
    .line 176
    const p0, 0x7f140533

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    new-instance p0, Lcom/apple/android/music/ui/modal/V$b;

    .line 184
    .line 185
    const p1, 0x7f1408c0

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    const-string v3, "getString(...)"

    .line 193
    .line 194
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    const/4 v5, 0x6

    .line 198
    const/4 v6, 0x0

    .line 199
    invoke-direct {p0, p1, v6, v5}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 200
    .line 201
    .line 202
    new-instance p1, Lcom/apple/android/music/ui/modal/V$b;

    .line 203
    .line 204
    const v5, 0x7f1408c1

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    new-instance v3, LSb/w1;

    .line 215
    .line 216
    invoke-direct {v3, v1, v0}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 217
    .line 218
    .line 219
    const/4 v0, 0x2

    .line 220
    invoke-direct {p1, v5, v3, v0}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 221
    .line 222
    .line 223
    filled-new-array {p0, p1}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    const/4 v3, 0x0

    .line 232
    const/16 v7, 0x39

    .line 233
    .line 234
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1, v2}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 238
    .line 239
    .line 240
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 241
    .line 242
    return-object p0

    .line 243
    :pswitch_8
    check-cast p1, Ljava/util/List;

    .line 244
    .line 245
    check-cast v1, Lz0/t0;

    .line 246
    .line 247
    if-eqz v1, :cond_5

    .line 248
    .line 249
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 253
    .line 254
    return-object p0

    .line 255
    :pswitch_9
    const-string p0, "it"

    .line 256
    .line 257
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    check-cast v1, Loi/a;

    .line 261
    .line 262
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    return-object p0

    .line 267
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
