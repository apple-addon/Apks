.class public final Lcom/google/android/exoplayer2/Format;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/exoplayer2/Format;",
            ">;"
        }
    .end annotation
.end field

.field public static final NO_VALUE:I = -0x1

.field public static final OFFSET_SAMPLE_RELATIVE:J = 0x7fffffffffffffffL

.field public static final UNSET_LOUDNESS:F = NaNf


# instance fields
.field public final accessibilityChannel:I

.field public bitDepth:I

.field public final bitrate:I

.field public final channelCount:I

.field public final codecs:Ljava/lang/String;

.field public final colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

.field public final containerMimeType:Ljava/lang/String;

.field public final drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

.field public final encoderDelay:I

.field public final encoderPadding:I

.field public final exoMediaCryptoType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lcom/google/android/exoplayer2/drm/ExoMediaCrypto;",
            ">;"
        }
    .end annotation
.end field

.field public final frameRate:F

.field private hashCode:I

.field public final height:I

.field public final iTunesEncryptionScheme:Z

.field public final id:Ljava/lang/String;

.field public final initializationData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation
.end field

.field public final label:Ljava/lang/String;

.field public final language:Ljava/lang/String;

.field public final loudness:F

.field public final maxInputSize:I

.field public final metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

.field public final pcmEncoding:I

.field public final pixelWidthHeightRatio:F

.field public final projectionData:[B

.field public final roleFlags:I

.field public final rotationDegrees:I

.field public final sampleMimeType:Ljava/lang/String;

.field public final sampleRate:I

.field public final selectionFlags:I

.field public final stereoMode:I

.field public final subsampleOffsetUs:J

.field public final width:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/Format$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/exoplayer2/Format$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/exoplayer2/Format;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 4

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 36
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 37
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 38
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 39
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 40
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 41
    const-class v0, Lcom/google/android/exoplayer2/metadata/Metadata;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/google/android/exoplayer2/metadata/Metadata;

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 42
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 43
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 44
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 45
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 46
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 47
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    invoke-virtual {p1}, Landroid/os/Parcel;->createByteArray()[B

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 48
    :cond_0
    const-class v0, Lcom/google/android/exoplayer2/drm/DrmInitData;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/google/android/exoplayer2/drm/DrmInitData;

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 50
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 51
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 52
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 53
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 54
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 55
    invoke-static {p1}, Lcom/google/android/exoplayer2/util/Util;->readBoolean(Landroid/os/Parcel;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 56
    invoke-virtual {p1}, Landroid/os/Parcel;->createByteArray()[B

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 57
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 58
    const-class v0, Lcom/google/android/exoplayer2/video/ColorInfo;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/google/android/exoplayer2/video/ColorInfo;

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 59
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 60
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 61
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 62
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 63
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 64
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 65
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 66
    iput-object v1, p0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 67
    invoke-static {p1}, Lcom/google/android/exoplayer2/util/Util;->readBoolean(Landroid/os/Parcel;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 68
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 69
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    move-result p1

    iput p1, p0, Lcom/google/android/exoplayer2/Format;->loudness:F

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "III",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/metadata/Metadata;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "[B>;",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            "JIIFIF[BI",
            "Lcom/google/android/exoplayer2/video/ColorInfo;",
            "IIIII",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/Class<",
            "+",
            "Lcom/google/android/exoplayer2/drm/ExoMediaCrypto;",
            ">;ZIF)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 4
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 5
    iput p4, p0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 6
    iput p5, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 7
    iput-object p6, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 9
    iput-object p8, p0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 10
    iput-object p9, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 11
    iput p10, p0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    if-nez p11, :cond_0

    .line 12
    sget-object p11, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    :cond_0
    iput-object p11, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 13
    iput-object p12, p0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 14
    iput-wide p13, p0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 15
    iput p15, p0, Lcom/google/android/exoplayer2/Format;->width:I

    move/from16 p1, p16

    .line 16
    iput p1, p0, Lcom/google/android/exoplayer2/Format;->height:I

    move/from16 p1, p17

    .line 17
    iput p1, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    const/4 p1, 0x0

    const/4 p2, -0x1

    move/from16 p3, p18

    if-ne p3, p2, :cond_1

    move p3, p1

    .line 18
    :cond_1
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    const/high16 p3, -0x40800000    # -1.0f

    cmpl-float p3, p19, p3

    if-nez p3, :cond_2

    const/high16 p3, 0x3f800000    # 1.0f

    goto :goto_0

    :cond_2
    move/from16 p3, p19

    .line 19
    :goto_0
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    move-object/from16 p3, p20

    .line 20
    iput-object p3, p0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    move/from16 p3, p21

    .line 21
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    move-object/from16 p3, p22

    .line 22
    iput-object p3, p0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    move/from16 p3, p23

    .line 23
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    move/from16 p3, p24

    .line 24
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    move/from16 p3, p25

    .line 25
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    move/from16 p3, p26

    if-ne p3, p2, :cond_3

    move p3, p1

    .line 26
    :cond_3
    iput p3, p0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    move/from16 p3, p27

    if-ne p3, p2, :cond_4

    goto :goto_1

    :cond_4
    move p1, p3

    .line 27
    :goto_1
    iput p1, p0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 28
    invoke-static/range {p28 .. p28}, Lcom/google/android/exoplayer2/util/Util;->normalizeLanguageCode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    move/from16 p1, p29

    .line 29
    iput p1, p0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    move-object/from16 p1, p30

    .line 30
    iput-object p1, p0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    move/from16 p1, p31

    .line 31
    iput-boolean p1, p0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    move/from16 p1, p32

    .line 32
    iput p1, p0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    move/from16 p1, p33

    .line 33
    iput p1, p0, Lcom/google/android/exoplayer2/Format;->loudness:F

    return-void
.end method

.method public static createAudioContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;ILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "III",
            "Ljava/util/List<",
            "[B>;I",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v5, 0x0

    const/4 v11, 0x0

    const/4 v1, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move-object/from16 v9, p7

    move/from16 v10, p8

    move-object/from16 v12, p9

    .line 1
    invoke-static/range {v0 .. v12}, Lcom/google/android/exoplayer2/Format;->createAudioContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIILjava/util/List;IILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createAudioContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIILjava/util/List;IILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/metadata/Metadata;",
            "III",
            "Ljava/util/List<",
            "[B>;II",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v10, -0x1

    const/4 v12, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/4 v15, -0x1

    const/16 v16, -0x1

    const/high16 v17, -0x40800000    # -1.0f

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v5, p6

    move/from16 v23, p7

    move/from16 v24, p8

    move-object/from16 v11, p9

    move/from16 v3, p10

    move/from16 v4, p11

    move-object/from16 v28, p12

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createAudioSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIIILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;ILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIIIIII",
            "Ljava/util/List<",
            "[B>;",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            "I",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/metadata/Metadata;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v8, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/4 v15, -0x1

    const/16 v16, -0x1

    const/high16 v17, -0x40800000    # -1.0f

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-object/from16 v6, p2

    move/from16 v5, p3

    move/from16 v10, p4

    move/from16 v23, p5

    move/from16 v24, p6

    move/from16 v25, p7

    move/from16 v26, p8

    move/from16 v27, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v3, p12

    move-object/from16 v28, p13

    move-object/from16 v7, p14

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createAudioSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;ILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIIII",
            "Ljava/util/List<",
            "[B>;",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            "I",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    const/4 v9, -0x1

    const/4 v14, 0x0

    const/4 v8, -0x1

    move-object v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move/from16 v12, p10

    move-object/from16 v13, p11

    .line 2
    invoke-static/range {v0 .. v14}, Lcom/google/android/exoplayer2/Format;->createAudioSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIIILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;ILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createAudioSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;ILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIII",
            "Ljava/util/List<",
            "[B>;",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            "I",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    const/4 v7, -0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    .line 1
    invoke-static/range {v0 .. v11}, Lcom/google/android/exoplayer2/Format;->createAudioSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;ILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 9
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v1, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    move v6, p5

    move-object v8, p6

    .line 1
    invoke-static/range {v0 .. v8}, Lcom/google/android/exoplayer2/Format;->createContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 2
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v7, 0x0

    const/4 v10, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/4 v15, -0x1

    const/16 v16, -0x1

    const/high16 v17, -0x40800000    # -1.0f

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v6, p4

    move/from16 v5, p5

    move/from16 v3, p6

    move/from16 v4, p7

    move-object/from16 v28, p8

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createImageSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Ljava/util/List<",
            "[B>;",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    .line 2
    .line 3
    const/16 v32, 0x0

    .line 4
    .line 5
    const/high16 v33, 0x7fc00000    # Float.NaN

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v10, -0x1

    .line 12
    const-wide v13, 0x7fffffffffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    const/4 v15, -0x1

    .line 18
    const/16 v16, -0x1

    .line 19
    .line 20
    const/high16 v17, -0x40800000    # -1.0f

    .line 21
    .line 22
    const/16 v18, -0x1

    .line 23
    .line 24
    const/high16 v19, -0x40800000    # -1.0f

    .line 25
    .line 26
    const/16 v20, 0x0

    .line 27
    .line 28
    const/16 v21, -0x1

    .line 29
    .line 30
    const/16 v22, 0x0

    .line 31
    .line 32
    const/16 v23, -0x1

    .line 33
    .line 34
    const/16 v24, -0x1

    .line 35
    .line 36
    const/16 v25, -0x1

    .line 37
    .line 38
    const/16 v26, -0x1

    .line 39
    .line 40
    const/16 v27, -0x1

    .line 41
    .line 42
    const/16 v29, -0x1

    .line 43
    .line 44
    const/16 v30, 0x0

    .line 45
    .line 46
    const/16 v31, 0x0

    .line 47
    .line 48
    move-object/from16 v1, p0

    .line 49
    .line 50
    move-object/from16 v9, p1

    .line 51
    .line 52
    move-object/from16 v6, p2

    .line 53
    .line 54
    move/from16 v5, p3

    .line 55
    .line 56
    move/from16 v3, p4

    .line 57
    .line 58
    move-object/from16 v11, p5

    .line 59
    .line 60
    move-object/from16 v28, p6

    .line 61
    .line 62
    move-object/from16 v12, p7

    .line 63
    .line 64
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 65
    .line 66
    .line 67
    return-object v0
.end method

.method public static createSampleFormat(Ljava/lang/String;Ljava/lang/String;J)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v15, -0x1

    const/16 v16, -0x1

    const/high16 v17, -0x40800000    # -1.0f

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v28, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-wide/from16 v13, p2

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 2
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, -0x1

    const/4 v11, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/4 v15, -0x1

    const/16 v16, -0x1

    const/high16 v17, -0x40800000    # -1.0f

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v28, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-object/from16 v6, p2

    move/from16 v5, p3

    move-object/from16 v12, p4

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createTextContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 10

    const/4 v9, -0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    .line 1
    invoke-static/range {v0 .. v9}, Lcom/google/android/exoplayer2/Format;->createTextContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;I)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createTextContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;I)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 2
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v7, 0x0

    const/4 v10, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/4 v15, -0x1

    const/16 v16, -0x1

    const/high16 v17, -0x40800000    # -1.0f

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v6, p4

    move/from16 v5, p5

    move/from16 v3, p6

    move/from16 v4, p7

    move-object/from16 v28, p8

    move/from16 v29, p9

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, p2, p3, v0}, Lcom/google/android/exoplayer2/Format;->createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 11

    const-wide v8, 0x7fffffffffffffffL

    .line 2
    sget-object v10, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const/4 v2, 0x0

    const/4 v3, -0x1

    const/4 v6, -0x1

    move-object v0, p0

    move-object v1, p1

    move v4, p2

    move-object v5, p3

    move-object v7, p4

    .line 3
    invoke-static/range {v0 .. v10}, Lcom/google/android/exoplayer2/Format;->createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;JLjava/util/List;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 11

    const-wide v8, 0x7fffffffffffffffL

    .line 4
    sget-object v10, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move-object/from16 v7, p7

    .line 5
    invoke-static/range {v0 .. v10}, Lcom/google/android/exoplayer2/Format;->createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;JLjava/util/List;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;JLjava/util/List;)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Ljava/lang/String;",
            "I",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            "J",
            "Ljava/util/List<",
            "[B>;)",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 8
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, -0x1

    const/4 v15, -0x1

    const/16 v16, -0x1

    const/high16 v17, -0x40800000    # -1.0f

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-object/from16 v6, p2

    move/from16 v5, p3

    move/from16 v3, p4

    move-object/from16 v28, p5

    move/from16 v29, p6

    move-object/from16 v12, p7

    move-wide/from16 v13, p8

    move-object/from16 v11, p10

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/google/android/exoplayer2/drm/DrmInitData;J)Lcom/google/android/exoplayer2/Format;
    .locals 11

    const/4 v6, -0x1

    .line 6
    sget-object v10, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object/from16 v5, p5

    move-object/from16 v7, p6

    move-wide/from16 v8, p7

    .line 7
    invoke-static/range {v0 .. v10}, Lcom/google/android/exoplayer2/Format;->createTextSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/google/android/exoplayer2/drm/DrmInitData;JLjava/util/List;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createVideoContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIFLjava/util/List;I)Lcom/google/android/exoplayer2/Format;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIIF",
            "Ljava/util/List<",
            "[B>;I)",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v5, 0x0

    const/4 v12, 0x0

    const/4 v1, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-object/from16 v10, p8

    move/from16 v11, p9

    .line 1
    invoke-static/range {v0 .. v12}, Lcom/google/android/exoplayer2/Format;->createVideoContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIFLjava/util/List;II)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createVideoContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIFIILjava/util/List;II)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/metadata/Metadata;",
            "IIIFII",
            "Ljava/util/List<",
            "[B>;II)",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v10, -0x1

    const/4 v12, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v28, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v5, p6

    move/from16 v15, p7

    move/from16 v16, p8

    move/from16 v17, p9

    move/from16 v24, p10

    move/from16 v23, p11

    move-object/from16 v11, p12

    move/from16 v3, p13

    move/from16 v4, p14

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createVideoContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIFILjava/util/List;II)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/metadata/Metadata;",
            "IIIFI",
            "Ljava/util/List<",
            "[B>;II)",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v10, -0x1

    const/4 v12, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v28, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v5, p6

    move/from16 v15, p7

    move/from16 v16, p8

    move/from16 v17, p9

    move/from16 v24, p10

    move-object/from16 v11, p11

    move/from16 v3, p12

    move/from16 v4, p13

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createVideoContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIFLjava/util/List;II)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/metadata/Metadata;",
            "IIIF",
            "Ljava/util/List<",
            "[B>;II)",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 4
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v10, -0x1

    const/4 v12, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/16 v18, -0x1

    const/high16 v19, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const/16 v21, -0x1

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v28, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v5, p6

    move/from16 v15, p7

    move/from16 v16, p8

    move/from16 v17, p9

    move-object/from16 v11, p10

    move/from16 v3, p11

    move/from16 v4, p12

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createVideoSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFLjava/util/List;IFLcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIIIF",
            "Ljava/util/List<",
            "[B>;IF",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    const/4 v12, -0x1

    const/4 v13, 0x0

    const/4 v11, 0x0

    move-object v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    move/from16 v9, p9

    move/from16 v10, p10

    move-object/from16 v14, p11

    .line 2
    invoke-static/range {v0 .. v14}, Lcom/google/android/exoplayer2/Format;->createVideoSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFLjava/util/List;IF[BILcom/google/android/exoplayer2/video/ColorInfo;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static createVideoSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFLjava/util/List;IF[BILcom/google/android/exoplayer2/video/ColorInfo;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIIIF",
            "Ljava/util/List<",
            "[B>;IF[BI",
            "Lcom/google/android/exoplayer2/video/ColorInfo;",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/google/android/exoplayer2/Format;

    const/16 v32, 0x0

    const/high16 v33, 0x7fc00000    # Float.NaN

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide v13, 0x7fffffffffffffffL

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v28, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-object/from16 v6, p2

    move/from16 v5, p3

    move/from16 v10, p4

    move/from16 v15, p5

    move/from16 v16, p6

    move/from16 v17, p7

    move-object/from16 v11, p8

    move/from16 v18, p9

    move/from16 v19, p10

    move-object/from16 v20, p11

    move/from16 v21, p12

    move-object/from16 v22, p13

    move-object/from16 v12, p14

    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    return-object v0
.end method

.method public static createVideoSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFLjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIIIF",
            "Ljava/util/List<",
            "[B>;",
            "Lcom/google/android/exoplayer2/drm/DrmInitData;",
            ")",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    const/4 v9, -0x1

    const/high16 v10, -0x40800000    # -1.0f

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v11, p9

    .line 1
    invoke-static/range {v0 .. v11}, Lcom/google/android/exoplayer2/Format;->createVideoSampleFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFLjava/util/List;IFLcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;

    move-result-object p0

    return-object p0
.end method

.method public static toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "null"

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "id="

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ", mimeType="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 29
    .line 30
    const/4 v2, -0x1

    .line 31
    if-eq v1, v2, :cond_1

    .line 32
    .line 33
    const-string v1, ", bitrate="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    const-string v1, ", codecs="

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    :cond_2
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 58
    .line 59
    if-eq v1, v2, :cond_3

    .line 60
    .line 61
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 62
    .line 63
    if-eq v1, v2, :cond_3

    .line 64
    .line 65
    const-string v1, ", res="

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v1, "x"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    :cond_3
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 86
    .line 87
    const/high16 v3, -0x40800000    # -1.0f

    .line 88
    .line 89
    cmpl-float v1, v1, v3

    .line 90
    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    const-string v1, ", fps="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    :cond_4
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 104
    .line 105
    if-eq v1, v2, :cond_5

    .line 106
    .line 107
    const-string v1, ", channels="

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    :cond_5
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 118
    .line 119
    if-eq v1, v2, :cond_6

    .line 120
    .line 121
    const-string v1, ", sample_rate="

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    :cond_6
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v1, :cond_7

    .line 134
    .line 135
    const-string v1, ", language="

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    :cond_7
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v1, :cond_8

    .line 148
    .line 149
    const-string v1, ", label="

    .line 150
    .line 151
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget-object p0, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    return-object p0
.end method


# virtual methods
.method public copyWithAdjustments(Lcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 4
    .line 5
    move-object/from16 v14, p1

    .line 6
    .line 7
    if-ne v14, v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 10
    .line 11
    move-object/from16 v9, p2

    .line 12
    .line 13
    if-ne v9, v1, :cond_1

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    move-object/from16 v9, p2

    .line 17
    .line 18
    :cond_1
    new-instance v2, Lcom/google/android/exoplayer2/Format;

    .line 19
    .line 20
    iget-object v3, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v4, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 23
    .line 24
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 25
    .line 26
    iget v6, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 27
    .line 28
    iget v7, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 29
    .line 30
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v10, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 35
    .line 36
    iget v12, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 37
    .line 38
    iget-object v13, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 39
    .line 40
    move-object v15, v2

    .line 41
    iget-wide v1, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 42
    .line 43
    move-wide/from16 v16, v1

    .line 44
    .line 45
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 46
    .line 47
    iget v2, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 48
    .line 49
    move/from16 v18, v1

    .line 50
    .line 51
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 52
    .line 53
    move/from16 v19, v1

    .line 54
    .line 55
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 56
    .line 57
    move/from16 v20, v1

    .line 58
    .line 59
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 60
    .line 61
    move/from16 v21, v1

    .line 62
    .line 63
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 64
    .line 65
    move-object/from16 v22, v1

    .line 66
    .line 67
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 68
    .line 69
    move/from16 v23, v1

    .line 70
    .line 71
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 72
    .line 73
    move-object/from16 v24, v1

    .line 74
    .line 75
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 76
    .line 77
    move/from16 v25, v1

    .line 78
    .line 79
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 80
    .line 81
    move/from16 v26, v1

    .line 82
    .line 83
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 84
    .line 85
    move/from16 v27, v1

    .line 86
    .line 87
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 88
    .line 89
    move/from16 v28, v1

    .line 90
    .line 91
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 92
    .line 93
    move/from16 v29, v1

    .line 94
    .line 95
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 96
    .line 97
    move-object/from16 v30, v1

    .line 98
    .line 99
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 100
    .line 101
    move/from16 v31, v1

    .line 102
    .line 103
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 104
    .line 105
    move-object/from16 v32, v1

    .line 106
    .line 107
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 108
    .line 109
    move/from16 v33, v1

    .line 110
    .line 111
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 112
    .line 113
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 114
    .line 115
    move/from16 v34, v18

    .line 116
    .line 117
    move/from16 v18, v2

    .line 118
    .line 119
    move-object v2, v15

    .line 120
    move-wide/from16 v15, v16

    .line 121
    .line 122
    move/from16 v17, v34

    .line 123
    .line 124
    move/from16 v35, v0

    .line 125
    .line 126
    move/from16 v34, v1

    .line 127
    .line 128
    invoke-direct/range {v2 .. v35}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 129
    .line 130
    .line 131
    move-object v15, v2

    .line 132
    return-object v15
.end method

.method public copyWithBitrate(I)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 20
    .line 21
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 24
    .line 25
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 26
    .line 27
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 28
    .line 29
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 30
    .line 31
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 32
    .line 33
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 34
    .line 35
    move-object/from16 v16, v1

    .line 36
    .line 37
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 38
    .line 39
    move/from16 v17, v1

    .line 40
    .line 41
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 42
    .line 43
    move/from16 v18, v1

    .line 44
    .line 45
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 46
    .line 47
    move/from16 v19, v1

    .line 48
    .line 49
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 50
    .line 51
    move/from16 v20, v1

    .line 52
    .line 53
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 54
    .line 55
    move-object/from16 v21, v1

    .line 56
    .line 57
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 58
    .line 59
    move/from16 v22, v1

    .line 60
    .line 61
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 62
    .line 63
    move-object/from16 v23, v1

    .line 64
    .line 65
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 66
    .line 67
    move/from16 v24, v1

    .line 68
    .line 69
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 70
    .line 71
    move/from16 v25, v1

    .line 72
    .line 73
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 74
    .line 75
    move/from16 v26, v1

    .line 76
    .line 77
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 78
    .line 79
    move/from16 v27, v1

    .line 80
    .line 81
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 82
    .line 83
    move/from16 v28, v1

    .line 84
    .line 85
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 86
    .line 87
    move-object/from16 v29, v1

    .line 88
    .line 89
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 90
    .line 91
    move/from16 v30, v1

    .line 92
    .line 93
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 94
    .line 95
    move-object/from16 v31, v1

    .line 96
    .line 97
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 98
    .line 99
    move/from16 v32, v1

    .line 100
    .line 101
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 102
    .line 103
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 104
    .line 105
    move/from16 v33, v32

    .line 106
    .line 107
    move/from16 v32, v1

    .line 108
    .line 109
    move-object/from16 v1, v16

    .line 110
    .line 111
    move/from16 v16, v17

    .line 112
    .line 113
    move/from16 v17, v18

    .line 114
    .line 115
    move/from16 v18, v19

    .line 116
    .line 117
    move/from16 v19, v20

    .line 118
    .line 119
    move-object/from16 v20, v21

    .line 120
    .line 121
    move/from16 v21, v22

    .line 122
    .line 123
    move-object/from16 v22, v23

    .line 124
    .line 125
    move/from16 v23, v24

    .line 126
    .line 127
    move/from16 v24, v25

    .line 128
    .line 129
    move/from16 v25, v26

    .line 130
    .line 131
    move/from16 v26, v27

    .line 132
    .line 133
    move/from16 v27, v28

    .line 134
    .line 135
    move-object/from16 v28, v29

    .line 136
    .line 137
    move/from16 v29, v30

    .line 138
    .line 139
    move-object/from16 v30, v31

    .line 140
    .line 141
    move/from16 v31, v33

    .line 142
    .line 143
    move/from16 v33, v0

    .line 144
    .line 145
    move-object v0, v5

    .line 146
    move/from16 v5, p1

    .line 147
    .line 148
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 149
    .line 150
    .line 151
    return-object v0
.end method

.method public copyWithChannelCount(I)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 63
    .line 64
    move/from16 v21, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 67
    .line 68
    move-object/from16 v22, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 71
    .line 72
    move/from16 v23, v1

    .line 73
    .line 74
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 75
    .line 76
    move-object/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 91
    .line 92
    move/from16 v28, v1

    .line 93
    .line 94
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 95
    .line 96
    move-object/from16 v29, v1

    .line 97
    .line 98
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 99
    .line 100
    move/from16 v30, v1

    .line 101
    .line 102
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 103
    .line 104
    move-object/from16 v31, v1

    .line 105
    .line 106
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 107
    .line 108
    move/from16 v32, v1

    .line 109
    .line 110
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 111
    .line 112
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 113
    .line 114
    move/from16 v33, v0

    .line 115
    .line 116
    move-object/from16 v0, v16

    .line 117
    .line 118
    move/from16 v16, v18

    .line 119
    .line 120
    move/from16 v18, v20

    .line 121
    .line 122
    move-object/from16 v20, v22

    .line 123
    .line 124
    move-object/from16 v22, v24

    .line 125
    .line 126
    move/from16 v24, v25

    .line 127
    .line 128
    move/from16 v25, v26

    .line 129
    .line 130
    move/from16 v26, v27

    .line 131
    .line 132
    move/from16 v27, v28

    .line 133
    .line 134
    move-object/from16 v28, v29

    .line 135
    .line 136
    move/from16 v29, v30

    .line 137
    .line 138
    move-object/from16 v30, v31

    .line 139
    .line 140
    move/from16 v31, v32

    .line 141
    .line 142
    move/from16 v32, v1

    .line 143
    .line 144
    move-object/from16 v1, v17

    .line 145
    .line 146
    move/from16 v17, v19

    .line 147
    .line 148
    move/from16 v19, v21

    .line 149
    .line 150
    move/from16 v21, v23

    .line 151
    .line 152
    move/from16 v23, p1

    .line 153
    .line 154
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 155
    .line 156
    .line 157
    return-object v0
.end method

.method public copyWithContainerInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIIILjava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lcom/google/android/exoplayer2/metadata/Metadata;->copyWithAppendedEntriesFrom(Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    move-object v9, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v9, v2

    .line 16
    :goto_0
    new-instance v2, Lcom/google/android/exoplayer2/Format;

    .line 17
    .line 18
    iget v6, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 19
    .line 20
    iget-object v10, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 21
    .line 22
    iget v12, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 23
    .line 24
    iget-object v13, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 25
    .line 26
    iget-object v14, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 27
    .line 28
    iget-wide v3, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 29
    .line 30
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 31
    .line 32
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 33
    .line 34
    iget v7, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 35
    .line 36
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 37
    .line 38
    iget v11, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 39
    .line 40
    iget-object v15, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 41
    .line 42
    move/from16 v19, v1

    .line 43
    .line 44
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 45
    .line 46
    move/from16 v26, v1

    .line 47
    .line 48
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 49
    .line 50
    move/from16 v27, v1

    .line 51
    .line 52
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 53
    .line 54
    move/from16 v28, v1

    .line 55
    .line 56
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 57
    .line 58
    move/from16 v29, v1

    .line 59
    .line 60
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 61
    .line 62
    move/from16 v31, v1

    .line 63
    .line 64
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 65
    .line 66
    move-object/from16 v32, v1

    .line 67
    .line 68
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 69
    .line 70
    move/from16 v33, v1

    .line 71
    .line 72
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 73
    .line 74
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 75
    .line 76
    move/from16 v17, p7

    .line 77
    .line 78
    move/from16 v18, p8

    .line 79
    .line 80
    move/from16 v25, p9

    .line 81
    .line 82
    move-object/from16 v30, p11

    .line 83
    .line 84
    move/from16 v35, v0

    .line 85
    .line 86
    move/from16 v34, v1

    .line 87
    .line 88
    move/from16 v20, v5

    .line 89
    .line 90
    move/from16 v21, v7

    .line 91
    .line 92
    move-object/from16 v22, v8

    .line 93
    .line 94
    move/from16 v23, v11

    .line 95
    .line 96
    move-object/from16 v24, v15

    .line 97
    .line 98
    move-object/from16 v11, p3

    .line 99
    .line 100
    move-object/from16 v8, p4

    .line 101
    .line 102
    move/from16 v7, p6

    .line 103
    .line 104
    move/from16 v5, p10

    .line 105
    .line 106
    move-wide v15, v3

    .line 107
    move-object/from16 v3, p1

    .line 108
    .line 109
    move-object/from16 v4, p2

    .line 110
    .line 111
    invoke-direct/range {v2 .. v35}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 112
    .line 113
    .line 114
    return-object v2
.end method

.method public copyWithDrmInitData(Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/Format;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/exoplayer2/Format;->copyWithAdjustments(Lcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public copyWithExoMediaCryptoType(Ljava/lang/Class;)Lcom/google/android/exoplayer2/Format;
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/google/android/exoplayer2/drm/ExoMediaCrypto;",
            ">;)",
            "Lcom/google/android/exoplayer2/Format;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 63
    .line 64
    move/from16 v21, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 67
    .line 68
    move-object/from16 v22, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 71
    .line 72
    move/from16 v23, v1

    .line 73
    .line 74
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 75
    .line 76
    move-object/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 91
    .line 92
    move/from16 v28, v1

    .line 93
    .line 94
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 95
    .line 96
    move/from16 v29, v1

    .line 97
    .line 98
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 99
    .line 100
    move-object/from16 v30, v1

    .line 101
    .line 102
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 103
    .line 104
    move/from16 v31, v1

    .line 105
    .line 106
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 107
    .line 108
    move/from16 v32, v1

    .line 109
    .line 110
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 111
    .line 112
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 113
    .line 114
    move/from16 v33, v32

    .line 115
    .line 116
    move/from16 v32, v1

    .line 117
    .line 118
    move-object/from16 v1, v17

    .line 119
    .line 120
    move/from16 v17, v19

    .line 121
    .line 122
    move/from16 v19, v21

    .line 123
    .line 124
    move/from16 v21, v23

    .line 125
    .line 126
    move/from16 v23, v25

    .line 127
    .line 128
    move/from16 v25, v27

    .line 129
    .line 130
    move/from16 v27, v29

    .line 131
    .line 132
    move/from16 v29, v31

    .line 133
    .line 134
    move/from16 v31, v33

    .line 135
    .line 136
    move/from16 v33, v0

    .line 137
    .line 138
    move-object/from16 v0, v16

    .line 139
    .line 140
    move/from16 v16, v18

    .line 141
    .line 142
    move/from16 v18, v20

    .line 143
    .line 144
    move-object/from16 v20, v22

    .line 145
    .line 146
    move-object/from16 v22, v24

    .line 147
    .line 148
    move/from16 v24, v26

    .line 149
    .line 150
    move/from16 v26, v28

    .line 151
    .line 152
    move-object/from16 v28, v30

    .line 153
    .line 154
    move-object/from16 v30, p1

    .line 155
    .line 156
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 157
    .line 158
    .line 159
    return-object v0
.end method

.method public copyWithFrameRate(F)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 63
    .line 64
    move-object/from16 v21, v1

    .line 65
    .line 66
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 67
    .line 68
    move/from16 v22, v1

    .line 69
    .line 70
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 71
    .line 72
    move-object/from16 v23, v1

    .line 73
    .line 74
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 75
    .line 76
    move/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 91
    .line 92
    move/from16 v28, v1

    .line 93
    .line 94
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 95
    .line 96
    move-object/from16 v29, v1

    .line 97
    .line 98
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 99
    .line 100
    move/from16 v30, v1

    .line 101
    .line 102
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 103
    .line 104
    move-object/from16 v31, v1

    .line 105
    .line 106
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 107
    .line 108
    move/from16 v32, v1

    .line 109
    .line 110
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 111
    .line 112
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 113
    .line 114
    move/from16 v33, v0

    .line 115
    .line 116
    move-object/from16 v0, v16

    .line 117
    .line 118
    move/from16 v16, v18

    .line 119
    .line 120
    move/from16 v18, v19

    .line 121
    .line 122
    move/from16 v19, v20

    .line 123
    .line 124
    move-object/from16 v20, v21

    .line 125
    .line 126
    move/from16 v21, v22

    .line 127
    .line 128
    move-object/from16 v22, v23

    .line 129
    .line 130
    move/from16 v23, v24

    .line 131
    .line 132
    move/from16 v24, v25

    .line 133
    .line 134
    move/from16 v25, v26

    .line 135
    .line 136
    move/from16 v26, v27

    .line 137
    .line 138
    move/from16 v27, v28

    .line 139
    .line 140
    move-object/from16 v28, v29

    .line 141
    .line 142
    move/from16 v29, v30

    .line 143
    .line 144
    move-object/from16 v30, v31

    .line 145
    .line 146
    move/from16 v31, v32

    .line 147
    .line 148
    move/from16 v32, v1

    .line 149
    .line 150
    move-object/from16 v1, v17

    .line 151
    .line 152
    move/from16 v17, p1

    .line 153
    .line 154
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 155
    .line 156
    .line 157
    return-object v0
.end method

.method public copyWithGaplessInfo(II)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 63
    .line 64
    move/from16 v21, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 67
    .line 68
    move-object/from16 v22, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 71
    .line 72
    move/from16 v23, v1

    .line 73
    .line 74
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 75
    .line 76
    move-object/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 91
    .line 92
    move-object/from16 v28, v1

    .line 93
    .line 94
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 95
    .line 96
    move/from16 v29, v1

    .line 97
    .line 98
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 99
    .line 100
    move-object/from16 v30, v1

    .line 101
    .line 102
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 103
    .line 104
    move/from16 v31, v1

    .line 105
    .line 106
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 107
    .line 108
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 109
    .line 110
    move/from16 v33, v0

    .line 111
    .line 112
    move/from16 v32, v1

    .line 113
    .line 114
    move-object/from16 v0, v16

    .line 115
    .line 116
    move-object/from16 v1, v17

    .line 117
    .line 118
    move/from16 v16, v18

    .line 119
    .line 120
    move/from16 v17, v19

    .line 121
    .line 122
    move/from16 v18, v20

    .line 123
    .line 124
    move/from16 v19, v21

    .line 125
    .line 126
    move-object/from16 v20, v22

    .line 127
    .line 128
    move/from16 v21, v23

    .line 129
    .line 130
    move-object/from16 v22, v24

    .line 131
    .line 132
    move/from16 v23, v25

    .line 133
    .line 134
    move/from16 v24, v26

    .line 135
    .line 136
    move/from16 v25, v27

    .line 137
    .line 138
    move/from16 v26, p1

    .line 139
    .line 140
    move/from16 v27, p2

    .line 141
    .line 142
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 143
    .line 144
    .line 145
    return-object v0
.end method

.method public copyWithLabel(Ljava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 9
    .line 10
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 11
    .line 12
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 13
    .line 14
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 17
    .line 18
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 21
    .line 22
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 23
    .line 24
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 25
    .line 26
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 27
    .line 28
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 29
    .line 30
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 31
    .line 32
    move-object/from16 v16, v1

    .line 33
    .line 34
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 35
    .line 36
    move/from16 v17, v1

    .line 37
    .line 38
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 39
    .line 40
    move/from16 v18, v1

    .line 41
    .line 42
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 43
    .line 44
    move/from16 v19, v1

    .line 45
    .line 46
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 47
    .line 48
    move/from16 v20, v1

    .line 49
    .line 50
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 51
    .line 52
    move-object/from16 v21, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 55
    .line 56
    move/from16 v22, v1

    .line 57
    .line 58
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 59
    .line 60
    move-object/from16 v23, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 63
    .line 64
    move/from16 v24, v1

    .line 65
    .line 66
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 67
    .line 68
    move/from16 v25, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 71
    .line 72
    move/from16 v26, v1

    .line 73
    .line 74
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 75
    .line 76
    move/from16 v27, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 79
    .line 80
    move/from16 v28, v1

    .line 81
    .line 82
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 83
    .line 84
    move-object/from16 v29, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 87
    .line 88
    move/from16 v30, v1

    .line 89
    .line 90
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 91
    .line 92
    move-object/from16 v31, v1

    .line 93
    .line 94
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 95
    .line 96
    move/from16 v32, v1

    .line 97
    .line 98
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 99
    .line 100
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 101
    .line 102
    move/from16 v33, v32

    .line 103
    .line 104
    move/from16 v32, v1

    .line 105
    .line 106
    move-object/from16 v1, v16

    .line 107
    .line 108
    move/from16 v16, v17

    .line 109
    .line 110
    move/from16 v17, v18

    .line 111
    .line 112
    move/from16 v18, v19

    .line 113
    .line 114
    move/from16 v19, v20

    .line 115
    .line 116
    move-object/from16 v20, v21

    .line 117
    .line 118
    move/from16 v21, v22

    .line 119
    .line 120
    move-object/from16 v22, v23

    .line 121
    .line 122
    move/from16 v23, v24

    .line 123
    .line 124
    move/from16 v24, v25

    .line 125
    .line 126
    move/from16 v25, v26

    .line 127
    .line 128
    move/from16 v26, v27

    .line 129
    .line 130
    move/from16 v27, v28

    .line 131
    .line 132
    move-object/from16 v28, v29

    .line 133
    .line 134
    move/from16 v29, v30

    .line 135
    .line 136
    move-object/from16 v30, v31

    .line 137
    .line 138
    move/from16 v31, v33

    .line 139
    .line 140
    move/from16 v33, v0

    .line 141
    .line 142
    move-object v0, v2

    .line 143
    move-object/from16 v2, p1

    .line 144
    .line 145
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 146
    .line 147
    .line 148
    return-object v0
.end method

.method public copyWithLoudness(F)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 63
    .line 64
    move/from16 v21, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 67
    .line 68
    move-object/from16 v22, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 71
    .line 72
    move/from16 v23, v1

    .line 73
    .line 74
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 75
    .line 76
    move-object/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 91
    .line 92
    move/from16 v28, v1

    .line 93
    .line 94
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 95
    .line 96
    move/from16 v29, v1

    .line 97
    .line 98
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 99
    .line 100
    move-object/from16 v30, v1

    .line 101
    .line 102
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 103
    .line 104
    move/from16 v31, v1

    .line 105
    .line 106
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 107
    .line 108
    move-object/from16 v32, v1

    .line 109
    .line 110
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 111
    .line 112
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 113
    .line 114
    move-object/from16 v33, v32

    .line 115
    .line 116
    move/from16 v32, v0

    .line 117
    .line 118
    move-object/from16 v0, v16

    .line 119
    .line 120
    move/from16 v16, v18

    .line 121
    .line 122
    move/from16 v18, v20

    .line 123
    .line 124
    move-object/from16 v20, v22

    .line 125
    .line 126
    move-object/from16 v22, v24

    .line 127
    .line 128
    move/from16 v24, v26

    .line 129
    .line 130
    move/from16 v26, v28

    .line 131
    .line 132
    move-object/from16 v28, v30

    .line 133
    .line 134
    move-object/from16 v30, v33

    .line 135
    .line 136
    move/from16 v33, v31

    .line 137
    .line 138
    move/from16 v31, v1

    .line 139
    .line 140
    move-object/from16 v1, v17

    .line 141
    .line 142
    move/from16 v17, v19

    .line 143
    .line 144
    move/from16 v19, v21

    .line 145
    .line 146
    move/from16 v21, v23

    .line 147
    .line 148
    move/from16 v23, v25

    .line 149
    .line 150
    move/from16 v25, v27

    .line 151
    .line 152
    move/from16 v27, v29

    .line 153
    .line 154
    move/from16 v29, v33

    .line 155
    .line 156
    move/from16 v33, p1

    .line 157
    .line 158
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 159
    .line 160
    .line 161
    return-object v0
.end method

.method public copyWithManifestFormatInfo(Lcom/google/android/exoplayer2/Format;)Lcom/google/android/exoplayer2/Format;
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v2}, Lcom/google/android/exoplayer2/util/MimeTypes;->getTrackType(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v4, v1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v3, v1, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    :goto_0
    move-object v5, v3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget-object v3, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :goto_1
    iget-object v3, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v6, 0x3

    .line 28
    const/4 v7, 0x1

    .line 29
    if-eq v2, v6, :cond_2

    .line 30
    .line 31
    if-ne v2, v7, :cond_3

    .line 32
    .line 33
    :cond_2
    iget-object v6, v1, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v6, :cond_3

    .line 36
    .line 37
    move-object/from16 v31, v6

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    move-object/from16 v31, v3

    .line 41
    .line 42
    :goto_2
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 43
    .line 44
    const/4 v6, -0x1

    .line 45
    if-ne v3, v6, :cond_4

    .line 46
    .line 47
    iget v3, v1, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 48
    .line 49
    :cond_4
    move v8, v3

    .line 50
    iget-object v3, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 51
    .line 52
    if-nez v3, :cond_5

    .line 53
    .line 54
    iget-object v6, v1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v6, v2}, Lcom/google/android/exoplayer2/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-static {v6}, Lcom/google/android/exoplayer2/util/Util;->splitCodecs(Ljava/lang/String;)[Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    array-length v9, v9

    .line 65
    if-ne v9, v7, :cond_5

    .line 66
    .line 67
    move-object v9, v6

    .line 68
    goto :goto_3

    .line 69
    :cond_5
    move-object v9, v3

    .line 70
    :goto_3
    iget-object v3, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 71
    .line 72
    if-nez v3, :cond_6

    .line 73
    .line 74
    iget-object v3, v1, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 75
    .line 76
    :goto_4
    move-object v10, v3

    .line 77
    goto :goto_5

    .line 78
    :cond_6
    iget-object v6, v1, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 79
    .line 80
    invoke-virtual {v3, v6}, Lcom/google/android/exoplayer2/metadata/Metadata;->copyWithAppendedEntriesFrom(Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    goto :goto_4

    .line 85
    :goto_5
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 86
    .line 87
    const/high16 v6, -0x40800000    # -1.0f

    .line 88
    .line 89
    cmpl-float v6, v3, v6

    .line 90
    .line 91
    if-nez v6, :cond_7

    .line 92
    .line 93
    const/4 v6, 0x2

    .line 94
    if-ne v2, v6, :cond_7

    .line 95
    .line 96
    iget v3, v1, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 97
    .line 98
    :cond_7
    move/from16 v20, v3

    .line 99
    .line 100
    iget v2, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 101
    .line 102
    iget v3, v1, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 103
    .line 104
    or-int v6, v2, v3

    .line 105
    .line 106
    iget v2, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 107
    .line 108
    iget v3, v1, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 109
    .line 110
    or-int v7, v2, v3

    .line 111
    .line 112
    iget-object v1, v1, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 113
    .line 114
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 115
    .line 116
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/drm/DrmInitData;->createSessionCreationData(Lcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/drm/DrmInitData;)Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 117
    .line 118
    .line 119
    move-result-object v15

    .line 120
    new-instance v3, Lcom/google/android/exoplayer2/Format;

    .line 121
    .line 122
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 123
    .line 124
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 125
    .line 126
    iget v13, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 127
    .line 128
    iget-object v14, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 129
    .line 130
    iget-wide v1, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 131
    .line 132
    move-wide/from16 v16, v1

    .line 133
    .line 134
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 135
    .line 136
    iget v2, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 137
    .line 138
    move/from16 v18, v1

    .line 139
    .line 140
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 141
    .line 142
    move/from16 v21, v1

    .line 143
    .line 144
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 145
    .line 146
    move/from16 v22, v1

    .line 147
    .line 148
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 149
    .line 150
    move-object/from16 v23, v1

    .line 151
    .line 152
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 153
    .line 154
    move/from16 v24, v1

    .line 155
    .line 156
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 157
    .line 158
    move-object/from16 v25, v1

    .line 159
    .line 160
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 161
    .line 162
    move/from16 v26, v1

    .line 163
    .line 164
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 165
    .line 166
    move/from16 v27, v1

    .line 167
    .line 168
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 169
    .line 170
    move/from16 v28, v1

    .line 171
    .line 172
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 173
    .line 174
    move/from16 v29, v1

    .line 175
    .line 176
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 177
    .line 178
    move/from16 v30, v1

    .line 179
    .line 180
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 181
    .line 182
    move/from16 v32, v1

    .line 183
    .line 184
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 185
    .line 186
    move-object/from16 v33, v1

    .line 187
    .line 188
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 189
    .line 190
    move/from16 v34, v1

    .line 191
    .line 192
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 193
    .line 194
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 195
    .line 196
    move/from16 v36, v0

    .line 197
    .line 198
    move/from16 v35, v1

    .line 199
    .line 200
    move/from16 v19, v2

    .line 201
    .line 202
    invoke-direct/range {v3 .. v36}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 203
    .line 204
    .line 205
    return-object v3
.end method

.method public copyWithMaxInputSize(I)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 33
    .line 34
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 35
    .line 36
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 37
    .line 38
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 39
    .line 40
    move-object/from16 v16, v1

    .line 41
    .line 42
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 43
    .line 44
    move/from16 v17, v1

    .line 45
    .line 46
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 47
    .line 48
    move/from16 v18, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 51
    .line 52
    move/from16 v19, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 55
    .line 56
    move/from16 v20, v1

    .line 57
    .line 58
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 59
    .line 60
    move-object/from16 v21, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 63
    .line 64
    move/from16 v22, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 67
    .line 68
    move-object/from16 v23, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 71
    .line 72
    move/from16 v24, v1

    .line 73
    .line 74
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 75
    .line 76
    move/from16 v25, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 79
    .line 80
    move/from16 v26, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 83
    .line 84
    move/from16 v27, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 87
    .line 88
    move/from16 v28, v1

    .line 89
    .line 90
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 91
    .line 92
    move-object/from16 v29, v1

    .line 93
    .line 94
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 95
    .line 96
    move/from16 v30, v1

    .line 97
    .line 98
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 99
    .line 100
    move-object/from16 v31, v1

    .line 101
    .line 102
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 103
    .line 104
    move/from16 v32, v1

    .line 105
    .line 106
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 107
    .line 108
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 109
    .line 110
    move/from16 v33, v32

    .line 111
    .line 112
    move/from16 v32, v1

    .line 113
    .line 114
    move-object/from16 v1, v16

    .line 115
    .line 116
    move/from16 v16, v17

    .line 117
    .line 118
    move/from16 v17, v18

    .line 119
    .line 120
    move/from16 v18, v19

    .line 121
    .line 122
    move/from16 v19, v20

    .line 123
    .line 124
    move-object/from16 v20, v21

    .line 125
    .line 126
    move/from16 v21, v22

    .line 127
    .line 128
    move-object/from16 v22, v23

    .line 129
    .line 130
    move/from16 v23, v24

    .line 131
    .line 132
    move/from16 v24, v25

    .line 133
    .line 134
    move/from16 v25, v26

    .line 135
    .line 136
    move/from16 v26, v27

    .line 137
    .line 138
    move/from16 v27, v28

    .line 139
    .line 140
    move-object/from16 v28, v29

    .line 141
    .line 142
    move/from16 v29, v30

    .line 143
    .line 144
    move-object/from16 v30, v31

    .line 145
    .line 146
    move/from16 v31, v33

    .line 147
    .line 148
    move/from16 v33, v0

    .line 149
    .line 150
    move-object v0, v10

    .line 151
    move/from16 v10, p1

    .line 152
    .line 153
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 154
    .line 155
    .line 156
    return-object v0
.end method

.method public copyWithMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/google/android/exoplayer2/Format;->copyWithAdjustments(Lcom/google/android/exoplayer2/drm/DrmInitData;Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public copyWithMimeTypeAndCodec(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/Format;
    .locals 12

    .line 1
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 6
    .line 7
    iget v6, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 8
    .line 9
    iget v7, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 10
    .line 11
    iget v8, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 12
    .line 13
    iget v9, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 14
    .line 15
    iget v10, p0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 16
    .line 17
    iget-object v11, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 18
    .line 19
    move-object v0, p0

    .line 20
    move-object v3, p1

    .line 21
    move-object v4, p2

    .line 22
    invoke-virtual/range {v0 .. v11}, Lcom/google/android/exoplayer2/Format;->copyWithContainerInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIIILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public copyWithRoleFlags(I)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 15
    .line 16
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 19
    .line 20
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 23
    .line 24
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 25
    .line 26
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 27
    .line 28
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 29
    .line 30
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 31
    .line 32
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 33
    .line 34
    move-object/from16 v16, v1

    .line 35
    .line 36
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 37
    .line 38
    move/from16 v17, v1

    .line 39
    .line 40
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 41
    .line 42
    move/from16 v18, v1

    .line 43
    .line 44
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 45
    .line 46
    move/from16 v19, v1

    .line 47
    .line 48
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 49
    .line 50
    move/from16 v20, v1

    .line 51
    .line 52
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 53
    .line 54
    move-object/from16 v21, v1

    .line 55
    .line 56
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 57
    .line 58
    move/from16 v22, v1

    .line 59
    .line 60
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 61
    .line 62
    move-object/from16 v23, v1

    .line 63
    .line 64
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 65
    .line 66
    move/from16 v24, v1

    .line 67
    .line 68
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 69
    .line 70
    move/from16 v25, v1

    .line 71
    .line 72
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 73
    .line 74
    move/from16 v26, v1

    .line 75
    .line 76
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 77
    .line 78
    move/from16 v27, v1

    .line 79
    .line 80
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 81
    .line 82
    move/from16 v28, v1

    .line 83
    .line 84
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 85
    .line 86
    move-object/from16 v29, v1

    .line 87
    .line 88
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 89
    .line 90
    move/from16 v30, v1

    .line 91
    .line 92
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 93
    .line 94
    move-object/from16 v31, v1

    .line 95
    .line 96
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 97
    .line 98
    move/from16 v32, v1

    .line 99
    .line 100
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 101
    .line 102
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 103
    .line 104
    move/from16 v33, v32

    .line 105
    .line 106
    move/from16 v32, v1

    .line 107
    .line 108
    move-object/from16 v1, v16

    .line 109
    .line 110
    move/from16 v16, v17

    .line 111
    .line 112
    move/from16 v17, v18

    .line 113
    .line 114
    move/from16 v18, v19

    .line 115
    .line 116
    move/from16 v19, v20

    .line 117
    .line 118
    move-object/from16 v20, v21

    .line 119
    .line 120
    move/from16 v21, v22

    .line 121
    .line 122
    move-object/from16 v22, v23

    .line 123
    .line 124
    move/from16 v23, v24

    .line 125
    .line 126
    move/from16 v24, v25

    .line 127
    .line 128
    move/from16 v25, v26

    .line 129
    .line 130
    move/from16 v26, v27

    .line 131
    .line 132
    move/from16 v27, v28

    .line 133
    .line 134
    move-object/from16 v28, v29

    .line 135
    .line 136
    move/from16 v29, v30

    .line 137
    .line 138
    move-object/from16 v30, v31

    .line 139
    .line 140
    move/from16 v31, v33

    .line 141
    .line 142
    move/from16 v33, v0

    .line 143
    .line 144
    move-object v0, v4

    .line 145
    move/from16 v4, p1

    .line 146
    .line 147
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 148
    .line 149
    .line 150
    return-object v0
.end method

.method public copyWithRotationDegrees(I)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 63
    .line 64
    move-object/from16 v21, v1

    .line 65
    .line 66
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 67
    .line 68
    move/from16 v22, v1

    .line 69
    .line 70
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 71
    .line 72
    move-object/from16 v23, v1

    .line 73
    .line 74
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 75
    .line 76
    move/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 91
    .line 92
    move/from16 v28, v1

    .line 93
    .line 94
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 95
    .line 96
    move-object/from16 v29, v1

    .line 97
    .line 98
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 99
    .line 100
    move/from16 v30, v1

    .line 101
    .line 102
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 103
    .line 104
    move-object/from16 v31, v1

    .line 105
    .line 106
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 107
    .line 108
    move/from16 v32, v1

    .line 109
    .line 110
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 111
    .line 112
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 113
    .line 114
    move/from16 v33, v32

    .line 115
    .line 116
    move/from16 v32, v1

    .line 117
    .line 118
    move-object/from16 v1, v17

    .line 119
    .line 120
    move/from16 v17, v19

    .line 121
    .line 122
    move/from16 v19, v20

    .line 123
    .line 124
    move-object/from16 v20, v21

    .line 125
    .line 126
    move/from16 v21, v22

    .line 127
    .line 128
    move-object/from16 v22, v23

    .line 129
    .line 130
    move/from16 v23, v24

    .line 131
    .line 132
    move/from16 v24, v25

    .line 133
    .line 134
    move/from16 v25, v26

    .line 135
    .line 136
    move/from16 v26, v27

    .line 137
    .line 138
    move/from16 v27, v28

    .line 139
    .line 140
    move-object/from16 v28, v29

    .line 141
    .line 142
    move/from16 v29, v30

    .line 143
    .line 144
    move-object/from16 v30, v31

    .line 145
    .line 146
    move/from16 v31, v33

    .line 147
    .line 148
    move/from16 v33, v0

    .line 149
    .line 150
    move-object/from16 v0, v16

    .line 151
    .line 152
    move/from16 v16, v18

    .line 153
    .line 154
    move/from16 v18, p1

    .line 155
    .line 156
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 157
    .line 158
    .line 159
    return-object v0
.end method

.method public copyWithSampleRate(I)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 63
    .line 64
    move/from16 v21, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 67
    .line 68
    move-object/from16 v22, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 71
    .line 72
    move/from16 v23, v1

    .line 73
    .line 74
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 75
    .line 76
    move-object/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 91
    .line 92
    move/from16 v28, v1

    .line 93
    .line 94
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 95
    .line 96
    move-object/from16 v29, v1

    .line 97
    .line 98
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 99
    .line 100
    move/from16 v30, v1

    .line 101
    .line 102
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 103
    .line 104
    move-object/from16 v31, v1

    .line 105
    .line 106
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 107
    .line 108
    move/from16 v32, v1

    .line 109
    .line 110
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 111
    .line 112
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 113
    .line 114
    move/from16 v33, v32

    .line 115
    .line 116
    move/from16 v32, v1

    .line 117
    .line 118
    move-object/from16 v1, v17

    .line 119
    .line 120
    move/from16 v17, v19

    .line 121
    .line 122
    move/from16 v19, v21

    .line 123
    .line 124
    move/from16 v21, v23

    .line 125
    .line 126
    move/from16 v23, v25

    .line 127
    .line 128
    move/from16 v25, v26

    .line 129
    .line 130
    move/from16 v26, v27

    .line 131
    .line 132
    move/from16 v27, v28

    .line 133
    .line 134
    move-object/from16 v28, v29

    .line 135
    .line 136
    move/from16 v29, v30

    .line 137
    .line 138
    move-object/from16 v30, v31

    .line 139
    .line 140
    move/from16 v31, v33

    .line 141
    .line 142
    move/from16 v33, v0

    .line 143
    .line 144
    move-object/from16 v0, v16

    .line 145
    .line 146
    move/from16 v16, v18

    .line 147
    .line 148
    move/from16 v18, v20

    .line 149
    .line 150
    move-object/from16 v20, v22

    .line 151
    .line 152
    move-object/from16 v22, v24

    .line 153
    .line 154
    move/from16 v24, p1

    .line 155
    .line 156
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 157
    .line 158
    .line 159
    return-object v0
.end method

.method public copyWithSubsampleOffsetUs(J)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 42
    .line 43
    iget v14, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 44
    .line 45
    move-object/from16 v16, v1

    .line 46
    .line 47
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 48
    .line 49
    move/from16 v17, v1

    .line 50
    .line 51
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 52
    .line 53
    move/from16 v18, v1

    .line 54
    .line 55
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 56
    .line 57
    move/from16 v19, v1

    .line 58
    .line 59
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 60
    .line 61
    move-object/from16 v20, v1

    .line 62
    .line 63
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 64
    .line 65
    move/from16 v21, v1

    .line 66
    .line 67
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 68
    .line 69
    move-object/from16 v22, v1

    .line 70
    .line 71
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 72
    .line 73
    move/from16 v23, v1

    .line 74
    .line 75
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 76
    .line 77
    move/from16 v24, v1

    .line 78
    .line 79
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 80
    .line 81
    move/from16 v25, v1

    .line 82
    .line 83
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 84
    .line 85
    move/from16 v26, v1

    .line 86
    .line 87
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 88
    .line 89
    move/from16 v27, v1

    .line 90
    .line 91
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 92
    .line 93
    move-object/from16 v28, v1

    .line 94
    .line 95
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 96
    .line 97
    move/from16 v29, v1

    .line 98
    .line 99
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 100
    .line 101
    move-object/from16 v30, v1

    .line 102
    .line 103
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 104
    .line 105
    move/from16 v31, v1

    .line 106
    .line 107
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 108
    .line 109
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 110
    .line 111
    move/from16 v33, v0

    .line 112
    .line 113
    move/from16 v32, v1

    .line 114
    .line 115
    move-object v0, v13

    .line 116
    move-object/from16 v1, v16

    .line 117
    .line 118
    move/from16 v16, v14

    .line 119
    .line 120
    move-wide/from16 v13, p1

    .line 121
    .line 122
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 123
    .line 124
    .line 125
    return-object v0
.end method

.method public copyWithVideoSize(II)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v1

    .line 45
    .line 46
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 47
    .line 48
    move/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 59
    .line 60
    move-object/from16 v20, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 63
    .line 64
    move/from16 v21, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 67
    .line 68
    move-object/from16 v22, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 71
    .line 72
    move/from16 v23, v1

    .line 73
    .line 74
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 75
    .line 76
    move/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 91
    .line 92
    move-object/from16 v28, v1

    .line 93
    .line 94
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 95
    .line 96
    move/from16 v29, v1

    .line 97
    .line 98
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 99
    .line 100
    move-object/from16 v30, v1

    .line 101
    .line 102
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 103
    .line 104
    move/from16 v31, v1

    .line 105
    .line 106
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 107
    .line 108
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 109
    .line 110
    move/from16 v33, v0

    .line 111
    .line 112
    move/from16 v32, v1

    .line 113
    .line 114
    move-object v0, v15

    .line 115
    move-object/from16 v1, v16

    .line 116
    .line 117
    move/from16 v15, p1

    .line 118
    .line 119
    move/from16 v16, p2

    .line 120
    .line 121
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 122
    .line 123
    .line 124
    return-object v0
.end method

.method public copyWithiTunesEncryption(Z)Lcom/google/android/exoplayer2/Format;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget v3, v0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget v4, v0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget v5, v0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-object v9, v0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget v10, v0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-object v11, v0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-object v12, v0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 40
    .line 41
    move-object v15, v13

    .line 42
    iget-wide v13, v0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 43
    .line 44
    move-object/from16 v16, v15

    .line 45
    .line 46
    iget v15, v0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 47
    .line 48
    move-object/from16 v17, v1

    .line 49
    .line 50
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 51
    .line 52
    move/from16 v18, v1

    .line 53
    .line 54
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 55
    .line 56
    move/from16 v19, v1

    .line 57
    .line 58
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 59
    .line 60
    move/from16 v20, v1

    .line 61
    .line 62
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 63
    .line 64
    move/from16 v21, v1

    .line 65
    .line 66
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 67
    .line 68
    move-object/from16 v22, v1

    .line 69
    .line 70
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 71
    .line 72
    move/from16 v23, v1

    .line 73
    .line 74
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 75
    .line 76
    move-object/from16 v24, v1

    .line 77
    .line 78
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 79
    .line 80
    move/from16 v25, v1

    .line 81
    .line 82
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 83
    .line 84
    move/from16 v26, v1

    .line 85
    .line 86
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 87
    .line 88
    move/from16 v27, v1

    .line 89
    .line 90
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 91
    .line 92
    move/from16 v28, v1

    .line 93
    .line 94
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 95
    .line 96
    move/from16 v29, v1

    .line 97
    .line 98
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 99
    .line 100
    move-object/from16 v30, v1

    .line 101
    .line 102
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 103
    .line 104
    move/from16 v31, v1

    .line 105
    .line 106
    iget-object v1, v0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 107
    .line 108
    move-object/from16 v32, v1

    .line 109
    .line 110
    iget v1, v0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 111
    .line 112
    iget v0, v0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 113
    .line 114
    move/from16 v33, v0

    .line 115
    .line 116
    move-object/from16 v0, v16

    .line 117
    .line 118
    move/from16 v16, v18

    .line 119
    .line 120
    move/from16 v18, v20

    .line 121
    .line 122
    move-object/from16 v20, v22

    .line 123
    .line 124
    move-object/from16 v22, v24

    .line 125
    .line 126
    move/from16 v24, v26

    .line 127
    .line 128
    move/from16 v26, v28

    .line 129
    .line 130
    move-object/from16 v28, v30

    .line 131
    .line 132
    move-object/from16 v30, v32

    .line 133
    .line 134
    move/from16 v32, v1

    .line 135
    .line 136
    move-object/from16 v1, v17

    .line 137
    .line 138
    move/from16 v17, v19

    .line 139
    .line 140
    move/from16 v19, v21

    .line 141
    .line 142
    move/from16 v21, v23

    .line 143
    .line 144
    move/from16 v23, v25

    .line 145
    .line 146
    move/from16 v25, v27

    .line 147
    .line 148
    move/from16 v27, v29

    .line 149
    .line 150
    move/from16 v29, v31

    .line 151
    .line 152
    move/from16 v31, p1

    .line 153
    .line 154
    invoke-direct/range {v0 .. v33}, Lcom/google/android/exoplayer2/Format;-><init>(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/google/android/exoplayer2/drm/DrmInitData;JIIFIF[BILcom/google/android/exoplayer2/video/ColorInfo;IIIIILjava/lang/String;ILjava/lang/Class;ZIF)V

    .line 155
    .line 156
    .line 157
    return-object v0
.end method

.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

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
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-class v3, Lcom/google/android/exoplayer2/Format;

    .line 13
    .line 14
    if-eq v3, v2, :cond_1

    .line 15
    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :cond_1
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 19
    .line 20
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->hashCode:I

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->hashCode:I

    .line 25
    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    if-eq v2, v3, :cond_2

    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 32
    .line 33
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 34
    .line 35
    if-ne v2, v3, :cond_3

    .line 36
    .line 37
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 38
    .line 39
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 40
    .line 41
    if-ne v2, v3, :cond_3

    .line 42
    .line 43
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 44
    .line 45
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 46
    .line 47
    if-ne v2, v3, :cond_3

    .line 48
    .line 49
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 50
    .line 51
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 52
    .line 53
    if-ne v2, v3, :cond_3

    .line 54
    .line 55
    iget-wide v2, p0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 56
    .line 57
    iget-wide v4, p1, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 58
    .line 59
    cmp-long v2, v2, v4

    .line 60
    .line 61
    if-nez v2, :cond_3

    .line 62
    .line 63
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 64
    .line 65
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->width:I

    .line 66
    .line 67
    if-ne v2, v3, :cond_3

    .line 68
    .line 69
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 70
    .line 71
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->height:I

    .line 72
    .line 73
    if-ne v2, v3, :cond_3

    .line 74
    .line 75
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 76
    .line 77
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 78
    .line 79
    if-ne v2, v3, :cond_3

    .line 80
    .line 81
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 82
    .line 83
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 84
    .line 85
    if-ne v2, v3, :cond_3

    .line 86
    .line 87
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 88
    .line 89
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 90
    .line 91
    if-ne v2, v3, :cond_3

    .line 92
    .line 93
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 94
    .line 95
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 96
    .line 97
    if-ne v2, v3, :cond_3

    .line 98
    .line 99
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 100
    .line 101
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 102
    .line 103
    if-ne v2, v3, :cond_3

    .line 104
    .line 105
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 106
    .line 107
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 108
    .line 109
    if-ne v2, v3, :cond_3

    .line 110
    .line 111
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 112
    .line 113
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 114
    .line 115
    if-ne v2, v3, :cond_3

    .line 116
    .line 117
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 118
    .line 119
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 120
    .line 121
    if-ne v2, v3, :cond_3

    .line 122
    .line 123
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 124
    .line 125
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 126
    .line 127
    invoke-static {v2, v3}, Ljava/lang/Float;->compare(FF)I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_3

    .line 132
    .line 133
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 134
    .line 135
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 136
    .line 137
    invoke-static {v2, v3}, Ljava/lang/Float;->compare(FF)I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-nez v2, :cond_3

    .line 142
    .line 143
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 144
    .line 145
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 146
    .line 147
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    if-eqz v2, :cond_3

    .line 152
    .line 153
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 154
    .line 155
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_3

    .line 162
    .line 163
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 164
    .line 165
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 166
    .line 167
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-eqz v2, :cond_3

    .line 172
    .line 173
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 174
    .line 175
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 176
    .line 177
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_3

    .line 182
    .line 183
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 184
    .line 185
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 186
    .line 187
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-eqz v2, :cond_3

    .line 192
    .line 193
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 194
    .line 195
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 196
    .line 197
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-eqz v2, :cond_3

    .line 202
    .line 203
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 204
    .line 205
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 206
    .line 207
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-eqz v2, :cond_3

    .line 212
    .line 213
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 214
    .line 215
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 216
    .line 217
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-eqz v2, :cond_3

    .line 222
    .line 223
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 224
    .line 225
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 226
    .line 227
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    if-eqz v2, :cond_3

    .line 232
    .line 233
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 234
    .line 235
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 236
    .line 237
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-eqz v2, :cond_3

    .line 242
    .line 243
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 244
    .line 245
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 246
    .line 247
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    if-eqz v2, :cond_3

    .line 252
    .line 253
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/Format;->initializationDataEquals(Lcom/google/android/exoplayer2/Format;)Z

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    if-eqz v2, :cond_3

    .line 258
    .line 259
    iget-boolean v2, p0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 260
    .line 261
    iget-boolean v3, p1, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 262
    .line 263
    if-ne v2, v3, :cond_3

    .line 264
    .line 265
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 266
    .line 267
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 268
    .line 269
    if-ne v2, v3, :cond_3

    .line 270
    .line 271
    iget p0, p0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 272
    .line 273
    iget p1, p1, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 274
    .line 275
    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 276
    .line 277
    .line 278
    move-result p0

    .line 279
    if-nez p0, :cond_3

    .line 280
    .line 281
    return v0

    .line 282
    :cond_3
    :goto_0
    return v1
.end method

.method public getPixelCount()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget p0, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 7
    .line 8
    if-ne p0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    mul-int/2addr v0, p0

    .line 12
    return v0

    .line 13
    :cond_1
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->hashCode:I

    .line 2
    .line 3
    if-nez v0, :cond_8

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    move v0, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :goto_0
    const/16 v2, 0x20f

    .line 17
    .line 18
    add-int/2addr v2, v0

    .line 19
    mul-int/lit8 v2, v2, 0x1f

    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v0, v1

    .line 31
    :goto_1
    add-int/2addr v2, v0

    .line 32
    mul-int/lit8 v2, v2, 0x1f

    .line 33
    .line 34
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 35
    .line 36
    add-int/2addr v2, v0

    .line 37
    mul-int/lit8 v2, v2, 0x1f

    .line 38
    .line 39
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 40
    .line 41
    add-int/2addr v2, v0

    .line 42
    mul-int/lit8 v2, v2, 0x1f

    .line 43
    .line 44
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 45
    .line 46
    add-int/2addr v2, v0

    .line 47
    mul-int/lit8 v2, v2, 0x1f

    .line 48
    .line 49
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 50
    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    move v0, v1

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    :goto_2
    add-int/2addr v2, v0

    .line 60
    mul-int/lit8 v2, v2, 0x1f

    .line 61
    .line 62
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 63
    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    move v0, v1

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/metadata/Metadata;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    :goto_3
    add-int/2addr v2, v0

    .line 73
    mul-int/lit8 v2, v2, 0x1f

    .line 74
    .line 75
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 76
    .line 77
    if-nez v0, :cond_4

    .line 78
    .line 79
    move v0, v1

    .line 80
    goto :goto_4

    .line 81
    :cond_4
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    :goto_4
    add-int/2addr v2, v0

    .line 86
    mul-int/lit8 v2, v2, 0x1f

    .line 87
    .line 88
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 89
    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    move v0, v1

    .line 93
    goto :goto_5

    .line 94
    :cond_5
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    :goto_5
    add-int/2addr v2, v0

    .line 99
    mul-int/lit8 v2, v2, 0x1f

    .line 100
    .line 101
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 102
    .line 103
    add-int/2addr v2, v0

    .line 104
    mul-int/lit8 v2, v2, 0x1f

    .line 105
    .line 106
    iget-wide v3, p0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 107
    .line 108
    long-to-int v0, v3

    .line 109
    add-int/2addr v2, v0

    .line 110
    mul-int/lit8 v2, v2, 0x1f

    .line 111
    .line 112
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 113
    .line 114
    add-int/2addr v2, v0

    .line 115
    mul-int/lit8 v2, v2, 0x1f

    .line 116
    .line 117
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 118
    .line 119
    add-int/2addr v2, v0

    .line 120
    mul-int/lit8 v2, v2, 0x1f

    .line 121
    .line 122
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 123
    .line 124
    invoke-static {v0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    add-int/2addr v0, v2

    .line 129
    mul-int/lit8 v0, v0, 0x1f

    .line 130
    .line 131
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 132
    .line 133
    add-int/2addr v0, v2

    .line 134
    mul-int/lit8 v0, v0, 0x1f

    .line 135
    .line 136
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 137
    .line 138
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    add-int/2addr v2, v0

    .line 143
    mul-int/lit8 v2, v2, 0x1f

    .line 144
    .line 145
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 146
    .line 147
    add-int/2addr v2, v0

    .line 148
    mul-int/lit8 v2, v2, 0x1f

    .line 149
    .line 150
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 151
    .line 152
    add-int/2addr v2, v0

    .line 153
    mul-int/lit8 v2, v2, 0x1f

    .line 154
    .line 155
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 156
    .line 157
    add-int/2addr v2, v0

    .line 158
    mul-int/lit8 v2, v2, 0x1f

    .line 159
    .line 160
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 161
    .line 162
    add-int/2addr v2, v0

    .line 163
    mul-int/lit8 v2, v2, 0x1f

    .line 164
    .line 165
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 166
    .line 167
    add-int/2addr v2, v0

    .line 168
    mul-int/lit8 v2, v2, 0x1f

    .line 169
    .line 170
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 171
    .line 172
    add-int/2addr v2, v0

    .line 173
    mul-int/lit8 v2, v2, 0x1f

    .line 174
    .line 175
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 176
    .line 177
    if-nez v0, :cond_6

    .line 178
    .line 179
    move v0, v1

    .line 180
    goto :goto_6

    .line 181
    :cond_6
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    :goto_6
    add-int/2addr v2, v0

    .line 186
    mul-int/lit8 v2, v2, 0x1f

    .line 187
    .line 188
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 189
    .line 190
    add-int/2addr v2, v0

    .line 191
    mul-int/lit8 v2, v2, 0x1f

    .line 192
    .line 193
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->exoMediaCryptoType:Ljava/lang/Class;

    .line 194
    .line 195
    if-nez v0, :cond_7

    .line 196
    .line 197
    goto :goto_7

    .line 198
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    :goto_7
    add-int/2addr v2, v1

    .line 203
    mul-int/lit8 v2, v2, 0x1f

    .line 204
    .line 205
    iget-boolean v0, p0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 206
    .line 207
    add-int/2addr v2, v0

    .line 208
    mul-int/lit8 v2, v2, 0x1f

    .line 209
    .line 210
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 211
    .line 212
    add-int/2addr v2, v0

    .line 213
    mul-int/lit8 v2, v2, 0x1f

    .line 214
    .line 215
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 216
    .line 217
    invoke-static {v0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    add-int/2addr v0, v2

    .line 222
    iput v0, p0, Lcom/google/android/exoplayer2/Format;->hashCode:I

    .line 223
    .line 224
    :cond_8
    iget p0, p0, Lcom/google/android/exoplayer2/Format;->hashCode:I

    .line 225
    .line 226
    return p0
.end method

.method public initializationDataEquals(Lcom/google/android/exoplayer2/Format;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    return v2

    .line 17
    :cond_0
    move v0, v2

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-ge v0, v1, :cond_2

    .line 25
    .line 26
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, [B

    .line 33
    .line 34
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, [B

    .line 41
    .line 42
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_1

    .line 47
    .line 48
    return v2

    .line 49
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 p0, 0x1

    .line 53
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Format("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, ", ["

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string v2, "], ["

    .line 90
    .line 91
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    iget v2, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v1, "], bitDepth: "

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    iget p0, p0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 113
    .line 114
    const-string v1, ")"

    .line 115
    .line 116
    invoke-static {p0, v1, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->label:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 59
    .line 60
    .line 61
    move v2, v1

    .line 62
    :goto_0
    if-ge v2, v0, :cond_0

    .line 63
    .line 64
    iget-object v3, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    check-cast v3, [B

    .line 71
    .line 72
    invoke-virtual {p1, v3}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 73
    .line 74
    .line 75
    add-int/lit8 v2, v2, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 81
    .line 82
    .line 83
    iget-wide v2, p0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 84
    .line 85
    invoke-virtual {p1, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 86
    .line 87
    .line 88
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 91
    .line 92
    .line 93
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 96
    .line 97
    .line 98
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 101
    .line 102
    .line 103
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 106
    .line 107
    .line 108
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 109
    .line 110
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 114
    .line 115
    if-eqz v0, :cond_1

    .line 116
    .line 117
    const/4 v1, 0x1

    .line 118
    :cond_1
    invoke-static {p1, v1}, Lcom/google/android/exoplayer2/util/Util;->writeBoolean(Landroid/os/Parcel;Z)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 122
    .line 123
    if-eqz v0, :cond_2

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 126
    .line 127
    .line 128
    :cond_2
    iget v0, p0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 129
    .line 130
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 134
    .line 135
    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 136
    .line 137
    .line 138
    iget p2, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 139
    .line 140
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 141
    .line 142
    .line 143
    iget p2, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 144
    .line 145
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 146
    .line 147
    .line 148
    iget p2, p0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 149
    .line 150
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 151
    .line 152
    .line 153
    iget p2, p0, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 154
    .line 155
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 156
    .line 157
    .line 158
    iget p2, p0, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 159
    .line 160
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 161
    .line 162
    .line 163
    iget-object p2, p0, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget p2, p0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 169
    .line 170
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 171
    .line 172
    .line 173
    iget-boolean p2, p0, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 174
    .line 175
    invoke-static {p1, p2}, Lcom/google/android/exoplayer2/util/Util;->writeBoolean(Landroid/os/Parcel;Z)V

    .line 176
    .line 177
    .line 178
    iget p2, p0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 179
    .line 180
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 181
    .line 182
    .line 183
    iget p0, p0, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 184
    .line 185
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 186
    .line 187
    .line 188
    return-void
.end method
