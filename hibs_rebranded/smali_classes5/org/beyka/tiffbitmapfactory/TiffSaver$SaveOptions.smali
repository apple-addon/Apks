.class public final Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/beyka/tiffbitmapfactory/TiffSaver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SaveOptions"
.end annotation


# instance fields
.field public author:Ljava/lang/String;

.field public compressionScheme:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public copyright:Ljava/lang/String;

.field public imageDescription:Ljava/lang/String;

.field public inAvailableMemory:J

.field public inThrowException:Z

.field public orientation:Lorg/beyka/tiffbitmapfactory/Orientation;

.field public resUnit:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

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
    iput-wide v0, p0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;->inAvailableMemory:J

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;->inThrowException:Z

    .line 11
    .line 12
    sget-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->NONE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 13
    .line 14
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;->compressionScheme:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 15
    .line 16
    sget-object v0, Lorg/beyka/tiffbitmapfactory/Orientation;->TOP_LEFT:Lorg/beyka/tiffbitmapfactory/Orientation;

    .line 17
    .line 18
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;->orientation:Lorg/beyka/tiffbitmapfactory/Orientation;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput v0, p0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;->xResolution:F

    .line 22
    .line 23
    iput v0, p0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;->yResolution:F

    .line 24
    .line 25
    sget-object v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->NONE:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 26
    .line 27
    iput-object v0, p0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;->resUnit:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 28
    .line 29
    return-void
.end method
