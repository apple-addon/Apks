.class public Lcom/apple/android/music/model/AccountNotificationsStateResponse;
.super LZ6/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;
    }
.end annotation


# instance fields
.field private pushNotificationSettings:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "pushNotificationSettings"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PushNotificationSetting;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->pushNotificationSettings:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getPushNotificationSettings()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PushNotificationSetting;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->pushNotificationSettings:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSettingByType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/model/PushNotificationSetting;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->pushNotificationSettings:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-static {p1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->a(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public getTypeBySetting(Lcom/apple/android/music/model/PushNotificationSetting;)Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->values()[Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    .line 9
    aget-object v2, p0, v1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {v2}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->a(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    return-object v2

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method public setPushNotificationSettings(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PushNotificationSetting;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->pushNotificationSettings:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
