.class Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->setNotificationSettingsToServer(Ljava/lang/String;Z)Lzh/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Lcom/apple/android/music/model/BaseResponse;",
        "Lcom/apple/android/music/model/BaseResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$isEnabled:Z

.field final synthetic val$keyName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;->val$keyName:Ljava/lang/String;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;->val$isEnabled:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Lcom/apple/android/music/model/BaseResponse;)Lcom/apple/android/music/model/BaseResponse;
    .locals 2

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->isSuccess()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;->val$keyName:Ljava/lang/String;

    iget-boolean p0, p0, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;->val$isEnabled:Z

    sget-object v1, Lja/I0;->a:Lja/I0;

    .line 4
    const-string v1, "name"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    move-result-object v0

    .line 6
    sget-object v1, Lja/I0;->a:Lja/I0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    move-result-object v1

    .line 8
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-virtual {v1, v0, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    :cond_0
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
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$1;->apply(Lcom/apple/android/music/model/BaseResponse;)Lcom/apple/android/music/model/BaseResponse;

    move-result-object p0

    return-object p0
.end method
