.class public final enum Lcom/apple/android/music/pushnotifications/NotificationChannelType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/pushnotifications/NotificationChannelType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/pushnotifications/NotificationChannelType;

.field public static final enum ARTIST_AND_SHOWS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

.field public static final enum CONCERTS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

.field public static final enum FRIENDS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;


# instance fields
.field private notificationType:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

.field private final titleRes:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/pushnotifications/NotificationChannelType;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->FRIENDS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->ARTIST_AND_SHOWS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->CONCERTS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_FRIENDS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 4
    .line 5
    const v2, 0x7f14012a

    .line 6
    .line 7
    .line 8
    const-string v3, "FRIENDS"

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-direct {v0, v3, v4, v1, v2}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;-><init>(Ljava/lang/String;ILcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->FRIENDS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 17
    .line 18
    sget-object v1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 19
    .line 20
    const v2, 0x7f140128

    .line 21
    .line 22
    .line 23
    const-string v3, "ARTIST_AND_SHOWS"

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-direct {v0, v3, v4, v1, v2}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;-><init>(Ljava/lang/String;ILcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->ARTIST_AND_SHOWS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 32
    .line 33
    sget-object v1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_CONCERTS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 34
    .line 35
    const v2, 0x7f140370

    .line 36
    .line 37
    .line 38
    const-string v3, "CONCERTS"

    .line 39
    .line 40
    const/4 v4, 0x2

    .line 41
    invoke-direct {v0, v3, v4, v1, v2}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;-><init>(Ljava/lang/String;ILcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;I)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->CONCERTS:Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 45
    .line 46
    invoke-static {}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->$values()[Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->$VALUES:[Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 51
    .line 52
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->notificationType:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 5
    .line 6
    iput p4, p0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->titleRes:I

    .line 7
    .line 8
    return-void
.end method

.method public static getNotificationChannelType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/pushnotifications/NotificationChannelType;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->values()[Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 2
    iget-object v4, v3, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->notificationType:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static getNotificationChannelType(Ljava/lang/String;)Lcom/apple/android/music/pushnotifications/NotificationChannelType;
    .locals 5

    .line 3
    invoke-static {}, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->values()[Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 4
    iget-object v4, v3, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->notificationType:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    invoke-virtual {v4}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/pushnotifications/NotificationChannelType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/pushnotifications/NotificationChannelType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->$VALUES:[Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/pushnotifications/NotificationChannelType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/pushnotifications/NotificationChannelType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getNotificationType()Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->notificationType:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitleResId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/pushnotifications/NotificationChannelType;->titleRes:I

    .line 2
    .line 3
    return p0
.end method
