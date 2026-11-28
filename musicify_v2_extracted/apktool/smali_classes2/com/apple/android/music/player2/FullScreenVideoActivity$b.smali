.class public final Lcom/apple/android/music/player2/FullScreenVideoActivity$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/FullScreenVideoActivity;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$b;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEventMainThread(Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/model/notifications/PushType;->FuseSlotEvictionAlertCustomMessage:Lcom/apple/android/music/model/notifications/PushType;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;->a:Lcom/apple/android/music/model/notifications/Payload;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->saveFuseDialogEvent(Lcom/apple/android/music/model/notifications/PushType;Lcom/apple/android/music/model/notifications/Payload;)V

    .line 11
    .line 12
    .line 13
    sget p1, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 14
    .line 15
    const p1, 0x7f0a0405

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$b;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setResult(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
