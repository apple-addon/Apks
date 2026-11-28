.class public Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$InstanceHolder;,
        Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;
    }
.end annotation


# static fields
.field private static final SERVER_ITEMS_KEY:Ljava/lang/String; = "pc_serItems"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$InstanceHolder;->access$100()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public deleteServerItem(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 7

    .line 1
    if-eqz p2, :cond_4

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getServerItems(Landroid/content/Context;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v2, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_2

    .line 33
    .line 34
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 39
    .line 40
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    invoke-virtual {v5, v6}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_1

    .line 53
    .line 54
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-interface {v0, v2}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    new-instance p2, Lcom/google/gson/Gson;

    .line 62
    .line 63
    invoke-direct {p2}, Lcom/google/gson/Gson;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_3

    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 81
    .line 82
    invoke-virtual {p2, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    const-string v0, "pc_serItems"

    .line 95
    .line 96
    invoke-virtual {p2, v0, v1, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArray2(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_2
    return-void
.end method

.method public getServerItems(Landroid/content/Context;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "pc_serItems"

    .line 11
    .line 12
    invoke-virtual {v1, v2, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArray2(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    :try_start_0
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->toServerItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-object v0
.end method

.method public migrateSmbDevicesToItems(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices(Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/gson/Gson;

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 25
    .line 26
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 27
    .line 28
    invoke-direct {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-wide v4, v2, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    .line 32
    .line 33
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/Long;)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$602(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;I)I

    .line 42
    .line 43
    .line 44
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$502(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;I)I

    .line 45
    .line 46
    .line 47
    iget-object v4, v2, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$402(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->saveServerItem(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    return-void
.end method

.method public saveServerItem(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getServerItems(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lcom/google/gson/Gson;

    .line 10
    .line 11
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_3

    .line 23
    .line 24
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 29
    .line 30
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    if-eqz v5, :cond_2

    .line 35
    .line 36
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {v5, v6}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/4 v4, 0x0

    .line 73
    :goto_0
    if-nez v4, :cond_4

    .line 74
    .line 75
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 76
    .line 77
    .line 78
    move-result-wide v3

    .line 79
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-static {p2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/Long;)Ljava/lang/Long;

    .line 84
    .line 85
    .line 86
    invoke-interface {v1, v0, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object v4, p2

    .line 90
    :cond_4
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v4, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$402(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-static {v4, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$502(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;I)I

    .line 102
    .line 103
    .line 104
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    invoke-static {v4, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$602(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;I)I

    .line 109
    .line 110
    .line 111
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-static {v4, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    new-instance p2, Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_5

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 138
    .line 139
    invoke-virtual {v2, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    const-string v1, "pc_serItems"

    .line 152
    .line 153
    invoke-virtual {v0, v1, p2, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArray2(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 154
    .line 155
    .line 156
    const/4 p1, 0x1

    .line 157
    return p1
.end method
