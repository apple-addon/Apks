.class public final enum Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/figarometrics/events/SearchEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ActionType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum hint:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum input:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum navigate:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum play:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum recent:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum select:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum submit:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

.field public static final enum trending:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->hint:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->trending:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->recent:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->submit:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->play:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->select:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->navigate:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->input:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 2
    .line 3
    const-string v1, "hint"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->hint:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 12
    .line 13
    const-string v1, "trending"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->trending:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 22
    .line 23
    const-string v1, "recent"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->recent:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 32
    .line 33
    const-string v1, "submit"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->submit:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 42
    .line 43
    const-string v1, "play"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->play:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 52
    .line 53
    const-string v1, "select"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->select:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 62
    .line 63
    const-string v1, "navigate"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->navigate:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 72
    .line 73
    const-string v1, "input"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->input:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 80
    .line 81
    invoke-static {}, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->$values()[Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->$VALUES:[Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 86
    .line 87
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->$VALUES:[Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 8
    .line 9
    return-object v0
.end method
