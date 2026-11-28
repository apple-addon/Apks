.class public final enum Lcom/apple/android/music/metrics/f$e;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/metrics/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/metrics/f$e;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/metrics/f$e;

.field public static final enum GOOD:Lcom/apple/android/music/metrics/f$e;

.field public static final enum GREAT:Lcom/apple/android/music/metrics/f$e;

.field public static final enum MODERATE:Lcom/apple/android/music/metrics/f$e;

.field public static final enum NONE:Lcom/apple/android/music/metrics/f$e;

.field public static final enum POOR:Lcom/apple/android/music/metrics/f$e;

.field private static final map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/metrics/f$e;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/metrics/f$e;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "0"

    .line 7
    .line 8
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/metrics/f$e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/metrics/f$e;->NONE:Lcom/apple/android/music/metrics/f$e;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/metrics/f$e;

    .line 14
    .line 15
    const-string v3, "1"

    .line 16
    .line 17
    const-string v4, "POOR"

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    invoke-direct {v1, v4, v5, v3}, Lcom/apple/android/music/metrics/f$e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/apple/android/music/metrics/f$e;->POOR:Lcom/apple/android/music/metrics/f$e;

    .line 24
    .line 25
    new-instance v3, Lcom/apple/android/music/metrics/f$e;

    .line 26
    .line 27
    const-string v4, "2"

    .line 28
    .line 29
    const-string v5, "MODERATE"

    .line 30
    .line 31
    const/4 v6, 0x2

    .line 32
    invoke-direct {v3, v5, v6, v4}, Lcom/apple/android/music/metrics/f$e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v3, Lcom/apple/android/music/metrics/f$e;->MODERATE:Lcom/apple/android/music/metrics/f$e;

    .line 36
    .line 37
    new-instance v4, Lcom/apple/android/music/metrics/f$e;

    .line 38
    .line 39
    const-string v5, "3"

    .line 40
    .line 41
    const-string v6, "GOOD"

    .line 42
    .line 43
    const/4 v7, 0x3

    .line 44
    invoke-direct {v4, v6, v7, v5}, Lcom/apple/android/music/metrics/f$e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v4, Lcom/apple/android/music/metrics/f$e;->GOOD:Lcom/apple/android/music/metrics/f$e;

    .line 48
    .line 49
    new-instance v5, Lcom/apple/android/music/metrics/f$e;

    .line 50
    .line 51
    const-string v6, "4"

    .line 52
    .line 53
    const-string v7, "GREAT"

    .line 54
    .line 55
    const/4 v8, 0x4

    .line 56
    invoke-direct {v5, v7, v8, v6}, Lcom/apple/android/music/metrics/f$e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lcom/apple/android/music/metrics/f$e;->GREAT:Lcom/apple/android/music/metrics/f$e;

    .line 60
    .line 61
    filled-new-array {v0, v1, v3, v4, v5}, [Lcom/apple/android/music/metrics/f$e;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/apple/android/music/metrics/f$e;->$VALUES:[Lcom/apple/android/music/metrics/f$e;

    .line 66
    .line 67
    new-instance v0, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 70
    .line 71
    .line 72
    sput-object v0, Lcom/apple/android/music/metrics/f$e;->map:Ljava/util/Map;

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/metrics/f$e;->values()[Lcom/apple/android/music/metrics/f$e;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    array-length v1, v0

    .line 79
    :goto_0
    if-ge v2, v1, :cond_0

    .line 80
    .line 81
    aget-object v3, v0, v2

    .line 82
    .line 83
    sget-object v4, Lcom/apple/android/music/metrics/f$e;->map:Ljava/util/Map;

    .line 84
    .line 85
    iget-object v5, v3, Lcom/apple/android/music/metrics/f$e;->value:Ljava/lang/String;

    .line 86
    .line 87
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    add-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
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
    iput-object p3, p0, Lcom/apple/android/music/metrics/f$e;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Ljava/lang/String;)Lcom/apple/android/music/metrics/f$e;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/metrics/f$e;->map:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/metrics/f$e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/metrics/f$e;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/metrics/f$e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/metrics/f$e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/metrics/f$e;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/metrics/f$e;->$VALUES:[Lcom/apple/android/music/metrics/f$e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/metrics/f$e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/metrics/f$e;

    .line 8
    .line 9
    return-object v0
.end method
