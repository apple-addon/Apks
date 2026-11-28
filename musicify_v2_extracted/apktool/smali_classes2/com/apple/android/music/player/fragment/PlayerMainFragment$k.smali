.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 10

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x5

    .line 3
    filled-new-array {v0, v1}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object p2, p2, Lz3/F$b;->a:Lz3/q;

    .line 8
    .line 9
    invoke-virtual {p2, v2}, Lz3/q;->a([I)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v2, :cond_7

    .line 17
    .line 18
    invoke-interface {p1}, Lz3/F;->getPlaybackState()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    invoke-static {v2, v5}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget v5, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Q:I

    .line 31
    .line 32
    const/4 v6, 0x1

    .line 33
    if-eq v5, v2, :cond_0

    .line 34
    .line 35
    move v5, v6

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v5, v4

    .line 38
    :goto_0
    iput v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Q:I

    .line 39
    .line 40
    iget-object v7, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 41
    .line 42
    iput v2, v7, Lcom/apple/android/music/player/Y0;->d:I

    .line 43
    .line 44
    const/16 v2, 0x146

    .line 45
    .line 46
    invoke-virtual {v7, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v3}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget-object v7, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 56
    .line 57
    if-eqz v7, :cond_2

    .line 58
    .line 59
    invoke-virtual {v2}, LJ4/B;->getCurrentPosition()J

    .line 60
    .line 61
    .line 62
    move-result-wide v8

    .line 63
    iget-boolean v2, v7, Lcom/apple/android/music/player/e1;->X:Z

    .line 64
    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    iput-wide v8, v7, Lcom/apple/android/music/player/e1;->b0:J

    .line 69
    .line 70
    iget-object v2, v7, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 71
    .line 72
    long-to-int v7, v8

    .line 73
    div-int/lit16 v7, v7, 0x3e8

    .line 74
    .line 75
    iput v7, v2, Lcom/apple/android/music/player/Y0;->b:I

    .line 76
    .line 77
    const/16 v7, 0x7a

    .line 78
    .line 79
    invoke-virtual {v2, v7}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 80
    .line 81
    .line 82
    const/16 v7, 0x1c0

    .line 83
    .line 84
    invoke-virtual {v2, v7}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 85
    .line 86
    .line 87
    const/16 v7, 0x7b

    .line 88
    .line 89
    invoke-virtual {v2, v7}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 90
    .line 91
    .line 92
    const/16 v7, 0x1c1

    .line 93
    .line 94
    invoke-virtual {v2, v7}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 95
    .line 96
    .line 97
    :cond_2
    :goto_1
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 98
    .line 99
    iget-object v7, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 100
    .line 101
    iput-object v7, v2, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 102
    .line 103
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 104
    .line 105
    invoke-virtual {v2, v7}, Lq8/Z4;->s0(Lcom/apple/android/music/player/Y0;)V

    .line 106
    .line 107
    .line 108
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 109
    .line 110
    invoke-static {p1, v2}, Lcom/apple/android/music/player/f1;->j(Lz3/F;Lcom/apple/android/music/player/Y0;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v3}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    const/16 v7, 0x10e

    .line 118
    .line 119
    if-eqz v2, :cond_5

    .line 120
    .line 121
    invoke-virtual {v2}, LJ4/B;->g()Landroid/os/Bundle;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    iget-object v8, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 126
    .line 127
    const-string v9, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 128
    .line 129
    invoke-virtual {v2, v9, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    invoke-virtual {v8, v9}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 134
    .line 135
    .line 136
    iget-object v8, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 137
    .line 138
    const-string v9, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"

    .line 139
    .line 140
    invoke-virtual {v2, v9, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 141
    .line 142
    .line 143
    invoke-virtual {v8, v7}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    const-string v7, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE"

    .line 147
    .line 148
    const/4 v8, 0x3

    .line 149
    invoke-virtual {v2, v7, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_4

    .line 154
    .line 155
    if-ne v2, v6, :cond_3

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_3
    move v2, v4

    .line 159
    goto :goto_3

    .line 160
    :cond_4
    :goto_2
    move v2, v6

    .line 161
    :goto_3
    iget-object v7, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 162
    .line 163
    iput-boolean v2, v7, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_5
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 167
    .line 168
    invoke-virtual {v2, v4}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 169
    .line 170
    .line 171
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 172
    .line 173
    invoke-virtual {v2, v7}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 174
    .line 175
    .line 176
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 177
    .line 178
    iput-boolean v4, v2, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 179
    .line 180
    :goto_4
    if-eqz v5, :cond_7

    .line 181
    .line 182
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 183
    .line 184
    iget v2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 185
    .line 186
    if-eq v2, v6, :cond_6

    .line 187
    .line 188
    const/4 v5, 0x2

    .line 189
    if-eq v2, v5, :cond_6

    .line 190
    .line 191
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->e()V

    .line 194
    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_6
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b0:Ljava/util/LinkedList;

    .line 198
    .line 199
    new-instance v5, Lcom/apple/android/music/player/fragment/t0;

    .line 200
    .line 201
    invoke-direct {v5, p0}, Lcom/apple/android/music/player/fragment/t0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2, v5}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    :cond_7
    :goto_5
    iget-object p0, p2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 208
    .line 209
    const/16 v2, 0x9

    .line 210
    .line 211
    invoke-virtual {p0, v2}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 212
    .line 213
    .line 214
    move-result p0

    .line 215
    if-eqz p0, :cond_8

    .line 216
    .line 217
    invoke-interface {p1}, Lz3/F;->getShuffleModeEnabled()Z

    .line 218
    .line 219
    .line 220
    move-result p0

    .line 221
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 222
    .line 223
    iget-boolean v6, v5, Lcom/apple/android/music/player/Y0;->x:Z

    .line 224
    .line 225
    if-eq p0, v6, :cond_8

    .line 226
    .line 227
    iput-boolean p0, v5, Lcom/apple/android/music/player/Y0;->x:Z

    .line 228
    .line 229
    :cond_8
    iget-object p0, p2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 230
    .line 231
    const/16 v5, 0x8

    .line 232
    .line 233
    invoke-virtual {p0, v5}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    if-eqz p0, :cond_9

    .line 238
    .line 239
    invoke-interface {p1}, Lz3/F;->getRepeatMode()I

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    iget-object v6, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 244
    .line 245
    iget v7, v6, Lcom/apple/android/music/player/Y0;->H:I

    .line 246
    .line 247
    if-eq p0, v7, :cond_9

    .line 248
    .line 249
    iput p0, v6, Lcom/apple/android/music/player/Y0;->H:I

    .line 250
    .line 251
    :cond_9
    filled-new-array {v0, v1, v2, v4, v5}, [I

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-virtual {p2, p0}, Lz3/q;->a([I)Z

    .line 256
    .line 257
    .line 258
    move-result p0

    .line 259
    if-eqz p0, :cond_a

    .line 260
    .line 261
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 262
    .line 263
    invoke-static {p1, p0}, Lcom/apple/android/music/player/f1;->j(Lz3/F;Lcom/apple/android/music/player/Y0;)V

    .line 264
    .line 265
    .line 266
    :cond_a
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 8

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p1}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    cmpl-float v2, v0, v2

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    if-lez v2, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/android/music/player/g1;->f(Lcom/apple/android/music/model/PlaybackItem;FLcom/apple/android/music/model/PlaybackItem;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v3

    .line 27
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 28
    .line 29
    invoke-static {v1, v2}, Lcom/apple/android/music/player/f1;->h(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    if-eqz v0, :cond_8

    .line 36
    .line 37
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/player/P;->a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {v1}, LJ4/B;->getDuration()J

    .line 48
    .line 49
    .line 50
    move-result-wide v4

    .line 51
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    cmp-long v2, v4, v6

    .line 57
    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 61
    .line 62
    invoke-virtual {v1}, LJ4/B;->getDuration()J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    const-wide/16 v6, 0x3e8

    .line 67
    .line 68
    div-long/2addr v4, v6

    .line 69
    long-to-int v1, v4

    .line 70
    iput v1, v2, Lcom/apple/android/music/player/Y0;->c:I

    .line 71
    .line 72
    const/16 v1, 0x7a

    .line 73
    .line 74
    invoke-virtual {v2, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 75
    .line 76
    .line 77
    const/16 v1, 0x1c0

    .line 78
    .line 79
    invoke-virtual {v2, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 80
    .line 81
    .line 82
    const/16 v1, 0x7b

    .line 83
    .line 84
    invoke-virtual {v2, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 85
    .line 86
    .line 87
    const/16 v1, 0x1c1

    .line 88
    .line 89
    invoke-virtual {v2, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 90
    .line 91
    .line 92
    :cond_2
    invoke-static {p1}, Lcom/apple/android/music/player/P;->a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->L:Lcom/apple/android/music/model/BaseContentItem;

    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 99
    .line 100
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;

    .line 101
    .line 102
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/player/f1;->d(Lz3/y;Lcom/apple/android/music/model/PlaybackItem;LDh/e;)Lcom/apple/android/music/model/PlaybackItem;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 107
    .line 108
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 109
    .line 110
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 111
    .line 112
    if-eqz v1, :cond_4

    .line 113
    .line 114
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->L:Lcom/apple/android/music/model/BaseContentItem;

    .line 115
    .line 116
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 117
    .line 118
    if-eqz p1, :cond_3

    .line 119
    .line 120
    const-string v4, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 121
    .line 122
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput p1, v1, Lcom/apple/android/music/player/e1;->a0:I

    .line 127
    .line 128
    :cond_3
    iput-object v2, v1, Lcom/apple/android/music/common/r;->j:Lcom/apple/android/music/model/BaseContentItem;

    .line 129
    .line 130
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 131
    .line 132
    if-eqz p1, :cond_7

    .line 133
    .line 134
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 135
    .line 136
    invoke-virtual {p1, v1}, Lq8/Z4;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 140
    .line 141
    if-nez p1, :cond_5

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_5
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    const/4 v1, 0x2

    .line 149
    if-eq p1, v1, :cond_6

    .line 150
    .line 151
    const/4 v1, 0x3

    .line 152
    if-eq p1, v1, :cond_6

    .line 153
    .line 154
    const/4 v1, 0x4

    .line 155
    if-eq p1, v1, :cond_6

    .line 156
    .line 157
    const/4 v1, 0x6

    .line 158
    if-eq p1, v1, :cond_6

    .line 159
    .line 160
    const/high16 p1, 0x3f800000    # 1.0f

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_6
    const p1, 0x3fe38e39

    .line 164
    .line 165
    .line 166
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 167
    .line 168
    iget-object v1, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 169
    .line 170
    iget-object v1, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 171
    .line 172
    invoke-virtual {v1, p1}, Lcom/apple/android/music/player/NowPlayingContentView;->setVideoThumbnailAspectRatio(F)V

    .line 173
    .line 174
    .line 175
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 176
    .line 177
    invoke-virtual {p1, v0}, Lq8/Z4;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 178
    .line 179
    .line 180
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 181
    .line 182
    iget-object p1, p1, Lq8/Z4;->a0:Lq8/V9;

    .line 183
    .line 184
    iget-object p1, p1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 185
    .line 186
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    const v0, 0x7f1406e3

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 198
    .line 199
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 212
    .line 213
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 214
    .line 215
    iget-object v0, v0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 216
    .line 217
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 218
    .line 219
    .line 220
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 221
    .line 222
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 223
    .line 224
    .line 225
    :cond_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    if-eqz p1, :cond_8

    .line 230
    .line 231
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    if-nez p1, :cond_8

    .line 240
    .line 241
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    const-string v0, "actionsheet"

    .line 246
    .line 247
    invoke-virtual {p1, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    check-cast p1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 252
    .line 253
    if-eqz p1, :cond_8

    .line 254
    .line 255
    invoke-static {p1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 256
    .line 257
    .line 258
    :cond_8
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    if-eqz p1, :cond_9

    .line 263
    .line 264
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 265
    .line 266
    invoke-virtual {p1}, LJ4/B;->g()Landroid/os/Bundle;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    const-string v2, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 271
    .line 272
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 277
    .line 278
    .line 279
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 280
    .line 281
    invoke-static {p1, p0}, Lcom/apple/android/music/player/f1;->j(Lz3/F;Lcom/apple/android/music/player/Y0;)V

    .line 282
    .line 283
    .line 284
    :cond_9
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 7

    .line 1
    iget v0, p1, Lz3/W;->a:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 6
    .line 7
    if-eqz v1, :cond_7

    .line 8
    .line 9
    iget-object v1, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 10
    .line 11
    iget-object v1, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :cond_0
    const/high16 v2, 0x3f800000    # 1.0f

    .line 18
    .line 19
    if-eqz v0, :cond_6

    .line 20
    .line 21
    iget v3, p1, Lz3/W;->b:I

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    int-to-float v0, v0

    .line 27
    iget p1, p1, Lz3/W;->c:F

    .line 28
    .line 29
    mul-float/2addr v0, p1

    .line 30
    int-to-float p1, v3

    .line 31
    div-float/2addr v0, p1

    .line 32
    cmpl-float p1, v0, v2

    .line 33
    .line 34
    if-ltz p1, :cond_2

    .line 35
    .line 36
    const p1, 0x3fe38e39

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    move p1, v0

    .line 41
    :goto_0
    invoke-virtual {v1}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    int-to-float v1, v1

    .line 50
    mul-float v3, v1, p1

    .line 51
    .line 52
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    new-instance v4, Landroid/graphics/Matrix;

    .line 57
    .line 58
    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 59
    .line 60
    .line 61
    cmpl-float v5, v0, p1

    .line 62
    .line 63
    const/high16 v6, 0x40000000    # 2.0f

    .line 64
    .line 65
    if-lez v5, :cond_3

    .line 66
    .line 67
    div-float/2addr v0, p1

    .line 68
    int-to-float v3, v3

    .line 69
    div-float/2addr v3, v6

    .line 70
    div-float/2addr v1, v6

    .line 71
    invoke-virtual {v4, v0, v2, v3, v1}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    cmpg-float v5, v0, p1

    .line 76
    .line 77
    if-gez v5, :cond_4

    .line 78
    .line 79
    div-float v0, p1, v0

    .line 80
    .line 81
    int-to-float v3, v3

    .line 82
    div-float/2addr v3, v6

    .line 83
    div-float/2addr v1, v6

    .line 84
    invoke-virtual {v4, v2, v0, v3, v1}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    invoke-virtual {v4, v2, v2}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 89
    .line 90
    .line 91
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 92
    .line 93
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 94
    .line 95
    iget-object v0, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0, v4}, Landroid/view/TextureView;->setTransform(Landroid/graphics/Matrix;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 105
    .line 106
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 107
    .line 108
    iget-object v0, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 109
    .line 110
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/NowPlayingContentView;->setVideoAspectRatio(F)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 114
    .line 115
    iget-object p1, p1, Lq8/Z4;->a0:Lq8/V9;

    .line 116
    .line 117
    iget-object p1, p1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 118
    .line 119
    const/4 v0, 0x1

    .line 120
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/NowPlayingContentView;->setVideoEnabled(Z)V

    .line 121
    .line 122
    .line 123
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 124
    .line 125
    iget-object p0, p0, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 126
    .line 127
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 128
    .line 129
    sget-object v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d0:Landroid/graphics/Bitmap;

    .line 130
    .line 131
    if-ne p1, v0, :cond_5

    .line 132
    .line 133
    return-void

    .line 134
    :cond_5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_6
    :goto_2
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/NowPlayingContentView;->setVideoAspectRatio(F)V

    .line 139
    .line 140
    .line 141
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 142
    .line 143
    iget-object p0, p0, Lq8/Z4;->a0:Lq8/V9;

    .line 144
    .line 145
    iget-object p0, p0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 146
    .line 147
    const/4 p1, 0x0

    .line 148
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/NowPlayingContentView;->setVideoEnabled(Z)V

    .line 149
    .line 150
    .line 151
    :cond_7
    :goto_3
    return-void
.end method
