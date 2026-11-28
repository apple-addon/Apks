.class public final enum Lcom/apple/android/music/model/SocialProfileStatus;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/model/SocialProfileStatus;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/model/SocialProfileStatus;

.field public static final enum PROFILE_BLOCKED:Lcom/apple/android/music/model/SocialProfileStatus;

.field public static final enum PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

.field public static final enum PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

.field public static final enum PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

.field public static final enum PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

.field public static final enum PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;


# instance fields
.field private final status:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_BLOCKED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/model/SocialProfileStatus;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "none"

    .line 5
    .line 6
    const-string v3, "PROFILE_NONE"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/SocialProfileStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "self"

    .line 17
    .line 18
    const-string v3, "PROFILE_SELF"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/SocialProfileStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "notFollowing"

    .line 29
    .line 30
    const-string v3, "PROFILE_NOT_FOLLOWING"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/SocialProfileStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "following"

    .line 41
    .line 42
    const-string v3, "PROFILE_FOLLOWING"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/SocialProfileStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "requested"

    .line 53
    .line 54
    const-string v3, "PROFILE_FOLLOW_REQUESTED"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/SocialProfileStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "blocked"

    .line 65
    .line 66
    const-string v3, "PROFILE_BLOCKED"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/SocialProfileStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_BLOCKED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 72
    .line 73
    invoke-static {}, Lcom/apple/android/music/model/SocialProfileStatus;->$values()[Lcom/apple/android/music/model/SocialProfileStatus;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->$VALUES:[Lcom/apple/android/music/model/SocialProfileStatus;

    .line 78
    .line 79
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
    iput-object p3, p0, Lcom/apple/android/music/model/SocialProfileStatus;->status:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static fromString(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/model/SocialProfileStatus;->values()[Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-object v4, v3, Lcom/apple/android/music/model/SocialProfileStatus;->status:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    const-string v1, "No profile status with code "

    .line 26
    .line 27
    const-string v2, "found"

    .line 28
    .line 29
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->$VALUES:[Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/model/SocialProfileStatus;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/model/SocialProfileStatus;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfileStatus;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
