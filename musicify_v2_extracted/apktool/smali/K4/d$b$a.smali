.class public final LK4/d$b$a;
.super Landroid/media/browse/MediaBrowser$ConnectionCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/d$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LK4/d$b;


# direct methods
.method public constructor <init>(LK4/d$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK4/d$b$a;->a:LK4/d$b;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/browse/MediaBrowser$ConnectionCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onConnected()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LK4/d$b$a;->a:LK4/d$b;

    .line 3
    .line 4
    iget-object v1, p0, LK4/d$b;->b:LK4/d$e;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_4

    .line 8
    .line 9
    iget-object v3, v1, LK4/d$e;->b:Landroid/media/browse/MediaBrowser;

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {v3}, Landroid/media/browse/MediaBrowser;->getExtras()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-static {v4}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :cond_0
    const-string v5, "extra_service_version"

    .line 24
    .line 25
    invoke-virtual {v4, v5, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    const-string v5, "extra_messenger"

    .line 29
    .line 30
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    new-instance v6, LK4/d$i;

    .line 37
    .line 38
    iget-object v7, v1, LK4/d$e;->c:Landroid/os/Bundle;

    .line 39
    .line 40
    invoke-direct {v6, v5, v7}, LK4/d$i;-><init>(Landroid/os/IBinder;Landroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    iput-object v6, v1, LK4/d$e;->f:LK4/d$i;

    .line 44
    .line 45
    new-instance v5, Landroid/os/Messenger;

    .line 46
    .line 47
    iget-object v7, v1, LK4/d$e;->d:LK4/d$a;

    .line 48
    .line 49
    invoke-direct {v5, v7}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    .line 50
    .line 51
    .line 52
    iput-object v5, v1, LK4/d$e;->g:Landroid/os/Messenger;

    .line 53
    .line 54
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    new-instance v8, Ljava/lang/ref/WeakReference;

    .line 58
    .line 59
    invoke-direct {v8, v5}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object v8, v7, LK4/d$a;->b:Ljava/lang/ref/WeakReference;

    .line 63
    .line 64
    :try_start_1
    iget-object v7, v1, LK4/d$e;->a:Landroid/content/Context;

    .line 65
    .line 66
    new-instance v8, Landroid/os/Bundle;

    .line 67
    .line 68
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string v9, "data_package_name"

    .line 72
    .line 73
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-virtual {v8, v9, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v7, "data_calling_pid"

    .line 81
    .line 82
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    invoke-virtual {v8, v7, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 87
    .line 88
    .line 89
    const-string v7, "data_root_hints"

    .line 90
    .line 91
    iget-object v9, v6, LK4/d$i;->b:Landroid/os/Bundle;

    .line 92
    .line 93
    invoke-virtual {v8, v7, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 94
    .line 95
    .line 96
    const/4 v7, 0x6

    .line 97
    invoke-virtual {v6, v7, v8, v5}, LK4/d$i;->a(ILandroid/os/Bundle;Landroid/os/Messenger;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :catch_0
    const-string v5, "Remote error registering client messenger."

    .line 102
    .line 103
    invoke-static {v5}, LC3/x;->f(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    :goto_0
    const-string v5, "extra_session_binder"

    .line 107
    .line 108
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    sget v5, LK4/b$a;->f:I

    .line 113
    .line 114
    if-nez v4, :cond_2

    .line 115
    .line 116
    move-object v5, v2

    .line 117
    goto :goto_1

    .line 118
    :cond_2
    const-string v5, "android.support.v4.media.session.IMediaSession"

    .line 119
    .line 120
    invoke-interface {v4, v5}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    if-eqz v5, :cond_3

    .line 125
    .line 126
    instance-of v6, v5, LK4/b;

    .line 127
    .line 128
    if-eqz v6, :cond_3

    .line 129
    .line 130
    check-cast v5, LK4/b;

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_3
    new-instance v5, LK4/b$a$a;

    .line 134
    .line 135
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 136
    .line 137
    .line 138
    iput-object v4, v5, LK4/b$a$a;->f:Landroid/os/IBinder;

    .line 139
    .line 140
    :goto_1
    if-eqz v5, :cond_4

    .line 141
    .line 142
    invoke-virtual {v3}, Landroid/media/browse/MediaBrowser;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    new-instance v4, LK4/A$h;

    .line 147
    .line 148
    invoke-direct {v4, v3, v5}, LK4/A$h;-><init>(Landroid/media/session/MediaSession$Token;LK4/b;)V

    .line 149
    .line 150
    .line 151
    iput-object v4, v1, LK4/d$e;->h:LK4/A$h;

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :catch_1
    move-exception v1

    .line 155
    const-string v3, "Unexpected IllegalStateException"

    .line 156
    .line 157
    invoke-static {v3, v1}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    :cond_4
    :goto_2
    check-cast p0, LJ4/o1$a;

    .line 161
    .line 162
    iget-object p0, p0, LJ4/o1$a;->c:LJ4/o1;

    .line 163
    .line 164
    iget-object v1, p0, LJ4/o1;->j:LK4/d;

    .line 165
    .line 166
    if-eqz v1, :cond_6

    .line 167
    .line 168
    iget-object v1, v1, LK4/d;->a:LK4/d$f;

    .line 169
    .line 170
    iget-object v3, v1, LK4/d$e;->h:LK4/A$h;

    .line 171
    .line 172
    if-nez v3, :cond_5

    .line 173
    .line 174
    iget-object v3, v1, LK4/d$e;->b:Landroid/media/browse/MediaBrowser;

    .line 175
    .line 176
    invoke-virtual {v3}, Landroid/media/browse/MediaBrowser;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    new-instance v4, LK4/A$h;

    .line 181
    .line 182
    invoke-direct {v4, v3, v2}, LK4/A$h;-><init>(Landroid/media/session/MediaSession$Token;LK4/b;)V

    .line 183
    .line 184
    .line 185
    iput-object v4, v1, LK4/d$e;->h:LK4/A$h;

    .line 186
    .line 187
    :cond_5
    iget-object v1, v1, LK4/d$e;->h:LK4/A$h;

    .line 188
    .line 189
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    new-instance v3, LJ4/g1;

    .line 194
    .line 195
    invoke-direct {v3, p0, v0, v1}, LJ4/g1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v3}, LJ4/B;->p0(Ljava/lang/Runnable;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    iget-object v0, v0, LJ4/B;->e:Landroid/os/Handler;

    .line 206
    .line 207
    new-instance v1, LJ4/c;

    .line 208
    .line 209
    const/4 v2, 0x1

    .line 210
    invoke-direct {v1, p0, v2}, LJ4/c;-><init>(Ljava/lang/Object;I)V

    .line 211
    .line 212
    .line 213
    const-wide/16 v2, 0x1f4

    .line 214
    .line 215
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 216
    .line 217
    .line 218
    :cond_6
    return-void
.end method

.method public final onConnectionFailed()V
    .locals 1

    .line 1
    iget-object p0, p0, LK4/d$b$a;->a:LK4/d$b;

    .line 2
    .line 3
    iget-object v0, p0, LK4/d$b;->b:LK4/d$e;

    .line 4
    .line 5
    check-cast p0, LJ4/o1$a;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/o1$a;->c:LJ4/o1;

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onConnectionSuspended()V
    .locals 3

    .line 1
    iget-object p0, p0, LK4/d$b$a;->a:LK4/d$b;

    .line 2
    .line 3
    iget-object v0, p0, LK4/d$b;->b:LK4/d$e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, v0, LK4/d$e;->f:LK4/d$i;

    .line 9
    .line 10
    iput-object v1, v0, LK4/d$e;->g:Landroid/os/Messenger;

    .line 11
    .line 12
    iput-object v1, v0, LK4/d$e;->h:LK4/A$h;

    .line 13
    .line 14
    iget-object v0, v0, LK4/d$e;->d:LK4/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iput-object v2, v0, LK4/d$a;->b:Ljava/lang/ref/WeakReference;

    .line 25
    .line 26
    :cond_0
    check-cast p0, LJ4/o1$a;

    .line 27
    .line 28
    iget-object p0, p0, LJ4/o1$a;->c:LJ4/o1;

    .line 29
    .line 30
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
