.class public final enum Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/figarometrics/events/SearchEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "LocationType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

.field public static final enum HintList:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

.field public static final enum SearchRecentsSection:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

.field public static final enum SearchTrendingSection:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;


# instance fields
.field name:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->HintList:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->SearchTrendingSection:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->SearchRecentsSection:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "HintList"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->HintList:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const-string v2, "Trending Searches"

    .line 16
    .line 17
    const-string v3, "SearchTrendingSection"

    .line 18
    .line 19
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->SearchTrendingSection:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 23
    .line 24
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    const-string v2, "Recent Searches"

    .line 28
    .line 29
    const-string v3, "SearchRecentsSection"

    .line 30
    .line 31
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->SearchRecentsSection:Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->$values()[Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->$VALUES:[Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 41
    .line 42
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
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
    iput-object p3, p0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->name:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->$VALUES:[Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getLocationName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
