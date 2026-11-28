.class public final enum Lcom/apple/android/music/metrics/f$c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/metrics/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/metrics/f$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/metrics/f$c;

.field public static final enum CHARGING:Lcom/apple/android/music/metrics/f$c;

.field public static final enum DISCHARGING:Lcom/apple/android/music/metrics/f$c;

.field public static final enum FULL:Lcom/apple/android/music/metrics/f$c;

.field public static final enum NOT_CHARGING:Lcom/apple/android/music/metrics/f$c;

.field public static final enum UNKNOWN:Lcom/apple/android/music/metrics/f$c;


# instance fields
.field private name:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/metrics/f$c;

    .line 2
    .line 3
    const-string v1, "Charging"

    .line 4
    .line 5
    const-string v2, "CHARGING"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/metrics/f$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/metrics/f$c;->CHARGING:Lcom/apple/android/music/metrics/f$c;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/metrics/f$c;

    .line 14
    .line 15
    const-string v2, "Discharging"

    .line 16
    .line 17
    const-string v3, "DISCHARGING"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Lcom/apple/android/music/metrics/f$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/apple/android/music/metrics/f$c;->DISCHARGING:Lcom/apple/android/music/metrics/f$c;

    .line 24
    .line 25
    new-instance v2, Lcom/apple/android/music/metrics/f$c;

    .line 26
    .line 27
    const-string v3, "Full"

    .line 28
    .line 29
    const-string v4, "FULL"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, Lcom/apple/android/music/metrics/f$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lcom/apple/android/music/metrics/f$c;->FULL:Lcom/apple/android/music/metrics/f$c;

    .line 36
    .line 37
    new-instance v3, Lcom/apple/android/music/metrics/f$c;

    .line 38
    .line 39
    const-string v4, "Not Charging"

    .line 40
    .line 41
    const-string v5, "NOT_CHARGING"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, Lcom/apple/android/music/metrics/f$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Lcom/apple/android/music/metrics/f$c;->NOT_CHARGING:Lcom/apple/android/music/metrics/f$c;

    .line 48
    .line 49
    new-instance v4, Lcom/apple/android/music/metrics/f$c;

    .line 50
    .line 51
    const-string v5, "Unknown"

    .line 52
    .line 53
    const-string v6, "UNKNOWN"

    .line 54
    .line 55
    const/4 v7, 0x4

    .line 56
    invoke-direct {v4, v6, v7, v5}, Lcom/apple/android/music/metrics/f$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v4, Lcom/apple/android/music/metrics/f$c;->UNKNOWN:Lcom/apple/android/music/metrics/f$c;

    .line 60
    .line 61
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/metrics/f$c;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/apple/android/music/metrics/f$c;->$VALUES:[Lcom/apple/android/music/metrics/f$c;

    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/metrics/f$c;->name:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/metrics/f$c;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/metrics/f$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/metrics/f$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/metrics/f$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/metrics/f$c;->$VALUES:[Lcom/apple/android/music/metrics/f$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/metrics/f$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/metrics/f$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/metrics/f$c;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
