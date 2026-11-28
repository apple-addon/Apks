.class public final Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusDataProxy;,
        Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 Z2\u00020\u0001:\u0003Z[\\B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0018H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n\u00a2\u0006\u0004\u0008\u001d\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007\u00a2\u0006\u0004\u0008#\u0010$J\'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\'0\u000f2\u0006\u0010\u0012\u001a\u00020&H\u0007\u00a2\u0006\u0004\u0008(\u0010)J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\'0\u000f2\u0006\u0010\u0012\u001a\u00020&H\u0087\n\u00a2\u0006\u0004\u0008*\u0010)J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\'0\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020&0\u0018H\u0007\u00a2\u0006\u0004\u0008+\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\'0\u000f2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020&0\u0018H\u0087\n\u00a2\u0006\u0004\u0008,\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\'0\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020&H\u0087\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\'0\u000fH\u0007\u00a2\u0006\u0004\u0008/\u0010$J\r\u00100\u001a\u00020\t\u00a2\u0006\u0004\u00080\u0010\u000bJ\r\u00101\u001a\u00020\u000c\u00a2\u0006\u0004\u00081\u0010\u000eJ\r\u00102\u001a\u00020\t\u00a2\u0006\u0004\u00082\u0010\u000bJ\r\u00103\u001a\u00020\u000c\u00a2\u0006\u0004\u00083\u0010\u000eJ\r\u00104\u001a\u00020\t\u00a2\u0006\u0004\u00084\u0010\u000bJ\r\u00105\u001a\u00020\u000c\u00a2\u0006\u0004\u00085\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00106R$\u0010<\u001a\u0002072\u0006\u0010\u0012\u001a\u0002078G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R\u001d\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>R\u001d\u0010A\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\'0\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010>R$\u0010G\u001a\u00020B2\u0006\u0010\u0012\u001a\u00020B8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010FR$\u0010M\u001a\u00020H2\u0006\u0010\u0012\u001a\u00020H8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010LR\u0017\u0010P\u001a\u0004\u0018\u00010H*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008N\u0010OR$\u0010V\u001a\u00020Q2\u0006\u0010\u0012\u001a\u00020Q8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010UR\u0017\u0010Y\u001a\u0004\u0018\u00010Q*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010X\u00a8\u0006]"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;",
        "",
        "clearSendError",
        "()V",
        "",
        "hasSendError",
        "()Z",
        "Ldh/a;",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusProxy;",
        "value",
        "addHandlerReturnStatus",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V",
        "add",
        "plusAssignHandlerReturnStatus",
        "plusAssign",
        "",
        "values",
        "addAllHandlerReturnStatus",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllHandlerReturnStatus",
        "",
        "index",
        "setHandlerReturnStatus",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V",
        "set",
        "clearHandlerReturnStatus",
        "(Ldh/a;)V",
        "clear",
        "Lcom/google/protobuf/h;",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusDataProxy;",
        "addHandlerReturnStatusData",
        "(Ldh/a;Lcom/google/protobuf/h;)V",
        "plusAssignHandlerReturnStatusData",
        "addAllHandlerReturnStatusData",
        "plusAssignAllHandlerReturnStatusData",
        "setHandlerReturnStatusData",
        "(Ldh/a;ILcom/google/protobuf/h;)V",
        "clearHandlerReturnStatusData",
        "clearCommandID",
        "hasCommandID",
        "clearPlayerPath",
        "hasPlayerPath",
        "clearCommandResult",
        "hasCommandResult",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;",
        "getSendError",
        "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;",
        "setSendError",
        "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;)V",
        "sendError",
        "getHandlerReturnStatus",
        "()Ldh/a;",
        "handlerReturnStatus",
        "getHandlerReturnStatusData",
        "handlerReturnStatusData",
        "",
        "getCommandID",
        "()Ljava/lang/String;",
        "setCommandID",
        "(Ljava/lang/String;)V",
        "commandID",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "getPlayerPath",
        "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "setPlayerPath",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "playerPath",
        "getPlayerPathOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "playerPathOrNull",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;",
        "getCommandResult",
        "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;",
        "setCommandResult",
        "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;)V",
        "commandResult",
        "getCommandResultOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;",
        "commandResultOrNull",
        "Companion",
        "HandlerReturnStatusProxy",
        "HandlerReturnStatusDataProxy",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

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

.method public final synthetic addAllHandlerReturnStatus(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->addAllHandlerReturnStatus(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllHandlerReturnStatusData(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->addAllHandlerReturnStatusData(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addHandlerReturnStatus(Ldh/a;Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->addHandlerReturnStatus(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addHandlerReturnStatusData(Ldh/a;Lcom/google/protobuf/h;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->addHandlerReturnStatusData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final clearCommandID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->clearCommandID()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearCommandResult()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->clearCommandResult()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearHandlerReturnStatus(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->clearHandlerReturnStatus()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearHandlerReturnStatusData(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->clearHandlerReturnStatusData()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearPlayerPath()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->clearPlayerPath()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSendError()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->clearSendError()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getCommandID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->getCommandID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getCommandID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getCommandResult()Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->getCommandResult()Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getCommandResult(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getCommandResultOrNull(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKtKt;->getCommandResultOrNull(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final synthetic getHandlerReturnStatus()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->getHandlerReturnStatusList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getHandlerReturnStatusList(...)"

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

.method public final synthetic getHandlerReturnStatusData()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->getHandlerReturnStatusDataList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getHandlerReturnStatusDataList(...)"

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

.method public final getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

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

.method public final getPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKtKt;->getPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getSendError()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->getSendError()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSendError(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasCommandID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->hasCommandID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasCommandResult()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->hasCommandResult()Z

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->hasPlayerPath()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSendError()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->hasSendError()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllHandlerReturnStatus(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->addAllHandlerReturnStatus(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllHandlerReturnStatusData(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/google/protobuf/h;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusDataProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/google/protobuf/h;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->addAllHandlerReturnStatusData(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignHandlerReturnStatus(Ldh/a;Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->addHandlerReturnStatus(Ldh/a;Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignHandlerReturnStatusData(Ldh/a;Lcom/google/protobuf/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/google/protobuf/h;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusDataProxy;",
            ">;",
            "Lcom/google/protobuf/h;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->addHandlerReturnStatusData(Ldh/a;Lcom/google/protobuf/h;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setCommandID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->setCommandID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setCommandResult(Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->setCommandResult(Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setHandlerReturnStatus(Ldh/a;ILcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->setHandlerReturnStatus(ILcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setHandlerReturnStatusData(Ldh/a;ILcom/google/protobuf/h;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->setHandlerReturnStatusData(ILcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSendError(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->setSendError(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
