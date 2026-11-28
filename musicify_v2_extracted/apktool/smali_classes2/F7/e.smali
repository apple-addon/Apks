.class public final synthetic LF7/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LG9/g;Ljava/util/Map;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    iput p1, p0, LF7/e;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LF7/e;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LF7/e;->a:I

    iput-object p1, p0, LF7/e;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LF7/e;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LF7/e;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lw1/L;

    .line 10
    .line 11
    const-string p0, "$this$semantics"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v1, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    sget v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 31
    .line 32
    check-cast v1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const v2, 0x7f1403f9

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2, p1}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-static {v0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 57
    .line 58
    .line 59
    :cond_0
    sget-object p1, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    sget-object v0, Lcom/apple/android/music/utils/s$a;->DEBUG_SETTINGS:Lcom/apple/android/music/utils/s$a;

    .line 66
    .line 67
    const-string v1, "auditSource"

    .line 68
    .line 69
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-wide/16 v1, -0x1

    .line 73
    .line 74
    invoke-virtual {p1, v0, v1, v2, p0}, Lcom/apple/android/music/utils/s;->f(Lcom/apple/android/music/utils/s$a;JZ)V

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_1
    check-cast p1, LSa/e0;

    .line 81
    .line 82
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 83
    .line 84
    const-string p0, "subscription"

    .line 85
    .line 86
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p1, LSa/e0;->a:Ljava/lang/String;

    .line 90
    .line 91
    if-nez p0, :cond_1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    check-cast v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 95
    .line 96
    const/4 p1, 0x1

    .line 97
    iput-boolean p1, v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->c:Z

    .line 98
    .line 99
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    new-instance p1, Lkotlin/Pair;

    .line 104
    .line 105
    const-string v0, "show_subscription_detail"

    .line 106
    .line 107
    invoke-direct {p1, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    filled-new-array {p1}, [Lkotlin/Pair;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    const/4 v5, 0x0

    .line 119
    const/4 v6, 0x0

    .line 120
    const v3, 0x7f0a09c0

    .line 121
    .line 122
    .line 123
    const/16 v7, 0xc

    .line 124
    .line 125
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 126
    .line 127
    .line 128
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :pswitch_2
    check-cast p1, Lz0/S;

    .line 132
    .line 133
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 134
    .line 135
    const-string p0, "$this$DisposableEffect"

    .line 136
    .line 137
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 141
    .line 142
    invoke-static {v1, v0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 143
    .line 144
    .line 145
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/r0;

    .line 146
    .line 147
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 148
    .line 149
    .line 150
    return-object p0

    .line 151
    :pswitch_3
    check-cast p1, Ldk/a;

    .line 152
    .line 153
    const-string p0, "$this$buildSerialDescriptor"

    .line 154
    .line 155
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    check-cast v1, Lbk/a;

    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 164
    .line 165
    iput-object p0, p1, Ldk/a;->b:Ljava/util/List;

    .line 166
    .line 167
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 168
    .line 169
    return-object p0

    .line 170
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 171
    .line 172
    const-string p0, "addOperation"

    .line 173
    .line 174
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getCatalogId()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    if-nez p0, :cond_2

    .line 182
    .line 183
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getCloudID()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    if-nez p0, :cond_2

    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_2
    move-object v5, p0

    .line 194
    check-cast v1, Ljava/util/Map;

    .line 195
    .line 196
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    move-object v7, p0

    .line 201
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 202
    .line 203
    if-nez v7, :cond_3

    .line 204
    .line 205
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_3
    new-instance v2, LK9/g;

    .line 210
    .line 211
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getItemUUID()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    const-string v0, "toString(...)"

    .line 216
    .line 217
    if-nez p0, :cond_4

    .line 218
    .line 219
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    :cond_4
    move-object v3, p0

    .line 231
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getPositionUUID()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    if-nez p0, :cond_5

    .line 236
    .line 237
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    :cond_5
    move-object v4, p0

    .line 249
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-direct/range {v2 .. v7}, LK9/g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 254
    .line 255
    .line 256
    move-object v0, v2

    .line 257
    :goto_1
    return-object v0

    .line 258
    :pswitch_5
    check-cast v1, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 259
    .line 260
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 261
    .line 262
    invoke-static {v1, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->r(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    return-object p0

    .line 267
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
