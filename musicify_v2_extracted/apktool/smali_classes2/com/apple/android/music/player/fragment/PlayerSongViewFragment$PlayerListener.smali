.class public final Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "PlayerListener"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(FII)V
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 16
    .line 17
    filled-new-array {v2}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    move v1, v3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v1, v2

    .line 32
    :goto_0
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 33
    .line 34
    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 35
    .line 36
    filled-new-array {v5}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-static {v4, v0, v5}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    move v0, v3

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v0, v2

    .line 49
    :goto_1
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    move v2, v3

    .line 58
    :cond_2
    if-lez p2, :cond_3

    .line 59
    .line 60
    if-gtz p3, :cond_4

    .line 61
    .line 62
    :cond_3
    if-nez v2, :cond_5

    .line 63
    .line 64
    :cond_4
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/player/fragment/m;->M1(FII)V

    .line 65
    .line 66
    .line 67
    :cond_5
    return-void
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 10

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    const/4 v1, 0x5

    .line 8
    filled-new-array {v0, v1}, [I

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object p2, p2, Lz3/F$b;->a:Lz3/q;

    .line 13
    .line 14
    invoke-virtual {p2, v2}, Lz3/q;->a([I)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v2, :cond_4

    .line 22
    .line 23
    invoke-interface {p1}, Lz3/F;->getPlaybackState()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    invoke-static {v2, v5}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 36
    .line 37
    iput v2, v5, Lcom/apple/android/music/player/Y0;->d:I

    .line 38
    .line 39
    const/16 v6, 0x146

    .line 40
    .line 41
    invoke-virtual {v5, v6}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/m;->K1()V

    .line 45
    .line 46
    .line 47
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 48
    .line 49
    iget-object v6, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 50
    .line 51
    iput-object v6, v5, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 52
    .line 53
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    if-eqz v5, :cond_3

    .line 57
    .line 58
    invoke-virtual {v5, v6}, Lq8/la;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    const/4 v5, 0x1

    .line 64
    if-eq v2, v5, :cond_0

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 68
    .line 69
    const v5, 0x7f0a077c

    .line 70
    .line 71
    .line 72
    const-wide/16 v8, 0x64

    .line 73
    .line 74
    invoke-virtual {v2, v5, v8, v9}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-interface {p1}, Lz3/F;->O()Lz3/W;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    const-string v5, "getVideoSize(...)"

    .line 82
    .line 83
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget v5, v2, Lz3/W;->a:I

    .line 87
    .line 88
    iget v6, v2, Lz3/W;->b:I

    .line 89
    .line 90
    iget v2, v2, Lz3/W;->c:F

    .line 91
    .line 92
    invoke-virtual {p0, v2, v5, v6}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->i(FII)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v3}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    const/16 v2, 0x10e

    .line 100
    .line 101
    if-eqz p0, :cond_1

    .line 102
    .line 103
    invoke-virtual {p0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    const-string v5, "getSessionExtras(...)"

    .line 108
    .line 109
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 113
    .line 114
    const-string v6, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 115
    .line 116
    invoke-virtual {p0, v6, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    invoke-virtual {v5, v6}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 121
    .line 122
    .line 123
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 124
    .line 125
    const-string v6, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"

    .line 126
    .line 127
    invoke-virtual {p0, v6, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 128
    .line 129
    .line 130
    invoke-virtual {v5, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 135
    .line 136
    invoke-virtual {p0, v4}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 137
    .line 138
    .line 139
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 140
    .line 141
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 142
    .line 143
    .line 144
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 145
    .line 146
    const/4 v2, -0x1

    .line 147
    iput v2, p0, Lcom/apple/android/music/player/Y0;->T:I

    .line 148
    .line 149
    const/16 v5, 0x1e

    .line 150
    .line 151
    invoke-virtual {p0, v5}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 152
    .line 153
    .line 154
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 155
    .line 156
    iput v2, p0, Lcom/apple/android/music/player/Y0;->U:I

    .line 157
    .line 158
    const/16 v5, 0x1f

    .line 159
    .line 160
    invoke-virtual {p0, v5}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 161
    .line 162
    .line 163
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 164
    .line 165
    iput-object v7, p0, Lcom/apple/android/music/player/Y0;->V:Ljava/lang/String;

    .line 166
    .line 167
    const/16 v5, 0x51

    .line 168
    .line 169
    invoke-virtual {p0, v5}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 170
    .line 171
    .line 172
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 173
    .line 174
    iput v2, p0, Lcom/apple/android/music/player/Y0;->W:I

    .line 175
    .line 176
    const/16 v2, 0x21

    .line 177
    .line 178
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 179
    .line 180
    .line 181
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 182
    .line 183
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 184
    .line 185
    invoke-virtual {v2}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    iput v2, p0, Lcom/apple/android/music/player/Y0;->X:I

    .line 190
    .line 191
    const/16 v2, 0x20

    .line 192
    .line 193
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 194
    .line 195
    .line 196
    :goto_1
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    instance-of v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 201
    .line 202
    if-eqz v2, :cond_2

    .line 203
    .line 204
    move-object v7, p0

    .line 205
    check-cast v7, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 206
    .line 207
    :cond_2
    if-eqz v7, :cond_4

    .line 208
    .line 209
    invoke-virtual {v7}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->o1()V

    .line 210
    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_3
    const-string p0, "songViewBinding"

    .line 214
    .line 215
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw v7

    .line 219
    :cond_4
    :goto_2
    filled-new-array {v0, v1, v4}, [I

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    invoke-virtual {p2, p0}, Lz3/q;->a([I)Z

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    if-eqz p0, :cond_5

    .line 228
    .line 229
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 230
    .line 231
    invoke-static {p1, p0}, Lcom/apple/android/music/player/f1;->j(Lz3/F;Lcom/apple/android/music/player/Y0;)V

    .line 232
    .line 233
    .line 234
    :cond_5
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    const-string v5, "mediaMetadata"

    .line 8
    .line 9
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v5, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 15
    .line 16
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    invoke-virtual {v5}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    invoke-interface {v8}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    if-eqz v6, :cond_0

    .line 29
    .line 30
    invoke-virtual {v6}, LJ4/B;->g()Landroid/os/Bundle;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    if-eqz v6, :cond_0

    .line 35
    .line 36
    iget-object v7, v8, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 37
    .line 38
    const-string v9, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 39
    .line 40
    invoke-virtual {v6, v9, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-virtual {v7, v6}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    const/4 v6, 0x0

    .line 48
    cmpl-float v7, v5, v6

    .line 49
    .line 50
    if-lez v7, :cond_5b

    .line 51
    .line 52
    invoke-static {v1}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v7, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 57
    .line 58
    invoke-static {v0, v7}, Lcom/apple/android/music/player/f1;->h(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-nez v7, :cond_1

    .line 63
    .line 64
    iget-object v7, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 65
    .line 66
    invoke-static {v0, v5, v7}, Lcom/apple/android/music/player/g1;->f(Lcom/apple/android/music/model/PlaybackItem;FLcom/apple/android/music/model/PlaybackItem;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_5a

    .line 71
    .line 72
    :cond_1
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerSize()Landroid/util/Size;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v1}, Lcom/apple/android/music/player/P;->a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    .line 85
    .line 86
    .line 87
    move-result v12

    .line 88
    invoke-virtual {v0}, Landroid/util/Size;->getHeight()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    if-eqz v7, :cond_5a

    .line 97
    .line 98
    invoke-virtual {v7}, Landroid/app/Activity;->isDestroyed()Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-nez v7, :cond_5a

    .line 103
    .line 104
    iget-object v7, v8, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 105
    .line 106
    iget-object v9, v1, Lz3/y;->h:Ljava/lang/Long;

    .line 107
    .line 108
    if-eqz v9, :cond_2

    .line 109
    .line 110
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 111
    .line 112
    .line 113
    move-result-wide v9

    .line 114
    const/16 v11, 0x3e8

    .line 115
    .line 116
    int-to-long v13, v11

    .line 117
    div-long/2addr v9, v13

    .line 118
    long-to-int v9, v9

    .line 119
    goto :goto_0

    .line 120
    :cond_2
    move v9, v3

    .line 121
    :goto_0
    iput v9, v7, Lcom/apple/android/music/player/Y0;->c:I

    .line 122
    .line 123
    const/16 v9, 0x7a

    .line 124
    .line 125
    invoke-virtual {v7, v9}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 126
    .line 127
    .line 128
    const/16 v9, 0x1c0

    .line 129
    .line 130
    invoke-virtual {v7, v9}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 131
    .line 132
    .line 133
    const/16 v9, 0x7b

    .line 134
    .line 135
    invoke-virtual {v7, v9}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 136
    .line 137
    .line 138
    const/16 v9, 0x1c1

    .line 139
    .line 140
    invoke-virtual {v7, v9}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 141
    .line 142
    .line 143
    iget-object v7, v8, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 144
    .line 145
    iget-object v13, v1, Lz3/y;->J:Landroid/os/Bundle;

    .line 146
    .line 147
    if-eqz v13, :cond_3

    .line 148
    .line 149
    const-string v9, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"

    .line 150
    .line 151
    invoke-virtual {v13, v9}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    goto :goto_1

    .line 156
    :cond_3
    move v9, v3

    .line 157
    :goto_1
    iput-boolean v9, v7, Lcom/apple/android/music/player/Y0;->M:Z

    .line 158
    .line 159
    invoke-static {v1}, Lcom/apple/android/music/player/P;->a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    iput-object v7, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->d0:Lcom/apple/android/music/model/BaseContentItem;

    .line 164
    .line 165
    int-to-float v14, v12

    .line 166
    int-to-float v0, v0

    .line 167
    div-float v10, v14, v0

    .line 168
    .line 169
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 170
    .line 171
    sget-object v15, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 172
    .line 173
    filled-new-array {v15}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    invoke-static {v0, v10, v7}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    iget-object v7, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 182
    .line 183
    sget-object v9, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 184
    .line 185
    filled-new-array {v9}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    invoke-static {v7, v10, v11}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    iget-object v11, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 194
    .line 195
    const/16 v16, 0x2

    .line 196
    .line 197
    iget-object v2, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->s0:LJ4/S;

    .line 198
    .line 199
    invoke-static {v1, v11, v2}, Lcom/apple/android/music/player/f1;->d(Lz3/y;Lcom/apple/android/music/model/PlaybackItem;LDh/e;)Lcom/apple/android/music/model/PlaybackItem;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 204
    .line 205
    iput-object v1, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 206
    .line 207
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 208
    .line 209
    if-eqz v1, :cond_5

    .line 210
    .line 211
    iget-object v2, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->d0:Lcom/apple/android/music/model/BaseContentItem;

    .line 212
    .line 213
    if-eqz v13, :cond_4

    .line 214
    .line 215
    const-string v11, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 216
    .line 217
    invoke-virtual {v13, v11}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v11

    .line 221
    iput v11, v1, Lcom/apple/android/music/player/e1;->a0:I

    .line 222
    .line 223
    :cond_4
    iput-object v2, v1, Lcom/apple/android/music/common/r;->j:Lcom/apple/android/music/model/BaseContentItem;

    .line 224
    .line 225
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    :cond_5
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 228
    .line 229
    const-string v17, "songViewBinding"

    .line 230
    .line 231
    if-eqz v1, :cond_55

    .line 232
    .line 233
    iget-object v1, v1, Lq8/la;->c0:Lq8/R0;

    .line 234
    .line 235
    iget-object v1, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 236
    .line 237
    const v11, 0x7f0a0858

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    check-cast v1, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 245
    .line 246
    if-eqz v1, :cond_7

    .line 247
    .line 248
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 249
    .line 250
    .line 251
    move-result-object v11

    .line 252
    iget-object v11, v11, Landroidx/fragment/app/G;->k:Ljava/util/Map;

    .line 253
    .line 254
    const/16 p0, 0x0

    .line 255
    .line 256
    const-string v2, "result_emojikeyboard"

    .line 257
    .line 258
    invoke-interface {v11, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    invoke-static/range {v16 .. v16}, Landroidx/fragment/app/G;->M(I)Z

    .line 262
    .line 263
    .line 264
    invoke-virtual {v8, v1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->T1(Lcom/apple/android/music/player/viewmodel/EmojiBar;)V

    .line 265
    .line 266
    .line 267
    iget-object v2, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 268
    .line 269
    if-eqz v2, :cond_6

    .line 270
    .line 271
    iget-object v2, v2, Lq8/la;->c0:Lq8/R0;

    .line 272
    .line 273
    iget-object v2, v2, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 274
    .line 275
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 276
    .line 277
    .line 278
    goto :goto_2

    .line 279
    :cond_6
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw p0

    .line 283
    :cond_7
    const/16 p0, 0x0

    .line 284
    .line 285
    :goto_2
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->r0:Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 286
    .line 287
    if-eqz v1, :cond_8

    .line 288
    .line 289
    invoke-static {v1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 290
    .line 291
    .line 292
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 293
    .line 294
    :cond_8
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 295
    .line 296
    if-eqz v1, :cond_54

    .line 297
    .line 298
    iget-object v2, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 299
    .line 300
    invoke-virtual {v1, v2}, Lq8/la;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 301
    .line 302
    .line 303
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 304
    .line 305
    if-eqz v1, :cond_53

    .line 306
    .line 307
    invoke-virtual {v1, v5}, Lq8/la;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 308
    .line 309
    .line 310
    if-eqz v13, :cond_9

    .line 311
    .line 312
    const-string v1, "com.apple.android.music.playback.metadata.ARTIST_ID"

    .line 313
    .line 314
    invoke-virtual {v13, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    goto :goto_3

    .line 319
    :cond_9
    move-object/from16 v1, p0

    .line 320
    .line 321
    :goto_3
    iget-object v2, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 322
    .line 323
    if-eqz v2, :cond_52

    .line 324
    .line 325
    invoke-virtual {v2, v1}, Lq8/la;->setArtistId(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 329
    .line 330
    if-eqz v1, :cond_51

    .line 331
    .line 332
    invoke-virtual {v1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 333
    .line 334
    .line 335
    const/4 v1, 0x3

    .line 336
    invoke-virtual {v8, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    if-eqz v2, :cond_a

    .line 341
    .line 342
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/m;->C1()V

    .line 343
    .line 344
    .line 345
    :cond_a
    iget-object v2, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 346
    .line 347
    filled-new-array {v15}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 348
    .line 349
    .line 350
    move-result-object v11

    .line 351
    invoke-static {v2, v10, v11}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    iget-object v11, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 356
    .line 357
    filled-new-array {v9}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    invoke-static {v11, v10, v1}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    iget-object v11, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 366
    .line 367
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    iget-object v11, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 371
    .line 372
    invoke-interface {v11}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    new-instance v11, Lkotlin/jvm/internal/B;

    .line 376
    .line 377
    invoke-direct {v11}, Lkotlin/jvm/internal/B;-><init>()V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 381
    .line 382
    .line 383
    move-result-object v18

    .line 384
    if-eqz v18, :cond_15

    .line 385
    .line 386
    if-nez v2, :cond_b

    .line 387
    .line 388
    if-eqz v1, :cond_c

    .line 389
    .line 390
    :cond_b
    invoke-virtual {v8}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 391
    .line 392
    .line 393
    move-result v18

    .line 394
    if-nez v18, :cond_e

    .line 395
    .line 396
    :cond_c
    iget-object v9, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 397
    .line 398
    iget-object v3, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 399
    .line 400
    if-eqz v3, :cond_d

    .line 401
    .line 402
    move/from16 v18, v6

    .line 403
    .line 404
    iget-object v6, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 405
    .line 406
    iget-object v3, v3, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 407
    .line 408
    invoke-virtual {v8, v9, v3, v6}, Lcom/apple/android/music/player/fragment/m;->F1(Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 409
    .line 410
    .line 411
    goto :goto_5

    .line 412
    :cond_d
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    throw p0

    .line 416
    :cond_e
    move/from16 v18, v6

    .line 417
    .line 418
    if-eqz v1, :cond_10

    .line 419
    .line 420
    if-nez v2, :cond_10

    .line 421
    .line 422
    iget-object v3, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 423
    .line 424
    invoke-static {v3, v10, v9}, Lcom/apple/android/music/player/g1;->c(Lcom/apple/android/music/model/PlaybackItem;FLcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v19

    .line 428
    iget-object v3, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 429
    .line 430
    iget-object v6, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 431
    .line 432
    if-eqz v6, :cond_f

    .line 433
    .line 434
    iget-object v9, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 435
    .line 436
    const/16 v23, 0x0

    .line 437
    .line 438
    const/16 v24, 0x0

    .line 439
    .line 440
    iget-object v6, v6, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 441
    .line 442
    move-object/from16 v20, v3

    .line 443
    .line 444
    move-object/from16 v21, v6

    .line 445
    .line 446
    move-object/from16 v22, v9

    .line 447
    .line 448
    invoke-static/range {v19 .. v24}, Lcom/apple/android/music/player/g1;->i(Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;ZLcom/apple/android/music/player/fragment/I0;)V

    .line 449
    .line 450
    .line 451
    goto :goto_5

    .line 452
    :cond_f
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    throw p0

    .line 456
    :cond_10
    if-eqz v0, :cond_12

    .line 457
    .line 458
    iget-object v3, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 459
    .line 460
    if-eqz v3, :cond_11

    .line 461
    .line 462
    iget-object v3, v3, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 463
    .line 464
    invoke-virtual {v3}, Landroid/view/View;->getAlpha()F

    .line 465
    .line 466
    .line 467
    move-result v3

    .line 468
    cmpg-float v3, v3, v18

    .line 469
    .line 470
    if-nez v3, :cond_12

    .line 471
    .line 472
    goto :goto_4

    .line 473
    :cond_11
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    throw p0

    .line 477
    :cond_12
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isHidden()Z

    .line 478
    .line 479
    .line 480
    move-result v3

    .line 481
    if-eqz v3, :cond_14

    .line 482
    .line 483
    :goto_4
    iget-object v3, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 484
    .line 485
    iget-object v6, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 486
    .line 487
    if-eqz v6, :cond_13

    .line 488
    .line 489
    iget-object v9, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 490
    .line 491
    iget-object v6, v6, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 492
    .line 493
    invoke-virtual {v8, v3, v6, v9}, Lcom/apple/android/music/player/fragment/m;->F1(Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 494
    .line 495
    .line 496
    goto :goto_5

    .line 497
    :cond_13
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    throw p0

    .line 501
    :cond_14
    iput-boolean v4, v11, Lkotlin/jvm/internal/B;->a:Z

    .line 502
    .line 503
    goto :goto_5

    .line 504
    :cond_15
    move/from16 v18, v6

    .line 505
    .line 506
    :goto_5
    if-eqz v2, :cond_25

    .line 507
    .line 508
    invoke-virtual {v8}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 509
    .line 510
    .line 511
    move-result v6

    .line 512
    if-eqz v6, :cond_25

    .line 513
    .line 514
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 515
    .line 516
    if-eqz v1, :cond_24

    .line 517
    .line 518
    iget-object v1, v1, Lq8/la;->p0:Landroid/view/TextureView;

    .line 519
    .line 520
    invoke-static {v1}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 521
    .line 522
    .line 523
    if-eqz v0, :cond_1c

    .line 524
    .line 525
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 526
    .line 527
    if-eqz v1, :cond_16

    .line 528
    .line 529
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 530
    .line 531
    if-eqz v1, :cond_16

    .line 532
    .line 533
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 534
    .line 535
    .line 536
    move-result v1

    .line 537
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    :goto_6
    move/from16 v6, v18

    .line 542
    .line 543
    goto :goto_7

    .line 544
    :cond_16
    move-object/from16 v1, p0

    .line 545
    .line 546
    goto :goto_6

    .line 547
    :goto_7
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->b(Ljava/lang/Float;F)Z

    .line 548
    .line 549
    .line 550
    move-result v1

    .line 551
    if-eqz v1, :cond_17

    .line 552
    .line 553
    goto :goto_b

    .line 554
    :cond_17
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    if-eqz v1, :cond_19

    .line 559
    .line 560
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 561
    .line 562
    if-eqz v1, :cond_18

    .line 563
    .line 564
    invoke-static {v1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->P1(Lq8/Z4;)Lq8/Xf;

    .line 565
    .line 566
    .line 567
    move-result-object v1

    .line 568
    :goto_8
    move-object v9, v1

    .line 569
    const/4 v7, 0x0

    .line 570
    goto :goto_c

    .line 571
    :cond_18
    const/4 v7, 0x0

    .line 572
    move-object/from16 v9, p0

    .line 573
    .line 574
    goto :goto_c

    .line 575
    :cond_19
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 576
    .line 577
    if-eqz v1, :cond_1b

    .line 578
    .line 579
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 580
    .line 581
    invoke-virtual {v1}, Landroid/widget/ViewSwitcher;->getNextView()Landroid/view/View;

    .line 582
    .line 583
    .line 584
    move-result-object v1

    .line 585
    if-eqz v1, :cond_1a

    .line 586
    .line 587
    sget-object v6, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 588
    .line 589
    invoke-static {v1}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 590
    .line 591
    .line 592
    move-result-object v1

    .line 593
    check-cast v1, Lq8/Xf;

    .line 594
    .line 595
    goto :goto_9

    .line 596
    :cond_1a
    move-object/from16 v1, p0

    .line 597
    .line 598
    :goto_9
    move-object v9, v1

    .line 599
    :goto_a
    move v7, v4

    .line 600
    goto :goto_c

    .line 601
    :cond_1b
    move-object/from16 v9, p0

    .line 602
    .line 603
    goto :goto_a

    .line 604
    :cond_1c
    :goto_b
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 605
    .line 606
    if-eqz v1, :cond_18

    .line 607
    .line 608
    invoke-static {v1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->P1(Lq8/Z4;)Lq8/Xf;

    .line 609
    .line 610
    .line 611
    move-result-object v1

    .line 612
    goto :goto_8

    .line 613
    :goto_c
    if-eqz v9, :cond_1d

    .line 614
    .line 615
    iget-object v1, v9, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 616
    .line 617
    goto :goto_d

    .line 618
    :cond_1d
    move-object/from16 v1, p0

    .line 619
    .line 620
    :goto_d
    if-eqz v1, :cond_1f

    .line 621
    .line 622
    invoke-virtual {v1}, Landroid/view/TextureView;->isAvailable()Z

    .line 623
    .line 624
    .line 625
    move-result v6

    .line 626
    if-nez v6, :cond_1f

    .line 627
    .line 628
    iget-object v6, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 629
    .line 630
    if-eqz v6, :cond_1e

    .line 631
    .line 632
    iget-object v6, v6, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 633
    .line 634
    if-eqz v6, :cond_1e

    .line 635
    .line 636
    const/4 v3, 0x0

    .line 637
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 638
    .line 639
    .line 640
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 641
    .line 642
    goto :goto_e

    .line 643
    :cond_1e
    const/4 v3, 0x0

    .line 644
    :goto_e
    iget-object v6, v9, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 645
    .line 646
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 647
    .line 648
    .line 649
    if-eqz v0, :cond_1f

    .line 650
    .line 651
    iget-object v3, v9, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 652
    .line 653
    const/4 v6, 0x0

    .line 654
    invoke-virtual {v3, v6}, Landroid/view/View;->setAlpha(F)V

    .line 655
    .line 656
    .line 657
    :cond_1f
    new-instance v6, Lcom/apple/android/music/player/fragment/N0;

    .line 658
    .line 659
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/player/fragment/N0;-><init>(ZLcom/apple/android/music/player/fragment/PlayerSongViewFragment;Lq8/Xf;FLkotlin/jvm/internal/B;)V

    .line 660
    .line 661
    .line 662
    move-object v11, v6

    .line 663
    invoke-static {v1, v2, v0}, Lcom/apple/android/music/player/g1;->g(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)Z

    .line 664
    .line 665
    .line 666
    move-result v0

    .line 667
    if-eqz v0, :cond_22

    .line 668
    .line 669
    new-instance v7, Lkotlin/jvm/internal/F;

    .line 670
    .line 671
    invoke-direct {v7}, Lkotlin/jvm/internal/F;-><init>()V

    .line 672
    .line 673
    .line 674
    if-eqz v1, :cond_21

    .line 675
    .line 676
    invoke-virtual {v1}, Landroid/view/TextureView;->isAvailable()Z

    .line 677
    .line 678
    .line 679
    move-result v0

    .line 680
    if-nez v0, :cond_21

    .line 681
    .line 682
    iget-object v0, v9, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 683
    .line 684
    const-string v3, "getRoot(...)"

    .line 685
    .line 686
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 690
    .line 691
    .line 692
    move-result v3

    .line 693
    if-eqz v3, :cond_20

    .line 694
    .line 695
    invoke-virtual {v0}, Landroid/view/View;->isLayoutRequested()Z

    .line 696
    .line 697
    .line 698
    move-result v3

    .line 699
    if-nez v3, :cond_20

    .line 700
    .line 701
    invoke-virtual {v8, v9, v10, v11}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->U1(Lq8/Xf;FLoi/a;)Lcom/apple/android/music/player/fragment/z0;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    iput-object v0, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 706
    .line 707
    move v3, v10

    .line 708
    goto :goto_f

    .line 709
    :cond_20
    new-instance v6, Lcom/apple/android/music/player/fragment/M0;

    .line 710
    .line 711
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/player/fragment/M0;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;Lq8/Xf;FLcom/apple/android/music/player/fragment/N0;)V

    .line 712
    .line 713
    .line 714
    move v3, v10

    .line 715
    invoke-virtual {v0, v6}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 716
    .line 717
    .line 718
    goto :goto_f

    .line 719
    :cond_21
    move v3, v10

    .line 720
    invoke-virtual {v8, v9, v3, v11}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->U1(Lq8/Xf;FLoi/a;)Lcom/apple/android/music/player/fragment/z0;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    iput-object v0, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 725
    .line 726
    :goto_f
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 727
    .line 728
    .line 729
    move-result-object v0

    .line 730
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getMotionMgrRegistry()LY7/a;

    .line 731
    .line 732
    .line 733
    move-result-object v20

    .line 734
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 735
    .line 736
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 737
    .line 738
    .line 739
    move-result-object v21

    .line 740
    new-instance v0, Landroid/util/Size;

    .line 741
    .line 742
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getAspectRatio()F

    .line 743
    .line 744
    .line 745
    move-result v6

    .line 746
    div-float/2addr v14, v6

    .line 747
    invoke-static {v14}, Lqi/a;->b(F)I

    .line 748
    .line 749
    .line 750
    move-result v6

    .line 751
    invoke-direct {v0, v12, v6}, Landroid/util/Size;-><init>(II)V

    .line 752
    .line 753
    .line 754
    new-instance v6, Lcom/apple/android/music/player/fragment/B0;

    .line 755
    .line 756
    move-object v10, v7

    .line 757
    move-object v7, v8

    .line 758
    move-object v8, v1

    .line 759
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/player/fragment/B0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;Landroid/view/TextureView;Lq8/Xf;Lkotlin/jvm/internal/F;Lcom/apple/android/music/player/fragment/N0;)V

    .line 760
    .line 761
    .line 762
    move-object/from16 v19, v8

    .line 763
    .line 764
    move-object v8, v7

    .line 765
    new-instance v1, LRb/g;

    .line 766
    .line 767
    const/4 v7, 0x4

    .line 768
    invoke-direct {v1, v7}, LRb/g;-><init>(I)V

    .line 769
    .line 770
    .line 771
    move-object/from16 v22, v0

    .line 772
    .line 773
    move-object/from16 v24, v1

    .line 774
    .line 775
    move-object/from16 v18, v2

    .line 776
    .line 777
    move-object/from16 v23, v6

    .line 778
    .line 779
    invoke-static/range {v18 .. v24}, Lcom/apple/android/music/player/g1;->h(Ljava/lang/String;Landroid/view/TextureView;LY7/a;Ljava/lang/String;Landroid/util/Size;Loi/a;LRb/g;)V

    .line 780
    .line 781
    .line 782
    goto :goto_10

    .line 783
    :cond_22
    move v3, v10

    .line 784
    invoke-virtual {v11}, Lcom/apple/android/music/player/fragment/N0;->a()V

    .line 785
    .line 786
    .line 787
    :goto_10
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isResumed()Z

    .line 788
    .line 789
    .line 790
    move-result v0

    .line 791
    if-eqz v0, :cond_23

    .line 792
    .line 793
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isHidden()Z

    .line 794
    .line 795
    .line 796
    move-result v0

    .line 797
    if-nez v0, :cond_23

    .line 798
    .line 799
    const/4 v0, 0x3

    .line 800
    invoke-virtual {v8, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 801
    .line 802
    .line 803
    move-result v0

    .line 804
    if-eqz v0, :cond_23

    .line 805
    .line 806
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->isThermalThrottled()Z

    .line 811
    .line 812
    .line 813
    move-result v0

    .line 814
    if-nez v0, :cond_23

    .line 815
    .line 816
    invoke-static {}, Lja/u0;->e()Z

    .line 817
    .line 818
    .line 819
    move-result v0

    .line 820
    if-nez v0, :cond_23

    .line 821
    .line 822
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isHidden()Z

    .line 823
    .line 824
    .line 825
    move-result v0

    .line 826
    invoke-virtual {v8, v3, v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Y1(FZ)V

    .line 827
    .line 828
    .line 829
    goto :goto_11

    .line 830
    :cond_23
    invoke-virtual {v8, v3}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->X1(F)V

    .line 831
    .line 832
    .line 833
    :goto_11
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 834
    .line 835
    goto/16 :goto_1b

    .line 836
    .line 837
    :cond_24
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 838
    .line 839
    .line 840
    throw p0

    .line 841
    :cond_25
    move v3, v10

    .line 842
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->q0:Landroid/animation/Animator;

    .line 843
    .line 844
    if-eqz v0, :cond_26

    .line 845
    .line 846
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 847
    .line 848
    .line 849
    :cond_26
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isHidden()Z

    .line 850
    .line 851
    .line 852
    move-result v0

    .line 853
    const/high16 v2, 0x3f800000    # 1.0f

    .line 854
    .line 855
    if-nez v0, :cond_29

    .line 856
    .line 857
    const/4 v0, 0x3

    .line 858
    invoke-virtual {v8, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 859
    .line 860
    .line 861
    move-result v6

    .line 862
    if-eqz v6, :cond_29

    .line 863
    .line 864
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 865
    .line 866
    if-eqz v0, :cond_27

    .line 867
    .line 868
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 869
    .line 870
    goto :goto_12

    .line 871
    :cond_27
    move-object/from16 v0, p0

    .line 872
    .line 873
    :goto_12
    sget-object v6, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 874
    .line 875
    new-array v9, v4, [F

    .line 876
    .line 877
    const/16 v18, 0x0

    .line 878
    .line 879
    const/16 v25, 0x0

    .line 880
    .line 881
    aput v18, v9, v25

    .line 882
    .line 883
    invoke-static {v0, v6, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 884
    .line 885
    .line 886
    move-result-object v0

    .line 887
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 888
    .line 889
    .line 890
    move-result-object v9

    .line 891
    const v10, 0x10e0001

    .line 892
    .line 893
    .line 894
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getInteger(I)I

    .line 895
    .line 896
    .line 897
    move-result v9

    .line 898
    int-to-long v9, v9

    .line 899
    invoke-virtual {v0, v9, v10}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 900
    .line 901
    .line 902
    new-instance v9, Landroid/view/animation/AccelerateInterpolator;

    .line 903
    .line 904
    invoke-direct {v9}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 905
    .line 906
    .line 907
    invoke-virtual {v0, v9}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 908
    .line 909
    .line 910
    new-instance v9, Lcom/apple/android/music/player/fragment/D0;

    .line 911
    .line 912
    invoke-direct {v9, v0, v8}, Lcom/apple/android/music/player/fragment/D0;-><init>(Landroid/animation/ObjectAnimator;Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 913
    .line 914
    .line 915
    invoke-virtual {v0, v9}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 916
    .line 917
    .line 918
    iget-object v9, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 919
    .line 920
    if-eqz v9, :cond_28

    .line 921
    .line 922
    iget-object v9, v9, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 923
    .line 924
    new-array v10, v4, [F

    .line 925
    .line 926
    const/16 v25, 0x0

    .line 927
    .line 928
    aput v2, v10, v25

    .line 929
    .line 930
    invoke-static {v9, v6, v10}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 931
    .line 932
    .line 933
    move-result-object v2

    .line 934
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 935
    .line 936
    .line 937
    move-result-object v6

    .line 938
    const v9, 0x10e0002

    .line 939
    .line 940
    .line 941
    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 942
    .line 943
    .line 944
    move-result v6

    .line 945
    int-to-long v9, v6

    .line 946
    invoke-virtual {v2, v9, v10}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 947
    .line 948
    .line 949
    new-instance v6, Landroid/view/animation/DecelerateInterpolator;

    .line 950
    .line 951
    invoke-direct {v6}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v2, v6}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 955
    .line 956
    .line 957
    new-instance v6, Landroid/animation/AnimatorSet;

    .line 958
    .line 959
    invoke-direct {v6}, Landroid/animation/AnimatorSet;-><init>()V

    .line 960
    .line 961
    .line 962
    move/from16 v9, v16

    .line 963
    .line 964
    new-array v9, v9, [Landroid/animation/Animator;

    .line 965
    .line 966
    const/16 v25, 0x0

    .line 967
    .line 968
    aput-object v0, v9, v25

    .line 969
    .line 970
    aput-object v2, v9, v4

    .line 971
    .line 972
    invoke-virtual {v6, v9}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 973
    .line 974
    .line 975
    new-instance v0, Lcom/apple/android/music/player/fragment/C0;

    .line 976
    .line 977
    invoke-direct {v0, v8}, Lcom/apple/android/music/player/fragment/C0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 978
    .line 979
    .line 980
    invoke-virtual {v6, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v6}, Landroid/animation/AnimatorSet;->start()V

    .line 984
    .line 985
    .line 986
    goto :goto_13

    .line 987
    :cond_28
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 988
    .line 989
    .line 990
    throw p0

    .line 991
    :cond_29
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 992
    .line 993
    if-eqz v0, :cond_2a

    .line 994
    .line 995
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 996
    .line 997
    if-eqz v0, :cond_2a

    .line 998
    .line 999
    const/4 v6, 0x0

    .line 1000
    invoke-virtual {v0, v6}, Landroid/view/View;->setAlpha(F)V

    .line 1001
    .line 1002
    .line 1003
    :cond_2a
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1004
    .line 1005
    if-eqz v0, :cond_50

    .line 1006
    .line 1007
    iget-object v0, v0, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 1008
    .line 1009
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v0

    .line 1016
    invoke-virtual {v0, v4}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->enablePlayerBackgroundAnimation(Z)V

    .line 1017
    .line 1018
    .line 1019
    :goto_13
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 1020
    .line 1021
    if-eqz v0, :cond_2b

    .line 1022
    .line 1023
    invoke-static {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->P1(Lq8/Z4;)Lq8/Xf;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v0

    .line 1027
    if-eqz v0, :cond_2b

    .line 1028
    .line 1029
    iget-object v0, v0, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 1030
    .line 1031
    goto :goto_14

    .line 1032
    :cond_2b
    move-object/from16 v0, p0

    .line 1033
    .line 1034
    :goto_14
    invoke-static {v0}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 1035
    .line 1036
    .line 1037
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 1038
    .line 1039
    if-eqz v0, :cond_2d

    .line 1040
    .line 1041
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 1042
    .line 1043
    invoke-virtual {v0}, Landroid/widget/ViewSwitcher;->getNextView()Landroid/view/View;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v0

    .line 1047
    if-eqz v0, :cond_2c

    .line 1048
    .line 1049
    sget-object v2, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 1050
    .line 1051
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v0

    .line 1055
    check-cast v0, Lq8/Xf;

    .line 1056
    .line 1057
    goto :goto_15

    .line 1058
    :cond_2c
    move-object/from16 v0, p0

    .line 1059
    .line 1060
    :goto_15
    if-eqz v0, :cond_2d

    .line 1061
    .line 1062
    iget-object v0, v0, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 1063
    .line 1064
    goto :goto_16

    .line 1065
    :cond_2d
    move-object/from16 v0, p0

    .line 1066
    .line 1067
    :goto_16
    invoke-static {v0}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 1068
    .line 1069
    .line 1070
    if-eqz v1, :cond_34

    .line 1071
    .line 1072
    invoke-virtual {v8}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 1073
    .line 1074
    .line 1075
    move-result v0

    .line 1076
    if-nez v0, :cond_2e

    .line 1077
    .line 1078
    goto/16 :goto_19

    .line 1079
    .line 1080
    :cond_2e
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1081
    .line 1082
    if-eqz v0, :cond_33

    .line 1083
    .line 1084
    iget-object v0, v0, Lq8/la;->f0:Landroid/widget/ImageButton;

    .line 1085
    .line 1086
    const/16 v2, 0x8

    .line 1087
    .line 1088
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1089
    .line 1090
    .line 1091
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1092
    .line 1093
    if-eqz v0, :cond_32

    .line 1094
    .line 1095
    iget-object v0, v0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 1096
    .line 1097
    invoke-static {v0, v1, v7}, Lcom/apple/android/music/player/g1;->g(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)Z

    .line 1098
    .line 1099
    .line 1100
    move-result v0

    .line 1101
    if-eqz v0, :cond_30

    .line 1102
    .line 1103
    const/4 v0, 0x0

    .line 1104
    const/4 v6, 0x0

    .line 1105
    invoke-virtual {v8, v6, v0, v0}, Lcom/apple/android/music/player/fragment/m;->M1(FII)V

    .line 1106
    .line 1107
    .line 1108
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1109
    .line 1110
    if-eqz v0, :cond_2f

    .line 1111
    .line 1112
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v2

    .line 1116
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getMotionMgrRegistry()LY7/a;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v20

    .line 1120
    iget-object v2, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 1121
    .line 1122
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v21

    .line 1126
    new-instance v2, LQ9/f;

    .line 1127
    .line 1128
    const/4 v6, 0x6

    .line 1129
    invoke-direct {v2, v8, v6}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 1130
    .line 1131
    .line 1132
    iget-object v0, v0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 1133
    .line 1134
    const/16 v22, 0x0

    .line 1135
    .line 1136
    const/16 v24, 0x0

    .line 1137
    .line 1138
    move-object/from16 v19, v0

    .line 1139
    .line 1140
    move-object/from16 v18, v1

    .line 1141
    .line 1142
    move-object/from16 v23, v2

    .line 1143
    .line 1144
    invoke-static/range {v18 .. v24}, Lcom/apple/android/music/player/g1;->h(Ljava/lang/String;Landroid/view/TextureView;LY7/a;Ljava/lang/String;Landroid/util/Size;Loi/a;LRb/g;)V

    .line 1145
    .line 1146
    .line 1147
    goto :goto_17

    .line 1148
    :cond_2f
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1149
    .line 1150
    .line 1151
    throw p0

    .line 1152
    :cond_30
    :goto_17
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isResumed()Z

    .line 1153
    .line 1154
    .line 1155
    move-result v0

    .line 1156
    if-eqz v0, :cond_31

    .line 1157
    .line 1158
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isHidden()Z

    .line 1159
    .line 1160
    .line 1161
    move-result v0

    .line 1162
    if-nez v0, :cond_31

    .line 1163
    .line 1164
    const/4 v0, 0x3

    .line 1165
    invoke-virtual {v8, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 1166
    .line 1167
    .line 1168
    move-result v0

    .line 1169
    if-eqz v0, :cond_31

    .line 1170
    .line 1171
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v0

    .line 1175
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->isThermalThrottled()Z

    .line 1176
    .line 1177
    .line 1178
    move-result v0

    .line 1179
    if-nez v0, :cond_31

    .line 1180
    .line 1181
    invoke-static {}, Lja/u0;->e()Z

    .line 1182
    .line 1183
    .line 1184
    move-result v0

    .line 1185
    if-nez v0, :cond_31

    .line 1186
    .line 1187
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isHidden()Z

    .line 1188
    .line 1189
    .line 1190
    move-result v0

    .line 1191
    invoke-virtual {v8, v3, v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Y1(FZ)V

    .line 1192
    .line 1193
    .line 1194
    goto :goto_18

    .line 1195
    :cond_31
    invoke-virtual {v8, v3}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->X1(F)V

    .line 1196
    .line 1197
    .line 1198
    :goto_18
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1199
    .line 1200
    goto :goto_1b

    .line 1201
    :cond_32
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1202
    .line 1203
    .line 1204
    throw p0

    .line 1205
    :cond_33
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1206
    .line 1207
    .line 1208
    throw p0

    .line 1209
    :cond_34
    :goto_19
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1210
    .line 1211
    if-eqz v0, :cond_4f

    .line 1212
    .line 1213
    iget-object v0, v0, Lq8/la;->f0:Landroid/widget/ImageButton;

    .line 1214
    .line 1215
    const/4 v3, 0x0

    .line 1216
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 1217
    .line 1218
    .line 1219
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1220
    .line 1221
    if-eqz v0, :cond_4e

    .line 1222
    .line 1223
    iget-object v0, v0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 1224
    .line 1225
    invoke-static {v0}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 1226
    .line 1227
    .line 1228
    invoke-interface {v8}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v0

    .line 1232
    if-eqz v0, :cond_37

    .line 1233
    .line 1234
    invoke-virtual {v0}, LJ4/B;->O()Lz3/W;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v0

    .line 1238
    const-string v1, "getVideoSize(...)"

    .line 1239
    .line 1240
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1241
    .line 1242
    .line 1243
    iget v1, v0, Lz3/W;->a:I

    .line 1244
    .line 1245
    if-eqz v1, :cond_35

    .line 1246
    .line 1247
    iget v0, v0, Lz3/W;->b:I

    .line 1248
    .line 1249
    if-nez v0, :cond_36

    .line 1250
    .line 1251
    :cond_35
    const/4 v3, 0x0

    .line 1252
    const/4 v6, 0x0

    .line 1253
    goto :goto_1a

    .line 1254
    :cond_36
    const/4 v3, 0x0

    .line 1255
    goto :goto_1b

    .line 1256
    :goto_1a
    invoke-virtual {v8, v6, v3, v3}, Lcom/apple/android/music/player/fragment/m;->M1(FII)V

    .line 1257
    .line 1258
    .line 1259
    goto :goto_1b

    .line 1260
    :cond_37
    const/4 v3, 0x0

    .line 1261
    const/4 v6, 0x0

    .line 1262
    invoke-virtual {v8, v6, v3, v3}, Lcom/apple/android/music/player/fragment/m;->M1(FII)V

    .line 1263
    .line 1264
    .line 1265
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1266
    .line 1267
    :goto_1b
    if-eqz v13, :cond_38

    .line 1268
    .line 1269
    const-string v0, "com.apple.android.music.playback.metadata.CONTAINER_COLLABORATOR_STATUS"

    .line 1270
    .line 1271
    invoke-virtual {v13, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1272
    .line 1273
    .line 1274
    move-result v0

    .line 1275
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v0

    .line 1279
    goto :goto_1c

    .line 1280
    :cond_38
    move-object/from16 v0, p0

    .line 1281
    .line 1282
    :goto_1c
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 1283
    .line 1284
    .line 1285
    move-result v1

    .line 1286
    const-string v2, "com.apple.android.music.playback.metadata.IS_PLAYLIST_COLLABORATIVE"

    .line 1287
    .line 1288
    if-eqz v1, :cond_3c

    .line 1289
    .line 1290
    if-eqz v13, :cond_3c

    .line 1291
    .line 1292
    invoke-virtual {v13, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 1293
    .line 1294
    .line 1295
    move-result v1

    .line 1296
    if-ne v1, v4, :cond_3c

    .line 1297
    .line 1298
    sget-object v1, LB6/a;->Host:LB6/a;

    .line 1299
    .line 1300
    invoke-virtual {v1}, LB6/a;->a()I

    .line 1301
    .line 1302
    .line 1303
    move-result v1

    .line 1304
    if-nez v0, :cond_39

    .line 1305
    .line 1306
    goto :goto_1d

    .line 1307
    :cond_39
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1308
    .line 1309
    .line 1310
    move-result v3

    .line 1311
    if-eq v3, v1, :cond_3b

    .line 1312
    .line 1313
    :goto_1d
    sget-object v1, LB6/a;->ActiveCollaborator:LB6/a;

    .line 1314
    .line 1315
    invoke-virtual {v1}, LB6/a;->a()I

    .line 1316
    .line 1317
    .line 1318
    move-result v1

    .line 1319
    if-nez v0, :cond_3a

    .line 1320
    .line 1321
    goto :goto_1e

    .line 1322
    :cond_3a
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1323
    .line 1324
    .line 1325
    move-result v0

    .line 1326
    if-ne v0, v1, :cond_3c

    .line 1327
    .line 1328
    :cond_3b
    move v3, v4

    .line 1329
    goto :goto_1f

    .line 1330
    :cond_3c
    :goto_1e
    const/4 v3, 0x0

    .line 1331
    :goto_1f
    if-eqz v13, :cond_3d

    .line 1332
    .line 1333
    invoke-virtual {v13, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 1334
    .line 1335
    .line 1336
    :cond_3d
    iget-boolean v0, v8, Lcom/apple/android/music/player/fragment/m;->M:Z

    .line 1337
    .line 1338
    if-nez v0, :cond_3e

    .line 1339
    .line 1340
    if-eqz v3, :cond_45

    .line 1341
    .line 1342
    :cond_3e
    if-eqz v13, :cond_3f

    .line 1343
    .line 1344
    const-string v0, "com.apple.android.music.playback.metadata.METADATA_KEY_SOCIAL_PROFILE"

    .line 1345
    .line 1346
    invoke-virtual {v13, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v0

    .line 1350
    goto :goto_20

    .line 1351
    :cond_3f
    move-object/from16 v0, p0

    .line 1352
    .line 1353
    :goto_20
    if-eqz v0, :cond_44

    .line 1354
    .line 1355
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->k(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfile;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v0

    .line 1359
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1360
    .line 1361
    if-eqz v1, :cond_43

    .line 1362
    .line 1363
    if-eqz v0, :cond_40

    .line 1364
    .line 1365
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v2

    .line 1369
    goto :goto_21

    .line 1370
    :cond_40
    move-object/from16 v2, p0

    .line 1371
    .line 1372
    :goto_21
    invoke-virtual {v1, v2}, Lq8/la;->v0(Ljava/lang/String;)V

    .line 1373
    .line 1374
    .line 1375
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1376
    .line 1377
    if-eqz v1, :cond_42

    .line 1378
    .line 1379
    if-eqz v0, :cond_41

    .line 1380
    .line 1381
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v0

    .line 1385
    goto :goto_22

    .line 1386
    :cond_41
    move-object/from16 v0, p0

    .line 1387
    .line 1388
    :goto_22
    invoke-virtual {v1, v0}, Lq8/la;->s0(Ljava/lang/String;)V

    .line 1389
    .line 1390
    .line 1391
    goto :goto_23

    .line 1392
    :cond_42
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1393
    .line 1394
    .line 1395
    throw p0

    .line 1396
    :cond_43
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1397
    .line 1398
    .line 1399
    throw p0

    .line 1400
    :cond_44
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1401
    .line 1402
    move-object/from16 v1, p0

    .line 1403
    .line 1404
    if-eqz v0, :cond_4d

    .line 1405
    .line 1406
    invoke-virtual {v0, v1}, Lq8/la;->v0(Ljava/lang/String;)V

    .line 1407
    .line 1408
    .line 1409
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1410
    .line 1411
    if-eqz v0, :cond_4c

    .line 1412
    .line 1413
    invoke-virtual {v0, v1}, Lq8/la;->s0(Ljava/lang/String;)V

    .line 1414
    .line 1415
    .line 1416
    :cond_45
    :goto_23
    if-eqz v3, :cond_49

    .line 1417
    .line 1418
    new-instance v0, Landroid/os/Bundle;

    .line 1419
    .line 1420
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1421
    .line 1422
    .line 1423
    instance-of v1, v5, Lcom/apple/android/music/model/Playlist;

    .line 1424
    .line 1425
    if-eqz v1, :cond_46

    .line 1426
    .line 1427
    check-cast v5, Lcom/apple/android/music/model/Playlist;

    .line 1428
    .line 1429
    invoke-virtual {v5}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 1430
    .line 1431
    .line 1432
    move-result-wide v1

    .line 1433
    const-string v3, "medialibrary_pid"

    .line 1434
    .line 1435
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1436
    .line 1437
    .line 1438
    :cond_46
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 1439
    .line 1440
    const-string v2, "mediaentity_item"

    .line 1441
    .line 1442
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 1443
    .line 1444
    .line 1445
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 1446
    .line 1447
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPlaylistItemPersistentId()J

    .line 1448
    .line 1449
    .line 1450
    move-result-wide v1

    .line 1451
    const-string v3, "medialibrary_playlist_item_pid"

    .line 1452
    .line 1453
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1454
    .line 1455
    .line 1456
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v1

    .line 1460
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->parseArguments(Landroid/os/Bundle;)Z

    .line 1461
    .line 1462
    .line 1463
    move-result v0

    .line 1464
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1465
    .line 1466
    if-eqz v1, :cond_48

    .line 1467
    .line 1468
    iget-object v1, v1, Lq8/la;->d0:Lq8/Aa;

    .line 1469
    .line 1470
    iget-object v1, v1, Lq8/Aa;->Y:Landroid/widget/FrameLayout;

    .line 1471
    .line 1472
    if-eqz v0, :cond_47

    .line 1473
    .line 1474
    const/4 v3, 0x0

    .line 1475
    goto :goto_24

    .line 1476
    :cond_47
    const/16 v3, 0x8

    .line 1477
    .line 1478
    :goto_24
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 1479
    .line 1480
    .line 1481
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1482
    .line 1483
    goto :goto_25

    .line 1484
    :cond_48
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1485
    .line 1486
    .line 1487
    const/4 v1, 0x0

    .line 1488
    throw v1

    .line 1489
    :cond_49
    const/4 v1, 0x0

    .line 1490
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1491
    .line 1492
    if-eqz v0, :cond_4b

    .line 1493
    .line 1494
    invoke-virtual {v0, v1}, Lq8/la;->v0(Ljava/lang/String;)V

    .line 1495
    .line 1496
    .line 1497
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1498
    .line 1499
    if-eqz v0, :cond_4a

    .line 1500
    .line 1501
    iget-object v0, v0, Lq8/la;->d0:Lq8/Aa;

    .line 1502
    .line 1503
    iget-object v0, v0, Lq8/Aa;->Y:Landroid/widget/FrameLayout;

    .line 1504
    .line 1505
    const/16 v2, 0x8

    .line 1506
    .line 1507
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1508
    .line 1509
    .line 1510
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 1511
    .line 1512
    .line 1513
    move-result-object v0

    .line 1514
    new-instance v1, Landroid/os/Bundle;

    .line 1515
    .line 1516
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 1517
    .line 1518
    .line 1519
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->parseArguments(Landroid/os/Bundle;)Z

    .line 1520
    .line 1521
    .line 1522
    goto :goto_25

    .line 1523
    :cond_4a
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1524
    .line 1525
    .line 1526
    const/4 v1, 0x0

    .line 1527
    throw v1

    .line 1528
    :cond_4b
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1529
    .line 1530
    .line 1531
    throw v1

    .line 1532
    :cond_4c
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1533
    .line 1534
    .line 1535
    throw v1

    .line 1536
    :cond_4d
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1537
    .line 1538
    .line 1539
    throw v1

    .line 1540
    :cond_4e
    move-object/from16 v1, p0

    .line 1541
    .line 1542
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1543
    .line 1544
    .line 1545
    throw v1

    .line 1546
    :cond_4f
    move-object/from16 v1, p0

    .line 1547
    .line 1548
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1549
    .line 1550
    .line 1551
    throw v1

    .line 1552
    :cond_50
    move-object/from16 v1, p0

    .line 1553
    .line 1554
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1555
    .line 1556
    .line 1557
    throw v1

    .line 1558
    :cond_51
    move-object/from16 v1, p0

    .line 1559
    .line 1560
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1561
    .line 1562
    .line 1563
    throw v1

    .line 1564
    :cond_52
    move-object/from16 v1, p0

    .line 1565
    .line 1566
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1567
    .line 1568
    .line 1569
    throw v1

    .line 1570
    :cond_53
    move-object/from16 v1, p0

    .line 1571
    .line 1572
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1573
    .line 1574
    .line 1575
    throw v1

    .line 1576
    :cond_54
    move-object/from16 v1, p0

    .line 1577
    .line 1578
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1579
    .line 1580
    .line 1581
    throw v1

    .line 1582
    :cond_55
    :goto_25
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 1583
    .line 1584
    .line 1585
    move-result-object v0

    .line 1586
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 1587
    .line 1588
    .line 1589
    move-result-object v1

    .line 1590
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1591
    .line 1592
    .line 1593
    invoke-static {v1}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 1594
    .line 1595
    .line 1596
    move-result v0

    .line 1597
    if-nez v0, :cond_57

    .line 1598
    .line 1599
    iget-object v1, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 1600
    .line 1601
    if-eqz v1, :cond_56

    .line 1602
    .line 1603
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->hasOfflineLyrics()Z

    .line 1604
    .line 1605
    .line 1606
    move-result v3

    .line 1607
    goto :goto_26

    .line 1608
    :cond_56
    const/4 v3, 0x0

    .line 1609
    :goto_26
    if-eqz v3, :cond_57

    .line 1610
    .line 1611
    move v3, v4

    .line 1612
    goto :goto_27

    .line 1613
    :cond_57
    const/4 v3, 0x0

    .line 1614
    :goto_27
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 1615
    .line 1616
    .line 1617
    move-result-object v1

    .line 1618
    if-eqz v1, :cond_5a

    .line 1619
    .line 1620
    if-nez v3, :cond_58

    .line 1621
    .line 1622
    if-eqz v0, :cond_5a

    .line 1623
    .line 1624
    :cond_58
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 1625
    .line 1626
    invoke-static {v0}, Lcom/apple/android/music/player/f1;->i(Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 1627
    .line 1628
    .line 1629
    move-result v0

    .line 1630
    if-eqz v0, :cond_5a

    .line 1631
    .line 1632
    invoke-static {}, Lja/i0;->a()Z

    .line 1633
    .line 1634
    .line 1635
    move-result v0

    .line 1636
    if-eqz v0, :cond_5a

    .line 1637
    .line 1638
    const/16 v25, 0x0

    .line 1639
    .line 1640
    invoke-static/range {v25 .. v25}, Lja/i0;->o(Z)V

    .line 1641
    .line 1642
    .line 1643
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 1644
    .line 1645
    if-eqz v0, :cond_59

    .line 1646
    .line 1647
    iget-object v0, v0, Lq8/la;->l0:Lq8/t2;

    .line 1648
    .line 1649
    iget-object v0, v0, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 1650
    .line 1651
    invoke-virtual {v0}, Landroid/view/View;->isSelected()Z

    .line 1652
    .line 1653
    .line 1654
    move-result v0

    .line 1655
    if-eqz v0, :cond_5a

    .line 1656
    .line 1657
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 1658
    .line 1659
    new-instance v1, Landroidx/room/C;

    .line 1660
    .line 1661
    invoke-direct {v1, v8, v4}, Landroidx/room/C;-><init>(Ljava/lang/Object;I)V

    .line 1662
    .line 1663
    .line 1664
    const-wide/16 v2, 0x1f4

    .line 1665
    .line 1666
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1667
    .line 1668
    .line 1669
    return-void

    .line 1670
    :cond_59
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1671
    .line 1672
    .line 1673
    const/4 v1, 0x0

    .line 1674
    throw v1

    .line 1675
    :cond_5a
    return-void

    .line 1676
    :cond_5b
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 1677
    .line 1678
    .line 1679
    move-result-object v2

    .line 1680
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerSizeResult()Landroidx/lifecycle/H;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v2

    .line 1684
    iget-object v3, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->p0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;

    .line 1685
    .line 1686
    if-eqz v3, :cond_5c

    .line 1687
    .line 1688
    invoke-virtual {v2, v3}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 1689
    .line 1690
    .line 1691
    :cond_5c
    new-instance v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;

    .line 1692
    .line 1693
    invoke-direct {v3, v2, v8, v0, v1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;-><init>(Landroidx/lifecycle/H;Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;Lz3/y;)V

    .line 1694
    .line 1695
    .line 1696
    invoke-virtual {v8}, Landroidx/fragment/app/o;->isAdded()Z

    .line 1697
    .line 1698
    .line 1699
    move-result v0

    .line 1700
    if-eqz v0, :cond_5d

    .line 1701
    .line 1702
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v0

    .line 1706
    invoke-virtual {v2, v0, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1707
    .line 1708
    .line 1709
    :cond_5d
    iput-object v3, v8, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->p0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;

    .line 1710
    .line 1711
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 2

    .line 1
    const-string v0, "videoSize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 7
    .line 8
    iget v0, p1, Lz3/W;->b:I

    .line 9
    .line 10
    iget v1, p1, Lz3/W;->c:F

    .line 11
    .line 12
    iget p1, p1, Lz3/W;->a:I

    .line 13
    .line 14
    invoke-virtual {p0, v1, p1, v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->i(FII)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
