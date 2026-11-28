.class Lcom/hiby/music/smartlink/client/HlClientManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/HlClientManager;->initHeartbeat()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/HlClientManager;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/HlClientManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager$2;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDisconnect()V
    .locals 0

    return-void
.end method
