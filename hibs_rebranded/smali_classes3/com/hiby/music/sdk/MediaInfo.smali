.class public Lcom/hiby/music/sdk/MediaInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation
.end field

.field public static final FLAG_COMBINE_TO_PLAYLIST_BEGIN:I = 0x2

.field public static final FLAG_COMBINE_TO_PLAYLIST_END:I = 0x4

.field public static final FLAG_ISO_MEDIAINFO:I = 0x8

.field public static final SA_FORMAT_A52:I = 0x2000

.field public static final SA_FORMAT_AAC:I = 0x116

.field public static final SA_FORMAT_AAC_2:I = 0x1601

.field public static final SA_FORMAT_AAC_LATM:I = 0x1602

.field public static final SA_FORMAT_AAC_MS:I = 0xa106

.field public static final SA_FORMAT_ADPCM:I = 0x2

.field public static final SA_FORMAT_ALAC:I = 0xa1ac

.field public static final SA_FORMAT_ALAW:I = 0x6

.field public static final SA_FORMAT_AMR_NB:I = 0x57

.field public static final SA_FORMAT_AMR_WB:I = 0x58

.field public static final SA_FORMAT_APE:I = 0xafe0

.field public static final SA_FORMAT_ATRAC3:I = 0x270

.field public static final SA_FORMAT_DIVIO_AAC:I = 0x4143

.field public static final SA_FORMAT_DK3:I = 0x61

.field public static final SA_FORMAT_DK4:I = 0x62

.field public static final SA_FORMAT_DOLBY_AC3_SPDIF:I = 0x92

.field public static final SA_FORMAT_DRM:I = 0x9

.field public static final SA_FORMAT_DSD:I = 0xd5d0

.field public static final SA_FORMAT_DST:I = 0xd570

.field public static final SA_FORMAT_DTS:I = 0x2001

.field public static final SA_FORMAT_DTS_MS:I = 0x8

.field public static final SA_FORMAT_DVI_ADPCM:I = 0x11

.field public static final SA_FORMAT_FFMPEG_AAC:I = 0x706d

.field public static final SA_FORMAT_FLAC:I = 0xf1ac

.field public static final SA_FORMAT_G723_1:I = 0xa100

.field public static final SA_FORMAT_G726:I = 0x45

.field public static final SA_FORMAT_GSM610:I = 0x31

.field public static final SA_FORMAT_GSM_AMR:I = 0x7a22

.field public static final SA_FORMAT_GSM_AMR_FIXED:I = 0x7a21

.field public static final SA_FORMAT_IEEE_FLOAT:I = 0x3

.field public static final SA_FORMAT_INDEO_AUDIO:I = 0x402

.field public static final SA_FORMAT_MMQ:I = 0xfac0

.field public static final SA_FORMAT_MMQ_STUDIO:I = 0xfac1

.field public static final SA_FORMAT_MPEG:I = 0x50

.field public static final SA_FORMAT_MPEGLAYER3:I = 0x55

.field public static final SA_FORMAT_MSG723:I = 0x42

.field public static final SA_FORMAT_MSNAUDIO:I = 0x32

.field public static final SA_FORMAT_MULAW:I = 0x7

.field public static final SA_FORMAT_OPUS:I = 0x945

.field public static final SA_FORMAT_PCM:I = 0x1

.field public static final SA_FORMAT_SIPRO:I = 0x130

.field public static final SA_FORMAT_SONY_ATRAC3:I = 0x272

.field public static final SA_FORMAT_SPEEX:I = 0xa109

.field public static final SA_FORMAT_TRUESPEECH:I = 0x22

.field public static final SA_FORMAT_ULEAD_DV_AUDIO_NTSC:I = 0x215

.field public static final SA_FORMAT_ULEAD_DV_AUDIO_PAL:I = 0x216

.field public static final SA_FORMAT_UNKNOWN:I = 0x0

.field public static final SA_FORMAT_VORBIS:I = 0x566f

.field public static final SA_FORMAT_VORB_1:I = 0x674f

.field public static final SA_FORMAT_VORB_1PLUS:I = 0x676f

.field public static final SA_FORMAT_VORB_2:I = 0x6750

.field public static final SA_FORMAT_VORB_2PLUS:I = 0x6770

.field public static final SA_FORMAT_VORB_3:I = 0x6751

.field public static final SA_FORMAT_VORB_3PLUS:I = 0x6771

.field public static final SA_FORMAT_WMA1:I = 0x160

.field public static final SA_FORMAT_WMA2:I = 0x161

.field public static final SA_FORMAT_WMAL:I = 0x163

.field public static final SA_FORMAT_WMAP:I = 0x162

.field public static final SA_FORMAT_WMAS:I = 0xa

.field public static final SA_FORMAT_WMASPDIF:I = 0x164

.field public static final SA_FORMAT_WMSP2:I = 0xb

.field public static final SA_FORMAT_YAMAHA_ADPCM:I = 0x20


# instance fields
.field public album:Ljava/lang/String;

.field public albumArtist:Ljava/lang/String;

.field public artist:Ljava/lang/String;

.field public audiotype:I

.field public bitRate:J

.field public channel:I

.field public codecInfo:Ljava/lang/String;

.field public comment:Ljava/lang/String;

.field public cuename:Ljava/lang/String;

.field public diskNo:I

.field public flags:I

.field public index:I

.field public isMmqEncoding:I

.field public length:I

.field public name:Ljava/lang/String;

.field public path:Ljava/lang/String;

.field public quality:I

.field public saFormat:I

.field public sampleRate:J

.field public sampleSize:I

.field public size:J

.field public startLocationMilli:I

.field public style:Ljava/lang/String;

.field public trackNo:I

.field public uri:Ljava/lang/String;

.field public year:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/MediaInfo$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/sdk/MediaInfo$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hiby/music/sdk/MediaInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 6
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 11
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 12
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 18
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->flags:I

    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 21
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 22
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 23
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 24
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 26
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 27
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;Lcom/hiby/music/sdk/MediaInfo$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaInfo;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIIILjava/lang/String;ILjava/lang/String;)V
    .locals 8

    move-object v0, p0

    move-object/from16 v1, p18

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    invoke-direct {p0, v1}, Lcom/hiby/music/sdk/MediaInfo;->getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object v3, p1

    if-eqz v2, :cond_0

    .line 31
    invoke-static {p1, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object v4, p6

    .line 32
    invoke-static {p6, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object v5, p7

    .line 33
    invoke-static {p7, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v6, p8

    .line 34
    invoke-static {v6, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v7, p9

    .line 35
    invoke-static {v7, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object v7, v2

    goto :goto_0

    :cond_0
    move-object v4, p6

    move-object v5, p7

    move-object/from16 v6, p8

    move-object/from16 v7, p9

    .line 36
    :goto_0
    iput-object v3, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    move v2, p2

    .line 37
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    move v2, p3

    .line 38
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    move-wide v2, p4

    .line 39
    iput-wide v2, v0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 40
    iput-object v4, v0, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 41
    iput-object v5, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 42
    iput-object v6, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 43
    iput-object v7, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    move-object/from16 v2, p10

    .line 44
    iput-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    move-wide/from16 v2, p11

    .line 45
    iput-wide v2, v0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    move-wide/from16 v2, p13

    .line 46
    iput-wide v2, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    move/from16 v2, p15

    .line 47
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    move/from16 v2, p16

    .line 48
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    move/from16 v2, p17

    .line 49
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 50
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    move/from16 v1, p19

    .line 51
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->flags:I

    move/from16 v1, p20

    .line 52
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    move/from16 v1, p21

    .line 53
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    move/from16 v1, p22

    .line 54
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    move/from16 v1, p23

    .line 55
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    move-object/from16 v1, p24

    .line 56
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    move/from16 v1, p25

    .line 57
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    move-object/from16 v1, p26

    .line 58
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>([BIIJ[B[B[B[BLjava/lang/String;JJIIILjava/lang/String;IIIIILjava/lang/String;I[B)V
    .locals 10

    move-object v0, p0

    move-object/from16 v1, p18

    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 60
    invoke-direct {p0, v1}, Lcom/hiby/music/sdk/MediaInfo;->getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object v3, p1

    .line 61
    invoke-static {p1, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, p6

    .line 62
    invoke-static {v4, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v5, p7

    .line 63
    invoke-static {v5, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v6, p8

    .line 64
    invoke-static {v6, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v7, p9

    .line 65
    invoke-static {v7, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-object/from16 v8, p26

    .line 66
    invoke-static {v8, v2}, Lcom/hiby/music/sdk/MediaInfo;->convertToEncoding([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 67
    iput-object v3, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    move v3, p2

    .line 68
    iput v3, v0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    move v3, p3

    .line 69
    iput v3, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    move-wide v8, p4

    .line 70
    iput-wide v8, v0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 71
    iput-object v4, v0, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 72
    iput-object v5, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 73
    iput-object v6, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 74
    iput-object v7, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    move-object/from16 v3, p10

    .line 75
    iput-object v3, v0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    move-wide/from16 v3, p11

    .line 76
    iput-wide v3, v0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    move-wide/from16 v3, p13

    .line 77
    iput-wide v3, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    move/from16 v3, p15

    .line 78
    iput v3, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    move/from16 v3, p16

    .line 79
    iput v3, v0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    move/from16 v3, p17

    .line 80
    iput v3, v0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 81
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    move/from16 v1, p19

    .line 82
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->flags:I

    move/from16 v1, p20

    .line 83
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    move/from16 v1, p21

    .line 84
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    move/from16 v1, p22

    .line 85
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    move/from16 v1, p23

    .line 86
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    move-object/from16 v1, p24

    .line 87
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    move/from16 v1, p25

    .line 88
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 89
    iput-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    return-void
.end method

.method private static convertToEncoding(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 1
    :cond_0
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v0

    .line 2
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v0, p1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception p1

    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-object p0
.end method

.method private static convertToEncoding([BLjava/lang/String;)Ljava/lang/String;
    .locals 4

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 4
    :cond_0
    :try_start_0
    array-length v0, p0

    const/4 v1, 0x4

    if-le v0, v1, :cond_4

    .line 5
    array-length v0, p0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    const/4 v2, -0x1

    if-lt v0, v1, :cond_2

    .line 6
    aget-byte v3, p0, v0

    and-int/lit16 v3, v3, 0xff

    if-nez v3, :cond_1

    add-int/lit8 v3, v0, -0x1

    aget-byte v3, p0, v3

    and-int/lit16 v3, v3, 0xff

    if-nez v3, :cond_1

    add-int/lit8 v3, v0, -0x2

    .line 7
    aget-byte v3, p0, v3

    and-int/lit16 v3, v3, 0xff

    if-nez v3, :cond_3

    add-int/lit8 v3, v0, -0x3

    aget-byte v3, p0, v3

    and-int/lit16 v3, v3, 0xff

    if-eqz v3, :cond_1

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, -0x2

    goto :goto_0

    :cond_2
    const/4 v0, -0x1

    :cond_3
    :goto_1
    if-eq v2, v0, :cond_4

    add-int/lit8 v0, v0, -0x1

    .line 8
    new-array v1, v0, [B

    const/4 v2, 0x0

    .line 9
    invoke-static {p0, v2, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object p0, v1

    goto :goto_3

    .line 10
    :goto_2
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 11
    :cond_4
    :goto_3
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, p0, p1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object v0

    :catch_1
    move-exception p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 13
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, p0}, Ljava/lang/String;-><init>([B)V

    return-object p1
.end method

.method private getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl;->getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public static saFormatToString(ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_d

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_c

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p0, v0, :cond_b

    .line 9
    .line 10
    const/4 v0, 0x6

    .line 11
    if-eq p0, v0, :cond_a

    .line 12
    .line 13
    const/4 v0, 0x7

    .line 14
    if-eq p0, v0, :cond_9

    .line 15
    .line 16
    const/16 v0, 0x31

    .line 17
    .line 18
    if-eq p0, v0, :cond_8

    .line 19
    .line 20
    const/16 v0, 0x32

    .line 21
    .line 22
    if-eq p0, v0, :cond_7

    .line 23
    .line 24
    const/16 v0, 0x57

    .line 25
    .line 26
    if-eq p0, v0, :cond_6

    .line 27
    .line 28
    const/16 v0, 0x58

    .line 29
    .line 30
    if-eq p0, v0, :cond_6

    .line 31
    .line 32
    const/16 v0, 0x61

    .line 33
    .line 34
    if-eq p0, v0, :cond_5

    .line 35
    .line 36
    const/16 v0, 0x62

    .line 37
    .line 38
    if-eq p0, v0, :cond_4

    .line 39
    .line 40
    const/16 v0, 0x215

    .line 41
    .line 42
    if-eq p0, v0, :cond_3

    .line 43
    .line 44
    const/16 v0, 0x216

    .line 45
    .line 46
    if-eq p0, v0, :cond_3

    .line 47
    .line 48
    const/16 v0, 0x1601

    .line 49
    .line 50
    if-eq p0, v0, :cond_2

    .line 51
    .line 52
    const/16 v0, 0x1602

    .line 53
    .line 54
    if-eq p0, v0, :cond_2

    .line 55
    .line 56
    const/16 v0, 0x2000

    .line 57
    .line 58
    if-eq p0, v0, :cond_1

    .line 59
    .line 60
    const/16 v0, 0x2001

    .line 61
    .line 62
    if-eq p0, v0, :cond_0

    .line 63
    .line 64
    sparse-switch p0, :sswitch_data_0

    .line 65
    .line 66
    .line 67
    packed-switch p0, :pswitch_data_0

    .line 68
    .line 69
    .line 70
    packed-switch p0, :pswitch_data_1

    .line 71
    .line 72
    .line 73
    return-object p1

    .line 74
    :sswitch_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/hiby/music/sdk/Util;->getMmqFlagH()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p1, " Studio"

    .line 87
    .line 88
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :sswitch_1
    invoke-static {}, Lcom/hiby/music/sdk/Util;->getMmqFlagH()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :sswitch_2
    const-string p0, "FLAC"

    .line 102
    .line 103
    return-object p0

    .line 104
    :sswitch_3
    const-string p0, "DSD"

    .line 105
    .line 106
    return-object p0

    .line 107
    :sswitch_4
    const-string p0, "DST"

    .line 108
    .line 109
    return-object p0

    .line 110
    :sswitch_5
    const-string p0, "APE"

    .line 111
    .line 112
    return-object p0

    .line 113
    :sswitch_6
    const-string p0, "ALAC"

    .line 114
    .line 115
    return-object p0

    .line 116
    :sswitch_7
    const-string p0, "Speex"

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_0
    :sswitch_8
    const-string p0, "VORB"

    .line 120
    .line 121
    return-object p0

    .line 122
    :sswitch_9
    const-string p0, "VORBIS"

    .line 123
    .line 124
    return-object p0

    .line 125
    :sswitch_a
    const-string p0, "OPUS"

    .line 126
    .line 127
    return-object p0

    .line 128
    :sswitch_b
    const-string p0, "Indeo Audio"

    .line 129
    .line 130
    return-object p0

    .line 131
    :sswitch_c
    const-string p0, "Song ATRAC3"

    .line 132
    .line 133
    return-object p0

    .line 134
    :sswitch_d
    const-string p0, "ATRAC3"

    .line 135
    .line 136
    return-object p0

    .line 137
    :sswitch_e
    const-string p0, "SIPRO"

    .line 138
    .line 139
    return-object p0

    .line 140
    :sswitch_f
    const-string p0, "Dolby AC3"

    .line 141
    .line 142
    return-object p0

    .line 143
    :sswitch_10
    const-string p0, "MPEG-Layer 3"

    .line 144
    .line 145
    return-object p0

    .line 146
    :sswitch_11
    const-string p0, "MPEG"

    .line 147
    .line 148
    return-object p0

    .line 149
    :sswitch_12
    const-string p0, "G726"

    .line 150
    .line 151
    return-object p0

    .line 152
    :sswitch_13
    const-string p0, "G723"

    .line 153
    .line 154
    return-object p0

    .line 155
    :sswitch_14
    const-string p0, "True Speech"

    .line 156
    .line 157
    return-object p0

    .line 158
    :sswitch_15
    const-string p0, "Yamaba"

    .line 159
    .line 160
    return-object p0

    .line 161
    :sswitch_16
    const-string p0, "DVI ADPCM"

    .line 162
    .line 163
    return-object p0

    .line 164
    :sswitch_17
    const-string p0, "Windows Media RT Voice"

    .line 165
    .line 166
    return-object p0

    .line 167
    :pswitch_1
    :sswitch_18
    const-string p0, "WMA"

    .line 168
    .line 169
    return-object p0

    .line 170
    :sswitch_19
    const-string p0, "DRM"

    .line 171
    .line 172
    return-object p0

    .line 173
    :sswitch_1a
    const-string p0, "Microsoft DTS"

    .line 174
    .line 175
    return-object p0

    .line 176
    :cond_0
    const-string p0, "DTS"

    .line 177
    .line 178
    return-object p0

    .line 179
    :cond_1
    const-string p0, "A52"

    .line 180
    .line 181
    return-object p0

    .line 182
    :cond_2
    :sswitch_1b
    const-string p0, "AAC"

    .line 183
    .line 184
    return-object p0

    .line 185
    :cond_3
    const-string p0, "Ulead"

    .line 186
    .line 187
    return-object p0

    .line 188
    :cond_4
    const-string p0, "DK4"

    .line 189
    .line 190
    return-object p0

    .line 191
    :cond_5
    const-string p0, "DK3"

    .line 192
    .line 193
    return-object p0

    .line 194
    :cond_6
    :sswitch_1c
    const-string p0, "AMR"

    .line 195
    .line 196
    return-object p0

    .line 197
    :cond_7
    const-string p0, "MSN Audio"

    .line 198
    .line 199
    return-object p0

    .line 200
    :cond_8
    const-string p0, "GSM610"

    .line 201
    .line 202
    return-object p0

    .line 203
    :cond_9
    :sswitch_1d
    const-string p0, "MULAW"

    .line 204
    .line 205
    return-object p0

    .line 206
    :cond_a
    const-string p0, "ALAW"

    .line 207
    .line 208
    return-object p0

    .line 209
    :cond_b
    const-string p0, "IEEE Float"

    .line 210
    .line 211
    return-object p0

    .line 212
    :cond_c
    const-string p0, "ADPCM"

    .line 213
    .line 214
    return-object p0

    .line 215
    :cond_d
    const-string p0, "PCM"

    .line 216
    .line 217
    return-object p0

    .line 218
    nop

    .line 219
    :sswitch_data_0
    .sparse-switch
        0x7 -> :sswitch_1d
        0x8 -> :sswitch_1a
        0x9 -> :sswitch_19
        0xa -> :sswitch_18
        0xb -> :sswitch_17
        0x11 -> :sswitch_16
        0x20 -> :sswitch_15
        0x22 -> :sswitch_14
        0x42 -> :sswitch_13
        0x45 -> :sswitch_12
        0x50 -> :sswitch_11
        0x55 -> :sswitch_10
        0x92 -> :sswitch_f
        0x116 -> :sswitch_1b
        0x130 -> :sswitch_e
        0x270 -> :sswitch_d
        0x272 -> :sswitch_c
        0x402 -> :sswitch_b
        0x945 -> :sswitch_a
        0x4143 -> :sswitch_1b
        0x566f -> :sswitch_9
        0x676f -> :sswitch_8
        0x6770 -> :sswitch_8
        0x6771 -> :sswitch_8
        0x706d -> :sswitch_1b
        0x7a21 -> :sswitch_1c
        0x7a22 -> :sswitch_1c
        0xa100 -> :sswitch_13
        0xa106 -> :sswitch_1b
        0xa109 -> :sswitch_7
        0xa1ac -> :sswitch_6
        0xafe0 -> :sswitch_5
        0xd570 -> :sswitch_4
        0xd5d0 -> :sswitch_3
        0xf1ac -> :sswitch_2
        0xfac0 -> :sswitch_1
        0xfac1 -> :sswitch_0
    .end sparse-switch

    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    :pswitch_data_0
    .packed-switch 0x160
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    :pswitch_data_1
    .packed-switch 0x674f
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eq v2, v3, :cond_2

    .line 18
    .line 19
    return v1

    .line 20
    :cond_2
    check-cast p1, Lcom/hiby/music/sdk/MediaInfo;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 23
    .line 24
    if-nez v2, :cond_3

    .line 25
    .line 26
    iget-object v2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v2, :cond_4

    .line 29
    .line 30
    return v1

    .line 31
    :cond_3
    iget-object v3, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_4

    .line 38
    .line 39
    return v1

    .line 40
    :cond_4
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v2, :cond_5

    .line 43
    .line 44
    iget-object v2, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v2, :cond_6

    .line 47
    .line 48
    return v1

    .line 49
    :cond_5
    iget-object v3, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_6

    .line 56
    .line 57
    return v1

    .line 58
    :cond_6
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 59
    .line 60
    iget p1, p1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 61
    .line 62
    if-eq v2, p1, :cond_7

    .line 63
    .line 64
    return v1

    .line 65
    :cond_7
    return v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    add-int/2addr v0, v2

    .line 15
    mul-int/lit8 v0, v0, 0x1f

    .line 16
    .line 17
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 18
    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    :goto_1
    add-int/2addr v0, v1

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 28
    .line 29
    iget v1, p0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 30
    .line 31
    ushr-int/lit8 v2, v1, 0x20

    .line 32
    .line 33
    xor-int/2addr v1, v2

    .line 34
    add-int/2addr v0, v1

    .line 35
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MediaInfo{name=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", startLocationMilli="

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ", length="

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v2, ", size="

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-wide v2, p0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 47
    .line 48
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, ", comment=\'"

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, ", album=\'"

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, ", artist=\'"

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v2, ", style=\'"

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v2, ", year=\'"

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v2, ", bitRate="

    .line 117
    .line 118
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget-wide v2, p0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 122
    .line 123
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v2, ", sampleRate="

    .line 127
    .line 128
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    iget-wide v2, p0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 132
    .line 133
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v2, ", sampleSize="

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 142
    .line 143
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v2, ", channel="

    .line 147
    .line 148
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 152
    .line 153
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v2, ", quality="

    .line 157
    .line 158
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 162
    .line 163
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v2, ", path=\'"

    .line 167
    .line 168
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string v2, ", codecInfo=\'"

    .line 180
    .line 181
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v2, ", trackNo="

    .line 193
    .line 194
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 198
    .line 199
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    const-string v2, ", diskNo="

    .line 203
    .line 204
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 208
    .line 209
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string v2, ", flags="

    .line 213
    .line 214
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->flags:I

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v2, ", index="

    .line 223
    .line 224
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 228
    .line 229
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string v2, ", audiotype="

    .line 233
    .line 234
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 238
    .line 239
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    const-string v2, ", cuename=\'"

    .line 243
    .line 244
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    const-string v2, ", saFormat="

    .line 256
    .line 257
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 261
    .line 262
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    const-string v2, ", isMmqEncoding="

    .line 266
    .line 267
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    iget v2, p0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 271
    .line 272
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    const-string v2, ", albumArtist=\'"

    .line 276
    .line 277
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 281
    .line 282
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    const/16 v1, 0x7d

    .line 289
    .line 290
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    return-object v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-wide v0, p0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 49
    .line 50
    .line 51
    iget-wide v0, p0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 54
    .line 55
    .line 56
    iget v0, p0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 59
    .line 60
    .line 61
    iget v0, p0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 77
    .line 78
    .line 79
    iget p2, p0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 82
    .line 83
    .line 84
    iget p2, p0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 87
    .line 88
    .line 89
    iget p2, p0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 92
    .line 93
    .line 94
    iget p2, p0, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 97
    .line 98
    .line 99
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget p2, p0, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 107
    .line 108
    .line 109
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iget p2, p0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 115
    .line 116
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 117
    .line 118
    .line 119
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    return-void
.end method
