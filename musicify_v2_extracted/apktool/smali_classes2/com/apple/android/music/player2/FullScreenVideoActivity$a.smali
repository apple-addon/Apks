.class public final Lcom/apple/android/music/player2/FullScreenVideoActivity$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player2/FullScreenVideoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V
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
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$a;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onCues(LB3/c;)V
    .locals 1

    .line 1
    const-string v0, "cueGroup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$a;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, LB3/c;->a:LUf/l0;

    .line 13
    .line 14
    iget-object p0, p0, Lq8/G;->Z:Landroidx/media3/ui/SubtitleView;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/media3/ui/SubtitleView;->setCues(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string p0, "binding"

    .line 21
    .line 22
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    throw p0
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 2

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
    move-result-object v0

    .line 12
    iget-object p2, p2, Lz3/F$b;->a:Lz3/q;

    .line 13
    .line 14
    invoke-virtual {p2, v0}, Lz3/q;->a([I)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_7

    .line 19
    .line 20
    invoke-interface {p1}, Lz3/F;->getPlaybackState()I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {p2, p1}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    sget p2, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$a;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 35
    .line 36
    const/4 p2, 0x2

    .line 37
    if-eq p1, p2, :cond_0

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p1, 0x0

    .line 42
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayed()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eq p1, p2, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setPauseDisplayed(Z)V

    .line 57
    .line 58
    .line 59
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->resetFadePlayerControlsJob()V

    .line 64
    .line 65
    .line 66
    const/16 p2, 0x80

    .line 67
    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {v0, p2}, Landroid/view/Window;->addFlags(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0, p2}, Landroid/view/Window;->clearFlags(I)V

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_1
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    new-instance p2, LG5/e;

    .line 96
    .line 97
    invoke-direct {p2, p0, v1}, LG5/e;-><init>(Ljava/lang/Object;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, p2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->resetIncrementPlaybackPositionJob(Loi/a;)V

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->cancelIncrementPlaybackPositionJob()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    if-eqz p2, :cond_5

    .line 120
    .line 121
    invoke-virtual {p2}, LJ4/B;->getCurrentPosition()J

    .line 122
    .line 123
    .line 124
    move-result-wide v0

    .line 125
    goto :goto_2

    .line 126
    :cond_5
    const-wide/16 v0, 0x0

    .line 127
    .line 128
    :goto_2
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->notifyPlaybackPosition(J)V

    .line 129
    .line 130
    .line 131
    :goto_3
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-eqz p1, :cond_6

    .line 136
    .line 137
    invoke-virtual {p1}, LJ4/B;->O()Lz3/W;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    goto :goto_4

    .line 142
    :cond_6
    const/4 p1, 0x0

    .line 143
    :goto_4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->X(Lz3/W;)V

    .line 144
    .line 145
    .line 146
    :cond_7
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 8

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$a;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p1, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 15
    .line 16
    const-string v2, ""

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-static {v1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    :cond_0
    move-object v1, v2

    .line 37
    :cond_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setMediaTitle(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p1, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-static {v1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-nez v1, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move-object v2, v1

    .line 66
    :cond_3
    :goto_0
    invoke-virtual {v0, v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setMediaSubtitle(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getTotalDurationMillis()J

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    const-wide/16 v4, 0x0

    .line 86
    .line 87
    if-eqz v3, :cond_4

    .line 88
    .line 89
    invoke-virtual {v3}, LJ4/B;->getDuration()J

    .line 90
    .line 91
    .line 92
    move-result-wide v6

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    move-wide v6, v4

    .line 95
    :goto_1
    invoke-virtual {v2, v6, v7}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setTotalDurationMillis(J)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getTotalDurationMillis()J

    .line 103
    .line 104
    .line 105
    move-result-wide v2

    .line 106
    cmp-long v2, v0, v2

    .line 107
    .line 108
    if-eqz v2, :cond_5

    .line 109
    .line 110
    cmp-long v0, v0, v4

    .line 111
    .line 112
    if-nez v0, :cond_5

    .line 113
    .line 114
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 115
    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    iget-boolean v0, v0, Lq8/G;->c0:Z

    .line 119
    .line 120
    if-nez v0, :cond_5

    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const/4 v1, 0x1

    .line 127
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisible(Z)V

    .line 128
    .line 129
    .line 130
    :cond_5
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 131
    .line 132
    if-eqz p1, :cond_6

    .line 133
    .line 134
    const-string v0, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    goto :goto_2

    .line 145
    :cond_6
    const/4 p1, 0x0

    .line 146
    :goto_2
    if-nez p1, :cond_7

    .line 147
    .line 148
    invoke-static {}, LC3/k;->e()V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_7
    const/4 v0, 0x2

    .line 153
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eq v1, v0, :cond_b

    .line 158
    .line 159
    const/4 v0, 0x7

    .line 160
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eq v1, v0, :cond_b

    .line 165
    .line 166
    const/4 v0, 0x6

    .line 167
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eq v1, v0, :cond_b

    .line 172
    .line 173
    const/4 v0, 0x3

    .line 174
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eq v1, v0, :cond_b

    .line 179
    .line 180
    const/4 v0, 0x4

    .line 181
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-ne v1, v0, :cond_8

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-nez p1, :cond_a

    .line 193
    .line 194
    iget-boolean p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->f0:Z

    .line 195
    .line 196
    if-nez p1, :cond_9

    .line 197
    .line 198
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 199
    .line 200
    .line 201
    :cond_9
    return-void

    .line 202
    :cond_a
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 203
    .line 204
    .line 205
    :cond_b
    :goto_3
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 1

    .line 1
    const-string v0, "videoSize"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$a;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->X(Lz3/W;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
