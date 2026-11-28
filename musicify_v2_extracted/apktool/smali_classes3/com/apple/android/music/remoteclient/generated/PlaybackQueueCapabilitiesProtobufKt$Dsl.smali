.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\u0010J\u0006\u0010\u0016\u001a\u00020\tJ\u0006\u0010\u001a\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0013\u0010\u000c\"\u0004\u0008\u0014\u0010\u000eR$\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u000c\"\u0004\u0008\u0019\u0010\u000e\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;)V",
        "_build",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;",
        "value",
        "",
        "requestByRange",
        "getRequestByRange",
        "()Z",
        "setRequestByRange",
        "(Z)V",
        "clearRequestByRange",
        "",
        "hasRequestByRange",
        "requestByIdentifiers",
        "getRequestByIdentifiers",
        "setRequestByIdentifiers",
        "clearRequestByIdentifiers",
        "hasRequestByIdentifiers",
        "requestByRequest",
        "getRequestByRequest",
        "setRequestByRequest",
        "clearRequestByRequest",
        "hasRequestByRequest",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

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

.method public final clearRequestByIdentifiers()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->clearRequestByIdentifiers()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearRequestByRange()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->clearRequestByRange()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearRequestByRequest()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->clearRequestByRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getRequestByIdentifiers()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->getRequestByIdentifiers()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getRequestByRange()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->getRequestByRange()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getRequestByRequest()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->getRequestByRequest()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRequestByIdentifiers()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->hasRequestByIdentifiers()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRequestByRange()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->hasRequestByRange()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRequestByRequest()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->hasRequestByRequest()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setRequestByIdentifiers(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->setRequestByIdentifiers(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setRequestByRange(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->setRequestByRange(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setRequestByRequest(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->setRequestByRequest(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method
