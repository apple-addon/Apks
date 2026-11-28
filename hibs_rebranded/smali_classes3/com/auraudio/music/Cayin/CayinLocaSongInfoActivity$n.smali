.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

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
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->changeToProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "smartlink"

    .line 23
    .line 24
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;->updateProviderRealize(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 59
    .line 60
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 61
    .line 62
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const v4, 0x7f130305

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    const/4 v4, 0x1

    .line 74
    invoke-direct {v1, v2, v4, v3}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 81
    .line 82
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$r;

    .line 87
    .line 88
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 89
    .line 90
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    const v5, 0x7f1302ff

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$r;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$l;

    .line 114
    .line 115
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 116
    .line 117
    invoke-direct {v1, v2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$l;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 118
    .line 119
    .line 120
    const-wide/16 v2, 0x3e8

    .line 121
    .line 122
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 126
    .line 127
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;

    .line 132
    .line 133
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 134
    .line 135
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 142
    .line 143
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;

    .line 148
    .line 149
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 150
    .line 151
    const-string v3, ""

    .line 152
    .line 153
    invoke-direct {v1, v2, v4, v3}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method public onDeviceInfoDataUpdate(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$h;->b:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p2, v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getManufacturerName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    const-string p2, ""

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string p1, "Unknown"

    .line 31
    .line 32
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 33
    .line 34
    invoke-static {p2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 41
    .line 42
    invoke-direct {v1, v2, v0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_1
    return-void
.end method

.method public onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->changeToProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "local"

    .line 23
    .line 24
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;->updateProviderRealize(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    sget-object v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$h;->a:[I

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    aget p1, v0, p1

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    if-eq p1, v0, :cond_3

    .line 55
    .line 56
    const/4 v0, 0x2

    .line 57
    const v1, 0x7f13030a

    .line 58
    .line 59
    .line 60
    if-eq p1, v0, :cond_2

    .line 61
    .line 62
    const/4 v0, 0x3

    .line 63
    if-eq p1, v0, :cond_1

    .line 64
    .line 65
    const/4 v0, 0x4

    .line 66
    if-eq p1, v0, :cond_0

    .line 67
    .line 68
    move-object p1, v4

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const v0, 0x7f13030f

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 106
    .line 107
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->K3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const v0, 0x7f1302fb

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    :goto_0
    if-eqz p1, :cond_4

    .line 125
    .line 126
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 127
    .line 128
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$r;

    .line 133
    .line 134
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 135
    .line 136
    invoke-direct {v1, v2, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$r;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 140
    .line 141
    .line 142
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 143
    .line 144
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;

    .line 149
    .line 150
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 151
    .line 152
    invoke-direct {v0, v1, v3}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 156
    .line 157
    .line 158
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 159
    .line 160
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 167
    .line 168
    invoke-direct {v0, v1, v3, v4}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 175
    .line 176
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;

    .line 181
    .line 182
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 183
    .line 184
    invoke-direct {v0, v1, v3, v4}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLcom/hiby/music/smartlink/source/DeviceInfo;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 188
    .line 189
    .line 190
    return-void
.end method

.method public onGetDescription(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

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
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const v3, 0x7f13030d

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/4 v3, 0x1

    .line 43
    invoke-direct {v0, v1, v3, v2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$r;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const v3, 0x7f130306

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$r;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method public onMediaInfoDataUpdate(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 3

    .line 1
    sget-object p1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$h;->b:[I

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
    const/4 p2, 0x3

    .line 10
    if-eq p1, p2, :cond_0

    .line 11
    .line 12
    const/4 p2, 0x4

    .line 13
    if-eq p1, p2, :cond_0

    .line 14
    .line 15
    const/4 p2, 0x5

    .line 16
    if-eq p1, p2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance p2, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-direct {p2, v0, v1, v2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method
