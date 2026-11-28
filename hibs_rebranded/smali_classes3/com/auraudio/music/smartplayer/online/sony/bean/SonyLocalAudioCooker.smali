.class public Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;
    }
.end annotation


# static fields
.field private static final sSupportType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x6b

    .line 2
    .line 3
    filled-new-array {v0}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;->sSupportType:[I

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->isMmqEncoding()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->setIsMmqEncoding(I)V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;->getAudioItem(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->isMmqEncoding()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->isMmqEncoding()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getKeyValue(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    return-object p1

    .line 67
    :cond_2
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-nez v3, :cond_3

    .line 74
    .line 75
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    sget v5, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 82
    .line 83
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_4

    .line 92
    .line 93
    :cond_3
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    .line 94
    .line 95
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 96
    .line 97
    :cond_4
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    if-nez v3, :cond_5

    .line 104
    .line 105
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    sget v4, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 112
    .line 113
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_6

    .line 122
    .line 123
    :cond_5
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 124
    .line 125
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 126
    .line 127
    :cond_6
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;

    .line 128
    .line 129
    invoke-direct {v2, p1, v0, p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->setIsMmqEncoding(I)V

    .line 133
    .line 134
    .line 135
    return-object v2
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
    .locals 0

    .line 1
    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 1

    .line 3
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    if-eqz p3, :cond_0

    .line 4
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    .line 5
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object p3

    if-eqz p3, :cond_2

    .line 7
    new-instance p3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object v0

    invoke-direct {p3, p1, v0, p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 8
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;->extra()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, -0xd

    .line 9
    invoke-interface {p2, v0, p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 10
    invoke-interface {p2, v0, p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public cookMode(I)I
    .locals 0

    const/4 p1, 0x3

    return p1
.end method

.method public getAudioItem(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 11

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 9
    .line 10
    iget v1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 11
    .line 12
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 16
    .line 17
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 18
    .line 19
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    const-wide/high16 v4, 0x4090000000000000L    # 1024.0

    .line 26
    .line 27
    mul-double v2, v2, v4

    .line 28
    .line 29
    mul-double v2, v2, v4

    .line 30
    .line 31
    double-to-long v2, v2

    .line 32
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->comment:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    .line 42
    .line 43
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v3}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 52
    .line 53
    .line 54
    move-result-wide v6

    .line 55
    mul-double v6, v6, v4

    .line 56
    .line 57
    mul-double v6, v6, v4

    .line 58
    .line 59
    double-to-long v3, v6

    .line 60
    const-wide/16 v5, 0x8

    .line 61
    .line 62
    mul-long v3, v3, v5

    .line 63
    .line 64
    iget v5, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 65
    .line 66
    div-int/lit16 v5, v5, 0x3e8

    .line 67
    .line 68
    int-to-long v5, v5

    .line 69
    div-long/2addr v3, v5

    .line 70
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 71
    .line 72
    const-wide/32 v3, 0xac44

    .line 73
    .line 74
    .line 75
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 76
    .line 77
    const/16 v3, 0x18

    .line 78
    .line 79
    iput v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 80
    .line 81
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->sampleRate:Ljava/lang/String;

    .line 82
    .line 83
    if-eqz v3, :cond_2

    .line 84
    .line 85
    const-string v4, "/"

    .line 86
    .line 87
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_2

    .line 92
    .line 93
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->sampleRate:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    array-length v4, v3

    .line 100
    const/4 v5, 0x1

    .line 101
    if-le v4, v5, :cond_3

    .line 102
    .line 103
    aget-object v4, v3, v1

    .line 104
    .line 105
    const-string v6, "MHz"

    .line 106
    .line 107
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    const-wide v8, 0x408f400000000000L    # 1000.0

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    const-string v10, ""

    .line 117
    .line 118
    if-eqz v7, :cond_0

    .line 119
    .line 120
    invoke-virtual {v4, v6, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 125
    .line 126
    .line 127
    move-result-wide v6

    .line 128
    mul-double v6, v6, v8

    .line 129
    .line 130
    mul-double v6, v6, v8

    .line 131
    .line 132
    double-to-long v6, v6

    .line 133
    iput-wide v6, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_0
    const-string v6, "kHz"

    .line 137
    .line 138
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    move-result v7

    .line 142
    if-eqz v7, :cond_1

    .line 143
    .line 144
    invoke-virtual {v4, v6, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 149
    .line 150
    .line 151
    move-result-wide v6

    .line 152
    mul-double v6, v6, v8

    .line 153
    .line 154
    double-to-long v6, v6

    .line 155
    iput-wide v6, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 156
    .line 157
    :cond_1
    :goto_0
    aget-object v3, v3, v5

    .line 158
    .line 159
    const-string v4, "bit"

    .line 160
    .line 161
    invoke-virtual {v3, v4, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    :try_start_0
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    iput v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :catch_0
    move-exception v3

    .line 173
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_2
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 178
    .line 179
    invoke-static {v3}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoIgnoreMmqMeta(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    iget-wide v4, v3, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 184
    .line 185
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 186
    .line 187
    iget v4, v3, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 188
    .line 189
    iput v4, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 190
    .line 191
    iget v3, v3, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 192
    .line 193
    iput v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->saformat:I

    .line 194
    .line 195
    :cond_3
    :goto_1
    const/4 v3, 0x2

    .line 196
    iput v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 197
    .line 198
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->isMmqEncoding()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    iput v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    .line 203
    .line 204
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 205
    .line 206
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 207
    .line 208
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 209
    .line 210
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 211
    .line 212
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 213
    .line 214
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 215
    .line 216
    const-wide/16 v3, 0x0

    .line 217
    .line 218
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 219
    .line 220
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 221
    .line 222
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 223
    .line 224
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->playCount:I

    .line 225
    .line 226
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->firstPlayTime:J

    .line 227
    .line 228
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastPlayTime:J

    .line 229
    .line 230
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 231
    .line 232
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->userScore:I

    .line 233
    .line 234
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->codec:Ljava/lang/String;

    .line 235
    .line 236
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 237
    .line 238
    return-object v0
.end method

.method public supportCookMode()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
