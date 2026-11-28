.class public final Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$SubscribedPlayerPathsProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008!\u0008\u0007\u0018\u0000 G2\u00020\u0001:\u0002GHB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0018\u0010\u000eJ\'\u0010\u001f\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001aH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ(\u0010!\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001aH\u0087\n\u00a2\u0006\u0004\u0008 \u0010\u001eJ-\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\"H\u0007\u00a2\u0006\u0004\u0008$\u0010%J.\u0010!\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\"H\u0087\n\u00a2\u0006\u0004\u0008\'\u0010%J0\u0010,\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001aH\u0087\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u001f\u0010/\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0007\u00a2\u0006\u0004\u0008-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00100R$\u00104\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u0010\u000e\"\u0004\u00082\u00103R$\u00107\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010\u000e\"\u0004\u00086\u00103R$\u0010:\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u0010\u000e\"\u0004\u00089\u00103R$\u0010=\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010\u000e\"\u0004\u0008<\u00103R$\u0010@\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008>\u0010\u000e\"\u0004\u0008?\u00103R$\u0010C\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010\u000e\"\u0004\u0008B\u00103R\u001d\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00198F\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010E\u00a8\u0006I"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;",
        "",
        "clearNowPlayingUpdates",
        "()V",
        "",
        "hasNowPlayingUpdates",
        "()Z",
        "clearArtworkUpdates",
        "hasArtworkUpdates",
        "clearVolumeUpdates",
        "hasVolumeUpdates",
        "clearKeyboardUpdates",
        "hasKeyboardUpdates",
        "clearOutputDeviceUpdates",
        "hasOutputDeviceUpdates",
        "clearSystemEndpointUpdates",
        "hasSystemEndpointUpdates",
        "Ldh/a;",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$SubscribedPlayerPathsProxy;",
        "value",
        "addSubscribedPlayerPaths",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "add",
        "plusAssignSubscribedPlayerPaths",
        "plusAssign",
        "",
        "values",
        "addAllSubscribedPlayerPaths",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllSubscribedPlayerPaths",
        "",
        "index",
        "setSubscribedPlayerPaths",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "set",
        "clearSubscribedPlayerPaths",
        "(Ldh/a;)V",
        "clear",
        "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;",
        "getNowPlayingUpdates",
        "setNowPlayingUpdates",
        "(Z)V",
        "nowPlayingUpdates",
        "getArtworkUpdates",
        "setArtworkUpdates",
        "artworkUpdates",
        "getVolumeUpdates",
        "setVolumeUpdates",
        "volumeUpdates",
        "getKeyboardUpdates",
        "setKeyboardUpdates",
        "keyboardUpdates",
        "getOutputDeviceUpdates",
        "setOutputDeviceUpdates",
        "outputDeviceUpdates",
        "getSystemEndpointUpdates",
        "setSystemEndpointUpdates",
        "systemEndpointUpdates",
        "getSubscribedPlayerPaths",
        "()Ldh/a;",
        "subscribedPlayerPaths",
        "Companion",
        "SubscribedPlayerPathsProxy",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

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

.method public final synthetic addAllSubscribedPlayerPaths(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->addAllSubscribedPlayerPaths(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addSubscribedPlayerPaths(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->addSubscribedPlayerPaths(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final clearArtworkUpdates()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearArtworkUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearKeyboardUpdates()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearKeyboardUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearNowPlayingUpdates()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearNowPlayingUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearOutputDeviceUpdates()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearOutputDeviceUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearSubscribedPlayerPaths(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearSubscribedPlayerPaths()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearSystemEndpointUpdates()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearSystemEndpointUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearVolumeUpdates()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearVolumeUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getArtworkUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getArtworkUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getKeyboardUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getKeyboardUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getNowPlayingUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getNowPlayingUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getOutputDeviceUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getOutputDeviceUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic getSubscribedPlayerPaths()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getSubscribedPlayerPathsList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSubscribedPlayerPathsList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getSystemEndpointUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getSystemEndpointUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getVolumeUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getVolumeUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasArtworkUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->hasArtworkUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasKeyboardUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->hasKeyboardUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasNowPlayingUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->hasNowPlayingUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasOutputDeviceUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->hasOutputDeviceUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSystemEndpointUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->hasSystemEndpointUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasVolumeUpdates()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->hasVolumeUpdates()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllSubscribedPlayerPaths(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$SubscribedPlayerPathsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->addAllSubscribedPlayerPaths(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignSubscribedPlayerPaths(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$SubscribedPlayerPathsProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->addSubscribedPlayerPaths(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setArtworkUpdates(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setArtworkUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setKeyboardUpdates(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setKeyboardUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setNowPlayingUpdates(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setNowPlayingUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setOutputDeviceUpdates(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setOutputDeviceUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic setSubscribedPlayerPaths(Ldh/a;ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setSubscribedPlayerPaths(ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setSystemEndpointUpdates(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setSystemEndpointUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVolumeUpdates(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setVolumeUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method
