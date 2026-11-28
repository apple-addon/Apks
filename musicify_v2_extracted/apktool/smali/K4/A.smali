.class public final LK4/A;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK4/A$f;,
        LK4/A$c;,
        LK4/A$e;,
        LK4/A$d;,
        LK4/A$b;,
        LK4/A$h;,
        LK4/A$g;
    }
.end annotation


# instance fields
.field public final a:LK4/A$f;

.field public final b:LK4/x;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_7

    .line 9
    .line 10
    const-string v0, "android.intent.action.MEDIA_BUTTON"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez p3, :cond_2

    .line 15
    .line 16
    sget p3, LK4/w;->a:I

    .line 17
    .line 18
    new-instance p3, Landroid/content/Intent;

    .line 19
    .line 20
    invoke-direct {p3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p3, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3, p3, v2}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    const/4 v4, 0x1

    .line 43
    if-ne v3, v4, :cond_0

    .line 44
    .line 45
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    check-cast p3, Landroid/content/pm/ResolveInfo;

    .line 50
    .line 51
    new-instance v3, Landroid/content/ComponentName;

    .line 52
    .line 53
    iget-object p3, p3, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 54
    .line 55
    iget-object v4, p3, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 56
    .line 57
    iget-object p3, p3, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 58
    .line 59
    invoke-direct {v3, v4, p3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    move-object p3, v3

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    if-le p3, v4, :cond_1

    .line 69
    .line 70
    const-string p3, "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null."

    .line 71
    .line 72
    invoke-static {p3}, LC3/x;->g(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    move-object p3, v1

    .line 76
    :goto_0
    if-nez p3, :cond_2

    .line 77
    .line 78
    const-string v3, "Couldn\'t find a unique registered media button receiver in the given context."

    .line 79
    .line 80
    invoke-static {v3}, LC3/x;->f(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    if-eqz p3, :cond_4

    .line 84
    .line 85
    if-nez p4, :cond_4

    .line 86
    .line 87
    new-instance p4, Landroid/content/Intent;

    .line 88
    .line 89
    invoke-direct {p4, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p4, p3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 93
    .line 94
    .line 95
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 96
    .line 97
    const/16 v0, 0x1f

    .line 98
    .line 99
    if-lt p3, v0, :cond_3

    .line 100
    .line 101
    const/high16 p3, 0x2000000

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_3
    move p3, v2

    .line 105
    :goto_1
    invoke-static {p1, v2, p4, p3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    :cond_4
    new-instance p3, LK4/A$f;

    .line 110
    .line 111
    invoke-direct {p3, p1, p2, p5}, LK4/A$d;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 112
    .line 113
    .line 114
    iput-object p3, p0, LK4/A;->a:LK4/A$f;

    .line 115
    .line 116
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    new-instance p5, Landroid/os/Handler;

    .line 121
    .line 122
    if-eqz p2, :cond_5

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    :goto_2
    invoke-direct {p5, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 130
    .line 131
    .line 132
    new-instance p2, LK4/A$a;

    .line 133
    .line 134
    invoke-direct {p2}, LK4/A$b;-><init>()V

    .line 135
    .line 136
    .line 137
    iget-object v0, p3, LK4/A$d;->d:Ljava/lang/Object;

    .line 138
    .line 139
    monitor-enter v0

    .line 140
    :try_start_0
    iput-object p2, p3, LK4/A$d;->l:LK4/A$b;

    .line 141
    .line 142
    iget-object v2, p3, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 143
    .line 144
    iget-object v3, p2, LK4/A$b;->b:LK4/A$b$b;

    .line 145
    .line 146
    invoke-virtual {v2, v3, p5}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;Landroid/os/Handler;)V

    .line 147
    .line 148
    .line 149
    iget-object v2, p2, LK4/A$b;->a:Ljava/lang/Object;

    .line 150
    .line 151
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 152
    :try_start_1
    new-instance v3, Ljava/lang/ref/WeakReference;

    .line 153
    .line 154
    invoke-direct {v3, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iput-object v3, p2, LK4/A$b;->c:Ljava/lang/ref/WeakReference;

    .line 158
    .line 159
    iget-object v3, p2, LK4/A$b;->d:LK4/A$b$a;

    .line 160
    .line 161
    if-eqz v3, :cond_6

    .line 162
    .line 163
    invoke-virtual {v3, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    goto :goto_3

    .line 167
    :catchall_0
    move-exception p0

    .line 168
    goto :goto_4

    .line 169
    :cond_6
    :goto_3
    new-instance v1, LK4/A$b$a;

    .line 170
    .line 171
    invoke-virtual {p5}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 172
    .line 173
    .line 174
    move-result-object p5

    .line 175
    invoke-direct {v1, p2, p5}, LK4/A$b$a;-><init>(LK4/A$b;Landroid/os/Looper;)V

    .line 176
    .line 177
    .line 178
    iput-object v1, p2, LK4/A$b;->d:LK4/A$b$a;

    .line 179
    .line 180
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 181
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 182
    iget-object p2, p3, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 183
    .line 184
    invoke-virtual {p2, p4}, Landroid/media/session/MediaSession;->setMediaButtonReceiver(Landroid/app/PendingIntent;)V

    .line 185
    .line 186
    .line 187
    new-instance p2, LK4/x;

    .line 188
    .line 189
    iget-object p3, p3, LK4/A$d;->c:LK4/A$h;

    .line 190
    .line 191
    invoke-direct {p2, p1, p3}, LK4/x;-><init>(Landroid/content/Context;LK4/A$h;)V

    .line 192
    .line 193
    .line 194
    iput-object p2, p0, LK4/A;->b:LK4/x;

    .line 195
    .line 196
    return-void

    .line 197
    :catchall_1
    move-exception p0

    .line 198
    goto :goto_5

    .line 199
    :goto_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 200
    :try_start_4
    throw p0

    .line 201
    :goto_5
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 202
    throw p0

    .line 203
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 204
    .line 205
    const-string p1, "tag must not be null or empty"

    .line 206
    .line 207
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    throw p0
.end method


# virtual methods
.method public final a()LK4/B$b;
    .locals 1

    .line 1
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 2
    .line 3
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/media/session/MediaSession;->getCurrentControllerInfo()Landroid/media/session/MediaSessionManager$RemoteUserInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, LK4/B$b;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LK4/B$b;-><init>(Landroid/media/session/MediaSessionManager$RemoteUserInfo;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final b(LK4/C;)V
    .locals 8

    .line 1
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 2
    .line 3
    iput-object p1, p0, LK4/A$d;->g:LK4/C;

    .line 4
    .line 5
    iget-object v1, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/os/RemoteCallbackList;->beginBroadcast()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/lit8 v0, v0, -0x1

    .line 15
    .line 16
    move v2, v0

    .line 17
    :goto_0
    if-ltz v2, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LK4/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    :try_start_1
    invoke-interface {v0, p1}, LK4/a;->n3(LK4/C;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    move-object p0, v0

    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :catch_0
    move-exception v0

    .line 36
    :try_start_2
    const-string v3, "Dead object in setPlaybackState."

    .line 37
    .line 38
    invoke-static {v3, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/os/RemoteCallbackList;->finishBroadcast()V

    .line 47
    .line 48
    .line 49
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 51
    .line 52
    iget-object v0, p1, LK4/C;->x:Landroid/media/session/PlaybackState;

    .line 53
    .line 54
    if-nez v0, :cond_4

    .line 55
    .line 56
    new-instance v1, Landroid/media/session/PlaybackState$Builder;

    .line 57
    .line 58
    invoke-direct {v1}, Landroid/media/session/PlaybackState$Builder;-><init>()V

    .line 59
    .line 60
    .line 61
    iget v5, p1, LK4/C;->d:F

    .line 62
    .line 63
    iget-wide v6, p1, LK4/C;->h:J

    .line 64
    .line 65
    iget v2, p1, LK4/C;->a:I

    .line 66
    .line 67
    iget-wide v3, p1, LK4/C;->b:J

    .line 68
    .line 69
    invoke-virtual/range {v1 .. v7}, Landroid/media/session/PlaybackState$Builder;->setState(IJFJ)Landroid/media/session/PlaybackState$Builder;

    .line 70
    .line 71
    .line 72
    iget-wide v2, p1, LK4/C;->c:J

    .line 73
    .line 74
    invoke-virtual {v1, v2, v3}, Landroid/media/session/PlaybackState$Builder;->setBufferedPosition(J)Landroid/media/session/PlaybackState$Builder;

    .line 75
    .line 76
    .line 77
    iget-wide v2, p1, LK4/C;->e:J

    .line 78
    .line 79
    invoke-virtual {v1, v2, v3}, Landroid/media/session/PlaybackState$Builder;->setActions(J)Landroid/media/session/PlaybackState$Builder;

    .line 80
    .line 81
    .line 82
    iget-object v0, p1, LK4/C;->g:Ljava/lang/CharSequence;

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Landroid/media/session/PlaybackState$Builder;->setErrorMessage(Ljava/lang/CharSequence;)Landroid/media/session/PlaybackState$Builder;

    .line 85
    .line 86
    .line 87
    iget-object v0, p1, LK4/C;->j:Ljava/util/AbstractCollection;

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :cond_1
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, LK4/C$b;

    .line 104
    .line 105
    iget-object v3, v2, LK4/C$b;->e:Landroid/media/session/PlaybackState$CustomAction;

    .line 106
    .line 107
    if-eqz v3, :cond_2

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_2
    new-instance v3, Landroid/media/session/PlaybackState$CustomAction$Builder;

    .line 111
    .line 112
    iget v4, v2, LK4/C$b;->c:I

    .line 113
    .line 114
    iget-object v5, v2, LK4/C$b;->a:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v6, v2, LK4/C$b;->b:Ljava/lang/CharSequence;

    .line 117
    .line 118
    invoke-direct {v3, v5, v6, v4}, Landroid/media/session/PlaybackState$CustomAction$Builder;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 119
    .line 120
    .line 121
    iget-object v2, v2, LK4/C$b;->d:Landroid/os/Bundle;

    .line 122
    .line 123
    invoke-virtual {v3, v2}, Landroid/media/session/PlaybackState$CustomAction$Builder;->setExtras(Landroid/os/Bundle;)Landroid/media/session/PlaybackState$CustomAction$Builder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3}, Landroid/media/session/PlaybackState$CustomAction$Builder;->build()Landroid/media/session/PlaybackState$CustomAction;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    :goto_3
    if-eqz v3, :cond_1

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Landroid/media/session/PlaybackState$Builder;->addCustomAction(Landroid/media/session/PlaybackState$CustomAction;)Landroid/media/session/PlaybackState$Builder;

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_3
    iget-wide v2, p1, LK4/C;->k:J

    .line 137
    .line 138
    invoke-virtual {v1, v2, v3}, Landroid/media/session/PlaybackState$Builder;->setActiveQueueItemId(J)Landroid/media/session/PlaybackState$Builder;

    .line 139
    .line 140
    .line 141
    iget-object v0, p1, LK4/C;->l:Landroid/os/Bundle;

    .line 142
    .line 143
    invoke-virtual {v1, v0}, Landroid/media/session/PlaybackState$Builder;->setExtras(Landroid/os/Bundle;)Landroid/media/session/PlaybackState$Builder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Landroid/media/session/PlaybackState$Builder;->build()Landroid/media/session/PlaybackState;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iput-object v0, p1, LK4/C;->x:Landroid/media/session/PlaybackState;

    .line 151
    .line 152
    :cond_4
    iget-object p1, p1, LK4/C;->x:Landroid/media/session/PlaybackState;

    .line 153
    .line 154
    invoke-virtual {p0, p1}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :goto_4
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 159
    throw p0
.end method
