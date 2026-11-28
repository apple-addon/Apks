.class public final Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$NotificationProxy;,
        Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$PlayerPathProxy;,
        Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$UserInfoProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0007\u0018\u0000 =2\u00020\u0001:\u0004=>?@B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000c\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000c\u001a\u00020\nH\u0087\n\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0013H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020\nH\u0087\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u000c\u001a\u00020!H\u0007\u00a2\u0006\u0004\u0008#\u0010$J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u000c\u001a\u00020!H\u0087\n\u00a2\u0006\u0004\u0008%\u0010$J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020!0\u0013H\u0007\u00a2\u0006\u0004\u0008&\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020!0\u0013H\u0087\n\u00a2\u0006\u0004\u0008\'\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020!H\u0087\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\tH\u0007\u00a2\u0006\u0004\u0008*\u0010\u001fJ\'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\u000c\u001a\u00020+H\u0007\u00a2\u0006\u0004\u0008-\u0010.J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\u000c\u001a\u00020+H\u0087\n\u00a2\u0006\u0004\u0008/\u0010.J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020+0\u0013H\u0007\u00a2\u0006\u0004\u00080\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020+0\u0013H\u0087\n\u00a2\u0006\u0004\u00081\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020+H\u0087\u0002\u00a2\u0006\u0004\u00082\u00103J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\tH\u0007\u00a2\u0006\u0004\u00084\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00105R\u001d\u00108\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R\u001d\u0010:\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t8F\u00a2\u0006\u0006\u001a\u0004\u00089\u00107R\u001d\u0010<\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t8F\u00a2\u0006\u0006\u001a\u0004\u0008;\u00107\u00a8\u0006A"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;",
        "Ldh/a;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$NotificationProxy;",
        "value",
        "",
        "addNotification",
        "(Ldh/a;Ljava/lang/String;)V",
        "add",
        "plusAssignNotification",
        "plusAssign",
        "",
        "values",
        "addAllNotification",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllNotification",
        "",
        "index",
        "setNotification",
        "(Ldh/a;ILjava/lang/String;)V",
        "set",
        "clearNotification",
        "(Ldh/a;)V",
        "clear",
        "Lcom/google/protobuf/h;",
        "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$UserInfoProxy;",
        "addUserInfo",
        "(Ldh/a;Lcom/google/protobuf/h;)V",
        "plusAssignUserInfo",
        "addAllUserInfo",
        "plusAssignAllUserInfo",
        "setUserInfo",
        "(Ldh/a;ILcom/google/protobuf/h;)V",
        "clearUserInfo",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$PlayerPathProxy;",
        "addPlayerPath",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "plusAssignPlayerPath",
        "addAllPlayerPath",
        "plusAssignAllPlayerPath",
        "setPlayerPath",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "clearPlayerPath",
        "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;",
        "getNotification",
        "()Ldh/a;",
        "notification",
        "getUserInfo",
        "userInfo",
        "getPlayerPath",
        "playerPath",
        "Companion",
        "NotificationProxy",
        "UserInfoProxy",
        "PlayerPathProxy",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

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

.method public final synthetic addAllNotification(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->addAllNotification(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllPlayerPath(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->addAllPlayerPath(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllUserInfo(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->addAllUserInfo(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addNotification(Ldh/a;Ljava/lang/String;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->addNotification(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addPlayerPath(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->addPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addUserInfo(Ldh/a;Lcom/google/protobuf/h;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->addUserInfo(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic clearNotification(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->clearNotification()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearPlayerPath(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->clearPlayerPath()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearUserInfo(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->clearUserInfo()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic getNotification()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->getNotificationList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getNotificationList(...)"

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

.method public final synthetic getPlayerPath()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->getPlayerPathList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getPlayerPathList(...)"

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

.method public final synthetic getUserInfo()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->getUserInfoList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getUserInfoList(...)"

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

.method public final synthetic plusAssignAllNotification(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$NotificationProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->addAllNotification(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllPlayerPath(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$PlayerPathProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->addAllPlayerPath(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllUserInfo(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/google/protobuf/h;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$UserInfoProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->addAllUserInfo(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignNotification(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$NotificationProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->addNotification(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignPlayerPath(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$PlayerPathProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->addPlayerPath(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignUserInfo(Ldh/a;Lcom/google/protobuf/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/google/protobuf/h;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$UserInfoProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->addUserInfo(Ldh/a;Lcom/google/protobuf/h;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic setNotification(Ldh/a;ILjava/lang/String;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->setNotification(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setPlayerPath(Ldh/a;ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->setPlayerPath(ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setUserInfo(Ldh/a;ILcom/google/protobuf/h;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->setUserInfo(ILcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method
