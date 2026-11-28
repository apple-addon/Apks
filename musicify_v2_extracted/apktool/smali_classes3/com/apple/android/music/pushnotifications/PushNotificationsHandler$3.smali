.class Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->checkNotificationsSettingsInSync()V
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
        "Lzh/m<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic val$currentDateString:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;->val$currentDateString:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Lcom/apple/android/music/model/BaseResponse;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;->lambda$apply$0(Ljava/lang/String;Lcom/apple/android/music/model/BaseResponse;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static synthetic lambda$apply$0(Ljava/lang/String;Lcom/apple/android/music/model/BaseResponse;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-object p0
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;->apply(Lcom/apple/android/music/model/AccountNotificationsStateResponse;)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method public apply(Lcom/apple/android/music/model/AccountNotificationsStateResponse;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse;",
            ")",
            "Lzh/m<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getPushNotificationSettings()Ljava/util/List;

    move-result-object p1

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_2

    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 6
    invoke-virtual {v1}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 8
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x1

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    .line 9
    :goto_1
    invoke-virtual {v1}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lja/I0;->a(Ljava/lang/String;)Z

    move-result v3

    if-eq v3, v2, :cond_0

    if-nez v2, :cond_0

    .line 10
    new-instance v2, Lcom/apple/android/music/model/PushNotificationSetting;

    invoke-direct {v2}, Lcom/apple/android/music/model/PushNotificationSetting;-><init>()V

    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/model/PushNotificationSetting;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/PushNotificationSetting;->setName(Ljava/lang/String;)V

    .line 12
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/PushNotificationSetting;->setIsEnabled(Ljava/lang/Boolean;)V

    .line 13
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 14
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_3

    .line 15
    invoke-static {v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getSetNotificationsSettingsRequest(Ljava/util/List;)Lzh/m;

    move-result-object p1

    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;->val$currentDateString:Ljava/lang/String;

    new-instance v0, Lcom/apple/android/music/pushnotifications/e;

    invoke-direct {v0, p0}, Lcom/apple/android/music/pushnotifications/e;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {p1, v0}, Lzh/m;->h(LDh/g;)LMh/l;

    move-result-object p0

    return-object p0

    .line 17
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;->val$currentDateString:Ljava/lang/String;

    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    move-result-object p0

    return-object p0
.end method
