.class final enum Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0008\u0082\u0081\u0002\u0018\u0000 \u00102\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\u0008j\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;",
        "",
        "placement",
        "",
        "serviceType",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V",
        "getPlacement",
        "()Ljava/lang/String;",
        "getServiceType",
        "Arcade",
        "FitnessPlus",
        "ICloud",
        "TvChannels",
        "TvPlus",
        "Music",
        "Companion",
        "AMSUIKit_release"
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

.field public static final enum Arcade:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

.field public static final Companion:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;

.field public static final enum FitnessPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

.field public static final enum ICloud:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

.field public static final enum Music:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

.field public static final enum TvChannels:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

.field public static final enum TvPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;


# instance fields
.field private final placement:Ljava/lang/String;

.field private final serviceType:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Arcade:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->FitnessPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->ICloud:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->TvChannels:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->TvPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Music:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 2
    .line 3
    const-string v1, "Arcade"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "arcadeGeneric"

    .line 7
    .line 8
    const-string v4, "arcade"

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Arcade:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 16
    .line 17
    const-string v1, "FitnessPlus"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    const-string v3, "fitnessPlusAppLaunch"

    .line 21
    .line 22
    const-string v4, "fitness-plus"

    .line 23
    .line 24
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->FitnessPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 28
    .line 29
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 30
    .line 31
    const-string v1, "ICloud"

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const-string v3, "iCloudSettingsAppLaunch"

    .line 35
    .line 36
    const-string v4, "icloud"

    .line 37
    .line 38
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->ICloud:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 42
    .line 43
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 44
    .line 45
    const-string v1, "TvChannels"

    .line 46
    .line 47
    const/4 v2, 0x3

    .line 48
    const-string v3, "tvChannelsAppLaunch"

    .line 49
    .line 50
    const-string v4, "tv-channels"

    .line 51
    .line 52
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->TvChannels:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 56
    .line 57
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 58
    .line 59
    const-string v1, "TvPlus"

    .line 60
    .line 61
    const/4 v2, 0x4

    .line 62
    const-string v3, "tvPlusAppLaunch"

    .line 63
    .line 64
    const-string v4, "tv-plus"

    .line 65
    .line 66
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->TvPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 72
    .line 73
    const-string v1, "Music"

    .line 74
    .line 75
    const/4 v2, 0x5

    .line 76
    const-string v3, "musicAppLaunch"

    .line 77
    .line 78
    const-string v4, "music"

    .line 79
    .line 80
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Music:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 84
    .line 85
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->$values()[Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->$VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->$ENTRIES:Lhi/a;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;

    .line 98
    .line 99
    const/4 v1, 0x0

    .line 100
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;

    .line 104
    .line 105
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->placement:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->serviceType:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->$VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getPlacement()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->placement:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getServiceType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
