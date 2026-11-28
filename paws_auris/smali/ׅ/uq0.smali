.class public Lׅ/uq0;
.super Landroid/service/media/MediaBrowserService;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/s11;


# direct methods
.method public constructor <init>(Lׅ/s11;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/uq0;->B:Lׅ/s11;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/service/media/MediaBrowserService;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, Landroid/content/ContextWrapper;->attachBaseContext(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onGetRoot(Ljava/lang/String;ILandroid/os/Bundle;)Landroid/service/media/MediaBrowserService$BrowserRoot;
    .locals 9

    .line 1
    invoke-static {p3}, Lׅ/ft0;->о(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/uq0;->B:Lׅ/s11;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/s11;->y:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v3, v1

    .line 9
    check-cast v3, Lׅ/er0;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    move-object v7, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v2, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {v2, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    move-object v7, v2

    .line 22
    :goto_0
    const/4 p3, -0x1

    .line 23
    if-eqz v7, :cond_3

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const-string v4, "extra_client_version"

    .line 27
    .line 28
    invoke-virtual {v7, v4, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    invoke-virtual {v7, v4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v2, Landroid/os/Messenger;

    .line 38
    .line 39
    iget-object v4, v3, Lׅ/er0;->H:Lׅ/x8;

    .line 40
    .line 41
    invoke-direct {v2, v4}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    .line 42
    .line 43
    .line 44
    iput-object v2, v0, Lׅ/s11;->x:Ljava/lang/Object;

    .line 45
    .line 46
    new-instance v2, Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v4, "extra_service_version"

    .line 52
    .line 53
    const/4 v5, 0x2

    .line 54
    invoke-virtual {v2, v4, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    iget-object v4, v0, Lׅ/s11;->x:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v4, Landroid/os/Messenger;

    .line 60
    .line 61
    invoke-virtual {v4}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const-string v5, "extra_messenger"

    .line 66
    .line 67
    invoke-virtual {v2, v5, v4}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 68
    .line 69
    .line 70
    iget-object v4, v3, Lׅ/er0;->Р:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 71
    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    invoke-virtual {v4}, Landroid/support/v4/media/session/MediaSessionCompat$Token;->у()Landroid/support/v4/media/session/В;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    if-nez v4, :cond_1

    .line 79
    .line 80
    move-object v4, v1

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    invoke-interface {v4}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    :goto_1
    const-string v5, "extra_session_binder"

    .line 87
    .line 88
    invoke-virtual {v2, v5, v4}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    iget-object v4, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v4, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    :goto_2
    const-string v4, "extra_calling_pid"

    .line 100
    .line 101
    invoke-virtual {v7, v4, p3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 102
    .line 103
    .line 104
    move-result p3

    .line 105
    invoke-virtual {v7, v4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    move v5, p3

    .line 109
    move-object p3, v2

    .line 110
    goto :goto_3

    .line 111
    :cond_3
    move-object p3, v1

    .line 112
    const/4 v5, -0x1

    .line 113
    :goto_3
    new-instance v2, Lׅ/sq0;

    .line 114
    .line 115
    const/4 v8, 0x0

    .line 116
    move-object v4, p1

    .line 117
    move v6, p2

    .line 118
    invoke-direct/range {v2 .. v8}, Lׅ/sq0;-><init>(Lׅ/er0;Ljava/lang/String;IILandroid/os/Bundle;Lׅ/yf0;)V

    .line 119
    .line 120
    .line 121
    iput-object v2, v3, Lׅ/er0;->K:Lׅ/sq0;

    .line 122
    .line 123
    invoke-virtual {v3, v4, v7}, Lׅ/er0;->B(Ljava/lang/String;Landroid/os/Bundle;)Lׅ/i7;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iput-object v1, v3, Lׅ/er0;->K:Lׅ/sq0;

    .line 128
    .line 129
    if-nez p1, :cond_4

    .line 130
    .line 131
    move-object p2, v1

    .line 132
    goto :goto_5

    .line 133
    :cond_4
    iget-object p2, p1, Lׅ/i7;->X:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p2, Landroid/os/Bundle;

    .line 136
    .line 137
    iget-object v0, v0, Lׅ/s11;->x:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v0, Landroid/os/Messenger;

    .line 140
    .line 141
    if-eqz v0, :cond_5

    .line 142
    .line 143
    iget-object v0, v3, Lׅ/er0;->x:Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-nez p3, :cond_6

    .line 149
    .line 150
    move-object p3, p2

    .line 151
    goto :goto_4

    .line 152
    :cond_6
    if-eqz p2, :cond_7

    .line 153
    .line 154
    invoke-virtual {p3, p2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 155
    .line 156
    .line 157
    :cond_7
    :goto_4
    new-instance p2, Lׅ/i7;

    .line 158
    .line 159
    iget-object p1, p1, Lׅ/i7;->A:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast p1, Ljava/lang/String;

    .line 162
    .line 163
    const/16 v0, 0x15

    .line 164
    .line 165
    invoke-direct {p2, p1, v0, p3}, Lׅ/i7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :goto_5
    if-nez p2, :cond_8

    .line 169
    .line 170
    return-object v1

    .line 171
    :cond_8
    new-instance p1, Landroid/service/media/MediaBrowserService$BrowserRoot;

    .line 172
    .line 173
    iget-object p3, p2, Lׅ/i7;->A:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast p3, Ljava/lang/String;

    .line 176
    .line 177
    iget-object p2, p2, Lׅ/i7;->X:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast p2, Landroid/os/Bundle;

    .line 180
    .line 181
    invoke-direct {p1, p3, p2}, Landroid/service/media/MediaBrowserService$BrowserRoot;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 182
    .line 183
    .line 184
    return-object p1
.end method

.method public final onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;)V
    .locals 3

    .line 1
    new-instance v0, Lׅ/yf0;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance p2, Lׅ/tq0;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {p2, p1, v1, v0}, Lׅ/tq0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/uq0;->B:Lׅ/s11;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/s11;->y:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lׅ/er0;

    .line 19
    .line 20
    iget-object v1, v0, Lׅ/er0;->X:Lׅ/sq0;

    .line 21
    .line 22
    iput-object v1, v0, Lׅ/er0;->K:Lׅ/sq0;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    check-cast v1, Lcom/auris/audioplayer/data/external/BrowserService;

    .line 26
    .line 27
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, Lcom/auris/audioplayer/data/external/BrowserService;->А(Ljava/lang/String;Lׅ/ar0;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    iput-object p1, v0, Lׅ/er0;->K:Lׅ/sq0;

    .line 34
    .line 35
    return-void
.end method
