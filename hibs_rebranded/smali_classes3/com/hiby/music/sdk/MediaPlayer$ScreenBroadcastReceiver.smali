.class Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ScreenBroadcastReceiver"
.end annotation


# instance fields
.field private action:Ljava/lang/String;

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method private constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;->action:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$1;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;->action:Ljava/lang/String;

    .line 6
    .line 7
    const-string p2, "android.intent.action.USER_PRESENT"

    .line 8
    .line 9
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->screenOn()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
