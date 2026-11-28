.class public final synthetic LCk/l0;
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
    iput p2, p0, LCk/l0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/l0;->b:Ljava/lang/Object;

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
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LCk/l0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LCk/l0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 11
    .line 12
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 13
    .line 14
    invoke-static {v2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext$makeWebContainerPageContentsHandlerFactory$1;->b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 20
    .line 21
    const-string p0, "description"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Lcom/apple/android/music/ui/modal/i1;

    .line 27
    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/ui/modal/i1;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget p1, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 32
    .line 33
    check-cast v2, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 34
    .line 35
    invoke-virtual {v2, p0}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_1
    check-cast p1, LU0/c;

    .line 42
    .line 43
    check-cast v2, Loi/a;

    .line 44
    .line 45
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/utils/StoreListener$b;

    .line 52
    .line 53
    const-string p0, "signInData"

    .line 54
    .line 55
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    check-cast v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 59
    .line 60
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->setUserName(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->setPassword(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_3
    check-cast p1, LA7/b;

    .line 81
    .line 82
    const-string p0, "label"

    .line 83
    .line 84
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    new-instance v5, Landroid/os/Bundle;

    .line 88
    .line 89
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 90
    .line 91
    .line 92
    iget-object p0, p1, LA7/b;->a:Ljava/lang/String;

    .line 93
    .line 94
    const-string p1, "adamId"

    .line 95
    .line 96
    invoke-virtual {v5, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string p0, "intent_key_content_type"

    .line 100
    .line 101
    const/16 p1, 0x2d

    .line 102
    .line 103
    invoke-virtual {v5, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 104
    .line 105
    .line 106
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 107
    .line 108
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    const/4 v6, 0x0

    .line 113
    const/4 v7, 0x0

    .line 114
    const v4, 0x7f0a02cc

    .line 115
    .line 116
    .line 117
    const/16 v8, 0xc

    .line 118
    .line 119
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 120
    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_4
    check-cast p1, Lr9/d;

    .line 126
    .line 127
    iget-object p0, p1, Lr9/d;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 128
    .line 129
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 130
    .line 131
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getEndCollabLiveData()Landroidx/lifecycle/H;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 146
    .line 147
    if-eqz p0, :cond_0

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 150
    .line 151
    .line 152
    :cond_0
    iget-object p0, p1, Lr9/d;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 153
    .line 154
    if-nez p0, :cond_2

    .line 155
    .line 156
    iget-object p1, p1, Lr9/d;->b:Ljava/lang/Long;

    .line 157
    .line 158
    if-eqz p1, :cond_2

    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 161
    .line 162
    .line 163
    move-result-wide v3

    .line 164
    const-wide/16 v5, 0x0

    .line 165
    .line 166
    cmp-long v1, v3, v5

    .line 167
    .line 168
    if-gtz v1, :cond_1

    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    new-instance v1, Landroid/os/Bundle;

    .line 176
    .line 177
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 178
    .line 179
    .line 180
    const-string v3, "endCollab"

    .line 181
    .line 182
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 186
    .line 187
    .line 188
    move-result-wide v3

    .line 189
    const-string p1, "collab_new_PID"

    .line 190
    .line 191
    invoke-virtual {v1, p1, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->setResultBundle(Landroid/os/Bundle;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v2}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 198
    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_2
    :goto_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0

    .line 207
    :pswitch_5
    check-cast p1, Ljava/lang/Throwable;

    .line 208
    .line 209
    check-cast v2, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;

    .line 210
    .line 211
    iput-object v1, v2, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->h:LNj/J0;

    .line 212
    .line 213
    if-nez p1, :cond_3

    .line 214
    .line 215
    new-instance p0, Landroid/os/Handler;

    .line 216
    .line 217
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 222
    .line 223
    .line 224
    new-instance p1, LT4/C;

    .line 225
    .line 226
    invoke-direct {p1, v2, v0}, LT4/C;-><init>(Ljava/lang/Object;I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 230
    .line 231
    .line 232
    goto :goto_2

    .line 233
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 237
    .line 238
    return-object p0

    .line 239
    :pswitch_6
    check-cast p1, LV0/M;

    .line 240
    .line 241
    const-string p0, "$this$graphicsLayer"

    .line 242
    .line 243
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    check-cast v2, LCk/r0;

    .line 247
    .line 248
    iget-object p0, v2, LCk/K;->t:LI/c;

    .line 249
    .line 250
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    check-cast p0, LU0/c;

    .line 255
    .line 256
    iget-wide v0, p0, LU0/c;->a:J

    .line 257
    .line 258
    const/16 p0, 0x20

    .line 259
    .line 260
    shr-long/2addr v0, p0

    .line 261
    long-to-int p0, v0

    .line 262
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 263
    .line 264
    .line 265
    move-result p0

    .line 266
    invoke-interface {p1, p0}, LV0/M;->L1(F)V

    .line 267
    .line 268
    .line 269
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 270
    .line 271
    return-object p0

    .line 272
    nop

    .line 273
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
