.class public Lcom/auraudio/music/smartplayer/online/sony/SonyManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;,
        Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;,
        Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;,
        Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestDataListener;,
        Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestBannerListener;
    }
.end annotation


# static fields
.field public static DOWNMALL:Ljava/lang/String;

.field public static LOCAL_NETWORK:I

.field public static ONLY_LOCAL:I

.field public static ONLY_NETWORK:I

.field public static SONYHIRES:Ljava/lang/String;

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mInstance:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;


# instance fields
.field private albumListBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

.field private hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field private integerListMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;>;"
        }
    .end annotation
.end field

.field isGetAlbumResult:Z

.field isGetResult:Z

.field localResult:Ljava/lang/String;

.field private mChannels:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private mSonyAlbumListBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

.field private mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

.field private mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

.field private mSonyPlaylistBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

.field networkResult:Ljava/lang/String;

.field private page:I

.field paidMusicListAll:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;"
        }
    .end annotation
.end field

.field private provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "S"

    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->SONYHIRES:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "D"

    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->DOWNMALL:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    sput v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    sput v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    sput v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->LOCAL_NETWORK:I

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mChannels:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetAlbumResult:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetResult:Z

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->page:I

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->integerListMap:Ljava/util/Map;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->paidMusicListAll:Ljava/util/List;

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "www.sony.com"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsTvProduct(Landroid/content/Context;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->setMvMode(Z)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private static SonyLocalToMedia(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 7

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 23
    .line 24
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->flags:I

    .line 25
    .line 26
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v3}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    const-wide/high16 v5, 0x4020000000000000L    # 8.0

    .line 33
    .line 34
    mul-double v3, v3, v5

    .line 35
    .line 36
    iget v5, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 37
    .line 38
    div-int/lit16 v5, v5, 0x3e8

    .line 39
    .line 40
    int-to-double v5, v5

    .line 41
    div-double/2addr v3, v5

    .line 42
    double-to-long v3, v3

    .line 43
    iput-wide v3, v0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 44
    .line 45
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    const-string v4, "DSD"

    .line 52
    .line 53
    if-nez v3, :cond_0

    .line 54
    .line 55
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_0

    .line 62
    .line 63
    iput-object v4, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    .line 67
    .line 68
    const-string v5, "MQA"

    .line 69
    .line 70
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    const-string v5, "Flac"

    .line 75
    .line 76
    if-eqz v3, :cond_1

    .line 77
    .line 78
    iput-object v5, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_2

    .line 88
    .line 89
    iput-object v4, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    iput-object v5, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 93
    .line 94
    :goto_0
    iget v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 95
    .line 96
    iput v3, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 97
    .line 98
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

    .line 99
    .line 100
    iput-object v3, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 101
    .line 102
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 105
    .line 106
    .line 107
    move-result-wide v3

    .line 108
    const-wide/high16 v5, 0x4090000000000000L    # 1024.0

    .line 109
    .line 110
    mul-double v3, v3, v5

    .line 111
    .line 112
    mul-double v3, v3, v5

    .line 113
    .line 114
    double-to-long v3, v3

    .line 115
    iput-wide v3, v0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 116
    .line 117
    const/16 p0, 0x18

    .line 118
    .line 119
    iput p0, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 120
    .line 121
    const-wide/32 v3, 0xac44

    .line 122
    .line 123
    .line 124
    iput-wide v3, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 125
    .line 126
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 127
    .line 128
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 129
    .line 130
    sget-object p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 131
    .line 132
    new-instance v1, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v2, "SonyLocalToMedia"

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-static {v0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    return-object v0
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->lambda$requestChannelListSync$0(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isSameData(Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyAlbumListBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyAlbumListBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyPlaylistBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyPlaylistBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isSameData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->albumListBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$702(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->page:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$708(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->page:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->page:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestPaiMusic()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->integerListMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static cookSonyAudioInfo(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatSampleRate(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v3

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatSampleSize(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getSize()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatAudioSize(Ljava/lang/String;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isHiFiRes(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Z

    .line 26
    .line 27
    .line 28
    move-result v8

    .line 29
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 30
    .line 31
    move-object v1, v0

    .line 32
    move-object v2, p0

    .line 33
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;JIJZ)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public static cookSonyAuditionAudioInfo(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getSize()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/high16 v2, 0x4090000000000000L    # 1024.0

    .line 10
    .line 11
    mul-double v0, v0, v2

    .line 12
    .line 13
    mul-double v0, v0, v2

    .line 14
    .line 15
    double-to-long v0, v0

    .line 16
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 17
    .line 18
    invoke-direct {v2, p0, v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;J)V

    .line 19
    .line 20
    .line 21
    return-object v2
.end method

.method public static cookSonyLocalAudioInfo(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLocalPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Ljava/io/File;

    .line 12
    .line 13
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 26
    .line 27
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Z)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method

.method private createRequestBody(Ljava/lang/String;)Lokhttp3/RequestBody;
    .locals 1

    .line 1
    const-string v0, "application/json;charset=utf-8"

    .line 2
    .line 3
    invoke-static {v0}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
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
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 69
    .line 70
    new-instance v1, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v2, "format unKnow SampleRate: "

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {v0, p0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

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
    .locals 4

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
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 45
    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v3, "format unKnow SampleRate: "

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v0, p0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    return v1
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mInstance:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mInstance:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mInstance:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mInstance:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 27
    .line 28
    return-object v0
.end method

.method private getJsonResult(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "result"

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private static isHiFiRes(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLabelList()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLabelList()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "HiRes"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method private isSameData(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method private isSameData(Lorg/json/JSONObject;Lorg/json/JSONObject;)Z
    .locals 0

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method private synthetic lambda$requestChannelListSync$0(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->localResult:Ljava/lang/String;

    .line 8
    .line 9
    :try_start_0
    const-class p3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    .line 10
    .line 11
    invoke-static {p5, p3}, Lcom/alibaba/fastjson/JSON;->parseArray(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    const/4 p4, 0x0

    .line 18
    const/4 p5, 0x0

    .line 19
    invoke-interface {p1, p3, p4, p5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    sget p2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 44
    .line 45
    if-ne p3, p2, :cond_2

    .line 46
    .line 47
    sget p2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    .line 48
    .line 49
    invoke-virtual {p0, p2, p4, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestChannelList(ILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_0
    return-void
.end method

.method public static localToSonyMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->readFileAudioId(Ljava/io/File;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getCacheDownloadList()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v4, 0x1

    .line 28
    if-ge v2, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 35
    .line 36
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 51
    .line 52
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 53
    .line 54
    invoke-direct {v1, v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Z)V

    .line 55
    .line 56
    .line 57
    iput-object p0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 58
    .line 59
    sget-object p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v2, "localToSonyMediaInfo DownCache: "

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-static {v1}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->SonyLocalToMedia(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Lcom/hiby/music/sdk/MediaInfo;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    new-instance v2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v3, "id_"

    .line 107
    .line 108
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-nez v2, :cond_2

    .line 127
    .line 128
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 129
    .line 130
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 135
    .line 136
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 137
    .line 138
    invoke-direct {v1, v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Z)V

    .line 139
    .line 140
    .line 141
    iput-object p0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 142
    .line 143
    sget-object p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 144
    .line 145
    new-instance v0, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v2, "localToSonyMediaInfo Cache: "

    .line 151
    .line 152
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-static {v1}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->SonyLocalToMedia(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Lcom/hiby/music/sdk/MediaInfo;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-static {v1}, LR5/a;->a(Landroid/content/Context;)Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_3

    .line 183
    .line 184
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackInfoSync(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 193
    .line 194
    invoke-direct {v1, v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Z)V

    .line 195
    .line 196
    .line 197
    iput-object p0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 198
    .line 199
    sget-object p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 200
    .line 201
    new-instance v0, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 204
    .line 205
    .line 206
    const-string v2, "localToSonyMediaInfo Request: "

    .line 207
    .line 208
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-static {v1}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->SonyLocalToMedia(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Lcom/hiby/music/sdk/MediaInfo;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    return-object p0

    .line 230
    :cond_3
    const/4 p0, 0x0

    .line 231
    return-object p0
.end method

.method private requestPaiMusic()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget v4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->page:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    new-instance v7, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;

    .line 26
    .line 27
    invoke-direct {v7, p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V

    .line 28
    .line 29
    .line 30
    const/16 v5, 0xa

    .line 31
    .line 32
    move-object v1, p0

    .line 33
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getPaidMusicsNoDecrypt(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public addPlayRecord(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "email"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const-string v1, "mac"

    .line 18
    .line 19
    invoke-virtual {v0, v1, p2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const-string p2, "token"

    .line 23
    .line 24
    invoke-virtual {v0, p2, p3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    const-string p2, "contentID"

    .line 28
    .line 29
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    const-string p1, "deviceType"

    .line 33
    .line 34
    const-string p2, "phone"

    .line 35
    .line 36
    invoke-virtual {v0, p1, p2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string p2, "playDuration"

    .line 44
    .line 45
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    const-string p1, "playTime"

    .line 49
    .line 50
    invoke-virtual {v0, p1, p5}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    const-string p1, "operationTime"

    .line 54
    .line 55
    invoke-virtual {v0, p1, p6}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    const-string p1, "operationType"

    .line 59
    .line 60
    invoke-virtual {v0, p1, p7}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getVersionCode()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string p2, "versionCode"

    .line 70
    .line 71
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;->checkEncryptionData(Ljava/util/TreeMap;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->createRequestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 83
    .line 84
    new-instance p3, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$23;

    .line 85
    .line 86
    invoke-direct {p3, p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$23;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->addPlayRecord(Lokhttp3/RequestBody;Lc6/a;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public createLocalMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->query(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createLocalMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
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

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    if-nez v0, :cond_0

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->query(Ljava/lang/Class;Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;

    .line 8
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->query(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createMediaList(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->provider:Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->query(Ljava/lang/Class;Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;

    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public formatData(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, "duration"

    .line 2
    .line 3
    const-string v1, "trackList"

    .line 4
    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_1

    .line 10
    .line 11
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 12
    .line 13
    invoke-direct {v2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-ge v4, v5, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    const-string v7, ":"

    .line 37
    .line 38
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    aget-object v7, v6, v3

    .line 43
    .line 44
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    mul-int/lit16 v7, v7, 0xe10

    .line 49
    .line 50
    const/4 v8, 0x1

    .line 51
    aget-object v8, v6, v8

    .line 52
    .line 53
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    mul-int/lit8 v8, v8, 0x3c

    .line 58
    .line 59
    add-int/2addr v7, v8

    .line 60
    const/4 v8, 0x2

    .line 61
    aget-object v6, v6, v8

    .line 62
    .line 63
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    add-int/2addr v7, v6

    .line 68
    invoke-virtual {v5, v0, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 69
    .line 70
    .line 71
    const-string v6, "album"

    .line 72
    .line 73
    const-string v7, "name"

    .line 74
    .line 75
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 80
    .line 81
    .line 82
    const-string v6, "albumId"

    .line 83
    .line 84
    const-string v7, "id"

    .line 85
    .line 86
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v4, v5}, Lorg/json/JSONArray;->put(ILjava/lang/Object;)Lorg/json/JSONArray;

    .line 94
    .line 95
    .line 96
    add-int/lit8 v4, v4, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :catch_0
    move-exception p1

    .line 100
    goto :goto_1

    .line 101
    :cond_0
    invoke-virtual {v2, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    return-object p1

    .line 109
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    :cond_1
    const-string p1, ""

    .line 113
    .line 114
    return-object p1
.end method

.method public getAlbumByArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 12

    .line 1
    move-object v1, p0

    .line 2
    move-object/from16 v2, p7

    .line 3
    .line 4
    invoke-interface/range {p7 .. p7}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "artist"

    .line 13
    .line 14
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    move-object v3, p2

    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    move-object v5, p1

    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    :try_start_0
    const-string v0, "pagination"

    .line 42
    .line 43
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-class v7, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 48
    .line 49
    invoke-static {v0, v7}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 54
    .line 55
    const-string v7, "result"

    .line 56
    .line 57
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    const-class v8, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;

    .line 62
    .line 63
    invoke-static {v7, v8}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    const/4 v8, 0x0

    .line 68
    invoke-interface {v2, v7, v0, v8}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catch_0
    move-exception v0

    .line 73
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    :goto_0
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 77
    .line 78
    new-instance v11, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$25;

    .line 79
    .line 80
    invoke-direct {v11, p0, v6, v2, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$25;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    move-object v4, v0

    .line 84
    move-object v5, p1

    .line 85
    move-object v6, p2

    .line 86
    move-object v7, p3

    .line 87
    move-object/from16 v8, p4

    .line 88
    .line 89
    move-object/from16 v9, p5

    .line 90
    .line 91
    move-object/from16 v10, p6

    .line 92
    .line 93
    invoke-virtual/range {v4 .. v11}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getAlbumByArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public getAllPaidMusic(Ljava/lang/String;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "allPaidMusic"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;

    .line 43
    .line 44
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    return-object p1
.end method

.method public getChannels()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mChannels:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDownloadUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 2

    .line 1
    invoke-interface {p5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/TreeMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "email"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {p3}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    const-string v1, "mac"

    .line 21
    .line 22
    invoke-virtual {v0, v1, p3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    const-string p3, "token"

    .line 26
    .line 27
    invoke-virtual {v0, p3, p4}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    const-string p3, "type"

    .line 31
    .line 32
    invoke-virtual {v0, p3, p2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    const-string p2, "id"

    .line 36
    .line 37
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    const-string p1, "sceneChannel"

    .line 41
    .line 42
    const-string p2, "app"

    .line 43
    .line 44
    invoke-virtual {v0, p1, p2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    new-instance p1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    sget-object p2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p2, "-"

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    sget-object p2, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string p2, "productName"

    .line 72
    .line 73
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    new-instance p1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string p2, "Android"

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    sget-object p2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const-string p2, "systemVersion"

    .line 96
    .line 97
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getVersionCode()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const-string p2, "versionCode"

    .line 107
    .line 108
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;->checkEncryptionData(Ljava/util/TreeMap;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->createRequestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 120
    .line 121
    new-instance p3, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$19;

    .line 122
    .line 123
    invoke-direct {p3, p0, p5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$19;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getDownloadUrl(Lokhttp3/RequestBody;Lc6/a;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public getExclusiveResourceList()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$16;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$16;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x32

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getExclusiveResourceList(IILc6/a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getPaidMusicsNoDecrypt(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 3

    .line 1
    invoke-interface {p6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    const-string v1, "paidMusic_"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    :try_start_0
    const-string v1, "pagination"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 43
    .line 44
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 49
    .line 50
    const-string v2, "paidMusicsList"

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;

    .line 57
    .line 58
    invoke-static {v0, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-interface {p6, v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception v0

    .line 68
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    :goto_0
    new-instance v0, Ljava/util/TreeMap;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v1, "email"

    .line 77
    .line 78
    invoke-virtual {v0, v1, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const-string v1, "mac"

    .line 88
    .line 89
    invoke-virtual {v0, v1, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    const-string p1, "token"

    .line 93
    .line 94
    invoke-virtual {v0, p1, p5}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const-string p3, "current"

    .line 102
    .line 103
    invoke-virtual {v0, p3, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string p3, "pageCount"

    .line 111
    .line 112
    invoke-virtual {v0, p3, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    const-string p1, "sceneChannel"

    .line 116
    .line 117
    const-string p3, "app"

    .line 118
    .line 119
    invoke-virtual {v0, p1, p3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    new-instance p1, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    sget-object p3, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string p3, "-"

    .line 133
    .line 134
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    sget-object p3, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    const-string p3, "productName"

    .line 147
    .line 148
    invoke-virtual {v0, p3, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getVersionCode()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    const-string p3, "versionCode"

    .line 158
    .line 159
    invoke-virtual {v0, p3, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    new-instance p1, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 165
    .line 166
    .line 167
    const-string p3, "Android"

    .line 168
    .line 169
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    sget-object p3, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    const-string p3, "systemVersion"

    .line 182
    .line 183
    invoke-virtual {v0, p3, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;->checkEncryptionData(Ljava/util/TreeMap;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->createRequestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 195
    .line 196
    new-instance p4, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$20;

    .line 197
    .line 198
    invoke-direct {p4, p0, p6, p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$20;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p3, p1, p4}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getPaidMusicsNoDecrypt(Lokhttp3/RequestBody;Lc6/a;)V

    .line 202
    .line 203
    .line 204
    return-void
.end method

.method public getSonyShareInfo(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 2
    .line 3
    new-instance v5, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$26;

    .line 4
    .line 5
    invoke-direct {v5, p0, p5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$26;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 6
    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v4, p4

    .line 12
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getSonyShareInfo(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lc6/a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public getTrackPlayUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 2

    .line 1
    invoke-interface {p4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/TreeMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "email"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {p2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-string v1, "mac"

    .line 21
    .line 22
    invoke-virtual {v0, v1, p2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    const-string p2, "token"

    .line 26
    .line 27
    invoke-virtual {v0, p2, p3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    const-string p2, "trackId"

    .line 31
    .line 32
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getVersionCode()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string p2, "versionCode"

    .line 42
    .line 43
    invoke-virtual {v0, p2, p1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;->checkEncryptionData(Ljava/util/TreeMap;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->createRequestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 55
    .line 56
    new-instance p3, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$18;

    .line 57
    .line 58
    invoke-direct {p3, p0, p4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$18;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getTrackPlayUrl(Lokhttp3/RequestBody;Lc6/a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public isSonyAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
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
    const-string v0, "[sony]"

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

.method public requestAlbumCategoryList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 8

    .line 1
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "album_list"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, v7}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v1, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 46
    .line 47
    invoke-static {v4, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-interface {p2, v0, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-interface {p2, v4, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catch_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, v7}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 69
    .line 70
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;

    .line 71
    .line 72
    move-object v2, v1

    .line 73
    move-object v3, p0

    .line 74
    move-object v5, p1

    .line 75
    move-object v6, p2

    .line 76
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getAlbumCategoryList(Ljava/lang/String;Lc6/a;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public requestAlbumList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p12

    .line 1
    invoke-interface/range {p12 .. p12}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "album_list"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v3, p1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v6, p2

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v7, p3

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v8, p4

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v9, p5

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v10, p6

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v11, p7

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v12, p8

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v13, p9

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v14, p10

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move/from16 v15, p11

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 3
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    if-eqz v5, :cond_0

    .line 4
    :try_start_0
    const-string v0, "pagination"

    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    invoke-static {v0, v3}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 5
    const-string v3, "result"

    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-class v6, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;

    invoke-static {v3, v6}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v3

    const/4 v6, 0x0

    .line 6
    invoke-interface {v2, v3, v0, v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    :cond_0
    :goto_0
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    new-instance v3, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$13;

    invoke-direct {v3, v1, v5, v2, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$13;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    move-object v4, v0

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    move-object/from16 v7, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-object/from16 v10, p6

    move-object/from16 v11, p7

    move-object/from16 v12, p8

    move-object/from16 v13, p9

    move/from16 v14, p10

    move/from16 v15, p11

    move-object/from16 v16, v3

    invoke-virtual/range {v4 .. v16}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getAlbumList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILc6/a;)V

    return-void
.end method

.method public requestAlbumTrackListSync(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "album"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    const-class p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 35
    .line 36
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetAlbumResult:Z

    .line 45
    .line 46
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    const/16 p1, 0x32

    .line 55
    .line 56
    if-ge v0, p1, :cond_2

    .line 57
    .line 58
    const-wide/16 v1, 0xc8

    .line 59
    .line 60
    :try_start_0
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catch_0
    move-exception p1

    .line 65
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :goto_1
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetAlbumResult:Z

    .line 69
    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->albumListBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 77
    .line 78
    return-object p1
.end method

.method public requestAreaResourceList(ILjava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 12

    .line 1
    move-object v1, p0

    .line 2
    move-object/from16 v2, p6

    .line 3
    .line 4
    invoke-interface/range {p6 .. p6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "Area"

    .line 13
    .line 14
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    move v3, p1

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    move-object v6, p2

    .line 22
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    move-object v7, p3

    .line 26
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    move/from16 v9, p4

    .line 30
    .line 31
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    move/from16 v8, p5

    .line 35
    .line 36
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    if-eqz v5, :cond_0

    .line 54
    .line 55
    :try_start_0
    const-string v0, "result"

    .line 56
    .line 57
    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-class v10, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaListBean;

    .line 62
    .line 63
    invoke-static {v0, v10}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaListBean;

    .line 68
    .line 69
    const-string v10, "pagination"

    .line 70
    .line 71
    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    const-class v11, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 76
    .line 77
    invoke-static {v10, v11}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    check-cast v10, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 82
    .line 83
    const/4 v11, 0x0

    .line 84
    invoke-interface {v2, v0, v10, v11}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catch_0
    move-exception v0

    .line 89
    iget-object v10, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {v10}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    invoke-virtual {v10, v4}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    :cond_0
    :goto_0
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 102
    .line 103
    new-instance v10, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$15;

    .line 104
    .line 105
    invoke-direct {v10, p0, v5, v2, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$15;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    move-object v4, v0

    .line 109
    move v5, p1

    .line 110
    move-object v6, p2

    .line 111
    move-object v7, p3

    .line 112
    move/from16 v8, p5

    .line 113
    .line 114
    move/from16 v9, p4

    .line 115
    .line 116
    invoke-virtual/range {v4 .. v10}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getAreaResourceList(ILjava/lang/String;Ljava/lang/String;IILc6/a;)V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public requestChannelList(ILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->localResult:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->networkResult:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "sony_channel"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 25
    .line 26
    .line 27
    sget v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    .line 28
    .line 29
    if-eq p1, v1, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;

    .line 38
    .line 39
    invoke-direct {v2, p0, p2, p3, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringAsyn(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 43
    .line 44
    .line 45
    sget v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 46
    .line 47
    if-ne p1, v1, :cond_0

    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 51
    .line 52
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;

    .line 53
    .line 54
    invoke-direct {v1, p0, p3, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2, v1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getChannelList(Ljava/lang/String;Lc6/a;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public requestChannelListSync(ILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 10

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->localResult:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->networkResult:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "sony_channel"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 25
    .line 26
    .line 27
    sget v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    .line 28
    .line 29
    if-eq p1, v1, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    new-instance v9, Lcom/auraudio/music/smartplayer/online/sony/a;

    .line 42
    .line 43
    move-object v2, v9

    .line 44
    move-object v3, p0

    .line 45
    move-object v4, p3

    .line 46
    move-object v5, v0

    .line 47
    move v6, p1

    .line 48
    move-object v7, p2

    .line 49
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/a;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v0, v8, v9}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringSync(Ljava/lang/String;Lja/J;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 53
    .line 54
    .line 55
    sget v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 56
    .line 57
    if-ne p1, v1, :cond_0

    .line 58
    .line 59
    return-void

    .line 60
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 61
    .line 62
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$3;

    .line 63
    .line 64
    invoke-direct {v1, p0, p3, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$3;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2, v1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getChannelList(Ljava/lang/String;Lc6/a;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public requestChannelResourceList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 18

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v12, p4

    .line 4
    .line 5
    move-object/from16 v5, p9

    .line 6
    .line 7
    invoke-interface/range {p9 .. p9}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    move-object/from16 v9, p1

    .line 16
    .line 17
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    move-object/from16 v10, p2

    .line 21
    .line 22
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    move-object/from16 v11, p3

    .line 26
    .line 27
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    move-object/from16 v13, p5

    .line 34
    .line 35
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    move-object/from16 v14, p6

    .line 39
    .line 40
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    move/from16 v15, p7

    .line 44
    .line 45
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    move/from16 v8, p8

    .line 49
    .line 50
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    :try_start_0
    const-string v0, "pagination"

    .line 70
    .line 71
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 76
    .line 77
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 82
    .line 83
    const-string v1, "result"

    .line 84
    .line 85
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const-string v2, "track"

    .line 90
    .line 91
    invoke-virtual {v12, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    const/4 v4, 0x0

    .line 96
    if-eqz v2, :cond_0

    .line 97
    .line 98
    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 99
    .line 100
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-interface {v5, v1, v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :catch_0
    move-exception v0

    .line 109
    goto :goto_0

    .line 110
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 111
    .line 112
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-interface {v5, v1, v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 121
    .line 122
    .line 123
    :cond_1
    :goto_1
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 124
    .line 125
    new-instance v17, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$4;

    .line 126
    .line 127
    move-object/from16 v1, v17

    .line 128
    .line 129
    move-object/from16 v2, p0

    .line 130
    .line 131
    move-object/from16 v4, p4

    .line 132
    .line 133
    move-object/from16 v5, p9

    .line 134
    .line 135
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$4;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    move-object v8, v0

    .line 139
    move-object/from16 v9, p1

    .line 140
    .line 141
    move-object/from16 v10, p2

    .line 142
    .line 143
    move-object/from16 v11, p3

    .line 144
    .line 145
    move-object/from16 v12, p4

    .line 146
    .line 147
    move-object/from16 v13, p5

    .line 148
    .line 149
    move-object/from16 v14, p6

    .line 150
    .line 151
    move/from16 v15, p7

    .line 152
    .line 153
    move/from16 v16, p8

    .line 154
    .line 155
    invoke-virtual/range {v8 .. v17}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getChannelResourceList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILc6/a;)V

    .line 156
    .line 157
    .line 158
    return-void
.end method

.method public requestPlaylistCategoryList(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 4

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "playlist"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-interface {p1, v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$14;

    .line 36
    .line 37
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$14;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getPlaylistCategoryList(Lc6/a;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public requestPlaylistList(Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 8

    .line 1
    invoke-interface {p4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    :try_start_0
    const-string v0, "result"

    .line 32
    .line 33
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;

    .line 38
    .line 39
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "pagination"

    .line 44
    .line 45
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 50
    .line 51
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-interface {p4, v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception v0

    .line 63
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 64
    .line 65
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 91
    .line 92
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;

    .line 93
    .line 94
    move-object v2, v1

    .line 95
    move-object v3, p0

    .line 96
    move-object v5, p4

    .line 97
    move-object v6, p1

    .line 98
    move v7, p2

    .line 99
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, p1, p2, p3, v1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getPlaylistList(Ljava/lang/String;IILc6/a;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public requestTrackInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "id_"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x0

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    const-class p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 36
    .line 37
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-interface {p2, p1, v0, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetAlbumResult:Z

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 51
    .line 52
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$8;

    .line 53
    .line 54
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$8;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getTrackInfo(Ljava/lang/String;Lc6/a;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method

.method public requestTrackInfoSync(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "id_"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x1

    .line 29
    new-array v1, v1, [Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 30
    .line 31
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    const-class p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 38
    .line 39
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_0
    const/4 v0, 0x0

    .line 47
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetResult:Z

    .line 48
    .line 49
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$9;

    .line 50
    .line 51
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$9;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;[Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    :goto_0
    const/16 v2, 0x32

    .line 59
    .line 60
    if-ge p1, v2, :cond_2

    .line 61
    .line 62
    const-wide/16 v2, 0xc8

    .line 63
    .line 64
    :try_start_0
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 65
    .line 66
    .line 67
    sget-object v2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->logger:Lorg/apache/log4j/Logger;

    .line 68
    .line 69
    new-instance v3, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v4, "requestTrackInfoSync sleep "

    .line 75
    .line 76
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    mul-int/lit16 v4, p1, 0xc8

    .line 80
    .line 81
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catch_0
    move-exception v2

    .line 93
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    :goto_1
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetResult:Z

    .line 97
    .line 98
    if-eqz v2, :cond_1

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_2
    :goto_2
    aget-object p1, v1, v0

    .line 105
    .line 106
    return-object p1
.end method

.method public requestTrackList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;)V
    .locals 8

    .line 1
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    filled-new-array {v0}, [Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;

    .line 32
    .line 33
    invoke-direct {v2, p0, v3, p1, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;[Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringAsyn(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 40
    .line 41
    new-instance v7, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$6;

    .line 42
    .line 43
    move-object v1, v7

    .line 44
    move-object v2, p0

    .line 45
    move-object v4, p1

    .line 46
    move-object v5, p3

    .line 47
    move-object v6, p2

    .line 48
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$6;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;[Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1, p2, v7}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getTrackList(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public requestTrackRankingByTypeCategoryList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 5

    .line 1
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 36
    .line 37
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    invoke-interface {p3, v2, v3, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 47
    .line 48
    new-instance v3, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$11;

    .line 49
    .line 50
    invoke-direct {v3, p0, v1, p3, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$11;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, p1, p2, v3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getTrackRankingByTypeCategoryList(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public requestTrackRankingList(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 4

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "rank"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-interface {p1, v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$10;

    .line 36
    .line 37
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$10;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->getTrackRankingList(Lc6/a;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public savePaidMusic(Ljava/lang/String;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "allPaidMusic"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p2}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    invoke-interface/range {p10 .. p10}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onLoad()V

    .line 3
    .line 4
    .line 5
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 6
    .line 7
    new-instance v11, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    move-object/from16 v3, p10

    .line 11
    .line 12
    invoke-direct {v11, p0, p1, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 13
    .line 14
    .line 15
    move-object v3, p2

    .line 16
    move-object v4, p3

    .line 17
    move-object/from16 v5, p4

    .line 18
    .line 19
    move-object/from16 v6, p5

    .line 20
    .line 21
    move-object/from16 v7, p6

    .line 22
    .line 23
    move-object/from16 v8, p7

    .line 24
    .line 25
    move/from16 v9, p8

    .line 26
    .line 27
    move/from16 v10, p9

    .line 28
    .line 29
    invoke-virtual/range {v1 .. v11}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILc6/a;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public setMvMode(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mSonyHiresProvider:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->setMvMode(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updatePaidMusic()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const-string v3, "allMusic"

    .line 28
    .line 29
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x1

    .line 41
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->mContext:Landroid/content/Context;

    .line 42
    .line 43
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getAllPaidMusic(Ljava/lang/String;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-lez v0, :cond_2

    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$21;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$21;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lja/B;->subscribe()Loa/c;

    .line 85
    .line 86
    .line 87
    :cond_3
    :goto_0
    return-void
.end method
