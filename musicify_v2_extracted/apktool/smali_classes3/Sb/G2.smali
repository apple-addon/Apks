.class public final synthetic LSb/G2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSb/G2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/G2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSb/G2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LSb/G2;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LSb/G2;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LSb/G2;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lg0/b;

    .line 12
    .line 13
    iget-object p0, v2, Lg0/b;->c:Loi/a;

    .line 14
    .line 15
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lm1/A;

    .line 20
    .line 21
    check-cast v1, Li0/h;

    .line 22
    .line 23
    invoke-interface {v1, p0}, Li0/h;->I(Lm1/A;)LU0/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-wide/16 v1, 0x0

    .line 28
    .line 29
    invoke-interface {p0, v1, v2}, Lm1/A;->I(J)J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    invoke-virtual {v0, v1, v2}, LU0/d;->k(J)LU0/d;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :pswitch_0
    check-cast v1, Lz0/t0;

    .line 39
    .line 40
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-interface {v1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 46
    .line 47
    iput-boolean v0, v2, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g:Z

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/c;->dismissAllowingStateLoss()V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_1
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 56
    .line 57
    check-cast v1, Lz0/t0;

    .line 58
    .line 59
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 64
    .line 65
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 66
    .line 67
    if-nez p0, :cond_0

    .line 68
    .line 69
    goto/16 :goto_3

    .line 70
    .line 71
    :cond_0
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const/4 v3, 0x0

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 79
    .line 80
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTION_SHEET:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-static {v1, v4, v5, v6, v3}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    const/4 v4, 0x0

    .line 98
    if-ne v1, v0, :cond_2

    .line 99
    .line 100
    move v1, v0

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    move v1, v4

    .line 103
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 108
    .line 109
    if-eqz v6, :cond_3

    .line 110
    .line 111
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    move-object v5, v3

    .line 115
    :goto_1
    if-eqz v5, :cond_4

    .line 116
    .line 117
    invoke-virtual {v5, v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setStrictLibraryInstance(Z)V

    .line 118
    .line 119
    .line 120
    :cond_4
    invoke-virtual {p0, v3, v4}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    instance-of v5, p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 125
    .line 126
    if-eqz v5, :cond_5

    .line 127
    .line 128
    move-object v3, p0

    .line 129
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 130
    .line 131
    :cond_5
    if-eqz v3, :cond_a

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v5}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getActionButtonState()LQj/x0;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-interface {v5}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 146
    .line 147
    iget-object v5, v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 148
    .line 149
    sget-object v6, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$k;->b:[I

    .line 150
    .line 151
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    aget v5, v6, v5

    .line 156
    .line 157
    if-eq v5, v0, :cond_9

    .line 158
    .line 159
    const/4 v6, 0x2

    .line 160
    if-eq v5, v6, :cond_8

    .line 161
    .line 162
    const/4 v6, 0x3

    .line 163
    if-eq v5, v6, :cond_8

    .line 164
    .line 165
    const/4 v6, 0x4

    .line 166
    if-eq v5, v6, :cond_7

    .line 167
    .line 168
    const/4 v3, 0x5

    .line 169
    if-ne v5, v3, :cond_6

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_6
    new-instance p0, Lai/n;

    .line 173
    .line 174
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 175
    .line 176
    .line 177
    throw p0

    .line 178
    :cond_7
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_8
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_9
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 196
    .line 197
    .line 198
    :cond_a
    :goto_2
    new-instance v3, LF9/a$b;

    .line 199
    .line 200
    invoke-direct {v3}, LF9/a$b;-><init>()V

    .line 201
    .line 202
    .line 203
    iput-boolean v1, v3, LF9/a$b;->e:Z

    .line 204
    .line 205
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    invoke-virtual {v5}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    iput-boolean v5, v3, LF9/a$b;->a:Z

    .line 214
    .line 215
    new-instance v5, LF9/a;

    .line 216
    .line 217
    invoke-direct {v5, v3}, LF9/a;-><init>(LF9/a$b;)V

    .line 218
    .line 219
    .line 220
    new-instance v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;

    .line 221
    .line 222
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 223
    .line 224
    .line 225
    iput-boolean v4, v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->b:Z

    .line 226
    .line 227
    iput-object v5, v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->c:LF9/a;

    .line 228
    .line 229
    iput-boolean v1, v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->g:Z

    .line 230
    .line 231
    iput-object p0, v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 232
    .line 233
    iput-boolean v0, v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->i:Z

    .line 234
    .line 235
    invoke-static {v3}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d1(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;)Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 244
    .line 245
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    const-string v1, "actionsheet"

    .line 254
    .line 255
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 259
    .line 260
    return-object p0

    .line 261
    :pswitch_2
    check-cast v2, Loi/l;

    .line 262
    .line 263
    check-cast v1, LA7/b;

    .line 264
    .line 265
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    return-object p0

    .line 271
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
