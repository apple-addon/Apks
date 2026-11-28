.class public final enum Lorg/beyka/tiffbitmapfactory/CompressionScheme;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lorg/beyka/tiffbitmapfactory/CompressionScheme;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum ADOBE_DEFLATE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum CCITTFAX3:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum CCITTFAX4:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum CCITTRLE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum DEFLATE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum JPEG:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum LZW:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum NONE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum OTHER:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

.field public static final enum PACKBITS:Lorg/beyka/tiffbitmapfactory/CompressionScheme;


# instance fields
.field final ordinal:I


# direct methods
.method private static synthetic $values()[Lorg/beyka/tiffbitmapfactory/CompressionScheme;
    .locals 3

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    new-array v0, v0, [Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 4
    .line 5
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->NONE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->CCITTRLE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->CCITTFAX3:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->CCITTFAX4:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->LZW:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->JPEG:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->PACKBITS:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->DEFLATE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->ADOBE_DEFLATE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    sget-object v1, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->OTHER:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 52
    .line 53
    const/16 v2, 0x9

    .line 54
    .line 55
    aput-object v1, v0, v2

    .line 56
    .line 57
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->NONE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 11
    .line 12
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 13
    .line 14
    const-string v1, "CCITTRLE"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v4}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->CCITTRLE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 21
    .line 22
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 23
    .line 24
    const-string v1, "CCITTFAX3"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v4, v3}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->CCITTFAX3:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 31
    .line 32
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 33
    .line 34
    const-string v1, "CCITTFAX4"

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v4}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->CCITTFAX4:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 41
    .line 42
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 43
    .line 44
    const-string v1, "LZW"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v4, v3}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->LZW:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 51
    .line 52
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 53
    .line 54
    const-string v1, "JPEG"

    .line 55
    .line 56
    const/4 v4, 0x7

    .line 57
    invoke-direct {v0, v1, v3, v4}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->JPEG:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 61
    .line 62
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 63
    .line 64
    const/4 v1, 0x6

    .line 65
    const v3, 0x8005

    .line 66
    .line 67
    .line 68
    const-string v5, "PACKBITS"

    .line 69
    .line 70
    invoke-direct {v0, v5, v1, v3}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->PACKBITS:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 74
    .line 75
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 76
    .line 77
    const-string v1, "DEFLATE"

    .line 78
    .line 79
    const v3, 0x80b2

    .line 80
    .line 81
    .line 82
    invoke-direct {v0, v1, v4, v3}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 83
    .line 84
    .line 85
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->DEFLATE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 86
    .line 87
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 88
    .line 89
    const-string v1, "ADOBE_DEFLATE"

    .line 90
    .line 91
    const/16 v3, 0x8

    .line 92
    .line 93
    invoke-direct {v0, v1, v3, v3}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 94
    .line 95
    .line 96
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->ADOBE_DEFLATE:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 97
    .line 98
    new-instance v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 99
    .line 100
    const-string v1, "OTHER"

    .line 101
    .line 102
    const/16 v3, 0x9

    .line 103
    .line 104
    invoke-direct {v0, v1, v3, v2}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;-><init>(Ljava/lang/String;II)V

    .line 105
    .line 106
    .line 107
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->OTHER:Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 108
    .line 109
    invoke-static {}, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->$values()[Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    sput-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->$VALUES:[Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 114
    .line 115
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
    iput p3, p0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->ordinal:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/beyka/tiffbitmapfactory/CompressionScheme;
    .locals 1

    .line 1
    const-class v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lorg/beyka/tiffbitmapfactory/CompressionScheme;
    .locals 1

    .line 1
    sget-object v0, Lorg/beyka/tiffbitmapfactory/CompressionScheme;->$VALUES:[Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lorg/beyka/tiffbitmapfactory/CompressionScheme;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lorg/beyka/tiffbitmapfactory/CompressionScheme;

    .line 8
    .line 9
    return-object v0
.end method
