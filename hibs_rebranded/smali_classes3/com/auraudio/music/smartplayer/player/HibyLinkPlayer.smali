.class public Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;
.super Lcom/auraudio/music/smartplayer/player/BasePlayer;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$MyId;
    }
.end annotation


# static fields
.field public static final MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;


# instance fields
.field private final MESSAGE_NOTIFY_ORFS_CHANGED:I

.field private final MESSAGE_NOTIFY_POSITION_CHANGED:I

.field private mBitmap:Landroid/graphics/Bitmap;

.field private mContext:Landroid/content/Context;

.field private mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

.field private mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

.field private mCurrentAudioDetailHasChanged:Z

.field private mCurrentPlayUuid:Ljava/lang/String;

.field private mDuration:J

.field mHLTransferFileHelper:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

.field private mHander:Landroid/os/Handler;

.field private mLyric:Ljava/lang/String;

.field private mLyricFilePath:Ljava/lang/String;

.field private mProgress:J

.field private mSmartLinkEventListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$MyId;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$MyId;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mProgress:J

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mDuration:J

    .line 9
    .line 10
    const-string v0, ""

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentPlayUuid:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudioDetailHasChanged:Z

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$2;-><init>(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mSmartLinkEventListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 23
    .line 24
    iput v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MESSAGE_NOTIFY_POSITION_CHANGED:I

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    iput v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MESSAGE_NOTIFY_ORFS_CHANGED:I

    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->initHandler()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/source/BriefMetaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->createCurrentAudioInfoByDetail(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/source/BriefMetaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudioDetailHasChanged:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mLyric:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1002(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mLyric:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mLyricFilePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mLyricFilePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Landroid/os/Message;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->notifyPositionChange(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->getLightValue(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendMmqOrfsChangedMessage(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mBitmap:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mBitmap:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;[B)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->createCover([B)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mProgress:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mProgress:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendPositionChangedMessage(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;[B)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->getEncoding([B)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private audioDetailEqual(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    if-eqz p1, :cond_15

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :cond_1
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 15
    .line 16
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 17
    .line 18
    if-eq v2, v3, :cond_2

    .line 19
    .line 20
    return v1

    .line 21
    :cond_2
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    return v1

    .line 32
    :cond_3
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 33
    .line 34
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 35
    .line 36
    if-eq v2, v3, :cond_4

    .line 37
    .line 38
    return v1

    .line 39
    :cond_4
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 40
    .line 41
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 42
    .line 43
    if-eq v2, v3, :cond_5

    .line 44
    .line 45
    return v1

    .line 46
    :cond_5
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 47
    .line 48
    iget-wide v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 49
    .line 50
    cmp-long v6, v2, v4

    .line 51
    .line 52
    if-eqz v6, :cond_6

    .line 53
    .line 54
    return v1

    .line 55
    :cond_6
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 58
    .line 59
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_7

    .line 64
    .line 65
    return v1

    .line 66
    :cond_7
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_8

    .line 75
    .line 76
    return v1

    .line 77
    :cond_8
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 80
    .line 81
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_9

    .line 86
    .line 87
    return v1

    .line 88
    :cond_9
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 91
    .line 92
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_a

    .line 97
    .line 98
    return v1

    .line 99
    :cond_a
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 100
    .line 101
    iget-wide v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 102
    .line 103
    cmp-long v6, v2, v4

    .line 104
    .line 105
    if-eqz v6, :cond_b

    .line 106
    .line 107
    return v1

    .line 108
    :cond_b
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 109
    .line 110
    iget-wide v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 111
    .line 112
    cmp-long v6, v2, v4

    .line 113
    .line 114
    if-eqz v6, :cond_c

    .line 115
    .line 116
    return v1

    .line 117
    :cond_c
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 118
    .line 119
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 120
    .line 121
    if-eq v2, v3, :cond_d

    .line 122
    .line 123
    return v1

    .line 124
    :cond_d
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 125
    .line 126
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 127
    .line 128
    if-eq v2, v3, :cond_e

    .line 129
    .line 130
    return v1

    .line 131
    :cond_e
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 134
    .line 135
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-nez v2, :cond_f

    .line 140
    .line 141
    return v1

    .line 142
    :cond_f
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->trackno:I

    .line 143
    .line 144
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->trackno:I

    .line 145
    .line 146
    if-eq v2, v3, :cond_10

    .line 147
    .line 148
    return v1

    .line 149
    :cond_10
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 150
    .line 151
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 152
    .line 153
    if-eq v2, v3, :cond_11

    .line 154
    .line 155
    return v1

    .line 156
    :cond_11
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    .line 157
    .line 158
    iget v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    .line 159
    .line 160
    if-eq v2, v3, :cond_12

    .line 161
    .line 162
    return v1

    .line 163
    :cond_12
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->cuename:Ljava/lang/String;

    .line 164
    .line 165
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->cuename:Ljava/lang/String;

    .line 166
    .line 167
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-nez v2, :cond_13

    .line 172
    .line 173
    return v1

    .line 174
    :cond_13
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->index:I

    .line 175
    .line 176
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->index:I

    .line 177
    .line 178
    if-eq p1, p2, :cond_14

    .line 179
    .line 180
    return v1

    .line 181
    :cond_14
    return v0

    .line 182
    :cond_15
    :goto_0
    return v1
.end method

.method private checkStringEqual(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    return v1

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    return p1
.end method

.method private createCover([B)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    const/4 v1, 0x1

    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    array-length v1, p1

    .line 9
    invoke-static {p1, v0, v1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    return-object p1
.end method

.method private createCurrentAudioInfoByDetail(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/source/BriefMetaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 23
    .line 24
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$4;->$SwitchMap$com$hiby$music$smartlink$client$SmartLinkUI:[I

    .line 25
    .line 26
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    aget v1, v1, v2

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-eq v1, v2, :cond_4

    .line 34
    .line 35
    const/4 v3, 0x2

    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    const/4 v3, 0x3

    .line 39
    if-eq v1, v3, :cond_1

    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :cond_1
    if-eqz p2, :cond_5

    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 46
    .line 47
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSongName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getDuration()J

    .line 52
    .line 53
    .line 54
    move-result-wide v5

    .line 55
    long-to-int v5, v5

    .line 56
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getFileSize()J

    .line 57
    .line 58
    .line 59
    move-result-wide v7

    .line 60
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getAlbum()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getArtist()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getStyle()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v11

    .line 72
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getYear()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v12

    .line 76
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getBitRate()J

    .line 77
    .line 78
    .line 79
    move-result-wide v13

    .line 80
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSampleRate()J

    .line 81
    .line 82
    .line 83
    move-result-wide v15

    .line 84
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSampleBits()I

    .line 85
    .line 86
    .line 87
    move-result v17

    .line 88
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getChannels()I

    .line 89
    .line 90
    .line 91
    move-result v18

    .line 92
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getFilePath()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v19

    .line 96
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getQuality()I

    .line 97
    .line 98
    .line 99
    move-result v25

    .line 100
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSongFormat()I

    .line 101
    .line 102
    .line 103
    move-result v26

    .line 104
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getFilePath()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/MmqStateTools;->isMmqMusicBaseToPath(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v27

    .line 116
    const/16 v28, 0x0

    .line 117
    .line 118
    const/4 v6, 0x0

    .line 119
    const/16 v20, 0x0

    .line 120
    .line 121
    const/16 v21, 0x0

    .line 122
    .line 123
    const/16 v22, 0x0

    .line 124
    .line 125
    const-string v23, ""

    .line 126
    .line 127
    const/16 v24, 0x0

    .line 128
    .line 129
    move-object v3, v1

    .line 130
    invoke-direct/range {v3 .. v28}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;-><init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIILjava/lang/String;IIILjava/lang/String;IIIILjava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 134
    .line 135
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-direct {v0, v3, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->audioDetailEqual(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    xor-int/2addr v2, v3

    .line 144
    iput-boolean v2, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudioDetailHasChanged:Z

    .line 145
    .line 146
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 147
    .line 148
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getDuration()J

    .line 152
    .line 153
    .line 154
    move-result-wide v1

    .line 155
    move-object/from16 v3, p1

    .line 156
    .line 157
    invoke-virtual {v3, v1, v2}, Lcom/hiby/music/smartlink/source/MediaInfo;->setDuration(J)V

    .line 158
    .line 159
    .line 160
    invoke-virtual/range {p2 .. p2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getDuration()J

    .line 161
    .line 162
    .line 163
    move-result-wide v1

    .line 164
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mDuration:J

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_2
    move-object/from16 v3, p1

    .line 168
    .line 169
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 170
    .line 171
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCurPlayUuid()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setUuid(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentPlayUuid:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_3

    .line 185
    .line 186
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCurPlayUuid()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-nez v1, :cond_3

    .line 195
    .line 196
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentPlayUuid:Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCurPlayUuid()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_3

    .line 207
    .line 208
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCurPlayUuid()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentPlayUuid:Ljava/lang/String;

    .line 213
    .line 214
    const-wide/16 v1, 0x0

    .line 215
    .line 216
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mProgress:J

    .line 217
    .line 218
    long-to-int v2, v1

    .line 219
    invoke-direct {v0, v2}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendPositionChangedMessage(I)V

    .line 220
    .line 221
    .line 222
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    new-instance v2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$1;

    .line 227
    .line 228
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$1;-><init>(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRecentlyPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 232
    .line 233
    .line 234
    goto :goto_0

    .line 235
    :cond_4
    move-object/from16 v3, p1

    .line 236
    .line 237
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 238
    .line 239
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCurPlaylistName()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    :cond_5
    :goto_0
    return-void
.end method

.method private getEncoding([B)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/CodeDetector;->detectorCode([B)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lorg/mozilla/universalchardet/UniversalDetector;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, v1}, Lorg/mozilla/universalchardet/UniversalDetector;-><init>(Lorg/mozilla/universalchardet/CharsetListener;)V

    .line 11
    .line 12
    .line 13
    array-length v1, p1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, p1, v2, v1}, Lorg/mozilla/universalchardet/UniversalDetector;->handleData([BII)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Lorg/mozilla/universalchardet/UniversalDetector;->dataEnd()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lorg/mozilla/universalchardet/UniversalDetector;->getDetectedCharset()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    if-nez v0, :cond_1

    .line 26
    .line 27
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 28
    .line 29
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 30
    .line 31
    .line 32
    const/16 p1, 0xc8

    .line 33
    .line 34
    invoke-static {v0, p1}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_1
    return-object v0
.end method

.method private getLightValue(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 6
    .line 7
    const v1, 0xfac0

    .line 8
    .line 9
    .line 10
    if-ne p1, v1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const v1, 0xfac1

    .line 15
    .line 16
    .line 17
    if-ne p1, v1, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    :cond_2
    :goto_0
    return v0
.end method

.method private initHandler()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$3;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$3;-><init>(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHander:Landroid/os/Handler;

    .line 7
    .line 8
    return-void
.end method

.method private notifyPositionChange(Landroid/os/Message;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPositionChanged(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private sendMmqOrfsChangedMessage(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHander:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private sendPositionChangedMessage(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHander:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public addToPlaylist(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public clear()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 3
    .line 4
    const-wide/16 v1, 0x0

    .line 5
    .line 6
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mProgress:J

    .line 7
    .line 8
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mDuration:J

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mBitmap:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    const-string v0, ""

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mLyric:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mLyricFilePath:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioStop()V

    .line 19
    .line 20
    .line 21
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mProgress:J

    .line 22
    .line 23
    long-to-int v1, v0

    .line 24
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendPositionChangedMessage(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public currentAudioDuration()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mDuration:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    return v1
.end method

.method public currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayMode()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x1

    .line 23
    if-eq v1, v2, :cond_4

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    if-eq v1, v2, :cond_3

    .line 27
    .line 28
    const/4 v2, 0x3

    .line 29
    if-eq v1, v2, :cond_2

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    if-eq v1, v2, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 42
    .line 43
    :cond_4
    :goto_0
    return-object v0
.end method

.method public currentPlayState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->STOP:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayState()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v1, v2, :cond_4

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq v1, v2, :cond_3

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    if-eq v1, v2, :cond_5

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    if-eq v1, v2, :cond_2

    .line 27
    .line 28
    const/4 v2, 0x5

    .line 29
    if-eq v1, v2, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->Error:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PREPARING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_4
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 42
    .line 43
    :cond_5
    :goto_0
    return-object v0
.end method

.method public currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCurPlaylistName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const-string v2, ""

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    const-string v2, "2#0@[06]"

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "[SmartLink]"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createSmartLink(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    :cond_1
    return-object v1
.end method

.method public currentPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/MediaInfo;->getCurPlaylistName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public currentPosition()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mProgress:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    return v1
.end method

.method public getCurVolLevel()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getCurVolume()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, -0x1

    .line 21
    return v0
.end method

.method public getCurrentCover()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mBitmap:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentLyric()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mLyric:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaxVolLevel()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getMaxvolume()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, -0x1

    .line 21
    return v0
.end method

.method public getOutputInfo(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;->callback(ZLcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public hasVolCtrl()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsConnect()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public isPlaying()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayState()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, v2, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    :cond_1
    return v1
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    return-object v0
.end method

.method public nextPlayMode()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayMode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    add-int/2addr v0, v1

    .line 16
    const/4 v2, 0x4

    .line 17
    if-le v0, v2, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move v1, v0

    .line 21
    :goto_0
    invoke-static {v1}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayModeFromRemote(I)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onMoveToBackground()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mSmartLinkEventListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onMoveToForeground()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mCurrentAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mSmartLinkEventListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public play()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/MediaInfo;->getPlayState()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-ne v0, v2, :cond_1

    const/4 v0, 0x2

    goto :goto_0

    :cond_1
    if-ne v0, v1, :cond_2

    const/4 v0, 0x1

    .line 3
    :cond_2
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayStateFromRemote(I)Z

    return v2
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->play()Z

    move-result p1

    return p1
.end method

.method public playAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->playlistName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->uuid()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->index()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-static {v0, p1, v1}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayIndexFromRemote(Ljava/lang/String;ILjava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_1
    return v0
.end method

.method public playIndex(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    move-result p1

    return p1
.end method

.method public playIndex(II)Z
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z
    .locals 0

    .line 3
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z
    .locals 0

    .line 4
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(II)Z

    move-result p1

    return p1
.end method

.method public playNext()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayNext()Z

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    return v0
.end method

.method public playOrPause(Z)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x2

    .line 7
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayStateFromRemote(I)Z

    .line 8
    .line 9
    .line 10
    return v0
.end method

.method public playPrevious()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayPrevious()Z

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    return v0
.end method

.method public seek(J)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/MediaInfo;->getMediaName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    long-to-int p2, p1

    .line 12
    invoke-static {v0, p2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setProgressFromRemote(Ljava/lang/String;I)Z

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1
.end method

.method public sendFileInit(Ljava/lang/String;[BLcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHLTransferFileHelper:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHLTransferFileHelper:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHLTransferFileHelper:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

    .line 13
    .line 14
    invoke-virtual {v0, p3}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->setOnTransferFileListener(Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;)V

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mHLTransferFileHelper:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;

    .line 18
    .line 19
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->sendFile(Ljava/lang/String;[B)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public setCurVolLevel(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setCurVolume(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setVolumeFromRemote(I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    return-void
.end method

.method public setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayModeFromRemote(I)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setPlayStateFromRemote(I)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public volDown()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getCurVolume()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    add-int/lit8 v0, v0, -0x1

    .line 16
    .line 17
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setVolumeFromRemote(I)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public volUp()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->mController:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getMaxvolume()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getCurVolume()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-ge v0, v1, :cond_0

    .line 18
    .line 19
    if-ltz v0, :cond_0

    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setVolumeFromRemote(I)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
