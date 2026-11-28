.class public final enum Lcom/apple/android/music/model/AudioCapability;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/model/AudioCapability;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/model/AudioCapability;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "Undefined",
        "DolbyAtmos",
        "Surround",
        "Lossless",
        "StereoLossy",
        "HiResLossless",
        "Spatial",
        "SV_DataModel_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/model/AudioCapability;

.field public static final enum DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

.field public static final enum HiResLossless:Lcom/apple/android/music/model/AudioCapability;

.field public static final enum Lossless:Lcom/apple/android/music/model/AudioCapability;

.field public static final enum Spatial:Lcom/apple/android/music/model/AudioCapability;

.field public static final enum StereoLossy:Lcom/apple/android/music/model/AudioCapability;

.field public static final enum Surround:Lcom/apple/android/music/model/AudioCapability;

.field public static final enum Undefined:Lcom/apple/android/music/model/AudioCapability;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/model/AudioCapability;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Surround:Lcom/apple/android/music/model/AudioCapability;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/model/AudioCapability;->StereoLossy:Lcom/apple/android/music/model/AudioCapability;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/model/AudioCapability;->Spatial:Lcom/apple/android/music/model/AudioCapability;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/android/music/model/AudioCapability;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/model/AudioCapability;

    .line 2
    .line 3
    const-string v1, "Undefined"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/model/AudioCapability;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/model/AudioCapability;

    .line 12
    .line 13
    const-string v1, "DolbyAtmos"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/model/AudioCapability;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/model/AudioCapability;

    .line 22
    .line 23
    const-string v1, "Surround"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/model/AudioCapability;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->Surround:Lcom/apple/android/music/model/AudioCapability;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/model/AudioCapability;

    .line 32
    .line 33
    const-string v1, "Lossless"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/model/AudioCapability;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/model/AudioCapability;

    .line 43
    .line 44
    const-string v1, "StereoLossy"

    .line 45
    .line 46
    const/16 v2, 0x8

    .line 47
    .line 48
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/model/AudioCapability;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->StereoLossy:Lcom/apple/android/music/model/AudioCapability;

    .line 52
    .line 53
    new-instance v0, Lcom/apple/android/music/model/AudioCapability;

    .line 54
    .line 55
    const/16 v1, 0x10

    .line 56
    .line 57
    const-string v2, "HiResLossless"

    .line 58
    .line 59
    const/4 v3, 0x5

    .line 60
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/AudioCapability;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 64
    .line 65
    new-instance v0, Lcom/apple/android/music/model/AudioCapability;

    .line 66
    .line 67
    const/16 v1, 0x20

    .line 68
    .line 69
    const-string v2, "Spatial"

    .line 70
    .line 71
    const/4 v3, 0x6

    .line 72
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/AudioCapability;-><init>(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->Spatial:Lcom/apple/android/music/model/AudioCapability;

    .line 76
    .line 77
    invoke-static {}, Lcom/apple/android/music/model/AudioCapability;->$values()[Lcom/apple/android/music/model/AudioCapability;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->$VALUES:[Lcom/apple/android/music/model/AudioCapability;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lcom/apple/android/music/model/AudioCapability;->$ENTRIES:Lhi/a;

    .line 88
    .line 89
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
    iput p3, p0, Lcom/apple/android/music/model/AudioCapability;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/model/AudioCapability;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/model/AudioCapability;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/AudioCapability;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/AudioCapability;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/model/AudioCapability;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/AudioCapability;->$VALUES:[Lcom/apple/android/music/model/AudioCapability;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/model/AudioCapability;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/AudioCapability;->value:I

    .line 2
    .line 3
    return p0
.end method
