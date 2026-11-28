.class public final Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Options"
.end annotation


# instance fields
.field public inAvailableMemory:J

.field public inDecodeArea:Lorg/beyka/tiffbitmapfactory/DecodeArea;

.field public inDirectoryNumber:I

.field public inJustDecodeBounds:Z

.field public inPreferredConfig:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

.field public inSampleSize:I

.field public inSwapRedBlueColors:Z

.field public inThrowException:Z

.field public inUseOrientationTag:Z

.field private volatile isStoped:Z

.field public outAuthor:Ljava/lang/String;

.field public outBitsPerSample:I

.field public outCompressionScheme:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public outCopyright:Ljava/lang/String;

.field public outCurDirectoryNumber:I

.field public outDatetime:Ljava/lang/String;

.field public outDirectoryCount:I

.field public outFillOrder:Lorg/beyka/tiffbitmapfactory/FillOrder;

.field public outHeight:I

.field public outHostComputer:Ljava/lang/String;

.field public outImageDescription:Ljava/lang/String;

.field public outImageOrientation:Lorg/beyka/tiffbitmapfactory/Orientation;

.field public outNumberOfStrips:I

.field public outPhotometric:Lorg/beyka/tiffbitmapfactory/Photometric;

.field public outPlanarConfig:Lorg/beyka/tiffbitmapfactory/PlanarConfig;

.field public outResolutionUnit:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

.field public outRowPerStrip:I

.field public outSamplePerPixel:I

.field public outSoftware:Ljava/lang/String;

.field public outStripSize:I

.field public outTileHeight:I

.field public outTileWidth:I

.field public outWidth:I

.field public outXResolution:F

.field public outYResolution:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->ARGB_8888:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 5
    .line 6
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inPreferredConfig:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outAuthor:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outCopyright:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outImageDescription:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outSoftware:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outDatetime:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outHostComputer:Ljava/lang/String;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->isStoped:Z

    .line 24
    .line 25
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inThrowException:Z

    .line 26
    .line 27
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inUseOrientationTag:Z

    .line 28
    .line 29
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inSwapRedBlueColors:Z

    .line 30
    .line 31
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inJustDecodeBounds:Z

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    iput v1, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inSampleSize:I

    .line 35
    .line 36
    iput v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inDirectoryNumber:I

    .line 37
    .line 38
    const-wide/32 v0, 0xf424000

    .line 39
    .line 40
    .line 41
    iput-wide v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->inAvailableMemory:J

    .line 42
    .line 43
    const/4 v0, -0x1

    .line 44
    iput v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outWidth:I

    .line 45
    .line 46
    iput v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outHeight:I

    .line 47
    .line 48
    iput v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outDirectoryCount:I

    .line 49
    .line 50
    sget-object v0, Lorg/beyka/tiffbitmapfactory/Orientation;->UNAVAILABLE:Lorg/beyka/tiffbitmapfactory/Orientation;

    .line 51
    .line 52
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->outImageOrientation:Lorg/beyka/tiffbitmapfactory/Orientation;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public stop()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$Options;->isStoped:Z

    .line 3
    .line 4
    return-void
.end method
