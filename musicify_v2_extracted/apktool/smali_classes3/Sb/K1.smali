.class public final synthetic LSb/K1;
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
    iput p2, p0, LSb/K1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/K1;->b:Ljava/lang/Object;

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
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LSb/K1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LSb/K1;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    check-cast v2, Lo0/o;

    .line 17
    .line 18
    iget-object p1, v2, Lo0/o;->g0:Lo0/o$a;

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, v2, Lo0/o;->c0:Loi/l;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object p1, v2, Lo0/o;->g0:Lo0/o$a;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iput-boolean p0, p1, Lo0/o$a;->c:Z

    .line 35
    .line 36
    :cond_2
    invoke-static {v2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 41
    .line 42
    .line 43
    invoke-static {v2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, Lo1/s;->a(Lo1/r;)V

    .line 51
    .line 52
    .line 53
    move v0, v1

    .line 54
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :pswitch_0
    check-cast p1, LO1/l;

    .line 60
    .line 61
    iget-wide p0, p1, LO1/l;->a:J

    .line 62
    .line 63
    const-wide v0, 0xffffffffL

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    and-long/2addr p0, v0

    .line 69
    long-to-int p0, p0

    .line 70
    check-cast v2, Lz0/r0;

    .line 71
    .line 72
    invoke-interface {v2, p0}, Lz0/r0;->f(I)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :pswitch_1
    check-cast v2, Ljava/util/List;

    .line 79
    .line 80
    check-cast p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;

    .line 81
    .line 82
    invoke-static {v2, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->e(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :pswitch_2
    check-cast p1, LP9/a;

    .line 88
    .line 89
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 90
    .line 91
    const-string p0, "appEvent"

    .line 92
    .line 93
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lcom/apple/android/music/viewmodel/e;->SOCIAL_PROFILE_BLOCK_STATUS_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 97
    .line 98
    iget-object p1, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 99
    .line 100
    if-eq p1, p0, :cond_3

    .line 101
    .line 102
    sget-object p0, Lcom/apple/android/music/viewmodel/e;->SOCIAL_PROFILE_FOLLOWER_REMOVED:Lcom/apple/android/music/viewmodel/e;

    .line 103
    .line 104
    if-ne p1, p0, :cond_4

    .line 105
    .line 106
    :cond_3
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0, v1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V

    .line 113
    .line 114
    .line 115
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0

    .line 118
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 121
    .line 122
    if-eqz p1, :cond_5

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 125
    .line 126
    .line 127
    :cond_5
    if-eqz p1, :cond_6

    .line 128
    .line 129
    check-cast v2, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 130
    .line 131
    iget-object p0, v2, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 132
    .line 133
    if-eqz p0, :cond_6

    .line 134
    .line 135
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onPersistentIdUpdated(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 136
    .line 137
    .line 138
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_4
    check-cast p1, [I

    .line 142
    .line 143
    const-string p0, "gradientToUse"

    .line 144
    .line 145
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    new-instance p0, Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 151
    .line 152
    .line 153
    array-length v3, p1

    .line 154
    move v4, v0

    .line 155
    :goto_1
    if-ge v4, v3, :cond_8

    .line 156
    .line 157
    aget v5, p1, v4

    .line 158
    .line 159
    move-object v6, v2

    .line 160
    check-cast v6, Lcom/apple/android/music/player/A;

    .line 161
    .line 162
    iget-object v6, v6, Lcom/apple/android/music/player/A;->Y:[I

    .line 163
    .line 164
    aget v6, v6, v0

    .line 165
    .line 166
    if-eq v5, v6, :cond_7

    .line 167
    .line 168
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    :cond_7
    add-int/2addr v4, v1

    .line 176
    goto :goto_1

    .line 177
    :cond_8
    return-object p0

    .line 178
    :pswitch_5
    check-cast p1, Landroid/view/View;

    .line 179
    .line 180
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 181
    .line 182
    const p0, 0x7f0a0056

    .line 183
    .line 184
    .line 185
    const/4 p1, 0x0

    .line 186
    check-cast v2, Lcom/apple/android/music/common/MainActivity;

    .line 187
    .line 188
    const/4 v0, 0x6

    .line 189
    invoke-static {v2, p0, p1, v0}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 190
    .line 191
    .line 192
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 193
    .line 194
    return-object p0

    .line 195
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 196
    .line 197
    check-cast p1, Landroidx/paging/T;

    .line 198
    .line 199
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->s1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Landroidx/paging/T;)Lkotlin/Unit;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0

    .line 204
    :pswitch_7
    check-cast p1, Ljava/lang/String;

    .line 205
    .line 206
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 207
    .line 208
    const-string p0, "newVal"

    .line 209
    .line 210
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 214
    .line 215
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setTitleToShow(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_8
    check-cast p1, Lkotlin/Unit;

    .line 226
    .line 227
    sget p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 228
    .line 229
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 230
    .line 231
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->reload()V

    .line 232
    .line 233
    .line 234
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
    .line 236
    return-object p0

    .line 237
    :pswitch_9
    check-cast p1, Ljava/lang/Integer;

    .line 238
    .line 239
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    check-cast v2, LU/t;

    .line 244
    .line 245
    invoke-static {v2, p0}, LU/B;->F(LU/t;I)LU/A;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    return-object p0

    .line 250
    :pswitch_a
    move-object v0, p1

    .line 251
    check-cast v0, LX0/e;

    .line 252
    .line 253
    const-string p0, "$this$onDrawBehind"

    .line 254
    .line 255
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    move-object v1, v2

    .line 259
    check-cast v1, LV0/Z;

    .line 260
    .line 261
    const/4 v8, 0x0

    .line 262
    const/4 v9, 0x0

    .line 263
    const-wide/16 v2, 0x0

    .line 264
    .line 265
    const-wide/16 v4, 0x0

    .line 266
    .line 267
    const/4 v6, 0x0

    .line 268
    const/4 v7, 0x0

    .line 269
    const/16 v10, 0x7e

    .line 270
    .line 271
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 272
    .line 273
    .line 274
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 275
    .line 276
    return-object p0

    .line 277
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
