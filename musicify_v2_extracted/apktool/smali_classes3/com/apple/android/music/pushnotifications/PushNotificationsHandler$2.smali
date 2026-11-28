.class Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getNotificationSettingsFromServer()Lzh/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Lcom/apple/android/music/model/AccountNotificationsStateResponse;",
        "Lcom/apple/android/music/model/AccountNotificationsStateResponse;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public apply(Lcom/apple/android/music/model/AccountNotificationsStateResponse;)Lcom/apple/android/music/model/AccountNotificationsStateResponse;
    .locals 5

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getPushNotificationSettings()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 4
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    .line 5
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lja/I0;->a:Lja/I0;

    .line 7
    const-string v3, "name"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-static {v2}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    move-result-object v2

    .line 9
    sget-object v3, Lja/I0;->a:Lja/I0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    move-result-object v3

    .line 11
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 12
    :cond_2
    invoke-static {}, Lja/T0;->h()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 13
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getTypeBySetting(Lcom/apple/android/music/model/PushNotificationSetting;)Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 14
    invoke-virtual {v2}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->setNotificationChannel(Ljava/lang/String;Z)V

    goto :goto_0

    .line 15
    :cond_3
    sget-object v1, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->TAG_SINGLE_SYNC_WORK:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    goto :goto_0

    :cond_4
    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$2;->apply(Lcom/apple/android/music/model/AccountNotificationsStateResponse;)Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    move-result-object p0

    return-object p0
.end method
