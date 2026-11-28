.class public final Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001c\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001dR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R$\u0010*\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008&\u0010\'\"\u0004\u0008(\u0010)R$\u0010.\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010\u000e\"\u0004\u0008,\u0010-R$\u00104\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020/8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R$\u0010:\u001a\u0002052\u0006\u0010\u001f\u001a\u0002058G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R\u0017\u0010=\u001a\u0004\u0018\u000105*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010<R$\u0010C\u001a\u00020>2\u0006\u0010\u001f\u001a\u00020>8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008?\u0010@\"\u0004\u0008A\u0010BR\u0017\u0010F\u001a\u0004\u0018\u00010>*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010ER$\u0010L\u001a\u00020G2\u0006\u0010\u001f\u001a\u00020G8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR$\u0010O\u001a\u00020G2\u0006\u0010\u001f\u001a\u00020G8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008M\u0010I\"\u0004\u0008N\u0010K\u00a8\u0006Q"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;",
        "",
        "clearType",
        "()V",
        "",
        "hasType",
        "()Z",
        "clearReplaceIntent",
        "hasReplaceIntent",
        "clearIsRequestingImmediatePlayback",
        "hasIsRequestingImmediatePlayback",
        "clearFeatureName",
        "hasFeatureName",
        "clearCustomData",
        "hasCustomData",
        "clearTracklist",
        "hasTracklist",
        "clearUserInfo",
        "hasUserInfo",
        "clearMetrics",
        "hasMetrics",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;",
        "value",
        "getType",
        "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;",
        "setType",
        "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)V",
        "type",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;",
        "getReplaceIntent",
        "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;",
        "setReplaceIntent",
        "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)V",
        "replaceIntent",
        "getIsRequestingImmediatePlayback",
        "setIsRequestingImmediatePlayback",
        "(Z)V",
        "isRequestingImmediatePlayback",
        "",
        "getFeatureName",
        "()Ljava/lang/String;",
        "setFeatureName",
        "(Ljava/lang/String;)V",
        "featureName",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;",
        "getCustomData",
        "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;",
        "setCustomData",
        "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)V",
        "customData",
        "getCustomDataOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;",
        "customDataOrNull",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;",
        "getTracklist",
        "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;",
        "setTracklist",
        "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)V",
        "tracklist",
        "getTracklistOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;",
        "tracklistOrNull",
        "Lcom/google/protobuf/h;",
        "getUserInfo",
        "()Lcom/google/protobuf/h;",
        "setUserInfo",
        "(Lcom/google/protobuf/h;)V",
        "userInfo",
        "getMetrics",
        "setMetrics",
        "metrics",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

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

.method public final clearCustomData()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearCustomData()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearFeatureName()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearFeatureName()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIsRequestingImmediatePlayback()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearIsRequestingImmediatePlayback()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearMetrics()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearMetrics()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearReplaceIntent()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearReplaceIntent()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearTracklist()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearTracklist()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearType()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearType()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearUserInfo()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->clearUserInfo()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getCustomData()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getCustomData()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getCustomData(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getCustomDataOrNull(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKtKt;->getCustomDataOrNull(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getFeatureName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getFeatureName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getFeatureName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getIsRequestingImmediatePlayback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getIsRequestingImmediatePlayback()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getMetrics()Lcom/google/protobuf/h;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getMetrics()Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getMetrics(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getReplaceIntent()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getReplaceIntent()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getReplaceIntent(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getTracklist()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getTracklist()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getTracklist(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getTracklistOrNull(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKtKt;->getTracklistOrNull(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getType()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getType()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getType(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getUserInfo()Lcom/google/protobuf/h;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->getUserInfo()Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getUserInfo(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasCustomData()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasCustomData()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasFeatureName()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasFeatureName()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIsRequestingImmediatePlayback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasIsRequestingImmediatePlayback()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasMetrics()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasMetrics()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasReplaceIntent()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasReplaceIntent()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasTracklist()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasTracklist()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasType()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasType()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasUserInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->hasUserInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setCustomData(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setCustomData(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setFeatureName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setFeatureName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setIsRequestingImmediatePlayback(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setIsRequestingImmediatePlayback(Z)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setMetrics(Lcom/google/protobuf/h;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setMetrics(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setReplaceIntent(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setReplaceIntent(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTracklist(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setTracklist(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setType(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setType(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setUserInfo(Lcom/google/protobuf/h;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->setUserInfo(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
