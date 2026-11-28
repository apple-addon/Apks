.class Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;
.super Lde/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-direct {p0}, Lde/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAdBreakStatusUpdated()V
    .locals 0

    .line 1
    invoke-super {p0}, Lde/h$a;->onAdBreakStatusUpdated()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->MUSIC_USER_TOKEN_KEY:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public onMetadataUpdated()V
    .locals 7

    .line 1
    invoke-super {p0}, Lde/h$a;->onMetadataUpdated()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->x(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_5

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->k(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lce/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lde/h;->g()Lbe/p;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lde/h;->c()Lbe/n;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_5

    .line 30
    .line 31
    iget-object v2, v1, Lbe/n;->j:Lorg/json/JSONObject;

    .line 32
    .line 33
    iget v3, v1, Lbe/n;->b:I

    .line 34
    .line 35
    const/4 v4, -0x1

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    const-string v0, "localQueueItemId"

    .line 39
    .line 40
    const-string v3, "-1"

    .line 41
    .line 42
    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v5

    .line 50
    const-string v0, "localQueueUUID"

    .line 51
    .line 52
    const-string v3, ""

    .line 53
    .line 54
    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->j(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0, v5, v6}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    const-string v2, "Must be called from the main thread."

    .line 80
    .line 81
    invoke-static {v2}, Lne/m;->d(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, v0, Lde/d;->e:Landroid/util/SparseIntArray;

    .line 85
    .line 86
    invoke-virtual {v0, v3, v4}, Landroid/util/SparseIntArray;->get(II)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const-wide/16 v5, -0x1

    .line 91
    .line 92
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 93
    .line 94
    invoke-static {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 95
    .line 96
    .line 97
    invoke-static {v5, v6}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 101
    .line 102
    invoke-static {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->m(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 103
    .line 104
    .line 105
    if-eq v0, v4, :cond_1

    .line 106
    .line 107
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 108
    .line 109
    invoke-static {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-ne v2, v0, :cond_2

    .line 114
    .line 115
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 116
    .line 117
    invoke-static {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->m(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_4

    .line 122
    .line 123
    :cond_2
    iget-object v1, v1, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 124
    .line 125
    if-eqz v1, :cond_5

    .line 126
    .line 127
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 128
    .line 129
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 130
    .line 131
    .line 132
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 133
    .line 134
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 139
    .line 140
    invoke-static {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->m(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_3

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_3
    move v4, v1

    .line 148
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 149
    .line 150
    invoke-static {v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->s(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;I)V

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 154
    .line 155
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->r(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 159
    .line 160
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->j(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 165
    .line 166
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    invoke-interface {v0, v4, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyCurrentItemChanged(II)V

    .line 171
    .line 172
    .line 173
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 174
    .line 175
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->t(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 180
    .line 181
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 182
    .line 183
    .line 184
    :cond_5
    return-void
.end method

.method public onPreloadStatusUpdated()V
    .locals 2

    .line 1
    invoke-super {p0}, Lde/h$a;->onPreloadStatusUpdated()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->x(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->k(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lce/e;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lce/e;->k()Lde/h;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const-string v0, "Must be called from the main thread."

    .line 26
    .line 27
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-nez p0, :cond_0

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget v0, p0, Lbe/p;->y:I

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lbe/p;->a0(I)Lbe/n;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :goto_0
    if-eqz p0, :cond_1

    .line 45
    .line 46
    iget-object p0, p0, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 47
    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    iget-wide v0, p0, Lcom/google/android/gms/cast/MediaInfo;->e:J

    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public onQueueStatusUpdated()V
    .locals 1

    .line 1
    invoke-super {p0}, Lde/h$a;->onQueueStatusUpdated()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->x(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->k(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lce/e;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lce/e;->k()Lde/h;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lde/h;->f()Lde/d;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lde/d;->b()I

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public onSendingRemoteMediaRequest()V
    .locals 0

    .line 1
    invoke-super {p0}, Lde/h$a;->onSendingRemoteMediaRequest()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->MUSIC_USER_TOKEN_KEY:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public onStatusUpdated()V
    .locals 10

    .line 1
    invoke-super {p0}, Lde/h$a;->onStatusUpdated()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->x(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_5

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->k(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lce/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lde/h;->g()Lbe/p;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_5

    .line 27
    .line 28
    invoke-virtual {v0}, Lde/h;->g()Lbe/p;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget v0, v0, Lbe/p;->e:I

    .line 33
    .line 34
    iget v2, v1, Lbe/p;->e:I

    .line 35
    .line 36
    iget v3, v1, Lbe/p;->c:I

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 39
    .line 40
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 41
    .line 42
    .line 43
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 44
    .line 45
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 46
    .line 47
    .line 48
    const/4 v4, 0x1

    .line 49
    if-ne v2, v4, :cond_0

    .line 50
    .line 51
    iget v5, v1, Lbe/p;->f:I

    .line 52
    .line 53
    const/4 v6, 0x3

    .line 54
    if-ne v5, v6, :cond_0

    .line 55
    .line 56
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 57
    .line 58
    const/4 v5, 0x5

    .line 59
    invoke-static {v2, v5}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->w(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;I)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 64
    .line 65
    invoke-static {v5, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->w(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;I)V

    .line 66
    .line 67
    .line 68
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 69
    .line 70
    invoke-static {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->j(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 79
    .line 80
    invoke-static {v5}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    sub-int/2addr v6, v4

    .line 89
    const/4 v7, 0x0

    .line 90
    if-ne v5, v6, :cond_1

    .line 91
    .line 92
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 93
    .line 94
    invoke-static {v5}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    const/4 v6, -0x1

    .line 99
    if-eq v5, v6, :cond_2

    .line 100
    .line 101
    :cond_1
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 102
    .line 103
    invoke-static {v5}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    iget-object v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 108
    .line 109
    invoke-static {v6}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    if-ne v5, v6, :cond_3

    .line 114
    .line 115
    :cond_2
    move v5, v4

    .line 116
    goto :goto_1

    .line 117
    :cond_3
    move v5, v7

    .line 118
    :goto_1
    const-wide/16 v8, 0x0

    .line 119
    .line 120
    if-ne v0, v4, :cond_4

    .line 121
    .line 122
    if-nez v3, :cond_4

    .line 123
    .line 124
    iget-wide v3, v1, Lbe/p;->g:J

    .line 125
    .line 126
    cmp-long v1, v3, v8

    .line 127
    .line 128
    if-nez v1, :cond_4

    .line 129
    .line 130
    if-eqz v5, :cond_4

    .line 131
    .line 132
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 133
    .line 134
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->n(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_4

    .line 139
    .line 140
    invoke-interface {v2, v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 144
    .line 145
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->v(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 146
    .line 147
    .line 148
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 149
    .line 150
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->u(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 151
    .line 152
    .line 153
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 154
    .line 155
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->i(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 160
    .line 161
    invoke-static {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->j(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-interface {v3}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 170
    .line 171
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->q(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v4

    .line 175
    iget-object v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 176
    .line 177
    invoke-static {v6}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->o(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    invoke-virtual {v2, v3, v4, v5, v6}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 186
    .line 187
    .line 188
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 189
    .line 190
    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->q(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)J

    .line 191
    .line 192
    .line 193
    move-result-wide v1

    .line 194
    cmp-long v1, v1, v8

    .line 195
    .line 196
    if-eqz v1, :cond_5

    .line 197
    .line 198
    const/4 v1, 0x2

    .line 199
    if-ne v0, v1, :cond_5

    .line 200
    .line 201
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 202
    .line 203
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->v(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 204
    .line 205
    .line 206
    :cond_5
    return-void
.end method
