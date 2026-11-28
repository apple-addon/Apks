.class public final Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/beyka/tiffbitmapfactory/TiffConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ConverterOptions"
.end annotation


# instance fields
.field public appendTiff:Z

.field public availableMemory:J

.field public compressionScheme:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public imageDescription:Ljava/lang/String;

.field public inTiffDecodeArea:Lorg/beyka/tiffbitmapfactory/DecodeArea;

.field private volatile isStoped:Z

.field public readTiffDirectory:I

.field public resUnit:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

.field public software:Ljava/lang/String;

.field public throwExceptions:Z

.field public xResolution:F

.field public yResolution:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/32 v0, 0xf424000

    .line 5
    .line 6
    .line 7
    iput-wide v0, p0, Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;->availableMemory:J

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;->appendTiff:Z

    .line 11
    .line 12
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->NONE:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 13
    .line 14
    iput-object v1, p0, Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;->resUnit:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 15
    .line 16
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->NONE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 17
    .line 18
    iput-object v1, p0, Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;->compressionScheme:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 19
    .line 20
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;->throwExceptions:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;->isStoped:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public stop()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffConverter$ConverterOptions;->isStoped:Z

    .line 3
    .line 4
    return-void
.end method
