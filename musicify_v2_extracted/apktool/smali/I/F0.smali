.class public final synthetic LI/F0;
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
    iput p2, p0, LI/F0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/F0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LI/F0;->c:Ljava/lang/Object;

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
    .locals 12

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LI/F0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LI/F0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LI/F0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LX0/e;

    .line 13
    .line 14
    check-cast v3, Lw0/B5$a;

    .line 15
    .line 16
    invoke-virtual {v3}, Lw0/B5$a;->a()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    check-cast v2, LV0/U;

    .line 21
    .line 22
    invoke-static {p1, v2, v0, v1}, LV0/V;->b(LX0/e;LV0/U;J)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast v3, Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 29
    .line 30
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;

    .line 31
    .line 32
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;

    .line 33
    .line 34
    invoke-static {v2, v3, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->a(Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;Lorg/bytedeco/javacpp/tools/InfoMap;Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)Lkotlin/Unit;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :pswitch_1
    check-cast p1, LU/E;

    .line 40
    .line 41
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 42
    .line 43
    const-string p0, "$this$LazyColumn"

    .line 44
    .line 45
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lcom/apple/android/music/settings2/fragment/o;->a:LH0/h;

    .line 49
    .line 50
    invoke-static {p1, v1, p0, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 51
    .line 52
    .line 53
    check-cast v3, Lz0/t0;

    .line 54
    .line 55
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, LSa/g0;

    .line 60
    .line 61
    iget-object p0, p0, LSa/g0;->b:Ljava/util/List;

    .line 62
    .line 63
    check-cast p0, Ljava/util/Collection;

    .line 64
    .line 65
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 70
    .line 71
    const/4 v4, 0x1

    .line 72
    if-nez p0, :cond_0

    .line 73
    .line 74
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, LSa/g0;

    .line 79
    .line 80
    iget-object p0, p0, LSa/g0;->b:Ljava/util/List;

    .line 81
    .line 82
    new-instance v3, Lcom/apple/android/music/settings2/fragment/j;

    .line 83
    .line 84
    iget-object v2, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->e:LF7/e;

    .line 85
    .line 86
    invoke-direct {v3, p0, v2}, Lcom/apple/android/music/settings2/fragment/j;-><init>(Ljava/util/List;LF7/e;)V

    .line 87
    .line 88
    .line 89
    new-instance p0, LH0/h;

    .line 90
    .line 91
    const v2, 0x55a863a6

    .line 92
    .line 93
    .line 94
    invoke-direct {p0, v2, v3, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 95
    .line 96
    .line 97
    invoke-static {p1, v1, p0, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, LSa/g0;

    .line 106
    .line 107
    iget-object p0, p0, LSa/g0;->c:LSa/d0;

    .line 108
    .line 109
    if-eqz p0, :cond_4

    .line 110
    .line 111
    new-instance v3, Lcom/apple/android/music/settings2/fragment/f;

    .line 112
    .line 113
    invoke-direct {v3, p0}, Lcom/apple/android/music/settings2/fragment/f;-><init>(LSa/d0;)V

    .line 114
    .line 115
    .line 116
    new-instance v5, LH0/h;

    .line 117
    .line 118
    const v6, 0x3f4e2ab8

    .line 119
    .line 120
    .line 121
    invoke-direct {v5, v6, v3, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 122
    .line 123
    .line 124
    invoke-static {p1, v1, v5, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 125
    .line 126
    .line 127
    iget-object v3, p0, LSa/d0;->f:Ljava/lang/String;

    .line 128
    .line 129
    if-nez v3, :cond_1

    .line 130
    .line 131
    iget-object v3, p0, LSa/d0;->g:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v3, Ljava/util/Collection;

    .line 134
    .line 135
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-nez v3, :cond_2

    .line 140
    .line 141
    :cond_1
    new-instance v3, Lcom/apple/android/music/settings2/fragment/g;

    .line 142
    .line 143
    iget-object v5, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->f:LSb/w;

    .line 144
    .line 145
    invoke-direct {v3, p0, v5}, Lcom/apple/android/music/settings2/fragment/g;-><init>(LSa/d0;LSb/w;)V

    .line 146
    .line 147
    .line 148
    new-instance v5, LH0/h;

    .line 149
    .line 150
    const v6, -0x2e122a83

    .line 151
    .line 152
    .line 153
    invoke-direct {v5, v6, v3, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 154
    .line 155
    .line 156
    invoke-static {p1, v1, v5, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 157
    .line 158
    .line 159
    :cond_2
    iget-object v3, p0, LSa/d0;->h:Ljava/lang/String;

    .line 160
    .line 161
    if-nez v3, :cond_3

    .line 162
    .line 163
    iget-object v3, p0, LSa/d0;->i:Ljava/lang/String;

    .line 164
    .line 165
    if-eqz v3, :cond_4

    .line 166
    .line 167
    :cond_3
    new-instance v3, Lcom/apple/android/music/settings2/fragment/h;

    .line 168
    .line 169
    iget-object v2, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->g:LF7/g;

    .line 170
    .line 171
    invoke-direct {v3, p0, v2}, Lcom/apple/android/music/settings2/fragment/h;-><init>(LSa/d0;LF7/g;)V

    .line 172
    .line 173
    .line 174
    new-instance p0, LH0/h;

    .line 175
    .line 176
    const v2, 0x566f57a6

    .line 177
    .line 178
    .line 179
    invoke-direct {p0, v2, v3, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 180
    .line 181
    .line 182
    invoke-static {p1, v1, p0, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 183
    .line 184
    .line 185
    :cond_4
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 186
    .line 187
    return-object p0

    .line 188
    :pswitch_2
    check-cast v3, Landroidx/lifecycle/MutableLiveData;

    .line 189
    .line 190
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;

    .line 191
    .line 192
    check-cast v2, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 193
    .line 194
    invoke-static {v2, v3, p1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->a(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)Lkotlin/Unit;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :pswitch_3
    check-cast p1, Lz0/S;

    .line 200
    .line 201
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 202
    .line 203
    const-string p0, "$this$DisposableEffect"

    .line 204
    .line 205
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    check-cast v2, Lz0/t0;

    .line 209
    .line 210
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    check-cast p0, Ljava/lang/Boolean;

    .line 215
    .line 216
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 217
    .line 218
    .line 219
    check-cast v3, Lz0/t0;

    .line 220
    .line 221
    invoke-interface {v3, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    new-instance p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$c;

    .line 225
    .line 226
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 227
    .line 228
    .line 229
    return-object p0

    .line 230
    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    .line 231
    .line 232
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 233
    .line 234
    .line 235
    move-result p0

    .line 236
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 237
    .line 238
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/x1;

    .line 239
    .line 240
    move-object v4, v3

    .line 241
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 242
    .line 243
    invoke-direct {p1, v4, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/x1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;ZLkotlin/coroutines/Continuation;)V

    .line 244
    .line 245
    .line 246
    check-cast v2, LNj/G;

    .line 247
    .line 248
    invoke-static {v2, v1, v1, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 252
    .line 253
    .line 254
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SHOW_ON_PROFILE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 255
    .line 256
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 257
    .line 258
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    const/4 v9, 0x0

    .line 263
    const/4 v10, 0x0

    .line 264
    const-string v7, "contextualAction"

    .line 265
    .line 266
    const/16 v11, 0x1e8

    .line 267
    .line 268
    invoke-static/range {v4 .. v11}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 269
    .line 270
    .line 271
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 272
    .line 273
    return-object p0

    .line 274
    :pswitch_5
    check-cast p1, Lz0/S;

    .line 275
    .line 276
    check-cast v2, LI/C0;

    .line 277
    .line 278
    iget-object p0, v2, LI/C0;->j:LM0/q;

    .line 279
    .line 280
    check-cast v3, LI/C0;

    .line 281
    .line 282
    invoke-virtual {p0, v3}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    new-instance p0, LI/L0;

    .line 286
    .line 287
    invoke-direct {p0, v2, v3}, LI/L0;-><init>(LI/C0;LI/C0;)V

    .line 288
    .line 289
    .line 290
    return-object p0

    .line 291
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
