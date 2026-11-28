.class public final synthetic Lcom/apple/android/music/player/fragment/y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/y0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x4

    .line 2
    check-cast p1, Ljava/lang/Boolean;

    .line 3
    .line 4
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/y0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionList()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_7

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const-string v3, "songViewBinding"

    .line 26
    .line 27
    if-eqz v1, :cond_6

    .line 28
    .line 29
    iget-object v1, v1, Lq8/la;->c0:Lq8/R0;

    .line 30
    .line 31
    iget-object v1, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 32
    .line 33
    const v4, 0x7f0a0858

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 41
    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Z1(Lcom/apple/android/music/player/viewmodel/EmojiBar;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_8

    .line 54
    .line 55
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 56
    .line 57
    if-eqz p1, :cond_5

    .line 58
    .line 59
    iget-object p1, p1, Lq8/la;->c0:Lq8/R0;

    .line 60
    .line 61
    iget-object p1, p1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v1, "requireContext(...)"

    .line 72
    .line 73
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    new-instance v1, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 77
    .line 78
    invoke-direct {v1, p1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;-><init>(Landroid/content/Context;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v4}, Landroid/view/View;->setId(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getCurrentUsersReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-eqz p1, :cond_1

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-eqz p1, :cond_1

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    goto :goto_0

    .line 105
    :cond_1
    move-object p1, v2

    .line 106
    :goto_0
    invoke-virtual {v1, p1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->setSelectedEmoji(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 110
    .line 111
    if-eqz p1, :cond_4

    .line 112
    .line 113
    iget-object p1, p1, Lq8/la;->c0:Lq8/R0;

    .line 114
    .line 115
    iget-object p1, p1, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 116
    .line 117
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 121
    .line 122
    if-eqz p1, :cond_3

    .line 123
    .line 124
    iget-object p1, p1, Lq8/la;->c0:Lq8/R0;

    .line 125
    .line 126
    iget-object p1, p1, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 127
    .line 128
    const-string v4, "bubbleTipCard"

    .line 129
    .line 130
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    new-instance v4, Lcom/apple/android/music/player/fragment/G0;

    .line 134
    .line 135
    invoke-direct {v4, p0}, Lcom/apple/android/music/player/fragment/G0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, v4}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 139
    .line 140
    .line 141
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 142
    .line 143
    if-eqz p1, :cond_2

    .line 144
    .line 145
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/Q;

    .line 146
    .line 147
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/Q;-><init>(Ljava/lang/Object;I)V

    .line 148
    .line 149
    .line 150
    iget-object p1, p1, Lq8/la;->e0:Landroid/widget/FrameLayout;

    .line 151
    .line 152
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->getOnEmojiBarEmojiSelectedLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    new-instance v3, LY9/g;

    .line 164
    .line 165
    invoke-direct {v3, p0, v0, v1}, LY9/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    new-instance p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0;

    .line 169
    .line 170
    invoke-direct {p0, v3}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1, v2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    throw v2

    .line 181
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v2

    .line 185
    :cond_4
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    throw v2

    .line 189
    :cond_5
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw v2

    .line 193
    :cond_6
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw v2

    .line 197
    :cond_7
    new-instance p1, Lcom/apple/android/music/common/ReactionsFragment;

    .line 198
    .line 199
    invoke-direct {p1}, Lcom/apple/android/music/common/ReactionsFragment;-><init>()V

    .line 200
    .line 201
    .line 202
    new-instance v0, Landroid/os/Bundle;

    .line 203
    .line 204
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getTrack()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    const-string v2, "mediaentity_item"

    .line 216
    .line 217
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 218
    .line 219
    .line 220
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 221
    .line 222
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPlaylistItemPersistentId()J

    .line 223
    .line 224
    .line 225
    move-result-wide v1

    .line 226
    const-string v3, "medialibrary_playlist_item_pid"

    .line 227
    .line 228
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getPlaylistPersistentId()J

    .line 236
    .line 237
    .line 238
    move-result-wide v1

    .line 239
    const-string v3, "medialibrary_pid"

    .line 240
    .line 241
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    const-string v1, "reactions"

    .line 252
    .line 253
    invoke-virtual {p1, v0, v1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    new-instance p1, LS/E1;

    .line 257
    .line 258
    const/4 v0, 0x1

    .line 259
    invoke-direct {p1, p0, v0}, LS/E1;-><init>(Ljava/lang/Object;I)V

    .line 260
    .line 261
    .line 262
    const-string v0, "reaction_fragment"

    .line 263
    .line 264
    invoke-static {p0, v0, p1}, Lk8/V;->e(Landroidx/fragment/app/o;Ljava/lang/String;Loi/p;)V

    .line 265
    .line 266
    .line 267
    :cond_8
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 268
    .line 269
    return-object p0
.end method
