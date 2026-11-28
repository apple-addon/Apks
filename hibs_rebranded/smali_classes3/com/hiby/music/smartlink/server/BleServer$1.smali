.class Lcom/hiby/music/smartlink/server/BleServer$1;
.super Landroid/bluetooth/le/AdvertiseCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/server/BleServer;->init(Landroid/content/Context;)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/server/BleServer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/server/BleServer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$1;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/bluetooth/le/AdvertiseCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onStartFailure(I)V
    .locals 1

    .line 1
    const-string p1, "MMMM"

    .line 2
    .line 3
    const-string v0, "onStartFailure"

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onStartSuccess(Landroid/bluetooth/le/AdvertiseSettings;)V
    .locals 1

    .line 1
    const-string p1, "MMMM"

    .line 2
    .line 3
    const-string v0, "onStartSuccess"

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method
