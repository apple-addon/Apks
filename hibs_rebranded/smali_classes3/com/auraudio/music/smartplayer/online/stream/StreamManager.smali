.class public Lcom/auraudio/music/smartplayer/online/stream/StreamManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/stream/StreamManager$InstanceHolder;
    }
.end annotation


# instance fields
.field private provider:Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/online/stream/StreamManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;-><init>()V

    return-void
.end method

.method public static cookAudioInfo(Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->formatSampleRate(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v3

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->formatSampleSize(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->getSize()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->formatAudioSize(Ljava/lang/String;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->getUrl()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v9

    .line 31
    const/4 v8, 0x0

    .line 32
    move-object v1, v0

    .line 33
    move-object v2, p0

    .line 34
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;JIJZLjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public static formatAudioSize(Ljava/lang/String;)J
    .locals 4

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    double-to-long v0, v0

    .line 12
    const-wide/32 v2, 0x100000

    .line 13
    .line 14
    .line 15
    mul-long v0, v0, v2

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    return-wide v0
.end method

.method public static formatSampleRate(Ljava/lang/String;)J
    .locals 5

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const-string v0, "/"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const/4 v0, 0x0

    .line 20
    aget-object p0, p0, v0

    .line 21
    .line 22
    const-string v0, "kHz"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const-string v2, ""

    .line 29
    .line 30
    const-wide v3, 0x408f400000000000L    # 1000.0

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    :goto_0
    mul-double v0, v0, v3

    .line 46
    .line 47
    double-to-long v0, v0

    .line 48
    return-wide v0

    .line 49
    :cond_0
    const-string v0, "MHz"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    mul-double v0, v0, v3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v1, "format unKnow SampleRate: "

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    const-string v0, "###"

    .line 86
    .line 87
    invoke-static {v0, p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    const-wide/16 v0, 0x0

    .line 91
    .line 92
    return-wide v0
.end method

.method public static formatSampleSize(Ljava/lang/String;)I
    .locals 3

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    const-string v0, "/"

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v0, 0x1

    .line 21
    aget-object p0, p0, v0

    .line 22
    .line 23
    const-string v0, "bit"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0

    .line 44
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v2, "format unKnow SampleRate: "

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string v0, "###"

    .line 62
    .line 63
    invoke-static {v0, p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    return v1
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager$InstanceHolder;->access$100()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    const-class v1, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;->query(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQueryResult;

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createMediaList(Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object p1

    return-object p1
.end method

.method public createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    const-class v1, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;->query(Ljava/lang/Class;Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQueryResult;

    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public isStreamAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "[stream]"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method
