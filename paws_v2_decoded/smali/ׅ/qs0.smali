.class public final Lׅ/qs0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lcom/maxmpz/audioplayer/Application;

.field public В:Lׅ/ls0;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В()Lׅ/ls0;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/qs0;->В:Lׅ/ls0;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v0, Lׅ/ls0;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 8
    .line 9
    const-string v2, "Poweramp"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v0, v1, v2, v3, v3}, Lׅ/ls0;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lׅ/qs0;->В:Lׅ/ls0;

    .line 16
    .line 17
    new-instance v1, Landroid/content/Intent;

    .line 18
    .line 19
    const-string v2, "android.intent.action.MEDIA_BUTTON"

    .line 20
    .line 21
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 25
    .line 26
    sget-object v4, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 27
    .line 28
    const-class v4, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;

    .line 29
    .line 30
    monitor-enter v4

    .line 31
    :try_start_0
    sget-object v5, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 32
    .line 33
    invoke-virtual {v5, v2}, Lׅ/i01;->А(Lcom/maxmpz/audioplayer/Application;)Landroid/content/ComponentName;

    .line 34
    .line 35
    .line 36
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    monitor-exit v4

    .line 38
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 42
    .line 43
    const/high16 v4, 0x2000000

    .line 44
    .line 45
    const/16 v5, 0x1f

    .line 46
    .line 47
    const/4 v6, 0x0

    .line 48
    if-lt v2, v5, :cond_0

    .line 49
    .line 50
    const/high16 v7, 0x2000000

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v7, 0x0

    .line 54
    :goto_0
    iget-object v8, p0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 55
    .line 56
    invoke-static {v8, v6, v1, v7}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-object v7, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v7, Lׅ/fs0;

    .line 63
    .line 64
    iget-object v7, v7, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 65
    .line 66
    invoke-virtual {v7, v1}, Landroid/media/session/MediaSession;->setMediaButtonReceiver(Landroid/app/PendingIntent;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v1, Lׅ/fs0;

    .line 72
    .line 73
    invoke-virtual {v1}, Lׅ/fs0;->x()V

    .line 74
    .line 75
    .line 76
    iget-object v1, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v1, Lׅ/fs0;

    .line 79
    .line 80
    iget-object v1, v1, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 81
    .line 82
    const/4 v7, 0x7

    .line 83
    invoke-virtual {v1, v7}, Landroid/media/session/MediaSession;->setFlags(I)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 87
    .line 88
    new-instance v7, Landroid/content/Intent;

    .line 89
    .line 90
    iget-object v8, p0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 91
    .line 92
    const-class v9, Lcom/maxmpz/audioplayer/MainActivity;

    .line 93
    .line 94
    invoke-direct {v7, v8, v9}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 95
    .line 96
    .line 97
    const/high16 v8, 0x24000000

    .line 98
    .line 99
    invoke-virtual {v7, v8}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    if-lt v2, v5, :cond_1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_1
    const/4 v4, 0x0

    .line 107
    :goto_1
    const/high16 v2, 0x8000000

    .line 108
    .line 109
    or-int/2addr v2, v4

    .line 110
    invoke-static {}, Lׅ/h0;->A()Landroid/os/Bundle;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    const/16 v5, 0x2328

    .line 115
    .line 116
    invoke-static {v1, v5, v7, v2, v4}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget-object v2, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v2, Lׅ/fs0;

    .line 123
    .line 124
    iget-object v2, v2, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 125
    .line 126
    invoke-virtual {v2, v1}, Landroid/media/session/MediaSession;->setSessionActivity(Landroid/app/PendingIntent;)V

    .line 127
    .line 128
    .line 129
    new-instance v1, Lׅ/ps0;

    .line 130
    .line 131
    invoke-direct {v1, p0}, Lׅ/ps0;-><init>(Lׅ/qs0;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1, v3}, Lׅ/ls0;->R(Lׅ/es0;Landroid/os/Handler;)V

    .line 135
    .line 136
    .line 137
    return-object v0

    .line 138
    :catchall_0
    move-exception v0

    .line 139
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    throw v0

    .line 141
    :cond_2
    return-object v0
.end method
