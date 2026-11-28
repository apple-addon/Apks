.class public Lcom/hiby/music/smartlink/hl/HlUapi;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final DATATYPE_ACTION:B = 0x7t

.field public static final DATATYPE_BYTES:B = 0x1t

.field public static final DATATYPE_COUNT:B = 0x0t

.field public static final DATATYPE_ERRORCODE:B = 0xft

.field public static final DATATYPE_ID_LIST:B = 0xdt

.field public static final DATATYPE_INVALID:B = 0xet

.field public static final DATATYPE_LISTINFO:B = 0x8t

.field public static final DATATYPE_METAINFO:B = 0xat

.field public static final DATATYPE_SERVICE:B = 0x6t

.field public static final DATATYPE_SONGINFO:B = 0x9t

.field public static final DATATYPE_STRING:B = 0x2t

.field public static final DATATYPE_STRING_ARRAY:B = 0xct

.field public static final DATATYPE_TRACKINFO:B = 0xbt

.field public static final DATATYPE_UINT16:B = 0x4t

.field public static final DATATYPE_UINT32:B = 0x5t

.field public static final DATATYPE_UINT8:B = 0x3t

.field public static final HL_ACTION_ADD_TO_PLAYLIST:I = 0x120b

.field public static final HL_ACTION_BOOK_NOTIFYS:I = 0x7

.field public static final HL_ACTION_BROADCAST_START:I = 0x1

.field public static final HL_ACTION_BROADCAST_STOP:I = 0x2

.field public static final HL_ACTION_CONNECT:I = 0x3

.field public static final HL_ACTION_CREATE_PLAYLIST:I = 0x120e

.field public static final HL_ACTION_CUR_PLAY_ERROR_CODE:I = 0x110a

.field public static final HL_ACTION_DELETE_FROM_PLAYLIST:I = 0x120d

.field public static final HL_ACTION_DELETE_PLAYLIST:I = 0x120f

.field public static final HL_ACTION_DISCONNECT:I = 0x4

.field public static final HL_ACTION_DISCOVERY_ACTIONS:I = 0x6

.field public static final HL_ACTION_DISCOVERY_SERVICES:I = 0x5

.field public static final HL_ACTION_GET_COVER:I = 0x1104

.field public static final HL_ACTION_GET_CUR_META_INFO:I = 0x1108

.field public static final HL_ACTION_GET_CUR_PLAYLIST_NAME:I = 0x1106

.field public static final HL_ACTION_GET_CUR_PLAY_UUID:I = 0x1107

.field public static final HL_ACTION_GET_CUR_VOLUME:I = 0x1105

.field public static final HL_ACTION_GET_DEVICE_CONFIG:I = 0x1401

.field public static final HL_ACTION_GET_FIRMWARE_REVISION:I = 0x1004

.field public static final HL_ACTION_GET_HARDWARE_REVISION:I = 0x1005

.field public static final HL_ACTION_GET_MANUFACTURER_NAME:I = 0x1001

.field public static final HL_ACTION_GET_MAX_VOLUME:I = 0x1008

.field public static final HL_ACTION_GET_META_INFO:I = 0x1304

.field public static final HL_ACTION_GET_MODEL_NUMBER:I = 0x1002

.field public static final HL_ACTION_GET_PLAYLIST_ITEMS:I = 0x1302

.field public static final HL_ACTION_GET_PLAYLIST_LISTS:I = 0x1303

.field public static final HL_ACTION_GET_PLAYLIST_SIZE:I = 0x1301

.field public static final HL_ACTION_GET_PLAY_MODE:I = 0x1102

.field public static final HL_ACTION_GET_PLAY_STATE:I = 0x1101

.field public static final HL_ACTION_GET_POWER_STATE:I = 0x1009

.field public static final HL_ACTION_GET_PROGRESS:I = 0x1103

.field public static final HL_ACTION_GET_SCAN_STATE:I = 0x1504

.field public static final HL_ACTION_GET_SERIAL_NUMBER:I = 0x1003

.field public static final HL_ACTION_GET_SOFTWARE_REVISION:I = 0x1006

.field public static final HL_ACTION_GET_SYSTEM_ID:I = 0x1007

.field public static final HL_ACTION_GET_TRACK_INFO:I = 0x1305

.field public static final HL_ACTION_PLAY_NEXT:I = 0x1206

.field public static final HL_ACTION_PLAY_PREVIOUS:I = 0x1205

.field public static final HL_ACTION_PLAY_TRACK_UUID:I = 0x120a

.field public static final HL_ACTION_PLAY_UUID:I = 0x1204

.field public static final HL_ACTION_REMOVE_FROM_PLAYLIST:I = 0x120c

.field public static final HL_ACTION_RENAME_PLAYLIST:I = 0x1210

.field public static final HL_ACTION_RESET_DATA:I = 0x1109

.field public static final HL_ACTION_SET_COVER_SIZE:I = 0x1211

.field public static final HL_ACTION_SET_DEVICE_CONFIG:I = 0x1402

.field public static final HL_ACTION_SET_FILE_DATA:I = 0x1209

.field public static final HL_ACTION_SET_FILE_INIT:I = 0x1208

.field public static final HL_ACTION_SET_PLAY_MODE:I = 0x1202

.field public static final HL_ACTION_SET_PLAY_STATE:I = 0x1201

.field public static final HL_ACTION_SET_PROGRESS:I = 0x1207

.field public static final HL_ACTION_SET_SCAN_MUSIC:I = 0x1501

.field public static final HL_ACTION_SET_VOLUME:I = 0x1203

.field public static final HL_ACTION_START_SCAN_MUSIC:I = 0x1502

.field public static final HL_ACTION_STOP_SCAN_MUSIC:I = 0x1503

.field public static final HL_EC_ARG_INVALID:I = -0x2

.field public static final HL_EC_GENERAL:I = -0x1

.field public static final HL_EC_LINK_CLOSED:I = -0x8

.field public static final HL_EC_LINK_READ_TIMEOUT:I = -0xa

.field public static final HL_EC_NEW_CONNECTED:I = -0x6

.field public static final HL_EC_NO_DEV:I = -0x5

.field public static final HL_EC_NO_LINK:I = -0x4

.field public static final HL_EC_NO_MEMORY:I = -0x3

.field public static final HL_EC_OK:I = 0x0

.field public static final HL_EC_RECONNECTED:I = -0x7

.field public static final HL_MSG_PRIORITY_HIGH:I = 0x0

.field public static final HL_MSG_PRIORITY_LOW:I = 0x2

.field public static final HL_MSG_PRIORITY_MEDIUM:I = 0x1

.field public static final HL_MSG_PRIORITY_NORMAL:I = 0x1

.field public static final HL_MSG_PRIORITY_NUM:I = 0x3

.field public static final HL_OPEN_MODE_BROADCAST:I = 0x1

.field public static final HL_OPEN_MODE_CONNECT:I = 0x3

.field public static final HL_OPEN_MODE_LISTEN:I = 0x2

.field public static final HL_SERVICE_DEVICE_CONFIG:I = 0xc505

.field public static final HL_SERVICE_DEVICE_INFORMATION:I = 0xc501

.field public static final HL_SERVICE_MEDIA_CONTROL:I = 0xc503

.field public static final HL_SERVICE_MEDIA_INFORMATION:I = 0xc502

.field public static final HL_SERVICE_MEDIA_LIST_INFO:I = 0xc504

.field public static final HL_SERVICE_SCAN_CONTROL:I = 0xc506

.field public static final HL_SERVICE_SDP:I = 0xc500


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
