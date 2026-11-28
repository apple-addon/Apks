.class public final enum Lorg/beyka/tiffbitmapfactory/ImageFormat;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lorg/beyka/tiffbitmapfactory/ImageFormat;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lorg/beyka/tiffbitmapfactory/ImageFormat;

.field public static final enum BMP:Lorg/beyka/tiffbitmapfactory/ImageFormat;

.field public static final enum JPEG:Lorg/beyka/tiffbitmapfactory/ImageFormat;

.field public static final enum PNG:Lorg/beyka/tiffbitmapfactory/ImageFormat;

.field public static final enum TIFF:Lorg/beyka/tiffbitmapfactory/ImageFormat;

.field public static final enum UNKNOWN:Lorg/beyka/tiffbitmapfactory/ImageFormat;


# instance fields
.field final ordinal:I


# direct methods
.method private static synthetic $values()[Lorg/beyka/tiffbitmapfactory/ImageFormat;
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 3
    .line 4
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ImageFormat;->UNKNOWN:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ImageFormat;->JPEG:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ImageFormat;->PNG:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ImageFormat;->TIFF:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ImageFormat;->BMP:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 2
    .line 3
    const-string v1, "UNKNOWN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lorg/beyka/tiffbitmapfactory/ImageFormat;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->UNKNOWN:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 10
    .line 11
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 12
    .line 13
    const-string v1, "JPEG"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lorg/beyka/tiffbitmapfactory/ImageFormat;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->JPEG:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 20
    .line 21
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 22
    .line 23
    const-string v1, "PNG"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lorg/beyka/tiffbitmapfactory/ImageFormat;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->PNG:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 30
    .line 31
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 32
    .line 33
    const-string v1, "TIFF"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lorg/beyka/tiffbitmapfactory/ImageFormat;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->TIFF:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 41
    .line 42
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 43
    .line 44
    const-string v1, "BMP"

    .line 45
    .line 46
    const/4 v2, 0x5

    .line 47
    invoke-direct {v0, v1, v3, v2}, Lorg/beyka/tiffbitmapfactory/ImageFormat;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->BMP:Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 51
    .line 52
    invoke-static {}, Lorg/beyka/tiffbitmapfactory/ImageFormat;->$values()[Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->$VALUES:[Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 57
    .line 58
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->ordinal:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/beyka/tiffbitmapfactory/ImageFormat;
    .locals 1

    .line 1
    const-class v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lorg/beyka/tiffbitmapfactory/ImageFormat;
    .locals 1

    .line 1
    sget-object v0, Lorg/beyka/tiffbitmapfactory/ImageFormat;->$VALUES:[Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lorg/beyka/tiffbitmapfactory/ImageFormat;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lorg/beyka/tiffbitmapfactory/ImageFormat;

    .line 8
    .line 9
    return-object v0
.end method
