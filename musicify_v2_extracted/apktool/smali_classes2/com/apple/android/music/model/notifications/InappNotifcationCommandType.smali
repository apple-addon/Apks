.class public final enum Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

.field public static final enum ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

.field public static final enum REMOVE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

.field public static final enum REMOVE_ALL:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

.field public static final enum RESTORE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

.field public static final enum UPDATE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;


# instance fields
.field private command:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->RESTORE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->UPDATE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE_ALL:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 2
    .line 3
    const-string v1, "ADD"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v1}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 12
    .line 13
    const-string v1, "REMOVE"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v1}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 22
    .line 23
    const-string v1, "RESTORE"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v1}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->RESTORE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 32
    .line 33
    const-string v1, "UPDATE"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v1}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->UPDATE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 42
    .line 43
    const-string v1, "REMOVE_ALL"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v1}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE_ALL:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->$values()[Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->$VALUES:[Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 56
    .line 57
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
    iput-object p3, p0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->command:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->values()[Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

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
    iget-object v4, v3, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->command:Ljava/lang/String;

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
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->$VALUES:[Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCommand()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->command:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
