.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;
    }
.end annotation


# static fields
.field public static final COLUMN_ALBUM_INDEX:I = 0x7

.field public static final COLUMN_ARTIST_INDEX:I = 0x8

.field public static final COLUMN_ASCII_FILENAME_INDEX:I = 0x1c

.field public static final COLUMN_ASCII_NAME_INDEX:I = 0x1b

.field public static final COLUMN_AUDIO_TYPE_INDEX:I = 0x19

.field public static final COLUMN_BITRATE_INDEX:I = 0xb

.field public static final COLUMN_CHANNEL_INDEX:I = 0xe

.field public static final COLUMN_CODEC_INDEX:I = 0x1e

.field public static final COLUMN_COMMENT_INDEX:I = 0x6

.field public static final COLUMN_COUNT_INDEX:I = 0x1f

.field public static final COLUMN_CUE_NAME_INDEX:I = 0x1a

.field public static final COLUMN_CURRENT_AUDIO_PATHS_INDEX:I = 0x20

.field public static final COLUMN_DB_ID_INDEX:I = 0x1

.field public static final COLUMN_DISK_NO_INDEX:I = 0x18

.field public static final COLUMN_DISPLAY_NAME_INDEX:I = 0x2

.field public static final COLUMN_FIRST_PLAY_TIME_INDEX:I = 0x12

.field public static final COLUMN_INDEX_INDEX:I = 0x16

.field public static final COLUMN_LAST_MODIFIED_INDEX:I = 0x1d

.field public static final COLUMN_LAST_PLAY_TIME_INDEX:I = 0x13

.field public static final COLUMN_LENGHT_INDEX:I = 0x3

.field public static final COLUMN_NAMES:[Ljava/lang/String;

.field public static final COLUMN_PATH_INDEX:I = 0xf

.field public static final COLUMN_PLAY_COUNT_INDEX:I = 0x11

.field public static final COLUMN_QUALITY_INDEX:I = 0x14

.field public static final COLUMN_SAMPLE_RATE_INDEX:I = 0xc

.field public static final COLUMN_SAMPLE_SIZE_INDEX:I = 0xd

.field public static final COLUMN_SIZE_INDEX:I = 0x5

.field public static final COLUMN_SOURCE_INDEX:I = 0x10

.field public static final COLUMN_START_LACATION_INDEX:I = 0x4

.field public static final COLUMN_STYLE_INDEX:I = 0x9

.field public static final COLUMN_TRACK_NO_INDEX:I = 0x17

.field public static final COLUMN_USER_SCORE_INDEX:I = 0x15

.field public static final COLUMN_YEAR_INDEX:I = 0xa

.field public static final COL_ALBUM:Ljava/lang/String; = "Album"

.field public static final COL_ARTIST:Ljava/lang/String; = "Artist"

.field public static final COL_ASCII_FILENAME:Ljava/lang/String; = "Ascii_FileName"

.field public static final COL_ASCII_NAME:Ljava/lang/String; = "Ascii_Name"

.field public static final COL_AUDIO_TYPE:Ljava/lang/String; = "audio_type"

.field public static final COL_BITRATE:Ljava/lang/String; = "BitRate"

.field public static final COL_CHANNEL:Ljava/lang/String; = "Channel"

.field public static final COL_CODEC:Ljava/lang/String; = "Codec"

.field public static final COL_COMMENT:Ljava/lang/String; = "Comment"

.field public static final COL_COUNT:Ljava/lang/String; = "Count"

.field public static final COL_CUE_NAME:Ljava/lang/String; = "cue_name"

.field public static final COL_CURRENT_AUDIO_PATHS:Ljava/lang/String; = "currentAudiopaths"

.field public static final COL_DB_ID:Ljava/lang/String; = "_id"

.field public static final COL_DISK_NO:Ljava/lang/String; = "disk_no"

.field public static final COL_DISPLAY_NAME:Ljava/lang/String; = "Name"

.field public static final COL_FIRST_PLAY_TIME:Ljava/lang/String; = "FirstPlayTime"

.field public static final COL_INDEX:Ljava/lang/String; = "audio_index"

.field public static final COL_LAST_MODIFIED:Ljava/lang/String; = "Last_Modified"

.field public static final COL_LAST_PLAY_TIME:Ljava/lang/String; = "LastPlayTime"

.field public static final COL_LENGHT:Ljava/lang/String; = "Length"

.field public static final COL_PATH:Ljava/lang/String; = "Path"

.field public static final COL_PLAY_COUNT:Ljava/lang/String; = "PlayCount"

.field public static final COL_QUALITY:Ljava/lang/String; = "Quality"

.field public static final COL_SAMPLE_RATE:Ljava/lang/String; = "SampleRate"

.field public static final COL_SAMPLE_SIZE:Ljava/lang/String; = "SampleSize"

.field public static final COL_SIZE:Ljava/lang/String; = "Size"

.field public static final COL_SOURCE:Ljava/lang/String; = "Source"

.field public static final COL_START_LACATION:Ljava/lang/String; = "StartLocation"

.field public static final COL_STYLE:Ljava/lang/String; = "Style"

.field public static final COL_TRACK_NO:Ljava/lang/String; = "track_no"

.field public static final COL_USER_SCORE:Ljava/lang/String; = "UserScore"

.field public static final COL_YEAR:Ljava/lang/String; = "Year"

.field public static final logger:Lorg/apache/log4j/Logger;

.field protected static mCookerList:Ljava/util/List; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;",
            ">;"
        }
    .end annotation
.end field

.field protected static mType2Cooker:Landroid/util/SparseArray; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = 0x41de04605b50c28fL


# instance fields
.field protected mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

.field protected mCursor:Landroid/database/Cursor;

.field protected mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

.field protected mName:Ljava/lang/String;

.field protected mPersistType:I

.field protected mPlayedAudioCount:I

.field protected mPosition:I


# direct methods
.method static constructor <clinit>()V
    .locals 33

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v31, "Count"

    .line 10
    .line 11
    const-string v32, "currentAudiopaths"

    .line 12
    .line 13
    const-string v1, "_id"

    .line 14
    .line 15
    const-string v2, "Name"

    .line 16
    .line 17
    const-string v3, "Length"

    .line 18
    .line 19
    const-string v4, "StartLocation"

    .line 20
    .line 21
    const-string v5, "Size"

    .line 22
    .line 23
    const-string v6, "Comment"

    .line 24
    .line 25
    const-string v7, "Album"

    .line 26
    .line 27
    const-string v8, "Artist"

    .line 28
    .line 29
    const-string v9, "Style"

    .line 30
    .line 31
    const-string v10, "Year"

    .line 32
    .line 33
    const-string v11, "BitRate"

    .line 34
    .line 35
    const-string v12, "SampleRate"

    .line 36
    .line 37
    const-string v13, "SampleSize"

    .line 38
    .line 39
    const-string v14, "Channel"

    .line 40
    .line 41
    const-string v15, "Path"

    .line 42
    .line 43
    const-string v16, "Source"

    .line 44
    .line 45
    const-string v17, "PlayCount"

    .line 46
    .line 47
    const-string v18, "FirstPlayTime"

    .line 48
    .line 49
    const-string v19, "LastPlayTime"

    .line 50
    .line 51
    const-string v20, "Quality"

    .line 52
    .line 53
    const-string v21, "UserScore"

    .line 54
    .line 55
    const-string v22, "audio_index"

    .line 56
    .line 57
    const-string v23, "track_no"

    .line 58
    .line 59
    const-string v24, "disk_no"

    .line 60
    .line 61
    const-string v25, "audio_type"

    .line 62
    .line 63
    const-string v26, "cue_name"

    .line 64
    .line 65
    const-string v27, "Ascii_Name"

    .line 66
    .line 67
    const-string v28, "Ascii_FileName"

    .line 68
    .line 69
    const-string v29, "Last_Modified"

    .line 70
    .line 71
    const-string v30, "Codec"

    .line 72
    .line 73
    filled-new-array/range {v1 .. v32}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->COLUMN_NAMES:[Ljava/lang/String;

    .line 78
    .line 79
    new-instance v0, Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 82
    .line 83
    .line 84
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mCookerList:Ljava/util/List;

    .line 85
    .line 86
    new-instance v0, Landroid/util/SparseArray;

    .line 87
    .line 88
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 89
    .line 90
    .line 91
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mType2Cooker:Landroid/util/SparseArray;

    .line 92
    .line 93
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;ZLcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;",
            "Z",
            "Lcom/auraudio/music/smartplayer/utils/CursorInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mCursor:Landroid/database/Cursor;

    .line 9
    .line 10
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPlayedAudioCount:I

    .line 11
    .line 12
    const-string p3, "[SmartLink]"

    .line 13
    .line 14
    invoke-virtual {p1, p3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    const/16 p3, 0xb

    .line 21
    .line 22
    invoke-virtual {p1, p3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mName:Ljava/lang/String;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mName:Ljava/lang/String;

    .line 30
    .line 31
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$v3$CommonPlaylist$PersistType:[I

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    aget p3, p1, p3

    .line 38
    .line 39
    const/4 p4, 0x1

    .line 40
    if-eq p3, p4, :cond_2

    .line 41
    .line 42
    const/4 v0, 0x2

    .line 43
    if-eq p3, v0, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/16 p3, 0x3ec

    .line 47
    .line 48
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPersistType:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    const/16 p3, 0x3ea

    .line 52
    .line 53
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPersistType:I

    .line 54
    .line 55
    :goto_1
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mName:Ljava/lang/String;

    .line 56
    .line 57
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPersistType:I

    .line 58
    .line 59
    invoke-static {p3, v0, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->open(Ljava/lang/String;II)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 64
    .line 65
    if-eqz p3, :cond_5

    .line 66
    .line 67
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;

    .line 68
    .line 69
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    aget p1, p1, p2

    .line 79
    .line 80
    if-eq p1, p4, :cond_3

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    if-eqz p5, :cond_4

    .line 84
    .line 85
    invoke-interface {p5}, Ljava/util/List;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_4

    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 92
    .line 93
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-interface {p1, p5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->addAll(Ljava/util/List;)I

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const/4 p2, 0x3

    .line 105
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getStorePolicyByVersion(I)Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->setStorePolicy(Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 114
    .line 115
    new-instance p2, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string p3, "wtf?! PlaylistFileSystem open file "

    .line 121
    .line 122
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mName:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string p3, " failed."

    .line 131
    .line 132
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p1
.end method

.method public static create(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;->Database2:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;

    const/4 v3, 0x0

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;ZLcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;)V

    return-object v6
.end method

.method public static create(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;->Memory:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, v6

    move-object v1, p0

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;ZLcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;)V

    return-object v6
.end method

.method public static create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;->SmartLink:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x1

    move-object v0, p1

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$PersistType;ZLcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;)V

    return-object p1
.end method

.method public static findCooker(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mType2Cooker:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;

    .line 8
    .line 9
    return-object p0
.end method

.method private getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
    .locals 1

    .line 1
    const-string v0, "PlaylistManager"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 8
    .line 9
    return-object v0
.end method

.method public static registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mCookerList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mCookerList:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;->supportType()[I

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    array-length v1, v0

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v1, :cond_1

    .line 22
    .line 23
    aget v3, v0, v2

    .line 24
    .line 25
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mType2Cooker:Landroid/util/SparseArray;

    .line 26
    .line 27
    invoke-virtual {v4, v3, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 2
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    const-wide/16 v2, -0x1

    invoke-direct {p1, v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p1

    return p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    const/4 v0, 0x1

    if-eqz p1, :cond_3

    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    .line 5
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-direct {v4, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 8
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v5

    sget-object v6, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v5

    const-wide/16 v6, -0x1

    invoke-direct {v3, v5, v6, v7, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 9
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object v2

    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->addAll(Ljava/util/List;)I

    move-result v1

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-ne v1, p1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :cond_3
    :goto_1
    return v0
.end method

.method public addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-wide/16 v2, -0x1

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 20
    .line 21
    .line 22
    move-object p1, v0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public addAudioInfoList(Ljava/util/List;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge v0, v1, :cond_2

    .line 16
    .line 17
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 22
    .line 23
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const-wide/16 v4, -0x1

    .line 40
    .line 41
    invoke-direct {v2, v3, v4, v5, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, v0, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 51
    .line 52
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->addAll(Ljava/util/List;)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    return p1

    .line 61
    :cond_3
    :goto_1
    return v0
.end method

.method public cacheModify()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->beginBatchUpdate()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public cleanPlayedAudioCount()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPlayedAudioCount:I

    .line 3
    .line 4
    return-void
.end method

.method public clear()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->invalidate()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->clear()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public clearPlayedState()V
    .locals 0

    return-void
.end method

.method public commitModify()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->endBatchUpdate()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public delete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->delete()Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isCooked()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_2
    :goto_0
    return-object v1
.end method

.method public getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-object v0
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 3
    .line 4
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    monitor-exit p0

    .line 24
    return-object p1

    .line 25
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p1
.end method

.method public getPlayedAudioCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPlayedAudioCount:I

    .line 2
    .line 3
    return v0
.end method

.method public getPlaylistFile()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return p1

    .line 17
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 18
    return p1
.end method

.method public getRealSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->getRealSize()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "CommonPlaylist don\'t support index(AudioItem item)."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    if-eq v1, v2, :cond_0

    .line 23
    .line 24
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    .line 25
    .line 26
    add-int/lit8 v2, v0, -0x1

    .line 27
    .line 28
    if-ne v1, v2, :cond_0

    .line 29
    .line 30
    return v3

    .line 31
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPlayedAudioCount:I

    .line 32
    .line 33
    if-ne v1, v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x0

    .line 37
    :goto_0
    return v3
.end method

.method public items()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "CommonPlaylist don\'t support items()"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "CommonPlaylist don\'t support Iterator<AudioItem> iterator()"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return p1

    .line 17
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 18
    return p1
.end method

.method public pauseGetItems()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->pauseGetItems()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public playIndex(I)Z
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public playIndex(IILjava/lang/String;)Z
    .locals 0

    .line 2
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    .line 3
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    move-result-object p3

    invoke-interface {p3, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->playIndex(II)Z

    move-result p1

    return p1
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 9
    .line 10
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-lt p1, p2, :cond_0

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->playIndex(I)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_1
    return v0
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 5
    .line 6
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-ltz p1, :cond_1

    .line 19
    .line 20
    if-lt p1, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPlayedAudioCount:I

    .line 24
    .line 25
    add-int/lit8 p2, p2, -0x1

    .line 26
    .line 27
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPlayedAudioCount:I

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->playIndex(I)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_1
    :goto_0
    return v0
.end method

.method public playRealIndex(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->playIndex(I)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->createCursor(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public remove([I)I
    .locals 1

    .line 13
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "CommonPlaylist don\'t support int[] remove(int[] itemIndexs)"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->remove(I)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Playlist remove pos "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " failed."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-object v1

    .line 3
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    if-gt p1, v0, :cond_1

    add-int/lit8 v2, v0, -0x1

    .line 4
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    .line 5
    :cond_1
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    if-gez v2, :cond_2

    const/4 v2, 0x0

    .line 6
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    :cond_2
    if-ne p1, v0, :cond_3

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    :cond_3
    return-object v1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 11
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "CommonPlaylist don\'t support remove(AudioItem item)."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 12
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "CommonPlaylist don\'t support remove(List<AudioItem> items)."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->rename(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mName:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    return v0
.end method

.method public resumeGetItems()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->resumeGetItems()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public save()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->flush()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    return v0
.end method

.method public saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public setRealSize(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->setRealSize(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public size()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
