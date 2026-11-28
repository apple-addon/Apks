.class public final enum Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/notifications/CommandPayload;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "InAppMessageType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

.field public static final enum Carousel:Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

.field public static final enum PRIORITY:Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;


# instance fields
.field private final messageType:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->Carousel:Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->PRIORITY:Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "CAROUSEL"

    .line 5
    .line 6
    const-string v3, "Carousel"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->Carousel:Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 14
    .line 15
    const-string v1, "PRIORITY"

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v0, v1, v2, v1}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->PRIORITY:Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->$values()[Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->$VALUES:[Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 28
    .line 29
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
    iput-object p3, p0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->messageType:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->values()[Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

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
    iget-object v4, v3, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->messageType:Ljava/lang/String;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->$VALUES:[Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getMessageType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->messageType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
