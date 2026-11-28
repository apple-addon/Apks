.class public final Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u00168G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;)V",
        "_build",
        "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;",
        "value",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "playerPath",
        "getPlayerPath",
        "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "setPlayerPath",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "clearPlayerPath",
        "",
        "hasPlayerPath",
        "",
        "playerPathOrNull",
        "getPlayerPathOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "",
        "lastPlayingTimestamp",
        "getLastPlayingTimestamp",
        "()D",
        "setLastPlayingTimestamp",
        "(D)V",
        "clearLastPlayingTimestamp",
        "hasLastPlayingTimestamp",
        "Companion",
        "SV_RemoteClient_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "build(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final clearLastPlayingTimestamp()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->clearLastPlayingTimestamp()Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPlayerPath()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->clearPlayerPath()Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getLastPlayingTimestamp()D
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->getLastPlayingTimestamp()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getPlayerPath(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKtKt;->getPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final hasLastPlayingTimestamp()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->hasLastPlayingTimestamp()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPlayerPath()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->hasPlayerPath()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setLastPlayingTimestamp(D)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->setLastPlayingTimestamp(D)Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
