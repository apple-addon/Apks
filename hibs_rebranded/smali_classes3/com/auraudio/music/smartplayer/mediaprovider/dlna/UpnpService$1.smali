.class Lcom/auraudio/music/smartplayer/mediaprovider/dlna/UpnpService$1;
.super Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dlna/UpnpService;->createConfiguration(Landroid/net/wifi/WifiManager;)Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/UpnpService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/UpnpService;Landroid/net/wifi/WifiManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/UpnpService$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/UpnpService;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;-><init>(Landroid/net/wifi/WifiManager;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
