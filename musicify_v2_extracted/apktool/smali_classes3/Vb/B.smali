.class public final synthetic LVb/B;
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
    iput p2, p0, LVb/B;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVb/B;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    iget-object v4, p0, LVb/B;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LVb/B;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, LU/E;

    .line 14
    .line 15
    sget p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->d:I

    .line 16
    .line 17
    const-string p0, "$this$StackedListScreen"

    .line 18
    .line 19
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$d;

    .line 23
    .line 24
    check-cast v4, Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 25
    .line 26
    invoke-direct {p0, v4}, Lcom/apple/android/music/radio3/RadioScheduleFragment$d;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, LH0/h;

    .line 30
    .line 31
    const v4, 0x2c77cba6

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, v4, p0, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1, v3, v0, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Loa/a;->a:LH0/h;

    .line 41
    .line 42
    invoke-static {p1, v3, p0, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_0
    check-cast p1, LU0/c;

    .line 49
    .line 50
    check-cast v4, Ll0/b1;

    .line 51
    .line 52
    iget-object p0, v4, Ll0/b1;->T:Ll0/l1;

    .line 53
    .line 54
    iget-wide v0, p1, LU0/c;->a:J

    .line 55
    .line 56
    invoke-virtual {p0}, Ll0/l1;->b()Lm1/A;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_0

    .line 61
    .line 62
    invoke-interface {p0}, Lm1/A;->b()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_0

    .line 67
    .line 68
    invoke-interface {p0, v0, v1}, Lm1/A;->i(J)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    :cond_0
    iget-object p0, v4, Ll0/b1;->T:Ll0/l1;

    .line 73
    .line 74
    invoke-virtual {p0, v0, v1, v2}, Ll0/l1;->d(JZ)I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-ltz p0, :cond_1

    .line 79
    .line 80
    iget-object p1, v4, Ll0/b1;->Q:Ll0/m1;

    .line 81
    .line 82
    invoke-static {p0, p0}, LNj/u0;->d(II)J

    .line 83
    .line 84
    .line 85
    move-result-wide v2

    .line 86
    invoke-virtual {p1, v2, v3}, Ll0/m1;->j(J)V

    .line 87
    .line 88
    .line 89
    :cond_1
    iget-object p0, v4, Ll0/b1;->U:Lm0/q;

    .line 90
    .line 91
    sget-object p1, Lb0/F0;->Cursor:Lb0/F0;

    .line 92
    .line 93
    invoke-virtual {p0, p1, v0, v1}, Lm0/q;->z(Lb0/F0;J)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0

    .line 99
    :pswitch_1
    check-cast v4, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;

    .line 100
    .line 101
    check-cast p1, Ljava/lang/Throwable;

    .line 102
    .line 103
    invoke-static {v4, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->a(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 109
    .line 110
    check-cast v4, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 111
    .line 112
    iput-object v3, v4, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->a0:LNj/J0;

    .line 113
    .line 114
    if-nez p1, :cond_2

    .line 115
    .line 116
    new-instance p0, Landroid/os/Handler;

    .line 117
    .line 118
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 123
    .line 124
    .line 125
    new-instance p1, LF6/f;

    .line 126
    .line 127
    invoke-direct {p1, v4, v1}, LF6/f;-><init>(Ljava/lang/Object;I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0

    .line 140
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 141
    .line 142
    const-string p0, "viewModelResult"

    .line 143
    .line 144
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 148
    .line 149
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 153
    .line 154
    check-cast v4, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 155
    .line 156
    if-ne p0, v0, :cond_3

    .line 157
    .line 158
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast p0, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 161
    .line 162
    invoke-virtual {v4, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->D1(Lcom/apple/android/music/storeapi/modelprivate/Response;)V

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_3
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->b:Ljava/lang/Throwable;

    .line 167
    .line 168
    invoke-virtual {v4, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->C1(Ljava/lang/Throwable;)V

    .line 169
    .line 170
    .line 171
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :pswitch_4
    check-cast p1, Lr9/h;

    .line 175
    .line 176
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 177
    .line 178
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->queryPlaylistCollaborators(Z)V

    .line 191
    .line 192
    .line 193
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 197
    .line 198
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 199
    .line 200
    iget-object p0, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y:Landroid/view/View;

    .line 201
    .line 202
    if-eqz p0, :cond_5

    .line 203
    .line 204
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    if-eqz v0, :cond_4

    .line 209
    .line 210
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    invoke-virtual {v4}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    add-int/2addr v1, p1

    .line 225
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 226
    .line 227
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 228
    .line 229
    .line 230
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 231
    .line 232
    return-object p0

    .line 233
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 234
    .line 235
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 236
    .line 237
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw p0

    .line 241
    :cond_5
    const-string p0, "classicalPrestoTooltipViewLayout"

    .line 242
    .line 243
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw v3

    .line 247
    :pswitch_6
    check-cast p1, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;

    .line 248
    .line 249
    sget p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 250
    .line 251
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    check-cast v4, Lz0/t0;

    .line 255
    .line 256
    invoke-interface {v4, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 260
    .line 261
    return-object p0

    .line 262
    :pswitch_7
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 263
    .line 264
    sget p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 265
    .line 266
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    check-cast v4, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 270
    .line 271
    invoke-virtual {v4}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    invoke-virtual {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->refreshFamilyMemberDetails()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v4}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 279
    .line 280
    .line 281
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 282
    .line 283
    return-object p0

    .line 284
    :pswitch_8
    check-cast p1, Lw1/L;

    .line 285
    .line 286
    const-string p0, "$this$semantics"

    .line 287
    .line 288
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    const/4 p0, 0x0

    .line 292
    invoke-static {p1, p0}, Lw1/H;->n(Lw1/L;I)V

    .line 293
    .line 294
    .line 295
    check-cast v4, Ljava/lang/String;

    .line 296
    .line 297
    invoke-static {v4, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 298
    .line 299
    .line 300
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 301
    .line 302
    return-object p0

    .line 303
    :pswitch_data_0
    .packed-switch 0x0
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
