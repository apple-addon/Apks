.class public final enum Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ImageConfig"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

.field public static final enum ALPHA_8:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

.field public static final enum ARGB_8888:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

.field public static final enum RGB_565:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;


# instance fields
.field final ordinal:I


# direct methods
.method private static synthetic $values()[Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 3
    .line 4
    sget-object v1, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->ARGB_8888:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->RGB_565:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->ALPHA_8:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 2
    .line 3
    const-string v1, "ARGB_8888"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->ARGB_8888:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 11
    .line 12
    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x4

    .line 16
    const-string v4, "RGB_565"

    .line 17
    .line 18
    invoke-direct {v0, v4, v1, v2}, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->RGB_565:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 22
    .line 23
    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 24
    .line 25
    const-string v1, "ALPHA_8"

    .line 26
    .line 27
    const/16 v2, 0x8

    .line 28
    .line 29
    invoke-direct {v0, v1, v3, v2}, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;-><init>(Ljava/lang/String;II)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->ALPHA_8:Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 33
    .line 34
    invoke-static {}, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->$values()[Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->$VALUES:[Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 39
    .line 40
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
    iput p3, p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->ordinal:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;
    .locals 1

    .line 1
    const-class v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;
    .locals 1

    .line 1
    sget-object v0, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->$VALUES:[Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory$ImageConfig;

    .line 8
    .line 9
    return-object v0
.end method
