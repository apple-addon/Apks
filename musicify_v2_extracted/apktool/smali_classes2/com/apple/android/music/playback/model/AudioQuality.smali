.class public final enum Lcom/apple/android/music/playback/model/AudioQuality;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/model/AudioQuality$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/playback/model/AudioQuality;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\r\u0008\u0087\u0081\u0002\u0018\u0000 \u000f2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/AudioQuality;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "HIGH_EFFICIENCY",
        "HIGH_QUALITY",
        "LOSSLESS",
        "HIGH_RES_LOSSLESS",
        "DOLBY_ATMOS",
        "DOLBY_AUDIO",
        "NONE",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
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

.field private static final synthetic $VALUES:[Lcom/apple/android/music/playback/model/AudioQuality;

.field public static final Companion:Lcom/apple/android/music/playback/model/AudioQuality$Companion;

.field public static final enum DOLBY_ATMOS:Lcom/apple/android/music/playback/model/AudioQuality;

.field public static final enum DOLBY_AUDIO:Lcom/apple/android/music/playback/model/AudioQuality;

.field public static final enum HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

.field public static final enum HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

.field public static final enum HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

.field public static final enum LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

.field public static final enum NONE:Lcom/apple/android/music/playback/model/AudioQuality;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/playback/model/AudioQuality;->DOLBY_ATMOS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/playback/model/AudioQuality;->DOLBY_AUDIO:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/playback/model/AudioQuality;->NONE:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/android/music/playback/model/AudioQuality;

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
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    const-string v1, "HIGH_EFFICIENCY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/AudioQuality;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 12
    .line 13
    const-string v1, "HIGH_QUALITY"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/AudioQuality;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 22
    .line 23
    const-string v1, "LOSSLESS"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/AudioQuality;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 32
    .line 33
    const-string v1, "HIGH_RES_LOSSLESS"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/AudioQuality;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 42
    .line 43
    const-string v1, "DOLBY_ATMOS"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/AudioQuality;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->DOLBY_ATMOS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 52
    .line 53
    const-string v1, "DOLBY_AUDIO"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/AudioQuality;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->DOLBY_AUDIO:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 62
    .line 63
    const/4 v1, -0x1

    .line 64
    const-string v2, "NONE"

    .line 65
    .line 66
    const/4 v3, 0x6

    .line 67
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/playback/model/AudioQuality;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->NONE:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/playback/model/AudioQuality;->$values()[Lcom/apple/android/music/playback/model/AudioQuality;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->$VALUES:[Lcom/apple/android/music/playback/model/AudioQuality;

    .line 77
    .line 78
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->$ENTRIES:Lhi/a;

    .line 83
    .line 84
    new-instance v0, Lcom/apple/android/music/playback/model/AudioQuality$Companion;

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/model/AudioQuality$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->Companion:Lcom/apple/android/music/playback/model/AudioQuality$Companion;

    .line 91
    .line 92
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
    iput p3, p0, Lcom/apple/android/music/playback/model/AudioQuality;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static final fromValue(I)Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->Companion:Lcom/apple/android/music/playback/model/AudioQuality$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/AudioQuality$Companion;->fromValue(I)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/playback/model/AudioQuality;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->$VALUES:[Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/playback/model/AudioQuality;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/AudioQuality;->value:I

    .line 2
    .line 3
    return p0
.end method
