.class public final enum Lcom/apple/android/music/shows/ShowsFragment$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/shows/ShowsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/shows/ShowsFragment$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/shows/ShowsFragment$b;

.field public static final enum CAST:Lcom/apple/android/music/shows/ShowsFragment$b;

.field public static final enum DIRECTOR:Lcom/apple/android/music/shows/ShowsFragment$b;

.field public static final enum PRODUCERS:Lcom/apple/android/music/shows/ShowsFragment$b;

.field public static final enum SCREENWRITERS:Lcom/apple/android/music/shows/ShowsFragment$b;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 2
    .line 3
    const-string v1, "cast"

    .line 4
    .line 5
    const-string v2, "CAST"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/shows/ShowsFragment$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/shows/ShowsFragment$b;->CAST:Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 14
    .line 15
    const-string v2, "producers"

    .line 16
    .line 17
    const-string v3, "PRODUCERS"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Lcom/apple/android/music/shows/ShowsFragment$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/apple/android/music/shows/ShowsFragment$b;->PRODUCERS:Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 24
    .line 25
    new-instance v2, Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 26
    .line 27
    const-string v3, "directors"

    .line 28
    .line 29
    const-string v4, "DIRECTOR"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, Lcom/apple/android/music/shows/ShowsFragment$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lcom/apple/android/music/shows/ShowsFragment$b;->DIRECTOR:Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 36
    .line 37
    new-instance v3, Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 38
    .line 39
    const-string v4, "screenwriters"

    .line 40
    .line 41
    const-string v5, "SCREENWRITERS"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, Lcom/apple/android/music/shows/ShowsFragment$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Lcom/apple/android/music/shows/ShowsFragment$b;->SCREENWRITERS:Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lcom/apple/android/music/shows/ShowsFragment$b;->$VALUES:[Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 54
    .line 55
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
    iput-object p3, p0, Lcom/apple/android/music/shows/ShowsFragment$b;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Ljava/lang/String;)Lcom/apple/android/music/shows/ShowsFragment$b;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/music/shows/ShowsFragment$b;->values()[Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-ge v3, v1, :cond_1

    .line 9
    .line 10
    aget-object v4, v0, v3

    .line 11
    .line 12
    iget-object v5, v4, Lcom/apple/android/music/shows/ShowsFragment$b;->value:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v5, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    move-object v2, v4

    .line 21
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-object v2
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/shows/ShowsFragment$b;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/shows/ShowsFragment$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/shows/ShowsFragment$b;->$VALUES:[Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/shows/ShowsFragment$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 8
    .line 9
    return-object v0
.end method
