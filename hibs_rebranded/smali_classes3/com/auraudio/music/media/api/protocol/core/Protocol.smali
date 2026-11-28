.class public interface abstract Lcom/auraudio/music/media/api/protocol/core/Protocol;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final COMMAND:[B

.field public static final COMMAND_FILE_GROUP:I = 0x4000

.field public static final COMMAND_FILE_GROUP_LIST_REQ:I = 0x4005

.field public static final COMMAND_HEART:I = 0x1

.field public static final COMMAND_INDEX_GROUP:I = 0x5000

.field public static final COMMAND_LOCAL_GROUP:I = 0x1000

.field public static final COMMAND_LOCAL_GROUP_ADD_TO_NEXT_REQ:I = 0x100b

.field public static final COMMAND_LOCAL_GROUP_ADD_TO_QUEUE_REQ:I = 0x100c

.field public static final COMMAND_LOCAL_GROUP_ALBUMARTIST_DETAIL_REQ:I = 0x1008

.field public static final COMMAND_LOCAL_GROUP_ALBUMARTIST_LIST_REQ:I = 0x1004

.field public static final COMMAND_LOCAL_GROUP_ALBUM_DETAIL_REQ:I = 0x1006

.field public static final COMMAND_LOCAL_GROUP_ALBUM_LIST_REQ:I = 0x1002

.field public static final COMMAND_LOCAL_GROUP_ARTIST_DETAIL_REQ:I = 0x1007

.field public static final COMMAND_LOCAL_GROUP_ARTIST_LIST_REQ:I = 0x1003

.field public static final COMMAND_LOCAL_GROUP_GENRE_DETAIL_REQ:I = 0x1009

.field public static final COMMAND_LOCAL_GROUP_GENRE_LIST_REQ:I = 0x1005

.field public static final COMMAND_LOCAL_GROUP_SCAN_REQ:I = 0x100d

.field public static final COMMAND_LOCAL_GROUP_SONG_COVER_REQ:I = 0x100e

.field public static final COMMAND_LOCAL_GROUP_SONG_DETAIL_REQ:I = 0x100a

.field public static final COMMAND_LOCAL_GROUP_SONG_LIST_REQ:I = 0x1001

.field public static final COMMAND_PLAYER_GROUP:I = 0x2000

.field public static final COMMAND_PLAYER_GROUP_ADJUST_VOLUME_REQ:I = 0x2009

.field public static final COMMAND_PLAYER_GROUP_CURRENT_AUDIO_COVER_REQ:I = 0x200c

.field public static final COMMAND_PLAYER_GROUP_CURRENT_AUDIO_INFO_REQ:I = 0x200b

.field public static final COMMAND_PLAYER_GROUP_GET_QUEUE_REQ:I = 0x200a

.field public static final COMMAND_PLAYER_GROUP_GET_STATE_REQ:I = 0x2008

.field public static final COMMAND_PLAYER_GROUP_NEXT_REQ:I = 0x2005

.field public static final COMMAND_PLAYER_GROUP_PAUSE_REQ:I = 0x2002

.field public static final COMMAND_PLAYER_GROUP_PLAY_REQ:I = 0x2001

.field public static final COMMAND_PLAYER_GROUP_PREV_REQ:I = 0x2004

.field public static final COMMAND_PLAYER_GROUP_SEEK_REQ:I = 0x2006

.field public static final COMMAND_PLAYER_GROUP_STOP_REQ:I = 0x2003

.field public static final COMMAND_PLAYER_GROUP_TOGGLE_MODE_REQ:I = 0x2007

.field public static final COMMAND_RECV_ACK:I = 0xc001

.field public static final COMMAND_USER_GROUP:I = 0x3000

.field public static final DATA_LENGTH:[B

.field public static final FRAME_HEAD:[B

.field public static final FRAME_TAIL:[B

.field public static final MIN_PACK_LEN:I

.field public static final RECEIVE_TIME_OUT:I = 0x3e8

.field public static final SEQUENCE:[B

.field public static final TOTAL_SEQUENCE:[B

.field public static final VERSION:[B


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    fill-array-data v1, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v1, Lcom/auraudio/music/media/api/protocol/core/Protocol;->FRAME_HEAD:[B

    .line 8
    .line 9
    new-array v2, v0, [B

    .line 10
    .line 11
    fill-array-data v2, :array_1

    .line 12
    .line 13
    .line 14
    sput-object v2, Lcom/auraudio/music/media/api/protocol/core/Protocol;->FRAME_TAIL:[B

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    new-array v4, v3, [B

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    aput-byte v3, v4, v5

    .line 21
    .line 22
    sput-object v4, Lcom/auraudio/music/media/api/protocol/core/Protocol;->VERSION:[B

    .line 23
    .line 24
    new-array v5, v0, [B

    .line 25
    .line 26
    fill-array-data v5, :array_2

    .line 27
    .line 28
    .line 29
    sput-object v5, Lcom/auraudio/music/media/api/protocol/core/Protocol;->COMMAND:[B

    .line 30
    .line 31
    new-array v6, v0, [B

    .line 32
    .line 33
    fill-array-data v6, :array_3

    .line 34
    .line 35
    .line 36
    sput-object v6, Lcom/auraudio/music/media/api/protocol/core/Protocol;->DATA_LENGTH:[B

    .line 37
    .line 38
    new-array v7, v0, [B

    .line 39
    .line 40
    fill-array-data v7, :array_4

    .line 41
    .line 42
    .line 43
    sput-object v7, Lcom/auraudio/music/media/api/protocol/core/Protocol;->SEQUENCE:[B

    .line 44
    .line 45
    new-array v0, v0, [B

    .line 46
    .line 47
    fill-array-data v0, :array_5

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/auraudio/music/media/api/protocol/core/Protocol;->TOTAL_SEQUENCE:[B

    .line 51
    .line 52
    array-length v1, v1

    .line 53
    array-length v4, v4

    .line 54
    add-int/2addr v1, v4

    .line 55
    array-length v4, v5

    .line 56
    add-int/2addr v1, v4

    .line 57
    array-length v4, v6

    .line 58
    add-int/2addr v1, v4

    .line 59
    array-length v4, v7

    .line 60
    add-int/2addr v1, v4

    .line 61
    array-length v0, v0

    .line 62
    add-int/2addr v1, v0

    .line 63
    add-int/2addr v1, v3

    .line 64
    array-length v0, v2

    .line 65
    add-int/2addr v1, v0

    .line 66
    sput v1, Lcom/auraudio/music/media/api/protocol/core/Protocol;->MIN_PACK_LEN:I

    .line 67
    .line 68
    return-void

    .line 69
    :array_0
    .array-data 1
        0x55t
        -0x56t
    .end array-data

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    nop

    .line 75
    :array_1
    .array-data 1
        0x5at
        -0x5bt
    .end array-data

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    nop

    .line 81
    :array_2
    .array-data 1
        0x0t
        0x0t
    .end array-data

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    nop

    .line 87
    :array_3
    .array-data 1
        0x0t
        0x0t
    .end array-data

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    nop

    .line 93
    :array_4
    .array-data 1
        0x0t
        0x1t
    .end array-data

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    nop

    .line 99
    :array_5
    .array-data 1
        0x0t
        0x1t
    .end array-data
.end method
