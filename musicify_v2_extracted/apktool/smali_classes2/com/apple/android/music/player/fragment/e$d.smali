.class public final Lcom/apple/android/music/player/fragment/e$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/apple/android/music/player/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/e$d;->b:Lcom/apple/android/music/player/fragment/e;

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
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/e$d;->b:Lcom/apple/android/music/player/fragment/e;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v2, :cond_3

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
    iput-boolean v5, p0, Lcom/apple/android/music/player/fragment/e$d;->a:Z

    .line 27
    .line 28
    invoke-static {v2, v5}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 33
    .line 34
    iput p0, v5, Lcom/apple/android/music/player/Y0;->d:I

    .line 35
    .line 36
    const/16 v6, 0x146

    .line 37
    .line 38
    invoke-virtual {v5, v6}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/m;->K1()V

    .line 42
    .line 43
    .line 44
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 45
    .line 46
    invoke-static {p1, v5}, Lcom/apple/android/music/player/f1;->j(Lz3/F;Lcom/apple/android/music/player/Y0;)V

    .line 47
    .line 48
    .line 49
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 50
    .line 51
    iget-object v6, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 52
    .line 53
    iput-object v6, v5, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 54
    .line 55
    const/4 v5, 0x1

    .line 56
    if-eqz p0, :cond_0

    .line 57
    .line 58
    if-ne p0, v5, :cond_1

    .line 59
    .line 60
    :cond_0
    iget-object v6, v3, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 61
    .line 62
    const v7, 0x7f0a077c

    .line 63
    .line 64
    .line 65
    const-wide/16 v8, 0x64

    .line 66
    .line 67
    invoke-virtual {v6, v7, v8, v9}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-virtual {v3, v2}, Lcom/apple/android/music/player/fragment/e;->X1(I)V

    .line 71
    .line 72
    .line 73
    if-ne p0, v5, :cond_2

    .line 74
    .line 75
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-interface {p1}, Lz3/F;->O()Lz3/W;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iget v2, p0, Lz3/W;->a:I

    .line 90
    .line 91
    iget v5, p0, Lz3/W;->b:I

    .line 92
    .line 93
    iget p0, p0, Lz3/W;->c:F

    .line 94
    .line 95
    invoke-virtual {v3, p0, v2, v5}, Lcom/apple/android/music/player/fragment/m;->M1(FII)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v3}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_3

    .line 103
    .line 104
    invoke-virtual {p0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 109
    .line 110
    const-string v5, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 111
    .line 112
    invoke-virtual {p0, v5, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    invoke-virtual {v2, v5}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 117
    .line 118
    .line 119
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 120
    .line 121
    const-string v5, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"

    .line 122
    .line 123
    invoke-virtual {p0, v5, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 124
    .line 125
    .line 126
    const/16 v5, 0x10e

    .line 127
    .line 128
    invoke-virtual {v2, v5}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 129
    .line 130
    .line 131
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 132
    .line 133
    const-string v5, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK"

    .line 134
    .line 135
    invoke-virtual {p0, v5, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    iput-boolean v5, v2, Lcom/apple/android/music/player/Y0;->Q:Z

    .line 140
    .line 141
    const/16 v5, 0x23

    .line 142
    .line 143
    invoke-virtual {v2, v5}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    iget-object v2, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 147
    .line 148
    const-string v5, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON"

    .line 149
    .line 150
    const/4 v6, 0x2

    .line 151
    invoke-virtual {p0, v5, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    iput p0, v2, Lcom/apple/android/music/player/Y0;->L:I

    .line 156
    .line 157
    const/16 p0, 0x147

    .line 158
    .line 159
    invoke-virtual {v2, p0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 160
    .line 161
    .line 162
    :cond_3
    iget-object p0, p2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 163
    .line 164
    const/16 v2, 0x9

    .line 165
    .line 166
    invoke-virtual {p0, v2}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    if-eqz p0, :cond_4

    .line 171
    .line 172
    invoke-interface {p1}, Lz3/F;->getShuffleModeEnabled()Z

    .line 173
    .line 174
    .line 175
    move-result p0

    .line 176
    iget-object v5, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 177
    .line 178
    iget-boolean v6, v5, Lcom/apple/android/music/player/Y0;->x:Z

    .line 179
    .line 180
    if-eq p0, v6, :cond_4

    .line 181
    .line 182
    iput-boolean p0, v5, Lcom/apple/android/music/player/Y0;->x:Z

    .line 183
    .line 184
    :cond_4
    iget-object p0, p2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 185
    .line 186
    const/16 v5, 0x8

    .line 187
    .line 188
    invoke-virtual {p0, v5}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-eqz p0, :cond_5

    .line 193
    .line 194
    invoke-interface {p1}, Lz3/F;->getRepeatMode()I

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    iget-object v6, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 199
    .line 200
    iget v7, v6, Lcom/apple/android/music/player/Y0;->H:I

    .line 201
    .line 202
    if-eq p0, v7, :cond_5

    .line 203
    .line 204
    iput p0, v6, Lcom/apple/android/music/player/Y0;->H:I

    .line 205
    .line 206
    :cond_5
    iget-object p0, p2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 207
    .line 208
    invoke-virtual {p0, v4}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    if-eqz p0, :cond_6

    .line 213
    .line 214
    invoke-interface {p1}, Lz3/F;->getCurrentTimeline()Lz3/M;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    invoke-virtual {v3, p0}, Lcom/apple/android/music/player/fragment/e;->c2(Lz3/M;)V

    .line 219
    .line 220
    .line 221
    :cond_6
    filled-new-array {v0, v1, v2, v5, v4}, [I

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-virtual {p2, p0}, Lz3/q;->a([I)Z

    .line 226
    .line 227
    .line 228
    move-result p0

    .line 229
    if-eqz p0, :cond_7

    .line 230
    .line 231
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 232
    .line 233
    invoke-static {p1, p0}, Lcom/apple/android/music/player/f1;->j(Lz3/F;Lcom/apple/android/music/player/Y0;)V

    .line 234
    .line 235
    .line 236
    :cond_7
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/e$d;->b:Lcom/apple/android/music/player/fragment/e;

    .line 3
    .line 4
    invoke-interface {v1}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    iget-object v3, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 9
    .line 10
    if-eqz v3, :cond_0

    .line 11
    .line 12
    const-string v4, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 13
    .line 14
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v3, v1, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {v4, v3}, Lcom/apple/android/music/player/f1;->h(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v4, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 28
    .line 29
    iget v4, v4, Lcom/apple/android/music/player/Y0;->H:I

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    iget-boolean v4, p0, Lcom/apple/android/music/player/fragment/e$d;->a:Z

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    move v4, v0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v4, v5

    .line 41
    :goto_0
    iput-boolean v5, p0, Lcom/apple/android/music/player/fragment/e$d;->a:Z

    .line 42
    .line 43
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/e;->a0:[B

    .line 44
    .line 45
    iget-object v6, p1, Lz3/y;->k:[B

    .line 46
    .line 47
    invoke-static {p0, v6}, Ljava/util/Arrays;->equals([B[B)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    xor-int/2addr v0, p0

    .line 52
    if-nez p0, :cond_2

    .line 53
    .line 54
    iput-object v6, v1, Lcom/apple/android/music/player/fragment/e;->a0:[B

    .line 55
    .line 56
    :cond_2
    if-nez v3, :cond_3

    .line 57
    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    if-eqz v4, :cond_4

    .line 61
    .line 62
    :cond_3
    sget p0, Lcom/apple/android/music/player/fragment/e;->k0:I

    .line 63
    .line 64
    new-instance p0, Lcom/apple/android/music/player/fragment/e$c;

    .line 65
    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 67
    .line 68
    .line 69
    iput-boolean v3, p0, Lcom/apple/android/music/player/fragment/e$c;->a:Z

    .line 70
    .line 71
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/e$c;->b:Z

    .line 72
    .line 73
    iput-boolean v4, p0, Lcom/apple/android/music/player/fragment/e$c;->c:Z

    .line 74
    .line 75
    invoke-static {p1}, Lcom/apple/android/music/player/P;->a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v1, p1, v0, p0}, Lcom/apple/android/music/player/fragment/e;->b2(Lz3/y;Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/fragment/e$c;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    if-eqz v2, :cond_5

    .line 83
    .line 84
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 85
    .line 86
    invoke-virtual {v2}, LJ4/B;->g()Landroid/os/Bundle;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v0, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 91
    .line 92
    invoke-virtual {p1, v0, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Y0;->k(Z)V

    .line 97
    .line 98
    .line 99
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 100
    .line 101
    invoke-static {v2, p0}, Lcom/apple/android/music/player/f1;->j(Lz3/F;Lcom/apple/android/music/player/Y0;)V

    .line 102
    .line 103
    .line 104
    :cond_5
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 2

    .line 1
    iget v0, p1, Lz3/W;->a:I

    .line 2
    .line 3
    iget v1, p1, Lz3/W;->b:I

    .line 4
    .line 5
    iget p1, p1, Lz3/W;->c:F

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/e$d;->b:Lcom/apple/android/music/player/fragment/e;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/player/fragment/m;->M1(FII)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
