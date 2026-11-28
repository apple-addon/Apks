.class public Lcom/hiby/music/sdk/util/MagicDeviceUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hiby/music/sdk/util/MagicDeviceUtils;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hiby/music/sdk/util/MagicDeviceUtils;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static onConnected()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/MagicDeviceUtils;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "MagicDevice onConnected"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->magicRenderAvail()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static onDisconnected()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/util/MagicDeviceUtils;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "MagicDevice onDisconnected"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->magicRenderUnavail()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
