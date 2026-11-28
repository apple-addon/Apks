.class public Lcom/auraudio/music/Activity/MainMusicActivity$o;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "o"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onConnect()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const v4, 0x7f130305

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const/4 v4, 0x1

    .line 41
    invoke-direct {v1, v2, v4, v3}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public onDeviceInfoDataUpdate(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 3

    .line 1
    sget-object p1, Lcom/auraudio/music/Activity/MainMusicActivity$g;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p1, p1, p2

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    if-eq p1, p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getManufacturerName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$r;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 38
    .line 39
    invoke-direct {v1, v2, p2, p1}, Lcom/auraudio/music/Activity/MainMusicActivity$r;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
.end method

.method public onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$p;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 28
    .line 29
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$p;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$r;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 44
    .line 45
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/Activity/MainMusicActivity$r;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onGetDescription(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$s;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const v3, 0x7f1302ff

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$s;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const v3, 0x7f13030d

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    const/4 v3, 0x1

    .line 77
    invoke-direct {v0, v1, v3, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 84
    .line 85
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$p;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 92
    .line 93
    invoke-direct {v0, v1, v3}, Lcom/auraudio/music/Activity/MainMusicActivity$p;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Z)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$r;

    .line 106
    .line 107
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 108
    .line 109
    const-string v2, ""

    .line 110
    .line 111
    invoke-direct {v0, v1, v3, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$r;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 119
    .line 120
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$s;

    .line 125
    .line 126
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$o;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    const v3, 0x7f130306

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$s;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 143
    .line 144
    .line 145
    :goto_0
    return-void
.end method
