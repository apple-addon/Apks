.class public final Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$MxSessionIDProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0007\u0018\u0000 I2\u00020\u0001:\u0002IJB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\n\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u001cH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u001cH\u0087\n\u00a2\u0006\u0004\u0008!\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010*\u001a\u00020\t\u00a2\u0006\u0004\u0008*\u0010\u000bJ\r\u0010+\u001a\u00020\u000c\u00a2\u0006\u0004\u0008+\u0010\u000eJ\r\u0010,\u001a\u00020\t\u00a2\u0006\u0004\u0008,\u0010\u000bJ\r\u0010-\u001a\u00020\u000c\u00a2\u0006\u0004\u0008-\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010.R$\u00104\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020/8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R$\u00107\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020/8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u00101\"\u0004\u00086\u00103R$\u0010=\u001a\u0002082\u0006\u0010\u0016\u001a\u0002088G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\u001d\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010?R$\u0010E\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010DR$\u0010H\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020/8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008F\u00101\"\u0004\u0008G\u00103\u00a8\u0006K"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;",
        "",
        "clearIdentifier",
        "()V",
        "",
        "hasIdentifier",
        "()Z",
        "clearDisplayName",
        "hasDisplayName",
        "clearAudioSessionType",
        "hasAudioSessionType",
        "Ldh/a;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$MxSessionIDProxy;",
        "value",
        "addMxSessionID",
        "(Ldh/a;J)V",
        "add",
        "plusAssignMxSessionID",
        "plusAssign",
        "",
        "values",
        "addAllMxSessionID",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllMxSessionID",
        "",
        "index",
        "setMxSessionID",
        "(Ldh/a;IJ)V",
        "set",
        "clearMxSessionID",
        "(Ldh/a;)V",
        "clear",
        "clearAudioSessionID",
        "hasAudioSessionID",
        "clearIconURL",
        "hasIconURL",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;",
        "",
        "getIdentifier",
        "()Ljava/lang/String;",
        "setIdentifier",
        "(Ljava/lang/String;)V",
        "identifier",
        "getDisplayName",
        "setDisplayName",
        "displayName",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;",
        "getAudioSessionType",
        "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;",
        "setAudioSessionType",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;)V",
        "audioSessionType",
        "getMxSessionID",
        "()Ldh/a;",
        "mxSessionID",
        "getAudioSessionID",
        "()I",
        "setAudioSessionID",
        "(I)V",
        "audioSessionID",
        "getIconURL",
        "setIconURL",
        "iconURL",
        "Companion",
        "MxSessionIDProxy",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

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

.method public final synthetic addAllMxSessionID(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->addAllMxSessionID(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addMxSessionID(Ldh/a;J)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->addMxSessionID(J)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearAudioSessionID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearAudioSessionID()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearAudioSessionType()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearAudioSessionType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearDisplayName()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearDisplayName()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIconURL()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearIconURL()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIdentifier()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearMxSessionID(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearMxSessionID()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final getAudioSessionID()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getAudioSessionID()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getAudioSessionType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getAudioSessionType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAudioSessionType(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getDisplayName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getDisplayName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDisplayName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getIconURL()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getIconURL()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getIconURL(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getIdentifier(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic getMxSessionID()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getMxSessionIDList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getMxSessionIDList(...)"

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

.method public final hasAudioSessionID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->hasAudioSessionID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasAudioSessionType()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->hasAudioSessionType()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasDisplayName()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->hasDisplayName()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIconURL()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->hasIconURL()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIdentifier()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->hasIdentifier()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllMxSessionID(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$MxSessionIDProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Long;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->addAllMxSessionID(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignMxSessionID(Ldh/a;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$MxSessionIDProxy;",
            ">;J)V"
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
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->addMxSessionID(Ldh/a;J)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setAudioSessionID(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setAudioSessionID(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setAudioSessionType(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setAudioSessionType(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setDisplayName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setDisplayName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setIconURL(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setIconURL(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setMxSessionID(Ldh/a;IJ)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3, p4}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setMxSessionID(IJ)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
