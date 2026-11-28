.class public final enum Lorg/beyka/tiffbitmapfactory/ResolutionUnit;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lorg/beyka/tiffbitmapfactory/ResolutionUnit;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

.field public static final enum CENTIMETER:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

.field public static final enum INCH:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

.field public static final enum NONE:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;


# instance fields
.field final ordinal:I


# direct methods
.method private static synthetic $values()[Lorg/beyka/tiffbitmapfactory/ResolutionUnit;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 3
    .line 4
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->NONE:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->INCH:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->CENTIMETER:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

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
    .locals 4

    .line 1
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->NONE:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 11
    .line 12
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 13
    .line 14
    const-string v1, "INCH"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->INCH:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 21
    .line 22
    new-instance v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 23
    .line 24
    const-string v1, "CENTIMETER"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->CENTIMETER:Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 31
    .line 32
    invoke-static {}, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->$values()[Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->$VALUES:[Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 37
    .line 38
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
    iput p3, p0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->ordinal:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/beyka/tiffbitmapfactory/ResolutionUnit;
    .locals 1

    .line 1
    const-class v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lorg/beyka/tiffbitmapfactory/ResolutionUnit;
    .locals 1

    .line 1
    sget-object v0, Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->$VALUES:[Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lorg/beyka/tiffbitmapfactory/ResolutionUnit;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lorg/beyka/tiffbitmapfactory/ResolutionUnit;

    .line 8
    .line 9
    return-object v0
.end method
