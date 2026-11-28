.class public final enum Lcom/apple/android/music/model/subscription/MusicReason;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/subscription/MusicReason$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/model/subscription/MusicReason;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\r\u0008\u0086\u0081\u0002\u0018\u0000 \u000f2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/model/subscription/MusicReason;",
        "",
        "displayName",
        "",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "getDisplayName",
        "()Ljava/lang/String;",
        "INDIVIDUAL",
        "FAMILY",
        "MEMBER",
        "CARRIER",
        "NOT_LOGGED_IN",
        "INVALID_TOKEN",
        "STUDENT_INDIVIDUAL",
        "Companion",
        "app_fuseRelease"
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

.field private static final synthetic $VALUES:[Lcom/apple/android/music/model/subscription/MusicReason;

.field public static final enum CARRIER:Lcom/apple/android/music/model/subscription/MusicReason;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Carrier"
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/model/subscription/MusicReason$Companion;

.field public static final enum FAMILY:Lcom/apple/android/music/model/subscription/MusicReason;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Family"
    .end annotation
.end field

.field public static final enum INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Individual"
    .end annotation
.end field

.field public static final enum INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "InvalidToken"
    .end annotation
.end field

.field public static final enum MEMBER:Lcom/apple/android/music/model/subscription/MusicReason;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Member"
    .end annotation
.end field

.field public static final enum NOT_LOGGED_IN:Lcom/apple/android/music/model/subscription/MusicReason;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "NotLoggedIn"
    .end annotation
.end field

.field public static final enum STUDENT_INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "StudentIndividual"
    .end annotation
.end field


# instance fields
.field private final displayName:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/model/subscription/MusicReason;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/subscription/MusicReason;->FAMILY:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicReason;->MEMBER:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/model/subscription/MusicReason;->CARRIER:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/model/subscription/MusicReason;->NOT_LOGGED_IN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/model/subscription/MusicReason;->INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/model/subscription/MusicReason;->STUDENT_INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/android/music/model/subscription/MusicReason;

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
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 2
    .line 3
    const-string v1, "Individual"

    .line 4
    .line 5
    const-string v2, "INDIVIDUAL"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/subscription/MusicReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 14
    .line 15
    const-string v1, "Family"

    .line 16
    .line 17
    const-string v2, "FAMILY"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/subscription/MusicReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->FAMILY:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 26
    .line 27
    const-string v1, "Member"

    .line 28
    .line 29
    const-string v2, "MEMBER"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/subscription/MusicReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->MEMBER:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 38
    .line 39
    const-string v1, "Carrier"

    .line 40
    .line 41
    const-string v2, "CARRIER"

    .line 42
    .line 43
    const/4 v3, 0x3

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/subscription/MusicReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->CARRIER:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 50
    .line 51
    const-string v1, "NotLoggedIn"

    .line 52
    .line 53
    const-string v2, "NOT_LOGGED_IN"

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/subscription/MusicReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->NOT_LOGGED_IN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 62
    .line 63
    const-string v1, "InvalidToken"

    .line 64
    .line 65
    const-string v2, "INVALID_TOKEN"

    .line 66
    .line 67
    const/4 v3, 0x5

    .line 68
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/subscription/MusicReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 74
    .line 75
    const-string v1, "StudentIndividual"

    .line 76
    .line 77
    const-string v2, "STUDENT_INDIVIDUAL"

    .line 78
    .line 79
    const/4 v3, 0x6

    .line 80
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/model/subscription/MusicReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->STUDENT_INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 84
    .line 85
    invoke-static {}, Lcom/apple/android/music/model/subscription/MusicReason;->$values()[Lcom/apple/android/music/model/subscription/MusicReason;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->$VALUES:[Lcom/apple/android/music/model/subscription/MusicReason;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->$ENTRIES:Lhi/a;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/android/music/model/subscription/MusicReason$Companion;

    .line 98
    .line 99
    const/4 v1, 0x0

    .line 100
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/subscription/MusicReason$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->Companion:Lcom/apple/android/music/model/subscription/MusicReason$Companion;

    .line 104
    .line 105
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
    iput-object p3, p0, Lcom/apple/android/music/model/subscription/MusicReason;->displayName:Ljava/lang/String;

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
            "Lcom/apple/android/music/model/subscription/MusicReason;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/subscription/MusicReason;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/subscription/MusicReason;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/model/subscription/MusicReason;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->$VALUES:[Lcom/apple/android/music/model/subscription/MusicReason;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/model/subscription/MusicReason;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDisplayName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/subscription/MusicReason;->displayName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
