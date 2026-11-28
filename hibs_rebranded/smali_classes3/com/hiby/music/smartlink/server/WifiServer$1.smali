.class Lcom/hiby/music/smartlink/server/WifiServer$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/server/WifiServer;->setWifiState(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/server/WifiServer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/server/WifiServer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/WifiServer$1;->this$0:Lcom/hiby/music/smartlink/server/WifiServer;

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
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/server/JNIManager;->setWifiState(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
