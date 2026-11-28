.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ContentItemProxy;,
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$HomeUserIdentifiersProxy;,
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ParticipantsProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u001a\u0008\u0007\u0018\u0000 n2\u00020\u0001:\u0004nopqB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0018H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n\u00a2\u0006\u0004\u0008\u001d\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010&\u001a\u00020\t\u00a2\u0006\u0004\u0008&\u0010\u000bJ\r\u0010\'\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\'\u0010\u000eJ\r\u0010(\u001a\u00020\t\u00a2\u0006\u0004\u0008(\u0010\u000bJ\r\u0010)\u001a\u00020\u000c\u00a2\u0006\u0004\u0008)\u0010\u000eJ\r\u0010*\u001a\u00020\t\u00a2\u0006\u0004\u0008*\u0010\u000bJ\r\u0010+\u001a\u00020\u000c\u00a2\u0006\u0004\u0008+\u0010\u000eJ\r\u0010,\u001a\u00020\t\u00a2\u0006\u0004\u0008,\u0010\u000bJ\r\u0010-\u001a\u00020\u000c\u00a2\u0006\u0004\u0008-\u0010\u000eJ\r\u0010.\u001a\u00020\t\u00a2\u0006\u0004\u0008.\u0010\u000bJ\r\u0010/\u001a\u00020\u000c\u00a2\u0006\u0004\u0008/\u0010\u000eJ\'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u00081\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n\u00a2\u0006\u0004\u00082\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0018H\u0007\u00a2\u0006\u0004\u00083\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n\u00a2\u0006\u0004\u00084\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002\u00a2\u0006\u0004\u00085\u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000fH\u0007\u00a2\u0006\u0004\u00086\u0010$J\'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u0006\u0010\u0012\u001a\u000207H\u0007\u00a2\u0006\u0004\u00089\u0010:J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u0006\u0010\u0012\u001a\u000207H\u0087\n\u00a2\u0006\u0004\u0008;\u0010:J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u0002070\u0018H\u0007\u00a2\u0006\u0004\u0008<\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u0002070\u0018H\u0087\n\u00a2\u0006\u0004\u0008=\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u000207H\u0087\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000fH\u0007\u00a2\u0006\u0004\u0008@\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010AR$\u0010F\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u001e8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u0010C\"\u0004\u0008D\u0010ER\u001d\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010HR$\u0010O\u001a\u00020J2\u0006\u0010\u0012\u001a\u00020J8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010NR\u0017\u0010R\u001a\u0004\u0018\u00010J*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010QR$\u0010W\u001a\u0002072\u0006\u0010\u0012\u001a\u0002078G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008S\u0010T\"\u0004\u0008U\u0010VR$\u0010]\u001a\u00020X2\u0006\u0010\u0012\u001a\u00020X8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Y\u0010Z\"\u0004\u0008[\u0010\\R\u0017\u0010`\u001a\u0004\u0018\u00010X*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010_R*\u0010e\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u000c8G@GX\u0087\u000e\u00a2\u0006\u0012\u0012\u0004\u0008d\u0010\u000b\u001a\u0004\u0008a\u0010\u000e\"\u0004\u0008b\u0010cR$\u0010h\u001a\u0002072\u0006\u0010\u0012\u001a\u0002078G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008f\u0010T\"\u0004\u0008g\u0010VR&\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008j\u0010\u000b\u001a\u0004\u0008i\u0010HR\u001d\u0010m\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010H\u00a8\u0006r"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;",
        "",
        "clearLocation",
        "()V",
        "",
        "hasLocation",
        "()Z",
        "Ldh/a;",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ContentItemProxy;",
        "value",
        "addContentItem",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V",
        "add",
        "plusAssignContentItem",
        "plusAssign",
        "",
        "values",
        "addAllContentItem",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllContentItem",
        "",
        "index",
        "setContentItem",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V",
        "set",
        "clearContentItem",
        "(Ldh/a;)V",
        "clear",
        "clearContext",
        "hasContext",
        "clearRequestID",
        "hasRequestID",
        "clearResolvedPlayerPath",
        "hasResolvedPlayerPath",
        "clearSendingPlaybackQueueTransaction",
        "hasSendingPlaybackQueueTransaction",
        "clearQueueIdentifier",
        "hasQueueIdentifier",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ParticipantsProxy;",
        "addParticipants",
        "plusAssignParticipants",
        "addAllParticipants",
        "plusAssignAllParticipants",
        "setParticipants",
        "clearParticipants",
        "",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$HomeUserIdentifiersProxy;",
        "addHomeUserIdentifiers",
        "(Ldh/a;Ljava/lang/String;)V",
        "plusAssignHomeUserIdentifiers",
        "addAllHomeUserIdentifiers",
        "plusAssignAllHomeUserIdentifiers",
        "setHomeUserIdentifiers",
        "(Ldh/a;ILjava/lang/String;)V",
        "clearHomeUserIdentifiers",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;",
        "getLocation",
        "()I",
        "setLocation",
        "(I)V",
        "location",
        "getContentItem",
        "()Ldh/a;",
        "contentItem",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
        "getContext",
        "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
        "setContext",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V",
        "context",
        "getContextOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
        "contextOrNull",
        "getRequestID",
        "()Ljava/lang/String;",
        "setRequestID",
        "(Ljava/lang/String;)V",
        "requestID",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "getResolvedPlayerPath",
        "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "setResolvedPlayerPath",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "resolvedPlayerPath",
        "getResolvedPlayerPathOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "resolvedPlayerPathOrNull",
        "getSendingPlaybackQueueTransaction",
        "setSendingPlaybackQueueTransaction",
        "(Z)V",
        "getSendingPlaybackQueueTransaction$annotations",
        "sendingPlaybackQueueTransaction",
        "getQueueIdentifier",
        "setQueueIdentifier",
        "queueIdentifier",
        "getParticipants",
        "getParticipants$annotations",
        "participants",
        "getHomeUserIdentifiers",
        "homeUserIdentifiers",
        "Companion",
        "ContentItemProxy",
        "ParticipantsProxy",
        "HomeUserIdentifiersProxy",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;)V

    return-void
.end method

.method public static synthetic getParticipants$annotations()V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getSendingPlaybackQueueTransaction$annotations()V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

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

.method public final synthetic addAllContentItem(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addAllContentItem(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllHomeUserIdentifiers(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addAllHomeUserIdentifiers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllParticipants(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addAllParticipants(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addContentItem(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addContentItem(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addHomeUserIdentifiers(Ldh/a;Ljava/lang/String;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addHomeUserIdentifiers(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addParticipants(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addParticipants(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic clearContentItem(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearContentItem()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearContext()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearHomeUserIdentifiers(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearHomeUserIdentifiers()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearLocation()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearLocation()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearParticipants(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearParticipants()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearQueueIdentifier()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearQueueIdentifier()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearRequestID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearRequestID()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearResolvedPlayerPath()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearResolvedPlayerPath()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSendingPlaybackQueueTransaction()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearSendingPlaybackQueueTransaction()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic getContentItem()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getContentItemList(...)"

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

.method public final getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getContext(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getContextOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKtKt;->getContextOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final synthetic getHomeUserIdentifiers()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getHomeUserIdentifiersList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getHomeUserIdentifiersList(...)"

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

.method public final getLocation()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getLocation()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic getParticipants()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getParticipantsList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getParticipantsList(...)"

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

.method public final getQueueIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getQueueIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getQueueIdentifier(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getRequestID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getRequestID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getRequestID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getResolvedPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getResolvedPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getResolvedPlayerPath(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getResolvedPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKtKt;->getResolvedPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getSendingPlaybackQueueTransaction()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getSendingPlaybackQueueTransaction()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasContext()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->hasContext()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLocation()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->hasLocation()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasQueueIdentifier()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->hasQueueIdentifier()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRequestID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->hasRequestID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasResolvedPlayerPath()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->hasResolvedPlayerPath()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSendingPlaybackQueueTransaction()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->hasSendingPlaybackQueueTransaction()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllContentItem(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ContentItemProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->addAllContentItem(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllHomeUserIdentifiers(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$HomeUserIdentifiersProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->addAllHomeUserIdentifiers(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllParticipants(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ParticipantsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->addAllParticipants(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignContentItem(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ContentItemProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->addContentItem(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignHomeUserIdentifiers(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$HomeUserIdentifiersProxy;",
            ">;",
            "Ljava/lang/String;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->addHomeUserIdentifiers(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignParticipants(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ParticipantsProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->addParticipants(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic setContentItem(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setContentItem(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setHomeUserIdentifiers(Ldh/a;ILjava/lang/String;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setHomeUserIdentifiers(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setLocation(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setLocation(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic setParticipants(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setParticipants(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setQueueIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setQueueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setRequestID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setRequestID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setResolvedPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setResolvedPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSendingPlaybackQueueTransaction(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setSendingPlaybackQueueTransaction(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method
