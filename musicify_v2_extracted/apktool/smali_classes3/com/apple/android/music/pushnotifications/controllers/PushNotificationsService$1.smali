.class Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->onMessageReceived(Lcom/google/firebase/messaging/RemoteMessage;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$1;->this$0:Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$1;->this$0:Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;

    .line 2
    .line 3
    invoke-static {p0}, Lia/a;->a(Lia/a$a;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lia/a;->b()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
