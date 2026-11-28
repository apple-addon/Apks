.class public final enum Lcom/apple/android/music/metrics/f$d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/metrics/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/metrics/f$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/metrics/f$d;

.field public static final enum IWLAN:Lcom/apple/android/music/metrics/f$d;

.field public static final enum LTE:Lcom/apple/android/music/metrics/f$d;

.field public static final enum NR:Lcom/apple/android/music/metrics/f$d;

.field public static final enum RAT_2G:Lcom/apple/android/music/metrics/f$d;

.field public static final enum RAT_3G:Lcom/apple/android/music/metrics/f$d;

.field public static final enum UNKNOWN:Lcom/apple/android/music/metrics/f$d;


# instance fields
.field value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/metrics/f$d;

    .line 2
    .line 3
    const-string v1, "2G"

    .line 4
    .line 5
    const-string v2, "RAT_2G"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/metrics/f$d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/metrics/f$d;->RAT_2G:Lcom/apple/android/music/metrics/f$d;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/metrics/f$d;

    .line 14
    .line 15
    const-string v2, "3G"

    .line 16
    .line 17
    const-string v3, "RAT_3G"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Lcom/apple/android/music/metrics/f$d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/apple/android/music/metrics/f$d;->RAT_3G:Lcom/apple/android/music/metrics/f$d;

    .line 24
    .line 25
    new-instance v2, Lcom/apple/android/music/metrics/f$d;

    .line 26
    .line 27
    const-string v3, "LTE"

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    invoke-direct {v2, v3, v4, v3}, Lcom/apple/android/music/metrics/f$d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v2, Lcom/apple/android/music/metrics/f$d;->LTE:Lcom/apple/android/music/metrics/f$d;

    .line 34
    .line 35
    new-instance v3, Lcom/apple/android/music/metrics/f$d;

    .line 36
    .line 37
    const-string v4, "IWLAN"

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    invoke-direct {v3, v4, v5, v4}, Lcom/apple/android/music/metrics/f$d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    sput-object v3, Lcom/apple/android/music/metrics/f$d;->IWLAN:Lcom/apple/android/music/metrics/f$d;

    .line 44
    .line 45
    new-instance v4, Lcom/apple/android/music/metrics/f$d;

    .line 46
    .line 47
    const-string v5, "5G"

    .line 48
    .line 49
    const-string v6, "NR"

    .line 50
    .line 51
    const/4 v7, 0x4

    .line 52
    invoke-direct {v4, v6, v7, v5}, Lcom/apple/android/music/metrics/f$d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v4, Lcom/apple/android/music/metrics/f$d;->NR:Lcom/apple/android/music/metrics/f$d;

    .line 56
    .line 57
    new-instance v5, Lcom/apple/android/music/metrics/f$d;

    .line 58
    .line 59
    const-string v6, "UNKNOWN"

    .line 60
    .line 61
    const/4 v7, 0x5

    .line 62
    invoke-direct {v5, v6, v7, v6}, Lcom/apple/android/music/metrics/f$d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sput-object v5, Lcom/apple/android/music/metrics/f$d;->UNKNOWN:Lcom/apple/android/music/metrics/f$d;

    .line 66
    .line 67
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/metrics/f$d;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/apple/android/music/metrics/f$d;->$VALUES:[Lcom/apple/android/music/metrics/f$d;

    .line 72
    .line 73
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
    iput-object p3, p0, Lcom/apple/android/music/metrics/f$d;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/metrics/f$d;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/metrics/f$d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/metrics/f$d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/metrics/f$d;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/metrics/f$d;->$VALUES:[Lcom/apple/android/music/metrics/f$d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/metrics/f$d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/metrics/f$d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/metrics/f$d;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
