.class Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->onMessageReceived(Lcom/google/firebase/messaging/RemoteMessage;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$2;->this$0:Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getContext()Lei/e;
    .locals 0

    .line 1
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object p0, LUj/q;->a:LOj/e;

    .line 4
    .line 5
    return-object p0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method
